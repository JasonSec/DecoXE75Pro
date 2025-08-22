package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import java.io.InputStream;
import java.util.List;

public final class u<DataT> implements o<Uri, DataT> {

    /* renamed from: c  reason: collision with root package name */
    private static final int f19233c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static final String f19234d = "ResourceUriLoader";

    /* renamed from: a  reason: collision with root package name */
    private final Context f19235a;

    /* renamed from: b  reason: collision with root package name */
    private final o<Integer, DataT> f19236b;

    private static final class a implements p<Uri, AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f19237a;

        a(Context context) {
            this.f19237a = context;
        }

        public void c() {
        }

        @NonNull
        public o<Uri, AssetFileDescriptor> d(@NonNull s sVar) {
            return new u(this.f19237a, sVar.d(Integer.class, AssetFileDescriptor.class));
        }
    }

    private static final class b implements p<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f19238a;

        b(Context context) {
            this.f19238a = context;
        }

        public void c() {
        }

        @NonNull
        public o<Uri, InputStream> d(@NonNull s sVar) {
            return new u(this.f19238a, sVar.d(Integer.class, InputStream.class));
        }
    }

    u(Context context, o<Integer, DataT> oVar) {
        this.f19235a = context.getApplicationContext();
        this.f19236b = oVar;
    }

    public static p<Uri, AssetFileDescriptor> e(Context context) {
        return new a(context);
    }

    public static p<Uri, InputStream> f(Context context) {
        return new b(context);
    }

    @Nullable
    private o.a<DataT> g(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        try {
            int parseInt = Integer.parseInt(uri.getPathSegments().get(0));
            if (parseInt != 0) {
                return this.f19236b.b(Integer.valueOf(parseInt), i10, i11, fVar);
            }
            if (Log.isLoggable(f19234d, 5)) {
                Log.w(f19234d, "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e10) {
            if (Log.isLoggable(f19234d, 5)) {
                Log.w(f19234d, "Failed to parse resource id from: " + uri, e10);
            }
            return null;
        }
    }

    @Nullable
    private o.a<DataT> h(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        List<String> pathSegments = uri.getPathSegments();
        String str = pathSegments.get(1);
        int identifier = this.f19235a.getResources().getIdentifier(str, pathSegments.get(0), this.f19235a.getPackageName());
        if (identifier != 0) {
            return this.f19236b.b(Integer.valueOf(identifier), i10, i11, fVar);
        }
        if (!Log.isLoggable(f19234d, 5)) {
            return null;
        }
        Log.w(f19234d, "Failed to find resource id for: " + uri);
        return null;
    }

    @Nullable
    /* renamed from: c */
    public o.a<DataT> b(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return g(uri, i10, i11, fVar);
        }
        if (pathSegments.size() == 2) {
            return h(uri, i10, i11, fVar);
        }
        if (!Log.isLoggable(f19234d, 5)) {
            return null;
        }
        Log.w(f19234d, "Failed to parse resource uri: " + uri);
        return null;
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.f19235a.getPackageName().equals(uri.getAuthority());
    }
}
