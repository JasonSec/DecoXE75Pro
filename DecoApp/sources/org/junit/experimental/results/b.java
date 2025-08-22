package org.junit.experimental.results;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.internal.h;
import org.junit.runner.Result;
import org.junit.runner.e;
import org.junit.runner.f;
import org.junit.runner.notification.Failure;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private Result f103258a;

    public b(List<Failure> list) {
        this(new a(list).a());
    }

    private b(Result result) {
        this.f103258a = result;
    }

    public static b b(Class<?> cls) {
        return c(f.a(cls));
    }

    public static b c(f fVar) {
        return new b(new e().h(fVar));
    }

    public int a() {
        return this.f103258a.getFailures().size();
    }

    public String toString() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new h(new PrintStream(byteArrayOutputStream)).e(this.f103258a);
        return byteArrayOutputStream.toString();
    }
}
