package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

final class zzfr<T> implements zzgh<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhi.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfo zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzfc zzm;
    private final zzgy zzn;
    private final zzdp zzo;
    private final zzfu zzp;
    private final zzfj zzq;

    private zzfr(int[] iArr, Object[] objArr, int i10, int i11, zzfo zzfo, boolean z10, boolean z11, int[] iArr2, int i12, int i13, zzfu zzfu, zzfc zzfc, zzgy zzgy, zzdp zzdp, zzfj zzfj) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzi = z10;
        boolean z12 = false;
        if (zzdp != null && zzdp.zzg(zzfo)) {
            z12 = true;
        }
        this.zzh = z12;
        this.zzj = iArr2;
        this.zzk = i12;
        this.zzl = i13;
        this.zzp = zzfu;
        this.zzm = zzfc;
        this.zzn = zzgy;
        this.zzo = zzdp;
        this.zzg = zzfo;
        this.zzq = zzfj;
    }

    private final zzeh zzA(int i10) {
        int i11 = i10 / 3;
        return (zzeh) this.zzd[i11 + i11 + 1];
    }

    private final zzgh zzB(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzgh zzgh = (zzgh) this.zzd[i12];
        if (zzgh != null) {
            return zzgh;
        }
        zzgh zzb2 = zzfx.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzb2;
        return zzb2;
    }

    private final Object zzC(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private final Object zzD(Object obj, int i10) {
        zzgh zzB = zzB(i10);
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
        zzgh zzB = zzB(i11);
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
                zzgh zzB = zzB(i10);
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
                zzgh zzB = zzB(i10);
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
            zzhi.zzq(obj, j10, (1 << (zzv >>> 20)) | zzhi.zzc(obj, j10));
        }
    }

    private final void zzK(Object obj, int i10, int i11) {
        zzhi.zzq(obj, (long) (zzv(i11) & 1048575), i10);
    }

    private final void zzL(Object obj, int i10, Object obj2) {
        zzb.putObject(obj, (long) (zzy(i10) & 1048575), obj2);
        zzJ(obj, i10);
    }

    private final void zzM(Object obj, int i10, int i11, Object obj2) {
        zzb.putObject(obj, (long) (zzy(i11) & 1048575), obj2);
        zzK(obj, i10, i11);
    }

    private final void zzN(zzhq zzhq, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            zzfh zzfh = (zzfh) zzC(i11);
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
                    return Double.doubleToRawLongBits(zzhi.zza(obj, j11)) != 0;
                case 1:
                    return Float.floatToRawIntBits(zzhi.zzb(obj, j11)) != 0;
                case 2:
                    return zzhi.zzd(obj, j11) != 0;
                case 3:
                    return zzhi.zzd(obj, j11) != 0;
                case 4:
                    return zzhi.zzc(obj, j11) != 0;
                case 5:
                    return zzhi.zzd(obj, j11) != 0;
                case 6:
                    return zzhi.zzc(obj, j11) != 0;
                case 7:
                    return zzhi.zzw(obj, j11);
                case 8:
                    Object zzf2 = zzhi.zzf(obj, j11);
                    if (zzf2 instanceof String) {
                        return !((String) zzf2).isEmpty();
                    }
                    if (zzf2 instanceof zzdb) {
                        return !zzdb.zzb.equals(zzf2);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return zzhi.zzf(obj, j11) != null;
                case 10:
                    return !zzdb.zzb.equals(zzhi.zzf(obj, j11));
                case 11:
                    return zzhi.zzc(obj, j11) != 0;
                case 12:
                    return zzhi.zzc(obj, j11) != 0;
                case 13:
                    return zzhi.zzc(obj, j11) != 0;
                case 14:
                    return zzhi.zzd(obj, j11) != 0;
                case 15:
                    return zzhi.zzc(obj, j11) != 0;
                case 16:
                    return zzhi.zzd(obj, j11) != 0;
                case 17:
                    return zzhi.zzf(obj, j11) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            return (zzhi.zzc(obj, j10) & (1 << (zzv >>> 20))) != 0;
        }
    }

    private final boolean zzQ(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? zzP(obj, i10) : (i12 & i13) != 0;
    }

    private static boolean zzR(Object obj, int i10, zzgh zzgh) {
        return zzgh.zzk(zzhi.zzf(obj, (long) (i10 & 1048575)));
    }

    private static boolean zzS(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzed) {
            return ((zzed) obj).zzX();
        }
        return true;
    }

    private final boolean zzT(Object obj, int i10, int i11) {
        return zzhi.zzc(obj, (long) (zzv(i11) & 1048575)) == i10;
    }

    private static boolean zzU(Object obj, long j10) {
        return ((Boolean) zzhi.zzf(obj, j10)).booleanValue();
    }

    private static final void zzV(int i10, Object obj, zzhq zzhq) throws IOException {
        if (obj instanceof String) {
            zzhq.zzG(i10, (String) obj);
        } else {
            zzhq.zzd(i10, (zzdb) obj);
        }
    }

    static zzgz zzd(Object obj) {
        zzed zzed = (zzed) obj;
        zzgz zzgz = zzed.zzc;
        if (zzgz != zzgz.zzc()) {
            return zzgz;
        }
        zzgz zzf2 = zzgz.zzf();
        zzed.zzc = zzf2;
        return zzf2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:121:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0270  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0285  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0288  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x032e  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0372  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr zzl(java.lang.Class r31, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfl r32, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfu r33, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfc r34, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy r35, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r36, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfj r37) {
        /*
            r0 = r32
            boolean r1 = r0 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfz
            if (r1 == 0) goto L_0x03da
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfz r0 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfz) r0
            int r1 = r0.zzc()
            java.lang.String r2 = r0.zzd()
            int r3 = r2.length()
            r4 = 0
            char r5 = r2.charAt(r4)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r6) goto L_0x0029
            r5 = 1
        L_0x001f:
            int r8 = r5 + 1
            char r5 = r2.charAt(r5)
            if (r5 < r6) goto L_0x002a
            r5 = r8
            goto L_0x001f
        L_0x0029:
            r8 = 1
        L_0x002a:
            int r5 = r8 + 1
            char r8 = r2.charAt(r8)
            if (r8 < r6) goto L_0x0049
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L_0x0036:
            int r11 = r5 + 1
            char r5 = r2.charAt(r5)
            if (r5 < r6) goto L_0x0046
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r5 = r5 << r10
            r8 = r8 | r5
            int r10 = r10 + 13
            r5 = r11
            goto L_0x0036
        L_0x0046:
            int r5 = r5 << r10
            r8 = r8 | r5
            r5 = r11
        L_0x0049:
            if (r8 != 0) goto L_0x0059
            int[] r8 = zza
            r10 = r4
            r12 = r10
            r13 = r12
            r14 = r13
            r19 = r14
            r18 = r8
            r8 = r19
            goto L_0x016f
        L_0x0059:
            int r8 = r5 + 1
            char r5 = r2.charAt(r5)
            if (r5 < r6) goto L_0x0078
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L_0x0065:
            int r11 = r8 + 1
            char r8 = r2.charAt(r8)
            if (r8 < r6) goto L_0x0075
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r10
            r5 = r5 | r8
            int r10 = r10 + 13
            r8 = r11
            goto L_0x0065
        L_0x0075:
            int r8 = r8 << r10
            r5 = r5 | r8
            r8 = r11
        L_0x0078:
            int r10 = r8 + 1
            char r8 = r2.charAt(r8)
            if (r8 < r6) goto L_0x0097
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L_0x0084:
            int r12 = r10 + 1
            char r10 = r2.charAt(r10)
            if (r10 < r6) goto L_0x0094
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r8 = r8 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L_0x0084
        L_0x0094:
            int r10 = r10 << r11
            r8 = r8 | r10
            r10 = r12
        L_0x0097:
            int r11 = r10 + 1
            char r10 = r2.charAt(r10)
            if (r10 < r6) goto L_0x00b6
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L_0x00a3:
            int r13 = r11 + 1
            char r11 = r2.charAt(r11)
            if (r11 < r6) goto L_0x00b3
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto L_0x00a3
        L_0x00b3:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        L_0x00b6:
            int r12 = r11 + 1
            char r11 = r2.charAt(r11)
            if (r11 < r6) goto L_0x00d5
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        L_0x00c2:
            int r14 = r12 + 1
            char r12 = r2.charAt(r12)
            if (r12 < r6) goto L_0x00d2
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto L_0x00c2
        L_0x00d2:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L_0x00d5:
            int r13 = r12 + 1
            char r12 = r2.charAt(r12)
            if (r12 < r6) goto L_0x00f4
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x00e1:
            int r15 = r13 + 1
            char r13 = r2.charAt(r13)
            if (r13 < r6) goto L_0x00f1
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L_0x00e1
        L_0x00f1:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L_0x00f4:
            int r14 = r13 + 1
            char r13 = r2.charAt(r13)
            if (r13 < r6) goto L_0x0115
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L_0x0100:
            int r16 = r14 + 1
            char r14 = r2.charAt(r14)
            if (r14 < r6) goto L_0x0111
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L_0x0100
        L_0x0111:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L_0x0115:
            int r15 = r14 + 1
            char r14 = r2.charAt(r14)
            if (r14 < r6) goto L_0x0138
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L_0x0121:
            int r17 = r15 + 1
            char r15 = r2.charAt(r15)
            if (r15 < r6) goto L_0x0133
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r15 = r15 << r16
            r14 = r14 | r15
            int r16 = r16 + 13
            r15 = r17
            goto L_0x0121
        L_0x0133:
            int r15 = r15 << r16
            r14 = r14 | r15
            r15 = r17
        L_0x0138:
            int r16 = r15 + 1
            char r15 = r2.charAt(r15)
            if (r15 < r6) goto L_0x015d
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            r4 = r16
            r16 = 13
        L_0x0146:
            int r17 = r4 + 1
            char r4 = r2.charAt(r4)
            if (r4 < r6) goto L_0x0158
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r16
            r15 = r15 | r4
            int r16 = r16 + 13
            r4 = r17
            goto L_0x0146
        L_0x0158:
            int r4 = r4 << r16
            r15 = r15 | r4
            r16 = r17
        L_0x015d:
            int r4 = r15 + r13
            int r4 = r4 + r14
            int r14 = r5 + r5
            int r14 = r14 + r8
            int[] r8 = new int[r4]
            r4 = r5
            r18 = r8
            r8 = r10
            r10 = r14
            r19 = r15
            r5 = r16
            r14 = r11
        L_0x016f:
            sun.misc.Unsafe r11 = zzb
            java.lang.Object[] r15 = r0.zze()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r16 = r0.zza()
            java.lang.Class r9 = r16.getClass()
            int r20 = r19 + r13
            int r13 = r12 + r12
            int r12 = r12 * 3
            int[] r12 = new int[r12]
            java.lang.Object[] r13 = new java.lang.Object[r13]
            r21 = r19
            r22 = r20
            r16 = 0
            r17 = 0
        L_0x018f:
            r7 = 2
            if (r1 != r7) goto L_0x0194
            r7 = 1
            goto L_0x0195
        L_0x0194:
            r7 = 0
        L_0x0195:
            if (r5 >= r3) goto L_0x03b9
            int r24 = r5 + 1
            char r5 = r2.charAt(r5)
            if (r5 < r6) goto L_0x01c4
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r6 = r24
            r24 = 13
        L_0x01a5:
            int r26 = r6 + 1
            char r6 = r2.charAt(r6)
            r27 = r1
            r1 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r1) goto L_0x01be
            r1 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r1 = r1 << r24
            r5 = r5 | r1
            int r24 = r24 + 13
            r6 = r26
            r1 = r27
            goto L_0x01a5
        L_0x01be:
            int r1 = r6 << r24
            r5 = r5 | r1
            r1 = r26
            goto L_0x01c8
        L_0x01c4:
            r27 = r1
            r1 = r24
        L_0x01c8:
            int r6 = r1 + 1
            char r1 = r2.charAt(r1)
            r24 = r3
            r3 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r3) goto L_0x01f3
            r1 = r1 & 8191(0x1fff, float:1.1478E-41)
            r26 = 13
        L_0x01d9:
            int r28 = r6 + 1
            char r6 = r2.charAt(r6)
            if (r6 < r3) goto L_0x01ee
            r3 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r3 = r3 << r26
            r1 = r1 | r3
            int r26 = r26 + 13
            r6 = r28
            r3 = 55296(0xd800, float:7.7486E-41)
            goto L_0x01d9
        L_0x01ee:
            int r3 = r6 << r26
            r1 = r1 | r3
            r6 = r28
        L_0x01f3:
            r3 = r1 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L_0x01fd
            int r3 = r16 + 1
            r18[r16] = r17
            r16 = r3
        L_0x01fd:
            r3 = r1 & 255(0xff, float:3.57E-43)
            r26 = r14
            r14 = 51
            if (r3 < r14) goto L_0x029f
            int r14 = r6 + 1
            char r6 = r2.charAt(r6)
            r28 = r14
            r14 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r14) goto L_0x0237
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r14 = r28
            r28 = 13
        L_0x0218:
            int r29 = r14 + 1
            char r14 = r2.charAt(r14)
            r30 = r8
            r8 = 55296(0xd800, float:7.7486E-41)
            if (r14 < r8) goto L_0x0231
            r8 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r28
            r6 = r6 | r8
            int r28 = r28 + 13
            r14 = r29
            r8 = r30
            goto L_0x0218
        L_0x0231:
            int r8 = r14 << r28
            r6 = r6 | r8
            r14 = r29
            goto L_0x023b
        L_0x0237:
            r30 = r8
            r14 = r28
        L_0x023b:
            int r8 = r3 + -51
            r28 = r14
            r14 = 9
            if (r8 == r14) goto L_0x025a
            r14 = 17
            if (r8 != r14) goto L_0x0248
            goto L_0x025a
        L_0x0248:
            r14 = 12
            if (r8 != r14) goto L_0x0266
            if (r7 != 0) goto L_0x0266
            int r7 = r17 / 3
            int r7 = r7 + r7
            r8 = 1
            int r7 = r7 + r8
            int r8 = r10 + 1
            r10 = r15[r10]
            r13[r7] = r10
            goto L_0x0265
        L_0x025a:
            int r7 = r17 / 3
            int r7 = r7 + r7
            r8 = 1
            int r7 = r7 + r8
            int r8 = r10 + 1
            r10 = r15[r10]
            r13[r7] = r10
        L_0x0265:
            r10 = r8
        L_0x0266:
            int r6 = r6 + r6
            r7 = r15[r6]
            boolean r8 = r7 instanceof java.lang.reflect.Field
            if (r8 == 0) goto L_0x0270
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            goto L_0x0278
        L_0x0270:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.reflect.Field r7 = zzF(r9, r7)
            r15[r6] = r7
        L_0x0278:
            long r7 = r11.objectFieldOffset(r7)
            int r7 = (int) r7
            int r6 = r6 + 1
            r8 = r15[r6]
            boolean r14 = r8 instanceof java.lang.reflect.Field
            if (r14 == 0) goto L_0x0288
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
            goto L_0x0290
        L_0x0288:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = zzF(r9, r8)
            r15[r6] = r8
        L_0x0290:
            r14 = r7
            long r6 = r11.objectFieldOffset(r8)
            int r6 = (int) r6
            r7 = r14
            r23 = r15
            r25 = r28
            r14 = r6
            r6 = 0
            goto L_0x0384
        L_0x029f:
            r30 = r8
            int r8 = r10 + 1
            r10 = r15[r10]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.reflect.Field r10 = zzF(r9, r10)
            r14 = 9
            if (r3 == r14) goto L_0x030f
            r14 = 17
            if (r3 != r14) goto L_0x02b4
            goto L_0x030f
        L_0x02b4:
            r14 = 27
            if (r3 == r14) goto L_0x0301
            r14 = 49
            if (r3 != r14) goto L_0x02bd
            goto L_0x0301
        L_0x02bd:
            r14 = 12
            if (r3 == r14) goto L_0x02f1
            r14 = 30
            if (r3 == r14) goto L_0x02f1
            r14 = 44
            if (r3 != r14) goto L_0x02ca
            goto L_0x02f1
        L_0x02ca:
            r7 = 50
            if (r3 != r7) goto L_0x02ff
            int r7 = r21 + 1
            r18[r21] = r17
            int r14 = r17 / 3
            int r21 = r8 + 1
            r8 = r15[r8]
            int r14 = r14 + r14
            r13[r14] = r8
            r8 = r1 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L_0x02ea
            int r14 = r14 + 1
            int r8 = r21 + 1
            r21 = r15[r21]
            r13[r14] = r21
            r21 = r7
            goto L_0x031a
        L_0x02ea:
            r23 = r15
            r8 = r21
            r21 = r7
            goto L_0x031c
        L_0x02f1:
            if (r7 != 0) goto L_0x02ff
            int r7 = r17 / 3
            int r7 = r7 + r7
            r14 = 1
            int r7 = r7 + r14
            int r23 = r8 + 1
            r8 = r15[r8]
            r13[r7] = r8
            goto L_0x030c
        L_0x02ff:
            r14 = 1
            goto L_0x031a
        L_0x0301:
            r14 = 1
            int r7 = r17 / 3
            int r7 = r7 + r7
            int r7 = r7 + r14
            int r23 = r8 + 1
            r8 = r15[r8]
            r13[r7] = r8
        L_0x030c:
            r8 = r23
            goto L_0x031a
        L_0x030f:
            r14 = 1
            int r7 = r17 / 3
            int r7 = r7 + r7
            int r7 = r7 + r14
            java.lang.Class r23 = r10.getType()
            r13[r7] = r23
        L_0x031a:
            r23 = r15
        L_0x031c:
            long r14 = r11.objectFieldOffset(r10)
            int r7 = (int) r14
            r10 = r1 & 4096(0x1000, float:5.74E-42)
            r14 = 1048575(0xfffff, float:1.469367E-39)
            r15 = 4096(0x1000, float:5.74E-42)
            if (r10 != r15) goto L_0x0372
            r10 = 17
            if (r3 > r10) goto L_0x0372
            int r10 = r6 + 1
            char r6 = r2.charAt(r6)
            r15 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r15) goto L_0x0351
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x033d:
            int r25 = r10 + 1
            char r10 = r2.charAt(r10)
            if (r10 < r15) goto L_0x034e
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r14
            r6 = r6 | r10
            int r14 = r14 + 13
            r10 = r25
            goto L_0x033d
        L_0x034e:
            int r10 = r10 << r14
            r6 = r6 | r10
            goto L_0x0353
        L_0x0351:
            r25 = r10
        L_0x0353:
            int r10 = r4 + r4
            int r14 = r6 / 32
            int r10 = r10 + r14
            r14 = r23[r10]
            boolean r15 = r14 instanceof java.lang.reflect.Field
            if (r15 == 0) goto L_0x0361
            java.lang.reflect.Field r14 = (java.lang.reflect.Field) r14
            goto L_0x0369
        L_0x0361:
            java.lang.String r14 = (java.lang.String) r14
            java.lang.reflect.Field r14 = zzF(r9, r14)
            r23[r10] = r14
        L_0x0369:
            long r14 = r11.objectFieldOffset(r14)
            int r10 = (int) r14
            int r6 = r6 % 32
            r14 = r10
            goto L_0x0375
        L_0x0372:
            r25 = r6
            r6 = 0
        L_0x0375:
            r10 = 18
            if (r3 < r10) goto L_0x0383
            r10 = 49
            if (r3 > r10) goto L_0x0383
            int r10 = r22 + 1
            r18[r22] = r7
            r22 = r10
        L_0x0383:
            r10 = r8
        L_0x0384:
            int r8 = r17 + 1
            r12[r17] = r5
            int r5 = r8 + 1
            r15 = r1 & 512(0x200, float:7.175E-43)
            if (r15 == 0) goto L_0x0391
            r15 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0392
        L_0x0391:
            r15 = 0
        L_0x0392:
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0399
            r1 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x039a
        L_0x0399:
            r1 = 0
        L_0x039a:
            int r3 = r3 << 20
            r1 = r1 | r15
            r1 = r1 | r3
            r1 = r1 | r7
            r12[r8] = r1
            int r17 = r5 + 1
            int r1 = r6 << 20
            r1 = r1 | r14
            r12[r5] = r1
            r15 = r23
            r3 = r24
            r5 = r25
            r14 = r26
            r1 = r27
            r8 = r30
            r6 = 55296(0xd800, float:7.7486E-41)
            goto L_0x018f
        L_0x03b9:
            r30 = r8
            r26 = r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr r1 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r15 = r0.zza()
            r17 = 0
            r10 = r1
            r11 = r12
            r12 = r13
            r13 = r30
            r16 = r7
            r21 = r33
            r22 = r34
            r23 = r35
            r24 = r36
            r25 = r37
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return r1
        L_0x03da:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgv r0 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgv) r0
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zzl(java.lang.Class, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfl, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfu, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfc, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfj):com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr");
    }

    private static double zzm(Object obj, long j10) {
        return ((Double) zzhi.zzf(obj, j10)).doubleValue();
    }

    private static float zzn(Object obj, long j10) {
        return ((Float) zzhi.zzf(obj, j10)).floatValue();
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
        r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzb;
        r3 = ((com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r3).zzd();
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r11 << 3) + (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3) + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x03ee, code lost:
        r4 = r11 << 3;
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzu(r2.getInt(r1, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x03f8, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0408, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(r2.getLong(r1, r3));
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r11 << 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0416, code lost:
        r6 = r6 + (r4 + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x041e, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r11 << 3) + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x042d, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r11 << 3) + 8;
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
        r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzb;
        r3 = ((com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r3).zzd();
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r11 << 3) + (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3) + r3);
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
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzu(zzp(r1, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x012f, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0139, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0140, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0142, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(zzz(r1, r3));
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r11 << 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0156, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0158, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r11 << 3) + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0166, code lost:
        if (zzT(r1, r11, r5) != false) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0168, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r11 << 3) + 8;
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
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r11 << 3) + com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3);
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
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r3 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo) r3
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzt(r11, r3, r4)
            goto L_0x02ca
        L_0x0055:
            boolean r10 = r15.zzT(r1, r11, r5)
            if (r10 == 0) goto L_0x02cb
            long r3 = zzz(r1, r3)
            int r10 = r11 << 3
            long r11 = r3 + r3
            long r3 = r3 >> r9
            int r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r10)
            long r3 = r3 ^ r11
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(r3)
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
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            r3 = r3 ^ r9
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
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
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
            goto L_0x012f
        L_0x00b6:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            java.lang.Object r3 = r2.getObject(r1, r3)
        L_0x00c0:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r3 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r3
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzb
            int r3 = r3.zzd()
            int r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
            int r9 = r9 + r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            int r3 = r3 + r9
            goto L_0x02ca
        L_0x00d6:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzn(r11, r3, r4)
            goto L_0x02ca
        L_0x00ea:
            boolean r9 = r15.zzT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cb
            java.lang.Object r3 = r2.getObject(r1, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb
            if (r4 == 0) goto L_0x00f9
            goto L_0x00c0
        L_0x00f9:
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzx(r3)
            goto L_0x012f
        L_0x0102:
            boolean r3 = r15.zzT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cb
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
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
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzu(r3)
        L_0x012f:
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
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
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(r3)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r9)
            goto L_0x0257
        L_0x0152:
            boolean r3 = r15.zzT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cb
        L_0x0158:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
            int r3 = r3 + 4
            goto L_0x02ca
        L_0x0162:
            boolean r3 = r15.zzT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cb
        L_0x0168:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
            int r3 = r3 + 8
            goto L_0x02ca
        L_0x0172:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.lang.Object r4 = r15.zzC(r5)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfj.zza(r11, r3, r4)
            goto L_0x02cb
        L_0x017f:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzi(r11, r3, r4)
            goto L_0x02ca
        L_0x018f:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzs(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x019d:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzq(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01ab:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzh(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01b9:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzf(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01c7:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzd(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01d5:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzv(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01e3:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zza
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01f2:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzf(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x01ff:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzh(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x020c:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzk(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x0219:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzx(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x0226:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzm(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x0233:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzf(r3)
            if (r3 <= 0) goto L_0x02cb
            goto L_0x024c
        L_0x0240:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzh(r3)
            if (r3 <= 0) goto L_0x02cb
        L_0x024c:
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            int r4 = r4 + r9
        L_0x0257:
            int r4 = r4 + r3
            int r6 = r6 + r4
            goto L_0x02cb
        L_0x025b:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            r9 = 0
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzr(r11, r3, r9)
            goto L_0x0296
        L_0x0267:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzp(r11, r3, r9)
            goto L_0x0296
        L_0x0273:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzg(r11, r3, r9)
            goto L_0x0296
        L_0x027f:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zze(r11, r3, r9)
            goto L_0x0296
        L_0x028b:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzc(r11, r3, r9)
        L_0x0296:
            int r6 = r6 + r3
            r12 = r9
            goto L_0x0437
        L_0x029a:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzu(r11, r3, r9)
            goto L_0x02ca
        L_0x02a6:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzb(r11, r3)
            goto L_0x02ca
        L_0x02b1:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzo(r11, r3, r4)
            goto L_0x02ca
        L_0x02c0:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzt(r11, r3)
        L_0x02ca:
            int r6 = r6 + r3
        L_0x02cb:
            r12 = 0
            goto L_0x0437
        L_0x02ce:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            r12 = 0
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zza(r11, r3, r12)
            goto L_0x0315
        L_0x02da:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzj(r11, r3, r12)
            goto L_0x0315
        L_0x02e6:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzw(r11, r3, r12)
            goto L_0x0315
        L_0x02f2:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzl(r11, r3, r12)
            goto L_0x0315
        L_0x02fe:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zze(r11, r3, r12)
            goto L_0x0315
        L_0x030a:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzg(r11, r3, r12)
        L_0x0315:
            int r6 = r6 + r3
            goto L_0x0437
        L_0x0318:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r3 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo) r3
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzt(r11, r3, r4)
            goto L_0x0315
        L_0x032c:
            r12 = 0
            r10 = r10 & r8
            if (r10 == 0) goto L_0x0437
            long r3 = r2.getLong(r1, r3)
            int r10 = r11 << 3
            long r13 = r3 + r3
            long r3 = r3 >> r9
            int r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r10)
            long r3 = r3 ^ r13
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(r3)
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
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            r3 = r3 ^ r9
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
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
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
            goto L_0x03f8
        L_0x0386:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            java.lang.Object r3 = r2.getObject(r1, r3)
        L_0x038f:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r3 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r3
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzb
            int r3 = r3.zzd()
            int r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
            int r9 = r9 + r3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            int r3 = r3 + r9
            goto L_0x0315
        L_0x03a5:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r4 = r15.zzB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzn(r11, r3, r4)
            goto L_0x0315
        L_0x03b8:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0437
            java.lang.Object r3 = r2.getObject(r1, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb
            if (r4 == 0) goto L_0x03c6
            goto L_0x038f
        L_0x03c6:
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzx(r3)
            goto L_0x03f8
        L_0x03cf:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0437
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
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
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzu(r3)
        L_0x03f8:
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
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
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(r3)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r9)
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
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
            int r3 = r3 + 4
            goto L_0x0315
        L_0x0428:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0437
        L_0x042d:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r3)
            int r3 = r3 + 8
            goto L_0x0315
        L_0x0437:
            int r5 = r5 + 3
            r4 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x000c
        L_0x043e:
            r12 = 0
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy r2 = r0.zzn
            java.lang.Object r3 = r2.zzd(r1)
            int r2 = r2.zza(r3)
            int r6 = r6 + r2
            boolean r2 = r0.zzh
            if (r2 == 0) goto L_0x049c
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r2 = r0.zzo
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt r1 = r2.zzb(r1)
            r3 = r12
        L_0x0455:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgu r2 = r1.zza
            int r2 = r2.zzb()
            if (r3 >= r2) goto L_0x0475
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgu r2 = r1.zza
            java.util.Map$Entry r2 = r2.zzg(r3)
            java.lang.Object r4 = r2.getKey()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzds r4 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzds) r4
            java.lang.Object r2 = r2.getValue()
            int r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt.zza(r4, r2)
            int r12 = r12 + r2
            int r3 = r3 + 1
            goto L_0x0455
        L_0x0475:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgu r1 = r1.zza
            java.lang.Iterable r1 = r1.zzc()
            java.util.Iterator r1 = r1.iterator()
        L_0x047f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x049b
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzds r3 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzds) r3
            java.lang.Object r2 = r2.getValue()
            int r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt.zza(r3, r2)
            int r12 = r12 + r2
            goto L_0x047f
        L_0x049b:
            int r6 = r6 + r12
        L_0x049c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zzo(java.lang.Object):int");
    }

    private static int zzp(Object obj, long j10) {
        return ((Integer) zzhi.zzf(obj, j10)).intValue();
    }

    private final int zzq(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, zzco zzco) throws IOException {
        Unsafe unsafe = zzb;
        Object zzC = zzC(i12);
        Object object = unsafe.getObject(obj, j10);
        if (!((zzfi) object).zze()) {
            zzfi zzb2 = zzfi.zza().zzb();
            zzfj.zzb(zzb2, object);
            unsafe.putObject(obj, j10, zzb2);
        }
        zzfh zzfh = (zzfh) zzC;
        throw null;
    }

    private final int zzr(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zzco zzco) throws IOException {
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i18 = i10;
        int i19 = i12;
        int i20 = i13;
        int i21 = i14;
        long j11 = j10;
        int i22 = i17;
        zzco zzco2 = zzco;
        Unsafe unsafe = zzb;
        long j12 = (long) (this.zzc[i22 + 2] & 1048575);
        switch (i16) {
            case 51:
                if (i21 == 1) {
                    unsafe.putObject(obj2, j11, Double.valueOf(Double.longBitsToDouble(zzcp.zzq(bArr, i10))));
                    int i23 = i18 + 8;
                    unsafe.putInt(obj2, j12, i20);
                    return i23;
                }
                break;
            case 52:
                if (i21 == 5) {
                    unsafe.putObject(obj2, j11, Float.valueOf(Float.intBitsToFloat(zzcp.zzb(bArr, i10))));
                    int i24 = i18 + 4;
                    unsafe.putInt(obj2, j12, i20);
                    return i24;
                }
                break;
            case 53:
            case 54:
                if (i21 == 0) {
                    int zzm2 = zzcp.zzm(bArr2, i18, zzco2);
                    unsafe.putObject(obj2, j11, Long.valueOf(zzco2.zzb));
                    unsafe.putInt(obj2, j12, i20);
                    return zzm2;
                }
                break;
            case 55:
            case 62:
                if (i21 == 0) {
                    int zzj2 = zzcp.zzj(bArr2, i18, zzco2);
                    unsafe.putObject(obj2, j11, Integer.valueOf(zzco2.zza));
                    unsafe.putInt(obj2, j12, i20);
                    return zzj2;
                }
                break;
            case 56:
            case 65:
                if (i21 == 1) {
                    unsafe.putObject(obj2, j11, Long.valueOf(zzcp.zzq(bArr, i10)));
                    int i25 = i18 + 8;
                    unsafe.putInt(obj2, j12, i20);
                    return i25;
                }
                break;
            case 57:
            case 64:
                if (i21 == 5) {
                    unsafe.putObject(obj2, j11, Integer.valueOf(zzcp.zzb(bArr, i10)));
                    int i26 = i18 + 4;
                    unsafe.putInt(obj2, j12, i20);
                    return i26;
                }
                break;
            case 58:
                if (i21 == 0) {
                    int zzm3 = zzcp.zzm(bArr2, i18, zzco2);
                    unsafe.putObject(obj2, j11, Boolean.valueOf(zzco2.zzb != 0));
                    unsafe.putInt(obj2, j12, i20);
                    return zzm3;
                }
                break;
            case 59:
                if (i21 == 2) {
                    int zzj3 = zzcp.zzj(bArr2, i18, zzco2);
                    int i27 = zzco2.zza;
                    if (i27 == 0) {
                        unsafe.putObject(obj2, j11, "");
                    } else if ((i15 & 536870912) == 0 || zzhn.zzh(bArr2, zzj3, zzj3 + i27)) {
                        unsafe.putObject(obj2, j11, new String(bArr2, zzj3, i27, zzem.zzb));
                        zzj3 += i27;
                    } else {
                        throw zzeo.zzc();
                    }
                    unsafe.putInt(obj2, j12, i20);
                    return zzj3;
                }
                break;
            case 60:
                if (i21 == 2) {
                    Object zzE = zzE(obj2, i20, i22);
                    int zzo2 = zzcp.zzo(zzE, zzB(i22), bArr, i10, i11, zzco);
                    zzM(obj2, i20, i22, zzE);
                    return zzo2;
                }
                break;
            case 61:
                if (i21 == 2) {
                    int zza2 = zzcp.zza(bArr2, i18, zzco2);
                    unsafe.putObject(obj2, j11, zzco2.zzc);
                    unsafe.putInt(obj2, j12, i20);
                    return zza2;
                }
                break;
            case 63:
                if (i21 == 0) {
                    int zzj4 = zzcp.zzj(bArr2, i18, zzco2);
                    int i28 = zzco2.zza;
                    zzeh zzA = zzA(i22);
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
                    int zzj5 = zzcp.zzj(bArr2, i18, zzco2);
                    unsafe.putObject(obj2, j11, Integer.valueOf(zzdf.zzb(zzco2.zza)));
                    unsafe.putInt(obj2, j12, i20);
                    return zzj5;
                }
                break;
            case 67:
                if (i21 == 0) {
                    int zzm4 = zzcp.zzm(bArr2, i18, zzco2);
                    unsafe.putObject(obj2, j11, Long.valueOf(zzdf.zzc(zzco2.zzb)));
                    unsafe.putInt(obj2, j12, i20);
                    return zzm4;
                }
                break;
            case 68:
                if (i21 == 3) {
                    Object zzE2 = zzE(obj2, i20, i22);
                    int zzn2 = zzcp.zzn(zzE2, zzB(i22), bArr, i10, i11, (i19 & -8) | 4, zzco);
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
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x02b0, code lost:
        if (r2 == r7.zza) goto L_0x02b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x02b3, code lost:
        r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r3, r4, r7);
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
        r13.add(com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb.zzb);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0176, code lost:
        r13.add(com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb.zzr(r3, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x017e, code lost:
        if (r1 >= r5) goto L_0x01a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0180, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0186, code lost:
        if (r2 == r7.zza) goto L_0x0189;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0189, code lost:
        r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7);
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
        throw com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01a1, code lost:
        throw com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzd();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01a2, code lost:
        return r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01ee  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0236  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zzs(java.lang.Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, long r25, int r27, long r28, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzco r30) throws java.io.IOException {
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
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel) r13
            boolean r14 = r13.zzc()
            if (r14 != 0) goto L_0x0035
            int r14 = r13.size()
            if (r14 != 0) goto L_0x002d
            r14 = 10
            goto L_0x002e
        L_0x002d:
            int r14 = r14 + r14
        L_0x002e:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel r13 = r13.zzd(r14)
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
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r1 = r0.zzB(r9)
            r6 = r2 & -8
            r6 = r6 | 4
            r22 = r1
            r23 = r18
            r24 = r19
            r25 = r20
            r26 = r6
            r27 = r30
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzc(r22, r23, r24, r25, r26, r27)
        L_0x0058:
            java.lang.Object r8 = r7.zzc
            r13.add(r8)
            goto L_0x0417
        L_0x005f:
            if (r6 != r14) goto L_0x0083
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x006a:
            if (r1 >= r2) goto L_0x007a
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r3, r1, r7)
            long r4 = r7.zzb
            long r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf.zzc(r4)
            r13.zzf(r4)
            goto L_0x006a
        L_0x007a:
            if (r1 != r2) goto L_0x007e
            goto L_0x0436
        L_0x007e:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r1
        L_0x0083:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd) r13
        L_0x0087:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r3, r4, r7)
            long r8 = r7.zzb
            long r8 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf.zzc(r8)
            r13.zzf(r8)
            if (r1 >= r5) goto L_0x009e
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0087
        L_0x009e:
            return r1
        L_0x009f:
            if (r6 != r14) goto L_0x00c3
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzee r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzee) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x00aa:
            if (r1 >= r2) goto L_0x00ba
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r4 = r7.zza
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf.zzb(r4)
            r13.zzg(r4)
            goto L_0x00aa
        L_0x00ba:
            if (r1 != r2) goto L_0x00be
            goto L_0x0436
        L_0x00be:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r1
        L_0x00c3:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzee r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzee) r13
        L_0x00c7:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r4 = r7.zza
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf.zzb(r4)
            r13.zzg(r4)
            if (r1 >= r5) goto L_0x00de
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x00c7
        L_0x00de:
            return r1
        L_0x00df:
            if (r6 != r14) goto L_0x00e6
            int r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzf(r3, r4, r13, r7)
            goto L_0x00f7
        L_0x00e6:
            if (r6 != 0) goto L_0x0435
            r2 = r21
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r13
            r7 = r30
            int r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzl(r2, r3, r4, r5, r6, r7)
        L_0x00f7:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh r3 = r0.zzA(r9)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy r4 = r0.zzn
            int r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zza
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
            java.lang.Object r6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzB(r1, r8, r9, r6, r4)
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
            java.lang.Object r6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzB(r1, r8, r7, r6, r4)
            r5.remove()
            goto L_0x013f
        L_0x015d:
            r1 = r2
            goto L_0x0436
        L_0x0160:
            if (r6 != r14) goto L_0x0435
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x01a8
            int r6 = r3.length
            int r6 = r6 - r1
            if (r4 > r6) goto L_0x01a3
            if (r4 != 0) goto L_0x0176
        L_0x0170:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb.zzb
            r13.add(r4)
            goto L_0x017e
        L_0x0176:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb.zzr(r3, r1, r4)
            r13.add(r6)
            int r1 = r1 + r4
        L_0x017e:
            if (r1 >= r5) goto L_0x01a2
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0189
            goto L_0x01a2
        L_0x0189:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x019d
            int r6 = r3.length
            int r6 = r6 - r1
            if (r4 > r6) goto L_0x0198
            if (r4 != 0) goto L_0x0176
            goto L_0x0170
        L_0x0198:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r1
        L_0x019d:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzd()
            throw r1
        L_0x01a2:
            return r1
        L_0x01a3:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r1
        L_0x01a8:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzd()
            throw r1
        L_0x01ad:
            if (r6 != r14) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r1 = r0.zzB(r9)
            r22 = r1
            r23 = r21
            r24 = r18
            r25 = r19
            r26 = r20
            r27 = r13
            r28 = r30
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zze(r22, r23, r24, r25, r26, r27, r28)
            return r1
        L_0x01c6:
            if (r6 != r14) goto L_0x0435
            r8 = 536870912(0x20000000, double:2.652494739E-315)
            long r8 = r25 & r8
            int r1 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            java.lang.String r6 = ""
            if (r1 != 0) goto L_0x0213
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x020e
            if (r4 != 0) goto L_0x01e1
        L_0x01dd:
            r13.add(r6)
            goto L_0x01ec
        L_0x01e1:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzem.zzb
            r8.<init>(r3, r1, r4, r9)
        L_0x01e8:
            r13.add(r8)
            int r1 = r1 + r4
        L_0x01ec:
            if (r1 >= r5) goto L_0x0436
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r8 = r7.zza
            if (r2 != r8) goto L_0x0436
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x0209
            if (r4 != 0) goto L_0x0201
            goto L_0x01dd
        L_0x0201:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzem.zzb
            r8.<init>(r3, r1, r4, r9)
            goto L_0x01e8
        L_0x0209:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzd()
            throw r1
        L_0x020e:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzd()
            throw r1
        L_0x0213:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x0268
            if (r4 != 0) goto L_0x0221
        L_0x021d:
            r13.add(r6)
            goto L_0x0234
        L_0x0221:
            int r8 = r1 + r4
            boolean r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhn.zzh(r3, r1, r8)
            if (r9 == 0) goto L_0x0263
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzem.zzb
            r9.<init>(r3, r1, r4, r10)
        L_0x0230:
            r13.add(r9)
            r1 = r8
        L_0x0234:
            if (r1 >= r5) goto L_0x0436
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r8 = r7.zza
            if (r2 != r8) goto L_0x0436
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x025e
            if (r4 != 0) goto L_0x0249
            goto L_0x021d
        L_0x0249:
            int r8 = r1 + r4
            boolean r9 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhn.zzh(r3, r1, r8)
            if (r9 == 0) goto L_0x0259
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzem.zzb
            r9.<init>(r3, r1, r4, r10)
            goto L_0x0230
        L_0x0259:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzc()
            throw r1
        L_0x025e:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzd()
            throw r1
        L_0x0263:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzc()
            throw r1
        L_0x0268:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzd()
            throw r1
        L_0x026d:
            if (r6 != r14) goto L_0x0294
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcq r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcq) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x0278:
            if (r1 >= r2) goto L_0x028b
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r3, r1, r7)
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
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r1
        L_0x0294:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcq r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcq) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r3, r4, r7)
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
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x02b3
            goto L_0x02be
        L_0x02b3:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r3, r4, r7)
            long r8 = r7.zzb
            int r4 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r4 == 0) goto L_0x02a4
            goto L_0x02a2
        L_0x02be:
            return r1
        L_0x02bf:
            if (r6 != r14) goto L_0x02df
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzee r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzee) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x02ca:
            if (r1 >= r2) goto L_0x02d6
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r3, r1)
            r13.zzg(r4)
            int r1 = r1 + 4
            goto L_0x02ca
        L_0x02d6:
            if (r1 != r2) goto L_0x02da
            goto L_0x0436
        L_0x02da:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r1
        L_0x02df:
            if (r6 != r10) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzee r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzee) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r18, r19)
        L_0x02e7:
            r13.zzg(r1)
            int r1 = r4 + 4
            if (r1 >= r5) goto L_0x02fc
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x02f7
            goto L_0x02fc
        L_0x02f7:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r3, r4)
            goto L_0x02e7
        L_0x02fc:
            return r1
        L_0x02fd:
            if (r6 != r14) goto L_0x031d
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x0308:
            if (r1 >= r2) goto L_0x0314
            long r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r3, r1)
            r13.zzf(r4)
            int r1 = r1 + 8
            goto L_0x0308
        L_0x0314:
            if (r1 != r2) goto L_0x0318
            goto L_0x0436
        L_0x0318:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r1
        L_0x031d:
            if (r6 != r15) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd) r13
            long r8 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r18, r19)
        L_0x0325:
            r13.zzf(r8)
            int r1 = r4 + 8
            if (r1 >= r5) goto L_0x033a
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0335
            goto L_0x033a
        L_0x0335:
            long r8 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r3, r4)
            goto L_0x0325
        L_0x033a:
            return r1
        L_0x033b:
            if (r6 != r14) goto L_0x0343
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzf(r3, r4, r13, r7)
            goto L_0x0436
        L_0x0343:
            if (r6 != 0) goto L_0x0435
            r22 = r18
            r23 = r19
            r24 = r20
            r25 = r13
            r26 = r30
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzl(r21, r22, r23, r24, r25, r26)
            return r1
        L_0x0354:
            if (r6 != r14) goto L_0x0374
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x035f:
            if (r1 >= r2) goto L_0x036b
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r3, r1, r7)
            long r4 = r7.zzb
            r13.zzf(r4)
            goto L_0x035f
        L_0x036b:
            if (r1 != r2) goto L_0x036f
            goto L_0x0436
        L_0x036f:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r1
        L_0x0374:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfd) r13
        L_0x0378:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r3, r4, r7)
            long r8 = r7.zzb
            r13.zzf(r8)
            if (r1 >= r5) goto L_0x038b
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0378
        L_0x038b:
            return r1
        L_0x038c:
            if (r6 != r14) goto L_0x03b0
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdv r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdv) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x0397:
            if (r1 >= r2) goto L_0x03a7
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r3, r1)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r13.zzg(r4)
            int r1 = r1 + 4
            goto L_0x0397
        L_0x03a7:
            if (r1 != r2) goto L_0x03ab
            goto L_0x0436
        L_0x03ab:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r1
        L_0x03b0:
            if (r6 != r10) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdv r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdv) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r18, r19)
        L_0x03b8:
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r13.zzg(r1)
            int r1 = r4 + 4
            if (r1 >= r5) goto L_0x03d1
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x03cc
            goto L_0x03d1
        L_0x03cc:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r3, r4)
            goto L_0x03b8
        L_0x03d1:
            return r1
        L_0x03d2:
            if (r6 != r14) goto L_0x03f5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdl r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdl) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x03dd:
            if (r1 >= r2) goto L_0x03ed
            long r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r3, r1)
            double r4 = java.lang.Double.longBitsToDouble(r4)
            r13.zze(r4)
            int r1 = r1 + 8
            goto L_0x03dd
        L_0x03ed:
            if (r1 != r2) goto L_0x03f0
            goto L_0x0436
        L_0x03f0:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r1
        L_0x03f5:
            if (r6 != r15) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdl r13 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdl) r13
            long r8 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r18, r19)
        L_0x03fd:
            double r8 = java.lang.Double.longBitsToDouble(r8)
            r13.zze(r8)
            int r1 = r4 + 8
            if (r1 >= r5) goto L_0x0416
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0411
            goto L_0x0416
        L_0x0411:
            long r8 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r3, r4)
            goto L_0x03fd
        L_0x0416:
            return r1
        L_0x0417:
            if (r4 >= r5) goto L_0x0434
            int r8 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r3, r4, r7)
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
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzc(r22, r23, r24, r25, r26, r27)
            goto L_0x0058
        L_0x0434:
            return r4
        L_0x0435:
            r1 = r4
        L_0x0436:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zzs(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzco):int");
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
        return ((Long) zzhi.zzf(obj, j10)).longValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x026b, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzt(r6, (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo) com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7), zzB(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0284, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r6 << 3) + com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz((r7 + r7) ^ (r7 >> 63));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x02a0, code lost:
        r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r6 << 3);
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy((r4 >> 31) ^ (r4 + r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x02d3, code lost:
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x02e1, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x02e5, code lost:
        r5 = r6 << 3;
        r6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzb;
        r4 = ((com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r4).zzd();
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r5) + (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4) + r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0301, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzn(r6, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7), zzB(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x031b, code lost:
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) != false) goto L_0x02e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x031e, code lost:
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzx((java.lang.String) r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x032d, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r6 << 3) + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x034b, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x034f, code lost:
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzu(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0355, code lost:
        r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0367, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x036b, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(r4);
        r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r6 << 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0375, code lost:
        r3 = r3 + (r5 + r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x037e, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r6 << 3) + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x038e, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r6 << 3) + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0398, code lost:
        r2 = r2 + 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x009b, code lost:
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) != false) goto L_0x02e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00bd, code lost:
        r4 = zzp(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d0, code lost:
        r4 = zzz(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01c0, code lost:
        r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r6 << 3) + com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0262, code lost:
        r3 = r3 + r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zza(java.lang.Object r12) {
        /*
            r11 = this;
            boolean r0 = r11.zzi
            if (r0 == 0) goto L_0x03a8
            sun.misc.Unsafe r0 = zzb
            r1 = 0
            r2 = r1
            r3 = r2
        L_0x0009:
            int[] r4 = r11.zzc
            int r4 = r4.length
            if (r2 >= r4) goto L_0x039c
            int r4 = r11.zzy(r2)
            int r5 = zzx(r4)
            int[] r6 = r11.zzc
            r6 = r6[r2]
            r7 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r7
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdu r7 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdu.DOUBLE_LIST_PACKED
            int r7 = r7.zza()
            if (r5 < r7) goto L_0x0034
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdu r7 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdu.SINT64_LIST_PACKED
            int r7 = r7.zza()
            if (r5 > r7) goto L_0x0034
            int[] r7 = r11.zzc
            int r8 = r2 + 2
            r7 = r7[r8]
        L_0x0034:
            long r7 = (long) r4
            r4 = 63
            switch(r5) {
                case 0: goto L_0x0388;
                case 1: goto L_0x0378;
                case 2: goto L_0x0361;
                case 3: goto L_0x035a;
                case 4: goto L_0x0345;
                case 5: goto L_0x033e;
                case 6: goto L_0x0337;
                case 7: goto L_0x0327;
                case 8: goto L_0x030f;
                case 9: goto L_0x02fb;
                case 10: goto L_0x02db;
                case 11: goto L_0x02c9;
                case 12: goto L_0x02c1;
                case 13: goto L_0x02b9;
                case 14: goto L_0x02b1;
                case 15: goto L_0x0296;
                case 16: goto L_0x027a;
                case 17: goto L_0x0265;
                case 18: goto L_0x0258;
                case 19: goto L_0x024d;
                case 20: goto L_0x0242;
                case 21: goto L_0x0237;
                case 22: goto L_0x022c;
                case 23: goto L_0x0258;
                case 24: goto L_0x024d;
                case 25: goto L_0x0221;
                case 26: goto L_0x0216;
                case 27: goto L_0x0207;
                case 28: goto L_0x01fc;
                case 29: goto L_0x01f1;
                case 30: goto L_0x01e5;
                case 31: goto L_0x024d;
                case 32: goto L_0x0258;
                case 33: goto L_0x01d9;
                case 34: goto L_0x01cd;
                case 35: goto L_0x01b4;
                case 36: goto L_0x01a7;
                case 37: goto L_0x019a;
                case 38: goto L_0x018d;
                case 39: goto L_0x0180;
                case 40: goto L_0x0173;
                case 41: goto L_0x0166;
                case 42: goto L_0x0157;
                case 43: goto L_0x0149;
                case 44: goto L_0x013b;
                case 45: goto L_0x012d;
                case 46: goto L_0x011f;
                case 47: goto L_0x0111;
                case 48: goto L_0x0103;
                case 49: goto L_0x00f3;
                case 50: goto L_0x00e6;
                case 51: goto L_0x00de;
                case 52: goto L_0x00d6;
                case 53: goto L_0x00ca;
                case 54: goto L_0x00c3;
                case 55: goto L_0x00b7;
                case 56: goto L_0x00af;
                case 57: goto L_0x00a7;
                case 58: goto L_0x009f;
                case 59: goto L_0x008f;
                case 60: goto L_0x0087;
                case 61: goto L_0x007f;
                case 62: goto L_0x0073;
                case 63: goto L_0x006c;
                case 64: goto L_0x0064;
                case 65: goto L_0x005c;
                case 66: goto L_0x0050;
                case 67: goto L_0x0044;
                case 68: goto L_0x003c;
                default: goto L_0x003a;
            }
        L_0x003a:
            goto L_0x0398
        L_0x003c:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x026b
        L_0x0044:
            boolean r5 = r11.zzT(r12, r6, r2)
            if (r5 == 0) goto L_0x0398
            long r7 = zzz(r12, r7)
            goto L_0x0284
        L_0x0050:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            int r4 = zzp(r12, r7)
            goto L_0x02a0
        L_0x005c:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x038e
        L_0x0064:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x037e
        L_0x006c:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x00bd
        L_0x0073:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            int r4 = zzp(r12, r7)
            goto L_0x02d3
        L_0x007f:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x02e1
        L_0x0087:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x0301
        L_0x008f:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            boolean r5 = r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb
            if (r5 == 0) goto L_0x031e
            goto L_0x031d
        L_0x009f:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x032d
        L_0x00a7:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x037e
        L_0x00af:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x038e
        L_0x00b7:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
        L_0x00bd:
            int r4 = zzp(r12, r7)
            goto L_0x034f
        L_0x00c3:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x00d0
        L_0x00ca:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
        L_0x00d0:
            long r4 = zzz(r12, r7)
            goto L_0x036b
        L_0x00d6:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x037e
        L_0x00de:
            boolean r4 = r11.zzT(r12, r6, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x038e
        L_0x00e6:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.lang.Object r5 = r11.zzC(r2)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfj.zza(r6, r4, r5)
            goto L_0x0398
        L_0x00f3:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r5 = r11.zzB(r2)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzi(r6, r4, r5)
            goto L_0x0262
        L_0x0103:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzs(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x0111:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzq(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x011f:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzh(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x012d:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzf(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x013b:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzd(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x0149:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzv(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x0157:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zza
            int r4 = r4.size()
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x0166:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzf(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x0173:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzh(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x0180:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzk(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x018d:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzx(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x019a:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzm(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x01a7:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzf(r4)
            if (r4 <= 0) goto L_0x0398
            goto L_0x01c0
        L_0x01b4:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzh(r4)
            if (r4 <= 0) goto L_0x0398
        L_0x01c0:
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            int r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r5)
            int r5 = r5 + r6
            goto L_0x0375
        L_0x01cd:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzr(r6, r4, r1)
            goto L_0x0262
        L_0x01d9:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzp(r6, r4, r1)
            goto L_0x0262
        L_0x01e5:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzc(r6, r4, r1)
            goto L_0x0262
        L_0x01f1:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzu(r6, r4, r1)
            goto L_0x0262
        L_0x01fc:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzb(r6, r4)
            goto L_0x0262
        L_0x0207:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r5 = r11.zzB(r2)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzo(r6, r4, r5)
            goto L_0x0262
        L_0x0216:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzt(r6, r4)
            goto L_0x0262
        L_0x0221:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zza(r6, r4, r1)
            goto L_0x0262
        L_0x022c:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzj(r6, r4, r1)
            goto L_0x0262
        L_0x0237:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzw(r6, r4, r1)
            goto L_0x0262
        L_0x0242:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzl(r6, r4, r1)
            goto L_0x0262
        L_0x024d:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zze(r6, r4, r1)
            goto L_0x0262
        L_0x0258:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzg(r6, r4, r1)
        L_0x0262:
            int r3 = r3 + r4
            goto L_0x0398
        L_0x0265:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
        L_0x026b:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r4 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo) r4
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r5 = r11.zzB(r2)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzt(r6, r4, r5)
            goto L_0x0262
        L_0x027a:
            boolean r5 = r11.zzP(r12, r2)
            if (r5 == 0) goto L_0x0398
            long r7 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r12, r7)
        L_0x0284:
            int r5 = r6 << 3
            long r9 = r7 + r7
            long r6 = r7 >> r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r5)
            long r5 = r9 ^ r6
            int r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(r5)
            int r4 = r4 + r5
            goto L_0x0262
        L_0x0296:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r12, r7)
        L_0x02a0:
            int r5 = r6 << 3
            int r6 = r4 + r4
            int r4 = r4 >> 31
            int r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r5)
            r4 = r4 ^ r6
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            goto L_0x0375
        L_0x02b1:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x038e
        L_0x02b9:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x037e
        L_0x02c1:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x034b
        L_0x02c9:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r12, r7)
        L_0x02d3:
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            goto L_0x0355
        L_0x02db:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
        L_0x02e1:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
        L_0x02e5:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r4 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r4
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzb
            int r4 = r4.zzd()
            int r6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            int r6 = r6 + r4
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r5)
            int r4 = r4 + r6
            goto L_0x0262
        L_0x02fb:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
        L_0x0301:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r5 = r11.zzB(r2)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzn(r6, r4, r5)
            goto L_0x0262
        L_0x030f:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r7)
            boolean r5 = r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb
            if (r5 == 0) goto L_0x031e
        L_0x031d:
            goto L_0x02e5
        L_0x031e:
            java.lang.String r4 = (java.lang.String) r4
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzx(r4)
            goto L_0x0355
        L_0x0327:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
        L_0x032d:
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            int r4 = r4 + 1
            goto L_0x0262
        L_0x0337:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x037e
        L_0x033e:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x038e
        L_0x0345:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
        L_0x034b:
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r12, r7)
        L_0x034f:
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzu(r4)
        L_0x0355:
            int r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r5)
            goto L_0x0375
        L_0x035a:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
            goto L_0x0367
        L_0x0361:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
        L_0x0367:
            long r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r12, r7)
        L_0x036b:
            int r6 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(r4)
            int r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r6)
        L_0x0375:
            int r5 = r5 + r4
            int r3 = r3 + r5
            goto L_0x0398
        L_0x0378:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
        L_0x037e:
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            int r4 = r4 + 4
            goto L_0x0262
        L_0x0388:
            boolean r4 = r11.zzP(r12, r2)
            if (r4 == 0) goto L_0x0398
        L_0x038e:
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            int r4 = r4 + 8
            goto L_0x0262
        L_0x0398:
            int r2 = r2 + 3
            goto L_0x0009
        L_0x039c:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy r0 = r11.zzn
            java.lang.Object r12 = r0.zzd(r12)
            int r12 = r0.zza(r12)
            int r3 = r3 + r12
            goto L_0x03ac
        L_0x03a8:
            int r3 = r11.zzo(r12)
        L_0x03ac:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zza(java.lang.Object):int");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0062, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5);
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
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5);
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
        r3 = ((java.lang.String) com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)).hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00fe, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzem.zza(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0117, code lost:
        r3 = java.lang.Float.floatToIntBits(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0122, code lost:
        r3 = java.lang.Double.doubleToLongBits(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0126, code lost:
        r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzem.zzd;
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
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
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
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
            if (r3 == 0) goto L_0x00e7
            goto L_0x00e3
        L_0x00d2:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
        L_0x00d8:
            int r3 = r3.hashCode()
            goto L_0x012c
        L_0x00dd:
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
            if (r3 == 0) goto L_0x00e7
        L_0x00e3:
            int r7 = r3.hashCode()
        L_0x00e7:
            int r2 = r2 * 53
            int r2 = r2 + r7
            goto L_0x012d
        L_0x00eb:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x012c
        L_0x00f8:
            int r2 = r2 * 53
            boolean r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzw(r10, r5)
        L_0x00fe:
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzem.zza(r3)
            goto L_0x012c
        L_0x0103:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r10, r5)
            goto L_0x012c
        L_0x010a:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r10, r5)
            goto L_0x0126
        L_0x0111:
            int r2 = r2 * 53
            float r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzb(r10, r5)
        L_0x0117:
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x012c
        L_0x011c:
            int r2 = r2 * 53
            double r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zza(r10, r5)
        L_0x0122:
            long r3 = java.lang.Double.doubleToLongBits(r3)
        L_0x0126:
            byte[] r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzem.zzd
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
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy r0 = r9.zzn
            java.lang.Object r0 = r0.zzd(r10)
            int r0 = r0.hashCode()
            int r2 = r2 + r0
            boolean r0 = r9.zzh
            if (r0 == 0) goto L_0x0151
            int r2 = r2 * 53
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r0 = r9.zzo
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt r10 = r0.zzb(r10)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgu r10 = r10.zza
            int r10 = r10.hashCode()
            int r2 = r2 + r10
        L_0x0151:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zzb(java.lang.Object):int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v25, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v24, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v21, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v24, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v37, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v39, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v40, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v40, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v41, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v25, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v54, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v55, resolved type: byte} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x032c, code lost:
        if (r0 != r15) goto L_0x032e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x034a, code lost:
        r8 = r37;
        r7 = r39;
        r3 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0374, code lost:
        if (r0 != r15) goto L_0x032e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0398, code lost:
        if (r0 != r15) goto L_0x032e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x048d, code lost:
        r2 = r10.zzc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x04c3, code lost:
        r17 = java.lang.Integer.valueOf(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x04d0, code lost:
        r17 = java.lang.Long.valueOf(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x04e3, code lost:
        r3 = r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x04f4, code lost:
        r3 = r3 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x04f6, code lost:
        r2 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x04f8, code lost:
        r1.zzi(r0.zzd, r2);
        r0 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x016e, code lost:
        r0 = r13 | r7;
        r13 = r38;
        r3 = r6;
        r1 = r11;
        r6 = r27;
        r8 = -1;
        r11 = r39;
        r33 = r5;
        r5 = r0;
        r0 = r2;
        r2 = r33;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0181, code lost:
        r12 = r5;
        r37 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0254, code lost:
        r0 = r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0257, code lost:
        r12 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0258, code lost:
        r37 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x025a, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0271, code lost:
        r5 = r13 | r7;
        r13 = r38;
        r2 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0276, code lost:
        r1 = r11;
        r3 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0279, code lost:
        r6 = r27;
        r8 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x027c, code lost:
        r11 = r39;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0280, code lost:
        r12 = r6;
        r37 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0283, code lost:
        r8 = r37;
        r7 = r39;
        r25 = r2;
        r32 = r10;
        r22 = r11;
        r26 = r12;
        r18 = r13;
        r21 = -1;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzc(java.lang.Object r35, byte[] r36, int r37, int r38, int r39, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzco r40) throws java.io.IOException {
        /*
            r34 = this;
            r15 = r34
            r14 = r35
            r12 = r36
            r13 = r38
            r11 = r39
            r9 = r40
            zzG(r35)
            sun.misc.Unsafe r10 = zzb
            r16 = 0
            r8 = -1
            r0 = r37
            r1 = r8
            r2 = r16
            r3 = r2
            r5 = r3
            r6 = 1048575(0xfffff, float:1.469367E-39)
        L_0x001e:
            r17 = 0
            if (r0 >= r13) goto L_0x0537
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x0031
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzk(r0, r12, r3, r9)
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
            r19 = 0
            if (r2 != r8) goto L_0x0058
            r22 = r0
            r18 = r5
            r27 = r6
            r21 = r8
            r32 = r10
            r7 = r11
            r26 = r16
            r25 = 1
            r8 = r4
            goto L_0x039b
        L_0x0058:
            r8 = r4 & 7
            int[] r7 = r15.zzc
            int r22 = r2 + 1
            r1 = r7[r22]
            int r11 = zzx(r1)
            r18 = r0
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r1 & r13
            long r13 = (long) r0
            r0 = 17
            r24 = r4
            r4 = 2
            if (r11 > r0) goto L_0x0295
            int r0 = r2 + 2
            r0 = r7[r0]
            int r7 = r0 >>> 20
            r23 = 1
            int r7 = r23 << r7
            r25 = r13
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r13
            if (r0 == r6) goto L_0x009a
            if (r6 == r13) goto L_0x008e
            long r13 = (long) r6
            r6 = r35
            r10.putInt(r6, r13, r5)
            goto L_0x0090
        L_0x008e:
            r6 = r35
        L_0x0090:
            long r13 = (long) r0
            int r5 = r10.getInt(r6, r13)
            r27 = r0
            r13 = r5
            r14 = r6
            goto L_0x009f
        L_0x009a:
            r14 = r35
            r13 = r5
            r27 = r6
        L_0x009f:
            r0 = 5
            switch(r11) {
                case 0: goto L_0x025c;
                case 1: goto L_0x0242;
                case 2: goto L_0x0223;
                case 3: goto L_0x0223;
                case 4: goto L_0x0212;
                case 5: goto L_0x01f5;
                case 6: goto L_0x01e5;
                case 7: goto L_0x01cb;
                case 8: goto L_0x01ad;
                case 9: goto L_0x0186;
                case 10: goto L_0x015c;
                case 11: goto L_0x0212;
                case 12: goto L_0x0124;
                case 13: goto L_0x01e5;
                case 14: goto L_0x01f5;
                case 15: goto L_0x0101;
                case 16: goto L_0x00d6;
                default: goto L_0x00a3;
            }
        L_0x00a3:
            r6 = r2
            r11 = r18
            r0 = 3
            r2 = 1
            if (r8 != r0) goto L_0x0280
            java.lang.Object r8 = r15.zzD(r14, r6)
            int r0 = r11 << 3
            r5 = r0 | 4
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r1 = r15.zzB(r6)
            r0 = r8
            r2 = r36
            r4 = r38
            r12 = r6
            r37 = r24
            r6 = r40
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzn(r0, r1, r2, r3, r4, r5, r6)
            r15.zzL(r14, r12, r8)
            r5 = r13 | r7
            r3 = r37
            r13 = r38
            r1 = r11
            r2 = r12
            r6 = r27
            r8 = -1
            r12 = r36
            goto L_0x027c
        L_0x00d6:
            if (r8 != 0) goto L_0x00fc
            int r6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r12, r3, r9)
            long r0 = r9.zzb
            long r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf.zzc(r0)
            r11 = r18
            r0 = r10
            r1 = r35
            r8 = r2
            r2 = r25
            r37 = r6
            r6 = r24
            r0.putLong(r1, r2, r4)
            r5 = r13 | r7
            r0 = r37
            r13 = r38
            r3 = r6
            r2 = r8
            r1 = r11
            goto L_0x0279
        L_0x00fc:
            r11 = r18
            r12 = r2
            goto L_0x0258
        L_0x0101:
            r5 = r2
            r11 = r18
            r6 = r24
            if (r8 != 0) goto L_0x0181
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r12, r3, r9)
            int r1 = r9.zza
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf.zzb(r1)
            r2 = r25
            r10.putInt(r14, r2, r1)
            r1 = r13 | r7
            r13 = r38
            r2 = r5
            r3 = r6
            r6 = r27
            r8 = -1
            r5 = r1
            r1 = r11
            goto L_0x027c
        L_0x0124:
            r5 = r2
            r11 = r18
            r6 = r24
            r0 = r25
            if (r8 != 0) goto L_0x0181
            int r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r12, r3, r9)
            int r3 = r9.zza
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh r4 = r15.zzA(r5)
            if (r4 == 0) goto L_0x0158
            boolean r4 = r4.zza(r3)
            if (r4 == 0) goto L_0x0140
            goto L_0x0158
        L_0x0140:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgz r0 = zzd(r35)
            long r3 = (long) r3
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r0.zzj(r6, r1)
            r0 = r2
            r2 = r5
            r3 = r6
            r1 = r11
            r5 = r13
            r6 = r27
            r8 = -1
            r13 = r38
            goto L_0x027c
        L_0x0158:
            r10.putInt(r14, r0, r3)
            goto L_0x016e
        L_0x015c:
            r5 = r2
            r11 = r18
            r6 = r24
            r0 = r25
            if (r8 != r4) goto L_0x0181
            int r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zza(r12, r3, r9)
            java.lang.Object r3 = r9.zzc
            r10.putObject(r14, r0, r3)
        L_0x016e:
            r0 = r13 | r7
            r13 = r38
            r3 = r6
            r1 = r11
            r6 = r27
            r8 = -1
            r11 = r39
            r33 = r5
            r5 = r0
            r0 = r2
            r2 = r33
            goto L_0x001e
        L_0x0181:
            r12 = r5
            r37 = r6
            goto L_0x025a
        L_0x0186:
            r5 = r2
            r11 = r18
            r6 = r24
            if (r8 != r4) goto L_0x01a8
            java.lang.Object r8 = r15.zzD(r14, r5)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r1 = r15.zzB(r5)
            r0 = r8
            r2 = r36
            r4 = r38
            r24 = r6
            r6 = r5
            r5 = r40
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzo(r0, r1, r2, r3, r4, r5)
            r15.zzL(r14, r6, r8)
            goto L_0x0271
        L_0x01a8:
            r24 = r6
            r12 = r5
            goto L_0x0258
        L_0x01ad:
            r6 = r2
            r11 = r18
            r28 = r25
            if (r8 != r4) goto L_0x0257
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r1
            if (r0 != 0) goto L_0x01be
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzg(r12, r3, r9)
            goto L_0x01c2
        L_0x01be:
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzh(r12, r3, r9)
        L_0x01c2:
            java.lang.Object r1 = r9.zzc
            r4 = r28
            r10.putObject(r14, r4, r1)
            goto L_0x0271
        L_0x01cb:
            r6 = r2
            r11 = r18
            r4 = r25
            if (r8 != 0) goto L_0x0257
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r12, r3, r9)
            long r1 = r9.zzb
            int r1 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            if (r1 == 0) goto L_0x01de
            r1 = 1
            goto L_0x01e0
        L_0x01de:
            r1 = r16
        L_0x01e0:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzm(r14, r4, r1)
            goto L_0x0271
        L_0x01e5:
            r6 = r2
            r11 = r18
            r4 = r25
            if (r8 != r0) goto L_0x0257
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r12, r3)
            r10.putInt(r14, r4, r0)
            goto L_0x0254
        L_0x01f5:
            r6 = r2
            r11 = r18
            r4 = r25
            r0 = 1
            if (r8 != r0) goto L_0x020f
            long r17 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r12, r3)
            r0 = r10
            r1 = r35
            r8 = r3
            r2 = r4
            r4 = r17
            r0.putLong(r1, r2, r4)
            int r0 = r8 + 8
            goto L_0x0271
        L_0x020f:
            r2 = r0
            goto L_0x0280
        L_0x0212:
            r6 = r2
            r11 = r18
            r4 = r25
            if (r8 != 0) goto L_0x0257
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r12, r3, r9)
            int r1 = r9.zza
            r10.putInt(r14, r4, r1)
            goto L_0x0271
        L_0x0223:
            r6 = r2
            r11 = r18
            r4 = r25
            if (r8 != 0) goto L_0x0257
            int r8 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r12, r3, r9)
            long r2 = r9.zzb
            r0 = r10
            r1 = r35
            r17 = r2
            r2 = r4
            r4 = r17
            r0.putLong(r1, r2, r4)
            r5 = r13 | r7
            r13 = r38
            r2 = r6
            r0 = r8
            goto L_0x0276
        L_0x0242:
            r6 = r2
            r11 = r18
            r4 = r25
            if (r8 != r0) goto L_0x0257
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r12, r3)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzp(r14, r4, r0)
        L_0x0254:
            int r0 = r3 + 4
            goto L_0x0271
        L_0x0257:
            r12 = r6
        L_0x0258:
            r37 = r24
        L_0x025a:
            r2 = 1
            goto L_0x0283
        L_0x025c:
            r6 = r2
            r11 = r18
            r4 = r25
            r2 = 1
            if (r8 != r2) goto L_0x0280
            long r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r12, r3)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzo(r14, r4, r0)
            int r0 = r3 + 8
        L_0x0271:
            r5 = r13 | r7
            r13 = r38
            r2 = r6
        L_0x0276:
            r1 = r11
            r3 = r24
        L_0x0279:
            r6 = r27
            r8 = -1
        L_0x027c:
            r11 = r39
            goto L_0x001e
        L_0x0280:
            r12 = r6
            r37 = r24
        L_0x0283:
            r8 = r37
            r7 = r39
            r25 = r2
            r32 = r10
            r22 = r11
            r26 = r12
            r18 = r13
            r21 = -1
            goto L_0x039b
        L_0x0295:
            r12 = r2
            r30 = r13
            r13 = r18
            r37 = r24
            r2 = 1
            r14 = r35
            r0 = 27
            if (r11 != r0) goto L_0x02fc
            if (r8 != r4) goto L_0x02eb
            r0 = r30
            java.lang.Object r2 = r10.getObject(r14, r0)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel r2 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel) r2
            boolean r4 = r2.zzc()
            if (r4 != 0) goto L_0x02c4
            int r4 = r2.size()
            if (r4 != 0) goto L_0x02bc
            r4 = 10
            goto L_0x02bd
        L_0x02bc:
            int r4 = r4 + r4
        L_0x02bd:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel r2 = r2.zzd(r4)
            r10.putObject(r14, r0, r2)
        L_0x02c4:
            r7 = r2
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r0 = r15.zzB(r12)
            r1 = r37
            r2 = r36
            r4 = r38
            r18 = r5
            r5 = r7
            r27 = r6
            r6 = r40
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zze(r0, r1, r2, r3, r4, r5, r6)
            r3 = r37
            r11 = r39
            r2 = r12
            r1 = r13
            r5 = r18
            r6 = r27
            r8 = -1
            r12 = r36
            r13 = r38
            goto L_0x001e
        L_0x02eb:
            r18 = r5
            r27 = r6
            r25 = r2
            r15 = r3
            r32 = r10
            r26 = r12
            r22 = r13
            r21 = -1
            goto L_0x0377
        L_0x02fc:
            r18 = r5
            r27 = r6
            r23 = r30
            r0 = 49
            if (r11 > r0) goto L_0x0350
            long r6 = (long) r1
            r0 = r34
            r25 = r2
            r1 = r35
            r2 = r36
            r5 = r3
            r4 = r38
            r15 = r5
            r5 = r37
            r28 = r6
            r6 = r13
            r7 = r8
            r21 = -1
            r8 = r12
            r32 = r10
            r9 = r28
            r26 = r12
            r22 = r13
            r12 = r23
            r14 = r40
            int r0 = r0.zzs(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            if (r0 == r15) goto L_0x034a
        L_0x032e:
            r15 = r34
            r14 = r35
            r12 = r36
            r3 = r37
            r13 = r38
            r11 = r39
            r9 = r40
            r5 = r18
            r8 = r21
            r1 = r22
            r2 = r26
            r6 = r27
            r10 = r32
            goto L_0x001e
        L_0x034a:
            r8 = r37
            r7 = r39
            r3 = r0
            goto L_0x039b
        L_0x0350:
            r25 = r2
            r15 = r3
            r32 = r10
            r26 = r12
            r22 = r13
            r21 = -1
            r0 = 50
            if (r11 != r0) goto L_0x037d
            if (r8 != r4) goto L_0x0377
            r0 = r34
            r1 = r35
            r2 = r36
            r3 = r15
            r4 = r38
            r5 = r26
            r6 = r23
            r8 = r40
            int r0 = r0.zzq(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r15) goto L_0x034a
            goto L_0x032e
        L_0x0377:
            r8 = r37
            r7 = r39
            r3 = r15
            goto L_0x039b
        L_0x037d:
            r0 = r34
            r9 = r1
            r1 = r35
            r2 = r36
            r3 = r15
            r4 = r38
            r5 = r37
            r6 = r22
            r7 = r8
            r8 = r9
            r9 = r11
            r10 = r23
            r12 = r26
            r13 = r40
            int r0 = r0.zzr(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r15) goto L_0x034a
            goto L_0x032e
        L_0x039b:
            if (r8 != r7) goto L_0x03ae
            if (r7 == 0) goto L_0x03ae
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r34
            r12 = r35
            r0 = r3
            r3 = r8
            r5 = r18
            r6 = r27
            goto L_0x0543
        L_0x03ae:
            r9 = r34
            boolean r0 = r9.zzh
            if (r0 == 0) goto L_0x050a
            r10 = r40
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdo r0 = r10.zzd
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdo r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdo.zza
            if (r0 == r1) goto L_0x0505
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r1 = r9.zzg
            r11 = r22
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeb r0 = r0.zzb(r1, r11)
            if (r0 != 0) goto L_0x03dc
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgz r4 = zzd(r35)
            r0 = r8
            r1 = r36
            r2 = r3
            r3 = r38
            r5 = r40
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzi(r0, r1, r2, r3, r4, r5)
            r12 = r35
            r13 = r36
            goto L_0x0522
        L_0x03dc:
            r12 = r35
            r1 = r12
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdz r1 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdz) r1
            r1.zzc()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt r1 = r1.zza
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzea r2 = r0.zzd
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzho r2 = r2.zzb
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzho r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzho.ENUM
            if (r2 == r4) goto L_0x04ff
            int r2 = r2.ordinal()
            switch(r2) {
                case 0: goto L_0x04e6;
                case 1: goto L_0x04d5;
                case 2: goto L_0x04c8;
                case 3: goto L_0x04c8;
                case 4: goto L_0x04bb;
                case 5: goto L_0x04b0;
                case 6: goto L_0x04a5;
                case 7: goto L_0x0491;
                case 8: goto L_0x0487;
                case 9: goto L_0x0454;
                case 10: goto L_0x0425;
                case 11: goto L_0x041d;
                case 12: goto L_0x04bb;
                case 13: goto L_0x0415;
                case 14: goto L_0x04a5;
                case 15: goto L_0x04b0;
                case 16: goto L_0x0407;
                case 17: goto L_0x03f9;
                default: goto L_0x03f5;
            }
        L_0x03f5:
            r13 = r36
            goto L_0x04f6
        L_0x03f9:
            r13 = r36
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r13, r3, r10)
            long r4 = r10.zzb
            long r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf.zzc(r4)
            goto L_0x04d0
        L_0x0407:
            r13 = r36
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r13, r3, r10)
            int r2 = r10.zza
            int r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf.zzb(r2)
            goto L_0x04c3
        L_0x0415:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Shouldn't reach here."
            r0.<init>(r1)
            throw r0
        L_0x041d:
            r13 = r36
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zza(r13, r3, r10)
            goto L_0x048d
        L_0x0425:
            r13 = r36
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfx r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfx.zza()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r4 = r0.zzc
            java.lang.Class r4 = r4.getClass()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r2 = r2.zzb(r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzea r4 = r0.zzd
            java.lang.Object r4 = r1.zze(r4)
            if (r4 != 0) goto L_0x0446
            java.lang.Object r4 = r2.zze()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzea r0 = r0.zzd
            r1.zzi(r0, r4)
        L_0x0446:
            r0 = r4
            r1 = r2
            r2 = r36
            r4 = r38
            r5 = r40
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzo(r0, r1, r2, r3, r4, r5)
            goto L_0x0522
        L_0x0454:
            r13 = r36
            int r2 = r11 << 3
            r5 = r2 | 4
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfx r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfx.zza()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r4 = r0.zzc
            java.lang.Class r4 = r4.getClass()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r2 = r2.zzb(r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzea r4 = r0.zzd
            java.lang.Object r4 = r1.zze(r4)
            if (r4 != 0) goto L_0x0479
            java.lang.Object r4 = r2.zze()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzea r0 = r0.zzd
            r1.zzi(r0, r4)
        L_0x0479:
            r0 = r4
            r1 = r2
            r2 = r36
            r4 = r38
            r6 = r40
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzn(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x0522
        L_0x0487:
            r13 = r36
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzg(r13, r3, r10)
        L_0x048d:
            java.lang.Object r2 = r10.zzc
            goto L_0x04f8
        L_0x0491:
            r13 = r36
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r13, r3, r10)
            long r4 = r10.zzb
            int r2 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r2 == 0) goto L_0x049e
            goto L_0x04a0
        L_0x049e:
            r25 = r16
        L_0x04a0:
            java.lang.Boolean r17 = java.lang.Boolean.valueOf(r25)
            goto L_0x04f6
        L_0x04a5:
            r13 = r36
            int r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r13, r3)
            java.lang.Integer r17 = java.lang.Integer.valueOf(r2)
            goto L_0x04e3
        L_0x04b0:
            r13 = r36
            long r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r13, r3)
            java.lang.Long r17 = java.lang.Long.valueOf(r4)
            goto L_0x04f4
        L_0x04bb:
            r13 = r36
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r13, r3, r10)
            int r2 = r10.zza
        L_0x04c3:
            java.lang.Integer r17 = java.lang.Integer.valueOf(r2)
            goto L_0x04f6
        L_0x04c8:
            r13 = r36
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r13, r3, r10)
            long r4 = r10.zzb
        L_0x04d0:
            java.lang.Long r17 = java.lang.Long.valueOf(r4)
            goto L_0x04f6
        L_0x04d5:
            r13 = r36
            int r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r13, r3)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            java.lang.Float r17 = java.lang.Float.valueOf(r2)
        L_0x04e3:
            int r3 = r3 + 4
            goto L_0x04f6
        L_0x04e6:
            r13 = r36
            long r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r13, r3)
            double r4 = java.lang.Double.longBitsToDouble(r4)
            java.lang.Double r17 = java.lang.Double.valueOf(r4)
        L_0x04f4:
            int r3 = r3 + 8
        L_0x04f6:
            r2 = r17
        L_0x04f8:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzea r0 = r0.zzd
            r1.zzi(r0, r2)
            r0 = r3
            goto L_0x0522
        L_0x04ff:
            r13 = r36
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r13, r3, r10)
            throw r17
        L_0x0505:
            r12 = r35
            r13 = r36
            goto L_0x0510
        L_0x050a:
            r12 = r35
            r13 = r36
            r10 = r40
        L_0x0510:
            r11 = r22
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgz r4 = zzd(r35)
            r0 = r8
            r1 = r36
            r2 = r3
            r3 = r38
            r5 = r40
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzi(r0, r1, r2, r3, r4, r5)
        L_0x0522:
            r3 = r8
            r15 = r9
            r9 = r10
            r1 = r11
            r14 = r12
            r12 = r13
            r5 = r18
            r8 = r21
            r2 = r26
            r6 = r27
            r10 = r32
            r13 = r38
            r11 = r7
            goto L_0x001e
        L_0x0537:
            r18 = r5
            r27 = r6
            r32 = r10
            r7 = r11
            r12 = r14
            r9 = r15
            r1 = 1048575(0xfffff, float:1.469367E-39)
        L_0x0543:
            if (r6 == r1) goto L_0x054b
            long r10 = (long) r6
            r2 = r32
            r2.putInt(r12, r10, r5)
        L_0x054b:
            int r2 = r9.zzk
        L_0x054d:
            int r4 = r9.zzl
            if (r2 >= r4) goto L_0x0578
            int[] r4 = r9.zzj
            r4 = r4[r2]
            int[] r5 = r9.zzc
            r5 = r5[r4]
            int r5 = r9.zzy(r4)
            r5 = r5 & r1
            long r5 = (long) r5
            java.lang.Object r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r12, r5)
            if (r5 != 0) goto L_0x0566
            goto L_0x056c
        L_0x0566:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh r6 = r9.zzA(r4)
            if (r6 != 0) goto L_0x056f
        L_0x056c:
            int r2 = r2 + 1
            goto L_0x054d
        L_0x056f:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfi r5 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfi) r5
            java.lang.Object r0 = r9.zzC(r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfh r0 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfh) r0
            throw r17
        L_0x0578:
            r1 = r38
            if (r7 != 0) goto L_0x0584
            if (r0 != r1) goto L_0x057f
            goto L_0x0588
        L_0x057f:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zze()
            throw r0
        L_0x0584:
            if (r0 > r1) goto L_0x0589
            if (r3 != r7) goto L_0x0589
        L_0x0588:
            return r0
        L_0x0589:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zze()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzco):int");
    }

    public final Object zze() {
        return ((zzed) this.zzg).zzJ();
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
            boolean r0 = r8 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzed
            r1 = 0
            if (r0 == 0) goto L_0x001a
            r0 = r8
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzed r0 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzed) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.zzV(r2)
            r0.zzb = r1
            r0.zzT()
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
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfi r6 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfi) r6
            r6.zzc()
            r2.putObject(r8, r3, r5)
            goto L_0x0072
        L_0x004e:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfc r2 = r7.zzm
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
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r2 = r7.zzB(r1)
            sun.misc.Unsafe r5 = zzb
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.zzf(r3)
        L_0x0072:
            int r1 = r1 + 3
            goto L_0x001d
        L_0x0075:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy r0 = r7.zzn
            r0.zzg(r8)
            boolean r0 = r7.zzh
            if (r0 == 0) goto L_0x0083
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r0 = r7.zzo
            r0.zze(r8)
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zzf(java.lang.Object):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0034, code lost:
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzs(r7, r4, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r8, r4));
        zzK(r7, r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0098, code lost:
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzs(r7, r4, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r8, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00c2, code lost:
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzq(r7, r4, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r8, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00d7, code lost:
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzr(r7, r4, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r8, r4));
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
            java.lang.Object r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r8, r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzs(r7, r4, r1)
            r6.zzK(r7, r3, r0)
            goto L_0x00fd
        L_0x0040:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zza
            java.lang.Object r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r7, r4)
            java.lang.Object r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r8, r4)
            java.lang.Object r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfj.zzb(r1, r2)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzs(r7, r4, r1)
            goto L_0x00fd
        L_0x0053:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfc r1 = r6.zzm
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
            java.lang.Object r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r8, r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzs(r7, r4, r1)
            goto L_0x00fa
        L_0x00a0:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            boolean r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzw(r8, r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzm(r7, r4, r1)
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
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r8, r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzq(r7, r4, r1)
            goto L_0x00fa
        L_0x00ca:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00d7
        L_0x00d1:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x00d7:
            long r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r8, r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzr(r7, r4, r1)
            goto L_0x00fa
        L_0x00df:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            float r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzb(r8, r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzp(r7, r4, r1)
            goto L_0x00fa
        L_0x00ed:
            boolean r1 = r6.zzP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            double r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zza(r8, r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzo(r7, r4, r1)
        L_0x00fa:
            r6.zzJ(r7, r0)
        L_0x00fd:
            int r0 = r0 + 3
            goto L_0x0007
        L_0x0101:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy r0 = r6.zzn
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzD(r0, r7, r8)
            boolean r0 = r6.zzh
            if (r0 == 0) goto L_0x010f
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r0 = r6.zzo
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzC(r0, r7, r8)
        L_0x010f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zzg(java.lang.Object, java.lang.Object):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v3, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02fa, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0326, code lost:
        if (r0 != r14) goto L_0x02e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0347, code lost:
        if (r0 != r14) goto L_0x02e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00fb, code lost:
        r7.putInt(r14, r8, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0112, code lost:
        r6 = r6 | r10;
        r13 = r34;
        r9 = r7;
        r2 = r15;
        r7 = r20;
        r1 = r23;
        r8 = 1048575;
        r10 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0149, code lost:
        r13 = r30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0219, code lost:
        r0 = r4 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0236, code lost:
        r6 = r6 | r10;
        r9 = r7;
        r2 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0239, code lost:
        r8 = r19;
        r7 = r20;
        r1 = r23;
        r10 = -1;
        r15 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0241, code lost:
        r13 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0245, code lost:
        r2 = r4;
        r29 = r7;
        r7 = r20;
        r18 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02e5, code lost:
        if (r0 != r24) goto L_0x02e7;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzh(java.lang.Object r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzco r35) throws java.io.IOException {
        /*
            r30 = this;
            r15 = r30
            r14 = r31
            r12 = r32
            r13 = r34
            r11 = r35
            boolean r0 = r15.zzi
            if (r0 == 0) goto L_0x038b
            zzG(r31)
            sun.misc.Unsafe r9 = zzb
            r10 = -1
            r16 = 0
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r33
            r7 = r8
            r1 = r10
            r2 = r16
            r6 = r2
        L_0x0020:
            if (r0 >= r13) goto L_0x0370
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x0032
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzk(r0, r12, r3, r11)
            int r3 = r11.zza
            r4 = r0
            r17 = r3
            goto L_0x0035
        L_0x0032:
            r17 = r0
            r4 = r3
        L_0x0035:
            int r5 = r17 >>> 3
            if (r5 <= r1) goto L_0x0040
            int r2 = r2 / 3
            int r0 = r15.zzu(r5, r2)
            goto L_0x0044
        L_0x0040:
            int r0 = r15.zzt(r5)
        L_0x0044:
            r2 = r0
            if (r2 != r10) goto L_0x0052
            r2 = r4
            r23 = r5
            r29 = r9
            r18 = r10
            r15 = r16
            goto L_0x034a
        L_0x0052:
            r3 = r17 & 7
            int[] r0 = r15.zzc
            int r1 = r2 + 1
            r1 = r0[r1]
            int r13 = zzx(r1)
            r10 = r1 & r8
            r19 = r9
            long r8 = (long) r10
            r10 = 17
            r33 = r5
            if (r13 > r10) goto L_0x024e
            int r10 = r2 + 2
            r0 = r0[r10]
            int r10 = r0 >>> 20
            r5 = 1
            int r10 = r5 << r10
            r15 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r15
            r22 = r1
            r20 = r2
            if (r0 == r7) goto L_0x0092
            if (r7 == r15) goto L_0x0085
            long r1 = (long) r7
            r7 = r19
            r7.putInt(r14, r1, r6)
            goto L_0x0087
        L_0x0085:
            r7 = r19
        L_0x0087:
            if (r0 == r15) goto L_0x008f
            long r1 = (long) r0
            int r1 = r7.getInt(r14, r1)
            r6 = r1
        L_0x008f:
            r2 = r7
            r7 = r0
            goto L_0x0094
        L_0x0092:
            r2 = r19
        L_0x0094:
            r0 = 5
            switch(r13) {
                case 0: goto L_0x021c;
                case 1: goto L_0x0201;
                case 2: goto L_0x01e1;
                case 3: goto L_0x01e1;
                case 4: goto L_0x01ca;
                case 5: goto L_0x01ab;
                case 6: goto L_0x0195;
                case 7: goto L_0x0174;
                case 8: goto L_0x0150;
                case 9: goto L_0x0121;
                case 10: goto L_0x00ff;
                case 11: goto L_0x01ca;
                case 12: goto L_0x00ec;
                case 13: goto L_0x0195;
                case 14: goto L_0x01ab;
                case 15: goto L_0x00d8;
                case 16: goto L_0x00a5;
                default: goto L_0x0098;
            }
        L_0x0098:
            r13 = r30
            r23 = r33
            r19 = r15
            r15 = r20
            r20 = r7
            r7 = r2
            goto L_0x0245
        L_0x00a5:
            if (r3 != 0) goto L_0x00cf
            int r13 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r12, r4, r11)
            long r0 = r11.zzb
            long r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf.zzc(r0)
            r0 = r2
            r1 = r31
            r15 = r20
            r20 = r7
            r7 = r2
            r2 = r8
            r23 = r33
            r0.putLong(r1, r2, r4)
            r6 = r6 | r10
            r9 = r7
            r0 = r13
            r2 = r15
            r7 = r20
            r1 = r23
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r10 = -1
            r15 = r30
            goto L_0x0241
        L_0x00cf:
            r23 = r33
            r15 = r20
            r20 = r7
            r7 = r2
            goto L_0x0149
        L_0x00d8:
            r23 = r33
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != 0) goto L_0x0149
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r12, r4, r11)
            int r1 = r11.zza
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf.zzb(r1)
            goto L_0x00fb
        L_0x00ec:
            r23 = r33
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != 0) goto L_0x0149
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r12, r4, r11)
            int r1 = r11.zza
        L_0x00fb:
            r7.putInt(r14, r8, r1)
            goto L_0x0112
        L_0x00ff:
            r23 = r33
            r15 = r20
            r0 = 2
            r20 = r7
            r7 = r2
            if (r3 != r0) goto L_0x0149
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zza(r12, r4, r11)
            java.lang.Object r1 = r11.zzc
            r7.putObject(r14, r8, r1)
        L_0x0112:
            r6 = r6 | r10
            r13 = r34
            r9 = r7
            r2 = r15
            r7 = r20
            r1 = r23
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r10 = -1
            goto L_0x036c
        L_0x0121:
            r23 = r33
            r15 = r20
            r0 = 2
            r20 = r7
            r7 = r2
            if (r3 != r0) goto L_0x0149
            r13 = r30
            r19 = 1048575(0xfffff, float:1.469367E-39)
            java.lang.Object r8 = r13.zzD(r14, r15)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r1 = r13.zzB(r15)
            r0 = r8
            r2 = r32
            r3 = r4
            r4 = r34
            r5 = r35
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzo(r0, r1, r2, r3, r4, r5)
            r13.zzL(r14, r15, r8)
            goto L_0x0236
        L_0x0149:
            r13 = r30
            r19 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0245
        L_0x0150:
            r13 = r30
            r23 = r33
            r19 = r15
            r15 = r20
            r0 = 2
            r20 = r7
            r7 = r2
            if (r3 != r0) goto L_0x0245
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r22 & r0
            if (r0 != 0) goto L_0x0169
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzg(r12, r4, r11)
            goto L_0x016d
        L_0x0169:
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzh(r12, r4, r11)
        L_0x016d:
            java.lang.Object r1 = r11.zzc
            r7.putObject(r14, r8, r1)
            goto L_0x0236
        L_0x0174:
            r13 = r30
            r23 = r33
            r19 = r15
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != 0) goto L_0x0245
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r12, r4, r11)
            long r1 = r11.zzb
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x018e
            goto L_0x0190
        L_0x018e:
            r5 = r16
        L_0x0190:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzm(r14, r8, r5)
            goto L_0x0236
        L_0x0195:
            r13 = r30
            r23 = r33
            r19 = r15
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != r0) goto L_0x0245
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r12, r4)
            r7.putInt(r14, r8, r0)
            goto L_0x0219
        L_0x01ab:
            r13 = r30
            r23 = r33
            r19 = r15
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != r5) goto L_0x0245
            long r21 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r12, r4)
            r0 = r7
            r1 = r31
            r2 = r8
            r8 = r4
            r4 = r21
            r0.putLong(r1, r2, r4)
            int r0 = r8 + 8
            goto L_0x0236
        L_0x01ca:
            r13 = r30
            r23 = r33
            r19 = r15
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != 0) goto L_0x0245
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzj(r12, r4, r11)
            int r1 = r11.zza
            r7.putInt(r14, r8, r1)
            goto L_0x0236
        L_0x01e1:
            r13 = r30
            r23 = r33
            r19 = r15
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != 0) goto L_0x0245
            int r17 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzm(r12, r4, r11)
            long r4 = r11.zzb
            r0 = r7
            r1 = r31
            r2 = r8
            r0.putLong(r1, r2, r4)
            r6 = r6 | r10
            r9 = r7
            r2 = r15
            r0 = r17
            goto L_0x0239
        L_0x0201:
            r13 = r30
            r23 = r33
            r19 = r15
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != r0) goto L_0x0245
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzb(r12, r4)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzp(r14, r8, r0)
        L_0x0219:
            int r0 = r4 + 4
            goto L_0x0236
        L_0x021c:
            r13 = r30
            r23 = r33
            r19 = r15
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != r5) goto L_0x0245
            long r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzq(r12, r4)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzo(r14, r8, r0)
            int r0 = r4 + 8
        L_0x0236:
            r6 = r6 | r10
            r9 = r7
            r2 = r15
        L_0x0239:
            r8 = r19
            r7 = r20
            r1 = r23
            r10 = -1
            r15 = r13
        L_0x0241:
            r13 = r34
            goto L_0x0020
        L_0x0245:
            r2 = r4
            r29 = r7
            r7 = r20
            r18 = -1
            goto L_0x034a
        L_0x024e:
            r23 = r33
            r22 = r1
            r20 = r7
            r10 = r15
            r7 = r19
            r19 = 1048575(0xfffff, float:1.469367E-39)
            r15 = r2
            r0 = 27
            if (r13 != r0) goto L_0x02ac
            r0 = 2
            if (r3 != r0) goto L_0x02a1
            java.lang.Object r0 = r7.getObject(r14, r8)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel r0 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel) r0
            boolean r1 = r0.zzc()
            if (r1 != 0) goto L_0x027f
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0277
            r1 = 10
            goto L_0x0278
        L_0x0277:
            int r1 = r1 + r1
        L_0x0278:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel r0 = r0.zzd(r1)
            r7.putObject(r14, r8, r0)
        L_0x027f:
            r5 = r0
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r0 = r10.zzB(r15)
            r1 = r17
            r2 = r32
            r3 = r4
            r4 = r34
            r8 = r6
            r6 = r35
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zze(r0, r1, r2, r3, r4, r5, r6)
            r13 = r34
            r9 = r7
            r6 = r8
            r2 = r15
            r8 = r19
            r7 = r20
            r1 = r23
            r15 = r10
            r10 = -1
            goto L_0x0020
        L_0x02a1:
            r14 = r4
            r25 = r6
            r29 = r7
            r26 = r20
            r18 = -1
            goto L_0x0329
        L_0x02ac:
            r0 = 49
            if (r13 > r0) goto L_0x02fc
            r1 = r22
            long r1 = (long) r1
            r0 = r30
            r21 = r1
            r1 = r31
            r2 = r32
            r5 = r3
            r3 = r4
            r24 = r4
            r4 = r34
            r33 = r5
            r5 = r17
            r25 = r6
            r6 = r23
            r26 = r20
            r20 = r7
            r7 = r33
            r27 = r8
            r9 = r19
            r8 = r15
            r29 = r20
            r18 = -1
            r9 = r21
            r11 = r13
            r12 = r27
            r14 = r35
            int r0 = r0.zzs(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            r14 = r24
            if (r0 == r14) goto L_0x02fa
        L_0x02e7:
            r14 = r31
            r12 = r32
            r13 = r34
            r11 = r35
            r2 = r15
            r10 = r18
            r1 = r23
            r6 = r25
            r7 = r26
            goto L_0x0367
        L_0x02fa:
            r2 = r0
            goto L_0x032a
        L_0x02fc:
            r33 = r3
            r14 = r4
            r25 = r6
            r29 = r7
            r27 = r8
            r26 = r20
            r1 = r22
            r18 = -1
            r0 = 50
            r7 = r33
            if (r13 != r0) goto L_0x032f
            r0 = 2
            if (r7 != r0) goto L_0x0329
            r0 = r30
            r1 = r31
            r2 = r32
            r3 = r14
            r4 = r34
            r5 = r15
            r6 = r27
            r8 = r35
            int r0 = r0.zzq(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r14) goto L_0x02fa
            goto L_0x02e7
        L_0x0329:
            r2 = r14
        L_0x032a:
            r6 = r25
            r7 = r26
            goto L_0x034a
        L_0x032f:
            r0 = r30
            r8 = r1
            r1 = r31
            r2 = r32
            r3 = r14
            r4 = r34
            r5 = r17
            r6 = r23
            r9 = r13
            r10 = r27
            r12 = r15
            r13 = r35
            int r0 = r0.zzr(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r14) goto L_0x02fa
            goto L_0x02e7
        L_0x034a:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgz r4 = zzd(r31)
            r0 = r17
            r1 = r32
            r3 = r34
            r5 = r35
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzi(r0, r1, r2, r3, r4, r5)
            r14 = r31
            r12 = r32
            r13 = r34
            r11 = r35
            r2 = r15
            r10 = r18
            r1 = r23
        L_0x0367:
            r9 = r29
            r8 = 1048575(0xfffff, float:1.469367E-39)
        L_0x036c:
            r15 = r30
            goto L_0x0020
        L_0x0370:
            r25 = r6
            r1 = r8
            r29 = r9
            if (r7 == r1) goto L_0x0381
            long r1 = (long) r7
            r3 = r31
            r6 = r25
            r4 = r29
            r4.putInt(r3, r1, r6)
        L_0x0381:
            r4 = r34
            if (r0 != r4) goto L_0x0386
            return
        L_0x0386:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zze()
            throw r0
        L_0x038b:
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zzh(java.lang.Object, byte[], int, int, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzco):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.util.Map$Entry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v144, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v23, resolved type: java.util.Map$Entry} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0380, code lost:
        r2.zzq(r12, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, (long) (r11 & 1048575)), zzB(r10));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x039b, code lost:
        r2.zzD(r12, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x03ac, code lost:
        r2.zzB(r12, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x03bd, code lost:
        r2.zzz(r12, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x03ce, code lost:
        r2.zzx(r12, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x03df, code lost:
        r2.zzi(r12, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x03f0, code lost:
        r2.zzI(r12, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x03fb, code lost:
        r2.zzd(r12, (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, (long) (r11 & 1048575)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x040e, code lost:
        r2.zzv(r12, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, (long) (r11 & 1048575)), zzB(r10));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0423, code lost:
        zzV(r12, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, (long) (r11 & 1048575)), r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x043a, code lost:
        r2.zzb(r12, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x044b, code lost:
        r2.zzk(r12, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x045b, code lost:
        r2.zzm(r12, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x046b, code lost:
        r2.zzr(r12, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x047b, code lost:
        r2.zzK(r12, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x048b, code lost:
        r2.zzt(r12, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x049b, code lost:
        r2.zzo(r12, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x04ab, code lost:
        r2.zzf(r12, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0544, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0545, code lost:
        r16 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x07fe, code lost:
        r16 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x0871, code lost:
        r16 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:348:0x0984, code lost:
        r11 = r11 + 3;
        r5 = r6;
        r6 = r16;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x04b4  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x04fc  */
    /* JADX WARNING: Removed duplicated region for block: B:350:0x098d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzi(java.lang.Object r18, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhq r19) throws java.io.IOException {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r0.zzi
            r5 = 1
            r6 = 0
            r7 = 1048575(0xfffff, float:1.469367E-39)
            if (r3 == 0) goto L_0x04d3
            boolean r3 = r0.zzh
            if (r3 == 0) goto L_0x002c
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r3 = r0.zzo
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt r3 = r3.zzb(r1)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgu r8 = r3.zza
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L_0x002c
            java.util.Iterator r3 = r3.zzf()
            java.lang.Object r8 = r3.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x002e
        L_0x002c:
            r3 = 0
            r8 = 0
        L_0x002e:
            int[] r9 = r0.zzc
            int r9 = r9.length
            r10 = r6
        L_0x0032:
            if (r10 >= r9) goto L_0x04b2
            int r11 = r0.zzy(r10)
            int[] r12 = r0.zzc
            r12 = r12[r10]
        L_0x003c:
            if (r8 == 0) goto L_0x005a
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r13 = r0.zzo
            int r13 = r13.zza(r8)
            if (r13 > r12) goto L_0x005a
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r13 = r0.zzo
            r13.zzf(r2, r8)
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x0058
            java.lang.Object r8 = r3.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x003c
        L_0x0058:
            r8 = 0
            goto L_0x003c
        L_0x005a:
            int r13 = zzx(r11)
            switch(r13) {
                case 0: goto L_0x049f;
                case 1: goto L_0x048f;
                case 2: goto L_0x047f;
                case 3: goto L_0x046f;
                case 4: goto L_0x045f;
                case 5: goto L_0x044f;
                case 6: goto L_0x043f;
                case 7: goto L_0x042e;
                case 8: goto L_0x041d;
                case 9: goto L_0x0408;
                case 10: goto L_0x03f5;
                case 11: goto L_0x03e4;
                case 12: goto L_0x03d3;
                case 13: goto L_0x03c2;
                case 14: goto L_0x03b1;
                case 15: goto L_0x03a0;
                case 16: goto L_0x038f;
                case 17: goto L_0x037a;
                case 18: goto L_0x0369;
                case 19: goto L_0x0358;
                case 20: goto L_0x0347;
                case 21: goto L_0x0336;
                case 22: goto L_0x0325;
                case 23: goto L_0x0314;
                case 24: goto L_0x0303;
                case 25: goto L_0x02f2;
                case 26: goto L_0x02e1;
                case 27: goto L_0x02cc;
                case 28: goto L_0x02bb;
                case 29: goto L_0x02aa;
                case 30: goto L_0x0299;
                case 31: goto L_0x0288;
                case 32: goto L_0x0277;
                case 33: goto L_0x0266;
                case 34: goto L_0x0255;
                case 35: goto L_0x0244;
                case 36: goto L_0x0233;
                case 37: goto L_0x0222;
                case 38: goto L_0x0211;
                case 39: goto L_0x0200;
                case 40: goto L_0x01ef;
                case 41: goto L_0x01de;
                case 42: goto L_0x01cd;
                case 43: goto L_0x01bc;
                case 44: goto L_0x01ab;
                case 45: goto L_0x019a;
                case 46: goto L_0x0189;
                case 47: goto L_0x0178;
                case 48: goto L_0x0167;
                case 49: goto L_0x0152;
                case 50: goto L_0x0147;
                case 51: goto L_0x0139;
                case 52: goto L_0x012b;
                case 53: goto L_0x011d;
                case 54: goto L_0x010f;
                case 55: goto L_0x0101;
                case 56: goto L_0x00f3;
                case 57: goto L_0x00e5;
                case 58: goto L_0x00d7;
                case 59: goto L_0x00cf;
                case 60: goto L_0x00c7;
                case 61: goto L_0x00bf;
                case 62: goto L_0x00b1;
                case 63: goto L_0x00a3;
                case 64: goto L_0x0095;
                case 65: goto L_0x0087;
                case 66: goto L_0x0079;
                case 67: goto L_0x006b;
                case 68: goto L_0x0063;
                default: goto L_0x0061;
            }
        L_0x0061:
            goto L_0x04ae
        L_0x0063:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            goto L_0x0380
        L_0x006b:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = zzz(r1, r13)
            goto L_0x039b
        L_0x0079:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzp(r1, r13)
            goto L_0x03ac
        L_0x0087:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = zzz(r1, r13)
            goto L_0x03bd
        L_0x0095:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzp(r1, r13)
            goto L_0x03ce
        L_0x00a3:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzp(r1, r13)
            goto L_0x03df
        L_0x00b1:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzp(r1, r13)
            goto L_0x03f0
        L_0x00bf:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            goto L_0x03fb
        L_0x00c7:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            goto L_0x040e
        L_0x00cf:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            goto L_0x0423
        L_0x00d7:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            boolean r11 = zzU(r1, r13)
            goto L_0x043a
        L_0x00e5:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzp(r1, r13)
            goto L_0x044b
        L_0x00f3:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = zzz(r1, r13)
            goto L_0x045b
        L_0x0101:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzp(r1, r13)
            goto L_0x046b
        L_0x010f:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = zzz(r1, r13)
            goto L_0x047b
        L_0x011d:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = zzz(r1, r13)
            goto L_0x048b
        L_0x012b:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            float r11 = zzn(r1, r13)
            goto L_0x049b
        L_0x0139:
            boolean r13 = r0.zzT(r1, r12, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            double r13 = zzm(r1, r13)
            goto L_0x04ab
        L_0x0147:
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            r0.zzN(r2, r12, r11, r10)
            goto L_0x04ae
        L_0x0152:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r13 = r0.zzB(r10)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzM(r12, r11, r2, r13)
            goto L_0x04ae
        L_0x0167:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzT(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x0178:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzS(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x0189:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzR(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x019a:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzQ(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x01ab:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzI(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x01bc:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzV(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x01cd:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzF(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x01de:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzJ(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x01ef:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzK(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x0200:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzN(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x0211:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzW(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x0222:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzO(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x0233:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzL(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x0244:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzH(r12, r11, r2, r5)
            goto L_0x04ae
        L_0x0255:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzT(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0266:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzS(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0277:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzR(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0288:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzQ(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0299:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzI(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x02aa:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzV(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x02bb:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzG(r12, r11, r2)
            goto L_0x04ae
        L_0x02cc:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r13 = r0.zzB(r10)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzP(r12, r11, r2, r13)
            goto L_0x04ae
        L_0x02e1:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzU(r12, r11, r2)
            goto L_0x04ae
        L_0x02f2:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzF(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0303:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzJ(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0314:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzK(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0325:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzN(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0336:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzW(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0347:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzO(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0358:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzL(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x0369:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzH(r12, r11, r2, r6)
            goto L_0x04ae
        L_0x037a:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
        L_0x0380:
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r13 = r0.zzB(r10)
            r2.zzq(r12, r11, r13)
            goto L_0x04ae
        L_0x038f:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r1, r13)
        L_0x039b:
            r2.zzD(r12, r13)
            goto L_0x04ae
        L_0x03a0:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r1, r13)
        L_0x03ac:
            r2.zzB(r12, r11)
            goto L_0x04ae
        L_0x03b1:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r1, r13)
        L_0x03bd:
            r2.zzz(r12, r13)
            goto L_0x04ae
        L_0x03c2:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r1, r13)
        L_0x03ce:
            r2.zzx(r12, r11)
            goto L_0x04ae
        L_0x03d3:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r1, r13)
        L_0x03df:
            r2.zzi(r12, r11)
            goto L_0x04ae
        L_0x03e4:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r1, r13)
        L_0x03f0:
            r2.zzI(r12, r11)
            goto L_0x04ae
        L_0x03f5:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
        L_0x03fb:
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r11 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r11
            r2.zzd(r12, r11)
            goto L_0x04ae
        L_0x0408:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
        L_0x040e:
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r13 = r0.zzB(r10)
            r2.zzv(r12, r11, r13)
            goto L_0x04ae
        L_0x041d:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
        L_0x0423:
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r1, r13)
            zzV(r12, r11, r2)
            goto L_0x04ae
        L_0x042e:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            boolean r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzw(r1, r13)
        L_0x043a:
            r2.zzb(r12, r11)
            goto L_0x04ae
        L_0x043f:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r1, r13)
        L_0x044b:
            r2.zzk(r12, r11)
            goto L_0x04ae
        L_0x044f:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r1, r13)
        L_0x045b:
            r2.zzm(r12, r13)
            goto L_0x04ae
        L_0x045f:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r1, r13)
        L_0x046b:
            r2.zzr(r12, r11)
            goto L_0x04ae
        L_0x046f:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r1, r13)
        L_0x047b:
            r2.zzK(r12, r13)
            goto L_0x04ae
        L_0x047f:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r1, r13)
        L_0x048b:
            r2.zzt(r12, r13)
            goto L_0x04ae
        L_0x048f:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            float r11 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzb(r1, r13)
        L_0x049b:
            r2.zzo(r12, r11)
            goto L_0x04ae
        L_0x049f:
            boolean r13 = r0.zzP(r1, r10)
            if (r13 == 0) goto L_0x04ae
            r11 = r11 & r7
            long r13 = (long) r11
            double r13 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zza(r1, r13)
        L_0x04ab:
            r2.zzf(r12, r13)
        L_0x04ae:
            int r10 = r10 + 3
            goto L_0x0032
        L_0x04b2:
            if (r8 == 0) goto L_0x04c9
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r5 = r0.zzo
            r5.zzf(r2, r8)
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x04c7
            java.lang.Object r5 = r3.next()
            r8 = r5
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x04b2
        L_0x04c7:
            r8 = 0
            goto L_0x04b2
        L_0x04c9:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy r3 = r0.zzn
            java.lang.Object r1 = r3.zzd(r1)
            r3.zzj(r1, r2)
            return
        L_0x04d3:
            boolean r3 = r0.zzh
            if (r3 == 0) goto L_0x04f0
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r3 = r0.zzo
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt r3 = r3.zzb(r1)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgu r8 = r3.zza
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L_0x04f0
            java.util.Iterator r3 = r3.zzf()
            java.lang.Object r8 = r3.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x04f2
        L_0x04f0:
            r3 = 0
            r8 = 0
        L_0x04f2:
            int[] r9 = r0.zzc
            int r9 = r9.length
            sun.misc.Unsafe r10 = zzb
            r11 = r6
            r13 = r11
            r12 = r7
        L_0x04fa:
            if (r11 >= r9) goto L_0x098b
            int r14 = r0.zzy(r11)
            int[] r15 = r0.zzc
            r4 = r15[r11]
            int r6 = zzx(r14)
            r5 = 17
            if (r6 > r5) goto L_0x0520
            int r5 = r11 + 2
            r5 = r15[r5]
            r15 = r5 & r7
            if (r15 == r12) goto L_0x051a
            long r12 = (long) r15
            int r13 = r10.getInt(r1, r12)
            r12 = r15
        L_0x051a:
            int r5 = r5 >>> 20
            r15 = 1
            int r5 = r15 << r5
            goto L_0x0521
        L_0x0520:
            r5 = 0
        L_0x0521:
            if (r8 == 0) goto L_0x053f
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r15 = r0.zzo
            int r15 = r15.zza(r8)
            if (r15 > r4) goto L_0x053f
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r15 = r0.zzo
            r15.zzf(r2, r8)
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x053d
            java.lang.Object r8 = r3.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x0521
        L_0x053d:
            r8 = 0
            goto L_0x0521
        L_0x053f:
            r14 = r14 & r7
            long r14 = (long) r14
            switch(r6) {
                case 0: goto L_0x0977;
                case 1: goto L_0x0969;
                case 2: goto L_0x095b;
                case 3: goto L_0x094d;
                case 4: goto L_0x093f;
                case 5: goto L_0x0931;
                case 6: goto L_0x0923;
                case 7: goto L_0x0915;
                case 8: goto L_0x0906;
                case 9: goto L_0x08f3;
                case 10: goto L_0x08e2;
                case 11: goto L_0x08d3;
                case 12: goto L_0x08c4;
                case 13: goto L_0x08b5;
                case 14: goto L_0x08a6;
                case 15: goto L_0x0897;
                case 16: goto L_0x0888;
                case 17: goto L_0x0875;
                case 18: goto L_0x0862;
                case 19: goto L_0x0852;
                case 20: goto L_0x0842;
                case 21: goto L_0x0832;
                case 22: goto L_0x0822;
                case 23: goto L_0x0812;
                case 24: goto L_0x0802;
                case 25: goto L_0x07ef;
                case 26: goto L_0x07df;
                case 27: goto L_0x07cb;
                case 28: goto L_0x07bb;
                case 29: goto L_0x07aa;
                case 30: goto L_0x0799;
                case 31: goto L_0x0788;
                case 32: goto L_0x0777;
                case 33: goto L_0x0766;
                case 34: goto L_0x0755;
                case 35: goto L_0x0745;
                case 36: goto L_0x0735;
                case 37: goto L_0x0725;
                case 38: goto L_0x0715;
                case 39: goto L_0x0705;
                case 40: goto L_0x06f5;
                case 41: goto L_0x06e5;
                case 42: goto L_0x06d5;
                case 43: goto L_0x06c5;
                case 44: goto L_0x06b5;
                case 45: goto L_0x06a5;
                case 46: goto L_0x0695;
                case 47: goto L_0x0685;
                case 48: goto L_0x0675;
                case 49: goto L_0x0662;
                case 50: goto L_0x0659;
                case 51: goto L_0x064a;
                case 52: goto L_0x063b;
                case 53: goto L_0x062c;
                case 54: goto L_0x061d;
                case 55: goto L_0x060e;
                case 56: goto L_0x05ff;
                case 57: goto L_0x05f0;
                case 58: goto L_0x05e1;
                case 59: goto L_0x05d2;
                case 60: goto L_0x05bf;
                case 61: goto L_0x05af;
                case 62: goto L_0x05a1;
                case 63: goto L_0x0593;
                case 64: goto L_0x0585;
                case 65: goto L_0x0577;
                case 66: goto L_0x0569;
                case 67: goto L_0x055b;
                case 68: goto L_0x0549;
                default: goto L_0x0544;
            }
        L_0x0544:
            r6 = 1
        L_0x0545:
            r16 = 0
            goto L_0x0984
        L_0x0549:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r6 = r0.zzB(r11)
            r2.zzq(r4, r5, r6)
            goto L_0x0544
        L_0x055b:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            long r5 = zzz(r1, r14)
            r2.zzD(r4, r5)
            goto L_0x0544
        L_0x0569:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            int r5 = zzp(r1, r14)
            r2.zzB(r4, r5)
            goto L_0x0544
        L_0x0577:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            long r5 = zzz(r1, r14)
            r2.zzz(r4, r5)
            goto L_0x0544
        L_0x0585:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            int r5 = zzp(r1, r14)
            r2.zzx(r4, r5)
            goto L_0x0544
        L_0x0593:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            int r5 = zzp(r1, r14)
            r2.zzi(r4, r5)
            goto L_0x0544
        L_0x05a1:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            int r5 = zzp(r1, r14)
            r2.zzI(r4, r5)
            goto L_0x0544
        L_0x05af:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r5 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r5
            r2.zzd(r4, r5)
            goto L_0x0544
        L_0x05bf:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r6 = r0.zzB(r11)
            r2.zzv(r4, r5, r6)
            goto L_0x0544
        L_0x05d2:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            java.lang.Object r5 = r10.getObject(r1, r14)
            zzV(r4, r5, r2)
            goto L_0x0544
        L_0x05e1:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            boolean r5 = zzU(r1, r14)
            r2.zzb(r4, r5)
            goto L_0x0544
        L_0x05f0:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            int r5 = zzp(r1, r14)
            r2.zzk(r4, r5)
            goto L_0x0544
        L_0x05ff:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            long r5 = zzz(r1, r14)
            r2.zzm(r4, r5)
            goto L_0x0544
        L_0x060e:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            int r5 = zzp(r1, r14)
            r2.zzr(r4, r5)
            goto L_0x0544
        L_0x061d:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            long r5 = zzz(r1, r14)
            r2.zzK(r4, r5)
            goto L_0x0544
        L_0x062c:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            long r5 = zzz(r1, r14)
            r2.zzt(r4, r5)
            goto L_0x0544
        L_0x063b:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            float r5 = zzn(r1, r14)
            r2.zzo(r4, r5)
            goto L_0x0544
        L_0x064a:
            boolean r5 = r0.zzT(r1, r4, r11)
            if (r5 == 0) goto L_0x0544
            double r5 = zzm(r1, r14)
            r2.zzf(r4, r5)
            goto L_0x0544
        L_0x0659:
            java.lang.Object r5 = r10.getObject(r1, r14)
            r0.zzN(r2, r4, r5, r11)
            goto L_0x0544
        L_0x0662:
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r6 = r0.zzB(r11)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzM(r4, r5, r2, r6)
            goto L_0x0544
        L_0x0675:
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            r6 = 1
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzT(r4, r5, r2, r6)
            goto L_0x0545
        L_0x0685:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzS(r4, r5, r2, r6)
            goto L_0x0545
        L_0x0695:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzR(r4, r5, r2, r6)
            goto L_0x0545
        L_0x06a5:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzQ(r4, r5, r2, r6)
            goto L_0x0545
        L_0x06b5:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzI(r4, r5, r2, r6)
            goto L_0x0545
        L_0x06c5:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzV(r4, r5, r2, r6)
            goto L_0x0545
        L_0x06d5:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzF(r4, r5, r2, r6)
            goto L_0x0545
        L_0x06e5:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzJ(r4, r5, r2, r6)
            goto L_0x0545
        L_0x06f5:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzK(r4, r5, r2, r6)
            goto L_0x0545
        L_0x0705:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzN(r4, r5, r2, r6)
            goto L_0x0545
        L_0x0715:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzW(r4, r5, r2, r6)
            goto L_0x0545
        L_0x0725:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzO(r4, r5, r2, r6)
            goto L_0x0545
        L_0x0735:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzL(r4, r5, r2, r6)
            goto L_0x0545
        L_0x0745:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzH(r4, r5, r2, r6)
            goto L_0x0545
        L_0x0755:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            r14 = 0
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzT(r4, r5, r2, r14)
            goto L_0x07fe
        L_0x0766:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzS(r5, r14, r2, r4)
            goto L_0x0871
        L_0x0777:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzR(r5, r14, r2, r4)
            goto L_0x0871
        L_0x0788:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzQ(r5, r14, r2, r4)
            goto L_0x0871
        L_0x0799:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzI(r5, r14, r2, r4)
            goto L_0x0871
        L_0x07aa:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzV(r5, r14, r2, r4)
            goto L_0x0871
        L_0x07bb:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzG(r4, r5, r2)
            goto L_0x0545
        L_0x07cb:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r14 = r0.zzB(r11)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzP(r4, r5, r2, r14)
            goto L_0x0545
        L_0x07df:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzU(r4, r5, r2)
            goto L_0x0545
        L_0x07ef:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            r14 = 0
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzF(r4, r5, r2, r14)
        L_0x07fe:
            r16 = r14
            goto L_0x0984
        L_0x0802:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzJ(r5, r14, r2, r4)
            goto L_0x0871
        L_0x0812:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzK(r5, r14, r2, r4)
            goto L_0x0871
        L_0x0822:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzN(r5, r14, r2, r4)
            goto L_0x0871
        L_0x0832:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzW(r5, r14, r2, r4)
            goto L_0x0871
        L_0x0842:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzO(r5, r14, r2, r4)
            goto L_0x0871
        L_0x0852:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzL(r5, r14, r2, r4)
            goto L_0x0871
        L_0x0862:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzH(r5, r14, r2, r4)
        L_0x0871:
            r16 = r4
            goto L_0x0984
        L_0x0875:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r14 = r0.zzB(r11)
            r2.zzq(r4, r5, r14)
            goto L_0x0984
        L_0x0888:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            long r14 = r10.getLong(r1, r14)
            r2.zzD(r4, r14)
            goto L_0x0984
        L_0x0897:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            int r5 = r10.getInt(r1, r14)
            r2.zzB(r4, r5)
            goto L_0x0984
        L_0x08a6:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            long r14 = r10.getLong(r1, r14)
            r2.zzz(r4, r14)
            goto L_0x0984
        L_0x08b5:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            int r5 = r10.getInt(r1, r14)
            r2.zzx(r4, r5)
            goto L_0x0984
        L_0x08c4:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            int r5 = r10.getInt(r1, r14)
            r2.zzi(r4, r5)
            goto L_0x0984
        L_0x08d3:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            int r5 = r10.getInt(r1, r14)
            r2.zzI(r4, r5)
            goto L_0x0984
        L_0x08e2:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r5 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r5
            r2.zzd(r4, r5)
            goto L_0x0984
        L_0x08f3:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r14 = r0.zzB(r11)
            r2.zzv(r4, r5, r14)
            goto L_0x0984
        L_0x0906:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            java.lang.Object r5 = r10.getObject(r1, r14)
            zzV(r4, r5, r2)
            goto L_0x0984
        L_0x0915:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            boolean r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzw(r1, r14)
            r2.zzb(r4, r5)
            goto L_0x0984
        L_0x0923:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            int r5 = r10.getInt(r1, r14)
            r2.zzk(r4, r5)
            goto L_0x0984
        L_0x0931:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            long r14 = r10.getLong(r1, r14)
            r2.zzm(r4, r14)
            goto L_0x0984
        L_0x093f:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            int r5 = r10.getInt(r1, r14)
            r2.zzr(r4, r5)
            goto L_0x0984
        L_0x094d:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            long r14 = r10.getLong(r1, r14)
            r2.zzK(r4, r14)
            goto L_0x0984
        L_0x095b:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            long r14 = r10.getLong(r1, r14)
            r2.zzt(r4, r14)
            goto L_0x0984
        L_0x0969:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            float r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzb(r1, r14)
            r2.zzo(r4, r5)
            goto L_0x0984
        L_0x0977:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x0984
            double r14 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zza(r1, r14)
            r2.zzf(r4, r14)
        L_0x0984:
            int r11 = r11 + 3
            r5 = r6
            r6 = r16
            goto L_0x04fa
        L_0x098b:
            if (r8 == 0) goto L_0x04c9
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r4 = r0.zzo
            r4.zzf(r2, r8)
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x09a0
            java.lang.Object r4 = r3.next()
            r8 = r4
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x098b
        L_0x09a0:
            r8 = 0
            goto L_0x098b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zzi(java.lang.Object, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhq):void");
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
            int r7 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r9, r3)
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r10, r3)
            if (r7 != r3) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzX(r3, r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01b5
        L_0x003a:
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzX(r3, r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01b5
        L_0x004a:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzX(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0060:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r9, r5)
            long r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0074:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x0086:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r9, r5)
            long r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x009a:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x00ac:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x00be:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x00d0:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzX(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x00e6:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzX(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x00fc:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgj.zzX(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0112:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            boolean r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzw(r9, r5)
            boolean r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzw(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x0124:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x0136:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r9, r5)
            long r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x014a:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x015b:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r9, r5)
            long r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x016e:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r9, r5)
            long r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0181:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            float r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzb(r9, r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
            float r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zzb(r10, r5)
            int r4 = java.lang.Float.floatToIntBits(r4)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x019a:
            boolean r3 = r8.zzO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            double r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zza(r9, r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            double r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhi.zza(r10, r5)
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
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy r0 = r8.zzn
            java.lang.Object r0 = r0.zzd(r9)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgy r2 = r8.zzn
            java.lang.Object r2 = r2.zzd(r10)
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x01cd
            return r1
        L_0x01cd:
            boolean r0 = r8.zzh
            if (r0 == 0) goto L_0x01e2
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r0 = r8.zzo
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt r9 = r0.zzb(r9)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdp r0 = r8.zzo
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt r10 = r0.zzb(r10)
            boolean r9 = r9.equals(r10)
            return r9
        L_0x01e2:
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfr.zzj(java.lang.Object, java.lang.Object):boolean");
    }

    public final boolean zzk(Object obj) {
        int i10;
        int i11;
        Object obj2 = obj;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i13 < this.zzk) {
            int i15 = this.zzj[i13];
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
                        if (zzx == 50 && !((zzfi) zzhi.zzf(obj2, (long) (zzy & 1048575))).isEmpty()) {
                            zzfh zzfh = (zzfh) zzC(i15);
                            throw null;
                        }
                    }
                }
                List list = (List) zzhi.zzf(obj2, (long) (zzy & 1048575));
                if (!list.isEmpty()) {
                    zzgh zzB = zzB(i15);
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
        return !this.zzh || this.zzo.zzb(obj2).zzk();
    }
}
