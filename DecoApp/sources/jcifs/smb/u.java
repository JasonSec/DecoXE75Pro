package jcifs.smb;

import java.io.IOException;
import jcifs.RuntimeCIFSException;
import jcifs.dcerpc.k;
import jcifs.util.c;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import tl.t;
import wl.a;

public class u extends k.b implements t {

    /* renamed from: j  reason: collision with root package name */
    private static final Logger f92066j = LoggerFactory.getLogger((Class<?>) u.class);

    /* renamed from: k  reason: collision with root package name */
    static final String[] f92067k = {"0", "User", "Domain group", "Domain", "Local group", "Builtin group", "Deleted", "Invalid", "Unknown"};

    /* renamed from: l  reason: collision with root package name */
    public static final int f92068l = 1;

    /* renamed from: m  reason: collision with root package name */
    public static u f92069m;

    /* renamed from: n  reason: collision with root package name */
    public static u f92070n;

    /* renamed from: o  reason: collision with root package name */
    public static u f92071o;

    /* renamed from: e  reason: collision with root package name */
    int f92072e;

    /* renamed from: f  reason: collision with root package name */
    String f92073f = null;

    /* renamed from: g  reason: collision with root package name */
    String f92074g = null;

    /* renamed from: h  reason: collision with root package name */
    String f92075h = null;

    /* renamed from: i  reason: collision with root package name */
    d f92076i = null;

    static {
        f92069m = null;
        f92070n = null;
        f92071o = null;
        try {
            f92069m = new u("S-1-1-0");
            f92070n = new u("S-1-3-0");
            f92071o = new u("S-1-5-18");
        } catch (SmbException e10) {
            f92066j.error("Failed to create builtin SIDs", (Throwable) e10);
        }
    }

