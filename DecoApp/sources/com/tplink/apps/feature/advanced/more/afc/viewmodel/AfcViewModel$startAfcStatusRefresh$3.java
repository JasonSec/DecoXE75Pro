package com.tplink.apps.feature.advanced.more.afc.viewmodel;

import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0012\u0012\u0002\b\u0003 \u0002*\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/reactivex/z;", "", "kotlin.jvm.PlatformType", "throwableObservable", "Lio/reactivex/e0;", "b", "(Lio/reactivex/z;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AfcViewModel$startAfcStatusRefresh$3 extends Lambda implements l<z<Throwable>, e0<?>> {

    /* renamed from: a  reason: collision with root package name */
    public static final AfcViewModel$startAfcStatusRefresh$3 f29941a = new AfcViewModel$startAfcStatusRefresh$3();

    AfcViewModel$startAfcStatusRefresh$3() {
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
        return zVar.flatMap(new n(AnonymousClass1.f29942a));
    }
}
