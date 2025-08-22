package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import skin.support.content.res.e;
import skin.support.content.res.k;
import yp.b;

public class i extends d {

    /* renamed from: c  reason: collision with root package name */
    private final SwitchCompat f104350c;

    /* renamed from: d  reason: collision with root package name */
    private int f104351d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f104352e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f104353f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f104354g = 0;

    public i(SwitchCompat switchCompat) {
        this.f104350c = switchCompat;
    }

    private void c() {
        int b10 = d.b(this.f104351d);
        this.f104351d = b10;
        if (b10 != 0) {
            SwitchCompat switchCompat = this.f104350c;
            switchCompat.setThumbDrawable(k.a(switchCompat.getContext(), this.f104351d));
        }
        d();
    }

    private void d() {
        int b10 = d.b(this.f104353f);
        this.f104353f = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(this.f104350c.getContext(), this.f104353f);
            if (this.f104350c.getThumbDrawable() != null && f10 != null) {
                d.o(this.f104350c.getThumbDrawable(), f10);
                if (this.f104350c.getThumbDrawable().isStateful()) {
                    this.f104350c.getThumbDrawable().setState(this.f104350c.getDrawableState());
                }
            }
        }
    }

    private void e() {
        int b10 = d.b(this.f104352e);
        this.f104352e = b10;
        if (b10 != 0) {
            SwitchCompat switchCompat = this.f104350c;
            switchCompat.setTrackDrawable(k.a(switchCompat.getContext(), this.f104352e));
        }
        f();
    }

    private void f() {
        int b10 = d.b(this.f104354g);
        this.f104354g = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(this.f104350c.getContext(), this.f104354g);
            if (this.f104350c.getTrackDrawable() != null && f10 != null) {
                d.o(this.f104350c.getTrackDrawable(), f10);
                if (this.f104350c.getTrackDrawable().isStateful()) {
                    this.f104350c.getTrackDrawable().setState(this.f104350c.getDrawableState());
                }
            }
        }
    }

    public void a() {
        c();
        e();
    }

    public boolean g() {
        return this.f104353f != 0;
    }

    public boolean h() {
        return this.f104354g != 0;
    }

    public void i(AttributeSet attributeSet, int i10) {
        Context context = this.f104350c.getContext();
        int[] iArr = b.n.SwitchCompat;
        m E = m.E(context, attributeSet, iArr, i10, 0);
        SwitchCompat switchCompat = this.f104350c;
        ViewCompat.z1(switchCompat, switchCompat.getContext(), iArr, attributeSet, E.z(), i10, 0);
        int i11 = b.n.SwitchCompat_android_thumb;
        if (E.A(i11)) {
            this.f104351d = E.s(i11, 0);
        }
        int i12 = b.n.SwitchCompat_track;
        if (E.A(i12)) {
            this.f104352e = E.s(i12, 0);
        }
        int i13 = b.n.SwitchCompat_thumbTint;
        if (E.A(i13)) {
            this.f104353f = E.s(i13, 0);
        }
        int i14 = b.n.SwitchCompat_trackTint;
        if (E.A(i14)) {
            this.f104354g = E.s(i14, 0);
        }
        E.G();
        a();
    }

    public void j(int i10) {
        this.f104351d = i10;
        c();
    }

    public void k(@Nullable ColorStateList colorStateList) {
        this.f104353f = 0;
        d();
    }

    public void l(int i10) {
        this.f104352e = i10;
        e();
    }

    public void m(@Nullable ColorStateList colorStateList) {
        this.f104354g = 0;
        f();
    }
}
