package com.google.mlkit.vision.text.internal;

import android.graphics.Matrix;
import com.google.android.gms.internal.mlkit_vision_text_common.zzab;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzl;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.mlkit.vision.text.b;
import java.util.Arrays;
import java.util.List;

public final /* synthetic */ class i implements zzu {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Matrix f26772a;

    public /* synthetic */ i(Matrix matrix) {
        this.f26772a = matrix;
    }

    public final Object zza(Object obj) {
        Matrix matrix = this.f26772a;
        zzl zzl = (zzl) obj;
        List b10 = e.b(zzl.zzb);
        return new b.C0278b(zzab.zzb(zzl.zze) ? "" : zzl.zze, e.a(b10), b10, zzab.zzb(zzl.zzg) ? "und" : zzl.zzg, matrix, zzbx.zza(Arrays.asList(zzl.zza), new l(matrix)), zzl.zzf, zzl.zzb.zze);
    }
}