    /* JADX WARNING: type inference failed for: r7v10, types: [byte, int] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public u(java.lang.String r7) throws jcifs.smb.SmbException {
        /*
            r6 = this;
            r6.<init>()
            r0 = 0
            r6.f92073f = r0
            r6.f92074g = r0
            r6.f92075h = r0
            r6.f92076i = r0
            java.util.StringTokenizer r0 = new java.util.StringTokenizer
            java.lang.String r1 = "-"
            r0.<init>(r7, r1)
            int r1 = r0.countTokens()
            r2 = 3
            if (r1 < r2) goto L_0x0091
            java.lang.String r1 = r0.nextToken()
            java.lang.String r2 = "S"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0091
            java.lang.String r7 = r0.nextToken()
            byte r7 = java.lang.Byte.parseByte(r7)
            r6.f90715a = r7
            java.lang.String r7 = r0.nextToken()
            java.lang.String r1 = "0x"
            boolean r1 = r7.startsWith(r1)
            if (r1 == 0) goto L_0x0048
            r1 = 2
            java.lang.String r7 = r7.substring(r1)
            r1 = 16
            long r1 = java.lang.Long.parseLong(r7, r1)
            goto L_0x004c
        L_0x0048:
            long r1 = java.lang.Long.parseLong(r7)
        L_0x004c:
            r7 = 6
            byte[] r7 = new byte[r7]
            r6.f90717c = r7
            r7 = 5
        L_0x0052:
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0068
            byte[] r3 = r6.f90717c
            r4 = 256(0x100, double:1.265E-321)
            long r4 = r1 % r4
            int r4 = (int) r4
            byte r4 = (byte) r4
            r3[r7] = r4
            r3 = 8
            long r1 = r1 >> r3
            int r7 = r7 + -1
            goto L_0x0052
        L_0x0068:
            int r7 = r0.countTokens()
            byte r7 = (byte) r7
            r6.f90716b = r7
            if (r7 <= 0) goto L_0x0090
            int[] r7 = new int[r7]
            r6.f90718d = r7
            r7 = 0
        L_0x0076:
            byte r1 = r6.f90716b
            if (r7 >= r1) goto L_0x0090
            int[] r1 = r6.f90718d
            java.lang.String r2 = r0.nextToken()
            long r2 = java.lang.Long.parseLong(r2)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            r1[r7] = r2
            int r7 = r7 + 1
            goto L_0x0076
        L_0x0090:
            return
        L_0x0091:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Bad textual SID format: "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.u.<init>(java.lang.String):void");
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [byte, int] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public u(jcifs.dcerpc.k.b r3, int r4, java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f92073f = r0
            r2.f92074g = r0
            r2.f92075h = r0
            r2.f92076i = r0
            byte r0 = r3.f90715a
            r2.f90715a = r0
            byte r0 = r3.f90716b
            r2.f90716b = r0
            byte[] r1 = r3.f90717c
            r2.f90717c = r1
            int[] r1 = r3.f90718d
            r2.f90718d = r1
            r2.f92072e = r4
            r2.f92073f = r5
            r2.f92074g = r6
            if (r7 == 0) goto L_0x003d
            int r0 = r0 + -1
            byte r4 = (byte) r0
            r2.f90716b = r4
            int[] r4 = new int[r4]
            r2.f90718d = r4
            r4 = 0
        L_0x002e:
            byte r5 = r2.f90716b
            if (r4 >= r5) goto L_0x003d
            int[] r5 = r2.f90718d
            int[] r6 = r3.f90718d
            r6 = r6[r4]
            r5[r4] = r6
            int r4 = r4 + 1
            goto L_0x002e
        L_0x003d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.u.<init>(jcifs.dcerpc.k$b, int, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [byte, int] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public u(jcifs.smb.u r4, int r5) {
        /*
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f92073f = r0
            r3.f92074g = r0
            r3.f92075h = r0
            r3.f92076i = r0
            byte r0 = r4.f90715a
            r3.f90715a = r0
            byte[] r0 = r4.f90717c
            r3.f90717c = r0
            byte r0 = r4.f90716b
            int r0 = r0 + 1
            byte r0 = (byte) r0
            r3.f90716b = r0
            int[] r0 = new int[r0]
            r3.f90718d = r0
            r0 = 0
        L_0x0020:
            byte r1 = r4.f90716b
            if (r0 >= r1) goto L_0x002f
            int[] r1 = r3.f90718d
            int[] r2 = r4.f90718d
            r2 = r2[r0]
            r1[r0] = r2
            int r0 = r0 + 1
            goto L_0x0020
        L_0x002f:
            int[] r4 = r3.f90718d
            r4[r0] = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.u.<init>(jcifs.smb.u, int):void");
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [byte, int] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public u(jcifs.smb.u r5, jcifs.smb.u r6) {
        /*
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.f92073f = r0
            r4.f92074g = r0
            r4.f92075h = r0
            r4.f92076i = r0
            byte r0 = r5.f90715a
            r4.f90715a = r0
            byte[] r0 = r5.f90717c
            r4.f90717c = r0
            byte r0 = r5.f90716b
            byte r1 = r6.f90716b
            int r0 = r0 + r1
            byte r0 = (byte) r0
            r4.f90716b = r0
            int[] r0 = new int[r0]
            r4.f90718d = r0
            r0 = 0
        L_0x0021:
            byte r1 = r5.f90716b
            if (r0 >= r1) goto L_0x0030
            int[] r1 = r4.f90718d
            int[] r2 = r5.f90718d
            r2 = r2[r0]
            r1[r0] = r2
            int r0 = r0 + 1
            goto L_0x0021
        L_0x0030:
            byte r0 = r5.f90716b
            byte r2 = r6.f90716b
            int r2 = r2 + r0
            if (r1 >= r2) goto L_0x0044
            int[] r2 = r4.f90718d
            int[] r3 = r6.f90718d
            int r0 = r1 - r0
            r0 = r3[r0]
            r2[r1] = r0
            int r1 = r1 + 1
            goto L_0x0030
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.u.<init>(jcifs.smb.u, jcifs.smb.u):void");
    }

    public u(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        this.f90715a = bArr[i10];
        int i12 = i11 + 1;
        this.f90716b = bArr[i11];
        byte[] bArr2 = new byte[6];
        this.f90717c = bArr2;
        System.arraycopy(bArr, i12, bArr2, 0, 6);
        int i13 = i12 + 6;
        int i14 = this.f90716b;
        if (i14 <= 100) {
            this.f90718d = new int[i14];
            for (int i15 = 0; i15 < this.f90716b; i15++) {
                this.f90718d[i15] = a.b(bArr, i13);
                i13 += 4;
            }
            return;
        }
        throw new RuntimeCIFSException("Invalid SID sub_authority_count");
    }

    public static byte[] C(k.b bVar) {
        byte b10 = bVar.f90716b;
        int i10 = 8;
        byte[] bArr = new byte[((b10 * 4) + 8)];
        bArr[0] = bVar.f90715a;
        bArr[1] = b10;
        System.arraycopy(bVar.f90717c, 0, bArr, 2, 6);
        for (int i11 = 0; i11 < bVar.f90716b; i11++) {
            c.v(bVar.f90718d[i11], bArr, i10);
            i10 += 4;
        }
        return bArr;
    }

    /* access modifiers changed from: package-private */
    public void A() {
        String str = this.f92075h;
        if (str != null) {
            try {
                z(str, this.f92076i);
            } catch (IOException e10) {
                f92066j.debug("Failed to resolve SID", (Throwable) e10);
            } catch (Throwable th2) {
                this.f92075h = null;
                this.f92076i = null;
                throw th2;
            }
            this.f92075h = null;
            this.f92076i = null;
        }
    }

    public byte[] B() {
        return C(this);
    }

