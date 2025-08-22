package org.junit.runner;

import org.junit.runner.notification.a;

public abstract class g implements b {
    public abstract void c(a aVar);

    public int d() {
        return getDescription().testCount();
    }

    public abstract Description getDescription();
}
