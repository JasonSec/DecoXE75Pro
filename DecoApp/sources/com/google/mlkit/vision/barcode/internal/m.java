package com.google.mlkit.vision.barcode.internal;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zze;
import com.google.android.gms.internal.mlkit_vision_barcode.zzf;
import com.google.android.gms.internal.mlkit_vision_barcode.zzg;
import com.google.android.gms.internal.mlkit_vision_barcode.zzh;
import com.google.android.gms.internal.mlkit_vision_barcode.zzi;
import com.google.android.gms.internal.mlkit_vision_barcode.zzj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzm;
import com.google.android.gms.internal.mlkit_vision_barcode.zzn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzq;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import m3.a;

public final class m implements a {

    /* renamed from: a  reason: collision with root package name */
    private final zzq f26660a;

    public m(zzq zzq) {
        this.f26660a = zzq;
    }

    @Nullable
    private static Barcode.a n(@Nullable zzf zzf) {
        if (zzf == null) {
            return null;
        }
        return new Barcode.a(zzf.zza, zzf.zzb, zzf.zzc, zzf.zzd, zzf.zze, zzf.zzf, zzf.zzg, zzf.zzh);
    }

    @Nullable
    public final Barcode.b a() {
        zzg zzg = this.f26660a.zzl;
        if (zzg == null) {
            return null;
        }
        return new Barcode.b(zzg.zza, zzg.zzb, zzg.zzc, zzg.zzd, zzg.zze, n(zzg.zzf), n(zzg.zzg));
    }

    @Nullable
    public final String b() {
        return this.f26660a.zzc;
    }

    @Nullable
    public final Barcode.Phone c() {
        zzm zzm = this.f26660a.zzg;
        if (zzm != null) {
            return new Barcode.Phone(zzm.zzb, zzm.zza);
        }
        return null;
    }

    @Nullable
    public final Barcode.d d() {
        zzi zzi = this.f26660a.zzn;
        if (zzi == null) {
            return null;
        }
        return new Barcode.d(zzi.zza, zzi.zzb, zzi.zzc, zzi.zzd, zzi.zze, zzi.zzf, zzi.zzg, zzi.zzh, zzi.zzi, zzi.zzj, zzi.zzk, zzi.zzl, zzi.zzm, zzi.zzn);
    }

    @Nullable
    public final Rect e() {
        zzq zzq = this.f26660a;
        if (zzq.zze == null) {
            return null;
        }
        int i10 = 0;
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = zzq.zze;
            if (i10 >= pointArr.length) {
                return new Rect(i12, i13, i11, i14);
            }
            Point point = pointArr[i10];
            i12 = Math.min(i12, point.x);
            i11 = Math.max(i11, point.x);
            i13 = Math.min(i13, point.y);
            i14 = Math.max(i14, point.y);
            i10++;
        }
    }

    @Nullable
    public final String f() {
        return this.f26660a.zzb;
    }

    public final int g() {
        return this.f26660a.zzd;
    }

    @Nullable
    public final Barcode.Email getEmail() {
        zzj zzj = this.f26660a.zzf;
        if (zzj != null) {
            return new Barcode.Email(zzj.zza, zzj.zzb, zzj.zzc, zzj.zzd);
        }
        return null;
    }

    public final int getFormat() {
        return this.f26660a.zza;
    }

    @Nullable
    public final Barcode.h getUrl() {
        zzo zzo = this.f26660a.zzj;
        if (zzo != null) {
            return new Barcode.h(zzo.zza, zzo.zzb);
        }
        return null;
    }

    @Nullable
    public final Barcode.g h() {
        zzn zzn = this.f26660a.zzh;
        if (zzn != null) {
            return new Barcode.g(zzn.zza, zzn.zzb);
        }
        return null;
    }

    @Nullable
    public final Barcode.c i() {
        zzh zzh = this.f26660a.zzm;
        Barcode.f fVar = null;
        if (zzh == null) {
            return null;
        }
        zzl zzl = zzh.zza;
        if (zzl != null) {
            fVar = new Barcode.f(zzl.zza, zzl.zzb, zzl.zzc, zzl.zzd, zzl.zze, zzl.zzf, zzl.zzg);
        }
        Barcode.f fVar2 = fVar;
        String str = zzh.zzb;
        String str2 = zzh.zzc;
        zzm[] zzmArr = zzh.zzd;
        ArrayList arrayList = new ArrayList();
        if (zzmArr != null) {
            for (zzm zzm : zzmArr) {
                if (zzm != null) {
                    arrayList.add(new Barcode.Phone(zzm.zzb, zzm.zza));
                }
            }
        }
        zzj[] zzjArr = zzh.zze;
        ArrayList arrayList2 = new ArrayList();
        if (zzjArr != null) {
            for (zzj zzj : zzjArr) {
                if (zzj != null) {
                    arrayList2.add(new Barcode.Email(zzj.zza, zzj.zzb, zzj.zzc, zzj.zzd));
                }
            }
        }
        String[] strArr = zzh.zzf;
        List asList = strArr != null ? Arrays.asList(strArr) : new ArrayList();
        zze[] zzeArr = zzh.zzg;
        ArrayList arrayList3 = new ArrayList();
        if (zzeArr != null) {
            for (zze zze : zzeArr) {
                if (zze != null) {
                    arrayList3.add(new Barcode.Address(zze.zza, zze.zzb));
                }
            }
        }
        return new Barcode.c(fVar2, str, str2, arrayList, arrayList2, asList, arrayList3);
    }

    @Nullable
    public final byte[] j() {
        return this.f26660a.zzo;
    }

    @Nullable
    public final Point[] k() {
        return this.f26660a.zze;
    }

    @Nullable
    public final Barcode.e l() {
        zzk zzk = this.f26660a.zzk;
        if (zzk != null) {
            return new Barcode.e(zzk.zza, zzk.zzb);
        }
        return null;
    }

    @Nullable
    public final Barcode.WiFi m() {
        zzp zzp = this.f26660a.zzi;
        if (zzp != null) {
            return new Barcode.WiFi(zzp.zza, zzp.zzb, zzp.zzc);
        }
        return null;
    }
}
