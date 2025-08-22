package ve;

import io.netty.buffer.ByteBuf;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.zip.CRC32;

public class a {

    /* renamed from: j  reason: collision with root package name */
    public static final int f68164j = 24;

    /* renamed from: k  reason: collision with root package name */
    private static final int f68165k = 4;

    /* renamed from: l  reason: collision with root package name */
    private static final int f68166l = 4;

    /* renamed from: m  reason: collision with root package name */
    private static final int f68167m = 8;

    /* renamed from: n  reason: collision with root package name */
    private static final int f68168n = 4;

    /* renamed from: o  reason: collision with root package name */
    private static final int f68169o = -1832963859;

    /* renamed from: p  reason: collision with root package name */
    private static final byte f68170p = 1;

    /* renamed from: q  reason: collision with root package name */
    private static final byte f68171q = 1;

    /* renamed from: r  reason: collision with root package name */
    private static final byte f68172r = 2;

    /* renamed from: s  reason: collision with root package name */
    private static final int f68173s = 0;

    /* renamed from: t  reason: collision with root package name */
    private static final int f68174t = -1;

    /* renamed from: u  reason: collision with root package name */
    private static final byte f68175u = 1;

    /* renamed from: v  reason: collision with root package name */
    private static final byte f68176v = 2;

    /* renamed from: w  reason: collision with root package name */
    private static final byte f68177w = 0;

    /* renamed from: a  reason: collision with root package name */
    private byte f68178a;

    /* renamed from: b  reason: collision with root package name */
    private byte f68179b;

    /* renamed from: c  reason: collision with root package name */
    private byte f68180c;

    /* renamed from: d  reason: collision with root package name */
    private byte f68181d;

    /* renamed from: e  reason: collision with root package name */
    private int f68182e;

    /* renamed from: f  reason: collision with root package name */
    private String f68183f;

    /* renamed from: g  reason: collision with root package name */
    private int f68184g;

    /* renamed from: h  reason: collision with root package name */
    private int f68185h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f68186i;

    public a(byte b10, byte b11, String str, int i10, byte[] bArr) {
        this.f68178a = 1;
        this.f68181d = 0;
        this.f68179b = b10;
        this.f68180c = b11;
        this.f68184g = i10;
        if (bArr == null) {
            this.f68182e = 0;
        } else {
            this.f68182e = bArr.length;
        }
        this.f68183f = str;
        this.f68185h = f68169o;
        this.f68186i = bArr;
    }

    public a(ByteBuf byteBuf) {
        this.f68178a = 1;
        this.f68179b = 1;
        this.f68181d = 0;
        this.f68178a = byteBuf.readByte();
        this.f68179b = byteBuf.readByte();
        this.f68180c = byteBuf.readByte();
        this.f68181d = byteBuf.readByte();
        this.f68182e = byteBuf.readInt();
        this.f68183f = byteBuf.readBytes(8).toString(StandardCharsets.UTF_8);
        this.f68184g = byteBuf.readInt();
        this.f68185h = byteBuf.readInt();
        int i10 = this.f68182e;
        if (i10 <= 0) {
            return;
        }
        if (i10 > byteBuf.readableBytes()) {
            byteBuf.resetReaderIndex();
            return;
        }
        byte[] bArr = new byte[this.f68182e];
        this.f68186i = bArr;
        byteBuf.readBytes(bArr);
    }

    public static int b() {
        return (int) (new SecureRandom().nextLong() & -1);
    }

    public static a p(int i10, byte[] bArr, boolean z10) {
        return new a(z10 ? (byte) 2 : 1, (byte) 1, "", i10, bArr);
    }

    public static a q(String str, int i10, byte[] bArr, boolean z10) {
        return new a(z10 ? (byte) 2 : 1, (byte) 2, str, i10, bArr);
    }

    public boolean A() {
        byte[] bArr;
        int i10 = this.f68182e;
        if (i10 < 0) {
            return false;
        }
        if (i10 > 0 && ((bArr = this.f68186i) == null || i10 != bArr.length)) {
            return false;
        }
        int i11 = this.f68185h;
        this.f68185h = f68169o;
        a();
        return this.f68185h == i11;
    }

    public byte[] a() {
        byte[] bArr = new byte[(this.f68182e + 24)];
        System.arraycopy(new byte[]{this.f68178a}, 0, bArr, 0, 1);
        System.arraycopy(new byte[]{this.f68179b}, 0, bArr, 1, 1);
        System.arraycopy(new byte[]{this.f68180c}, 0, bArr, 2, 1);
        System.arraycopy(new byte[]{this.f68181d}, 0, bArr, 3, 1);
        byte[] array = ByteBuffer.allocate(4).putInt(this.f68182e).order(ByteOrder.BIG_ENDIAN).array();
        System.arraycopy(array, 0, bArr, 4, array.length);
        int length = array.length + 4;
        byte[] bytes = this.f68183f.getBytes(StandardCharsets.UTF_8);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        if (bytes.length >= 8) {
            allocate.put(bytes, 0, 8);
        } else {
            allocate.put(bytes);
            for (int length2 = 8 - bytes.length; length2 > 0; length2--) {
                allocate.put((byte) 0);
            }
        }
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byte[] array2 = allocate.order(byteOrder).array();
        System.arraycopy(array2, 0, bArr, length, array2.length);
        int length3 = length + array2.length;
        byte[] array3 = ByteBuffer.allocate(4).putInt(this.f68184g).order(byteOrder).array();
        System.arraycopy(array3, 0, bArr, length3, array3.length);
        int length4 = length3 + array3.length;
        byte[] array4 = ByteBuffer.allocate(4).putInt(this.f68185h).order(byteOrder).array();
        System.arraycopy(array4, 0, bArr, length4, array4.length);
        int length5 = length4 + array4.length;
        byte[] bArr2 = this.f68186i;
        if (bArr2 != null && bArr2.length > 0) {
            System.arraycopy(bArr2, 0, bArr, length5, bArr2.length);
        }
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        int value = (int) crc32.getValue();
        this.f68185h = value;
        byte[] array5 = ByteBuffer.allocate(4).putInt(value).order(byteOrder).array();
        System.arraycopy(array5, 0, bArr, length5 - array4.length, array5.length);
        return bArr;
    }

    public String c() {
        return this.f68183f;
    }

    public int d() {
        return this.f68185h;
    }

    public byte e() {
        return this.f68179b;
    }

    public byte[] f() {
        return this.f68186i;
    }

    public int g() {
        return this.f68182e;
    }

    public byte h() {
        return this.f68181d;
    }

    public int i() {
        return this.f68184g;
    }

    public byte j() {
        return this.f68180c;
    }

    public byte k() {
        return this.f68178a;
    }

    public boolean l() {
        return this.f68180c == 1;
    }

    public boolean m() {
        return this.f68180c == 2;
    }

    public boolean n() {
        return this.f68179b == 2;
    }

    public boolean o() {
        return this.f68179b == 1;
    }

    public void r(String str) {
        this.f68183f = str;
    }

    public void s(int i10) {
        this.f68185h = i10;
    }

    public void t(byte b10) {
        this.f68179b = b10;
    }

    public void u(byte[] bArr) {
        this.f68186i = bArr;
    }

    public void v(int i10) {
        this.f68182e = i10;
    }

    public void w(byte b10) {
        this.f68181d = b10;
    }

    public void x(int i10) {
        this.f68184g = i10;
    }

    public void y(byte b10) {
        this.f68180c = b10;
    }

    public void z(byte b10) {
        this.f68178a = b10;
    }
}
