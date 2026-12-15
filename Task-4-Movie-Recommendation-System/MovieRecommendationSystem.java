
import java.util.*;

public class MovieRecommendationSystem {

    static class Movie {
        String title;
        String[] genres;

        Movie(String title, String... genres) {
            this.title = title;
            this.genres = genres;
        }
    }

    static ArrayList<Movie> movies = new ArrayList<>();
    static HashMap<Integer, Integer> ratings = new HashMap<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Movie dataset
        movies.add(new Movie("Inception", "Sci-Fi", "Action", "Thriller"));
        movies.add(new Movie("Interstellar", "Sci-Fi", "Drama"));
        movies.add(new Movie("The Dark Knight", "Action", "Crime", "Drama"));
        movies.add(new Movie("Avengers", "Action", "Sci-Fi"));
        movies.add(new Movie("Titanic", "Romance", "Drama"));
        movies.add(new Movie("The Notebook", "Romance", "Drama"));
        movies.add(new Movie("Joker", "Crime", "Drama", "Thriller"));
        movies.add(new Movie("Conjuring", "Horror", "Thriller"));
        movies.add(new Movie("Toy Story", "Animation", "Comedy"));
        movies.add(new Movie("Finding Nemo", "Animation", "Adventure"));

        System.out.println("===== MOVIE RECOMMENDATION SYSTEM =====");

        // Display movies
        System.out.println("\nAvailable Movies:");

        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i).title
                    + " - " + Arrays.toString(movies.get(i).genres));
        }

        // Get favorite genres
        System.out.println("\nAvailable genres:");
        System.out.println("Action, Sci-Fi, Drama, Romance, Crime,");
        System.out.println("Thriller, Horror, Animation, Comedy, Adventure");

        System.out.print("\nEnter your favorite genres (comma separated): ");
        String input = scanner.nextLine();

        Set<String> preferences = new HashSet<>();

        for (String genre : input.split(",")) {
            preferences.add(genre.trim().toLowerCase());
        }

        // Collect ratings
        System.out.println("\nRate the movies you have watched (1-5).");
        System.out.println("Enter 0 if you have not watched the movie.\n");

        for (int i = 0; i < movies.size(); i++) {

            int rating;

            while (true) {
                System.out.print(movies.get(i).title + " rating: ");

                if (scanner.hasNextInt()) {
                    rating = scanner.nextInt();

                    if (rating >= 0 && rating <= 5) {
                        break;
                    }
                } else {
                    scanner.next();
                }

                System.out.println("Please enter a rating between 0 and 5.");
            }

            if (rating >= 1 && rating <= 5) {
                ratings.put(i, rating);
            }
        }

        // Calculate recommendation scores
        int[] scores = new int[movies.size()];

        for (int i = 0; i < movies.size(); i++) {

            // Exclude watched movies
            if (ratings.containsKey(i)) {
                continue;
            }

            // Favorite genres: +5 points
            for (String genre : movies.get(i).genres) {
                if (preferences.contains(genre.toLowerCase())) {
                    scores[i] += 5;
                }
            }

            // Learn from highly rated movies: +2
            for (Map.Entry<Integer, Integer> entry : ratings.entrySet()) {

                int ratedIndex = entry.getKey();
                int rating = entry.getValue();

                if (rating >= 4) {
                    for (String likedGenre : movies.get(ratedIndex).genres) {
                        for (String candidateGenre : movies.get(i).genres) {
                            if (likedGenre.equalsIgnoreCase(candidateGenre)) {
                                scores[i] += 2;
                            }
                        }
                    }
                }

                // Learn from poorly rated movies: -2
                if (rating <= 2) {
                    for (String dislikedGenre : movies.get(ratedIndex).genres) {
                        for (String candidateGenre : movies.get(i).genres) {
                            if (dislikedGenre.equalsIgnoreCase(candidateGenre)) {
                                scores[i] -= 2;
                            }
                        }
                    }
                }
            }
        }

        // Display recommendations
        System.out.println("\n===== PERSONALIZED RECOMMENDATIONS =====");

        boolean found = false;

        for (int count = 0; count < movies.size(); count++) {

            int maxScore = 0;
            int bestIndex = -1;

            for (int i = 0; i < movies.size(); i++) {
                if (scores[i] > maxScore) {
                    maxScore = scores[i];
                    bestIndex = i;
                }
            }

            // Only recommend movies with a strong match
            if (bestIndex == -1 || maxScore < 3) {
                break;
            }

            System.out.println(movies.get(bestIndex).title
                    + " | Score: " + maxScore
                    + " | Genres: "
                    + Arrays.toString(movies.get(bestIndex).genres));

            scores[bestIndex] = 0;
            found = true;
        }

        if (!found) {
            System.out.println("No suitable recommendations found.");
            System.out.println("Try rating fewer movies or selecting different genres.");
        }

        scanner.close();
    }
}
