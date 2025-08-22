package com.tplink.design.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 E2\u00020\u0001:\u0001FB1\b\u0007\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?\u0012\b\b\u0002\u0010A\u001a\u00020\f\u0012\b\b\u0002\u0010B\u001a\u00020\f¢\u0006\u0004\bC\u0010DJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u0012\u0010\u000e\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u0010\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016J\u0006\u0010\u0013\u001a\u00020\u0002J\u000e\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u001e\u0010\u001a\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\r\u001a\u00020\fH\u0014J\u0010\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J\u0012\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u0016R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0016\u0010-\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u00100\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010*R\u0018\u00104\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0018\u00107\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u0010/R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u00148\u0006@BX\u000e¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006G"}, d2 = {"Lcom/tplink/design/button/TPIndeterminateProgressButton;", "Lcom/tplink/design/button/TPConstraintButton;", "Lkotlin/d1;", "L", "", "getLabelText", "N", "Landroid/view/View$OnClickListener;", "listenr", "setOnClickListener", "", "getButtonText", "", "resId", "setDefaultText", "text", "setProgressText", "setProgressLabelText", "getProgressLabelText", "O", "", "inProgress", "setInProgress", "Landroid/content/res/ColorStateList;", "color", "setButtonTextColor", "P", "enabled", "setEnabled", "contentDescription", "setContentDescription", "Landroid/content/Context;", "K", "Landroid/content/Context;", "context", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "progressIndicator", "Landroid/widget/TextView;", "M", "Landroid/widget/TextView;", "buttonTextView", "I", "indicatorPadding", "Q", "defaultTextId", "S", "Ljava/lang/CharSequence;", "defaultText", "W", "progressTextId", "b1", "progressText", "i1", "Ljava/lang/Integer;", "progressLabelTextId", "v1", "progressLabelText", "<set-?>", "x1", "Z", "getInProgress", "()Z", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "y1", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPIndeterminateProgressButton extends TPConstraintButton {
    /* access modifiers changed from: private */
    public static final int V1 = b.p.Widget_TPDesign_Button_IndeterminateProgress;

    /* renamed from: b2  reason: collision with root package name */
    public static final long f46139b2 = 500;

    /* renamed from: i2  reason: collision with root package name */
    private static c f46140i2;
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    public static final a f46141y1 = new a((u) null);
    @NotNull
    private Context K;
    @NotNull
    private final TPLoadingIndicator L;
    /* access modifiers changed from: private */
    @NotNull
    public final TextView M;
    private int P;
    @StringRes
    private int Q;
    @Nullable
    private CharSequence S;
    @StringRes
    private int W;
    @Nullable

    /* renamed from: b1  reason: collision with root package name */
    private CharSequence f46142b1;
    @Nullable
    @StringRes

    /* renamed from: i1  reason: collision with root package name */
    private Integer f46143i1;
    @Nullable

    /* renamed from: v1  reason: collision with root package name */
    private CharSequence f46144v1;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f46145x1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0004X\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/tplink/design/button/TPIndeterminateProgressButton$a;", "", "", "DEF_STYLE_RES", "I", "a", "()I", "getDEF_STYLE_RES$annotations", "()V", "", "ANNOUNCE_DELAY", "J", "<init>", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        protected static /* synthetic */ void b() {
        }

        /* access modifiers changed from: protected */
        public final int a() {
            return TPIndeterminateProgressButton.V1;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPIndeterminateProgressButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPIndeterminateProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPIndeterminateProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPIndeterminateProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11 == 0 ? V1 : i11);
        f0.p(context, "context");
        this.K = context;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.K = context2;
        View.inflate(getContext(), b.k.tpds_button_indeterminate_progress, this);
        View findViewById = findViewById(b.h.tpds_btn_progress_indicator);
        f0.o(findViewById, "findViewById(R.id.tpds_btn_progress_indicator)");
        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) findViewById;
        this.L = tPLoadingIndicator;
        View findViewById2 = findViewById(b.h.tpds_btn_text);
        f0.o(findViewById2, "findViewById(R.id.tpds_btn_text)");
        TextView textView = (TextView) findViewById2;
        this.M = textView;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPIndeterminateProgressButton, i10, i11 == 0 ? V1 : i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…lse defStyleRes\n        )");
        this.P = obtainStyledAttributes.getDimensionPixelOffset(b.q.TPIndeterminateProgressButton_indicatorPadding, 0);
        int i12 = b.q.TPIndeterminateProgressButton_android_text;
        this.Q = obtainStyledAttributes.getResourceId(i12, 0);
        this.S = obtainStyledAttributes.getText(i12);
        int i13 = b.q.TPIndeterminateProgressButton_progressText;
        this.W = obtainStyledAttributes.getResourceId(i13, 0);
        this.f46142b1 = obtainStyledAttributes.getText(i13);
        int i14 = b.q.TPIndeterminateProgressButton_progressLabel;
        this.f46143i1 = Integer.valueOf(obtainStyledAttributes.getResourceId(i14, 0));
        this.f46144v1 = obtainStyledAttributes.getText(i14);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(b.q.TPIndeterminateProgressButton_android_textColor);
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPIndeterminateProgressButton_android_textAppearance, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(b.q.TPIndeterminateProgressButton_loadingIcon, 0);
        int resourceId3 = obtainStyledAttributes.getResourceId(b.q.TPIndeterminateProgressButton_loadingIconTint, 0);
        int resourceId4 = obtainStyledAttributes.getResourceId(b.q.TPIndeterminateProgressButton_loadingIndicatorStyle, b.p.Widget_TPDesign_LoadingIndicator);
        obtainStyledAttributes.recycle();
        ViewGroup.LayoutParams layoutParams = tPLoadingIndicator.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.b) layoutParams).setMarginEnd(this.P);
        P(this.S, this.Q);
        if (resourceId > 0) {
            TextViewCompat.E(textView, resourceId);
        }
        if (colorStateList != null) {
            setButtonTextColor(colorStateList);
        }
        if (resourceId2 != 0) {
            tPLoadingIndicator.setLoadingIcon(resourceId2);
        }
        if (resourceId3 != 0) {
            tPLoadingIndicator.setLoadingIconTint(resourceId3);
        }
        TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, b.q.TPLoadingIndicator, 0, resourceId4);
        f0.o(obtainStyledAttributes2, "getContext().obtainStyle… indicatorStyle\n        )");
        String string = obtainStyledAttributes2.getString(b.q.TPLoadingIndicator_loadingPagFile);
        int i15 = obtainStyledAttributes2.getInt(b.q.TPLoadingIndicator_loadingMode, 0);
        obtainStyledAttributes2.recycle();
        tPLoadingIndicator.setPagFilePath(string);
        tPLoadingIndicator.setLoadingMode(i15);
        setClickable(true);
        N();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPIndeterminateProgressButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? V1 : i11);
    }

    private final void L() {
        this.L.postDelayed(new f(this), 500);
    }

    /* access modifiers changed from: private */
    public static final void M(TPIndeterminateProgressButton tPIndeterminateProgressButton) {
        f0.p(tPIndeterminateProgressButton, "this$0");
        tPIndeterminateProgressButton.L.announceForAccessibility(g.u(new String[]{tPIndeterminateProgressButton.getLabelText()}, (Boolean) null, 2, (Object) null));
    }

    private final void N() {
        g.g(this).r(new TPIndeterminateProgressButton$initAccessibility$1(this));
    }

    /* access modifiers changed from: private */
    public static final void Q(TPIndeterminateProgressButton tPIndeterminateProgressButton, View.OnClickListener onClickListener, View view) {
        if (f46140i2 == null) {
            f46140i2 = new c();
        }
        if (!f46140i2.b(d.b("com/tplink/design/button/TPIndeterminateProgressButton", "setOnClickListener$lambda$0", new Object[]{view}))) {
            f0.p(tPIndeterminateProgressButton, "this$0");
            tPIndeterminateProgressButton.setInProgress(true);
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    protected static final int getDEF_STYLE_RES() {
        return f46141y1.a();
    }

    /* access modifiers changed from: private */
    public final String getLabelText() {
        String string;
        String str;
        int i10 = this.W;
        if (i10 != 0) {
            string = this.K.getString(i10);
            str = "{\n            context.ge…progressTextId)\n        }";
        } else {
            CharSequence charSequence = this.f46142b1;
            if (charSequence == null) {
                Integer num = this.f46143i1;
                if (num == null || (num != null && num.intValue() == 0)) {
                    CharSequence charSequence2 = this.f46144v1;
                    if (!(charSequence2 == null || charSequence2.length() == 0)) {
                        charSequence = this.f46144v1;
                    } else {
                        string = this.K.getString(b.o.tpds_progress_button_default_label);
                        str = "{\n            context.ge…_default_label)\n        }";
                    }
                } else {
                    Context context = this.K;
                    Integer num2 = this.f46143i1;
                    f0.m(num2);
                    string = context.getString(num2.intValue());
                    str = "{\n            context.ge…sLabelTextId!!)\n        }";
                }
            }
            return String.valueOf(charSequence);
        }
        f0.o(string, str);
        return string;
    }

    public static /* synthetic */ void setButtonText$default(TPIndeterminateProgressButton tPIndeterminateProgressButton, CharSequence charSequence, int i10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                charSequence = null;
            }
            if ((i11 & 2) != 0) {
                i10 = 0;
            }
            tPIndeterminateProgressButton.P(charSequence, i10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setButtonText");
    }

    public final void O() {
        setInProgress(false);
    }

    /* access modifiers changed from: protected */
    public void P(@Nullable CharSequence charSequence, @StringRes int i10) {
        if (charSequence != null) {
            this.M.setText(charSequence);
        } else if (i10 != 0) {
            this.M.setText(i10);
        }
    }

    @Nullable
    public final CharSequence getButtonText() {
        return this.M.getText();
    }

    public final boolean getInProgress() {
        return this.f46145x1;
    }

    @Nullable
    public CharSequence getProgressLabelText() {
        Integer num = this.f46143i1;
        if (num == null || (num != null && num.intValue() == 0)) {
            return this.f46144v1;
        }
        Context context = this.K;
        Integer num2 = this.f46143i1;
        f0.m(num2);
        return context.getString(num2.intValue());
    }

    public void setButtonTextColor(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "color");
        this.M.setTextColor(colorStateList);
        this.L.setLoadingIconTint(colorStateList);
    }

    public void setContentDescription(@Nullable CharSequence charSequence) {
        super.setContentDescription(charSequence);
        N();
    }

    public void setDefaultText(@StringRes int i10) {
        this.M.setText(i10);
        this.Q = i10;
        this.S = this.M.getText();
    }

    public void setDefaultText(@Nullable CharSequence charSequence) {
        this.M.setText(charSequence);
        this.S = charSequence;
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.M.setEnabled(z10);
        this.L.setEnabled(z10);
    }

    public final void setInProgress(boolean z10) {
        this.f46145x1 = z10;
        TPLoadingIndicator tPLoadingIndicator = this.L;
        if (z10) {
            tPLoadingIndicator.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.L.getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            if (this.W == 0 && this.f46142b1 == null) {
                bVar.setMarginEnd(0);
                this.M.setVisibility(8);
            } else {
                bVar.setMarginEnd(this.P);
                this.M.setVisibility(0);
                P(this.f46142b1, this.W);
            }
            this.L.setLayoutParams(bVar);
            L();
        } else {
            tPLoadingIndicator.setVisibility(8);
            this.M.setVisibility(0);
            P(this.S, this.Q);
        }
        setClickable(!z10);
        setEnabled(!z10);
    }

    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(new g(this, onClickListener));
    }

    public void setProgressLabelText(@StringRes int i10) {
        this.f46143i1 = Integer.valueOf(i10);
        this.f46144v1 = this.K.getString(i10);
    }

    public void setProgressLabelText(@Nullable CharSequence charSequence) {
        this.f46144v1 = charSequence;
    }

    public void setProgressText(@StringRes int i10) {
        this.M.setText(i10);
        this.W = i10;
        this.f46142b1 = this.M.getText();
    }

    public void setProgressText(@Nullable CharSequence charSequence) {
        this.M.setText(charSequence);
        this.f46142b1 = charSequence;
    }
}
