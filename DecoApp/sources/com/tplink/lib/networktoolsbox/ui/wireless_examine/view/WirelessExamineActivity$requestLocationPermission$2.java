package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import com.github.florent37.runtimepermission.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/github/florent37/runtimepermission/c;", "it", "Lkotlin/d1;", "a", "(Lcom/github/florent37/runtimepermission/c;)V"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$requestLocationPermission$2 extends Lambda implements l<c, d1> {
    final /* synthetic */ boolean $shouldShowDialog;
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$requestLocationPermission$2(WirelessExamineActivity wirelessExamineActivity, boolean z10) {
        super(1);
        this.this$0 = wirelessExamineActivity;
        this.$shouldShowDialog = z10;
    }

    public final void a(@NotNull c cVar) {
        f0.p(cVar, "it");
        boolean shouldShowRequestPermissionRationale = this.this$0.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION");
        if (!this.$shouldShowDialog && !shouldShowRequestPermissionRationale) {
            this.this$0.X3();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((c) obj);
        return d1.f92397a;
    }
}
