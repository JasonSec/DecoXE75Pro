package com.tplink.design.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00062\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010,\u001a\u00020)\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\b\b\u0002\u0010;\u001a\u00020\u0010¢\u0006\u0004\b<\u0010=J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\n\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ8\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u00102\b\b\u0001\u0010\u0015\u001a\u00020\u00102\b\b\u0001\u0010\u0016\u001a\u00020\u00102\b\b\u0001\u0010\u0017\u001a\u00020\u00102\b\b\u0001\u0010\u0018\u001a\u00020\u0010J8\u0010\u0019\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u000eJ>\u0010(\u001a\u00020\u000226\u0010'\u001a2\u0012\u0013\u0012\u00110\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u000b0!R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u00106¨\u0006>"}, d2 = {"Lcom/tplink/design/text/TPIndicatorTextField;", "Lcom/tplink/design/text/TPTextField;", "Lkotlin/d1;", "e", "Landroid/content/res/TypedArray;", "ta", "f", "", "getExtrasLabel", "errorText", "setError", "", "isShow", "g", "", "level", "", "score", "setIndicator", "h", "summaryTextRes", "uppercaseLetterTextRes", "lowercaseLetterTextRes", "numberTextRes", "specialSymbolTextRes", "setPasswordTextIndicator", "summaryText", "uppercaseLetterText", "lowercaseLetterText", "numberText", "specialSymbolText", "symbolDigits", "setTextIndicatorSymbolDigitsPatter", "Lkotlin/Function2;", "Landroid/widget/TextView;", "Lkotlin/ParameterName;", "name", "textView", "pwd", "excludeMethod", "setExcludeMethodOfIndicatorItemChecked", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/design/text/TPTextFieldStrengthIndicator;", "b", "Lcom/tplink/design/text/TPTextFieldStrengthIndicator;", "strengthIndicator", "Lcom/tplink/design/text/TPTextFieldStrengthTextIndicator;", "c", "Lcom/tplink/design/text/TPTextFieldStrengthTextIndicator;", "passwordTextIndicator", "d", "I", "indicatorMode", "indicatorDefaultDesc", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPIndicatorTextField extends TPTextField {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f46777f = new a((u) null);

    /* renamed from: g  reason: collision with root package name */
    private static final int f46778g = 0;

    /* renamed from: h  reason: collision with root package name */
    private static final int f46779h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static final double f46780i = 0.5d;

    /* renamed from: j  reason: collision with root package name */
    private static final int f46781j = 6;

    /* renamed from: k  reason: collision with root package name */
    private static final int f46782k = 8;

    /* renamed from: l  reason: collision with root package name */
    private static final int f46783l = 14;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Context f46784a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final TPTextFieldStrengthIndicator f46785b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextFieldStrengthTextIndicator f46786c;

    /* renamed from: d  reason: collision with root package name */
    private int f46787d;

    /* renamed from: e  reason: collision with root package name */
    private int f46788e;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/tplink/design/text/TPIndicatorTextField$a;", "", "", "DIMEN_0_5", "D", "", "DIMEN_14", "I", "DIMEN_6", "DIMEN_8", "INDICATOR_PROGRESS", "INDICATOR_TEXT", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/design/text/TPIndicatorTextField$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPIndicatorTextField f46789a;

        b(TPIndicatorTextField tPIndicatorTextField) {
            this.f46789a = tPIndicatorTextField;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f46789a.f46786c.O(String.valueOf(editable));
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPIndicatorTextField(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPIndicatorTextField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPIndicatorTextField(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f46784a = context;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.f46784a = context2;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPIndicatorTextField);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…ble.TPIndicatorTextField)");
        this.f46785b = new TPTextFieldStrengthIndicator(this.f46784a, (AttributeSet) null, 0, 6, (u) null);
        this.f46786c = new TPTextFieldStrengthTextIndicator(this.f46784a, (AttributeSet) null, 0, 6, (u) null);
        this.f46787d = obtainStyledAttributes.getInt(b.q.TPIndicatorTextField_indicatorMode, 0);
        this.f46788e = obtainStyledAttributes.getResourceId(b.q.TPIndicatorTextField_indicatorDefaultContentDescription, 0);
        e();
        f(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPIndicatorTextField(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.textInputStyle : i10);
    }

    private final void e() {
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, -2);
        bVar.topMargin = (int) (((double) (((float) 6) * this.f46784a.getResources().getDisplayMetrics().density)) + 0.5d);
        int i10 = 8;
        bVar.bottomMargin = (int) (((double) (((float) 8) * this.f46784a.getResources().getDisplayMetrics().density)) + 0.5d);
        this.f46785b.setLayoutParams(bVar);
        this.f46785b.setId(b.h.tpds_textfield_indicator_progress);
        View rootView = super.getRootView();
        f0.n(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) rootView;
        if (viewGroup.getChildCount() > 1) {
            View childAt = viewGroup.getChildAt(1);
            f0.n(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
            View childAt2 = ((LinearLayout) childAt).getChildAt(0);
            f0.n(childAt2, "null cannot be cast to non-null type android.widget.FrameLayout");
            viewGroup = (FrameLayout) childAt2;
        }
        viewGroup.addView(this.f46785b);
        TPTextFieldStrengthIndicator tPTextFieldStrengthIndicator = this.f46785b;
        if (this.f46787d == 0) {
            i10 = 0;
        }
        tPTextFieldStrengthIndicator.setVisibility(i10);
        this.f46785b.setAccessibilityLiveRegion(1);
    }

    private final void f(TypedArray typedArray) {
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, -2);
        bVar.topMargin = (int) (((double) (((float) 2) * this.f46784a.getResources().getDisplayMetrics().density)) + 0.5d);
        bVar.bottomMargin = (int) (((double) (((float) 14) * this.f46784a.getResources().getDisplayMetrics().density)) + 0.5d);
        bVar.f7599j = b.h.text_input_edit_text;
        int i10 = 0;
        bVar.f7603l = 0;
        this.f46786c.setLayoutParams(bVar);
        this.f46786c.setId(b.h.tpds_textfield_indicator_text);
        addView(this.f46786c);
        TPTextFieldStrengthTextIndicator tPTextFieldStrengthTextIndicator = this.f46786c;
        boolean z10 = true;
        if (1 != this.f46787d) {
            z10 = false;
        }
        if (!z10) {
            i10 = 8;
        }
        tPTextFieldStrengthTextIndicator.setVisibility(i10);
        this.f46786c.setIndicatorSummaryText(typedArray.getText(b.q.TPIndicatorTextField_summaryText));
        this.f46786c.setUppercaseLetterItemText(typedArray.getText(b.q.TPIndicatorTextField_uppercaseLetterText));
        this.f46786c.setLowercaseLetterItemText(typedArray.getText(b.q.TPIndicatorTextField_lowercaseLetterText));
        this.f46786c.setNumberItemText(typedArray.getText(b.q.TPIndicatorTextField_numberText));
        this.f46786c.setSpecialSymbolItemText(typedArray.getText(b.q.TPIndicatorTextField_specialSymbolText));
        addTextChangedListener(new b(this));
    }

    public final void g(boolean z10) {
        int i10 = 0;
        this.f46787d = 0;
        TPTextFieldStrengthIndicator tPTextFieldStrengthIndicator = this.f46785b;
        if (!z10) {
            i10 = 8;
        }
        tPTextFieldStrengthIndicator.setVisibility(i10);
        this.f46786c.setVisibility(8);
    }

    @Nullable
    public CharSequence getExtrasLabel() {
        boolean z10 = true;
        if (this.f46785b.getVisibility() == 0) {
            return this.f46785b.getContentDescription();
        }
        if (this.f46786c.getVisibility() != 0) {
            z10 = false;
        }
        return z10 ? this.f46786c.getIndicatorDescription() : super.getExtrasLabel();
    }

    public final void h(boolean z10) {
        this.f46787d = 1;
        this.f46786c.setVisibility(z10 ? 0 : 8);
        this.f46785b.setVisibility(8);
    }

    public void setError(@Nullable CharSequence charSequence) {
        super.setError(charSequence);
        if (!TextUtils.isEmpty(charSequence) && this.f46787d == 0) {
            this.f46785b.setVisibility(8);
        }
    }

    public final void setExcludeMethodOfIndicatorItemChecked(@NotNull p<? super TextView, ? super CharSequence, Boolean> pVar) {
        f0.p(pVar, "excludeMethod");
        this.f46786c.setExcludeMethodOfIndicatorItemChecked(pVar);
    }

    public final void setIndicator(@NotNull String str, int i10) {
        f0.p(str, "level");
        TPTextFieldStrengthIndicator tPTextFieldStrengthIndicator = this.f46785b;
        tPTextFieldStrengthIndicator.H(str, this.f46788e);
        tPTextFieldStrengthIndicator.J(i10);
    }

    public final void setPasswordTextIndicator(@StringRes int i10, @StringRes int i11, @StringRes int i12, @StringRes int i13, @StringRes int i14) {
        setPasswordTextIndicator(this.f46784a.getString(i10), this.f46784a.getString(i11), this.f46784a.getString(i12), this.f46784a.getString(i13), this.f46784a.getString(i14));
    }

    public final void setPasswordTextIndicator(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        TPTextFieldStrengthTextIndicator tPTextFieldStrengthTextIndicator = this.f46786c;
        tPTextFieldStrengthTextIndicator.setIndicatorSummaryText(str);
        tPTextFieldStrengthTextIndicator.setUppercaseLetterItemText(str2);
        tPTextFieldStrengthTextIndicator.setLowercaseLetterItemText(str3);
        tPTextFieldStrengthTextIndicator.setNumberItemText(str4);
        tPTextFieldStrengthTextIndicator.setSpecialSymbolItemText(str5);
    }

    public final void setTextIndicatorSymbolDigitsPatter(@NotNull String str) {
        f0.p(str, "symbolDigits");
        this.f46786c.setSpecialSymbolDigitsPatter(str);
    }
}
