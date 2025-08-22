package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Writer;
import java.io.IOException;
import java.util.Arrays;

public final class v3 {

    /* renamed from: f  reason: collision with root package name */
    private static final int f10803f = 8;

    /* renamed from: g  reason: collision with root package name */
    private static final v3 f10804g = new v3(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    private int f10805a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f10806b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f10807c;

    /* renamed from: d  reason: collision with root package name */
    private int f10808d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f10809e;

    private v3() {
        this(0, new int[8], new Object[8], true);
    }

    private v3(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f10808d = -1;
        this.f10805a = i10;
        this.f10806b = iArr;
        this.f10807c = objArr;
        this.f10809e = z10;
    }

    private void b() {
        int i10 = this.f10805a;
        int[] iArr = this.f10806b;
        if (i10 == iArr.length) {
            int i11 = i10 + (i10 < 4 ? 8 : i10 >> 1);
            this.f10806b = Arrays.copyOf(iArr, i11);
            this.f10807c = Arrays.copyOf(this.f10807c, i11);
        }
    }

    private static boolean c(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static boolean d(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    public static v3 e() {
        return f10804g;
    }

    private static int h(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    private static int i(Object[] objArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + objArr[i12].hashCode();
        }
        return i11;
    }

    /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    private androidx.datastore.preferences.protobuf.v3 l(androidx.datastore.preferences.protobuf.w r2) throws java.io.IOException {
        /*
            r1 = this;
        L_0x0000:
            int r0 = r2.Y()
            if (r0 == 0) goto L_0x000c
            boolean r0 = r1.k(r0, r2)
            if (r0 != 0) goto L_0x0000
        L_0x000c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.v3.l(androidx.datastore.preferences.protobuf.w):androidx.datastore.preferences.protobuf.v3");
    }

    static v3 o(v3 v3Var, v3 v3Var2) {
        int i10 = v3Var.f10805a + v3Var2.f10805a;
        int[] copyOf = Arrays.copyOf(v3Var.f10806b, i10);
        System.arraycopy(v3Var2.f10806b, 0, copyOf, v3Var.f10805a, v3Var2.f10805a);
        Object[] copyOf2 = Arrays.copyOf(v3Var.f10807c, i10);
        System.arraycopy(v3Var2.f10807c, 0, copyOf2, v3Var.f10805a, v3Var2.f10805a);
        return new v3(i10, copyOf, copyOf2, true);
    }

    static v3 p() {
        return new v3();
    }

    private static void u(int i10, Object obj, Writer writer) throws IOException {
        int a10 = WireFormat.a(i10);
        int b10 = WireFormat.b(i10);
        if (b10 == 0) {
            writer.x(a10, ((Long) obj).longValue());
        } else if (b10 == 1) {
            writer.t(a10, ((Long) obj).longValue());
        } else if (b10 == 2) {
            writer.O(a10, (ByteString) obj);
        } else if (b10 != 3) {
            if (b10 == 5) {
                writer.c(a10, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
        } else if (writer.u() == Writer.FieldOrder.ASCENDING) {
            writer.A(a10);
            ((v3) obj).w(writer);
            writer.G(a10);
        } else {
            writer.G(a10);
            ((v3) obj).w(writer);
            writer.A(a10);
        }
    }

    /* access modifiers changed from: package-private */
    public void a() {
        if (!this.f10809e) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof v3)) {
            return false;
        }
        v3 v3Var = (v3) obj;
        int i10 = this.f10805a;
        return i10 == v3Var.f10805a && c(this.f10806b, v3Var.f10806b, i10) && d(this.f10807c, v3Var.f10807c, this.f10805a);
    }

    public int f() {
        int i10;
        int i11 = this.f10808d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f10805a; i13++) {
            int i14 = this.f10806b[i13];
            int a10 = WireFormat.a(i14);
            int b10 = WireFormat.b(i14);
            if (b10 == 0) {
                i10 = CodedOutputStream.a1(a10, ((Long) this.f10807c[i13]).longValue());
            } else if (b10 == 1) {
                i10 = CodedOutputStream.o0(a10, ((Long) this.f10807c[i13]).longValue());
            } else if (b10 == 2) {
                i10 = CodedOutputStream.g0(a10, (ByteString) this.f10807c[i13]);
            } else if (b10 == 3) {
                i10 = (CodedOutputStream.X0(a10) * 2) + ((v3) this.f10807c[i13]).f();
            } else if (b10 == 5) {
                i10 = CodedOutputStream.m0(a10, ((Integer) this.f10807c[i13]).intValue());
            } else {
                throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
            }
            i12 += i10;
        }
        this.f10808d = i12;
        return i12;
    }

    public int g() {
        int i10 = this.f10808d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f10805a; i12++) {
            i11 += CodedOutputStream.K0(WireFormat.a(this.f10806b[i12]), (ByteString) this.f10807c[i12]);
        }
        this.f10808d = i11;
        return i11;
    }

