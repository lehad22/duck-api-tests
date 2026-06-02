package autotests.tests;

import autotests.clients.DuckActionsClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import static com.consol.citrus.validation.json.JsonPathMessageValidationContext.Builder.jsonPath;

public class DuckPropertiesTest extends DuckActionsClient {
    @Test(description = "Проверка характеристик для нечетного id и material = rubber")
    @CitrusTest
    public void shouldReturnPropertiesForOddRubberDuck(@Optional @CitrusResource TestCaseRunner runner) {
        long duckId = createDuckWithParity(true, "yellow", 0.05, "rubber", "quack", "FIXED");
        getProperties(runner, String.valueOf(duckId));
        validateJsonPathResponse(
                runner,
                HttpStatus.OK,
                jsonPath()
                        .expression("$.color", "yellow")
                        .expression("$.height", "0.03")
                        .expression("$.material", "rubber")
                        .expression("$.sound", "quack")
                        .expression("$.wingsState", "FIXED")
        );
    }
    @Test(description = "Проверка характеристик для четного id и material = wood")
    @CitrusTest
    public void shouldReturnEmptyJsonForEvenWoodDuck(@Optional @CitrusResource TestCaseRunner runner) {
        long duckId = createDuckWithParity(false, "brown", 0.05, "wood", "knock", "ACTIVE");
        getProperties(runner, String.valueOf(duckId));
        validateRawJsonResponse(runner, HttpStatus.OK, "{}");
    }
}