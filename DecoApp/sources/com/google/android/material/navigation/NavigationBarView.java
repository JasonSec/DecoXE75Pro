package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.h;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.e1;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.b0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.j;
import com.google.android.material.shape.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import v2.a;

public abstract class NavigationBarView extends FrameLayout {

    /* renamed from: g  reason: collision with root package name */
    public static final int f24270g = -1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f24271h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final int f24272i = 1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f24273j = 2;

    /* renamed from: k  reason: collision with root package name */
    private static final int f24274k = 1;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final a f24275a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final NavigationBarMenuView f24276b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final NavigationBarPresenter f24277c;

    /* renamed from: d  reason: collision with root package name */
    private MenuInflater f24278d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public c f24279e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public b f24280f;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface LabelVisibility {
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        Bundle f24281c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Nullable
            /* renamed from: a */
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @NonNull
            /* renamed from: b */
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @NonNull
            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            c(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void c(@NonNull Parcel parcel, ClassLoader classLoader) {
            this.f24281c = parcel.readBundle(classLoader);
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f24281c);
        }
    }

    class a implements f.a {
        a() {
        }

        public boolean a(f fVar, @NonNull MenuItem menuItem) {
            if (NavigationBarView.this.f24280f == null || menuItem.getItemId() != NavigationBarView.this.getSelectedItemId()) {
                return NavigationBarView.this.f24279e != null && !NavigationBarView.this.f24279e.a(menuItem);
            }
            NavigationBarView.this.f24280f.a(menuItem);
            return true;
        }

        public void b(f fVar) {
        }
    }

    public interface b {
        void a(@NonNull MenuItem menuItem);
    }

    public interface c {
        boolean a(@NonNull MenuItem menuItem);
    }

    public NavigationBarView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        super(d3.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        NavigationBarPresenter navigationBarPresenter = new NavigationBarPresenter();
        this.f24277c = navigationBarPresenter;
        Context context2 = getContext();
        int[] iArr = a.o.NavigationBarView;
        int i12 = a.o.NavigationBarView_itemTextAppearanceInactive;
        int i13 = a.o.NavigationBarView_itemTextAppearanceActive;
        e1 l10 = b0.l(context2, attributeSet, iArr, i10, i11, i12, i13);
        a aVar = new a(context2, getClass(), getMaxItemCount());
        this.f24275a = aVar;
        NavigationBarMenuView d10 = d(context2);
        this.f24276b = d10;
        navigationBarPresenter.m(d10);
        navigationBarPresenter.a(1);
        d10.setPresenter(navigationBarPresenter);
        aVar.b(navigationBarPresenter);
        navigationBarPresenter.l(getContext(), aVar);
        int i14 = a.o.NavigationBarView_itemIconTint;
        d10.setIconTintList(l10.C(i14) ? l10.d(i14) : d10.e(16842808));
        setItemIconSize(l10.g(a.o.NavigationBarView_itemIconSize, getResources().getDimensionPixelSize(a.f.mtrl_navigation_bar_item_default_icon_size)));
        if (l10.C(i12)) {
            setItemTextAppearanceInactive(l10.u(i12, 0));
        }
        if (l10.C(i13)) {
            setItemTextAppearanceActive(l10.u(i13, 0));
        }
        int i15 = a.o.NavigationBarView_itemTextColor;
        if (l10.C(i15)) {
            setItemTextColor(l10.d(i15));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            ViewCompat.I1(this, c(context2));
        }
        int i16 = a.o.NavigationBarView_itemPaddingTop;
        if (l10.C(i16)) {
            setItemPaddingTop(l10.g(i16, 0));
        }
        int i17 = a.o.NavigationBarView_itemPaddingBottom;
        if (l10.C(i17)) {
            setItemPaddingBottom(l10.g(i17, 0));
        }
        int i18 = a.o.NavigationBarView_elevation;
        if (l10.C(i18)) {
            setElevation((float) l10.g(i18, 0));
        }
        d.o(getBackground().mutate(), com.google.android.material.resources.c.b(context2, l10, a.o.NavigationBarView_backgroundTint));
        setLabelVisibilityMode(l10.p(a.o.NavigationBarView_labelVisibilityMode, -1));
        int u10 = l10.u(a.o.NavigationBarView_itemBackground, 0);
        if (u10 != 0) {
            d10.setItemBackgroundRes(u10);
        } else {
            setItemRippleColor(com.google.android.material.resources.c.b(context2, l10, a.o.NavigationBarView_itemRippleColor));
        }
        int u11 = l10.u(a.o.NavigationBarView_itemActiveIndicatorStyle, 0);
        if (u11 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(u11, a.o.NavigationBarActiveIndicator);
            setItemActiveIndicatorWidth(obtainStyledAttributes.getDimensionPixelSize(a.o.NavigationBarActiveIndicator_android_width, 0));
            setItemActiveIndicatorHeight(obtainStyledAttributes.getDimensionPixelSize(a.o.NavigationBarActiveIndicator_android_height, 0));
            setItemActiveIndicatorMarginHorizontal(obtainStyledAttributes.getDimensionPixelOffset(a.o.NavigationBarActiveIndicator_marginHorizontal, 0));
            setItemActiveIndicatorColor(com.google.android.material.resources.c.a(context2, obtainStyledAttributes, a.o.NavigationBarActiveIndicator_android_color));
            setItemActiveIndicatorShapeAppearance(n.b(context2, obtainStyledAttributes.getResourceId(a.o.NavigationBarActiveIndicator_shapeAppearance, 0), 0).m());
            obtainStyledAttributes.recycle();
        }
        int i19 = a.o.NavigationBarView_menu;
        if (l10.C(i19)) {
            g(l10.u(i19, 0));
        }
        l10.I();
        addView(d10);
        aVar.X(new a());
    }

