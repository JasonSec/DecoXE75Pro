package com.tplink.apps.feature.qos.dpi.view;

import androidx.navigation.fragment.f;
import com.tplink.apps.feature.qos.dpi.adapter.DpiSceneIconAdapter;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosSceneInfoFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DpiQosSceneInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSceneInfoFragment$subscribeViewModel$1(DpiQosSceneInfoFragment dpiQosSceneInfoFragment) {
        super(1);
        this.this$0 = dpiQosSceneInfoFragment;
    }

    public final void a(Boolean bool) {
        DpiQosCreateViewModel C1 = this.this$0.I1();
        String text = DpiQosSceneInfoFragment.E1(this.this$0).f48526h.getText();
        DpiSceneIconAdapter D1 = this.this$0.f38509q;
        if (D1 == null) {
            f0.S("mIconAdapter");
            D1 = null;
        }
        DpiQosCreateViewModel.O(C1, (String) null, text, D1.h(), this.this$0.H1().Q(), this.this$0.H1().P(), this.this$0.H1().R(), this.this$0.H1().S(), 1, (Object) null);
        this.this$0.f38510r = true;
        if (f.a(this.this$0).y(c.C0337c.fragment_qos_scene_select) != null) {
            f.a(this.this$0).V(c.C0337c.action_fragmentSceneInformation_to_fragmentSceneSelect);
        } else {
            f.a(this.this$0).t0(c.C0337c.fragment_select_category, false);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
