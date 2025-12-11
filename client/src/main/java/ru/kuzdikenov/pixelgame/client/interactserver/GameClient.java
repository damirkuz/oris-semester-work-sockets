package ru.kuzdikenov.pixelgame.client.interactserver;

import ru.kuzdikenov.pixelgame.client.GameApplication;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class GameClient {

    private final GameApplication gameApplication;
    private Socket socket;
    private ClientHandler clientHandler;
    private ClientThread clientThread;

    public GameClient(GameApplication gameApplication) {
        this.gameApplication = gameApplication;
        this.clientHandler = new ClientHandler();
    }


    public ClientHandler getClientHandler() {
        return clientHandler;
    }

    public void send(String message) {

        clientThread.out.println(message);
    }

    public boolean connect(String host, int port) {
        try {
            socket = new Socket(host, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            clientThread = new ClientThread(in, out, this);
            new Thread(clientThread).start();
            return true;
        } catch (IOException e) {
            return false;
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
}
