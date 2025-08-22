package skin.support.tpdesign.indicator;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.tplink.design.indicator.TPWaveBallProgressIndicator;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010#\u001a\u00020\u0006\u0012\b\b\u0002\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0014J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013¨\u0006'"}, d2 = {"Lskin/support/tpdesign/indicator/SkinTPWaveBallProgressIndicator;", "Lcom/tplink/design/indicator/TPWaveBallProgressIndicator;", "Lskin/support/widget/h;", "Lkotlin/d1;", "G", "F", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "applySkin", "Lskin/support/widget/a;", "M", "Lskin/support/widget/a;", "backgroundTintHelper", "P", "I", "wave1ColorStartId", "Q", "wave1ColorEndId", "S", "wave2ColorStartId", "W", "wave2ColorEndId", "b1", "outerCircleColorId", "i1", "progressTextColorId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPWaveBallProgressIndicator extends TPWaveBallProgressIndicator implements h {
    @NotNull
    private final a M;
    private int P;
    private int Q;
    private int S;
    private int W;

    /* renamed from: b1  reason: collision with root package name */
    private int f104132b1;

    /* renamed from: i1  reason: collision with root package name */
    private int f104133i1;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPWaveBallProgressIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPWaveBallProgressIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPWaveBallProgressIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPWaveBallProgressIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.M = aVar;
        aVar.e(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPWaveBallProgressIndicator, i10, i11);
        int i12 = b.q.SkinTPWaveBallProgressIndicator_wave1ColorStart;
        if (E.A(i12)) {
            this.P = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPWaveBallProgressIndicator_wave1ColorEnd;
        if (E.A(i13)) {
            this.Q = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPWaveBallProgressIndicator_wave2ColorStart;
        if (E.A(i14)) {
            this.S = E.s(i14, 0);
        }
        int i15 = b.q.SkinTPWaveBallProgressIndicator_wave2ColorEnd;
        if (E.A(i15)) {
            this.W = E.s(i15, 0);
        }
        int i16 = b.q.SkinTPWaveBallProgressIndicator_outerCircleColor;
        if (E.A(i16)) {
            this.f104132b1 = E.s(i16, 0);
        }
        if (E.A(i16)) {
            this.f104133i1 = E.s(b.q.SkinTPWaveBallProgressIndicator_android_textColor, 0);
        }
        E.G();
        G();
        F();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPWaveBallProgressIndicator(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_WaveBallProgressIndicator : i11);
    }

    private final void F() {
        int b10 = d.b(this.f104133i1);
        this.f104133i1 = b10;
        if (b10 != 0) {
            getProgressTextView().setTextColor(e.f(getContext(), this.f104133i1));
        }
    }

    private final void G() {
        int b10 = d.b(this.P);
        this.P = b10;
        if (b10 != 0) {
            getProgressView().setWave1ColorStart(e.e(getContext(), this.P));
        }
        int b11 = d.b(this.Q);
        this.Q = b11;
        if (b11 != 0) {
            getProgressView().setWave1ColorEnd(e.e(getContext(), this.Q));
        }
        int b12 = d.b(this.S);
        this.S = b12;
        if (b12 != 0) {
            getProgressView().setWave2ColorStart(e.e(getContext(), this.S));
        }
        int b13 = d.b(this.W);
        this.W = b13;
        if (b13 != 0) {
            getProgressView().setWave2ColorEnd(e.e(getContext(), this.W));
        }
        int b14 = d.b(this.f104132b1);
        this.f104132b1 = b14;
        if (b14 != 0) {
            ColorStateList f10 = e.f(getContext(), this.f104132b1);
            getProgressView().setOuterCircleColor(f10 != null ? f10.getDefaultColor() : e.e(getContext(), this.f104132b1));
        }
    }

    public void applySkin() {
        this.M.a();
        G();
        F();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.M.c();
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.M.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.M.h(colorStateList);
    }
}
