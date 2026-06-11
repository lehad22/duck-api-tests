package autotests.clients;

import autotests.BaseTest;
import com.consol.citrus.TestCaseRunner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import static com.consol.citrus.actions.ExecuteSQLAction.Builder.sql;

public class DuckClient extends BaseTest {

    @Autowired
    protected SingleConnectionDataSource testDb;
    protected void deleteDuckFromDatabase(TestCaseRunner runner, String id) {
        runner.$(
                sql(testDb).statement("DELETE FROM DUCK WHERE ID=" + id)
        );
    }
    protected void insertDuckToDatabase(TestCaseRunner runner, String id, String color, String height, String material, String sound, String wingsState) {
        runner.$(
                sql(testDb)
                        .statement(
                                "INSERT INTO DUCK (ID, COLOR, HEIGHT, MATERIAL, SOUND, WINGS_STATE) VALUES (" +
                                        id + ", '" + color + "', " + height + ", '" + material + "', '" + sound + "', '" + wingsState + "')"
                        )
        );
    }
    protected void duckProperties(TestCaseRunner runner, String id) {
        sendGetRequest(runner, "/api/duck/action/properties", "id", id);
    }
    protected void validateDuckProperties(TestCaseRunner runner, String responsePath) {
        validateResponse(runner, HttpStatus.OK, responsePath);
    }
}