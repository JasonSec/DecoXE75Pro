package org.bouncycastle.math.ec.rfc7748;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.apache.commons.net.nntp.h;
import vo.c;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final int f100317a = 16;

    /* renamed from: b  reason: collision with root package name */
    private static final int f100318b = 268435455;

    /* renamed from: c  reason: collision with root package name */
    private static final long f100319c = 4294967295L;

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f100320d = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    protected d() {
    }

    public static int A(int[] iArr) {
        int i10 = iArr[0] ^ 1;
        for (int i11 = 1; i11 < 16; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static boolean B(int[] iArr) {
        return A(iArr) != 0;
    }

    public static int C(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static boolean D(int[] iArr) {
        return C(iArr) != 0;
    }

    public static void E(int[] iArr, int i10, int[] iArr2) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i20 = iArr[9];
        int i21 = iArr[10];
        int i22 = iArr[11];
        int i23 = iArr[12];
        int i24 = iArr[13];
        int i25 = iArr[14];
        int i26 = i15;
        long j10 = (long) i12;
        long j11 = (long) i10;
        long j12 = j10 * j11;
        int i27 = i11;
        int i28 = i23;
        long j13 = ((long) i16) * j11;
        int i29 = ((int) j12) & 268435455;
        long j14 = ((long) i20) * j11;
        int i30 = ((int) j13) & 268435455;
        long j15 = ((long) i24) * j11;
        int i31 = ((int) j14) & 268435455;
        long j16 = (j12 >>> 28) + (((long) i13) * j11);
        iArr2[2] = ((int) j16) & 268435455;
        long j17 = j16 >>> 28;
        long j18 = (j13 >>> 28) + (((long) i17) * j11);
        iArr2[6] = ((int) j18) & 268435455;
        long j19 = (j14 >>> 28) + (((long) i21) * j11);
        iArr2[10] = ((int) j19) & 268435455;
        long j20 = (j15 >>> 28) + (((long) i25) * j11);
        iArr2[14] = ((int) j20) & 268435455;
        long j21 = j17 + (((long) i14) * j11);
        iArr2[3] = ((int) j21) & 268435455;
        long j22 = (j18 >>> 28) + (((long) i18) * j11);
        iArr2[7] = ((int) j22) & 268435455;
        long j23 = (j19 >>> 28) + (((long) i22) * j11);
        iArr2[11] = ((int) j23) & 268435455;
        long j24 = (j20 >>> 28) + (((long) iArr[15]) * j11);
        iArr2[15] = ((int) j24) & 268435455;
        long j25 = j24 >>> 28;
        long j26 = (j21 >>> 28) + (((long) i26) * j11);
        iArr2[4] = ((int) j26) & 268435455;
        long j27 = (j22 >>> 28) + j25 + (((long) i19) * j11);
        iArr2[8] = ((int) j27) & 268435455;
        long j28 = (j23 >>> 28) + (((long) i28) * j11);
        iArr2[12] = ((int) j28) & 268435455;
        long j29 = j25 + (((long) i27) * j11);
        iArr2[0] = ((int) j29) & 268435455;
        iArr2[1] = i29 + ((int) (j29 >>> 28));
        iArr2[5] = i30 + ((int) (j26 >>> 28));
        iArr2[9] = i31 + ((int) (j27 >>> 28));
        iArr2[13] = (((int) j15) & 268435455) + ((int) (j28 >>> 28));
    }

    public static void F(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = iArr[9];
        int i20 = iArr[10];
        int i21 = iArr[11];
        int i22 = iArr[12];
        int i23 = iArr[13];
        int i24 = iArr[14];
        int i25 = i17;
        int i26 = iArr[15];
        int i27 = iArr2[0];
        int i28 = iArr2[1];
        int i29 = iArr2[2];
        int i30 = iArr2[3];
        int i31 = iArr2[4];
        int i32 = iArr2[5];
        int i33 = iArr2[6];
        int i34 = iArr2[7];
        int i35 = iArr2[8];
        int i36 = iArr2[9];
        int i37 = iArr2[10];
        int i38 = iArr2[11];
        int i39 = iArr2[12];
        int i40 = iArr2[13];
        int i41 = iArr2[14];
        int i42 = iArr2[15];
        int i43 = i10 + i18;
        int i44 = i11 + i19;
        int i45 = i12 + i20;
        int i46 = i13 + i21;
        int i47 = i14 + i22;
        int i48 = i15 + i23;
        int i49 = i16 + i24;
        int i50 = i25 + i26;
        int i51 = i28 + i36;
        int i52 = i30 + i38;
        int i53 = i32 + i40;
        int i54 = i34 + i42;
        long j10 = (long) i10;
        int i55 = i18;
        long j11 = (long) i27;
        long j12 = j10 * j11;
        long j13 = j10;
        long j14 = (long) i25;
        long j15 = j11;
        long j16 = (long) i28;
        long j17 = j14 * j16;
        long j18 = j14;
        long j19 = (long) i16;
        long j20 = j16;
        long j21 = (long) i29;
        long j22 = j17 + (j19 * j21);
        long j23 = j19;
        long j24 = (long) i15;
        long j25 = j21;
        long j26 = (long) i30;
        long j27 = j22 + (j24 * j26);
        long j28 = j24;
        long j29 = (long) i14;
        long j30 = j26;
        long j31 = (long) i31;
        long j32 = j27 + (j29 * j31);
        long j33 = j29;
        long j34 = (long) i13;
        long j35 = j31;
        long j36 = (long) i32;
        long j37 = j32 + (j34 * j36);
        long j38 = j34;
        long j39 = (long) i12;
        long j40 = j36;
        long j41 = (long) i33;
        long j42 = j37 + (j39 * j41);
        long j43 = j39;
        long j44 = (long) i11;
        long j45 = j41;
        long j46 = (long) i34;
        long j47 = j42 + (j44 * j46);
        long j48 = j46;
        long j49 = (long) i55;
        long j50 = j44;
        long j51 = (long) i35;
        long j52 = j49 * j51;
        long j53 = j49;
        long j54 = (long) i26;
        long j55 = j51;
        long j56 = (long) i36;
        long j57 = j54 * j56;
        long j58 = (long) i24;
        long j59 = j54;
        long j60 = (long) i37;
        long j61 = j57 + (j58 * j60);
        long j62 = (long) i23;
        long j63 = j58;
        long j64 = (long) i38;
        long j65 = (long) i22;
        long j66 = j62;
        long j67 = (long) i39;
        long j68 = j61 + (j62 * j64) + (j65 * j67);
        long j69 = (long) i21;
        long j70 = j65;
        long j71 = (long) i40;
        long j72 = (long) i20;
        long j73 = j69;
        long j74 = (long) i41;
        long j75 = j68 + (j69 * j71) + (j72 * j74);
        long j76 = j72;
        long j77 = (long) i19;
        long j78 = j74;
        long j79 = (long) i42;
        long j80 = j75 + (j77 * j79);
        long j81 = j79;
        long j82 = (long) i43;
        long j83 = j71;
        long j84 = (long) (i27 + i35);
        long j85 = j82 * j84;
        int i56 = i50;
        long j86 = j82;
        long j87 = (long) i56;
        long j88 = j84;
        long j89 = (long) i51;
        long j90 = j87 * j89;
        long j91 = j87;
        long j92 = (long) i49;
        long j93 = j89;
        long j94 = (long) (i29 + i37);
        long j95 = j90 + (j92 * j94);
        int i57 = i48;
        long j96 = j92;
        long j97 = (long) i57;
        long j98 = j94;
        long j99 = (long) i52;
        long j100 = j95 + (j97 * j99);
        long j101 = j97;
        long j102 = (long) i47;
        long j103 = j99;
        long j104 = (long) (i31 + i39);
        long j105 = j100 + (j102 * j104);
        int i58 = i46;
        long j106 = j102;
        long j107 = (long) i58;
        long j108 = j104;
        long j109 = (long) i53;
        long j110 = j105 + (j107 * j109);
        long j111 = j107;
        long j112 = (long) i45;
        long j113 = j109;
        long j114 = (long) (i33 + i41);
        long j115 = j112;
        long j116 = (long) i44;
        int i59 = i54;
        long j117 = j114;
        long j118 = (long) i59;
        long j119 = j110 + (j112 * j114) + (j116 * j118);
        long j120 = j118;
        long j121 = ((j12 + j52) + j119) - j47;
        long j122 = (j80 + j85) - j12;
        long j123 = j121 >>> 28;
        long j124 = j122 + j119;
        int i60 = ((int) j121) & 268435455;
        long j125 = (j50 * j15) + (j13 * j20);
        long j126 = j78;
        long j127 = (j116 * j88) + (j86 * j93);
        long j128 = (j91 * j98) + (j96 * j103) + (j101 * j108) + (j106 * j113) + (j111 * j117) + (j115 * j120);
        long j129 = ((j125 + ((j77 * j55) + (j53 * j56))) + j128) - ((((((j18 * j25) + (j23 * j30)) + (j28 * j35)) + (j33 * j40)) + (j38 * j45)) + (j43 * j48));
        long j130 = j116;
        long j131 = j123 + j129;
        int i61 = ((int) j124) & 268435455;
        long j132 = (j124 >>> 28) + ((((((((j59 * j60) + (j63 * j64)) + (j66 * j67)) + (j70 * j83)) + (j73 * j126)) + (j76 * j81)) + j127) - j125) + j128;
        int i62 = ((int) j131) & 268435455;
        long j133 = (j43 * j15) + (j50 * j20) + (j13 * j25);
        long j134 = (j91 * j103) + (j96 * j108) + (j101 * j113) + (j106 * j117) + (j111 * j120);
        long j135 = (j131 >>> 28) + (((j133 + (((j76 * j55) + (j77 * j56)) + (j53 * j60))) + j134) - (((((j18 * j30) + (j23 * j35)) + (j28 * j40)) + (j33 * j45)) + (j38 * j48)));
        int i63 = ((int) j132) & 268435455;
        long j136 = (j132 >>> 28) + (((((((j59 * j64) + (j63 * j67)) + (j66 * j83)) + (j70 * j126)) + (j73 * j81)) + (((j115 * j88) + (j130 * j93)) + (j86 * j98))) - j133) + j134;
        int i64 = ((int) j135) & 268435455;
        long j137 = (j38 * j15) + (j43 * j20) + (j50 * j25) + (j13 * j30);
        long j138 = (j91 * j108) + (j96 * j113) + (j101 * j117) + (j106 * j120);
        long j139 = (j135 >>> 28) + (((j137 + ((((j73 * j55) + (j76 * j56)) + (j77 * j60)) + (j53 * j64))) + j138) - ((((j18 * j35) + (j23 * j40)) + (j28 * j45)) + (j33 * j48)));
        int i65 = ((int) j136) & 268435455;
        long j140 = (j136 >>> 28) + ((((((j59 * j67) + (j63 * j83)) + (j66 * j126)) + (j70 * j81)) + ((((j111 * j88) + (j115 * j93)) + (j130 * j98)) + (j86 * j103))) - j137) + j138;
        int i66 = ((int) j139) & 268435455;
        long j141 = (j33 * j15) + (j38 * j20) + (j43 * j25) + (j50 * j30) + (j13 * j35);
        long j142 = (j91 * j113) + (j96 * j117) + (j101 * j120);
        long j143 = (j139 >>> 28) + (((j141 + (((((j70 * j55) + (j73 * j56)) + (j76 * j60)) + (j77 * j64)) + (j53 * j67))) + j142) - (((j18 * j40) + (j23 * j45)) + (j28 * j48)));
        int i67 = ((int) j140) & 268435455;
        long j144 = (j140 >>> 28) + (((((j59 * j83) + (j63 * j126)) + (j66 * j81)) + (((((j106 * j88) + (j111 * j93)) + (j115 * j98)) + (j130 * j103)) + (j86 * j108))) - j141) + j142;
        int i68 = ((int) j143) & 268435455;
        long j145 = (j28 * j15) + (j33 * j20) + (j38 * j25) + (j43 * j30) + (j50 * j35) + (j13 * j40);
        long j146 = (j91 * j117) + (j96 * j120);
        long j147 = (j143 >>> 28) + (((j145 + ((((((j66 * j55) + (j70 * j56)) + (j73 * j60)) + (j76 * j64)) + (j77 * j67)) + (j53 * j83))) + j146) - ((j18 * j45) + (j23 * j48)));
        int i69 = ((int) j144) & 268435455;
        long j148 = (j144 >>> 28) + ((((j59 * j126) + (j63 * j81)) + ((((((j101 * j88) + (j106 * j93)) + (j111 * j98)) + (j115 * j103)) + (j130 * j108)) + (j86 * j113))) - j145) + j146;
        int i70 = ((int) j147) & 268435455;
        long j149 = (j23 * j15) + (j28 * j20) + (j33 * j25) + (j38 * j30) + (j43 * j35) + (j50 * j40) + (j13 * j45);
        long j150 = j91 * j120;
        long j151 = (j147 >>> 28) + (((j149 + (((((((j63 * j55) + (j66 * j56)) + (j70 * j60)) + (j73 * j64)) + (j76 * j67)) + (j77 * j83)) + (j53 * j126))) + j150) - (j18 * j48));
        int i71 = ((int) j148) & 268435455;
        long j152 = (j148 >>> 28) + (((j59 * j81) + (((((((j96 * j88) + (j101 * j93)) + (j106 * j98)) + (j111 * j103)) + (j115 * j108)) + (j130 * j113)) + (j86 * j117))) - j149) + j150;
        int i72 = ((int) j151) & 268435455;
        long j153 = (j15 * j18) + (j20 * j23) + (j28 * j25) + (j33 * j30) + (j38 * j35) + (j43 * j40) + (j50 * j45) + (j13 * j48);
        long j154 = (j151 >>> 28) + j153 + (j59 * j55) + (j56 * j63) + (j66 * j60) + (j70 * j64) + (j73 * j67) + (j76 * j83) + (j77 * j126) + (j53 * j81);
        long j155 = (j152 >>> 28) + (((((((((j91 * j88) + (j96 * j93)) + (j101 * j98)) + (j106 * j103)) + (j111 * j108)) + (j115 * j113)) + (j130 * j117)) + (j86 * j120)) - j153);
        long j156 = j155 >>> 28;
        long j157 = (j154 >>> 28) + j156 + ((long) i61);
        long j158 = j156 + ((long) i60);
        iArr3[0] = ((int) j158) & 268435455;
        iArr3[1] = i62 + ((int) (j158 >>> 28));
        iArr3[2] = i64;
        iArr3[3] = i66;
        iArr3[4] = i68;
        iArr3[5] = i70;
        iArr3[6] = i72;
        iArr3[7] = ((int) j154) & 268435455;
        iArr3[8] = ((int) j157) & 268435455;
        iArr3[9] = i63 + ((int) (j157 >>> 28));
        iArr3[10] = i65;
        iArr3[11] = i67;
        iArr3[12] = i69;
        iArr3[13] = i71;
        iArr3[14] = ((int) j152) & 268435455;
        iArr3[15] = ((int) j155) & 268435455;
    }

    public static void G(int[] iArr, int[] iArr2) {
        O(j(), iArr, iArr2);
    }

    public static void H(int[] iArr) {
        K(iArr, 1);
        K(iArr, -1);
    }

    public static void I(int[] iArr) {
        iArr[0] = 1;
        for (int i10 = 1; i10 < 16; i10++) {
            iArr[i10] = 0;
        }
    }

    private static void J(int[] iArr, int[] iArr2) {
        int[] j10 = j();
        M(iArr, j10);
        F(iArr, j10, j10);
        int[] j11 = j();
        M(j10, j11);
        F(iArr, j11, j11);
        int[] j12 = j();
        L(j11, 3, j12);
        F(j11, j12, j12);
        int[] j13 = j();
        L(j12, 3, j13);
        F(j11, j13, j13);
        int[] j14 = j();
        L(j13, 9, j14);
        F(j13, j14, j14);
        int[] j15 = j();
        M(j14, j15);
        F(iArr, j15, j15);
        int[] j16 = j();
        L(j15, 18, j16);
        F(j14, j16, j16);
        int[] j17 = j();
        L(j16, 37, j17);
        F(j16, j17, j17);
        int[] j18 = j();
        L(j17, 37, j18);
        F(j16, j18, j18);
        int[] j19 = j();
        L(j18, 111, j19);
        F(j18, j19, j19);
        int[] j20 = j();
        M(j19, j20);
        F(iArr, j20, j20);
        int[] j21 = j();
        L(j20, h.f95111k, j21);
        F(j21, j19, iArr2);
    }

    private static void K(int[] iArr, int i10) {
        int i11;
        int i12 = iArr[15];
        int i13 = i12 & 268435455;
        long j10 = (long) ((i12 >>> 28) + i10);
        int i14 = 0;
        long j11 = j10;
        while (true) {
            if (i14 >= 8) {
                break;
            }
            long j12 = j11 + (4294967295L & ((long) iArr[i14]));
            iArr[i14] = ((int) j12) & 268435455;
            j11 = j12 >> 28;
            i14++;
        }
        long j13 = j11 + j10;
        for (i11 = 8; i11 < 15; i11++) {
            long j14 = j13 + (((long) iArr[i11]) & 4294967295L);
            iArr[i11] = ((int) j14) & 268435455;
            j13 = j14 >> 28;
        }
        iArr[15] = i13 + ((int) j13);
    }

    public static void L(int[] iArr, int i10, int[] iArr2) {
        M(iArr, iArr2);
        while (true) {
            i10--;
            if (i10 > 0) {
                M(iArr2, iArr2);
            } else {
                return;
            }
        }
    }

    public static void M(int[] iArr, int[] iArr2) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = iArr[9];
        int i20 = iArr[10];
        int i21 = iArr[11];
        int i22 = iArr[12];
        int i23 = iArr[13];
        int i24 = iArr[14];
        int i25 = iArr[15];
        int i26 = i10 * 2;
        int i27 = i11 * 2;
        int i28 = i12 * 2;
        int i29 = i13 * 2;
        int i30 = i14 * 2;
        int i31 = i15 * 2;
        int i32 = i16 * 2;
        int i33 = i18 * 2;
        int i34 = i19 * 2;
        int i35 = i20 * 2;
        int i36 = i21 * 2;
        int i37 = i22 * 2;
        int i38 = i23 * 2;
        int i39 = i24 * 2;
        int i40 = i10 + i18;
        int i41 = i18;
        int i42 = i11 + i19;
        int i43 = i19;
        int i44 = i12 + i20;
        int i45 = i20;
        int i46 = i13 + i21;
        int i47 = i21;
        int i48 = i14 + i22;
        int i49 = i13;
        int i50 = i15 + i23;
        int i51 = i12;
        int i52 = i16 + i24;
        int i53 = i11;
        int i54 = i40 * 2;
        int i55 = i42 * 2;
        int i56 = i42;
        int i57 = i44 * 2;
        int i58 = i44;
        int i59 = i46 * 2;
        int i60 = i46;
        int i61 = i48 * 2;
        int i62 = i50 * 2;
        int i63 = i50;
        int i64 = i48;
        long j10 = (long) i10;
        long j11 = j10 * j10;
        long j12 = (long) i17;
        int i65 = i27;
        int i66 = i57;
        long j13 = (long) i65;
        long j14 = j12 * j13;
        long j15 = j13;
        long j16 = (long) i16;
        long j17 = j12;
        long j18 = (long) i28;
        long j19 = (long) i15;
        long j20 = j16;
        long j21 = (long) i29;
        long j22 = j19;
        long j23 = (long) i14;
        long j24 = j14 + (j16 * j18) + (j19 * j21) + (j23 * j23);
        long j25 = j23;
        long j26 = (long) i41;
        long j27 = j21;
        long j28 = (long) i25;
        long j29 = j18;
        long j30 = (long) i34;
        long j31 = j28 * j30;
        int i67 = i52 * 2;
        long j32 = (long) i24;
        long j33 = j30;
        long j34 = (long) i35;
        long j35 = j31 + (j32 * j34);
        long j36 = j32;
        long j37 = (long) i23;
        long j38 = j34;
        long j39 = (long) i36;
        long j40 = j35 + (j37 * j39);
        long j41 = j37;
        long j42 = (long) i22;
        long j43 = j42;
        long j44 = (long) i40;
        long j45 = j39;
        long j46 = (long) (i17 + i25);
        long j47 = ((long) i55) & 4294967295L;
        long j48 = j46 * j47;
        long j49 = (long) i52;
        long j50 = j47;
        long j51 = ((long) i66) & 4294967295L;
        long j52 = j48 + (j49 * j51);
        long j53 = j49;
        long j54 = (long) i63;
        int i68 = i67;
        long j55 = ((long) i59) & 4294967295L;
        int i69 = i64;
        long j56 = j54;
        long j57 = (long) i69;
        long j58 = j52 + (j54 * j55) + (j57 * j57);
        long j59 = ((j11 + (j26 * j26)) + j58) - j24;
        long j60 = (((j40 + (j42 * j42)) + (j44 * j44)) - j11) + j58;
        int i70 = ((int) j59) & 268435455;
        int i71 = ((int) j60) & 268435455;
        int i72 = i53;
        long j61 = j57;
        long j62 = (long) i72;
        long j63 = j60 >>> 28;
        long j64 = (long) i26;
        long j65 = j62 * j64;
        long j66 = j62;
        long j67 = (long) i30;
        long j68 = (j17 * j29) + (j20 * j27) + (j22 * j67);
        long j69 = j67;
        long j70 = (long) i43;
        long j71 = j64;
        long j72 = (long) i33;
        long j73 = j70 * j72;
        long j74 = (j28 * j38) + (j36 * j45);
        long j75 = j28;
        long j76 = (long) i37;
        long j77 = j74 + (j41 * j76);
        long j78 = j76;
        long j79 = (long) i56;
        int i73 = i54;
        long j80 = j70;
        long j81 = ((long) i73) & 4294967295L;
        long j82 = (j46 * j51) + (j53 * j55);
        long j83 = j51;
        long j84 = ((long) i61) & 4294967295L;
        long j85 = j82 + (j56 * j84);
        long j86 = (j59 >>> 28) + (((j65 + j73) + j85) - j68);
        int i74 = i68;
        long j87 = j63 + ((j77 + (j79 * j81)) - j65) + j85;
        long j88 = j87 >>> 28;
        int i75 = ((int) j86) & 268435455;
        long j89 = (long) i51;
        long j90 = (j89 * j71) + (j66 * j66);
        long j91 = j89;
        long j92 = (long) i45;
        long j93 = (j92 * j72) + (j80 * j80);
        long j94 = j92;
        long j95 = (long) i58;
        long j96 = (j95 * j81) + (j79 * j79);
        long j97 = (j46 * j55) + (j53 * j84) + (j56 * j56);
        long j98 = ((j90 + j93) + j97) - (((j17 * j27) + (j20 * j69)) + (j22 * j22));
        long j99 = (j86 >>> 28) + j98;
        long j100 = j88 + (((((j75 * j45) + (j36 * j78)) + (j41 * j41)) + j96) - j90) + j97;
        int i76 = ((int) j99) & 268435455;
        int i77 = ((int) j100) & 268435455;
        int i78 = i49;
        int i79 = ((int) j87) & 268435455;
        long j101 = (long) i78;
        long j102 = (j101 * j71) + (j91 * j15);
        long j103 = j101;
        long j104 = (long) i31;
        long j105 = (j17 * j69) + (j20 * j104);
        long j106 = j104;
        long j107 = (long) i47;
        long j108 = (j107 * j72) + (j94 * j33);
        long j109 = j75 * j78;
        long j110 = j107;
        long j111 = (long) i38;
        long j112 = j109 + (j36 * j111);
        long j113 = j111;
        long j114 = (long) i60;
        long j115 = j84 * j46;
        long j116 = j46;
        long j117 = ((long) i62) & 4294967295L;
        long j118 = j115 + (j53 * j117);
        long j119 = (j99 >>> 28) + (((j102 + j108) + j118) - j105);
        long j120 = (j100 >>> 28) + ((j112 + ((j114 * j81) + (j95 * j50))) - j102) + j118;
        long j121 = (j25 * j71) + (j103 * j15) + (j91 * j91);
        long j122 = (j61 * j81) + (j114 * j50) + (j95 * j95);
        long j123 = (j116 * j117) + (j53 * j53);
        long j124 = (j119 >>> 28) + (((j121 + (((j43 * j72) + (j110 * j33)) + (j94 * j94))) + j123) - ((j17 * j106) + (j20 * j20)));
        int i80 = ((int) j120) & 268435455;
        long j125 = (j120 >>> 28) + ((((j75 * j113) + (j36 * j36)) + j122) - j121) + j123;
        long j126 = (j22 * j71) + (j25 * j15) + (j103 * j29);
        int i81 = i32;
        int i82 = ((int) j125) & 268435455;
        int i83 = ((int) j124) & 268435455;
        int i84 = i39;
        int i85 = ((int) j119) & 268435455;
        long j127 = (j56 * j81) + (j61 * j50) + (j114 * j83);
        long j128 = j114;
        long j129 = (((long) i74) & 4294967295L) * j116;
        long j130 = (j124 >>> 28) + (((j126 + (((j41 * j72) + (j43 * j33)) + (j110 * j38))) + j129) - (((long) i81) * j17));
        long j131 = (j125 >>> 28) + (((((long) i84) * j75) + j127) - j126) + j129;
        long j132 = (j20 * j71) + (j22 * j15) + (j25 * j29) + (j103 * j103);
        long j133 = (j53 * j81) + (j56 * j50) + (j61 * j83) + (j128 * j128);
        long j134 = j116 * j116;
        long j135 = (j130 >>> 28) + (((j132 + ((((j36 * j72) + (j41 * j33)) + (j43 * j38)) + (j110 * j110))) + j134) - (j17 * j17));
        long j136 = (j131 >>> 28) + (((j75 * j75) + j133) - j132) + j134;
        long j137 = (j17 * j71) + (j20 * j15) + (j22 * j29) + (j25 * j27);
        long j138 = (j135 >>> 28) + (j72 * j75) + (j36 * j33) + (j41 * j38) + (j43 * j45) + j137;
        long j139 = (j136 >>> 28) + (((((j81 * j116) + (j53 * j50)) + (j56 * j83)) + (j61 * j55)) - j137);
        long j140 = j139 >>> 28;
        long j141 = (j138 >>> 28) + j140 + ((long) i71);
        long j142 = j140 + ((long) i70);
        iArr2[0] = ((int) j142) & 268435455;
        iArr2[1] = i75 + ((int) (j142 >>> 28));
        iArr2[2] = i76;
        iArr2[3] = i85;
        iArr2[4] = i83;
        iArr2[5] = ((int) j130) & 268435455;
        iArr2[6] = ((int) j135) & 268435455;
        iArr2[7] = ((int) j138) & 268435455;
        iArr2[8] = ((int) j141) & 268435455;
        iArr2[9] = i79 + ((int) (j141 >>> 28));
        iArr2[10] = i77;
        iArr2[11] = i80;
        iArr2[12] = i82;
        iArr2[13] = ((int) j131) & 268435455;
        iArr2[14] = ((int) j136) & 268435455;
        iArr2[15] = ((int) j139) & 268435455;
    }

    public static boolean N(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] j10 = j();
        int[] j11 = j();
        M(iArr, j10);
        F(j10, iArr2, j10);
        M(j10, j11);
        F(j10, iArr, j10);
        F(j11, iArr, j11);
        F(j11, iArr2, j11);
        int[] j12 = j();
        J(j11, j12);
        F(j12, j10, j12);
        int[] j13 = j();
        M(j12, j13);
        F(j13, iArr2, j13);
        O(iArr, j13, j13);
        H(j13);
        if (!D(j13)) {
            return false;
        }
        i(j12, 0, iArr3, 0);
        return true;
    }

    public static void O(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = iArr[9];
        int i20 = iArr[10];
        int i21 = iArr[11];
        int i22 = iArr[12];
        int i23 = iArr[13];
        int i24 = iArr[14];
        int i25 = iArr[15];
        int i26 = iArr2[0];
        int i27 = iArr2[1];
        int i28 = iArr2[2];
        int i29 = iArr2[3];
        int i30 = iArr2[4];
        int i31 = iArr2[5];
        int i32 = iArr2[6];
        int i33 = iArr2[7];
        int i34 = iArr2[8];
        int i35 = iArr2[9];
        int i36 = iArr2[10];
        int i37 = iArr2[11];
        int i38 = iArr2[12];
        int i39 = iArr2[13];
        int i40 = (i11 + 536870910) - i27;
        int i41 = (i15 + 536870910) - i31;
        int i42 = (i19 + 536870910) - i35;
        int i43 = (i23 + 536870910) - i39;
        int i44 = ((i12 + 536870910) - i28) + (i40 >>> 28);
        int i45 = ((i16 + 536870910) - i32) + (i41 >>> 28);
        int i46 = ((i20 + 536870910) - i36) + (i42 >>> 28);
        int i47 = ((i24 + 536870910) - iArr2[14]) + (i43 >>> 28);
        int i48 = ((i13 + 536870910) - i29) + (i44 >>> 28);
        int i49 = ((i17 + 536870910) - i33) + (i45 >>> 28);
        int i50 = ((i21 + 536870910) - i37) + (i46 >>> 28);
        int i51 = ((i25 + 536870910) - iArr2[15]) + (i47 >>> 28);
        int i52 = i51 >>> 28;
        int i53 = ((i10 + 536870910) - i26) + i52;
        int i54 = ((i14 + 536870910) - i30) + (i48 >>> 28);
        int i55 = ((i18 + 536870908) - i34) + i52 + (i49 >>> 28);
        int i56 = ((i22 + 536870910) - i38) + (i50 >>> 28);
        iArr3[0] = i53 & 268435455;
        iArr3[1] = (i40 & 268435455) + (i53 >>> 28);
        iArr3[2] = i44 & 268435455;
        iArr3[3] = i48 & 268435455;
        iArr3[4] = i54 & 268435455;
        iArr3[5] = (i41 & 268435455) + (i54 >>> 28);
        iArr3[6] = i45 & 268435455;
        iArr3[7] = i49 & 268435455;
        iArr3[8] = i55 & 268435455;
        iArr3[9] = (i42 & 268435455) + (i55 >>> 28);
        iArr3[10] = i46 & 268435455;
        iArr3[11] = i50 & 268435455;
        iArr3[12] = i56 & 268435455;
        iArr3[13] = (i43 & 268435455) + (i56 >>> 28);
        iArr3[14] = i47 & 268435455;
        iArr3[15] = i51 & 268435455;
    }

    public static void P(int[] iArr) {
        int[] j10 = j();
        j10[0] = 1;
        O(iArr, j10, iArr);
    }

    public static void Q(int[] iArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            iArr[i10] = 0;
        }
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i10 = 0; i10 < 16; i10++) {
            iArr3[i10] = iArr[i10] + iArr2[i10];
        }
    }

    public static void b(int[] iArr) {
        iArr[0] = iArr[0] + 1;
    }

    public static void c(int[] iArr, int i10) {
        iArr[i10] = iArr[i10] + 1;
    }

    public static int d(int[] iArr, int[] iArr2) {
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            i10 |= iArr[i11] ^ iArr2[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static boolean e(int[] iArr, int[] iArr2) {
        return d(iArr, iArr2) != 0;
    }

    public static void f(int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = iArr[9];
        int i20 = iArr[10];
        int i21 = iArr[11];
        int i22 = iArr[12];
        int i23 = iArr[13];
        int i24 = i11 + (i10 >>> 28);
        int i25 = i15 + (i14 >>> 28);
        int i26 = i19 + (i18 >>> 28);
        int i27 = i23 + (i22 >>> 28);
        int i28 = i12 + (i24 >>> 28);
        int i29 = i16 + (i25 >>> 28);
        int i30 = i20 + (i26 >>> 28);
        int i31 = iArr[14] + (i27 >>> 28);
        int i32 = i13 + (i28 >>> 28);
        int i33 = i17 + (i29 >>> 28);
        int i34 = i21 + (i30 >>> 28);
        int i35 = iArr[15] + (i31 >>> 28);
        int i36 = i35 >>> 28;
        int i37 = (i10 & 268435455) + i36;
        int i38 = (i14 & 268435455) + (i32 >>> 28);
        int i39 = (i18 & 268435455) + i36 + (i33 >>> 28);
        int i40 = (i22 & 268435455) + (i34 >>> 28);
        iArr[0] = i37 & 268435455;
        iArr[1] = (i24 & 268435455) + (i37 >>> 28);
        iArr[2] = i28 & 268435455;
        iArr[3] = i32 & 268435455;
        iArr[4] = i38 & 268435455;
        iArr[5] = (i25 & 268435455) + (i38 >>> 28);
        iArr[6] = i29 & 268435455;
        iArr[7] = i33 & 268435455;
        iArr[8] = i39 & 268435455;
        iArr[9] = (i26 & 268435455) + (i39 >>> 28);
        iArr[10] = i30 & 268435455;
        iArr[11] = i34 & 268435455;
        iArr[12] = i40 & 268435455;
        iArr[13] = (i27 & 268435455) + (i40 >>> 28);
        iArr[14] = i31 & 268435455;
        iArr[15] = i35 & 268435455;
    }

    public static void g(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        for (int i13 = 0; i13 < 16; i13++) {
            int i14 = i12 + i13;
            int i15 = iArr2[i14];
            iArr2[i14] = i15 ^ ((iArr[i11 + i13] ^ i15) & i10);
        }
    }

    public static void h(int i10, int[] iArr) {
        int[] j10 = j();
        O(j10, iArr, j10);
        g(-i10, j10, 0, iArr, 0);
    }

    public static void i(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 0; i12 < 16; i12++) {
            iArr2[i11 + i12] = iArr[i10 + i12];
        }
    }

    public static int[] j() {
        return new int[16];
    }

    public static int[] k(int i10) {
        return new int[(i10 * 16)];
    }

    public static void l(int i10, int[] iArr, int[] iArr2) {
        int i11 = 0 - i10;
        for (int i12 = 0; i12 < 16; i12++) {
            int i13 = iArr[i12];
            int i14 = iArr2[i12];
            int i15 = (i13 ^ i14) & i11;
            iArr[i12] = i13 ^ i15;
            iArr2[i12] = i14 ^ i15;
        }
    }

    public static void m(byte[] bArr, int i10, int[] iArr) {
        r(bArr, i10, iArr, 0);
        r(bArr, i10 + 7, iArr, 2);
        r(bArr, i10 + 14, iArr, 4);
        r(bArr, i10 + 21, iArr, 6);
        r(bArr, i10 + 28, iArr, 8);
        r(bArr, i10 + 35, iArr, 10);
        r(bArr, i10 + 42, iArr, 12);
        r(bArr, i10 + 49, iArr, 14);
    }

    public static void n(int[] iArr, int i10, int[] iArr2) {
        o(iArr, i10, iArr2, 0);
        o(iArr, i10 + 7, iArr2, 8);
    }

    private static void o(int[] iArr, int i10, int[] iArr2, int i11) {
        int i12 = iArr[i10 + 0];
        int i13 = iArr[i10 + 1];
        int i14 = iArr[i10 + 2];
        int i15 = iArr[i10 + 3];
        int i16 = iArr[i10 + 4];
        int i17 = iArr[i10 + 5];
        int i18 = iArr[i10 + 6];
        iArr2[i11 + 0] = i12 & 268435455;
        iArr2[i11 + 1] = ((i12 >>> 28) | (i13 << 4)) & 268435455;
        iArr2[i11 + 2] = ((i13 >>> 24) | (i14 << 8)) & 268435455;
        iArr2[i11 + 3] = ((i14 >>> 20) | (i15 << 12)) & 268435455;
        iArr2[i11 + 4] = ((i15 >>> 16) | (i16 << 16)) & 268435455;
        iArr2[i11 + 5] = ((i16 >>> 12) | (i17 << 20)) & 268435455;
        iArr2[i11 + 6] = ((i17 >>> 8) | (i18 << 24)) & 268435455;
        iArr2[i11 + 7] = i18 >>> 4;
    }

    private static int p(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        return ((bArr[i11 + 1] & 255) << 16) | (bArr[i10] & 255) | ((bArr[i11] & 255) << 8);
    }

    private static int q(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        return (bArr[i12 + 1] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i11] & 255) << 8) | ((bArr[i12] & 255) << 16);
    }

    private static void r(byte[] bArr, int i10, int[] iArr, int i11) {
        int q10 = q(bArr, i10);
        int p10 = p(bArr, i10 + 4);
        iArr[i11] = 268435455 & q10;
        iArr[i11 + 1] = (p10 << 4) | (q10 >>> 28);
    }

    public static void s(int[] iArr, byte[] bArr, int i10) {
        x(iArr, 0, bArr, i10);
        x(iArr, 2, bArr, i10 + 7);
        x(iArr, 4, bArr, i10 + 14);
        x(iArr, 6, bArr, i10 + 21);
        x(iArr, 8, bArr, i10 + 28);
        x(iArr, 10, bArr, i10 + 35);
        x(iArr, 12, bArr, i10 + 42);
        x(iArr, 14, bArr, i10 + 49);
    }

    public static void t(int[] iArr, int[] iArr2, int i10) {
        u(iArr, 0, iArr2, i10);
        u(iArr, 8, iArr2, i10 + 7);
    }

    private static void u(int[] iArr, int i10, int[] iArr2, int i11) {
        int i12 = iArr[i10 + 0];
        int i13 = iArr[i10 + 1];
        int i14 = iArr[i10 + 2];
        int i15 = iArr[i10 + 3];
        int i16 = iArr[i10 + 4];
        int i17 = iArr[i10 + 5];
        int i18 = iArr[i10 + 6];
        int i19 = iArr[i10 + 7];
        iArr2[i11 + 0] = i12 | (i13 << 28);
        iArr2[i11 + 1] = (i13 >>> 4) | (i14 << 24);
        iArr2[i11 + 2] = (i14 >>> 8) | (i15 << 20);
        iArr2[i11 + 3] = (i15 >>> 12) | (i16 << 16);
        iArr2[i11 + 4] = (i16 >>> 16) | (i17 << 12);
        iArr2[i11 + 5] = (i17 >>> 20) | (i18 << 8);
        iArr2[i11 + 6] = (i19 << 4) | (i18 >>> 24);
    }

    private static void v(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        int i12 = i11 + 1;
        bArr[i12] = (byte) (i10 >>> 8);
        bArr[i12 + 1] = (byte) (i10 >>> 16);
    }

    private static void w(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        int i12 = i11 + 1;
        bArr[i12] = (byte) (i10 >>> 8);
        int i13 = i12 + 1;
        bArr[i13] = (byte) (i10 >>> 16);
        bArr[i13 + 1] = (byte) (i10 >>> 24);
    }

    private static void x(int[] iArr, int i10, byte[] bArr, int i11) {
        int i12 = iArr[i10];
        int i13 = iArr[i10 + 1];
        w((i13 << 28) | i12, bArr, i11);
        v(i13 >>> 4, bArr, i11 + 4);
    }

    public static void y(int[] iArr, int[] iArr2) {
        int[] j10 = j();
        int[] iArr3 = new int[14];
        i(iArr, 0, j10, 0);
        H(j10);
        t(j10, iArr3, 0);
        c.l(f100320d, iArr3, iArr3);
        n(iArr3, 0, iArr2);
    }

    public static void z(int[] iArr, int[] iArr2) {
        int[] j10 = j();
        int[] iArr3 = new int[14];
        i(iArr, 0, j10, 0);
        H(j10);
        t(j10, iArr3, 0);
        c.m(f100320d, iArr3, iArr3);
        n(iArr3, 0, iArr2);
    }
}
