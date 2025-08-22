package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.data.iot.client.util.b;
import com.tplink.apps.data.iot.onboarding.model.f;
import com.tplink.apps.extensions.resource.k;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003 \u0005* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "it", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/apps/data/iot/onboarding/model/f;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$notifyCompleteCommand$1 extends Lambda implements l<Boolean, e0<? extends k<f>>> {
    final /* synthetic */ long $iotNodeId;
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$notifyCompleteCommand$1(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository, long j10) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
        this.$iotNodeId = j10;
    }

    /* renamed from: a */
    public final e0<? extends k<f>> invoke(@NotNull Boolean bool) {
        f0.p(bool, "it");
        a.e(AbstractIoTMatterConnectRepository.f28467n, "notify deco to send complete success, need loop query result now");
        AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository = this.this$0;
        String g10 = b.g(this.$iotNodeId);
        f0.o(g10, "toUnsignedString(iotNodeId)");
        return abstractIoTMatterConnectRepository.z0(g10, false);
    }
}
