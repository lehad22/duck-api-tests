package autotests.tests;

import autotests.clients.DuckActionsClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import static com.consol.citrus.validation.json.JsonPathMessageValidationContext.Builder.jsonPath;

public class DuckUpdateTest extends DuckActionsClient {
    @Test(description = "Проверка изменения цвета и высоты уточки")
    @CitrusTest
    public void shouldUpdateColorAndHeight(@Optional @CitrusResource TestCaseRunner runner) {
        long duckId = createDuckWithParity(true, "yellow", 0.05, "rubber", "quack", "ACTIVE");
        updateDuck(runner, String.valueOf(duckId), "black", 0.09, "rubber", "quack", "ACTIVE");
        validateMessageResponse(runner, HttpStatus.OK, "Duck with id = " + duckId + " is updated");
        getProperties(runner, String.valueOf(duckId));
        validateJsonPathResponse(
                runner,
                HttpStatus.OK,
                jsonPath()
                        .expression("$.color", "black")
                        .expression("$.height", "0.09")
                        .expression("$.material", "rubber")
                        .expression("$.sound", "quack")
                        .expression("$.wingsState", "ACTIVE")
        );
    }
    @Test(description = "Проверка изменения цвета и звука уточки")
    @CitrusTest
    public void shouldUpdateColorAndSound(@Optional @CitrusResource TestCaseRunner runner) {
        long duckId = createDuckWithParity(true, "yellow", 0.05, "rubber", "quack", "FIXED");
        updateDuck(runner, String.valueOf(duckId), "green", 0.05, "rubber", "boom", "FIXED");
        validateMessageResponse(runner, HttpStatus.OK, "Duck with id = " + duckId + " is updated");
        getProperties(runner, String.valueOf(duckId));
        validateJsonPathResponse(
                runner,
                HttpStatus.OK,
                jsonPath()
                        .expression("$.color", "green")
                        .expression("$.height", "0.05")
                        .expression("$.material", "rubber")
                        .expression("$.sound", "boom")
                        .expression("$.wingsState", "FIXED")
        );
    }
}