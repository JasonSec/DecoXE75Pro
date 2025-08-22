package com.google.mlkit.vision.barcode.internal;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_barcode.zzca;
import com.google.android.gms.internal.mlkit_vision_barcode.zzdw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzdx;
import com.google.android.gms.internal.mlkit_vision_barcode.zzdz;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmu;
import com.google.android.gms.internal.mlkit_vision_barcode.zznc;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzne;
import com.google.android.gms.internal.mlkit_vision_barcode.zznf;
import com.google.android.gms.internal.mlkit_vision_barcode.zznr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzri;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzro;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.g;
import com.google.mlkit.common.sdkinternal.h;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.vision.barcode.b;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.e;
import java.util.Iterator;
import java.util.List;

public final class i extends g {

    /* renamed from: j  reason: collision with root package name */
    private static final e f26643j = e.b();
    @VisibleForTesting

    /* renamed from: k  reason: collision with root package name */
    static boolean f26644k = true;

    /* renamed from: d  reason: collision with root package name */
    private final b f26645d;

    /* renamed from: e  reason: collision with root package name */
    private final j f26646e;

    /* renamed from: f  reason: collision with root package name */
    private final zzrl f26647f;

    /* renamed from: g  reason: collision with root package name */
    private final zzrn f26648g;

    /* renamed from: h  reason: collision with root package name */
    private final com.google.mlkit.vision.common.internal.b f26649h = new com.google.mlkit.vision.common.internal.b();

    /* renamed from: i  reason: collision with root package name */
    private boolean f26650i;

    public i(j jVar, b bVar, j jVar2, zzrl zzrl) {
        Preconditions.checkNotNull(jVar, "MlKitContext can not be null");
        Preconditions.checkNotNull(bVar, "BarcodeScannerOptions can not be null");
        this.f26645d = bVar;
        this.f26646e = jVar2;
        this.f26647f = zzrl;
        this.f26648g = zzrn.zza(jVar.b());
    }

    @WorkerThread
    private final void n(zznd zznd, long j10, @NonNull InputImage inputImage, @Nullable List list) {
        zzca zzca = new zzca();
        zzca zzca2 = new zzca();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Barcode barcode = (Barcode) it2.next();
                zzca.zzd(b.a(barcode.h()));
                zzca2.zzd(b.b(barcode.o()));
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - j10;
        this.f26647f.zzf(new g(this, elapsedRealtime, zznd, zzca, zzca2, inputImage), zzne.ON_DEVICE_BARCODE_DETECT);
        zzdx zzdx = new zzdx();
        zzdx.zze(zznd);
        zzdx.zzf(Boolean.valueOf(f26644k));
        zzdx.zzg(b.c(this.f26645d));
        zzdx.zzc(zzca.zzf());
        zzdx.zzd(zzca2.zzf());
        h.g().execute(new zzri(this.f26647f, zzne.AGGREGATED_ON_DEVICE_BARCODE_DETECTION, zzdx.zzh(), elapsedRealtime, new h(this)));
        long currentTimeMillis = System.currentTimeMillis();
        boolean z10 = this.f26650i;
        long j11 = currentTimeMillis - elapsedRealtime;
        this.f26648g.zzc(true != z10 ? 24301 : 24302, zznd.zza(), j11, currentTimeMillis);
    }

    @WorkerThread
    public final synchronized void c() throws MlKitException {
        this.f26650i = this.f26646e.zzc();
    }

    @WorkerThread
    public final synchronized void e() {
        this.f26646e.zzb();
        f26644k = true;
        zzrl zzrl = this.f26647f;
        zznf zznf = new zznf();
        zznf.zze(this.f26650i ? zznc.TYPE_THICK : zznc.TYPE_THIN);
        zznr zznr = new zznr();
        zznr.zzi(b.c(this.f26645d));
        zznf.zzg(zznr.zzj());
        zzrl.zzd(zzro.zzf(zznf), zzne.ON_DEVICE_BARCODE_CLOSE);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzra k(long j10, zznd zznd, zzca zzca, zzca zzca2, InputImage inputImage) {
        zznr zznr = new zznr();
        zzmu zzmu = new zzmu();
        zzmu.zzc(Long.valueOf(j10));
        zzmu.zzd(zznd);
        zzmu.zze(Boolean.valueOf(f26644k));
        Boolean bool = Boolean.TRUE;
        zzmu.zza(bool);
        zzmu.zzb(bool);
        zznr.zzh(zzmu.zzf());
        zznr.zzi(b.c(this.f26645d));
        zznr.zze(zzca.zzf());
        zznr.zzf(zzca2.zzf());
        int j11 = inputImage.j();
        int d10 = f26643j.d(inputImage);
        zzmn zzmn = new zzmn();
        zzmn.zza(j11 != -1 ? j11 != 35 ? j11 != 842094169 ? j11 != 16 ? j11 != 17 ? zzmo.UNKNOWN_FORMAT : zzmo.NV21 : zzmo.NV16 : zzmo.YV12 : zzmo.YUV_420_888 : zzmo.BITMAP);
        zzmn.zzb(Integer.valueOf(d10));
        zznr.zzg(zzmn.zzd());
        zznf zznf = new zznf();
        zznf.zze(this.f26650i ? zznc.TYPE_THICK : zznc.TYPE_THIN);
        zznf.zzg(zznr.zzj());
        return zzro.zzf(zznf);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzra l(zzdz zzdz, int i10, zzmj zzmj) {
        zznf zznf = new zznf();
        zznf.zze(this.f26650i ? zznc.TYPE_THICK : zznc.TYPE_THIN);
        zzdw zzdw = new zzdw();
        zzdw.zza(Integer.valueOf(i10));
        zzdw.zzc(zzdz);
        zzdw.zzb(zzmj);
        zznf.zzd(zzdw.zze());
        return zzro.zzf(zznf);
    }

    @WorkerThread
    /* renamed from: m */
    public final synchronized List j(@NonNull InputImage inputImage) throws MlKitException {
        List a10;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f26649h.a(inputImage);
        try {
            a10 = this.f26646e.a(inputImage);
            n(zznd.NO_ERROR, elapsedRealtime, inputImage, a10);
            f26644k = false;
        } catch (MlKitException e10) {
            MlKitException mlKitException = e10;
            n(mlKitException.getErrorCode() == 14 ? zznd.MODEL_NOT_DOWNLOADED : zznd.UNKNOWN_ERROR, elapsedRealtime, inputImage, (List) null);
            throw mlKitException;
        }
        return a10;
    }
}
