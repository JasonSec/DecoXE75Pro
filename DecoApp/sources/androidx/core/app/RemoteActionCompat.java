package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.r;
import androidx.versionedparcelable.e;

public final class RemoteActionCompat implements e {
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a  reason: collision with root package name */
    public IconCompat f8385a;
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b  reason: collision with root package name */
    public CharSequence f8386b;
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f8387c;
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: d  reason: collision with root package name */
    public PendingIntent f8388d;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: e  reason: collision with root package name */
    public boolean f8389e;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: f  reason: collision with root package name */
    public boolean f8390f;

    @RequiresApi(26)
    static class a {
        private a() {
        }

        @DoNotInline
        static RemoteAction a(Icon icon, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent) {
            return new RemoteAction(icon, charSequence, charSequence2, pendingIntent);
        }

        @DoNotInline
        static PendingIntent b(RemoteAction remoteAction) {
            return remoteAction.getActionIntent();
        }

        @DoNotInline
        static CharSequence c(RemoteAction remoteAction) {
            return remoteAction.getContentDescription();
        }

        @DoNotInline
        static Icon d(RemoteAction remoteAction) {
            return remoteAction.getIcon();
        }

        @DoNotInline
        static CharSequence e(RemoteAction remoteAction) {
            return remoteAction.getTitle();
        }

        @DoNotInline
        static boolean f(RemoteAction remoteAction) {
            return remoteAction.isEnabled();
        }

        @DoNotInline
        static void g(RemoteAction remoteAction, boolean z10) {
            remoteAction.setEnabled(z10);
        }
    }

    @RequiresApi(28)
    static class b {
        private b() {
        }

        @DoNotInline
        static void a(RemoteAction remoteAction, boolean z10) {
            remoteAction.setShouldShowIcon(z10);
        }

        @DoNotInline
        static boolean b(RemoteAction remoteAction) {
            return remoteAction.shouldShowIcon();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public RemoteActionCompat() {
    }

    public RemoteActionCompat(@NonNull RemoteActionCompat remoteActionCompat) {
        r.l(remoteActionCompat);
        this.f8385a = remoteActionCompat.f8385a;
        this.f8386b = remoteActionCompat.f8386b;
        this.f8387c = remoteActionCompat.f8387c;
        this.f8388d = remoteActionCompat.f8388d;
        this.f8389e = remoteActionCompat.f8389e;
        this.f8390f = remoteActionCompat.f8390f;
    }

    public RemoteActionCompat(@NonNull IconCompat iconCompat, @NonNull CharSequence charSequence, @NonNull CharSequence charSequence2, @NonNull PendingIntent pendingIntent) {
        this.f8385a = (IconCompat) r.l(iconCompat);
        this.f8386b = (CharSequence) r.l(charSequence);
        this.f8387c = (CharSequence) r.l(charSequence2);
        this.f8388d = (PendingIntent) r.l(pendingIntent);
        this.f8389e = true;
        this.f8390f = true;
    }

    @RequiresApi(26)
    @NonNull
    public static RemoteActionCompat f(@NonNull RemoteAction remoteAction) {
        r.l(remoteAction);
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat(IconCompat.l(a.d(remoteAction)), a.e(remoteAction), a.c(remoteAction), a.b(remoteAction));
        remoteActionCompat.l(a.f(remoteAction));
        if (Build.VERSION.SDK_INT >= 28) {
            remoteActionCompat.m(b.b(remoteAction));
        }
        return remoteActionCompat;
    }

    @NonNull
    public PendingIntent g() {
        return this.f8388d;
    }

    @NonNull
    public CharSequence h() {
        return this.f8387c;
    }

    @NonNull
    public IconCompat i() {
        return this.f8385a;
    }

    @NonNull
    public CharSequence j() {
        return this.f8386b;
    }

    public boolean k() {
        return this.f8389e;
    }

    public void l(boolean z10) {
        this.f8389e = z10;
    }

    public void m(boolean z10) {
        this.f8390f = z10;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public boolean n() {
        return this.f8390f;
    }

    @RequiresApi(26)
    @NonNull
    public RemoteAction o() {
        RemoteAction a10 = a.a(this.f8385a.J(), this.f8386b, this.f8387c, this.f8388d);
        a.g(a10, k());
        if (Build.VERSION.SDK_INT >= 28) {
            b.a(a10, n());
        }
        return a10;
    }
}
