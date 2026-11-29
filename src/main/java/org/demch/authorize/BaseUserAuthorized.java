package org.demch.authorize;

public class BaseUserAuthorized {
    final String login;
    final String pass;

    public BaseUserAuthorized(String login, String pass) {
        this.login = login;
        this.pass = pass;
    }
}
