package com.tplink.apps.feature.qos.dpi.view;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import com.tplink.apps.feature.qos.dpi.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/navigation/NavController;", "a", "()Landroidx/navigation/NavController;"}, k = 3, mv = {1, 7, 1})
final class DpiQosInitContainerFragment$navController$2 extends Lambda implements a<NavController> {
    final /* synthetic */ DpiQosInitContainerFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosInitContainerFragment$navController$2(DpiQosInitContainerFragment dpiQosInitContainerFragment) {
        super(0);
        this.this$0 = dpiQosInitContainerFragment;
    }

    @NotNull
    /* renamed from: a */
    public final NavController invoke() {
        Fragment r02 = this.this$0.getChildFragmentManager().r0(c.C0337c.qos_fragment_container);
        f0.n(r02, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        return ((NavHostFragment) r02).g0();
    }
}
