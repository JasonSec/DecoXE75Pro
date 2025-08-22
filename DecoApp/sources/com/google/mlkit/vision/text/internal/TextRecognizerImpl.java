package com.google.mlkit.vision.text.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmw;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpe;
import com.google.android.gms.internal.mlkit_vision_text_common.zzph;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrg;
import com.google.android.gms.tasks.Task;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.b;
import com.google.mlkit.vision.text.d;
import java.util.concurrent.Executor;

public class TextRecognizerImpl extends MobileVisionBase<b> implements d {

    /* renamed from: h  reason: collision with root package name */
    private final TextRecognizerOptionsInterface f26753h;

    TextRecognizerImpl(@NonNull d dVar, @NonNull Executor executor, @NonNull zzrd zzrd, @NonNull TextRecognizerOptionsInterface textRecognizerOptionsInterface) {
        super(dVar, executor);
        this.f26753h = textRecognizerOptionsInterface;
        zzmx zzmx = new zzmx();
        zzmx.zze(textRecognizerOptionsInterface.d() ? zzmu.TYPE_THICK : zzmu.TYPE_THIN);
        zzpe zzpe = new zzpe();
        zzph zzph = new zzph();
        zzph.zza(a.a(textRecognizerOptionsInterface.h()));
        zzpe.zze(zzph.zzc());
        zzmx.zzh(zzpe.zzf());
        zzrd.zzd(zzrg.zzg(zzmx, 1), zzmw.ON_DEVICE_TEXT_CREATE);
    }

    @NonNull
    public final Task<b> K(@NonNull InputImage inputImage) {
        return super.j(inputImage);
    }

    @NonNull
    public final Task<b> L(@NonNull MlImage mlImage) {
        return super.g(mlImage);
    }

    public final int g2() {
        return 4;
    }

    @NonNull
    public final Feature[] getOptionalFeatures() {
        return b.a(this.f26753h);
    }
}
