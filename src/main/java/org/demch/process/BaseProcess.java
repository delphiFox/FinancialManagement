package org.demch.process;

import org.demch.store.UserData;

import java.util.Scanner;

public class BaseProcess {
    final UserData userData;
    final Scanner sc;

    public BaseProcess(UserData userData, Scanner sc) {
        this.userData = userData;
        this.sc = sc;
    }
}
