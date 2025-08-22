package com.tplink.design.list;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import yb.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010H\u001a\u00020G\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I\u0012\b\b\u0002\u0010K\u001a\u00020\u0013\u0012\b\b\u0002\u0010L\u001a\u00020\u0013¢\u0006\u0004\bM\u0010NJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u0011J\u0010\u0010\u0015\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0013J\u0010\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019J\u000e\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0013J\u000e\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fJ\u0012\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016J\u0006\u0010%\u001a\u00020\u001fJ\u000e\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u001fJ\u0010\u0010*\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010(J\u0012\u0010,\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010,\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0013H\u0016J\u0012\u0010.\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u00102\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u000100H\u0016J\u0012\u00103\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u00103\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u00104\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0013H\u0016J\u0012\u00104\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u00105\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u000100H\u0016J\u000e\u00107\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u001fJ\u0006\u00108\u001a\u00020\u001fJ\u000e\u00109\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fJ\u0012\u0010;\u001a\u00020\u00022\b\b\u0001\u0010:\u001a\u00020\u0013H\u0016J\u0010\u0010;\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u0019H\u0016J\b\u0010=\u001a\u00020\u0018H\u0016J\u0012\u0010?\u001a\u00020\u00022\b\u0010>\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010@\u001a\u00020\u0016H&J\u0012\u0010B\u001a\u0004\u0018\u00010\u00182\u0006\u0010A\u001a\u00020\u0011H\u0004R\u0014\u0010F\u001a\u00020C8&X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006O"}, d2 = {"Lcom/tplink/design/list/TPListItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/d1;", "H", "Lcom/tplink/design/radio/TPRadioButton;", "getActionRadio", "Lcom/tplink/design/checkbox/TPCheckbox;", "getActionCheckbox", "Lcom/tplink/design/switchmaterial/TPSwitch;", "getActionSwitch", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "getActionLoading", "Landroid/widget/ImageView;", "getStartIcon", "getEndIcon", "Lcom/tplink/design/divider/MaterialDivider;", "getDivider", "Landroid/widget/TextView;", "getTitle", "", "resId", "setTitleText", "", "titleText", "", "Landroid/content/res/ColorStateList;", "normalModeColor", "highContrastModeColor", "setTitleTextColors", "mode", "setActionMode", "", "enable", "F", "Landroid/graphics/drawable/Drawable;", "loadingIcon", "setActionLoadingIcon", "I", "actionChecked", "setActionChecked", "Lcom/tplink/design/extentions/b;", "listener", "setActionCheckedChangeListener", "icon", "setStartIcon", "tintResId", "setStartIconTint", "tint", "Landroid/graphics/PorterDuff$Mode;", "tintMode", "setStartIconTintMode", "setEndIcon", "setEndIconTint", "setEndIconTintMode", "show", "K", "J", "setItemCardShapeEnabled", "shapeColorRes", "setItemShapeLayerTint", "shapeColorList", "getAccessibilityClassName", "contentDescription", "setContentDescription", "getItemContentDescription", "textView", "G", "Lcom/tplink/design/list/TPListItemViewHelper;", "getItemViewHelper", "()Lcom/tplink/design/list/TPListItemViewHelper;", "itemViewHelper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public abstract class TPListItemView extends ConstraintLayout {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListItemView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        H();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPListItemView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.listItemViewStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_List : i11);
    }

    private final void H() {
        g.g(this).r(new TPListItemView$initAccessibility$delegate$1(this)).f(new TPListItemView$initAccessibility$1(this));
    }

    public final void F(boolean z10) {
        getItemViewHelper().b(z10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final CharSequence G(@NotNull TextView textView) {
        f0.p(textView, "textView");
        CharSequence contentDescription = textView.getContentDescription();
        if (contentDescription == null) {
            contentDescription = textView.getText();
        }
        if (contentDescription == null) {
            return null;
        }
        return contentDescription;
    }

    public final boolean I() {
        return getItemViewHelper().p();
    }

    public final boolean J() {
        return getItemViewHelper().q();
    }

    public final void K(boolean z10) {
        getItemViewHelper().R(z10);
    }

    @NotNull
    public CharSequence getAccessibilityClassName() {
        CharSequence name;
        String str = "super.getAccessibilityClassName()";
        if (getItemViewHelper().h().getVisibility() != 0 && (isClickable() || isLongClickable())) {
            name = Button.class.getName();
            str = "Button::class.java.name";
        } else {
            name = super.getAccessibilityClassName();
        }
        f0.o(name, str);
        return name;
    }

    @NotNull
    public final TPCheckbox getActionCheckbox() {
        return getItemViewHelper().d();
    }

    @NotNull
    public final TPLoadingIndicator getActionLoading() {
        return getItemViewHelper().e();
    }

    @NotNull
    public final TPRadioButton getActionRadio() {
        return getItemViewHelper().g();
    }

    @NotNull
    public final TPSwitch getActionSwitch() {
        return getItemViewHelper().h();
    }

    @NotNull
    public final MaterialDivider getDivider() {
        return getItemViewHelper().i();
    }

    @NotNull
    public final ImageView getEndIcon() {
        return getItemViewHelper().j();
    }

    @NotNull
    public abstract String getItemContentDescription();

    @NotNull
    public abstract TPListItemViewHelper getItemViewHelper();

    @NotNull
    public final ImageView getStartIcon() {
        return getItemViewHelper().n();
    }

    @NotNull
    public final TextView getTitle() {
        return getItemViewHelper().o();
    }

    public final void setActionChecked(boolean z10) {
        getItemViewHelper().s(z10);
    }

    public final void setActionCheckedChangeListener(@Nullable com.tplink.design.extentions.b bVar) {
        getItemViewHelper().t(bVar);
    }

    public void setActionLoadingIcon(@Nullable Drawable drawable) {
        getItemViewHelper().u(drawable);
    }

    public final void setActionMode(int i10) {
        getItemViewHelper().v(i10);
    }

    public void setContentDescription(@Nullable CharSequence charSequence) {
        super.setContentDescription(charSequence);
        g.g(this).r(new TPListItemView$setContentDescription$1(charSequence));
    }

    public void setEndIcon(@DrawableRes int i10) {
        getItemViewHelper().A(i10);
    }

    public void setEndIcon(@Nullable Drawable drawable) {
        getItemViewHelper().B(drawable);
    }

    public void setEndIconTint(int i10) {
        getItemViewHelper().C(i10);
    }

    public void setEndIconTint(@Nullable ColorStateList colorStateList) {
        getItemViewHelper().D(colorStateList);
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        getItemViewHelper().E(mode);
    }

    public final void setItemCardShapeEnabled(boolean z10) {
        getItemViewHelper().F(z10);
    }

    public void setItemShapeLayerTint(@ColorRes int i10) {
        getItemViewHelper().G(i10);
    }

    public void setItemShapeLayerTint(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "shapeColorList");
        getItemViewHelper().H(colorStateList);
    }

    public void setStartIcon(@DrawableRes int i10) {
        getItemViewHelper().I(i10);
    }

    public void setStartIcon(@Nullable Drawable drawable) {
        getItemViewHelper().J(drawable);
    }

    public void setStartIconTint(int i10) {
        getItemViewHelper().K(i10);
    }

    public void setStartIconTint(@Nullable ColorStateList colorStateList) {
        getItemViewHelper().L(colorStateList);
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        getItemViewHelper().M(mode);
    }

    public final void setTitleText(@StringRes int i10) {
        getItemViewHelper().O(i10);
    }

    public final void setTitleText(@Nullable CharSequence charSequence) {
        getItemViewHelper().P(charSequence);
    }

    public final void setTitleText(@Nullable String str) {
        getItemViewHelper().Q(str);
    }

    public final void setTitleTextColors(@Nullable ColorStateList colorStateList, @Nullable ColorStateList colorStateList2) {
        getItemViewHelper().N(getItemViewHelper().o(), colorStateList, colorStateList2);
    }
}
