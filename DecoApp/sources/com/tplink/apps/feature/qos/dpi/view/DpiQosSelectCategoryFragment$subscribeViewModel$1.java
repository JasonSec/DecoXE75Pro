package com.tplink.apps.feature.qos.dpi.view;

import androidx.navigation.fragment.f;
import com.tplink.apps.feature.qos.dpi.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosSelectCategoryFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DpiQosSelectCategoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSelectCategoryFragment$subscribeViewModel$1(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment) {
        super(1);
        this.this$0 = dpiQosSelectCategoryFragment;
    }

    public final void a(Boolean bool) {
        if (f.a(this.this$0).y(c.C0337c.fragment_qos_information) != null) {
            f.a(this.this$0).V(c.C0337c.action_fragmentAppCategory_to_fragmentSceneInformation);
        } else {
            this.this$0.b2().a0().n(Boolean.TRUE);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
