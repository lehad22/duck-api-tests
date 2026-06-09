package autotests.clients;

import autotests.EndpointConfig;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import io.qameta.allure.Step;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import org.springframework.test.context.ContextConfiguration;
import static com.consol.citrus.actions.ExecuteSQLAction.Builder.sql;
import static com.consol.citrus.actions.ExecuteSQLQueryAction.Builder.query;

@ContextConfiguration(classes = {EndpointConfig.class})
public class DuckDeleteClient extends TestNGCitrusSpringSupport {
    @Autowired
    protected SingleConnectionDataSource testDb;
    @Step("Удаляем уточку из БД по id = {id}")
    protected void deleteDuckFromDatabase(TestCaseRunner runner, String id) {
        runner.$(sql(testDb)
                .statement("DELETE FROM DUCK WHERE ID=" + id));
    }
    @Step("Создаем уточку в БД по id = {id}")
    protected void insertDuckToDatabase(TestCaseRunner runner, String id, String color, String height, String material, String sound, String wingsState) {
        runner.$(sql(testDb)
                .statement("INSERT INTO DUCK (ID, COLOR, HEIGHT, MATERIAL, SOUND, WINGS_STATE) VALUES (" +
                        id + ", '" + color + "', " + height + ", '" + material + "', '" + sound + "', '" + wingsState + "')"));
    }
    @Step("Проверяем отсутствие уточки в БД по id = {id}")
    protected void validateDuckNotExistsInDatabase(TestCaseRunner runner, String id) {
        runner.$(query(testDb)
                .statement("SELECT COUNT(*) AS CNT FROM DUCK WHERE ID=" + id)
                .validate("CNT", "0"));
    }
}