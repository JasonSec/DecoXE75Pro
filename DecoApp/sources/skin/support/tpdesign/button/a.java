package skin.support.tpdesign.button;

import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.tplink.design.button.TPConstraintButton;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.d;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J \u0010\u000b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u0002H\u0016R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016¨\u0006\u001c"}, d2 = {"Lskin/support/tpdesign/button/a;", "Lskin/support/widget/d;", "Lkotlin/d1;", "c", "e", "d", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "f", "iconTintResourceId", "g", "strokeColorResourceId", "i", "rippleColorResourceId", "h", "a", "Lcom/tplink/design/button/TPConstraintButton;", "Lcom/tplink/design/button/TPConstraintButton;", "view", "I", "backgroundTinResId", "strokeColorResId", "rippleColorResId", "<init>", "(Lcom/tplink/design/button/TPConstraintButton;)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a extends d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final TPConstraintButton f104122c;

    /* renamed from: d  reason: collision with root package name */
    private int f104123d;

    /* renamed from: e  reason: collision with root package name */
    private int f104124e;

    /* renamed from: f  reason: collision with root package name */
    private int f104125f;

    public a(@NotNull TPConstraintButton tPConstraintButton) {
        f0.p(tPConstraintButton, "view");
        this.f104122c = tPConstraintButton;
    }

    private final void c() {
        ColorStateList f10;
        int b10 = d.b(this.f104123d);
        this.f104123d = b10;
        if (b10 != 0 && (f10 = e.f(this.f104122c.getContext(), this.f104123d)) != null) {
            this.f104122c.setBackgroundTintList(f10);
        }
    }

    private final void d() {
        ColorStateList f10;
        int b10 = d.b(this.f104125f);
        this.f104125f = b10;
        if (b10 != 0 && (f10 = e.f(this.f104122c.getContext(), this.f104125f)) != null) {
            this.f104122c.setRippleColor(f10);
        }
    }

    private final void e() {
        ColorStateList f10;
        int b10 = d.b(this.f104124e);
        this.f104124e = b10;
        if (b10 != 0 && (f10 = e.f(this.f104122c.getContext(), this.f104124e)) != null) {
            this.f104122c.setStrokeColor(f10);
        }
    }

    public void a() {
        c();
        e();
        d();
    }

    public final void f(@Nullable AttributeSet attributeSet, int i10, int i11) {
        m E = m.E(this.f104122c.getContext(), attributeSet, b.q.TPConstraintButton, i10, i11);
        int i12 = b.q.TPConstraintButton_backgroundTint;
        if (E.A(i12)) {
            this.f104123d = E.s(i12, 0);
        }
        int i13 = b.q.TPConstraintButton_strokeColor;
        if (E.A(i13)) {
            this.f104124e = E.s(i13, 0);
        }
        int i14 = b.q.TPConstraintButton_rippleColor;
        if (E.A(i14)) {
            this.f104125f = E.s(i14, 0);
        }
        E.G();
        a();
    }

    public final void g(int i10) {
        this.f104123d = i10;
        c();
    }

    public final void h(int i10) {
        this.f104125f = i10;
        d();
    }

    public final void i(int i10) {
        this.f104124e = i10;
        e();
    }
}
