package com.dawidpawliczek.ghexporter;

record GhRepository(String name, boolean fork, Owner owner) {

    record Owner(String login) {}
}
