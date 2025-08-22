package com.tplink.design.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.StringRes;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.shape.n;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import rb.d;
import sb.c;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 L2\u00020\u0001:\u0001MB1\b\u0007\u0012\u0006\u0010+\u001a\u00020)\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010F\u0012\b\b\u0002\u0010H\u001a\u00020\u0006\u0012\b\b\u0002\u0010I\u001a\u00020\u0006¢\u0006\u0004\bJ\u0010KJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u0004\u0018\u00010\tJ\u0012\u0010\u0011\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u0006H\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u0013\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u0006H\u0016J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0016J\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0016J\u0006\u0010\u001a\u001a\u00020\u0004J%\u0010\u001d\u001a\u00020\u00042\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0016J\u001e\u0010\"\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\u0010\u001a\u00020\u0006H\u0014J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#J\b\u0010&\u001a\u0004\u0018\u00010#J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0002H\u0016R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010*R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010\bR\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u0010\bR\u0018\u00109\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010\bR\u0018\u0010=\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u00108R$\u0010\u0003\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u00028\u0006@BX\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006N"}, d2 = {"Lcom/tplink/design/button/TPProgressButton;", "Lcom/tplink/design/button/TPConstraintButton;", "", "inProgress", "Lkotlin/d1;", "setInProgress", "", "progressType", "I", "", "contentDescription", "setContentDescription", "Landroid/view/View$OnClickListener;", "listenr", "setOnClickListener", "getButtonText", "resId", "setDefaultText", "text", "setProgressText", "", "getProgressText", "", "getProgress", "progress", "setProgress", "J", "startColor", "endColor", "setButtonProgressColor", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Landroid/content/res/ColorStateList;", "color", "setButtonTextColor", "K", "Lrb/d;", "formatter", "setProgressTextFormatter", "getProgressTextFormatter", "enabled", "setEnabled", "Landroid/content/Context;", "Landroid/content/Context;", "context", "L", "Lcom/tplink/design/button/TPGradientProgress;", "M", "Lcom/tplink/design/button/TPGradientProgress;", "progressIndicator", "Landroid/widget/TextView;", "P", "Landroid/widget/TextView;", "buttonTextView", "Q", "defaultTextId", "S", "Ljava/lang/CharSequence;", "defaultText", "W", "progressTextId", "b1", "progressText", "<set-?>", "i1", "Z", "getInProgress", "()Z", "v1", "Lrb/d;", "progressTextFormatter", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "x1", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPProgressButton extends TPConstraintButton {
    public static final int V1 = 0;

    /* renamed from: b2  reason: collision with root package name */
    public static final int f46146b2 = 1;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f46147i2 = 2;

    /* renamed from: v2  reason: collision with root package name */
    private static c f46148v2;
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public static final a f46149x1 = new a((u) null);
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public static final int f46150y1 = b.p.Widget_TPDesign_Button_Progress;
    @NotNull
    private Context K;
    private int L;
    @NotNull
    private TPGradientProgress M;
    @NotNull
    private TextView P;
    @StringRes
    private int Q;
    @Nullable
    private CharSequence S;
    @StringRes
    private int W;
    @Nullable

    /* renamed from: b1  reason: collision with root package name */
    private CharSequence f46151b1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f46152i1;
    @Nullable

    /* renamed from: v1  reason: collision with root package name */
    private d f46153v1;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0004X\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/tplink/design/button/TPProgressButton$a;", "", "", "DEF_STYLE_RES", "I", "a", "()I", "getDEF_STYLE_RES$annotations", "()V", "FRACTION", "NONE", "PERCENT", "<init>", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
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
            return TPProgressButton.f46150y1;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPProgressButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11 == 0 ? f46150y1 : i11);
        com.google.android.material.shape.d r10;
        f0.p(context, "context");
        this.K = context;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.K = context2;
        View.inflate(getContext(), b.k.tpds_button_progress, this);
        View findViewById = findViewById(b.h.tpds_btn_progress_indicator);
        f0.o(findViewById, "findViewById(R.id.tpds_btn_progress_indicator)");
        this.M = (TPGradientProgress) findViewById;
        View findViewById2 = findViewById(b.h.tpds_btn_text);
        f0.o(findViewById2, "findViewById(R.id.tpds_btn_text)");
        this.P = (TextView) findViewById2;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPProgressButton, i10, i11 == 0 ? f46150y1 : i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…lse defStyleRes\n        )");
        int color = obtainStyledAttributes.getColor(b.q.TPProgressButton_indicatorStartColor, -1);
        int color2 = obtainStyledAttributes.getColor(b.q.TPProgressButton_indicatorEndColor, -16777216);
        float f10 = 0.0f;
        float f11 = obtainStyledAttributes.getFloat(b.q.TPProgressButton_progress, 0.0f);
        int i12 = b.q.TPProgressButton_android_text;
        this.Q = obtainStyledAttributes.getResourceId(i12, 0);
        this.S = obtainStyledAttributes.getText(i12);
        int i13 = b.q.TPProgressButton_progressText;
        this.W = obtainStyledAttributes.getResourceId(i13, 0);
        this.f46151b1 = obtainStyledAttributes.getText(i13);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(b.q.TPProgressButton_android_textColor);
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPProgressButton_android_textAppearance, 0);
        this.L = obtainStyledAttributes.getInt(b.q.TPProgressButton_progressType, 0);
        obtainStyledAttributes.recycle();
        this.M.setVisibility(8);
        this.M.setStartColor(color);
        this.M.setEndColor(color2);
        TPGradientProgress tPGradientProgress = this.M;
        n shapeAppearanceModel = getShapeAppearanceModel();
        if (!(shapeAppearanceModel == null || (r10 = shapeAppearanceModel.r()) == null)) {
            f10 = r10.a(new RectF());
        }
        tPGradientProgress.setRadius(f10);
        this.M.setPaddingRelative(0, 0, 0, 0);
        this.M.setProgress(f11);
        K(this.S, this.Q);
        if (resourceId > 0) {
            TextViewCompat.E(this.P, resourceId);
        }
        if (colorStateList != null) {
            this.P.setTextColor(colorStateList);
        }
        this.P.setPaddingRelative(getPaddingStart(), getPaddingTop(), getPaddingEnd(), getPaddingBottom());
        this.P.setClickable(false);
        setPaddingRelative(0, 0, 0, 0);
        setEnabled(true);
        I(this.L);
        g.g(this).r(new gm.a<String>(this) {
            final /* synthetic */ TPProgressButton this$0;

            {
                this.this$0 = r1;
            }

            @Nullable
            /* renamed from: a */
            public final String invoke() {
                return String.valueOf(this.this$0.getButtonText());
            }
        });
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPProgressButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? f46150y1 : i11);
    }

    private final void I(int i10) {
        d dVar;
        if (i10 == 0) {
            dVar = new rb.b();
        } else if (i10 == 1) {
            dVar = new rb.c();
        } else if (i10 == 2) {
            dVar = new rb.a();
        } else {
            return;
        }
        this.f46153v1 = dVar;
    }

    /* access modifiers changed from: private */
    public static final void L(TPProgressButton tPProgressButton, View.OnClickListener onClickListener, View view) {
        if (f46148v2 == null) {
            f46148v2 = new c();
        }
        if (!f46148v2.b(sb.d.b("com/tplink/design/button/TPProgressButton", "setOnClickListener$lambda$0", new Object[]{view}))) {
            f0.p(tPProgressButton, "this$0");
            tPProgressButton.setInProgress(true);
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    protected static final int getDEF_STYLE_RES() {
        return f46149x1.a();
    }

    public static /* synthetic */ void setButtonText$default(TPProgressButton tPProgressButton, CharSequence charSequence, int i10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                charSequence = null;
            }
            if ((i11 & 2) != 0) {
                i10 = 0;
            }
            tPProgressButton.K(charSequence, i10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setButtonText");
    }

    private final void setInProgress(boolean z10) {
        int i10;
        CharSequence charSequence;
        if (z10) {
            setProgress(0.0f);
            this.M.setVisibility(0);
            if (this.W == 0 && this.f46151b1 == null) {
                this.P.setVisibility(8);
                setEnabled(!z10);
                this.f46152i1 = z10;
            }
            this.P.setVisibility(0);
            charSequence = this.f46151b1;
            i10 = this.W;
        } else {
            this.M.setVisibility(8);
            charSequence = this.S;
            i10 = this.Q;
        }
        K(charSequence, i10);
        setEnabled(!z10);
        this.f46152i1 = z10;
    }

    public final void J() {
        setInProgress(false);
    }

    /* access modifiers changed from: protected */
    public void K(@Nullable CharSequence charSequence, @StringRes int i10) {
        if (charSequence != null) {
            this.P.setText(charSequence);
        } else if (i10 != 0) {
            this.P.setText(i10);
        }
    }

    @Nullable
    public final CharSequence getButtonText() {
        return this.P.getText();
    }

    public final boolean getInProgress() {
        return this.f46152i1;
    }

    public final float getProgress() {
        return this.M.getProgress();
    }

    @NotNull
    public final String getProgressText() {
        int i10 = this.W;
        if (i10 == 0) {
            return String.valueOf(this.f46151b1);
        }
        String string = this.K.getString(i10);
        f0.o(string, "{\n            context.ge…progressTextId)\n        }");
        return string;
    }

    @Nullable
    public final d getProgressTextFormatter() {
        return this.f46153v1;
    }

    public final void setButtonProgressColor(@Nullable @ColorInt Integer num, @Nullable @ColorInt Integer num2) {
        this.M.setGradientColor(num, num2);
    }

    public void setButtonTextColor(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "color");
        this.P.setTextColor(colorStateList);
    }

    public void setContentDescription(@Nullable CharSequence charSequence) {
        super.setContentDescription(charSequence);
        g.g(this).r(new TPProgressButton$setContentDescription$1(charSequence));
    }

    public void setDefaultText(@StringRes int i10) {
        this.P.setText(i10);
        this.Q = i10;
        this.S = this.P.getText();
    }

    public void setDefaultText(@Nullable CharSequence charSequence) {
        this.P.setText(charSequence);
        this.S = charSequence;
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.P.setEnabled(z10);
        this.M.setEnabled(z10);
    }

    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(new h(this, onClickListener));
    }

    public final void setProgress(float f10) {
        this.M.setProgress(f10);
        d dVar = this.f46153v1;
        if (dVar != null) {
            TextView textView = this.P;
            f0.m(dVar);
            textView.setText(dVar.a(f10, getProgressText()));
        }
    }

    public void setProgressText(@StringRes int i10) {
        this.P.setText(i10);
        this.W = i10;
        this.f46151b1 = this.P.getText();
    }

    public void setProgressText(@Nullable CharSequence charSequence) {
        this.P.setText(charSequence);
        this.f46151b1 = charSequence;
    }

    public final void setProgressTextFormatter(@NotNull d dVar) {
        f0.p(dVar, "formatter");
        this.f46153v1 = dVar;
    }
}
