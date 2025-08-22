package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.mlkit_vision_barcode.zznc;
import com.google.android.gms.internal.mlkit_vision_barcode.zzne;
import com.google.android.gms.internal.mlkit_vision_barcode.zznf;
import com.google.android.gms.internal.mlkit_vision_barcode.zznr;
import com.google.android.gms.internal.mlkit_vision_barcode.zznt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzro;
import com.google.android.gms.tasks.Task;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.common.sdkinternal.n;
import com.google.mlkit.vision.barcode.a;
import com.google.mlkit.vision.barcode.b;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.util.List;
import java.util.concurrent.Executor;

public class BarcodeScannerImpl extends MobileVisionBase<List<Barcode>> implements a {
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final b f26624i = new b.a().a();

    /* renamed from: h  reason: collision with root package name */
    private final boolean f26625h;

    @VisibleForTesting
    BarcodeScannerImpl(@NonNull b bVar, @NonNull i iVar, @NonNull Executor executor, @NonNull zzrl zzrl) {
        super(iVar, executor);
        boolean f10 = b.f();
        this.f26625h = f10;
        zznr zznr = new zznr();
        zznr.zzi(b.c(bVar));
        zznt zzj = zznr.zzj();
        zznf zznf = new zznf();
        zznf.zze(f10 ? zznc.TYPE_THICK : zznc.TYPE_THIN);
        zznf.zzg(zzj);
        zzrl.zzd(zzro.zzg(zznf, 1), zzne.ON_DEVICE_BARCODE_CREATE);
    }

    @NonNull
    public final Task<List<Barcode>> K(@NonNull InputImage inputImage) {
        return super.j(inputImage);
    }

    @NonNull
    public final Task<List<Barcode>> L(@NonNull MlImage mlImage) {
        return super.g(mlImage);
    }

    public final int g2() {
        return 1;
    }

    @NonNull
    public final Feature[] getOptionalFeatures() {
        if (this.f26625h) {
            return n.f26460a;
        }
        return new Feature[]{n.G};
    }
}
