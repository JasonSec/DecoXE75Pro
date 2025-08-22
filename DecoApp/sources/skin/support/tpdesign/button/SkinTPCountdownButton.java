package skin.support.tpdesign.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.tplink.design.button.TPCountdownButton;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u00105\u001a\u000204\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\b\b\u0002\u00108\u001a\u00020\t\u0012\b\b\u0002\u00109\u001a\u00020\t¢\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0014J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\tH\u0016J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0016J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0016J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\tH\u0016J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\tH\u0016J\b\u0010 \u001a\u00020\u0003H\u0016R\u0014\u0010$\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010+\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u0016\u0010-\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010&R\u0016\u0010/\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010&R\u0016\u00101\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010&R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010&¨\u0006<"}, d2 = {"Lskin/support/tpdesign/button/SkinTPCountdownButton;", "Lcom/tplink/design/button/TPCountdownButton;", "Lskin/support/widget/h;", "Lkotlin/d1;", "e0", "d0", "f0", "c0", "b0", "", "backgroundResourceId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "resId", "setOuterCircleColorResource", "color", "setOuterCircleColor", "startResId", "endResId", "setInnerCircleColorResource", "startColor", "endColor", "setInnerCircleColor", "setProgressColorResource", "setProgressColor", "setHookColorResource", "setHookColor", "setButtonTextColorResource", "setButtonTextColor", "applySkin", "Lskin/support/widget/a;", "M5", "Lskin/support/widget/a;", "backgroundTintHelper", "G6", "I", "outerCircleColorResId", "P7", "innerCircleColorStartResId", "S7", "innerCircleColorEndResId", "P9", "progressColorStartResId", "sa", "progressColorEndResId", "cc", "buttonTextColorResId", "dc", "hookColorResId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPCountdownButton extends TPCountdownButton implements h {
    private int G6;
    @NotNull
    private final a M5;
    private int P7;
    private int P9;
    private int S7;

    /* renamed from: cc  reason: collision with root package name */
    private int f104111cc;

    /* renamed from: dc  reason: collision with root package name */
    private int f104112dc;

    /* renamed from: sa  reason: collision with root package name */
    private int f104113sa;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPCountdownButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPCountdownButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPCountdownButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPCountdownButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.M5 = aVar;
        aVar.e(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPCountdownButton, i10, i11);
        int i12 = b.q.SkinTPCountdownButton_outerCircleColor;
        if (E.A(i12)) {
            this.G6 = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPCountdownButton_innerCircleColorStart;
        if (E.A(i13)) {
            this.P7 = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPCountdownButton_innerCircleColorEnd;
        if (E.A(i14)) {
            this.S7 = E.s(i14, 0);
        }
        int i15 = b.q.SkinTPCountdownButton_progressColorStart;
        if (E.A(i15)) {
            this.P9 = E.s(i15, 0);
        }
        int i16 = b.q.SkinTPCountdownButton_progressColorEnd;
        if (E.A(i16)) {
            this.f104113sa = E.s(i16, 0);
        }
        int i17 = b.q.SkinTPCountdownButton_hookColor;
        if (E.A(i17)) {
            this.f104112dc = E.s(i17, 0);
        }
        int i18 = b.q.SkinTPCountdownButton_android_textColor;
        if (E.A(i18)) {
            this.f104111cc = E.s(i18, 0);
        }
        E.G();
        e0();
        d0();
        f0();
        c0();
        b0();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPCountdownButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.countDownButtonStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_Button_Countdown : i11);
    }

    private final void b0() {
        int b10 = d.b(this.f104111cc);
        this.f104111cc = b10;
        if (b10 != 0) {
            super.setButtonTextColor(e.e(getContext(), this.f104111cc));
        }
    }

    private final void c0() {
        int b10 = d.b(this.f104112dc);
        this.f104112dc = b10;
        if (b10 != 0) {
            super.setHookColor(e.e(getContext(), this.f104112dc));
        }
    }

    private final void d0() {
        this.P7 = d.b(this.P7);
        int b10 = d.b(this.S7);
        this.S7 = b10;
        if (this.P7 != 0 && b10 != 0) {
            super.setInnerCircleColor(e.e(getContext(), this.P7), e.e(getContext(), this.S7));
        }
    }

    private final void e0() {
        int b10 = d.b(this.G6);
        this.G6 = b10;
        if (b10 != 0) {
            super.setOuterCircleColor(e.e(getContext(), this.G6));
        }
    }

    private final void f0() {
        this.P9 = d.b(this.P9);
        int b10 = d.b(this.f104113sa);
        this.f104113sa = b10;
        if (this.P9 != 0 && b10 != 0) {
            super.setProgressColor(e.e(getContext(), this.P9), e.e(getContext(), this.f104113sa));
        }
    }

    public void applySkin() {
        this.M5.a();
        e0();
        d0();
        f0();
        c0();
        b0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.M5.c();
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.M5.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.M5.h(colorStateList);
    }

    public void setButtonTextColor(int i10) {
        super.setButtonTextColor(i10);
        this.f104111cc = 0;
    }

    public void setButtonTextColorResource(int i10) {
        super.setButtonTextColorResource(i10);
        this.f104111cc = i10;
        b0();
    }

    public void setHookColor(int i10) {
        super.setHookColor(i10);
        this.f104112dc = 0;
    }

    public void setHookColorResource(int i10) {
        super.setHookColorResource(i10);
        this.f104112dc = i10;
        c0();
    }

    public void setInnerCircleColor(int i10, int i11) {
        super.setInnerCircleColor(i10, i11);
        this.P7 = 0;
        this.S7 = 0;
    }

    public void setInnerCircleColorResource(int i10, int i11) {
        super.setInnerCircleColorResource(i10, i11);
        this.P7 = i10;
        this.S7 = i11;
        d0();
    }

    public void setOuterCircleColor(int i10) {
        super.setOuterCircleColor(i10);
        this.G6 = 0;
    }

    public void setOuterCircleColorResource(int i10) {
        super.setOuterCircleColorResource(i10);
        this.G6 = i10;
        e0();
    }

    public void setProgressColor(int i10, int i11) {
        super.setProgressColor(i10, i11);
        this.P9 = 0;
        this.f104113sa = 0;
    }

    public void setProgressColorResource(int i10, int i11) {
        super.setProgressColorResource(i10, i11);
        this.P9 = i10;
        this.f104113sa = i11;
        f0();
    }
}
