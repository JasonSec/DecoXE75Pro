package com.tplink.apps.network.tmp;

import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"P", "T", "Lio/reactivex/disposables/b;", "disposable", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AppClient$preHandleAppRequest$1$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ AppRequestPreHandler<T> $preHandler;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppClient$preHandleAppRequest$1$1(AppRequestPreHandler<T> appRequestPreHandler) {
        super(1);
        this.$preHandler = appRequestPreHandler;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull b bVar) {
        f0.p(bVar, "disposable");
        this.$preHandler.i(bVar);
    }
}
