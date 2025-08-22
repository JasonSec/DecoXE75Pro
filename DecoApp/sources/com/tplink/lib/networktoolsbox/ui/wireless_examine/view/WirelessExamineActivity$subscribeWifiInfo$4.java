package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.appbar.AppBarLayout;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$subscribeWifiInfo$4 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$subscribeWifiInfo$4(WirelessExamineActivity wirelessExamineActivity) {
        super(1);
        this.this$0 = wirelessExamineActivity;
    }

    public final void a(Boolean bool) {
        View childAt = WirelessExamineActivity.C3(this.this$0).f66758b.getChildAt(0);
        f0.o(childAt, "viewBinding.appbar.getChildAt(0)");
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        if (!bool.booleanValue()) {
            layoutParams2.h(19);
        } else {
            layoutParams2.h(0);
        }
        childAt.setLayoutParams(layoutParams2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
