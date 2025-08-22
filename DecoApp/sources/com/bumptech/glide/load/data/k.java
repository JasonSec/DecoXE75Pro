package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class k implements e<InputStream> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f18666b = 5242880;

    /* renamed from: a  reason: collision with root package name */
    private final RecyclableBufferedInputStream f18667a;

    public static final class a implements e.a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final b f18668a;

        public a(b bVar) {
            this.f18668a = bVar;
        }

        @NonNull
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @NonNull
        /* renamed from: c */
        public e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.f18668a);
        }
    }

    public k(InputStream inputStream, b bVar) {
        RecyclableBufferedInputStream recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, bVar);
        this.f18667a = recyclableBufferedInputStream;
        recyclableBufferedInputStream.mark(f18666b);
    }

    public void b() {
        this.f18667a.release();
    }

    public void c() {
        this.f18667a.c();
    }

    @NonNull
    /* renamed from: d */
    public InputStream a() throws IOException {
        this.f18667a.reset();
        return this.f18667a;
    }
}
