package autotests.tests;

import autotests.clients.DuckActionsClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import static com.consol.citrus.validation.json.JsonPathMessageValidationContext.Builder.jsonPath;

public class DuckCreateTest extends DuckActionsClient {
    @Test(description = "Проверка создания утки с material = rubber")
    @CitrusTest
    public void shouldCreateRubberDuck(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "yellow", 0.05, "rubber", "quack", "ACTIVE");
        validateJsonPathResponse(
                runner,
                HttpStatus.OK,
                jsonPath()
                        .expression("$.color", "yellow")
                        .expression("$.height", "0.05")
                        .expression("$.material", "rubber")
                        .expression("$.sound", "quack")
                        .expression("$.wingsState", "ACTIVE")
        );
    }
    @Test(description = "Проверка создания утки с material = wood")
    @CitrusTest
    public void shouldCreateWoodDuck(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "brown", 0.05, "wood", "knock", "FIXED");
        validateJsonPathResponse(
                runner,
                HttpStatus.OK,
                jsonPath()
                        .expression("$.color", "brown")
                        .expression("$.height", "0.05")
                        .expression("$.material", "wood")
                        .expression("$.sound", "knock")
                        .expression("$.wingsState", "FIXED")
        );
    }
}