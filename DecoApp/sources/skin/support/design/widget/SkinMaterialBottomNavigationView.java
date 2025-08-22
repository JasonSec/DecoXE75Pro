package skin.support.design.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.navigation.NavigationBarView;
import cq.b;
import java.lang.reflect.Field;
import skin.support.content.res.e;
import skin.support.content.res.i;
import skin.support.content.res.k;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;

@SuppressLint({"RestrictedApi"})
public class SkinMaterialBottomNavigationView extends BottomNavigationView implements h {

    /* renamed from: s  reason: collision with root package name */
    private static final int[] f104019s = {-16842910};

    /* renamed from: t  reason: collision with root package name */
    private static final int[] f104020t = {16842912};

    /* renamed from: m  reason: collision with root package name */
    private final a f104021m;

    /* renamed from: n  reason: collision with root package name */
    private int f104022n;

    /* renamed from: o  reason: collision with root package name */
    private int f104023o;

    /* renamed from: p  reason: collision with root package name */
    private int f104024p;

    /* renamed from: q  reason: collision with root package name */
    private int f104025q;

    /* renamed from: r  reason: collision with root package name */
    private int f104026r;

    public SkinMaterialBottomNavigationView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialBottomNavigationView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.bottomNavigationStyle);
    }

    public SkinMaterialBottomNavigationView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, b.n.Widget_Design_BottomNavigationView);
    }

    public SkinMaterialBottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f104022n = 0;
        this.f104023o = 0;
        this.f104024p = 0;
        this.f104025q = 0;
        this.f104026r = 0;
        a aVar = new a(this);
        this.f104021m = aVar;
        aVar.e(attributeSet, i10, i11);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.o.SkinMaterialBottomNavigationView, i10, i11);
        int i12 = b.o.SkinMaterialBottomNavigationView_itemIconTint;
        if (obtainStyledAttributes.hasValue(i12)) {
            this.f104023o = obtainStyledAttributes.getResourceId(i12, 0);
        } else {
            this.f104024p = i.c(getContext());
        }
        int i13 = b.o.SkinMaterialBottomNavigationView_itemTextColor;
        if (obtainStyledAttributes.hasValue(i13)) {
            this.f104022n = obtainStyledAttributes.getResourceId(i13, 0);
        }
        int i14 = b.o.SkinMaterialBottomNavigationView_itemBackground;
        if (obtainStyledAttributes.hasValue(i14)) {
            this.f104025q = obtainStyledAttributes.getResourceId(i14, 0);
        }
        int i15 = b.o.SkinMaterialBottomNavigationView_itemRippleColor;
        if (obtainStyledAttributes.hasValue(i15)) {
            this.f104026r = obtainStyledAttributes.getResourceId(i15, 0);
        }
        obtainStyledAttributes.recycle();
        p();
        q();
        o();
        r();
    }

    private void o() {
        ColorStateList f10;
        int b10 = d.b(this.f104025q);
        this.f104025q = b10;
        if (b10 != 0) {
            Drawable a10 = k.a(getContext(), this.f104025q);
            if (a10 != null) {
                setItemBackground(a10);
                return;
            }
            return;
        }
        int b11 = d.b(this.f104026r);
        this.f104026r = b11;
        if (b11 != 0 && (f10 = e.f(getContext(), this.f104026r)) != null) {
            setItemRippleColor(f10);
        }
    }

    private void p() {
        ColorStateList colorStateList;
        int b10 = d.b(this.f104023o);
        this.f104023o = b10;
        if (b10 != 0) {
            colorStateList = e.f(getContext(), this.f104023o);
            if (colorStateList == null) {
                return;
            }
        } else {
            int b11 = d.b(this.f104024p);
            this.f104024p = b11;
            if (b11 != 0) {
                colorStateList = s();
            } else {
                return;
            }
        }
        setItemIconTintList(colorStateList);
    }

    private void q() {
        ColorStateList f10;
        int b10 = d.b(this.f104022n);
        this.f104022n = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104022n)) != null) {
            setItemTextColor(f10);
        }
    }

    private void r() {
        getPresenter().i(false);
    }

    private ColorStateList s() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(16842808, typedValue, true)) {
            return null;
        }
        ColorStateList f10 = e.f(getContext(), typedValue.resourceId);
        int e10 = e.e(getContext(), this.f104024p);
        int defaultColor = f10.getDefaultColor();
        int[] iArr = f104019s;
        return new ColorStateList(new int[][]{iArr, f104020t, FrameLayout.EMPTY_STATE_SET}, new int[]{f10.getColorForState(iArr, defaultColor), e10, defaultColor});
    }

    private void t() {
        try {
            Field declaredField = NavigationBarView.class.getDeclaredField("d");
            declaredField.setAccessible(true);
            if (declaredField.get(this) == null) {
                declaredField.set(this, new androidx.appcompat.view.e(getContext()));
            }
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            e10.printStackTrace();
        }
    }

    public void applySkin() {
        a aVar = this.f104021m;
        if (aVar != null) {
            aVar.a();
        }
        p();
        q();
        o();
        r();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public NavigationBarMenuView d(@NonNull Context context) {
        return new SkinMaterialBottomNavigationMenuView(context);
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104021m;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void g(int i10) {
        t();
        super.g(i10);
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104021m;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104021m;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setItemBackgroundResource(int i10) {
        super.setItemBackgroundResource(i10);
        this.f104025q = i10;
        this.f104026r = 0;
        o();
    }
}
