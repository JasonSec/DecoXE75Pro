package com.tplink.design.list;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.button.MaterialButton;
import com.tplink.design.indicator.TPLoadingIndicator;
import e.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\b\b\u0002\u0010@\u001a\u00020\u0004\u0012\b\b\u0002\u0010A\u001a\u00020\u0004¢\u0006\u0004\bB\u0010CJ\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u0004J\u0010\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u0010\u0010\u0013\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010)\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u0010\u0018R\u0018\u00106\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006D"}, d2 = {"Lcom/tplink/design/list/TPListSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "actionText", "", "actionDrawableId", "Lkotlin/d1;", "G", "actionTextRes", "setActionText", "setActionIcon", "Landroid/graphics/drawable/Drawable;", "actionDrawable", "colorRes", "setActionTextColor", "Landroid/content/res/ColorStateList;", "colorStateList", "setActionTextColorStateList", "setActionIconTint", "setActionIconTintColorStateList", "Landroid/view/View$OnClickListener;", "listener", "setActionListener", "Landroid/content/Context;", "I", "Landroid/content/Context;", "context", "Landroid/widget/TextView;", "J", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "title", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "K", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "getTitleLoading", "()Lcom/tplink/design/indicator/TPLoadingIndicator;", "titleLoading", "L", "getActionLoading", "actionLoading", "Lcom/google/android/material/button/MaterialButton;", "M", "Lcom/google/android/material/button/MaterialButton;", "getAction", "()Lcom/google/android/material/button/MaterialButton;", "action", "P", "Landroid/content/res/ColorStateList;", "actionTextColor", "Q", "actionTextAppearance", "S", "actionDrawableTint", "Landroid/graphics/PorterDuff$Mode;", "W", "Landroid/graphics/PorterDuff$Mode;", "actionDrawableTintMode", "b1", "Landroid/view/View$OnClickListener;", "actionClickListener", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
@SuppressLint({"RestrictedApi"})
public class TPListSectionView extends ConstraintLayout {

    /* renamed from: i1  reason: collision with root package name */
    private static c f46407i1;
    @NotNull
    private Context I;
    @NotNull
    private final TextView J;
    @NotNull
    private final TPLoadingIndicator K;
    @NotNull
    private final TPLoadingIndicator L;
    @NotNull
    private final MaterialButton M;
    @Nullable
    private ColorStateList P;
    private int Q;
    @Nullable
    private ColorStateList S;
    @NotNull
    private PorterDuff.Mode W;
    @Nullable

