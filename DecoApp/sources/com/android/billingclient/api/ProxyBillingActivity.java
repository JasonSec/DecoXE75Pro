package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.zzb;

@UsedByReflection("PlatformActivityProxy")
@zze
public class ProxyBillingActivity extends Activity {

    /* renamed from: e  reason: collision with root package name */
    static final String f18190e = "result_receiver";

    /* renamed from: f  reason: collision with root package name */
    static final String f18191f = "in_app_message_result_receiver";

    /* renamed from: g  reason: collision with root package name */
    private static final String f18192g = "ProxyBillingActivity";

    /* renamed from: h  reason: collision with root package name */
    private static final int f18193h = 100;

    /* renamed from: i  reason: collision with root package name */
    private static final int f18194i = 101;

    /* renamed from: j  reason: collision with root package name */
    private static final int f18195j = 110;

    /* renamed from: k  reason: collision with root package name */
    private static final String f18196k = "send_cancelled_broadcast_if_finished";
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private ResultReceiver f18197a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private ResultReceiver f18198b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f18199c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f18200d;

    private Intent a(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        return intent;
    }

    private Intent b() {
        Intent intent = new Intent("com.android.vending.billing.PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007f  */
    @com.android.billingclient.api.zze
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onActivityResult(int r8, int r9, @androidx.annotation.Nullable android.content.Intent r10) {
        /*
            r7 = this;
            super.onActivityResult(r8, r9, r10)
            r0 = 100
            r1 = 0
            r2 = 0
            r3 = 110(0x6e, float:1.54E-43)
            java.lang.String r4 = "ProxyBillingActivity"
            if (r8 == r0) goto L_0x0043
            if (r8 != r3) goto L_0x0010
            goto L_0x0043
        L_0x0010:
            r9 = 101(0x65, float:1.42E-43)
            if (r8 != r9) goto L_0x0028
            int r8 = com.google.android.gms.internal.play_billing.zzb.zza(r10, r4)
            android.os.ResultReceiver r9 = r7.f18198b
            if (r9 == 0) goto L_0x00ef
            if (r10 != 0) goto L_0x001f
            goto L_0x0023
        L_0x001f:
            android.os.Bundle r1 = r10.getExtras()
        L_0x0023:
            r9.send(r8, r1)
            goto L_0x00ef
        L_0x0028:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Got onActivityResult with wrong requestCode: "
            r9.append(r10)
            r9.append(r8)
            java.lang.String r8 = "; skipping..."
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            com.google.android.gms.internal.play_billing.zzb.zzj(r4, r8)
            goto L_0x00ef
        L_0x0043:
            com.android.billingclient.api.h r0 = com.google.android.gms.internal.play_billing.zzb.zzd(r10, r4)
            int r0 = r0.b()
            r5 = -1
            if (r9 != r5) goto L_0x0054
            if (r0 == 0) goto L_0x0052
            r9 = r5
            goto L_0x0054
        L_0x0052:
            r0 = r2
            goto L_0x0070
        L_0x0054:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Activity finished with resultCode "
            r5.append(r6)
            r5.append(r9)
            java.lang.String r9 = " and billing's responseCode: "
            r5.append(r9)
            r5.append(r0)
            java.lang.String r9 = r5.toString()
            com.google.android.gms.internal.play_billing.zzb.zzj(r4, r9)
        L_0x0070:
            android.os.ResultReceiver r9 = r7.f18197a
            if (r9 == 0) goto L_0x007f
            if (r10 != 0) goto L_0x0077
            goto L_0x007b
        L_0x0077:
            android.os.Bundle r1 = r10.getExtras()
        L_0x007b:
            r9.send(r0, r1)
            goto L_0x00ef
        L_0x007f:
            if (r10 == 0) goto L_0x00e0
            android.os.Bundle r9 = r10.getExtras()
            java.lang.String r0 = "LAUNCH_BILLING_FLOW"
            java.lang.String r1 = "INTENT_SOURCE"
            if (r9 == 0) goto L_0x00a8
            android.os.Bundle r9 = r10.getExtras()
            java.lang.String r4 = "ALTERNATIVE_BILLING_USER_CHOICE_DATA"
            java.lang.String r9 = r9.getString(r4)
            if (r9 == 0) goto L_0x009c
            android.content.Intent r9 = r7.a(r9)
            goto L_0x00dc
        L_0x009c:
            android.content.Intent r9 = r7.b()
            android.os.Bundle r10 = r10.getExtras()
            r9.putExtras(r10)
            goto L_0x00dc
        L_0x00a8:
            android.content.Intent r9 = r7.b()
            java.lang.String r10 = "Got null bundle!"
            com.google.android.gms.internal.play_billing.zzb.zzj(r4, r10)
            java.lang.String r10 = "RESPONSE_CODE"
            r4 = 6
            r9.putExtra(r10, r4)
            java.lang.String r10 = "DEBUG_MESSAGE"
            java.lang.String r5 = "An internal error occurred."
            r9.putExtra(r10, r5)
            com.android.billingclient.api.h$a r10 = com.android.billingclient.api.h.c()
            r10.c(r4)
            r10.b(r5)
            com.android.billingclient.api.h r10 = r10.a()
            r4 = 22
            r5 = 2
            com.google.android.gms.internal.play_billing.zzfb r10 = com.android.billingclient.api.j0.a(r4, r5, r10)
            byte[] r10 = r10.zzc()
            java.lang.String r4 = "FAILURE_LOGGING_PAYLOAD"
            r9.putExtra(r4, r10)
        L_0x00dc:
            r9.putExtra(r1, r0)
            goto L_0x00e4
        L_0x00e0:
            android.content.Intent r9 = r7.b()
        L_0x00e4:
            if (r8 != r3) goto L_0x00ec
            java.lang.String r8 = "IS_FIRST_PARTY_PURCHASE"
            r10 = 1
            r9.putExtra(r8, r10)
        L_0x00ec:
            r7.sendBroadcast(r9)
        L_0x00ef:
            r7.f18199c = r2
            r7.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.ProxyBillingActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    /* access modifiers changed from: protected */
    @zze
    public void onCreate(@Nullable Bundle bundle) {
        int i10;
        PendingIntent pendingIntent;
        int i11;
        super.onCreate(bundle);
        if (bundle == null) {
            zzb.zzi(f18192g, "Launching Play Store billing flow");
            if (getIntent().hasExtra("BUY_INTENT")) {
                pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
                if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                    this.f18200d = true;
                    i11 = 110;
                    i10 = i11;
                    this.f18199c = true;
                    startIntentSenderForResult(pendingIntent.getIntentSender(), i10, new Intent(), 0, 0, 0);
                }
            } else if (getIntent().hasExtra("SUBS_MANAGEMENT_INTENT")) {
                pendingIntent = (PendingIntent) getIntent().getParcelableExtra("SUBS_MANAGEMENT_INTENT");
                this.f18197a = (ResultReceiver) getIntent().getParcelableExtra(f18190e);
            } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
                pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
                this.f18198b = (ResultReceiver) getIntent().getParcelableExtra(f18191f);
                i11 = 101;
                i10 = i11;
                this.f18199c = true;
                startIntentSenderForResult(pendingIntent.getIntentSender(), i10, new Intent(), 0, 0, 0);
            } else {
                i10 = 100;
                pendingIntent = null;
                this.f18199c = true;
                startIntentSenderForResult(pendingIntent.getIntentSender(), i10, new Intent(), 0, 0, 0);
            }
            i10 = 100;
            try {
                this.f18199c = true;
                startIntentSenderForResult(pendingIntent.getIntentSender(), i10, new Intent(), 0, 0, 0);
            } catch (IntentSender.SendIntentException e10) {
                zzb.zzk(f18192g, "Got exception while trying to start a purchase flow.", e10);
                ResultReceiver resultReceiver = this.f18197a;
                if (resultReceiver != null) {
                    resultReceiver.send(6, (Bundle) null);
                } else {
                    ResultReceiver resultReceiver2 = this.f18198b;
                    if (resultReceiver2 != null) {
                        resultReceiver2.send(0, (Bundle) null);
                    } else {
                        Intent b10 = b();
                        if (this.f18200d) {
                            b10.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                        }
                        b10.putExtra("RESPONSE_CODE", 6);
                        b10.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
                        sendBroadcast(b10);
                    }
                }
                this.f18199c = false;
                finish();
            }
        } else {
            zzb.zzi(f18192g, "Launching Play Store billing flow from savedInstanceState");
            this.f18199c = bundle.getBoolean(f18196k, false);
            if (bundle.containsKey(f18190e)) {
                this.f18197a = (ResultReceiver) bundle.getParcelable(f18190e);
            } else if (bundle.containsKey(f18191f)) {
                this.f18198b = (ResultReceiver) bundle.getParcelable(f18191f);
            }
            this.f18200d = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
        }
    }

    /* access modifiers changed from: protected */
    @zze
    public void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.f18199c) {
            Intent b10 = b();
            b10.putExtra("RESPONSE_CODE", 1);
            b10.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            sendBroadcast(b10);
        }
    }

    /* access modifiers changed from: protected */
    @zze
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        ResultReceiver resultReceiver = this.f18197a;
        if (resultReceiver != null) {
            bundle.putParcelable(f18190e, resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f18198b;
        if (resultReceiver2 != null) {
            bundle.putParcelable(f18191f, resultReceiver2);
        }
        bundle.putBoolean(f18196k, this.f18199c);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f18200d);
    }
}
