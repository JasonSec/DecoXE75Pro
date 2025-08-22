package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.view.View;
import androidx.core.view.accessibility.f0;
import com.tplink.design.util.accessibility.g;
import gm.p;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "Landroidx/core/view/accessibility/f0;", "info", "Lkotlin/d1;", "a", "(Landroid/view/View;Landroidx/core/view/accessibility/f0;)V"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$initView$1 extends Lambda implements p<View, f0, d1> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$initView$1(WirelessExamineActivity wirelessExamineActivity) {
        super(2);
        this.this$0 = wirelessExamineActivity;
    }

    public final void a(@NotNull View view, @NotNull f0 f0Var) {
        kotlin.jvm.internal.f0.p(view, "<anonymous parameter 0>");
        kotlin.jvm.internal.f0.p(f0Var, "info");
        f0Var.O1(g.u(new String[]{WirelessExamineActivity.C3(this.this$0).f66766ed.getText().toString(), WirelessExamineActivity.C3(this.this$0).f66819z.getText().toString()}, (Boolean) null, 2, (Object) null));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((View) obj, (f0) obj2);
        return d1.f92397a;
    }
}
