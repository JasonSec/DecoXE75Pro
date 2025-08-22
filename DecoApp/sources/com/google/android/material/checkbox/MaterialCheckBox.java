package com.google.android.material.checkbox;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.e1;
import androidx.core.graphics.drawable.d;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.color.n;
import com.google.android.material.internal.j0;
import com.tplink.cloud.bean.ota.AppPlatform;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import v2.a;

public class MaterialCheckBox extends AppCompatCheckBox {
    public static final int A = 1;
    public static final int B = 2;
    private static final int[] C = {a.c.state_indeterminate};
    private static final int[] D;
    private static final int[][] E;
    @SuppressLint({"DiscouragedApi"})
    private static final int F = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", AppPlatform.ANDROID);

    /* renamed from: y  reason: collision with root package name */
    private static final int f23154y = a.n.Widget_MaterialComponents_CompoundButton_CheckBox;

    /* renamed from: z  reason: collision with root package name */
    public static final int f23155z = 0;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final LinkedHashSet<c> f23156e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final LinkedHashSet<b> f23157f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private ColorStateList f23158g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f23159h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f23160i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f23161j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f23162k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private Drawable f23163l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private Drawable f23164m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f23165n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    ColorStateList f23166o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    ColorStateList f23167p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    private PorterDuff.Mode f23168q;

    /* renamed from: r  reason: collision with root package name */
    private int f23169r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public int[] f23170s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f23171t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private CharSequence f23172u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f23173v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.c f23174w;

    /* renamed from: x  reason: collision with root package name */
    private final b.a f23175x;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface CheckedState {
    }

