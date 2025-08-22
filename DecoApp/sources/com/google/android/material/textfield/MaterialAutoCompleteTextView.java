package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.ArrayRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import com.google.android.material.color.n;
import com.google.android.material.internal.b0;
import com.google.android.material.internal.k;
import com.google.android.material.resources.c;
import v2.a;

public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* renamed from: l  reason: collision with root package name */
    private static final int f25146l = 15;
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ListPopupWindow f25147e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final AccessibilityManager f25148f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final Rect f25149g;
    @LayoutRes

    /* renamed from: h  reason: collision with root package name */
    private final int f25150h;

    /* renamed from: i  reason: collision with root package name */
    private final float f25151i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f25152j;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    public ColorStateList f25153k;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            MaterialAutoCompleteTextView.this.k(i10 < 0 ? materialAutoCompleteTextView.f25147e.B() : materialAutoCompleteTextView.getAdapter().getItem(i10));
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = MaterialAutoCompleteTextView.this.f25147e.E();
                    i10 = MaterialAutoCompleteTextView.this.f25147e.D();
                    j10 = MaterialAutoCompleteTextView.this.f25147e.C();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f25147e.p(), view, i10, j10);
            }
            MaterialAutoCompleteTextView.this.f25147e.dismiss();
        }
    }

    private class b<T> extends ArrayAdapter<String> {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private ColorStateList f25155a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private ColorStateList f25156b;

        b(@NonNull Context context, int i10, @NonNull String[] strArr) {
            super(context, i10, strArr);
            f();
        }

        @Nullable
        private ColorStateList a() {
            if (!c() || !d()) {
                return null;
            }
            int[] iArr = {16843623, -16842919};
            int[] iArr2 = {16842913, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{n.n(MaterialAutoCompleteTextView.this.f25152j, MaterialAutoCompleteTextView.this.f25153k.getColorForState(iArr2, 0)), n.n(MaterialAutoCompleteTextView.this.f25152j, MaterialAutoCompleteTextView.this.f25153k.getColorForState(iArr, 0)), MaterialAutoCompleteTextView.this.f25152j});
        }

        @Nullable
        private Drawable b() {
            if (!c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(MaterialAutoCompleteTextView.this.f25152j);
            if (this.f25156b == null) {
                return colorDrawable;
            }
            d.o(colorDrawable, this.f25155a);
            return new RippleDrawable(this.f25156b, colorDrawable, (Drawable) null);
        }

        private boolean c() {
            return MaterialAutoCompleteTextView.this.f25152j != 0;
        }

        private boolean d() {
            return MaterialAutoCompleteTextView.this.f25153k != null;
        }

        private ColorStateList e() {
            if (!d()) {
                return null;
            }
            int[] iArr = {16842919};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{MaterialAutoCompleteTextView.this.f25153k.getColorForState(iArr, 0), 0});
        }

        /* access modifiers changed from: package-private */
        public void f() {
            this.f25156b = e();
            this.f25155a = a();
        }

        public View getView(int i10, @Nullable View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                ViewCompat.I1(textView, MaterialAutoCompleteTextView.this.getText().toString().contentEquals(textView.getText()) ? b() : null);
            }
            return view2;
        }
    }

    public MaterialAutoCompleteTextView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialAutoCompleteTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.autoCompleteTextViewStyle);
    }

    public MaterialAutoCompleteTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(d3.a.c(context, attributeSet, i10, 0), attributeSet, i10);
        this.f25149g = new Rect();
        Context context2 = getContext();
        TypedArray k10 = b0.k(context2, attributeSet, a.o.MaterialAutoCompleteTextView, i10, a.n.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        int i11 = a.o.MaterialAutoCompleteTextView_android_inputType;
        if (k10.hasValue(i11) && k10.getInt(i11, 0) == 0) {
            setKeyListener((KeyListener) null);
        }
        this.f25150h = k10.getResourceId(a.o.MaterialAutoCompleteTextView_simpleItemLayout, a.k.mtrl_auto_complete_simple_item);
        this.f25151i = (float) k10.getDimensionPixelOffset(a.o.MaterialAutoCompleteTextView_android_popupElevation, a.f.mtrl_exposed_dropdown_menu_popup_elevation);
        this.f25152j = k10.getColor(a.o.MaterialAutoCompleteTextView_simpleItemSelectedColor, 0);
        this.f25153k = c.a(context2, k10, a.o.MaterialAutoCompleteTextView_simpleItemSelectedRippleColor);
        this.f25148f = (AccessibilityManager) context2.getSystemService("accessibility");
        ListPopupWindow listPopupWindow = new ListPopupWindow(context2);
        this.f25147e = listPopupWindow;
        listPopupWindow.c0(true);
        listPopupWindow.R(this);
        listPopupWindow.Z(2);
        listPopupWindow.n(getAdapter());
        listPopupWindow.e0(new a());
        int i12 = a.o.MaterialAutoCompleteTextView_simpleItems;
        if (k10.hasValue(i12)) {
            setSimpleItems(k10.getResourceId(i12, 0));
        }
        k10.recycle();
    }

    @Nullable
    private TextInputLayout g() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean h() {
        AccessibilityManager accessibilityManager = this.f25148f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    private int i() {
        ListAdapter adapter = getAdapter();
        TextInputLayout g10 = g();
        int i10 = 0;
        if (adapter == null || g10 == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int min = Math.min(adapter.getCount(), Math.max(0, this.f25147e.D()) + 15);
        View view = null;
        int i11 = 0;
        for (int max = Math.max(0, min - 15); max < min; max++) {
            int itemViewType = adapter.getItemViewType(max);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(max, view, g10);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i11 = Math.max(i11, view.getMeasuredWidth());
        }
        Drawable g11 = this.f25147e.g();
        if (g11 != null) {
            g11.getPadding(this.f25149g);
            Rect rect = this.f25149g;
            i11 += rect.left + rect.right;
        }
        return i11 + g10.getEndIconView().getMeasuredWidth();
    }

    private void j() {
        TextInputLayout g10 = g();
        if (g10 != null) {
            g10.updateEditTextBoxBackgroundIfNeeded();
        }
    }

    /* access modifiers changed from: private */
    public <T extends ListAdapter & Filterable> void k(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    public void dismissDropDown() {
        if (h()) {
            this.f25147e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    @Nullable
    public CharSequence getHint() {
        TextInputLayout g10 = g();
        return (g10 == null || !g10.isProvidingHint()) ? super.getHint() : g10.getHint();
    }

    public float getPopupElevation() {
        return this.f25151i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f25152j;
    }

    @Nullable
    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f25153k;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout g10 = g();
        if (g10 != null && g10.isProvidingHint() && super.getHint() == null && k.c()) {
            setHint("");
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25147e.dismiss();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), i()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    public void onWindowFocusChanged(boolean z10) {
        if (!h()) {
            super.onWindowFocusChanged(z10);
        }
    }

    public <T extends ListAdapter & Filterable> void setAdapter(@Nullable T t10) {
        super.setAdapter(t10);
        this.f25147e.n(getAdapter());
    }

    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        ListPopupWindow listPopupWindow = this.f25147e;
        if (listPopupWindow != null) {
            listPopupWindow.b(drawable);
        }
    }

    public void setOnItemSelectedListener(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f25147e.f0(getOnItemSelectedListener());
    }

    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        j();
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f25152j = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItemSelectedRippleColor(@Nullable ColorStateList colorStateList) {
        this.f25153k = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItems(@ArrayRes int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new b(getContext(), this.f25150h, strArr));
    }

    public void showDropDown() {
        if (h()) {
            this.f25147e.a();
        } else {
            super.showDropDown();
        }
    }
}
