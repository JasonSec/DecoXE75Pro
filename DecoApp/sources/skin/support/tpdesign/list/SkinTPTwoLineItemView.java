package skin.support.tpdesign.list;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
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
import yb.g;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u00104\u001a\u000203\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u00107\u001a\u00020\b\u0012\b\b\u0002\u00108\u001a\u00020\b¢\u0006\u0004\b9\u0010:J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0014J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0019\u001a\u00020\u00032\b\b\u0001\u0010\u0018\u001a\u00020\bH\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000bH\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016R\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0016\u0010$\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010#R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010#R\u0016\u0010,\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010#R\u0016\u0010.\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010#R\u0016\u00100\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010#R\u0016\u00102\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010#¨\u0006;"}, d2 = {"Lskin/support/tpdesign/list/SkinTPTwoLineItemView;", "Lcom/tplink/design/list/TPTwoLineItemView;", "Lskin/support/widget/h;", "Lkotlin/d1;", "M", "O", "N", "P", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "Landroid/graphics/drawable/Drawable;", "loadingIcon", "setActionLoadingIcon", "icon", "setStartIcon", "tintResId", "setStartIconTint", "setEndIcon", "setEndIconTint", "shapeColorRes", "setItemShapeLayerTint", "shapeColorList", "applySkin", "Lskin/support/widget/a;", "Lskin/support/widget/a;", "backgroundTintHelper", "Lskin/support/tpdesign/list/a;", "Lskin/support/tpdesign/list/a;", "skinItemViewHelper", "Q", "I", "contentTextColorId", "S", "contentTextColorIdHighContrast", "W", "labelTextColorId", "b1", "labelTextColorIdHighContrast", "i1", "labelBackgroundId", "v1", "labelBackgroundIdHighContrast", "x1", "tagTextColorId", "y1", "tagTextColorIdHighContrast", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPTwoLineItemView extends TPTwoLineItemView implements h {
    @NotNull
    private final a M;
    @NotNull
    private final a P;
    private int Q;
    private int S;
    private int W;

    /* renamed from: b1  reason: collision with root package name */
    private int f104153b1;

    /* renamed from: i1  reason: collision with root package name */
    private int f104154i1;

    /* renamed from: v1  reason: collision with root package name */
    private int f104155v1;

    /* renamed from: x1  reason: collision with root package name */
    private int f104156x1;

    /* renamed from: y1  reason: collision with root package name */
    private int f104157y1;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTwoLineItemView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTwoLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTwoLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTwoLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.M = aVar;
        a aVar2 = new a(getItemViewHelper());
        this.P = aVar2;
        aVar.e(attributeSet, i10, i11);
        aVar2.j(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPTwoLineItemView, i10, i11);
        int i12 = b.q.SkinTPTwoLineItemView_itemContentTextColor;
        if (E.A(i12)) {
            this.Q = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPTwoLineItemView_itemContentTextColorHighContrast;
        if (E.A(i13)) {
            this.S = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPTwoLineItemView_itemLabelTextColor;
        if (E.A(i14)) {
            this.W = E.s(i14, 0);
        }
        int i15 = b.q.SkinTPTwoLineItemView_itemLabelTextColorHighContrast;
        if (E.A(i15)) {
            this.f104153b1 = E.s(i15, 0);
        }
        int i16 = b.q.SkinTPTwoLineItemView_itemLabelBackground;
        if (E.A(i16)) {
            this.f104154i1 = E.s(i16, 0);
        }
        int i17 = b.q.SkinTPTwoLineItemView_itemLabelBackgroundHighContrast;
        if (E.A(i17)) {
            this.f104155v1 = E.s(i17, 0);
        }
        int i18 = b.q.SkinTPTwoLineItemView_itemTagTextColor;
        if (E.A(i18)) {
            this.f104156x1 = E.s(i18, 0);
        }
        int i19 = b.q.SkinTPTwoLineItemView_itemTagTextColorHighContrast;
        if (E.A(i19)) {
            this.f104157y1 = E.s(i19, 0);
        }
        E.G();
        M();
        O();
        N();
        P();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPTwoLineItemView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.twoLineItemStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_List_Two : i11);
    }

    private final void M() {
        int b10 = d.b(this.Q);
        this.Q = b10;
        if (b10 != 0) {
            getContent().setTextColor(e.f(getContext(), this.Q));
        }
        int b11 = d.b(this.S);
        this.S = b11;
        if (b11 != 0) {
            ColorStateList f10 = e.f(getContext(), this.S);
            TextView content = getContent();
            f0.n(content, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) content).setTextColorResourceHighContrast(f10);
        }
    }

    private final void N() {
        int b10 = d.b(g.f53357a.f() ? this.f104155v1 : this.f104154i1);
        if (b10 != 0) {
            getLabel().setBackground(k.a(getContext(), b10));
        }
    }

    private final void O() {
        int b10 = d.b(this.W);
        this.W = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(getContext(), this.W);
            TextView label = getLabel();
            f0.n(label, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) label).setTextColor(f10);
        }
        int b11 = d.b(this.f104153b1);
        this.f104153b1 = b11;
        if (b11 != 0) {
            ColorStateList f11 = e.f(getContext(), this.f104153b1);
            TextView label2 = getLabel();
            f0.n(label2, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) label2).setTextColorResourceHighContrast(f11);
        }
    }

    private final void P() {
        int b10 = d.b(this.f104156x1);
        this.f104156x1 = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(getContext(), this.f104156x1);
            TextView tag = getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) tag).setTextColor(f10);
        }
        int b11 = d.b(this.f104157y1);
        this.f104157y1 = b11;
        if (b11 != 0) {
            ColorStateList f11 = e.f(getContext(), this.f104157y1);
            TextView tag2 = getTag();
            f0.n(tag2, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) tag2).setTextColorResourceHighContrast(f11);
        }
    }

    public void applySkin() {
        this.M.a();
        this.P.a();
        M();
        O();
        N();
        P();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.M.c();
    }

    public void setActionLoadingIcon(@Nullable Drawable drawable) {
        super.setActionLoadingIcon(drawable);
        this.P.k(0);
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.M.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.M.h(colorStateList);
    }

    public void setEndIcon(int i10) {
        super.setEndIcon(i10);
        this.P.l(i10);
    }

    public void setEndIcon(@Nullable Drawable drawable) {
        super.setEndIcon(drawable);
        this.P.l(0);
    }

    public void setEndIconTint(int i10) {
        super.setEndIconTint(i10);
        this.P.m(i10);
    }

    public void setEndIconTint(@Nullable ColorStateList colorStateList) {
        super.setEndIconTint(colorStateList);
        this.P.m(0);
    }

    public void setItemShapeLayerTint(@ColorRes int i10) {
        super.setItemShapeLayerTint(i10);
        this.P.n(i10);
    }

    public void setItemShapeLayerTint(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "shapeColorList");
        super.setItemShapeLayerTint(colorStateList);
        this.P.n(0);
    }

    public void setStartIcon(int i10) {
        super.setStartIcon(i10);
        this.P.o(i10);
    }

    public void setStartIcon(@Nullable Drawable drawable) {
        super.setStartIcon(drawable);
        this.P.o(0);
    }

    public void setStartIconTint(int i10) {
        super.setStartIconTint(i10);
        this.P.p(i10);
    }

    public void setStartIconTint(@Nullable ColorStateList colorStateList) {
        super.setStartIconTint(colorStateList);
        this.P.p(0);
    }
}
