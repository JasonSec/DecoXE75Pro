package com.google.mlkit.vision.barcode.internal;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsa;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsc;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzse;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsf;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsg;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsh;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsi;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsm;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import m3.a;

public final class k implements a {

    /* renamed from: a  reason: collision with root package name */
    private final zzsm f26651a;

    public k(zzsm zzsm) {
        this.f26651a = zzsm;
    }

    @Nullable
    private static Barcode.a n(@Nullable zzsb zzsb) {
        if (zzsb == null) {
            return null;
        }
        return new Barcode.a(zzsb.zzf(), zzsb.zzd(), zzsb.zza(), zzsb.zzb(), zzsb.zzc(), zzsb.zze(), zzsb.zzh(), zzsb.zzg());
    }

    @Nullable
    public final Barcode.b a() {
        zzsc zzc = this.f26651a.zzc();
        if (zzc != null) {
            return new Barcode.b(zzc.zzg(), zzc.zzc(), zzc.zzd(), zzc.zze(), zzc.zzf(), n(zzc.zzb()), n(zzc.zza()));
        }
        return null;
    }

    @Nullable
    public final String b() {
        return this.f26651a.zzl();
    }

    @Nullable
    public final Barcode.Phone c() {
        zzsi zzh = this.f26651a.zzh();
        if (zzh != null) {
            return new Barcode.Phone(zzh.zzb(), zzh.zza());
        }
        return null;
    }

    @Nullable
    public final Barcode.d d() {
        zzse zze = this.f26651a.zze();
        if (zze != null) {
            return new Barcode.d(zze.zzf(), zze.zzh(), zze.zzn(), zze.zzl(), zze.zzi(), zze.zzc(), zze.zza(), zze.zzb(), zze.zzd(), zze.zzm(), zze.zzj(), zze.zzg(), zze.zze(), zze.zzk());
        }
        return null;
    }

    @Nullable
    public final Rect e() {
        Point[] zzo = this.f26651a.zzo();
        if (zzo == null) {
            return null;
        }
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MAX_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        for (Point point : zzo) {
            i11 = Math.min(i11, point.x);
            i10 = Math.max(i10, point.x);
            i12 = Math.min(i12, point.y);
            i13 = Math.max(i13, point.y);
        }
        return new Rect(i11, i12, i10, i13);
    }

    @Nullable
    public final String f() {
        return this.f26651a.zzm();
    }

    public final int g() {
        return this.f26651a.zzb();
    }

    @Nullable
    public final Barcode.Email getEmail() {
        zzsf zzf = this.f26651a.zzf();
        if (zzf == null) {
            return null;
        }
        return new Barcode.Email(zzf.zza(), zzf.zzb(), zzf.zzd(), zzf.zzc());
    }

    public final int getFormat() {
        return this.f26651a.zza();
    }

    @Nullable
    public final Barcode.h getUrl() {
        zzsk zzj = this.f26651a.zzj();
        if (zzj != null) {
            return new Barcode.h(zzj.zza(), zzj.zzb());
        }
        return null;
    }

    @Nullable
    public final Barcode.g h() {
        zzsj zzi = this.f26651a.zzi();
        if (zzi != null) {
            return new Barcode.g(zzi.zza(), zzi.zzb());
        }
        return null;
    }

    @Nullable
    public final Barcode.c i() {
        zzsd zzd = this.f26651a.zzd();
        Barcode.f fVar = null;
        if (zzd == null) {
            return null;
        }
        zzsh zza = zzd.zza();
        if (zza != null) {
            fVar = new Barcode.f(zza.zzb(), zza.zzf(), zza.zze(), zza.zza(), zza.zzd(), zza.zzc(), zza.zzg());
        }
        Barcode.f fVar2 = fVar;
        String zzb = zzd.zzb();
        String zzc = zzd.zzc();
        zzsi[] zzf = zzd.zzf();
        ArrayList arrayList = new ArrayList();
        if (zzf != null) {
            for (zzsi zzsi : zzf) {
                if (zzsi != null) {
                    arrayList.add(new Barcode.Phone(zzsi.zzb(), zzsi.zza()));
                }
            }
        }
        zzsf[] zze = zzd.zze();
        ArrayList arrayList2 = new ArrayList();
        if (zze != null) {
            for (zzsf zzsf : zze) {
                if (zzsf != null) {
                    arrayList2.add(new Barcode.Email(zzsf.zza(), zzsf.zzb(), zzsf.zzd(), zzsf.zzc()));
                }
            }
        }
        List asList = zzd.zzg() != null ? Arrays.asList((String[]) Preconditions.checkNotNull(zzd.zzg())) : new ArrayList();
        zzsa[] zzd2 = zzd.zzd();
        ArrayList arrayList3 = new ArrayList();
        if (zzd2 != null) {
            for (zzsa zzsa : zzd2) {
                if (zzsa != null) {
                    arrayList3.add(new Barcode.Address(zzsa.zza(), zzsa.zzb()));
                }
            }
        }
        return new Barcode.c(fVar2, zzb, zzc, arrayList, arrayList2, asList, arrayList3);
    }

    @Nullable
    public final byte[] j() {
        return this.f26651a.zzn();
    }

    @Nullable
    public final Point[] k() {
        return this.f26651a.zzo();
    }

    @Nullable
    public final Barcode.e l() {
        zzsg zzg = this.f26651a.zzg();
        if (zzg != null) {
            return new Barcode.e(zzg.zza(), zzg.zzb());
        }
        return null;
    }

    @Nullable
    public final Barcode.WiFi m() {
        zzsl zzk = this.f26651a.zzk();
        if (zzk != null) {
            return new Barcode.WiFi(zzk.zzc(), zzk.zzb(), zzk.zza());
        }
        return null;
    }
}
