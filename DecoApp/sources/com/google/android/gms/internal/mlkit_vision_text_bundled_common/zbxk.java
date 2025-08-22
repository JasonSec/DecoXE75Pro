package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import libcore.io.Memory;
import sun.misc.Unsafe;

final class zbxk {
    static final long zba = ((long) zbz(byte[].class));
    static final boolean zbb;
    private static final Unsafe zbc;
    private static final Class zbd = Memory.class;
    private static final boolean zbe;
    private static final zbxj zbf;
    private static final boolean zbg;
    private static final boolean zbh;

    /* JADX WARNING: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0130  */
    static {
        /*
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            sun.misc.Unsafe r1 = zbg()
            zbc = r1
            int r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsp.zba
            java.lang.Class<libcore.io.Memory> r2 = libcore.io.Memory.class
            zbd = r2
            java.lang.Class r2 = java.lang.Long.TYPE
            boolean r3 = zbv(r2)
            zbe = r3
            java.lang.Class r4 = java.lang.Integer.TYPE
            boolean r4 = zbv(r4)
            r5 = 0
            if (r1 != 0) goto L_0x0020
            goto L_0x002f
        L_0x0020:
            if (r3 == 0) goto L_0x0028
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxi r5 = new com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxi
            r5.<init>(r1)
            goto L_0x002f
        L_0x0028:
            if (r4 == 0) goto L_0x002f
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxh r5 = new com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxh
            r5.<init>(r1)
        L_0x002f:
            zbf = r5
            java.lang.String r1 = "getLong"
            java.lang.Class<java.lang.reflect.Field> r3 = java.lang.reflect.Field.class
            java.lang.String r4 = "objectFieldOffset"
            r6 = 2
            java.lang.Class<java.lang.Object> r7 = java.lang.Object.class
            r8 = 1
            r9 = 0
            if (r5 != 0) goto L_0x0040
        L_0x003e:
            r2 = r9
            goto L_0x0064
        L_0x0040:
            sun.misc.Unsafe r5 = r5.zba
            java.lang.Class r5 = r5.getClass()     // Catch:{ all -> 0x005f }
            java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x005f }
            r10[r9] = r3     // Catch:{ all -> 0x005f }
            r5.getMethod(r4, r10)     // Catch:{ all -> 0x005f }
            java.lang.Class[] r10 = new java.lang.Class[r6]     // Catch:{ all -> 0x005f }
            r10[r9] = r7     // Catch:{ all -> 0x005f }
            r10[r8] = r2     // Catch:{ all -> 0x005f }
            r5.getMethod(r1, r10)     // Catch:{ all -> 0x005f }
            java.lang.reflect.Field r2 = zbB()     // Catch:{ all -> 0x005f }
            if (r2 != 0) goto L_0x005d
            goto L_0x003e
        L_0x005d:
            r2 = r8
            goto L_0x0064
        L_0x005f:
            r2 = move-exception
            java.util.logging.Logger.getLogger(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.class.getName()).logp(java.util.logging.Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r2.toString()))
            goto L_0x003e
        L_0x0064:
            zbg = r2
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxj r2 = zbf
            if (r2 != 0) goto L_0x006c
        L_0x006a:
            r0 = r9
            goto L_0x00dd
        L_0x006c:
            sun.misc.Unsafe r2 = r2.zba
            java.lang.Class r2 = r2.getClass()     // Catch:{ all -> 0x00d8 }
            java.lang.Class[] r5 = new java.lang.Class[r8]     // Catch:{ all -> 0x00d8 }
            r5[r9] = r3     // Catch:{ all -> 0x00d8 }
            r2.getMethod(r4, r5)     // Catch:{ all -> 0x00d8 }
            java.lang.String r3 = "arrayBaseOffset"
            java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch:{ all -> 0x00d8 }
            r4[r9] = r0     // Catch:{ all -> 0x00d8 }
            r2.getMethod(r3, r4)     // Catch:{ all -> 0x00d8 }
            java.lang.String r3 = "arrayIndexScale"
            java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch:{ all -> 0x00d8 }
            r4[r9] = r0     // Catch:{ all -> 0x00d8 }
            r2.getMethod(r3, r4)     // Catch:{ all -> 0x00d8 }
            java.lang.String r0 = "getInt"
            java.lang.Class[] r3 = new java.lang.Class[r6]     // Catch:{ all -> 0x00d8 }
            r3[r9] = r7     // Catch:{ all -> 0x00d8 }
            java.lang.Class r4 = java.lang.Long.TYPE     // Catch:{ all -> 0x00d8 }
            r3[r8] = r4     // Catch:{ all -> 0x00d8 }
            r2.getMethod(r0, r3)     // Catch:{ all -> 0x00d8 }
            java.lang.String r0 = "putInt"
            r3 = 3
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch:{ all -> 0x00d8 }
            r5[r9] = r7     // Catch:{ all -> 0x00d8 }
            r5[r8] = r4     // Catch:{ all -> 0x00d8 }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00d8 }
            r5[r6] = r10     // Catch:{ all -> 0x00d8 }
            r2.getMethod(r0, r5)     // Catch:{ all -> 0x00d8 }
            java.lang.Class[] r0 = new java.lang.Class[r6]     // Catch:{ all -> 0x00d8 }
            r0[r9] = r7     // Catch:{ all -> 0x00d8 }
            r0[r8] = r4     // Catch:{ all -> 0x00d8 }
            r2.getMethod(r1, r0)     // Catch:{ all -> 0x00d8 }
            java.lang.String r0 = "putLong"
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch:{ all -> 0x00d8 }
            r1[r9] = r7     // Catch:{ all -> 0x00d8 }
            r1[r8] = r4     // Catch:{ all -> 0x00d8 }
            r1[r6] = r4     // Catch:{ all -> 0x00d8 }
            r2.getMethod(r0, r1)     // Catch:{ all -> 0x00d8 }
            java.lang.String r0 = "getObject"
            java.lang.Class[] r1 = new java.lang.Class[r6]     // Catch:{ all -> 0x00d8 }
            r1[r9] = r7     // Catch:{ all -> 0x00d8 }
            r1[r8] = r4     // Catch:{ all -> 0x00d8 }
            r2.getMethod(r0, r1)     // Catch:{ all -> 0x00d8 }
            java.lang.String r0 = "putObject"
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch:{ all -> 0x00d8 }
            r1[r9] = r7     // Catch:{ all -> 0x00d8 }
            r1[r8] = r4     // Catch:{ all -> 0x00d8 }
            r1[r6] = r7     // Catch:{ all -> 0x00d8 }
            r2.getMethod(r0, r1)     // Catch:{ all -> 0x00d8 }
            r0 = r8
            goto L_0x00dd
        L_0x00d8:
            r0 = move-exception
            java.util.logging.Logger.getLogger(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.class.getName()).logp(java.util.logging.Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r0.toString()))
            goto L_0x006a
        L_0x00dd:
            zbh = r0
            java.lang.Class<byte[]> r0 = byte[].class
            int r0 = zbz(r0)
            long r0 = (long) r0
            zba = r0
            java.lang.Class<boolean[]> r0 = boolean[].class
            zbz(r0)
            zbA(r0)
            java.lang.Class<int[]> r0 = int[].class
            zbz(r0)
            zbA(r0)
            java.lang.Class<long[]> r0 = long[].class
            zbz(r0)
            zbA(r0)
            java.lang.Class<float[]> r0 = float[].class
            zbz(r0)
            zbA(r0)
            java.lang.Class<double[]> r0 = double[].class
            zbz(r0)
            zbA(r0)
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            zbz(r0)
            zbA(r0)
            java.lang.reflect.Field r0 = zbB()
            if (r0 == 0) goto L_0x0127
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxj r1 = zbf
            if (r1 == 0) goto L_0x0127
            sun.misc.Unsafe r1 = r1.zba
            r1.objectFieldOffset(r0)
        L_0x0127:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            if (r0 != r1) goto L_0x0130
            goto L_0x0131
        L_0x0130:
            r8 = r9
        L_0x0131:
            zbb = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxk.<clinit>():void");
    }

    private zbxk() {
    }

    private static int zbA(Class cls) {
        if (zbh) {
            return zbf.zba.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zbB() {
        int i10 = zbsp.zba;
        Class<Buffer> cls = Buffer.class;
        Field zbC = zbC(cls, "effectiveDirectAddress");
        if (zbC != null) {
            return zbC;
        }
        Field zbC2 = zbC(cls, "address");
        if (zbC2 == null || zbC2.getType() != Long.TYPE) {
            return null;
        }
        return zbC2;
    }

    private static Field zbC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static void zbD(Object obj, long j10, byte b10) {
        zbxj zbxj = zbf;
        long j11 = -4 & j10;
        int i10 = zbxj.zba.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        zbxj.zba.putInt(obj, j11, ((255 & b10) << i11) | (i10 & (~(255 << i11))));
    }

    /* access modifiers changed from: private */
    public static void zbE(Object obj, long j10, byte b10) {
        zbxj zbxj = zbf;
        long j11 = -4 & j10;
        int i10 = (((int) j10) & 3) << 3;
        zbxj.zba.putInt(obj, j11, ((255 & b10) << i10) | (zbxj.zba.getInt(obj, j11) & (~(255 << i10))));
    }

    static double zba(Object obj, long j10) {
        return zbf.zba(obj, j10);
    }

    static float zbb(Object obj, long j10) {
        return zbf.zbb(obj, j10);
    }

    static int zbc(Object obj, long j10) {
        return zbf.zba.getInt(obj, j10);
    }

    static long zbd(Object obj, long j10) {
        return zbf.zba.getLong(obj, j10);
    }

    static Object zbe(Class cls) {
        try {
            return zbc.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    static Object zbf(Object obj, long j10) {
        return zbf.zba.getObject(obj, j10);
    }

    static Unsafe zbg() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zbxg());
        } catch (Throwable unused) {
            return null;
        }
    }

