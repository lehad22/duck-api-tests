package autotests.common;

import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.message.MessageType;
import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import com.consol.citrus.validation.json.JsonPathMessageValidationContext;
import org.springframework.http.HttpStatus;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static com.consol.citrus.http.actions.HttpActionBuilder.http;
import static com.consol.citrus.validation.json.JsonPathMessageValidationContext.Builder.jsonPath;

public abstract class BaseTest extends TestNGCitrusSpringSupport {
    protected static final String URL = "http://localhost:2222";

    protected void createDuck(TestCaseRunner runner, String color, double height, String material, String sound, String wingsState) {
        runner.$(
                http()
                        .client(URL)
                        .send()
                        .post("/api/duck/create")
                        .message()
                        .contentType("application/json")
                        .body("{\n" +
                                "  \"color\": \"" + color + "\",\n" +
                                "  \"height\": " + height + ",\n" +
                                "  \"material\": \"" + material + "\",\n" +
                                "  \"sound\": \"" + sound + "\",\n" +
                                "  \"wingsState\": \"" + wingsState + "\"\n" +
                                "}")
        );
    }

    protected long createDuckAndReturnId(String color, double height, String material, String sound, String wingsState) {
        try {
            HttpClient client = HttpClient.newHttpClient();

            String json = "{"
                    + "\"color\":\"" + color + "\","
                    + "\"height\":" + height + ","
                    + "\"material\":\"" + material + "\","
                    + "\"sound\":\"" + sound + "\","
                    + "\"wingsState\":\"" + wingsState + "\""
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

    protected void getProperties(TestCaseRunner runner, String id) {
        runner.$(
                http()
                        .client(URL)
                        .send()
                        .get("/api/duck/action/properties")
                        .queryParam("id", id)
        );
    }

    protected void fly(TestCaseRunner runner, String id) {
        runner.$(
                http()
                        .client(URL)
                        .send()
                        .get("/api/duck/action/fly")
                        .queryParam("id", id)
        );
    }
    protected void swim(TestCaseRunner runner, String id) {
        runner.$(
                http()
                        .client(URL)
                        .send()
                        .get("/api/duck/action/swim")
                        .queryParam("id", id)
        );
    }
    protected void quack(TestCaseRunner runner, String id, int repetitionCount, int soundCount) {
        runner.$(
                http()
                        .client(URL)
                        .send()
                        .get("/api/duck/action/quack")
                        .queryParam("id", id)
                        .queryParam("repetitionCount", String.valueOf(repetitionCount))
                        .queryParam("soundCount", String.valueOf(soundCount))
        );
    }
    protected void deleteDuck(TestCaseRunner runner, String id) {
        runner.$(
                http()
                        .client(URL)
                        .send()
                        .delete("/api/duck/delete")
                        .queryParam("id", id)
        );
    }
    protected void updateDuck(TestCaseRunner runner, String id, String color, double height, String material, String sound, String wingsState) {
        runner.$(
                http()
                        .client(URL)
                        .send()
                        .put("/api/duck/update")
                        .queryParam("color", color)
                        .queryParam("height", String.valueOf(height))
                        .queryParam("id", id)
                        .queryParam("material", material)
                        .queryParam("sound", sound)
                        .queryParam("wingsState", wingsState)
        );
    }

    protected void validateMessageResponse(TestCaseRunner runner, HttpStatus status, String expectedMessage) {
        runner.$(
                http()
                        .client(URL)
                        .receive()
                        .response(status)
                        .message()
                        .type(MessageType.JSON)
                        .validate(jsonPath().expression("$.message", expectedMessage))
        );
    }

    protected void validateSoundResponse(TestCaseRunner runner, HttpStatus status, String expectedSound) {
        runner.$(
                http()
                        .client(URL)
                        .receive()
                        .response(status)
                        .message()
                        .type(MessageType.JSON)
                        .validate(jsonPath().expression("$.sound", expectedSound))
        );
    }

    protected void validateRawJsonResponse(TestCaseRunner runner, HttpStatus status, String body) {
        runner.$(
                http()
                        .client(URL)
                        .receive()
                        .response(status)
                        .message()
                        .type(MessageType.JSON)
                        .body(body)
        );
    }

    protected void validateJsonPathResponse(TestCaseRunner runner, HttpStatus status, JsonPathMessageValidationContext.Builder body) {
        runner.$(
                http()
                        .client(URL)
                        .receive()
                        .response(status)
                        .message()
                        .type(MessageType.JSON)
                        .validate(body)
        );
    }
    protected long createDuckWithParity(boolean needOdd, String color, double height, String material, String sound, String wingsState) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            while (true) {
                String json = "{"
                        + "\"color\":\"" + color + "\","
                        + "\"height\":" + height + ","
                        + "\"material\":\"" + material + "\","
                        + "\"sound\":\"" + sound + "\","
                        + "\"wingsState\":\"" + wingsState + "\""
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
        throw new IllegalStateException("Не удалось извлечь id: " + body);
    }
}