package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

final class zzdi<T> implements zzdp<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzeq.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzdf zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzct zzl;
    private final zzeg zzm;
    private final zzbo zzn;
    private final int zzo;
    private final zzdk zzp;
    private final zzda zzq;

    private zzdi(int[] iArr, Object[] objArr, int i10, int i11, zzdf zzdf, int i12, boolean z10, int[] iArr2, int i13, int i14, zzdk zzdk, zzct zzct, zzeg zzeg, zzbo zzbo, zzda zzda) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzo = i12;
        boolean z11 = false;
        if (zzbo != null && zzbo.zzc(zzdf)) {
            z11 = true;
        }
        this.zzh = z11;
        this.zzi = iArr2;
        this.zzj = i13;
        this.zzk = i14;
        this.zzp = zzdk;
        this.zzl = zzct;
        this.zzm = zzeg;
        this.zzn = zzbo;
        this.zzg = zzdf;
        this.zzq = zzda;
    }

    private final zzce zzA(int i10) {
        int i11 = i10 / 3;
        return (zzce) this.zzd[i11 + i11 + 1];
    }

    private final zzdp zzB(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzdp zzdp = (zzdp) this.zzd[i12];
        if (zzdp != null) {
            return zzdp;
        }
        zzdp zzb2 = zzdn.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzb2;
        return zzb2;
    }

    private final Object zzC(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private final Object zzD(Object obj, int i10) {
        zzdp zzB = zzB(i10);
        int zzy = zzy(i10) & 1048575;
        if (!zzP(obj, i10)) {
            return zzB.zze();
        }
        Object object = zzb.getObject(obj, (long) zzy);
        if (zzS(object)) {
            return object;
        }
        Object zze2 = zzB.zze();
        if (object != null) {
            zzB.zzg(zze2, object);
        }
        return zze2;
    }

    private final Object zzE(Object obj, int i10, int i11) {
        zzdp zzB = zzB(i11);
        if (!zzT(obj, i10, i11)) {
            return zzB.zze();
        }
        Object object = zzb.getObject(obj, (long) (zzy(i11) & 1048575));
        if (zzS(object)) {
            return object;
        }
        Object zze2 = zzB.zze();
        if (object != null) {
            zzB.zzg(zze2, object);
        }
        return zze2;
    }

    private static Field zzF(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzG(Object obj) {
        if (!zzS(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzH(Object obj, Object obj2, int i10) {
        if (zzP(obj2, i10)) {
            Unsafe unsafe = zzb;
            long zzy = (long) (zzy(i10) & 1048575);
            Object object = unsafe.getObject(obj2, zzy);
            if (object != null) {
                zzdp zzB = zzB(i10);
                if (!zzP(obj, i10)) {
                    if (!zzS(object)) {
                        unsafe.putObject(obj, zzy, object);
                    } else {
                        Object zze2 = zzB.zze();
                        zzB.zzg(zze2, object);
                        unsafe.putObject(obj, zzy, zze2);
                    }
                    zzJ(obj, i10);
                    return;
                }
                Object object2 = unsafe.getObject(obj, zzy);
                if (!zzS(object2)) {
                    Object zze3 = zzB.zze();
                    zzB.zzg(zze3, object2);
                    unsafe.putObject(obj, zzy, zze3);
                    object2 = zze3;
                }
                zzB.zzg(object2, object);
                return;
            }
            int i11 = this.zzc[i10];
            String obj3 = obj2.toString();
            throw new IllegalStateException("Source subfield " + i11 + " is present but null: " + obj3);
        }
    }

    private final void zzI(Object obj, Object obj2, int i10) {
        int i11 = this.zzc[i10];
        if (zzT(obj2, i11, i10)) {
            Unsafe unsafe = zzb;
            long zzy = (long) (zzy(i10) & 1048575);
            Object object = unsafe.getObject(obj2, zzy);
            if (object != null) {
                zzdp zzB = zzB(i10);
                if (!zzT(obj, i11, i10)) {
                    if (!zzS(object)) {
                        unsafe.putObject(obj, zzy, object);
                    } else {
                        Object zze2 = zzB.zze();
                        zzB.zzg(zze2, object);
                        unsafe.putObject(obj, zzy, zze2);
                    }
                    zzK(obj, i11, i10);
                    return;
                }
                Object object2 = unsafe.getObject(obj, zzy);
                if (!zzS(object2)) {
                    Object zze3 = zzB.zze();
                    zzB.zzg(zze3, object2);
                    unsafe.putObject(obj, zzy, zze3);
                    object2 = zze3;
                }
                zzB.zzg(object2, object);
                return;
            }
            int i12 = this.zzc[i10];
            String obj3 = obj2.toString();
            throw new IllegalStateException("Source subfield " + i12 + " is present but null: " + obj3);
        }
    }

    private final void zzJ(Object obj, int i10) {
        int zzv = zzv(i10);
        long j10 = (long) (1048575 & zzv);
        if (j10 != 1048575) {
            zzeq.zzq(obj, j10, (1 << (zzv >>> 20)) | zzeq.zzc(obj, j10));
        }
    }

    private final void zzK(Object obj, int i10, int i11) {
        zzeq.zzq(obj, (long) (zzv(i11) & 1048575), i10);
    }

    private final void zzL(Object obj, int i10, Object obj2) {
        zzb.putObject(obj, (long) (zzy(i10) & 1048575), obj2);
        zzJ(obj, i10);
    }

    private final void zzM(Object obj, int i10, int i11, Object obj2) {
        zzb.putObject(obj, (long) (zzy(i11) & 1048575), obj2);
        zzK(obj, i10, i11);
    }

    private final void zzN(zzey zzey, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            zzcy zzcy = (zzcy) zzC(i11);
            throw null;
        }
    }

    private final boolean zzO(Object obj, Object obj2, int i10) {
        return zzP(obj, i10) == zzP(obj2, i10);
    }

    private final boolean zzP(Object obj, int i10) {
        int zzv = zzv(i10);
        long j10 = (long) (zzv & 1048575);
        if (j10 == 1048575) {
            int zzy = zzy(i10);
            long j11 = (long) (zzy & 1048575);
            switch (zzx(zzy)) {
                case 0:
                    return Double.doubleToRawLongBits(zzeq.zza(obj, j11)) != 0;
                case 1:
                    return Float.floatToRawIntBits(zzeq.zzb(obj, j11)) != 0;
                case 2:
                    return zzeq.zzd(obj, j11) != 0;
                case 3:
                    return zzeq.zzd(obj, j11) != 0;
                case 4:
                    return zzeq.zzc(obj, j11) != 0;
                case 5:
                    return zzeq.zzd(obj, j11) != 0;
                case 6:
                    return zzeq.zzc(obj, j11) != 0;
                case 7:
                    return zzeq.zzw(obj, j11);
                case 8:
                    Object zzf2 = zzeq.zzf(obj, j11);
                    if (zzf2 instanceof String) {
                        return !((String) zzf2).isEmpty();
                    }
                    if (zzf2 instanceof zzba) {
                        return !zzba.zzb.equals(zzf2);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return zzeq.zzf(obj, j11) != null;
                case 10:
                    return !zzba.zzb.equals(zzeq.zzf(obj, j11));
                case 11:
                    return zzeq.zzc(obj, j11) != 0;
                case 12:
                    return zzeq.zzc(obj, j11) != 0;
                case 13:
                    return zzeq.zzc(obj, j11) != 0;
                case 14:
                    return zzeq.zzd(obj, j11) != 0;
                case 15:
                    return zzeq.zzc(obj, j11) != 0;
                case 16:
                    return zzeq.zzd(obj, j11) != 0;
                case 17:
                    return zzeq.zzf(obj, j11) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            return (zzeq.zzc(obj, j10) & (1 << (zzv >>> 20))) != 0;
        }
    }

    private final boolean zzQ(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? zzP(obj, i10) : (i12 & i13) != 0;
    }

    private static boolean zzR(Object obj, int i10, zzdp zzdp) {
        return zzdp.zzk(zzeq.zzf(obj, (long) (i10 & 1048575)));
    }

    private static boolean zzS(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzcb) {
            return ((zzcb) obj).zzt();
        }
        return true;
    }

    private final boolean zzT(Object obj, int i10, int i11) {
        return zzeq.zzc(obj, (long) (zzv(i11) & 1048575)) == i10;
    }

    private static boolean zzU(Object obj, long j10) {
        return ((Boolean) zzeq.zzf(obj, j10)).booleanValue();
    }

    private static final void zzV(int i10, Object obj, zzey zzey) throws IOException {
        if (obj instanceof String) {
            zzey.zzF(i10, (String) obj);
        } else {
            zzey.zzd(i10, (zzba) obj);
        }
    }

    static zzeh zzd(Object obj) {
        zzcb zzcb = (zzcb) obj;
        zzeh zzeh = zzcb.zzc;
        if (zzeh != zzeh.zzc()) {
            return zzeh;
        }
        zzeh zzf2 = zzeh.zzf();
        zzcb.zzc = zzf2;
        return zzf2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:120:0x024f  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0252  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x026a  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x026d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.google.android.gms.internal.play_billing.zzdi zzl(java.lang.Class r30, com.google.android.gms.internal.play_billing.zzdc r31, com.google.android.gms.internal.play_billing.zzdk r32, com.google.android.gms.internal.play_billing.zzct r33, com.google.android.gms.internal.play_billing.zzeg r34, com.google.android.gms.internal.play_billing.zzbo r35, com.google.android.gms.internal.play_billing.zzda r36) {
        /*
            r0 = r31
            boolean r1 = r0 instanceof com.google.android.gms.internal.play_billing.zzdo
            if (r1 == 0) goto L_0x03e0
            com.google.android.gms.internal.play_billing.zzdo r0 = (com.google.android.gms.internal.play_billing.zzdo) r0
            java.lang.String r1 = r0.zzd()
            int r2 = r1.length()
            r3 = 0
            char r4 = r1.charAt(r3)
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r5) goto L_0x0025
            r4 = 1
        L_0x001b:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r5) goto L_0x0026
            r4 = r7
            goto L_0x001b
        L_0x0025:
            r7 = 1
        L_0x0026:
            int r4 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r5) goto L_0x0045
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x0032:
            int r10 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r5) goto L_0x0042
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r9
            r7 = r7 | r4
            int r9 = r9 + 13
            r4 = r10
            goto L_0x0032
        L_0x0042:
            int r4 = r4 << r9
            r7 = r7 | r4
            r4 = r10
        L_0x0045:
            if (r7 != 0) goto L_0x0057
            int[] r7 = zza
            r11 = r3
            r12 = r11
            r13 = r12
            r14 = r13
            r16 = r14
            r18 = r16
            r17 = r7
            r7 = r18
            goto L_0x0167
        L_0x0057:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r5) goto L_0x0076
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x0063:
            int r10 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r5) goto L_0x0073
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r9
            r4 = r4 | r7
            int r9 = r9 + 13
            r7 = r10
            goto L_0x0063
        L_0x0073:
            int r7 = r7 << r9
            r4 = r4 | r7
            r7 = r10
        L_0x0076:
            int r9 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r5) goto L_0x0095
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L_0x0082:
            int r11 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r5) goto L_0x0092
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r7 = r7 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L_0x0082
        L_0x0092:
            int r9 = r9 << r10
            r7 = r7 | r9
            r9 = r11
        L_0x0095:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r5) goto L_0x00b4
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L_0x00a1:
            int r12 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r5) goto L_0x00b1
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L_0x00a1
        L_0x00b1:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        L_0x00b4:
            int r11 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r5) goto L_0x00d3
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L_0x00c0:
            int r13 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r5) goto L_0x00d0
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto L_0x00c0
        L_0x00d0:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        L_0x00d3:
            int r12 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r5) goto L_0x00f2
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        L_0x00df:
            int r14 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r5) goto L_0x00ef
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto L_0x00df
        L_0x00ef:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L_0x00f2:
            int r13 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r5) goto L_0x0111
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x00fe:
            int r15 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r5) goto L_0x010e
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L_0x00fe
        L_0x010e:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L_0x0111:
            int r14 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r5) goto L_0x0132
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L_0x011d:
            int r16 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r5) goto L_0x012e
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L_0x011d
        L_0x012e:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L_0x0132:
            int r15 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r5) goto L_0x0155
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L_0x013e:
            int r17 = r15 + 1
            char r15 = r1.charAt(r15)
            if (r15 < r5) goto L_0x0150
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r15 = r15 << r16
            r14 = r14 | r15
            int r16 = r16 + 13
            r15 = r17
            goto L_0x013e
        L_0x0150:
            int r15 = r15 << r16
            r14 = r14 | r15
            r15 = r17
        L_0x0155:
            int r16 = r14 + r12
            int r13 = r16 + r13
            int r16 = r4 + r4
            int r16 = r16 + r7
            int[] r7 = new int[r13]
            r17 = r7
            r13 = r9
            r18 = r14
            r7 = r4
            r14 = r10
            r4 = r15
        L_0x0167:
            sun.misc.Unsafe r9 = zzb
            java.lang.Object[] r10 = r0.zze()
            com.google.android.gms.internal.play_billing.zzdf r15 = r0.zza()
            java.lang.Class r15 = r15.getClass()
            int r19 = r18 + r12
            int r12 = r11 + r11
            int r11 = r11 * 3
            int[] r11 = new int[r11]
            java.lang.Object[] r12 = new java.lang.Object[r12]
            r20 = r3
            r21 = r20
            r22 = r18
            r23 = r19
        L_0x0187:
            if (r4 >= r2) goto L_0x03bb
            int r24 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r5) goto L_0x01af
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r3 = r24
            r24 = 13
        L_0x0197:
            int r25 = r3 + 1
            char r3 = r1.charAt(r3)
            if (r3 < r5) goto L_0x01a9
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            int r3 = r3 << r24
            r4 = r4 | r3
            int r24 = r24 + 13
            r3 = r25
            goto L_0x0197
        L_0x01a9:
            int r3 = r3 << r24
            r4 = r4 | r3
            r3 = r25
            goto L_0x01b1
        L_0x01af:
            r3 = r24
        L_0x01b1:
            int r24 = r3 + 1
            char r3 = r1.charAt(r3)
            if (r3 < r5) goto L_0x01d7
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            r8 = r24
            r24 = 13
        L_0x01bf:
            int r25 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r5) goto L_0x01d1
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r24
            r3 = r3 | r8
            int r24 = r24 + 13
            r8 = r25
            goto L_0x01bf
        L_0x01d1:
            int r8 = r8 << r24
            r3 = r3 | r8
            r8 = r25
            goto L_0x01d9
        L_0x01d7:
            r8 = r24
        L_0x01d9:
            r6 = r3 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L_0x01e3
            int r6 = r20 + 1
            r17[r20] = r21
            r20 = r6
        L_0x01e3:
            r6 = r3 & 255(0xff, float:3.57E-43)
            r5 = 51
            if (r6 < r5) goto L_0x0285
            int r5 = r8 + 1
            char r8 = r1.charAt(r8)
            r26 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r8 < r2) goto L_0x0214
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r28 = 13
        L_0x01fa:
            int r29 = r5 + 1
            char r5 = r1.charAt(r5)
            if (r5 < r2) goto L_0x020f
            r2 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r28
            r8 = r8 | r2
            int r28 = r28 + 13
            r5 = r29
            r2 = 55296(0xd800, float:7.7486E-41)
            goto L_0x01fa
        L_0x020f:
            int r2 = r5 << r28
            r8 = r8 | r2
            r5 = r29
        L_0x0214:
            int r2 = r6 + -51
            r28 = r5
            r5 = 9
            if (r2 == r5) goto L_0x023b
            r5 = 17
            if (r2 != r5) goto L_0x0221
            goto L_0x023b
        L_0x0221:
            r5 = 12
            if (r2 != r5) goto L_0x0248
            int r2 = r0.zzc()
            r5 = 1
            if (r2 == r5) goto L_0x0230
            r2 = r3 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L_0x0248
        L_0x0230:
            int r2 = r21 / 3
            int r2 = r2 + r2
            int r2 = r2 + r5
            int r5 = r16 + 1
            r16 = r10[r16]
            r12[r2] = r16
            goto L_0x0246
        L_0x023b:
            int r2 = r21 / 3
            int r2 = r2 + r2
            r5 = 1
            int r2 = r2 + r5
            int r5 = r16 + 1
            r16 = r10[r16]
            r12[r2] = r16
        L_0x0246:
            r16 = r5
        L_0x0248:
            int r8 = r8 + r8
            r2 = r10[r8]
            boolean r5 = r2 instanceof java.lang.reflect.Field
            if (r5 == 0) goto L_0x0252
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            goto L_0x025a
        L_0x0252:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.reflect.Field r2 = zzF(r15, r2)
            r10[r8] = r2
        L_0x025a:
            r5 = r13
            r29 = r14
            long r13 = r9.objectFieldOffset(r2)
            int r2 = (int) r13
            int r8 = r8 + 1
            r13 = r10[r8]
            boolean r14 = r13 instanceof java.lang.reflect.Field
            if (r14 == 0) goto L_0x026d
            java.lang.reflect.Field r13 = (java.lang.reflect.Field) r13
            goto L_0x0275
        L_0x026d:
            java.lang.String r13 = (java.lang.String) r13
            java.lang.reflect.Field r13 = zzF(r15, r13)
            r10[r8] = r13
        L_0x0275:
            long r13 = r9.objectFieldOffset(r13)
            int r8 = (int) r13
            r27 = r5
            r24 = r8
            r25 = r28
            r8 = 0
            r28 = r1
            goto L_0x0386
        L_0x0285:
            r26 = r2
            r5 = r13
            r29 = r14
            int r2 = r16 + 1
            r13 = r10[r16]
            java.lang.String r13 = (java.lang.String) r13
            java.lang.reflect.Field r13 = zzF(r15, r13)
            r14 = 9
            if (r6 == r14) goto L_0x0307
            r14 = 17
            if (r6 != r14) goto L_0x029e
            goto L_0x0307
        L_0x029e:
            r14 = 27
            if (r6 == r14) goto L_0x02f7
            r14 = 49
            if (r6 != r14) goto L_0x02a7
            goto L_0x02f7
        L_0x02a7:
            r14 = 12
            if (r6 == r14) goto L_0x02df
            r14 = 30
            if (r6 == r14) goto L_0x02df
            r14 = 44
            if (r6 != r14) goto L_0x02b4
            goto L_0x02df
        L_0x02b4:
            r14 = 50
            if (r6 != r14) goto L_0x02db
            int r14 = r22 + 1
            r17[r22] = r21
            int r22 = r21 / 3
            int r27 = r2 + 1
            r2 = r10[r2]
            int r22 = r22 + r22
            r12[r22] = r2
            r2 = r3 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L_0x02d7
            int r22 = r22 + 1
            int r2 = r27 + 1
            r27 = r10[r27]
            r12[r22] = r27
            r27 = r5
            r22 = r14
            goto L_0x02dd
        L_0x02d7:
            r22 = r14
            r2 = r27
        L_0x02db:
            r27 = r5
        L_0x02dd:
            r5 = 1
            goto L_0x0314
        L_0x02df:
            int r14 = r0.zzc()
            r27 = r5
            r5 = 1
            if (r14 == r5) goto L_0x02ec
            r14 = r3 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0314
        L_0x02ec:
            int r14 = r21 / 3
            int r14 = r14 + r14
            int r14 = r14 + r5
            int r24 = r2 + 1
            r2 = r10[r2]
            r12[r14] = r2
            goto L_0x0304
        L_0x02f7:
            r27 = r5
            r5 = 1
            int r14 = r21 / 3
            int r14 = r14 + r14
            int r14 = r14 + r5
            int r24 = r2 + 1
            r2 = r10[r2]
            r12[r14] = r2
        L_0x0304:
            r2 = r24
            goto L_0x0314
        L_0x0307:
            r27 = r5
            r5 = 1
            int r14 = r21 / 3
            int r14 = r14 + r14
            int r14 = r14 + r5
            java.lang.Class r24 = r13.getType()
            r12[r14] = r24
        L_0x0314:
            long r13 = r9.objectFieldOffset(r13)
            int r13 = (int) r13
            r14 = r3 & 4096(0x1000, float:5.74E-42)
            r24 = 1048575(0xfffff, float:1.469367E-39)
            if (r14 == 0) goto L_0x036f
            r14 = 17
            if (r6 > r14) goto L_0x036f
            int r14 = r8 + 1
            char r8 = r1.charAt(r8)
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r8 < r5) goto L_0x0349
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r24 = 13
        L_0x0333:
            int r25 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r5) goto L_0x0345
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r24
            r8 = r8 | r14
            int r24 = r24 + 13
            r14 = r25
            goto L_0x0333
        L_0x0345:
            int r14 = r14 << r24
            r8 = r8 | r14
            goto L_0x034b
        L_0x0349:
            r25 = r14
        L_0x034b:
            int r14 = r7 + r7
            int r24 = r8 / 32
            int r14 = r14 + r24
            r5 = r10[r14]
            r28 = r1
            boolean r1 = r5 instanceof java.lang.reflect.Field
            if (r1 == 0) goto L_0x035c
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            goto L_0x0364
        L_0x035c:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.reflect.Field r5 = zzF(r15, r5)
            r10[r14] = r5
        L_0x0364:
            r14 = r2
            long r1 = r9.objectFieldOffset(r5)
            int r1 = (int) r1
            int r8 = r8 % 32
            r24 = r1
            goto L_0x0375
        L_0x036f:
            r28 = r1
            r14 = r2
            r25 = r8
            r8 = 0
        L_0x0375:
            r1 = 18
            if (r6 < r1) goto L_0x0383
            r1 = 49
            if (r6 > r1) goto L_0x0383
            int r1 = r23 + 1
            r17[r23] = r13
            r23 = r1
        L_0x0383:
            r2 = r13
            r16 = r14
        L_0x0386:
            int r1 = r21 + 1
            r11[r21] = r4
            int r4 = r1 + 1
            r5 = r3 & 512(0x200, float:7.175E-43)
            if (r5 == 0) goto L_0x0393
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0394
        L_0x0393:
            r5 = 0
        L_0x0394:
            r3 = r3 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L_0x039b
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x039c
        L_0x039b:
            r3 = 0
        L_0x039c:
            int r6 = r6 << 20
            r3 = r3 | r5
            r3 = r3 | r6
            r2 = r2 | r3
            r11[r1] = r2
            int r21 = r4 + 1
            int r1 = r8 << 20
            r1 = r1 | r24
            r11[r4] = r1
            r4 = r25
            r2 = r26
            r13 = r27
            r1 = r28
            r14 = r29
            r3 = 0
            r5 = 55296(0xd800, float:7.7486E-41)
            goto L_0x0187
        L_0x03bb:
            r27 = r13
            r29 = r14
            com.google.android.gms.internal.play_billing.zzdi r1 = new com.google.android.gms.internal.play_billing.zzdi
            com.google.android.gms.internal.play_billing.zzdf r14 = r0.zza()
            int r15 = r0.zzc()
            r16 = 0
            r9 = r1
            r10 = r11
            r11 = r12
            r12 = r27
            r13 = r29
            r20 = r32
            r21 = r33
            r22 = r34
            r23 = r35
            r24 = r36
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return r1
        L_0x03e0:
            com.google.android.gms.internal.play_billing.zzed r0 = (com.google.android.gms.internal.play_billing.zzed) r0
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zzl(java.lang.Class, com.google.android.gms.internal.play_billing.zzdc, com.google.android.gms.internal.play_billing.zzdk, com.google.android.gms.internal.play_billing.zzct, com.google.android.gms.internal.play_billing.zzeg, com.google.android.gms.internal.play_billing.zzbo, com.google.android.gms.internal.play_billing.zzda):com.google.android.gms.internal.play_billing.zzdi");
    }

    private static double zzm(Object obj, long j10) {
        return ((Double) zzeq.zzf(obj, j10)).doubleValue();
    }

    private static float zzn(Object obj, long j10) {
        return ((Float) zzeq.zzf(obj, j10)).floatValue();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0296, code lost:
        r6 = r6 + r3;
        r12 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x02ca, code lost:
        r6 = r6 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x038f, code lost:
        r9 = com.google.android.gms.internal.play_billing.zzbi.zzb;
        r3 = ((com.google.android.gms.internal.play_billing.zzba) r3).zzd();
        r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r11 << 3) + (com.google.android.gms.internal.play_billing.zzbi.zzx(r3) + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x03ee, code lost:
        r4 = r11 << 3;
        r3 = com.google.android.gms.internal.play_billing.zzbi.zzu(r2.getInt(r1, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x03f8, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0408, code lost:
        r3 = com.google.android.gms.internal.play_billing.zzbi.zzy(r2.getLong(r1, r3));
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r11 << 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0416, code lost:
        r6 = r6 + (r4 + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x041e, code lost:
        r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r11 << 3) + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x042d, code lost:
        r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r11 << 3) + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0437, code lost:
        r5 = r5 + 3;
        r4 = 1048575;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0090, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0098, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a0, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0125;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c0, code lost:
        r9 = com.google.android.gms.internal.play_billing.zzbi.zzb;
        r3 = ((com.google.android.gms.internal.play_billing.zzba) r3).zzd();
        r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r11 << 3) + (com.google.android.gms.internal.play_billing.zzbi.zzx(r3) + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0115, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x011c, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0123, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0125;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0125, code lost:
        r4 = r11 << 3;
        r3 = com.google.android.gms.internal.play_billing.zzbi.zzu(zzp(r1, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x012f, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0139, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0140, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0142, code lost:
        r3 = com.google.android.gms.internal.play_billing.zzbi.zzy(zzz(r1, r3));
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r11 << 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0156, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0158, code lost:
        r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r11 << 3) + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0166, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0168, code lost:
        r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r11 << 3) + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0199, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01a7, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01b5, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01c3, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01d1, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01df, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01ef, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01fc, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0209, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0216, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0223, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0230, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x023d, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x024a, code lost:
        if (r3 > 0) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x024c, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r11 << 3) + com.google.android.gms.internal.play_billing.zzbi.zzx(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0257, code lost:
        r6 = r6 + (r4 + r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zzo(java.lang.Object r16) {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            sun.misc.Unsafe r2 = zzb
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r4
            r5 = 0
            r6 = 0
            r8 = 0
        L_0x000c:
            int[] r9 = r0.zzc
            int r9 = r9.length
            if (r5 >= r9) goto L_0x043e
            int r9 = r15.zzy(r5)
            int[] r10 = r0.zzc
            r11 = r10[r5]
            int r12 = zzx(r9)
            r13 = 17
            r14 = 1
            if (r12 > r13) goto L_0x0035
            int r13 = r5 + 2
            r10 = r10[r13]
            r13 = r10 & r4
            int r10 = r10 >>> 20
            if (r13 == r7) goto L_0x0032
            long r7 = (long) r13
            int r8 = r2.getInt(r1, r7)
            r7 = r13
        L_0x0032:
            int r10 = r14 << r10
            goto L_0x0036
        L_0x0035:
            r10 = 0
        L_0x0036:
            r9 = r9 & r4
            long r3 = (long) r9
            r9 = 63
            switch(r12) {
                case 0: goto L_0x0428;
                case 1: goto L_0x0419;
                case 2: goto L_0x0403;
                case 3: goto L_0x03fd;
                case 4: goto L_0x03e9;
                case 5: goto L_0x03e3;
                case 6: goto L_0x03dd;
                case 7: goto L_0x03cf;
                case 8: goto L_0x03b8;
                case 9: goto L_0x03a5;
                case 10: goto L_0x0386;
                case 11: goto L_0x0375;
                case 12: goto L_0x036e;
                case 13: goto L_0x0367;
                case 14: goto L_0x0360;
                case 15: goto L_0x0346;
                case 16: goto L_0x032c;
                case 17: goto L_0x0318;
                case 18: goto L_0x030a;
                case 19: goto L_0x02fe;
                case 20: goto L_0x02f2;
                case 21: goto L_0x02e6;
                case 22: goto L_0x02da;
                case 23: goto L_0x030a;
                case 24: goto L_0x02fe;
                case 25: goto L_0x02ce;
                case 26: goto L_0x02c0;
                case 27: goto L_0x02b1;
                case 28: goto L_0x02a6;
                case 29: goto L_0x029a;
                case 30: goto L_0x028b;
                case 31: goto L_0x027f;
                case 32: goto L_0x0273;
                case 33: goto L_0x0267;
                case 34: goto L_0x025b;
                case 35: goto L_0x0240;
                case 36: goto L_0x0233;
                case 37: goto L_0x0226;
                case 38: goto L_0x0219;
                case 39: goto L_0x020c;
                case 40: goto L_0x01ff;
                case 41: goto L_0x01f2;
                case 42: goto L_0x01e3;
                case 43: goto L_0x01d5;
                case 44: goto L_0x01c7;
                case 45: goto L_0x01b9;
                case 46: goto L_0x01ab;
                case 47: goto L_0x019d;
                case 48: goto L_0x018f;
                case 49: goto L_0x017f;
                case 50: goto L_0x0172;
                case 51: goto L_0x0162;
                case 52: goto L_0x0152;
                case 53: goto L_0x013c;
                case 54: goto L_0x0135;
                case 55: goto L_0x011f;
                case 56: goto L_0x0118;
                case 57: goto L_0x0111;
                case 58: goto L_0x0102;
                case 59: goto L_0x00ea;
                case 60: goto L_0x00d6;
                case 61: goto L_0x00b6;
                case 62: goto L_0x00a4;
                case 63: goto L_0x009c;
                case 64: goto L_0x0094;
                case 65: goto L_0x008c;
                case 66: goto L_0x0071;
                case 67: goto L_0x0055;
                case 68: goto L_0x003f;
                default: goto L_0x003d;
            }
        L_0x003d:
            goto L_0x02cb
        L_0x003f:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.play_billing.zzdf r3 = (com.google.android.gms.internal.play_billing.zzdf) r3
            com.google.android.gms.internal.play_billing.zzdp r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzt(r11, r3, r4)
            goto L_0x02ca
        L_0x0055:
            boolean r10 = r15.zzT(r1, r11, r5)
            if (r10 == 0) goto L_0x02cb
            long r3 = zzz(r1, r3)
            int r10 = r11 << 3
            long r11 = r3 + r3
            long r3 = r3 >> r9
            int r9 = com.google.android.gms.internal.play_billing.zzbi.zzx(r10)
            long r3 = r3 ^ r11
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzy(r3)
            int r9 = r9 + r3
            int r6 = r6 + r9
            goto L_0x02cb
        L_0x0071:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            int r3 = zzp(r1, r3)
            int r4 = r11 << 3
            int r9 = r3 + r3
            int r3 = r3 >> 31
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            r3 = r3 ^ r9
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            goto L_0x0257
        L_0x008c:
            boolean r3 = r15.zzT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cb
            goto L_0x0168
        L_0x0094:
            boolean r3 = r15.zzT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cb
            goto L_0x0158
        L_0x009c:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            goto L_0x0125
        L_0x00a4:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            int r3 = zzp(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            goto L_0x012f
        L_0x00b6:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            java.lang.Object r3 = r2.getObject(r1, r3)
        L_0x00c0:
            com.google.android.gms.internal.play_billing.zzba r3 = (com.google.android.gms.internal.play_billing.zzba) r3
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.play_billing.zzbi.zzb
            int r3 = r3.zzd()
            int r9 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            int r9 = r9 + r3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            int r3 = r3 + r9
            goto L_0x02ca
        L_0x00d6:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.play_billing.zzdp r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzn(r11, r3, r4)
            goto L_0x02ca
        L_0x00ea:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            java.lang.Object r3 = r2.getObject(r1, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.play_billing.zzba
            if (r4 == 0) goto L_0x00f9
            goto L_0x00c0
        L_0x00f9:
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzw(r3)
            goto L_0x012f
        L_0x0102:
            boolean r3 = r15.zzT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cb
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            int r3 = r3 + r14
            goto L_0x02ca
        L_0x0111:
            boolean r3 = r15.zzT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cb
            goto L_0x0158
        L_0x0118:
            boolean r3 = r15.zzT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cb
            goto L_0x0168
        L_0x011f:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
        L_0x0125:
            int r3 = zzp(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzu(r3)
        L_0x012f:
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            goto L_0x0257
        L_0x0135:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            goto L_0x0142
        L_0x013c:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
        L_0x0142:
            long r3 = zzz(r1, r3)
            int r9 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzy(r3)
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r9)
            goto L_0x0257
        L_0x0152:
            boolean r3 = r15.zzT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cb
        L_0x0158:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            int r3 = r3 + 4
            goto L_0x02ca
        L_0x0162:
            boolean r3 = r15.zzT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cb
        L_0x0168:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            int r3 = r3 + 8
            goto L_0x02ca
        L_0x0172:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.lang.Object r4 = r15.zzC(r5)
            com.google.android.gms.internal.play_billing.zzda.zza(r11, r3, r4)
            goto L_0x02cb
        L_0x017f:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.play_billing.zzdp r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzi(r11, r3, r4)
            goto L_0x02ca
        L_0x018f:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzs(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x019d:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzq(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01ab:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzh(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01b9:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzf(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01c7:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzd(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01d5:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzv(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01e3:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zza
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01f2:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzf(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01ff:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzh(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x020c:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzk(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x0219:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzx(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x0226:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzm(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x0233:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzf(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x0240:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzh(r3)
            if (r3 <= 0) goto L_0x02cb
        L_0x024c:
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            int r4 = r4 + r9
        L_0x0257:
            int r4 = r4 + r3
            int r6 = r6 + r4
            goto L_0x02cb
        L_0x025b:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            r9 = 0
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzr(r11, r3, r9)
            goto L_0x0296
        L_0x0267:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzp(r11, r3, r9)
            goto L_0x0296
        L_0x0273:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzg(r11, r3, r9)
            goto L_0x0296
        L_0x027f:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zze(r11, r3, r9)
            goto L_0x0296
        L_0x028b:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzc(r11, r3, r9)
        L_0x0296:
            int r6 = r6 + r3
            r12 = r9
            goto L_0x0437
        L_0x029a:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzu(r11, r3, r9)
            goto L_0x02ca
        L_0x02a6:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzb(r11, r3)
            goto L_0x02ca
        L_0x02b1:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.play_billing.zzdp r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzo(r11, r3, r4)
            goto L_0x02ca
        L_0x02c0:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzt(r11, r3)
        L_0x02ca:
            int r6 = r6 + r3
        L_0x02cb:
            r12 = 0
            goto L_0x0437
        L_0x02ce:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            r12 = 0
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zza(r11, r3, r12)
            goto L_0x0315
        L_0x02da:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzj(r11, r3, r12)
            goto L_0x0315
        L_0x02e6:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzw(r11, r3, r12)
            goto L_0x0315
        L_0x02f2:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzl(r11, r3, r12)
            goto L_0x0315
        L_0x02fe:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zze(r11, r3, r12)
            goto L_0x0315
        L_0x030a:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzg(r11, r3, r12)
        L_0x0315:
            int r6 = r6 + r3
            goto L_0x0437
        L_0x0318:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.play_billing.zzdf r3 = (com.google.android.gms.internal.play_billing.zzdf) r3
            com.google.android.gms.internal.play_billing.zzdp r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzt(r11, r3, r4)
            goto L_0x0315
        L_0x032c:
            r12 = 0
            r10 = r10 & r8
            if (r10 == 0) goto L_0x0437
            long r3 = r2.getLong(r1, r3)
            int r10 = r11 << 3
            long r13 = r3 + r3
            long r3 = r3 >> r9
            int r9 = com.google.android.gms.internal.play_billing.zzbi.zzx(r10)
            long r3 = r3 ^ r13
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzy(r3)
            int r9 = r9 + r3
            int r6 = r6 + r9
            goto L_0x0437
        L_0x0346:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            int r3 = r2.getInt(r1, r3)
            int r4 = r11 << 3
            int r9 = r3 + r3
            int r3 = r3 >> 31
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            r3 = r3 ^ r9
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            goto L_0x0416
        L_0x0360:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0437
            goto L_0x042d
        L_0x0367:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0437
            goto L_0x041e
        L_0x036e:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            goto L_0x03ee
        L_0x0375:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            int r3 = r2.getInt(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            goto L_0x03f8
        L_0x0386:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            java.lang.Object r3 = r2.getObject(r1, r3)
        L_0x038f:
            com.google.android.gms.internal.play_billing.zzba r3 = (com.google.android.gms.internal.play_billing.zzba) r3
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.play_billing.zzbi.zzb
            int r3 = r3.zzd()
            int r9 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            int r9 = r9 + r3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            int r3 = r3 + r9
            goto L_0x0315
        L_0x03a5:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.play_billing.zzdp r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.play_billing.zzdr.zzn(r11, r3, r4)
            goto L_0x0315
        L_0x03b8:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            java.lang.Object r3 = r2.getObject(r1, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.play_billing.zzba
            if (r4 == 0) goto L_0x03c6
            goto L_0x038f
        L_0x03c6:
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzw(r3)
            goto L_0x03f8
        L_0x03cf:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0437
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            int r3 = r3 + r14
            goto L_0x0315
        L_0x03dd:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0437
            goto L_0x041e
        L_0x03e3:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0437
            goto L_0x042d
        L_0x03e9:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
        L_0x03ee:
            int r3 = r2.getInt(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzu(r3)
        L_0x03f8:
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            goto L_0x0416
        L_0x03fd:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            goto L_0x0408
        L_0x0403:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
        L_0x0408:
            long r3 = r2.getLong(r1, r3)
            int r9 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzy(r3)
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r9)
        L_0x0416:
            int r4 = r4 + r3
            int r6 = r6 + r4
            goto L_0x0437
        L_0x0419:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0437
        L_0x041e:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            int r3 = r3 + 4
            goto L_0x0315
        L_0x0428:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0437
        L_0x042d:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.play_billing.zzbi.zzx(r3)
            int r3 = r3 + 8
            goto L_0x0315
        L_0x0437:
            int r5 = r5 + 3
            r4 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x000c
        L_0x043e:
            com.google.android.gms.internal.play_billing.zzeg r2 = r0.zzm
            java.lang.Object r3 = r2.zzd(r1)
            int r2 = r2.zza(r3)
            int r6 = r6 + r2
            boolean r2 = r0.zzh
            if (r2 != 0) goto L_0x044e
            return r6
        L_0x044e:
            com.google.android.gms.internal.play_billing.zzbo r2 = r0.zzn
            r2.zza(r1)
            r1 = 0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zzo(java.lang.Object):int");
    }

    private static int zzp(Object obj, long j10) {
        return ((Integer) zzeq.zzf(obj, j10)).intValue();
    }

    private final int zzq(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, zzan zzan) throws IOException {
        Unsafe unsafe = zzb;
        Object zzC = zzC(i12);
        Object object = unsafe.getObject(obj, j10);
        if (!((zzcz) object).zze()) {
            zzcz zzb2 = zzcz.zza().zzb();
            zzda.zzb(zzb2, object);
            unsafe.putObject(obj, j10, zzb2);
        }
        zzcy zzcy = (zzcy) zzC;
        throw null;
    }

    private final int zzr(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zzan zzan) throws IOException {
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i18 = i10;
        int i19 = i12;
        int i20 = i13;
        int i21 = i14;
        long j11 = j10;
        int i22 = i17;
        zzan zzan2 = zzan;
        Unsafe unsafe = zzb;
        long j12 = (long) (this.zzc[i22 + 2] & 1048575);
        switch (i16) {
            case 51:
                if (i21 == 1) {
                    unsafe.putObject(obj2, j11, Double.valueOf(Double.longBitsToDouble(zzao.zzp(bArr, i10))));
                    int i23 = i18 + 8;
                    unsafe.putInt(obj2, j12, i20);
                    return i23;
                }
                break;
            case 52:
                if (i21 == 5) {
                    unsafe.putObject(obj2, j11, Float.valueOf(Float.intBitsToFloat(zzao.zzb(bArr, i10))));
                    int i24 = i18 + 4;
                    unsafe.putInt(obj2, j12, i20);
                    return i24;
                }
                break;
            case 53:
            case 54:
                if (i21 == 0) {
                    int zzm2 = zzao.zzm(bArr2, i18, zzan2);
                    unsafe.putObject(obj2, j11, Long.valueOf(zzan2.zzb));
                    unsafe.putInt(obj2, j12, i20);
                    return zzm2;
                }
                break;
            case 55:
            case 62:
                if (i21 == 0) {
                    int zzj2 = zzao.zzj(bArr2, i18, zzan2);
                    unsafe.putObject(obj2, j11, Integer.valueOf(zzan2.zza));
                    unsafe.putInt(obj2, j12, i20);
                    return zzj2;
                }
                break;
            case 56:
            case 65:
                if (i21 == 1) {
                    unsafe.putObject(obj2, j11, Long.valueOf(zzao.zzp(bArr, i10)));
                    int i25 = i18 + 8;
                    unsafe.putInt(obj2, j12, i20);
                    return i25;
                }
                break;
            case 57:
            case 64:
                if (i21 == 5) {
                    unsafe.putObject(obj2, j11, Integer.valueOf(zzao.zzb(bArr, i10)));
                    int i26 = i18 + 4;
                    unsafe.putInt(obj2, j12, i20);
                    return i26;
                }
                break;
            case 58:
                if (i21 == 0) {
                    int zzm3 = zzao.zzm(bArr2, i18, zzan2);
                    unsafe.putObject(obj2, j11, Boolean.valueOf(zzan2.zzb != 0));
                    unsafe.putInt(obj2, j12, i20);
                    return zzm3;
                }
                break;
            case 59:
                if (i21 == 2) {
                    int zzj3 = zzao.zzj(bArr2, i18, zzan2);
                    int i27 = zzan2.zza;
                    if (i27 == 0) {
                        unsafe.putObject(obj2, j11, "");
                    } else if ((i15 & 536870912) == 0 || zzev.zze(bArr2, zzj3, zzj3 + i27)) {
                        unsafe.putObject(obj2, j11, new String(bArr2, zzj3, i27, zzcg.zzb));
                        zzj3 += i27;
                    } else {
                        throw zzci.zzc();
                    }
                    unsafe.putInt(obj2, j12, i20);
                    return zzj3;
                }
                break;
            case 60:
                if (i21 == 2) {
                    Object zzE = zzE(obj2, i20, i22);
                    int zzo2 = zzao.zzo(zzE, zzB(i22), bArr, i10, i11, zzan);
                    zzM(obj2, i20, i22, zzE);
                    return zzo2;
                }
                break;
            case 61:
                if (i21 == 2) {
                    int zza2 = zzao.zza(bArr2, i18, zzan2);
                    unsafe.putObject(obj2, j11, zzan2.zzc);
                    unsafe.putInt(obj2, j12, i20);
                    return zza2;
                }
                break;
            case 63:
                if (i21 == 0) {
                    int zzj4 = zzao.zzj(bArr2, i18, zzan2);
                    int i28 = zzan2.zza;
                    zzce zzA = zzA(i22);
                    if (zzA == null || zzA.zza(i28)) {
                        unsafe.putObject(obj2, j11, Integer.valueOf(i28));
                        unsafe.putInt(obj2, j12, i20);
                    } else {
                        zzd(obj).zzj(i19, Long.valueOf((long) i28));
                    }
                    return zzj4;
                }
                break;
            case 66:
                if (i21 == 0) {
                    int zzj5 = zzao.zzj(bArr2, i18, zzan2);
                    unsafe.putObject(obj2, j11, Integer.valueOf(zzbe.zzb(zzan2.zza)));
                    unsafe.putInt(obj2, j12, i20);
                    return zzj5;
                }
                break;
            case 67:
                if (i21 == 0) {
                    int zzm4 = zzao.zzm(bArr2, i18, zzan2);
                    unsafe.putObject(obj2, j11, Long.valueOf(zzbe.zzc(zzan2.zzb)));
                    unsafe.putInt(obj2, j12, i20);
                    return zzm4;
                }
                break;
            case 68:
                if (i21 == 3) {
                    Object zzE2 = zzE(obj2, i20, i22);
                    int zzn2 = zzao.zzn(zzE2, zzB(i22), bArr, i10, i11, (i19 & -8) | 4, zzan);
                    zzM(obj2, i20, i22, zzE2);
                    return zzn2;
                }
                break;
        }
        return i18;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:154:0x02a0, code lost:
        if (r7.zzb != 0) goto L_0x02a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x02a2, code lost:
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x02a4, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x02a5, code lost:
        r13.zze(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x02a8, code lost:
        if (r1 >= r5) goto L_0x02be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x02aa, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x02b0, code lost:
        if (r2 == r7.zza) goto L_0x02b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x02b3, code lost:
        r1 = com.google.android.gms.internal.play_billing.zzao.zzm(r3, r4, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x02bb, code lost:
        if (r7.zzb == 0) goto L_0x02a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x02be, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x016e, code lost:
        if (r4 == 0) goto L_0x0170;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0170, code lost:
        r13.add(com.google.android.gms.internal.play_billing.zzba.zzb);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0176, code lost:
        r13.add(com.google.android.gms.internal.play_billing.zzba.zzl(r3, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x017e, code lost:
        if (r1 >= r5) goto L_0x01a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0180, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0186, code lost:
        if (r2 == r7.zza) goto L_0x0189;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0189, code lost:
        r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7);
        r4 = r7.zza;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x018f, code lost:
        if (r4 < 0) goto L_0x019d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0193, code lost:
        if (r4 > (r3.length - r1)) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0195, code lost:
        if (r4 != 0) goto L_0x0176;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x019c, code lost:
        throw com.google.android.gms.internal.play_billing.zzci.zzg();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01a1, code lost:
        throw com.google.android.gms.internal.play_billing.zzci.zzd();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01a2, code lost:
        return r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01ee  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0236  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zzs(java.lang.Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, long r25, int r27, long r28, com.google.android.gms.internal.play_billing.zzan r30) throws java.io.IOException {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r2 = r21
            r8 = r22
            r6 = r23
            r9 = r24
            r10 = r28
            r7 = r30
            sun.misc.Unsafe r12 = zzb
            java.lang.Object r13 = r12.getObject(r1, r10)
            com.google.android.gms.internal.play_billing.zzcf r13 = (com.google.android.gms.internal.play_billing.zzcf) r13
            boolean r14 = r13.zzc()
            if (r14 != 0) goto L_0x0035
            int r14 = r13.size()
            if (r14 != 0) goto L_0x002d
            r14 = 10
            goto L_0x002e
        L_0x002d:
            int r14 = r14 + r14
        L_0x002e:
            com.google.android.gms.internal.play_billing.zzcf r13 = r13.zzd(r14)
            r12.putObject(r1, r10, r13)
        L_0x0035:
            r10 = 5
            r11 = 0
            r15 = 1
            r14 = 2
            switch(r27) {
                case 18: goto L_0x03d2;
                case 19: goto L_0x038c;
                case 20: goto L_0x0354;
                case 21: goto L_0x0354;
                case 22: goto L_0x033b;
                case 23: goto L_0x02fd;
                case 24: goto L_0x02bf;
                case 25: goto L_0x026d;
                case 26: goto L_0x01c6;
                case 27: goto L_0x01ad;
                case 28: goto L_0x0160;
                case 29: goto L_0x033b;
                case 30: goto L_0x00df;
                case 31: goto L_0x02bf;
                case 32: goto L_0x02fd;
                case 33: goto L_0x009f;
                case 34: goto L_0x005f;
                case 35: goto L_0x03d2;
                case 36: goto L_0x038c;
                case 37: goto L_0x0354;
                case 38: goto L_0x0354;
                case 39: goto L_0x033b;
                case 40: goto L_0x02fd;
                case 41: goto L_0x02bf;
                case 42: goto L_0x026d;
                case 43: goto L_0x033b;
                case 44: goto L_0x00df;
                case 45: goto L_0x02bf;
                case 46: goto L_0x02fd;
                case 47: goto L_0x009f;
                case 48: goto L_0x005f;
                default: goto L_0x003d;
            }
        L_0x003d:
            r1 = 3
            if (r6 != r1) goto L_0x0435
            com.google.android.gms.internal.play_billing.zzdp r1 = r0.zzB(r9)
            r6 = r2 & -8
            r6 = r6 | 4
            r22 = r1
            r23 = r18
            r24 = r19
            r25 = r20
            r26 = r6
            r27 = r30
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzc(r22, r23, r24, r25, r26, r27)
        L_0x0058:
            java.lang.Object r8 = r7.zzc
            r13.add(r8)
            goto L_0x0417
        L_0x005f:
            if (r6 != r14) goto L_0x0083
            com.google.android.gms.internal.play_billing.zzcu r13 = (com.google.android.gms.internal.play_billing.zzcu) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x006a:
            if (r1 >= r2) goto L_0x007a
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzm(r3, r1, r7)
            long r4 = r7.zzb
            long r4 = com.google.android.gms.internal.play_billing.zzbe.zzc(r4)
            r13.zzf(r4)
            goto L_0x006a
        L_0x007a:
            if (r1 != r2) goto L_0x007e
            goto L_0x0436
        L_0x007e:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzg()
            throw r1
        L_0x0083:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.play_billing.zzcu r13 = (com.google.android.gms.internal.play_billing.zzcu) r13
        L_0x0087:
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzm(r3, r4, r7)
            long r8 = r7.zzb
            long r8 = com.google.android.gms.internal.play_billing.zzbe.zzc(r8)
            r13.zzf(r8)
            if (r1 >= r5) goto L_0x009e
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0087
        L_0x009e:
            return r1
        L_0x009f:
            if (r6 != r14) goto L_0x00c3
            com.google.android.gms.internal.play_billing.zzcc r13 = (com.google.android.gms.internal.play_billing.zzcc) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x00aa:
            if (r1 >= r2) goto L_0x00ba
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r4 = r7.zza
            int r4 = com.google.android.gms.internal.play_billing.zzbe.zzb(r4)
            r13.zzf(r4)
            goto L_0x00aa
        L_0x00ba:
            if (r1 != r2) goto L_0x00be
            goto L_0x0436
        L_0x00be:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzg()
            throw r1
        L_0x00c3:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.play_billing.zzcc r13 = (com.google.android.gms.internal.play_billing.zzcc) r13
        L_0x00c7:
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r4 = r7.zza
            int r4 = com.google.android.gms.internal.play_billing.zzbe.zzb(r4)
            r13.zzf(r4)
            if (r1 >= r5) goto L_0x00de
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x00c7
        L_0x00de:
            return r1
        L_0x00df:
            if (r6 != r14) goto L_0x00e6
            int r2 = com.google.android.gms.internal.play_billing.zzao.zzf(r3, r4, r13, r7)
            goto L_0x00f7
        L_0x00e6:
            if (r6 != 0) goto L_0x0435
            r2 = r21
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r13
            r7 = r30
            int r2 = com.google.android.gms.internal.play_billing.zzao.zzl(r2, r3, r4, r5, r6, r7)
        L_0x00f7:
            com.google.android.gms.internal.play_billing.zzce r3 = r0.zzA(r9)
            com.google.android.gms.internal.play_billing.zzeg r4 = r0.zzm
            int r5 = com.google.android.gms.internal.play_billing.zzdr.zza
            if (r3 == 0) goto L_0x015d
            boolean r5 = r13 instanceof java.util.RandomAccess
            r6 = 0
            if (r5 == 0) goto L_0x013b
            int r5 = r13.size()
            r7 = 0
            r14 = 0
        L_0x010c:
            if (r14 >= r5) goto L_0x0131
            java.lang.Object r9 = r13.get(r14)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            boolean r10 = r3.zza(r9)
            if (r10 == 0) goto L_0x012a
            if (r14 == r7) goto L_0x0127
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r13.set(r7, r9)
        L_0x0127:
            int r7 = r7 + 1
            goto L_0x012e
        L_0x012a:
            java.lang.Object r6 = com.google.android.gms.internal.play_billing.zzdr.zzA(r1, r8, r9, r6, r4)
        L_0x012e:
            int r14 = r14 + 1
            goto L_0x010c
        L_0x0131:
            if (r7 == r5) goto L_0x015d
            java.util.List r1 = r13.subList(r7, r5)
            r1.clear()
            return r2
        L_0x013b:
            java.util.Iterator r5 = r13.iterator()
        L_0x013f:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x015d
            java.lang.Object r7 = r5.next()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            boolean r9 = r3.zza(r7)
            if (r9 != 0) goto L_0x013f
            java.lang.Object r6 = com.google.android.gms.internal.play_billing.zzdr.zzA(r1, r8, r7, r6, r4)
            r5.remove()
            goto L_0x013f
        L_0x015d:
            r1 = r2
            goto L_0x0436
        L_0x0160:
            if (r6 != r14) goto L_0x0435
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x01a8
            int r6 = r3.length
            int r6 = r6 - r1
            if (r4 > r6) goto L_0x01a3
            if (r4 != 0) goto L_0x0176
        L_0x0170:
            com.google.android.gms.internal.play_billing.zzba r4 = com.google.android.gms.internal.play_billing.zzba.zzb
            r13.add(r4)
            goto L_0x017e
        L_0x0176:
            com.google.android.gms.internal.play_billing.zzba r6 = com.google.android.gms.internal.play_billing.zzba.zzl(r3, r1, r4)
            r13.add(r6)
            int r1 = r1 + r4
        L_0x017e:
            if (r1 >= r5) goto L_0x01a2
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0189
            goto L_0x01a2
        L_0x0189:
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x019d
            int r6 = r3.length
            int r6 = r6 - r1
            if (r4 > r6) goto L_0x0198
            if (r4 != 0) goto L_0x0176
            goto L_0x0170
        L_0x0198:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzg()
            throw r1
        L_0x019d:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzd()
            throw r1
        L_0x01a2:
            return r1
        L_0x01a3:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzg()
            throw r1
        L_0x01a8:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzd()
            throw r1
        L_0x01ad:
            if (r6 != r14) goto L_0x0435
            com.google.android.gms.internal.play_billing.zzdp r1 = r0.zzB(r9)
            r22 = r1
            r23 = r21
            r24 = r18
            r25 = r19
            r26 = r20
            r27 = r13
            r28 = r30
            int r1 = com.google.android.gms.internal.play_billing.zzao.zze(r22, r23, r24, r25, r26, r27, r28)
            return r1
        L_0x01c6:
            if (r6 != r14) goto L_0x0435
            r8 = 536870912(0x20000000, double:2.652494739E-315)
            long r8 = r25 & r8
            int r1 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            java.lang.String r6 = ""
            if (r1 != 0) goto L_0x0213
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x020e
            if (r4 != 0) goto L_0x01e1
        L_0x01dd:
            r13.add(r6)
            goto L_0x01ec
        L_0x01e1:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.android.gms.internal.play_billing.zzcg.zzb
            r8.<init>(r3, r1, r4, r9)
        L_0x01e8:
            r13.add(r8)
            int r1 = r1 + r4
        L_0x01ec:
            if (r1 >= r5) goto L_0x0436
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r8 = r7.zza
            if (r2 != r8) goto L_0x0436
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x0209
            if (r4 != 0) goto L_0x0201
            goto L_0x01dd
        L_0x0201:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.android.gms.internal.play_billing.zzcg.zzb
            r8.<init>(r3, r1, r4, r9)
            goto L_0x01e8
        L_0x0209:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzd()
            throw r1
        L_0x020e:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzd()
            throw r1
        L_0x0213:
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x0268
            if (r4 != 0) goto L_0x0221
        L_0x021d:
            r13.add(r6)
            goto L_0x0234
        L_0x0221:
            int r8 = r1 + r4
            boolean r9 = com.google.android.gms.internal.play_billing.zzev.zze(r3, r1, r8)
            if (r9 == 0) goto L_0x0263
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.play_billing.zzcg.zzb
            r9.<init>(r3, r1, r4, r10)
        L_0x0230:
            r13.add(r9)
            r1 = r8
        L_0x0234:
            if (r1 >= r5) goto L_0x0436
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r8 = r7.zza
            if (r2 != r8) goto L_0x0436
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x025e
            if (r4 != 0) goto L_0x0249
            goto L_0x021d
        L_0x0249:
            int r8 = r1 + r4
            boolean r9 = com.google.android.gms.internal.play_billing.zzev.zze(r3, r1, r8)
            if (r9 == 0) goto L_0x0259
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.play_billing.zzcg.zzb
            r9.<init>(r3, r1, r4, r10)
            goto L_0x0230
        L_0x0259:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzc()
            throw r1
        L_0x025e:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzd()
            throw r1
        L_0x0263:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzc()
            throw r1
        L_0x0268:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzd()
            throw r1
        L_0x026d:
            if (r6 != r14) goto L_0x0294
            com.google.android.gms.internal.play_billing.zzap r13 = (com.google.android.gms.internal.play_billing.zzap) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x0278:
            if (r1 >= r2) goto L_0x028b
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzm(r3, r1, r7)
            long r4 = r7.zzb
            int r4 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r4 == 0) goto L_0x0286
            r4 = r15
            goto L_0x0287
        L_0x0286:
            r4 = 0
        L_0x0287:
            r13.zze(r4)
            goto L_0x0278
        L_0x028b:
            if (r1 != r2) goto L_0x028f
            goto L_0x0436
        L_0x028f:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzg()
            throw r1
        L_0x0294:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.play_billing.zzap r13 = (com.google.android.gms.internal.play_billing.zzap) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzm(r3, r4, r7)
            long r8 = r7.zzb
            int r4 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r4 == 0) goto L_0x02a4
        L_0x02a2:
            r4 = r15
            goto L_0x02a5
        L_0x02a4:
            r4 = 0
        L_0x02a5:
            r13.zze(r4)
            if (r1 >= r5) goto L_0x02be
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x02b3
            goto L_0x02be
        L_0x02b3:
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzm(r3, r4, r7)
            long r8 = r7.zzb
            int r4 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r4 == 0) goto L_0x02a4
            goto L_0x02a2
        L_0x02be:
            return r1
        L_0x02bf:
            if (r6 != r14) goto L_0x02df
            com.google.android.gms.internal.play_billing.zzcc r13 = (com.google.android.gms.internal.play_billing.zzcc) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x02ca:
            if (r1 >= r2) goto L_0x02d6
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzb(r3, r1)
            r13.zzf(r4)
            int r1 = r1 + 4
            goto L_0x02ca
        L_0x02d6:
            if (r1 != r2) goto L_0x02da
            goto L_0x0436
        L_0x02da:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzg()
            throw r1
        L_0x02df:
            if (r6 != r10) goto L_0x0435
            com.google.android.gms.internal.play_billing.zzcc r13 = (com.google.android.gms.internal.play_billing.zzcc) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzb(r18, r19)
        L_0x02e7:
            r13.zzf(r1)
            int r1 = r4 + 4
            if (r1 >= r5) goto L_0x02fc
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x02f7
            goto L_0x02fc
        L_0x02f7:
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzb(r3, r4)
            goto L_0x02e7
        L_0x02fc:
            return r1
        L_0x02fd:
            if (r6 != r14) goto L_0x031d
            com.google.android.gms.internal.play_billing.zzcu r13 = (com.google.android.gms.internal.play_billing.zzcu) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x0308:
            if (r1 >= r2) goto L_0x0314
            long r4 = com.google.android.gms.internal.play_billing.zzao.zzp(r3, r1)
            r13.zzf(r4)
            int r1 = r1 + 8
            goto L_0x0308
        L_0x0314:
            if (r1 != r2) goto L_0x0318
            goto L_0x0436
        L_0x0318:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzg()
            throw r1
        L_0x031d:
            if (r6 != r15) goto L_0x0435
            com.google.android.gms.internal.play_billing.zzcu r13 = (com.google.android.gms.internal.play_billing.zzcu) r13
            long r8 = com.google.android.gms.internal.play_billing.zzao.zzp(r18, r19)
        L_0x0325:
            r13.zzf(r8)
            int r1 = r4 + 8
            if (r1 >= r5) goto L_0x033a
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0335
            goto L_0x033a
        L_0x0335:
            long r8 = com.google.android.gms.internal.play_billing.zzao.zzp(r3, r4)
            goto L_0x0325
        L_0x033a:
            return r1
        L_0x033b:
            if (r6 != r14) goto L_0x0343
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzf(r3, r4, r13, r7)
            goto L_0x0436
        L_0x0343:
            if (r6 != 0) goto L_0x0435
            r22 = r18
            r23 = r19
            r24 = r20
            r25 = r13
            r26 = r30
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzl(r21, r22, r23, r24, r25, r26)
            return r1
        L_0x0354:
            if (r6 != r14) goto L_0x0374
            com.google.android.gms.internal.play_billing.zzcu r13 = (com.google.android.gms.internal.play_billing.zzcu) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x035f:
            if (r1 >= r2) goto L_0x036b
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzm(r3, r1, r7)
            long r4 = r7.zzb
            r13.zzf(r4)
            goto L_0x035f
        L_0x036b:
            if (r1 != r2) goto L_0x036f
            goto L_0x0436
        L_0x036f:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzg()
            throw r1
        L_0x0374:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.play_billing.zzcu r13 = (com.google.android.gms.internal.play_billing.zzcu) r13
        L_0x0378:
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzm(r3, r4, r7)
            long r8 = r7.zzb
            r13.zzf(r8)
            if (r1 >= r5) goto L_0x038b
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0378
        L_0x038b:
            return r1
        L_0x038c:
            if (r6 != r14) goto L_0x03b0
            com.google.android.gms.internal.play_billing.zzbu r13 = (com.google.android.gms.internal.play_billing.zzbu) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x0397:
            if (r1 >= r2) goto L_0x03a7
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzb(r3, r1)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r13.zze(r4)
            int r1 = r1 + 4
            goto L_0x0397
        L_0x03a7:
            if (r1 != r2) goto L_0x03ab
            goto L_0x0436
        L_0x03ab:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzg()
            throw r1
        L_0x03b0:
            if (r6 != r10) goto L_0x0435
            com.google.android.gms.internal.play_billing.zzbu r13 = (com.google.android.gms.internal.play_billing.zzbu) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzb(r18, r19)
        L_0x03b8:
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r13.zze(r1)
            int r1 = r4 + 4
            if (r1 >= r5) goto L_0x03d1
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x03cc
            goto L_0x03d1
        L_0x03cc:
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzb(r3, r4)
            goto L_0x03b8
        L_0x03d1:
            return r1
        L_0x03d2:
            if (r6 != r14) goto L_0x03f5
            com.google.android.gms.internal.play_billing.zzbk r13 = (com.google.android.gms.internal.play_billing.zzbk) r13
            int r1 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x03dd:
            if (r1 >= r2) goto L_0x03ed
            long r4 = com.google.android.gms.internal.play_billing.zzao.zzp(r3, r1)
            double r4 = java.lang.Double.longBitsToDouble(r4)
            r13.zze(r4)
            int r1 = r1 + 8
            goto L_0x03dd
        L_0x03ed:
            if (r1 != r2) goto L_0x03f0
            goto L_0x0436
        L_0x03f0:
            com.google.android.gms.internal.play_billing.zzci r1 = com.google.android.gms.internal.play_billing.zzci.zzg()
            throw r1
        L_0x03f5:
            if (r6 != r15) goto L_0x0435
            com.google.android.gms.internal.play_billing.zzbk r13 = (com.google.android.gms.internal.play_billing.zzbk) r13
            long r8 = com.google.android.gms.internal.play_billing.zzao.zzp(r18, r19)
        L_0x03fd:
            double r8 = java.lang.Double.longBitsToDouble(r8)
            r13.zze(r8)
            int r1 = r4 + 8
            if (r1 >= r5) goto L_0x0416
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0411
            goto L_0x0416
        L_0x0411:
            long r8 = com.google.android.gms.internal.play_billing.zzao.zzp(r3, r4)
            goto L_0x03fd
        L_0x0416:
            return r1
        L_0x0417:
            if (r4 >= r5) goto L_0x0434
            int r8 = com.google.android.gms.internal.play_billing.zzao.zzj(r3, r4, r7)
            int r9 = r7.zza
            if (r2 == r9) goto L_0x0422
            goto L_0x0434
        L_0x0422:
            r22 = r1
            r23 = r18
            r24 = r8
            r25 = r20
            r26 = r6
            r27 = r30
            int r4 = com.google.android.gms.internal.play_billing.zzao.zzc(r22, r23, r24, r25, r26, r27)
            goto L_0x0058
        L_0x0434:
            return r4
        L_0x0435:
            r1 = r4
        L_0x0436:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zzs(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.play_billing.zzan):int");
    }

    private final int zzt(int i10) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzw(i10, 0);
    }

    private final int zzu(int i10, int i11) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzw(i10, i11);
    }

    private final int zzv(int i10) {
        return this.zzc[i10 + 2];
    }

    private final int zzw(int i10, int i11) {
        int length = (this.zzc.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.zzc[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static int zzx(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int zzy(int i10) {
        return this.zzc[i10 + 1];
    }

    private static long zzz(Object obj, long j10) {
        return ((Long) zzeq.zzf(obj, j10)).longValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x026f, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzt(r6, (com.google.android.gms.internal.play_billing.zzdf) com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7), zzB(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0288, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r6 << 3) + com.google.android.gms.internal.play_billing.zzbi.zzy((r7 + r7) ^ (r7 >> 63));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x02a4, code lost:
        r5 = com.google.android.gms.internal.play_billing.zzbi.zzx(r6 << 3);
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx((r4 >> 31) ^ (r4 + r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x02d7, code lost:
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x02e5, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x02e9, code lost:
        r5 = r6 << 3;
        r6 = com.google.android.gms.internal.play_billing.zzbi.zzb;
        r4 = ((com.google.android.gms.internal.play_billing.zzba) r4).zzd();
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r5) + (com.google.android.gms.internal.play_billing.zzbi.zzx(r4) + r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0305, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzdr.zzn(r6, com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7), zzB(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x031f, code lost:
        if ((r4 instanceof com.google.android.gms.internal.play_billing.zzba) != false) goto L_0x02e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0322, code lost:
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzw((java.lang.String) r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0331, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r6 << 3) + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x034f, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzeq.zzc(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0353, code lost:
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzu(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0359, code lost:
        r5 = com.google.android.gms.internal.play_billing.zzbi.zzx(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x036b, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzeq.zzd(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x036f, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzy(r4);
        r5 = com.google.android.gms.internal.play_billing.zzbi.zzx(r6 << 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0379, code lost:
        r3 = r3 + (r5 + r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0382, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r6 << 3) + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x0392, code lost:
        r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r6 << 3) + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x039c, code lost:
        r2 = r2 + 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x009f, code lost:
        if ((r4 instanceof com.google.android.gms.internal.play_billing.zzba) != false) goto L_0x02e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c1, code lost:
        r4 = zzp(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d4, code lost:
        r4 = zzz(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01c4, code lost:
        r5 = com.google.android.gms.internal.play_billing.zzbi.zzx(r6 << 3) + com.google.android.gms.internal.play_billing.zzbi.zzx(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0266, code lost:
        r3 = r3 + r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zza(java.lang.Object r12) {
        /*
            r11 = this;
            com.google.android.gms.internal.play_billing.zzew r0 = com.google.android.gms.internal.play_billing.zzew.DOUBLE
            int r0 = r11.zzo
            int r0 = r0 + -1
            if (r0 == 0) goto L_0x03ac
            sun.misc.Unsafe r0 = zzb
            r1 = 0
            r2 = r1
            r3 = r2
        L_0x000d:
            int[] r4 = r11.zzc
            int r4 = r4.length
            if (r2 >= r4) goto L_0x03a0
            int r4 = r11.zzy(r2)
            int r5 = zzx(r4)
            int[] r6 = r11.zzc
            r6 = r6[r2]
            r7 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r7
            com.google.android.gms.internal.play_billing.zzbt r7 = com.google.android.gms.internal.play_billing.zzbt.DOUBLE_LIST_PACKED
            int r7 = r7.zza()
            if (r5 < r7) goto L_0x0038
            com.google.android.gms.internal.play_billing.zzbt r7 = com.google.android.gms.internal.play_billing.zzbt.SINT64_LIST_PACKED
            int r7 = r7.zza()
            if (r5 > r7) goto L_0x0038
            int[] r7 = r11.zzc
            int r8 = r2 + 2
            r7 = r7[r8]
        L_0x0038:
            long r7 = (long) r4
            r4 = 63
            switch(r5) {
                case 0: goto L_0x038c;
                case 1: goto L_0x037c;
                case 2: goto L_0x0365;
                case 3: goto L_0x035e;
                case 4: goto L_0x0349;
                case 5: goto L_0x0342;
                case 6: goto L_0x033b;
                case 7: goto L_0x032b;
                case 8: goto L_0x0313;
                case 9: goto L_0x02ff;
                case 10: goto L_0x02df;
                case 11: goto L_0x02cd;
                case 12: goto L_0x02c5;
                case 13: goto L_0x02bd;
                case 14: goto L_0x02b5;
                case 15: goto L_0x029a;
                case 16: goto L_0x027e;
                case 17: goto L_0x0269;
                case 18: goto L_0x025c;
                case 19: goto L_0x0251;
                case 20: goto L_0x0246;
                case 21: goto L_0x023b;
                case 22: goto L_0x0230;
                case 23: goto L_0x025c;
                case 24: goto L_0x0251;
                case 25: goto L_0x0225;
                case 26: goto L_0x021a;
                case 27: goto L_0x020b;
                case 28: goto L_0x0200;
                case 29: goto L_0x01f5;
                case 30: goto L_0x01e9;
                case 31: goto L_0x0251;
                case 32: goto L_0x025c;
                case 33: goto L_0x01dd;
                case 34: goto L_0x01d1;
                case 35: goto L_0x01b8;
                case 36: goto L_0x01ab;
                case 37: goto L_0x019e;
                case 38: goto L_0x0191;
                case 39: goto L_0x0184;
                case 40: goto L_0x0177;
                case 41: goto L_0x016a;
                case 42: goto L_0x015b;
                case 43: goto L_0x014d;
                case 44: goto L_0x013f;
                case 45: goto L_0x0131;
                case 46: goto L_0x0123;
                case 47: goto L_0x0115;
                case 48: goto L_0x0107;
                case 49: goto L_0x00f7;
                case 50: goto L_0x00ea;
                case 51: goto L_0x00e2;
                case 52: goto L_0x00da;
                case 53: goto L_0x00ce;
                case 54: goto L_0x00c7;
                case 55: goto L_0x00bb;
                case 56: goto L_0x00b3;
                case 57: goto L_0x00ab;
                case 58: goto L_0x00a3;
                case 59: goto L_0x0093;
                case 60: goto L_0x008b;
                case 61: goto L_0x0083;
                case 62: goto L_0x0077;
                case 63: goto L_0x0070;
                case 64: goto L_0x0068;
                case 65: goto L_0x0060;
                case 66: goto L_0x0054;
                case 67: goto L_0x0048;
                case 68: goto L_0x0040;
                default: goto L_0x003e;
            }
        L_0x003e:
            goto L_0x039c
        L_0x0040:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x026f
        L_0x0048:
            boolean r5 = r11.zzT(r12, r6, r2)
            if (r5 == 0) goto L_0x039c
            long r7 = zzz(r12, r7)
            goto L_0x0288
        L_0x0054:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            int r4 = zzp(r12, r7)
            goto L_0x02a4
        L_0x0060:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0392
        L_0x0068:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0382
        L_0x0070:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x00c1
        L_0x0077:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            int r4 = zzp(r12, r7)
            goto L_0x02d7
        L_0x0083:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x02e5
        L_0x008b:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0305
        L_0x0093:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            boolean r5 = r4 instanceof com.google.android.gms.internal.play_billing.zzba
            if (r5 == 0) goto L_0x0322
            goto L_0x0321
        L_0x00a3:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0331
        L_0x00ab:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0382
        L_0x00b3:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0392
        L_0x00bb:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
        L_0x00c1:
            int r4 = zzp(r12, r7)
            goto L_0x0353
        L_0x00c7:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x00d4
        L_0x00ce:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
        L_0x00d4:
            long r4 = zzz(r12, r7)
            goto L_0x036f
        L_0x00da:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0382
        L_0x00e2:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0392
        L_0x00ea:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.lang.Object r5 = r11.zzC(r2)
            com.google.android.gms.internal.play_billing.zzda.zza(r6, r4, r5)
            goto L_0x039c
        L_0x00f7:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.android.gms.internal.play_billing.zzdp r5 = r11.zzB(r2)
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzi(r6, r4, r5)
            goto L_0x0266
        L_0x0107:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzs(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x0115:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzq(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x0123:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzh(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x0131:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzf(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x013f:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzd(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x014d:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzv(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x015b:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r5 = com.google.android.gms.internal.play_billing.zzdr.zza
            int r4 = r4.size()
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x016a:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzf(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x0177:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzh(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x0184:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzk(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x0191:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzx(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x019e:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzm(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x01ab:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzf(r4)
            if (r4 <= 0) goto L_0x039c
            goto L_0x01c4
        L_0x01b8:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzh(r4)
            if (r4 <= 0) goto L_0x039c
        L_0x01c4:
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            int r5 = com.google.android.gms.internal.play_billing.zzbi.zzx(r5)
            int r5 = r5 + r6
            goto L_0x0379
        L_0x01d1:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzr(r6, r4, r1)
            goto L_0x0266
        L_0x01dd:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzp(r6, r4, r1)
            goto L_0x0266
        L_0x01e9:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzc(r6, r4, r1)
            goto L_0x0266
        L_0x01f5:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzu(r6, r4, r1)
            goto L_0x0266
        L_0x0200:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzb(r6, r4)
            goto L_0x0266
        L_0x020b:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.android.gms.internal.play_billing.zzdp r5 = r11.zzB(r2)
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzo(r6, r4, r5)
            goto L_0x0266
        L_0x021a:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzt(r6, r4)
            goto L_0x0266
        L_0x0225:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zza(r6, r4, r1)
            goto L_0x0266
        L_0x0230:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzj(r6, r4, r1)
            goto L_0x0266
        L_0x023b:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzw(r6, r4, r1)
            goto L_0x0266
        L_0x0246:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzl(r6, r4, r1)
            goto L_0x0266
        L_0x0251:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zze(r6, r4, r1)
            goto L_0x0266
        L_0x025c:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzg(r6, r4, r1)
        L_0x0266:
            int r3 = r3 + r4
            goto L_0x039c
        L_0x0269:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
        L_0x026f:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            com.google.android.gms.internal.play_billing.zzdf r4 = (com.google.android.gms.internal.play_billing.zzdf) r4
            com.google.android.gms.internal.play_billing.zzdp r5 = r11.zzB(r2)
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzt(r6, r4, r5)
            goto L_0x0266
        L_0x027e:
            boolean r5 = r11.zzP(r12, r2)
            if (r5 == 0) goto L_0x039c
            long r7 = com.google.android.gms.internal.play_billing.zzeq.zzd(r12, r7)
        L_0x0288:
            int r5 = r6 << 3
            long r9 = r7 + r7
            long r6 = r7 >> r4
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r5)
            long r5 = r9 ^ r6
            int r5 = com.google.android.gms.internal.play_billing.zzbi.zzy(r5)
            int r4 = r4 + r5
            goto L_0x0266
        L_0x029a:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
            int r4 = com.google.android.gms.internal.play_billing.zzeq.zzc(r12, r7)
        L_0x02a4:
            int r5 = r6 << 3
            int r6 = r4 + r4
            int r4 = r4 >> 31
            int r5 = com.google.android.gms.internal.play_billing.zzbi.zzx(r5)
            r4 = r4 ^ r6
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            goto L_0x0379
        L_0x02b5:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0392
        L_0x02bd:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0382
        L_0x02c5:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x034f
        L_0x02cd:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
            int r4 = com.google.android.gms.internal.play_billing.zzeq.zzc(r12, r7)
        L_0x02d7:
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            goto L_0x0359
        L_0x02df:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
        L_0x02e5:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
        L_0x02e9:
            com.google.android.gms.internal.play_billing.zzba r4 = (com.google.android.gms.internal.play_billing.zzba) r4
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.play_billing.zzbi.zzb
            int r4 = r4.zzd()
            int r6 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            int r6 = r6 + r4
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r5)
            int r4 = r4 + r6
            goto L_0x0266
        L_0x02ff:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
        L_0x0305:
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            com.google.android.gms.internal.play_billing.zzdp r5 = r11.zzB(r2)
            int r4 = com.google.android.gms.internal.play_billing.zzdr.zzn(r6, r4, r5)
            goto L_0x0266
        L_0x0313:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r7)
            boolean r5 = r4 instanceof com.google.android.gms.internal.play_billing.zzba
            if (r5 == 0) goto L_0x0322
        L_0x0321:
            goto L_0x02e9
        L_0x0322:
            java.lang.String r4 = (java.lang.String) r4
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzw(r4)
            goto L_0x0359
        L_0x032b:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
        L_0x0331:
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            int r4 = r4 + 1
            goto L_0x0266
        L_0x033b:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0382
        L_0x0342:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x0392
        L_0x0349:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
        L_0x034f:
            int r4 = com.google.android.gms.internal.play_billing.zzeq.zzc(r12, r7)
        L_0x0353:
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzu(r4)
        L_0x0359:
            int r5 = com.google.android.gms.internal.play_billing.zzbi.zzx(r5)
            goto L_0x0379
        L_0x035e:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
            goto L_0x036b
        L_0x0365:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
        L_0x036b:
            long r4 = com.google.android.gms.internal.play_billing.zzeq.zzd(r12, r7)
        L_0x036f:
            int r6 = r6 << 3
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzy(r4)
            int r5 = com.google.android.gms.internal.play_billing.zzbi.zzx(r6)
        L_0x0379:
            int r5 = r5 + r4
            int r3 = r3 + r5
            goto L_0x039c
        L_0x037c:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
        L_0x0382:
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            int r4 = r4 + 4
            goto L_0x0266
        L_0x038c:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x039c
        L_0x0392:
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.play_billing.zzbi.zzx(r4)
            int r4 = r4 + 8
            goto L_0x0266
        L_0x039c:
            int r2 = r2 + 3
            goto L_0x000d
        L_0x03a0:
            com.google.android.gms.internal.play_billing.zzeg r0 = r11.zzm
            java.lang.Object r12 = r0.zzd(r12)
            int r12 = r0.zza(r12)
            int r3 = r3 + r12
            return r3
        L_0x03ac:
            int r12 = r11.zzo(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zza(java.lang.Object):int");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0062, code lost:
        r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5);
        r2 = r2 * 53;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0094, code lost:
        r2 = r2 * 53;
        r3 = zzp(r10, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a9, code lost:
        r2 = r2 * 53;
        r3 = zzz(r10, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00cf, code lost:
        if (r3 != null) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d2, code lost:
        r2 = r2 * 53;
        r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00d8, code lost:
        r3 = r3.hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e1, code lost:
        if (r3 != null) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00e3, code lost:
        r7 = r3.hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e7, code lost:
        r2 = (r2 * 53) + r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00eb, code lost:
        r2 = r2 * 53;
        r3 = ((java.lang.String) com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)).hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00fe, code lost:
        r3 = com.google.android.gms.internal.play_billing.zzcg.zza(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0117, code lost:
        r3 = java.lang.Float.floatToIntBits(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0122, code lost:
        r3 = java.lang.Double.doubleToLongBits(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0126, code lost:
        r5 = com.google.android.gms.internal.play_billing.zzcg.zzd;
        r3 = (int) (r3 ^ (r3 >>> 32));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x012c, code lost:
        r2 = r2 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x012d, code lost:
        r1 = r1 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzb(java.lang.Object r10) {
        /*
            r9 = this;
            int[] r0 = r9.zzc
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L_0x0005:
            if (r1 >= r0) goto L_0x0131
            int r3 = r9.zzy(r1)
            int[] r4 = r9.zzc
            r4 = r4[r1]
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r3
            int r3 = zzx(r3)
            long r5 = (long) r5
            r7 = 37
            r8 = 32
            switch(r3) {
                case 0: goto L_0x011c;
                case 1: goto L_0x0111;
                case 2: goto L_0x010a;
                case 3: goto L_0x010a;
                case 4: goto L_0x0103;
                case 5: goto L_0x010a;
                case 6: goto L_0x0103;
                case 7: goto L_0x00f8;
                case 8: goto L_0x00eb;
                case 9: goto L_0x00dd;
                case 10: goto L_0x00d2;
                case 11: goto L_0x0103;
                case 12: goto L_0x0103;
                case 13: goto L_0x0103;
                case 14: goto L_0x010a;
                case 15: goto L_0x0103;
                case 16: goto L_0x010a;
                case 17: goto L_0x00cb;
                case 18: goto L_0x00d2;
                case 19: goto L_0x00d2;
                case 20: goto L_0x00d2;
                case 21: goto L_0x00d2;
                case 22: goto L_0x00d2;
                case 23: goto L_0x00d2;
                case 24: goto L_0x00d2;
                case 25: goto L_0x00d2;
                case 26: goto L_0x00d2;
                case 27: goto L_0x00d2;
                case 28: goto L_0x00d2;
                case 29: goto L_0x00d2;
                case 30: goto L_0x00d2;
                case 31: goto L_0x00d2;
                case 32: goto L_0x00d2;
                case 33: goto L_0x00d2;
                case 34: goto L_0x00d2;
                case 35: goto L_0x00d2;
                case 36: goto L_0x00d2;
                case 37: goto L_0x00d2;
                case 38: goto L_0x00d2;
                case 39: goto L_0x00d2;
                case 40: goto L_0x00d2;
                case 41: goto L_0x00d2;
                case 42: goto L_0x00d2;
                case 43: goto L_0x00d2;
                case 44: goto L_0x00d2;
                case 45: goto L_0x00d2;
                case 46: goto L_0x00d2;
                case 47: goto L_0x00d2;
                case 48: goto L_0x00d2;
                case 49: goto L_0x00d2;
                case 50: goto L_0x00d2;
                case 51: goto L_0x00be;
                case 52: goto L_0x00b1;
                case 53: goto L_0x00a3;
                case 54: goto L_0x009c;
                case 55: goto L_0x008e;
                case 56: goto L_0x0087;
                case 57: goto L_0x0080;
                case 58: goto L_0x0072;
                case 59: goto L_0x006a;
                case 60: goto L_0x005c;
                case 61: goto L_0x0054;
                case 62: goto L_0x004d;
                case 63: goto L_0x0046;
                case 64: goto L_0x003f;
                case 65: goto L_0x0037;
                case 66: goto L_0x0030;
                case 67: goto L_0x0028;
                case 68: goto L_0x0021;
                default: goto L_0x001f;
            }
        L_0x001f:
            goto L_0x012d
        L_0x0021:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x0062
        L_0x0028:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00a9
        L_0x0030:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x004c
        L_0x0037:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00a9
        L_0x003f:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x004c
        L_0x0046:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
        L_0x004c:
            goto L_0x0094
        L_0x004d:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x0094
        L_0x0054:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00d2
        L_0x005c:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
        L_0x0062:
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
            int r2 = r2 * 53
            goto L_0x00d8
        L_0x006a:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00eb
        L_0x0072:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            int r2 = r2 * 53
            boolean r3 = zzU(r10, r5)
            goto L_0x00fe
        L_0x0080:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x0094
        L_0x0087:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00a9
        L_0x008e:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
        L_0x0094:
            int r2 = r2 * 53
            int r3 = zzp(r10, r5)
            goto L_0x012c
        L_0x009c:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00a9
        L_0x00a3:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
        L_0x00a9:
            int r2 = r2 * 53
            long r3 = zzz(r10, r5)
            goto L_0x0126
        L_0x00b1:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            int r2 = r2 * 53
            float r3 = zzn(r10, r5)
            goto L_0x0117
        L_0x00be:
            boolean r3 = r9.zzT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            int r2 = r2 * 53
            double r3 = zzm(r10, r5)
            goto L_0x0122
        L_0x00cb:
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
            if (r3 == 0) goto L_0x00e7
            goto L_0x00e3
        L_0x00d2:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
        L_0x00d8:
            int r3 = r3.hashCode()
            goto L_0x012c
        L_0x00dd:
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
            if (r3 == 0) goto L_0x00e7
        L_0x00e3:
            int r7 = r3.hashCode()
        L_0x00e7:
            int r2 = r2 * 53
            int r2 = r2 + r7
            goto L_0x012d
        L_0x00eb:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x012c
        L_0x00f8:
            int r2 = r2 * 53
            boolean r3 = com.google.android.gms.internal.play_billing.zzeq.zzw(r10, r5)
        L_0x00fe:
            int r3 = com.google.android.gms.internal.play_billing.zzcg.zza(r3)
            goto L_0x012c
        L_0x0103:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.play_billing.zzeq.zzc(r10, r5)
            goto L_0x012c
        L_0x010a:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.play_billing.zzeq.zzd(r10, r5)
            goto L_0x0126
        L_0x0111:
            int r2 = r2 * 53
            float r3 = com.google.android.gms.internal.play_billing.zzeq.zzb(r10, r5)
        L_0x0117:
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x012c
        L_0x011c:
            int r2 = r2 * 53
            double r3 = com.google.android.gms.internal.play_billing.zzeq.zza(r10, r5)
        L_0x0122:
            long r3 = java.lang.Double.doubleToLongBits(r3)
        L_0x0126:
            byte[] r5 = com.google.android.gms.internal.play_billing.zzcg.zzd
            long r5 = r3 >>> r8
            long r3 = r3 ^ r5
            int r3 = (int) r3
        L_0x012c:
            int r2 = r2 + r3
        L_0x012d:
            int r1 = r1 + 3
            goto L_0x0005
        L_0x0131:
            int r2 = r2 * 53
            com.google.android.gms.internal.play_billing.zzeg r0 = r9.zzm
            java.lang.Object r0 = r0.zzd(r10)
            int r0 = r0.hashCode()
            int r2 = r2 + r0
            boolean r0 = r9.zzh
            if (r0 != 0) goto L_0x0143
            return r2
        L_0x0143:
            com.google.android.gms.internal.play_billing.zzbo r0 = r9.zzn
            r0.zza(r10)
            r10 = 0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zzb(java.lang.Object):int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v26, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v8, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v50, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v21, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v27, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v23, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v25, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v27, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v92, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v17, resolved type: byte} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x030a, code lost:
        if (r0 != r15) goto L_0x030c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0328, code lost:
        r2 = r0;
        r7 = r21;
        r6 = r24;
        r0 = r33;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x035c, code lost:
        if (r0 != r15) goto L_0x030c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0382, code lost:
        if (r0 != r15) goto L_0x030c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x010e, code lost:
        r10.putInt(r14, r3, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0150, code lost:
        r5 = r7 | r8;
        r2 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0153, code lost:
        r1 = r11;
        r3 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0157, code lost:
        r12 = r6;
        r21 = r13;
        r13 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01ec, code lost:
        r13 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x021f, code lost:
        r6 = r24;
        r8 = -1;
        r13 = r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x024d, code lost:
        r0 = r13 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x024f, code lost:
        r5 = r7 | r8;
        r13 = r32;
        r2 = r6;
        r1 = r11;
        r3 = r21;
        r6 = r24;
        r8 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x025a, code lost:
        r11 = r33;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x025e, code lost:
        r12 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x025f, code lost:
        r0 = r33;
        r20 = r7;
        r27 = r10;
        r31 = r11;
        r22 = r12;
        r2 = r13;
        r7 = r21;
        r6 = r24;
        r19 = -1;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x039b  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x03ca  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzc(java.lang.Object r29, byte[] r30, int r31, int r32, int r33, com.google.android.gms.internal.play_billing.zzan r34) throws java.io.IOException {
        /*
            r28 = this;
            r15 = r28
            r14 = r29
            r12 = r30
            r13 = r32
            r11 = r33
            r9 = r34
            zzG(r29)
            sun.misc.Unsafe r10 = zzb
            r16 = 0
            r8 = -1
            r0 = r31
            r1 = r8
            r2 = r16
            r3 = r2
            r5 = r3
            r6 = 1048575(0xfffff, float:1.469367E-39)
        L_0x001e:
            r17 = 0
            if (r0 >= r13) goto L_0x03f1
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x0031
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzk(r0, r12, r3, r9)
            int r3 = r9.zza
            r4 = r3
            r3 = r0
            goto L_0x0032
        L_0x0031:
            r4 = r0
        L_0x0032:
            int r0 = r4 >>> 3
            r7 = 3
            if (r0 <= r1) goto L_0x003d
            int r2 = r2 / r7
            int r1 = r15.zzu(r0, r2)
            goto L_0x0041
        L_0x003d:
            int r1 = r15.zzt(r0)
        L_0x0041:
            r2 = r1
            if (r2 != r8) goto L_0x0053
            r31 = r0
            r2 = r3
            r7 = r4
            r20 = r5
            r19 = r8
            r27 = r10
            r0 = r11
            r22 = r16
            goto L_0x0385
        L_0x0053:
            r1 = r4 & 7
            int[] r8 = r15.zzc
            int r20 = r2 + 1
            r7 = r8[r20]
            int r11 = zzx(r7)
            r20 = r0
            r18 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r7 & r18
            r22 = r3
            r21 = r4
            long r3 = (long) r0
            r0 = 17
            if (r11 > r0) goto L_0x0272
            int r0 = r2 + 2
            r0 = r8[r0]
            int r8 = r0 >>> 20
            r13 = 1
            int r8 = r13 << r8
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r13
            r18 = r7
            if (r0 == r6) goto L_0x008f
            if (r6 == r13) goto L_0x0086
            long r6 = (long) r6
            r10.putInt(r14, r6, r5)
        L_0x0086:
            long r5 = (long) r0
            int r5 = r10.getInt(r14, r5)
            r24 = r0
            r7 = r5
            goto L_0x0092
        L_0x008f:
            r7 = r5
            r24 = r6
        L_0x0092:
            r0 = 5
            switch(r11) {
                case 0: goto L_0x023a;
                case 1: goto L_0x0225;
                case 2: goto L_0x0200;
                case 3: goto L_0x0200;
                case 4: goto L_0x01ef;
                case 5: goto L_0x01d4;
                case 6: goto L_0x01c2;
                case 7: goto L_0x01a6;
                case 8: goto L_0x0188;
                case 9: goto L_0x015d;
                case 10: goto L_0x013d;
                case 11: goto L_0x01ef;
                case 12: goto L_0x0112;
                case 13: goto L_0x01c2;
                case 14: goto L_0x01d4;
                case 15: goto L_0x00fb;
                case 16: goto L_0x00cc;
                default: goto L_0x0096;
            }
        L_0x0096:
            r6 = r2
            r11 = r20
            r13 = r22
            r0 = 3
            if (r1 != r0) goto L_0x025e
            java.lang.Object r5 = r15.zzD(r14, r6)
            int r0 = r11 << 3
            r17 = r0 | 4
            com.google.android.gms.internal.play_billing.zzdp r1 = r15.zzB(r6)
            r0 = r5
            r2 = r30
            r3 = r13
            r4 = r32
            r13 = r5
            r5 = r17
            r12 = r6
            r6 = r34
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzn(r0, r1, r2, r3, r4, r5, r6)
            r15.zzL(r14, r12, r13)
            r5 = r7 | r8
            r13 = r32
            r1 = r11
            r2 = r12
            r3 = r21
            r6 = r24
            r8 = -1
            r12 = r30
            goto L_0x025a
        L_0x00cc:
            if (r1 != 0) goto L_0x00f4
            r5 = r22
            int r6 = com.google.android.gms.internal.play_billing.zzao.zzm(r12, r5, r9)
            long r0 = r9.zzb
            long r17 = com.google.android.gms.internal.play_billing.zzbe.zzc(r0)
            r11 = r20
            r0 = r10
            r1 = r29
            r5 = r2
            r2 = r3
            r20 = r6
            r13 = r21
            r6 = r5
            r4 = r17
            r0.putLong(r1, r2, r4)
            r5 = r7 | r8
            r2 = r6
            r1 = r11
            r3 = r13
            r0 = r20
            goto L_0x021f
        L_0x00f4:
            r11 = r20
            r12 = r2
            r13 = r22
            goto L_0x025f
        L_0x00fb:
            r6 = r2
            r11 = r20
            r13 = r21
            r5 = r22
            if (r1 != 0) goto L_0x0157
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzj(r12, r5, r9)
            int r1 = r9.zza
            int r1 = com.google.android.gms.internal.play_billing.zzbe.zzb(r1)
        L_0x010e:
            r10.putInt(r14, r3, r1)
            goto L_0x0150
        L_0x0112:
            r6 = r2
            r11 = r20
            r13 = r21
            r5 = r22
            if (r1 != 0) goto L_0x0157
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzj(r12, r5, r9)
            int r1 = r9.zza
            com.google.android.gms.internal.play_billing.zzce r2 = r15.zzA(r6)
            if (r2 == 0) goto L_0x010e
            boolean r2 = r2.zza(r1)
            if (r2 == 0) goto L_0x012e
            goto L_0x010e
        L_0x012e:
            com.google.android.gms.internal.play_billing.zzeh r2 = zzd(r29)
            long r3 = (long) r1
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r2.zzj(r13, r1)
            r2 = r6
            r5 = r7
            goto L_0x0153
        L_0x013d:
            r6 = r2
            r11 = r20
            r13 = r21
            r5 = r22
            r0 = 2
            if (r1 != r0) goto L_0x0157
            int r0 = com.google.android.gms.internal.play_billing.zzao.zza(r12, r5, r9)
            java.lang.Object r1 = r9.zzc
            r10.putObject(r14, r3, r1)
        L_0x0150:
            r5 = r7 | r8
            r2 = r6
        L_0x0153:
            r1 = r11
            r3 = r13
            goto L_0x021f
        L_0x0157:
            r12 = r6
            r21 = r13
            r13 = r5
            goto L_0x025f
        L_0x015d:
            r6 = r2
            r11 = r20
            r13 = r21
            r5 = r22
            r0 = 2
            if (r1 != r0) goto L_0x0184
            java.lang.Object r4 = r15.zzD(r14, r6)
            com.google.android.gms.internal.play_billing.zzdp r1 = r15.zzB(r6)
            r0 = r4
            r2 = r30
            r3 = r5
            r5 = r4
            r4 = r32
            r21 = r13
            r13 = r5
            r5 = r34
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzo(r0, r1, r2, r3, r4, r5)
            r15.zzL(r14, r6, r13)
            goto L_0x024f
        L_0x0184:
            r21 = r13
            goto L_0x01ec
        L_0x0188:
            r6 = r2
            r11 = r20
            r5 = r22
            r0 = 2
            if (r1 != r0) goto L_0x01ec
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r18 & r0
            if (r0 != 0) goto L_0x019b
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzg(r12, r5, r9)
            goto L_0x019f
        L_0x019b:
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzh(r12, r5, r9)
        L_0x019f:
            java.lang.Object r1 = r9.zzc
            r10.putObject(r14, r3, r1)
            goto L_0x024f
        L_0x01a6:
            r6 = r2
            r11 = r20
            r5 = r22
            if (r1 != 0) goto L_0x01ec
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzm(r12, r5, r9)
            long r1 = r9.zzb
            r17 = 0
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r1 == 0) goto L_0x01bb
            r13 = 1
            goto L_0x01bd
        L_0x01bb:
            r13 = r16
        L_0x01bd:
            com.google.android.gms.internal.play_billing.zzeq.zzm(r14, r3, r13)
            goto L_0x024f
        L_0x01c2:
            r6 = r2
            r11 = r20
            r5 = r22
            if (r1 != r0) goto L_0x01ec
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzb(r12, r5)
            r10.putInt(r14, r3, r0)
            int r0 = r5 + 4
            goto L_0x024f
        L_0x01d4:
            r6 = r2
            r11 = r20
            r5 = r22
            r0 = 1
            if (r1 != r0) goto L_0x01ec
            long r17 = com.google.android.gms.internal.play_billing.zzao.zzp(r12, r5)
            r0 = r10
            r1 = r29
            r13 = r5
            r2 = r3
            r4 = r17
            r0.putLong(r1, r2, r4)
            goto L_0x024d
        L_0x01ec:
            r13 = r5
            goto L_0x025e
        L_0x01ef:
            r6 = r2
            r11 = r20
            r13 = r22
            if (r1 != 0) goto L_0x025e
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzj(r12, r13, r9)
            int r1 = r9.zza
            r10.putInt(r14, r3, r1)
            goto L_0x024f
        L_0x0200:
            r6 = r2
            r11 = r20
            r13 = r22
            if (r1 != 0) goto L_0x025e
            int r13 = com.google.android.gms.internal.play_billing.zzao.zzm(r12, r13, r9)
            long r1 = r9.zzb
            r0 = r10
            r17 = r1
            r1 = r29
            r2 = r3
            r4 = r17
            r0.putLong(r1, r2, r4)
            r5 = r7 | r8
            r2 = r6
            r1 = r11
            r0 = r13
            r3 = r21
        L_0x021f:
            r6 = r24
            r8 = -1
            r13 = r32
            goto L_0x025a
        L_0x0225:
            r6 = r2
            r11 = r20
            r13 = r22
            if (r1 != r0) goto L_0x025e
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzb(r12, r13)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            com.google.android.gms.internal.play_billing.zzeq.zzp(r14, r3, r0)
            int r0 = r13 + 4
            goto L_0x024f
        L_0x023a:
            r6 = r2
            r11 = r20
            r13 = r22
            r0 = 1
            if (r1 != r0) goto L_0x025e
            long r0 = com.google.android.gms.internal.play_billing.zzao.zzp(r12, r13)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            com.google.android.gms.internal.play_billing.zzeq.zzo(r14, r3, r0)
        L_0x024d:
            int r0 = r13 + 8
        L_0x024f:
            r5 = r7 | r8
            r13 = r32
            r2 = r6
            r1 = r11
            r3 = r21
            r6 = r24
            r8 = -1
        L_0x025a:
            r11 = r33
            goto L_0x001e
        L_0x025e:
            r12 = r6
        L_0x025f:
            r0 = r33
            r20 = r7
            r27 = r10
            r31 = r11
            r22 = r12
            r2 = r13
            r7 = r21
            r6 = r24
            r19 = -1
            goto L_0x0385
        L_0x0272:
            r12 = r2
            r18 = r7
            r8 = r20
            r13 = r22
            r0 = 27
            if (r11 != r0) goto L_0x02d4
            r0 = 2
            if (r1 != r0) goto L_0x02c5
            java.lang.Object r0 = r10.getObject(r14, r3)
            com.google.android.gms.internal.play_billing.zzcf r0 = (com.google.android.gms.internal.play_billing.zzcf) r0
            boolean r1 = r0.zzc()
            if (r1 != 0) goto L_0x029d
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0295
            r1 = 10
            goto L_0x0296
        L_0x0295:
            int r1 = r1 + r1
        L_0x0296:
            com.google.android.gms.internal.play_billing.zzcf r0 = r0.zzd(r1)
            r10.putObject(r14, r3, r0)
        L_0x029d:
            r7 = r0
            com.google.android.gms.internal.play_billing.zzdp r0 = r15.zzB(r12)
            r1 = r21
            r2 = r30
            r3 = r13
            r4 = r32
            r20 = r5
            r5 = r7
            r24 = r6
            r6 = r34
            int r0 = com.google.android.gms.internal.play_billing.zzao.zze(r0, r1, r2, r3, r4, r5, r6)
            r13 = r32
            r11 = r33
            r1 = r8
            r2 = r12
            r5 = r20
            r3 = r21
            r6 = r24
            r8 = -1
            r12 = r30
            goto L_0x001e
        L_0x02c5:
            r20 = r5
            r24 = r6
            r31 = r8
            r27 = r10
            r22 = r12
            r15 = r13
            r19 = -1
            goto L_0x035f
        L_0x02d4:
            r20 = r5
            r24 = r6
            r0 = 49
            if (r11 > r0) goto L_0x0331
            r7 = r18
            long r6 = (long) r7
            r0 = r28
            r5 = r1
            r1 = r29
            r2 = r30
            r25 = r3
            r3 = r13
            r4 = r32
            r18 = r5
            r5 = r21
            r22 = r6
            r6 = r8
            r7 = r18
            r31 = r8
            r19 = -1
            r8 = r12
            r27 = r10
            r9 = r22
            r15 = r33
            r22 = r12
            r15 = r13
            r12 = r25
            r14 = r34
            int r0 = r0.zzs(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            if (r0 == r15) goto L_0x0328
        L_0x030c:
            r15 = r28
            r14 = r29
            r12 = r30
            r1 = r31
            r13 = r32
            r11 = r33
            r9 = r34
            r8 = r19
            r5 = r20
            r3 = r21
            r2 = r22
            r6 = r24
        L_0x0324:
            r10 = r27
            goto L_0x001e
        L_0x0328:
            r2 = r0
            r7 = r21
            r6 = r24
            r0 = r33
            goto L_0x0385
        L_0x0331:
            r25 = r3
            r31 = r8
            r27 = r10
            r22 = r12
            r15 = r13
            r7 = r18
            r19 = -1
            r18 = r1
            r0 = 50
            r8 = r18
            if (r11 != r0) goto L_0x0367
            r0 = 2
            if (r8 != r0) goto L_0x035f
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r15
            r4 = r32
            r5 = r22
            r6 = r25
            r8 = r34
            int r0 = r0.zzq(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r15) goto L_0x0328
            goto L_0x030c
        L_0x035f:
            r0 = r33
            r2 = r15
            r7 = r21
            r6 = r24
            goto L_0x0385
        L_0x0367:
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r15
            r4 = r32
            r5 = r21
            r6 = r31
            r9 = r7
            r7 = r8
            r8 = r9
            r9 = r11
            r10 = r25
            r12 = r22
            r13 = r34
            int r0 = r0.zzr(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r15) goto L_0x0328
            goto L_0x030c
        L_0x0385:
            if (r7 != r0) goto L_0x0394
            if (r0 == 0) goto L_0x0394
            r8 = r28
            r12 = r29
            r9 = r0
            r0 = r2
            r3 = r7
            r5 = r20
            goto L_0x03fa
        L_0x0394:
            r8 = r28
            r9 = r0
            boolean r0 = r8.zzh
            if (r0 == 0) goto L_0x03ca
            r10 = r34
            com.google.android.gms.internal.play_billing.zzbn r0 = r10.zzd
            com.google.android.gms.internal.play_billing.zzbn r1 = com.google.android.gms.internal.play_billing.zzbn.zza
            if (r0 == r1) goto L_0x03c5
            com.google.android.gms.internal.play_billing.zzdf r1 = r8.zzg
            r11 = r31
            com.google.android.gms.internal.play_billing.zzbz r0 = r0.zzb(r1, r11)
            if (r0 != 0) goto L_0x03bf
            com.google.android.gms.internal.play_billing.zzeh r4 = zzd(r29)
            r0 = r7
            r1 = r30
            r3 = r32
            r5 = r34
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzi(r0, r1, r2, r3, r4, r5)
            r12 = r29
            goto L_0x03df
        L_0x03bf:
            r12 = r29
            r0 = r12
            com.google.android.gms.internal.play_billing.zzby r0 = (com.google.android.gms.internal.play_billing.zzby) r0
            throw r17
        L_0x03c5:
            r12 = r29
            r11 = r31
            goto L_0x03d0
        L_0x03ca:
            r12 = r29
            r11 = r31
            r10 = r34
        L_0x03d0:
            com.google.android.gms.internal.play_billing.zzeh r4 = zzd(r29)
            r0 = r7
            r1 = r30
            r3 = r32
            r5 = r34
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzi(r0, r1, r2, r3, r4, r5)
        L_0x03df:
            r13 = r32
            r3 = r7
            r15 = r8
            r1 = r11
            r14 = r12
            r8 = r19
            r5 = r20
            r2 = r22
            r12 = r30
            r11 = r9
            r9 = r10
            goto L_0x0324
        L_0x03f1:
            r20 = r5
            r24 = r6
            r27 = r10
            r9 = r11
            r12 = r14
            r8 = r15
        L_0x03fa:
            r1 = 1048575(0xfffff, float:1.469367E-39)
            if (r6 == r1) goto L_0x0405
            long r6 = (long) r6
            r2 = r27
            r2.putInt(r12, r6, r5)
        L_0x0405:
            int r2 = r8.zzj
        L_0x0407:
            int r4 = r8.zzk
            if (r2 >= r4) goto L_0x0432
            int[] r4 = r8.zzi
            r4 = r4[r2]
            int[] r5 = r8.zzc
            r5 = r5[r4]
            int r5 = r8.zzy(r4)
            r5 = r5 & r1
            long r5 = (long) r5
            java.lang.Object r5 = com.google.android.gms.internal.play_billing.zzeq.zzf(r12, r5)
            if (r5 != 0) goto L_0x0420
            goto L_0x0426
        L_0x0420:
            com.google.android.gms.internal.play_billing.zzce r6 = r8.zzA(r4)
            if (r6 != 0) goto L_0x0429
        L_0x0426:
            int r2 = r2 + 1
            goto L_0x0407
        L_0x0429:
            com.google.android.gms.internal.play_billing.zzcz r5 = (com.google.android.gms.internal.play_billing.zzcz) r5
            java.lang.Object r0 = r8.zzC(r4)
            com.google.android.gms.internal.play_billing.zzcy r0 = (com.google.android.gms.internal.play_billing.zzcy) r0
            throw r17
        L_0x0432:
            r1 = r32
            if (r9 != 0) goto L_0x043e
            if (r0 != r1) goto L_0x0439
            goto L_0x0442
        L_0x0439:
            com.google.android.gms.internal.play_billing.zzci r0 = com.google.android.gms.internal.play_billing.zzci.zze()
            throw r0
        L_0x043e:
            if (r0 > r1) goto L_0x0443
            if (r3 != r9) goto L_0x0443
        L_0x0442:
            return r0
        L_0x0443:
            com.google.android.gms.internal.play_billing.zzci r0 = com.google.android.gms.internal.play_billing.zzci.zze()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.zzan):int");
    }

    public final Object zze() {
        return ((zzcb) this.zzg).zzi();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzf(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = zzS(r8)
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            boolean r0 = r8 instanceof com.google.android.gms.internal.play_billing.zzcb
            r1 = 0
            if (r0 == 0) goto L_0x001a
            r0 = r8
            com.google.android.gms.internal.play_billing.zzcb r0 = (com.google.android.gms.internal.play_billing.zzcb) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.zzq(r2)
            r0.zza = r1
            r0.zzo()
        L_0x001a:
            int[] r0 = r7.zzc
            int r0 = r0.length
        L_0x001d:
            if (r1 >= r0) goto L_0x0075
            int r2 = r7.zzy(r1)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            int r2 = zzx(r2)
            long r3 = (long) r3
            r5 = 9
            if (r2 == r5) goto L_0x005f
            r5 = 60
            if (r2 == r5) goto L_0x0054
            r5 = 68
            if (r2 == r5) goto L_0x0054
            switch(r2) {
                case 17: goto L_0x005f;
                case 18: goto L_0x004e;
                case 19: goto L_0x004e;
                case 20: goto L_0x004e;
                case 21: goto L_0x004e;
                case 22: goto L_0x004e;
                case 23: goto L_0x004e;
                case 24: goto L_0x004e;
                case 25: goto L_0x004e;
                case 26: goto L_0x004e;
                case 27: goto L_0x004e;
                case 28: goto L_0x004e;
                case 29: goto L_0x004e;
                case 30: goto L_0x004e;
                case 31: goto L_0x004e;
                case 32: goto L_0x004e;
                case 33: goto L_0x004e;
                case 34: goto L_0x004e;
                case 35: goto L_0x004e;
                case 36: goto L_0x004e;
                case 37: goto L_0x004e;
                case 38: goto L_0x004e;
                case 39: goto L_0x004e;
                case 40: goto L_0x004e;
                case 41: goto L_0x004e;
                case 42: goto L_0x004e;
                case 43: goto L_0x004e;
                case 44: goto L_0x004e;
                case 45: goto L_0x004e;
                case 46: goto L_0x004e;
                case 47: goto L_0x004e;
                case 48: goto L_0x004e;
                case 49: goto L_0x004e;
                case 50: goto L_0x003c;
                default: goto L_0x003b;
            }
        L_0x003b:
            goto L_0x0072
        L_0x003c:
            sun.misc.Unsafe r2 = zzb
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L_0x0072
            r6 = r5
            com.google.android.gms.internal.play_billing.zzcz r6 = (com.google.android.gms.internal.play_billing.zzcz) r6
            r6.zzc()
            r2.putObject(r8, r3, r5)
            goto L_0x0072
        L_0x004e:
            com.google.android.gms.internal.play_billing.zzct r2 = r7.zzl
            r2.zza(r8, r3)
            goto L_0x0072
        L_0x0054:
            int[] r2 = r7.zzc
            r2 = r2[r1]
            boolean r2 = r7.zzT(r8, r2, r1)
            if (r2 == 0) goto L_0x0072
            goto L_0x0065
        L_0x005f:
            boolean r2 = r7.zzP(r8, r1)
            if (r2 == 0) goto L_0x0072
        L_0x0065:
            com.google.android.gms.internal.play_billing.zzdp r2 = r7.zzB(r1)
            sun.misc.Unsafe r5 = zzb
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.zzf(r3)
        L_0x0072:
            int r1 = r1 + 3
            goto L_0x001d
        L_0x0075:
            com.google.android.gms.internal.play_billing.zzeg r0 = r7.zzm
            r0.zzg(r8)
            boolean r0 = r7.zzh
            if (r0 == 0) goto L_0x0083
            com.google.android.gms.internal.play_billing.zzbo r0 = r7.zzn
            r0.zzb(r8)
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zzf(java.lang.Object):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0034, code lost:
        com.google.android.gms.internal.play_billing.zzeq.zzs(r7, r4, com.google.android.gms.internal.play_billing.zzeq.zzf(r8, r4));
        zzK(r7, r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0098, code lost:
        com.google.android.gms.internal.play_billing.zzeq.zzs(r7, r4, com.google.android.gms.internal.play_billing.zzeq.zzf(r8, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00c2, code lost:
        com.google.android.gms.internal.play_billing.zzeq.zzq(r7, r4, com.google.android.gms.internal.play_billing.zzeq.zzc(r8, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00d7, code lost:
        com.google.android.gms.internal.play_billing.zzeq.zzr(r7, r4, com.google.android.gms.internal.play_billing.zzeq.zzd(r8, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00fa, code lost:
        zzJ(r7, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00fd, code lost:
        r0 = r0 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzg(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            zzG(r7)
            r8.getClass()
            r0 = 0
        L_0x0007:
            int[] r1 = r6.zzc
            int r1 = r1.length
            if (r0 >= r1) goto L_0x0101
            int r1 = r6.zzy(r0)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r1
            int[] r3 = r6.zzc
            r3 = r3[r0]
            int r1 = zzx(r1)
            long r4 = (long) r2
            switch(r1) {
                case 0: goto L_0x00ed;
                case 1: goto L_0x00df;
                case 2: goto L_0x00d1;
                case 3: goto L_0x00ca;
                case 4: goto L_0x00bc;
                case 5: goto L_0x00b5;
                case 6: goto L_0x00ae;
                case 7: goto L_0x00a0;
                case 8: goto L_0x0092;
                case 9: goto L_0x008d;
                case 10: goto L_0x0086;
                case 11: goto L_0x007f;
                case 12: goto L_0x0078;
                case 13: goto L_0x0071;
                case 14: goto L_0x0069;
                case 15: goto L_0x0062;
                case 16: goto L_0x005a;
                case 17: goto L_0x008d;
                case 18: goto L_0x0053;
                case 19: goto L_0x0053;
                case 20: goto L_0x0053;
                case 21: goto L_0x0053;
                case 22: goto L_0x0053;
                case 23: goto L_0x0053;
                case 24: goto L_0x0053;
                case 25: goto L_0x0053;
                case 26: goto L_0x0053;
                case 27: goto L_0x0053;
                case 28: goto L_0x0053;
                case 29: goto L_0x0053;
                case 30: goto L_0x0053;
                case 31: goto L_0x0053;
                case 32: goto L_0x0053;
                case 33: goto L_0x0053;
                case 34: goto L_0x0053;
                case 35: goto L_0x0053;
                case 36: goto L_0x0053;
                case 37: goto L_0x0053;
                case 38: goto L_0x0053;
                case 39: goto L_0x0053;
                case 40: goto L_0x0053;
                case 41: goto L_0x0053;
                case 42: goto L_0x0053;
                case 43: goto L_0x0053;
                case 44: goto L_0x0053;
                case 45: goto L_0x0053;
                case 46: goto L_0x0053;
                case 47: goto L_0x0053;
                case 48: goto L_0x0053;
                case 49: goto L_0x0053;
                case 50: goto L_0x0040;
                case 51: goto L_0x002e;
                case 52: goto L_0x002e;
                case 53: goto L_0x002e;
                case 54: goto L_0x002e;
                case 55: goto L_0x002e;
                case 56: goto L_0x002e;
                case 57: goto L_0x002e;
                case 58: goto L_0x002e;
                case 59: goto L_0x002e;
                case 60: goto L_0x0029;
                case 61: goto L_0x0022;
                case 62: goto L_0x0022;
                case 63: goto L_0x0022;
                case 64: goto L_0x0022;
                case 65: goto L_0x0022;
                case 66: goto L_0x0022;
                case 67: goto L_0x0022;
                case 68: goto L_0x0029;
                default: goto L_0x0020;
            }
        L_0x0020:
            goto L_0x00fd
        L_0x0022:
            boolean r1 = r6.zzT(r8, r3, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x0034
        L_0x0029:
            r6.zzI(r7, r8, r0)
            goto L_0x00fd
        L_0x002e:
            boolean r1 = r6.zzT(r8, r3, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x0034:
            java.lang.Object r1 = com.google.android.gms.internal.play_billing.zzeq.zzf(r8, r4)
            com.google.android.gms.internal.play_billing.zzeq.zzs(r7, r4, r1)
            r6.zzK(r7, r3, r0)
            goto L_0x00fd
        L_0x0040:
            int r1 = com.google.android.gms.internal.play_billing.zzdr.zza
            java.lang.Object r1 = com.google.android.gms.internal.play_billing.zzeq.zzf(r7, r4)
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.zzeq.zzf(r8, r4)
            java.lang.Object r1 = com.google.android.gms.internal.play_billing.zzda.zzb(r1, r2)
            com.google.android.gms.internal.play_billing.zzeq.zzs(r7, r4, r1)
            goto L_0x00fd
        L_0x0053:
            com.google.android.gms.internal.play_billing.zzct r1 = r6.zzl
            r1.zzb(r7, r8, r4)
            goto L_0x00fd
        L_0x005a:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00d7
        L_0x0062:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x007e
        L_0x0069:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00d7
        L_0x0071:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x007e
        L_0x0078:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x007e:
            goto L_0x00c2
        L_0x007f:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00c2
        L_0x0086:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x0098
        L_0x008d:
            r6.zzH(r7, r8, r0)
            goto L_0x00fd
        L_0x0092:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x0098:
            java.lang.Object r1 = com.google.android.gms.internal.play_billing.zzeq.zzf(r8, r4)
            com.google.android.gms.internal.play_billing.zzeq.zzs(r7, r4, r1)
            goto L_0x00fa
        L_0x00a0:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            boolean r1 = com.google.android.gms.internal.play_billing.zzeq.zzw(r8, r4)
            com.google.android.gms.internal.play_billing.zzeq.zzm(r7, r4, r1)
            goto L_0x00fa
        L_0x00ae:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00c2
        L_0x00b5:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00d7
        L_0x00bc:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x00c2:
            int r1 = com.google.android.gms.internal.play_billing.zzeq.zzc(r8, r4)
            com.google.android.gms.internal.play_billing.zzeq.zzq(r7, r4, r1)
            goto L_0x00fa
        L_0x00ca:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00d7
        L_0x00d1:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x00d7:
            long r1 = com.google.android.gms.internal.play_billing.zzeq.zzd(r8, r4)
            com.google.android.gms.internal.play_billing.zzeq.zzr(r7, r4, r1)
            goto L_0x00fa
        L_0x00df:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            float r1 = com.google.android.gms.internal.play_billing.zzeq.zzb(r8, r4)
            com.google.android.gms.internal.play_billing.zzeq.zzp(r7, r4, r1)
            goto L_0x00fa
        L_0x00ed:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            double r1 = com.google.android.gms.internal.play_billing.zzeq.zza(r8, r4)
            com.google.android.gms.internal.play_billing.zzeq.zzo(r7, r4, r1)
        L_0x00fa:
            r6.zzJ(r7, r0)
        L_0x00fd:
            int r0 = r0 + 3
            goto L_0x0007
        L_0x0101:
            com.google.android.gms.internal.play_billing.zzeg r0 = r6.zzm
            com.google.android.gms.internal.play_billing.zzdr.zzB(r0, r7, r8)
            boolean r7 = r6.zzh
            if (r7 != 0) goto L_0x010b
            return
        L_0x010b:
            com.google.android.gms.internal.play_billing.zzbo r7 = r6.zzn
            r7.zza(r8)
            r7 = 0
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zzg(java.lang.Object, java.lang.Object):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v3, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x02cb, code lost:
        if (r0 != r15) goto L_0x0288;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x02ed, code lost:
        if (r0 != r15) goto L_0x0288;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0096, code lost:
        r5 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00f4, code lost:
        r10.putObject(r14, r8, r11.zzc);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x018e, code lost:
        r1 = r11.zza;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0190, code lost:
        r10.putInt(r14, r8, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01de, code lost:
        r6 = r6 | r22;
        r2 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01e1, code lost:
        r1 = r19;
        r8 = r24;
        r9 = -1;
        r13 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01ea, code lost:
        r2 = r5;
        r27 = r10;
        r22 = r13;
        r18 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0286, code lost:
        if (r0 != r15) goto L_0x0288;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x029e, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzh(java.lang.Object r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.play_billing.zzan r35) throws java.io.IOException {
        /*
            r30 = this;
            r15 = r30
            r14 = r31
            r12 = r32
            r13 = r34
            r11 = r35
            com.google.android.gms.internal.play_billing.zzew r0 = com.google.android.gms.internal.play_billing.zzew.DOUBLE
            int r0 = r15.zzo
            r9 = -1
            int r0 = r0 + r9
            if (r0 == 0) goto L_0x0332
            zzG(r31)
            sun.misc.Unsafe r10 = zzb
            r16 = 0
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r33
            r7 = r8
            r1 = r9
            r2 = r16
            r6 = r2
        L_0x0023:
            if (r0 >= r13) goto L_0x0317
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x0035
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzk(r0, r12, r3, r11)
            int r3 = r11.zza
            r4 = r0
            r17 = r3
            goto L_0x0038
        L_0x0035:
            r17 = r0
            r4 = r3
        L_0x0038:
            int r5 = r17 >>> 3
            if (r5 <= r1) goto L_0x0043
            int r2 = r2 / 3
            int r0 = r15.zzu(r5, r2)
            goto L_0x0047
        L_0x0043:
            int r0 = r15.zzt(r5)
        L_0x0047:
            r2 = r0
            if (r2 != r9) goto L_0x0055
            r2 = r4
            r19 = r5
            r18 = r9
            r27 = r10
            r22 = r16
            goto L_0x02f0
        L_0x0055:
            r3 = r17 & 7
            int[] r0 = r15.zzc
            int r1 = r2 + 1
            r1 = r0[r1]
            int r13 = zzx(r1)
            r9 = r1 & r8
            long r8 = (long) r9
            r33 = r5
            r5 = 17
            r20 = r1
            if (r13 > r5) goto L_0x01f3
            int r5 = r2 + 2
            r0 = r0[r5]
            int r5 = r0 >>> 20
            r1 = 1
            int r22 = r1 << r5
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r5
            r19 = r2
            if (r0 == r7) goto L_0x008c
            if (r7 == r5) goto L_0x0083
            long r1 = (long) r7
            r10.putInt(r14, r1, r6)
        L_0x0083:
            if (r0 == r5) goto L_0x008b
            long r1 = (long) r0
            int r1 = r10.getInt(r14, r1)
            r6 = r1
        L_0x008b:
            r7 = r0
        L_0x008c:
            r0 = 5
            switch(r13) {
                case 0: goto L_0x01c7;
                case 1: goto L_0x01b0;
                case 2: goto L_0x0194;
                case 3: goto L_0x0194;
                case 4: goto L_0x0181;
                case 5: goto L_0x0166;
                case 6: goto L_0x0153;
                case 7: goto L_0x0136;
                case 8: goto L_0x011d;
                case 9: goto L_0x00fb;
                case 10: goto L_0x00e7;
                case 11: goto L_0x0181;
                case 12: goto L_0x00d9;
                case 13: goto L_0x0153;
                case 14: goto L_0x0166;
                case 15: goto L_0x00c5;
                case 16: goto L_0x0099;
                default: goto L_0x0090;
            }
        L_0x0090:
            r24 = r5
            r13 = r19
            r19 = r33
        L_0x0096:
            r5 = r4
            goto L_0x01ea
        L_0x0099:
            if (r3 != 0) goto L_0x00bb
            int r13 = com.google.android.gms.internal.play_billing.zzao.zzm(r12, r4, r11)
            long r0 = r11.zzb
            long r20 = com.google.android.gms.internal.play_billing.zzbe.zzc(r0)
            r0 = r10
            r1 = r31
            r4 = r19
            r2 = r8
            r19 = r33
            r8 = r4
            r24 = r5
            r4 = r20
            r0.putLong(r1, r2, r4)
            r6 = r6 | r22
            r2 = r8
            r0 = r13
            goto L_0x01e1
        L_0x00bb:
            r24 = r5
            r8 = r19
            r19 = r33
            r5 = r4
            r13 = r8
            goto L_0x01ea
        L_0x00c5:
            r24 = r5
            r13 = r19
            r19 = r33
            if (r3 != 0) goto L_0x0096
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzj(r12, r4, r11)
            int r1 = r11.zza
            int r1 = com.google.android.gms.internal.play_billing.zzbe.zzb(r1)
            goto L_0x0190
        L_0x00d9:
            r24 = r5
            r13 = r19
            r19 = r33
            if (r3 != 0) goto L_0x0096
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzj(r12, r4, r11)
            goto L_0x018e
        L_0x00e7:
            r24 = r5
            r13 = r19
            r0 = 2
            r19 = r33
            if (r3 != r0) goto L_0x0096
            int r0 = com.google.android.gms.internal.play_billing.zzao.zza(r12, r4, r11)
        L_0x00f4:
            java.lang.Object r1 = r11.zzc
            r10.putObject(r14, r8, r1)
            goto L_0x01de
        L_0x00fb:
            r24 = r5
            r13 = r19
            r0 = 2
            r19 = r33
            if (r3 != r0) goto L_0x0096
            java.lang.Object r8 = r15.zzD(r14, r13)
            com.google.android.gms.internal.play_billing.zzdp r1 = r15.zzB(r13)
            r0 = r8
            r2 = r32
            r3 = r4
            r4 = r34
            r5 = r35
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzo(r0, r1, r2, r3, r4, r5)
            r15.zzL(r14, r13, r8)
            goto L_0x01de
        L_0x011d:
            r24 = r5
            r13 = r19
            r0 = 2
            r19 = r33
            if (r3 != r0) goto L_0x0096
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r20 & r0
            if (r0 != 0) goto L_0x0131
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzg(r12, r4, r11)
            goto L_0x00f4
        L_0x0131:
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzh(r12, r4, r11)
            goto L_0x00f4
        L_0x0136:
            r24 = r5
            r13 = r19
            r19 = r33
            if (r3 != 0) goto L_0x0096
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzm(r12, r4, r11)
            long r1 = r11.zzb
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x014c
            r1 = 1
            goto L_0x014e
        L_0x014c:
            r1 = r16
        L_0x014e:
            com.google.android.gms.internal.play_billing.zzeq.zzm(r14, r8, r1)
            goto L_0x01de
        L_0x0153:
            r24 = r5
            r13 = r19
            r19 = r33
            if (r3 != r0) goto L_0x0096
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzb(r12, r4)
            r10.putInt(r14, r8, r0)
            int r0 = r4 + 4
            goto L_0x01de
        L_0x0166:
            r24 = r5
            r13 = r19
            r0 = 1
            r19 = r33
            if (r3 != r0) goto L_0x0096
            long r20 = com.google.android.gms.internal.play_billing.zzao.zzp(r12, r4)
            r0 = r10
            r1 = r31
            r2 = r8
            r8 = r4
            r4 = r20
            r0.putLong(r1, r2, r4)
            int r0 = r8 + 8
            goto L_0x01de
        L_0x0181:
            r24 = r5
            r13 = r19
            r19 = r33
            r5 = r4
            if (r3 != 0) goto L_0x01ea
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzj(r12, r5, r11)
        L_0x018e:
            int r1 = r11.zza
        L_0x0190:
            r10.putInt(r14, r8, r1)
            goto L_0x01de
        L_0x0194:
            r24 = r5
            r13 = r19
            r19 = r33
            r5 = r4
            if (r3 != 0) goto L_0x01ea
            int r17 = com.google.android.gms.internal.play_billing.zzao.zzm(r12, r5, r11)
            long r4 = r11.zzb
            r0 = r10
            r1 = r31
            r2 = r8
            r0.putLong(r1, r2, r4)
            r6 = r6 | r22
            r2 = r13
            r0 = r17
            goto L_0x01e1
        L_0x01b0:
            r24 = r5
            r13 = r19
            r19 = r33
            r5 = r4
            if (r3 != r0) goto L_0x01ea
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzb(r12, r5)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            com.google.android.gms.internal.play_billing.zzeq.zzp(r14, r8, r0)
            int r0 = r5 + 4
            goto L_0x01de
        L_0x01c7:
            r24 = r5
            r13 = r19
            r0 = 1
            r19 = r33
            r5 = r4
            if (r3 != r0) goto L_0x01ea
            long r0 = com.google.android.gms.internal.play_billing.zzao.zzp(r12, r5)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            com.google.android.gms.internal.play_billing.zzeq.zzo(r14, r8, r0)
            int r0 = r5 + 8
        L_0x01de:
            r6 = r6 | r22
            r2 = r13
        L_0x01e1:
            r1 = r19
            r8 = r24
            r9 = -1
            r13 = r34
            goto L_0x0023
        L_0x01ea:
            r2 = r5
            r27 = r10
            r22 = r13
            r18 = -1
            goto L_0x02f0
        L_0x01f3:
            r19 = r33
            r5 = r4
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r2
            r0 = 27
            if (r13 != r0) goto L_0x024d
            r0 = 2
            if (r3 != r0) goto L_0x0240
            java.lang.Object r0 = r10.getObject(r14, r8)
            com.google.android.gms.internal.play_billing.zzcf r0 = (com.google.android.gms.internal.play_billing.zzcf) r0
            boolean r1 = r0.zzc()
            if (r1 != 0) goto L_0x021e
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0216
            r1 = 10
            goto L_0x0217
        L_0x0216:
            int r1 = r1 + r1
        L_0x0217:
            com.google.android.gms.internal.play_billing.zzcf r0 = r0.zzd(r1)
            r10.putObject(r14, r8, r0)
        L_0x021e:
            r8 = r0
            com.google.android.gms.internal.play_billing.zzdp r0 = r15.zzB(r4)
            r1 = r17
            r2 = r32
            r3 = r5
            r22 = r4
            r4 = r34
            r5 = r8
            r8 = r6
            r6 = r35
            int r0 = com.google.android.gms.internal.play_billing.zzao.zze(r0, r1, r2, r3, r4, r5, r6)
            r13 = r34
            r6 = r8
            r1 = r19
            r2 = r22
            r8 = r24
            r9 = -1
            goto L_0x0023
        L_0x0240:
            r22 = r4
            r15 = r5
            r25 = r6
            r26 = r7
            r27 = r10
            r18 = -1
            goto L_0x02ce
        L_0x024d:
            r22 = r4
            r0 = 49
            if (r13 > r0) goto L_0x02a0
            r1 = r20
            long r1 = (long) r1
            r0 = r30
            r20 = r1
            r1 = r31
            r2 = r32
            r4 = r3
            r3 = r5
            r33 = r4
            r4 = r34
            r15 = r5
            r5 = r17
            r25 = r6
            r6 = r19
            r26 = r7
            r7 = r33
            r28 = r8
            r9 = r24
            r23 = r28
            r8 = r22
            r27 = r10
            r18 = -1
            r9 = r20
            r11 = r13
            r12 = r23
            r14 = r35
            int r0 = r0.zzs(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            if (r0 == r15) goto L_0x029e
        L_0x0288:
            r15 = r30
            r14 = r31
            r12 = r32
            r13 = r34
            r11 = r35
            r9 = r18
            r1 = r19
            r2 = r22
            r6 = r25
            r7 = r26
            goto L_0x0310
        L_0x029e:
            r2 = r0
            goto L_0x02cf
        L_0x02a0:
            r33 = r3
            r15 = r5
            r25 = r6
            r26 = r7
            r23 = r8
            r27 = r10
            r1 = r20
            r18 = -1
            r0 = 50
            r7 = r33
            if (r13 != r0) goto L_0x02d4
            r0 = 2
            if (r7 != r0) goto L_0x02ce
            r0 = r30
            r1 = r31
            r2 = r32
            r3 = r15
            r4 = r34
            r5 = r22
            r6 = r23
            r8 = r35
            int r0 = r0.zzq(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r15) goto L_0x029e
            goto L_0x0288
        L_0x02ce:
            r2 = r15
        L_0x02cf:
            r6 = r25
            r7 = r26
            goto L_0x02f0
        L_0x02d4:
            r0 = r30
            r8 = r1
            r1 = r31
            r2 = r32
            r3 = r15
            r4 = r34
            r5 = r17
            r6 = r19
            r9 = r13
            r10 = r23
            r12 = r22
            r13 = r35
            int r0 = r0.zzr(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r15) goto L_0x029e
            goto L_0x0288
        L_0x02f0:
            com.google.android.gms.internal.play_billing.zzeh r4 = zzd(r31)
            r0 = r17
            r1 = r32
            r3 = r34
            r5 = r35
            int r0 = com.google.android.gms.internal.play_billing.zzao.zzi(r0, r1, r2, r3, r4, r5)
            r15 = r30
            r14 = r31
            r12 = r32
            r13 = r34
            r11 = r35
            r9 = r18
            r1 = r19
            r2 = r22
        L_0x0310:
            r10 = r27
            r8 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0023
        L_0x0317:
            r25 = r6
            r1 = r8
            r27 = r10
            if (r7 == r1) goto L_0x0328
            long r1 = (long) r7
            r3 = r31
            r6 = r25
            r4 = r27
            r4.putInt(r3, r1, r6)
        L_0x0328:
            r4 = r34
            if (r0 != r4) goto L_0x032d
            return
        L_0x032d:
            com.google.android.gms.internal.play_billing.zzci r0 = com.google.android.gms.internal.play_billing.zzci.zze()
            throw r0
        L_0x0332:
            r4 = r13
            r3 = r14
            r5 = 0
            r0 = r30
            r1 = r31
            r2 = r32
            r3 = r33
            r4 = r34
            r6 = r35
            r0.zzc(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zzh(java.lang.Object, byte[], int, int, com.google.android.gms.internal.play_billing.zzan):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02f8, code lost:
        r2.zzA(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0309, code lost:
        r2.zzy(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x031a, code lost:
        r2.zzw(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x032b, code lost:
        r2.zzi(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x033c, code lost:
        r2.zzH(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0347, code lost:
        r2.zzd(r9, (com.google.android.gms.internal.play_billing.zzba) com.google.android.gms.internal.play_billing.zzeq.zzf(r1, (long) (r8 & 1048575)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x035a, code lost:
        r2.zzv(r9, com.google.android.gms.internal.play_billing.zzeq.zzf(r1, (long) (r8 & 1048575)), zzB(r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x036f, code lost:
        zzV(r9, com.google.android.gms.internal.play_billing.zzeq.zzf(r1, (long) (r8 & 1048575)), r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0386, code lost:
        r2.zzb(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0397, code lost:
        r2.zzk(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x03a7, code lost:
        r2.zzm(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x03b7, code lost:
        r2.zzr(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x03c7, code lost:
        r2.zzJ(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x03d7, code lost:
        r2.zzt(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x03e7, code lost:
        r2.zzo(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x03f7, code lost:
        r2.zzf(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x0445, code lost:
        r14 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x069f, code lost:
        r14 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:320:0x0850, code lost:
        r8 = r8 + 3;
        r6 = r14;
        r7 = 1048575;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x02cc, code lost:
        r2.zzq(r9, com.google.android.gms.internal.play_billing.zzeq.zzf(r1, (long) (r8 & 1048575)), zzB(r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x02e7, code lost:
        r2.zzC(r9, r10);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzi(java.lang.Object r17, com.google.android.gms.internal.play_billing.zzey r18) throws java.io.IOException {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            com.google.android.gms.internal.play_billing.zzew r3 = com.google.android.gms.internal.play_billing.zzew.DOUBLE
            int r3 = r0.zzo
            int r3 = r3 + -1
            r4 = 0
            r5 = 1
            r6 = 0
            r7 = 1048575(0xfffff, float:1.469367E-39)
            if (r3 == 0) goto L_0x040e
            boolean r3 = r0.zzh
            if (r3 != 0) goto L_0x0408
            int[] r3 = r0.zzc
            int r3 = r3.length
            r4 = r6
        L_0x001c:
            if (r4 >= r3) goto L_0x03fe
            int r8 = r0.zzy(r4)
            int[] r9 = r0.zzc
            r9 = r9[r4]
            int r10 = zzx(r8)
            switch(r10) {
                case 0: goto L_0x03eb;
                case 1: goto L_0x03db;
                case 2: goto L_0x03cb;
                case 3: goto L_0x03bb;
                case 4: goto L_0x03ab;
                case 5: goto L_0x039b;
                case 6: goto L_0x038b;
                case 7: goto L_0x037a;
                case 8: goto L_0x0369;
                case 9: goto L_0x0354;
                case 10: goto L_0x0341;
                case 11: goto L_0x0330;
                case 12: goto L_0x031f;
                case 13: goto L_0x030e;
                case 14: goto L_0x02fd;
                case 15: goto L_0x02ec;
                case 16: goto L_0x02db;
                case 17: goto L_0x02c6;
                case 18: goto L_0x02b9;
                case 19: goto L_0x02ac;
                case 20: goto L_0x029f;
                case 21: goto L_0x0292;
                case 22: goto L_0x0285;
                case 23: goto L_0x0278;
                case 24: goto L_0x026b;
                case 25: goto L_0x025e;
                case 26: goto L_0x0251;
                case 27: goto L_0x0240;
                case 28: goto L_0x0233;
                case 29: goto L_0x0226;
                case 30: goto L_0x0219;
                case 31: goto L_0x020c;
                case 32: goto L_0x01ff;
                case 33: goto L_0x01f2;
                case 34: goto L_0x01e5;
                case 35: goto L_0x01d8;
                case 36: goto L_0x01cb;
                case 37: goto L_0x01be;
                case 38: goto L_0x01b1;
                case 39: goto L_0x01a4;
                case 40: goto L_0x0197;
                case 41: goto L_0x018a;
                case 42: goto L_0x017d;
                case 43: goto L_0x0170;
                case 44: goto L_0x0163;
                case 45: goto L_0x0156;
                case 46: goto L_0x0149;
                case 47: goto L_0x013c;
                case 48: goto L_0x012f;
                case 49: goto L_0x011e;
                case 50: goto L_0x0113;
                case 51: goto L_0x0105;
                case 52: goto L_0x00f7;
                case 53: goto L_0x00e9;
                case 54: goto L_0x00db;
                case 55: goto L_0x00cd;
                case 56: goto L_0x00bf;
                case 57: goto L_0x00b1;
                case 58: goto L_0x00a3;
                case 59: goto L_0x009b;
                case 60: goto L_0x0093;
                case 61: goto L_0x008b;
                case 62: goto L_0x007d;
                case 63: goto L_0x006f;
                case 64: goto L_0x0061;
                case 65: goto L_0x0053;
                case 66: goto L_0x0045;
                case 67: goto L_0x0037;
                case 68: goto L_0x002f;
                default: goto L_0x002d;
            }
        L_0x002d:
            goto L_0x03fa
        L_0x002f:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            goto L_0x02cc
        L_0x0037:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            long r10 = zzz(r1, r10)
            goto L_0x02e7
        L_0x0045:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = zzp(r1, r10)
            goto L_0x02f8
        L_0x0053:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            long r10 = zzz(r1, r10)
            goto L_0x0309
        L_0x0061:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = zzp(r1, r10)
            goto L_0x031a
        L_0x006f:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = zzp(r1, r10)
            goto L_0x032b
        L_0x007d:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = zzp(r1, r10)
            goto L_0x033c
        L_0x008b:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            goto L_0x0347
        L_0x0093:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            goto L_0x035a
        L_0x009b:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            goto L_0x036f
        L_0x00a3:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            boolean r8 = zzU(r1, r10)
            goto L_0x0386
        L_0x00b1:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = zzp(r1, r10)
            goto L_0x0397
        L_0x00bf:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            long r10 = zzz(r1, r10)
            goto L_0x03a7
        L_0x00cd:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = zzp(r1, r10)
            goto L_0x03b7
        L_0x00db:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            long r10 = zzz(r1, r10)
            goto L_0x03c7
        L_0x00e9:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            long r10 = zzz(r1, r10)
            goto L_0x03d7
        L_0x00f7:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            float r8 = zzn(r1, r10)
            goto L_0x03e7
        L_0x0105:
            boolean r10 = r0.zzT(r1, r9, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            double r10 = zzm(r1, r10)
            goto L_0x03f7
        L_0x0113:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            r0.zzN(r2, r9, r8, r4)
            goto L_0x03fa
        L_0x011e:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdp r10 = r0.zzB(r4)
            com.google.android.gms.internal.play_billing.zzdr.zzK(r9, r8, r2, r10)
            goto L_0x03fa
        L_0x012f:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzR(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x013c:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzQ(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x0149:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzP(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x0156:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzO(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x0163:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzG(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x0170:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzT(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x017d:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzD(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x018a:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzH(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x0197:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzI(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x01a4:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzL(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x01b1:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzU(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x01be:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzM(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x01cb:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzJ(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x01d8:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzF(r9, r8, r2, r5)
            goto L_0x03fa
        L_0x01e5:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzR(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x01f2:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzQ(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x01ff:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzP(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x020c:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzO(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x0219:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzG(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x0226:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzT(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x0233:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzE(r9, r8, r2)
            goto L_0x03fa
        L_0x0240:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdp r10 = r0.zzB(r4)
            com.google.android.gms.internal.play_billing.zzdr.zzN(r9, r8, r2, r10)
            goto L_0x03fa
        L_0x0251:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzS(r9, r8, r2)
            goto L_0x03fa
        L_0x025e:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzD(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x026b:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzH(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x0278:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzI(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x0285:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzL(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x0292:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzU(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x029f:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzM(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x02ac:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzJ(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x02b9:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.play_billing.zzdr.zzF(r9, r8, r2, r6)
            goto L_0x03fa
        L_0x02c6:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
        L_0x02cc:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            com.google.android.gms.internal.play_billing.zzdp r10 = r0.zzB(r4)
            r2.zzq(r9, r8, r10)
            goto L_0x03fa
        L_0x02db:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            long r10 = com.google.android.gms.internal.play_billing.zzeq.zzd(r1, r10)
        L_0x02e7:
            r2.zzC(r9, r10)
            goto L_0x03fa
        L_0x02ec:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.play_billing.zzeq.zzc(r1, r10)
        L_0x02f8:
            r2.zzA(r9, r8)
            goto L_0x03fa
        L_0x02fd:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            long r10 = com.google.android.gms.internal.play_billing.zzeq.zzd(r1, r10)
        L_0x0309:
            r2.zzy(r9, r10)
            goto L_0x03fa
        L_0x030e:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.play_billing.zzeq.zzc(r1, r10)
        L_0x031a:
            r2.zzw(r9, r8)
            goto L_0x03fa
        L_0x031f:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.play_billing.zzeq.zzc(r1, r10)
        L_0x032b:
            r2.zzi(r9, r8)
            goto L_0x03fa
        L_0x0330:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.play_billing.zzeq.zzc(r1, r10)
        L_0x033c:
            r2.zzH(r9, r8)
            goto L_0x03fa
        L_0x0341:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
        L_0x0347:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            com.google.android.gms.internal.play_billing.zzba r8 = (com.google.android.gms.internal.play_billing.zzba) r8
            r2.zzd(r9, r8)
            goto L_0x03fa
        L_0x0354:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
        L_0x035a:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            com.google.android.gms.internal.play_billing.zzdp r10 = r0.zzB(r4)
            r2.zzv(r9, r8, r10)
            goto L_0x03fa
        L_0x0369:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
        L_0x036f:
            r8 = r8 & r7
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.play_billing.zzeq.zzf(r1, r10)
            zzV(r9, r8, r2)
            goto L_0x03fa
        L_0x037a:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            boolean r8 = com.google.android.gms.internal.play_billing.zzeq.zzw(r1, r10)
        L_0x0386:
            r2.zzb(r9, r8)
            goto L_0x03fa
        L_0x038b:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.play_billing.zzeq.zzc(r1, r10)
        L_0x0397:
            r2.zzk(r9, r8)
            goto L_0x03fa
        L_0x039b:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            long r10 = com.google.android.gms.internal.play_billing.zzeq.zzd(r1, r10)
        L_0x03a7:
            r2.zzm(r9, r10)
            goto L_0x03fa
        L_0x03ab:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.play_billing.zzeq.zzc(r1, r10)
        L_0x03b7:
            r2.zzr(r9, r8)
            goto L_0x03fa
        L_0x03bb:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            long r10 = com.google.android.gms.internal.play_billing.zzeq.zzd(r1, r10)
        L_0x03c7:
            r2.zzJ(r9, r10)
            goto L_0x03fa
        L_0x03cb:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            long r10 = com.google.android.gms.internal.play_billing.zzeq.zzd(r1, r10)
        L_0x03d7:
            r2.zzt(r9, r10)
            goto L_0x03fa
        L_0x03db:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            float r8 = com.google.android.gms.internal.play_billing.zzeq.zzb(r1, r10)
        L_0x03e7:
            r2.zzo(r9, r8)
            goto L_0x03fa
        L_0x03eb:
            boolean r10 = r0.zzP(r1, r4)
            if (r10 == 0) goto L_0x03fa
            r8 = r8 & r7
            long r10 = (long) r8
            double r10 = com.google.android.gms.internal.play_billing.zzeq.zza(r1, r10)
        L_0x03f7:
            r2.zzf(r9, r10)
        L_0x03fa:
            int r4 = r4 + 3
            goto L_0x001c
        L_0x03fe:
            com.google.android.gms.internal.play_billing.zzeg r3 = r0.zzm
            java.lang.Object r1 = r3.zzd(r1)
            r3.zzi(r1, r2)
            return
        L_0x0408:
            com.google.android.gms.internal.play_billing.zzbo r2 = r0.zzn
            r2.zza(r1)
            throw r4
        L_0x040e:
            boolean r3 = r0.zzh
            if (r3 != 0) goto L_0x0858
            int[] r3 = r0.zzc
            int r3 = r3.length
            sun.misc.Unsafe r4 = zzb
            r8 = r6
            r10 = r8
            r9 = r7
        L_0x041a:
            if (r8 >= r3) goto L_0x03fe
            int r11 = r0.zzy(r8)
            int[] r12 = r0.zzc
            r13 = r12[r8]
            int r14 = zzx(r11)
            r15 = 17
            if (r14 > r15) goto L_0x043f
            int r15 = r8 + 2
            r12 = r12[r15]
            r15 = r12 & r7
            if (r15 == r9) goto L_0x043a
            long r9 = (long) r15
            int r10 = r4.getInt(r1, r9)
            r9 = r15
        L_0x043a:
            int r12 = r12 >>> 20
            int r12 = r5 << r12
            goto L_0x0440
        L_0x043f:
            r12 = r6
        L_0x0440:
            r11 = r11 & r7
            long r6 = (long) r11
            switch(r14) {
                case 0: goto L_0x0844;
                case 1: goto L_0x0837;
                case 2: goto L_0x082a;
                case 3: goto L_0x081d;
                case 4: goto L_0x0810;
                case 5: goto L_0x0803;
                case 6: goto L_0x07f6;
                case 7: goto L_0x07e9;
                case 8: goto L_0x07db;
                case 9: goto L_0x07c9;
                case 10: goto L_0x07b9;
                case 11: goto L_0x07ab;
                case 12: goto L_0x079d;
                case 13: goto L_0x078f;
                case 14: goto L_0x0781;
                case 15: goto L_0x0773;
                case 16: goto L_0x0765;
                case 17: goto L_0x0753;
                case 18: goto L_0x0743;
                case 19: goto L_0x0733;
                case 20: goto L_0x0723;
                case 21: goto L_0x0713;
                case 22: goto L_0x0703;
                case 23: goto L_0x06f3;
                case 24: goto L_0x06e3;
                case 25: goto L_0x06d3;
                case 26: goto L_0x06c4;
                case 27: goto L_0x06b1;
                case 28: goto L_0x06a2;
                case 29: goto L_0x0691;
                case 30: goto L_0x0682;
                case 31: goto L_0x0673;
                case 32: goto L_0x0664;
                case 33: goto L_0x0655;
                case 34: goto L_0x0646;
                case 35: goto L_0x0637;
                case 36: goto L_0x0628;
                case 37: goto L_0x0619;
                case 38: goto L_0x060a;
                case 39: goto L_0x05fb;
                case 40: goto L_0x05ec;
                case 41: goto L_0x05dd;
                case 42: goto L_0x05ce;
                case 43: goto L_0x05bf;
                case 44: goto L_0x05b0;
                case 45: goto L_0x05a1;
                case 46: goto L_0x0592;
                case 47: goto L_0x0583;
                case 48: goto L_0x0574;
                case 49: goto L_0x0561;
                case 50: goto L_0x0558;
                case 51: goto L_0x0549;
                case 52: goto L_0x053a;
                case 53: goto L_0x052b;
                case 54: goto L_0x051c;
                case 55: goto L_0x050d;
                case 56: goto L_0x04fe;
                case 57: goto L_0x04ef;
                case 58: goto L_0x04e0;
                case 59: goto L_0x04d1;
                case 60: goto L_0x04be;
                case 61: goto L_0x04ae;
                case 62: goto L_0x04a0;
                case 63: goto L_0x0492;
                case 64: goto L_0x0484;
                case 65: goto L_0x0476;
                case 66: goto L_0x0468;
                case 67: goto L_0x045a;
                case 68: goto L_0x0448;
                default: goto L_0x0445;
            }
        L_0x0445:
            r14 = 0
            goto L_0x0850
        L_0x0448:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            java.lang.Object r6 = r4.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.zzdp r7 = r0.zzB(r8)
            r2.zzq(r13, r6, r7)
            goto L_0x0445
        L_0x045a:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            long r6 = zzz(r1, r6)
            r2.zzC(r13, r6)
            goto L_0x0445
        L_0x0468:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            int r6 = zzp(r1, r6)
            r2.zzA(r13, r6)
            goto L_0x0445
        L_0x0476:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            long r6 = zzz(r1, r6)
            r2.zzy(r13, r6)
            goto L_0x0445
        L_0x0484:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            int r6 = zzp(r1, r6)
            r2.zzw(r13, r6)
            goto L_0x0445
        L_0x0492:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            int r6 = zzp(r1, r6)
            r2.zzi(r13, r6)
            goto L_0x0445
        L_0x04a0:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            int r6 = zzp(r1, r6)
            r2.zzH(r13, r6)
            goto L_0x0445
        L_0x04ae:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            java.lang.Object r6 = r4.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.zzba r6 = (com.google.android.gms.internal.play_billing.zzba) r6
            r2.zzd(r13, r6)
            goto L_0x0445
        L_0x04be:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            java.lang.Object r6 = r4.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.zzdp r7 = r0.zzB(r8)
            r2.zzv(r13, r6, r7)
            goto L_0x0445
        L_0x04d1:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            java.lang.Object r6 = r4.getObject(r1, r6)
            zzV(r13, r6, r2)
            goto L_0x0445
        L_0x04e0:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            boolean r6 = zzU(r1, r6)
            r2.zzb(r13, r6)
            goto L_0x0445
        L_0x04ef:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            int r6 = zzp(r1, r6)
            r2.zzk(r13, r6)
            goto L_0x0445
        L_0x04fe:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            long r6 = zzz(r1, r6)
            r2.zzm(r13, r6)
            goto L_0x0445
        L_0x050d:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            int r6 = zzp(r1, r6)
            r2.zzr(r13, r6)
            goto L_0x0445
        L_0x051c:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            long r6 = zzz(r1, r6)
            r2.zzJ(r13, r6)
            goto L_0x0445
        L_0x052b:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            long r6 = zzz(r1, r6)
            r2.zzt(r13, r6)
            goto L_0x0445
        L_0x053a:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            float r6 = zzn(r1, r6)
            r2.zzo(r13, r6)
            goto L_0x0445
        L_0x0549:
            boolean r11 = r0.zzT(r1, r13, r8)
            if (r11 == 0) goto L_0x0445
            double r6 = zzm(r1, r6)
            r2.zzf(r13, r6)
            goto L_0x0445
        L_0x0558:
            java.lang.Object r6 = r4.getObject(r1, r6)
            r0.zzN(r2, r13, r6, r8)
            goto L_0x0445
        L_0x0561:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdp r7 = r0.zzB(r8)
            com.google.android.gms.internal.play_billing.zzdr.zzK(r11, r6, r2, r7)
            goto L_0x0445
        L_0x0574:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzR(r11, r6, r2, r5)
            goto L_0x0445
        L_0x0583:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzQ(r11, r6, r2, r5)
            goto L_0x0445
        L_0x0592:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzP(r11, r6, r2, r5)
            goto L_0x0445
        L_0x05a1:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzO(r11, r6, r2, r5)
            goto L_0x0445
        L_0x05b0:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzG(r11, r6, r2, r5)
            goto L_0x0445
        L_0x05bf:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzT(r11, r6, r2, r5)
            goto L_0x0445
        L_0x05ce:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzD(r11, r6, r2, r5)
            goto L_0x0445
        L_0x05dd:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzH(r11, r6, r2, r5)
            goto L_0x0445
        L_0x05ec:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzI(r11, r6, r2, r5)
            goto L_0x0445
        L_0x05fb:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzL(r11, r6, r2, r5)
            goto L_0x0445
        L_0x060a:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzU(r11, r6, r2, r5)
            goto L_0x0445
        L_0x0619:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzM(r11, r6, r2, r5)
            goto L_0x0445
        L_0x0628:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzJ(r11, r6, r2, r5)
            goto L_0x0445
        L_0x0637:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzF(r11, r6, r2, r5)
            goto L_0x0445
        L_0x0646:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            r12 = 0
            com.google.android.gms.internal.play_billing.zzdr.zzR(r11, r6, r2, r12)
            goto L_0x069f
        L_0x0655:
            r12 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzQ(r11, r6, r2, r12)
            goto L_0x069f
        L_0x0664:
            r12 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzP(r11, r6, r2, r12)
            goto L_0x069f
        L_0x0673:
            r12 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzO(r11, r6, r2, r12)
            goto L_0x069f
        L_0x0682:
            r12 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzG(r11, r6, r2, r12)
            goto L_0x069f
        L_0x0691:
            r12 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzT(r11, r6, r2, r12)
        L_0x069f:
            r14 = r12
            goto L_0x0850
        L_0x06a2:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzE(r11, r6, r2)
            goto L_0x0445
        L_0x06b1:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdp r7 = r0.zzB(r8)
            com.google.android.gms.internal.play_billing.zzdr.zzN(r11, r6, r2, r7)
            goto L_0x0445
        L_0x06c4:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzS(r11, r6, r2)
            goto L_0x0445
        L_0x06d3:
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            r14 = 0
            com.google.android.gms.internal.play_billing.zzdr.zzD(r11, r6, r2, r14)
            goto L_0x0850
        L_0x06e3:
            r14 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzH(r11, r6, r2, r14)
            goto L_0x0850
        L_0x06f3:
            r14 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzI(r11, r6, r2, r14)
            goto L_0x0850
        L_0x0703:
            r14 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzL(r11, r6, r2, r14)
            goto L_0x0850
        L_0x0713:
            r14 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzU(r11, r6, r2, r14)
            goto L_0x0850
        L_0x0723:
            r14 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzM(r11, r6, r2, r14)
            goto L_0x0850
        L_0x0733:
            r14 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzJ(r11, r6, r2, r14)
            goto L_0x0850
        L_0x0743:
            r14 = 0
            int[] r11 = r0.zzc
            r11 = r11[r8]
            java.lang.Object r6 = r4.getObject(r1, r6)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.play_billing.zzdr.zzF(r11, r6, r2, r14)
            goto L_0x0850
        L_0x0753:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            java.lang.Object r6 = r4.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.zzdp r7 = r0.zzB(r8)
            r2.zzq(r13, r6, r7)
            goto L_0x0850
        L_0x0765:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            long r6 = r4.getLong(r1, r6)
            r2.zzC(r13, r6)
            goto L_0x0850
        L_0x0773:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            int r6 = r4.getInt(r1, r6)
            r2.zzA(r13, r6)
            goto L_0x0850
        L_0x0781:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            long r6 = r4.getLong(r1, r6)
            r2.zzy(r13, r6)
            goto L_0x0850
        L_0x078f:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            int r6 = r4.getInt(r1, r6)
            r2.zzw(r13, r6)
            goto L_0x0850
        L_0x079d:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            int r6 = r4.getInt(r1, r6)
            r2.zzi(r13, r6)
            goto L_0x0850
        L_0x07ab:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            int r6 = r4.getInt(r1, r6)
            r2.zzH(r13, r6)
            goto L_0x0850
        L_0x07b9:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            java.lang.Object r6 = r4.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.zzba r6 = (com.google.android.gms.internal.play_billing.zzba) r6
            r2.zzd(r13, r6)
            goto L_0x0850
        L_0x07c9:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            java.lang.Object r6 = r4.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.zzdp r7 = r0.zzB(r8)
            r2.zzv(r13, r6, r7)
            goto L_0x0850
        L_0x07db:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            java.lang.Object r6 = r4.getObject(r1, r6)
            zzV(r13, r6, r2)
            goto L_0x0850
        L_0x07e9:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            boolean r6 = com.google.android.gms.internal.play_billing.zzeq.zzw(r1, r6)
            r2.zzb(r13, r6)
            goto L_0x0850
        L_0x07f6:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            int r6 = r4.getInt(r1, r6)
            r2.zzk(r13, r6)
            goto L_0x0850
        L_0x0803:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            long r6 = r4.getLong(r1, r6)
            r2.zzm(r13, r6)
            goto L_0x0850
        L_0x0810:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            int r6 = r4.getInt(r1, r6)
            r2.zzr(r13, r6)
            goto L_0x0850
        L_0x081d:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            long r6 = r4.getLong(r1, r6)
            r2.zzJ(r13, r6)
            goto L_0x0850
        L_0x082a:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            long r6 = r4.getLong(r1, r6)
            r2.zzt(r13, r6)
            goto L_0x0850
        L_0x0837:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            float r6 = com.google.android.gms.internal.play_billing.zzeq.zzb(r1, r6)
            r2.zzo(r13, r6)
            goto L_0x0850
        L_0x0844:
            r14 = 0
            r11 = r10 & r12
            if (r11 == 0) goto L_0x0850
            double r6 = com.google.android.gms.internal.play_billing.zzeq.zza(r1, r6)
            r2.zzf(r13, r6)
        L_0x0850:
            int r8 = r8 + 3
            r6 = r14
            r7 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x041a
        L_0x0858:
            com.google.android.gms.internal.play_billing.zzbo r2 = r0.zzn
            r2.zza(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zzi(java.lang.Object, com.google.android.gms.internal.play_billing.zzey):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01b6, code lost:
        r2 = r2 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zzj(java.lang.Object r9, java.lang.Object r10) {
        /*
            r8 = this;
            int[] r0 = r8.zzc
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L_0x0005:
            if (r2 >= r0) goto L_0x01ba
            int r3 = r8.zzy(r2)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r3 & r4
            int r3 = zzx(r3)
            long r5 = (long) r5
            switch(r3) {
                case 0: goto L_0x019a;
                case 1: goto L_0x0181;
                case 2: goto L_0x016e;
                case 3: goto L_0x015b;
                case 4: goto L_0x014a;
                case 5: goto L_0x0136;
                case 6: goto L_0x0124;
                case 7: goto L_0x0112;
                case 8: goto L_0x00fc;
                case 9: goto L_0x00e6;
                case 10: goto L_0x00d0;
                case 11: goto L_0x00be;
                case 12: goto L_0x00ac;
                case 13: goto L_0x009a;
                case 14: goto L_0x0086;
                case 15: goto L_0x0074;
                case 16: goto L_0x0060;
                case 17: goto L_0x004a;
                case 18: goto L_0x003a;
                case 19: goto L_0x003a;
                case 20: goto L_0x003a;
                case 21: goto L_0x003a;
                case 22: goto L_0x003a;
                case 23: goto L_0x003a;
                case 24: goto L_0x003a;
                case 25: goto L_0x003a;
                case 26: goto L_0x003a;
                case 27: goto L_0x003a;
                case 28: goto L_0x003a;
                case 29: goto L_0x003a;
                case 30: goto L_0x003a;
                case 31: goto L_0x003a;
                case 32: goto L_0x003a;
                case 33: goto L_0x003a;
                case 34: goto L_0x003a;
                case 35: goto L_0x003a;
                case 36: goto L_0x003a;
                case 37: goto L_0x003a;
                case 38: goto L_0x003a;
                case 39: goto L_0x003a;
                case 40: goto L_0x003a;
                case 41: goto L_0x003a;
                case 42: goto L_0x003a;
                case 43: goto L_0x003a;
                case 44: goto L_0x003a;
                case 45: goto L_0x003a;
                case 46: goto L_0x003a;
                case 47: goto L_0x003a;
                case 48: goto L_0x003a;
                case 49: goto L_0x003a;
                case 50: goto L_0x003a;
                case 51: goto L_0x001a;
                case 52: goto L_0x001a;
                case 53: goto L_0x001a;
                case 54: goto L_0x001a;
                case 55: goto L_0x001a;
                case 56: goto L_0x001a;
                case 57: goto L_0x001a;
                case 58: goto L_0x001a;
                case 59: goto L_0x001a;
                case 60: goto L_0x001a;
                case 61: goto L_0x001a;
                case 62: goto L_0x001a;
                case 63: goto L_0x001a;
                case 64: goto L_0x001a;
                case 65: goto L_0x001a;
                case 66: goto L_0x001a;
                case 67: goto L_0x001a;
                case 68: goto L_0x001a;
                default: goto L_0x0018;
            }
        L_0x0018:
            goto L_0x01b6
        L_0x001a:
            int r3 = r8.zzv(r2)
            r3 = r3 & r4
            long r3 = (long) r3
            int r7 = com.google.android.gms.internal.play_billing.zzeq.zzc(r9, r3)
            int r3 = com.google.android.gms.internal.play_billing.zzeq.zzc(r10, r3)
            if (r7 != r3) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.play_billing.zzdr.zzV(r3, r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01b5
        L_0x003a:
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.play_billing.zzdr.zzV(r3, r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01b5
        L_0x004a:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.play_billing.zzdr.zzV(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0060:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.play_billing.zzeq.zzd(r9, r5)
            long r5 = com.google.android.gms.internal.play_billing.zzeq.zzd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0074:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.play_billing.zzeq.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.play_billing.zzeq.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x0086:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.play_billing.zzeq.zzd(r9, r5)
            long r5 = com.google.android.gms.internal.play_billing.zzeq.zzd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x009a:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.play_billing.zzeq.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.play_billing.zzeq.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x00ac:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.play_billing.zzeq.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.play_billing.zzeq.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x00be:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.play_billing.zzeq.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.play_billing.zzeq.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x00d0:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.play_billing.zzdr.zzV(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x00e6:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.play_billing.zzdr.zzV(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x00fc:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.zzeq.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.zzeq.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.play_billing.zzdr.zzV(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0112:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            boolean r3 = com.google.android.gms.internal.play_billing.zzeq.zzw(r9, r5)
            boolean r4 = com.google.android.gms.internal.play_billing.zzeq.zzw(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x0124:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.play_billing.zzeq.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.play_billing.zzeq.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x0136:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.play_billing.zzeq.zzd(r9, r5)
            long r5 = com.google.android.gms.internal.play_billing.zzeq.zzd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x014a:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.play_billing.zzeq.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.play_billing.zzeq.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x015b:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.play_billing.zzeq.zzd(r9, r5)
            long r5 = com.google.android.gms.internal.play_billing.zzeq.zzd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x016e:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.play_billing.zzeq.zzd(r9, r5)
            long r5 = com.google.android.gms.internal.play_billing.zzeq.zzd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0181:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            float r3 = com.google.android.gms.internal.play_billing.zzeq.zzb(r9, r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
            float r4 = com.google.android.gms.internal.play_billing.zzeq.zzb(r10, r5)
            int r4 = java.lang.Float.floatToIntBits(r4)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x019a:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            double r3 = com.google.android.gms.internal.play_billing.zzeq.zza(r9, r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            double r5 = com.google.android.gms.internal.play_billing.zzeq.zza(r10, r5)
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x01b5:
            return r1
        L_0x01b6:
            int r2 = r2 + 3
            goto L_0x0005
        L_0x01ba:
            com.google.android.gms.internal.play_billing.zzeg r0 = r8.zzm
            java.lang.Object r0 = r0.zzd(r9)
            com.google.android.gms.internal.play_billing.zzeg r2 = r8.zzm
            java.lang.Object r2 = r2.zzd(r10)
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x01cd
            return r1
        L_0x01cd:
            boolean r0 = r8.zzh
            if (r0 != 0) goto L_0x01d3
            r9 = 1
            return r9
        L_0x01d3:
            com.google.android.gms.internal.play_billing.zzbo r0 = r8.zzn
            r0.zza(r9)
            com.google.android.gms.internal.play_billing.zzbo r9 = r8.zzn
            r9.zza(r10)
            r9 = 0
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdi.zzj(java.lang.Object, java.lang.Object):boolean");
    }

    public final boolean zzk(Object obj) {
        int i10;
        int i11;
        Object obj2 = obj;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i13 < this.zzj) {
            int i15 = this.zzi[i13];
            int i16 = this.zzc[i15];
            int zzy = zzy(i15);
            int i17 = this.zzc[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i14) {
                if (i18 != 1048575) {
                    i12 = zzb.getInt(obj2, (long) i18);
                }
                i10 = i12;
                i11 = i18;
            } else {
                i11 = i14;
                i10 = i12;
            }
            if ((268435456 & zzy) != 0 && !zzQ(obj, i15, i11, i10, i19)) {
                return false;
            }
            int zzx = zzx(zzy);
            if (zzx != 9 && zzx != 17) {
                if (zzx != 27) {
                    if (zzx == 60 || zzx == 68) {
                        if (zzT(obj2, i16, i15) && !zzR(obj2, zzy, zzB(i15))) {
                            return false;
                        }
                    } else if (zzx != 49) {
                        if (zzx == 50 && !((zzcz) zzeq.zzf(obj2, (long) (zzy & 1048575))).isEmpty()) {
                            zzcy zzcy = (zzcy) zzC(i15);
                            throw null;
                        }
                    }
                }
                List list = (List) zzeq.zzf(obj2, (long) (zzy & 1048575));
                if (!list.isEmpty()) {
                    zzdp zzB = zzB(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zzB.zzk(list.get(i20))) {
                            return false;
                        }
                    }
                    continue;
                } else {
                    continue;
                }
            } else if (zzQ(obj, i15, i11, i10, i19) && !zzR(obj2, zzy, zzB(i15))) {
                return false;
            }
            i13++;
            i14 = i11;
            i12 = i10;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzn.zza(obj2);
        throw null;
    }
}
