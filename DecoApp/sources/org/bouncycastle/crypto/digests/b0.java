package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.util.m;

public class b0 extends l {

    /* renamed from: q  reason: collision with root package name */
    private static final int f34233q = 40;

    /* renamed from: e  reason: collision with root package name */
    private int f34234e;

    /* renamed from: f  reason: collision with root package name */
    private int f34235f;

    /* renamed from: g  reason: collision with root package name */
    private int f34236g;

    /* renamed from: h  reason: collision with root package name */
    private int f34237h;

    /* renamed from: i  reason: collision with root package name */
    private int f34238i;

    /* renamed from: j  reason: collision with root package name */
    private int f34239j;

    /* renamed from: k  reason: collision with root package name */
    private int f34240k;

    /* renamed from: l  reason: collision with root package name */
    private int f34241l;

    /* renamed from: m  reason: collision with root package name */
    private int f34242m;

    /* renamed from: n  reason: collision with root package name */
    private int f34243n;

    /* renamed from: o  reason: collision with root package name */
    private int[] f34244o = new int[16];

    /* renamed from: p  reason: collision with root package name */
    private int f34245p;

    public b0() {
        reset();
    }

    public b0(b0 b0Var) {
        super((l) b0Var);
        p(b0Var);
    }

    private int o(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private void p(b0 b0Var) {
        super.c(b0Var);
        this.f34234e = b0Var.f34234e;
        this.f34235f = b0Var.f34235f;
        this.f34236g = b0Var.f34236g;
        this.f34237h = b0Var.f34237h;
        this.f34238i = b0Var.f34238i;
        this.f34239j = b0Var.f34239j;
        this.f34240k = b0Var.f34240k;
        this.f34241l = b0Var.f34241l;
        this.f34242m = b0Var.f34242m;
        this.f34243n = b0Var.f34243n;
        int[] iArr = b0Var.f34244o;
        System.arraycopy(iArr, 0, this.f34244o, 0, iArr.length);
        this.f34245p = b0Var.f34245p;
    }

    private int q(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    private int r(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    private int s(int i10, int i11, int i12) {
        return (i10 | (~i11)) ^ i12;
    }

    private int t(int i10, int i11, int i12) {
        return (i10 & i12) | (i11 & (~i12));
    }

    private int u(int i10, int i11, int i12) {
        return i10 ^ (i11 | (~i12));
    }

    private void v(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public String b() {
        return "RIPEMD320";
    }

    public m copy() {
        return new b0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        j();
        v(this.f34234e, bArr, i10);
        v(this.f34235f, bArr, i10 + 4);
        v(this.f34236g, bArr, i10 + 8);
        v(this.f34237h, bArr, i10 + 12);
        v(this.f34238i, bArr, i10 + 16);
        v(this.f34239j, bArr, i10 + 20);
        v(this.f34240k, bArr, i10 + 24);
        v(this.f34241l, bArr, i10 + 28);
        v(this.f34242m, bArr, i10 + 32);
        v(this.f34243n, bArr, i10 + 36);
        reset();
        return 40;
    }

    public int e() {
        return 40;
    }

    public void i(m mVar) {
        p((b0) mVar);
    }

    /* access modifiers changed from: protected */
    public void l() {
        int i10 = this.f34234e;
        int i11 = this.f34235f;
        int i12 = this.f34236g;
        int i13 = this.f34237h;
        int i14 = this.f34238i;
        int i15 = this.f34239j;
        int i16 = this.f34240k;
        int i17 = this.f34241l;
        int i18 = this.f34242m;
        int i19 = this.f34243n;
        int o10 = o(i10 + q(i11, i12, i13) + this.f34244o[0], 11) + i14;
        int o11 = o(i12, 10);
        int o12 = o(i14 + q(o10, i11, o11) + this.f34244o[1], 14) + i13;
        int o13 = o(i11, 10);
        int o14 = o(i13 + q(o12, o10, o13) + this.f34244o[2], 15) + o11;
        int o15 = o(o10, 10);
        int o16 = o(o11 + q(o14, o12, o15) + this.f34244o[3], 12) + o13;
        int o17 = o(o12, 10);
        int o18 = o(o13 + q(o16, o14, o17) + this.f34244o[4], 5) + o15;
        int o19 = o(o14, 10);
        int o20 = o(o15 + q(o18, o16, o19) + this.f34244o[5], 8) + o17;
        int o21 = o(o16, 10);
        int o22 = o(o17 + q(o20, o18, o21) + this.f34244o[6], 7) + o19;
        int o23 = o(o18, 10);
        int o24 = o(o19 + q(o22, o20, o23) + this.f34244o[7], 9) + o21;
        int o25 = o(o20, 10);
        int o26 = o(o21 + q(o24, o22, o25) + this.f34244o[8], 11) + o23;
        int o27 = o(o22, 10);
        int o28 = o(o23 + q(o26, o24, o27) + this.f34244o[9], 13) + o25;
        int o29 = o(o24, 10);
        int o30 = o(o25 + q(o28, o26, o29) + this.f34244o[10], 14) + o27;
        int o31 = o(o26, 10);
        int o32 = o(o27 + q(o30, o28, o31) + this.f34244o[11], 15) + o29;
        int o33 = o(o28, 10);
        int o34 = o(o29 + q(o32, o30, o33) + this.f34244o[12], 6) + o31;
        int o35 = o(o30, 10);
        int o36 = o(o31 + q(o34, o32, o35) + this.f34244o[13], 7) + o33;
        int o37 = o(o32, 10);
        int o38 = o(o33 + q(o36, o34, o37) + this.f34244o[14], 9) + o35;
        int o39 = o(o34, 10);
        int o40 = o(o35 + q(o38, o36, o39) + this.f34244o[15], 8) + o37;
        int o41 = o(o36, 10);
        int o42 = o(i15 + u(i16, i17, i18) + this.f34244o[5] + 1352829926, 8) + i19;
        int o43 = o(i17, 10);
        int o44 = o(i19 + u(o42, i16, o43) + this.f34244o[14] + 1352829926, 9) + i18;
        int o45 = o(i16, 10);
        int o46 = o(i18 + u(o44, o42, o45) + this.f34244o[7] + 1352829926, 9) + o43;
        int o47 = o(o42, 10);
        int o48 = o(o43 + u(o46, o44, o47) + this.f34244o[0] + 1352829926, 11) + o45;
        int o49 = o(o44, 10);
        int o50 = o(o45 + u(o48, o46, o49) + this.f34244o[9] + 1352829926, 13) + o47;
        int o51 = o(o46, 10);
        int o52 = o(o47 + u(o50, o48, o51) + this.f34244o[2] + 1352829926, 15) + o49;
        int o53 = o(o48, 10);
        int o54 = o(o49 + u(o52, o50, o53) + this.f34244o[11] + 1352829926, 15) + o51;
        int o55 = o(o50, 10);
        int o56 = o(o51 + u(o54, o52, o55) + this.f34244o[4] + 1352829926, 5) + o53;
        int o57 = o(o52, 10);
        int o58 = o(o53 + u(o56, o54, o57) + this.f34244o[13] + 1352829926, 7) + o55;
        int o59 = o(o54, 10);
        int o60 = o(o55 + u(o58, o56, o59) + this.f34244o[6] + 1352829926, 7) + o57;
        int o61 = o(o56, 10);
        int o62 = o(o57 + u(o60, o58, o61) + this.f34244o[15] + 1352829926, 8) + o59;
        int o63 = o(o58, 10);
        int o64 = o(o59 + u(o62, o60, o63) + this.f34244o[8] + 1352829926, 11) + o61;
        int o65 = o(o60, 10);
        int o66 = o(o61 + u(o64, o62, o65) + this.f34244o[1] + 1352829926, 14) + o63;
        int o67 = o(o62, 10);
        int o68 = o(o63 + u(o66, o64, o67) + this.f34244o[10] + 1352829926, 14) + o65;
        int o69 = o(o64, 10);
        int o70 = o(o65 + u(o68, o66, o69) + this.f34244o[3] + 1352829926, 12) + o67;
        int o71 = o(o66, 10);
        int o72 = o(o67 + u(o70, o68, o71) + this.f34244o[12] + 1352829926, 6) + o69;
        int o73 = o(o68, 10);
        int o74 = o(o37 + r(o72, o38, o41) + this.f34244o[7] + 1518500249, 7) + o39;
        int o75 = o(o38, 10);
        int o76 = o(o39 + r(o74, o72, o75) + this.f34244o[4] + 1518500249, 6) + o41;
        int o77 = o(o72, 10);
        int o78 = o(o41 + r(o76, o74, o77) + this.f34244o[13] + 1518500249, 8) + o75;
        int o79 = o(o74, 10);
        int o80 = o(o75 + r(o78, o76, o79) + this.f34244o[1] + 1518500249, 13) + o77;
        int o81 = o(o76, 10);
        int o82 = o(o77 + r(o80, o78, o81) + this.f34244o[10] + 1518500249, 11) + o79;
        int o83 = o(o78, 10);
        int o84 = o(o79 + r(o82, o80, o83) + this.f34244o[6] + 1518500249, 9) + o81;
        int o85 = o(o80, 10);
        int o86 = o(o81 + r(o84, o82, o85) + this.f34244o[15] + 1518500249, 7) + o83;
        int o87 = o(o82, 10);
        int o88 = o(o83 + r(o86, o84, o87) + this.f34244o[3] + 1518500249, 15) + o85;
        int o89 = o(o84, 10);
        int o90 = o(o85 + r(o88, o86, o89) + this.f34244o[12] + 1518500249, 7) + o87;
        int o91 = o(o86, 10);
        int o92 = o(o87 + r(o90, o88, o91) + this.f34244o[0] + 1518500249, 12) + o89;
        int o93 = o(o88, 10);
        int o94 = o(o89 + r(o92, o90, o93) + this.f34244o[9] + 1518500249, 15) + o91;
        int o95 = o(o90, 10);
        int o96 = o(o91 + r(o94, o92, o95) + this.f34244o[5] + 1518500249, 9) + o93;
        int o97 = o(o92, 10);
        int o98 = o(o93 + r(o96, o94, o97) + this.f34244o[2] + 1518500249, 11) + o95;
        int o99 = o(o94, 10);
        int o100 = o(o95 + r(o98, o96, o99) + this.f34244o[14] + 1518500249, 7) + o97;
        int o101 = o(o96, 10);
        int o102 = o(o97 + r(o100, o98, o101) + this.f34244o[11] + 1518500249, 13) + o99;
        int o103 = o(o98, 10);
        int o104 = o(o99 + r(o102, o100, o103) + this.f34244o[8] + 1518500249, 12) + o101;
        int o105 = o(o100, 10);
        int o106 = o(o69 + t(o40, o70, o73) + this.f34244o[6] + 1548603684, 9) + o71;
        int o107 = o(o70, 10);
        int o108 = o(o71 + t(o106, o40, o107) + this.f34244o[11] + 1548603684, 13) + o73;
        int o109 = o(o40, 10);
        int o110 = o(o73 + t(o108, o106, o109) + this.f34244o[3] + 1548603684, 15) + o107;
        int o111 = o(o106, 10);
        int o112 = o(o107 + t(o110, o108, o111) + this.f34244o[7] + 1548603684, 7) + o109;
        int o113 = o(o108, 10);
        int o114 = o(o109 + t(o112, o110, o113) + this.f34244o[0] + 1548603684, 12) + o111;
        int o115 = o(o110, 10);
        int o116 = o(o111 + t(o114, o112, o115) + this.f34244o[13] + 1548603684, 8) + o113;
        int o117 = o(o112, 10);
        int o118 = o(o113 + t(o116, o114, o117) + this.f34244o[5] + 1548603684, 9) + o115;
        int o119 = o(o114, 10);
        int o120 = o(o115 + t(o118, o116, o119) + this.f34244o[10] + 1548603684, 11) + o117;
        int o121 = o(o116, 10);
        int o122 = o(o117 + t(o120, o118, o121) + this.f34244o[14] + 1548603684, 7) + o119;
        int o123 = o(o118, 10);
        int o124 = o(o119 + t(o122, o120, o123) + this.f34244o[15] + 1548603684, 7) + o121;
        int o125 = o(o120, 10);
        int o126 = o(o121 + t(o124, o122, o125) + this.f34244o[8] + 1548603684, 12) + o123;
        int o127 = o(o122, 10);
        int o128 = o(o123 + t(o126, o124, o127) + this.f34244o[12] + 1548603684, 7) + o125;
        int o129 = o(o124, 10);
        int o130 = o(o125 + t(o128, o126, o129) + this.f34244o[4] + 1548603684, 6) + o127;
        int o131 = o(o126, 10);
        int o132 = o(o127 + t(o130, o128, o131) + this.f34244o[9] + 1548603684, 15) + o129;
        int o133 = o(o128, 10);
        int o134 = o(o129 + t(o132, o130, o133) + this.f34244o[1] + 1548603684, 13) + o131;
        int o135 = o(o130, 10);
        int o136 = o(o131 + t(o134, o132, o135) + this.f34244o[2] + 1548603684, 11) + o133;
        int o137 = o(o132, 10);
        int o138 = o(o101 + s(o104, o102, o137) + this.f34244o[3] + 1859775393, 11) + o103;
        int o139 = o(o102, 10);
        int o140 = o(o103 + s(o138, o104, o139) + this.f34244o[10] + 1859775393, 13) + o137;
        int o141 = o(o104, 10);
        int o142 = o(o137 + s(o140, o138, o141) + this.f34244o[14] + 1859775393, 6) + o139;
        int o143 = o(o138, 10);
        int o144 = o(o139 + s(o142, o140, o143) + this.f34244o[4] + 1859775393, 7) + o141;
        int o145 = o(o140, 10);
        int o146 = o(o141 + s(o144, o142, o145) + this.f34244o[9] + 1859775393, 14) + o143;
        int o147 = o(o142, 10);
        int o148 = o(o143 + s(o146, o144, o147) + this.f34244o[15] + 1859775393, 9) + o145;
        int o149 = o(o144, 10);
        int o150 = o(o145 + s(o148, o146, o149) + this.f34244o[8] + 1859775393, 13) + o147;
        int o151 = o(o146, 10);
        int o152 = o(o147 + s(o150, o148, o151) + this.f34244o[1] + 1859775393, 15) + o149;
        int o153 = o(o148, 10);
        int o154 = o(o149 + s(o152, o150, o153) + this.f34244o[2] + 1859775393, 14) + o151;
        int o155 = o(o150, 10);
        int o156 = o(o151 + s(o154, o152, o155) + this.f34244o[7] + 1859775393, 8) + o153;
        int o157 = o(o152, 10);
        int o158 = o(o153 + s(o156, o154, o157) + this.f34244o[0] + 1859775393, 13) + o155;
        int o159 = o(o154, 10);
        int o160 = o(o155 + s(o158, o156, o159) + this.f34244o[6] + 1859775393, 6) + o157;
        int o161 = o(o156, 10);
        int o162 = o(o157 + s(o160, o158, o161) + this.f34244o[13] + 1859775393, 5) + o159;
        int o163 = o(o158, 10);
        int o164 = o(o159 + s(o162, o160, o163) + this.f34244o[11] + 1859775393, 12) + o161;
        int o165 = o(o160, 10);
        int o166 = o(o161 + s(o164, o162, o165) + this.f34244o[5] + 1859775393, 7) + o163;
        int o167 = o(o162, 10);
        int o168 = o(o163 + s(o166, o164, o167) + this.f34244o[12] + 1859775393, 5) + o165;
        int o169 = o(o164, 10);
        int o170 = o(o133 + s(o136, o134, o105) + this.f34244o[15] + 1836072691, 9) + o135;
        int o171 = o(o134, 10);
        int o172 = o(o135 + s(o170, o136, o171) + this.f34244o[5] + 1836072691, 7) + o105;
        int o173 = o(o136, 10);
        int o174 = o(o105 + s(o172, o170, o173) + this.f34244o[1] + 1836072691, 15) + o171;
        int o175 = o(o170, 10);
        int o176 = o(o171 + s(o174, o172, o175) + this.f34244o[3] + 1836072691, 11) + o173;
        int o177 = o(o172, 10);
        int o178 = o(o173 + s(o176, o174, o177) + this.f34244o[7] + 1836072691, 8) + o175;
        int o179 = o(o174, 10);
        int o180 = o(o175 + s(o178, o176, o179) + this.f34244o[14] + 1836072691, 6) + o177;
        int o181 = o(o176, 10);
        int o182 = o(o177 + s(o180, o178, o181) + this.f34244o[6] + 1836072691, 6) + o179;
        int o183 = o(o178, 10);
        int o184 = o(o179 + s(o182, o180, o183) + this.f34244o[9] + 1836072691, 14) + o181;
        int o185 = o(o180, 10);
        int o186 = o(o181 + s(o184, o182, o185) + this.f34244o[11] + 1836072691, 12) + o183;
        int o187 = o(o182, 10);
        int o188 = o(o183 + s(o186, o184, o187) + this.f34244o[8] + 1836072691, 13) + o185;
        int o189 = o(o184, 10);
        int o190 = o(o185 + s(o188, o186, o189) + this.f34244o[12] + 1836072691, 5) + o187;
        int o191 = o(o186, 10);
        int o192 = o(o187 + s(o190, o188, o191) + this.f34244o[2] + 1836072691, 14) + o189;
        int o193 = o(o188, 10);
        int o194 = o(o189 + s(o192, o190, o193) + this.f34244o[10] + 1836072691, 13) + o191;
        int o195 = o(o190, 10);
        int o196 = o(o191 + s(o194, o192, o195) + this.f34244o[0] + 1836072691, 13) + o193;
        int o197 = o(o192, 10);
        int o198 = o(o193 + s(o196, o194, o197) + this.f34244o[4] + 1836072691, 7) + o195;
        int o199 = o(o194, 10);
        int o200 = o(o195 + s(o198, o196, o199) + this.f34244o[13] + 1836072691, 5) + o197;
        int o201 = o(o196, 10);
        int o202 = o(((o197 + t(o168, o166, o169)) + this.f34244o[1]) - 1894007588, 11) + o167;
        int o203 = o(o166, 10);
        int o204 = o(((o167 + t(o202, o168, o203)) + this.f34244o[9]) - 1894007588, 12) + o169;
        int o205 = o(o168, 10);
        int o206 = o(((o169 + t(o204, o202, o205)) + this.f34244o[11]) - 1894007588, 14) + o203;
        int o207 = o(o202, 10);
        int o208 = o(((o203 + t(o206, o204, o207)) + this.f34244o[10]) - 1894007588, 15) + o205;
        int o209 = o(o204, 10);
        int o210 = o(((o205 + t(o208, o206, o209)) + this.f34244o[0]) - 1894007588, 14) + o207;
        int o211 = o(o206, 10);
        int o212 = o(((o207 + t(o210, o208, o211)) + this.f34244o[8]) - 1894007588, 15) + o209;
        int o213 = o(o208, 10);
        int o214 = o(((o209 + t(o212, o210, o213)) + this.f34244o[12]) - 1894007588, 9) + o211;
        int o215 = o(o210, 10);
        int o216 = o(((o211 + t(o214, o212, o215)) + this.f34244o[4]) - 1894007588, 8) + o213;
        int o217 = o(o212, 10);
        int o218 = o(((o213 + t(o216, o214, o217)) + this.f34244o[13]) - 1894007588, 9) + o215;
        int o219 = o(o214, 10);
        int o220 = o(((o215 + t(o218, o216, o219)) + this.f34244o[3]) - 1894007588, 14) + o217;
        int o221 = o(o216, 10);
        int o222 = o(((o217 + t(o220, o218, o221)) + this.f34244o[7]) - 1894007588, 5) + o219;
        int o223 = o(o218, 10);
        int o224 = o(((o219 + t(o222, o220, o223)) + this.f34244o[15]) - 1894007588, 6) + o221;
        int o225 = o(o220, 10);
        int o226 = o(((o221 + t(o224, o222, o225)) + this.f34244o[14]) - 1894007588, 8) + o223;
        int o227 = o(o222, 10);
        int o228 = o(((o223 + t(o226, o224, o227)) + this.f34244o[5]) - 1894007588, 6) + o225;
        int o229 = o(o224, 10);
        int o230 = o(((o225 + t(o228, o226, o229)) + this.f34244o[6]) - 1894007588, 5) + o227;
        int o231 = o(o226, 10);
        int o232 = o(((o227 + t(o230, o228, o231)) + this.f34244o[2]) - 1894007588, 12) + o229;
        int o233 = o(o228, 10);
        int o234 = o(o165 + r(o200, o198, o201) + this.f34244o[8] + 2053994217, 15) + o199;
        int o235 = o(o198, 10);
        int o236 = o(o199 + r(o234, o200, o235) + this.f34244o[6] + 2053994217, 5) + o201;
        int o237 = o(o200, 10);
        int o238 = o(o201 + r(o236, o234, o237) + this.f34244o[4] + 2053994217, 8) + o235;
        int o239 = o(o234, 10);
        int o240 = o(o235 + r(o238, o236, o239) + this.f34244o[1] + 2053994217, 11) + o237;
        int o241 = o(o236, 10);
        int o242 = o(o237 + r(o240, o238, o241) + this.f34244o[3] + 2053994217, 14) + o239;
        int o243 = o(o238, 10);
        int o244 = o(o239 + r(o242, o240, o243) + this.f34244o[11] + 2053994217, 14) + o241;
        int o245 = o(o240, 10);
        int o246 = o(o241 + r(o244, o242, o245) + this.f34244o[15] + 2053994217, 6) + o243;
        int o247 = o(o242, 10);
        int o248 = o(o243 + r(o246, o244, o247) + this.f34244o[0] + 2053994217, 14) + o245;
        int o249 = o(o244, 10);
        int o250 = o(o245 + r(o248, o246, o249) + this.f34244o[5] + 2053994217, 6) + o247;
        int o251 = o(o246, 10);
        int o252 = o(o247 + r(o250, o248, o251) + this.f34244o[12] + 2053994217, 9) + o249;
        int o253 = o(o248, 10);
        int o254 = o(o249 + r(o252, o250, o253) + this.f34244o[2] + 2053994217, 12) + o251;
        int o255 = o(o250, 10);
        int o256 = o(o251 + r(o254, o252, o255) + this.f34244o[13] + 2053994217, 9) + o253;
        int o257 = o(o252, 10);
        int o258 = o(o253 + r(o256, o254, o257) + this.f34244o[9] + 2053994217, 12) + o255;
        int o259 = o(o254, 10);
        int o260 = o(o255 + r(o258, o256, o259) + this.f34244o[7] + 2053994217, 5) + o257;
        int o261 = o(o256, 10);
        int o262 = o(o257 + r(o260, o258, o261) + this.f34244o[10] + 2053994217, 15) + o259;
        int o263 = o(o258, 10);
        int o264 = o(o259 + r(o262, o260, o263) + this.f34244o[14] + 2053994217, 8) + o261;
        int o265 = o(o260, 10);
        int o266 = o(((o229 + u(o232, o262, o233)) + this.f34244o[4]) - 1454113458, 9) + o231;
        int o267 = o(o262, 10);
        int o268 = o(((o231 + u(o266, o232, o267)) + this.f34244o[0]) - 1454113458, 15) + o233;
        int o269 = o(o232, 10);
        int o270 = o(((o233 + u(o268, o266, o269)) + this.f34244o[5]) - 1454113458, 5) + o267;
        int o271 = o(o266, 10);
        int o272 = o(((o267 + u(o270, o268, o271)) + this.f34244o[9]) - 1454113458, 11) + o269;
        int o273 = o(o268, 10);
        int o274 = o(((o269 + u(o272, o270, o273)) + this.f34244o[7]) - 1454113458, 6) + o271;
        int o275 = o(o270, 10);
        int o276 = o(((o271 + u(o274, o272, o275)) + this.f34244o[12]) - 1454113458, 8) + o273;
        int o277 = o(o272, 10);
        int o278 = o(((o273 + u(o276, o274, o277)) + this.f34244o[2]) - 1454113458, 13) + o275;
        int o279 = o(o274, 10);
        int o280 = o(((o275 + u(o278, o276, o279)) + this.f34244o[10]) - 1454113458, 12) + o277;
        int o281 = o(o276, 10);
        int o282 = o(((o277 + u(o280, o278, o281)) + this.f34244o[14]) - 1454113458, 5) + o279;
        int o283 = o(o278, 10);
        int o284 = o(((o279 + u(o282, o280, o283)) + this.f34244o[1]) - 1454113458, 12) + o281;
        int o285 = o(o280, 10);
        int o286 = o(((o281 + u(o284, o282, o285)) + this.f34244o[3]) - 1454113458, 13) + o283;
        int o287 = o(o282, 10);
        int o288 = o(((o283 + u(o286, o284, o287)) + this.f34244o[8]) - 1454113458, 14) + o285;
        int o289 = o(o284, 10);
        int o290 = o(((o285 + u(o288, o286, o289)) + this.f34244o[11]) - 1454113458, 11) + o287;
        int o291 = o(o286, 10);
        int o292 = o(((o287 + u(o290, o288, o291)) + this.f34244o[6]) - 1454113458, 8) + o289;
        int o293 = o(o288, 10);
        int o294 = o(((o289 + u(o292, o290, o293)) + this.f34244o[15]) - 1454113458, 5) + o291;
        int o295 = o(o290, 10);
        int o296 = o(((o291 + u(o294, o292, o295)) + this.f34244o[13]) - 1454113458, 6) + o293;
        int o297 = o(o292, 10);
        int o298 = o(o261 + q(o264, o230, o265) + this.f34244o[12], 8) + o263;
        int o299 = o(o230, 10);
        int o300 = o(o263 + q(o298, o264, o299) + this.f34244o[15], 5) + o265;
        int o301 = o(o264, 10);
        int o302 = o(o265 + q(o300, o298, o301) + this.f34244o[10], 12) + o299;
        int o303 = o(o298, 10);
        int o304 = o(o299 + q(o302, o300, o303) + this.f34244o[4], 9) + o301;
        int o305 = o(o300, 10);
        int o306 = o(o301 + q(o304, o302, o305) + this.f34244o[1], 12) + o303;
        int o307 = o(o302, 10);
        int o308 = o(o303 + q(o306, o304, o307) + this.f34244o[5], 5) + o305;
        int o309 = o(o304, 10);
        int o310 = o(o305 + q(o308, o306, o309) + this.f34244o[8], 14) + o307;
        int o311 = o(o306, 10);
        int o312 = o(o307 + q(o310, o308, o311) + this.f34244o[7], 6) + o309;
        int o313 = o(o308, 10);
        int o314 = o(o309 + q(o312, o310, o313) + this.f34244o[6], 8) + o311;
        int o315 = o(o310, 10);
        int o316 = o(o311 + q(o314, o312, o315) + this.f34244o[2], 13) + o313;
        int o317 = o(o312, 10);
        int o318 = o(o313 + q(o316, o314, o317) + this.f34244o[13], 6) + o315;
        int o319 = o(o314, 10);
        int o320 = o(o315 + q(o318, o316, o319) + this.f34244o[14], 5) + o317;
        int o321 = o(o316, 10);
        int o322 = o(o317 + q(o320, o318, o321) + this.f34244o[0], 15) + o319;
        int o323 = o(o318, 10);
        int o324 = o(o319 + q(o322, o320, o323) + this.f34244o[3], 13) + o321;
        int o325 = o(o320, 10);
        int o326 = o(o321 + q(o324, o322, o325) + this.f34244o[9], 11) + o323;
        int o327 = o(o322, 10);
        int o328 = o(o323 + q(o326, o324, o327) + this.f34244o[11], 11) + o325;
        int o329 = o(o324, 10);
        this.f34234e += o293;
        this.f34235f += o296;
        this.f34236g += o294;
        this.f34237h += o297;
        this.f34238i += o327;
        this.f34239j += o325;
        this.f34240k += o328;
        this.f34241l += o326;
        this.f34242m += o329;
        this.f34243n += o295;
        this.f34245p = 0;
        int i20 = 0;
        while (true) {
            int[] iArr = this.f34244o;
            if (i20 != iArr.length) {
                iArr[i20] = 0;
                i20++;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void m(long j10) {
        if (this.f34245p > 14) {
            l();
        }
        int[] iArr = this.f34244o;
        iArr[14] = (int) (-1 & j10);
        iArr[15] = (int) (j10 >>> 32);
    }

    /* access modifiers changed from: protected */
    public void n(byte[] bArr, int i10) {
        int[] iArr = this.f34244o;
        int i11 = this.f34245p;
        int i12 = i11 + 1;
        this.f34245p = i12;
        iArr[i11] = ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        if (i12 == 16) {
            l();
        }
    }

    public void reset() {
        super.reset();
        this.f34234e = 1732584193;
        this.f34235f = -271733879;
        this.f34236g = -1732584194;
        this.f34237h = 271733878;
        this.f34238i = -1009589776;
        this.f34239j = 1985229328;
        this.f34240k = -19088744;
        this.f34241l = -1985229329;
        this.f34242m = 19088743;
        this.f34243n = 1009589775;
        this.f34245p = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f34244o;
            if (i10 != iArr.length) {
                iArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }
}
