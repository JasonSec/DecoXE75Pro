package com.android.billingclient.api;

import android.content.Context;
import com.google.android.datatransport.c;
import com.google.android.datatransport.cct.a;
import com.google.android.datatransport.d;
import com.google.android.datatransport.g;
import com.google.android.datatransport.runtime.w;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzfz;

final class r0 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f18332a;

    /* renamed from: b  reason: collision with root package name */
    private g f18333b;

    r0(Context context) {
        try {
            w.f(context);
            this.f18333b = w.c().g(a.f20918j).b("PLAY_BILLING_LIBRARY", zzfz.class, c.b("proto"), q0.f18329a);
        } catch (Throwable unused) {
            this.f18332a = true;
        }
    }

    public final void a(zzfz zzfz) {
        String str;
        if (this.f18332a) {
            str = "Skipping logging since initialization failed.";
        } else {
            try {
                this.f18333b.b(d.e(zzfz));
                return;
            } catch (Throwable unused) {
                str = "logging failed.";
            }
        }
        zzb.zzj("BillingLogger", str);
    }
}
