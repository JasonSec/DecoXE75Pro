package skin.support.tpdesign.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.tplink.design.button.TPProgressButton;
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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010/\u001a\u00020.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\b\b\u0002\u00102\u001a\u00020\b\u0012\b\b\u0002\u00103\u001a\u00020\b¢\u0006\u0004\b4\u00105J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0014J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\bH\u0016J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\bH\u0016J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010)\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010$R\u0016\u0010+\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010$R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010$¨\u00066"}, d2 = {"Lskin/support/tpdesign/button/SkinTPProgressButton;", "Lcom/tplink/design/button/TPProgressButton;", "Lskin/support/widget/h;", "Lkotlin/d1;", "O", "P", "N", "M", "", "backgroundResourceId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "strokeColorResourceId", "setStrokeColorResource", "rippleColorResourceId", "setRippleColorResource", "resId", "setDefaultText", "", "text", "setProgressText", "color", "setButtonTextColor", "applySkin", "Lskin/support/widget/a;", "w2", "Lskin/support/widget/a;", "backgroundTintHelper", "Lskin/support/tpdesign/button/a;", "x2", "Lskin/support/tpdesign/button/a;", "buttonHelper", "y2", "I", "defaultTextResId", "O2", "progressTextResId", "V2", "textColorResId", "w3", "startColorResId", "E3", "endColorResId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPProgressButton extends TPProgressButton implements h {
    private int E3;
    private int O2;
    private int V2;
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    private final a f104118w2;

    /* renamed from: w3  reason: collision with root package name */
    private int f104119w3;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final a f104120x2;

    /* renamed from: y2  reason: collision with root package name */
    private int f104121y2;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPProgressButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPProgressButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.f104118w2 = aVar;
        a aVar2 = new a(this);
        this.f104120x2 = aVar2;
        aVar.e(attributeSet, i10, i11);
        aVar2.f(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPProgressButton, i10, i11 == 0 ? TPProgressButton.getDEF_STYLE_RES() : i11);
        int i12 = b.q.SkinTPProgressButton_android_text;
        if (E.A(i12)) {
            this.f104121y2 = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPProgressButton_progressText;
        if (E.A(i13)) {
            this.O2 = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPProgressButton_android_textColor;
        if (E.A(i14)) {
            this.V2 = E.s(i14, 0);
        }
        int i15 = b.q.SkinTPProgressButton_indicatorStartColor;
        if (E.A(i15)) {
            this.f104119w3 = E.s(i15, 0);
        }
        int i16 = b.q.SkinTPProgressButton_indicatorEndColor;
        if (E.A(i16)) {
            this.E3 = E.s(i16, 0);
        }
        E.G();
        O();
        N();
        M();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPProgressButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? TPProgressButton.getDEF_STYLE_RES() : i11);
    }

    private final void M() {
        this.f104119w3 = d.b(this.f104119w3);
        this.E3 = d.b(this.E3);
        Integer num = null;
        Integer valueOf = this.f104119w3 != 0 ? Integer.valueOf(e.e(getContext(), this.f104119w3)) : null;
        if (this.E3 != 0) {
            num = Integer.valueOf(e.e(getContext(), this.E3));
        }
        setButtonProgressColor(valueOf, num);
    }

    private final void N() {
        int b10 = d.b(this.V2);
        this.V2 = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(getContext(), this.V2);
            f0.o(f10, "textColor");
            super.setButtonTextColor(f10);
        }
    }

    private final void O() {
        int b10 = d.b(this.f104121y2);
        this.f104121y2 = b10;
        if (b10 != 0) {
            super.setDefaultText((CharSequence) e.u(getContext(), this.f104121y2));
        }
    }

    private final void P() {
        int b10 = d.b(this.O2);
        this.O2 = b10;
        if (b10 != 0) {
            super.setProgressText((CharSequence) e.u(getContext(), this.O2));
        }
    }

    public void applySkin() {
        this.f104118w2.a();
        this.f104120x2.a();
        if (getInProgress()) {
            P();
        } else {
            O();
        }
        N();
        M();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f104118w2.c();
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.f104118w2.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.f104118w2.h(colorStateList);
    }

    public void setButtonTextColor(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "color");
        super.setButtonTextColor(colorStateList);
        this.V2 = 0;
    }

    public void setDefaultText(int i10) {
        super.setDefaultText(i10);
        this.f104121y2 = i10;
        O();
    }

    public void setDefaultText(@Nullable CharSequence charSequence) {
        super.setDefaultText(charSequence);
        this.f104121y2 = 0;
    }

    public void setProgressText(int i10) {
        super.setProgressText(i10);
        this.O2 = i10;
        P();
    }

    public void setProgressText(@Nullable CharSequence charSequence) {
        super.setProgressText(charSequence);
        this.O2 = 0;
    }

    public void setRippleColorResource(int i10) {
        super.setRippleColorResource(i10);
        this.f104120x2.h(i10);
    }

    public void setStrokeColorResource(int i10) {
        super.setStrokeColorResource(i10);
        this.f104120x2.i(i10);
    }
}
