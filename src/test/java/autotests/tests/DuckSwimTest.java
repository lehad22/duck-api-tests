package autotests.tests;

import autotests.clients.DuckSwimClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

@Epic("Duck API tests")
@Feature("Duck swim")
public class DuckSwimTest extends DuckSwimClient {

    @Test(description = "Плавание для несуществующего id")
    @CitrusTest
    public void shouldHandleNonExistingId(@Optional @CitrusResource TestCaseRunner runner) {
        swim(runner, "999999");
        validateSwimResponse(runner, HttpStatus.NOT_FOUND, "Paws are not found ((((");
    }
}