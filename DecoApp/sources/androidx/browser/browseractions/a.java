package androidx.browser.browseractions;

import android.app.PendingIntent;
import android.net.Uri;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

@Deprecated
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f2520a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final PendingIntent f2521b;
    @DrawableRes

    /* renamed from: c  reason: collision with root package name */
    private int f2522c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Uri f2523d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Runnable f2524e;

    public a(@NonNull String str, @NonNull PendingIntent pendingIntent) {
        this(str, pendingIntent, 0);
    }

    public a(@NonNull String str, @NonNull PendingIntent pendingIntent, @DrawableRes int i10) {
        this.f2520a = str;
        this.f2521b = pendingIntent;
        this.f2522c = i10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public a(@NonNull String str, @NonNull PendingIntent pendingIntent, @NonNull Uri uri) {
        this.f2520a = str;
        this.f2521b = pendingIntent;
        this.f2523d = uri;
    }

    a(@NonNull String str, @NonNull Runnable runnable) {
        this.f2520a = str;
        this.f2521b = null;
        this.f2524e = runnable;
    }

    @NonNull
    public PendingIntent a() {
        PendingIntent pendingIntent = this.f2521b;
        if (pendingIntent != null) {
            return pendingIntent;
        }
        throw new IllegalStateException("Can't call getAction on BrowserActionItem with null action.");
    }

    public int b() {
        return this.f2522c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Uri c() {
        return this.f2523d;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public Runnable d() {
        return this.f2524e;
    }

    @NonNull
    public String e() {
        return this.f2520a;
    }
}
