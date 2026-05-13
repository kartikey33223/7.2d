package web;

import com.sun.net.httpserver.HttpServer;
import web.handler.RegistrationHandler;

import java.net.InetSocketAddress;

public class MyServer {

    private static final int PORT = 8082;

    public static void main(String[] args) throws Exception {
        MyServer server = new MyServer();
        server.start();
    }

    public void start() throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);

        server.createContext("/reg", new RegistrationHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("Server started at http://localhost:" + PORT);
        System.out.println("Registration page: http://localhost:" + PORT + "/reg");
    }
}