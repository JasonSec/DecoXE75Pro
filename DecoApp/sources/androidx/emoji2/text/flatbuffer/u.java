package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Comparator;

public class u {

    /* renamed from: a  reason: collision with root package name */
    protected int f11312a;

    /* renamed from: b  reason: collision with root package name */
    protected ByteBuffer f11313b;

    /* renamed from: c  reason: collision with root package name */
    private int f11314c;

    /* renamed from: d  reason: collision with root package name */
    private int f11315d;

    /* renamed from: e  reason: collision with root package name */
    Utf8 f11316e = Utf8.d();

    class a implements Comparator<Integer> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ByteBuffer f11317a;

        a(ByteBuffer byteBuffer) {
            this.f11317a = byteBuffer;
        }

        /* renamed from: a */
        public int compare(Integer num, Integer num2) {
            return u.this.s(num, num2, this.f11317a);
        }
    }

    protected static boolean a(ByteBuffer byteBuffer, String str) {
        if (str.length() == 4) {
            for (int i10 = 0; i10 < 4; i10++) {
                if (str.charAt(i10) != ((char) byteBuffer.get(byteBuffer.position() + 4 + i10))) {
                    return false;
                }
            }
            return true;
        }
        throw new AssertionError("FlatBuffers: file identifier must be length 4");
    }

    /* access modifiers changed from: protected */
    public static int c(int i10, ByteBuffer byteBuffer) {
        return i10 + byteBuffer.getInt(i10);
    }

    protected static int e(int i10, int i11, ByteBuffer byteBuffer) {
        int capacity = byteBuffer.capacity() - i11;
        return byteBuffer.getShort((i10 + capacity) - byteBuffer.getInt(capacity)) + capacity;
    }

    protected static String i(int i10, ByteBuffer byteBuffer, Utf8 utf8) {
        int i11 = i10 + byteBuffer.getInt(i10);
        return utf8.a(byteBuffer, i11 + 4, byteBuffer.getInt(i11));
    }

    protected static u k(u uVar, int i10, ByteBuffer byteBuffer) {
        uVar.g(c(i10, byteBuffer), byteBuffer);
        return uVar;
    }

    protected static int p(int i10, int i11, ByteBuffer byteBuffer) {
        int i12 = i10 + byteBuffer.getInt(i10);
        int i13 = i11 + byteBuffer.getInt(i11);
        int i14 = byteBuffer.getInt(i12);
        int i15 = byteBuffer.getInt(i13);
        int i16 = i12 + 4;
        int i17 = i13 + 4;
        int min = Math.min(i14, i15);
        for (int i18 = 0; i18 < min; i18++) {
            int i19 = i18 + i16;
            int i20 = i18 + i17;
            if (byteBuffer.get(i19) != byteBuffer.get(i20)) {
                return byteBuffer.get(i19) - byteBuffer.get(i20);
            }
        }
        return i14 - i15;
    }

    protected static int q(int i10, byte[] bArr, ByteBuffer byteBuffer) {
        int i11 = i10 + byteBuffer.getInt(i10);
        int i12 = byteBuffer.getInt(i11);
        int length = bArr.length;
        int i13 = i11 + 4;
        int min = Math.min(i12, length);
        for (int i14 = 0; i14 < min; i14++) {
            int i15 = i14 + i13;
            if (byteBuffer.get(i15) != bArr[i14]) {
                return byteBuffer.get(i15) - bArr[i14];
            }
        }
        return i12 - length;
    }

    /* access modifiers changed from: protected */
    public int b(int i10) {
        return i10 + this.f11313b.getInt(i10);
    }

    /* access modifiers changed from: protected */
    public int d(int i10) {
        if (i10 < this.f11315d) {
            return this.f11313b.getShort(this.f11314c + i10);
        }
        return 0;
    }

    public void f() {
        g(0, (ByteBuffer) null);
    }

    /* access modifiers changed from: protected */
    public void g(int i10, ByteBuffer byteBuffer) {
        short s10;
        this.f11313b = byteBuffer;
        if (byteBuffer != null) {
            this.f11312a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f11314c = i11;
            s10 = this.f11313b.getShort(i11);
        } else {
            s10 = 0;
            this.f11312a = 0;
            this.f11314c = 0;
        }
        this.f11315d = s10;
    }

    /* access modifiers changed from: protected */
    public String h(int i10) {
        return i(i10, this.f11313b, this.f11316e);
    }

    /* access modifiers changed from: protected */
    public u j(u uVar, int i10) {
        return k(uVar, i10, this.f11313b);
    }

    /* access modifiers changed from: protected */
    public int l(int i10) {
        int i11 = i10 + this.f11312a;
        return i11 + this.f11313b.getInt(i11) + 4;
    }

    /* access modifiers changed from: protected */
    public ByteBuffer m(int i10, int i11) {
        int d10 = d(i10);
        if (d10 == 0) {
            return null;
        }
        ByteBuffer order = this.f11313b.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int l10 = l(d10);
        order.position(l10);
        order.limit(l10 + (o(d10) * i11));
        return order;
    }

    /* access modifiers changed from: protected */
    public ByteBuffer n(ByteBuffer byteBuffer, int i10, int i11) {
        int d10 = d(i10);
        if (d10 == 0) {
            return null;
        }
        int l10 = l(d10);
        byteBuffer.rewind();
        byteBuffer.limit((o(d10) * i11) + l10);
        byteBuffer.position(l10);
        return byteBuffer;
    }

    /* access modifiers changed from: protected */
    public int o(int i10) {
        int i11 = i10 + this.f11312a;
        return this.f11313b.getInt(i11 + this.f11313b.getInt(i11));
    }

    public ByteBuffer r() {
        return this.f11313b;
    }

    /* access modifiers changed from: protected */
    public int s(Integer num, Integer num2, ByteBuffer byteBuffer) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public void t(int[] iArr, ByteBuffer byteBuffer) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            numArr[i10] = Integer.valueOf(iArr[i10]);
        }
        Arrays.sort(numArr, new a(byteBuffer));
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr[i11] = numArr[i11].intValue();
        }
    }
}
