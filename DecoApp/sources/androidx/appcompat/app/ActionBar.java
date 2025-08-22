package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.view.b;
import androidx.fragment.app.f0;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public abstract class ActionBar {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final int f176a = 0;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public static final int f177b = 1;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public static final int f178c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f179d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f180e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f181f = 4;

    /* renamed from: g  reason: collision with root package name */
    public static final int f182g = 8;

    /* renamed from: h  reason: collision with root package name */
    public static final int f183h = 16;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface DisplayOptions {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface NavigationMode {
    }

    public static class a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f184a;

        public a(int i10) {
            this(-2, -1, i10);
        }

        public a(int i10, int i11) {
            super(i10, i11);
            this.f184a = 8388627;
        }

        public a(int i10, int i11, int i12) {
            super(i10, i11);
            this.f184a = i12;
        }

        public a(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f184a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.ActionBarLayout);
            this.f184a = obtainStyledAttributes.getInt(a.m.ActionBarLayout_android_layout_gravity, 0);
            obtainStyledAttributes.recycle();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f184a = 0;
        }

        public a(a aVar) {
            super(aVar);
            this.f184a = 0;
            this.f184a = aVar.f184a;
        }
    }

    public interface b {
        void a(boolean z10);
    }

    @Deprecated
    public interface c {
        boolean a(int i10, long j10);
    }

    @Deprecated
    public static abstract class d {

        /* renamed from: a  reason: collision with root package name */
        public static final int f185a = -1;

        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract int d();

        public abstract Object e();

        public abstract CharSequence f();

        public abstract void g();

        public abstract d h(@StringRes int i10);

        public abstract d i(CharSequence charSequence);

        public abstract d j(int i10);

        public abstract d k(View view);

        public abstract d l(@DrawableRes int i10);

        public abstract d m(Drawable drawable);

        public abstract d n(e eVar);

        public abstract d o(Object obj);

        public abstract d p(int i10);

        public abstract d q(CharSequence charSequence);
    }

    @Deprecated
    public interface e {
        void a(d dVar, f0 f0Var);

        void b(d dVar, f0 f0Var);

        void c(d dVar, f0 f0Var);
    }

    public Context A() {
        return null;
    }

    public abstract void A0(CharSequence charSequence);

    @Nullable
    public abstract CharSequence B();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void B0(CharSequence charSequence) {
    }

    public abstract void C();

    public abstract void C0();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean D() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public androidx.appcompat.view.b D0(b.a aVar) {
        return null;
    }

    public boolean E() {
        return false;
    }

    public abstract boolean F();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean G() {
        return false;
    }

    @Deprecated
    public abstract d H();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void I(Configuration configuration) {
    }

    /* access modifiers changed from: package-private */
    public void J() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean K(int i10, KeyEvent keyEvent) {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean L(KeyEvent keyEvent) {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean M() {
        return false;
    }

    @Deprecated
    public abstract void N();

    public abstract void O(b bVar);

    @Deprecated
    public abstract void P(d dVar);

    @Deprecated
    public abstract void Q(int i10);

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean R() {
        return false;
    }

    @Deprecated
    public abstract void S(d dVar);

    public abstract void T(@Nullable Drawable drawable);

    public abstract void U(int i10);

    public abstract void V(View view);

    public abstract void W(View view, a aVar);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void X(boolean z10) {
    }

    public abstract void Y(boolean z10);

    public abstract void Z(int i10);

    public abstract void a0(int i10, int i11);

    public abstract void b0(boolean z10);

    public abstract void c0(boolean z10);

    public abstract void d0(boolean z10);

    public abstract void e0(boolean z10);

    public void f0(float f10) {
        if (f10 != 0.0f) {
            throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
        }
    }

    public abstract void g(b bVar);

    public void g0(int i10) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
        }
    }

    @Deprecated
    public abstract void h(d dVar);

    public void h0(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
        }
    }

    @Deprecated
    public abstract void i(d dVar, int i10);

    public void i0(@StringRes int i10) {
    }

    @Deprecated
    public abstract void j(d dVar, int i10, boolean z10);

    public void j0(@Nullable CharSequence charSequence) {
    }

    @Deprecated
    public abstract void k(d dVar, boolean z10);

    public void k0(@DrawableRes int i10) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean l() {
        return false;
    }

    public void l0(@Nullable Drawable drawable) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean m() {
        return false;
    }

    public void m0(boolean z10) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void n(boolean z10) {
    }

    public abstract void n0(@DrawableRes int i10);

    public abstract View o();

    public abstract void o0(Drawable drawable);

    public abstract int p();

    @Deprecated
    public abstract void p0(SpinnerAdapter spinnerAdapter, c cVar);

    public float q() {
        return 0.0f;
    }

    public abstract void q0(@DrawableRes int i10);

    public abstract int r();

    public abstract void r0(Drawable drawable);

    public int s() {
        return 0;
    }

    @Deprecated
    public abstract void s0(int i10);

    @Deprecated
    public abstract int t();

    @Deprecated
    public abstract void t0(int i10);

    @Deprecated
    public abstract int u();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void u0(boolean z10) {
    }

    @Deprecated
    public abstract int v();

    public void v0(Drawable drawable) {
    }

    @Deprecated
    @Nullable
    public abstract d w();

    public void w0(Drawable drawable) {
    }

    @Nullable
    public abstract CharSequence x();

    public abstract void x0(int i10);

    @Deprecated
    public abstract d y(int i10);

    public abstract void y0(CharSequence charSequence);

    @Deprecated
    public abstract int z();

    public abstract void z0(@StringRes int i10);
}
