package skin.support.tpdesign.indicator;

import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import com.tplink.design.indicator.TPPageIndicator;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.content.res.k;
import skin.support.widget.d;
import skin.support.widget.m;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J \u0010\n\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0007J\u0010\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0010\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u0007J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\u0006\u0010\u0012\u001a\u00020\u0002R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001e"}, d2 = {"Lskin/support/tpdesign/indicator/a;", "Lskin/support/widget/d;", "Lkotlin/d1;", "c", "d", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "f", "resId", "g", "Landroid/content/res/ColorStateList;", "tint", "i", "h", "a", "e", "Lcom/tplink/design/indicator/TPPageIndicator;", "Lcom/tplink/design/indicator/TPPageIndicator;", "view", "Lskin/support/widget/a;", "Lskin/support/widget/a;", "backgroundTintHelper", "I", "indicatorIconId", "indicatorTintColorId", "<init>", "(Lcom/tplink/design/indicator/TPPageIndicator;)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a extends d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final TPPageIndicator f104136c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final skin.support.widget.a f104137d;

    /* renamed from: e  reason: collision with root package name */
    private int f104138e;

    /* renamed from: f  reason: collision with root package name */
    private int f104139f;

    public a(@NotNull TPPageIndicator tPPageIndicator) {
        f0.p(tPPageIndicator, "view");
        this.f104136c = tPPageIndicator;
        this.f104137d = new skin.support.widget.a(tPPageIndicator);
    }

    private final void c() {
        int b10 = d.b(this.f104138e);
        this.f104138e = b10;
        if (b10 != 0) {
            this.f104136c.setIndicator(k.a(this.f104136c.getContext(), this.f104138e));
        }
    }

    private final void d() {
        ColorStateList f10;
        int b10 = d.b(this.f104139f);
        this.f104139f = b10;
        if (b10 != 0 && (f10 = e.f(this.f104136c.getContext(), this.f104139f)) != null) {
            this.f104136c.setTintIndicator(f10);
        }
    }

    public void a() {
        this.f104137d.a();
        c();
        d();
    }

    public final void e() {
        this.f104137d.c();
    }

    public final void f(@Nullable AttributeSet attributeSet, int i10, int i11) {
        m E = m.E(this.f104136c.getContext(), attributeSet, b.q.TPPageIndicator, i10, i11);
        int i12 = b.q.TPPageIndicator_indicatorIcon;
        if (E.A(i12)) {
            this.f104138e = E.s(i12, 0);
        }
        int i13 = b.q.TPPageIndicator_indicatorIconTint;
        if (E.A(i13)) {
            this.f104139f = E.s(i13, 0);
        }
        a();
    }

    public final void g(int i10) {
        this.f104137d.f(i10);
    }

    public final void h(@DrawableRes int i10) {
        this.f104138e = i10;
        c();
        d();
    }

    public final void i(@Nullable ColorStateList colorStateList) {
        this.f104137d.h(colorStateList);
    }
}
