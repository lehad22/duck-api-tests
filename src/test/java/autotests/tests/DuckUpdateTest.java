package autotests.tests;

import autotests.clients.DuckUpdateClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

@Epic("Duck API tests")
@Feature("Update duck and validate via DB")
public class DuckUpdateTest extends DuckUpdateClient {
    @Test(description = "Изменение цвета и высоты уточки, проверка через БД")
    @CitrusTest
    public void shouldUpdateColorAndHeight(@Optional @CitrusResource TestCaseRunner runner) {
        String duckId = "3001";
        deleteDuckFromDatabase(runner, duckId);
        insertDuckToDatabase(runner, duckId, "yellow", "0.05", "rubber", "quack", "ACTIVE");
        updateDuck(runner, duckId, "black", "0.09", "rubber", "quack", "ACTIVE");
        validateUpdateResponse(runner, HttpStatus.OK, duckId);
        validateDuckInDatabase(runner, duckId, "black", "0.09", "rubber", "quack", "ACTIVE");
    }
}