package org.junit.experimental.results;

import java.util.List;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

class a {

    /* renamed from: a  reason: collision with root package name */
    private final List<Failure> f103257a;

    public a(List<Failure> list) {
        this.f103257a = list;
    }

    public Result a() {
        Result result = new Result();
        RunListener createListener = result.createListener();
        for (Failure b10 : this.f103257a) {
            try {
                createListener.b(b10);
            } catch (Exception unused) {
                throw new RuntimeException("I can't believe this happened");
            }
        }
        return result;
    }
}
