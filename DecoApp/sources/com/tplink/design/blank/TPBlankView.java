package com.tplink.design.blank;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u00103\u001a\u000200\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D\u0012\b\b\u0002\u0010F\u001a\u00020\f\u0012\b\b\u0002\u0010G\u001a\u00020\f¢\u0006\u0004\bH\u0010IJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\fJ\u0010\u0010\u000e\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0002J\u0012\u0010\u0017\u001a\u00020\u00042\b\b\u0001\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0010\u0010\u001d\u001a\u00020\u00042\b\b\u0001\u0010\u001c\u001a\u00020\fJ\u0010\u0010\u001e\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\fJ\u000e\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0002J\u0012\u0010 \u001a\u00020\u00042\b\b\u0001\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\"\u001a\u0004\u0018\u00010\u0011J\u0010\u0010#\u001a\u00020\u00042\b\b\u0001\u0010\u001c\u001a\u00020\fJ\u0010\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$J\u000e\u0010'\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011J\u0012\u0010(\u001a\u00020\u00042\b\b\u0001\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0010\u0010*\u001a\u00020\u00042\b\b\u0001\u0010)\u001a\u00020\fJ\u0010\u0010*\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u0011J\u0010\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\fH\u0016J\u0012\u0010/\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010-H\u0016R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006J"}, d2 = {"Lcom/tplink/design/blank/TPBlankView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "isLink", "Lkotlin/d1;", "setActionAsLink", "showUnderLine", "setButtonShowUnderline", "showUnderLineHighContrast", "setButtonShowUnderlineHighContrast", "loading", "setLoading", "", "icon", "setBlankImage", "Landroid/graphics/drawable/Drawable;", "drawable", "", "contentDescription", "setBlankImageContentDescription", "visible", "setBlankLabelVisibility", "text", "setBlankLabel", "getBlankLabel", "Landroid/content/res/ColorStateList;", "color", "setBlankLabelColor", "appearance", "setBlankLabelAppearance", "setLoadingIcon", "setBlankActionTextVisibility", "setBlankActionText", "setBlankActionTextColor", "getBlankActionText", "setBlankActionTextAppearance", "Landroid/view/View$OnClickListener;", "listener", "setBlankActionClickListener", "setBlankActionContentDescription", "setLoadingLabel", "description", "setLoadingDescription", "loadingMode", "setLoadingMode", "", "pagFilePath", "setPagFilePath", "Landroid/content/Context;", "I", "Landroid/content/Context;", "context", "Landroid/widget/ImageView;", "J", "Landroid/widget/ImageView;", "blankImage", "Landroid/widget/TextView;", "K", "Landroid/widget/TextView;", "blankText", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "L", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "loadingIndicator", "Landroid/widget/Button;", "M", "Landroid/widget/Button;", "blankAction", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPBlankView extends ConstraintLayout {
    @NotNull
    private Context I;
    @NotNull
    private final ImageView J;
    @NotNull
    private final TextView K;
    @NotNull
    private final TPLoadingIndicator L;
    @NotNull
    private final Button M;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPBlankView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPBlankView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPBlankView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TPBlankView(@org.jetbrains.annotations.NotNull android.content.Context r18, @org.jetbrains.annotations.Nullable android.util.AttributeSet r19, int r20, int r21) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            java.lang.String r5 = "context"
            kotlin.jvm.internal.f0.p(r1, r5)
            android.content.Context r5 = yb.b.a(r18, r19, r20, r21)
            r0.<init>(r5, r2, r3, r4)
            r0.I = r1
            android.content.Context r1 = r17.getContext()
            java.lang.String r5 = "getContext()"
            kotlin.jvm.internal.f0.o(r1, r5)
            r0.I = r1
            android.content.Context r1 = r17.getContext()
            int r5 = pb.b.k.tpds_blank_view
            android.view.View r1 = android.view.View.inflate(r1, r5, r0)
            int r5 = pb.b.h.iv_blank
            android.view.View r5 = r1.findViewById(r5)
            java.lang.String r6 = "rootView.findViewById(R.id.iv_blank)"
            kotlin.jvm.internal.f0.o(r5, r6)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r0.J = r5
            int r5 = pb.b.h.tv_label
            android.view.View r5 = r1.findViewById(r5)
            java.lang.String r6 = "rootView.findViewById(R.id.tv_label)"
            kotlin.jvm.internal.f0.o(r5, r6)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r0.K = r5
            int r6 = pb.b.h.btn_action
            android.view.View r6 = r1.findViewById(r6)
            java.lang.String r7 = "rootView.findViewById(R.id.btn_action)"
            kotlin.jvm.internal.f0.o(r6, r7)
            android.widget.Button r6 = (android.widget.Button) r6
            r0.M = r6
            int r7 = pb.b.h.indicator
            android.view.View r1 = r1.findViewById(r7)
            java.lang.String r7 = "rootView.findViewById(R.id.indicator)"
            kotlin.jvm.internal.f0.o(r1, r7)
            com.tplink.design.indicator.TPLoadingIndicator r1 = (com.tplink.design.indicator.TPLoadingIndicator) r1
            r0.L = r1
            android.content.Context r1 = r17.getContext()
            int[] r7 = pb.b.q.TPBlankView
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r2, r7, r3, r4)
            java.lang.String r2 = "getContext().obtainStyle…tr, defStyleRes\n        )"
            kotlin.jvm.internal.f0.o(r1, r2)
            int r2 = pb.b.q.TPBlankView_android_src
            r3 = 0
            int r2 = r1.getResourceId(r2, r3)
            int r4 = pb.b.q.TPBlankView_android_text
            java.lang.CharSequence r4 = r1.getText(r4)
            int r7 = pb.b.q.TPBlankView_android_textAppearance
            int r7 = r1.getResourceId(r7, r3)
            int r8 = pb.b.q.TPBlankView_android_textColor
            int r8 = r1.getResourceId(r8, r3)
            int r9 = pb.b.q.TPBlankView_loadingIcon
            int r9 = r1.getResourceId(r9, r3)
            int r10 = pb.b.q.TPBlankView_loadingText
            java.lang.CharSequence r10 = r1.getText(r10)
            int r11 = pb.b.q.TPBlankView_loadingMode
            int r11 = r1.getInt(r11, r3)
            int r12 = pb.b.q.TPBlankView_loadingDescription
            java.lang.CharSequence r12 = r1.getText(r12)
            int r13 = pb.b.q.TPBlankView_loadingStatus
            boolean r13 = r1.getBoolean(r13, r3)
            int r14 = pb.b.q.TPBlankView_actionText
            java.lang.CharSequence r14 = r1.getText(r14)
            int r15 = pb.b.q.TPBlankView_actionTextAppearance
            int r15 = r1.getResourceId(r15, r3)
            r18 = r13
            int r13 = pb.b.q.TPBlankView_actionTextColor
            int r13 = r1.getResourceId(r13, r3)
            int r3 = pb.b.q.TPBlankView_loadingPagFile
            java.lang.String r3 = r1.getString(r3)
            r20 = r3
            int r3 = pb.b.q.TPBlankView_markAsLink
            r21 = r11
            r11 = 0
            boolean r3 = r1.getBoolean(r3, r11)
            r19 = r12
            int r12 = pb.b.q.TPBlankView_buttonShowUnderline
            boolean r12 = r1.getBoolean(r12, r11)
            int r11 = pb.b.q.TPBlankView_buttonShowUnderlineHighContrast
            r16 = r10
            r10 = 1
            boolean r11 = r1.getBoolean(r11, r10)
            r1.recycle()
            r0.setActionAsLink(r3)
            r0.setButtonShowUnderline(r12)
            r0.setButtonShowUnderlineHighContrast(r11)
            if (r2 == 0) goto L_0x00f6
            r0.setBlankImage((int) r2)
        L_0x00f6:
            if (r7 == 0) goto L_0x00fb
            r0.setBlankLabelAppearance(r7)
        L_0x00fb:
            if (r8 == 0) goto L_0x010d
            android.content.Context r1 = r17.getContext()
            android.content.res.ColorStateList r1 = e.a.a(r1, r8)
            java.lang.String r2 = "getColorStateList(getContext(), blankTextColorId)"
            kotlin.jvm.internal.f0.o(r1, r2)
            r0.setBlankLabelColor(r1)
        L_0x010d:
            if (r4 == 0) goto L_0x0112
            r0.setBlankLabel((java.lang.CharSequence) r4)
        L_0x0112:
            if (r15 == 0) goto L_0x0117
            r0.setBlankActionTextAppearance(r15)
        L_0x0117:
            if (r13 == 0) goto L_0x0129
            android.content.Context r1 = r17.getContext()
            android.content.res.ColorStateList r1 = e.a.a(r1, r13)
            java.lang.String r2 = "getColorStateList(getCon…, blankActionTextColorId)"
            kotlin.jvm.internal.f0.o(r1, r2)
            r0.setBlankActionTextColor(r1)
        L_0x0129:
            if (r14 == 0) goto L_0x012e
            r0.setBlankActionText((java.lang.CharSequence) r14)
        L_0x012e:
            java.lang.CharSequence r1 = r5.getText()
            java.lang.String r2 = "blankText.text"
            kotlin.jvm.internal.f0.o(r1, r2)
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x013f
            r1 = r10
            goto L_0x0140
        L_0x013f:
            r1 = 0
        L_0x0140:
            r0.setBlankLabelVisibility(r1)
            java.lang.CharSequence r1 = r6.getText()
            java.lang.String r2 = "blankAction.text"
            kotlin.jvm.internal.f0.o(r1, r2)
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x0154
            r3 = r10
            goto L_0x0155
        L_0x0154:
            r3 = 0
        L_0x0155:
            r0.setBlankActionTextVisibility(r3)
            if (r9 == 0) goto L_0x015d
            r0.setLoadingIcon(r9)
        L_0x015d:
            if (r16 == 0) goto L_0x0164
            r1 = r16
            r0.setLoadingLabel((java.lang.CharSequence) r1)
        L_0x0164:
            if (r19 == 0) goto L_0x016b
            r1 = r19
            r0.setLoadingDescription((java.lang.CharSequence) r1)
        L_0x016b:
            r1 = r21
            r0.setLoadingMode(r1)
            r1 = r20
            r0.setPagFilePath(r1)
            r1 = r18
            r0.setLoading(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.blank.TPBlankView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPBlankView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.blankViewStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_BlankView : i11);
    }

    @Nullable
    public final CharSequence getBlankActionText() {
        if (this.M.getVisibility() == 0) {
            return this.M.getText();
        }
        return null;
    }

    @Nullable
    public final CharSequence getBlankLabel() {
        if (this.K.getVisibility() == 0) {
            return this.K.getText();
        }
        return null;
    }

    public final void setActionAsLink(boolean z10) {
        Button button = this.M;
        f0.n(button, "null cannot be cast to non-null type com.tplink.design.button.TPUnderlineButton");
        ((TPUnderlineButton) button).setActionAsLink(z10);
    }

    public final void setBlankActionClickListener(@Nullable View.OnClickListener onClickListener) {
        this.M.setOnClickListener(onClickListener);
    }

    public final void setBlankActionContentDescription(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "contentDescription");
        this.M.setContentDescription(charSequence);
    }

    public void setBlankActionText(@StringRes int i10) {
        this.M.setText(i10);
    }

    public void setBlankActionText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.M.setText(charSequence);
        CharSequence text = this.M.getText();
        f0.o(text, "blankAction.text");
        setBlankActionTextVisibility(text.length() > 0);
    }

    public final void setBlankActionTextAppearance(@StyleRes int i10) {
        TextViewCompat.E(this.M, i10);
    }

    public void setBlankActionTextColor(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "color");
        this.M.setTextColor(colorStateList);
    }

    public final void setBlankActionTextVisibility(boolean z10) {
        this.M.setVisibility(z10 ? 0 : 8);
    }

    public final void setBlankImage(@DrawableRes int i10) {
        this.J.setImageResource(i10);
    }

    public final void setBlankImage(@Nullable Drawable drawable) {
        this.J.setImageDrawable(drawable);
    }

    public final void setBlankImageContentDescription(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "contentDescription");
        this.J.setImportantForAccessibility(1);
        this.J.setContentDescription(charSequence);
    }

    public void setBlankLabel(@StringRes int i10) {
        this.K.setText(i10);
    }

    public void setBlankLabel(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.K.setText(charSequence);
    }

    public final void setBlankLabelAppearance(@StyleRes int i10) {
        TextViewCompat.E(this.K, i10);
    }

    public void setBlankLabelColor(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "color");
        this.K.setTextColor(colorStateList);
    }

    public final void setBlankLabelVisibility(boolean z10) {
        this.K.setVisibility(z10 ? 0 : 8);
    }

    public final void setButtonShowUnderline(boolean z10) {
        Button button = this.M;
        f0.n(button, "null cannot be cast to non-null type com.tplink.design.button.TPUnderlineButton");
        ((TPUnderlineButton) button).setButtonShowUnderline(z10);
    }

    public final void setButtonShowUnderlineHighContrast(boolean z10) {
        Button button = this.M;
        f0.n(button, "null cannot be cast to non-null type com.tplink.design.button.TPUnderlineButton");
        ((TPUnderlineButton) button).setButtonShowUnderlineHighContrast(z10);
    }

    public final void setLoading(boolean z10) {
        View view;
        boolean z11 = false;
        if (z10) {
            this.J.setVisibility(8);
            this.K.setVisibility(8);
            this.M.setVisibility(8);
            this.L.setVisibility(0);
            return;
        }
        this.J.setVisibility(0);
        CharSequence text = this.K.getText();
        f0.o(text, "blankText.text");
        setBlankLabelVisibility(text.length() > 0);
        CharSequence text2 = this.M.getText();
        f0.o(text2, "blankAction.text");
        setBlankActionTextVisibility(text2.length() > 0);
        if ((getVisibility() == 0) && this.L.isAccessibilityFocused()) {
            if (this.K.getVisibility() == 0) {
                view = this.K;
            } else {
                if (this.M.getVisibility() == 0) {
                    z11 = true;
                }
                if (z11) {
                    view = this.M;
                }
            }
            g.b(view);
        }
        this.L.setVisibility(8);
    }

    public final void setLoadingDescription(@StringRes int i10) {
        this.L.setLoadingDescription(i10);
    }

    public final void setLoadingDescription(@Nullable CharSequence charSequence) {
        this.L.setLoadingDescription(charSequence);
    }

    public final void setLoadingIcon(@DrawableRes int i10) {
        this.L.setLoadingIcon(i10);
    }

    public void setLoadingLabel(@StringRes int i10) {
        this.L.setLoadingLabel(i10);
    }

    public void setLoadingLabel(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.L.setLoadingLabel(charSequence);
    }

    public void setLoadingMode(int i10) {
        this.L.setLoadingMode(i10);
    }

    public void setPagFilePath(@Nullable String str) {
        this.L.setPagFilePath(str);
    }
}
