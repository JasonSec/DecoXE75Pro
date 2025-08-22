package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.h;
import com.bumptech.glide.load.data.m;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.signature.e;
import java.io.InputStream;

public class a<Data> implements o<Uri, Data> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f19104c = "android_asset";

    /* renamed from: d  reason: collision with root package name */
    private static final String f19105d = "file:///android_asset/";

    /* renamed from: e  reason: collision with root package name */
    private static final int f19106e = 22;

    /* renamed from: a  reason: collision with root package name */
    private final AssetManager f19107a;

    /* renamed from: b  reason: collision with root package name */
    private final C0217a<Data> f19108b;

    /* renamed from: com.bumptech.glide.load.model.a$a  reason: collision with other inner class name */
    public interface C0217a<Data> {
        d<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements p<Uri, AssetFileDescriptor>, C0217a<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f19109a;

        public b(AssetManager assetManager) {
            this.f19109a = assetManager;
        }

        public d<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new h(assetManager, str);
        }

        public void c() {
        }

        @NonNull
        public o<Uri, AssetFileDescriptor> d(s sVar) {
            return new a(this.f19109a, this);
        }
    }

    public static class c implements p<Uri, InputStream>, C0217a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f19110a;

        public c(AssetManager assetManager) {
            this.f19110a = assetManager;
        }

        public d<InputStream> a(AssetManager assetManager, String str) {
            return new m(assetManager, str);
        }

        public void c() {
        }

        @NonNull
        public o<Uri, InputStream> d(s sVar) {
            return new a(this.f19110a, this);
        }
    }

    public a(AssetManager assetManager, C0217a<Data> aVar) {
        this.f19107a = assetManager;
        this.f19108b = aVar;
    }

    /* renamed from: c */
    public o.a<Data> b(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        return new o.a<>(new e(uri), this.f19108b.a(this.f19107a, uri.toString().substring(f19106e)));
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && f19104c.equals(uri.getPathSegments().get(0));
    }
}
