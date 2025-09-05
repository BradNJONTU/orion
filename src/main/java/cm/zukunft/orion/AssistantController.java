package cm.zukunft.orion;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AssistantController {

    private final SqlAssistantService assistantService;

    public AssistantController(SqlAssistantService assistantService) {
        this.assistantService = assistantService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tables", assistantService.getTableNames());
        return "index";
    }

    @PostMapping("/results")
    public String getResults(@RequestParam String query, Model model) {
        model.addAttribute("naturalQuery", query);
        try {
            String sqlQuery = assistantService.generateSqlQuery(query);
            model.addAttribute("sqlQuery", sqlQuery);

            QueryResult result = assistantService.executeQuery(sqlQuery);
            model.addAttribute("queryResult", result);

        } catch (Exception e) {
            model.addAttribute("error", "An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
        return "results";
    }
}
