package com.dawidpawliczek.ghexporter;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.wiremock.spring.EnableWireMock;
import java.util.List;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;

@SpringBootTest
@AutoConfigureRestTestClient
@EnableWireMock
class GhExporterApplicationTests {

    @Autowired
    private RestTestClient client;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void returnsNonForkReposWithBranches() throws Exception {
        List<GhRepository> repos = List.of(
                new GhRepository("hello-world", false, new GhRepository.Owner("octocat")),
                new GhRepository("forked-repo", true, new GhRepository.Owner("octocat"))
        );
        List<GhBranch> branches = List.of(
                new GhBranch("main", new GhBranch.Commit("abc123")),
                new GhBranch("dev", new GhBranch.Commit("def456"))
        );

        stubFor(get("/users/octocat/repos")
                .willReturn(okJson(objectMapper.writeValueAsString(repos))));
        stubFor(get("/repos/octocat/hello-world/branches")
                .willReturn(okJson(objectMapper.writeValueAsString(branches))));

        RepositoryResponse[] body = getRepos("octocat", HttpStatus.OK, RepositoryResponse[].class);

        assertThat(body).isEqualTo(new RepositoryResponse[]{
                new RepositoryResponse(
                        "hello-world",
                        "octocat",
                        List.of(
                                new RepositoryResponse.BranchResponse("main", "abc123"),
                                new RepositoryResponse.BranchResponse("dev", "def456")
                        )
                )
        });
    }

    @Test
    void returns404WhenUserDoesNotExist() {
        stubFor(get("/users/ghost/repos").willReturn(notFound()));

        ErrorResponse body = getRepos("ghost", HttpStatus.NOT_FOUND, ErrorResponse.class);

        assertThat(body).isEqualTo(new ErrorResponse(404, "GitHub user 'ghost' was not found"));
    }

    private <T> T getRepos(String username, HttpStatusCode expectedStatus, Class<T> bodyType) {
        return client.get()
                .uri("/users/{username}/repos", username)
                .exchange()
                .expectStatus().isEqualTo(expectedStatus)
                .expectBody(bodyType)
                .returnResult()
                .getResponseBody();
    }

}
