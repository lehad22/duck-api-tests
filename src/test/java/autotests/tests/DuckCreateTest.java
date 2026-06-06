package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.DuckCreateRequest;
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
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("yellow")
                .height(0.05)
                .material("rubber")
                .sound("quack")
                .wingsState("ACTIVE");
        createDuck(runner, duck);
        validateJsonPathResponse(
                runner,
                HttpStatus.OK,
                jsonPath()
                        .expression("$.id", "@isNumber()@")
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
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("brown")
                .height(0.05)
                .material("wood")
                .sound("knock")
                .wingsState("FIXED");

        createDuck(runner, duck);
        validateJsonPathResponse(
                runner,
                HttpStatus.OK,
                jsonPath()
                        .expression("$.id", "@isNumber()@")
                        .expression("$.color", "brown")
                        .expression("$.height", "0.05")
                        .expression("$.material", "wood")
                        .expression("$.sound", "knock")
                        .expression("$.wingsState", "FIXED")
        );
    }
}