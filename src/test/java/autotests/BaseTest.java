package autotests;

import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import autotests.payloads.DuckCreateRequest;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class BaseTest extends TestNGCitrusSpringSupport {
    protected static final String URL = "http://localhost:2222";
    protected long createDuckAndReturnId(DuckCreateRequest duck) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            String json = "{"
                    + "\"color\":\"" + duck.color() + "\","
                    + "\"height\":" + duck.height() + ","
                    + "\"material\":\"" + duck.material() + "\","
                    + "\"sound\":\"" + duck.sound() + "\","
                    + "\"wingsState\":\"" + duck.wingsState() + "\""
                    + "}";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL + "/api/duck/create"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return extractId(response.body());
        } catch (Exception e) {
            throw new RuntimeException("Не удалось создать утку", e);
        }
    }
    protected long createDuckWithParity(boolean needOdd, DuckCreateRequest duck) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            while (true) {
                String json = "{"
                        + "\"color\":\"" + duck.color() + "\","
                        + "\"height\":" + duck.height() + ","
                        + "\"material\":\"" + duck.material() + "\","
                        + "\"sound\":\"" + duck.sound() + "\","
                        + "\"wingsState\":\"" + duck.wingsState() + "\""
                        + "}";
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(URL + "/api/duck/create"))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(json))
                        .build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                long id = extractId(response.body());
                if (needOdd && id % 2 != 0) {
                    return id;
                }
                if (!needOdd && id % 2 == 0) {
                    return id;
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Не удалось создать утку с нужной четностью id", e);
        }
    }
    private long extractId(String body) {
        Matcher matcher = Pattern.compile("\"id\"\\s*:\\s*(\\d+)").matcher(body);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        throw new IllegalStateException("Не удалось извлечь id из ответа: " + body);
    }
}