package com.tplink.apps.feature.nat.ipmacbinding.viewmodel;

import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingListInfo;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import y5.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ly5/a;", "ipMacBindingStatus", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingListInfo;", "kotlin.jvm.PlatformType", "a", "(Ly5/a;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class IpMacBindingViewModel$requestIpMacBindingData$1 extends Lambda implements l<a, e0<? extends IpMacBindingListInfo>> {
    final /* synthetic */ IpMacBindingViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IpMacBindingViewModel$requestIpMacBindingData$1(IpMacBindingViewModel ipMacBindingViewModel) {
        super(1);
        this.this$0 = ipMacBindingViewModel;
    }

    /* renamed from: a */
    public final e0<? extends IpMacBindingListInfo> invoke(@NotNull a aVar) {
        f0.p(aVar, "ipMacBindingStatus");
        return aVar.d() ? this.this$0.f32672c.j() : z.just(new IpMacBindingListInfo((Integer) null, (List) null, 3, (u) null));
    }
}
