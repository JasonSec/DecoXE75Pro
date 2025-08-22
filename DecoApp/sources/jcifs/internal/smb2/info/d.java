package jcifs.internal.smb2.info;

import jcifs.CIFSException;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.dtyp.b;
import tl.g;
import tl.i;
import vl.e;
import vl.f;
import vl.h;
import wl.a;

public class d extends jcifs.internal.smb2.d {

    /* renamed from: n1  reason: collision with root package name */
    private byte f91417n1;

    /* renamed from: o1  reason: collision with root package name */
    private byte f91418o1;

    /* renamed from: p1  reason: collision with root package name */
    private i f91419p1;

    public d(g gVar, byte b10, byte b11) {
        super(gVar);
        this.f91417n1 = b10;
        this.f91418o1 = b11;
    }

    private static i i1(byte b10) throws SMBProtocolDecodingException {
        if (b10 == 6) {
            return new h();
        }
        throw new SMBProtocolDecodingException("Unknown file info class " + b10);
    }

    private static i j1(byte b10) throws SMBProtocolDecodingException {
        if (b10 == 3) {
            return new f();
        }
        if (b10 == 7) {
            return new e();
        }
        throw new SMBProtocolDecodingException("Unknown filesystem info class " + b10);
    }

    private static i k1(byte b10, byte b11) throws SMBProtocolDecodingException {
        if (b10 == 1) {
            return i1(b11);
        }
        if (b10 == 2) {
            return j1(b11);
        }
        if (b10 == 3) {
            return m1(b11);
        }
        if (b10 == 4) {
            return l1(b11);
        }
        throw new SMBProtocolDecodingException("Unknwon information type " + b10);
    }

    private static i l1(byte b10) throws SMBProtocolDecodingException {
        throw new SMBProtocolDecodingException("Unknown quota info class " + b10);
    }

    private static i m1(byte b10) throws SMBProtocolDecodingException {
        return new b();
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 9) {
            int a10 = a.a(bArr, i10 + 2) + H0();
            int i11 = i10 + 4;
            int b10 = a.b(bArr, i11);
            int i12 = i11 + 4;
            i k12 = k1(this.f91417n1, this.f91418o1);
            if (k12 != null) {
                k12.f(bArr, a10, b10);
            }
            int max = Math.max(i12, a10 + b10);
            this.f91419p1 = k12;
            return max - i10;
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 9");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    public i n1() {
        return this.f91419p1;
    }

    public <T extends i> T o1(Class<T> cls) throws CIFSException {
        if (cls.isAssignableFrom(this.f91419p1.getClass())) {
            return n1();
        }
        throw new CIFSException("Incompatible file information class");
    }
}
