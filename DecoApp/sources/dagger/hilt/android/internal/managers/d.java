package dagger.hilt.android.internal.managers;

import dl.b;

public final class d implements b<Object> {

    /* renamed from: a  reason: collision with root package name */
    private volatile Object f80243a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f80244b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final f f80245c;

    public d(f fVar) {
        this.f80245c = fVar;
    }

    public Object Q() {
        if (this.f80243a == null) {
            synchronized (this.f80244b) {
                if (this.f80243a == null) {
                    this.f80243a = this.f80245c.get();
                }
            }
        }
        return this.f80243a;
    }
}
