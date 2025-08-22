package lp;

import java.util.Comparator;
import org.junit.runner.Description;
import org.junit.runner.f;
import org.junit.runner.g;
import org.junit.runner.manipulation.d;

public class c extends f {

    /* renamed from: a  reason: collision with root package name */
    private final f f98787a;

    /* renamed from: b  reason: collision with root package name */
    private final Comparator<Description> f98788b;

    public c(f fVar, Comparator<Description> comparator) {
        this.f98787a = fVar;
        this.f98788b = comparator;
    }

    public g h() {
        g h10 = this.f98787a.h();
        new d(this.f98788b).a(h10);
        return h10;
    }
}
