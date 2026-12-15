# Multithreaded Chat Application

A simple console-based client-server chat program. The server accepts multiple client connections and uses a separate `ClientHandler` thread for each connected client. Messages are broadcast to connected clients.

## Source Files
- `ChatServer.java` — starts the server and accepts client connections on port 5000.
- `ClientHandler.java` — handles an individual client and broadcasts messages.
- `ChatClient.java` — connects to the server and sends/receives chat messages.

## Concepts Used
- Java socket programming (`ServerSocket`, `Socket`)
- Multithreading and `Runnable`
- Client-server architecture
- Input/output streams
- `CopyOnWriteArrayList`

## Run
Open three terminal windows in this folder.

**Terminal 1 — compile and start the server:**
```bash
javac ChatServer.java ChatClient.java ClientHandler.java
java ChatServer
```

**Terminal 2 — start the first client:**
```bash
java ChatClient
```

**Terminal 3 — start another client:**
```bash
java ChatClient
```

Enter a name if prompted and chat between the clients. Type `/exit` to leave a client session. Keep the server running while clients are connected.
