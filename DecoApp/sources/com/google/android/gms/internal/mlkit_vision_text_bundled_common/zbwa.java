package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

final class zbwa<T> implements zbwj<T> {
    private static final int[] zba = new int[0];
    private static final Unsafe zbb = zbxk.zbg();
    private final int[] zbc;
    private final Object[] zbd;
    private final int zbe;
    private final int zbf;
    private final zbvx zbg;
    private final boolean zbh;
    private final boolean zbi;
    private final int[] zbj;
    private final int zbk;
    private final int zbl;
    private final zbvk zbm;
    private final zbxa zbn;
    private final zbtv zbo;
    private final zbwd zbp;
    private final zbvs zbq;

    private zbwa(int[] iArr, Object[] objArr, int i10, int i11, zbvx zbvx, boolean z10, boolean z11, int[] iArr2, int i12, int i13, zbwd zbwd, zbvk zbvk, zbxa zbxa, zbtv zbtv, zbvs zbvs) {
        this.zbc = iArr;
        this.zbd = objArr;
        this.zbe = i10;
        this.zbf = i11;
        this.zbi = z10;
        boolean z12 = false;
        if (zbtv != null && zbtv.zbg(zbvx)) {
            z12 = true;
        }
        this.zbh = z12;
        this.zbj = iArr2;
        this.zbk = i12;
        this.zbl = i13;
        this.zbp = zbwd;
        this.zbm = zbvk;
        this.zbn = zbxa;
        this.zbo = zbtv;
        this.zbg = zbvx;
        this.zbq = zbvs;
    }

    private final zbuo zbA(int i10) {
        int i11 = i10 / 3;
        return (zbuo) this.zbd[i11 + i11 + 1];
    }

    private final zbwj zbB(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zbwj zbwj = (zbwj) this.zbd[i12];
        if (zbwj != null) {
            return zbwj;
        }
        zbwj zbb2 = zbwg.zba().zbb((Class) this.zbd[i12 + 1]);
        this.zbd[i12] = zbb2;
        return zbb2;
    }

    private final Object zbC(int i10) {
        int i11 = i10 / 3;
        return this.zbd[i11 + i11];
    }

    private final Object zbD(Object obj, int i10) {
        zbwj zbB = zbB(i10);
        int zby = zby(i10) & 1048575;
        if (!zbP(obj, i10)) {
            return zbB.zbe();
        }
        Object object = zbb.getObject(obj, (long) zby);
        if (zbS(object)) {
            return object;
        }
        Object zbe2 = zbB.zbe();
        if (object != null) {
            zbB.zbg(zbe2, object);
        }
        return zbe2;
    }

    private final Object zbE(Object obj, int i10, int i11) {
        zbwj zbB = zbB(i11);
        if (!zbT(obj, i10, i11)) {
            return zbB.zbe();
        }
        Object object = zbb.getObject(obj, (long) (zby(i11) & 1048575));
        if (zbS(object)) {
            return object;
        }
        Object zbe2 = zbB.zbe();
        if (object != null) {
            zbB.zbg(zbe2, object);
        }
        return zbe2;
    }

