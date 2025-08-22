package skin.support.tpdesign.picker;

import android.util.AttributeSet;
import com.tplink.design.picker.TPTimePickerView;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.d;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J \u0010\u000f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u0002H\u0016R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0016\u0010\u001a\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0016\u0010\u001b\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014¨\u0006\u001e"}, d2 = {"Lskin/support/tpdesign/picker/c;", "Lskin/support/widget/d;", "Lkotlin/d1;", "f", "h", "g", "i", "e", "c", "d", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "j", "a", "Lcom/tplink/design/picker/TPTimePickerView;", "Lcom/tplink/design/picker/TPTimePickerView;", "view", "I", "leftTextColorId", "rightTextColorId", "normalTextColorId", "selectedTextColorId", "dividerColorId", "curtainColorId", "curtainPrimaryColorId", "<init>", "(Lcom/tplink/design/picker/TPTimePickerView;)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class c extends d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final TPTimePickerView f104191c;

    /* renamed from: d  reason: collision with root package name */
    private int f104192d;

    /* renamed from: e  reason: collision with root package name */
    private int f104193e;

    /* renamed from: f  reason: collision with root package name */
    private int f104194f;

    /* renamed from: g  reason: collision with root package name */
    private int f104195g;

    /* renamed from: h  reason: collision with root package name */
    private int f104196h;

    /* renamed from: i  reason: collision with root package name */
    private int f104197i;

    /* renamed from: j  reason: collision with root package name */
    private int f104198j;

    public c(@NotNull TPTimePickerView tPTimePickerView) {
        f0.p(tPTimePickerView, "view");
        this.f104191c = tPTimePickerView;
    }

    private final void c() {
        int b10 = d.b(this.f104197i);
        this.f104197i = b10;
        if (b10 != 0) {
            this.f104191c.setCurtainColor(e.e(this.f104191c.getContext(), this.f104197i));
        }
    }

    private final void d() {
        int b10 = d.b(this.f104198j);
        this.f104198j = b10;
        if (b10 != 0) {
            this.f104191c.setCurtainPrimaryColor(e.e(this.f104191c.getContext(), this.f104198j));
        }
    }

    private final void e() {
        int b10 = d.b(this.f104196h);
        this.f104196h = b10;
        if (b10 != 0) {
            this.f104191c.setDividerColor(e.e(this.f104191c.getContext(), this.f104196h));
        }
    }

    private final void f() {
        int b10 = d.b(this.f104192d);
        this.f104192d = b10;
        if (b10 != 0) {
            this.f104191c.setLeftTextColor(e.e(this.f104191c.getContext(), this.f104192d));
        }
    }

    private final void g() {
        int b10 = d.b(this.f104194f);
        this.f104194f = b10;
        if (b10 != 0) {
            this.f104191c.setNormalTextColor(e.e(this.f104191c.getContext(), this.f104194f));
        }
    }

    private final void h() {
        int b10 = d.b(this.f104193e);
        this.f104193e = b10;
        if (b10 != 0) {
            this.f104191c.setRightTextColor(e.e(this.f104191c.getContext(), this.f104193e));
        }
    }

    private final void i() {
        int b10 = d.b(this.f104195g);
        this.f104195g = b10;
        if (b10 != 0) {
            this.f104191c.setSelectedTextColor(e.e(this.f104191c.getContext(), this.f104195g));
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
        m E = m.E(this.f104191c.getContext(), attributeSet, b.q.TimePickerView, i10, i11);
        int i12 = b.q.TimePickerView_tpv_leftTextColor;
        if (E.A(i12)) {
            this.f104192d = E.s(i12, 0);
        }
        int i13 = b.q.TimePickerView_tpv_rightTextColor;
        if (E.A(i13)) {
            this.f104193e = E.s(i13, 0);
        }
        int i14 = b.q.TimePickerView_tpv_normalTextColor;
        if (E.A(i14)) {
            this.f104194f = E.s(i14, 0);
        }
        int i15 = b.q.TimePickerView_tpv_selectedTextColor;
        if (E.A(i15)) {
            this.f104195g = E.s(i15, 0);
        }
        int i16 = b.q.TimePickerView_tpv_dividerColor;
        if (E.A(i16)) {
            this.f104196h = E.s(i16, 0);
        }
        int i17 = b.q.TimePickerView_tpv_curtainColor;
        if (E.A(i17)) {
            this.f104197i = E.s(i17, 0);
        }
        E.G();
        m E2 = m.E(this.f104191c.getContext(), attributeSet, b.q.TPTimePickerView, i10, i11);
        int i18 = b.q.TPTimePickerView_tpv_curtainColorPrimary;
        if (E2.A(i18)) {
            this.f104198j = E.s(i18, 0);
            this.f104197i = 0;
        }
        E2.G();
        a();
    }
}
