package androidx.browser.trusted.sharing;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public final class a {

    /* renamed from: d  reason: collision with root package name */
    public static final String f2763d = "androidx.browser.trusted.sharing.KEY_TITLE";

    /* renamed from: e  reason: collision with root package name */
    public static final String f2764e = "androidx.browser.trusted.sharing.KEY_TEXT";

    /* renamed from: f  reason: collision with root package name */
    public static final String f2765f = "androidx.browser.trusted.sharing.KEY_URIS";
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final String f2766a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f2767b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final List<Uri> f2768c;

    public a(@Nullable String str, @Nullable String str2, @Nullable List<Uri> list) {
        this.f2766a = str;
        this.f2767b = str2;
        this.f2768c = list;
    }

    @NonNull
    public static a a(@NonNull Bundle bundle) {
        return new a(bundle.getString("androidx.browser.trusted.sharing.KEY_TITLE"), bundle.getString("androidx.browser.trusted.sharing.KEY_TEXT"), bundle.getParcelableArrayList(f2765f));
    }

    @NonNull
    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString("androidx.browser.trusted.sharing.KEY_TITLE", this.f2766a);
        bundle.putString("androidx.browser.trusted.sharing.KEY_TEXT", this.f2767b);
        if (this.f2768c != null) {
            bundle.putParcelableArrayList(f2765f, new ArrayList(this.f2768c));
        }
        return bundle;
    }
}
