package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.DuckCreateRequest;
import autotests.payloads.MessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DuckFlyTest extends DuckActionsClient {
    @Test(description = "Проверка полета для существующего id с активными крыльями")
    @CitrusTest
    public void shouldFlyWhenWingsAreActive(@Optional @CitrusResource TestCaseRunner runner) {
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("white")
                .height(0.05)
                .material("rubber")
                .sound("quack")
                .wingsState("ACTIVE");
        long duckId = createDuckAndReturnId(duck);
        fly(runner, String.valueOf(duckId));
        MessageResponse expected = new MessageResponse()
                .message("I'm flying");
        validateResponseFromPayload(runner, HttpStatus.OK, expected);
    }
    @Test(description = "Проверка полета для существующего id со связанными крыльями")
    @CitrusTest
    public void shouldNotFlyWhenWingsAreFixed(@Optional @CitrusResource TestCaseRunner runner) {
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("white")
                .height(0.04)
                .material("rubber")
                .sound("quack")
                .wingsState("FIXED");
        long duckId = createDuckAndReturnId(duck);
        fly(runner, String.valueOf(duckId));
        MessageResponse expected = new MessageResponse()
                .message("I can't fly");
        validateResponseFromPayload(runner, HttpStatus.OK, expected);
    }
    @Test(description = "Проверка полета для существующего id с крыльями в неопределенном состоянии")
    @CitrusTest
    public void shouldReturnMessageForUndefinedWings(@Optional @CitrusResource TestCaseRunner runner) {
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("white")
                .height(0.05)
                .material("rubber")
                .sound("quack")
                .wingsState("UNDEFINED");
        long duckId = createDuckAndReturnId(duck);
        fly(runner, String.valueOf(duckId));
        MessageResponse expected = new MessageResponse()
                .message("Wings are not detected");
        validateResponseFromPayload(runner, HttpStatus.OK, expected);
    }
}