    public int hashCode() {
        int i10 = this.f10805a;
        return ((((527 + i10) * 31) + h(this.f10806b, i10)) * 31) + i(this.f10807c, this.f10805a);
    }

    public void j() {
        this.f10809e = false;
    }

    /* access modifiers changed from: package-private */
    public boolean k(int i10, w wVar) throws IOException {
        a();
        int a10 = WireFormat.a(i10);
        int b10 = WireFormat.b(i10);
        if (b10 == 0) {
            r(i10, Long.valueOf(wVar.G()));
            return true;
        } else if (b10 == 1) {
            r(i10, Long.valueOf(wVar.B()));
            return true;
        } else if (b10 == 2) {
            r(i10, wVar.x());
            return true;
        } else if (b10 == 3) {
            v3 v3Var = new v3();
            v3Var.l(wVar);
            wVar.a(WireFormat.c(a10, 4));
            r(i10, v3Var);
            return true;
        } else if (b10 == 4) {
            return false;
        } else {
            if (b10 == 5) {
                r(i10, Integer.valueOf(wVar.A()));
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    /* access modifiers changed from: package-private */
    public v3 m(int i10, ByteString byteString) {
        a();
        if (i10 != 0) {
            r(WireFormat.c(i10, 2), byteString);
            return this;
        }
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    /* access modifiers changed from: package-private */
    public v3 n(int i10, int i11) {
        a();
        if (i10 != 0) {
            r(WireFormat.c(i10, 0), Long.valueOf((long) i11));
            return this;
        }
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    /* access modifiers changed from: package-private */
    public final void q(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f10805a; i11++) {
            a2.c(sb2, i10, String.valueOf(WireFormat.a(this.f10806b[i11])), this.f10807c[i11]);
        }
    }

    /* access modifiers changed from: package-private */
    public void r(int i10, Object obj) {
        a();
        b();
        int[] iArr = this.f10806b;
        int i11 = this.f10805a;
        iArr[i11] = i10;
        this.f10807c[i11] = obj;
        this.f10805a = i11 + 1;
    }

    public void s(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f10805a; i10++) {
            codedOutputStream.Y1(WireFormat.a(this.f10806b[i10]), (ByteString) this.f10807c[i10]);
        }
    }

    /* access modifiers changed from: package-private */
    public void t(Writer writer) throws IOException {
        if (writer.u() == Writer.FieldOrder.DESCENDING) {
            for (int i10 = this.f10805a - 1; i10 >= 0; i10--) {
                writer.b(WireFormat.a(this.f10806b[i10]), this.f10807c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f10805a; i11++) {
            writer.b(WireFormat.a(this.f10806b[i11]), this.f10807c[i11]);
        }
    }

    public void v(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f10805a; i10++) {
            int i11 = this.f10806b[i10];
            int a10 = WireFormat.a(i11);
            int b10 = WireFormat.b(i11);
            if (b10 == 0) {
                codedOutputStream.g(a10, ((Long) this.f10807c[i10]).longValue());
            } else if (b10 == 1) {
                codedOutputStream.t(a10, ((Long) this.f10807c[i10]).longValue());
            } else if (b10 == 2) {
                codedOutputStream.O(a10, (ByteString) this.f10807c[i10]);
            } else if (b10 == 3) {
                codedOutputStream.g2(a10, 3);
                ((v3) this.f10807c[i10]).v(codedOutputStream);
                codedOutputStream.g2(a10, 4);
            } else if (b10 == 5) {
                codedOutputStream.c(a10, ((Integer) this.f10807c[i10]).intValue());
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public void w(Writer writer) throws IOException {
        if (this.f10805a != 0) {
            if (writer.u() == Writer.FieldOrder.ASCENDING) {
                for (int i10 = 0; i10 < this.f10805a; i10++) {
                    u(this.f10806b[i10], this.f10807c[i10], writer);
                }
                return;
            }
            for (int i11 = this.f10805a - 1; i11 >= 0; i11--) {
                u(this.f10806b[i11], this.f10807c[i11], writer);
            }
        }
    }
}
