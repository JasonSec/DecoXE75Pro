package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.a;
import io.reactivex.j;
import io.reactivex.n;
import org.reactivestreams.p;

public final class o0<R, T> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final n<? extends R, ? super T> f88787c;

    public o0(j<T> jVar, n<? extends R, ? super T> nVar) {
        super(jVar);
        this.f88787c = nVar;
    }

    public void l6(p<? super R> pVar) {
        try {
            p<? super Object> a10 = this.f88787c.a(pVar);
            if (a10 != null) {
                this.f88548b.subscribe(a10);
                return;
            }
            throw new NullPointerException("Operator " + this.f88787c + " returned a null Subscriber");
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            a.b(th2);
            io.reactivex.plugins.a.Y(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }
}
