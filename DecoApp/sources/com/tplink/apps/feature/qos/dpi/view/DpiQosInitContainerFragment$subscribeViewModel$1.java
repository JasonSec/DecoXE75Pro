package com.tplink.apps.feature.qos.dpi.view;

import androidx.navigation.NavDestination;
import com.tplink.apps.design.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosInitContainerFragment$subscribeViewModel$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ DpiQosInitContainerFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosInitContainerFragment$subscribeViewModel$1(DpiQosInitContainerFragment dpiQosInitContainerFragment) {
        super(1);
        this.this$0 = dpiQosInitContainerFragment;
    }

    public final void a(@Nullable Integer num) {
        DpiQosInitContainerFragment dpiQosInitContainerFragment;
        int i10;
        NavDestination I = this.this$0.g0().I();
        boolean z10 = false;
        if (I != null && I.w() == this.this$0.g0().K().r0()) {
            z10 = true;
        }
        if (z10) {
            this.this$0.u2(Integer.valueOf(c.f.mp_svg_nav_cross));
            dpiQosInitContainerFragment = this.this$0;
            i10 = c.k.common_close;
        } else {
            this.this$0.u2(num);
            dpiQosInitContainerFragment = this.this$0;
            i10 = c.k.talkback_back;
        }
        dpiQosInitContainerFragment.q2(Integer.valueOf(i10));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
