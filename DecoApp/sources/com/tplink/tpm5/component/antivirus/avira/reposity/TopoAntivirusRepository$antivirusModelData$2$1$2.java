package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import com.tplink.apps.extensions.resource.k;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u000622\u0010\u0005\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001 \u0004*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/nbu/bean/billing/ProductGroupInfoBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$antivirusModelData$2$1$2 extends Lambda implements l<k<Map<String, ProductGroupInfoBean>>, d1> {
    final /* synthetic */ d0<AntivirusModel> $this_apply;
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$antivirusModelData$2$1$2(d0<AntivirusModel> d0Var, TopoAntivirusRepository topoAntivirusRepository) {
        super(1);
        this.$this_apply = d0Var;
        this.this$0 = topoAntivirusRepository;
    }

    public final void a(k<Map<String, ProductGroupInfoBean>> kVar) {
        f0 r32;
        Boolean valueOf;
        this.$this_apply.n(this.this$0.N());
        this.this$0.R3();
        if (this.this$0.f59703t.m7()) {
            r32 = this.this$0.F;
            valueOf = Boolean.FALSE;
        } else {
            Map c10 = kVar.c();
            ProductGroupInfoBean productGroupInfoBean = c10 != null ? (ProductGroupInfoBean) c10.get("HOMECARE_PRO") : null;
            if (this.this$0.b()) {
                this.this$0.F.n(Boolean.valueOf(productGroupInfoBean != null && productGroupInfoBean.getState() == 0));
                return;
            } else {
                r32 = this.this$0.F;
                valueOf = Boolean.valueOf(this.this$0.f59703t.T2());
            }
        }
        r32.n(valueOf);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
