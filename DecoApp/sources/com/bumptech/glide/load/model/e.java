package com.bumptech.glide.load.model;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class e<Model, Data> implements o<Model, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f19119b = "data:image";

    /* renamed from: c  reason: collision with root package name */
    private static final String f19120c = ";base64";

    /* renamed from: a  reason: collision with root package name */
    private final a<Data> f19121a;

    public interface a<Data> {
        Class<Data> a();

        Data b(String str) throws IllegalArgumentException;

        void close(Data data) throws IOException;
    }

    private static final class b<Data> implements d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final String f19122a;

        /* renamed from: b  reason: collision with root package name */
        private final a<Data> f19123b;

        /* renamed from: c  reason: collision with root package name */
        private Data f19124c;

        b(String str, a<Data> aVar) {
            this.f19122a = str;
            this.f19123b = aVar;
        }

        @NonNull
        public Class<Data> a() {
            return this.f19123b.a();
        }

        public void b() {
            try {
                this.f19123b.close(this.f19124c);
            } catch (IOException unused) {
            }
        }

        public void cancel() {
        }

        @NonNull
        public DataSource e() {
            return DataSource.LOCAL;
        }

        public void f(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            try {
                Data b10 = this.f19123b.b(this.f19122a);
                this.f19124c = b10;
                aVar.d(b10);
            } catch (IllegalArgumentException e10) {
                aVar.c(e10);
            }
        }
    }

    public static final class c<Model> implements p<Model, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final a<InputStream> f19125a = new a();

        class a implements a<InputStream> {
            a() {
            }

            public Class<InputStream> a() {
                return InputStream.class;
            }

            /* renamed from: c */
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            /* renamed from: d */
            public InputStream b(String str) {
                if (str.startsWith(e.f19119b)) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(e.f19120c)) {
                        return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                    } else {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                } else {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
            }
        }

        public void c() {
        }

        @NonNull
        public o<Model, InputStream> d(@NonNull s sVar) {
            return new e(this.f19125a);
        }
    }

    public e(a<Data> aVar) {
        this.f19121a = aVar;
    }

    public boolean a(@NonNull Model model) {
        return model.toString().startsWith(f19119b);
    }

    public o.a<Data> b(@NonNull Model model, int i10, int i11, @NonNull f fVar) {
        return new o.a<>(new com.bumptech.glide.signature.e(model), new b(model.toString(), this.f19121a));
    }
}
