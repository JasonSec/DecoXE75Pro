package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.view.accessibility.b;
import androidx.core.view.accessibility.f0;
import com.google.android.material.internal.CheckableImageButton;

abstract class t {

    /* renamed from: a  reason: collision with root package name */
    final TextInputLayout f25244a;

    /* renamed from: b  reason: collision with root package name */
    final s f25245b;

    /* renamed from: c  reason: collision with root package name */
    final Context f25246c;

    /* renamed from: d  reason: collision with root package name */
    final CheckableImageButton f25247d;

    t(@NonNull s sVar) {
        this.f25244a = sVar.f25214a;
        this.f25245b = sVar;
        this.f25246c = sVar.getContext();
        this.f25247d = sVar.t();
    }

    /* access modifiers changed from: package-private */
    public void a(Editable editable) {
    }

    /* access modifiers changed from: package-private */
    public void b(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: package-private */
    @StringRes
    public int c() {
        return 0;
    }

    /* access modifiers changed from: package-private */
    @DrawableRes
    public int d() {
        return 0;
    }

    /* access modifiers changed from: package-private */
    public View.OnFocusChangeListener e() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public View.OnClickListener f() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public View.OnFocusChangeListener g() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public b.e h() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public boolean i(int i10) {
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean j() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean k() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean l() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public void n(@Nullable EditText editText) {
    }

    /* access modifiers changed from: package-private */
    public void o(View view, @NonNull f0 f0Var) {
    }

    /* access modifiers changed from: package-private */
    public void p(View view, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* access modifiers changed from: package-private */
    public void q(boolean z10) {
    }

    /* access modifiers changed from: package-private */
    public final void r() {
        this.f25245b.O(false);
    }

    /* access modifiers changed from: package-private */
    public void s() {
    }

    /* access modifiers changed from: package-private */
    public boolean t() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public void u() {
    }
}
