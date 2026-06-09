package autotests.tests;

import autotests.clients.DuckFlyClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

@Epic("Duck API tests")
@Feature("Duck fly")
public class DuckFlyTest extends DuckFlyClient {

    @Test(description = "Полет, ACTIVE крылья")
    @CitrusTest
    public void shouldFlyWhenWingsAreActive(@Optional @CitrusResource TestCaseRunner runner) {
        String duckId = "4001";
        deleteDuckFromDatabase(runner, duckId);
        insertDuckToDatabase(runner, duckId, "yellow", "0.05", "rubber", "quack", "ACTIVE");
        fly(runner, duckId);
        validateFlyResponse(runner, HttpStatus.OK, "I am flying :)");
    }
}