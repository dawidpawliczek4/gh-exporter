package com.dawidpawliczek.ghexporter;

import java.util.List;

record RepositoryResponse(
        String repositoryName,
        String ownerLogin,
        List<BranchResponse> branchList
) {
    record BranchResponse(
            String name,
            String lastCommitSha
    ) {}
}