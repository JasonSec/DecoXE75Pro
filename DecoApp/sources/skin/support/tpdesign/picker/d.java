package skin.support.tpdesign.picker;

import android.util.AttributeSet;
import com.tplink.design.picker.TPWheelView;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\u0018\u0010\u000e\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fJ\b\u0010\u000f\u001a\u00020\u0002H\u0016R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0016\u0010\u0019\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0016\u0010\u001a\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013¨\u0006\u001d"}, d2 = {"Lskin/support/tpdesign/picker/d;", "Lskin/support/widget/d;", "Lkotlin/d1;", "f", "h", "g", "i", "e", "c", "d", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "j", "a", "Lcom/tplink/design/picker/TPWheelView;", "Lcom/tplink/design/picker/TPWheelView;", "view", "I", "leftTextColorId", "rightTextColorId", "normalTextColorId", "selectedTextColorId", "dividerColorId", "curtainColorId", "curtainPrimaryColorId", "<init>", "(Lcom/tplink/design/picker/TPWheelView;)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class d extends skin.support.widget.d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final TPWheelView f104199c;

    /* renamed from: d  reason: collision with root package name */
    private int f104200d;

    /* renamed from: e  reason: collision with root package name */
    private int f104201e;

    /* renamed from: f  reason: collision with root package name */
    private int f104202f;

    /* renamed from: g  reason: collision with root package name */
    private int f104203g;

    /* renamed from: h  reason: collision with root package name */
    private int f104204h;

    /* renamed from: i  reason: collision with root package name */
    private int f104205i;

    /* renamed from: j  reason: collision with root package name */
    private int f104206j;

    public d(@NotNull TPWheelView tPWheelView) {
        f0.p(tPWheelView, "view");
        this.f104199c = tPWheelView;
    }

    private final void c() {
        int b10 = skin.support.widget.d.b(this.f104205i);
        this.f104205i = b10;
        if (b10 != 0) {
            this.f104199c.setCurtainColor(e.e(this.f104199c.getContext(), this.f104205i));
        }
    }

    private final void d() {
        int b10 = skin.support.widget.d.b(this.f104206j);
        this.f104206j = b10;
        if (b10 != 0) {
            this.f104199c.setCurtainPrimaryColor(e.e(this.f104199c.getContext(), this.f104206j));
        }
    }

    private final void e() {
        int b10 = skin.support.widget.d.b(this.f104204h);
        this.f104204h = b10;
        if (b10 != 0) {
            this.f104199c.setDividerColor(e.e(this.f104199c.getContext(), this.f104204h));
        }
    }

    private final void f() {
        int b10 = skin.support.widget.d.b(this.f104200d);
        this.f104200d = b10;
        if (b10 != 0) {
            this.f104199c.setLeftTextColor(e.e(this.f104199c.getContext(), this.f104200d));
        }
    }

    private final void g() {
        int b10 = skin.support.widget.d.b(this.f104202f);
        this.f104202f = b10;
        if (b10 != 0) {
            this.f104199c.setNormalTextColor(e.e(this.f104199c.getContext(), this.f104202f));
        }
    }

    private final void h() {
        int b10 = skin.support.widget.d.b(this.f104201e);
        this.f104201e = b10;
        if (b10 != 0) {
            this.f104199c.setRightTextColor(e.e(this.f104199c.getContext(), this.f104201e));
        }
    }

    private final void i() {
        int b10 = skin.support.widget.d.b(this.f104203g);
        this.f104203g = b10;
        if (b10 != 0) {
            this.f104199c.setSelectedTextColor(e.e(this.f104199c.getContext(), this.f104203g));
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

    public final void j(@Nullable AttributeSet attributeSet, int i10) {
        int i11;
        m E = m.E(this.f104199c.getContext(), attributeSet, b.q.WheelView, i10, 0);
        int i12 = b.q.WheelView_wv_leftTextColor;
        if (E.A(i12)) {
            this.f104200d = E.s(i12, 0);
        }
        if (E.A(i12)) {
            this.f104201e = E.s(b.q.WheelView_wv_rightTextColor, 0);
        }
        if (E.A(i12)) {
            this.f104202f = E.s(b.q.WheelView_wv_normalTextColor, 0);
        }
        if (E.A(i12)) {
            this.f104203g = E.s(b.q.WheelView_wv_selectedTextColor, 0);
        }
        if (E.A(i12)) {
            this.f104204h = E.s(b.q.WheelView_wv_dividerColor, 0);
        }
        if (E.A(i12)) {
            this.f104205i = E.s(b.q.WheelView_wv_curtainColor, 0);
        }
        E.G();
        m E2 = m.E(this.f104199c.getContext(), attributeSet, b.q.TPWheelView, i10, 0);
        int i13 = b.q.TPWheelView_wv_curtainColorPrimary;
        if (E2.A(i13)) {
            this.f104205i = 0;
            i11 = E2.s(i13, 0);
        } else {
            i11 = this.f104205i;
        }
        this.f104206j = i11;
        E2.G();
        a();
    }
}
