package xf;

import android.os.Bundle;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f68323a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f68324b;

    /* renamed from: c  reason: collision with root package name */
    private final Bundle f68325c;

    public a(String str) {
        this(str, false);
    }

    public a(String str, Bundle bundle) {
        this(str, false, bundle);
    }

    public a(String str, boolean z10) {
        this(str, z10, (Bundle) null);
    }

    public a(String str, boolean z10, Bundle bundle) {
        this.f68323a = str;
        this.f68324b = z10;
        this.f68325c = bundle;
    }

    public Bundle a() {
        return this.f68325c;
    }

    public String b() {
        return this.f68323a;
    }

    public boolean c() {
        return this.f68324b;
    }
}
