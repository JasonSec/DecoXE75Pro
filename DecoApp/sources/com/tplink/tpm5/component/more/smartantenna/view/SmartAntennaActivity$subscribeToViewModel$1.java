package com.tplink.tpm5.component.more.smartantenna.view;

import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.component.more.smartantenna.repository.bo.CoverageTypeBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/tpm5/component/more/smartantenna/repository/bo/CoverageTypeBean;", "resources", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class SmartAntennaActivity$subscribeToViewModel$1 extends Lambda implements l<k<CoverageTypeBean>, d1> {
    final /* synthetic */ SmartAntennaActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SmartAntennaActivity$subscribeToViewModel$1(SmartAntennaActivity smartAntennaActivity) {
        super(1);
        this.this$0 = smartAntennaActivity;
    }

    public final void a(@Nullable k<CoverageTypeBean> kVar) {
        if (!this.this$0.W && kVar != null && kVar.c() != null) {
            SmartAntennaActivity smartAntennaActivity = this.this$0;
            CoverageTypeBean c10 = kVar.c();
            f0.n(c10, "null cannot be cast to non-null type com.tplink.tpm5.component.more.smartantenna.repository.bo.CoverageTypeBean");
            smartAntennaActivity.x2(c10.getCoverageType());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
