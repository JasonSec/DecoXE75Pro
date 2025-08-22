package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.data.qos.dpi.model.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/b;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/qos/dpi/model/b;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosOverviewFragment$subscribeViewModel$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ DpiQosOverviewFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosOverviewFragment$subscribeViewModel$1(DpiQosOverviewFragment dpiQosOverviewFragment) {
        super(1);
        this.this$0 = dpiQosOverviewFragment;
    }

    public final void a(@Nullable b bVar) {
        if (bVar == null) {
            DpiQosOverviewFragment.P1(this.this$0).S.n0();
        } else {
            DpiQosOverviewFragment.P1(this.this$0).S.w();
        }
        this.this$0.x2();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((b) obj);
        return d1.f92397a;
    }
}
