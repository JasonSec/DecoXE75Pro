package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzfb;
import com.google.android.gms.internal.play_billing.zzff;
import com.google.android.gms.internal.play_billing.zzfm;
import com.google.android.gms.internal.play_billing.zzfy;
import com.google.android.gms.internal.play_billing.zzfz;
import com.google.android.gms.internal.play_billing.zzgd;

final class p0 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    private final zzfm f18325a;

    /* renamed from: b  reason: collision with root package name */
    private final r0 f18326b;

    p0(Context context, zzfm zzfm) {
        this.f18326b = new r0(context);
        this.f18325a = zzfm;
    }

    public final void a(zzgd zzgd) {
        try {
            zzfy zzv = zzfz.zzv();
            zzfm zzfm = this.f18325a;
            if (zzfm != null) {
                zzv.zzk(zzfm);
            }
            zzv.zzl(zzgd);
            this.f18326b.a((zzfz) zzv.zzc());
        } catch (Throwable unused) {
            zzb.zzj("BillingLogger", "Unable to log.");
        }
    }

    public final void b(zzfb zzfb) {
        try {
            zzfy zzv = zzfz.zzv();
            zzfm zzfm = this.f18325a;
            if (zzfm != null) {
                zzv.zzk(zzfm);
            }
            zzv.zzi(zzfb);
            this.f18326b.a((zzfz) zzv.zzc());
        } catch (Throwable unused) {
            zzb.zzj("BillingLogger", "Unable to log.");
        }
    }

    public final void c(zzff zzff) {
        try {
            zzfy zzv = zzfz.zzv();
            zzfm zzfm = this.f18325a;
            if (zzfm != null) {
                zzv.zzk(zzfm);
            }
            zzv.zzj(zzff);
            this.f18326b.a((zzfz) zzv.zzc());
        } catch (Throwable unused) {
            zzb.zzj("BillingLogger", "Unable to log.");
        }
    }
}