    static void zbm(Object obj, long j10, boolean z10) {
        zbf.zbc(obj, j10, z10);
    }

    static void zbn(byte[] bArr, long j10, byte b10) {
        zbf.zbd(bArr, zba + j10, b10);
    }

    static void zbo(Object obj, long j10, double d10) {
        zbf.zbe(obj, j10, d10);
    }

    static void zbp(Object obj, long j10, float f10) {
        zbf.zbf(obj, j10, f10);
    }

    static void zbq(Object obj, long j10, int i10) {
        zbf.zba.putInt(obj, j10, i10);
    }

    static void zbr(Object obj, long j10, long j11) {
        zbf.zba.putLong(obj, j10, j11);
    }

    static void zbs(Object obj, long j10, Object obj2) {
        zbf.zba.putObject(obj, j10, obj2);
    }

    static /* bridge */ /* synthetic */ boolean zbt(Object obj, long j10) {
        return ((byte) ((zbf.zba.getInt(obj, -4 & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean zbu(Object obj, long j10) {
        return ((byte) ((zbf.zba.getInt(obj, -4 & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    static boolean zbv(Class cls) {
        Class<byte[]> cls2 = byte[].class;
        int i10 = zbsp.zba;
        try {
            Class cls3 = zbd;
            Class cls4 = Boolean.TYPE;
            cls3.getMethod("peekLong", new Class[]{cls, cls4});
            cls3.getMethod("pokeLong", new Class[]{cls, Long.TYPE, cls4});
            Class cls5 = Integer.TYPE;
            cls3.getMethod("pokeInt", new Class[]{cls, cls5, cls4});
            cls3.getMethod("peekInt", new Class[]{cls, cls4});
            cls3.getMethod("pokeByte", new Class[]{cls, Byte.TYPE});
            cls3.getMethod("peekByte", new Class[]{cls});
            cls3.getMethod("pokeByteArray", new Class[]{cls, cls2, cls5, cls5});
            cls3.getMethod("peekByteArray", new Class[]{cls, cls2, cls5, cls5});
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean zbw(Object obj, long j10) {
        return zbf.zbg(obj, j10);
    }

    static boolean zbx() {
        return zbh;
    }

    static boolean zby() {
        return zbg;
    }

    private static int zbz(Class cls) {
        if (zbh) {
            return zbf.zba.arrayBaseOffset(cls);
        }
        return -1;
    }
}
