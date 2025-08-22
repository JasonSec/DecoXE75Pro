package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class u extends l implements g {
    private static final int A = 21;

    /* renamed from: k  reason: collision with root package name */
    private static final int f34555k = 16;

    /* renamed from: l  reason: collision with root package name */
    private static final int f34556l = 7;

    /* renamed from: m  reason: collision with root package name */
    private static final int f34557m = 12;

    /* renamed from: n  reason: collision with root package name */
    private static final int f34558n = 17;

    /* renamed from: o  reason: collision with root package name */
    private static final int f34559o = 22;

    /* renamed from: p  reason: collision with root package name */
    private static final int f34560p = 5;

    /* renamed from: q  reason: collision with root package name */
    private static final int f34561q = 9;

    /* renamed from: r  reason: collision with root package name */
    private static final int f34562r = 14;

    /* renamed from: s  reason: collision with root package name */
    private static final int f34563s = 20;

    /* renamed from: t  reason: collision with root package name */
    private static final int f34564t = 4;

    /* renamed from: u  reason: collision with root package name */
    private static final int f34565u = 11;

    /* renamed from: v  reason: collision with root package name */
    private static final int f34566v = 16;

    /* renamed from: w  reason: collision with root package name */
    private static final int f34567w = 23;

    /* renamed from: x  reason: collision with root package name */
    private static final int f34568x = 6;

    /* renamed from: y  reason: collision with root package name */
    private static final int f34569y = 10;

    /* renamed from: z  reason: collision with root package name */
    private static final int f34570z = 15;

    /* renamed from: e  reason: collision with root package name */
    private int f34571e;

    /* renamed from: f  reason: collision with root package name */
    private int f34572f;

    /* renamed from: g  reason: collision with root package name */
    private int f34573g;

    /* renamed from: h  reason: collision with root package name */
    private int f34574h;

    /* renamed from: i  reason: collision with root package name */
    private int[] f34575i = new int[16];

    /* renamed from: j  reason: collision with root package name */
    private int f34576j;

    public u() {
        reset();
    }

    public u(u uVar) {
        super((l) uVar);
        s(uVar);
    }

    public u(byte[] bArr) {
        super(bArr);
        this.f34571e = o.a(bArr, 16);
        this.f34572f = o.a(bArr, 20);
        this.f34573g = o.a(bArr, 24);
        this.f34574h = o.a(bArr, 28);
        this.f34576j = o.a(bArr, 32);
        for (int i10 = 0; i10 != this.f34576j; i10++) {
            this.f34575i[i10] = o.a(bArr, (i10 * 4) + 36);
        }
    }

    private int o(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    private int p(int i10, int i11, int i12) {
        return (i10 & i12) | (i11 & (~i12));
    }

    private int q(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    private int r(int i10, int i11, int i12) {
        return (i10 | (~i12)) ^ i11;
    }

    private void s(u uVar) {
        super.c(uVar);
        this.f34571e = uVar.f34571e;
        this.f34572f = uVar.f34572f;
        this.f34573g = uVar.f34573g;
        this.f34574h = uVar.f34574h;
        int[] iArr = uVar.f34575i;
        System.arraycopy(iArr, 0, this.f34575i, 0, iArr.length);
        this.f34576j = uVar.f34576j;
    }

    private int t(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private void u(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public byte[] a() {
        byte[] bArr = new byte[((this.f34576j * 4) + 36)];
        super.k(bArr);
        o.h(this.f34571e, bArr, 16);
        o.h(this.f34572f, bArr, 20);
        o.h(this.f34573g, bArr, 24);
        o.h(this.f34574h, bArr, 28);
        o.h(this.f34576j, bArr, 32);
        for (int i10 = 0; i10 != this.f34576j; i10++) {
            o.h(this.f34575i[i10], bArr, (i10 * 4) + 36);
        }
        return bArr;
    }

    public String b() {
        return "MD5";
    }

    public m copy() {
        return new u(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        j();
        u(this.f34571e, bArr, i10);
        u(this.f34572f, bArr, i10 + 4);
        u(this.f34573g, bArr, i10 + 8);
        u(this.f34574h, bArr, i10 + 12);
        reset();
        return 16;
    }

    public int e() {
        return 16;
    }

    public void i(m mVar) {
        s((u) mVar);
    }

    /* access modifiers changed from: protected */
    public void l() {
        int i10 = this.f34571e;
        int i11 = this.f34572f;
        int i12 = this.f34573g;
        int i13 = this.f34574h;
        int t10 = t(((i10 + o(i11, i12, i13)) + this.f34575i[0]) - 680876936, 7) + i11;
        int t11 = t(((i13 + o(t10, i11, i12)) + this.f34575i[1]) - 389564586, 12) + t10;
        int t12 = t(i12 + o(t11, t10, i11) + this.f34575i[2] + 606105819, 17) + t11;
        int t13 = t(((i11 + o(t12, t11, t10)) + this.f34575i[3]) - 1044525330, 22) + t12;
        int t14 = t(((t10 + o(t13, t12, t11)) + this.f34575i[4]) - 176418897, 7) + t13;
        int t15 = t(t11 + o(t14, t13, t12) + this.f34575i[5] + 1200080426, 12) + t14;
        int t16 = t(((t12 + o(t15, t14, t13)) + this.f34575i[6]) - 1473231341, 17) + t15;
        int t17 = t(((t13 + o(t16, t15, t14)) + this.f34575i[7]) - 45705983, 22) + t16;
        int t18 = t(t14 + o(t17, t16, t15) + this.f34575i[8] + 1770035416, 7) + t17;
        int t19 = t(((t15 + o(t18, t17, t16)) + this.f34575i[9]) - 1958414417, 12) + t18;
        int t20 = t(((t16 + o(t19, t18, t17)) + this.f34575i[10]) - 42063, 17) + t19;
        int t21 = t(((t17 + o(t20, t19, t18)) + this.f34575i[11]) - 1990404162, 22) + t20;
        int t22 = t(t18 + o(t21, t20, t19) + this.f34575i[12] + 1804603682, 7) + t21;
        int t23 = t(((t19 + o(t22, t21, t20)) + this.f34575i[13]) - 40341101, 12) + t22;
        int t24 = t(((t20 + o(t23, t22, t21)) + this.f34575i[14]) - 1502002290, 17) + t23;
        int t25 = t(t21 + o(t24, t23, t22) + this.f34575i[15] + 1236535329, 22) + t24;
        int t26 = t(((t22 + p(t25, t24, t23)) + this.f34575i[1]) - 165796510, 5) + t25;
        int t27 = t(((t23 + p(t26, t25, t24)) + this.f34575i[6]) - 1069501632, 9) + t26;
        int t28 = t(t24 + p(t27, t26, t25) + this.f34575i[11] + 643717713, 14) + t27;
        int t29 = t(((t25 + p(t28, t27, t26)) + this.f34575i[0]) - 373897302, 20) + t28;
        int t30 = t(((t26 + p(t29, t28, t27)) + this.f34575i[5]) - 701558691, 5) + t29;
        int t31 = t(t27 + p(t30, t29, t28) + this.f34575i[10] + 38016083, 9) + t30;
        int t32 = t(((t28 + p(t31, t30, t29)) + this.f34575i[15]) - 660478335, 14) + t31;
        int t33 = t(((t29 + p(t32, t31, t30)) + this.f34575i[4]) - 405537848, 20) + t32;
        int t34 = t(t30 + p(t33, t32, t31) + this.f34575i[9] + 568446438, 5) + t33;
        int t35 = t(((t31 + p(t34, t33, t32)) + this.f34575i[14]) - 1019803690, 9) + t34;
        int t36 = t(((t32 + p(t35, t34, t33)) + this.f34575i[3]) - 187363961, 14) + t35;
        int t37 = t(t33 + p(t36, t35, t34) + this.f34575i[8] + 1163531501, 20) + t36;
        int t38 = t(((t34 + p(t37, t36, t35)) + this.f34575i[13]) - 1444681467, 5) + t37;
        int t39 = t(((t35 + p(t38, t37, t36)) + this.f34575i[2]) - 51403784, 9) + t38;
        int t40 = t(t36 + p(t39, t38, t37) + this.f34575i[7] + 1735328473, 14) + t39;
        int t41 = t(((t37 + p(t40, t39, t38)) + this.f34575i[12]) - 1926607734, 20) + t40;
        int t42 = t(((t38 + q(t41, t40, t39)) + this.f34575i[5]) - 378558, 4) + t41;
        int t43 = t(((t39 + q(t42, t41, t40)) + this.f34575i[8]) - 2022574463, 11) + t42;
        int t44 = t(t40 + q(t43, t42, t41) + this.f34575i[11] + 1839030562, 16) + t43;
        int t45 = t(((t41 + q(t44, t43, t42)) + this.f34575i[14]) - 35309556, 23) + t44;
        int t46 = t(((t42 + q(t45, t44, t43)) + this.f34575i[1]) - 1530992060, 4) + t45;
        int t47 = t(t43 + q(t46, t45, t44) + this.f34575i[4] + 1272893353, 11) + t46;
        int t48 = t(((t44 + q(t47, t46, t45)) + this.f34575i[7]) - 155497632, 16) + t47;
        int t49 = t(((t45 + q(t48, t47, t46)) + this.f34575i[10]) - 1094730640, 23) + t48;
        int t50 = t(t46 + q(t49, t48, t47) + this.f34575i[13] + 681279174, 4) + t49;
        int t51 = t(((t47 + q(t50, t49, t48)) + this.f34575i[0]) - 358537222, 11) + t50;
        int t52 = t(((t48 + q(t51, t50, t49)) + this.f34575i[3]) - 722521979, 16) + t51;
        int t53 = t(t49 + q(t52, t51, t50) + this.f34575i[6] + 76029189, 23) + t52;
        int t54 = t(((t50 + q(t53, t52, t51)) + this.f34575i[9]) - 640364487, 4) + t53;
        int t55 = t(((t51 + q(t54, t53, t52)) + this.f34575i[12]) - 421815835, 11) + t54;
        int t56 = t(t52 + q(t55, t54, t53) + this.f34575i[15] + 530742520, 16) + t55;
        int t57 = t(((t53 + q(t56, t55, t54)) + this.f34575i[2]) - 995338651, 23) + t56;
        int t58 = t(((t54 + r(t57, t56, t55)) + this.f34575i[0]) - 198630844, 6) + t57;
        int t59 = t(t55 + r(t58, t57, t56) + this.f34575i[7] + 1126891415, 10) + t58;
        int t60 = t(((t56 + r(t59, t58, t57)) + this.f34575i[14]) - 1416354905, 15) + t59;
        int t61 = t(((t57 + r(t60, t59, t58)) + this.f34575i[5]) - 57434055, 21) + t60;
        int t62 = t(t58 + r(t61, t60, t59) + this.f34575i[12] + 1700485571, 6) + t61;
        int t63 = t(((t59 + r(t62, t61, t60)) + this.f34575i[3]) - 1894986606, 10) + t62;
        int t64 = t(((t60 + r(t63, t62, t61)) + this.f34575i[10]) - 1051523, 15) + t63;
        int t65 = t(((t61 + r(t64, t63, t62)) + this.f34575i[1]) - 2054922799, 21) + t64;
        int t66 = t(t62 + r(t65, t64, t63) + this.f34575i[8] + 1873313359, 6) + t65;
        int t67 = t(((t63 + r(t66, t65, t64)) + this.f34575i[15]) - 30611744, 10) + t66;
        int t68 = t(((t64 + r(t67, t66, t65)) + this.f34575i[6]) - 1560198380, 15) + t67;
        int t69 = t(t65 + r(t68, t67, t66) + this.f34575i[13] + 1309151649, 21) + t68;
        int t70 = t(((t66 + r(t69, t68, t67)) + this.f34575i[4]) - 145523070, 6) + t69;
        int t71 = t(((t67 + r(t70, t69, t68)) + this.f34575i[11]) - 1120210379, 10) + t70;
        int t72 = t(t68 + r(t71, t70, t69) + this.f34575i[2] + 718787259, 15) + t71;
        this.f34571e += t70;
        this.f34572f += t(((t69 + r(t72, t71, t70)) + this.f34575i[9]) - 343485551, 21) + t72;
        this.f34573g += t72;
        this.f34574h += t71;
        this.f34576j = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = this.f34575i;
            if (i14 != iArr.length) {
                iArr[i14] = 0;
                i14++;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void m(long j10) {
        if (this.f34576j > 14) {
            l();
        }
        int[] iArr = this.f34575i;
        iArr[14] = (int) (-1 & j10);
        iArr[15] = (int) (j10 >>> 32);
    }

    /* access modifiers changed from: protected */
    public void n(byte[] bArr, int i10) {
        int[] iArr = this.f34575i;
        int i11 = this.f34576j;
        int i12 = i11 + 1;
        this.f34576j = i12;
        iArr[i11] = ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        if (i12 == 16) {
            l();
        }
    }

    public void reset() {
        super.reset();
        this.f34571e = 1732584193;
        this.f34572f = -271733879;
        this.f34573g = -1732584194;
        this.f34574h = 271733878;
        this.f34576j = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f34575i;
            if (i10 != iArr.length) {
                iArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }
}
