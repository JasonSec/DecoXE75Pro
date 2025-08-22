package com.tplink.tpm5.util.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.c;
import com.bumptech.glide.l;
import com.bumptech.glide.manager.s;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.h;
import java.io.File;
import java.net.URL;

public class d extends l {
    public d(@NonNull c cVar, @NonNull com.bumptech.glide.manager.l lVar, @NonNull s sVar, @NonNull Context context) {
        super(cVar, lVar, sVar, context);
    }

    /* access modifiers changed from: protected */
    public void X(@NonNull h hVar) {
        if (!(hVar instanceof b)) {
            hVar = new b().a(hVar);
        }
        super.X(hVar);
    }

    @NonNull
    /* renamed from: c0 */
    public d c(g<Object> gVar) {
        return (d) super.c(gVar);
    }

    @NonNull
    /* renamed from: d0 */
    public synchronized d s(@NonNull h hVar) {
        return (d) super.s(hVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: e0 */
    public <ResourceType> c<ResourceType> t(@NonNull Class<ResourceType> cls) {
        return new c<>(this.f18606a, this, cls, this.f18607b);
    }

    @CheckResult
    @NonNull
    /* renamed from: f0 */
    public c<Bitmap> u() {
        return (c) super.u();
    }

    @CheckResult
    @NonNull
    /* renamed from: g0 */
    public c<Drawable> v() {
        return (c) super.v();
    }

    @CheckResult
    @NonNull
    /* renamed from: h0 */
    public c<File> w() {
        return (c) super.w();
    }

    @CheckResult
    @NonNull
    /* renamed from: i0 */
    public c<com.bumptech.glide.load.resource.gif.c> x() {
        return (c) super.x();
    }

    @CheckResult
    @NonNull
    /* renamed from: j0 */
    public c<File> A(@Nullable Object obj) {
        return (c) super.A(obj);
    }

    @CheckResult
    @NonNull
    /* renamed from: k0 */
    public c<File> B() {
        return (c) super.B();
    }

    @CheckResult
    @NonNull
    /* renamed from: l0 */
    public c<Drawable> l(@Nullable Bitmap bitmap) {
        return (c) super.l(bitmap);
    }

    @CheckResult
    @NonNull
    /* renamed from: m0 */
    public c<Drawable> g(@Nullable Drawable drawable) {
        return (c) super.g(drawable);
    }

    @CheckResult
    @NonNull
    /* renamed from: n0 */
    public c<Drawable> d(@Nullable Uri uri) {
        return (c) super.d(uri);
    }

    @CheckResult
    @NonNull
    /* renamed from: o0 */
    public c<Drawable> f(@Nullable File file) {
        return (c) super.f(file);
    }

    @CheckResult
    @NonNull
    /* renamed from: p0 */
    public c<Drawable> p(@RawRes @DrawableRes @Nullable Integer num) {
        return (c) super.p(num);
    }

    @CheckResult
    @NonNull
    /* renamed from: q0 */
    public c<Drawable> o(@Nullable Object obj) {
        return (c) super.o(obj);
    }

    @CheckResult
    @NonNull
    /* renamed from: r0 */
    public c<Drawable> r(@Nullable String str) {
        return (c) super.r(str);
    }

    @CheckResult
    @Deprecated
    /* renamed from: s0 */
    public c<Drawable> b(@Nullable URL url) {
        return (c) super.b(url);
    }

    @CheckResult
    @NonNull
    /* renamed from: t0 */
    public c<Drawable> e(@Nullable byte[] bArr) {
        return (c) super.e(bArr);
    }

    @NonNull
    /* renamed from: u0 */
    public synchronized d V(@NonNull h hVar) {
        return (d) super.V(hVar);
    }
}
