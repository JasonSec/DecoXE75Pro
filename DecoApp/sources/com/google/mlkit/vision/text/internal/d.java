package com.google.mlkit.vision.text.internal;

import android.os.SystemClock;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzem;
import com.google.android.gms.internal.mlkit_vision_text_common.zzen;
import com.google.android.gms.internal.mlkit_vision_text_common.zzep;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmb;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmm;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmv;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmw;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpe;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzph;
import com.google.android.gms.internal.mlkit_vision_text_common.zzqs;
import com.google.android.gms.internal.mlkit_vision_text_common.zzra;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrg;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.g;
import com.google.mlkit.common.sdkinternal.h;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.p;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.e;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.b;

public class d extends g<b, InputImage> {
    @KeepForSdk

    /* renamed from: h  reason: collision with root package name */
    private static final p f26755h = new p();
    @VisibleForTesting

    /* renamed from: i  reason: collision with root package name */
    static boolean f26756i = true;

    /* renamed from: j  reason: collision with root package name */
    private static final e f26757j = e.b();
    @GuardedBy("this")
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final p f26758d;

    /* renamed from: e  reason: collision with root package name */
    private final zzrd f26759e;

    /* renamed from: f  reason: collision with root package name */
    private final zzrf f26760f = zzrf.zza(j.c().b());

    /* renamed from: g  reason: collision with root package name */
    private final TextRecognizerOptionsInterface f26761g;

    d(@NonNull zzrd zzrd, @NonNull p pVar, @NonNull TextRecognizerOptionsInterface textRecognizerOptionsInterface) {
        super(f26755h);
        this.f26759e = zzrd;
        this.f26758d = pVar;
        this.f26761g = textRecognizerOptionsInterface;
    }

    @WorkerThread
    private final void n(zzmv zzmv, long j10, InputImage inputImage) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j10;
        this.f26759e.zzf(new s(this, elapsedRealtime, zzmv, inputImage), zzmw.ON_DEVICE_TEXT_DETECT);
        zzen zzen = new zzen();
        zzen.zza(zzmv);
        zzen.zzb(Boolean.valueOf(f26756i));
        zzph zzph = new zzph();
        zzph.zza(a.a(this.f26761g.h()));
        zzen.zzc(zzph.zzc());
        zzep zzd = zzen.zzd();
        t tVar = new t(this);
        h.g().execute(new zzra(this.f26759e, zzmw.AGGREGATED_ON_DEVICE_TEXT_DETECTION, zzd, elapsedRealtime, tVar));
        long currentTimeMillis = System.currentTimeMillis();
        zzrf zzrf = this.f26760f;
        zzrf zzrf2 = zzrf;
        zzrf2.zzc(this.f26761g.e(), zzmv.zza(), currentTimeMillis - elapsedRealtime, currentTimeMillis);
    }

    @WorkerThread
    public final synchronized void c() throws MlKitException {
        this.f26758d.zzb();
    }

    @WorkerThread
    public final synchronized void e() {
        f26756i = true;
        this.f26758d.zzc();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzqs k(long j10, zzmv zzmv, InputImage inputImage) {
        zzpe zzpe = new zzpe();
        zzmm zzmm = new zzmm();
        zzmm.zzc(Long.valueOf(j10));
        zzmm.zzd(zzmv);
        zzmm.zze(Boolean.valueOf(f26756i));
        Boolean bool = Boolean.TRUE;
        zzmm.zza(bool);
        zzmm.zzb(bool);
        zzpe.zzd(zzmm.zzf());
        e eVar = f26757j;
        int c10 = eVar.c(inputImage);
        int d10 = eVar.d(inputImage);
        zzmf zzmf = new zzmf();
        zzmf.zza(c10 != -1 ? c10 != 35 ? c10 != 842094169 ? c10 != 16 ? c10 != 17 ? zzmg.UNKNOWN_FORMAT : zzmg.NV21 : zzmg.NV16 : zzmg.YV12 : zzmg.YUV_420_888 : zzmg.BITMAP);
        zzmf.zzb(Integer.valueOf(d10));
        zzpe.zzc(zzmf.zzd());
        zzph zzph = new zzph();
        zzph.zza(a.a(this.f26761g.h()));
        zzpe.zze(zzph.zzc());
        zzpg zzf = zzpe.zzf();
        zzmx zzmx = new zzmx();
        zzmx.zze(this.f26761g.d() ? zzmu.TYPE_THICK : zzmu.TYPE_THIN);
        zzmx.zzh(zzf);
        return zzrg.zzf(zzmx);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzqs l(zzep zzep, int i10, zzmb zzmb) {
        zzmx zzmx = new zzmx();
        zzmx.zze(this.f26761g.d() ? zzmu.TYPE_THICK : zzmu.TYPE_THIN);
        zzem zzem = new zzem();
        zzem.zza(Integer.valueOf(i10));
        zzem.zzc(zzep);
        zzem.zzb(zzmb);
        zzmx.zzd(zzem.zze());
        return zzrg.zzf(zzmx);
    }

    @WorkerThread
    @NonNull
    /* renamed from: m */
    public final synchronized b j(@NonNull InputImage inputImage) throws MlKitException {
        b a10;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            a10 = this.f26758d.a(inputImage);
            n(zzmv.NO_ERROR, elapsedRealtime, inputImage);
            f26756i = false;
        } catch (MlKitException e10) {
            n(e10.getErrorCode() == 14 ? zzmv.MODEL_NOT_DOWNLOADED : zzmv.UNKNOWN_ERROR, elapsedRealtime, inputImage);
            throw e10;
        }
        return a10;
    }
}
