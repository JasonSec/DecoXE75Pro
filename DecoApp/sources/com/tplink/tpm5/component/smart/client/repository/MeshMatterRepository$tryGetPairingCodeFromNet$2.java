package com.tplink.tpm5.component.smart.client.repository;

import ck.a;
import com.tplink.apps.network.matter.exception.MatterActionException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00010\u0001 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lck/a;", "pairingCodes", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class MeshMatterRepository$tryGetPairingCodeFromNet$2 extends Lambda implements l<List<? extends a>, e0<? extends a>> {
    final /* synthetic */ long $nodeId;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshMatterRepository$tryGetPairingCodeFromNet$2(long j10) {
        super(1);
        this.$nodeId = j10;
    }

    /* renamed from: a */
    public final e0<? extends a> invoke(@NotNull List<? extends a> list) {
        f0.p(list, "pairingCodes");
        if (!list.isEmpty()) {
            for (a aVar : list) {
                Long a10 = aVar.a();
                long j10 = this.$nodeId;
                if (a10 != null && a10.longValue() == j10) {
                    return z.just(aVar);
                }
            }
        }
        return z.error((Throwable) new MatterActionException(1014, "No available pairing code"));
    }
}
