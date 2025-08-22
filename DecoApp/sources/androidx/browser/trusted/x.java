package androidx.browser.trusted;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.f;
import androidx.browser.customtabs.j;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.browser.trusted.sharing.a;
import androidx.browser.trusted.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class x {
    @SuppressLint({"ActionValue"})

    /* renamed from: i  reason: collision with root package name */
    public static final String f2779i = "androidx.browser.trusted.EXTRA_SPLASH_SCREEN_PARAMS";
    @SuppressLint({"ActionValue"})

    /* renamed from: j  reason: collision with root package name */
    public static final String f2780j = "android.support.customtabs.extra.ADDITIONAL_TRUSTED_ORIGINS";

    /* renamed from: k  reason: collision with root package name */
    public static final String f2781k = "androidx.browser.trusted.extra.SHARE_TARGET";

    /* renamed from: l  reason: collision with root package name */
    public static final String f2782l = "androidx.browser.trusted.extra.SHARE_DATA";

    /* renamed from: m  reason: collision with root package name */
    public static final String f2783m = "androidx.browser.trusted.extra.DISPLAY_MODE";

    /* renamed from: n  reason: collision with root package name */
    public static final String f2784n = "androidx.browser.trusted.extra.SCREEN_ORIENTATION";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Uri f2785a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final CustomTabsIntent.b f2786b = new CustomTabsIntent.b();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private List<String> f2787c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Bundle f2788d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private a f2789e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private ShareTarget f2790f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private v f2791g = new v.a();

    /* renamed from: h  reason: collision with root package name */
    private int f2792h = 0;

    public x(@NonNull Uri uri) {
        this.f2785a = uri;
    }

    @NonNull
    public w a(@NonNull f fVar) {
        if (fVar != null) {
            this.f2786b.x(fVar);
            Intent intent = this.f2786b.d().f2601a;
            intent.setData(this.f2785a);
            intent.putExtra(j.f2698a, true);
            if (this.f2787c != null) {
                intent.putExtra(f2780j, new ArrayList(this.f2787c));
            }
            Bundle bundle = this.f2788d;
            if (bundle != null) {
                intent.putExtra(f2779i, bundle);
            }
            List<Uri> emptyList = Collections.emptyList();
            ShareTarget shareTarget = this.f2790f;
            if (!(shareTarget == null || this.f2789e == null)) {
                intent.putExtra(f2781k, shareTarget.b());
                intent.putExtra(f2782l, this.f2789e.b());
                List<Uri> list = this.f2789e.f2768c;
                if (list != null) {
                    emptyList = list;
                }
            }
            intent.putExtra(f2783m, this.f2791g.toBundle());
            intent.putExtra(f2784n, this.f2792h);
            return new w(intent, emptyList);
        }
        throw new NullPointerException("CustomTabsSession is required for launching a TWA");
    }

    @NonNull
    public CustomTabsIntent b() {
        return this.f2786b.d();
    }

    @NonNull
    public v c() {
        return this.f2791g;
    }

    @NonNull
    public Uri d() {
        return this.f2785a;
    }

    @NonNull
    public x e(@NonNull List<String> list) {
        this.f2787c = list;
        return this;
    }

    @NonNull
    public x f(int i10) {
        this.f2786b.j(i10);
        return this;
    }

    @NonNull
    public x g(int i10, @NonNull androidx.browser.customtabs.a aVar) {
        this.f2786b.k(i10, aVar);
        return this;
    }

    @NonNull
    public x h(@NonNull androidx.browser.customtabs.a aVar) {
        this.f2786b.m(aVar);
        return this;
    }

    @NonNull
    public x i(@NonNull v vVar) {
        this.f2791g = vVar;
        return this;
    }

    @NonNull
    public x j(@ColorInt int i10) {
        this.f2786b.s(i10);
        return this;
    }

    @NonNull
    public x k(@ColorInt int i10) {
        this.f2786b.t(i10);
        return this;
    }

    @NonNull
    public x l(int i10) {
        this.f2792h = i10;
        return this;
    }

    @NonNull
    public x m(@NonNull ShareTarget shareTarget, @NonNull a aVar) {
        this.f2790f = shareTarget;
        this.f2789e = aVar;
        return this;
    }

    @NonNull
    public x n(@NonNull Bundle bundle) {
        this.f2788d = bundle;
        return this;
    }

    @NonNull
    public x o(@ColorInt int i10) {
        this.f2786b.C(i10);
        return this;
    }
}
