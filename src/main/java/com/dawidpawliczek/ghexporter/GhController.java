package com.dawidpawliczek.ghexporter;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
class GhController {

    private final GhService ghService;

    GhController(GhService ghService) {
        this.ghService = ghService;
    }

    @GetMapping("/users/{username}/repos")
    List<RepositoryResponse> getRepos(@PathVariable String username) {
        return ghService.getNonForkRepos(username);
    }

    @ExceptionHandler(UserNotFoundException.class)
    ResponseEntity<ErrorResponse> handleNotFound(UserNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(HttpStatus.NOT_FOUND.value(), e.getMessage()));
    }
}
