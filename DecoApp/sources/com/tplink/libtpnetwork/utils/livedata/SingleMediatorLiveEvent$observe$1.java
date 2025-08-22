package com.tplink.libtpnetwork.utils.livedata;

import androidx.lifecycle.g0;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "kotlin.jvm.PlatformType", "t", "Lkotlin/d1;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 7, 1})
final class SingleMediatorLiveEvent$observe$1 extends Lambda implements l<T, d1> {
    final /* synthetic */ g0<? super T> $observer;
    final /* synthetic */ SingleMediatorLiveEvent<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SingleMediatorLiveEvent$observe$1(SingleMediatorLiveEvent<T> singleMediatorLiveEvent, g0<? super T> g0Var) {
        super(1);
        this.this$0 = singleMediatorLiveEvent;
        this.$observer = g0Var;
    }

    public final void a(T t10) {
        if (this.this$0.f57010n.compareAndSet(true, false)) {
            this.$observer.a(t10);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(obj);
        return d1.f92397a;
    }
}
