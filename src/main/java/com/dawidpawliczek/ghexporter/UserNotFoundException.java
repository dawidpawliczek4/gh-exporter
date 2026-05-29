package com.dawidpawliczek.ghexporter;

class UserNotFoundException extends RuntimeException {

    UserNotFoundException(String username) {
        super("GitHub user '" + username + "' was not found");
    }
}
