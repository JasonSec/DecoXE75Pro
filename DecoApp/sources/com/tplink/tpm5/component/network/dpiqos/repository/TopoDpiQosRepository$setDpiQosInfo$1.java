package com.tplink.tpm5.component.network.dpiqos.repository;

import com.tplink.apps.data.qos.dpi.model.d;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientListResult;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosModeInfo;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/network/dpiqos/repository/bo/DpiQosModeInfo;", "qosInfo", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "c", "(Lcom/tplink/tpm5/component/network/dpiqos/repository/bo/DpiQosModeInfo;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoDpiQosRepository$setDpiQosInfo$1 extends Lambda implements l<DpiQosModeInfo, e0<? extends DpiQosModeInfo>> {
    final /* synthetic */ d $params;
    final /* synthetic */ TopoDpiQosRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoDpiQosRepository$setDpiQosInfo$1(d dVar, TopoDpiQosRepository topoDpiQosRepository) {
        super(1);
        this.$params = dVar;
        this.this$0 = topoDpiQosRepository;
    }

    /* access modifiers changed from: private */
    public static final DpiQosModeInfo d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (DpiQosModeInfo) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final DpiQosModeInfo f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (DpiQosModeInfo) lVar.invoke(obj);
    }

    /* renamed from: c */
    public final e0<? extends DpiQosModeInfo> invoke(@NotNull final DpiQosModeInfo dpiQosModeInfo) {
        f0.p(dpiQosModeInfo, "qosInfo");
        return this.$params.d() ? this.this$0.Q().l0().map(new g(new l<ClientListResult, DpiQosModeInfo>() {
            /* renamed from: a */
            public final DpiQosModeInfo invoke(@NotNull ClientListResult clientListResult) {
                f0.p(clientListResult, "it");
                return dpiQosModeInfo;
            }
        })).onErrorReturn(new h(new l<Throwable, DpiQosModeInfo>() {
            /* renamed from: a */
            public final DpiQosModeInfo invoke(@NotNull Throwable th2) {
                f0.p(th2, "it");
                return dpiQosModeInfo;
            }
        })) : z.just(dpiQosModeInfo);
    }
}
