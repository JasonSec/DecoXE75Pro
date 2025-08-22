package com.tplink.apps.feature.security.norton.viewmodel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tplink.apps.feature.security.norton.utils.PortScanUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel$startConnectivityListener$1", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lkotlin/d1;", "onReceive", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerViewModel$startConnectivityListener$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ PortCheckerViewModel f39949a;

    PortCheckerViewModel$startConnectivityListener$1(PortCheckerViewModel portCheckerViewModel) {
        this.f39949a = portCheckerViewModel;
    }

    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        f0.p(context, "context");
        f0.p(intent, "intent");
        if (!f0.g("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
            return;
        }
        if (this.f39949a.f39933m) {
            this.f39949a.f39933m = false;
            return;
        }
        PortScanUtil.f39734a.j();
        this.f39949a.M().n(Boolean.TRUE);
    }
}
