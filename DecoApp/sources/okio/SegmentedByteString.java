package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

final class SegmentedByteString extends ByteString {

    /* renamed from: a  reason: collision with root package name */
    final transient byte[][] f94258a;

    /* renamed from: b  reason: collision with root package name */
    final transient int[] f94259b;

    SegmentedByteString(c cVar, int i10) {
        super((byte[]) null);
        b0.b(cVar.f94277b, 0, (long) i10);
        v vVar = cVar.f94276a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            int i14 = vVar.f94360c;
            int i15 = vVar.f94359b;
            if (i14 != i15) {
                i12 += i14 - i15;
                i13++;
                vVar = vVar.f94363f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f94258a = new byte[i13][];
        this.f94259b = new int[(i13 * 2)];
        v vVar2 = cVar.f94276a;
        int i16 = 0;
        while (i11 < i10) {
            byte[][] bArr = this.f94258a;
            bArr[i16] = vVar2.f94358a;
            int i17 = vVar2.f94360c;
            int i18 = vVar2.f94359b;
            i11 += i17 - i18;
            if (i11 > i10) {
                i11 = i10;
            }
            int[] iArr = this.f94259b;
            iArr[i16] = i11;
            iArr[bArr.length + i16] = i18;
            vVar2.f94361d = true;
            i16++;
            vVar2 = vVar2.f94363f;
        }
    }

    private int a(int i10) {
        int binarySearch = Arrays.binarySearch(this.f94259b, 0, this.f94258a.length, i10 + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    private ByteString c() {
        return new ByteString(toByteArray());
    }

    private Object writeReplace() {
        return c();
    }

    public ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    public String base64() {
        return c().base64();
    }

    public String base64Url() {
        return c().base64Url();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    public byte getByte(int i10) {
        b0.b((long) this.f94259b[this.f94258a.length - 1], (long) i10, 1);
        int a10 = a(i10);
        int i11 = a10 == 0 ? 0 : this.f94259b[a10 - 1];
        int[] iArr = this.f94259b;
        byte[][] bArr = this.f94258a;
        return bArr[a10][(i10 - i11) + iArr[bArr.length + a10]];
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int length = this.f94258a.length;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i11 < length) {
            byte[] bArr = this.f94258a[i11];
            int[] iArr = this.f94259b;
            int i14 = iArr[length + i11];
            int i15 = iArr[i11];
            int i16 = (i15 - i13) + i14;
            while (i14 < i16) {
                i12 = (i12 * 31) + bArr[i14];
                i14++;
            }
            i11++;
            i13 = i15;
        }
        this.hashCode = i12;
        return i12;
    }

    public String hex() {
        return c().hex();
    }

    public ByteString hmacSha1(ByteString byteString) {
        return c().hmacSha1(byteString);
    }

    public ByteString hmacSha256(ByteString byteString) {
        return c().hmacSha256(byteString);
    }

    public int indexOf(byte[] bArr, int i10) {
        return c().indexOf(bArr, i10);
    }

    /* access modifiers changed from: package-private */
    public byte[] internalArray() {
        return toByteArray();
    }

    public int lastIndexOf(byte[] bArr, int i10) {
        return c().lastIndexOf(bArr, i10);
    }

    public ByteString md5() {
        return c().md5();
    }

    public boolean rangeEquals(int i10, ByteString byteString, int i11, int i12) {
        if (i10 < 0 || i10 > size() - i12) {
            return false;
        }
        int a10 = a(i10);
        while (i12 > 0) {
            int i13 = a10 == 0 ? 0 : this.f94259b[a10 - 1];
            int min = Math.min(i12, ((this.f94259b[a10] - i13) + i13) - i10);
            int[] iArr = this.f94259b;
            byte[][] bArr = this.f94258a;
            if (!byteString.rangeEquals(i11, bArr[a10], (i10 - i13) + iArr[bArr.length + a10], min)) {
                return false;
            }
            i10 += min;
            i11 += min;
            i12 -= min;
            a10++;
        }
        return true;
    }

    public boolean rangeEquals(int i10, byte[] bArr, int i11, int i12) {
        if (i10 < 0 || i10 > size() - i12 || i11 < 0 || i11 > bArr.length - i12) {
            return false;
        }
        int a10 = a(i10);
        while (i12 > 0) {
            int i13 = a10 == 0 ? 0 : this.f94259b[a10 - 1];
            int min = Math.min(i12, ((this.f94259b[a10] - i13) + i13) - i10);
            int[] iArr = this.f94259b;
            byte[][] bArr2 = this.f94258a;
            if (!b0.a(bArr2[a10], (i10 - i13) + iArr[bArr2.length + a10], bArr, i11, min)) {
                return false;
            }
            i10 += min;
            i11 += min;
            i12 -= min;
            a10++;
        }
        return true;
    }

    public ByteString sha1() {
        return c().sha1();
    }

    public ByteString sha256() {
        return c().sha256();
    }

    public int size() {
        return this.f94259b[this.f94258a.length - 1];
    }

    public String string(Charset charset) {
        return c().string(charset);
    }

    public ByteString substring(int i10) {
        return c().substring(i10);
    }

    public ByteString substring(int i10, int i11) {
        return c().substring(i10, i11);
    }

    public ByteString toAsciiLowercase() {
        return c().toAsciiLowercase();
    }

    public ByteString toAsciiUppercase() {
        return c().toAsciiUppercase();
    }

    public byte[] toByteArray() {
        int[] iArr = this.f94259b;
        byte[][] bArr = this.f94258a;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr2 = this.f94259b;
            int i12 = iArr2[length + i10];
            int i13 = iArr2[i10];
            System.arraycopy(this.f94258a[i10], i12, bArr2, i11, i13 - i11);
            i10++;
            i11 = i13;
        }
        return bArr2;
    }

    public String toString() {
        return c().toString();
    }

    public String utf8() {
        return c().utf8();
    }

    public void write(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            int length = this.f94258a.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int[] iArr = this.f94259b;
                int i12 = iArr[length + i10];
                int i13 = iArr[i10];
                outputStream.write(this.f94258a[i10], i12, i13 - i11);
                i10++;
                i11 = i13;
            }
            return;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* access modifiers changed from: package-private */
    public void write(c cVar) {
        int length = this.f94258a.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr = this.f94259b;
            int i12 = iArr[length + i10];
            int i13 = iArr[i10];
            v vVar = new v(this.f94258a[i10], i12, (i12 + i13) - i11, true, false);
            v vVar2 = cVar.f94276a;
            if (vVar2 == null) {
                vVar.f94364g = vVar;
                vVar.f94363f = vVar;
                cVar.f94276a = vVar;
            } else {
                vVar2.f94364g.c(vVar);
            }
            i10++;
            i11 = i13;
        }
        cVar.f94277b += (long) i11;
    }
}
