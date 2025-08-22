package com.tplink.apps.feature.nat.ipmacbinding.viewmodel;

import androidx.lifecycle.d0;
import b8.a;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingListInfo;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpresourceupdate.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingListInfo;", "resource", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class IpMacBindingViewModel$ipMacBindingDisplayInfoLiveData$1$2 extends Lambda implements l<k<IpMacBindingListInfo>, d1> {
    final /* synthetic */ d0<a> $this_apply;
    final /* synthetic */ IpMacBindingViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IpMacBindingViewModel$ipMacBindingDisplayInfoLiveData$1$2(IpMacBindingViewModel ipMacBindingViewModel, d0<a> d0Var) {
        super(1);
        this.this$0 = ipMacBindingViewModel;
        this.$this_apply = d0Var;
    }

    public final void a(@NotNull k<IpMacBindingListInfo> kVar) {
        Integer maxRules;
        f0.p(kVar, b.f79972i);
        this.this$0.f32680k.o(kVar.h() && kVar.c() == null);
        IpMacBindingViewModel ipMacBindingViewModel = this.this$0;
        IpMacBindingListInfo c10 = kVar.c();
        ipMacBindingViewModel.f32675f = (c10 == null || (maxRules = c10.getMaxRules()) == null) ? 128 : maxRules.intValue();
        this.this$0.f32680k.p(Integer.valueOf(this.this$0.f32675f));
        a n10 = this.this$0.f32680k;
        IpMacBindingViewModel ipMacBindingViewModel2 = this.this$0;
        IpMacBindingListInfo c11 = kVar.c();
        n10.m(ipMacBindingViewModel2.e0(c11 != null ? c11.getList() : null));
        this.$this_apply.n(this.this$0.f32680k);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
