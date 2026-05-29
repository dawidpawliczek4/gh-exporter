package com.dawidpawliczek.ghexporter;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange(url = "${github.api.base-url}")
interface GhClient {

    @GetExchange("/users/{username}/repos")
    List<GhRepository> getRepositories(@PathVariable String username);

    @GetExchange("/repos/{owner}/{repo}/branches")
    List<GhBranch> getBranches(@PathVariable String owner, @PathVariable String repo);
}