
package com.example;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class App {

    public static void main(String[] args) throws Exception {

        int port = 8080;

        HttpServer server = HttpServer.create(
            new InetSocketAddress(port), 0
        );

        server.createContext("/", exchange -> {

            String message =
                "Hello! Welcome to my first Java DevOps project!";

            byte[] response = message.getBytes(
                StandardCharsets.UTF_8
            );

            exchange.sendResponseHeaders(200, response.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        });

        server.start();

        System.out.println(
            "Application running on port " + port
        );
    }
}
