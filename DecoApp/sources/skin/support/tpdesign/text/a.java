package skin.support.tpdesign.text;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.StyleRes;
import com.tplink.design.text.TPInnerErrorTextField;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import skin.support.content.res.e;
import skin.support.content.res.k;
import skin.support.widget.d;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b(\u0010)J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0012\u0010\u000b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u000f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tJ\u000e\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\tJ\u000e\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\tJ\u000e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\tJ\b\u0010\u001a\u001a\u00020\u0002H\u0016R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0016\u0010 \u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0016\u0010\"\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0016\u0010#\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0016\u0010$\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0016\u0010&\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001e¨\u0006*"}, d2 = {"Lskin/support/tpdesign/text/a;", "Lskin/support/widget/d;", "Lkotlin/d1;", "d", "e", "f", "h", "c", "g", "", "resId", "j", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "i", "errorAppearance", "l", "helperAppearance", "m", "hintTextColor", "n", "drawableResId", "p", "k", "o", "a", "Lcom/tplink/design/text/TPInnerErrorTextField;", "Lcom/tplink/design/text/TPInnerErrorTextField;", "mView", "I", "mHintTextColorResId", "mErrorTextColorResId", "mHelperTextColorResId", "mStartIconResId", "mStartIconTintResId", "mPasswordIconResId", "mPasswordIconTintResId", "mClearIconResId", "mClearIconTintResId", "<init>", "(Lcom/tplink/design/text/TPInnerErrorTextField;)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a extends d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final TPInnerErrorTextField f104246c;

    /* renamed from: d  reason: collision with root package name */
    private int f104247d;

    /* renamed from: e  reason: collision with root package name */
    private int f104248e;

    /* renamed from: f  reason: collision with root package name */
    private int f104249f;

    /* renamed from: g  reason: collision with root package name */
    private int f104250g;

    /* renamed from: h  reason: collision with root package name */
    private int f104251h;

    /* renamed from: i  reason: collision with root package name */
    private int f104252i;

    /* renamed from: j  reason: collision with root package name */
    private int f104253j;

    /* renamed from: k  reason: collision with root package name */
    private int f104254k;

    /* renamed from: l  reason: collision with root package name */
    private int f104255l;

    public a(@NotNull TPInnerErrorTextField tPInnerErrorTextField) {
        f0.p(tPInnerErrorTextField, "mView");
        this.f104246c = tPInnerErrorTextField;
    }

    private final void c() {
        ColorStateList f10;
        Drawable a10;
        int b10 = d.b(this.f104254k);
        this.f104254k = b10;
        if (!(b10 == 0 || (a10 = k.a(this.f104246c.getContext(), this.f104254k)) == null)) {
            this.f104246c.setEndIconDrawable(a10);
        }
        int b11 = d.b(this.f104255l);
        this.f104255l = b11;
        if (b11 != 0 && (f10 = e.f(this.f104246c.getContext(), this.f104255l)) != null) {
            this.f104246c.setEndIconTintList((ColorStateList) null);
            this.f104246c.setEndIconTintList(f10);
        }
    }

    private final void d() {
        ColorStateList f10;
        int b10 = d.b(this.f104248e);
        this.f104248e = b10;
        if (b10 != 0 && (f10 = e.f(this.f104246c.getContext(), this.f104248e)) != null) {
            this.f104246c.setErrorTextColor(f10);
        }
    }

    private final void e() {
        ColorStateList f10;
        int b10 = d.b(this.f104249f);
        this.f104249f = b10;
        if (b10 != 0 && (f10 = e.f(this.f104246c.getContext(), this.f104249f)) != null) {
            this.f104246c.setHelperTextColor(f10);
        }
    }

    private final void f() {
        ColorStateList f10;
        int b10 = d.b(this.f104247d);
        this.f104247d = b10;
        if (b10 != 0 && (f10 = e.f(this.f104246c.getContext(), this.f104247d)) != null) {
            this.f104246c.setHintTextColor(f10);
        }
    }

    private final void g() {
        ColorStateList f10;
        Drawable a10;
        int b10 = d.b(this.f104252i);
        this.f104252i = b10;
        if (!(b10 == 0 || (a10 = k.a(this.f104246c.getContext(), this.f104252i)) == null)) {
            this.f104246c.setPasswordIconDrawable(a10);
        }
        int b11 = d.b(this.f104253j);
        this.f104253j = b11;
        if (b11 != 0 && (f10 = e.f(this.f104246c.getContext(), this.f104253j)) != null) {
            this.f104246c.setPasswordIconTintList((ColorStateList) null);
            this.f104246c.setPasswordIconTintList(f10);
        }
    }

    private final void h() {
        ColorStateList f10;
        Drawable a10;
        int b10 = d.b(this.f104250g);
        this.f104250g = b10;
        if (!(b10 == 0 || (a10 = k.a(this.f104246c.getContext(), this.f104250g)) == null)) {
            this.f104246c.setStartIconDrawable(a10);
        }
        int b11 = d.b(this.f104251h);
        this.f104251h = b11;
        if (b11 != 0 && (f10 = e.f(this.f104246c.getContext(), this.f104251h)) != null) {
            this.f104246c.setStartIconTintList((ColorStateList) null);
            this.f104246c.setStartIconTintList(f10);
        }
    }

    private final int j(@StyleRes int i10) {
        if (i10 != 0) {
            TypedArray obtainStyledAttributes = this.f104246c.getContext().obtainStyledAttributes(i10, b.q.TextAppearance);
            f0.o(obtainStyledAttributes, "mView.context.obtainStyl…styleable.TextAppearance)");
            int i11 = b.q.TextAppearance_android_textColor;
            if (obtainStyledAttributes.hasValue(i11)) {
                return obtainStyledAttributes.getResourceId(i11, 0);
            }
            obtainStyledAttributes.recycle();
        }
        return 0;
    }

    public void a() {
        d();
        e();
        f();
        h();
        c();
        g();
    }

    public final void i(@Nullable AttributeSet attributeSet, int i10) {
        int j10;
        int j11;
        int j12;
        m E = m.E(this.f104246c.getContext(), attributeSet, b.q.TPInnerErrorTextField, i10, b.p.Widget_TPDesign_TextInputLayout_InnerError);
        int i11 = b.q.TPInnerErrorTextField_android_textColorHint;
        if (E.A(i11)) {
            this.f104247d = E.s(i11, 0);
        }
        int i12 = b.q.TPInnerErrorTextField_hintTextAppearance;
        if (E.A(i12) && (j12 = j(E.s(i12, 0))) != 0) {
            this.f104247d = j12;
        }
        int i13 = b.q.TPInnerErrorTextField_hintTextColor;
        if (E.A(i13)) {
            this.f104247d = E.s(i13, 0);
        }
        int i14 = b.q.TPInnerErrorTextField_errorTextAppearance;
        if (E.A(i14) && (j11 = j(E.s(i14, 0))) != 0) {
            this.f104248e = j11;
        }
        int i15 = b.q.TPInnerErrorTextField_errorTextColor;
        if (E.A(i15)) {
            this.f104248e = E.s(i15, 0);
        }
        int i16 = b.q.TPInnerErrorTextField_helperTextTextAppearance;
        if (E.A(i16) && (j10 = j(E.s(i16, 0))) != 0) {
            this.f104249f = j10;
        }
        int i17 = b.q.TPInnerErrorTextField_helperTextTextColor;
        if (E.A(i17)) {
            this.f104249f = E.s(i17, 0);
        }
        int i18 = b.q.TPInnerErrorTextField_startIconDrawable;
        if (E.A(i18)) {
            this.f104250g = E.s(i18, 0);
        }
        int i19 = b.q.TPInnerErrorTextField_startIconTint;
        if (E.A(i19)) {
            this.f104251h = E.s(i19, 0);
        }
        if (E.A(b.q.TPInnerErrorTextField_innerPasswordToggleEnabled)) {
            int i20 = b.q.TPInnerErrorTextField_passwordToggleDrawable;
            if (E.A(i20)) {
                this.f104252i = E.s(i20, 0);
            }
            if (E.A(b.q.TPInnerErrorTextField_endIconTint)) {
                this.f104253j = E.s(b.q.TPInnerErrorTextField_passwordToggleTint, 0);
            }
        }
        if (E.A(b.q.TPInnerErrorTextField_innerClearTextEnabled)) {
            int i21 = b.q.TPInnerErrorTextField_endIconDrawable;
            if (E.A(i21)) {
                this.f104254k = E.s(i21, 0);
            }
            int i22 = b.q.TPInnerErrorTextField_endIconTint;
            if (E.A(i22)) {
                this.f104255l = E.s(i22, 0);
            }
        }
        E.G();
        a();
    }

    public final void k(int i10) {
        this.f104254k = i10;
        this.f104255l = 0;
        c();
    }

    public final void l(int i10) {
        int j10 = j(i10);
        if (j10 != 0) {
            this.f104248e = j10;
            d();
        }
    }

    public final void m(int i10) {
        int j10 = j(i10);
        if (j10 != 0) {
            this.f104249f = j10;
            e();
        }
    }

    public final void n(int i10) {
        this.f104247d = i10;
        if (i10 != 0) {
            f();
        }
    }

    public final void o(int i10) {
        this.f104252i = i10;
        this.f104253j = 0;
        g();
    }

    public final void p(int i10) {
        this.f104250g = i10;
        this.f104251h = 0;
        h();
    }
}
