package com.tplink.design.indicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.tplink.design.indicator.TPWaveBallProgressView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import yb.b;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001'B1\b\u0007\u0012\u0006\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010#\u001a\u00020\"\u0012\b\b\u0002\u0010$\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006("}, d2 = {"Lcom/tplink/design/indicator/TPWaveBallProgressIndicator;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tplink/design/indicator/TPWaveBallProgressView$b;", "Lcom/tplink/design/indicator/TPWaveBallProgressView;", "view", "", "progress", "Lkotlin/d1;", "d", "Landroid/content/Context;", "I", "Landroid/content/Context;", "context", "J", "Lcom/tplink/design/indicator/TPWaveBallProgressView;", "getProgressView", "()Lcom/tplink/design/indicator/TPWaveBallProgressView;", "progressView", "Landroid/widget/TextView;", "K", "Landroid/widget/TextView;", "getProgressTextView", "()Landroid/widget/TextView;", "progressTextView", "Lcom/tplink/design/indicator/TPWaveBallProgressIndicator$a;", "L", "Lcom/tplink/design/indicator/TPWaveBallProgressIndicator$a;", "getOnProgressListener", "()Lcom/tplink/design/indicator/TPWaveBallProgressIndicator$a;", "setOnProgressListener", "(Lcom/tplink/design/indicator/TPWaveBallProgressIndicator$a;)V", "onProgressListener", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPWaveBallProgressIndicator extends ConstraintLayout implements TPWaveBallProgressView.b {
    @NotNull
    private Context I;
    @NotNull
    private final TPWaveBallProgressView J;
    @NotNull
    private final TextView K;
    @Nullable
    private a L;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/design/indicator/TPWaveBallProgressIndicator$a;", "", "", "mProgress", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(float f10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWaveBallProgressIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWaveBallProgressIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWaveBallProgressIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWaveBallProgressIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.I = context;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.I = context2;
        View inflate = View.inflate(getContext(), b.k.tpds_indicator_wave_ball_progress, this);
        View findViewById = inflate.findViewById(b.h.progress_wave_ball);
        f0.o(findViewById, "rootView.findViewById(R.id.progress_wave_ball)");
        TPWaveBallProgressView tPWaveBallProgressView = (TPWaveBallProgressView) findViewById;
        this.J = tPWaveBallProgressView;
        View findViewById2 = inflate.findViewById(b.h.progress_tv);
        f0.o(findViewById2, "rootView.findViewById(R.id.progress_tv)");
        TextView textView = (TextView) findViewById2;
        this.K = textView;
        tPWaveBallProgressView.setOnProgressChangeListener(this);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPWaveBallProgressIndicator, i10, i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…    defStyleRes\n        )");
        int i12 = b.q.TPWaveBallProgressIndicator_waveProgressSize;
        if (obtainStyledAttributes.hasValue(i12)) {
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(i12, -1);
            tPWaveBallProgressView.setMinimumWidth(dimensionPixelSize);
            tPWaveBallProgressView.setMinimumHeight(dimensionPixelSize);
        }
        tPWaveBallProgressView.setProgress(obtainStyledAttributes.getFloat(b.q.TPWaveBallProgressIndicator_waveProgress, 0.0f));
        tPWaveBallProgressView.setMaxProgress(obtainStyledAttributes.getInteger(b.q.TPWaveBallProgressIndicator_waveMaxProgress, 100));
        int i13 = b.q.TPWaveBallProgressIndicator_wave1ColorStart;
        if (obtainStyledAttributes.hasValue(i13)) {
            tPWaveBallProgressView.setWave1ColorStart(obtainStyledAttributes.getColor(i13, b.c.colorPrimary));
        }
        int i14 = b.q.TPWaveBallProgressIndicator_wave1ColorEnd;
        if (obtainStyledAttributes.hasValue(i14)) {
            tPWaveBallProgressView.setWave1ColorEnd(obtainStyledAttributes.getColor(i14, b.c.colorPrimary));
        }
        int i15 = b.q.TPWaveBallProgressIndicator_wave1Cycle;
        if (obtainStyledAttributes.hasValue(i15)) {
            tPWaveBallProgressView.setWave1Cycle(obtainStyledAttributes.getDimensionPixelOffset(i15, 0));
        }
        int i16 = b.q.TPWaveBallProgressIndicator_wave1Amplitude;
        if (obtainStyledAttributes.hasValue(i16)) {
            tPWaveBallProgressView.setWave1Amplitude(obtainStyledAttributes.getDimensionPixelOffset(i16, 0));
        }
        int i17 = b.q.TPWaveBallProgressIndicator_wave1Direction;
        if (obtainStyledAttributes.hasValue(i17)) {
            tPWaveBallProgressView.setWave1Direction(obtainStyledAttributes.getInt(i17, 1));
        }
        int i18 = b.q.TPWaveBallProgressIndicator_wave2ColorStart;
        if (obtainStyledAttributes.hasValue(i18)) {
            tPWaveBallProgressView.setWave2ColorStart(obtainStyledAttributes.getColor(i18, b.c.colorPrimary));
        }
        int i19 = b.q.TPWaveBallProgressIndicator_wave2ColorEnd;
        if (obtainStyledAttributes.hasValue(i19)) {
            tPWaveBallProgressView.setWave2ColorEnd(obtainStyledAttributes.getColor(i19, b.c.colorPrimary));
        }
        int i20 = b.q.TPWaveBallProgressIndicator_wave2Cycle;
        if (obtainStyledAttributes.hasValue(i20)) {
            tPWaveBallProgressView.setWave2Cycle(obtainStyledAttributes.getDimensionPixelOffset(i20, 0));
        }
        int i21 = b.q.TPWaveBallProgressIndicator_wave2Amplitude;
        if (obtainStyledAttributes.hasValue(i21)) {
            tPWaveBallProgressView.setWave2Amplitude(obtainStyledAttributes.getDimensionPixelOffset(i21, 0));
        }
        int i22 = b.q.TPWaveBallProgressIndicator_wave2Direction;
        if (obtainStyledAttributes.hasValue(i22)) {
            tPWaveBallProgressView.setWave2Direction(obtainStyledAttributes.getInt(i22, 0));
        }
        tPWaveBallProgressView.setOuterCircleColor(obtainStyledAttributes.getColor(b.q.TPWaveBallProgressIndicator_outerCircleColor, -1));
        tPWaveBallProgressView.setBallRadius(obtainStyledAttributes.getDimensionPixelOffset(b.q.TPWaveBallProgressIndicator_ballRadius, 0));
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPWaveBallProgressIndicator_android_textAppearance, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(b.q.TPWaveBallProgressIndicator_android_textColor, 0);
        if (resourceId != 0) {
            TextViewCompat.E(textView, resourceId);
        }
        if (resourceId2 != 0) {
            textView.setTextColor(e.a.a(getContext(), resourceId2));
        }
        d(tPWaveBallProgressView, tPWaveBallProgressView.getProgress());
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPWaveBallProgressIndicator(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_WaveBallProgressIndicator : i11);
    }

    public void d(@NotNull TPWaveBallProgressView tPWaveBallProgressView, float f10) {
        f0.p(tPWaveBallProgressView, "view");
        TextView textView = this.K;
        s0 s0Var = s0.f92571a;
        String format = String.format("%s%%", Arrays.copyOf(new Object[]{Integer.valueOf((int) f10)}, 1));
        f0.o(format, "format(format, *args)");
        textView.setText(format);
        a aVar = this.L;
        if (aVar != null) {
            aVar.a(f10);
        }
    }

    @Nullable
    public final a getOnProgressListener() {
        return this.L;
    }

    @NotNull
    public final TextView getProgressTextView() {
        return this.K;
    }

    @NotNull
    public final TPWaveBallProgressView getProgressView() {
        return this.J;
    }

    public final void setOnProgressListener(@Nullable a aVar) {
        this.L = aVar;
    }
}
