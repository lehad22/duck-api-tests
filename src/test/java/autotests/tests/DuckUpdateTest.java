package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.DuckCreateRequest;
import autotests.payloads.DuckResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DuckUpdateTest extends DuckActionsClient {
    @Test(description = "Проверка изменения цвета и высоты уточки")
    @CitrusTest
    public void shouldUpdateColorAndHeight(@Optional @CitrusResource TestCaseRunner runner) {
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("yellow")
                .height(0.05)
                .material("rubber")
                .sound("quack")
                .wingsState("ACTIVE");
        long duckId = createDuckWithParity(true, duck);
        updateDuck(runner, String.valueOf(duckId), "black", 0.09, "rubber", "quack", "ACTIVE");
        validateResponse(runner, HttpStatus.OK, "{ \"message\": \"Duck with id = " + duckId + " is updated\" }");
        getProperties(runner, String.valueOf(duckId));
        DuckResponse expected = new DuckResponse()
                .color("black")
                .height(0.09)
                .material("rubber")
                .sound("quack")
                .wingsState("ACTIVE");
        validateResponseFromPayload(runner, HttpStatus.OK, expected);
    }
    @Test(description = "Проверка изменения цвета и звука уточки")
    @CitrusTest
    public void shouldUpdateColorAndSound(@Optional @CitrusResource TestCaseRunner runner) {
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("yellow")
                .height(0.05)
                .material("rubber")
                .sound("quack")
                .wingsState("FIXED");
        long duckId = createDuckWithParity(true, duck);
        updateDuck(runner, String.valueOf(duckId), "green", 0.05, "rubber", "boom", "FIXED");
        validateResponse(runner, HttpStatus.OK, "{ \"message\": \"Duck with id = " + duckId + " is updated\" }");
        getProperties(runner, String.valueOf(duckId));
        DuckResponse expected = new DuckResponse()
                .color("green")
                .height(0.05)
                .material("rubber")
                .sound("boom")
                .wingsState("FIXED");
        validateResponseFromPayload(runner, HttpStatus.OK, expected);
    }
}