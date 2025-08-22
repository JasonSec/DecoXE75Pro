package skin.support.tpdesign.indicator;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.tplink.design.indicator.TPLoadingIndicator;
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

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0006\u0012\b\b\u0002\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0014J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006#"}, d2 = {"Lskin/support/tpdesign/indicator/SkinTPLoadingIndicator;", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "Lskin/support/widget/h;", "Lkotlin/d1;", "J", "K", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "color", "setLoadingIconTint", "colorStateList", "setLoadingLabelColor", "applySkin", "Lskin/support/widget/a;", "W", "Lskin/support/widget/a;", "backgroundTintHelper", "b1", "I", "loadingIconColorId", "i1", "loadingTextColorId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPLoadingIndicator extends TPLoadingIndicator implements h {
    @NotNull
    private final a W;

    /* renamed from: b1  reason: collision with root package name */
    private int f104130b1;

    /* renamed from: i1  reason: collision with root package name */
    private int f104131i1;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPLoadingIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPLoadingIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPLoadingIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPLoadingIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.W = aVar;
        aVar.e(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPLoadingIndicator, i10, i11);
        int i12 = b.q.SkinTPLoadingIndicator_loadingIconTint;
        if (E.A(i12)) {
            this.f104130b1 = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPLoadingIndicator_android_textColor;
        if (E.A(i13)) {
            this.f104131i1 = E.s(i13, 0);
        }
        E.G();
        J();
        K();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPLoadingIndicator(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.loadingIndicatorStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_LoadingIndicator : i11);
    }

    private final void J() {
        int b10 = d.b(this.f104130b1);
        this.f104130b1 = b10;
        if (b10 != 0) {
            super.setLoadingIconTint(e.f(getContext(), this.f104130b1));
        }
    }

    private final void K() {
        int b10 = d.b(this.f104131i1);
        this.f104131i1 = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(getContext(), this.f104131i1);
            f0.o(f10, "textColor");
            super.setLoadingLabelColor(f10);
        }
    }

    public void applySkin() {
        this.W.a();
        J();
        K();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.W.c();
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.W.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.W.h(colorStateList);
    }

    public void setLoadingIconTint(int i10) {
        super.setLoadingIconTint(i10);
        this.f104130b1 = i10;
        J();
    }

    public void setLoadingIconTint(@Nullable ColorStateList colorStateList) {
        super.setLoadingIconTint(colorStateList);
        this.f104130b1 = 0;
    }

    public void setLoadingLabelColor(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "color");
        super.setLoadingLabelColor(colorStateList);
        this.f104131i1 = 0;
    }
}
