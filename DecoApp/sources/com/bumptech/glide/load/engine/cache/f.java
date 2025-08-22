package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.engine.cache.d;
import java.io.File;

@Deprecated
public final class f extends d {

    class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f18851a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f18852b;

        a(Context context, String str) {
            this.f18851a = context;
            this.f18852b = str;
        }

        public File a() {
            File externalCacheDir = this.f18851a.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            return this.f18852b != null ? new File(externalCacheDir, this.f18852b) : externalCacheDir;
        }
    }

    public f(Context context) {
        this(context, a.C0210a.f18830b, a.C0210a.f18829a);
    }

    public f(Context context, int i10) {
        this(context, a.C0210a.f18830b, i10);
    }

    public f(Context context, String str, int i10) {
        super((d.c) new a(context, str), (long) i10);
    }
}
