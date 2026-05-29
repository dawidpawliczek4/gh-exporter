package com.dawidpawliczek.ghexporter;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@Service
class GhService {

    private final GhClient client;

    GhService(GhClient client) {
        this.client = client;
    }

    List<RepositoryResponse> getNonForkRepos(String username) {
        try {
            return client.getRepositories(username)
                    .stream()
                    .filter(it -> !it.fork())
                    .map(it -> new RepositoryResponse(
                            it.name(),
                            it.owner().login(),
                            getBranchesForRepo(it.owner().login(), it.name())
                    ))
                    .toList();
        } catch (HttpClientErrorException.NotFound e) {
            throw new UserNotFoundException(username);
        }
    }

    private List<RepositoryResponse.BranchResponse> getBranchesForRepo(String owner, String repository) {
        return client.getBranches(owner, repository)
                .stream()
                .map(it -> new RepositoryResponse.BranchResponse(it.name(), it.commit().sha()))
                .toList();
    }
}
