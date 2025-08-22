package lp;

import org.junit.runner.f;
import org.junit.runner.g;

public class a extends f {

    /* renamed from: a  reason: collision with root package name */
    private final Object f98781a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f98782b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f98783c;

    /* renamed from: d  reason: collision with root package name */
    private volatile g f98784d;

    public a(Class<?> cls) {
        this(cls, true);
    }

    public a(Class<?> cls, boolean z10) {
        this.f98781a = new Object();
        this.f98782b = cls;
        this.f98783c = z10;
    }

    public g h() {
        if (this.f98784d == null) {
            synchronized (this.f98781a) {
                if (this.f98784d == null) {
                    this.f98784d = new org.junit.internal.builders.a(this.f98783c).g(this.f98782b);
                }
            }
        }
        return this.f98784d;
    }
}
