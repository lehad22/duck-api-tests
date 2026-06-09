package autotests.tests;

import autotests.clients.DuckDeleteClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

@Epic("Duck API tests")
@Feature("Delete duck via DB")
public class DuckDeleteTest extends DuckDeleteClient {
    @Test(description = "Удаление уточки через БД")
    @CitrusTest
    public void shouldDeleteDuckViaDatabase(@Optional @CitrusResource TestCaseRunner runner) {
        String duckId = "2001";
        deleteDuckFromDatabase(runner, duckId);
        insertDuckToDatabase(runner, duckId, "yellow", "0.05", "rubber", "quack", "ACTIVE");
        deleteDuckFromDatabase(runner, duckId);
        validateDuckNotExistsInDatabase(runner, duckId);
    }
}