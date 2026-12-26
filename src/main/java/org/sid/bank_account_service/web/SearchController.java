package org.sid.bank_account_service.web;

import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SearchController {
    private final JdbcTemplate jdbc;

    public SearchController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/lab/search")
    public List<Map<String, Object>> search(@RequestParam String currency) {
        return jdbc.queryForList("SELECT * FROM bank_account WHERE currency = '" + currency + "'");
    }
}