    @NonNull
    private MaterialShapeDrawable c(Context context) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            materialShapeDrawable.o0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        materialShapeDrawable.Z(context);
        return materialShapeDrawable;
    }

    private MenuInflater getMenuInflater() {
        if (this.f24278d == null) {
            this.f24278d = new h(getContext());
        }
        return this.f24278d;
    }

    /* access modifiers changed from: protected */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public abstract NavigationBarMenuView d(@NonNull Context context);

    @Nullable
    public BadgeDrawable e(int i10) {
        return this.f24276b.i(i10);
    }

    @NonNull
    public BadgeDrawable f(int i10) {
        return this.f24276b.j(i10);
    }

    public void g(int i10) {
        this.f24277c.n(true);
        getMenuInflater().inflate(i10, this.f24275a);
        this.f24277c.n(false);
        this.f24277c.i(true);
    }

    @Nullable
    public ColorStateList getItemActiveIndicatorColor() {
        return this.f24276b.getItemActiveIndicatorColor();
    }

    @Px
    public int getItemActiveIndicatorHeight() {
        return this.f24276b.getItemActiveIndicatorHeight();
    }

    @Px
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f24276b.getItemActiveIndicatorMarginHorizontal();
    }

    @Nullable
    public n getItemActiveIndicatorShapeAppearance() {
        return this.f24276b.getItemActiveIndicatorShapeAppearance();
    }

    @Px
    public int getItemActiveIndicatorWidth() {
        return this.f24276b.getItemActiveIndicatorWidth();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f24276b.getItemBackground();
    }

    @Deprecated
    @DrawableRes
    public int getItemBackgroundResource() {
        return this.f24276b.getItemBackgroundRes();
    }

    @Dimension
    public int getItemIconSize() {
        return this.f24276b.getItemIconSize();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f24276b.getIconTintList();
    }

    @Px
    public int getItemPaddingBottom() {
        return this.f24276b.getItemPaddingBottom();
    }

    @Px
    public int getItemPaddingTop() {
        return this.f24276b.getItemPaddingTop();
    }

    @Nullable
    public ColorStateList getItemRippleColor() {
        return this.f24276b.getItemRippleColor();
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f24276b.getItemTextAppearanceActive();
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f24276b.getItemTextAppearanceInactive();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f24276b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f24276b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    @NonNull
    public Menu getMenu() {
        return this.f24275a;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public androidx.appcompat.view.menu.n getMenuView() {
        return this.f24276b;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public NavigationBarPresenter getPresenter() {
        return this.f24277c;
    }

    @IdRes
    public int getSelectedItemId() {
        return this.f24276b.getSelectedItemId();
    }

    public boolean h() {
        return this.f24276b.getItemActiveIndicatorEnabled();
    }

    public void i(int i10) {
        this.f24276b.n(i10);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.e(this);
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        this.f24275a.U(savedState.f24281c);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f24281c = bundle;
        this.f24275a.W(bundle);
        return savedState;
    }

    public void setElevation(float f10) {
        super.setElevation(f10);
        j.d(this, f10);
    }

    public void setItemActiveIndicatorColor(@Nullable ColorStateList colorStateList) {
        this.f24276b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f24276b.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(@Px int i10) {
        this.f24276b.setItemActiveIndicatorHeight(i10);
    }

    public void setItemActiveIndicatorMarginHorizontal(@Px int i10) {
        this.f24276b.setItemActiveIndicatorMarginHorizontal(i10);
    }

    public void setItemActiveIndicatorShapeAppearance(@Nullable n nVar) {
        this.f24276b.setItemActiveIndicatorShapeAppearance(nVar);
    }

    public void setItemActiveIndicatorWidth(@Px int i10) {
        this.f24276b.setItemActiveIndicatorWidth(i10);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f24276b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i10) {
        this.f24276b.setItemBackgroundRes(i10);
    }

    public void setItemIconSize(@Dimension int i10) {
        this.f24276b.setItemIconSize(i10);
    }

    public void setItemIconSizeRes(@DimenRes int i10) {
        setItemIconSize(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f24276b.setIconTintList(colorStateList);
    }

    public void setItemOnTouchListener(int i10, @Nullable View.OnTouchListener onTouchListener) {
        this.f24276b.setItemOnTouchListener(i10, onTouchListener);
    }

    public void setItemPaddingBottom(@Px int i10) {
        this.f24276b.setItemPaddingBottom(i10);
    }

    public void setItemPaddingTop(@Px int i10) {
        this.f24276b.setItemPaddingTop(i10);
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.f24276b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(@StyleRes int i10) {
        this.f24276b.setItemTextAppearanceActive(i10);
    }

    public void setItemTextAppearanceInactive(@StyleRes int i10) {
        this.f24276b.setItemTextAppearanceInactive(i10);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f24276b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f24276b.getLabelVisibilityMode() != i10) {
            this.f24276b.setLabelVisibilityMode(i10);
            this.f24277c.i(false);
        }
    }

    public void setOnItemReselectedListener(@Nullable b bVar) {
        this.f24280f = bVar;
    }

    public void setOnItemSelectedListener(@Nullable c cVar) {
        this.f24279e = cVar;
    }

    public void setSelectedItemId(@IdRes int i10) {
        MenuItem findItem = this.f24275a.findItem(i10);
        if (findItem != null && !this.f24275a.P(findItem, this.f24277c, 0)) {
            findItem.setChecked(true);
        }
    }
}
