package com.bumptech.glide.load.model;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.i;
import com.bumptech.glide.load.data.n;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.signature.e;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class y<Data> implements o<Uri, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f19245b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"file", "content", "android.resource"})));

    /* renamed from: a  reason: collision with root package name */
    private final c<Data> f19246a;

    public static final class a implements p<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f19247a;

        public a(ContentResolver contentResolver) {
            this.f19247a = contentResolver;
        }

        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f19247a, uri);
        }

        public void c() {
        }

        public o<Uri, AssetFileDescriptor> d(s sVar) {
            return new y(this);
        }
    }

    public static class b implements p<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f19248a;

        public b(ContentResolver contentResolver) {
            this.f19248a = contentResolver;
        }

        public com.bumptech.glide.load.data.d<ParcelFileDescriptor> a(Uri uri) {
            return new i(this.f19248a, uri);
        }

        public void c() {
        }

        @NonNull
        public o<Uri, ParcelFileDescriptor> d(s sVar) {
            return new y(this);
        }
    }

    public interface c<Data> {
        com.bumptech.glide.load.data.d<Data> a(Uri uri);
    }

    public static class d implements p<Uri, InputStream>, c<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f19249a;

        public d(ContentResolver contentResolver) {
            this.f19249a = contentResolver;
        }

        public com.bumptech.glide.load.data.d<InputStream> a(Uri uri) {
            return new n(this.f19249a, uri);
        }

        public void c() {
        }

        @NonNull
        public o<Uri, InputStream> d(s sVar) {
            return new y(this);
        }
    }

    public y(c<Data> cVar) {
        this.f19246a = cVar;
    }

    /* renamed from: c */
    public o.a<Data> b(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        return new o.a<>(new e(uri), this.f19246a.a(uri));
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return f19245b.contains(uri.getScheme());
    }
}
