package skin.support.tpdesign.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.tplink.design.button.TPIndeterminateProgressButton;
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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010+\u001a\u00020*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010.\u001a\u00020\u0007\u0012\b\b\u0002\u0010/\u001a\u00020\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0014J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\nH\u0016J\u001a\u0010\u0019\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u0007H\u0014J\b\u0010\u001a\u001a\u00020\u0003H\u0016R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010)\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010$¨\u00062"}, d2 = {"Lskin/support/tpdesign/button/SkinTPIndeterminateProgressButton;", "Lcom/tplink/design/button/TPIndeterminateProgressButton;", "Lskin/support/widget/h;", "Lkotlin/d1;", "S", "T", "R", "", "backgroundResourceId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "strokeColorResourceId", "setStrokeColorResource", "rippleColorResourceId", "setRippleColorResource", "resId", "setDefaultText", "", "text", "setProgressText", "color", "setButtonTextColor", "P", "applySkin", "Lskin/support/widget/a;", "v2", "Lskin/support/widget/a;", "backgroundTintHelper", "Lskin/support/tpdesign/button/a;", "w2", "Lskin/support/tpdesign/button/a;", "buttonHelper", "x2", "I", "defaultTextResId", "y2", "progressTextResId", "O2", "textColorResId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPIndeterminateProgressButton extends TPIndeterminateProgressButton implements h {
    private int O2;
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    private final a f104114v2;
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    private final a f104115w2;

    /* renamed from: x2  reason: collision with root package name */
    private int f104116x2;

    /* renamed from: y2  reason: collision with root package name */
    private int f104117y2;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPIndeterminateProgressButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPIndeterminateProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPIndeterminateProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPIndeterminateProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.f104114v2 = aVar;
        a aVar2 = new a(this);
        this.f104115w2 = aVar2;
        aVar.e(attributeSet, i10, i11);
        aVar2.f(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPIndeterminateProgressButton, i10, i11 == 0 ? TPIndeterminateProgressButton.getDEF_STYLE_RES() : i11);
        int i12 = b.q.SkinTPIndeterminateProgressButton_android_text;
        if (E.A(i12)) {
            this.f104116x2 = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPIndeterminateProgressButton_progressText;
        if (E.A(i13)) {
            this.f104117y2 = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPIndeterminateProgressButton_android_textColor;
        if (E.A(i14)) {
            this.O2 = E.s(i14, 0);
        }
        E.G();
        S();
        R();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPIndeterminateProgressButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? TPIndeterminateProgressButton.getDEF_STYLE_RES() : i11);
    }

    private final void R() {
        int b10 = d.b(this.O2);
        this.O2 = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(getContext(), this.O2);
            f0.o(f10, "textColor");
            super.setButtonTextColor(f10);
        }
    }

    private final void S() {
        int b10 = d.b(this.f104116x2);
        this.f104116x2 = b10;
        if (b10 != 0) {
            super.setDefaultText((CharSequence) e.u(getContext(), this.f104116x2));
        }
    }

    private final void T() {
        int b10 = d.b(this.f104117y2);
        this.f104117y2 = b10;
        if (b10 != 0) {
            super.setProgressText((CharSequence) e.u(getContext(), this.f104117y2));
        }
    }

    /* access modifiers changed from: protected */
    public void P(@Nullable CharSequence charSequence, int i10) {
        super.P(charSequence, i10);
        if (charSequence != null || i10 == 0) {
            if (getInProgress()) {
                this.f104117y2 = 0;
            } else {
                this.f104116x2 = 0;
            }
        } else if (getInProgress()) {
            this.f104117y2 = i10;
            T();
        } else {
            this.f104116x2 = i10;
            S();
        }
    }

    public void applySkin() {
        this.f104114v2.a();
        this.f104115w2.a();
        if (getInProgress()) {
            T();
        } else {
            S();
        }
        R();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f104114v2.c();
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.f104114v2.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.f104114v2.h(colorStateList);
    }

    public void setButtonTextColor(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "color");
        super.setButtonTextColor(colorStateList);
        this.O2 = 0;
    }

    public void setDefaultText(int i10) {
        super.setDefaultText(i10);
        this.f104116x2 = i10;
        S();
    }

    public void setDefaultText(@Nullable CharSequence charSequence) {
        super.setDefaultText(charSequence);
        this.f104116x2 = 0;
    }

    public void setProgressText(int i10) {
        super.setProgressText(i10);
        this.f104117y2 = i10;
        T();
    }

    public void setProgressText(@Nullable CharSequence charSequence) {
        super.setProgressText(charSequence);
        this.f104117y2 = 0;
    }

    public void setRippleColorResource(int i10) {
        super.setRippleColorResource(i10);
        this.f104115w2.h(i10);
    }

    public void setStrokeColorResource(int i10) {
        super.setStrokeColorResource(i10);
        this.f104115w2.i(i10);
    }
}
