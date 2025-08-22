package skin.support.tpdesign.list;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import com.tplink.design.list.TPThreeLineItemView;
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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u00109\u001a\u000208\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010<\u001a\u00020\t\u0012\b\b\u0002\u0010=\u001a\u00020\t¢\u0006\u0004\b>\u0010?J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u001a\u001a\u00020\u00032\b\b\u0001\u0010\u0019\u001a\u00020\tH\u0016J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016R\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010)\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010$R\u0016\u0010+\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010$R\u0016\u0010-\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010$R\u0016\u0010/\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010$R\u0016\u00101\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010$R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010$R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010$R\u0016\u00107\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u0010$¨\u0006@"}, d2 = {"Lskin/support/tpdesign/list/SkinTPThreeLineItemView;", "Lcom/tplink/design/list/TPThreeLineItemView;", "Lskin/support/widget/h;", "Lkotlin/d1;", "M", "P", "O", "Q", "N", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "Landroid/graphics/drawable/Drawable;", "loadingIcon", "setActionLoadingIcon", "icon", "setStartIcon", "tintResId", "setStartIconTint", "setEndIcon", "setEndIconTint", "shapeColorRes", "setItemShapeLayerTint", "shapeColorList", "applySkin", "Lskin/support/widget/a;", "Lskin/support/widget/a;", "backgroundTintHelper", "Lskin/support/tpdesign/list/a;", "Lskin/support/tpdesign/list/a;", "skinItemViewHelper", "S", "I", "contentTextColorId", "W", "contentTextColorIdHighContrast", "b1", "labelTextColorId", "i1", "labelTextColorIdHighContrast", "v1", "labelBackgroundId", "x1", "labelBackgroundIdHighContrast", "y1", "tagTextColorId", "V1", "tagTextColorIdHighContrast", "b2", "detailTextColorId", "i2", "detailTextColorIdHighContrast", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPThreeLineItemView extends TPThreeLineItemView implements h {
    @NotNull
    private final a P;
    @NotNull
    private final a Q;
    private int S;
    private int V1;
    private int W;

    /* renamed from: b1  reason: collision with root package name */
    private int f104146b1;

    /* renamed from: b2  reason: collision with root package name */
    private int f104147b2;

    /* renamed from: i1  reason: collision with root package name */
    private int f104148i1;

    /* renamed from: i2  reason: collision with root package name */
    private int f104149i2;

    /* renamed from: v1  reason: collision with root package name */
    private int f104150v1;

    /* renamed from: x1  reason: collision with root package name */
    private int f104151x1;

    /* renamed from: y1  reason: collision with root package name */
    private int f104152y1;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPThreeLineItemView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPThreeLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPThreeLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPThreeLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.P = aVar;
        a aVar2 = new a(getItemViewHelper());
        this.Q = aVar2;
        aVar.e(attributeSet, i10, i11);
        aVar2.j(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPThreeLineItemView, i10, i11);
        int i12 = b.q.SkinTPThreeLineItemView_itemContentTextColor;
        if (E.A(i12)) {
            this.S = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPThreeLineItemView_itemContentTextColorHighContrast;
        if (E.A(i13)) {
            this.W = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPThreeLineItemView_itemLabelTextColor;
        if (E.A(i14)) {
            this.f104146b1 = E.s(i14, 0);
        }
        int i15 = b.q.SkinTPThreeLineItemView_itemLabelTextColorHighContrast;
        if (E.A(i15)) {
            this.f104148i1 = E.s(i15, 0);
        }
        int i16 = b.q.SkinTPThreeLineItemView_itemLabelBackground;
        if (E.A(i16)) {
            this.f104150v1 = E.s(i16, 0);
        }
        int i17 = b.q.SkinTPThreeLineItemView_itemLabelBackgroundHighContrast;
        if (E.A(i17)) {
            this.f104151x1 = E.s(i17, 0);
        }
        int i18 = b.q.SkinTPThreeLineItemView_itemTagTextColor;
        if (E.A(i18)) {
            this.f104152y1 = E.s(i18, 0);
        }
        int i19 = b.q.SkinTPThreeLineItemView_itemTagTextColorHighContrast;
        if (E.A(i19)) {
            this.V1 = E.s(i19, 0);
        }
        int i20 = b.q.SkinTPThreeLineItemView_itemDetailTextColor;
        if (E.A(i20)) {
            this.f104147b2 = E.s(i20, 0);
        }
        int i21 = b.q.SkinTPThreeLineItemView_itemDetailTextColorHighContrast;
        if (E.A(i21)) {
            this.f104149i2 = E.s(i21, 0);
        }
        E.G();
        M();
        P();
        O();
        Q();
        N();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPThreeLineItemView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.threeLineItemStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_List_Three : i11);
    }

    private final void M() {
        int b10 = d.b(this.S);
        this.S = b10;
        if (b10 != 0) {
            getContent().setTextColor(e.f(getContext(), this.S));
        }
        int b11 = d.b(this.W);
        this.W = b11;
        if (b11 != 0) {
            ColorStateList f10 = e.f(getContext(), this.W);
            TextView content = getContent();
            f0.n(content, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) content).setTextColorResourceHighContrast(f10);
        }
    }

    private final void N() {
        int b10 = d.b(this.f104147b2);
        this.f104147b2 = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(getContext(), this.f104147b2);
            TextView detail = getDetail();
            f0.n(detail, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) detail).setTextColor(f10);
        }
        int b11 = d.b(this.f104149i2);
        this.f104149i2 = b11;
        if (b11 != 0) {
            ColorStateList f11 = e.f(getContext(), this.f104149i2);
            TextView detail2 = getDetail();
            f0.n(detail2, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) detail2).setTextColorResourceHighContrast(f11);
        }
    }

    private final void O() {
        int b10 = d.b(g.f53357a.f() ? this.f104151x1 : this.f104150v1);
        if (b10 != 0) {
            getLabel().setBackground(k.a(getContext(), b10));
        }
    }

    private final void P() {
        int b10 = d.b(this.f104146b1);
        this.f104146b1 = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(getContext(), this.f104146b1);
            TextView label = getLabel();
            f0.n(label, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) label).setTextColor(f10);
        }
        int b11 = d.b(this.f104148i1);
        this.f104148i1 = b11;
        if (b11 != 0) {
            ColorStateList f11 = e.f(getContext(), this.f104148i1);
            TextView label2 = getLabel();
            f0.n(label2, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) label2).setTextColorResourceHighContrast(f11);
        }
    }

    private final void Q() {
        int b10 = d.b(this.f104152y1);
        this.f104152y1 = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(getContext(), this.f104152y1);
            TextView tag = getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) tag).setTextColor(f10);
        }
        int b11 = d.b(this.V1);
        this.V1 = b11;
        if (b11 != 0) {
            ColorStateList f11 = e.f(getContext(), this.V1);
            TextView tag2 = getTag();
            f0.n(tag2, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) tag2).setTextColorResourceHighContrast(f11);
        }
    }

    public void applySkin() {
        this.P.a();
        this.Q.a();
        M();
        P();
        O();
        Q();
        N();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.P.c();
    }

    public void setActionLoadingIcon(@Nullable Drawable drawable) {
        super.setActionLoadingIcon(drawable);
        this.Q.k(0);
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.P.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.P.h(colorStateList);
    }

    public void setEndIcon(int i10) {
        super.setEndIcon(i10);
        this.Q.l(i10);
    }

    public void setEndIcon(@Nullable Drawable drawable) {
        super.setEndIcon(drawable);
        this.Q.l(0);
    }

    public void setEndIconTint(int i10) {
        super.setEndIconTint(i10);
        this.Q.m(i10);
    }

    public void setEndIconTint(@Nullable ColorStateList colorStateList) {
        super.setEndIconTint(colorStateList);
        this.Q.m(0);
    }

    public void setItemShapeLayerTint(@ColorRes int i10) {
        super.setItemShapeLayerTint(i10);
        this.Q.n(i10);
    }

    public void setItemShapeLayerTint(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "shapeColorList");
        super.setItemShapeLayerTint(colorStateList);
        this.Q.n(0);
    }

    public void setStartIcon(int i10) {
        super.setStartIcon(i10);
        this.Q.o(i10);
    }

    public void setStartIcon(@Nullable Drawable drawable) {
        super.setStartIcon(drawable);
        this.Q.o(0);
    }

    public void setStartIconTint(int i10) {
        super.setStartIconTint(i10);
        this.Q.p(i10);
    }

    public void setStartIconTint(@Nullable ColorStateList colorStateList) {
        super.setStartIconTint(colorStateList);
        this.Q.p(0);
    }
}
