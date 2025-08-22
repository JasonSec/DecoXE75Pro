package yl;

import java.util.Date;
import jcifs.smb.u;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private Date f98549a;

    /* renamed from: b  reason: collision with root package name */
    private Date f98550b;

    /* renamed from: c  reason: collision with root package name */
    private Date f98551c;

    /* renamed from: d  reason: collision with root package name */
    private Date f98552d;

    /* renamed from: e  reason: collision with root package name */
    private Date f98553e;

    /* renamed from: f  reason: collision with root package name */
    private Date f98554f;

    /* renamed from: g  reason: collision with root package name */
    private short f98555g;

    /* renamed from: h  reason: collision with root package name */
    private short f98556h;

    /* renamed from: i  reason: collision with root package name */
    private String f98557i;

    /* renamed from: j  reason: collision with root package name */
    private String f98558j;

    /* renamed from: k  reason: collision with root package name */
    private String f98559k;

    /* renamed from: l  reason: collision with root package name */
    private String f98560l;

    /* renamed from: m  reason: collision with root package name */
    private String f98561m;

    /* renamed from: n  reason: collision with root package name */
    private String f98562n;

    /* renamed from: o  reason: collision with root package name */
    private String f98563o;

    /* renamed from: p  reason: collision with root package name */
    private String f98564p;

    /* renamed from: q  reason: collision with root package name */
    private u f98565q;

    /* renamed from: r  reason: collision with root package name */
    private u f98566r;

    /* renamed from: s  reason: collision with root package name */
    private u[] f98567s;

    /* renamed from: t  reason: collision with root package name */
    private u[] f98568t;

    /* renamed from: u  reason: collision with root package name */
    private u[] f98569u;

    /* renamed from: v  reason: collision with root package name */
    private int f98570v;

    /* renamed from: w  reason: collision with root package name */
    private int f98571w;

    /* JADX WARNING: Removed duplicated region for block: B:75:0x026e A[Catch:{ IOException -> 0x0281 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public g(byte[] r24) throws jcifs.pac.PACDecodingException {
        /*
            r23 = this;
            r1 = r23
            r23.<init>()
            yl.e r0 = new yl.e     // Catch:{ IOException -> 0x0281 }
            java.io.DataInputStream r2 = new java.io.DataInputStream     // Catch:{ IOException -> 0x0281 }
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x0281 }
            r4 = r24
            r3.<init>(r4)     // Catch:{ IOException -> 0x0281 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0281 }
            r0.<init>(r2)     // Catch:{ IOException -> 0x0281 }
            r2 = 20
            r0.r(r2)     // Catch:{ IOException -> 0x0281 }
            java.util.Date r2 = r0.e()     // Catch:{ IOException -> 0x0281 }
            r1.f98549a = r2     // Catch:{ IOException -> 0x0281 }
            java.util.Date r2 = r0.e()     // Catch:{ IOException -> 0x0281 }
            r1.f98550b = r2     // Catch:{ IOException -> 0x0281 }
            java.util.Date r2 = r0.e()     // Catch:{ IOException -> 0x0281 }
            r1.f98551c = r2     // Catch:{ IOException -> 0x0281 }
            java.util.Date r2 = r0.e()     // Catch:{ IOException -> 0x0281 }
            r1.f98552d = r2     // Catch:{ IOException -> 0x0281 }
            java.util.Date r2 = r0.e()     // Catch:{ IOException -> 0x0281 }
            r1.f98553e = r2     // Catch:{ IOException -> 0x0281 }
            java.util.Date r2 = r0.e()     // Catch:{ IOException -> 0x0281 }
            r1.f98554f = r2     // Catch:{ IOException -> 0x0281 }
            yl.k r2 = r0.n()     // Catch:{ IOException -> 0x0281 }
            yl.k r3 = r0.n()     // Catch:{ IOException -> 0x0281 }
            yl.k r4 = r0.n()     // Catch:{ IOException -> 0x0281 }
            yl.k r5 = r0.n()     // Catch:{ IOException -> 0x0281 }
            yl.k r6 = r0.n()     // Catch:{ IOException -> 0x0281 }
            yl.k r7 = r0.n()     // Catch:{ IOException -> 0x0281 }
            short r8 = r0.k()     // Catch:{ IOException -> 0x0281 }
            r1.f98555g = r8     // Catch:{ IOException -> 0x0281 }
            short r8 = r0.k()     // Catch:{ IOException -> 0x0281 }
            r1.f98556h = r8     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u r8 = r0.h()     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u r9 = r0.h()     // Catch:{ IOException -> 0x0281 }
            int r10 = r0.i()     // Catch:{ IOException -> 0x0281 }
            int r11 = r0.i()     // Catch:{ IOException -> 0x0281 }
            int r12 = r0.i()     // Catch:{ IOException -> 0x0281 }
            r1.f98571w = r12     // Catch:{ IOException -> 0x0281 }
            r13 = r12 & 32
            r14 = 32
            if (r13 != r14) goto L_0x0081
            r13 = 1
            goto L_0x0082
        L_0x0081:
            r13 = 0
        L_0x0082:
            r14 = 512(0x200, float:7.175E-43)
            r12 = r12 & r14
            if (r12 != r14) goto L_0x0089
            r12 = 1
            goto L_0x008a
        L_0x0089:
            r12 = 0
        L_0x008a:
            r14 = 16
            r0.r(r14)     // Catch:{ IOException -> 0x0281 }
            yl.k r14 = r0.n()     // Catch:{ IOException -> 0x0281 }
            yl.k r15 = r0.n()     // Catch:{ IOException -> 0x0281 }
            int r16 = r0.i()     // Catch:{ IOException -> 0x0281 }
            r17 = r9
            r9 = 8
            r0.r(r9)     // Catch:{ IOException -> 0x0281 }
            int r9 = r0.i()     // Catch:{ IOException -> 0x0281 }
            r1.f98570v = r9     // Catch:{ IOException -> 0x0281 }
            r9 = 28
            r0.r(r9)     // Catch:{ IOException -> 0x0281 }
            int r9 = r0.i()     // Catch:{ IOException -> 0x0281 }
            int r18 = r0.i()     // Catch:{ IOException -> 0x0281 }
            int r19 = r0.i()     // Catch:{ IOException -> 0x0281 }
            r20 = r8
            int r8 = r0.i()     // Catch:{ IOException -> 0x0281 }
            int r21 = r0.i()     // Catch:{ IOException -> 0x0281 }
            r22 = r8
            java.lang.String r8 = r0.m()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r2.a(r8)     // Catch:{ IOException -> 0x0281 }
            r1.f98557i = r2     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r0.m()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r3.a(r2)     // Catch:{ IOException -> 0x0281 }
            r1.f98558j = r2     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r0.m()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r4.a(r2)     // Catch:{ IOException -> 0x0281 }
            r1.f98559k = r2     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r0.m()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r5.a(r2)     // Catch:{ IOException -> 0x0281 }
            r1.f98560l = r2     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r0.m()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r6.a(r2)     // Catch:{ IOException -> 0x0281 }
            r1.f98561m = r2     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r0.m()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r7.a(r2)     // Catch:{ IOException -> 0x0281 }
            r1.f98562n = r2     // Catch:{ IOException -> 0x0281 }
            r2 = 0
            yl.f[] r3 = new yl.f[r2]     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = " have "
            if (r11 == 0) goto L_0x0146
            int r3 = r0.i()     // Catch:{ IOException -> 0x0281 }
            if (r3 != r10) goto L_0x0129
            yl.f[] r3 = new yl.f[r10]     // Catch:{ IOException -> 0x0281 }
            r4 = 0
        L_0x0111:
            if (r4 >= r10) goto L_0x0146
            r5 = 4
            r0.a(r5)     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u r5 = r0.h()     // Catch:{ IOException -> 0x0281 }
            int r6 = r0.i()     // Catch:{ IOException -> 0x0281 }
            yl.f r7 = new yl.f     // Catch:{ IOException -> 0x0281 }
            r7.<init>(r5, r6)     // Catch:{ IOException -> 0x0281 }
            r3[r4] = r7     // Catch:{ IOException -> 0x0281 }
            int r4 = r4 + 1
            goto L_0x0111
        L_0x0129:
            jcifs.pac.PACDecodingException r0 = new jcifs.pac.PACDecodingException     // Catch:{ IOException -> 0x0281 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0281 }
            r4.<init>()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r5 = "Invalid number of groups in PAC expect"
            r4.append(r5)     // Catch:{ IOException -> 0x0281 }
            r4.append(r10)     // Catch:{ IOException -> 0x0281 }
            r4.append(r2)     // Catch:{ IOException -> 0x0281 }
            r4.append(r3)     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r4.toString()     // Catch:{ IOException -> 0x0281 }
            r0.<init>((java.lang.String) r2)     // Catch:{ IOException -> 0x0281 }
            throw r0     // Catch:{ IOException -> 0x0281 }
        L_0x0146:
            java.lang.String r4 = r0.m()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r4 = r14.a(r4)     // Catch:{ IOException -> 0x0281 }
            r1.f98563o = r4     // Catch:{ IOException -> 0x0281 }
            java.lang.String r4 = r0.m()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r4 = r15.a(r4)     // Catch:{ IOException -> 0x0281 }
            r1.f98564p = r4     // Catch:{ IOException -> 0x0281 }
            r4 = 0
            if (r16 == 0) goto L_0x0162
            jcifs.smb.u r5 = r0.l()     // Catch:{ IOException -> 0x0281 }
            goto L_0x0163
        L_0x0162:
            r5 = r4
        L_0x0163:
            r6 = 0
            yl.i[] r7 = new yl.i[r6]     // Catch:{ IOException -> 0x0281 }
            if (r13 == 0) goto L_0x01be
            if (r18 == 0) goto L_0x01be
            int r6 = r0.i()     // Catch:{ IOException -> 0x0281 }
            if (r6 != r9) goto L_0x01a1
            yl.i[] r7 = new yl.i[r9]     // Catch:{ IOException -> 0x0281 }
            int[] r6 = new int[r9]     // Catch:{ IOException -> 0x0281 }
            int[] r8 = new int[r9]     // Catch:{ IOException -> 0x0281 }
            r10 = 0
        L_0x0177:
            if (r10 >= r9) goto L_0x0188
            int r11 = r0.i()     // Catch:{ IOException -> 0x0281 }
            r6[r10] = r11     // Catch:{ IOException -> 0x0281 }
            int r11 = r0.i()     // Catch:{ IOException -> 0x0281 }
            r8[r10] = r11     // Catch:{ IOException -> 0x0281 }
            int r10 = r10 + 1
            goto L_0x0177
        L_0x0188:
            r10 = 0
        L_0x0189:
            if (r10 >= r9) goto L_0x01be
            r11 = r6[r10]     // Catch:{ IOException -> 0x0281 }
            if (r11 == 0) goto L_0x0194
            jcifs.smb.u r11 = r0.l()     // Catch:{ IOException -> 0x0281 }
            goto L_0x0195
        L_0x0194:
            r11 = r4
        L_0x0195:
            yl.i r13 = new yl.i     // Catch:{ IOException -> 0x0281 }
            r14 = r8[r10]     // Catch:{ IOException -> 0x0281 }
            r13.<init>(r11, r14)     // Catch:{ IOException -> 0x0281 }
            r7[r10] = r13     // Catch:{ IOException -> 0x0281 }
            int r10 = r10 + 1
            goto L_0x0189
        L_0x01a1:
            jcifs.pac.PACDecodingException r0 = new jcifs.pac.PACDecodingException     // Catch:{ IOException -> 0x0281 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0281 }
            r3.<init>()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r4 = "Invalid number of SIDs in PAC expect"
            r3.append(r4)     // Catch:{ IOException -> 0x0281 }
            r3.append(r9)     // Catch:{ IOException -> 0x0281 }
            r3.append(r2)     // Catch:{ IOException -> 0x0281 }
            r3.append(r6)     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r3.toString()     // Catch:{ IOException -> 0x0281 }
            r0.<init>((java.lang.String) r2)     // Catch:{ IOException -> 0x0281 }
            throw r0     // Catch:{ IOException -> 0x0281 }
        L_0x01be:
            if (r19 == 0) goto L_0x01c4
            jcifs.smb.u r4 = r0.l()     // Catch:{ IOException -> 0x0281 }
        L_0x01c4:
            r6 = 0
            yl.f[] r8 = new yl.f[r6]     // Catch:{ IOException -> 0x0281 }
            if (r12 == 0) goto L_0x0209
            if (r21 == 0) goto L_0x0209
            int r6 = r0.i()     // Catch:{ IOException -> 0x0281 }
            r8 = r22
            if (r6 != r8) goto L_0x01ec
            yl.f[] r2 = new yl.f[r8]     // Catch:{ IOException -> 0x0281 }
            r6 = 0
        L_0x01d6:
            if (r6 >= r8) goto L_0x01ea
            jcifs.smb.u r9 = r0.l()     // Catch:{ IOException -> 0x0281 }
            int r10 = r0.i()     // Catch:{ IOException -> 0x0281 }
            yl.f r11 = new yl.f     // Catch:{ IOException -> 0x0281 }
            r11.<init>(r9, r10)     // Catch:{ IOException -> 0x0281 }
            r2[r6] = r11     // Catch:{ IOException -> 0x0281 }
            int r6 = r6 + 1
            goto L_0x01d6
        L_0x01ea:
            r8 = r2
            goto L_0x0209
        L_0x01ec:
            jcifs.pac.PACDecodingException r0 = new jcifs.pac.PACDecodingException     // Catch:{ IOException -> 0x0281 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0281 }
            r3.<init>()     // Catch:{ IOException -> 0x0281 }
            java.lang.String r4 = "Invalid number of Resource Groups in PAC expect"
            r3.append(r4)     // Catch:{ IOException -> 0x0281 }
            r3.append(r8)     // Catch:{ IOException -> 0x0281 }
            r3.append(r2)     // Catch:{ IOException -> 0x0281 }
            r3.append(r6)     // Catch:{ IOException -> 0x0281 }
            java.lang.String r2 = r3.toString()     // Catch:{ IOException -> 0x0281 }
            r0.<init>((java.lang.String) r2)     // Catch:{ IOException -> 0x0281 }
            throw r0     // Catch:{ IOException -> 0x0281 }
        L_0x0209:
            int r0 = r7.length     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u[] r0 = new jcifs.smb.u[r0]     // Catch:{ IOException -> 0x0281 }
            r1.f98569u = r0     // Catch:{ IOException -> 0x0281 }
            r2 = 0
        L_0x020f:
            int r0 = r7.length     // Catch:{ IOException -> 0x0281 }
            if (r2 >= r0) goto L_0x021f
            jcifs.smb.u[] r0 = r1.f98569u     // Catch:{ IOException -> 0x0281 }
            r6 = r7[r2]     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u r6 = r6.b()     // Catch:{ IOException -> 0x0281 }
            r0[r2] = r6     // Catch:{ IOException -> 0x0281 }
            int r2 = r2 + 1
            goto L_0x020f
        L_0x021f:
            int r0 = r8.length     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u[] r0 = new jcifs.smb.u[r0]     // Catch:{ IOException -> 0x0281 }
            r1.f98568t = r0     // Catch:{ IOException -> 0x0281 }
            r2 = 0
        L_0x0225:
            int r0 = r8.length     // Catch:{ IOException -> 0x0281 }
            if (r2 >= r0) goto L_0x023a
            jcifs.smb.u[] r0 = r1.f98568t     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u r6 = new jcifs.smb.u     // Catch:{ IOException -> 0x0281 }
            r7 = r8[r2]     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u r7 = r7.b()     // Catch:{ IOException -> 0x0281 }
            r6.<init>((jcifs.smb.u) r4, (jcifs.smb.u) r7)     // Catch:{ IOException -> 0x0281 }
            r0[r2] = r6     // Catch:{ IOException -> 0x0281 }
            int r2 = r2 + 1
            goto L_0x0225
        L_0x023a:
            boolean r0 = r20.y()     // Catch:{ IOException -> 0x0281 }
            if (r0 != 0) goto L_0x0250
            boolean r0 = r20.x()     // Catch:{ IOException -> 0x0281 }
            if (r0 != 0) goto L_0x0250
            jcifs.smb.u r0 = new jcifs.smb.u     // Catch:{ IOException -> 0x0281 }
            r2 = r20
            r0.<init>((jcifs.smb.u) r5, (jcifs.smb.u) r2)     // Catch:{ IOException -> 0x0281 }
            r1.f98565q = r0     // Catch:{ IOException -> 0x0281 }
            goto L_0x025b
        L_0x0250:
            jcifs.smb.u[] r0 = r1.f98569u     // Catch:{ IOException -> 0x0281 }
            int r2 = r0.length     // Catch:{ IOException -> 0x0281 }
            if (r2 <= 0) goto L_0x025b
            r2 = 0
            r0 = r0[r2]     // Catch:{ IOException -> 0x0281 }
            r1.f98565q = r0     // Catch:{ IOException -> 0x0281 }
            goto L_0x025c
        L_0x025b:
            r2 = 0
        L_0x025c:
            jcifs.smb.u r0 = new jcifs.smb.u     // Catch:{ IOException -> 0x0281 }
            r4 = r17
            r0.<init>((jcifs.smb.u) r5, (jcifs.smb.u) r4)     // Catch:{ IOException -> 0x0281 }
            r1.f98566r = r0     // Catch:{ IOException -> 0x0281 }
            int r0 = r3.length     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u[] r0 = new jcifs.smb.u[r0]     // Catch:{ IOException -> 0x0281 }
            r1.f98567s = r0     // Catch:{ IOException -> 0x0281 }
            r15 = r2
        L_0x026b:
            int r0 = r3.length     // Catch:{ IOException -> 0x0281 }
            if (r15 >= r0) goto L_0x0280
            jcifs.smb.u[] r0 = r1.f98567s     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u r2 = new jcifs.smb.u     // Catch:{ IOException -> 0x0281 }
            r4 = r3[r15]     // Catch:{ IOException -> 0x0281 }
            jcifs.smb.u r4 = r4.b()     // Catch:{ IOException -> 0x0281 }
            r2.<init>((jcifs.smb.u) r5, (jcifs.smb.u) r4)     // Catch:{ IOException -> 0x0281 }
            r0[r15] = r2     // Catch:{ IOException -> 0x0281 }
            int r15 = r15 + 1
            goto L_0x026b
        L_0x0280:
            return
        L_0x0281:
            r0 = move-exception
            jcifs.pac.PACDecodingException r2 = new jcifs.pac.PACDecodingException
            java.lang.String r3 = "Malformed PAC"
            r2.<init>(r3, r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: yl.g.<init>(byte[]):void");
    }

    public short a() {
        return this.f98556h;
    }

    public String b() {
        return this.f98564p;
    }

    public u[] c() {
        return this.f98569u;
    }

    public u d() {
        return this.f98566r;
    }

    public u[] e() {
        return this.f98567s;
    }

    public String f() {
        return this.f98561m;
    }

    public String g() {
        return this.f98562n;
    }

    public Date h() {
        return this.f98551c;
    }

    public Date i() {
        return this.f98550b;
    }

    public short j() {
        return this.f98555g;
    }

    public String k() {
        return this.f98559k;
    }

    public Date l() {
        return this.f98549a;
    }

    public String m() {
        return this.f98560l;
    }

    public Date n() {
        return this.f98553e;
    }

    public Date o() {
        return this.f98552d;
    }

    public Date p() {
        return this.f98554f;
    }

    public u[] q() {
        return this.f98568t;
    }

    public String r() {
        return this.f98563o;
    }

    public int s() {
        return this.f98570v;
    }

    public String t() {
        return this.f98558j;
    }

    public int u() {
        return this.f98571w;
    }

    public String v() {
        return this.f98557i;
    }

    public u w() {
        return this.f98565q;
    }
}
