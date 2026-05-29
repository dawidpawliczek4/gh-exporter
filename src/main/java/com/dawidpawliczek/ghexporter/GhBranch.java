package com.dawidpawliczek.ghexporter;

record GhBranch(String name, Commit commit) {

    record Commit(String sha) {}
}
