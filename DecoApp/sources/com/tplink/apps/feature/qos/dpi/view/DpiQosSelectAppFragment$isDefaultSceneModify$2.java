package com.tplink.apps.feature.qos.dpi.view;

import androidx.navigation.NavDestination;
import androidx.navigation.fragment.f;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class DpiQosSelectAppFragment$isDefaultSceneModify$2 extends Lambda implements a<Boolean> {
    final /* synthetic */ DpiQosSelectAppFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSelectAppFragment$isDefaultSceneModify$2(DpiQosSelectAppFragment dpiQosSelectAppFragment) {
        super(0);
        this.this$0 = dpiQosSelectAppFragment;
    }

    @NotNull
    public final Boolean invoke() {
        NavDestination I = f.a(this.this$0).I();
        boolean z10 = false;
        if (I != null && I.w() == f.a(this.this$0).K().r0()) {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }
}