    static class SavedState extends View.BaseSavedState {
        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f23176a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (a) null);
            }

            /* renamed from: b */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f23176a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        private String b() {
            int i10 = this.f23176a;
            return i10 != 1 ? i10 != 2 ? "unchecked" : "indeterminate" : "checked";
        }

        @NonNull
        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + b() + "}";
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f23176a));
        }
    }

    class a extends b.a {
        a() {
        }

        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.f23166o;
            if (colorStateList != null) {
                d.o(drawable, colorStateList);
            }
        }

        public void c(Drawable drawable) {
            super.c(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f23166o;
            if (colorStateList != null) {
                d.n(drawable, colorStateList.getColorForState(materialCheckBox.f23170s, MaterialCheckBox.this.f23166o.getDefaultColor()));
            }
        }
    }

    public interface b {
        void a(@NonNull MaterialCheckBox materialCheckBox, int i10);
    }

    public interface c {
        void a(@NonNull MaterialCheckBox materialCheckBox, boolean z10);
    }

    static {
        int i10 = a.c.state_error;
        D = new int[]{i10};
        E = new int[][]{new int[]{16842910, i10}, new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    }

    public MaterialCheckBox(Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialCheckBox(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.checkboxStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialCheckBox(android.content.Context r9, @androidx.annotation.Nullable android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            int r4 = f23154y
            android.content.Context r9 = d3.a.c(r9, r10, r11, r4)
            r8.<init>(r9, r10, r11)
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.f23156e = r9
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.f23157f = r9
            android.content.Context r9 = r8.getContext()
            int r0 = v2.a.g.mtrl_checkbox_button_checked_unchecked
            androidx.vectordrawable.graphics.drawable.c r9 = androidx.vectordrawable.graphics.drawable.c.e(r9, r0)
            r8.f23174w = r9
            com.google.android.material.checkbox.MaterialCheckBox$a r9 = new com.google.android.material.checkbox.MaterialCheckBox$a
            r9.<init>()
            r8.f23175x = r9
            android.content.Context r9 = r8.getContext()
            android.graphics.drawable.Drawable r0 = androidx.core.widget.d.a(r8)
            r8.f23163l = r0
            android.content.res.ColorStateList r0 = r8.getSuperButtonTintList()
            r8.f23166o = r0
            r6 = 0
            r8.setSupportButtonTintList(r6)
            int[] r2 = v2.a.o.MaterialCheckBox
            r7 = 0
            int[] r5 = new int[r7]
            r0 = r9
            r1 = r10
            r3 = r11
            androidx.appcompat.widget.e1 r10 = com.google.android.material.internal.b0.l(r0, r1, r2, r3, r4, r5)
            int r11 = v2.a.o.MaterialCheckBox_buttonIcon
            android.graphics.drawable.Drawable r11 = r10.h(r11)
            r8.f23164m = r11
            android.graphics.drawable.Drawable r11 = r8.f23163l
            r0 = 1
            if (r11 == 0) goto L_0x007c
            boolean r11 = com.google.android.material.internal.b0.h(r9)
            if (r11 == 0) goto L_0x007c
            boolean r11 = r8.j(r10)
            if (r11 == 0) goto L_0x007c
            super.setButtonDrawable((android.graphics.drawable.Drawable) r6)
            int r11 = v2.a.g.mtrl_checkbox_button
            android.graphics.drawable.Drawable r11 = e.a.b(r9, r11)
            r8.f23163l = r11
            r8.f23165n = r0
            android.graphics.drawable.Drawable r11 = r8.f23164m
            if (r11 != 0) goto L_0x007c
            int r11 = v2.a.g.mtrl_checkbox_button_icon
            android.graphics.drawable.Drawable r11 = e.a.b(r9, r11)
            r8.f23164m = r11
        L_0x007c:
            int r11 = v2.a.o.MaterialCheckBox_buttonIconTint
            android.content.res.ColorStateList r9 = com.google.android.material.resources.c.b(r9, r10, r11)
            r8.f23167p = r9
            int r9 = v2.a.o.MaterialCheckBox_buttonIconTintMode
            r11 = -1
            int r9 = r10.o(r9, r11)
            android.graphics.PorterDuff$Mode r11 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r9 = com.google.android.material.internal.j0.r(r9, r11)
            r8.f23168q = r9
            int r9 = v2.a.o.MaterialCheckBox_useMaterialThemeColors
            boolean r9 = r10.a(r9, r7)
            r8.f23159h = r9
            int r9 = v2.a.o.MaterialCheckBox_centerIfNoTextEnabled
            boolean r9 = r10.a(r9, r0)
            r8.f23160i = r9
            int r9 = v2.a.o.MaterialCheckBox_errorShown
            boolean r9 = r10.a(r9, r7)
            r8.f23161j = r9
            int r9 = v2.a.o.MaterialCheckBox_errorAccessibilityLabel
            java.lang.CharSequence r9 = r10.x(r9)
            r8.f23162k = r9
            int r9 = v2.a.o.MaterialCheckBox_checkedState
            boolean r11 = r10.C(r9)
            if (r11 == 0) goto L_0x00c2
            int r9 = r10.o(r9, r7)
            r8.setCheckedState(r9)
        L_0x00c2:
            r10.I()
            r8.o()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.checkbox.MaterialCheckBox.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @NonNull
    private String getButtonStateDescription() {
        Resources resources;
        int i10;
        int i11 = this.f23169r;
        if (i11 == 1) {
            resources = getResources();
            i10 = a.m.mtrl_checkbox_state_description_checked;
        } else if (i11 == 0) {
            resources = getResources();
            i10 = a.m.mtrl_checkbox_state_description_unchecked;
        } else {
            resources = getResources();
            i10 = a.m.mtrl_checkbox_state_description_indeterminate;
        }
        return resources.getString(i10);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f23158g == null) {
            int[][] iArr = E;
            int[] iArr2 = new int[iArr.length];
            int d10 = n.d(this, a.c.colorControlActivated);
            int d11 = n.d(this, a.c.colorError);
            int d12 = n.d(this, a.c.colorSurface);
            int d13 = n.d(this, a.c.colorOnSurface);
            iArr2[0] = n.o(d12, d11, 1.0f);
            iArr2[1] = n.o(d12, d10, 1.0f);
            iArr2[2] = n.o(d12, d13, 0.54f);
            iArr2[3] = n.o(d12, d13, 0.38f);
            iArr2[4] = n.o(d12, d13, 0.38f);
            this.f23158g = new ColorStateList(iArr, iArr2);
        }
        return this.f23158g;
    }

    @Nullable
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f23166o;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private boolean j(e1 e1Var) {
        return e1Var.u(a.o.MaterialCheckBox_android_button, 0) == F && e1Var.u(a.o.MaterialCheckBox_buttonCompat, 0) == 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.f23164m.jumpToCurrentState();
    }

    private void o() {
        this.f23163l = y2.a.c(this.f23163l, this.f23166o, androidx.core.widget.d.c(this));
        this.f23164m = y2.a.c(this.f23164m, this.f23167p, this.f23168q);
        s();
        t();
        super.setButtonDrawable(y2.a.a(this.f23163l, this.f23164m));
        refreshDrawableState();
    }

    private void r() {
        if (Build.VERSION.SDK_INT >= 30 && this.f23172u == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    private void s() {
        androidx.vectordrawable.graphics.drawable.c cVar;
        if (this.f23165n) {
            androidx.vectordrawable.graphics.drawable.c cVar2 = this.f23174w;
            if (cVar2 != null) {
                cVar2.d(this.f23175x);
                this.f23174w.b(this.f23175x);
            }
            Drawable drawable = this.f23163l;
            if ((drawable instanceof AnimatedStateListDrawable) && (cVar = this.f23174w) != null) {
                int i10 = a.h.checked;
                int i11 = a.h.unchecked;
                ((AnimatedStateListDrawable) drawable).addTransition(i10, i11, cVar, false);
                ((AnimatedStateListDrawable) this.f23163l).addTransition(a.h.indeterminate, i11, this.f23174w, false);
            }
        }
    }

    private void t() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f23163l;
        if (!(drawable == null || (colorStateList2 = this.f23166o) == null)) {
            d.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f23164m;
        if (drawable2 != null && (colorStateList = this.f23167p) != null) {
            d.o(drawable2, colorStateList);
        }
    }

    private void u() {
    }

    public void f(@NonNull b bVar) {
        this.f23157f.add(bVar);
    }

    public void g(@NonNull c cVar) {
        this.f23156e.add(cVar);
    }

    @Nullable
    public Drawable getButtonDrawable() {
        return this.f23163l;
    }

    @Nullable
    public Drawable getButtonIconDrawable() {
        return this.f23164m;
    }

    @Nullable
    public ColorStateList getButtonIconTintList() {
        return this.f23167p;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f23168q;
    }

    @Nullable
    public ColorStateList getButtonTintList() {
        return this.f23166o;
    }

    public int getCheckedState() {
        return this.f23169r;
    }

    @Nullable
    public CharSequence getErrorAccessibilityLabel() {
        return this.f23162k;
    }

    public void h() {
        this.f23157f.clear();
    }

    public void i() {
        this.f23156e.clear();
    }

    public boolean isChecked() {
        return this.f23169r == 1;
    }

    public boolean k() {
        return this.f23160i;
    }

    public boolean l() {
        return this.f23161j;
    }

    public boolean m() {
        return this.f23159h;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f23159h && this.f23166o == null && this.f23167p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    /* access modifiers changed from: protected */
    public int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, C);
        }
        if (l()) {
            View.mergeDrawableStates(onCreateDrawableState, D);
        }
        this.f23170s = y2.a.e(onCreateDrawableState);
        u();
        return onCreateDrawableState;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Drawable a10;
        if (!this.f23160i || !TextUtils.isEmpty(getText()) || (a10 = androidx.core.widget.d.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - a10.getIntrinsicWidth()) / 2) * (j0.q(this) ? -1 : 1);
        int save = canvas.save();
        canvas.translate((float) width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = a10.getBounds();
            d.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    public void onInitializeAccessibilityNodeInfo(@Nullable AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && l()) {
            accessibilityNodeInfo.setText(accessibilityNodeInfo.getText() + ", " + this.f23162k);
        }
    }

    public void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.f23176a);
    }

    @Nullable
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f23176a = getCheckedState();
        return savedState;
    }

    public void p(@NonNull b bVar) {
        this.f23157f.remove(bVar);
    }

    public void q(@NonNull c cVar) {
        this.f23156e.remove(cVar);
    }

    public void setButtonDrawable(@DrawableRes int i10) {
        setButtonDrawable(e.a.b(getContext(), i10));
    }

    public void setButtonDrawable(@Nullable Drawable drawable) {
        this.f23163l = drawable;
        this.f23165n = false;
        o();
    }

    public void setButtonIconDrawable(@Nullable Drawable drawable) {
        this.f23164m = drawable;
        o();
    }

    public void setButtonIconDrawableResource(@DrawableRes int i10) {
        setButtonIconDrawable(e.a.b(getContext(), i10));
    }

    public void setButtonIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.f23167p != colorStateList) {
            this.f23167p = colorStateList;
            o();
        }
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f23168q != mode) {
            this.f23168q = mode;
            o();
        }
    }

    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        if (this.f23166o != colorStateList) {
            this.f23166o = colorStateList;
            o();
        }
    }

    public void setButtonTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        o();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f23160i = z10;
    }

    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f23169r != i10) {
            this.f23169r = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            r();
            if (!this.f23171t) {
                this.f23171t = true;
                LinkedHashSet<b> linkedHashSet = this.f23157f;
                if (linkedHashSet != null) {
                    Iterator<b> it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        it2.next().a(this, this.f23169r);
                    }
                }
                if (!(this.f23169r == 2 || (onCheckedChangeListener = this.f23173v) == null)) {
                    onCheckedChangeListener.onCheckedChanged(this, isChecked());
                }
                if (Build.VERSION.SDK_INT >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                    autofillManager.notifyValueChanged(this);
                }
                this.f23171t = false;
            }
        }
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        u();
    }

    public void setErrorAccessibilityLabel(@Nullable CharSequence charSequence) {
        this.f23162k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(@StringRes int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f23161j != z10) {
            this.f23161j = z10;
            refreshDrawableState();
            Iterator<c> it2 = this.f23156e.iterator();
            while (it2.hasNext()) {
                it2.next().a(this, this.f23161j);
            }
        }
    }

    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f23173v = onCheckedChangeListener;
    }

    @RequiresApi(30)
    public void setStateDescription(@Nullable CharSequence charSequence) {
        this.f23172u = charSequence;
        if (charSequence == null) {
            r();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f23159h = z10;
        androidx.core.widget.d.d(this, z10 ? getMaterialThemeColorsTintList() : null);
    }

    public void toggle() {
        setChecked(!isChecked());
    }
}
