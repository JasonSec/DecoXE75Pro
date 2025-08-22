package skin.support.tpdesign.picker;

import android.util.AttributeSet;
import com.tplink.design.picker.TPDatePickerView;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.d;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J \u0010\u000f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u0002H\u0016R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0016\u0010\u001a\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0016\u0010\u001b\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014¨\u0006\u001e"}, d2 = {"Lskin/support/tpdesign/picker/a;", "Lskin/support/widget/d;", "Lkotlin/d1;", "f", "h", "g", "i", "e", "c", "d", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "j", "a", "Lcom/tplink/design/picker/TPDatePickerView;", "Lcom/tplink/design/picker/TPDatePickerView;", "view", "I", "leftTextColorId", "rightTextColorId", "normalTextColorId", "selectedTextColorId", "dividerColorId", "curtainColorId", "curtainPrimaryColorId", "<init>", "(Lcom/tplink/design/picker/TPDatePickerView;)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a extends d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final TPDatePickerView f104177c;

    /* renamed from: d  reason: collision with root package name */
    private int f104178d;

    /* renamed from: e  reason: collision with root package name */
    private int f104179e;

    /* renamed from: f  reason: collision with root package name */
    private int f104180f;

    /* renamed from: g  reason: collision with root package name */
    private int f104181g;

    /* renamed from: h  reason: collision with root package name */
    private int f104182h;

    /* renamed from: i  reason: collision with root package name */
    private int f104183i;

    /* renamed from: j  reason: collision with root package name */
    private int f104184j;

    public a(@NotNull TPDatePickerView tPDatePickerView) {
        f0.p(tPDatePickerView, "view");
        this.f104177c = tPDatePickerView;
    }

    private final void c() {
        int b10 = d.b(this.f104183i);
        this.f104183i = b10;
        if (b10 != 0) {
            this.f104177c.setCurtainColor(e.e(this.f104177c.getContext(), this.f104183i));
        }
    }

    private final void d() {
        int b10 = d.b(this.f104184j);
        this.f104184j = b10;
        if (b10 != 0) {
            this.f104177c.setCurtainPrimaryColor(e.e(this.f104177c.getContext(), this.f104184j));
        }
    }

    private final void e() {
        int b10 = d.b(this.f104182h);
        this.f104182h = b10;
        if (b10 != 0) {
            this.f104177c.setDividerColor(e.e(this.f104177c.getContext(), this.f104182h));
        }
    }

    private final void f() {
        int b10 = d.b(this.f104178d);
        this.f104178d = b10;
        if (b10 != 0) {
            this.f104177c.setLeftTextColor(e.e(this.f104177c.getContext(), this.f104178d));
        }
    }

    private final void g() {
        int b10 = d.b(this.f104180f);
        this.f104180f = b10;
        if (b10 != 0) {
            this.f104177c.setNormalTextColor(e.e(this.f104177c.getContext(), this.f104180f));
        }
    }

    private final void h() {
        int b10 = d.b(this.f104179e);
        this.f104179e = b10;
        if (b10 != 0) {
            this.f104177c.setRightTextColor(e.e(this.f104177c.getContext(), this.f104179e));
        }
    }

    private final void i() {
        int b10 = d.b(this.f104181g);
        this.f104181g = b10;
        if (b10 != 0) {
            this.f104177c.setSelectedTextColor(e.e(this.f104177c.getContext(), this.f104181g));
        }
    }

    public void a() {
        f();
        h();
        g();
        i();
        e();
        c();
        d();
    }

    public final void j(@Nullable AttributeSet attributeSet, int i10, int i11) {
        m E = m.E(this.f104177c.getContext(), attributeSet, b.q.DatePickerView, i10, i11);
        int i12 = b.q.DatePickerView_dpv_leftTextColor;
        if (E.A(i12)) {
            this.f104178d = E.s(i12, 0);
        }
        int i13 = b.q.DatePickerView_dpv_rightTextColor;
        if (E.A(i13)) {
            this.f104179e = E.s(i13, 0);
        }
        int i14 = b.q.DatePickerView_dpv_normalTextColor;
        if (E.A(i14)) {
            this.f104180f = E.s(i14, 0);
        }
        int i15 = b.q.DatePickerView_dpv_selectedTextColor;
        if (E.A(i15)) {
            this.f104181g = E.s(i15, 0);
        }
        int i16 = b.q.DatePickerView_dpv_dividerColor;
        if (E.A(i16)) {
            this.f104182h = E.s(i16, 0);
        }
        int i17 = b.q.DatePickerView_dpv_curtainColor;
        if (E.A(i17)) {
            this.f104183i = E.s(i17, 0);
        }
        E.G();
        m E2 = m.E(this.f104177c.getContext(), attributeSet, b.q.TPDatePickerView, i10, i11);
        int i18 = b.q.TPDatePickerView_dpv_curtainColorPrimary;
        if (E2.A(i18)) {
            this.f104184j = E.s(i18, 0);
            this.f104183i = 0;
        }
        E2.G();
        a();
    }
}
