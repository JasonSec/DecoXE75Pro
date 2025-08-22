package skin.support.tpdesign.layout;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.content.res.k;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010'\u001a\u00020&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010*\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\u0012\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0003H\u0016J\u0012\u0010\r\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0012\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0014J\b\u0010\u0018\u001a\u00020\u0006H\u0016R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010#\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0016\u0010%\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001e¨\u0006-"}, d2 = {"Lskin/support/tpdesign/layout/SkinTPCollapsingToolbarLayout;", "Lcom/tplink/design/layout/TPCollapsingToolbarLayout;", "Lskin/support/widget/h;", "", "titleTextAppearanceResId", "G", "Lkotlin/d1;", "C", "E", "F", "D", "color", "setCollapsedTitleTextColor", "setExpandedTitleColor", "resId", "setCollapsedTitleTextAppearance", "setExpandedTitleTextAppearance", "setStatusBarScrimResource", "setContentScrimResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "setBackgroundResource", "drawableStateChanged", "applySkin", "Lskin/support/widget/a;", "J", "Lskin/support/widget/a;", "mBackgroundTintHelper", "K", "I", "mCollapsedTitleTextColorResId", "L", "mExpandedTitleTextColorResId", "M", "mStatusBarScrimResId", "P", "mContentScrimResId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPCollapsingToolbarLayout extends TPCollapsingToolbarLayout implements h {
    @Nullable
    private a J;
    private int K;
    private int L;
    private int M;
    private int P;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPCollapsingToolbarLayout(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPCollapsingToolbarLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPCollapsingToolbarLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        a aVar = new a(this);
        this.J = aVar;
        aVar.d(attributeSet, i10);
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        int[] iArr = b.q.SkinMaterialCollapsingToolbarLayout;
        f0.o(iArr, "SkinMaterialCollapsingToolbarLayout");
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, b.p.Widget_Design_CollapsingToolbar);
        f0.o(obtainStyledAttributes, "obtainStyledAttributes(s…efStyleAttr, defStyleRes)");
        int i11 = b.q.SkinMaterialCollapsingToolbarLayout_collapsedTitleTextAppearance;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.K = G(obtainStyledAttributes.getResourceId(i11, 0));
        }
        int i12 = b.q.SkinMaterialCollapsingToolbarLayout_collapsedTitleTextColor;
        if (obtainStyledAttributes.hasValue(i12)) {
            this.K = obtainStyledAttributes.getResourceId(i12, 0);
        }
        int i13 = b.q.SkinMaterialCollapsingToolbarLayout_expandedTitleTextAppearance;
        if (obtainStyledAttributes.hasValue(i13)) {
            this.L = G(obtainStyledAttributes.getResourceId(i13, 0));
        }
        int i14 = b.q.SkinMaterialCollapsingToolbarLayout_expandedTitleTextColor;
        if (obtainStyledAttributes.hasValue(i14)) {
            this.L = obtainStyledAttributes.getResourceId(i14, 0);
        }
        int i15 = b.q.SkinMaterialCollapsingToolbarLayout_statusBarScrim;
        if (obtainStyledAttributes.hasValue(i15)) {
            this.M = obtainStyledAttributes.getResourceId(i15, 0);
        }
        int i16 = b.q.SkinMaterialCollapsingToolbarLayout_contentScrim;
        if (obtainStyledAttributes.hasValue(i16)) {
            this.P = obtainStyledAttributes.getResourceId(i16, 0);
        }
        obtainStyledAttributes.recycle();
        C();
        E();
        F();
        D();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPCollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.collapsingToolbarLayoutStyle : i10);
    }

    private final void C() {
        ColorStateList f10;
        if (this.K != 0 && (f10 = e.f(getContext(), this.K)) != null) {
            setCollapsedTitleTextColor(f10);
        }
    }

    private final void D() {
        Drawable a10;
        int b10 = d.b(this.P);
        this.P = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.P)) != null) {
            setContentScrim(a10);
        }
    }

    private final void E() {
        ColorStateList f10;
        if (this.L != 0 && (f10 = e.f(getContext(), this.L)) != null) {
            setExpandedTitleTextColor(f10);
        }
    }

    private final void F() {
        Drawable a10;
        int b10 = d.b(this.M);
        this.M = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.M)) != null) {
            setStatusBarScrim(a10);
        }
    }

    private final int G(int i10) {
        int b10 = d.b(i10);
        int i11 = 0;
        if (b10 == 0) {
            return 0;
        }
        m C = m.C(getContext(), b10, b.q.TextAppearance);
        int i12 = b.q.TextAppearance_android_textColor;
        if (C.A(i12)) {
            i11 = C.s(i12, 0);
        }
        C.G();
        return d.b(i11);
    }

    public void applySkin() {
        a aVar = this.J;
        if (aVar != null) {
            aVar.a();
        }
        C();
        E();
        F();
        D();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.J;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.J;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.J;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setCollapsedTitleTextAppearance(int i10) {
        super.setCollapsedTitleTextAppearance(i10);
        this.K = G(i10);
        C();
    }

    public void setCollapsedTitleTextColor(@ColorInt int i10) {
        super.setCollapsedTitleTextColor(i10);
        this.K = i10;
        C();
    }

    public void setContentScrimResource(int i10) {
        super.setContentScrimResource(i10);
        this.P = i10;
        D();
    }

    public void setExpandedTitleColor(@ColorInt int i10) {
        super.setExpandedTitleColor(i10);
        this.L = i10;
        E();
    }

    public void setExpandedTitleTextAppearance(int i10) {
        super.setExpandedTitleTextAppearance(i10);
        this.L = G(i10);
        E();
    }

    public void setStatusBarScrimResource(int i10) {
        super.setStatusBarScrimResource(i10);
        this.M = i10;
        F();
    }
}
