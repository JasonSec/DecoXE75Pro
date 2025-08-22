package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.engine.cache.d;
import java.io.File;

public final class h extends d {

    class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f18855a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f18856b;

        a(Context context, String str) {
            this.f18855a = context;
            this.f18856b = str;
        }

        public File a() {
            File cacheDir = this.f18855a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f18856b != null ? new File(cacheDir, this.f18856b) : cacheDir;
        }
    }

    public h(Context context) {
        this(context, a.C0210a.f18830b, 262144000);
    }

    public h(Context context, long j10) {
        this(context, a.C0210a.f18830b, j10);
    }

    public h(Context context, String str, long j10) {
        super((d.c) new a(context, str), j10);
    }
}
