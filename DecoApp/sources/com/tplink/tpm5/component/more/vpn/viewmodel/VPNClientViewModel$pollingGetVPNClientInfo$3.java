package com.tplink.tpm5.component.more.vpn.viewmodel;

import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0012\u0012\u0002\b\u0003 \u0002*\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/reactivex/z;", "", "kotlin.jvm.PlatformType", "it", "Lio/reactivex/e0;", "b", "(Lio/reactivex/z;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class VPNClientViewModel$pollingGetVPNClientInfo$3 extends Lambda implements l<z<Object>, e0<?>> {
    final /* synthetic */ long $delay;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNClientViewModel$pollingGetVPNClientInfo$3(long j10) {
        super(1);
        this.$delay = j10;
    }

    /* access modifiers changed from: private */
    public static final e0 c(long j10, Object obj) {
        f0.p(obj, "it");
        return z.timer(5 - j10, TimeUnit.SECONDS);
    }

    /* renamed from: b */
    public final e0<?> invoke(@NotNull z<Object> zVar) {
        f0.p(zVar, "it");
        return zVar.flatMap(new p2(this.$delay));
    }
}
