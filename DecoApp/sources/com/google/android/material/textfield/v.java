package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.animation.c;
import java.util.ArrayList;
import java.util.List;
import v2.a;

final class v {
    private static final int C = 217;
    private static final int D = 167;
    static final int E = 0;
    static final int F = 1;
    static final int G = 2;
    private static final int H = 0;
    private static final int I = 1;
    private static final int J = 2;
    @Nullable
    private ColorStateList A;
    private Typeface B;

    /* renamed from: a  reason: collision with root package name */
    private final int f25248a;

    /* renamed from: b  reason: collision with root package name */
    private final int f25249b;

    /* renamed from: c  reason: collision with root package name */
    private final int f25250c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final TimeInterpolator f25251d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final TimeInterpolator f25252e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final TimeInterpolator f25253f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f25254g;
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextInputLayout f25255h;

    /* renamed from: i  reason: collision with root package name */
    private LinearLayout f25256i;

    /* renamed from: j  reason: collision with root package name */
    private int f25257j;

    /* renamed from: k  reason: collision with root package name */
    private FrameLayout f25258k;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    public Animator f25259l;

    /* renamed from: m  reason: collision with root package name */
    private final float f25260m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public int f25261n;

    /* renamed from: o  reason: collision with root package name */
    private int f25262o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f25263p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f25264q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public TextView f25265r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private CharSequence f25266s;

    /* renamed from: t  reason: collision with root package name */
    private int f25267t;

    /* renamed from: u  reason: collision with root package name */
    private int f25268u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private ColorStateList f25269v;

    /* renamed from: w  reason: collision with root package name */
    private CharSequence f25270w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f25271x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private TextView f25272y;

