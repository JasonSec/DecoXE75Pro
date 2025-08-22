package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.internal.mlkit_vision_barcode.zznc;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;
import com.google.android.gms.internal.mlkit_vision_barcode.zznf;
import com.google.android.gms.internal.mlkit_vision_barcode.zznu;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzro;

public final /* synthetic */ class a implements zzrk {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zznd f26626a;

    public /* synthetic */ a(zznd zznd) {
        this.f26626a = zznd;
    }

    public final zzra zza() {
        zznd zznd = this.f26626a;
        zznf zznf = new zznf();
        zznf.zze(b.f() ? zznc.TYPE_THICK : zznc.TYPE_THIN);
        zznu zznu = new zznu();
        zznu.zzb(zznd);
        zznf.zzh(zznu.zzc());
        return zzro.zzf(zznf);
    }
}
