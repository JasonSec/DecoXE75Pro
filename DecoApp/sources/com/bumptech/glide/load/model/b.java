package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.signature.e;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

public class b<Data> implements o<byte[], Data> {

    /* renamed from: a  reason: collision with root package name */
    private final C0219b<Data> f19111a;

    public static class a implements p<byte[], ByteBuffer> {

        /* renamed from: com.bumptech.glide.load.model.b$a$a  reason: collision with other inner class name */
        class C0218a implements C0219b<ByteBuffer> {
            C0218a() {
            }

            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            /* renamed from: c */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        public void c() {
        }

        @NonNull
        public o<byte[], ByteBuffer> d(@NonNull s sVar) {
            return new b(new C0218a());
        }
    }

    /* renamed from: com.bumptech.glide.load.model.b$b  reason: collision with other inner class name */
    public interface C0219b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    private static class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f19113a;

        /* renamed from: b  reason: collision with root package name */
        private final C0219b<Data> f19114b;

        c(byte[] bArr, C0219b<Data> bVar) {
            this.f19113a = bArr;
            this.f19114b = bVar;
        }

        @NonNull
        public Class<Data> a() {
            return this.f19114b.a();
        }

        public void b() {
        }

        public void cancel() {
        }

        @NonNull
        public DataSource e() {
            return DataSource.LOCAL;
        }

        public void f(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            aVar.d(this.f19114b.b(this.f19113a));
        }
    }

    public static class d implements p<byte[], InputStream> {

        class a implements C0219b<InputStream> {
            a() {
            }

            public Class<InputStream> a() {
                return InputStream.class;
            }

            /* renamed from: c */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        public void c() {
        }

        @NonNull
        public o<byte[], InputStream> d(@NonNull s sVar) {
            return new b(new a());
        }
    }

    public b(C0219b<Data> bVar) {
        this.f19111a = bVar;
    }

    /* renamed from: c */
    public o.a<Data> b(@NonNull byte[] bArr, int i10, int i11, @NonNull f fVar) {
        return new o.a<>(new e(bArr), new c(bArr, this.f19111a));
    }

    /* renamed from: d */
    public boolean a(@NonNull byte[] bArr) {
        return true;
    }
}
