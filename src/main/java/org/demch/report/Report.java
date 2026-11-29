package org.demch.report;

import org.demch.store.UserData;

public interface Report {
    void build(UserData userData);
}
