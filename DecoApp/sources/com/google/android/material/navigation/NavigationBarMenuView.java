package com.google.android.material.navigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.core.util.q;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.transition.k0;
import androidx.transition.m0;
import com.google.android.material.animation.b;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.z;
import com.google.android.material.shape.MaterialShapeDrawable;
import d.a;
import java.util.HashSet;
import sb.c;
import sb.d;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class NavigationBarMenuView extends ViewGroup implements n {
    private static final int D = 5;
    private static final int E = -1;
    private static final int[] F = {16842912};
    private static final int[] G = {-16842910};
    private ColorStateList A;
    /* access modifiers changed from: private */
    public NavigationBarPresenter B;
    /* access modifiers changed from: private */
    public f C;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final m0 f24236a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final View.OnClickListener f24237b;

    /* renamed from: c  reason: collision with root package name */
    private final q.a<NavigationBarItemView> f24238c = new q.c(5);
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final SparseArray<View.OnTouchListener> f24239d = new SparseArray<>(5);

    /* renamed from: e  reason: collision with root package name */
    private int f24240e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private NavigationBarItemView[] f24241f;

    /* renamed from: g  reason: collision with root package name */
    private int f24242g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f24243h = 0;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private ColorStateList f24244i;
    @Dimension

    /* renamed from: j  reason: collision with root package name */
    private int f24245j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f24246k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private final ColorStateList f24247l = e(16842808);
    @StyleRes

    /* renamed from: m  reason: collision with root package name */
    private int f24248m;
    @StyleRes

    /* renamed from: n  reason: collision with root package name */
    private int f24249n;

    /* renamed from: o  reason: collision with root package name */
    private Drawable f24250o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f24251p;

    /* renamed from: q  reason: collision with root package name */
    private int f24252q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    private final SparseArray<BadgeDrawable> f24253r = new SparseArray<>(5);

    /* renamed from: s  reason: collision with root package name */
    private int f24254s = -1;

    /* renamed from: t  reason: collision with root package name */
    private int f24255t = -1;

    /* renamed from: u  reason: collision with root package name */
    private boolean f24256u;

    /* renamed from: v  reason: collision with root package name */
    private int f24257v;

    /* renamed from: w  reason: collision with root package name */
    private int f24258w;

    /* renamed from: x  reason: collision with root package name */
    private int f24259x;

    /* renamed from: y  reason: collision with root package name */
    private com.google.android.material.shape.n f24260y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f24261z = false;

    class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private c f24263b;

        a() {
        }

        public void onClick(View view) {
            if (this.f24263b == null) {
                this.f24263b = new c();
            }
            if (!this.f24263b.b(d.b("com/google/android/material/navigation/NavigationBarMenuView$1", "onClick", new Object[]{view}))) {
                i itemData = ((NavigationBarItemView) view).getItemData();
                if (!NavigationBarMenuView.this.C.P(itemData, NavigationBarMenuView.this.B, 0)) {
                    itemData.setChecked(true);
                }
            }
        }
    }

    public NavigationBarMenuView(@NonNull Context context) {
        super(context);
        if (isInEditMode()) {
            this.f24236a = null;
        } else {
            androidx.transition.c cVar = new androidx.transition.c();
            this.f24236a = cVar;
            cVar.W0(0);
            cVar.u0((long) c3.a.f(getContext(), a.c.motionDurationMedium4, getResources().getInteger(a.i.material_motion_duration_long_1)));
            cVar.w0(c3.a.g(getContext(), a.c.motionEasingStandard, b.f22512b));
            cVar.J0(new z());
        }
        this.f24237b = new a();
        ViewCompat.R1(this, 1);
    }

    @Nullable
    private Drawable f() {
        if (this.f24260y == null || this.A == null) {
            return null;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f24260y);
        materialShapeDrawable.o0(this.A);
        return materialShapeDrawable;
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView acquire = this.f24238c.acquire();
        return acquire == null ? g(getContext()) : acquire;
    }

    private boolean m(int i10) {
        return i10 != -1;
    }

    private void o() {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.C.size(); i10++) {
            hashSet.add(Integer.valueOf(this.C.getItem(i10).getItemId()));
        }
        for (int i11 = 0; i11 < this.f24253r.size(); i11++) {
            int keyAt = this.f24253r.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                this.f24253r.delete(keyAt);
            }
        }
    }

    private void s(int i10) {
        if (!m(i10)) {
            throw new IllegalArgumentException(i10 + " is not a valid view id");
        }
    }

    private void setBadgeIfNeeded(@NonNull NavigationBarItemView navigationBarItemView) {
        BadgeDrawable badgeDrawable;
        int id2 = navigationBarItemView.getId();
        if (m(id2) && (badgeDrawable = this.f24253r.get(id2)) != null) {
            navigationBarItemView.setBadge(badgeDrawable);
        }
    }

    public void a(@NonNull f fVar) {
        this.C = fVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void d() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.f24238c.a(navigationBarItemView);
                    navigationBarItemView.i();
                }
            }
        }
        if (this.C.size() == 0) {
            this.f24242g = 0;
            this.f24243h = 0;
            this.f24241f = null;
            return;
        }
        o();
        this.f24241f = new NavigationBarItemView[this.C.size()];
        boolean l10 = l(this.f24240e, this.C.H().size());
        for (int i10 = 0; i10 < this.C.size(); i10++) {
            this.B.n(true);
            this.C.getItem(i10).setCheckable(true);
            this.B.n(false);
            NavigationBarItemView newItem = getNewItem();
            this.f24241f[i10] = newItem;
            newItem.setIconTintList(this.f24244i);
            newItem.setIconSize(this.f24245j);
            newItem.setTextColor(this.f24247l);
            newItem.setTextAppearanceInactive(this.f24248m);
            newItem.setTextAppearanceActive(this.f24249n);
            newItem.setTextColor(this.f24246k);
            int i11 = this.f24254s;
            if (i11 != -1) {
                newItem.setItemPaddingTop(i11);
            }
            int i12 = this.f24255t;
            if (i12 != -1) {
                newItem.setItemPaddingBottom(i12);
            }
            newItem.setActiveIndicatorWidth(this.f24257v);
            newItem.setActiveIndicatorHeight(this.f24258w);
            newItem.setActiveIndicatorMarginHorizontal(this.f24259x);
            newItem.setActiveIndicatorDrawable(f());
            newItem.setActiveIndicatorResizeable(this.f24261z);
            newItem.setActiveIndicatorEnabled(this.f24256u);
            Drawable drawable = this.f24250o;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f24252q);
            }
            newItem.setItemRippleColor(this.f24251p);
            newItem.setShifting(l10);
            newItem.setLabelVisibilityMode(this.f24240e);
            i iVar = (i) this.C.getItem(i10);
            newItem.d(iVar, 0);
            newItem.setItemPosition(i10);
            int itemId = iVar.getItemId();
            newItem.setOnTouchListener(this.f24239d.get(itemId));
            newItem.setOnClickListener(this.f24237b);
            int i13 = this.f24242g;
            if (i13 != 0 && itemId == i13) {
                this.f24243h = i10;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int min = Math.min(this.C.size() - 1, this.f24243h);
        this.f24243h = min;
        this.C.getItem(min).setChecked(true);
    }

    @Nullable
    public ColorStateList e(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList a10 = e.a.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(a.b.colorPrimary, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = a10.getDefaultColor();
        int[] iArr = G;
        return new ColorStateList(new int[][]{iArr, F, ViewGroup.EMPTY_STATE_SET}, new int[]{a10.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract NavigationBarItemView g(@NonNull Context context);

    /* access modifiers changed from: package-private */
    public SparseArray<BadgeDrawable> getBadgeDrawables() {
        return this.f24253r;
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.f24244i;
    }

    @Nullable
    public ColorStateList getItemActiveIndicatorColor() {
        return this.A;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f24256u;
    }

    @Px
    public int getItemActiveIndicatorHeight() {
        return this.f24258w;
    }

    @Px
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f24259x;
    }

    @Nullable
    public com.google.android.material.shape.n getItemActiveIndicatorShapeAppearance() {
        return this.f24260y;
    }

    @Px
    public int getItemActiveIndicatorWidth() {
        return this.f24257v;
    }

    @Nullable
    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        return (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) ? this.f24250o : navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f24252q;
    }

    @Dimension
    public int getItemIconSize() {
        return this.f24245j;
    }

    @Px
    public int getItemPaddingBottom() {
        return this.f24255t;
    }

    @Px
    public int getItemPaddingTop() {
        return this.f24254s;
    }

    @Nullable
    public ColorStateList getItemRippleColor() {
        return this.f24251p;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f24249n;
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f24248m;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f24246k;
    }

    public int getLabelVisibilityMode() {
        return this.f24240e;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public f getMenu() {
        return this.C;
    }

    public int getSelectedItemId() {
        return this.f24242g;
    }

    /* access modifiers changed from: protected */
    public int getSelectedItemPosition() {
        return this.f24243h;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Nullable
    public NavigationBarItemView h(int i10) {
        s(i10);
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr == null) {
            return null;
        }
        for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
            if (navigationBarItemView.getId() == i10) {
                return navigationBarItemView;
            }
        }
        return null;
    }

    @Nullable
    public BadgeDrawable i(int i10) {
        return this.f24253r.get(i10);
    }

    /* access modifiers changed from: package-private */
    public BadgeDrawable j(int i10) {
        s(i10);
        BadgeDrawable badgeDrawable = this.f24253r.get(i10);
        if (badgeDrawable == null) {
            badgeDrawable = BadgeDrawable.d(getContext());
            this.f24253r.put(i10, badgeDrawable);
        }
        NavigationBarItemView h10 = h(i10);
        if (h10 != null) {
            h10.setBadge(badgeDrawable);
        }
        return badgeDrawable;
    }

    /* access modifiers changed from: protected */
    public boolean k() {
        return this.f24261z;
    }

    /* access modifiers changed from: protected */
    public boolean l(int i10, int i11) {
        if (i10 == -1) {
            if (i11 > 3) {
                return true;
            }
        } else if (i10 == 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void n(int i10) {
        s(i10);
        BadgeDrawable badgeDrawable = this.f24253r.get(i10);
        NavigationBarItemView h10 = h(i10);
        if (h10 != null) {
            h10.q();
        }
        if (badgeDrawable != null) {
            this.f24253r.remove(i10);
        }
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        f0.c2(accessibilityNodeInfo).b1(f0.c.f(1, this.C.H().size(), false, 1));
    }

    /* access modifiers changed from: package-private */
    public void p(SparseArray<BadgeDrawable> sparseArray) {
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int keyAt = sparseArray.keyAt(i10);
            if (this.f24253r.indexOfKey(keyAt) < 0) {
                this.f24253r.append(keyAt, sparseArray.get(keyAt));
            }
        }
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setBadge(this.f24253r.get(navigationBarItemView.getId()));
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void q(int i10) {
        int size = this.C.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = this.C.getItem(i11);
            if (i10 == item.getItemId()) {
                this.f24242g = i10;
                this.f24243h = i11;
                item.setChecked(true);
                return;
            }
        }
    }

    public void r() {
        m0 m0Var;
        f fVar = this.C;
        if (fVar != null && this.f24241f != null) {
            int size = fVar.size();
            if (size != this.f24241f.length) {
                d();
                return;
            }
            int i10 = this.f24242g;
            for (int i11 = 0; i11 < size; i11++) {
                MenuItem item = this.C.getItem(i11);
                if (item.isChecked()) {
                    this.f24242g = item.getItemId();
                    this.f24243h = i11;
                }
            }
            if (!(i10 == this.f24242g || (m0Var = this.f24236a) == null)) {
                k0.b(this, m0Var);
            }
            boolean l10 = l(this.f24240e, this.C.H().size());
            for (int i12 = 0; i12 < size; i12++) {
                this.B.n(true);
                this.f24241f[i12].setLabelVisibilityMode(this.f24240e);
                this.f24241f[i12].setShifting(l10);
                this.f24241f[i12].d((i) this.C.getItem(i12), 0);
                this.B.n(false);
            }
        }
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f24244i = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView iconTintList : navigationBarItemViewArr) {
                iconTintList.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(@Nullable ColorStateList colorStateList) {
        this.A = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView activeIndicatorDrawable : navigationBarItemViewArr) {
                activeIndicatorDrawable.setActiveIndicatorDrawable(f());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f24256u = z10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView activeIndicatorEnabled : navigationBarItemViewArr) {
                activeIndicatorEnabled.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(@Px int i10) {
        this.f24258w = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView activeIndicatorHeight : navigationBarItemViewArr) {
                activeIndicatorHeight.setActiveIndicatorHeight(i10);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(@Px int i10) {
        this.f24259x = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView activeIndicatorMarginHorizontal : navigationBarItemViewArr) {
                activeIndicatorMarginHorizontal.setActiveIndicatorMarginHorizontal(i10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void setItemActiveIndicatorResizeable(boolean z10) {
        this.f24261z = z10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView activeIndicatorResizeable : navigationBarItemViewArr) {
                activeIndicatorResizeable.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(@Nullable com.google.android.material.shape.n nVar) {
        this.f24260y = nVar;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView activeIndicatorDrawable : navigationBarItemViewArr) {
                activeIndicatorDrawable.setActiveIndicatorDrawable(f());
            }
        }
    }

    public void setItemActiveIndicatorWidth(@Px int i10) {
        this.f24257v = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView activeIndicatorWidth : navigationBarItemViewArr) {
                activeIndicatorWidth.setActiveIndicatorWidth(i10);
            }
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f24250o = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView itemBackground : navigationBarItemViewArr) {
                itemBackground.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.f24252q = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView itemBackground : navigationBarItemViewArr) {
                itemBackground.setItemBackground(i10);
            }
        }
    }

    public void setItemIconSize(@Dimension int i10) {
        this.f24245j = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView iconSize : navigationBarItemViewArr) {
                iconSize.setIconSize(i10);
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setItemOnTouchListener(int i10, @Nullable View.OnTouchListener onTouchListener) {
        SparseArray<View.OnTouchListener> sparseArray = this.f24239d;
        if (onTouchListener == null) {
            sparseArray.remove(i10);
        } else {
            sparseArray.put(i10, onTouchListener);
        }
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView.getItemData().getItemId() == i10) {
                    navigationBarItemView.setOnTouchListener(onTouchListener);
                }
            }
        }
    }

    public void setItemPaddingBottom(@Px int i10) {
        this.f24255t = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView itemPaddingBottom : navigationBarItemViewArr) {
                itemPaddingBottom.setItemPaddingBottom(i10);
            }
        }
    }

    public void setItemPaddingTop(@Px int i10) {
        this.f24254s = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView itemPaddingTop : navigationBarItemViewArr) {
                itemPaddingTop.setItemPaddingTop(i10);
            }
        }
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.f24251p = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView itemRippleColor : navigationBarItemViewArr) {
                itemRippleColor.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(@StyleRes int i10) {
        this.f24249n = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i10);
                ColorStateList colorStateList = this.f24246k;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(@StyleRes int i10) {
        this.f24248m = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i10);
                ColorStateList colorStateList = this.f24246k;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f24246k = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f24241f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView textColor : navigationBarItemViewArr) {
                textColor.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.f24240e = i10;
    }

    public void setPresenter(@NonNull NavigationBarPresenter navigationBarPresenter) {
        this.B = navigationBarPresenter;
    }
}