    /* renamed from: b1  reason: collision with root package name */
    private View.OnClickListener f46408b1;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListSectionView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TPListSectionView(@org.jetbrains.annotations.NotNull android.content.Context r17, @org.jetbrains.annotations.Nullable android.util.AttributeSet r18, int r19, int r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            java.lang.String r5 = "context"
            kotlin.jvm.internal.f0.p(r1, r5)
            android.content.Context r5 = yb.b.a(r17, r18, r19, r20)
            r0.<init>(r5, r2, r3, r4)
            r0.I = r1
            android.content.Context r1 = r16.getContext()
            java.lang.String r5 = "getContext()"
            kotlin.jvm.internal.f0.o(r1, r5)
            r0.I = r1
            android.content.Context r1 = r16.getContext()
            int r5 = pb.b.k.tpds_list_section_view
            android.view.View.inflate(r1, r5, r0)
            int r1 = pb.b.h.title
            android.view.View r1 = r0.findViewById(r1)
            java.lang.String r5 = "findViewById(R.id.title)"
            kotlin.jvm.internal.f0.o(r1, r5)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0.J = r1
            int r5 = pb.b.h.title_loading
            android.view.View r5 = r0.findViewById(r5)
            java.lang.String r6 = "findViewById(R.id.title_loading)"
            kotlin.jvm.internal.f0.o(r5, r6)
            com.tplink.design.indicator.TPLoadingIndicator r5 = (com.tplink.design.indicator.TPLoadingIndicator) r5
            r0.K = r5
            int r6 = pb.b.h.loading
            android.view.View r6 = r0.findViewById(r6)
            java.lang.String r7 = "findViewById(R.id.loading)"
            kotlin.jvm.internal.f0.o(r6, r7)
            com.tplink.design.indicator.TPLoadingIndicator r6 = (com.tplink.design.indicator.TPLoadingIndicator) r6
            r0.L = r6
            int r7 = pb.b.h.action
            android.view.View r7 = r0.findViewById(r7)
            java.lang.String r8 = "findViewById(R.id.action)"
            kotlin.jvm.internal.f0.o(r7, r8)
            com.google.android.material.button.MaterialButton r7 = (com.google.android.material.button.MaterialButton) r7
            r0.M = r7
            android.content.Context r7 = r16.getContext()
            int[] r8 = pb.b.q.TPListSectionView
            android.content.res.TypedArray r3 = r7.obtainStyledAttributes(r2, r8, r3, r4)
            java.lang.String r4 = "getContext().obtainStyle…tr, defStyleRes\n        )"
            kotlin.jvm.internal.f0.o(r3, r4)
            int r4 = pb.b.q.TPListSectionView_itemActionLoadingIcon
            boolean r7 = r3.hasValue(r4)
            r8 = -1
            int r4 = r3.getResourceId(r4, r8)
            if (r4 == r8) goto L_0x008d
            android.content.Context r9 = r16.getContext()
            android.graphics.drawable.Drawable r4 = e.a.b(r9, r4)
            goto L_0x008e
        L_0x008d:
            r4 = 0
        L_0x008e:
            int r9 = pb.b.q.TPListSectionView_loadingIndicatorStyle
            int r10 = pb.b.p.Widget_TPDesign_LoadingIndicator
            int r9 = r3.getResourceId(r9, r10)
            int r10 = pb.b.q.TPListSectionView_itemTitle
            java.lang.String r10 = r3.getString(r10)
            int r11 = pb.b.q.TPListSectionView_itemTitleTextColor
            android.content.res.ColorStateList r11 = r3.getColorStateList(r11)
            int r12 = pb.b.q.TPListSectionView_itemTitleTextAppearance
            r13 = 0
            int r12 = r3.getResourceId(r12, r13)
            int r14 = pb.b.q.TPListSectionView_itemAction
            java.lang.String r14 = r3.getString(r14)
            int r15 = pb.b.q.TPListSectionView_itemActionTextColor
            android.content.res.ColorStateList r15 = r3.getColorStateList(r15)
            r0.P = r15
            int r15 = pb.b.q.TPListSectionView_itemActionTextAppearance
            int r15 = r3.getResourceId(r15, r13)
            r0.Q = r15
            int r15 = pb.b.q.TPListSectionView_itemActionDrawableTint
            android.content.res.ColorStateList r15 = r3.getColorStateList(r15)
            r0.S = r15
            int r15 = pb.b.q.TPListSectionView_itemActionDrawableTintMode
            int r15 = r3.getInt(r15, r8)
            android.graphics.PorterDuff$Mode r13 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r13 = com.google.android.material.internal.j0.r(r15, r13)
            java.lang.String r15 = "parseTintMode(\n         …uff.Mode.SRC_IN\n        )"
            kotlin.jvm.internal.f0.o(r13, r15)
            r0.W = r13
            int r13 = pb.b.q.TPListSectionView_itemActionDrawable
            int r8 = r3.getResourceId(r13, r8)
            r3.recycle()
            if (r7 == 0) goto L_0x00eb
            r6.setLoadingIcon((android.graphics.drawable.Drawable) r4)
            r5.setLoadingIcon((android.graphics.drawable.Drawable) r4)
        L_0x00eb:
            android.content.Context r3 = r16.getContext()
            int[] r4 = pb.b.q.TPLoadingIndicator
            r7 = 0
            android.content.res.TypedArray r2 = r3.obtainStyledAttributes(r2, r4, r7, r9)
            java.lang.String r3 = "getContext().obtainStyle… indicatorStyle\n        )"
            kotlin.jvm.internal.f0.o(r2, r3)
            int r3 = pb.b.q.TPLoadingIndicator_loadingPagFile
            java.lang.String r3 = r2.getString(r3)
            int r4 = pb.b.q.TPLoadingIndicator_loadingMode
            int r4 = r2.getInt(r4, r7)
            r2.recycle()
            r6.setPagFilePath(r3)
            r6.setLoadingMode(r4)
            r5.setPagFilePath(r3)
            r5.setLoadingMode(r4)
            if (r12 <= 0) goto L_0x011b
            androidx.core.widget.TextViewCompat.E(r1, r12)
        L_0x011b:
            if (r11 == 0) goto L_0x0120
            r1.setTextColor(r11)
        L_0x0120:
            r1.setText(r10)
            r0.G(r14, r8)
            com.tplink.design.util.accessibility.d r1 = com.tplink.design.util.accessibility.g.g(r1)
            r1.t()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPListSectionView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPListSectionView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.listSectionViewStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_List_Section : i11);
    }

    private final void G(String str, int i10) {
        this.M.setTextAlignment(4);
        int i11 = this.Q;
        if (i11 > 0) {
            TextViewCompat.E(this.M, i11);
        }
        setActionTextColorStateList(this.P);
        this.M.setIconTintMode(this.W);
        boolean z10 = false;
        this.M.setIconPadding(0);
        this.M.setIconSize(0);
        setActionIconTintColorStateList(this.S);
        if (str == null || str.length() == 0) {
            z10 = true;
        }
        if (!z10) {
            setActionText(str);
        } else if (i10 != -1) {
            setActionIcon(i10);
        } else {
            this.M.setVisibility(8);
        }
        this.M.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void H(TPListSectionView tPListSectionView, View view) {
        if (f46407i1 == null) {
            f46407i1 = new c();
        }
        if (!f46407i1.b(d.b("com/tplink/design/list/TPListSectionView", "setActionView$lambda$0", new Object[]{view}))) {
            f0.p(tPListSectionView, "this$0");
            View.OnClickListener onClickListener = tPListSectionView.f46408b1;
            if (onClickListener != null) {
                f0.m(onClickListener);
                onClickListener.onClick(view);
            }
        }
    }

    @NotNull
    public final MaterialButton getAction() {
        return this.M;
    }

    @NotNull
    public final TPLoadingIndicator getActionLoading() {
        return this.L;
    }

    @NotNull
    public final TextView getTitle() {
        return this.J;
    }

    @NotNull
    public final TPLoadingIndicator getTitleLoading() {
        return this.K;
    }

    public void setActionIcon(int i10) {
        setActionIcon(i10 != -1 ? a.b(this.I, i10) : null);
    }

    public final void setActionIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            if (this.M.getVisibility() != 0) {
                this.M.setVisibility(0);
            }
            this.M.setIcon(drawable);
            this.M.setText("");
        }
    }

    public void setActionIconTint(int i10) {
        setActionIconTintColorStateList(ContextCompat.getColorStateList(this.I, i10));
    }

    public final void setActionIconTintColorStateList(@Nullable ColorStateList colorStateList) {
        this.S = colorStateList;
        this.M.setIconTint(colorStateList);
    }

    public final void setActionListener(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f46408b1 = onClickListener;
    }

    public final void setActionText(@StringRes int i10) {
        if (this.M.getVisibility() != 0) {
            this.M.setVisibility(0);
        }
        this.M.setText(i10);
        this.M.setIcon((Drawable) null);
    }

    public final void setActionText(@Nullable String str) {
        if (!(str == null || str.length() == 0)) {
            if (this.M.getVisibility() != 0) {
                this.M.setVisibility(0);
            }
            this.M.setText(str);
            this.M.setIcon((Drawable) null);
        }
    }

    public void setActionTextColor(int i10) {
        setActionTextColorStateList(ContextCompat.getColorStateList(this.I, i10));
    }

    public final void setActionTextColorStateList(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.P = colorStateList;
            this.M.setTextColor(colorStateList);
        }
    }
}
