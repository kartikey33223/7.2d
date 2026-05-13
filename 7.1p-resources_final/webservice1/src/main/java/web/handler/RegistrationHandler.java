package web.handler;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import web.service.RegistrationService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;

public class RegistrationHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            showRegistrationPage(exchange);
        } else if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            processRegistration(exchange);
        } else {
            sendResponse(exchange, "fail", "<h1>Invalid Request</h1>");
        }
    }

    private void showRegistrationPage(HttpExchange exchange) throws IOException {

        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("pages/reg.html");

        if (inputStream == null) {
            sendResponse(exchange, "fail", "<h1>reg.html not found</h1>");
            return;
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));

        StringBuilder html = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            html.append(line);
        }

        sendFullHtml(exchange, html.toString());
    }

    private void processRegistration(HttpExchange exchange) throws IOException {

        String formData = readRequestBody(exchange);
        Map<String, String> form = parseFormData(formData);

        boolean result = RegistrationService.register(
                form.get("firstName"),
                form.get("lastName"),
                form.get("email"),
                form.get("username"),
                form.get("password"),
                form.get("confirmPassword"),
                form.get("dob"),
                form.get("phone")
        );

        if (result) {
            sendResponse(exchange, "success", "<h1>Registration Successful</h1>");
        } else {
            sendResponse(exchange, "fail", "<h1>Registration Failed</h1>");
        }
    }

    private String readRequestBody(HttpExchange exchange) throws IOException {

        InputStream inputStream = exchange.getRequestBody();
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));

        StringBuilder body = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            body.append(line);
        }

        return body.toString();
    }

    private Map<String, String> parseFormData(String formData) throws UnsupportedEncodingException {

        Map<String, String> map = new HashMap<String, String>();

        String[] pairs = formData.split("&");

        for (String pair : pairs) {

            String[] keyValue = pair.split("=");

            if (keyValue.length == 2) {
                String key = URLDecoder.decode(keyValue[0], "UTF-8");
                String value = URLDecoder.decode(keyValue[1], "UTF-8");

                map.put(key, value);
            }
        }

        return map;
    }

    private void sendResponse(HttpExchange exchange, String title, String message) throws IOException {

        String html =
                "<html>" +
                "<head><title>" + title + "</title></head>" +
                "<body>" +
                message +
                "</body>" +
                "</html>";

        sendFullHtml(exchange, html);
    }

    private void sendFullHtml(HttpExchange exchange, String html) throws IOException {

        byte[] response = html.getBytes("UTF-8");

        exchange.getResponseHeaders().set("Content-Type", "text/html");
        exchange.sendResponseHeaders(200, response.length);

        OutputStream outputStream = exchange.getResponseBody();
        outputStream.write(response);
        outputStream.close();
    }
}