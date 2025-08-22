package skin.support.tpdesign.list;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorRes;
import com.tplink.design.list.TPSingleLineItemView;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010$\u001a\u00020#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\b\b\u0002\u0010'\u001a\u00020\u0005\u0012\b\b\u0002\u0010(\u001a\u00020\u0005¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0014J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0016\u001a\u00020\u00032\b\b\u0001\u0010\u0015\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\bH\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006+"}, d2 = {"Lskin/support/tpdesign/list/SkinTPSingleLineItemView;", "Lcom/tplink/design/list/TPSingleLineItemView;", "Lskin/support/widget/h;", "Lkotlin/d1;", "M", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "Landroid/graphics/drawable/Drawable;", "loadingIcon", "setActionLoadingIcon", "icon", "setStartIcon", "tintResId", "setStartIconTint", "setEndIcon", "setEndIconTint", "shapeColorRes", "setItemShapeLayerTint", "shapeColorList", "applySkin", "Lskin/support/widget/a;", "L", "Lskin/support/widget/a;", "backgroundTintHelper", "Lskin/support/tpdesign/list/a;", "Lskin/support/tpdesign/list/a;", "skinItemViewHelper", "P", "I", "descriptionTextColorId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPSingleLineItemView extends TPSingleLineItemView implements h {
    @NotNull
    private final a L;
    @NotNull
    private final a M;
    private int P;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSingleLineItemView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSingleLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSingleLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSingleLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.L = aVar;
        a aVar2 = new a(getItemViewHelper());
        this.M = aVar2;
        aVar.e(attributeSet, i10, i11);
        aVar2.j(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPSingleLineItemView, i10, i11);
        int i12 = b.q.TPSingleLineItemView_itemDescriptionTextColor;
        if (E.A(i12)) {
            this.P = E.s(i12, 0);
        }
        E.G();
        M();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPSingleLineItemView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.singleLineItemStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_List_Single : i11);
    }

    private final void M() {
        int b10 = d.b(this.P);
        this.P = b10;
        if (b10 != 0) {
            getDescription().setTextColor(e.f(getContext(), this.P));
        }
    }

    public void applySkin() {
        this.L.a();
        this.M.a();
        M();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.L.c();
    }

    public void setActionLoadingIcon(@Nullable Drawable drawable) {
        super.setActionLoadingIcon(drawable);
        this.M.k(0);
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.L.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.L.h(colorStateList);
    }

    public void setEndIcon(int i10) {
        super.setEndIcon(i10);
        this.M.l(i10);
    }

    public void setEndIcon(@Nullable Drawable drawable) {
        super.setEndIcon(drawable);
        this.M.l(0);
    }

    public void setEndIconTint(int i10) {
        super.setEndIconTint(i10);
        this.M.m(i10);
    }

    public void setEndIconTint(@Nullable ColorStateList colorStateList) {
        super.setEndIconTint(colorStateList);
        this.M.m(0);
    }

    public void setItemShapeLayerTint(@ColorRes int i10) {
        super.setItemShapeLayerTint(i10);
        this.M.n(i10);
    }

    public void setItemShapeLayerTint(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "shapeColorList");
        super.setItemShapeLayerTint(colorStateList);
        this.M.n(0);
    }

    public void setStartIcon(int i10) {
        super.setStartIcon(i10);
        this.M.o(i10);
    }

    public void setStartIcon(@Nullable Drawable drawable) {
        super.setStartIcon(drawable);
        this.M.o(0);
    }

    public void setStartIconTint(int i10) {
        super.setStartIconTint(i10);
        this.M.p(i10);
    }

    public void setStartIconTint(@Nullable ColorStateList colorStateList) {
        super.setStartIconTint(colorStateList);
        this.M.p(0);
    }
}
