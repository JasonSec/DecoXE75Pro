package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import sb.c;
import sb.d;
import v2.a;

class y extends t {

    /* renamed from: e  reason: collision with root package name */
    private int f25281e = a.g.design_password_eye;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private EditText f25282f;

    /* renamed from: g  reason: collision with root package name */
    private final View.OnClickListener f25283g = new x(this);

    /* renamed from: h  reason: collision with root package name */
    private c f25284h;

    y(@NonNull s sVar, @DrawableRes int i10) {
        super(sVar);
        if (i10 != 0) {
            this.f25281e = i10;
        }
    }

    private boolean w() {
        EditText editText = this.f25282f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private static boolean x(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(View view) {
        EditText editText;
        PasswordTransformationMethod passwordTransformationMethod;
        EditText editText2;
        if (this.f25284h == null) {
            this.f25284h = new c();
        }
        if (!this.f25284h.b(d.b("com/google/android/material/textfield/PasswordToggleEndIconDelegate", "lambda$new$0", new Object[]{view})) && (editText = this.f25282f) != null) {
            int selectionEnd = editText.getSelectionEnd();
            if (w()) {
                editText2 = this.f25282f;
                passwordTransformationMethod = null;
            } else {
                editText2 = this.f25282f;
                passwordTransformationMethod = PasswordTransformationMethod.getInstance();
            }
            editText2.setTransformationMethod(passwordTransformationMethod);
            if (selectionEnd >= 0) {
                this.f25282f.setSelection(selectionEnd);
            }
            r();
        }
    }

    /* access modifiers changed from: package-private */
    public void b(CharSequence charSequence, int i10, int i11, int i12) {
        r();
    }

    /* access modifiers changed from: package-private */
    @StringRes
    public int c() {
        return a.m.password_toggle_content_description;
    }

    /* access modifiers changed from: package-private */
    @DrawableRes
    public int d() {
        return this.f25281e;
    }

    /* access modifiers changed from: package-private */
    public View.OnClickListener f() {
        return this.f25283g;
    }

    /* access modifiers changed from: package-private */
    public boolean l() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        return !w();
    }

    /* access modifiers changed from: package-private */
    public void n(@Nullable EditText editText) {
        this.f25282f = editText;
        r();
    }

    /* access modifiers changed from: package-private */
    public void s() {
        if (x(this.f25282f)) {
            this.f25282f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    /* access modifiers changed from: package-private */
    public void u() {
        EditText editText = this.f25282f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
