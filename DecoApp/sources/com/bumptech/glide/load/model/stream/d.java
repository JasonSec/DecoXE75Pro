package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.mediastore.b;
import com.bumptech.glide.load.data.mediastore.c;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.p;
import com.bumptech.glide.load.model.s;
import com.bumptech.glide.signature.e;
import java.io.InputStream;

public class d implements o<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f19204a;

    public static class a implements p<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f19205a;

        public a(Context context) {
            this.f19205a = context;
        }

        public void c() {
        }

        @NonNull
        public o<Uri, InputStream> d(s sVar) {
            return new d(this.f19205a);
        }
    }

    public d(Context context) {
        this.f19204a = context.getApplicationContext();
    }

    /* renamed from: c */
    public o.a<InputStream> b(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        if (b.d(i10, i11)) {
            return new o.a<>(new e(uri), c.d(this.f19204a, uri));
        }
        return null;
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return b.a(uri);
    }
}
