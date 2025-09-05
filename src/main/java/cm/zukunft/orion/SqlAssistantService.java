package cm.zukunft.orion;

import com.theokanning.openai.completion.CompletionRequest;
import com.theokanning.openai.service.OpenAiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SqlAssistantService {

    private final JdbcTemplate jdbcTemplate;
    private final OpenAiService openAiService;

    public SqlAssistantService(JdbcTemplate jdbcTemplate, @Value("${openai.api.key}") String apiKey) {
        this.jdbcTemplate = jdbcTemplate;
        this.openAiService = new OpenAiService(apiKey, Duration.ofSeconds(30));
    }

    public List<String> getTableNames() {
        return jdbcTemplate.queryForList("SELECT TABLE_NAME FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_SCHEMA = 'PUBLIC'", String.class);
    }

    public String getDatabaseSchema() {
        return "CREATE TABLE products (id INT AUTO_INCREMENT PRIMARY KEY NOT NULL, name VARCHAR(255) NOT NULL, category VARCHAR(255) NOT NULL, price DECIMAL(10, 2) NOT NULL, quantity INT NOT NULL);";
    }

    public String generateSqlQuery(String naturalQuery) {
        String schema = getDatabaseSchema();
        String prompt = """
            ### Instructions
            Given the following database schema, write a single SQL query that answers the user's question.
            Only output the SQL query. Do not add any explanation or any other text.

            ### Schema
            %s

            ### Question
            %s
            
            ### SQL Query
            """;

        CompletionRequest completionRequest = CompletionRequest.builder()
                .model("gpt-3.5-turbo-instruct")
                .prompt(String.format(prompt, schema, naturalQuery))
                .maxTokens(200)
                .temperature(0.0)
                .build();

        return openAiService.createCompletion(completionRequest).getChoices().get(0).getText().trim();
    }

    public QueryResult executeQuery(String sqlQuery) {
        List<Map<String, Object>> rowsAsMaps = jdbcTemplate.queryForList(sqlQuery);

        if (rowsAsMaps.isEmpty()) {
            return new QueryResult(List.of(), List.of());
        }

        List<String> headers = rowsAsMaps.getFirst().keySet().stream().toList();
        List<List<Object>> rows = rowsAsMaps.stream()
                .map(rowMap -> headers.stream().map(rowMap::get).collect(Collectors.toList()))
                .collect(Collectors.toList());

        return new QueryResult(headers, rows);
    }
}
