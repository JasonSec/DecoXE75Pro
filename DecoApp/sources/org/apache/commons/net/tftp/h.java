package org.apache.commons.net.tftp;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.util.Locale;
import jcifs.internal.smb1.c;

public abstract class h extends f {

    /* renamed from: m  reason: collision with root package name */
    static final String[] f95426m = {"netascii", "octet"};

    /* renamed from: n  reason: collision with root package name */
    private static final byte[][] f95427n = {new byte[]{110, 101, c.f91095n1, 97, c.f91094m1, 99, 105, 105, 0}, new byte[]{111, 99, c.f91095n1, 101, c.f91095n1, 0}};

    /* renamed from: k  reason: collision with root package name */
    private final int f95428k;

    /* renamed from: l  reason: collision with root package name */
    private final String f95429l;

    h(int i10, DatagramPacket datagramPacket) throws TFTPPacketException {
        super(i10, datagramPacket.getAddress(), datagramPacket.getPort());
        byte[] data = datagramPacket.getData();
        if (d() == data[1]) {
            StringBuilder sb2 = new StringBuilder();
            int length = datagramPacket.getLength();
            int i11 = 2;
            while (i11 < length) {
                byte b10 = data[i11];
                if (b10 == 0) {
                    break;
                }
                sb2.append((char) b10);
                i11++;
            }
            this.f95429l = sb2.toString();
            if (i11 < length) {
                int i12 = 0;
                sb2.setLength(0);
                for (int i13 = i11 + 1; i13 < length; i13++) {
                    byte b11 = data[i13];
                    if (b11 == 0) {
                        break;
                    }
                    sb2.append((char) b11);
                }
                String lowerCase = sb2.toString().toLowerCase(Locale.ENGLISH);
                int length2 = f95426m.length;
                int i14 = 0;
                while (true) {
                    if (i14 >= length2) {
                        break;
                    } else if (lowerCase.equals(f95426m[i14])) {
                        i12 = i14;
                        break;
                    } else {
                        i14++;
                    }
                }
                this.f95428k = i12;
                if (i14 >= length2) {
                    throw new TFTPPacketException("Unrecognized TFTP transfer mode: " + lowerCase);
                }
                return;
            }
            throw new TFTPPacketException("Bad filename and mode format.");
        }
        throw new TFTPPacketException("TFTP operator code does not match type.");
    }

    h(InetAddress inetAddress, int i10, int i11, String str, int i12) {
        super(i11, inetAddress, i10);
        this.f95429l = str;
        this.f95428k = i12;
    }

    /* access modifiers changed from: package-private */
    public final DatagramPacket a(DatagramPacket datagramPacket, byte[] bArr) {
        int length = this.f95429l.length();
        byte[][] bArr2 = f95427n;
        int length2 = bArr2[this.f95428k].length;
        bArr[0] = 0;
        bArr[1] = (byte) this.f95423a;
        System.arraycopy(this.f95429l.getBytes(), 0, bArr, 2, length);
        bArr[length + 2] = 0;
        System.arraycopy(bArr2[this.f95428k], 0, bArr, length + 3, length2);
        datagramPacket.setAddress(this.f95425c);
        datagramPacket.setPort(this.f95424b);
        datagramPacket.setData(bArr);
        datagramPacket.setLength(length + length2 + 3);
        return datagramPacket;
    }

    public final DatagramPacket e() {
        int length = this.f95429l.length();
        byte[][] bArr = f95427n;
        int length2 = bArr[this.f95428k].length;
        int i10 = length + length2 + 4;
        byte[] bArr2 = new byte[i10];
        bArr2[0] = 0;
        bArr2[1] = (byte) this.f95423a;
        System.arraycopy(this.f95429l.getBytes(), 0, bArr2, 2, length);
        bArr2[length + 2] = 0;
        System.arraycopy(bArr[this.f95428k], 0, bArr2, length + 3, length2);
        return new DatagramPacket(bArr2, i10, this.f95425c, this.f95424b);
    }

    public final String i() {
        return this.f95429l;
    }

    public final int j() {
        return this.f95428k;
    }
}
