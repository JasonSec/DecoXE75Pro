package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.util.m;
import java.util.List;

public class k implements g<Uri, Drawable> {

    /* renamed from: b  reason: collision with root package name */
    public static final e<Resources.Theme> f19440b = e.f("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* renamed from: c  reason: collision with root package name */
    private static final String f19441c = "android";

    /* renamed from: d  reason: collision with root package name */
    private static final int f19442d = 0;

    /* renamed from: e  reason: collision with root package name */
    private static final int f19443e = 2;

    /* renamed from: f  reason: collision with root package name */
    private static final int f19444f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static final int f19445g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static final int f19446h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static final int f19447i = 0;

    /* renamed from: a  reason: collision with root package name */
    private final Context f19448a;

    public k(Context context) {
        this.f19448a = context.getApplicationContext();
    }

    @NonNull
    private Context d(Uri uri, @NonNull String str) {
        if (str.equals(this.f19448a.getPackageName())) {
            return this.f19448a;
        }
        try {
            return this.f19448a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            if (str.contains(this.f19448a.getPackageName())) {
                return this.f19448a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e10);
        }
    }

    @DrawableRes
    private int e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e10);
        }
    }

    @DrawableRes
    private int f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    @DrawableRes
    private int g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Nullable
    /* renamed from: c */
    public s<Drawable> b(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context d10 = d(uri, authority);
            int g10 = g(d10, uri);
            Resources.Theme theme = ((String) m.d(authority)).equals(this.f19448a.getPackageName()) ? (Resources.Theme) fVar.c(f19440b) : null;
            return j.f(theme == null ? g.b(this.f19448a, d10, g10) : g.a(this.f19448a, g10, theme));
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    /* renamed from: h */
    public boolean a(@NonNull Uri uri, @NonNull f fVar) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }
}