    public int a() {
        if (getType() != 3) {
            return this.f90718d[this.f90716b - 1];
        }
        throw new IllegalArgumentException("This SID is a domain sid");
    }

    public String c() {
        if (this.f92075h != null) {
            A();
        }
        return f92067k[this.f92072e];
    }

    public String e() {
        if (this.f92075h != null) {
            A();
        }
        String str = this.f92073f;
        if (str == null) {
            return toString();
        }
        int i10 = this.f92072e;
        if (i10 == 3) {
            return str;
        }
        if (i10 == 5 || str.equals("BUILTIN")) {
            return this.f92072e == 8 ? toString() : this.f92074g;
        }
        return this.f92073f + "\\" + this.f92074g;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof jcifs.smb.u
            r1 = 0
            if (r0 == 0) goto L_0x003b
            jcifs.smb.u r6 = (jcifs.smb.u) r6
            r0 = 1
            if (r6 != r5) goto L_0x000b
            return r0
        L_0x000b:
            byte r2 = r6.f90716b
            byte r3 = r5.f90716b
            if (r2 != r3) goto L_0x003b
        L_0x0011:
            int r2 = r3 + -1
            if (r3 <= 0) goto L_0x0022
            int[] r3 = r6.f90718d
            r3 = r3[r2]
            int[] r4 = r5.f90718d
            r4 = r4[r2]
            if (r3 == r4) goto L_0x0020
            return r1
        L_0x0020:
            r3 = r2
            goto L_0x0011
        L_0x0022:
            r2 = r1
        L_0x0023:
            r3 = 6
            if (r2 >= r3) goto L_0x0034
            byte[] r3 = r6.f90717c
            byte r3 = r3[r2]
            byte[] r4 = r5.f90717c
            byte r4 = r4[r2]
            if (r3 == r4) goto L_0x0031
            return r1
        L_0x0031:
            int r2 = r2 + 1
            goto L_0x0023
        L_0x0034:
            byte r6 = r6.f90715a
            byte r2 = r5.f90715a
            if (r6 != r2) goto L_0x003b
            r1 = r0
        L_0x003b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.u.equals(java.lang.Object):boolean");
    }

    public String getAccountName() {
        if (this.f92075h != null) {
            A();
        }
        int i10 = this.f92072e;
        if (i10 != 8) {
            return i10 == 3 ? "" : this.f92074g;
        }
        return "" + this.f90718d[this.f90716b - 1];
    }

    public int getType() {
        if (this.f92075h != null) {
            A();
        }
        return this.f92072e;
    }

    public String h() {
        if (this.f92075h != null) {
            A();
        }
        if (this.f92072e != 8) {
            return this.f92073f;
        }
        String uVar = toString();
        return uVar.substring(0, (uVar.length() - getAccountName().length()) - 1);
    }

    public int hashCode() {
        int i10 = this.f90717c[5];
        for (int i11 = 0; i11 < this.f90716b; i11++) {
            i10 += this.f90718d[i11] * 65599;
        }
        return i10;
    }

    /* renamed from: m */
    public u g() {
        return new u(this, 3, this.f92073f, (String) null, getType() != 3);
    }

    public t[] q(String str, d dVar, int i10) throws IOException {
        int i11 = this.f92072e;
        if (i11 != 2 && i11 != 4) {
            return new u[0];
        }
        return dVar.l().e(dVar, str, g(), a(), i10);
    }

    public void r(String str, d dVar) {
        this.f92076i = dVar;
        this.f92075h = str;
    }

    public String toString() {
        StringBuilder sb2;
        String str = "S-" + (this.f90715a & 255) + "-";
        byte[] bArr = this.f90717c;
        if (bArr[0] == 0 && bArr[1] == 0) {
            long j10 = 0;
            long j11 = 0;
            for (int i10 = 5; i10 > 1; i10--) {
                j10 += (((long) this.f90717c[i10]) & 255) << ((int) j11);
                j11 += 8;
            }
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(j10);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str + "0x");
            sb2.append(e.f(this.f90717c, 0, 6));
        }
        String sb3 = sb2.toString();
        for (int i11 = 0; i11 < this.f90716b; i11++) {
            sb3 = sb3 + "-" + (((long) this.f90718d[i11]) & 4294967295L);
        }
        return sb3;
    }

    public <T> T unwrap(Class<T> cls) {
        if (cls.isAssignableFrom(getClass())) {
            return this;
        }
        throw new ClassCastException();
    }

    public boolean x() {
        boolean z10 = true;
        for (int i10 : this.f90718d) {
            z10 = z10 && i10 == 0;
        }
        return z10;
    }

    public boolean y() {
        return this.f90716b == 0;
    }

    public void z(String str, d dVar) throws IOException {
        dVar.l().d(dVar, str, new u[]{this});
    }
}
