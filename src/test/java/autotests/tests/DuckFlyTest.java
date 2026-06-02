package autotests.tests;

import autotests.clients.DuckActionsClient;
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
        long duckId = createDuckAndReturnId("white", 0.05, "rubber", "quack", "ACTIVE");
        fly(runner, String.valueOf(duckId));
        validateMessageResponse(runner, HttpStatus.OK, "I'm flying");
    }
    @Test(description = "Проверка полета для существующего id со связанными крыльями")
    @CitrusTest
    public void shouldNotFlyWhenWingsAreFixed(@Optional @CitrusResource TestCaseRunner runner) {
        long duckId = createDuckAndReturnId("white", 0.04, "rubber", "quack", "FIXED");

        fly(runner, String.valueOf(duckId));
        validateMessageResponse(runner, HttpStatus.OK, "I can't fly");
    }
    @Test(description = "Проверка полета для существующего id с крыльями в неопределенном состоянии")
    @CitrusTest
    public void shouldReturnMessageForUndefinedWings(@Optional @CitrusResource TestCaseRunner runner) {
        long duckId = createDuckAndReturnId("white", 0.05, "rubber", "quack", "UNDEFINED");
        fly(runner, String.valueOf(duckId));
        validateMessageResponse(runner, HttpStatus.OK, "Wings are not detected");
    }
}