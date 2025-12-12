package ru.kuzdikenov.pixelgame.server;

import ru.kuzdikenov.pixelgame.common.model.User;
import ru.kuzdikenov.pixelgame.server.interactclient.ServerHandler;
import ru.kuzdikenov.pixelgame.server.interactclient.ServerRequest;
import ru.kuzdikenov.pixelgame.server.interactclient.UserSessionManager;
import ru.kuzdikenov.pixelgame.server.service.GameService;
import ru.kuzdikenov.pixelgame.server.service.RoomService;
import ru.kuzdikenov.pixelgame.common.util.RandomGenerator;
import ru.kuzdikenov.pixelgame.server.service.TimerService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class PixelBattleServer {

    private final static int SERVER_PORT = 5555;

    private final List<Client> clients;
    private final ServerHandler serverHandler;

    public PixelBattleServer(List<Client> clients, ServerHandler serverHandler) {
        this.clients = clients;
        this.serverHandler = serverHandler;
    }


    public static void main(String[] args) {
        RandomGenerator randomGenerator = new RandomGenerator(new Random());
        UserSessionManager userSessionManager = new UserSessionManager();
        ServerRequest serverRequest = new ServerRequest();
        TimerService timerService = new TimerService();
        RoomService roomService = new RoomService(randomGenerator);
        GameService gameService = new GameService(userSessionManager, timerService, serverRequest);

        PixelBattleServer pixelBattleServer = new PixelBattleServer(new CopyOnWriteArrayList<>(),
                new ServerHandler(roomService, gameService, userSessionManager, serverRequest, randomGenerator));
        pixelBattleServer.start();
    }

    public void start() {

        try {
            ServerSocket serverSocket = new ServerSocket(SERVER_PORT);
            while (true) {
                Socket socket = serverSocket.accept();
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                Client client = new Client(in, out, this);
                clients.add(client);
                new Thread(client).start();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static class Client implements Runnable {
        private final BufferedReader in;
        private final PrintWriter out;
        private final PixelBattleServer server;
        private User user;


        public Client(BufferedReader in, PrintWriter out, PixelBattleServer server) {
            this.in = in;
            this.out = out;
            this.server = server;
        }

        @Override
        public void run() {
            try {
                String message;
                while ((message = in.readLine()) != null) {
                    server.serverHandler.handle(this, message);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }

        public PrintWriter getOut() {
            return out;
        }
    }
}
