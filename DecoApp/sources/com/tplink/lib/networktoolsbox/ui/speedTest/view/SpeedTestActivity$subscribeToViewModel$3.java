package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.graphics.drawable.Drawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.lib.networktoolsbox.c;
import e.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class SpeedTestActivity$subscribeToViewModel$3 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ SpeedTestActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestActivity$subscribeToViewModel$3(SpeedTestActivity speedTestActivity) {
        super(1);
        this.this$0 = speedTestActivity;
    }

    public final void a(Boolean bool) {
        int i10;
        SpeedTestActivity speedTestActivity;
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            speedTestActivity = this.this$0;
            i10 = c.h.tools_connected;
        } else {
            speedTestActivity = this.this$0;
            i10 = c.h.tools_not_connected;
        }
        Drawable b10 = a.b(speedTestActivity, i10);
        int i11 = 0;
        if (b10 != null) {
            b10.setBounds(0, 0, b10.getMinimumWidth(), b10.getMinimumHeight());
        }
        SpeedTestActivity.g3(this.this$0).H.setText(this.this$0.t3().getWifiName());
        SpeedTestActivity.g3(this.this$0).H.setCompoundDrawables(b10, (Drawable) null, (Drawable) null, (Drawable) null);
        ConstraintLayout constraintLayout = SpeedTestActivity.g3(this.this$0).f66635j;
        if (bool.booleanValue()) {
            i11 = 8;
        }
        constraintLayout.setVisibility(i11);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
