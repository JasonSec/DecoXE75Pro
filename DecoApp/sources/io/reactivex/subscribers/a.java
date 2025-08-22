package io.reactivex.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.f;
import io.reactivex.o;
import org.reactivestreams.q;

public abstract class a<T> implements o<T> {

    /* renamed from: a  reason: collision with root package name */
    q f90587a;

    /* access modifiers changed from: protected */
    public final void a() {
        q qVar = this.f90587a;
        this.f90587a = SubscriptionHelper.CANCELLED;
        qVar.cancel();
    }

    /* access modifiers changed from: protected */
    public void b() {
        c(Long.MAX_VALUE);
    }

    /* access modifiers changed from: protected */
    public final void c(long j10) {
        q qVar = this.f90587a;
        if (qVar != null) {
            qVar.request(j10);
        }
    }

    public final void onSubscribe(q qVar) {
        if (f.f(this.f90587a, qVar, getClass())) {
            this.f90587a = qVar;
            b();
        }
    }
}
