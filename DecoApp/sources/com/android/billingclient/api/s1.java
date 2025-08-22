package com.android.billingclient.api;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzbn;
import com.google.android.gms.internal.play_billing.zzfb;
import com.google.android.gms.internal.play_billing.zzu;
import java.util.List;
import org.json.JSONException;

final class s1 extends BroadcastReceiver {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final o f18338a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final s0 f18339b;

    /* renamed from: c  reason: collision with root package name */
    private final d f18340c;

    /* renamed from: d  reason: collision with root package name */
    private final k0 f18341d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f18342e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ t1 f18343f;

    /* synthetic */ s1(t1 t1Var, o oVar, d dVar, k0 k0Var, q1 q1Var) {
        this.f18343f = t1Var;
        this.f18338a = oVar;
        this.f18341d = k0Var;
        this.f18340c = dVar;
        this.f18339b = null;
    }

    /* synthetic */ s1(t1 t1Var, s0 s0Var, k0 k0Var, q1 q1Var) {
        this.f18343f = t1Var;
        this.f18338a = null;
        this.f18340c = null;
        this.f18339b = null;
        this.f18341d = k0Var;
    }

    private final void e(Bundle bundle, h hVar, int i10) {
        if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
            try {
                this.f18341d.b(zzfb.zzx(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), zzbn.zza()));
            } catch (Throwable unused) {
                zzb.zzj("BillingBroadcastManager", "Failed parsing Api failure.");
            }
        } else {
            this.f18341d.b(j0.a(23, i10, hVar));
        }
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final void c(Context context, IntentFilter intentFilter) {
        if (!this.f18342e) {
            if (Build.VERSION.SDK_INT >= 33) {
                Intent unused = context.registerReceiver(this.f18343f.f18345b, intentFilter, 2);
            } else {
                context.registerReceiver(this.f18343f.f18345b, intentFilter);
            }
            this.f18342e = true;
        }
    }

    public final void d(Context context) {
        if (this.f18342e) {
            context.unregisterReceiver(this.f18343f.f18345b);
            this.f18342e = false;
            return;
        }
        zzb.zzj("BillingBroadcastManager", "Receiver is not registered.");
    }

    public final void onReceive(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            zzb.zzj("BillingBroadcastManager", "Bundle is null.");
            k0 k0Var = this.f18341d;
            h hVar = m0.f18302j;
            k0Var.b(j0.a(11, 1, hVar));
            o oVar = this.f18338a;
            if (oVar != null) {
                oVar.f(hVar, (List<Purchase>) null);
                return;
            }
            return;
        }
        h zzd = zzb.zzd(intent, "BillingBroadcastManager");
        String action = intent.getAction();
        String string = extras.getString("INTENT_SOURCE");
        int i10 = 2;
        if (string != "LAUNCH_BILLING_FLOW" && (string == null || !string.equals("LAUNCH_BILLING_FLOW"))) {
            i10 = 1;
        }
        if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            List zzh = zzb.zzh(extras);
            if (zzd.b() == 0) {
                this.f18341d.c(j0.b(i10));
            } else {
                e(extras, zzd, i10);
            }
            this.f18338a.f(zzd, zzh);
        } else if (!action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
        } else {
            if (zzd.b() != 0) {
                e(extras, zzd, i10);
                this.f18338a.f(zzd, zzu.zzk());
            } else if (this.f18340c == null) {
                zzb.zzj("BillingBroadcastManager", "AlternativeBillingListener is null.");
                k0 k0Var2 = this.f18341d;
                h hVar2 = m0.f18302j;
                k0Var2.b(j0.a(15, i10, hVar2));
                this.f18338a.f(hVar2, zzu.zzk());
            } else {
                String string2 = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string2 == null) {
                    zzb.zzj("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                    k0 k0Var3 = this.f18341d;
                    h hVar3 = m0.f18302j;
                    k0Var3.b(j0.a(16, i10, hVar3));
                    this.f18338a.f(hVar3, zzu.zzk());
                    return;
                }
                try {
                    e eVar = new e(string2);
                    this.f18341d.c(j0.b(i10));
                    this.f18340c.a(eVar);
                } catch (JSONException unused) {
                    zzb.zzj("BillingBroadcastManager", String.format("Error when parsing invalid alternative choice data: [%s]", new Object[]{string2}));
                    k0 k0Var4 = this.f18341d;
                    h hVar4 = m0.f18302j;
                    k0Var4.b(j0.a(17, i10, hVar4));
                    this.f18338a.f(hVar4, zzu.zzk());
                }
            }
        }
    }
}
