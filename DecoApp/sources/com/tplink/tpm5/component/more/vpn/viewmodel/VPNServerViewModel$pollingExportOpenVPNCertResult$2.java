package com.tplink.tpm5.component.more.vpn.viewmodel;

import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0012\u0012\u0002\b\u0003 \u0004*\b\u0012\u0002\b\u0003\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/reactivex/z;", "", "anyObservable", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "b", "(Lio/reactivex/z;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class VPNServerViewModel$pollingExportOpenVPNCertResult$2 extends Lambda implements l<z<Object>, e0<?>> {

    /* renamed from: a  reason: collision with root package name */
    public static final VPNServerViewModel$pollingExportOpenVPNCertResult$2 f70156a = new VPNServerViewModel$pollingExportOpenVPNCertResult$2();

    VPNServerViewModel$pollingExportOpenVPNCertResult$2() {
        super(1);
    }

    /* access modifiers changed from: private */
    public static final e0 c(Object obj) {
        f0.p(obj, "it");
        return z.timer(3, TimeUnit.SECONDS);
    }

    /* renamed from: b */
    public final e0<?> invoke(@NotNull z<Object> zVar) {
        f0.p(zVar, "anyObservable");
        return zVar.flatMap(new k4());
    }
}
