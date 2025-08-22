package com.bumptech.glide.load.model;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.signature.e;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

public class d implements o<File, ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f19117a = "ByteBufferFileLoader";

    private static final class a implements com.bumptech.glide.load.data.d<ByteBuffer> {

        /* renamed from: a  reason: collision with root package name */
        private final File f19118a;

        a(File file) {
            this.f19118a = file;
        }

        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        public void b() {
        }

        public void cancel() {
        }

        @NonNull
        public DataSource e() {
            return DataSource.LOCAL;
        }

        public void f(@NonNull Priority priority, @NonNull d.a<? super ByteBuffer> aVar) {
            try {
                aVar.d(com.bumptech.glide.util.a.a(this.f19118a));
            } catch (IOException e10) {
                if (Log.isLoggable(d.f19117a, 3)) {
                    Log.d(d.f19117a, "Failed to obtain ByteBuffer for file", e10);
                }
                aVar.c(e10);
            }
        }
    }

    public static class b implements p<File, ByteBuffer> {
        public void c() {
        }

        @NonNull
        public o<File, ByteBuffer> d(@NonNull s sVar) {
            return new d();
        }
    }

    /* renamed from: c */
    public o.a<ByteBuffer> b(@NonNull File file, int i10, int i11, @NonNull f fVar) {
        return new o.a<>(new e(file), new a(file));
    }

    /* renamed from: d */
    public boolean a(@NonNull File file) {
        return true;
    }
}
