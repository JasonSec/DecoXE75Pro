package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import org.reactivestreams.q;

final class SubscriptionDisposable extends ReferenceDisposable<q> {
    private static final long serialVersionUID = -707001650852963139L;

    SubscriptionDisposable(q qVar) {
        super(qVar);
    }

    /* access modifiers changed from: protected */
    /* renamed from: b */
    public void a(@NonNull q qVar) {
        qVar.cancel();
    }
}
