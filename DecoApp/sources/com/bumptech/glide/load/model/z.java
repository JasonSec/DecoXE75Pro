package com.bumptech.glide.load.model;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class z<Data> implements o<Uri, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f19250b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{ProxyConfig.f15134c, "https"})));

    /* renamed from: a  reason: collision with root package name */
    private final o<h, Data> f19251a;

    public static class a implements p<Uri, InputStream> {
        public void c() {
        }

        @NonNull
        public o<Uri, InputStream> d(s sVar) {
            return new z(sVar.d(h.class, InputStream.class));
        }
    }

    public z(o<h, Data> oVar) {
        this.f19251a = oVar;
    }

    /* renamed from: c */
    public o.a<Data> b(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        return this.f19251a.b(new h(uri.toString()), i10, i11, fVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return f19250b.contains(uri.getScheme());
    }
}
