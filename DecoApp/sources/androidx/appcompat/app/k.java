package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.b;
import androidx.core.view.f0;
import d.a;

public class k extends androidx.activity.k implements d {

    /* renamed from: c  reason: collision with root package name */
    private AppCompatDelegate f399c;

    /* renamed from: d  reason: collision with root package name */
    private final f0.a f400d;

    public k(@NonNull Context context) {
        this(context, 0);
    }

    public k(@NonNull Context context, int i10) {
        super(context, i(context, i10));
        this.f400d = new j(this);
        AppCompatDelegate g10 = g();
        g10.i0(i(context, i10));
        g10.M((Bundle) null);
    }

    protected k(@NonNull Context context, boolean z10, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        this.f400d = new j(this);
        setCancelable(z10);
        setOnCancelListener(onCancelListener);
    }

    private static int i(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.b.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public void M(b bVar) {
    }

    public void O(b bVar) {
    }

    @Nullable
    public b Y(b.a aVar) {
        return null;
    }

    public void addContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        g().f(view, layoutParams);
    }

    public void dismiss() {
        super.dismiss();
        g().N();
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return f0.e(this.f400d, getWindow().getDecorView(), this, keyEvent);
    }

    @Nullable
    public <T extends View> T findViewById(@IdRes int i10) {
        return g().s(i10);
    }

    @NonNull
    public AppCompatDelegate g() {
        if (this.f399c == null) {
            this.f399c = AppCompatDelegate.o(this, this);
        }
        return this.f399c;
    }

    public ActionBar h() {
        return g().C();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void invalidateOptionsMenu() {
        g().F();
    }

    /* access modifiers changed from: package-private */
    public boolean j(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean k(int i10) {
        return g().V(i10);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        g().E();
        super.onCreate(bundle);
        g().M(bundle);
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        g().S();
    }

    public void setContentView(@LayoutRes int i10) {
        g().Z(i10);
    }

    public void setContentView(@NonNull View view) {
        g().a0(view);
    }

    public void setContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        g().b0(view, layoutParams);
    }

    public void setTitle(int i10) {
        super.setTitle(i10);
        g().j0(getContext().getString(i10));
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        g().j0(charSequence);
    }
}
