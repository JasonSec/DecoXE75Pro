package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(19)
class d extends a {

    /* renamed from: c  reason: collision with root package name */
    private Context f10995c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f10996d;

    d(@Nullable a aVar, Context context, Uri uri) {
        super(aVar);
        this.f10995c = context;
        this.f10996d = uri;
    }

    public boolean a() {
        return b.a(this.f10995c, this.f10996d);
    }

    public boolean b() {
        return b.b(this.f10995c, this.f10996d);
    }

    public a c(String str) {
        throw new UnsupportedOperationException();
    }

    public a d(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    public boolean e() {
        try {
            return DocumentsContract.deleteDocument(this.f10995c.getContentResolver(), this.f10996d);
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean f() {
        return b.d(this.f10995c, this.f10996d);
    }

    @Nullable
    public String k() {
        return b.f(this.f10995c, this.f10996d);
    }

    @Nullable
    public String m() {
        return b.h(this.f10995c, this.f10996d);
    }

    public Uri n() {
        return this.f10996d;
    }

    public boolean o() {
        return b.i(this.f10995c, this.f10996d);
    }

    public boolean q() {
        return b.j(this.f10995c, this.f10996d);
    }

    public boolean r() {
        return b.k(this.f10995c, this.f10996d);
    }

    public long s() {
        return b.l(this.f10995c, this.f10996d);
    }

    public long t() {
        return b.m(this.f10995c, this.f10996d);
    }

    public a[] u() {
        throw new UnsupportedOperationException();
    }

    public boolean v(String str) {
        throw new UnsupportedOperationException();
    }
}
