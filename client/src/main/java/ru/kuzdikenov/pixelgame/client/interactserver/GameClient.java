package ru.kuzdikenov.pixelgame.client.interactserver;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class GameClient {

    private final ClientHandler clientHandler;
    private ClientThread clientThread;

    public GameClient() {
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
            Socket socket = new Socket(host, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            clientThread = new ClientThread(in, out, this);
            new Thread(clientThread).start();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public record ClientThread(BufferedReader in, PrintWriter out, GameClient gameClient) implements Runnable {

        @Override
            public void run() {
                try {
                    String message;
                    while ((message = in.readLine()) != null) {
                        gameClient.clientHandler.handle(message);
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
}
