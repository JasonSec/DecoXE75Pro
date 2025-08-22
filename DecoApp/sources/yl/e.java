package yl;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Date;
import jcifs.pac.PACDecodingException;
import jcifs.smb.u;
import kotlin.z0;
import org.xbill.DNS.TTL;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private DataInputStream f98545a;

    /* renamed from: b  reason: collision with root package name */
    private int f98546b;

    public e(InputStream inputStream) throws IOException {
        this.f98545a = new DataInputStream(inputStream);
        this.f98546b = inputStream.available();
    }

    public void a(int i10) throws IOException {
        int available = (this.f98546b - this.f98545a.available()) & (i10 - 1);
        if (i10 != 0 && available != 0) {
            this.f98545a.skip((long) (i10 - available));
        }
    }

    public int b() throws IOException {
        return this.f98545a.available();
    }

    public byte c() throws IOException {
        return this.f98545a.readByte();
    }

    public char d() throws IOException {
        a(2);
        return this.f98545a.readChar();
    }

    public Date e() throws IOException {
        long p10 = p();
        long p11 = p();
        if (p11 == TTL.MAX_VALUE || p10 == 4294967295L) {
            return null;
        }
        return new Date(BigInteger.valueOf(p10).add(BigInteger.valueOf(p11).shiftLeft(32)).divide(BigInteger.valueOf(10000)).add(BigInteger.valueOf(-11644473600000L)).longValue());
    }

    public void f(byte[] bArr) throws IOException {
        this.f98545a.readFully(bArr);
    }

    public void g(byte[] bArr, int i10, int i11) throws IOException {
        this.f98545a.readFully(bArr, i10, i11);
    }

    public u h() throws IOException, PACDecodingException {
        byte[] bArr = new byte[4];
        f(bArr);
        byte[] bArr2 = new byte[12];
        bArr2[0] = 1;
        bArr2[1] = (byte) 1;
        System.arraycopy(new byte[]{0, 0, 0, 0, 0, 5}, 0, bArr2, 2, 6);
        System.arraycopy(bArr, 0, bArr2, 8, 4);
        return new u(bArr2, 0);
    }

    public int i() throws IOException {
        a(4);
        return Integer.reverseBytes(this.f98545a.readInt());
    }

    public long j() throws IOException {
        a(8);
        return Long.reverseBytes(this.f98545a.readLong());
    }

    public short k() throws IOException {
        a(2);
        return Short.reverseBytes(this.f98545a.readShort());
    }

    public u l() throws IOException, PACDecodingException {
        byte[] bArr = new byte[((i() * 4) + 8)];
        f(bArr);
        return new u(bArr, 0);
    }

    public String m() throws IOException, PACDecodingException {
        int i10 = i();
        int i11 = i();
        int i12 = i();
        if (i11 > i10 || i12 > i10 - i11) {
            throw new PACDecodingException("Malformed string in PAC");
        }
        this.f98545a.skip((long) (i11 * 2));
        char[] cArr = new char[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            cArr[i13] = (char) k();
        }
        return new String(cArr);
    }

    public k n() throws IOException, PACDecodingException {
        short k10 = k();
        short k11 = k();
        int i10 = i();
        if (k11 >= k10) {
            return new k(k10, k11, i10);
        }
        throw new PACDecodingException("Malformed string in PAC");
    }

    public int o() throws IOException {
        return c() & 255;
    }

    public long p() throws IOException {
        return ((long) i()) & 4294967295L;
    }

    public int q() throws IOException {
        return k() & z0.f92958d;
    }

    public int r(int i10) throws IOException {
        return this.f98545a.skipBytes(i10);
    }
}
