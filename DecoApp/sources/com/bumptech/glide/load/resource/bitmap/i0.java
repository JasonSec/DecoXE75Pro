package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.util.e;
import com.bumptech.glide.util.k;
import java.io.IOException;
import java.io.InputStream;

public class i0 implements g<InputStream, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final u f19370a;

    /* renamed from: b  reason: collision with root package name */
    private final b f19371b;

    static class a implements u.b {

        /* renamed from: a  reason: collision with root package name */
        private final RecyclableBufferedInputStream f19372a;

        /* renamed from: b  reason: collision with root package name */
        private final e f19373b;

        a(RecyclableBufferedInputStream recyclableBufferedInputStream, e eVar) {
            this.f19372a = recyclableBufferedInputStream;
            this.f19373b = eVar;
        }

        public void a(com.bumptech.glide.load.engine.bitmap_recycle.e eVar, Bitmap bitmap) throws IOException {
            IOException c10 = this.f19373b.c();
            if (c10 != null) {
                if (bitmap != null) {
                    eVar.d(bitmap);
                }
                throw c10;
            }
        }

        public void b() {
            this.f19372a.c();
        }
    }

    public i0(u uVar, b bVar) {
        this.f19370a = uVar;
        this.f19371b = bVar;
    }

    /* renamed from: c */
    public s<Bitmap> b(@NonNull InputStream inputStream, int i10, int i11, @NonNull f fVar) throws IOException {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z10;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z10 = false;
        } else {
            z10 = true;
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f19371b);
        }
        e e10 = e.e(recyclableBufferedInputStream);
        try {
            return this.f19370a.g(new k(e10), i10, i11, fVar, new a(recyclableBufferedInputStream, e10));
        } finally {
            e10.release();
            if (z10) {
                recyclableBufferedInputStream.release();
            }
        }
    }

    /* renamed from: d */
    public boolean a(@NonNull InputStream inputStream, @NonNull f fVar) {
        return this.f19370a.s(inputStream);
    }
}
