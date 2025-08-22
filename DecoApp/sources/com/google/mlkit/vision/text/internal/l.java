package com.google.mlkit.vision.text.internal;

import android.graphics.Matrix;
import com.google.android.gms.internal.mlkit_vision_text_common.zzab;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbn;
import com.google.android.gms.internal.mlkit_vision_text_common.zzr;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.mlkit.vision.text.b;
import java.util.List;

public final /* synthetic */ class l implements zzu {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Matrix f26775a;

    public /* synthetic */ l(Matrix matrix) {
        this.f26775a = matrix;
    }

    public final Object zza(Object obj) {
        Matrix matrix = this.f26775a;
        zzr zzr = (zzr) obj;
        List b10 = e.b(zzr.zzb);
        return new b.a(zzab.zzb(zzr.zzd) ? "" : zzr.zzd, e.a(b10), b10, zzab.zzb(zzr.zzf) ? "und" : zzr.zzf, matrix, zzr.zze, zzr.zzb.zze, zzbn.zzh());
    }
}
