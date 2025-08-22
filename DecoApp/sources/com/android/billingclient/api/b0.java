package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzf;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;

final class b0 extends zzf {

    /* renamed from: a  reason: collision with root package name */
    final WeakReference f18215a;

    /* renamed from: b  reason: collision with root package name */
    final ResultReceiver f18216b;

    /* synthetic */ b0(WeakReference weakReference, ResultReceiver resultReceiver, a0 a0Var) {
        this.f18215a = weakReference;
        this.f18216b = resultReceiver;
    }

    public final void zza(Bundle bundle) throws RemoteException {
        ResultReceiver resultReceiver = this.f18216b;
        if (resultReceiver == null) {
            zzb.zzj("BillingClient", "Unable to send result for in-app messaging");
        } else if (bundle == null) {
            resultReceiver.send(0, (Bundle) null);
        } else {
            Activity activity = (Activity) this.f18215a.get();
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("KEY_LAUNCH_INTENT");
            if (activity == null || pendingIntent == null) {
                this.f18216b.send(0, (Bundle) null);
                zzb.zzj("BillingClient", "Unable to launch intent for in-app messaging");
                return;
            }
            try {
                Intent intent = new Intent(activity, ProxyBillingActivity.class);
                intent.putExtra("in_app_message_result_receiver", this.f18216b);
                intent.putExtra("IN_APP_MESSAGE_INTENT", pendingIntent);
                activity.startActivity(intent);
            } catch (CancellationException e10) {
                this.f18216b.send(0, (Bundle) null);
                zzb.zzk("BillingClient", "Exception caught while launching intent for in-app messaging.", e10);
            }
        }
    }
}
