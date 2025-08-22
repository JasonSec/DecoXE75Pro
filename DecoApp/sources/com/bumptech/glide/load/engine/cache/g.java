package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.engine.cache.d;
import java.io.File;

public final class g extends d {

    class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f18853a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f18854b;

        a(Context context, String str) {
            this.f18853a = context;
            this.f18854b = str;
        }

        @Nullable
        private File b() {
            File cacheDir = this.f18853a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f18854b != null ? new File(cacheDir, this.f18854b) : cacheDir;
        }

        public File a() {
            File externalCacheDir;
            File b10 = b();
            return ((b10 == null || !b10.exists()) && (externalCacheDir = this.f18853a.getExternalCacheDir()) != null && externalCacheDir.canWrite()) ? this.f18854b != null ? new File(externalCacheDir, this.f18854b) : externalCacheDir : b10;
        }
    }

    public g(Context context) {
        this(context, a.C0210a.f18830b, 262144000);
    }

    public g(Context context, long j10) {
        this(context, a.C0210a.f18830b, j10);
    }

    public g(Context context, String str, long j10) {
        super((d.c) new a(context, str), j10);
    }
}
