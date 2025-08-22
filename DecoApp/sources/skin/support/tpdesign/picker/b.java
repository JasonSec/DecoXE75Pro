package skin.support.tpdesign.picker;

import android.util.AttributeSet;
import com.tplink.design.picker.TPTimePeriodPickerView;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.d;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J \u0010\r\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\b\u0010\u000e\u001a\u00020\u0002H\u0016R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u001a"}, d2 = {"Lskin/support/tpdesign/picker/b;", "Lskin/support/widget/d;", "Lkotlin/d1;", "f", "e", "g", "d", "c", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "h", "a", "Lcom/tplink/design/picker/TPTimePeriodPickerView;", "Lcom/tplink/design/picker/TPTimePeriodPickerView;", "view", "I", "rightTextColorId", "normalTextColorId", "selectedTextColorId", "dividerColorId", "curtainPrimaryColorId", "<init>", "(Lcom/tplink/design/picker/TPTimePeriodPickerView;)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class b extends d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final TPTimePeriodPickerView f104185c;

    /* renamed from: d  reason: collision with root package name */
    private int f104186d;

    /* renamed from: e  reason: collision with root package name */
    private int f104187e;

    /* renamed from: f  reason: collision with root package name */
    private int f104188f;

    /* renamed from: g  reason: collision with root package name */
    private int f104189g;

    /* renamed from: h  reason: collision with root package name */
    private int f104190h;

    public b(@NotNull TPTimePeriodPickerView tPTimePeriodPickerView) {
        f0.p(tPTimePeriodPickerView, "view");
        this.f104185c = tPTimePeriodPickerView;
    }

    private final void c() {
        int b10 = d.b(this.f104190h);
        this.f104190h = b10;
        if (b10 != 0) {
            this.f104185c.setCurtainPrimaryColor(e.e(this.f104185c.getContext(), this.f104190h));
        }
    }

    private final void d() {
        int b10 = d.b(this.f104189g);
        this.f104189g = b10;
        if (b10 != 0) {
            this.f104185c.setDividerColor(e.e(this.f104185c.getContext(), this.f104189g));
        }
    }

    private final void e() {
        int b10 = d.b(this.f104187e);
        this.f104187e = b10;
        if (b10 != 0) {
            this.f104185c.setNormalTextColor(e.e(this.f104185c.getContext(), this.f104187e));
        }
    }

    private final void f() {
        int b10 = d.b(this.f104186d);
        this.f104186d = b10;
        if (b10 != 0) {
            this.f104185c.setRightTextColor(e.e(this.f104185c.getContext(), this.f104186d));
        }
    }

    private final void g() {
        int b10 = d.b(this.f104188f);
        this.f104188f = b10;
        if (b10 != 0) {
            this.f104185c.setSelectedTextColor(e.e(this.f104185c.getContext(), this.f104188f));
        }
    }

    public void a() {
        f();
        e();
        g();
        d();
        c();
    }

    public final void h(@Nullable AttributeSet attributeSet, int i10, int i11) {
        m E = m.E(this.f104185c.getContext(), attributeSet, b.q.TimePickerView, i10, i11);
        int i12 = b.q.TimePickerView_tpv_rightTextColor;
        if (E.A(i12)) {
            this.f104186d = E.s(i12, 0);
        }
        int i13 = b.q.TimePickerView_tpv_normalTextColor;
        if (E.A(i13)) {
            this.f104187e = E.s(i13, 0);
        }
        int i14 = b.q.TimePickerView_tpv_selectedTextColor;
        if (E.A(i14)) {
            this.f104188f = E.s(i14, 0);
        }
        int i15 = b.q.TimePickerView_tpv_dividerColor;
        if (E.A(i15)) {
            this.f104189g = E.s(i15, 0);
        }
        E.G();
        m E2 = m.E(this.f104185c.getContext(), attributeSet, b.q.TPTimePeriodPickerView, i10, i11);
        int i16 = b.q.TPTimePeriodPickerView_tpwv_curtainColorPrimary;
        if (E2.A(i16)) {
            this.f104190h = E.s(i16, 0);
        }
        E2.G();
        a();
    }
}
