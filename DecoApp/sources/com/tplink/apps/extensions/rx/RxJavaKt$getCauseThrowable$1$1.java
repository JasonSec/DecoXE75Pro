package com.tplink.apps.extensions.rx;

import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0012\u0012\u0002\b\u0003 \u0005*\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lio/reactivex/z;", "", "throwableObservable", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "b", "(Lio/reactivex/z;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class RxJavaKt$getCauseThrowable$1$1 extends Lambda implements l<z<Throwable>, e0<?>> {

    /* renamed from: a  reason: collision with root package name */
    public static final RxJavaKt$getCauseThrowable$1$1 f29759a = new RxJavaKt$getCauseThrowable$1$1();

    RxJavaKt$getCauseThrowable$1$1() {
        super(1);
    }

    /* access modifiers changed from: private */
    public static final e0 c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<?> invoke(@NotNull z<Throwable> zVar) {
        f0.p(zVar, "throwableObservable");
        return zVar.flatMap(new i(AnonymousClass1.f29760a));
    }
}
