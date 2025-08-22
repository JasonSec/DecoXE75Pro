package lp;

import org.junit.runner.f;
import org.junit.runner.g;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.a;

public final class b extends f {

    /* renamed from: a  reason: collision with root package name */
    private final f f98785a;

    /* renamed from: b  reason: collision with root package name */
    private final a f98786b;

    public b(f fVar, a aVar) {
        this.f98785a = fVar;
        this.f98786b = aVar;
    }

    public g h() {
        try {
            g h10 = this.f98785a.h();
            this.f98786b.a(h10);
            return h10;
        } catch (NoTestsRemainException unused) {
            return new org.junit.internal.runners.b(a.class, new Exception(String.format("No tests found matching %s from %s", new Object[]{this.f98786b.b(), this.f98785a.toString()})));
        }
    }
}
