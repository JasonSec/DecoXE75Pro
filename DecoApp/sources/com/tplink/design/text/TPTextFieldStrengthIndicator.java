package com.tplink.design.text;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import e.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\b\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0012\u0010\f\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u0006H\u0016J\u000e\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/tplink/design/text/TPTextFieldStrengthIndicator;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/d1;", "F", "", "level", "", "indicatorDecs", "H", "progress", "setIndicatorProgress", "resId", "setIndicatorProgressDrawable", "score", "J", "Landroid/content/Context;", "I", "Landroid/content/Context;", "context", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "indicatorTextTv", "Landroid/widget/ProgressBar;", "K", "Landroid/widget/ProgressBar;", "indicatorProgressBar", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPTextFieldStrengthIndicator extends ConstraintLayout {
    @NotNull
    private Context I;
    @Nullable
    private TextView J;
    @Nullable
    private ProgressBar K;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextFieldStrengthIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextFieldStrengthIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextFieldStrengthIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.I = context;
        F();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPTextFieldStrengthIndicator(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void F() {
        Context context = getContext();
        f0.o(context, "getContext()");
        this.I = context;
        View.inflate(context, b.k.tpds_text_field_strength_indicator, this);
        this.J = (TextView) findViewById(b.h.indicator_text_tv);
        ProgressBar progressBar = (ProgressBar) findViewById(b.h.indicator_progress_bar);
        this.K = progressBar;
        if (progressBar != null) {
            progressBar.setMax(100);
        }
        setImportantForAccessibility(1);
        setFocusable(true);
    }

    public static /* synthetic */ void I(TPTextFieldStrengthIndicator tPTextFieldStrengthIndicator, String str, int i10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                i10 = 0;
            }
            tPTextFieldStrengthIndicator.H(str, i10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePasswordLevelText");
    }

    @JvmOverloads
    public final void G(@Nullable String str) {
        I(this, str, 0, 2, (Object) null);
    }

    @JvmOverloads
    public final void H(@Nullable String str, @StringRes int i10) {
        TextView textView = this.J;
        if (textView != null) {
            textView.setText(str);
        }
        if (i10 != 0) {
            str = this.I.getString(i10) + ' ' + str;
        }
        setContentDescription(str);
    }

    public final void J(int i10) {
        int i11;
        if (i10 < 20) {
            setIndicatorProgress(20);
            i11 = b.g.tpds_tf_indicator_poor;
        } else if (i10 < 40) {
            setIndicatorProgress(40);
            i11 = b.g.tpds_tf_indicator_weak;
        } else if (i10 < 60) {
            setIndicatorProgress(60);
            i11 = b.g.tpds_tf_indicator_medium;
        } else if (i10 < 80) {
            setIndicatorProgress(80);
            i11 = b.g.tpds_tf_indicator_strong;
        } else {
            setIndicatorProgress(100);
            i11 = b.g.tpds_tf_indicator_max;
        }
        setIndicatorProgressDrawable(i11);
    }

    public void setIndicatorProgress(int i10) {
        ProgressBar progressBar = this.K;
        if (progressBar != null) {
            progressBar.setProgress(i10);
        }
    }

    public void setIndicatorProgressDrawable(@DrawableRes int i10) {
        ProgressBar progressBar = this.K;
        if (progressBar != null) {
            progressBar.setProgressDrawable(a.b(this.I, i10));
        }
    }
}
