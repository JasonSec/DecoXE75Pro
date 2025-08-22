package com.tplink.lib.networktoolsbox.ui.speedTest;

import android.widget.ImageView;
import com.tplink.lib.networktoolsbox.ui.speedTest.SpeedDashboardHelper;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "b", "(Ljava/lang/Float;)V"}, k = 3, mv = {1, 7, 1})
final class SpeedDashboardHelper$Companion$connectPointerWithData$1 extends Lambda implements l<Float, d1> {
    final /* synthetic */ ImageView $pointer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedDashboardHelper$Companion$connectPointerWithData$1(ImageView imageView) {
        super(1);
        this.$pointer = imageView;
    }

    /* access modifiers changed from: private */
    public static final void c(ImageView imageView, float f10) {
        f0.p(imageView, "$pointer");
        imageView.setPivotX((float) imageView.getWidth());
        imageView.setPivotY(0.0f);
        imageView.animate().rotation(f10);
    }

    public final void b(Float f10) {
        SpeedDashboardHelper.Companion companion = SpeedDashboardHelper.f54634a;
        f0.o(f10, "it");
        float b10 = companion.e(f10.floatValue());
        ImageView imageView = this.$pointer;
        imageView.post(new b(imageView, b10));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Float) obj);
        return d1.f92397a;
    }
}
