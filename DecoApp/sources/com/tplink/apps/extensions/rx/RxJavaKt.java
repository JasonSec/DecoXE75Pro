package com.tplink.apps.extensions.rx;

import gm.l;
import io.reactivex.e0;
import io.reactivex.f0;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¨\u0006\u0003"}, d2 = {"T", "Lio/reactivex/f0;", "c", "extensions_release"}, k = 2, mv = {1, 7, 1})
public final class RxJavaKt {
    @NotNull
    public static final <T> f0<T, T> c() {
        return new g();
    }

    /* access modifiers changed from: private */
    public static final e0 d(z zVar) {
        kotlin.jvm.internal.f0.p(zVar, "upstream");
        return zVar.retryWhen(new h(RxJavaKt$getCauseThrowable$1$1.f29759a));
    }

    /* access modifiers changed from: private */
    public static final e0 e(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }
}
