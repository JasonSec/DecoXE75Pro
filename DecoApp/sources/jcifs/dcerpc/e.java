package jcifs.dcerpc;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.concurrent.atomic.AtomicInteger;
import jcifs.CIFSException;
import jcifs.dcerpc.ndr.NdrException;
import jcifs.dcerpc.ndr.a;
import tl.d;

public abstract class e implements c, AutoCloseable {

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicInteger f90695g = new AtomicInteger(1);

    /* renamed from: a  reason: collision with root package name */
    private final b f90696a;

    /* renamed from: b  reason: collision with root package name */
    private int f90697b = 4280;

    /* renamed from: c  reason: collision with root package name */
    private int f90698c = 4280;

    /* renamed from: d  reason: collision with root package name */
    private int f90699d = 0;

    /* renamed from: e  reason: collision with root package name */
    private h f90700e = null;

    /* renamed from: f  reason: collision with root package name */
    private d f90701f;

    public e(d dVar) {
        this.f90701f = dVar;
        this.f90696a = null;
    }

    public e(d dVar, b bVar) {
        this.f90701f = dVar;
        this.f90696a = bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static jcifs.dcerpc.b A(java.lang.String r15) throws jcifs.dcerpc.DcerpcException {
        /*
            char[] r0 = r15.toCharArray()
            r1 = 0
            r2 = 0
            r5 = r1
            r6 = r5
            r7 = r6
            r3 = r2
            r4 = r3
        L_0x000b:
            char r8 = r0[r2]
            r9 = 1
            if (r3 == 0) goto L_0x0088
            r10 = 93
            r11 = 5
            r12 = 2
            if (r3 == r9) goto L_0x0046
            if (r3 == r12) goto L_0x004e
            if (r3 == r11) goto L_0x001d
            int r2 = r0.length
            goto L_0x0094
        L_0x001d:
            r11 = 61
            if (r8 != r11) goto L_0x002a
            java.lang.String r4 = r15.substring(r4, r2)
            java.lang.String r5 = r4.trim()
            goto L_0x004a
        L_0x002a:
            r11 = 44
            if (r8 == r11) goto L_0x0030
            if (r8 != r10) goto L_0x0094
        L_0x0030:
            java.lang.String r4 = r15.substring(r4, r2)
            java.lang.String r4 = r4.trim()
            int r8 = r2 + 1
            if (r5 != 0) goto L_0x003e
            java.lang.String r5 = "endpoint"
        L_0x003e:
            if (r6 == 0) goto L_0x0043
            r6.j(r5, r4)
        L_0x0043:
            r5 = r1
            r4 = r8
            goto L_0x0094
        L_0x0046:
            r13 = 92
            if (r8 != r13) goto L_0x004d
        L_0x004a:
            int r4 = r2 + 1
            goto L_0x0094
        L_0x004d:
            r3 = r12
        L_0x004e:
            r12 = 91
            if (r8 != r12) goto L_0x0094
            java.lang.String r3 = r15.substring(r4, r2)
            java.lang.String r3 = r3.trim()
            int r4 = r3.length()
            if (r4 != 0) goto L_0x007e
            int r3 = r2 + 1
            int r3 = r15.indexOf(r12, r3)
            int r4 = r15.indexOf(r10, r2)
            if (r3 < 0) goto L_0x007c
            if (r4 < 0) goto L_0x007c
            int r6 = r3 + -1
            if (r4 != r6) goto L_0x007c
            int r4 = r4 + 1
            java.lang.String r2 = r15.substring(r2, r4)
            r14 = r3
            r3 = r2
            r2 = r14
            goto L_0x007e
        L_0x007c:
            java.lang.String r3 = "127.0.0.1"
        L_0x007e:
            jcifs.dcerpc.b r6 = new jcifs.dcerpc.b
            r6.<init>(r7, r3)
            int r3 = r2 + 1
            r4 = r3
            r3 = r11
            goto L_0x0094
        L_0x0088:
            r10 = 58
            if (r8 != r10) goto L_0x0094
            java.lang.String r7 = r15.substring(r4, r2)
            int r3 = r2 + 1
            r4 = r3
            r3 = r9
        L_0x0094:
            int r2 = r2 + r9
            int r8 = r0.length
            if (r2 < r8) goto L_0x000b
            if (r6 == 0) goto L_0x00a1
            java.lang.String r0 = r6.b()
            if (r0 == 0) goto L_0x00a1
            return r6
        L_0x00a1:
            jcifs.dcerpc.DcerpcException r0 = new jcifs.dcerpc.DcerpcException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid binding URL: "
            r1.append(r2)
            r1.append(r15)
            java.lang.String r15 = r1.toString()
            r0.<init>((java.lang.String) r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.dcerpc.e.A(java.lang.String):jcifs.dcerpc.b");
    }

    private byte[] B(f fVar, byte[] bArr) throws IOException, DcerpcException, NdrException {
        int i10 = fVar.f90702a == 2 ? fVar.f90704c : 24;
        byte[] bArr2 = new byte[this.f90698c];
        a aVar = new a(bArr2, 0);
        while (!fVar.A(2)) {
            c(bArr2);
            I(aVar);
            aVar.w();
            fVar.m(aVar);
            int i11 = fVar.f90704c - 24;
            int i12 = i10 + i11;
            if (i12 > bArr.length) {
                byte[] bArr3 = new byte[i12];
                System.arraycopy(bArr, 0, bArr3, 0, i10);
                bArr = bArr3;
            }
            System.arraycopy(bArr2, 24, bArr, i10, i11);
            i10 = i12;
        }
        return bArr;
    }

    private int C(f fVar, byte[] bArr, a aVar) throws IOException {
        int t10 = aVar.t() - 24;
        int i10 = 0;
        while (i10 < t10) {
            int i11 = t10 - i10;
            int i12 = i11 + 24;
            int i13 = this.f90697b;
            if (i12 > i13) {
                fVar.f90703b &= -3;
                i11 = i13 - 24;
            } else {
                fVar.f90703b |= 2;
                fVar.f90706e = i11;
            }
            fVar.f90704c = i11 + 24;
            if (i10 > 0) {
                fVar.f90703b &= -2;
            }
            if ((fVar.f90703b & 3) != 3) {
                aVar.f90960d = i10;
                aVar.w();
                fVar.r(aVar);
                aVar.k(fVar.f90706e);
                aVar.m(0);
                aVar.m(fVar.y());
            }
            if ((fVar.f90703b & 2) == 2) {
                return i10;
            }
            e(bArr, i10, fVar.f90704c);
            i10 += i11;
        }
        throw new IOException();
    }

    private void I(a aVar) throws DcerpcException {
        aVar.w();
        aVar.x(8);
        aVar.y(aVar.f());
        h hVar = this.f90700e;
        if (hVar != null) {
            hVar.a(aVar);
        }
    }

    private a h(f fVar, byte[] bArr) throws NdrException, DcerpcException {
        a aVar = new a(bArr, 0);
        fVar.f90703b = 3;
        fVar.f90705d = f90695g.incrementAndGet();
        fVar.l(aVar);
        if (this.f90700e != null) {
            aVar.x(0);
            this.f90700e.b(aVar);
        }
        return aVar;
    }

    public static e l(String str, d dVar) throws MalformedURLException, DcerpcException {
        return m(str, dVar, false);
    }

    public static e m(String str, d dVar, boolean z10) throws MalformedURLException, DcerpcException {
        if (str.startsWith("ncacn_np:")) {
            return new g(str, dVar, z10);
        }
        throw new DcerpcException("DCERPC transport not supported: " + str);
    }

    /* JADX INFO: finally extract failed */
    public void D(f fVar) throws DcerpcException, IOException {
        if (this.f90699d == 0) {
            a();
        }
        byte[] f10 = this.f90701f.n().f();
        byte[] f11 = this.f90701f.n().f();
        try {
            int g10 = g(f11, C(fVar, f11, h(fVar, f11)), fVar.f90704c, f10);
            if (g10 != 0) {
                a aVar = new a(f10, 0);
                I(aVar);
                aVar.x(0);
                fVar.m(aVar);
            }
            fVar.j((g10 == 0 || fVar.A(2)) ? new a(f10, 0) : new a(B(fVar, f10), 0));
            this.f90701f.n().a(f10);
            this.f90701f.n().a(f11);
            DcerpcException z10 = fVar.z();
            if (z10 != null) {
                throw z10;
            }
        } catch (Throwable th2) {
            this.f90701f.n().a(f10);
            this.f90701f.n().a(f11);
            throw th2;
        }
    }

    public void F(h hVar) {
        this.f90700e = hVar;
    }

    public abstract byte[] H() throws CIFSException;

    public void a() throws DcerpcException, IOException {
        synchronized (this) {
            try {
                this.f90699d = 1;
                D(new a(this.f90696a, this));
            } catch (IOException e10) {
                this.f90699d = 0;
                throw e10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract int c(byte[] bArr) throws IOException;

    public void close() throws IOException {
        this.f90699d = 0;
    }

    /* access modifiers changed from: protected */
    public abstract void e(byte[] bArr, int i10, int i11) throws IOException;

    /* access modifiers changed from: protected */
    public abstract int g(byte[] bArr, int i10, int i11, byte[] bArr2) throws IOException;

    public b j() {
        return this.f90696a;
    }

    /* access modifiers changed from: package-private */
    public int q() {
        return this.f90698c;
    }

    /* access modifiers changed from: package-private */
    public int r() {
        return this.f90697b;
    }

    public String toString() {
        return this.f90696a.toString();
    }

    public abstract String x();

    public abstract String y();

    public abstract d z();
}
