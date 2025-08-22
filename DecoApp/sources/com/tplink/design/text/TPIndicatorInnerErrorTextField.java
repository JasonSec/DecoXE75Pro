package com.tplink.design.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.util.accessibility.g;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 D2\u00020\u0001:\u0001EB'\b\u0007\u0012\u0006\u00101\u001a\u00020.\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?\u0012\b\b\u0002\u0010A\u001a\u00020\u0013¢\u0006\u0004\bB\u0010CJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0016J\u0016\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\fJ8\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00132\b\b\u0001\u0010\u0019\u001a\u00020\u00132\b\b\u0001\u0010\u001a\u001a\u00020\u00132\b\b\u0001\u0010\u001b\u001a\u00020\u00132\b\b\u0001\u0010\u001c\u001a\u00020\u0013J8\u0010\u001d\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u00112\b\u0010 \u001a\u0004\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010\u00112\b\u0010\"\u001a\u0004\u0018\u00010\u0011J\u000e\u0010#\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\fJ\u000e\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0011J>\u0010-\u001a\u00020\u000226\u0010,\u001a2\u0012\u0013\u0012\u00110'¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0013\u0012\u00110\b¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\f0&R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010;¨\u0006F"}, d2 = {"Lcom/tplink/design/text/TPIndicatorInnerErrorTextField;", "Lcom/tplink/design/text/TPInnerErrorTextField;", "Lkotlin/d1;", "w0", "Landroid/content/res/TypedArray;", "ta", "x0", "X", "", "getExtrasLabel", "errorText", "setInnerError", "", "enabled", "setInnerErrorEnabled", "warningText", "setInnerHelperText", "", "level", "", "score", "setPasswordIndicator", "isShow", "y0", "summaryTextRes", "uppercaseLetterTextRes", "lowercaseLetterTextRes", "numberTextRes", "specialSymbolTextRes", "setPasswordTextIndicator", "summaryText", "uppercaseLetterText", "lowercaseLetterText", "numberText", "specialSymbolText", "z0", "symbolDigits", "setTextIndicatorSymbolDigitsPatter", "Lkotlin/Function2;", "Landroid/widget/TextView;", "Lkotlin/ParameterName;", "name", "textView", "pwd", "excludeMethod", "setExcludeMethodOfIndicatorItemChecked", "Landroid/content/Context;", "ad", "Landroid/content/Context;", "context", "Lcom/tplink/design/text/TPTextFieldStrengthIndicator;", "ed", "Lcom/tplink/design/text/TPTextFieldStrengthIndicator;", "passwordIndicator", "Lcom/tplink/design/text/TPTextFieldStrengthTextIndicator;", "fd", "Lcom/tplink/design/text/TPTextFieldStrengthTextIndicator;", "passwordTextIndicator", "gd", "I", "indicatorMode", "hd", "indicatorDefaultDesc", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "id", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPIndicatorInnerErrorTextField extends TPInnerErrorTextField {
    @NotNull

    /* renamed from: id  reason: collision with root package name */
    public static final a f46763id = new a((u) null);

    /* renamed from: jd  reason: collision with root package name */
    private static final int f46764jd = 0;

    /* renamed from: kd  reason: collision with root package name */
    private static final int f46765kd = 1;

    /* renamed from: ld  reason: collision with root package name */
    private static final double f46766ld = 0.5d;

    /* renamed from: md  reason: collision with root package name */
    private static final int f46767md = 3;

    /* renamed from: nd  reason: collision with root package name */
    private static final double f46768nd = 4.5d;

    /* renamed from: od  reason: collision with root package name */
    private static final int f46769od = 14;

    /* renamed from: pd  reason: collision with root package name */
    private static final int f46770pd = 16;
    @NotNull

    /* renamed from: ad  reason: collision with root package name */
    private Context f46771ad;
    @NotNull

    /* renamed from: ed  reason: collision with root package name */
    private final TPTextFieldStrengthIndicator f46772ed;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: fd  reason: collision with root package name */
    public final TPTextFieldStrengthTextIndicator f46773fd;

    /* renamed from: gd  reason: collision with root package name */
    private int f46774gd;

    /* renamed from: hd  reason: collision with root package name */
    private int f46775hd;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/tplink/design/text/TPIndicatorInnerErrorTextField$a;", "", "", "DIMEN_0_5", "D", "", "DIMEN_14", "I", "DIMEN_16", "DIMEN_3", "DIMEN_4_5", "INDICATOR_PROGRESS", "INDICATOR_TEXT", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/design/text/TPIndicatorInnerErrorTextField$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPIndicatorInnerErrorTextField f46776a;

        b(TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField) {
            this.f46776a = tPIndicatorInnerErrorTextField;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f46776a.f46773fd.O(String.valueOf(editable));
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPIndicatorInnerErrorTextField(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPIndicatorInnerErrorTextField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPIndicatorInnerErrorTextField(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f46771ad = context;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.f46771ad = context2;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPIndicatorInnerErrorTextField);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…catorInnerErrorTextField)");
        this.f46772ed = new TPTextFieldStrengthIndicator(this.f46771ad, (AttributeSet) null, 0, 6, (u) null);
        this.f46773fd = new TPTextFieldStrengthTextIndicator(this.f46771ad, (AttributeSet) null, 0, 6, (u) null);
        this.f46774gd = obtainStyledAttributes.getInt(b.q.TPIndicatorInnerErrorTextField_indicatorMode, 0);
        this.f46775hd = obtainStyledAttributes.getResourceId(b.q.TPIndicatorInnerErrorTextField_indicatorDefaultContentDescription, 0);
        w0();
        x0(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPIndicatorInnerErrorTextField(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.textInputStyle : i10);
    }

    private final void w0() {
        int i10 = 0;
        ConstraintLayout.b bVar = new ConstraintLayout.b(0, -2);
        bVar.topMargin = (int) ((((double) this.f46771ad.getResources().getDisplayMetrics().density) * 4.5d) + 0.5d);
        bVar.bottomMargin = (int) (((double) (((float) 14) * this.f46771ad.getResources().getDisplayMetrics().density)) + 0.5d);
        int i11 = b.h.text_input_edit_text;
        bVar.f7619t = i11;
        bVar.f7599j = i11;
        bVar.f7623v = 0;
        bVar.f7603l = 0;
        this.f46772ed.setLayoutParams(bVar);
        this.f46772ed.setId(b.h.tpds_textfield_indicator_progress);
        addView(this.f46772ed);
        TPTextFieldStrengthIndicator tPTextFieldStrengthIndicator = this.f46772ed;
        if (!(this.f46774gd == 0)) {
            i10 = 8;
        }
        tPTextFieldStrengthIndicator.setVisibility(i10);
        this.f46772ed.setAccessibilityLiveRegion(1);
    }

    private final void x0(TypedArray typedArray) {
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, -2);
        bVar.topMargin = (int) (((double) (((float) 3) * this.f46771ad.getResources().getDisplayMetrics().density)) + 0.5d);
        float f10 = (float) 16;
        bVar.bottomMargin = (int) (((double) (this.f46771ad.getResources().getDisplayMetrics().density * f10)) + 0.5d);
        bVar.setMarginStart((int) (((double) (this.f46771ad.getResources().getDisplayMetrics().density * f10)) + 0.5d));
        bVar.setMarginEnd((int) (((double) (this.f46771ad.getResources().getDisplayMetrics().density * f10)) + 0.5d));
        int i10 = 0;
        bVar.f7619t = 0;
        bVar.f7623v = 0;
        bVar.f7599j = b.h.text_input_error;
        bVar.f7603l = 0;
        bVar.f7627x = (int) (((double) (f10 * this.f46771ad.getResources().getDisplayMetrics().density)) + 0.5d);
        this.f46773fd.setLayoutParams(bVar);
        this.f46773fd.setId(b.h.tpds_textfield_indicator_text);
        addView(this.f46773fd);
        TPTextFieldStrengthTextIndicator tPTextFieldStrengthTextIndicator = this.f46773fd;
        boolean z10 = true;
        if (1 != this.f46774gd) {
            z10 = false;
        }
        if (!z10) {
            i10 = 8;
        }
        tPTextFieldStrengthTextIndicator.setVisibility(i10);
        this.f46773fd.setIndicatorSummaryText(typedArray.getText(b.q.TPIndicatorInnerErrorTextField_summaryText));
        this.f46773fd.setUppercaseLetterItemText(typedArray.getText(b.q.TPIndicatorInnerErrorTextField_uppercaseLetterText));
        this.f46773fd.setLowercaseLetterItemText(typedArray.getText(b.q.TPIndicatorInnerErrorTextField_lowercaseLetterText));
        this.f46773fd.setNumberItemText(typedArray.getText(b.q.TPIndicatorInnerErrorTextField_numberText));
        this.f46773fd.setSpecialSymbolItemText(typedArray.getText(b.q.TPIndicatorInnerErrorTextField_specialSymbolText));
        V(new b(this));
    }

    public void X() {
        View view;
        super.X();
        boolean z10 = true;
        if (this.f46772ed.getVisibility() == 0) {
            view = this.f46772ed;
        } else {
            if (this.f46773fd.getVisibility() != 0) {
                z10 = false;
            }
            if (z10) {
                view = this.f46773fd;
            } else {
                return;
            }
        }
        g.B(view, getAccessibilityTraversalLastId());
    }

    @Nullable
    public CharSequence getExtrasLabel() {
        boolean z10 = true;
        if (this.f46772ed.getVisibility() == 0) {
            return this.f46772ed.getContentDescription();
        }
        if (this.f46773fd.getVisibility() != 0) {
            z10 = false;
        }
        return z10 ? this.f46773fd.getIndicatorDescription() : super.getExtrasLabel();
    }

    public final void setExcludeMethodOfIndicatorItemChecked(@NotNull p<? super TextView, ? super CharSequence, Boolean> pVar) {
        f0.p(pVar, "excludeMethod");
        this.f46773fd.setExcludeMethodOfIndicatorItemChecked(pVar);
    }

    public void setInnerError(@Nullable CharSequence charSequence) {
        super.setInnerError(charSequence);
        if (!TextUtils.isEmpty(charSequence) && this.f46774gd == 0) {
            y0(false);
        }
    }

    public void setInnerErrorEnabled(boolean z10) {
        super.setInnerErrorEnabled(z10);
        if (z10 && this.f46774gd == 0) {
            y0(false);
        }
    }

    public void setInnerHelperText(@Nullable CharSequence charSequence) {
        super.setInnerHelperText(charSequence);
        if (!TextUtils.isEmpty(charSequence) && this.f46774gd == 0) {
            y0(false);
        }
    }

    public final void setPasswordIndicator(@NotNull String str, int i10) {
        f0.p(str, "level");
        TPTextFieldStrengthIndicator tPTextFieldStrengthIndicator = this.f46772ed;
        tPTextFieldStrengthIndicator.H(str, this.f46775hd);
        tPTextFieldStrengthIndicator.J(i10);
    }

    public final void setPasswordTextIndicator(@StringRes int i10, @StringRes int i11, @StringRes int i12, @StringRes int i13, @StringRes int i14) {
        setPasswordTextIndicator(this.f46771ad.getString(i10), this.f46771ad.getString(i11), this.f46771ad.getString(i12), this.f46771ad.getString(i13), this.f46771ad.getString(i14));
    }

    public final void setPasswordTextIndicator(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        TPTextFieldStrengthTextIndicator tPTextFieldStrengthTextIndicator = this.f46773fd;
        tPTextFieldStrengthTextIndicator.setIndicatorSummaryText(str);
        tPTextFieldStrengthTextIndicator.setUppercaseLetterItemText(str2);
        tPTextFieldStrengthTextIndicator.setLowercaseLetterItemText(str3);
        tPTextFieldStrengthTextIndicator.setNumberItemText(str4);
        tPTextFieldStrengthTextIndicator.setSpecialSymbolItemText(str5);
    }

    public final void setTextIndicatorSymbolDigitsPatter(@NotNull String str) {
        f0.p(str, "symbolDigits");
        this.f46773fd.setSpecialSymbolDigitsPatter(str);
    }

    public final void y0(boolean z10) {
        int i10 = 0;
        this.f46774gd = 0;
        if (z10 && j0()) {
            z10 = false;
        }
        TPTextFieldStrengthIndicator tPTextFieldStrengthIndicator = this.f46772ed;
        if (!z10) {
            i10 = 8;
        }
        tPTextFieldStrengthIndicator.setVisibility(i10);
        this.f46773fd.setVisibility(8);
    }

    public final void z0(boolean z10) {
        this.f46774gd = 1;
        this.f46773fd.setVisibility(z10 ? 0 : 8);
        this.f46772ed.setVisibility(8);
    }
}
