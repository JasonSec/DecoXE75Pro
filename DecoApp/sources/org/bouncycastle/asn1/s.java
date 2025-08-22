package org.bouncycastle.asn1;

import dp.c;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class s extends FilterInputStream implements p1 {

    /* renamed from: a  reason: collision with root package name */
    private final int f96924a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f96925b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[][] f96926c;

    public s(InputStream inputStream) {
        this(inputStream, n3.a(inputStream));
    }

    public s(InputStream inputStream, int i10) {
        this(inputStream, i10, false);
    }

    public s(InputStream inputStream, int i10, boolean z10) {
        this(inputStream, i10, z10, new byte[11][]);
    }

    private s(InputStream inputStream, int i10, boolean z10, byte[][] bArr) {
        super(inputStream);
        this.f96924a = i10;
        this.f96925b = z10;
        this.f96926c = bArr;
    }

    public s(InputStream inputStream, boolean z10) {
        this(inputStream, n3.a(inputStream), z10);
    }

    public s(byte[] bArr) {
        this((InputStream) new ByteArrayInputStream(bArr), bArr.length);
    }

    public s(byte[] bArr, boolean z10) {
        this(new ByteArrayInputStream(bArr), bArr.length, z10);
    }

    static c0 g(int i10, g3 g3Var, byte[][] bArr) throws IOException {
        switch (i10) {
            case 1:
                return f.Y(j(g3Var, bArr));
            case 2:
                return t.Y(g3Var.h());
            case 3:
                return d.Y(g3Var.h());
            case 4:
                return z.Y(g3Var.h());
            case 5:
                return u.Y(g3Var.h());
            case 6:
                return y.Z(j(g3Var, bArr), true);
            case 7:
                return x.Y(g3Var.h());
            case 10:
                return k.Y(j(g3Var, bArr), true);
            case 12:
                return r0.Y(g3Var.h());
            case 13:
                return e0.Z(g3Var.h(), false);
            case 18:
                return v.Y(g3Var.h());
            case 19:
                return d0.Y(g3Var.h());
            case 20:
                return l0.Y(g3Var.h());
            case 21:
                return w0.Y(g3Var.h());
            case 22:
                return r.Y(g3Var.h());
            case 23:
                return q0.Y(g3Var.h());
            case 24:
                return o.b0(g3Var.h());
            case 25:
                return q.Y(g3Var.h());
            case 26:
                return x0.Y(g3Var.h());
            case 27:
                return n.Y(g3Var.h());
            case 28:
                return s0.Y(g3Var.h());
            case 30:
                return c.Z(h(g3Var));
            default:
                throw new IOException("unknown tag " + i10 + " encountered");
        }
    }

    private static char[] h(g3 g3Var) throws IOException {
        int i10;
        int e10 = g3Var.e();
        if ((e10 & 1) == 0) {
            int i11 = e10 / 2;
            char[] cArr = new char[i11];
            byte[] bArr = new byte[8];
            int i12 = 0;
            int i13 = 0;
            while (e10 >= 8) {
                if (c.h(g3Var, bArr, 0, 8) == 8) {
                    cArr[i13] = (char) ((bArr[0] << 8) | (bArr[1] & 255));
                    cArr[i13 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & 255));
                    cArr[i13 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & 255));
                    cArr[i13 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & 255));
                    i13 += 4;
                    e10 -= 8;
                } else {
                    throw new EOFException("EOF encountered in middle of BMPString");
                }
            }
            if (e10 > 0) {
                if (c.h(g3Var, bArr, 0, e10) == e10) {
                    while (true) {
                        int i14 = i12 + 1;
                        int i15 = i14 + 1;
                        i10 = i13 + 1;
                        cArr[i13] = (char) ((bArr[i12] << 8) | (bArr[i14] & 255));
                        if (i15 >= e10) {
                            break;
                        }
                        i12 = i15;
                        i13 = i10;
                    }
                    i13 = i10;
                } else {
                    throw new EOFException("EOF encountered in middle of BMPString");
                }
            }
            if (g3Var.e() == 0 && i11 == i13) {
                return cArr;
            }
            throw new IllegalStateException();
        }
        throw new IOException("malformed BMPString encoding encountered");
    }

    private static byte[] j(g3 g3Var, byte[][] bArr) throws IOException {
        int e10 = g3Var.e();
        if (e10 >= bArr.length) {
            return g3Var.h();
        }
        byte[] bArr2 = bArr[e10];
        if (bArr2 == null) {
            bArr2 = new byte[e10];
            bArr[e10] = bArr2;
        }
        g3Var.g(bArr2);
        return bArr2;
    }

    static int q(InputStream inputStream, int i10, boolean z10) throws IOException {
        int read = inputStream.read();
        if ((read >>> 7) == 0) {
            return read;
        }
        if (128 == read) {
            return -1;
        }
        if (read < 0) {
            throw new EOFException("EOF found when length expected");
        } else if (255 != read) {
            int i11 = read & 127;
            int i12 = 0;
            int i13 = 0;
            do {
                int read2 = inputStream.read();
                if (read2 < 0) {
                    throw new EOFException("EOF found reading length");
                } else if ((i12 >>> 23) == 0) {
                    i12 = (i12 << 8) + read2;
                    i13++;
                } else {
                    throw new IOException("long form definite-length more than 31 bits");
                }
            } while (i13 < i11);
            if (i12 < i10 || z10) {
                return i12;
            }
            throw new IOException("corrupted stream - out of bounds length found: " + i12 + " >= " + i10);
        } else {
            throw new IOException("invalid long form definite-length 0xFF");
        }
    }

    static int x(InputStream inputStream, int i10) throws IOException {
        int i11 = i10 & 31;
        if (i11 != 31) {
            return i11;
        }
        int read = inputStream.read();
        if (read < 31) {
            if (read < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            throw new IOException("corrupted stream - high tag number < 31 found");
        } else if ((read & 127) != 0) {
            int i12 = 0;
            while ((read & 128) != 0) {
                if ((i12 >>> 24) == 0) {
                    i12 = ((read & 127) | i12) << 7;
                    read = inputStream.read();
                    if (read < 0) {
                        throw new EOFException("EOF found inside tag value.");
                    }
                } else {
                    throw new IOException("Tag number more than 31 bits");
                }
            }
            return i12 | (read & 127);
        } else {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
    }

    /* access modifiers changed from: package-private */
    public i A(g3 g3Var) throws IOException {
        int e10 = g3Var.e();
        return e10 < 1 ? new i(0) : new s(g3Var, e10, this.f96925b, this.f96926c).z();
    }

    /* access modifiers changed from: package-private */
    public d a(i iVar) throws IOException {
        int i10 = iVar.i();
        d[] dVarArr = new d[i10];
        int i11 = 0;
        while (i11 != i10) {
            h g10 = iVar.g(i11);
            if (g10 instanceof d) {
                dVarArr[i11] = (d) g10;
                i11++;
            } else {
                throw new ASN1Exception("unknown object encountered in constructed BIT STRING: " + g10.getClass());
            }
        }
        return new a1(dVarArr);
    }

    /* access modifiers changed from: package-private */
    public z c(i iVar) throws IOException {
        int i10 = iVar.i();
        z[] zVarArr = new z[i10];
        int i11 = 0;
        while (i11 != i10) {
            h g10 = iVar.g(i11);
            if (g10 instanceof z) {
                zVarArr[i11] = (z) g10;
                i11++;
            } else {
                throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + g10.getClass());
            }
        }
        return new e1(zVarArr);
    }

    /* access modifiers changed from: protected */
    public c0 e(int i10, int i11, int i12) throws IOException {
        g3 g3Var = new g3(this, i12, this.f96924a);
        if ((i10 & p1.f96724s4) == 0) {
            return g(i11, g3Var, this.f96926c);
        }
        int i13 = i10 & 192;
        boolean z10 = true;
        if (i13 != 0) {
            if ((i10 & 32) == 0) {
                z10 = false;
            }
            return y(i13, i11, z10, g3Var);
        } else if (i11 == 3) {
            return a(A(g3Var));
        } else {
            if (i11 == 4) {
                return c(A(g3Var));
            }
            if (i11 == 8) {
                return x2.a(A(g3Var)).g0();
            }
            if (i11 == 16) {
                return g3Var.e() < 1 ? x2.f97138a : this.f96925b ? new k3(g3Var.h()) : x2.a(A(g3Var));
            }
            if (i11 == 17) {
                return x2.b(A(g3Var));
            }
            throw new IOException("unknown tag " + i11 + " encountered");
        }
    }

    /* access modifiers changed from: package-private */
    public int l() {
        return this.f96924a;
    }

    /* access modifiers changed from: protected */
    public int m() throws IOException {
        return q(this, this.f96924a, false);
    }

    public c0 r() throws IOException {
        int read = read();
        if (read > 0) {
            int x10 = x(this, read);
            int m10 = m();
            if (m10 >= 0) {
                try {
                    return e(read, x10, m10);
                } catch (IllegalArgumentException e10) {
                    throw new ASN1Exception("corrupted stream detected", e10);
                }
            } else if ((read & 32) != 0) {
                j0 j0Var = new j0(new i3(this, this.f96924a), this.f96924a, this.f96926c);
                int i10 = read & 192;
                if (i10 != 0) {
                    return j0Var.c(i10, x10);
                }
                if (x10 == 3) {
                    return b1.a(j0Var);
                }
                if (x10 == 4) {
                    return g1.a(j0Var);
                }
                if (x10 == 8) {
                    return w1.a(j0Var);
                }
                if (x10 == 16) {
                    return k1.a(j0Var);
                }
                if (x10 == 17) {
                    return m1.a(j0Var);
                }
                throw new IOException("unknown BER object encountered");
            } else {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
        } else if (read != 0) {
            return null;
        } else {
            throw new IOException("unexpected end-of-contents marker");
        }
    }

    /* access modifiers changed from: protected */
    public void readFully(byte[] bArr) throws IOException {
        if (c.h(this, bArr, 0, bArr.length) != bArr.length) {
            throw new EOFException("EOF encountered in middle of object");
        }
    }

    /* access modifiers changed from: package-private */
    public c0 y(int i10, int i11, boolean z10, g3 g3Var) throws IOException {
        return !z10 ? n0.b0(i10, i11, g3Var.h()) : n0.Z(i10, i11, A(g3Var));
    }

    /* access modifiers changed from: package-private */
    public i z() throws IOException {
        c0 r10 = r();
        if (r10 == null) {
            return new i(0);
        }
        i iVar = new i();
        do {
            iVar.a(r10);
            r10 = r();
        } while (r10 != null);
        return iVar;
    }
}
