# Movie Recommendation System

A Java console application that recommends movies using a small built-in movie list, the user's preferred genres, and ratings for movies they have watched.

## How It Works
1. Displays the available movies and genres.
2. Collects the user's favourite genres.
3. Collects ratings from 1 to 5 (or 0 for not watched).
4. Scores unwatched movies using genre preferences and similarity to highly or poorly rated movies.
5. Displays matching recommendations.

## Concepts Used
- Object-oriented programming and an inner `Movie` class
- `ArrayList`, `HashMap`, `HashSet`, and `Set`
- Arrays, loops, conditionals, and user input
- Basic score-based recommendation logic

## Run
```bash
javac MovieRecommendationSystem.java
java MovieRecommendationSystem
```
