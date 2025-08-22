package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.List;

final class zzgj {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zzgy zzc = zzY(false);
    private static final zzgy zzd = zzY(true);
    private static final zzgy zze = new zzha();

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
    }

    public static zzgy zzA() {
        return zze;
    }

    static Object zzB(Object obj, int i10, int i11, Object obj2, zzgy zzgy) {
        if (obj2 == null) {
            obj2 = zzgy.zzc(obj);
        }
        zzgy.zzf(obj2, i10, (long) i11);
        return obj2;
    }

    static void zzC(zzdp zzdp, Object obj, Object obj2) {
        zzdt zzb2 = zzdp.zzb(obj2);
        if (!zzb2.zza.isEmpty()) {
            zzdp.zzc(obj).zzh(zzb2);
        }
    }

    static void zzD(zzgy zzgy, Object obj, Object obj2) {
        zzgy.zzh(obj, zzgy.zze(zzgy.zzd(obj), zzgy.zzd(obj2)));
    }

    public static void zzE(Class cls) {
        Class cls2;
        if (!zzed.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzF(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzc(i10, list, z10);
        }
    }

    public static void zzG(int i10, List list, zzhq zzhq) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zze(i10, list);
        }
    }

    public static void zzH(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzg(i10, list, z10);
        }
    }

    public static void zzI(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzj(i10, list, z10);
        }
    }

    public static void zzJ(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzl(i10, list, z10);
        }
    }

    public static void zzK(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzn(i10, list, z10);
        }
    }

    public static void zzL(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzp(i10, list, z10);
        }
    }

    public static void zzM(int i10, List list, zzhq zzhq, zzgh zzgh) throws IOException {
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((zzdk) zzhq).zzq(i10, list.get(i11), zzgh);
            }
        }
    }

    public static void zzN(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzs(i10, list, z10);
        }
    }

    public static void zzO(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzu(i10, list, z10);
        }
    }

    public static void zzP(int i10, List list, zzhq zzhq, zzgh zzgh) throws IOException {
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((zzdk) zzhq).zzv(i10, list.get(i11), zzgh);
            }
        }
    }

    public static void zzQ(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzy(i10, list, z10);
        }
    }

    public static void zzR(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzA(i10, list, z10);
        }
    }

    public static void zzS(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzC(i10, list, z10);
        }
    }

    public static void zzT(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzE(i10, list, z10);
        }
    }

    public static void zzU(int i10, List list, zzhq zzhq) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzH(i10, list);
        }
    }

    public static void zzV(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzJ(i10, list, z10);
        }
    }

    public static void zzW(int i10, List list, zzhq zzhq, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzhq.zzL(i10, list, z10);
        }
    }

    static boolean zzX(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null) {
            return obj.equals(obj2);
        }
        return false;
    }

    private static zzgy zzY(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (zzgy) cls.getConstructor(new Class[]{Boolean.TYPE}).newInstance(new Object[]{Boolean.valueOf(z10)});
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int zza(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzdj.zzy(i10 << 3) + 1);
    }

    static int zzb(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzy = size * zzdj.zzy(i10 << 3);
        for (int i11 = 0; i11 < list.size(); i11++) {
            int zzd2 = ((zzdb) list.get(i11)).zzd();
            zzy += zzdj.zzy(zzd2) + zzd2;
        }
        return zzy;
    }

    static int zzc(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzdj.zzy(i10 << 3));
    }

    static int zzd(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzee) {
            zzee zzee = (zzee) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzdj.zzu(zzee.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzdj.zzu(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zze(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzdj.zzy(i10 << 3) + 4);
    }

    static int zzf(List list) {
        return list.size() * 4;
    }

    static int zzg(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzdj.zzy(i10 << 3) + 8);
    }

    static int zzh(List list) {
        return list.size() * 8;
    }

    static int zzi(int i10, List list, zzgh zzgh) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += zzdj.zzt(i10, (zzfo) list.get(i12), zzgh);
        }
        return i11;
    }

    static int zzj(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzk(list) + (size * zzdj.zzy(i10 << 3));
    }

    static int zzk(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzee) {
            zzee zzee = (zzee) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzdj.zzu(zzee.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzdj.zzu(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzl(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return zzm(list) + (list.size() * zzdj.zzy(i10 << 3));
    }

    static int zzm(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfd) {
            zzfd zzfd = (zzfd) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzdj.zzz(zzfd.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzdj.zzz(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzn(int i10, Object obj, zzgh zzgh) {
        if (obj instanceof zzeu) {
            int i11 = zzdj.zzb;
            int zza2 = ((zzeu) obj).zza();
            return zzdj.zzy(i10 << 3) + zzdj.zzy(zza2) + zza2;
        }
        return zzdj.zzy(i10 << 3) + zzdj.zzw((zzfo) obj, zzgh);
    }

    static int zzo(int i10, List list, zzgh zzgh) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzy = zzdj.zzy(i10 << 3) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof zzeu) {
                int zza2 = ((zzeu) obj).zza();
                zzy += zzdj.zzy(zza2) + zza2;
            } else {
                zzy += zzdj.zzw((zzfo) obj, zzgh);
            }
        }
        return zzy;
    }

    static int zzp(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzq(list) + (size * zzdj.zzy(i10 << 3));
    }

    static int zzq(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzee) {
            zzee zzee = (zzee) list;
            i10 = 0;
            while (i11 < size) {
                int zze2 = zzee.zze(i11);
                i10 += zzdj.zzy((zze2 >> 31) ^ (zze2 + zze2));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                int intValue = ((Integer) list.get(i11)).intValue();
                i12 = i10 + zzdj.zzy((intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
        }
        return i10;
    }

    static int zzr(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzs(list) + (size * zzdj.zzy(i10 << 3));
    }

    static int zzs(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfd) {
            zzfd zzfd = (zzfd) list;
            i10 = 0;
            while (i11 < size) {
                long zze2 = zzfd.zze(i11);
                i10 += zzdj.zzz((zze2 >> 63) ^ (zze2 + zze2));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                long longValue = ((Long) list.get(i11)).longValue();
                i12 = i10 + zzdj.zzz((longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
        }
        return i10;
    }

    static int zzt(int i10, List list) {
        int zzx;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int i12 = zzdj.zzb;
        boolean z10 = list instanceof zzew;
        int zzy = zzdj.zzy(i10 << 3) * size;
        if (z10) {
            zzew zzew = (zzew) list;
            while (i11 < size) {
                Object zzf = zzew.zzf(i11);
                if (zzf instanceof zzdb) {
                    int zzd2 = ((zzdb) zzf).zzd();
                    zzy += zzdj.zzy(zzd2) + zzd2;
                } else {
                    zzy += zzdj.zzx((String) zzf);
                }
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj instanceof zzdb) {
                    int zzd3 = ((zzdb) obj).zzd();
                    zzx = zzy + zzdj.zzy(zzd3) + zzd3;
                } else {
                    zzx = zzy + zzdj.zzx((String) obj);
                }
                i11++;
            }
        }
        return zzy;
    }

    static int zzu(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzv(list) + (size * zzdj.zzy(i10 << 3));
    }

    static int zzv(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzee) {
            zzee zzee = (zzee) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzdj.zzy(zzee.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzdj.zzy(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzw(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzx(list) + (size * zzdj.zzy(i10 << 3));
    }

    static int zzx(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfd) {
            zzfd zzfd = (zzfd) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzdj.zzz(zzfd.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzdj.zzz(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static zzgy zzy() {
        return zzc;
    }

    public static zzgy zzz() {
        return zzd;
    }
}
