package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.app.b;
import androidx.core.content.ContextCompat;
import androidx.core.util.r;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public abstract class k<E> extends h {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Activity f11775a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Context f11776b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Handler f11777c;

    /* renamed from: d  reason: collision with root package name */
    private final int f11778d;

    /* renamed from: e  reason: collision with root package name */
    final FragmentManager f11779e;

    k(@Nullable Activity activity, @NonNull Context context, @NonNull Handler handler, int i10) {
        this.f11779e = new u();
        this.f11775a = activity;
        this.f11776b = (Context) r.m(context, "context == null");
        this.f11777c = (Handler) r.m(handler, "handler == null");
        this.f11778d = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public k(@NonNull Context context, @NonNull Handler handler, int i10) {
        this(context instanceof Activity ? (Activity) context : null, context, handler, i10);
    }

    k(@NonNull FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    @Nullable
    public View d(int i10) {
        return null;
    }

    public boolean e() {
        return true;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Activity g() {
        return this.f11775a;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Context i() {
        return this.f11776b;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Handler j() {
        return this.f11777c;
    }

    public void k(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
    }

    @Nullable
    public abstract E l();

    @NonNull
    public LayoutInflater o() {
        return LayoutInflater.from(this.f11776b);
    }

    public int p() {
        return this.f11778d;
    }

    public boolean q() {
        return true;
    }

    @Deprecated
    public void r(@NonNull Fragment fragment, @NonNull String[] strArr, int i10) {
    }

    public boolean s(@NonNull Fragment fragment) {
        return true;
    }

    public boolean t(@NonNull String str) {
        return false;
    }

    public void u(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i10) {
        v(fragment, intent, i10, (Bundle) null);
    }

    public void v(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i10, @Nullable Bundle bundle) {
        if (i10 == -1) {
            ContextCompat.startActivity(this.f11776b, intent, bundle);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    @Deprecated
    public void x(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i10, @Nullable Intent intent, int i11, int i12, int i13, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 == -1) {
            b.t(this.f11775a, intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
    }

    public void y() {
    }
}
