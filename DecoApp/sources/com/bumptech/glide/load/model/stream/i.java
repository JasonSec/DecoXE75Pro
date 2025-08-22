package com.bumptech.glide.load.model.stream;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.h;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.p;
import com.bumptech.glide.load.model.s;
import java.io.InputStream;
import java.net.URL;

public class i implements o<URL, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final o<h, InputStream> f19225a;

    public static class a implements p<URL, InputStream> {
        public void c() {
        }

        @NonNull
        public o<URL, InputStream> d(s sVar) {
            return new i(sVar.d(h.class, InputStream.class));
        }
    }

    public i(o<h, InputStream> oVar) {
        this.f19225a = oVar;
    }

    /* renamed from: c */
    public o.a<InputStream> b(@NonNull URL url, int i10, int i11, @NonNull f fVar) {
        return this.f19225a.b(new h(url), i10, i11, fVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull URL url) {
        return true;
    }
}
