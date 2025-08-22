package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.graphics.drawable.Drawable;
import gm.l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002 \u0003*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Pair;", "", "Landroid/graphics/drawable/Drawable;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lkotlin/Pair;)V"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$subscribeViewData$1 extends Lambda implements l<Pair<? extends String, ? extends Drawable>, d1> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$subscribeViewData$1(WirelessExamineActivity wirelessExamineActivity) {
        super(1);
        this.this$0 = wirelessExamineActivity;
    }

    public final void a(Pair<String, ? extends Drawable> pair) {
        WirelessExamineActivity.C3(this.this$0).f66813x2.setText(pair.getFirst());
        this.this$0.V3().setSignalContent(pair.getFirst());
        WirelessExamineActivity.C3(this.this$0).f66817y2.setImageDrawable((Drawable) pair.getSecond());
        this.this$0.V3().getSignalComplete().q(Boolean.TRUE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Pair) obj);
        return d1.f92397a;
    }
}
