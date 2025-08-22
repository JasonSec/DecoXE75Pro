package com.tplink.tpm5.component.smart.client.repository;

import android.text.TextUtils;
import ck.a;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lck/a;", "cacheBean", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Lck/a;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class MeshMatterRepository$requestPairingCode$2 extends Lambda implements l<a, e0<? extends a>> {
    final /* synthetic */ long $iotNodeId;
    final /* synthetic */ MeshMatterRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshMatterRepository$requestPairingCode$2(long j10, MeshMatterRepository meshMatterRepository) {
        super(1);
        this.$iotNodeId = j10;
        this.this$0 = meshMatterRepository;
    }

    /* renamed from: a */
    public final e0<? extends a> invoke(@NotNull a aVar) {
        f0.p(aVar, "cacheBean");
        Long a10 = aVar.a();
        long j10 = this.$iotNodeId;
        if (a10 != null && a10.longValue() == j10 && !TextUtils.isEmpty(aVar.b()) && !TextUtils.isEmpty(aVar.c())) {
            td.a.l(this.this$0.f79054a, "requestPairingCode cache valid");
            return z.just(aVar);
        }
        td.a.l(this.this$0.f79054a, "requestPairingCode cache invalid");
        return this.this$0.E(this.$iotNodeId);
    }
}
