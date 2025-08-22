package com.google.android.icing.protobuf;

import java.nio.ByteBuffer;

abstract class d {

    static class a extends d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ByteBuffer f15714a;

        a(ByteBuffer byteBuffer) {
            this.f15714a = byteBuffer;
        }

        public byte[] a() {
            return this.f15714a.array();
        }

        public int b() {
            return this.f15714a.arrayOffset();
        }

        public boolean c() {
            return this.f15714a.hasArray();
        }

        public boolean d() {
            return true;
        }

        public int e() {
            return this.f15714a.limit();
        }

        public ByteBuffer f() {
            return this.f15714a;
        }

        public int g() {
            return this.f15714a.position();
        }

        public d h(int i10) {
            this.f15714a.position(i10);
            return this;
        }

        public int i() {
            return this.f15714a.remaining();
        }
    }

    static class b extends d {

        /* renamed from: a  reason: collision with root package name */
        private int f15715a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ byte[] f15716b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f15717c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f15718d;

        b(byte[] bArr, int i10, int i11) {
            this.f15716b = bArr;
            this.f15717c = i10;
            this.f15718d = i11;
        }

        public byte[] a() {
            return this.f15716b;
        }

        public int b() {
            return this.f15717c;
        }

        public boolean c() {
            return true;
        }

        public boolean d() {
            return false;
        }

        public int e() {
            return this.f15718d;
        }

        public ByteBuffer f() {
            throw new UnsupportedOperationException();
        }

        public int g() {
            return this.f15715a;
        }

        public d h(int i10) {
            if (i10 < 0 || i10 > this.f15718d) {
                throw new IllegalArgumentException("Invalid position: " + i10);
            }
            this.f15715a = i10;
            return this;
        }

        public int i() {
            return this.f15718d - this.f15715a;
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
