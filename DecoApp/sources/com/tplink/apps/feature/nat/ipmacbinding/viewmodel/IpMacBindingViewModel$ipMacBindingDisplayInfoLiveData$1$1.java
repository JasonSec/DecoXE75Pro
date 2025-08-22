package com.tplink.apps.feature.nat.ipmacbinding.viewmodel;

import androidx.lifecycle.d0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpresourceupdate.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import y5.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Ly5/a;", "resource", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class IpMacBindingViewModel$ipMacBindingDisplayInfoLiveData$1$1 extends Lambda implements l<k<a>, d1> {
    final /* synthetic */ d0<b8.a> $this_apply;
    final /* synthetic */ IpMacBindingViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IpMacBindingViewModel$ipMacBindingDisplayInfoLiveData$1$1(IpMacBindingViewModel ipMacBindingViewModel, d0<b8.a> d0Var) {
        super(1);
        this.this$0 = ipMacBindingViewModel;
        this.$this_apply = d0Var;
    }

    public final void a(@NotNull k<a> kVar) {
        f0.p(kVar, b.f79972i);
        this.this$0.f32680k.q(kVar.h());
        b8.a n10 = this.this$0.f32680k;
        a c10 = kVar.c();
        boolean z10 = false;
        if (c10 != null && c10.d()) {
            z10 = true;
        }
        n10.n(z10);
        this.$this_apply.n(this.this$0.f32680k);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
