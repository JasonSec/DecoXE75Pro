package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.e1;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.d0;
import androidx.core.view.i0;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.j0;
import com.google.android.material.resources.c;
import v2.a;

@SuppressLint({"ViewConstructor"})
class z extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final TextInputLayout f25285a;

    /* renamed from: b  reason: collision with root package name */
    private final TextView f25286b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private CharSequence f25287c;

    /* renamed from: d  reason: collision with root package name */
    private final CheckableImageButton f25288d;

    /* renamed from: e  reason: collision with root package name */
    private ColorStateList f25289e;

    /* renamed from: f  reason: collision with root package name */
    private PorterDuff.Mode f25290f;

    /* renamed from: g  reason: collision with root package name */
    private int f25291g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private ImageView.ScaleType f25292h;

    /* renamed from: i  reason: collision with root package name */
    private View.OnLongClickListener f25293i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f25294j;

    z(TextInputLayout textInputLayout, e1 e1Var) {
        super(textInputLayout.getContext());
        this.f25285a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, d0.f9814b));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(a.k.design_text_input_start_icon, this, false);
        this.f25288d = checkableImageButton;
        u.e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f25286b = appCompatTextView;
        i(e1Var);
        h(e1Var);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    private void C() {
        int i10 = 8;
        int i11 = (this.f25287c == null || this.f25294j) ? 8 : 0;
        if (this.f25288d.getVisibility() == 0 || i11 == 0) {
            i10 = 0;
        }
        setVisibility(i10);
        this.f25286b.setVisibility(i11);
        this.f25285a.updateDummyDrawables();
    }

    private void h(e1 e1Var) {
        this.f25286b.setVisibility(8);
        this.f25286b.setId(a.h.textinput_prefix_text);
        this.f25286b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        ViewCompat.D1(this.f25286b, 1);
        o(e1Var.u(a.o.TextInputLayout_prefixTextAppearance, 0));
        int i10 = a.o.TextInputLayout_prefixTextColor;
        if (e1Var.C(i10)) {
            p(e1Var.d(i10));
        }
        n(e1Var.x(a.o.TextInputLayout_prefixText));
    }

    private void i(e1 e1Var) {
        if (c.i(getContext())) {
            i0.g((ViewGroup.MarginLayoutParams) this.f25288d.getLayoutParams(), 0);
        }
        u((View.OnClickListener) null);
        v((View.OnLongClickListener) null);
        int i10 = a.o.TextInputLayout_startIconTint;
        if (e1Var.C(i10)) {
            this.f25289e = c.b(getContext(), e1Var, i10);
        }
        int i11 = a.o.TextInputLayout_startIconTintMode;
        if (e1Var.C(i11)) {
            this.f25290f = j0.r(e1Var.o(i11, -1), (PorterDuff.Mode) null);
        }
        int i12 = a.o.TextInputLayout_startIconDrawable;
        if (e1Var.C(i12)) {
            s(e1Var.h(i12));
            int i13 = a.o.TextInputLayout_startIconContentDescription;
            if (e1Var.C(i13)) {
                r(e1Var.x(i13));
            }
            q(e1Var.a(a.o.TextInputLayout_startIconCheckable, true));
        }
        t(e1Var.g(a.o.TextInputLayout_startIconMinSize, getResources().getDimensionPixelSize(a.f.mtrl_min_touch_target_size)));
        int i14 = a.o.TextInputLayout_startIconScaleType;
        if (e1Var.C(i14)) {
            w(u.b(e1Var.o(i14, -1)));
        }
    }

    /* access modifiers changed from: package-private */
    public void A(@NonNull f0 f0Var) {
        View view;
        if (this.f25286b.getVisibility() == 0) {
            f0Var.r1(this.f25286b);
            view = this.f25286b;
        } else {
            view = this.f25288d;
        }
        f0Var.U1(view);
    }

    /* access modifiers changed from: package-private */
    public void B() {
        EditText editText = this.f25285a.editText;
        if (editText != null) {
            ViewCompat.d2(this.f25286b, k() ? 0 : ViewCompat.k0(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(a.f.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence a() {
        return this.f25287c;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList b() {
        return this.f25286b.getTextColors();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public TextView c() {
        return this.f25286b;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence d() {
        return this.f25288d.getContentDescription();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Drawable e() {
        return this.f25288d.getDrawable();
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f25291g;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ImageView.ScaleType g() {
        return this.f25292h;
    }

    /* access modifiers changed from: package-private */
    public boolean j() {
        return this.f25288d.a();
    }

    /* access modifiers changed from: package-private */
    public boolean k() {
        return this.f25288d.getVisibility() == 0;
    }

    /* access modifiers changed from: package-private */
    public void l(boolean z10) {
        this.f25294j = z10;
        C();
    }

    /* access modifiers changed from: package-private */
    public void m() {
        u.d(this.f25285a, this.f25288d, this.f25289e);
    }

    /* access modifiers changed from: package-private */
    public void n(@Nullable CharSequence charSequence) {
        this.f25287c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f25286b.setText(charSequence);
        C();
    }

    /* access modifiers changed from: package-private */
    public void o(@StyleRes int i10) {
        TextViewCompat.E(this.f25286b, i10);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        B();
    }

    /* access modifiers changed from: package-private */
    public void p(@NonNull ColorStateList colorStateList) {
        this.f25286b.setTextColor(colorStateList);
    }

    /* access modifiers changed from: package-private */
    public void q(boolean z10) {
        this.f25288d.setCheckable(z10);
    }

    /* access modifiers changed from: package-private */
    public void r(@Nullable CharSequence charSequence) {
        if (d() != charSequence) {
            this.f25288d.setContentDescription(charSequence);
        }
    }

    /* access modifiers changed from: package-private */
    public void s(@Nullable Drawable drawable) {
        this.f25288d.setImageDrawable(drawable);
        if (drawable != null) {
            u.a(this.f25285a, this.f25288d, this.f25289e, this.f25290f);
            z(true);
            m();
            return;
        }
        z(false);
        u((View.OnClickListener) null);
        v((View.OnLongClickListener) null);
        r((CharSequence) null);
    }

    /* access modifiers changed from: package-private */
    public void t(@Px int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        } else if (i10 != this.f25291g) {
            this.f25291g = i10;
            u.g(this.f25288d, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void u(@Nullable View.OnClickListener onClickListener) {
        u.h(this.f25288d, onClickListener, this.f25293i);
    }

    /* access modifiers changed from: package-private */
    public void v(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f25293i = onLongClickListener;
        u.i(this.f25288d, onLongClickListener);
    }

    /* access modifiers changed from: package-private */
    public void w(@NonNull ImageView.ScaleType scaleType) {
        this.f25292h = scaleType;
        u.j(this.f25288d, scaleType);
    }

    /* access modifiers changed from: package-private */
    public void x(@Nullable ColorStateList colorStateList) {
        if (this.f25289e != colorStateList) {
            this.f25289e = colorStateList;
            u.a(this.f25285a, this.f25288d, colorStateList, this.f25290f);
        }
    }

    /* access modifiers changed from: package-private */
    public void y(@Nullable PorterDuff.Mode mode) {
        if (this.f25290f != mode) {
            this.f25290f = mode;
            u.a(this.f25285a, this.f25288d, this.f25289e, mode);
        }
    }

    /* access modifiers changed from: package-private */
    public void z(boolean z10) {
        if (k() != z10) {
            this.f25288d.setVisibility(z10 ? 0 : 8);
            B();
            C();
        }
    }
}
