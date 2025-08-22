package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.f;
import io.reactivex.g;

public final class q extends a {

    /* renamed from: a  reason: collision with root package name */
    final g f88140a;

    /* renamed from: b  reason: collision with root package name */
    final f f88141b;

    public q(g gVar, f fVar) {
        this.f88140a = gVar;
        this.f88141b = fVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        try {
            this.f88140a.e(this.f88141b.a(dVar));
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(th2);
        }
    }
}
