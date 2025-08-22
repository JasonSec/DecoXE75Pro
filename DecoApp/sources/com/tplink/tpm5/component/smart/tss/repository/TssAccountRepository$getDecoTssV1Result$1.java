package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import yf.a;
import yf.b;
import yf.e;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/tpm5/component/quicksetup/repository/bo/DeviceTssBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class TssAccountRepository$getDecoTssV1Result$1 extends Lambda implements l<List<DeviceTssBean>, d1> {
    final /* synthetic */ c $meshNetworkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TssAccountRepository$getDecoTssV1Result$1(c cVar) {
        super(1);
        this.$meshNetworkContext = cVar;
    }

    public final void a(List<DeviceTssBean> list) {
        if (!(this.$meshNetworkContext.e9() && f0.g("band24_off", this.$meshNetworkContext.J0()))) {
            f0.o(list, "it");
            if (!list.isEmpty()) {
                y.k0(list);
                b.m().n(new a(e.C, list), e.f68375e0);
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