    private static Field zbF(Class cls, String str) {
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

    private static void zbG(Object obj) {
        if (!zbS(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zbH(Object obj, Object obj2, int i10) {
        if (zbP(obj2, i10)) {
            Unsafe unsafe = zbb;
            long zby = (long) (zby(i10) & 1048575);
            Object object = unsafe.getObject(obj2, zby);
            if (object != null) {
                zbwj zbB = zbB(i10);
                if (!zbP(obj, i10)) {
                    if (!zbS(object)) {
                        unsafe.putObject(obj, zby, object);
                    } else {
                        Object zbe2 = zbB.zbe();
                        zbB.zbg(zbe2, object);
                        unsafe.putObject(obj, zby, zbe2);
                    }
                    zbJ(obj, i10);
                    return;
                }
                Object object2 = unsafe.getObject(obj, zby);
                if (!zbS(object2)) {
                    Object zbe3 = zbB.zbe();
                    zbB.zbg(zbe3, object2);
                    unsafe.putObject(obj, zby, zbe3);
                    object2 = zbe3;
                }
                zbB.zbg(object2, object);
                return;
            }
            int i11 = this.zbc[i10];
            String obj3 = obj2.toString();
            throw new IllegalStateException("Source subfield " + i11 + " is present but null: " + obj3);
        }
    }

    private final void zbI(Object obj, Object obj2, int i10) {
        int i11 = this.zbc[i10];
        if (zbT(obj2, i11, i10)) {
            Unsafe unsafe = zbb;
            long zby = (long) (zby(i10) & 1048575);
            Object object = unsafe.getObject(obj2, zby);
            if (object != null) {
                zbwj zbB = zbB(i10);
                if (!zbT(obj, i11, i10)) {
                    if (!zbS(object)) {
                        unsafe.putObject(obj, zby, object);
                    } else {
                        Object zbe2 = zbB.zbe();
                        zbB.zbg(zbe2, object);
                        unsafe.putObject(obj, zby, zbe2);
                    }
                    zbK(obj, i11, i10);
                    return;
                }
                Object object2 = unsafe.getObject(obj, zby);
                if (!zbS(object2)) {
                    Object zbe3 = zbB.zbe();
                    zbB.zbg(zbe3, object2);
                    unsafe.putObject(obj, zby, zbe3);
                    object2 = zbe3;
                }
                zbB.zbg(object2, object);
                return;
            }
            int i12 = this.zbc[i10];
            String obj3 = obj2.toString();
            throw new IllegalStateException("Source subfield " + i12 + " is present but null: " + obj3);
        }
    }

    private final void zbJ(Object obj, int i10) {
        int zbv = zbv(i10);
        long j10 = (long) (1048575 & zbv);
        if (j10 != 1048575) {
            zbxk.zbq(obj, j10, (1 << (zbv >>> 20)) | zbxk.zbc(obj, j10));
        }
    }

    private final void zbK(Object obj, int i10, int i11) {
        zbxk.zbq(obj, (long) (zbv(i11) & 1048575), i10);
    }

    private final void zbL(Object obj, int i10, Object obj2) {
        zbb.putObject(obj, (long) (zby(i10) & 1048575), obj2);
        zbJ(obj, i10);
    }

    private final void zbM(Object obj, int i10, int i11, Object obj2) {
        zbb.putObject(obj, (long) (zby(i11) & 1048575), obj2);
        zbK(obj, i10, i11);
    }

    private final void zbN(zbxs zbxs, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            zbxs.zbv(i10, ((zbvq) zbC(i11)).zbc(), (zbvr) obj);
        }
    }

    private final boolean zbO(Object obj, Object obj2, int i10) {
        return zbP(obj, i10) == zbP(obj2, i10);
    }

    private final boolean zbP(Object obj, int i10) {
        int zbv = zbv(i10);
        long j10 = (long) (zbv & 1048575);
        if (j10 == 1048575) {
            int zby = zby(i10);
            long j11 = (long) (zby & 1048575);
            switch (zbx(zby)) {
                case 0:
                    return Double.doubleToRawLongBits(zbxk.zba(obj, j11)) != 0;
                case 1:
                    return Float.floatToRawIntBits(zbxk.zbb(obj, j11)) != 0;
                case 2:
                    return zbxk.zbd(obj, j11) != 0;
                case 3:
                    return zbxk.zbd(obj, j11) != 0;
                case 4:
                    return zbxk.zbc(obj, j11) != 0;
                case 5:
                    return zbxk.zbd(obj, j11) != 0;
                case 6:
                    return zbxk.zbc(obj, j11) != 0;
                case 7:
                    return zbxk.zbw(obj, j11);
                case 8:
                    Object zbf2 = zbxk.zbf(obj, j11);
                    if (zbf2 instanceof String) {
                        return !((String) zbf2).isEmpty();
                    }
                    if (zbf2 instanceof zbth) {
                        return !zbth.zbb.equals(zbf2);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return zbxk.zbf(obj, j11) != null;
                case 10:
                    return !zbth.zbb.equals(zbxk.zbf(obj, j11));
                case 11:
                    return zbxk.zbc(obj, j11) != 0;
                case 12:
                    return zbxk.zbc(obj, j11) != 0;
                case 13:
                    return zbxk.zbc(obj, j11) != 0;
                case 14:
                    return zbxk.zbd(obj, j11) != 0;
                case 15:
                    return zbxk.zbc(obj, j11) != 0;
                case 16:
                    return zbxk.zbd(obj, j11) != 0;
                case 17:
                    return zbxk.zbf(obj, j11) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            return (zbxk.zbc(obj, j10) & (1 << (zbv >>> 20))) != 0;
        }
    }

    private final boolean zbQ(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? zbP(obj, i10) : (i12 & i13) != 0;
    }

    private static boolean zbR(Object obj, int i10, zbwj zbwj) {
        return zbwj.zbk(zbxk.zbf(obj, (long) (i10 & 1048575)));
    }

    private static boolean zbS(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zbuk) {
            return ((zbuk) obj).zbG();
        }
        return true;
    }

    private final boolean zbT(Object obj, int i10, int i11) {
        return zbxk.zbc(obj, (long) (zbv(i11) & 1048575)) == i10;
    }

    private static boolean zbU(Object obj, long j10) {
        return ((Boolean) zbxk.zbf(obj, j10)).booleanValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006c, code lost:
        r2 = java.lang.Integer.valueOf(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0077, code lost:
        r2 = java.lang.Long.valueOf(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007b, code lost:
        r6.zbc = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x008a, code lost:
        r6.zbc = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009b, code lost:
        r6.zbc = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return r2 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return r2 + 4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final int zbV(byte[] r1, int r2, int r3, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r4, java.lang.Class r5, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst r6) throws java.io.IOException {
        /*
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq.DOUBLE
            int r4 = r4.ordinal()
            switch(r4) {
                case 0: goto L_0x008f;
                case 1: goto L_0x007e;
                case 2: goto L_0x0071;
                case 3: goto L_0x0071;
                case 4: goto L_0x0066;
                case 5: goto L_0x005d;
                case 6: goto L_0x0054;
                case 7: goto L_0x0040;
                case 8: goto L_0x003b;
                case 9: goto L_0x0009;
                case 10: goto L_0x002e;
                case 11: goto L_0x0028;
                case 12: goto L_0x0066;
                case 13: goto L_0x0066;
                case 14: goto L_0x0054;
                case 15: goto L_0x005d;
                case 16: goto L_0x001d;
                case 17: goto L_0x0012;
                default: goto L_0x0009;
            }
        L_0x0009:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "unsupported field type."
            r1.<init>(r2)
            throw r1
        L_0x0012:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r1, r2, r6)
            long r2 = r6.zbb
            long r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbc(r2)
            goto L_0x0077
        L_0x001d:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r1, r2, r6)
            int r2 = r6.zba
            int r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbb(r2)
            goto L_0x006c
        L_0x0028:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zba(r1, r2, r6)
            goto L_0x009f
        L_0x002e:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwg r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwg.zba()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r4 = r4.zbb(r5)
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbd(r4, r1, r2, r3, r6)
            goto L_0x009f
        L_0x003b:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbh(r1, r2, r6)
            goto L_0x009f
        L_0x0040:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r1, r2, r6)
            long r2 = r6.zbb
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x004e
            r2 = 1
            goto L_0x004f
        L_0x004e:
            r2 = 0
        L_0x004f:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L_0x007b
        L_0x0054:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x008a
        L_0x005d:
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r1, r2)
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            goto L_0x009b
        L_0x0066:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r1, r2, r6)
            int r2 = r6.zba
        L_0x006c:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x007b
        L_0x0071:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r1, r2, r6)
            long r2 = r6.zbb
        L_0x0077:
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
        L_0x007b:
            r6.zbc = r2
            goto L_0x009f
        L_0x007e:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r1, r2)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
        L_0x008a:
            r6.zbc = r1
            int r1 = r2 + 4
            goto L_0x009f
        L_0x008f:
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r1, r2)
            double r3 = java.lang.Double.longBitsToDouble(r3)
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
        L_0x009b:
            r6.zbc = r1
            int r1 = r2 + 8
        L_0x009f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbV(byte[], int, int, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq, java.lang.Class, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst):int");
    }

    private static final void zbW(int i10, Object obj, zbxs zbxs) throws IOException {
        if (obj instanceof String) {
            zbxs.zbH(i10, (String) obj);
        } else {
            zbxs.zbd(i10, (zbth) obj);
        }
    }

    static zbxb zbd(Object obj) {
        zbuk zbuk = (zbuk) obj;
        zbxb zbxb = zbuk.zbc;
        if (zbxb != zbxb.zbc()) {
            return zbxb;
        }
        zbxb zbf2 = zbxb.zbf();
        zbuk.zbc = zbf2;
        return zbf2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:121:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0270  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0285  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0288  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x032e  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0372  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa zbl(java.lang.Class r31, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvu r32, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwd r33, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvk r34, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r35, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r36, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvs r37) {
        /*
            r0 = r32
            boolean r1 = r0 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwi
            if (r1 == 0) goto L_0x03da
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwi r0 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwi) r0
            int r1 = r0.zbc()
            java.lang.String r2 = r0.zbd()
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
            int[] r8 = zba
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
            sun.misc.Unsafe r11 = zbb
            java.lang.Object[] r15 = r0.zbe()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r16 = r0.zba()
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
            java.lang.reflect.Field r7 = zbF(r9, r7)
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
            java.lang.reflect.Field r8 = zbF(r9, r8)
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
            java.lang.reflect.Field r10 = zbF(r9, r10)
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
            java.lang.reflect.Field r14 = zbF(r9, r14)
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
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa r1 = new com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r15 = r0.zba()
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
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwx r0 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwx) r0
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbl(java.lang.Class, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvu, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwd, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvk, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvs):com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa");
    }

    private static double zbm(Object obj, long j10) {
        return ((Double) zbxk.zbf(obj, j10)).doubleValue();
    }

    private static float zbn(Object obj, long j10) {
        return ((Float) zbxk.zbf(obj, j10)).floatValue();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0297, code lost:
        r6 = r6 + r3;
        r12 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x02cb, code lost:
        r6 = r6 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0390, code lost:
        r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbb;
        r3 = ((com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r3).zbd();
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r11 << 3) + (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3) + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x03ef, code lost:
        r4 = r11 << 3;
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbw(r2.getInt(r1, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x03f9, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0409, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(r2.getLong(r1, r3));
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r11 << 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0417, code lost:
        r6 = r6 + (r4 + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x041f, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r11 << 3) + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x042e, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r11 << 3) + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0438, code lost:
        r5 = r5 + 3;
        r4 = 1048575;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0090, code lost:
        if (zbT(r1, r11, r5) != false) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0098, code lost:
        if (zbT(r1, r11, r5) != false) goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a0, code lost:
        if (zbT(r1, r11, r5) != false) goto L_0x0125;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c0, code lost:
        r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbb;
        r3 = ((com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r3).zbd();
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r11 << 3) + (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3) + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0115, code lost:
        if (zbT(r1, r11, r5) != false) goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x011c, code lost:
        if (zbT(r1, r11, r5) != false) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0123, code lost:
        if (zbT(r1, r11, r5) != false) goto L_0x0125;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0125, code lost:
        r4 = r11 << 3;
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbw(zbp(r1, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x012f, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0139, code lost:
        if (zbT(r1, r11, r5) != false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0140, code lost:
        if (zbT(r1, r11, r5) != false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0142, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(zbz(r1, r3));
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r11 << 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0156, code lost:
        if (zbT(r1, r11, r5) != false) goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0158, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r11 << 3) + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0166, code lost:
        if (zbT(r1, r11, r5) != false) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0168, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r11 << 3) + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x019a, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01a8, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01b6, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01c4, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01d2, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01e0, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01f0, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01fd, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x020a, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0217, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0224, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0231, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x023e, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x024b, code lost:
        if (r3 > 0) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x024d, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r11 << 3) + com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0258, code lost:
        r6 = r6 + (r4 + r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zbo(java.lang.Object r16) {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            sun.misc.Unsafe r2 = zbb
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r4
            r5 = 0
            r6 = 0
            r8 = 0
        L_0x000c:
            int[] r9 = r0.zbc
            int r9 = r9.length
            if (r5 >= r9) goto L_0x043f
            int r9 = r15.zby(r5)
            int[] r10 = r0.zbc
            r11 = r10[r5]
            int r12 = zbx(r9)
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
                case 0: goto L_0x0429;
                case 1: goto L_0x041a;
                case 2: goto L_0x0404;
                case 3: goto L_0x03fe;
                case 4: goto L_0x03ea;
                case 5: goto L_0x03e4;
                case 6: goto L_0x03de;
                case 7: goto L_0x03d0;
                case 8: goto L_0x03b9;
                case 9: goto L_0x03a6;
                case 10: goto L_0x0387;
                case 11: goto L_0x0376;
                case 12: goto L_0x036f;
                case 13: goto L_0x0368;
                case 14: goto L_0x0361;
                case 15: goto L_0x0347;
                case 16: goto L_0x032d;
                case 17: goto L_0x0319;
                case 18: goto L_0x030b;
                case 19: goto L_0x02ff;
                case 20: goto L_0x02f3;
                case 21: goto L_0x02e7;
                case 22: goto L_0x02db;
                case 23: goto L_0x030b;
                case 24: goto L_0x02ff;
                case 25: goto L_0x02cf;
                case 26: goto L_0x02c1;
                case 27: goto L_0x02b2;
                case 28: goto L_0x02a7;
                case 29: goto L_0x029b;
                case 30: goto L_0x028c;
                case 31: goto L_0x0280;
                case 32: goto L_0x0274;
                case 33: goto L_0x0268;
                case 34: goto L_0x025c;
                case 35: goto L_0x0241;
                case 36: goto L_0x0234;
                case 37: goto L_0x0227;
                case 38: goto L_0x021a;
                case 39: goto L_0x020d;
                case 40: goto L_0x0200;
                case 41: goto L_0x01f3;
                case 42: goto L_0x01e4;
                case 43: goto L_0x01d6;
                case 44: goto L_0x01c8;
                case 45: goto L_0x01ba;
                case 46: goto L_0x01ac;
                case 47: goto L_0x019e;
                case 48: goto L_0x0190;
                case 49: goto L_0x0180;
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
            goto L_0x02cc
        L_0x003f:
            boolean r9 = r15.zbT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cc
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r3 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx) r3
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r4 = r15.zbB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbv(r11, r3, r4)
            goto L_0x02cb
        L_0x0055:
            boolean r10 = r15.zbT(r1, r11, r5)
            if (r10 == 0) goto L_0x02cc
            long r3 = zbz(r1, r3)
            int r10 = r11 << 3
            long r11 = r3 + r3
            long r3 = r3 >> r9
            int r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r10)
            long r3 = r3 ^ r11
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(r3)
            int r9 = r9 + r3
            int r6 = r6 + r9
            goto L_0x02cc
        L_0x0071:
            boolean r9 = r15.zbT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cc
            int r3 = zbp(r1, r3)
            int r4 = r11 << 3
            int r9 = r3 + r3
            int r3 = r3 >> 31
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            r3 = r3 ^ r9
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            goto L_0x0258
        L_0x008c:
            boolean r3 = r15.zbT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cc
            goto L_0x0168
        L_0x0094:
            boolean r3 = r15.zbT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cc
            goto L_0x0158
        L_0x009c:
            boolean r9 = r15.zbT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cc
            goto L_0x0125
        L_0x00a4:
            boolean r9 = r15.zbT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cc
            int r3 = zbp(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            goto L_0x012f
        L_0x00b6:
            boolean r9 = r15.zbT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cc
            java.lang.Object r3 = r2.getObject(r1, r3)
        L_0x00c0:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r3 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r3
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbb
            int r3 = r3.zbd()
            int r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            int r9 = r9 + r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            int r3 = r3 + r9
            goto L_0x02cb
        L_0x00d6:
            boolean r9 = r15.zbT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cc
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r4 = r15.zbB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbn(r11, r3, r4)
            goto L_0x02cb
        L_0x00ea:
            boolean r9 = r15.zbT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cc
            java.lang.Object r3 = r2.getObject(r1, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth
            if (r4 == 0) goto L_0x00f9
            goto L_0x00c0
        L_0x00f9:
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbz(r3)
            goto L_0x012f
        L_0x0102:
            boolean r3 = r15.zbT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cc
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            int r3 = r3 + r14
            goto L_0x02cb
        L_0x0111:
            boolean r3 = r15.zbT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cc
            goto L_0x0158
        L_0x0118:
            boolean r3 = r15.zbT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cc
            goto L_0x0168
        L_0x011f:
            boolean r9 = r15.zbT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cc
        L_0x0125:
            int r3 = zbp(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbw(r3)
        L_0x012f:
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            goto L_0x0258
        L_0x0135:
            boolean r9 = r15.zbT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cc
            goto L_0x0142
        L_0x013c:
            boolean r9 = r15.zbT(r1, r11, r5)
            if (r9 == 0) goto L_0x02cc
        L_0x0142:
            long r3 = zbz(r1, r3)
            int r9 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(r3)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r9)
            goto L_0x0258
        L_0x0152:
            boolean r3 = r15.zbT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cc
        L_0x0158:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            int r3 = r3 + 4
            goto L_0x02cb
        L_0x0162:
            boolean r3 = r15.zbT(r1, r11, r5)
            if (r3 == 0) goto L_0x02cc
        L_0x0168:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            int r3 = r3 + 8
            goto L_0x02cb
        L_0x0172:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.lang.Object r4 = r15.zbC(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvs.zba(r11, r3, r4)
            goto L_0x02cb
        L_0x0180:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r4 = r15.zbB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbi(r11, r3, r4)
            goto L_0x02cb
        L_0x0190:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbs(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x019e:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbq(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x01ac:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbh(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x01ba:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbf(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x01c8:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbd(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x01d6:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbv(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x01e4:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zba
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x01f3:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbf(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x0200:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbh(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x020d:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbk(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x021a:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbx(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x0227:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbm(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x0234:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbf(r3)
            if (r3 <= 0) goto L_0x02cc
            goto L_0x024d
        L_0x0241:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbh(r3)
            if (r3 <= 0) goto L_0x02cc
        L_0x024d:
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            int r4 = r4 + r9
        L_0x0258:
            int r4 = r4 + r3
            int r6 = r6 + r4
            goto L_0x02cc
        L_0x025c:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            r9 = 0
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbr(r11, r3, r9)
            goto L_0x0297
        L_0x0268:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbp(r11, r3, r9)
            goto L_0x0297
        L_0x0274:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbg(r11, r3, r9)
            goto L_0x0297
        L_0x0280:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbe(r11, r3, r9)
            goto L_0x0297
        L_0x028c:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbc(r11, r3, r9)
        L_0x0297:
            int r6 = r6 + r3
            r12 = r9
            goto L_0x0438
        L_0x029b:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbu(r11, r3, r9)
            goto L_0x02cb
        L_0x02a7:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbb(r11, r3)
            goto L_0x02cb
        L_0x02b2:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r4 = r15.zbB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbo(r11, r3, r4)
            goto L_0x02cb
        L_0x02c1:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbt(r11, r3)
        L_0x02cb:
            int r6 = r6 + r3
        L_0x02cc:
            r12 = 0
            goto L_0x0438
        L_0x02cf:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            r12 = 0
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zba(r11, r3, r12)
            goto L_0x0316
        L_0x02db:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbj(r11, r3, r12)
            goto L_0x0316
        L_0x02e7:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbw(r11, r3, r12)
            goto L_0x0316
        L_0x02f3:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbl(r11, r3, r12)
            goto L_0x0316
        L_0x02ff:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbe(r11, r3, r12)
            goto L_0x0316
        L_0x030b:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbg(r11, r3, r12)
        L_0x0316:
            int r6 = r6 + r3
            goto L_0x0438
        L_0x0319:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0438
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r3 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx) r3
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r4 = r15.zbB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbv(r11, r3, r4)
            goto L_0x0316
        L_0x032d:
            r12 = 0
            r10 = r10 & r8
            if (r10 == 0) goto L_0x0438
            long r3 = r2.getLong(r1, r3)
            int r10 = r11 << 3
            long r13 = r3 + r3
            long r3 = r3 >> r9
            int r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r10)
            long r3 = r3 ^ r13
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(r3)
            int r9 = r9 + r3
            int r6 = r6 + r9
            goto L_0x0438
        L_0x0347:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0438
            int r3 = r2.getInt(r1, r3)
            int r4 = r11 << 3
            int r9 = r3 + r3
            int r3 = r3 >> 31
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            r3 = r3 ^ r9
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            goto L_0x0417
        L_0x0361:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0438
            goto L_0x042e
        L_0x0368:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0438
            goto L_0x041f
        L_0x036f:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0438
            goto L_0x03ef
        L_0x0376:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0438
            int r3 = r2.getInt(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            goto L_0x03f9
        L_0x0387:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0438
            java.lang.Object r3 = r2.getObject(r1, r3)
        L_0x0390:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r3 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r3
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbb
            int r3 = r3.zbd()
            int r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            int r9 = r9 + r3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            int r3 = r3 + r9
            goto L_0x0316
        L_0x03a6:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0438
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r4 = r15.zbB(r5)
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbn(r11, r3, r4)
            goto L_0x0316
        L_0x03b9:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0438
            java.lang.Object r3 = r2.getObject(r1, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth
            if (r4 == 0) goto L_0x03c7
            goto L_0x0390
        L_0x03c7:
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbz(r3)
            goto L_0x03f9
        L_0x03d0:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0438
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            int r3 = r3 + r14
            goto L_0x0316
        L_0x03de:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0438
            goto L_0x041f
        L_0x03e4:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0438
            goto L_0x042e
        L_0x03ea:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0438
        L_0x03ef:
            int r3 = r2.getInt(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbw(r3)
        L_0x03f9:
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            goto L_0x0417
        L_0x03fe:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0438
            goto L_0x0409
        L_0x0404:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0438
        L_0x0409:
            long r3 = r2.getLong(r1, r3)
            int r9 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(r3)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r9)
        L_0x0417:
            int r4 = r4 + r3
            int r6 = r6 + r4
            goto L_0x0438
        L_0x041a:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0438
        L_0x041f:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            int r3 = r3 + 4
            goto L_0x0316
        L_0x0429:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0438
        L_0x042e:
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r3)
            int r3 = r3 + 8
            goto L_0x0316
        L_0x0438:
            int r5 = r5 + 3
            r4 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x000c
        L_0x043f:
            r12 = 0
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r2 = r0.zbn
            java.lang.Object r3 = r2.zbd(r1)
            int r2 = r2.zba(r3)
            int r6 = r6 + r2
            boolean r2 = r0.zbh
            if (r2 == 0) goto L_0x049d
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r2 = r0.zbo
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz r1 = r2.zbb(r1)
            r3 = r12
        L_0x0456:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r2 = r1.zba
            int r2 = r2.zbb()
            if (r3 >= r2) goto L_0x0476
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r2 = r1.zba
            java.util.Map$Entry r2 = r2.zbg(r3)
            java.lang.Object r4 = r2.getKey()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbty r4 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbty) r4
            java.lang.Object r2 = r2.getValue()
            int r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz.zbb(r4, r2)
            int r12 = r12 + r2
            int r3 = r3 + 1
            goto L_0x0456
        L_0x0476:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r1 = r1.zba
            java.lang.Iterable r1 = r1.zbc()
            java.util.Iterator r1 = r1.iterator()
        L_0x0480:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x049c
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbty r3 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbty) r3
            java.lang.Object r2 = r2.getValue()
            int r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz.zbb(r3, r2)
            int r12 = r12 + r2
            goto L_0x0480
        L_0x049c:
            int r6 = r6 + r12
        L_0x049d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbo(java.lang.Object):int");
    }

    private static int zbp(Object obj, long j10) {
        return ((Integer) zbxk.zbf(obj, j10)).intValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: byte} */
    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r0v6, types: [byte, int] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zbq(java.lang.Object r17, byte[] r18, int r19, int r20, int r21, long r22, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst r24) throws java.io.IOException {
        /*
            r16 = this;
            r0 = r17
            r6 = r18
            r7 = r20
            r1 = r22
            r8 = r24
            sun.misc.Unsafe r3 = zbb
            r9 = r16
            r4 = r21
            java.lang.Object r4 = r9.zbC(r4)
            java.lang.Object r5 = r3.getObject(r0, r1)
            r10 = r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr r10 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr) r10
            boolean r10 = r10.zbe()
            if (r10 != 0) goto L_0x0030
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr r10 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr.zba()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr r10 = r10.zbb()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvs.zbb(r10, r5)
            r3.putObject(r0, r1, r10)
            r5 = r10
        L_0x0030:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvq r4 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvq) r4
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvp r10 = r4.zbc()
            r11 = r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr r11 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr) r11
            r0 = r19
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r6, r0, r8)
            int r1 = r8.zba
            if (r1 < 0) goto L_0x00b0
            int r2 = r7 - r0
            if (r1 > r2) goto L_0x00b0
            int r12 = r0 + r1
            java.lang.Object r1 = r10.zbb
            java.lang.Object r2 = r10.zbd
            r13 = r1
            r14 = r2
        L_0x004f:
            if (r0 >= r12) goto L_0x00a5
            int r1 = r0 + 1
            byte r0 = r6[r0]
            if (r0 >= 0) goto L_0x0060
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbk(r0, r6, r1, r8)
            int r1 = r8.zba
            r15 = r1
            r1 = r0
            r0 = r15
        L_0x0060:
            r2 = r0 & 7
            int r3 = r0 >>> 3
            r4 = 1
            if (r3 == r4) goto L_0x0088
            r4 = 2
            if (r3 == r4) goto L_0x006b
            goto L_0x00a0
        L_0x006b:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r3 = r10.zbc
            int r3 = r3.zba()
            if (r2 != r3) goto L_0x00a0
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r3 = r10.zbc
            java.lang.Object r0 = r10.zbd
            java.lang.Class r4 = r0.getClass()
            r0 = r18
            r2 = r20
            r5 = r24
            int r0 = zbV(r0, r1, r2, r3, r4, r5)
            java.lang.Object r14 = r8.zbc
            goto L_0x004f
        L_0x0088:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r3 = r10.zba
            int r3 = r3.zba()
            if (r2 != r3) goto L_0x00a0
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r3 = r10.zba
            r4 = 0
            r0 = r18
            r2 = r20
            r5 = r24
            int r0 = zbV(r0, r1, r2, r3, r4, r5)
            java.lang.Object r13 = r8.zbc
            goto L_0x004f
        L_0x00a0:
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbp(r0, r6, r1, r7, r8)
            goto L_0x004f
        L_0x00a5:
            if (r0 != r12) goto L_0x00ab
            r11.put(r13, r14)
            return r12
        L_0x00ab:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbe()
            throw r0
        L_0x00b0:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbq(java.lang.Object, byte[], int, int, int, long, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst):int");
    }

    private final int zbr(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zbst zbst) throws IOException {
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i18 = i10;
        int i19 = i12;
        int i20 = i13;
        int i21 = i14;
        long j11 = j10;
        int i22 = i17;
        zbst zbst2 = zbst;
        Unsafe unsafe = zbb;
        long j12 = (long) (this.zbc[i22 + 2] & 1048575);
        switch (i16) {
            case 51:
                if (i21 == 1) {
                    unsafe.putObject(obj2, j11, Double.valueOf(Double.longBitsToDouble(zbsu.zbq(bArr, i10))));
                    int i23 = i18 + 8;
                    unsafe.putInt(obj2, j12, i20);
                    return i23;
                }
                break;
            case 52:
                if (i21 == 5) {
                    unsafe.putObject(obj2, j11, Float.valueOf(Float.intBitsToFloat(zbsu.zbb(bArr, i10))));
                    int i24 = i18 + 4;
                    unsafe.putInt(obj2, j12, i20);
                    return i24;
                }
                break;
            case 53:
            case 54:
                if (i21 == 0) {
                    int zbm2 = zbsu.zbm(bArr2, i18, zbst2);
                    unsafe.putObject(obj2, j11, Long.valueOf(zbst2.zbb));
                    unsafe.putInt(obj2, j12, i20);
                    return zbm2;
                }
                break;
            case 55:
            case 62:
                if (i21 == 0) {
                    int zbj2 = zbsu.zbj(bArr2, i18, zbst2);
                    unsafe.putObject(obj2, j11, Integer.valueOf(zbst2.zba));
                    unsafe.putInt(obj2, j12, i20);
                    return zbj2;
                }
                break;
            case 56:
            case 65:
                if (i21 == 1) {
                    unsafe.putObject(obj2, j11, Long.valueOf(zbsu.zbq(bArr, i10)));
                    int i25 = i18 + 8;
                    unsafe.putInt(obj2, j12, i20);
                    return i25;
                }
                break;
            case 57:
            case 64:
                if (i21 == 5) {
                    unsafe.putObject(obj2, j11, Integer.valueOf(zbsu.zbb(bArr, i10)));
                    int i26 = i18 + 4;
                    unsafe.putInt(obj2, j12, i20);
                    return i26;
                }
                break;
            case 58:
                if (i21 == 0) {
                    int zbm3 = zbsu.zbm(bArr2, i18, zbst2);
                    unsafe.putObject(obj2, j11, Boolean.valueOf(zbst2.zbb != 0));
                    unsafe.putInt(obj2, j12, i20);
                    return zbm3;
                }
                break;
            case 59:
                if (i21 == 2) {
                    int zbj3 = zbsu.zbj(bArr2, i18, zbst2);
                    int i27 = zbst2.zba;
                    if (i27 == 0) {
                        unsafe.putObject(obj2, j11, "");
                    } else if ((i15 & 536870912) == 0 || zbxp.zbe(bArr2, zbj3, zbj3 + i27)) {
                        unsafe.putObject(obj2, j11, new String(bArr2, zbj3, i27, zbuu.zbb));
                        zbj3 += i27;
                    } else {
                        throw zbuw.zbc();
                    }
                    unsafe.putInt(obj2, j12, i20);
                    return zbj3;
                }
                break;
            case 60:
                if (i21 == 2) {
                    Object zbE = zbE(obj2, i20, i22);
                    int zbo2 = zbsu.zbo(zbE, zbB(i22), bArr, i10, i11, zbst);
                    zbM(obj2, i20, i22, zbE);
                    return zbo2;
                }
                break;
            case 61:
                if (i21 == 2) {
                    int zba2 = zbsu.zba(bArr2, i18, zbst2);
                    unsafe.putObject(obj2, j11, zbst2.zbc);
                    unsafe.putInt(obj2, j12, i20);
                    return zba2;
                }
                break;
            case 63:
                if (i21 == 0) {
                    int zbj4 = zbsu.zbj(bArr2, i18, zbst2);
                    int i28 = zbst2.zba;
                    zbuo zbA = zbA(i22);
                    if (zbA == null || zbA.zba(i28)) {
                        unsafe.putObject(obj2, j11, Integer.valueOf(i28));
                        unsafe.putInt(obj2, j12, i20);
                    } else {
                        zbd(obj).zbj(i19, Long.valueOf((long) i28));
                    }
                    return zbj4;
                }
                break;
            case 66:
                if (i21 == 0) {
                    int zbj5 = zbsu.zbj(bArr2, i18, zbst2);
                    unsafe.putObject(obj2, j11, Integer.valueOf(zbtl.zbb(zbst2.zba)));
                    unsafe.putInt(obj2, j12, i20);
                    return zbj5;
                }
                break;
            case 67:
                if (i21 == 0) {
                    int zbm4 = zbsu.zbm(bArr2, i18, zbst2);
                    unsafe.putObject(obj2, j11, Long.valueOf(zbtl.zbc(zbst2.zbb)));
                    unsafe.putInt(obj2, j12, i20);
                    return zbm4;
                }
                break;
            case 68:
                if (i21 == 3) {
                    Object zbE2 = zbE(obj2, i20, i22);
                    int zbn2 = zbsu.zbn(zbE2, zbB(i22), bArr, i10, i11, (i19 & -8) | 4, zbst);
                    zbM(obj2, i20, i22, zbE2);
                    return zbn2;
                }
                break;
        }
        return i18;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:154:0x02a0, code lost:
        if (r7.zbb != 0) goto L_0x02a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x02a2, code lost:
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x02a4, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x02a5, code lost:
        r13.zbe(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x02a8, code lost:
        if (r1 >= r5) goto L_0x02be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x02aa, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x02b0, code lost:
        if (r2 == r7.zba) goto L_0x02b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x02b3, code lost:
        r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r3, r4, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x02bb, code lost:
        if (r7.zbb == 0) goto L_0x02a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x02be, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x016e, code lost:
        if (r4 == 0) goto L_0x0170;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0170, code lost:
        r13.add(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth.zbb);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0176, code lost:
        r13.add(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth.zbl(r3, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x017e, code lost:
        if (r1 >= r5) goto L_0x01a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0180, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0186, code lost:
        if (r2 == r7.zba) goto L_0x0189;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0189, code lost:
        r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7);
        r4 = r7.zba;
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
        throw com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01a1, code lost:
        throw com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbd();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01a2, code lost:
        return r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01ee  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0236  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zbs(java.lang.Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, long r25, int r27, long r28, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst r30) throws java.io.IOException {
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
            sun.misc.Unsafe r12 = zbb
            java.lang.Object r13 = r12.getObject(r1, r10)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut) r13
            boolean r14 = r13.zbc()
            if (r14 != 0) goto L_0x0035
            int r14 = r13.size()
            if (r14 != 0) goto L_0x002d
            r14 = 10
            goto L_0x002e
        L_0x002d:
            int r14 = r14 + r14
        L_0x002e:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut r13 = r13.zbd(r14)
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
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r1 = r0.zbB(r9)
            r6 = r2 & -8
            r6 = r6 | 4
            r22 = r1
            r23 = r18
            r24 = r19
            r25 = r20
            r26 = r6
            r27 = r30
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbc(r22, r23, r24, r25, r26, r27)
        L_0x0058:
            java.lang.Object r8 = r7.zbc
            r13.add(r8)
            goto L_0x0417
        L_0x005f:
            if (r6 != r14) goto L_0x0083
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r2 = r7.zba
            int r2 = r2 + r1
        L_0x006a:
            if (r1 >= r2) goto L_0x007a
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r3, r1, r7)
            long r4 = r7.zbb
            long r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbc(r4)
            r13.zbg(r4)
            goto L_0x006a
        L_0x007a:
            if (r1 != r2) goto L_0x007e
            goto L_0x0436
        L_0x007e:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r1
        L_0x0083:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl) r13
        L_0x0087:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r3, r4, r7)
            long r8 = r7.zbb
            long r8 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbc(r8)
            r13.zbg(r8)
            if (r1 >= r5) goto L_0x009e
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r6 = r7.zba
            if (r2 == r6) goto L_0x0087
        L_0x009e:
            return r1
        L_0x009f:
            if (r6 != r14) goto L_0x00c3
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbul r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbul) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r2 = r7.zba
            int r2 = r2 + r1
        L_0x00aa:
            if (r1 >= r2) goto L_0x00ba
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r4 = r7.zba
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbb(r4)
            r13.zbg(r4)
            goto L_0x00aa
        L_0x00ba:
            if (r1 != r2) goto L_0x00be
            goto L_0x0436
        L_0x00be:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r1
        L_0x00c3:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbul r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbul) r13
        L_0x00c7:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r4 = r7.zba
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbb(r4)
            r13.zbg(r4)
            if (r1 >= r5) goto L_0x00de
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r6 = r7.zba
            if (r2 == r6) goto L_0x00c7
        L_0x00de:
            return r1
        L_0x00df:
            if (r6 != r14) goto L_0x00e6
            int r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbf(r3, r4, r13, r7)
            goto L_0x00f7
        L_0x00e6:
            if (r6 != 0) goto L_0x0435
            r2 = r21
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r13
            r7 = r30
            int r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbl(r2, r3, r4, r5, r6, r7)
        L_0x00f7:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuo r3 = r0.zbA(r9)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r4 = r0.zbn
            int r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zba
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
            boolean r10 = r3.zba(r9)
            if (r10 == 0) goto L_0x012a
            if (r14 == r7) goto L_0x0127
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r13.set(r7, r9)
        L_0x0127:
            int r7 = r7 + 1
            goto L_0x012e
        L_0x012a:
            java.lang.Object r6 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbB(r1, r8, r9, r6, r4)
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
            boolean r9 = r3.zba(r7)
            if (r9 != 0) goto L_0x013f
            java.lang.Object r6 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbB(r1, r8, r7, r6, r4)
            r5.remove()
            goto L_0x013f
        L_0x015d:
            r1 = r2
            goto L_0x0436
        L_0x0160:
            if (r6 != r14) goto L_0x0435
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r4 = r7.zba
            if (r4 < 0) goto L_0x01a8
            int r6 = r3.length
            int r6 = r6 - r1
            if (r4 > r6) goto L_0x01a3
            if (r4 != 0) goto L_0x0176
        L_0x0170:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth.zbb
            r13.add(r4)
            goto L_0x017e
        L_0x0176:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r6 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth.zbl(r3, r1, r4)
            r13.add(r6)
            int r1 = r1 + r4
        L_0x017e:
            if (r1 >= r5) goto L_0x01a2
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r6 = r7.zba
            if (r2 == r6) goto L_0x0189
            goto L_0x01a2
        L_0x0189:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r4 = r7.zba
            if (r4 < 0) goto L_0x019d
            int r6 = r3.length
            int r6 = r6 - r1
            if (r4 > r6) goto L_0x0198
            if (r4 != 0) goto L_0x0176
            goto L_0x0170
        L_0x0198:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r1
        L_0x019d:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbd()
            throw r1
        L_0x01a2:
            return r1
        L_0x01a3:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r1
        L_0x01a8:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbd()
            throw r1
        L_0x01ad:
            if (r6 != r14) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r1 = r0.zbB(r9)
            r22 = r1
            r23 = r21
            r24 = r18
            r25 = r19
            r26 = r20
            r27 = r13
            r28 = r30
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbe(r22, r23, r24, r25, r26, r27, r28)
            return r1
        L_0x01c6:
            if (r6 != r14) goto L_0x0435
            r8 = 536870912(0x20000000, double:2.652494739E-315)
            long r8 = r25 & r8
            int r1 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            java.lang.String r6 = ""
            if (r1 != 0) goto L_0x0213
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r4 = r7.zba
            if (r4 < 0) goto L_0x020e
            if (r4 != 0) goto L_0x01e1
        L_0x01dd:
            r13.add(r6)
            goto L_0x01ec
        L_0x01e1:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuu.zbb
            r8.<init>(r3, r1, r4, r9)
        L_0x01e8:
            r13.add(r8)
            int r1 = r1 + r4
        L_0x01ec:
            if (r1 >= r5) goto L_0x0436
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r8 = r7.zba
            if (r2 != r8) goto L_0x0436
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r4 = r7.zba
            if (r4 < 0) goto L_0x0209
            if (r4 != 0) goto L_0x0201
            goto L_0x01dd
        L_0x0201:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuu.zbb
            r8.<init>(r3, r1, r4, r9)
            goto L_0x01e8
        L_0x0209:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbd()
            throw r1
        L_0x020e:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbd()
            throw r1
        L_0x0213:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r4 = r7.zba
            if (r4 < 0) goto L_0x0268
            if (r4 != 0) goto L_0x0221
        L_0x021d:
            r13.add(r6)
            goto L_0x0234
        L_0x0221:
            int r8 = r1 + r4
            boolean r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxp.zbe(r3, r1, r8)
            if (r9 == 0) goto L_0x0263
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuu.zbb
            r9.<init>(r3, r1, r4, r10)
        L_0x0230:
            r13.add(r9)
            r1 = r8
        L_0x0234:
            if (r1 >= r5) goto L_0x0436
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r8 = r7.zba
            if (r2 != r8) goto L_0x0436
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r4 = r7.zba
            if (r4 < 0) goto L_0x025e
            if (r4 != 0) goto L_0x0249
            goto L_0x021d
        L_0x0249:
            int r8 = r1 + r4
            boolean r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxp.zbe(r3, r1, r8)
            if (r9 == 0) goto L_0x0259
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuu.zbb
            r9.<init>(r3, r1, r4, r10)
            goto L_0x0230
        L_0x0259:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbc()
            throw r1
        L_0x025e:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbd()
            throw r1
        L_0x0263:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbc()
            throw r1
        L_0x0268:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbd()
            throw r1
        L_0x026d:
            if (r6 != r14) goto L_0x0294
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsv r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsv) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r2 = r7.zba
            int r2 = r2 + r1
        L_0x0278:
            if (r1 >= r2) goto L_0x028b
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r3, r1, r7)
            long r4 = r7.zbb
            int r4 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r4 == 0) goto L_0x0286
            r4 = r15
            goto L_0x0287
        L_0x0286:
            r4 = 0
        L_0x0287:
            r13.zbe(r4)
            goto L_0x0278
        L_0x028b:
            if (r1 != r2) goto L_0x028f
            goto L_0x0436
        L_0x028f:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r1
        L_0x0294:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsv r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsv) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r3, r4, r7)
            long r8 = r7.zbb
            int r4 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r4 == 0) goto L_0x02a4
        L_0x02a2:
            r4 = r15
            goto L_0x02a5
        L_0x02a4:
            r4 = 0
        L_0x02a5:
            r13.zbe(r4)
            if (r1 >= r5) goto L_0x02be
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r6 = r7.zba
            if (r2 == r6) goto L_0x02b3
            goto L_0x02be
        L_0x02b3:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r3, r4, r7)
            long r8 = r7.zbb
            int r4 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r4 == 0) goto L_0x02a4
            goto L_0x02a2
        L_0x02be:
            return r1
        L_0x02bf:
            if (r6 != r14) goto L_0x02df
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbul r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbul) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r2 = r7.zba
            int r2 = r2 + r1
        L_0x02ca:
            if (r1 >= r2) goto L_0x02d6
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r3, r1)
            r13.zbg(r4)
            int r1 = r1 + 4
            goto L_0x02ca
        L_0x02d6:
            if (r1 != r2) goto L_0x02da
            goto L_0x0436
        L_0x02da:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r1
        L_0x02df:
            if (r6 != r10) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbul r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbul) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r18, r19)
        L_0x02e7:
            r13.zbg(r1)
            int r1 = r4 + 4
            if (r1 >= r5) goto L_0x02fc
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r6 = r7.zba
            if (r2 == r6) goto L_0x02f7
            goto L_0x02fc
        L_0x02f7:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r3, r4)
            goto L_0x02e7
        L_0x02fc:
            return r1
        L_0x02fd:
            if (r6 != r14) goto L_0x031d
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r2 = r7.zba
            int r2 = r2 + r1
        L_0x0308:
            if (r1 >= r2) goto L_0x0314
            long r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r3, r1)
            r13.zbg(r4)
            int r1 = r1 + 8
            goto L_0x0308
        L_0x0314:
            if (r1 != r2) goto L_0x0318
            goto L_0x0436
        L_0x0318:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r1
        L_0x031d:
            if (r6 != r15) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl) r13
            long r8 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r18, r19)
        L_0x0325:
            r13.zbg(r8)
            int r1 = r4 + 8
            if (r1 >= r5) goto L_0x033a
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r6 = r7.zba
            if (r2 == r6) goto L_0x0335
            goto L_0x033a
        L_0x0335:
            long r8 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r3, r4)
            goto L_0x0325
        L_0x033a:
            return r1
        L_0x033b:
            if (r6 != r14) goto L_0x0343
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbf(r3, r4, r13, r7)
            goto L_0x0436
        L_0x0343:
            if (r6 != 0) goto L_0x0435
            r22 = r18
            r23 = r19
            r24 = r20
            r25 = r13
            r26 = r30
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbl(r21, r22, r23, r24, r25, r26)
            return r1
        L_0x0354:
            if (r6 != r14) goto L_0x0374
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r2 = r7.zba
            int r2 = r2 + r1
        L_0x035f:
            if (r1 >= r2) goto L_0x036b
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r3, r1, r7)
            long r4 = r7.zbb
            r13.zbg(r4)
            goto L_0x035f
        L_0x036b:
            if (r1 != r2) goto L_0x036f
            goto L_0x0436
        L_0x036f:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r1
        L_0x0374:
            if (r6 != 0) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvl) r13
        L_0x0378:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r3, r4, r7)
            long r8 = r7.zbb
            r13.zbg(r8)
            if (r1 >= r5) goto L_0x038b
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r6 = r7.zba
            if (r2 == r6) goto L_0x0378
        L_0x038b:
            return r1
        L_0x038c:
            if (r6 != r14) goto L_0x03b0
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbub r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbub) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r2 = r7.zba
            int r2 = r2 + r1
        L_0x0397:
            if (r1 >= r2) goto L_0x03a7
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r3, r1)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r13.zbf(r4)
            int r1 = r1 + 4
            goto L_0x0397
        L_0x03a7:
            if (r1 != r2) goto L_0x03ab
            goto L_0x0436
        L_0x03ab:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r1
        L_0x03b0:
            if (r6 != r10) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbub r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbub) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r18, r19)
        L_0x03b8:
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r13.zbf(r1)
            int r1 = r4 + 4
            if (r1 >= r5) goto L_0x03d1
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r6 = r7.zba
            if (r2 == r6) goto L_0x03cc
            goto L_0x03d1
        L_0x03cc:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r3, r4)
            goto L_0x03b8
        L_0x03d1:
            return r1
        L_0x03d2:
            if (r6 != r14) goto L_0x03f5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtr r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtr) r13
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r2 = r7.zba
            int r2 = r2 + r1
        L_0x03dd:
            if (r1 >= r2) goto L_0x03ed
            long r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r3, r1)
            double r4 = java.lang.Double.longBitsToDouble(r4)
            r13.zbe(r4)
            int r1 = r1 + 8
            goto L_0x03dd
        L_0x03ed:
            if (r1 != r2) goto L_0x03f0
            goto L_0x0436
        L_0x03f0:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r1
        L_0x03f5:
            if (r6 != r15) goto L_0x0435
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtr r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtr) r13
            long r8 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r18, r19)
        L_0x03fd:
            double r8 = java.lang.Double.longBitsToDouble(r8)
            r13.zbe(r8)
            int r1 = r4 + 8
            if (r1 >= r5) goto L_0x0416
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r1, r7)
            int r6 = r7.zba
            if (r2 == r6) goto L_0x0411
            goto L_0x0416
        L_0x0411:
            long r8 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r3, r4)
            goto L_0x03fd
        L_0x0416:
            return r1
        L_0x0417:
            if (r4 >= r5) goto L_0x0434
            int r8 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r3, r4, r7)
            int r9 = r7.zba
            if (r2 == r9) goto L_0x0422
            goto L_0x0434
        L_0x0422:
            r22 = r1
            r23 = r18
            r24 = r8
            r25 = r20
            r26 = r6
            r27 = r30
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbc(r22, r23, r24, r25, r26, r27)
            goto L_0x0058
        L_0x0434:
            return r4
        L_0x0435:
            r1 = r4
        L_0x0436:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbs(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst):int");
    }

    private final int zbt(int i10) {
        if (i10 < this.zbe || i10 > this.zbf) {
            return -1;
        }
        return zbw(i10, 0);
    }

    private final int zbu(int i10, int i11) {
        if (i10 < this.zbe || i10 > this.zbf) {
            return -1;
        }
        return zbw(i10, i11);
    }

    private final int zbv(int i10) {
        return this.zbc[i10 + 2];
    }

    private final int zbw(int i10, int i11) {
        int length = (this.zbc.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.zbc[i13];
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

    private static int zbx(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int zby(int i10) {
        return this.zbc[i10 + 1];
    }

    private static long zbz(Object obj, long j10) {
        return ((Long) zbxk.zbf(obj, j10)).longValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x026c, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbv(r6, (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx) com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7), zbB(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0285, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r6 << 3) + com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB((r7 + r7) ^ (r7 >> 63));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x02a1, code lost:
        r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r6 << 3);
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA((r4 >> 31) ^ (r4 + r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x02d4, code lost:
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x02e2, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x02e6, code lost:
        r5 = r6 << 3;
        r6 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbb;
        r4 = ((com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r4).zbd();
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r5) + (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4) + r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0302, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbn(r6, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7), zbB(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x031c, code lost:
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) != false) goto L_0x02e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x031f, code lost:
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbz((java.lang.String) r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x032e, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r6 << 3) + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x034c, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0350, code lost:
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbw(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0356, code lost:
        r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0368, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x036c, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(r4);
        r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r6 << 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0376, code lost:
        r3 = r3 + (r5 + r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x037f, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r6 << 3) + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x038f, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r6 << 3) + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0399, code lost:
        r2 = r2 + 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x009b, code lost:
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) != false) goto L_0x02e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00bd, code lost:
        r4 = zbp(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d0, code lost:
        r4 = zbz(r12, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01c1, code lost:
        r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r6 << 3) + com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0263, code lost:
        r3 = r3 + r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zba(java.lang.Object r12) {
        /*
            r11 = this;
            boolean r0 = r11.zbi
            if (r0 == 0) goto L_0x03a9
            sun.misc.Unsafe r0 = zbb
            r1 = 0
            r2 = r1
            r3 = r2
        L_0x0009:
            int[] r4 = r11.zbc
            int r4 = r4.length
            if (r2 >= r4) goto L_0x039d
            int r4 = r11.zby(r2)
            int r5 = zbx(r4)
            int[] r6 = r11.zbc
            r6 = r6[r2]
            r7 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r7
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbua r7 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbua.DOUBLE_LIST_PACKED
            int r7 = r7.zba()
            if (r5 < r7) goto L_0x0034
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbua r7 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbua.SINT64_LIST_PACKED
            int r7 = r7.zba()
            if (r5 > r7) goto L_0x0034
            int[] r7 = r11.zbc
            int r8 = r2 + 2
            r7 = r7[r8]
        L_0x0034:
            long r7 = (long) r4
            r4 = 63
            switch(r5) {
                case 0: goto L_0x0389;
                case 1: goto L_0x0379;
                case 2: goto L_0x0362;
                case 3: goto L_0x035b;
                case 4: goto L_0x0346;
                case 5: goto L_0x033f;
                case 6: goto L_0x0338;
                case 7: goto L_0x0328;
                case 8: goto L_0x0310;
                case 9: goto L_0x02fc;
                case 10: goto L_0x02dc;
                case 11: goto L_0x02ca;
                case 12: goto L_0x02c2;
                case 13: goto L_0x02ba;
                case 14: goto L_0x02b2;
                case 15: goto L_0x0297;
                case 16: goto L_0x027b;
                case 17: goto L_0x0266;
                case 18: goto L_0x0259;
                case 19: goto L_0x024e;
                case 20: goto L_0x0243;
                case 21: goto L_0x0238;
                case 22: goto L_0x022d;
                case 23: goto L_0x0259;
                case 24: goto L_0x024e;
                case 25: goto L_0x0222;
                case 26: goto L_0x0217;
                case 27: goto L_0x0208;
                case 28: goto L_0x01fd;
                case 29: goto L_0x01f2;
                case 30: goto L_0x01e6;
                case 31: goto L_0x024e;
                case 32: goto L_0x0259;
                case 33: goto L_0x01da;
                case 34: goto L_0x01ce;
                case 35: goto L_0x01b5;
                case 36: goto L_0x01a8;
                case 37: goto L_0x019b;
                case 38: goto L_0x018e;
                case 39: goto L_0x0181;
                case 40: goto L_0x0174;
                case 41: goto L_0x0167;
                case 42: goto L_0x0158;
                case 43: goto L_0x014a;
                case 44: goto L_0x013c;
                case 45: goto L_0x012e;
                case 46: goto L_0x0120;
                case 47: goto L_0x0112;
                case 48: goto L_0x0104;
                case 49: goto L_0x00f4;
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
            goto L_0x0399
        L_0x003c:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x026c
        L_0x0044:
            boolean r5 = r11.zbT(r12, r6, r2)
            if (r5 == 0) goto L_0x0399
            long r7 = zbz(r12, r7)
            goto L_0x0285
        L_0x0050:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            int r4 = zbp(r12, r7)
            goto L_0x02a1
        L_0x005c:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x038f
        L_0x0064:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x037f
        L_0x006c:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x00bd
        L_0x0073:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            int r4 = zbp(r12, r7)
            goto L_0x02d4
        L_0x007f:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x02e2
        L_0x0087:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x0302
        L_0x008f:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            boolean r5 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth
            if (r5 == 0) goto L_0x031f
            goto L_0x031e
        L_0x009f:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x032e
        L_0x00a7:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x037f
        L_0x00af:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x038f
        L_0x00b7:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
        L_0x00bd:
            int r4 = zbp(r12, r7)
            goto L_0x0350
        L_0x00c3:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x00d0
        L_0x00ca:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
        L_0x00d0:
            long r4 = zbz(r12, r7)
            goto L_0x036c
        L_0x00d6:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x037f
        L_0x00de:
            boolean r4 = r11.zbT(r12, r6, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x038f
        L_0x00e6:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.lang.Object r5 = r11.zbC(r2)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvs.zba(r6, r4, r5)
            goto L_0x0263
        L_0x00f4:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r5 = r11.zbB(r2)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbi(r6, r4, r5)
            goto L_0x0263
        L_0x0104:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbs(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x0112:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbq(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x0120:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbh(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x012e:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbf(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x013c:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbd(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x014a:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbv(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x0158:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zba
            int r4 = r4.size()
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x0167:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbf(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x0174:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbh(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x0181:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbk(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x018e:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbx(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x019b:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbm(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x01a8:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbf(r4)
            if (r4 <= 0) goto L_0x0399
            goto L_0x01c1
        L_0x01b5:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbh(r4)
            if (r4 <= 0) goto L_0x0399
        L_0x01c1:
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            int r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r5)
            int r5 = r5 + r6
            goto L_0x0376
        L_0x01ce:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbr(r6, r4, r1)
            goto L_0x0263
        L_0x01da:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbp(r6, r4, r1)
            goto L_0x0263
        L_0x01e6:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbc(r6, r4, r1)
            goto L_0x0263
        L_0x01f2:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbu(r6, r4, r1)
            goto L_0x0263
        L_0x01fd:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbb(r6, r4)
            goto L_0x0263
        L_0x0208:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r5 = r11.zbB(r2)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbo(r6, r4, r5)
            goto L_0x0263
        L_0x0217:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbt(r6, r4)
            goto L_0x0263
        L_0x0222:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zba(r6, r4, r1)
            goto L_0x0263
        L_0x022d:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbj(r6, r4, r1)
            goto L_0x0263
        L_0x0238:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbw(r6, r4, r1)
            goto L_0x0263
        L_0x0243:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbl(r6, r4, r1)
            goto L_0x0263
        L_0x024e:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbe(r6, r4, r1)
            goto L_0x0263
        L_0x0259:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbg(r6, r4, r1)
        L_0x0263:
            int r3 = r3 + r4
            goto L_0x0399
        L_0x0266:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
        L_0x026c:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r4 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx) r4
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r5 = r11.zbB(r2)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbv(r6, r4, r5)
            goto L_0x0263
        L_0x027b:
            boolean r5 = r11.zbP(r12, r2)
            if (r5 == 0) goto L_0x0399
            long r7 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r12, r7)
        L_0x0285:
            int r5 = r6 << 3
            long r9 = r7 + r7
            long r6 = r7 >> r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r5)
            long r5 = r9 ^ r6
            int r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(r5)
            int r4 = r4 + r5
            goto L_0x0263
        L_0x0297:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r12, r7)
        L_0x02a1:
            int r5 = r6 << 3
            int r6 = r4 + r4
            int r4 = r4 >> 31
            int r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r5)
            r4 = r4 ^ r6
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            goto L_0x0376
        L_0x02b2:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x038f
        L_0x02ba:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x037f
        L_0x02c2:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x034c
        L_0x02ca:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r12, r7)
        L_0x02d4:
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            goto L_0x0356
        L_0x02dc:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
        L_0x02e2:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
        L_0x02e6:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r4 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r4
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbb
            int r4 = r4.zbd()
            int r6 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            int r6 = r6 + r4
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r5)
            int r4 = r4 + r6
            goto L_0x0263
        L_0x02fc:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
        L_0x0302:
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r5 = r11.zbB(r2)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbn(r6, r4, r5)
            goto L_0x0263
        L_0x0310:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r12, r7)
            boolean r5 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth
            if (r5 == 0) goto L_0x031f
        L_0x031e:
            goto L_0x02e6
        L_0x031f:
            java.lang.String r4 = (java.lang.String) r4
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbz(r4)
            goto L_0x0356
        L_0x0328:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
        L_0x032e:
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            int r4 = r4 + 1
            goto L_0x0263
        L_0x0338:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x037f
        L_0x033f:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x038f
        L_0x0346:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
        L_0x034c:
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r12, r7)
        L_0x0350:
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbw(r4)
        L_0x0356:
            int r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r5)
            goto L_0x0376
        L_0x035b:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
            goto L_0x0368
        L_0x0362:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
        L_0x0368:
            long r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r12, r7)
        L_0x036c:
            int r6 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(r4)
            int r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r6)
        L_0x0376:
            int r5 = r5 + r4
            int r3 = r3 + r5
            goto L_0x0399
        L_0x0379:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
        L_0x037f:
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            int r4 = r4 + 4
            goto L_0x0263
        L_0x0389:
            boolean r4 = r11.zbP(r12, r2)
            if (r4 == 0) goto L_0x0399
        L_0x038f:
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            int r4 = r4 + 8
            goto L_0x0263
        L_0x0399:
            int r2 = r2 + 3
            goto L_0x0009
        L_0x039d:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r0 = r11.zbn
            java.lang.Object r12 = r0.zbd(r12)
            int r12 = r0.zba(r12)
            int r3 = r3 + r12
            goto L_0x03ad
        L_0x03a9:
            int r3 = r11.zbo(r12)
        L_0x03ad:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zba(java.lang.Object):int");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0062, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5);
        r2 = r2 * 53;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0094, code lost:
        r2 = r2 * 53;
        r3 = zbp(r10, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a9, code lost:
        r2 = r2 * 53;
        r3 = zbz(r10, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00cf, code lost:
        if (r3 != null) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d2, code lost:
        r2 = r2 * 53;
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5);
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
        r3 = ((java.lang.String) com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)).hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00fe, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuu.zba(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0117, code lost:
        r3 = java.lang.Float.floatToIntBits(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0122, code lost:
        r3 = java.lang.Double.doubleToLongBits(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0126, code lost:
        r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuu.zbd;
        r3 = (int) (r3 ^ (r3 >>> 32));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x012c, code lost:
        r2 = r2 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x012d, code lost:
        r1 = r1 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zbb(java.lang.Object r10) {
        /*
            r9 = this;
            int[] r0 = r9.zbc
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L_0x0005:
            if (r1 >= r0) goto L_0x0131
            int r3 = r9.zby(r1)
            int[] r4 = r9.zbc
            r4 = r4[r1]
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r3
            int r3 = zbx(r3)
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
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x0062
        L_0x0028:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00a9
        L_0x0030:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x004c
        L_0x0037:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00a9
        L_0x003f:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x004c
        L_0x0046:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
        L_0x004c:
            goto L_0x0094
        L_0x004d:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x0094
        L_0x0054:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00d2
        L_0x005c:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
        L_0x0062:
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
            int r2 = r2 * 53
            goto L_0x00d8
        L_0x006a:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00eb
        L_0x0072:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            int r2 = r2 * 53
            boolean r3 = zbU(r10, r5)
            goto L_0x00fe
        L_0x0080:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x0094
        L_0x0087:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00a9
        L_0x008e:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
        L_0x0094:
            int r2 = r2 * 53
            int r3 = zbp(r10, r5)
            goto L_0x012c
        L_0x009c:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            goto L_0x00a9
        L_0x00a3:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
        L_0x00a9:
            int r2 = r2 * 53
            long r3 = zbz(r10, r5)
            goto L_0x0126
        L_0x00b1:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            int r2 = r2 * 53
            float r3 = zbn(r10, r5)
            goto L_0x0117
        L_0x00be:
            boolean r3 = r9.zbT(r10, r4, r1)
            if (r3 == 0) goto L_0x012d
            int r2 = r2 * 53
            double r3 = zbm(r10, r5)
            goto L_0x0122
        L_0x00cb:
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
            if (r3 == 0) goto L_0x00e7
            goto L_0x00e3
        L_0x00d2:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
        L_0x00d8:
            int r3 = r3.hashCode()
            goto L_0x012c
        L_0x00dd:
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
            if (r3 == 0) goto L_0x00e7
        L_0x00e3:
            int r7 = r3.hashCode()
        L_0x00e7:
            int r2 = r2 * 53
            int r2 = r2 + r7
            goto L_0x012d
        L_0x00eb:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x012c
        L_0x00f8:
            int r2 = r2 * 53
            boolean r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbw(r10, r5)
        L_0x00fe:
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuu.zba(r3)
            goto L_0x012c
        L_0x0103:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r10, r5)
            goto L_0x012c
        L_0x010a:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r10, r5)
            goto L_0x0126
        L_0x0111:
            int r2 = r2 * 53
            float r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbb(r10, r5)
        L_0x0117:
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x012c
        L_0x011c:
            int r2 = r2 * 53
            double r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zba(r10, r5)
        L_0x0122:
            long r3 = java.lang.Double.doubleToLongBits(r3)
        L_0x0126:
            byte[] r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuu.zbd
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
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r0 = r9.zbn
            java.lang.Object r0 = r0.zbd(r10)
            int r0 = r0.hashCode()
            int r2 = r2 + r0
            boolean r0 = r9.zbh
            if (r0 == 0) goto L_0x0151
            int r2 = r2 * 53
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r0 = r9.zbo
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz r10 = r0.zbb(r10)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r10 = r10.zba
            int r10 = r10.hashCode()
            int r2 = r2 + r10
        L_0x0151:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbb(java.lang.Object):int");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0321, code lost:
        if (r1 != r0) goto L_0x0323;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x033f, code lost:
        r8 = r37;
        r0 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0368, code lost:
        if (r1 != r0) goto L_0x0323;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x038a, code lost:
        if (r1 != r0) goto L_0x0323;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x047e, code lost:
        r3 = r11.zbc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x04b4, code lost:
        r16 = java.lang.Integer.valueOf(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x04c1, code lost:
        r16 = java.lang.Long.valueOf(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x04d4, code lost:
        r0 = r0 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x04e5, code lost:
        r0 = r0 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x04e7, code lost:
        r3 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x04e9, code lost:
        r2.zbj(r1.zbd, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x013e, code lost:
        r15 = r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0150, code lost:
        r11.putObject(r0, r5, r10.zbc);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x017a, code lost:
        r5 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01b5, code lost:
        r5 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01fe, code lost:
        r11.putInt(r0, r5, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0242, code lost:
        r1 = r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0245, code lost:
        r5 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0246, code lost:
        r17 = r7;
        r35 = r24;
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0265, code lost:
        r5 = r8 | r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0267, code lost:
        r14 = r36;
        r4 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x026a, code lost:
        r3 = r12;
        r2 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x026d, code lost:
        r6 = r26;
        r8 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0270, code lost:
        r12 = r37;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0274, code lost:
        r5 = r3;
        r17 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0277, code lost:
        r35 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0279, code lost:
        r25 = r4;
        r0 = r5;
        r22 = r8;
        r29 = r11;
        r18 = r12;
        r9 = r17;
        r21 = -1;
        r8 = r37;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zbc(java.lang.Object r33, byte[] r34, int r35, int r36, int r37, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst r38) throws java.io.IOException {
        /*
            r32 = this;
            r15 = r32
            r0 = r33
            r13 = r34
            r14 = r36
            r12 = r37
            r10 = r38
            zbG(r33)
            sun.misc.Unsafe r11 = zbb
            r8 = -1
            r1 = r35
            r2 = r8
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 1048575(0xfffff, float:1.469367E-39)
        L_0x001b:
            r16 = 0
            if (r1 >= r14) goto L_0x052a
            int r4 = r1 + 1
            byte r1 = r13[r1]
            if (r1 >= 0) goto L_0x002c
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbk(r1, r13, r4, r10)
            int r4 = r10.zba
            goto L_0x0031
        L_0x002c:
            r30 = r4
            r4 = r1
            r1 = r30
        L_0x0031:
            int r7 = r4 >>> 3
            r9 = 3
            if (r7 <= r2) goto L_0x003c
            int r3 = r3 / r9
            int r2 = r15.zbu(r7, r3)
            goto L_0x0040
        L_0x003c:
            int r2 = r15.zbt(r7)
        L_0x0040:
            r3 = r2
            r19 = 0
            if (r3 != r8) goto L_0x0058
            r0 = r1
            r9 = r4
            r22 = r5
            r26 = r6
            r35 = r7
            r21 = r8
            r29 = r11
            r8 = r12
            r18 = 0
            r25 = 1
            goto L_0x038d
        L_0x0058:
            r8 = r4 & 7
            int[] r9 = r15.zbc
            int r22 = r3 + 1
            r2 = r9[r22]
            int r12 = zbx(r2)
            r17 = r4
            r14 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r2 & r14
            long r14 = (long) r4
            r4 = 17
            r24 = r7
            if (r12 > r4) goto L_0x028a
            int r4 = r3 + 2
            r4 = r9[r4]
            int r9 = r4 >>> 20
            r23 = 1
            int r9 = r23 << r9
            r7 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r7
            r22 = r8
            if (r4 == r6) goto L_0x0093
            if (r6 == r7) goto L_0x008a
            long r7 = (long) r6
            r11.putInt(r0, r7, r5)
        L_0x008a:
            long r5 = (long) r4
            int r5 = r11.getInt(r0, r5)
            r26 = r4
            r8 = r5
            goto L_0x0096
        L_0x0093:
            r8 = r5
            r26 = r6
        L_0x0096:
            r4 = 5
            switch(r12) {
                case 0: goto L_0x024c;
                case 1: goto L_0x022c;
                case 2: goto L_0x0203;
                case 3: goto L_0x0203;
                case 4: goto L_0x01ed;
                case 5: goto L_0x01cc;
                case 6: goto L_0x01b8;
                case 7: goto L_0x0198;
                case 8: goto L_0x017d;
                case 9: goto L_0x0157;
                case 10: goto L_0x0141;
                case 11: goto L_0x01ed;
                case 12: goto L_0x0110;
                case 13: goto L_0x01b8;
                case 14: goto L_0x01cc;
                case 15: goto L_0x00f8;
                case 16: goto L_0x00d1;
                default: goto L_0x009a;
            }
        L_0x009a:
            r4 = 1
            r15 = r32
            r12 = r3
            r7 = r17
            r14 = r22
            r3 = r1
            r1 = 3
            if (r14 != r1) goto L_0x0274
            java.lang.Object r14 = r15.zbD(r0, r12)
            int r1 = r24 << 3
            r6 = r1 | 4
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r2 = r15.zbB(r12)
            r1 = r14
            r5 = r3
            r3 = r34
            r4 = r5
            r5 = r36
            r17 = r7
            r35 = r24
            r7 = r38
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbn(r1, r2, r3, r4, r5, r6, r7)
            r15.zbL(r0, r12, r14)
            r5 = r8 | r9
            r2 = r35
            r14 = r36
            r3 = r12
            r4 = r17
            goto L_0x026d
        L_0x00d1:
            if (r22 != 0) goto L_0x00f1
            int r7 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r13, r1, r10)
            long r1 = r10.zbb
            long r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbc(r1)
            r1 = r11
            r2 = r33
            r12 = r3
            r35 = r7
            r7 = r17
            r3 = r14
            r1.putLong(r2, r3, r5)
            r5 = r8 | r9
            r15 = r32
            r1 = r35
            goto L_0x0267
        L_0x00f1:
            r12 = r3
            r4 = 1
            r15 = r32
            r5 = r1
            goto L_0x0277
        L_0x00f8:
            r12 = r3
            r7 = r17
            if (r22 != 0) goto L_0x013e
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r13, r1, r10)
            int r2 = r10.zba
            int r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbb(r2)
            r11.putInt(r0, r14, r2)
            r5 = r8 | r9
            r15 = r32
            goto L_0x0267
        L_0x0110:
            r12 = r3
            r7 = r17
            if (r22 != 0) goto L_0x013e
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r13, r1, r10)
            int r2 = r10.zba
            r5 = r14
            r15 = r32
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuo r3 = r15.zbA(r12)
            if (r3 == 0) goto L_0x01fe
            boolean r3 = r3.zba(r2)
            if (r3 == 0) goto L_0x012c
            goto L_0x01fe
        L_0x012c:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxb r3 = zbd(r33)
            long r4 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            r3.zbj(r7, r2)
            r14 = r36
            r4 = r7
            r5 = r8
            goto L_0x026a
        L_0x013e:
            r15 = r32
            goto L_0x017a
        L_0x0141:
            r12 = r3
            r5 = r14
            r7 = r17
            r14 = r22
            r2 = 2
            r15 = r32
            if (r14 != r2) goto L_0x017a
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zba(r13, r1, r10)
        L_0x0150:
            java.lang.Object r2 = r10.zbc
            r11.putObject(r0, r5, r2)
            goto L_0x0265
        L_0x0157:
            r15 = r32
            r12 = r3
            r7 = r17
            r14 = r22
            r2 = 2
            if (r14 != r2) goto L_0x017a
            java.lang.Object r14 = r15.zbD(r0, r12)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r2 = r15.zbB(r12)
            r4 = r1
            r1 = r14
            r3 = r34
            r5 = r36
            r6 = r38
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbo(r1, r2, r3, r4, r5, r6)
            r15.zbL(r0, r12, r14)
            goto L_0x0265
        L_0x017a:
            r5 = r1
            goto L_0x0246
        L_0x017d:
            r4 = r1
            r12 = r3
            r5 = r14
            r7 = r17
            r14 = r22
            r1 = 2
            r15 = r32
            if (r14 != r1) goto L_0x01b5
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            r1 = r1 & r2
            if (r1 != 0) goto L_0x0193
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbg(r13, r4, r10)
            goto L_0x0150
        L_0x0193:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbh(r13, r4, r10)
            goto L_0x0150
        L_0x0198:
            r4 = r1
            r12 = r3
            r5 = r14
            r7 = r17
            r14 = r22
            r15 = r32
            if (r14 != 0) goto L_0x01b5
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r13, r4, r10)
            long r2 = r10.zbb
            int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r2 == 0) goto L_0x01af
            r2 = 1
            goto L_0x01b0
        L_0x01af:
            r2 = 0
        L_0x01b0:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbm(r0, r5, r2)
            goto L_0x0265
        L_0x01b5:
            r5 = r4
            goto L_0x0246
        L_0x01b8:
            r12 = r3
            r5 = r14
            r7 = r17
            r14 = r22
            r15 = r32
            r3 = r1
            if (r14 != r4) goto L_0x0245
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r13, r3)
            r11.putInt(r0, r5, r1)
            goto L_0x0242
        L_0x01cc:
            r12 = r3
            r5 = r14
            r7 = r17
            r14 = r22
            r15 = r32
            r3 = r1
            r1 = 1
            if (r14 != r1) goto L_0x01ea
            long r16 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r13, r3)
            r1 = r11
            r2 = r33
            r14 = r3
            r3 = r5
            r5 = r16
            r1.putLong(r2, r3, r5)
            int r1 = r14 + 8
            goto L_0x0265
        L_0x01ea:
            r4 = r1
            goto L_0x0274
        L_0x01ed:
            r12 = r3
            r5 = r14
            r7 = r17
            r14 = r22
            r15 = r32
            r3 = r1
            if (r14 != 0) goto L_0x0245
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r13, r3, r10)
            int r2 = r10.zba
        L_0x01fe:
            r11.putInt(r0, r5, r2)
            goto L_0x0265
        L_0x0203:
            r12 = r3
            r5 = r14
            r7 = r17
            r14 = r22
            r15 = r32
            r3 = r1
            if (r14 != 0) goto L_0x0245
            int r14 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r13, r3, r10)
            long r3 = r10.zbb
            r1 = r11
            r2 = r33
            r16 = r3
            r3 = r5
            r5 = r16
            r1.putLong(r2, r3, r5)
            r5 = r8 | r9
            r4 = r7
            r3 = r12
            r1 = r14
            r2 = r24
            r6 = r26
            r8 = -1
            r14 = r36
            goto L_0x0270
        L_0x022c:
            r12 = r3
            r5 = r14
            r7 = r17
            r14 = r22
            r15 = r32
            r3 = r1
            if (r14 != r4) goto L_0x0245
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r13, r3)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbp(r0, r5, r1)
        L_0x0242:
            int r1 = r3 + 4
            goto L_0x0265
        L_0x0245:
            r5 = r3
        L_0x0246:
            r17 = r7
            r35 = r24
            r4 = 1
            goto L_0x0279
        L_0x024c:
            r4 = 1
            r12 = r3
            r5 = r14
            r7 = r17
            r14 = r22
            r15 = r32
            r3 = r1
            if (r14 != r4) goto L_0x0274
            long r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r13, r3)
            double r1 = java.lang.Double.longBitsToDouble(r1)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbo(r0, r5, r1)
            int r1 = r3 + 8
        L_0x0265:
            r5 = r8 | r9
        L_0x0267:
            r14 = r36
            r4 = r7
        L_0x026a:
            r3 = r12
            r2 = r24
        L_0x026d:
            r6 = r26
            r8 = -1
        L_0x0270:
            r12 = r37
            goto L_0x001b
        L_0x0274:
            r5 = r3
            r17 = r7
        L_0x0277:
            r35 = r24
        L_0x0279:
            r25 = r4
            r0 = r5
            r22 = r8
            r29 = r11
            r18 = r12
            r9 = r17
            r21 = -1
            r8 = r37
            goto L_0x038d
        L_0x028a:
            r9 = r3
            r35 = r24
            r4 = 1
            r3 = r1
            r30 = r14
            r15 = r32
            r14 = r8
            r7 = r30
            r1 = 27
            if (r12 != r1) goto L_0x02f1
            r1 = 2
            if (r14 != r1) goto L_0x02e2
            java.lang.Object r1 = r11.getObject(r0, r7)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut r1 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut) r1
            boolean r2 = r1.zbc()
            if (r2 != 0) goto L_0x02ba
            int r2 = r1.size()
            if (r2 != 0) goto L_0x02b2
            r2 = 10
            goto L_0x02b3
        L_0x02b2:
            int r2 = r2 + r2
        L_0x02b3:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut r1 = r1.zbd(r2)
            r11.putObject(r0, r7, r1)
        L_0x02ba:
            r7 = r1
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r1 = r15.zbB(r9)
            r2 = r17
            r8 = r3
            r3 = r34
            r4 = r8
            r22 = r5
            r5 = r36
            r26 = r6
            r6 = r7
            r7 = r38
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbe(r1, r2, r3, r4, r5, r6, r7)
            r2 = r35
            r14 = r36
            r12 = r37
            r3 = r9
            r4 = r17
            r5 = r22
            r6 = r26
            r8 = -1
            goto L_0x001b
        L_0x02e2:
            r22 = r5
            r26 = r6
            r0 = r3
            r25 = r4
            r18 = r9
            r29 = r11
            r21 = -1
            goto L_0x036b
        L_0x02f1:
            r22 = r5
            r26 = r6
            r6 = r3
            r1 = 49
            if (r12 > r1) goto L_0x0343
            long r2 = (long) r2
            r1 = r32
            r23 = r2
            r25 = r4
            r2 = r33
            r3 = r34
            r4 = r6
            r5 = r36
            r0 = r6
            r6 = r17
            r27 = r7
            r7 = r35
            r21 = -1
            r8 = r14
            r18 = r9
            r14 = 0
            r29 = r11
            r10 = r23
            r13 = r27
            r15 = r38
            int r1 = r1.zbs(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r15)
            if (r1 == r0) goto L_0x033f
        L_0x0323:
            r15 = r32
            r0 = r33
            r13 = r34
            r2 = r35
            r14 = r36
            r12 = r37
            r10 = r38
            r4 = r17
            r3 = r18
            r8 = r21
            r5 = r22
            r6 = r26
            r11 = r29
            goto L_0x001b
        L_0x033f:
            r8 = r37
            r0 = r1
            goto L_0x036d
        L_0x0343:
            r25 = r4
            r0 = r6
            r27 = r7
            r18 = r9
            r29 = r11
            r21 = -1
            r1 = 50
            if (r12 != r1) goto L_0x0370
            r1 = 2
            if (r14 != r1) goto L_0x036b
            r1 = r32
            r2 = r33
            r3 = r34
            r4 = r0
            r5 = r36
            r6 = r18
            r7 = r27
            r9 = r38
            int r1 = r1.zbq(r2, r3, r4, r5, r6, r7, r9)
            if (r1 == r0) goto L_0x033f
            goto L_0x0323
        L_0x036b:
            r8 = r37
        L_0x036d:
            r9 = r17
            goto L_0x038d
        L_0x0370:
            r1 = r32
            r9 = r2
            r2 = r33
            r3 = r34
            r4 = r0
            r5 = r36
            r6 = r17
            r7 = r35
            r8 = r14
            r10 = r12
            r11 = r27
            r13 = r18
            r14 = r38
            int r1 = r1.zbr(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14)
            if (r1 == r0) goto L_0x033f
            goto L_0x0323
        L_0x038d:
            if (r9 != r8) goto L_0x039d
            if (r8 == 0) goto L_0x039d
            r10 = r32
            r13 = r33
            r1 = r0
            r4 = r9
            r5 = r22
            r6 = r26
            goto L_0x0533
        L_0x039d:
            r10 = r32
            boolean r1 = r10.zbh
            if (r1 == 0) goto L_0x04fc
            r11 = r38
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtu r1 = r11.zbd
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtu r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtu.zba
            if (r1 == r2) goto L_0x04f5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r2 = r10.zbg
            r12 = r35
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbui r1 = r1.zbc(r2, r12)
            if (r1 != 0) goto L_0x03cb
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxb r5 = zbd(r33)
            r1 = r9
            r2 = r34
            r3 = r0
            r4 = r36
            r6 = r38
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbi(r1, r2, r3, r4, r5, r6)
            r13 = r33
            r14 = r34
            goto L_0x0514
        L_0x03cb:
            r13 = r33
            r2 = r13
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbug r2 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbug) r2
            r2.zbf()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz r2 = r2.zbb
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuh r3 = r1.zbd
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r3 = r3.zbb
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq.ENUM
            if (r3 == r4) goto L_0x04ef
            int r3 = r3.ordinal()
            switch(r3) {
                case 0: goto L_0x04d7;
                case 1: goto L_0x04c6;
                case 2: goto L_0x04b9;
                case 3: goto L_0x04b9;
                case 4: goto L_0x04ac;
                case 5: goto L_0x04a1;
                case 6: goto L_0x0496;
                case 7: goto L_0x0482;
                case 8: goto L_0x0478;
                case 9: goto L_0x0444;
                case 10: goto L_0x0414;
                case 11: goto L_0x040c;
                case 12: goto L_0x04ac;
                case 13: goto L_0x0404;
                case 14: goto L_0x0496;
                case 15: goto L_0x04a1;
                case 16: goto L_0x03f6;
                case 17: goto L_0x03e8;
                default: goto L_0x03e4;
            }
        L_0x03e4:
            r14 = r34
            goto L_0x04e7
        L_0x03e8:
            r14 = r34
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r14, r0, r11)
            long r3 = r11.zbb
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbc(r3)
            goto L_0x04c1
        L_0x03f6:
            r14 = r34
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r14, r0, r11)
            int r3 = r11.zba
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbb(r3)
            goto L_0x04b4
        L_0x0404:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Shouldn't reach here."
            r0.<init>(r1)
            throw r0
        L_0x040c:
            r14 = r34
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zba(r14, r0, r11)
            goto L_0x047e
        L_0x0414:
            r14 = r34
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwg r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwg.zba()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r4 = r1.zbc
            java.lang.Class r4 = r4.getClass()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r3 = r3.zbb(r4)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuh r4 = r1.zbd
            java.lang.Object r4 = r2.zbf(r4)
            if (r4 != 0) goto L_0x0435
            java.lang.Object r4 = r3.zbe()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuh r1 = r1.zbd
            r2.zbj(r1, r4)
        L_0x0435:
            r1 = r4
            r2 = r3
            r3 = r34
            r4 = r0
            r5 = r36
            r6 = r38
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbo(r1, r2, r3, r4, r5, r6)
            goto L_0x0514
        L_0x0444:
            r14 = r34
            int r3 = r12 << 3
            r6 = r3 | 4
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwg r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwg.zba()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r4 = r1.zbc
            java.lang.Class r4 = r4.getClass()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r3 = r3.zbb(r4)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuh r4 = r1.zbd
            java.lang.Object r4 = r2.zbf(r4)
            if (r4 != 0) goto L_0x0469
            java.lang.Object r4 = r3.zbe()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuh r1 = r1.zbd
            r2.zbj(r1, r4)
        L_0x0469:
            r1 = r4
            r2 = r3
            r3 = r34
            r4 = r0
            r5 = r36
            r7 = r38
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbn(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x0514
        L_0x0478:
            r14 = r34
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbg(r14, r0, r11)
        L_0x047e:
            java.lang.Object r3 = r11.zbc
            goto L_0x04e9
        L_0x0482:
            r14 = r34
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r14, r0, r11)
            long r3 = r11.zbb
            int r3 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r3 == 0) goto L_0x048f
            goto L_0x0491
        L_0x048f:
            r25 = 0
        L_0x0491:
            java.lang.Boolean r16 = java.lang.Boolean.valueOf(r25)
            goto L_0x04e7
        L_0x0496:
            r14 = r34
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r14, r0)
            java.lang.Integer r16 = java.lang.Integer.valueOf(r3)
            goto L_0x04d4
        L_0x04a1:
            r14 = r34
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r14, r0)
            java.lang.Long r16 = java.lang.Long.valueOf(r3)
            goto L_0x04e5
        L_0x04ac:
            r14 = r34
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r14, r0, r11)
            int r3 = r11.zba
        L_0x04b4:
            java.lang.Integer r16 = java.lang.Integer.valueOf(r3)
            goto L_0x04e7
        L_0x04b9:
            r14 = r34
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r14, r0, r11)
            long r3 = r11.zbb
        L_0x04c1:
            java.lang.Long r16 = java.lang.Long.valueOf(r3)
            goto L_0x04e7
        L_0x04c6:
            r14 = r34
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r14, r0)
            float r3 = java.lang.Float.intBitsToFloat(r3)
            java.lang.Float r16 = java.lang.Float.valueOf(r3)
        L_0x04d4:
            int r0 = r0 + 4
            goto L_0x04e7
        L_0x04d7:
            r14 = r34
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r14, r0)
            double r3 = java.lang.Double.longBitsToDouble(r3)
            java.lang.Double r16 = java.lang.Double.valueOf(r3)
        L_0x04e5:
            int r0 = r0 + 8
        L_0x04e7:
            r3 = r16
        L_0x04e9:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuh r1 = r1.zbd
            r2.zbj(r1, r3)
            goto L_0x0514
        L_0x04ef:
            r14 = r34
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r14, r0, r11)
            throw r16
        L_0x04f5:
            r13 = r33
            r14 = r34
            r12 = r35
            goto L_0x0504
        L_0x04fc:
            r13 = r33
            r14 = r34
            r12 = r35
            r11 = r38
        L_0x0504:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxb r5 = zbd(r33)
            r1 = r9
            r2 = r34
            r3 = r0
            r4 = r36
            r6 = r38
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbi(r1, r2, r3, r4, r5, r6)
        L_0x0514:
            r1 = r0
            r4 = r9
            r15 = r10
            r10 = r11
            r2 = r12
            r0 = r13
            r13 = r14
            r3 = r18
            r5 = r22
            r6 = r26
            r11 = r29
            r14 = r36
            r12 = r8
            r8 = r21
            goto L_0x001b
        L_0x052a:
            r13 = r0
            r22 = r5
            r26 = r6
            r29 = r11
            r8 = r12
            r10 = r15
        L_0x0533:
            r0 = 1048575(0xfffff, float:1.469367E-39)
            if (r6 == r0) goto L_0x053e
            long r2 = (long) r6
            r6 = r29
            r6.putInt(r13, r2, r5)
        L_0x053e:
            int r2 = r10.zbk
            r3 = r16
        L_0x0542:
            int r5 = r10.zbl
            if (r2 >= r5) goto L_0x05d4
            int[] r5 = r10.zbj
            r5 = r5[r2]
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r6 = r10.zbn
            int[] r7 = r10.zbc
            r7 = r7[r5]
            int r9 = r10.zby(r5)
            r9 = r9 & r0
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r13, r11)
            if (r9 == 0) goto L_0x05cd
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuo r11 = r10.zbA(r5)
            if (r11 == 0) goto L_0x05cd
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr r9 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr) r9
            java.lang.Object r5 = r10.zbC(r5)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvq r5 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvq) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvp r5 = r5.zbc()
            java.util.Set r9 = r9.entrySet()
            java.util.Iterator r9 = r9.iterator()
        L_0x0576:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto L_0x05cd
            java.lang.Object r12 = r9.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r14 = r12.getValue()
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r14 = r14.intValue()
            boolean r14 = r11.zba(r14)
            if (r14 != 0) goto L_0x0576
            if (r3 != 0) goto L_0x0598
            java.lang.Object r3 = r6.zbc(r13)
        L_0x0598:
            java.lang.Object r14 = r12.getKey()
            java.lang.Object r15 = r12.getValue()
            int r14 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvq.zbb(r5, r14, r15)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r15 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth.zbb
            byte[] r15 = new byte[r14]
            r0 = 0
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp r14 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbC(r15, r0, r14)
            java.lang.Object r0 = r12.getKey()     // Catch:{ IOException -> 0x05c6 }
            java.lang.Object r12 = r12.getValue()     // Catch:{ IOException -> 0x05c6 }
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvq.zbe(r14, r5, r0, r12)     // Catch:{ IOException -> 0x05c6 }
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtc.zba(r14, r15)
            r6.zbf(r3, r7, r0)
            r9.remove()
            r0 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0576
        L_0x05c6:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L_0x05cd:
            int r2 = r2 + 1
            r0 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0542
        L_0x05d4:
            if (r3 == 0) goto L_0x05db
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r0 = r10.zbn
            r0.zbi(r13, r3)
        L_0x05db:
            r0 = r36
            if (r8 != 0) goto L_0x05e7
            if (r1 != r0) goto L_0x05e2
            goto L_0x05eb
        L_0x05e2:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbe()
            throw r0
        L_0x05e7:
            if (r1 > r0) goto L_0x05ec
            if (r4 != r8) goto L_0x05ec
        L_0x05eb:
            return r1
        L_0x05ec:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbe()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst):int");
    }

    public final Object zbe() {
        return ((zbuk) this.zbg).zbt();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zbf(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = zbS(r8)
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            boolean r0 = r8 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk
            r1 = 0
            if (r0 == 0) goto L_0x001a
            r0 = r8
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk r0 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.zbE(r2)
            r0.zba = r1
            r0.zbC()
        L_0x001a:
            int[] r0 = r7.zbc
            int r0 = r0.length
        L_0x001d:
            if (r1 >= r0) goto L_0x0075
            int r2 = r7.zby(r1)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            int r2 = zbx(r2)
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
            sun.misc.Unsafe r2 = zbb
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L_0x0072
            r6 = r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr r6 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvr) r6
            r6.zbc()
            r2.putObject(r8, r3, r5)
            goto L_0x0072
        L_0x004e:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvk r2 = r7.zbm
            r2.zba(r8, r3)
            goto L_0x0072
        L_0x0054:
            int[] r2 = r7.zbc
            r2 = r2[r1]
            boolean r2 = r7.zbT(r8, r2, r1)
            if (r2 == 0) goto L_0x0072
            goto L_0x0065
        L_0x005f:
            boolean r2 = r7.zbP(r8, r1)
            if (r2 == 0) goto L_0x0072
        L_0x0065:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r2 = r7.zbB(r1)
            sun.misc.Unsafe r5 = zbb
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.zbf(r3)
        L_0x0072:
            int r1 = r1 + 3
            goto L_0x001d
        L_0x0075:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r0 = r7.zbn
            r0.zbh(r8)
            boolean r0 = r7.zbh
            if (r0 == 0) goto L_0x0083
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r0 = r7.zbo
            r0.zbe(r8)
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbf(java.lang.Object):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0034, code lost:
        com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbs(r7, r4, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r8, r4));
        zbK(r7, r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0098, code lost:
        com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbs(r7, r4, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r8, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00c2, code lost:
        com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbq(r7, r4, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r8, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00d7, code lost:
        com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbr(r7, r4, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r8, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00fa, code lost:
        zbJ(r7, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00fd, code lost:
        r0 = r0 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zbg(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            zbG(r7)
            r8.getClass()
            r0 = 0
        L_0x0007:
            int[] r1 = r6.zbc
            int r1 = r1.length
            if (r0 >= r1) goto L_0x0101
            int r1 = r6.zby(r0)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r1
            int[] r3 = r6.zbc
            r3 = r3[r0]
            int r1 = zbx(r1)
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
            boolean r1 = r6.zbT(r8, r3, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x0034
        L_0x0029:
            r6.zbI(r7, r8, r0)
            goto L_0x00fd
        L_0x002e:
            boolean r1 = r6.zbT(r8, r3, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x0034:
            java.lang.Object r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r8, r4)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbs(r7, r4, r1)
            r6.zbK(r7, r3, r0)
            goto L_0x00fd
        L_0x0040:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zba
            java.lang.Object r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r7, r4)
            java.lang.Object r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r8, r4)
            java.lang.Object r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvs.zbb(r1, r2)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbs(r7, r4, r1)
            goto L_0x00fd
        L_0x0053:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvk r1 = r6.zbm
            r1.zbb(r7, r8, r4)
            goto L_0x00fd
        L_0x005a:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00d7
        L_0x0062:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x007e
        L_0x0069:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00d7
        L_0x0071:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x007e
        L_0x0078:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x007e:
            goto L_0x00c2
        L_0x007f:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00c2
        L_0x0086:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x0098
        L_0x008d:
            r6.zbH(r7, r8, r0)
            goto L_0x00fd
        L_0x0092:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x0098:
            java.lang.Object r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r8, r4)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbs(r7, r4, r1)
            goto L_0x00fa
        L_0x00a0:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            boolean r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbw(r8, r4)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbm(r7, r4, r1)
            goto L_0x00fa
        L_0x00ae:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00c2
        L_0x00b5:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00d7
        L_0x00bc:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x00c2:
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r8, r4)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbq(r7, r4, r1)
            goto L_0x00fa
        L_0x00ca:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00d7
        L_0x00d1:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
        L_0x00d7:
            long r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r8, r4)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbr(r7, r4, r1)
            goto L_0x00fa
        L_0x00df:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            float r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbb(r8, r4)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbp(r7, r4, r1)
            goto L_0x00fa
        L_0x00ed:
            boolean r1 = r6.zbP(r8, r0)
            if (r1 == 0) goto L_0x00fd
            double r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zba(r8, r4)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbo(r7, r4, r1)
        L_0x00fa:
            r6.zbJ(r7, r0)
        L_0x00fd:
            int r0 = r0 + 3
            goto L_0x0007
        L_0x0101:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r0 = r6.zbn
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbD(r0, r7, r8)
            boolean r0 = r6.zbh
            if (r0 == 0) goto L_0x010f
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r0 = r6.zbo
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbC(r0, r7, r8)
        L_0x010f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbg(java.lang.Object, java.lang.Object):void");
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
    public final void zbh(java.lang.Object r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst r35) throws java.io.IOException {
        /*
            r30 = this;
            r15 = r30
            r14 = r31
            r12 = r32
            r13 = r34
            r11 = r35
            boolean r0 = r15.zbi
            if (r0 == 0) goto L_0x038b
            zbG(r31)
            sun.misc.Unsafe r9 = zbb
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
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbk(r0, r12, r3, r11)
            int r3 = r11.zba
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
            int r0 = r15.zbu(r5, r2)
            goto L_0x0044
        L_0x0040:
            int r0 = r15.zbt(r5)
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
            int[] r0 = r15.zbc
            int r1 = r2 + 1
            r1 = r0[r1]
            int r13 = zbx(r1)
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
            int r13 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r12, r4, r11)
            long r0 = r11.zbb
            long r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbc(r0)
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
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r12, r4, r11)
            int r1 = r11.zba
            int r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtl.zbb(r1)
            goto L_0x00fb
        L_0x00ec:
            r23 = r33
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != 0) goto L_0x0149
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r12, r4, r11)
            int r1 = r11.zba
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
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zba(r12, r4, r11)
            java.lang.Object r1 = r11.zbc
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
            java.lang.Object r8 = r13.zbD(r14, r15)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r1 = r13.zbB(r15)
            r0 = r8
            r2 = r32
            r3 = r4
            r4 = r34
            r5 = r35
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbo(r0, r1, r2, r3, r4, r5)
            r13.zbL(r14, r15, r8)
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
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbg(r12, r4, r11)
            goto L_0x016d
        L_0x0169:
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbh(r12, r4, r11)
        L_0x016d:
            java.lang.Object r1 = r11.zbc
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
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r12, r4, r11)
            long r1 = r11.zbb
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x018e
            goto L_0x0190
        L_0x018e:
            r5 = r16
        L_0x0190:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbm(r14, r8, r5)
            goto L_0x0236
        L_0x0195:
            r13 = r30
            r23 = r33
            r19 = r15
            r15 = r20
            r20 = r7
            r7 = r2
            if (r3 != r0) goto L_0x0245
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r12, r4)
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
            long r21 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r12, r4)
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
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbj(r12, r4, r11)
            int r1 = r11.zba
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
            int r17 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbm(r12, r4, r11)
            long r4 = r11.zbb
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
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbb(r12, r4)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbp(r14, r8, r0)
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
            long r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbq(r12, r4)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbo(r14, r8, r0)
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
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut r0 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut) r0
            boolean r1 = r0.zbc()
            if (r1 != 0) goto L_0x027f
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0277
            r1 = 10
            goto L_0x0278
        L_0x0277:
            int r1 = r1 + r1
        L_0x0278:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut r0 = r0.zbd(r1)
            r7.putObject(r14, r8, r0)
        L_0x027f:
            r5 = r0
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r0 = r10.zbB(r15)
            r1 = r17
            r2 = r32
            r3 = r4
            r4 = r34
            r8 = r6
            r6 = r35
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbe(r0, r1, r2, r3, r4, r5, r6)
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
            int r0 = r0.zbs(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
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
            int r0 = r0.zbq(r1, r2, r3, r4, r5, r6, r8)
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
            int r0 = r0.zbr(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r14) goto L_0x02fa
            goto L_0x02e7
        L_0x034a:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxb r4 = zbd(r31)
            r0 = r17
            r1 = r32
            r3 = r34
            r5 = r35
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbi(r0, r1, r2, r3, r4, r5)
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
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbe()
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
            r0.zbc(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbh(java.lang.Object, byte[], int, int, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: java.util.Map$Entry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v58, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: java.util.Map$Entry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v132, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v23, resolved type: java.util.Map$Entry} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0382, code lost:
        r2.zbq(r13, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, (long) (r12 & 1048575)), zbB(r11));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x039d, code lost:
        r2.zbE(r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x03ae, code lost:
        r2.zbC(r13, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x03bf, code lost:
        r2.zbA(r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x03d0, code lost:
        r2.zby(r13, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x03e1, code lost:
        r2.zbi(r13, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x03f2, code lost:
        r2.zbJ(r13, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x03fd, code lost:
        r2.zbd(r13, (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, (long) (r12 & 1048575)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0410, code lost:
        r2.zbw(r13, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, (long) (r12 & 1048575)), zbB(r11));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0425, code lost:
        zbW(r13, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, (long) (r12 & 1048575)), r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x043c, code lost:
        r2.zbb(r13, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x044d, code lost:
        r2.zbk(r13, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x045d, code lost:
        r2.zbm(r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x046d, code lost:
        r2.zbr(r13, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x047d, code lost:
        r2.zbL(r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x048d, code lost:
        r2.zbt(r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x049d, code lost:
        r2.zbo(r13, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x04ad, code lost:
        r2.zbf(r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x054c, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x07f2, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:292:0x0874, code lost:
        r4 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:347:0x0974, code lost:
        r12 = r12 + 3;
        r7 = r4;
        r9 = r16;
        r8 = 1048575;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0349  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x035a  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x036b  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x037c  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0391  */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x03a2  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x03b3  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x03c4  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x03d5  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x03e6  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x03f7  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x040a  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x041f  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0430  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0441  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x0451  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0461  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0471  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0481  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x0491  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x04a1  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x04b6  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x04fe  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x0550  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x0562  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x0570  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x057e  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x058c  */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x059a  */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x05a8  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x05b6  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x05c6  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x05d9  */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x05e8  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x05f7  */
    /* JADX WARNING: Removed duplicated region for block: B:240:0x0606  */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x0615  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x0624  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x0633  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x0642  */
    /* JADX WARNING: Removed duplicated region for block: B:255:0x0651  */
    /* JADX WARNING: Removed duplicated region for block: B:258:0x0660  */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x0669  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x067c  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x068c  */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x069c  */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x06ac  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x06bc  */
    /* JADX WARNING: Removed duplicated region for block: B:265:0x06cc  */
    /* JADX WARNING: Removed duplicated region for block: B:266:0x06dc  */
    /* JADX WARNING: Removed duplicated region for block: B:267:0x06ec  */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x06fc  */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x070c  */
    /* JADX WARNING: Removed duplicated region for block: B:270:0x071c  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x072c  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x073c  */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x074c  */
    /* JADX WARNING: Removed duplicated region for block: B:274:0x075c  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x076d  */
    /* JADX WARNING: Removed duplicated region for block: B:276:0x077e  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x078f  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x07a0  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x07b1  */
    /* JADX WARNING: Removed duplicated region for block: B:280:0x07c2  */
    /* JADX WARNING: Removed duplicated region for block: B:281:0x07d1  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x07e4  */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x07f5  */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x0805  */
    /* JADX WARNING: Removed duplicated region for block: B:286:0x0815  */
    /* JADX WARNING: Removed duplicated region for block: B:287:0x0825  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x0835  */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x0845  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:290:0x0855  */
    /* JADX WARNING: Removed duplicated region for block: B:291:0x0865  */
    /* JADX WARNING: Removed duplicated region for block: B:293:0x0877  */
    /* JADX WARNING: Removed duplicated region for block: B:296:0x0889  */
    /* JADX WARNING: Removed duplicated region for block: B:299:0x0897  */
    /* JADX WARNING: Removed duplicated region for block: B:302:0x08a5  */
    /* JADX WARNING: Removed duplicated region for block: B:305:0x08b3  */
    /* JADX WARNING: Removed duplicated region for block: B:308:0x08c1  */
    /* JADX WARNING: Removed duplicated region for block: B:311:0x08cf  */
    /* JADX WARNING: Removed duplicated region for block: B:314:0x08dd  */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x08ed  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:320:0x08ff  */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x090d  */
    /* JADX WARNING: Removed duplicated region for block: B:326:0x091a  */
    /* JADX WARNING: Removed duplicated region for block: B:329:0x0927  */
    /* JADX WARNING: Removed duplicated region for block: B:332:0x0934  */
    /* JADX WARNING: Removed duplicated region for block: B:335:0x0941  */
    /* JADX WARNING: Removed duplicated region for block: B:338:0x094e  */
    /* JADX WARNING: Removed duplicated region for block: B:341:0x095b  */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x0968  */
    /* JADX WARNING: Removed duplicated region for block: B:349:0x0983  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:441:0x04b0 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01be  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01cf  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01e0  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01f1  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0202  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0213  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0224  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0235  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0246  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0257  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0268  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x028a  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x029b  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x02ac  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x02bd  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02ce  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x02e3  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x02f4  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0305  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0316  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0327  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0338  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zbi(java.lang.Object r18, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxs r19) throws java.io.IOException {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r0.zbi
            r4 = 32149011(0x1ea8e13, float:8.616189E-38)
            r6 = 1
            r7 = 0
            r8 = 1048575(0xfffff, float:1.469367E-39)
            if (r3 == 0) goto L_0x04d5
            boolean r3 = r0.zbh
            if (r3 == 0) goto L_0x002f
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r3 = r0.zbo
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz r3 = r3.zbb(r1)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r9 = r3.zba
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L_0x002f
            java.util.Iterator r3 = r3.zbg()
            java.lang.Object r9 = r3.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            goto L_0x0031
        L_0x002f:
            r3 = 0
            r9 = 0
        L_0x0031:
            int[] r10 = r0.zbc
            int r10 = r10.length
            r11 = r7
        L_0x0035:
            if (r11 >= r10) goto L_0x04b4
            int r12 = r0.zby(r11)
            int[] r13 = r0.zbc
            r13 = r13[r11]
        L_0x003f:
            if (r9 == 0) goto L_0x005c
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r14 = r0.zbo
            r14.zba(r9)
            if (r13 < r4) goto L_0x005c
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r14 = r0.zbo
            r14.zbf(r2, r9)
            boolean r9 = r3.hasNext()
            if (r9 == 0) goto L_0x005a
            java.lang.Object r9 = r3.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            goto L_0x003f
        L_0x005a:
            r9 = 0
            goto L_0x003f
        L_0x005c:
            int r14 = zbx(r12)
            switch(r14) {
                case 0: goto L_0x04a1;
                case 1: goto L_0x0491;
                case 2: goto L_0x0481;
                case 3: goto L_0x0471;
                case 4: goto L_0x0461;
                case 5: goto L_0x0451;
                case 6: goto L_0x0441;
                case 7: goto L_0x0430;
                case 8: goto L_0x041f;
                case 9: goto L_0x040a;
                case 10: goto L_0x03f7;
                case 11: goto L_0x03e6;
                case 12: goto L_0x03d5;
                case 13: goto L_0x03c4;
                case 14: goto L_0x03b3;
                case 15: goto L_0x03a2;
                case 16: goto L_0x0391;
                case 17: goto L_0x037c;
                case 18: goto L_0x036b;
                case 19: goto L_0x035a;
                case 20: goto L_0x0349;
                case 21: goto L_0x0338;
                case 22: goto L_0x0327;
                case 23: goto L_0x0316;
                case 24: goto L_0x0305;
                case 25: goto L_0x02f4;
                case 26: goto L_0x02e3;
                case 27: goto L_0x02ce;
                case 28: goto L_0x02bd;
                case 29: goto L_0x02ac;
                case 30: goto L_0x029b;
                case 31: goto L_0x028a;
                case 32: goto L_0x0279;
                case 33: goto L_0x0268;
                case 34: goto L_0x0257;
                case 35: goto L_0x0246;
                case 36: goto L_0x0235;
                case 37: goto L_0x0224;
                case 38: goto L_0x0213;
                case 39: goto L_0x0202;
                case 40: goto L_0x01f1;
                case 41: goto L_0x01e0;
                case 42: goto L_0x01cf;
                case 43: goto L_0x01be;
                case 44: goto L_0x01ad;
                case 45: goto L_0x019c;
                case 46: goto L_0x018b;
                case 47: goto L_0x017a;
                case 48: goto L_0x0169;
                case 49: goto L_0x0154;
                case 50: goto L_0x0149;
                case 51: goto L_0x013b;
                case 52: goto L_0x012d;
                case 53: goto L_0x011f;
                case 54: goto L_0x0111;
                case 55: goto L_0x0103;
                case 56: goto L_0x00f5;
                case 57: goto L_0x00e7;
                case 58: goto L_0x00d9;
                case 59: goto L_0x00d1;
                case 60: goto L_0x00c9;
                case 61: goto L_0x00c1;
                case 62: goto L_0x00b3;
                case 63: goto L_0x00a5;
                case 64: goto L_0x0097;
                case 65: goto L_0x0089;
                case 66: goto L_0x007b;
                case 67: goto L_0x006d;
                case 68: goto L_0x0065;
                default: goto L_0x0063;
            }
        L_0x0063:
            goto L_0x04b0
        L_0x0065:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            goto L_0x0382
        L_0x006d:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            long r14 = zbz(r1, r14)
            goto L_0x039d
        L_0x007b:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = zbp(r1, r14)
            goto L_0x03ae
        L_0x0089:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            long r14 = zbz(r1, r14)
            goto L_0x03bf
        L_0x0097:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = zbp(r1, r14)
            goto L_0x03d0
        L_0x00a5:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = zbp(r1, r14)
            goto L_0x03e1
        L_0x00b3:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = zbp(r1, r14)
            goto L_0x03f2
        L_0x00c1:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            goto L_0x03fd
        L_0x00c9:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            goto L_0x0410
        L_0x00d1:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            goto L_0x0425
        L_0x00d9:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            boolean r12 = zbU(r1, r14)
            goto L_0x043c
        L_0x00e7:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = zbp(r1, r14)
            goto L_0x044d
        L_0x00f5:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            long r14 = zbz(r1, r14)
            goto L_0x045d
        L_0x0103:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = zbp(r1, r14)
            goto L_0x046d
        L_0x0111:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            long r14 = zbz(r1, r14)
            goto L_0x047d
        L_0x011f:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            long r14 = zbz(r1, r14)
            goto L_0x048d
        L_0x012d:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            float r12 = zbn(r1, r14)
            goto L_0x049d
        L_0x013b:
            boolean r14 = r0.zbT(r1, r13, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            double r14 = zbm(r1, r14)
            goto L_0x04ad
        L_0x0149:
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            r0.zbN(r2, r13, r12, r11)
            goto L_0x04b0
        L_0x0154:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r14 = r0.zbB(r11)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbM(r13, r12, r2, r14)
            goto L_0x04b0
        L_0x0169:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbT(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x017a:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbS(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x018b:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbR(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x019c:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbQ(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x01ad:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbI(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x01be:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbV(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x01cf:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbF(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x01e0:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbJ(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x01f1:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbK(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x0202:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbN(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x0213:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbW(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x0224:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbO(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x0235:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbL(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x0246:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbH(r13, r12, r2, r6)
            goto L_0x04b0
        L_0x0257:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbT(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x0268:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbS(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x0279:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbR(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x028a:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbQ(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x029b:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbI(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x02ac:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbV(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x02bd:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbG(r13, r12, r2)
            goto L_0x04b0
        L_0x02ce:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r14 = r0.zbB(r11)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbP(r13, r12, r2, r14)
            goto L_0x04b0
        L_0x02e3:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbU(r13, r12, r2)
            goto L_0x04b0
        L_0x02f4:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbF(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x0305:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbJ(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x0316:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbK(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x0327:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbN(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x0338:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbW(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x0349:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbO(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x035a:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbL(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x036b:
            int[] r13 = r0.zbc
            r13 = r13[r11]
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbH(r13, r12, r2, r7)
            goto L_0x04b0
        L_0x037c:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
        L_0x0382:
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r14 = r0.zbB(r11)
            r2.zbq(r13, r12, r14)
            goto L_0x04b0
        L_0x0391:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            long r14 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r1, r14)
        L_0x039d:
            r2.zbE(r13, r14)
            goto L_0x04b0
        L_0x03a2:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r1, r14)
        L_0x03ae:
            r2.zbC(r13, r12)
            goto L_0x04b0
        L_0x03b3:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            long r14 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r1, r14)
        L_0x03bf:
            r2.zbA(r13, r14)
            goto L_0x04b0
        L_0x03c4:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r1, r14)
        L_0x03d0:
            r2.zby(r13, r12)
            goto L_0x04b0
        L_0x03d5:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r1, r14)
        L_0x03e1:
            r2.zbi(r13, r12)
            goto L_0x04b0
        L_0x03e6:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r1, r14)
        L_0x03f2:
            r2.zbJ(r13, r12)
            goto L_0x04b0
        L_0x03f7:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
        L_0x03fd:
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r12 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r12
            r2.zbd(r13, r12)
            goto L_0x04b0
        L_0x040a:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
        L_0x0410:
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r14 = r0.zbB(r11)
            r2.zbw(r13, r12, r14)
            goto L_0x04b0
        L_0x041f:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
        L_0x0425:
            r12 = r12 & r8
            long r14 = (long) r12
            java.lang.Object r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r1, r14)
            zbW(r13, r12, r2)
            goto L_0x04b0
        L_0x0430:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            boolean r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbw(r1, r14)
        L_0x043c:
            r2.zbb(r13, r12)
            goto L_0x04b0
        L_0x0441:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r1, r14)
        L_0x044d:
            r2.zbk(r13, r12)
            goto L_0x04b0
        L_0x0451:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            long r14 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r1, r14)
        L_0x045d:
            r2.zbm(r13, r14)
            goto L_0x04b0
        L_0x0461:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            int r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r1, r14)
        L_0x046d:
            r2.zbr(r13, r12)
            goto L_0x04b0
        L_0x0471:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            long r14 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r1, r14)
        L_0x047d:
            r2.zbL(r13, r14)
            goto L_0x04b0
        L_0x0481:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            long r14 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r1, r14)
        L_0x048d:
            r2.zbt(r13, r14)
            goto L_0x04b0
        L_0x0491:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            float r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbb(r1, r14)
        L_0x049d:
            r2.zbo(r13, r12)
            goto L_0x04b0
        L_0x04a1:
            boolean r14 = r0.zbP(r1, r11)
            if (r14 == 0) goto L_0x04b0
            r12 = r12 & r8
            long r14 = (long) r12
            double r14 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zba(r1, r14)
        L_0x04ad:
            r2.zbf(r13, r14)
        L_0x04b0:
            int r11 = r11 + 3
            goto L_0x0035
        L_0x04b4:
            if (r9 == 0) goto L_0x04cb
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r4 = r0.zbo
            r4.zbf(r2, r9)
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x04c9
            java.lang.Object r4 = r3.next()
            r9 = r4
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            goto L_0x04b4
        L_0x04c9:
            r9 = 0
            goto L_0x04b4
        L_0x04cb:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r3 = r0.zbn
            java.lang.Object r1 = r3.zbd(r1)
            r3.zbl(r1, r2)
            return
        L_0x04d5:
            boolean r3 = r0.zbh
            if (r3 == 0) goto L_0x04f2
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r3 = r0.zbo
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz r3 = r3.zbb(r1)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r9 = r3.zba
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L_0x04f2
            java.util.Iterator r3 = r3.zbg()
            java.lang.Object r9 = r3.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            goto L_0x04f4
        L_0x04f2:
            r3 = 0
            r9 = 0
        L_0x04f4:
            int[] r10 = r0.zbc
            int r10 = r10.length
            sun.misc.Unsafe r11 = zbb
            r12 = r7
            r14 = r12
            r13 = r8
        L_0x04fc:
            if (r12 >= r10) goto L_0x0981
            int r15 = r0.zby(r12)
            int[] r5 = r0.zbc
            r7 = r5[r12]
            int r4 = zbx(r15)
            r6 = 17
            if (r4 > r6) goto L_0x0522
            int r6 = r12 + 2
            r5 = r5[r6]
            r6 = r5 & r8
            if (r6 == r13) goto L_0x051c
            long r13 = (long) r6
            int r14 = r11.getInt(r1, r13)
            r13 = r6
        L_0x051c:
            int r5 = r5 >>> 20
            r6 = 1
            int r5 = r6 << r5
            goto L_0x0523
        L_0x0522:
            r5 = 0
        L_0x0523:
            if (r9 == 0) goto L_0x0544
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r6 = r0.zbo
            r6.zba(r9)
            r6 = 32149011(0x1ea8e13, float:8.616189E-38)
            if (r7 < r6) goto L_0x0544
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r6 = r0.zbo
            r6.zbf(r2, r9)
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x0542
            java.lang.Object r6 = r3.next()
            r9 = r6
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            goto L_0x0523
        L_0x0542:
            r9 = 0
            goto L_0x0523
        L_0x0544:
            r6 = r15 & r8
            r16 = r9
            long r8 = (long) r6
            switch(r4) {
                case 0: goto L_0x0968;
                case 1: goto L_0x095b;
                case 2: goto L_0x094e;
                case 3: goto L_0x0941;
                case 4: goto L_0x0934;
                case 5: goto L_0x0927;
                case 6: goto L_0x091a;
                case 7: goto L_0x090d;
                case 8: goto L_0x08ff;
                case 9: goto L_0x08ed;
                case 10: goto L_0x08dd;
                case 11: goto L_0x08cf;
                case 12: goto L_0x08c1;
                case 13: goto L_0x08b3;
                case 14: goto L_0x08a5;
                case 15: goto L_0x0897;
                case 16: goto L_0x0889;
                case 17: goto L_0x0877;
                case 18: goto L_0x0865;
                case 19: goto L_0x0855;
                case 20: goto L_0x0845;
                case 21: goto L_0x0835;
                case 22: goto L_0x0825;
                case 23: goto L_0x0815;
                case 24: goto L_0x0805;
                case 25: goto L_0x07f5;
                case 26: goto L_0x07e4;
                case 27: goto L_0x07d1;
                case 28: goto L_0x07c2;
                case 29: goto L_0x07b1;
                case 30: goto L_0x07a0;
                case 31: goto L_0x078f;
                case 32: goto L_0x077e;
                case 33: goto L_0x076d;
                case 34: goto L_0x075c;
                case 35: goto L_0x074c;
                case 36: goto L_0x073c;
                case 37: goto L_0x072c;
                case 38: goto L_0x071c;
                case 39: goto L_0x070c;
                case 40: goto L_0x06fc;
                case 41: goto L_0x06ec;
                case 42: goto L_0x06dc;
                case 43: goto L_0x06cc;
                case 44: goto L_0x06bc;
                case 45: goto L_0x06ac;
                case 46: goto L_0x069c;
                case 47: goto L_0x068c;
                case 48: goto L_0x067c;
                case 49: goto L_0x0669;
                case 50: goto L_0x0660;
                case 51: goto L_0x0651;
                case 52: goto L_0x0642;
                case 53: goto L_0x0633;
                case 54: goto L_0x0624;
                case 55: goto L_0x0615;
                case 56: goto L_0x0606;
                case 57: goto L_0x05f7;
                case 58: goto L_0x05e8;
                case 59: goto L_0x05d9;
                case 60: goto L_0x05c6;
                case 61: goto L_0x05b6;
                case 62: goto L_0x05a8;
                case 63: goto L_0x059a;
                case 64: goto L_0x058c;
                case 65: goto L_0x057e;
                case 66: goto L_0x0570;
                case 67: goto L_0x0562;
                case 68: goto L_0x0550;
                default: goto L_0x054c;
            }
        L_0x054c:
            r4 = 0
            r6 = 1
            goto L_0x0974
        L_0x0550:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            java.lang.Object r4 = r11.getObject(r1, r8)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r5 = r0.zbB(r12)
            r2.zbq(r7, r4, r5)
            goto L_0x054c
        L_0x0562:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            long r4 = zbz(r1, r8)
            r2.zbE(r7, r4)
            goto L_0x054c
        L_0x0570:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            int r4 = zbp(r1, r8)
            r2.zbC(r7, r4)
            goto L_0x054c
        L_0x057e:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            long r4 = zbz(r1, r8)
            r2.zbA(r7, r4)
            goto L_0x054c
        L_0x058c:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            int r4 = zbp(r1, r8)
            r2.zby(r7, r4)
            goto L_0x054c
        L_0x059a:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            int r4 = zbp(r1, r8)
            r2.zbi(r7, r4)
            goto L_0x054c
        L_0x05a8:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            int r4 = zbp(r1, r8)
            r2.zbJ(r7, r4)
            goto L_0x054c
        L_0x05b6:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            java.lang.Object r4 = r11.getObject(r1, r8)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r4 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r4
            r2.zbd(r7, r4)
            goto L_0x054c
        L_0x05c6:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            java.lang.Object r4 = r11.getObject(r1, r8)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r5 = r0.zbB(r12)
            r2.zbw(r7, r4, r5)
            goto L_0x054c
        L_0x05d9:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            java.lang.Object r4 = r11.getObject(r1, r8)
            zbW(r7, r4, r2)
            goto L_0x054c
        L_0x05e8:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            boolean r4 = zbU(r1, r8)
            r2.zbb(r7, r4)
            goto L_0x054c
        L_0x05f7:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            int r4 = zbp(r1, r8)
            r2.zbk(r7, r4)
            goto L_0x054c
        L_0x0606:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            long r4 = zbz(r1, r8)
            r2.zbm(r7, r4)
            goto L_0x054c
        L_0x0615:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            int r4 = zbp(r1, r8)
            r2.zbr(r7, r4)
            goto L_0x054c
        L_0x0624:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            long r4 = zbz(r1, r8)
            r2.zbL(r7, r4)
            goto L_0x054c
        L_0x0633:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            long r4 = zbz(r1, r8)
            r2.zbt(r7, r4)
            goto L_0x054c
        L_0x0642:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            float r4 = zbn(r1, r8)
            r2.zbo(r7, r4)
            goto L_0x054c
        L_0x0651:
            boolean r4 = r0.zbT(r1, r7, r12)
            if (r4 == 0) goto L_0x054c
            double r4 = zbm(r1, r8)
            r2.zbf(r7, r4)
            goto L_0x054c
        L_0x0660:
            java.lang.Object r4 = r11.getObject(r1, r8)
            r0.zbN(r2, r7, r4, r12)
            goto L_0x054c
        L_0x0669:
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r6 = r0.zbB(r12)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbM(r4, r5, r2, r6)
            goto L_0x054c
        L_0x067c:
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            r6 = 1
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbT(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x068c:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbS(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x069c:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbR(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x06ac:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbQ(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x06bc:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbI(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x06cc:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbV(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x06dc:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbF(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x06ec:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbJ(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x06fc:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbK(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x070c:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbN(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x071c:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbW(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x072c:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbO(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x073c:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbL(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x074c:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbH(r4, r5, r2, r6)
            goto L_0x07f2
        L_0x075c:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            r7 = 0
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbT(r4, r5, r2, r7)
            goto L_0x0874
        L_0x076d:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbS(r4, r5, r2, r7)
            goto L_0x0874
        L_0x077e:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbR(r4, r5, r2, r7)
            goto L_0x0874
        L_0x078f:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbQ(r4, r5, r2, r7)
            goto L_0x0874
        L_0x07a0:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbI(r4, r5, r2, r7)
            goto L_0x0874
        L_0x07b1:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbV(r4, r5, r2, r7)
            goto L_0x0874
        L_0x07c2:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbG(r4, r5, r2)
            goto L_0x07f2
        L_0x07d1:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r7 = r0.zbB(r12)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbP(r4, r5, r2, r7)
            goto L_0x07f2
        L_0x07e4:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbU(r4, r5, r2)
        L_0x07f2:
            r4 = 0
            goto L_0x0974
        L_0x07f5:
            r6 = 1
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            r7 = 0
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbF(r4, r5, r2, r7)
            goto L_0x0874
        L_0x0805:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbJ(r4, r5, r2, r7)
            goto L_0x0874
        L_0x0815:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbK(r4, r5, r2, r7)
            goto L_0x0874
        L_0x0825:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbN(r4, r5, r2, r7)
            goto L_0x0874
        L_0x0835:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbW(r4, r5, r2, r7)
            goto L_0x0874
        L_0x0845:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbO(r4, r5, r2, r7)
            goto L_0x0874
        L_0x0855:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbL(r4, r5, r2, r7)
            goto L_0x0874
        L_0x0865:
            r6 = 1
            r7 = 0
            int[] r4 = r0.zbc
            r4 = r4[r12]
            java.lang.Object r5 = r11.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbH(r4, r5, r2, r7)
        L_0x0874:
            r4 = r7
            goto L_0x0974
        L_0x0877:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            java.lang.Object r5 = r11.getObject(r1, r8)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r8 = r0.zbB(r12)
            r2.zbq(r7, r5, r8)
            goto L_0x0974
        L_0x0889:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            long r8 = r11.getLong(r1, r8)
            r2.zbE(r7, r8)
            goto L_0x0974
        L_0x0897:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            int r5 = r11.getInt(r1, r8)
            r2.zbC(r7, r5)
            goto L_0x0974
        L_0x08a5:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            long r8 = r11.getLong(r1, r8)
            r2.zbA(r7, r8)
            goto L_0x0974
        L_0x08b3:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            int r5 = r11.getInt(r1, r8)
            r2.zby(r7, r5)
            goto L_0x0974
        L_0x08c1:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            int r5 = r11.getInt(r1, r8)
            r2.zbi(r7, r5)
            goto L_0x0974
        L_0x08cf:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            int r5 = r11.getInt(r1, r8)
            r2.zbJ(r7, r5)
            goto L_0x0974
        L_0x08dd:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            java.lang.Object r5 = r11.getObject(r1, r8)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r5 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r5
            r2.zbd(r7, r5)
            goto L_0x0974
        L_0x08ed:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            java.lang.Object r5 = r11.getObject(r1, r8)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r8 = r0.zbB(r12)
            r2.zbw(r7, r5, r8)
            goto L_0x0974
        L_0x08ff:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            java.lang.Object r5 = r11.getObject(r1, r8)
            zbW(r7, r5, r2)
            goto L_0x0974
        L_0x090d:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            boolean r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbw(r1, r8)
            r2.zbb(r7, r5)
            goto L_0x0974
        L_0x091a:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            int r5 = r11.getInt(r1, r8)
            r2.zbk(r7, r5)
            goto L_0x0974
        L_0x0927:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            long r8 = r11.getLong(r1, r8)
            r2.zbm(r7, r8)
            goto L_0x0974
        L_0x0934:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            int r5 = r11.getInt(r1, r8)
            r2.zbr(r7, r5)
            goto L_0x0974
        L_0x0941:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            long r8 = r11.getLong(r1, r8)
            r2.zbL(r7, r8)
            goto L_0x0974
        L_0x094e:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            long r8 = r11.getLong(r1, r8)
            r2.zbt(r7, r8)
            goto L_0x0974
        L_0x095b:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            float r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbb(r1, r8)
            r2.zbo(r7, r5)
            goto L_0x0974
        L_0x0968:
            r4 = 0
            r6 = 1
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0974
            double r8 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zba(r1, r8)
            r2.zbf(r7, r8)
        L_0x0974:
            int r12 = r12 + 3
            r7 = r4
            r9 = r16
            r4 = 32149011(0x1ea8e13, float:8.616189E-38)
            r8 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x04fc
        L_0x0981:
            if (r9 == 0) goto L_0x04cb
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r4 = r0.zbo
            r4.zbf(r2, r9)
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0996
            java.lang.Object r4 = r3.next()
            r9 = r4
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            goto L_0x0981
        L_0x0996:
            r9 = 0
            goto L_0x0981
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbi(java.lang.Object, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxs):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01b6, code lost:
        r2 = r2 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zbj(java.lang.Object r9, java.lang.Object r10) {
        /*
            r8 = this;
            int[] r0 = r8.zbc
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L_0x0005:
            if (r2 >= r0) goto L_0x01ba
            int r3 = r8.zby(r2)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r3 & r4
            int r3 = zbx(r3)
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
            int r3 = r8.zbv(r2)
            r3 = r3 & r4
            long r3 = (long) r3
            int r7 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r9, r3)
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r10, r3)
            if (r7 != r3) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbX(r3, r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01b5
        L_0x003a:
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbX(r3, r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01b5
        L_0x004a:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbX(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0060:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r9, r5)
            long r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0074:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x0086:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r9, r5)
            long r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x009a:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x00ac:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x00be:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x00d0:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbX(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x00e6:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbX(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x00fc:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            java.lang.Object r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbf(r10, r5)
            boolean r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl.zbX(r3, r4)
            if (r3 == 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0112:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            boolean r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbw(r9, r5)
            boolean r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbw(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x0124:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x0136:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r9, r5)
            long r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x014a:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            int r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r9, r5)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbc(r10, r5)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x015b:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r9, r5)
            long r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x016e:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            long r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r9, r5)
            long r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbd(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x01b5
            goto L_0x01b6
        L_0x0181:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            float r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbb(r9, r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
            float r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zbb(r10, r5)
            int r4 = java.lang.Float.floatToIntBits(r4)
            if (r3 != r4) goto L_0x01b5
            goto L_0x01b6
        L_0x019a:
            boolean r3 = r8.zbO(r9, r10, r2)
            if (r3 == 0) goto L_0x01b5
            double r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zba(r9, r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            double r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.zba(r10, r5)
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
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r0 = r8.zbn
            java.lang.Object r0 = r0.zbd(r9)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxa r2 = r8.zbn
            java.lang.Object r2 = r2.zbd(r10)
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x01cd
            return r1
        L_0x01cd:
            boolean r0 = r8.zbh
            if (r0 == 0) goto L_0x01e2
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r0 = r8.zbo
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz r9 = r0.zbb(r9)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtv r0 = r8.zbo
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz r10 = r0.zbb(r10)
            boolean r9 = r9.equals(r10)
            return r9
        L_0x01e2:
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwa.zbj(java.lang.Object, java.lang.Object):boolean");
    }

    public final boolean zbk(Object obj) {
        int i10;
        int i11;
        Object obj2 = obj;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i13 < this.zbk) {
            int i15 = this.zbj[i13];
            int i16 = this.zbc[i15];
            int zby = zby(i15);
            int i17 = this.zbc[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i14) {
                if (i18 != 1048575) {
                    i12 = zbb.getInt(obj2, (long) i18);
                }
                i10 = i12;
                i11 = i18;
            } else {
                i11 = i14;
                i10 = i12;
            }
            if ((268435456 & zby) != 0 && !zbQ(obj, i15, i11, i10, i19)) {
                return false;
            }
            int zbx = zbx(zby);
            if (zbx != 9 && zbx != 17) {
                if (zbx != 27) {
                    if (zbx == 60 || zbx == 68) {
                        if (zbT(obj2, i16, i15) && !zbR(obj2, zby, zbB(i15))) {
                            return false;
                        }
                    } else if (zbx != 49) {
                        if (zbx != 50) {
                            continue;
                        } else {
                            zbvr zbvr = (zbvr) zbxk.zbf(obj2, (long) (zby & 1048575));
                            if (!zbvr.isEmpty() && ((zbvq) zbC(i15)).zbc().zbc.zbb() == zbxr.MESSAGE) {
                                zbwj zbwj = null;
                                for (Object next : zbvr.values()) {
                                    if (zbwj == null) {
                                        zbwj = zbwg.zba().zbb(next.getClass());
                                    }
                                    if (!zbwj.zbk(next)) {
                                        return false;
                                    }
                                }
                                continue;
                            }
                        }
                    }
                }
                List list = (List) zbxk.zbf(obj2, (long) (zby & 1048575));
                if (!list.isEmpty()) {
                    zbwj zbB = zbB(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zbB.zbk(list.get(i20))) {
                            return false;
                        }
                    }
                    continue;
                } else {
                    continue;
                }
            } else if (zbQ(obj, i15, i11, i10, i19) && !zbR(obj2, zby, zbB(i15))) {
                return false;
            }
            i13++;
            i14 = i11;
            i12 = i10;
        }
        return !this.zbh || this.zbo.zbb(obj2).zbm();
    }
}
