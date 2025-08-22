package com.google.mlkit.vision.text.internal;

import com.google.android.gms.internal.mlkit_vision_text_common.zzmu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmv;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpb;
import com.google.android.gms.internal.mlkit_vision_text_common.zzqs;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrc;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrg;

public final /* synthetic */ class o implements zzrc {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f26779a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ zzmv f26780b;

    public /* synthetic */ o(boolean z10, zzmv zzmv) {
        this.f26779a = z10;
        this.f26780b = zzmv;
    }

    public final zzqs zza() {
        boolean z10 = this.f26779a;
        zzmv zzmv = this.f26780b;
        zzmx zzmx = new zzmx();
        zzmx.zze(z10 ? zzmu.TYPE_THICK : zzmu.TYPE_THIN);
        zzpb zzpb = new zzpb();
        zzpb.zzb(zzmv);
        zzmx.zzg(zzpb.zzc());
        return zzrg.zzf(zzmx);
    }
}
