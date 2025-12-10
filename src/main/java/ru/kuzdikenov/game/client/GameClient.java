package ru.kuzdikenov.game.client;

import ru.kuzdikenov.game.GameApplication;
import ru.kuzdikenov.game.model.Game;
import ru.kuzdikenov.game.model.User;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class GameClient {

    private final GameApplication gameApplication;
    private Socket socket;
    private User user;
    private ClientHandler clientHandler;
    private ClientThread clientThread;

    public GameClient(GameApplication gameApplication) {
        this.gameApplication = gameApplication;
        this.clientHandler = new ClientHandler();
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ClientHandler getClientHandler() {
        return clientHandler;
    }

    public void send(String message) {
        clientThread.out.println(message);
    }

    public void start() {
        String host = user.host();
        int port = user.port();

        try {
            socket = new Socket(host, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            clientThread = new ClientThread(in, out, this);
            new Thread(clientThread).start();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static class ClientThread implements Runnable {

        private final BufferedReader in;
        private final PrintWriter out;
        private final GameClient gameClient;

        public ClientThread(BufferedReader in, PrintWriter out, GameClient gameClient) {
            this.in = in;
            this.out = out;
            this.gameClient = gameClient;
        }

        @Override
        public void run() {
            while (true) {
                try {
                    String line = in.readLine();
                    gameClient.clientHandler.handle(this, line);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public User getUser() {
        return user;
    }
}
