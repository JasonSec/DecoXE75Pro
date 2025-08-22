package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrw;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.vision.barcode.b;

public final class f extends com.google.mlkit.common.sdkinternal.f {

    /* renamed from: a  reason: collision with root package name */
    private final j f26635a;

    public f(j jVar) {
        this.f26635a = jVar;
    }

    /* access modifiers changed from: protected */
    public final /* bridge */ /* synthetic */ Object create(Object obj) {
        b bVar = (b) obj;
        Context b10 = this.f26635a.b();
        zzrl zzb = zzrw.zzb(b.d());
        return new i(this.f26635a, bVar, (l.b(b10) || GoogleApiAvailabilityLight.getInstance().getApkVersion(b10) >= 204500000) ? new l(b10, bVar, zzb) : new n(b10, bVar, zzb), zzb);
    }
}
