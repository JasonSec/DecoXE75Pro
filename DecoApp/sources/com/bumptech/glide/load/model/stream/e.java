package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.mediastore.b;
import com.bumptech.glide.load.data.mediastore.c;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.p;
import com.bumptech.glide.load.model.s;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import java.io.InputStream;

public class e implements o<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f19206a;

    public static class a implements p<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f19207a;

        public a(Context context) {
            this.f19207a = context;
        }

        public void c() {
        }

        @NonNull
        public o<Uri, InputStream> d(s sVar) {
            return new e(this.f19207a);
        }
    }

    public e(Context context) {
        this.f19206a = context.getApplicationContext();
    }

    private boolean e(f fVar) {
        Long l10 = (Long) fVar.c(VideoDecoder.f19298g);
        return l10 != null && l10.longValue() == -1;
    }

    @Nullable
    /* renamed from: c */
    public o.a<InputStream> b(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        if (!b.d(i10, i11) || !e(fVar)) {
            return null;
        }
        return new o.a<>(new com.bumptech.glide.signature.e(uri), c.g(this.f19206a, uri));
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return b.c(uri);
    }
}