    /* renamed from: z  reason: collision with root package name */
    private int f25273z;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f25274a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextView f25275b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f25276c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TextView f25277d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f25274a = i10;
            this.f25275b = textView;
            this.f25276c = i11;
            this.f25277d = textView2;
        }

        public void onAnimationEnd(Animator animator) {
            int unused = v.this.f25261n = this.f25274a;
            Animator unused2 = v.this.f25259l = null;
            TextView textView = this.f25275b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f25276c == 1 && v.this.f25265r != null) {
                    v.this.f25265r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f25277d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f25277d.setAlpha(1.0f);
            }
        }

        public void onAnimationStart(Animator animator) {
            TextView textView = this.f25277d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f25277d.setAlpha(0.0f);
            }
        }
    }

    class b extends View.AccessibilityDelegate {
        b() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = v.this.f25255h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public v(@NonNull TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f25254g = context;
        this.f25255h = textInputLayout;
        this.f25260m = (float) context.getResources().getDimensionPixelSize(a.f.design_textinput_caption_translate_y);
        int i10 = a.c.motionDurationShort4;
        this.f25248a = c3.a.f(context, i10, C);
        this.f25249b = c3.a.f(context, a.c.motionDurationMedium4, D);
        this.f25250c = c3.a.f(context, i10, D);
        int i11 = a.c.motionEasingEmphasizedDecelerateInterpolator;
        this.f25251d = c3.a.g(context, i11, com.google.android.material.animation.b.f22514d);
        TimeInterpolator timeInterpolator = com.google.android.material.animation.b.f22511a;
        this.f25252e = c3.a.g(context, i11, timeInterpolator);
        this.f25253f = c3.a.g(context, a.c.motionEasingLinearInterpolator, timeInterpolator);
    }

    private boolean C(int i10) {
        return i10 == 1 && this.f25265r != null && !TextUtils.isEmpty(this.f25263p);
    }

    private boolean D(int i10) {
        return i10 == 2 && this.f25272y != null && !TextUtils.isEmpty(this.f25270w);
    }

    private void I(int i10, int i11) {
        TextView n10;
        TextView n11;
        if (i10 != i11) {
            if (!(i11 == 0 || (n11 = n(i11)) == null)) {
                n11.setVisibility(0);
                n11.setAlpha(1.0f);
            }
            if (!(i10 == 0 || (n10 = n(i10)) == null)) {
                n10.setVisibility(4);
                if (i10 == 1) {
                    n10.setText((CharSequence) null);
                }
            }
            this.f25261n = i11;
        }
    }

    private void R(@Nullable TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void T(@NonNull ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean U(@Nullable TextView textView, @NonNull CharSequence charSequence) {
        return ViewCompat.U0(this.f25255h) && this.f25255h.isEnabled() && (this.f25262o != this.f25261n || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    private void X(int i10, int i11, boolean z10) {
        boolean z11 = z10;
        if (i10 != i11) {
            if (z11) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f25259l = animatorSet;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = arrayList;
                int i12 = i10;
                int i13 = i11;
                i(arrayList2, this.f25271x, this.f25272y, 2, i12, i13);
                i(arrayList2, this.f25264q, this.f25265r, 1, i12, i13);
                c.a(animatorSet, arrayList);
                animatorSet.addListener(new a(i11, n(i10), i10, n(i11)));
                animatorSet.start();
            } else {
                I(i10, i11);
            }
            this.f25255h.updateEditTextBackground();
            this.f25255h.updateLabelState(z11);
            this.f25255h.updateTextInputBoxState();
        }
    }

    private boolean g() {
        return (this.f25256i == null || this.f25255h.getEditText() == null) ? false : true;
    }

    private void i(@NonNull List<Animator> list, boolean z10, @Nullable TextView textView, int i10, int i11, int i12) {
        if (textView != null && z10) {
            boolean z11 = false;
            if (i10 == i12 || i10 == i11) {
                ObjectAnimator j10 = j(textView, i12 == i10);
                if (i10 == i12 && i11 != 0) {
                    z11 = true;
                }
                if (z11) {
                    j10.setStartDelay((long) this.f25250c);
                }
                list.add(j10);
                if (i12 == i10 && i11 != 0) {
                    ObjectAnimator k10 = k(textView);
                    k10.setStartDelay((long) this.f25250c);
                    list.add(k10);
                }
            }
        }
    }

    private ObjectAnimator j(TextView textView, boolean z10) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, new float[]{z10 ? 1.0f : 0.0f});
        ofFloat.setDuration((long) (z10 ? this.f25249b : this.f25250c));
        ofFloat.setInterpolator(z10 ? this.f25252e : this.f25253f);
        return ofFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, new float[]{-this.f25260m, 0.0f});
        ofFloat.setDuration((long) this.f25248a);
        ofFloat.setInterpolator(this.f25251d);
        return ofFloat;
    }

    @Nullable
    private TextView n(int i10) {
        if (i10 == 1) {
            return this.f25265r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f25272y;
    }

    private int x(boolean z10, @DimenRes int i10, int i11) {
        return z10 ? this.f25254g.getResources().getDimensionPixelSize(i10) : i11;
    }

    /* access modifiers changed from: package-private */
    public void A() {
        this.f25263p = null;
        h();
        if (this.f25261n == 1) {
            this.f25262o = (!this.f25271x || TextUtils.isEmpty(this.f25270w)) ? 0 : 2;
        }
        X(this.f25261n, this.f25262o, U(this.f25265r, ""));
    }

    /* access modifiers changed from: package-private */
    public void B() {
        h();
        int i10 = this.f25261n;
        if (i10 == 2) {
            this.f25262o = 0;
        }
        X(i10, this.f25262o, U(this.f25272y, ""));
    }

    /* access modifiers changed from: package-private */
    public boolean E(int i10) {
        return i10 == 0 || i10 == 1;
    }

    /* access modifiers changed from: package-private */
    public boolean F() {
        return this.f25264q;
    }

    /* access modifiers changed from: package-private */
    public boolean G() {
        return this.f25271x;
    }

    /* access modifiers changed from: package-private */
    public void H(TextView textView, int i10) {
        ViewGroup viewGroup;
        if (this.f25256i != null) {
            if (!E(i10) || (viewGroup = this.f25258k) == null) {
                viewGroup = this.f25256i;
            }
            viewGroup.removeView(textView);
            int i11 = this.f25257j - 1;
            this.f25257j = i11;
            T(this.f25256i, i11);
        }
    }

    /* access modifiers changed from: package-private */
    public void J(int i10) {
        this.f25267t = i10;
        TextView textView = this.f25265r;
        if (textView != null) {
            ViewCompat.D1(textView, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void K(@Nullable CharSequence charSequence) {
        this.f25266s = charSequence;
        TextView textView = this.f25265r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* access modifiers changed from: package-private */
    public void L(boolean z10) {
        if (this.f25264q != z10) {
            h();
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(this.f25254g);
                this.f25265r = appCompatTextView;
                appCompatTextView.setId(a.h.textinput_error);
                this.f25265r.setTextAlignment(5);
                Typeface typeface = this.B;
                if (typeface != null) {
                    this.f25265r.setTypeface(typeface);
                }
                M(this.f25268u);
                N(this.f25269v);
                K(this.f25266s);
                J(this.f25267t);
                this.f25265r.setVisibility(4);
                e(this.f25265r, 0);
            } else {
                A();
                H(this.f25265r, 0);
                this.f25265r = null;
                this.f25255h.updateEditTextBackground();
                this.f25255h.updateTextInputBoxState();
            }
            this.f25264q = z10;
        }
    }

    /* access modifiers changed from: package-private */
    public void M(@StyleRes int i10) {
        this.f25268u = i10;
        TextView textView = this.f25265r;
        if (textView != null) {
            this.f25255h.setTextAppearanceCompatWithErrorFallback(textView, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void N(@Nullable ColorStateList colorStateList) {
        this.f25269v = colorStateList;
        TextView textView = this.f25265r;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* access modifiers changed from: package-private */
    public void O(@StyleRes int i10) {
        this.f25273z = i10;
        TextView textView = this.f25272y;
        if (textView != null) {
            TextViewCompat.E(textView, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void P(boolean z10) {
        if (this.f25271x != z10) {
            h();
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(this.f25254g);
                this.f25272y = appCompatTextView;
                appCompatTextView.setId(a.h.textinput_helper_text);
                this.f25272y.setTextAlignment(5);
                Typeface typeface = this.B;
                if (typeface != null) {
                    this.f25272y.setTypeface(typeface);
                }
                this.f25272y.setVisibility(4);
                ViewCompat.D1(this.f25272y, 1);
                O(this.f25273z);
                Q(this.A);
                e(this.f25272y, 1);
                this.f25272y.setAccessibilityDelegate(new b());
            } else {
                B();
                H(this.f25272y, 1);
                this.f25272y = null;
                this.f25255h.updateEditTextBackground();
                this.f25255h.updateTextInputBoxState();
            }
            this.f25271x = z10;
        }
    }

    /* access modifiers changed from: package-private */
    public void Q(@Nullable ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f25272y;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* access modifiers changed from: package-private */
    public void S(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            R(this.f25265r, typeface);
            R(this.f25272y, typeface);
        }
    }

    /* access modifiers changed from: package-private */
    public void V(CharSequence charSequence) {
        h();
        this.f25263p = charSequence;
        this.f25265r.setText(charSequence);
        int i10 = this.f25261n;
        if (i10 != 1) {
            this.f25262o = 1;
        }
        X(i10, this.f25262o, U(this.f25265r, charSequence));
    }

    /* access modifiers changed from: package-private */
    public void W(CharSequence charSequence) {
        h();
        this.f25270w = charSequence;
        this.f25272y.setText(charSequence);
        int i10 = this.f25261n;
        if (i10 != 2) {
            this.f25262o = 2;
        }
        X(i10, this.f25262o, U(this.f25272y, charSequence));
    }

    /* access modifiers changed from: package-private */
    public void e(TextView textView, int i10) {
        if (this.f25256i == null && this.f25258k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f25254g);
            this.f25256i = linearLayout;
            linearLayout.setOrientation(0);
            this.f25255h.addView(this.f25256i, -1, -2);
            this.f25258k = new FrameLayout(this.f25254g);
            this.f25256i.addView(this.f25258k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f25255h.getEditText() != null) {
                f();
            }
        }
        if (E(i10)) {
            this.f25258k.setVisibility(0);
            this.f25258k.addView(textView);
        } else {
            this.f25256i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f25256i.setVisibility(0);
        this.f25257j++;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        if (g()) {
            EditText editText = this.f25255h.getEditText();
            boolean i10 = com.google.android.material.resources.c.i(this.f25254g);
            LinearLayout linearLayout = this.f25256i;
            int i11 = a.f.material_helper_text_font_1_3_padding_horizontal;
            ViewCompat.d2(linearLayout, x(i10, i11, ViewCompat.k0(editText)), x(i10, a.f.material_helper_text_font_1_3_padding_top, this.f25254g.getResources().getDimensionPixelSize(a.f.material_helper_text_default_padding_top)), x(i10, i11, ViewCompat.j0(editText)), 0);
        }
    }

    /* access modifiers changed from: package-private */
    public void h() {
        Animator animator = this.f25259l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean l() {
        return C(this.f25261n);
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        return C(this.f25262o);
    }

    /* access modifiers changed from: package-private */
    public int o() {
        return this.f25267t;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence p() {
        return this.f25266s;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence q() {
        return this.f25263p;
    }

    /* access modifiers changed from: package-private */
    @ColorInt
    public int r() {
        TextView textView = this.f25265r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList s() {
        TextView textView = this.f25265r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public CharSequence t() {
        return this.f25270w;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public View u() {
        return this.f25272y;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList v() {
        TextView textView = this.f25272y;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @ColorInt
    public int w() {
        TextView textView = this.f25272y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public boolean y() {
        return D(this.f25261n);
    }

    /* access modifiers changed from: package-private */
    public boolean z() {
        return D(this.f25262o);
    }
}
