package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.libtpnetwork.mesh.context.c;
import gm.l;
import io.reactivex.e0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001ar\u00122\b\u0001\u0012.\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005 \u0007*\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00030\u0003 \u0007*8\u00122\b\u0001\u0012.\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005 \u0007*\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "<anonymous parameter 0>", "Lio/reactivex/e0;", "", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TssAccountRepository$getTssV2CloudOrLocalData$2 extends Lambda implements l<Throwable, e0<? extends Map<String, List<TssDeviceBean>>>> {
    final /* synthetic */ c $meshNetworkContext;
    final /* synthetic */ TssAccountRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TssAccountRepository$getTssV2CloudOrLocalData$2(TssAccountRepository tssAccountRepository, c cVar) {
        super(1);
        this.this$0 = tssAccountRepository;
        this.$meshNetworkContext = cVar;
    }

    /* renamed from: a */
    public final e0<? extends Map<String, List<TssDeviceBean>>> invoke(@NotNull Throwable th2) {
        f0.p(th2, "<anonymous parameter 0>");
        return this.this$0.K2(this.$meshNetworkContext).c();
    }
}
