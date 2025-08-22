package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzb;

final class zzaa extends ResultReceiver {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ k f18370a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzaa(f fVar, Handler handler, k kVar) {
        super(handler);
        this.f18370a = kVar;
    }

    public final void onReceiveResult(int i10, @Nullable Bundle bundle) {
        this.f18370a.a(zzb.zze(bundle, "BillingClient"));
    }
}
