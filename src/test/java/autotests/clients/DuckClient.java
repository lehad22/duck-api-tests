package autotests.clients;

import autotests.BaseTest;
import autotests.EndpointConfig;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.message.MessageType;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ContextConfiguration;

@ContextConfiguration(classes = {EndpointConfig.class})
public class DuckClient extends BaseTest {
    @Autowired
    protected HttpClient duckService;
    protected void validateResponse(TestCaseRunner runner, HttpStatus status, String expectedPayload) {
        runner.$(
                com.consol.citrus.http.actions.HttpActionBuilder.http()
                        .client(duckService)
                        .receive()
                        .response(status)
                        .message()
                        .type(MessageType.JSON)
                        .body(expectedPayload)
        );
    }
    protected void validateResponseFromResource(TestCaseRunner runner, HttpStatus status, String expectedPayloadPath) {
        runner.$(
                com.consol.citrus.http.actions.HttpActionBuilder.http()
                        .client(duckService)
                        .receive()
                        .response(status)
                        .message()
                        .type(MessageType.JSON)
                        .body(new ClassPathResource(expectedPayloadPath))
        );
    }
    protected void validateResponseFromPayload(TestCaseRunner runner, HttpStatus status, Object expectedPayload) {
        try {
            String json = new ObjectMapper().writeValueAsString(expectedPayload);
            runner.$(
                    com.consol.citrus.http.actions.HttpActionBuilder.http()
                            .client(duckService)
                            .receive()
                            .response(status)
                            .message()
                            .type(MessageType.JSON)
                            .body(json)
            );
        } catch (Exception e) {
            throw new RuntimeException("Не удалось сериализовать payload в JSON", e);
        }
    }
    protected void validateJsonPathResponse(TestCaseRunner runner, HttpStatus status, com.consol.citrus.validation.json.JsonPathMessageValidationContext.Builder body) {
        runner.$(
                com.consol.citrus.http.actions.HttpActionBuilder.http()
                        .client(duckService)
                        .receive()
                        .response(status)
                        .message()
                        .type(MessageType.JSON)
                        .validate(body)
        );
    }
}