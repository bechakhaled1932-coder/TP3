package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.Serializable;
import java.util.List;

@RestController
public class SearchController {
    private final MasterGateway master;
    public SearchController(MasterGateway m) {
        this.master = m;
    }
    @GetMapping("/search")
    public SearchResult search(
            @RequestParam("q") String q,
            @RequestParam(value = "lang",
                    required = false) String lang) {
        if (q == null || q.trim().isEmpty()) {
            throw new BadQueryException("q is required");
        }
        return master.search(q, lang);
    }
}
public class SearchResult<Hit> implements Serializable {
    public String query;
    public List<String> terms; // folded + expanded
    public List<Hit> hits;
    public long elapsedMs;