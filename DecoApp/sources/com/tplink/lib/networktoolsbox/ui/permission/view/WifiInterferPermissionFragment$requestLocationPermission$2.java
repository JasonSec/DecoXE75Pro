package com.tplink.lib.networktoolsbox.ui.permission.view;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.github.florent37.runtimepermission.c;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/github/florent37/runtimepermission/c;", "it", "Lkotlin/d1;", "a", "(Lcom/github/florent37/runtimepermission/c;)V"}, k = 3, mv = {1, 7, 1})
final class WifiInterferPermissionFragment$requestLocationPermission$2 extends Lambda implements l<c, d1> {
    final /* synthetic */ a<d1> $errorBlock;
    final /* synthetic */ boolean $shouldShowDialog;
    final /* synthetic */ WifiInterferPermissionFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferPermissionFragment$requestLocationPermission$2(WifiInterferPermissionFragment wifiInterferPermissionFragment, boolean z10, a<d1> aVar) {
        super(1);
        this.this$0 = wifiInterferPermissionFragment;
        this.$shouldShowDialog = z10;
        this.$errorBlock = aVar;
    }

    public final void a(@Nullable c cVar) {
        boolean shouldShowRequestPermissionRationale = this.this$0.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION");
        if (this.$shouldShowDialog || shouldShowRequestPermissionRationale) {
            a<d1> aVar = this.$errorBlock;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        FragmentActivity activity = this.this$0.getActivity();
        intent.setData(Uri.fromParts("package", activity != null ? activity.getPackageName() : null, (String) null));
        this.this$0.startActivity(intent);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((c) obj);
        return d1.f92397a;
    }
}
