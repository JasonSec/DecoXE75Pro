package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;

abstract class d {

    static class a extends d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ByteBuffer f10587a;

        a(ByteBuffer byteBuffer) {
            this.f10587a = byteBuffer;
        }

        public byte[] a() {
            return this.f10587a.array();
        }

        public int b() {
            return this.f10587a.arrayOffset();
        }

        public boolean c() {
            return this.f10587a.hasArray();
        }

        public boolean d() {
            return true;
        }

        public int e() {
            return this.f10587a.limit();
        }

        public ByteBuffer f() {
            return this.f10587a;
        }

        public int g() {
            return this.f10587a.position();
        }

        public d h(int i10) {
            this.f10587a.position(i10);
            return this;
        }

        public int i() {
            return this.f10587a.remaining();
        }
    }

    static class b extends d {

        /* renamed from: a  reason: collision with root package name */
        private int f10588a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ byte[] f10589b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f10590c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f10591d;

        b(byte[] bArr, int i10, int i11) {
            this.f10589b = bArr;
            this.f10590c = i10;
            this.f10591d = i11;
        }

        public byte[] a() {
            return this.f10589b;
        }

        public int b() {
            return this.f10590c;
        }

        public boolean c() {
            return true;
        }

        public boolean d() {
            return false;
        }

        public int e() {
            return this.f10591d;
        }

        public ByteBuffer f() {
            throw new UnsupportedOperationException();
        }

        public int g() {
            return this.f10588a;
        }

        public d h(int i10) {
            if (i10 < 0 || i10 > this.f10591d) {
                throw new IllegalArgumentException("Invalid position: " + i10);
            }
            this.f10588a = i10;
            return this;
        }

        public int i() {
            return this.f10591d - this.f10588a;
        }
    }

    d() {
    }

    public static d j(ByteBuffer byteBuffer) {
        h1.e(byteBuffer, "buffer");
        return new a(byteBuffer);
    }

    public static d k(byte[] bArr) {
        return m(bArr, 0, bArr.length);
    }

    public static d l(byte[] bArr, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0 && i10 + i11 <= bArr.length) {
            return m(bArr, i10, i11);
        }
        throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)}));
    }

    private static d m(byte[] bArr, int i10, int i11) {
        return new b(bArr, i10, i11);
    }

    public abstract byte[] a();

    public abstract int b();

    public abstract boolean c();

    public abstract boolean d();

    public abstract int e();

    public abstract ByteBuffer f();

    public abstract int g();

    public abstract d h(int i10);

    public abstract int i();
}
