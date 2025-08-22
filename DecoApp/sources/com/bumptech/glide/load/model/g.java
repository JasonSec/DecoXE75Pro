package com.bumptech.glide.load.model;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class g<Data> implements o<File, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f19137b = "FileLoader";

    /* renamed from: a  reason: collision with root package name */
    private final d<Data> f19138a;

    public static class a<Data> implements p<File, Data> {

        /* renamed from: a  reason: collision with root package name */
        private final d<Data> f19139a;

        public a(d<Data> dVar) {
            this.f19139a = dVar;
        }

        public final void c() {
        }

        @NonNull
        public final o<File, Data> d(@NonNull s sVar) {
            return new g(this.f19139a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        class a implements d<ParcelFileDescriptor> {
            a() {
            }

            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            /* renamed from: c */
            public void close(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            /* renamed from: d */
            public ParcelFileDescriptor b(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    private static final class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final File f19140a;

        /* renamed from: b  reason: collision with root package name */
        private final d<Data> f19141b;

        /* renamed from: c  reason: collision with root package name */
        private Data f19142c;

        c(File file, d<Data> dVar) {
            this.f19140a = file;
            this.f19141b = dVar;
        }

        @NonNull
        public Class<Data> a() {
            return this.f19141b.a();
        }

        public void b() {
            Data data = this.f19142c;
            if (data != null) {
                try {
                    this.f19141b.close(data);
                } catch (IOException unused) {
                }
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
                Data b10 = this.f19141b.b(this.f19140a);
                this.f19142c = b10;
                aVar.d(b10);
            } catch (FileNotFoundException e10) {
                if (Log.isLoggable(g.f19137b, 3)) {
                    Log.d(g.f19137b, "Failed to open file", e10);
                }
                aVar.c(e10);
            }
        }
    }

    public interface d<Data> {
        Class<Data> a();

        Data b(File file) throws FileNotFoundException;

        void close(Data data) throws IOException;
    }

    public static class e extends a<InputStream> {

        class a implements d<InputStream> {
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
            public InputStream b(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public g(d<Data> dVar) {
        this.f19138a = dVar;
    }

    /* renamed from: c */
    public o.a<Data> b(@NonNull File file, int i10, int i11, @NonNull f fVar) {
        return new o.a<>(new com.bumptech.glide.signature.e(file), new c(file, this.f19138a));
    }

    /* renamed from: d */
    public boolean a(@NonNull File file) {
        return true;
    }
}
