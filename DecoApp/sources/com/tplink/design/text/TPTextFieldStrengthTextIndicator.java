package com.tplink.design.text;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.util.accessibility.g;
import com.tplink.design.util.accessibility.h;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 F2\u00020\u0001:\u0001GB'\b\u0007\u0012\u0006\u0010!\u001a\u00020\u001f\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@\u0012\b\b\u0002\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\r\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0010\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0011\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0012\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0013\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0014\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0007J\u0006\u0010\u001e\u001a\u00020\u0007R\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010 R$\u0010'\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010*\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010-\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R$\u00100\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\"\u001a\u0004\b.\u0010$\"\u0004\b/\u0010&R$\u00104\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u0010\"\u001a\u0004\b2\u0010$\"\u0004\b3\u0010&RR\u0010?\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\n058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006H"}, d2 = {"Lcom/tplink/design/text/TPTextFieldStrengthTextIndicator;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/d1;", "L", "Landroid/widget/TextView;", "item", "K", "", "s", "N", "", "checked", "M", "H", "I", "J", "setIndicatorSummaryText", "setUppercaseLetterItemText", "setLowercaseLetterItemText", "setNumberItemText", "setSpecialSymbolItemText", "setUppercaseLetterItemChecked", "setLowercaseLetterItemChecked", "setNumberItemChecked", "setSpecialSymbolItemChecked", "", "symbolDigits", "setSpecialSymbolDigitsPatter", "pwd", "O", "getIndicatorDescription", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Landroid/widget/TextView;", "getIndicatorSummaryTv", "()Landroid/widget/TextView;", "setIndicatorSummaryTv", "(Landroid/widget/TextView;)V", "indicatorSummaryTv", "getUppercaseLetterTv", "setUppercaseLetterTv", "uppercaseLetterTv", "getLowercaseLetterTv", "setLowercaseLetterTv", "lowercaseLetterTv", "getNumberTv", "setNumberTv", "numberTv", "P", "getSpecialSymbolTv", "setSpecialSymbolTv", "specialSymbolTv", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "textView", "Q", "Lgm/p;", "getExcludeMethodOfIndicatorItemChecked", "()Lgm/p;", "setExcludeMethodOfIndicatorItemChecked", "(Lgm/p;)V", "excludeMethodOfIndicatorItemChecked", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "S", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPTextFieldStrengthTextIndicator extends ConstraintLayout {
    @NotNull
    public static final a S = new a((u) null);
    @NotNull
    private static final String W = "[A-Z]";
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    private static final String f46816b1 = "[a-z]";
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    private static final String f46817i1 = "[0-9]";
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private static final String f46818v1 = "^(?=.*?[\\x21-\\x2F\\x3A-\\x40\\x5B-\\x60\\x7B-\\x7E]).+$";

    /* renamed from: x1  reason: collision with root package name */
    private static final long f46819x1 = 150;
    @NotNull
    private Context I;
    @Nullable
    private TextView J;
    @Nullable
    private TextView K;
    @Nullable
    private TextView L;
    @Nullable
    private TextView M;
    @Nullable
    private TextView P;
    @NotNull
    private p<? super TextView, ? super CharSequence, Boolean> Q;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/design/text/TPTextFieldStrengthTextIndicator$a;", "", "", "ANNOUNCE_DELAY", "J", "", "PASSWORD_LOWERCASE_PATTER", "Ljava/lang/String;", "PASSWORD_NUMBER_PATTER", "PASSWORD_SPECIAL_SYMBOL_PATTER", "PASSWORD_UPPERCASE_PATTER", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextFieldStrengthTextIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextFieldStrengthTextIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextFieldStrengthTextIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.I = context;
        this.Q = TPTextFieldStrengthTextIndicator$excludeMethodOfIndicatorItemChecked$1.f46820a;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.I = context2;
        L();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPTextFieldStrengthTextIndicator(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final CharSequence H(TextView textView) {
        boolean z10 = false;
        if (textView != null) {
            if (textView.getVisibility() == 0) {
                z10 = true;
            }
        }
        CharSequence charSequence = "";
        if (!z10) {
            return charSequence;
        }
        CharSequence text = textView.getText();
        if (text != null) {
            charSequence = text;
        }
        return charSequence.toString();
    }

    /* access modifiers changed from: private */
    public final CharSequence I(TextView textView) {
        String str;
        if (textView.isSelected()) {
            str = this.I.getString(b.o.tpds_textfield_input_indiacator_text_meet, new Object[]{textView.getText().toString()});
        } else {
            str = this.I.getString(b.o.tpds_textfield_input_indiacator_text_not_meet, new Object[]{textView.getText().toString()});
        }
        f0.o(str, "{\n            context.ge…ext.toString())\n        }");
        return str;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0016  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0077  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.CharSequence J(android.widget.TextView r7) {
        /*
            r6 = this;
            android.widget.TextView r0 = r6.K
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0013
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x000e
            r0 = r1
            goto L_0x000f
        L_0x000e:
            r0 = r2
        L_0x000f:
            if (r0 != r1) goto L_0x0013
            r0 = r1
            goto L_0x0014
        L_0x0013:
            r0 = r2
        L_0x0014:
            if (r0 == 0) goto L_0x0023
            android.widget.TextView r0 = r6.K
            boolean r0 = kotlin.jvm.internal.f0.g(r7, r0)
            if (r0 == 0) goto L_0x0020
            r0 = r1
            goto L_0x0024
        L_0x0020:
            r0 = r1
            r3 = r2
            goto L_0x0025
        L_0x0023:
            r0 = r2
        L_0x0024:
            r3 = r0
        L_0x0025:
            android.widget.TextView r4 = r6.L
            if (r4 == 0) goto L_0x0036
            int r4 = r4.getVisibility()
            if (r4 != 0) goto L_0x0031
            r4 = r1
            goto L_0x0032
        L_0x0031:
            r4 = r2
        L_0x0032:
            if (r4 != r1) goto L_0x0036
            r4 = r1
            goto L_0x0037
        L_0x0036:
            r4 = r2
        L_0x0037:
            if (r4 == 0) goto L_0x0044
            int r0 = r0 + 1
            android.widget.TextView r4 = r6.L
            boolean r4 = kotlin.jvm.internal.f0.g(r7, r4)
            if (r4 == 0) goto L_0x0044
            r3 = r0
        L_0x0044:
            android.widget.TextView r4 = r6.M
            if (r4 == 0) goto L_0x0055
            int r4 = r4.getVisibility()
            if (r4 != 0) goto L_0x0050
            r4 = r1
            goto L_0x0051
        L_0x0050:
            r4 = r2
        L_0x0051:
            if (r4 != r1) goto L_0x0055
            r4 = r1
            goto L_0x0056
        L_0x0055:
            r4 = r2
        L_0x0056:
            if (r4 == 0) goto L_0x0063
            int r0 = r0 + 1
            android.widget.TextView r4 = r6.M
            boolean r4 = kotlin.jvm.internal.f0.g(r7, r4)
            if (r4 == 0) goto L_0x0063
            r3 = r0
        L_0x0063:
            android.widget.TextView r4 = r6.P
            if (r4 == 0) goto L_0x0074
            int r4 = r4.getVisibility()
            if (r4 != 0) goto L_0x006f
            r4 = r1
            goto L_0x0070
        L_0x006f:
            r4 = r2
        L_0x0070:
            if (r4 != r1) goto L_0x0074
            r4 = r1
            goto L_0x0075
        L_0x0074:
            r4 = r2
        L_0x0075:
            if (r4 == 0) goto L_0x0082
            int r0 = r0 + 1
            android.widget.TextView r4 = r6.P
            boolean r7 = kotlin.jvm.internal.f0.g(r7, r4)
            if (r7 == 0) goto L_0x0082
            r3 = r0
        L_0x0082:
            android.content.Context r7 = r6.I
            int r4 = pb.b.o.tpds_steptext_index_content_point
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5[r2] = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5[r1] = r0
            java.lang.String r7 = r7.getString(r4, r5)
            java.lang.String r0 = "context.getString(R.stri…tent_point, index, total)"
            kotlin.jvm.internal.f0.o(r7, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.text.TPTextFieldStrengthTextIndicator.J(android.widget.TextView):java.lang.CharSequence");
    }

    private final void K(TextView textView) {
        g.g(textView).r(new TPTextFieldStrengthTextIndicator$initAccessibility$1$1(this, textView));
    }

    private final void L() {
        View.inflate(this.I, b.k.tpds_text_field_strength_text_indicator, this);
        this.J = (TextView) findViewById(b.h.indicator_summary_tv);
        this.K = (TextView) findViewById(b.h.uppercase_letter_tv);
        this.L = (TextView) findViewById(b.h.lowercase_letter_tv);
        this.M = (TextView) findViewById(b.h.number_tv);
        this.P = (TextView) findViewById(b.h.special_symbol_tv);
        setUppercaseLetterItemChecked(false);
        setLowercaseLetterItemChecked(false);
        setNumberItemChecked(false);
        setSpecialSymbolItemChecked(false);
        TextView textView = this.K;
        if (textView != null) {
            textView.setTag(W);
        }
        TextView textView2 = this.L;
        if (textView2 != null) {
            textView2.setTag(f46816b1);
        }
        TextView textView3 = this.M;
        if (textView3 != null) {
            textView3.setTag(f46817i1);
        }
        TextView textView4 = this.P;
        if (textView4 != null) {
            textView4.setTag(f46818v1);
        }
        TextView textView5 = this.K;
        if (textView5 != null) {
            K(textView5);
        }
        TextView textView6 = this.L;
        if (textView6 != null) {
            K(textView6);
        }
        TextView textView7 = this.M;
        if (textView7 != null) {
            K(textView7);
        }
        TextView textView8 = this.P;
        if (textView8 != null) {
            K(textView8);
        }
    }

    private final void M(TextView textView, boolean z10) {
        if (textView.isSelected() != z10) {
            textView.setSelected(z10);
            if (g.q(this.I)) {
                boolean z11 = true;
                if (getVisibility() == 0) {
                    if (textView.getVisibility() != 0) {
                        z11 = false;
                    }
                    if (z11) {
                        postDelayed(new h(this, I(textView)), 150);
                    }
                }
            }
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(z10 ? b.g.tpds_ic_check : b.g.tpds_indicator_secondary, 0, 0, 0);
    }

    private final void N(TextView textView, CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(charSequence);
    }

    public final void O(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "pwd");
        for (TextView textView : CollectionsKt__CollectionsKt.s(this.K, this.L, this.M, this.P)) {
            if (textView != null) {
                M(textView, this.Q.invoke(textView, charSequence).booleanValue());
            }
        }
    }

    @NotNull
    public final p<TextView, CharSequence, Boolean> getExcludeMethodOfIndicatorItemChecked() {
        return this.Q;
    }

    @NotNull
    public final CharSequence getIndicatorDescription() {
        CharSequence H = H(this.J);
        return g.t(new String[]{H.toString(), g.u(new String[]{H(this.K).toString(), H(this.L).toString(), H(this.M).toString(), H(this.P).toString()}, (Boolean) null, 2, (Object) null)}, Boolean.TRUE);
    }

    @Nullable
    public final TextView getIndicatorSummaryTv() {
        return this.J;
    }

    @Nullable
    public final TextView getLowercaseLetterTv() {
        return this.L;
    }

    @Nullable
    public final TextView getNumberTv() {
        return this.M;
    }

    @Nullable
    public final TextView getSpecialSymbolTv() {
        return this.P;
    }

    @Nullable
    public final TextView getUppercaseLetterTv() {
        return this.K;
    }

    public final void setExcludeMethodOfIndicatorItemChecked(@NotNull p<? super TextView, ? super CharSequence, Boolean> pVar) {
        f0.p(pVar, "<set-?>");
        this.Q = pVar;
    }

    public final void setIndicatorSummaryText(@Nullable CharSequence charSequence) {
        TextView textView = this.J;
        if (textView != null) {
            N(textView, charSequence);
        }
    }

    public final void setIndicatorSummaryTv(@Nullable TextView textView) {
        this.J = textView;
    }

    public final void setLowercaseLetterItemChecked(boolean z10) {
        TextView textView = this.L;
        if (textView != null) {
            M(textView, z10);
        }
    }

    public final void setLowercaseLetterItemText(@Nullable CharSequence charSequence) {
        TextView textView = this.L;
        if (textView != null) {
            N(textView, charSequence);
        }
    }

    public final void setLowercaseLetterTv(@Nullable TextView textView) {
        this.L = textView;
    }

    public final void setNumberItemChecked(boolean z10) {
        TextView textView = this.M;
        if (textView != null) {
            M(textView, z10);
        }
    }

    public final void setNumberItemText(@Nullable CharSequence charSequence) {
        TextView textView = this.M;
        if (textView != null) {
            N(textView, charSequence);
        }
    }

    public final void setNumberTv(@Nullable TextView textView) {
        this.M = textView;
    }

    public final void setSpecialSymbolDigitsPatter(@NotNull String str) {
        f0.p(str, "symbolDigits");
        TextView textView = this.P;
        if (textView != null) {
            textView.setTag(str);
        }
    }

    public final void setSpecialSymbolItemChecked(boolean z10) {
        TextView textView = this.P;
        if (textView != null) {
            M(textView, z10);
        }
    }

    public final void setSpecialSymbolItemText(@Nullable CharSequence charSequence) {
        TextView textView = this.P;
        if (textView != null) {
            N(textView, charSequence);
        }
    }

    public final void setSpecialSymbolTv(@Nullable TextView textView) {
        this.P = textView;
    }

    public final void setUppercaseLetterItemChecked(boolean z10) {
        TextView textView = this.K;
        if (textView != null) {
            M(textView, z10);
        }
    }

    public final void setUppercaseLetterItemText(@Nullable CharSequence charSequence) {
        TextView textView = this.K;
        if (textView != null) {
            N(textView, charSequence);
        }
    }

    public final void setUppercaseLetterTv(@Nullable TextView textView) {
        this.K = textView;
    }
}
