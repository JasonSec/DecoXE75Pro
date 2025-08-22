package com.tplink.design.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.google.android.material.button.MaterialButton;
import com.tplink.design.util.accessibility.d;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import yb.g;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001<B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u00109\u001a\u00020\u000b¢\u0006\u0004\b:\u0010;J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002JP\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000b2\b\b\u0001\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0002J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0002J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0002J\u001c\u0010\u001f\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0004J\b\u0010\"\u001a\u00020\u0002H\u0016J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0016J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0016J\n\u0010*\u001a\u0004\u0018\u00010)H\u0014J\b\u0010+\u001a\u00020\u001bH\u0016J\u0012\u0010-\u001a\u00020\u000b2\b\b\u0001\u0010,\u001a\u00020\u000bH\u0014R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00104\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u00106\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u0010/¨\u0006="}, d2 = {"Lcom/tplink/design/button/TPUnderlineButton;", "Lcom/google/android/material/button/MaterialButton;", "", "t", "Lkotlin/d1;", "u", "", "getVisitedState", "Landroid/content/Context;", "context", "sampleText", "", "startIndex", "endIndex", "underline", "primaryColor", "secondaryColor", "Landroid/view/View$OnClickListener;", "listener", "Landroid/text/SpannableString;", "q", "isLink", "setActionAsLink", "showUnderLine", "setButtonShowUnderline", "showUnderLineHighContrast", "setButtonShowUnderlineHighContrast", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "attrResId", "r", "performClick", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "Landroid/view/accessibility/AccessibilityEvent;", "accessibilityEvent", "onInitializeAccessibilityEvent", "Landroid/content/res/ColorStateList;", "getTextColorStateList", "getAccessibilityClassName", "color", "s", "B", "Z", "markAsLink", "C", "buttonShowUnderline", "D", "buttonShowUnderlineHighContrast", "E", "visited", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPUnderlineButton extends MaterialButton {
    private static c F;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\"\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016B!\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0018J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\n\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/tplink/design/button/TPUnderlineButton$a;", "Landroid/text/style/ClickableSpan;", "", "isSelected", "Lkotlin/d1;", "a", "Landroid/text/TextPaint;", "ds", "updateDrawState", "Z", "mIsPressed", "b", "mIsUnderLine", "", "c", "I", "mNormalTextColor", "d", "mPressedTextColor", "normalTextColor", "pressedTextColor", "<init>", "(II)V", "isUnderLine", "(IIZ)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    private static abstract class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        private boolean f46154a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f46155b;

        /* renamed from: c  reason: collision with root package name */
        private final int f46156c;

        /* renamed from: d  reason: collision with root package name */
        private final int f46157d;

        public a(int i10, int i11) {
            this.f46156c = i10;
            this.f46157d = i11;
            this.f46155b = false;
        }

        public a(int i10, int i11, boolean z10) {
            this.f46156c = i10;
            this.f46157d = i11;
            this.f46155b = z10;
        }

        public final void a(boolean z10) {
            this.f46154a = z10;
        }

        public void updateDrawState(@NotNull TextPaint textPaint) {
            f0.p(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f46154a ? this.f46157d : this.f46156c);
            textPaint.setUnderlineText(this.f46155b);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/design/button/TPUnderlineButton$b", "Lcom/tplink/design/button/TPUnderlineButton$a;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends a {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View.OnClickListener f46158e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(boolean z10, View.OnClickListener onClickListener, int i10, int i11) {
            super(i10, i11, z10);
            this.f46158e = onClickListener;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f46158e.onClick(view);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPUnderlineButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPUnderlineButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPUnderlineButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.D = true;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, b.q.TPUnderlineButton, i10, 0);
        try {
            this.B = obtainStyledAttributes.getBoolean(b.q.TPUnderlineButton_markAsLink, false);
            this.C = obtainStyledAttributes.getBoolean(b.q.TPUnderlineButton_buttonShowUnderline, false);
            this.D = obtainStyledAttributes.getBoolean(b.q.TPUnderlineButton_buttonShowUnderlineHighContrast, true);
            setTypeface(this.C ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            u();
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPUnderlineButton(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.borderlessButtonStyle : i10);
    }

    /* access modifiers changed from: private */
    public final String getVisitedState() {
        if (!this.E) {
            return "";
        }
        String string = getContext().getString(b.o.tpds_visited);
        f0.o(string, "{\n            context.ge…g.tpds_visited)\n        }");
        return string;
    }

    private final SpannableString q(Context context, String str, int i10, int i11, boolean z10, @ColorRes int i12, @ColorRes int i13, View.OnClickListener onClickListener) {
        SpannableString spannableString = new SpannableString(str);
        if (onClickListener != null) {
            spannableString.setSpan(new b(z10, onClickListener, s(i12), s(i13)), i10, i11, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        return spannableString;
    }

    private final boolean t() {
        return g.f53357a.f() ? this.D : this.C;
    }

    private final void u() {
        CharSequence text = getText();
        if (text == null || text.length() == 0) {
            return;
        }
        if (this.B) {
            Context context = getContext();
            f0.o(context, "context");
            super.setText(q(context, getText().toString(), 0, getText().length(), true, r(16842907), r(16842907), new i(this)), TextView.BufferType.NORMAL);
            this.E = false;
            d h10 = com.tplink.design.util.accessibility.g.g(this).r(new TPUnderlineButton$judgeConvertTextToSpan$1(this)).h(new TPUnderlineButton$judgeConvertTextToSpan$2(this));
            String name = TextView.class.getName();
            f0.o(name, "TextView::class.java.name");
            h10.n(name);
            return;
        }
        setTextColor(getTextColorStateList());
        setPaintFlags(t() ? getPaintFlags() | 8 : getPaintFlags() & -9);
    }

    /* access modifiers changed from: private */
    public static final void v(TPUnderlineButton tPUnderlineButton, View view) {
        if (F == null) {
            F = new c();
        }
        if (!F.b(sb.d.b("com/tplink/design/button/TPUnderlineButton", "judgeConvertTextToSpan$lambda$1", new Object[]{view}))) {
            f0.p(tPUnderlineButton, "this$0");
            tPUnderlineButton.performClick();
        }
    }

    @NotNull
    public CharSequence getAccessibilityClassName() {
        CharSequence accessibilityClassName;
        String str;
        if (this.B) {
            accessibilityClassName = TextView.class.getName();
            str = "TextView::class.java.name";
        } else {
            accessibilityClassName = super.getAccessibilityClassName();
            str = "super.getAccessibilityClassName()";
        }
        f0.o(accessibilityClassName, str);
        return accessibilityClassName;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public ColorStateList getTextColorStateList() {
        return ContextCompat.getColorStateList(getContext(), r(16842907));
    }

    public void onInitializeAccessibilityEvent(@NotNull AccessibilityEvent accessibilityEvent) {
        f0.p(accessibilityEvent, "accessibilityEvent");
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getAccessibilityClassName());
    }

    public void onInitializeAccessibilityNodeInfo(@NotNull AccessibilityNodeInfo accessibilityNodeInfo) {
        f0.p(accessibilityNodeInfo, "info");
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
    }

    public boolean performClick() {
        if (this.B) {
            this.E = true;
        }
        return super.performClick();
    }

    /* access modifiers changed from: protected */
    public final int r(int i10) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    /* access modifiers changed from: protected */
    public int s(@ColorRes int i10) {
        return ContextCompat.getColor(getContext(), i10);
    }

    public final void setActionAsLink(boolean z10) {
        this.B = z10;
        u();
    }

    public final void setButtonShowUnderline(boolean z10) {
        this.C = z10;
        u();
    }

    public final void setButtonShowUnderlineHighContrast(boolean z10) {
        this.D = z10;
        u();
    }

    public void setText(@Nullable CharSequence charSequence, @Nullable TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        u();
    }
}
