package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.graphics.k2;
import androidx.core.text.w;
import androidx.core.view.v1;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.d0;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class AppCompatTextView extends TextView implements v1, d0, androidx.core.widget.b, j0 {

    /* renamed from: a  reason: collision with root package name */
    private final d f1100a;

    /* renamed from: b  reason: collision with root package name */
    private final r f1101b;

    /* renamed from: c  reason: collision with root package name */
    private final q f1102c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private i f1103d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1104e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private a f1105f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Future<w> f1106g;

    private interface a {
        void a(@Px int i10);

        TextClassifier b();

        void c(@Nullable TextClassifier textClassifier);

        void d(@Px int i10);

        int getAutoSizeMaxTextSize();

        int getAutoSizeMinTextSize();

        int getAutoSizeStepGranularity();

        int[] getAutoSizeTextAvailableSizes();

        int getAutoSizeTextType();

        void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13);

        void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10);

        void setAutoSizeTextTypeWithDefaults(int i10);
    }

    @RequiresApi(api = 26)
    class b implements a {
        b() {
        }

        public void a(int i10) {
        }

        public TextClassifier b() {
            return AppCompatTextView.super.getTextClassifier();
        }

        public void c(@Nullable TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }

        public void d(int i10) {
        }

        public int getAutoSizeMaxTextSize() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        public int getAutoSizeMinTextSize() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        public int getAutoSizeStepGranularity() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        public int[] getAutoSizeTextAvailableSizes() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        public int getAutoSizeTextType() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        public void setAutoSizeTextTypeWithDefaults(int i10) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i10);
        }
    }

    @RequiresApi(api = 28)
    class c extends b {
        c() {
            super();
        }

        public void a(@Px int i10) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i10);
        }

        public void d(@Px int i10) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i10);
        }
    }

    public AppCompatTextView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public AppCompatTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public AppCompatTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(b1.b(context), attributeSet, i10);
        this.f1104e = false;
        this.f1105f = null;
        z0.a(this, getContext());
        d dVar = new d(this);
        this.f1100a = dVar;
        dVar.e(attributeSet, i10);
        r rVar = new r(this);
        this.f1101b = rVar;
        rVar.m(attributeSet, i10);
        rVar.b();
        this.f1102c = new q(this);
        getEmojiTextViewHelper().c(attributeSet, i10);
    }

    @NonNull
    private i getEmojiTextViewHelper() {
        if (this.f1103d == null) {
            this.f1103d = new i(this);
        }
        return this.f1103d;
    }

    private void t() {
        Future<w> future = this.f1106g;
        if (future != null) {
            try {
                this.f1106g = null;
                TextViewCompat.D(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    public boolean b() {
        return getEmojiTextViewHelper().b();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        d dVar = this.f1100a;
        if (dVar != null) {
            dVar.b();
        }
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.b();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMaxTextSize() {
        if (p1.f1570c) {
            return getSuperCaller().getAutoSizeMaxTextSize();
        }
        r rVar = this.f1101b;
        if (rVar != null) {
            return rVar.e();
        }
        return -1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMinTextSize() {
        if (p1.f1570c) {
            return getSuperCaller().getAutoSizeMinTextSize();
        }
        r rVar = this.f1101b;
        if (rVar != null) {
            return rVar.f();
        }
        return -1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeStepGranularity() {
        if (p1.f1570c) {
            return getSuperCaller().getAutoSizeStepGranularity();
        }
        r rVar = this.f1101b;
        if (rVar != null) {
            return rVar.g();
        }
        return -1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int[] getAutoSizeTextAvailableSizes() {
        if (p1.f1570c) {
            return getSuperCaller().getAutoSizeTextAvailableSizes();
        }
        r rVar = this.f1101b;
        return rVar != null ? rVar.h() : new int[0];
    }

    @SuppressLint({"WrongConstant"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeTextType() {
        if (p1.f1570c) {
            return getSuperCaller().getAutoSizeTextType() == 1 ? 1 : 0;
        }
        r rVar = this.f1101b;
        if (rVar != null) {
            return rVar.i();
        }
        return 0;
    }

    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.G(super.getCustomSelectionActionModeCallback());
    }

    public int getFirstBaselineToTopHeight() {
        return TextViewCompat.i(this);
    }

    public int getLastBaselineToBottomHeight() {
        return TextViewCompat.j(this);
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(api = 26)
    @UiThread
    public a getSuperCaller() {
        a bVar;
        if (this.f1105f == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                bVar = new c();
            } else if (i10 >= 26) {
                bVar = new b();
            }
            this.f1105f = bVar;
        }
        return this.f1105f;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportBackgroundTintList() {
        d dVar = this.f1100a;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d dVar = this.f1100a;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1101b.j();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1101b.k();
    }

    public CharSequence getText() {
        t();
        return super.getText();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r2.f1102c;
     */
    @androidx.annotation.RequiresApi(api = 26)
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.textclassifier.TextClassifier getTextClassifier() {
        /*
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 >= r1) goto L_0x0010
            androidx.appcompat.widget.q r0 = r2.f1102c
            if (r0 != 0) goto L_0x000b
            goto L_0x0010
        L_0x000b:
            android.view.textclassifier.TextClassifier r0 = r0.a()
            return r0
        L_0x0010:
            androidx.appcompat.widget.AppCompatTextView$a r0 = r2.getSuperCaller()
            android.view.textclassifier.TextClassifier r0 = r0.b()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatTextView.getTextClassifier():android.view.textclassifier.TextClassifier");
    }

    @NonNull
    public w.a getTextMetricsParamsCompat() {
        return TextViewCompat.o(this);
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1101b.r(this, onCreateInputConnection, editorInfo);
        return j.a(onCreateInputConnection, editorInfo, this);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.o(z10, i10, i11, i12, i13);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        t();
        super.onMeasure(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        r rVar = this.f1101b;
        if (rVar != null && !p1.f1570c && rVar.l()) {
            this.f1101b.c();
        }
    }

    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (p1.f1570c) {
            getSuperCaller().setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.t(i10, i11, i12, i13);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] iArr, int i10) throws IllegalArgumentException {
        if (p1.f1570c) {
            getSuperCaller().setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.u(iArr, i10);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (p1.f1570c) {
            getSuperCaller().setAutoSizeTextTypeWithDefaults(i10);
            return;
        }
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.v(i10);
        }
    }

    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        d dVar = this.f1100a;
        if (dVar != null) {
            dVar.f(drawable);
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        d dVar = this.f1100a;
        if (dVar != null) {
            dVar.g(i10);
        }
    }

    public void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.p();
        }
    }

    @RequiresApi(17)
    public void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.p();
        }
    }

    @RequiresApi(17)
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable b10 = i10 != 0 ? e.a.b(context, i10) : null;
        Drawable b11 = i11 != 0 ? e.a.b(context, i11) : null;
        Drawable b12 = i12 != 0 ? e.a.b(context, i12) : null;
        if (i13 != 0) {
            drawable = e.a.b(context, i13);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(b10, b11, b12, drawable);
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.p();
        }
    }

    @RequiresApi(17)
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.p();
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable b10 = i10 != 0 ? e.a.b(context, i10) : null;
        Drawable b11 = i11 != 0 ? e.a.b(context, i11) : null;
        Drawable b12 = i12 != 0 ? e.a.b(context, i12) : null;
        if (i13 != 0) {
            drawable = e.a.b(context, i13);
        }
        setCompoundDrawablesWithIntrinsicBounds(b10, b11, b12, drawable);
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.p();
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.p();
        }
    }

    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.H(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
    }

    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setFirstBaselineToTopHeight(@Px @IntRange(from = 0) int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().d(i10);
        } else {
            TextViewCompat.A(this, i10);
        }
    }

    public void setLastBaselineToBottomHeight(@Px @IntRange(from = 0) int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().a(i10);
        } else {
            TextViewCompat.B(this, i10);
        }
    }

    public void setLineHeight(@Px @IntRange(from = 0) int i10) {
        TextViewCompat.C(this, i10);
    }

    public void setPrecomputedText(@NonNull w wVar) {
        TextViewCompat.D(this, wVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        d dVar = this.f1100a;
        if (dVar != null) {
            dVar.i(colorStateList);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        d dVar = this.f1100a;
        if (dVar != null) {
            dVar.j(mode);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f1101b.w(colorStateList);
        this.f1101b.b();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1101b.x(mode);
        this.f1101b.b();
    }

    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.q(context, i10);
        }
    }

    @RequiresApi(api = 26)
    public void setTextClassifier(@Nullable TextClassifier textClassifier) {
        q qVar;
        if (Build.VERSION.SDK_INT >= 28 || (qVar = this.f1102c) == null) {
            getSuperCaller().c(textClassifier);
        } else {
            qVar.b(textClassifier);
        }
    }

    public void setTextFuture(@Nullable Future<w> future) {
        this.f1106g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@NonNull w.a aVar) {
        TextViewCompat.F(this, aVar);
    }

    public void setTextSize(int i10, float f10) {
        if (p1.f1570c) {
            super.setTextSize(i10, f10);
            return;
        }
        r rVar = this.f1101b;
        if (rVar != null) {
            rVar.A(i10, f10);
        }
    }

    public void setTypeface(@Nullable Typeface typeface, int i10) {
        if (!this.f1104e) {
            Typeface b10 = (typeface == null || i10 <= 0) ? null : k2.b(getContext(), typeface, i10);
            this.f1104e = true;
            if (b10 != null) {
                typeface = b10;
            }
            try {
                super.setTypeface(typeface, i10);
            } finally {
                this.f1104e = false;
            }
        }
    }
}
