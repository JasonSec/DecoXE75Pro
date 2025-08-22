package df;

import com.tplink.tmp.util.b;
import java.util.Arrays;
import kotlin.z0;

public class a {

    /* renamed from: e  reason: collision with root package name */
    private static final int f65938e = 2;

    /* renamed from: f  reason: collision with root package name */
    private static final int f65939f = 2;

    /* renamed from: g  reason: collision with root package name */
    public static final int f65940g = 4;

    /* renamed from: a  reason: collision with root package name */
    private short f65941a;

    /* renamed from: b  reason: collision with root package name */
    private short f65942b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f65943c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f65944d;

    public a(byte[] bArr) {
        this.f65941a = b.d(Arrays.copyOfRange(bArr, 0, 2), 0);
        this.f65942b = b.d(Arrays.copyOfRange(bArr, 2, 4), 0);
        this.f65943c = Arrays.copyOfRange(bArr, 4, this.f65941a + 4);
        short s10 = this.f65942b & z0.f92958d;
        if (s10 == 0) {
            this.f65944d = null;
            return;
        }
        int i10 = this.f65941a;
        int i11 = i10 % 4;
        int i12 = (i11 > 0 ? i10 + (4 - i11) : i10) + 4;
        this.f65944d = Arrays.copyOfRange(bArr, i12, s10 + i12);
    }

    public a(byte[] bArr, byte[] bArr2) {
        int i10 = 0;
        this.f65941a = (short) (bArr == null ? 0 : bArr.length);
        this.f65943c = bArr;
        this.f65942b = (short) (bArr2 != null ? bArr2.length : i10);
        this.f65944d = bArr2;
    }

    public byte[] a() {
        short s10 = this.f65941a;
        int i10 = s10 % 4;
        int i11 = i10 > 0 ? (4 - i10) + s10 : s10;
        byte[] bArr = new byte[(i11 + 4 + (this.f65942b & z0.f92958d))];
        byte[] b10 = b.b(s10);
        System.arraycopy(b10, 0, bArr, 0, b10.length);
        int length = b10.length + 0;
        byte[] b11 = b.b(this.f65942b);
        System.arraycopy(b11, 0, bArr, length, b11.length);
        int length2 = length + b11.length;
        byte[] bArr2 = this.f65943c;
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            byte[] bArr3 = this.f65943c;
            length2 += bArr3.length;
            if (i11 - bArr3.length > 0) {
                int length3 = i11 - bArr3.length;
                System.arraycopy(new byte[length3], 0, bArr, length2, length3);
                length2 += length3;
            }
        }
        byte[] bArr4 = this.f65944d;
        if (bArr4 != null) {
            System.arraycopy(bArr4, 0, bArr, length2, bArr4.length);
        }
        return bArr;
    }

    public byte[] b() {
        return this.f65943c;
    }

    public short c() {
        return this.f65941a;
    }

    public byte[] d() {
        return this.f65944d;
    }

    public short e() {
        return this.f65942b;
    }

    public void f(byte[] bArr) {
        this.f65943c = bArr;
    }

    public void g(short s10) {
        this.f65941a = s10;
    }

    public void h(byte[] bArr) {
        this.f65944d = bArr;
    }

    public void i(short s10) {
        this.f65942b = s10;
    }
}
