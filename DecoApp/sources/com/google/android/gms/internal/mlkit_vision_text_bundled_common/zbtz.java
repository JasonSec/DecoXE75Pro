package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

final class zbtz {
    private static final zbtz zbb = new zbtz(true);
    final zbww zba = new zbwm(16);
    private boolean zbc;
    private boolean zbd;

    private zbtz() {
    }

    private zbtz(boolean z10) {
        zbh();
        zbh();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0052, code lost:
        r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007e, code lost:
        r4 = ((com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r6).zbd();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ab, code lost:
        r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbw(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b6, code lost:
        r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00c6, code lost:
        r0 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c8, code lost:
        return r5 + r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int zba(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r4, int r5, java.lang.Object r6) {
        /*
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbb
            int r5 = r5 << 3
            int r5 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r5)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq.GROUP
            if (r4 != r0) goto L_0x0013
            r0 = r6
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r0 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx) r0
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuu.zbe(r0)
            int r5 = r5 + r5
        L_0x0013:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxr r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxr.INT
            int r4 = r4.ordinal()
            r0 = 4
            r1 = 8
            switch(r4) {
                case 0: goto L_0x00c1;
                case 1: goto L_0x00bb;
                case 2: goto L_0x00b0;
                case 3: goto L_0x00b0;
                case 4: goto L_0x00a5;
                case 5: goto L_0x009f;
                case 6: goto L_0x0099;
                case 7: goto L_0x0092;
                case 8: goto L_0x007a;
                case 9: goto L_0x0073;
                case 10: goto L_0x0061;
                case 11: goto L_0x0058;
                case 12: goto L_0x004c;
                case 13: goto L_0x0041;
                case 14: goto L_0x0099;
                case 15: goto L_0x009f;
                case 16: goto L_0x0035;
                case 17: goto L_0x0027;
                default: goto L_0x001f;
            }
        L_0x001f:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "There is no way to get here, but the compiler thinks otherwise."
            r4.<init>(r5)
            throw r4
        L_0x0027:
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            long r2 = r0 + r0
            r4 = 63
            long r0 = r0 >> r4
            long r0 = r0 ^ r2
            goto L_0x00b6
        L_0x0035:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            int r6 = r4 + r4
            int r4 = r4 >> 31
            r4 = r4 ^ r6
            goto L_0x0052
        L_0x0041:
            boolean r4 = r6 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbum
            if (r4 == 0) goto L_0x00a5
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbum r6 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbum) r6
            int r4 = r6.zba()
            goto L_0x00ab
        L_0x004c:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
        L_0x0052:
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            goto L_0x00c7
        L_0x0058:
            boolean r4 = r6 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth
            if (r4 == 0) goto L_0x005d
            goto L_0x007e
        L_0x005d:
            byte[] r6 = (byte[]) r6
            int r4 = r6.length
            goto L_0x0084
        L_0x0061:
            boolean r4 = r6 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvb
            if (r4 == 0) goto L_0x006c
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvb r6 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvb) r6
            int r4 = r6.zba()
            goto L_0x0084
        L_0x006c:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r6 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx) r6
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbx(r6)
            goto L_0x00c7
        L_0x0073:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r6 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx) r6
            int r0 = r6.zbo()
            goto L_0x00c7
        L_0x007a:
            boolean r4 = r6 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth
            if (r4 == 0) goto L_0x008b
        L_0x007e:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r6 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth) r6
            int r4 = r6.zbd()
        L_0x0084:
            int r6 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbA(r4)
            int r0 = r6 + r4
            goto L_0x00c7
        L_0x008b:
            java.lang.String r6 = (java.lang.String) r6
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbz(r6)
            goto L_0x00c7
        L_0x0092:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.booleanValue()
            r0 = 1
            goto L_0x00c7
        L_0x0099:
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.intValue()
            goto L_0x00c7
        L_0x009f:
            java.lang.Long r6 = (java.lang.Long) r6
            r6.longValue()
            goto L_0x00c6
        L_0x00a5:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
        L_0x00ab:
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbw(r4)
            goto L_0x00c7
        L_0x00b0:
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
        L_0x00b6:
            int r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp.zbB(r0)
            goto L_0x00c7
        L_0x00bb:
            java.lang.Float r6 = (java.lang.Float) r6
            r6.floatValue()
            goto L_0x00c7
        L_0x00c1:
            java.lang.Double r6 = (java.lang.Double) r6
            r6.doubleValue()
        L_0x00c6:
            r0 = r1
        L_0x00c7:
            int r5 = r5 + r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz.zba(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq, int, java.lang.Object):int");
    }

    public static int zbb(zbty zbty, Object obj) {
        zbxq zbd2 = zbty.zbd();
        zbty.zba();
        zbty.zbg();
        return zba(zbd2, 32149011, obj);
    }

    public static zbtz zbe() {
        return zbb;
    }

    static void zbk(zbtp zbtp, zbxq zbxq, int i10, Object obj) throws IOException {
        if (zbxq != zbxq.GROUP) {
            zbtp.zbq(i10, zbxq.zba());
            zbxr zbxr = zbxr.INT;
            switch (zbxq.ordinal()) {
                case 0:
                    zbtp.zbj(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                    return;
                case 1:
                    zbtp.zbh(Float.floatToRawIntBits(((Float) obj).floatValue()));
                    return;
                case 2:
                    zbtp.zbu(((Long) obj).longValue());
                    return;
                case 3:
                    zbtp.zbu(((Long) obj).longValue());
                    return;
                case 4:
                    zbtp.zbl(((Integer) obj).intValue());
                    return;
                case 5:
                    zbtp.zbj(((Long) obj).longValue());
                    return;
                case 6:
                    zbtp.zbh(((Integer) obj).intValue());
                    return;
                case 7:
                    zbtp.zbb(((Boolean) obj).booleanValue() ? (byte) 1 : 0);
                    return;
                case 8:
                    if (obj instanceof zbth) {
                        zbtp.zbf((zbth) obj);
                        return;
                    } else {
                        zbtp.zbp((String) obj);
                        return;
                    }
                case 9:
                    ((zbvx) obj).zbL(zbtp);
                    return;
                case 10:
                    zbtp.zbn((zbvx) obj);
                    return;
                case 11:
                    if (obj instanceof zbth) {
                        zbtp.zbf((zbth) obj);
                        return;
                    }
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    zbtm zbtm = (zbtm) zbtp;
                    zbtm.zbs(length);
                    zbtm.zbc(bArr, 0, length);
                    return;
                case 12:
                    zbtp.zbs(((Integer) obj).intValue());
                    return;
                case 13:
                    if (obj instanceof zbum) {
                        zbtp.zbl(((zbum) obj).zba());
                        return;
                    } else {
                        zbtp.zbl(((Integer) obj).intValue());
                        return;
                    }
                case 14:
                    zbtp.zbh(((Integer) obj).intValue());
                    return;
                case 15:
                    zbtp.zbj(((Long) obj).longValue());
                    return;
                case 16:
                    int intValue = ((Integer) obj).intValue();
                    zbtp.zbs((intValue >> 31) ^ (intValue + intValue));
                    return;
                case 17:
                    long longValue = ((Long) obj).longValue();
                    zbtp.zbu((longValue >> 63) ^ (longValue + longValue));
                    return;
                default:
                    return;
            }
        } else {
            zbvx zbvx = (zbvx) obj;
            zbuu.zbe(zbvx);
            zbtp.zbq(i10, 3);
            zbvx.zbL(zbtp);
            zbtp.zbq(i10, 4);
        }
    }

    private static Object zbn(Object obj) {
        if (obj instanceof zbwc) {
            return ((zbwc) obj).zbc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zbo(Map.Entry entry) {
        Object obj;
        zbww zbww;
        Object zbf;
        zbty zbty = (zbty) entry.getKey();
        Object value = entry.getValue();
        if (!(value instanceof zbvb)) {
            zbty.zbg();
            if (zbty.zbe() != zbxr.MESSAGE || (zbf = zbf(zbty)) == null) {
                zbww = this.zba;
                obj = zbn(value);
            } else {
                if (zbf instanceof zbwc) {
                    obj = zbty.zbc((zbwc) zbf, (zbwc) value);
                } else {
                    zbvw zbK = ((zbvx) zbf).zbK();
                    zbty.zbb(zbK, (zbvx) value);
                    obj = zbK.zbk();
                }
                zbww = this.zba;
            }
            zbww.put(zbty, obj);
            return;
        }
        zbvb zbvb = (zbvb) value;
        throw null;
    }

    private static boolean zbp(Map.Entry entry) {
        zbty zbty = (zbty) entry.getKey();
        if (zbty.zbe() != zbxr.MESSAGE) {
            return true;
        }
        zbty.zbg();
        Object value = entry.getValue();
        if (value instanceof zbvy) {
            return ((zbvy) value).zbp();
        }
        if (value instanceof zbvb) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zbq(Map.Entry entry) {
        zbty zbty = (zbty) entry.getKey();
        Object value = entry.getValue();
        if (zbty.zbe() != zbxr.MESSAGE) {
            return zbb(zbty, value);
        }
        zbty.zbg();
        zbty.zbf();
        boolean z10 = value instanceof zbvb;
        ((zbty) entry.getKey()).zba();
        if (z10) {
            int i10 = zbtp.zbb;
            int zba2 = ((zbvb) value).zba();
            int zbA = zbtp.zbA(zba2) + zba2;
            int zbA2 = zbtp.zbA(24);
            int zbA3 = zbtp.zbA(16);
            int zbA4 = zbtp.zbA(8);
            return zbA4 + zbA4 + zbA3 + zbtp.zbA(32149011) + zbA2 + zbA;
        }
        int zbA5 = zbtp.zbA(24) + zbtp.zbx((zbvx) value);
        int zbA6 = zbtp.zbA(16);
        int zbA7 = zbtp.zbA(8);
        return zbA7 + zbA7 + zbA6 + zbtp.zbA(32149011) + zbA5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zbtz)) {
            return false;
        }
        return this.zba.equals(((zbtz) obj).zba);
    }

    public final int hashCode() {
        return this.zba.hashCode();
    }

    public final int zbc() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.zba.zbb(); i11++) {
            i10 += zbq(this.zba.zbg(i11));
        }
        for (Map.Entry zbq : this.zba.zbc()) {
            i10 += zbq(zbq);
        }
        return i10;
    }

    /* renamed from: zbd */
    public final zbtz clone() {
        zbtz zbtz = new zbtz();
        for (int i10 = 0; i10 < this.zba.zbb(); i10++) {
            Map.Entry zbg = this.zba.zbg(i10);
            zbtz.zbj((zbty) zbg.getKey(), zbg.getValue());
        }
        for (Map.Entry entry : this.zba.zbc()) {
            zbtz.zbj((zbty) entry.getKey(), entry.getValue());
        }
        zbtz.zbd = this.zbd;
        return zbtz;
    }

    public final Object zbf(zbty zbty) {
        Object obj = this.zba.get(zbty);
        if (!(obj instanceof zbvb)) {
            return obj;
        }
        zbvb zbvb = (zbvb) obj;
        throw null;
    }

    public final Iterator zbg() {
        return this.zbd ? new zbva(this.zba.entrySet().iterator()) : this.zba.entrySet().iterator();
    }

    public final void zbh() {
        if (!this.zbc) {
            for (int i10 = 0; i10 < this.zba.zbb(); i10++) {
                Map.Entry zbg = this.zba.zbg(i10);
                if (zbg.getValue() instanceof zbuk) {
                    ((zbuk) zbg.getValue()).zbB();
                }
            }
            this.zba.zba();
            this.zbc = true;
        }
    }

    public final void zbi(zbtz zbtz) {
        for (int i10 = 0; i10 < zbtz.zba.zbb(); i10++) {
            zbo(zbtz.zba.zbg(i10));
        }
        for (Map.Entry zbo : zbtz.zba.zbc()) {
            zbo(zbo);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0035, code lost:
        if ((r7 instanceof byte[]) == false) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0049, code lost:
        if (r0 != false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004d, code lost:
        if ((r7 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvb) == false) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004f, code lost:
        r5.zbd = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0051, code lost:
        r5.zba.zbe(r6, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0056, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0057, code lost:
        r6.zba();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0087, code lost:
        throw new java.lang.IllegalArgumentException(java.lang.String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new java.lang.Object[]{32149011, r6.zbd().zbb(), r7.getClass().getName()}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0023, code lost:
        if ((r7 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvb) == false) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002c, code lost:
        if ((r7 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbum) == false) goto L_0x0057;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zbj(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbty r6, java.lang.Object r7) {
        /*
            r5 = this;
            r6.zbg()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r0 = r6.zbd()
            byte[] r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuu.zbd
            r7.getClass()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq.DOUBLE
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxr r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxr.INT
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxr r0 = r0.zbb()
            int r0 = r0.ordinal()
            r1 = 1
            switch(r0) {
                case 0: goto L_0x0047;
                case 1: goto L_0x0044;
                case 2: goto L_0x0041;
                case 3: goto L_0x003e;
                case 4: goto L_0x003b;
                case 5: goto L_0x0038;
                case 6: goto L_0x002f;
                case 7: goto L_0x0026;
                case 8: goto L_0x001d;
                default: goto L_0x001c;
            }
        L_0x001c:
            goto L_0x0057
        L_0x001d:
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
            if (r0 != 0) goto L_0x004b
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvb
            if (r0 == 0) goto L_0x0057
            goto L_0x004b
        L_0x0026:
            boolean r0 = r7 instanceof java.lang.Integer
            if (r0 != 0) goto L_0x004b
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbum
            if (r0 == 0) goto L_0x0057
            goto L_0x004b
        L_0x002f:
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth
            if (r0 != 0) goto L_0x004b
            boolean r0 = r7 instanceof byte[]
            if (r0 == 0) goto L_0x0057
            goto L_0x004b
        L_0x0038:
            boolean r0 = r7 instanceof java.lang.String
            goto L_0x0049
        L_0x003b:
            boolean r0 = r7 instanceof java.lang.Boolean
            goto L_0x0049
        L_0x003e:
            boolean r0 = r7 instanceof java.lang.Double
            goto L_0x0049
        L_0x0041:
            boolean r0 = r7 instanceof java.lang.Float
            goto L_0x0049
        L_0x0044:
            boolean r0 = r7 instanceof java.lang.Long
            goto L_0x0049
        L_0x0047:
            boolean r0 = r7 instanceof java.lang.Integer
        L_0x0049:
            if (r0 == 0) goto L_0x0057
        L_0x004b:
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvb
            if (r0 == 0) goto L_0x0051
            r5.zbd = r1
        L_0x0051:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r0 = r5.zba
            r0.put(r6, r7)
            return
        L_0x0057:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r6.zba()
            r3 = 32149011(0x1ea8e13, float:8.616189E-38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 0
            r2[r4] = r3
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxq r6 = r6.zbd()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbxr r6 = r6.zbb()
            r2[r1] = r6
            java.lang.Class r6 = r7.getClass()
            java.lang.String r6 = r6.getName()
            r7 = 2
            r2[r7] = r6
            java.lang.String r6 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r6 = java.lang.String.format(r6, r2)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtz.zbj(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbty, java.lang.Object):void");
    }

    public final boolean zbl() {
        return this.zbc;
    }

    public final boolean zbm() {
        for (int i10 = 0; i10 < this.zba.zbb(); i10++) {
            if (!zbp(this.zba.zbg(i10))) {
                return false;
            }
        }
        for (Map.Entry zbp : this.zba.zbc()) {
            if (!zbp(zbp)) {
                return false;
            }
        }
        return true;
    }
}
