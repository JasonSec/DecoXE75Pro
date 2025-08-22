package org.apache.commons.net.ntp;

import android.support.v4.media.session.PlaybackStateCompat;
import com.alibaba.android.arouter.utils.b;
import java.net.DatagramPacket;
import java.util.Arrays;

public class c implements d {
    private static final int A = 0;
    private static final int B = 0;
    private static final int C = 3;
    private static final int D = 0;
    private static final int E = 6;
    private static final int F = 1;
    private static final int G = 2;
    private static final int H = 3;
    private static final int I = 4;
    private static final int J = 8;
    private static final int K = 12;
    private static final int L = 16;
    private static final int M = 24;
    private static final int N = 32;
    private static final int O = 40;

    /* renamed from: z  reason: collision with root package name */
    private static final int f95156z = 0;

    /* renamed from: x  reason: collision with root package name */
    private final byte[] f95157x = new byte[48];

    /* renamed from: y  reason: collision with root package name */
    private volatile DatagramPacket f95158y;

    private int F(int i10) {
        return N(this.f95157x[i10 + 3]) | (N(this.f95157x[i10]) << 24) | (N(this.f95157x[i10 + 1]) << 16) | (N(this.f95157x[i10 + 2]) << 8);
    }

    private long G(int i10) {
        return (O(this.f95157x[i10]) << 56) | (O(this.f95157x[i10 + 1]) << 48) | (O(this.f95157x[i10 + 2]) << 40) | (O(this.f95157x[i10 + 3]) << 32) | (O(this.f95157x[i10 + 4]) << 24) | (O(this.f95157x[i10 + 5]) << 16) | (O(this.f95157x[i10 + 6]) << 8) | O(this.f95157x[i10 + 7]);
    }

    private TimeStamp H(int i10) {
        return new TimeStamp(G(i10));
    }

    private String I() {
        return Integer.toHexString(d());
    }

    private String J() {
        return N(this.f95157x[12]) + b.f17338h + N(this.f95157x[13]) + b.f17338h + N(this.f95157x[14]) + b.f17338h + N(this.f95157x[15]);
    }

    private String K() {
        char c10;
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 <= 3 && (c10 = (char) this.f95157x[i10 + 12]) != 0) {
            sb2.append(c10);
            i10++;
        }
        return sb2.toString();
    }

    private void L(int i10, int i11) {
        for (int i12 = 3; i12 >= 0; i12--) {
            this.f95157x[i10 + i12] = (byte) (i11 & 255);
            i11 >>>= 8;
        }
    }

    private void M(int i10, TimeStamp timeStamp) {
        long ntpValue = timeStamp == null ? 0 : timeStamp.ntpValue();
        for (int i11 = 7; i11 >= 0; i11--) {
            this.f95157x[i10 + i11] = (byte) ((int) (255 & ntpValue));
            ntpValue >>>= 8;
        }
    }

    protected static final int N(byte b10) {
        return b10 & 255;
    }

    protected static final long O(byte b10) {
        return (long) (b10 & 255);
    }

    public void A(TimeStamp timeStamp) {
        M(16, timeStamp);
    }

    public void B(DatagramPacket datagramPacket) {
        if (datagramPacket == null || datagramPacket.getLength() < this.f95157x.length) {
            throw new IllegalArgumentException();
        }
        byte[] data = datagramPacket.getData();
        int length = datagramPacket.getLength();
        byte[] bArr = this.f95157x;
        if (length > bArr.length) {
            length = bArr.length;
        }
        System.arraycopy(data, 0, bArr, 0, length);
        DatagramPacket h10 = h();
        h10.setAddress(datagramPacket.getAddress());
        int port = datagramPacket.getPort();
        if (port <= 0) {
            port = 123;
        }
        h10.setPort(port);
        h10.setData(this.f95157x);
    }

    public String C() {
        return b.b(a());
    }

    public String D() {
        int version = getVersion();
        int n10 = n();
        if (version == 3 || version == 4) {
            if (n10 == 0 || n10 == 1) {
                return K();
            }
            if (version == 4) {
                return I();
            }
        }
        return n10 >= 2 ? J() : I();
    }

    public void E(int i10) {
        byte[] bArr = this.f95157x;
        bArr[0] = (byte) ((i10 & 7) | (bArr[0] & 248));
    }

    public int a() {
        return (N(this.f95157x[0]) >> 0) & 7;
    }

    public int b() {
        return this.f95157x[3];
    }

    public int c() {
        return F(8);
    }

    public int d() {
        return F(12);
    }

    public TimeStamp e() {
        return H(16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f95157x, ((c) obj).f95157x);
    }

    public void f(int i10) {
        L(8, i10);
    }

    public double g() {
        return ((double) c()) / 65.536d;
    }

    public String getType() {
        return d.f95178t;
    }

    public int getVersion() {
        return (N(this.f95157x[0]) >> 3) & 7;
    }

    public synchronized DatagramPacket h() {
        if (this.f95158y == null) {
            byte[] bArr = this.f95157x;
            this.f95158y = new DatagramPacket(bArr, bArr.length);
            this.f95158y.setPort(123);
        }
        return this.f95158y;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f95157x);
    }

    public int i() {
        return (N(this.f95157x[0]) >> 6) & 3;
    }

    public TimeStamp j() {
        return H(32);
    }

    public long k() {
        return (((long) c()) * 1000) / PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
    }

    public void l(int i10) {
        byte[] bArr = this.f95157x;
        bArr[0] = (byte) (((i10 & 3) << 6) | (bArr[0] & 63));
    }

    public void m(int i10) {
        L(4, i10);
    }

    public int n() {
        return N(this.f95157x[1]);
    }

    public TimeStamp o() {
        return H(24);
    }

    public void p(TimeStamp timeStamp) {
        M(40, timeStamp);
    }

    public void q(int i10) {
        this.f95157x[3] = (byte) (i10 & 255);
    }

    public void r(int i10) {
        this.f95157x[1] = (byte) (i10 & 255);
    }

    public int s() {
        return F(4);
    }

    public void setVersion(int i10) {
        byte[] bArr = this.f95157x;
        bArr[0] = (byte) (((i10 & 7) << 3) | (bArr[0] & 199));
    }

    public void t(TimeStamp timeStamp) {
        M(24, timeStamp);
    }

    public String toString() {
        return "[version:" + getVersion() + ", mode:" + a() + ", poll:" + u() + ", precision:" + b() + ", delay:" + s() + ", dispersion(ms):" + g() + ", id:" + D() + ", xmitTime:" + z().toDateString() + " ]";
    }

    public int u() {
        return this.f95157x[2];
    }

    public void v(TimeStamp timeStamp) {
        M(32, timeStamp);
    }

    public void w(int i10) {
        L(12, i10);
    }

    public double x() {
        return ((double) s()) / 65.536d;
    }

    public void y(int i10) {
        this.f95157x[2] = (byte) (i10 & 255);
    }

    public TimeStamp z() {
        return H(40);
    }
}
