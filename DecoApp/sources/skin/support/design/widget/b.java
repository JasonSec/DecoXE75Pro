package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.switchmaterial.SwitchMaterial;
import skin.support.content.res.e;
import skin.support.widget.d;
import skin.support.widget.m;
import yp.b;

public class b extends d {

    /* renamed from: c  reason: collision with root package name */
    private final SwitchMaterial f104077c;

    /* renamed from: d  reason: collision with root package name */
    private int f104078d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f104079e = 0;

    public b(SwitchMaterial switchMaterial) {
        this.f104077c = switchMaterial;
    }

    private void c() {
        int b10 = d.b(this.f104078d);
        this.f104078d = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(this.f104077c.getContext(), this.f104078d);
            if (this.f104077c.getThumbDrawable() != null && f10 != null) {
                androidx.core.graphics.drawable.d.o(this.f104077c.getThumbDrawable(), f10);
                if (this.f104077c.getThumbDrawable().isStateful()) {
                    this.f104077c.getThumbDrawable().setState(this.f104077c.getDrawableState());
                }
            }
        }
    }

    private void d() {
        int b10 = d.b(this.f104079e);
        this.f104079e = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(this.f104077c.getContext(), this.f104079e);
            if (this.f104077c.getTrackDrawable() != null && f10 != null) {
                androidx.core.graphics.drawable.d.o(this.f104077c.getTrackDrawable(), f10);
                if (this.f104077c.getTrackDrawable().isStateful()) {
                    this.f104077c.getTrackDrawable().setState(this.f104077c.getDrawableState());
                }
            }
        }
    }

    public void a() {
        c();
        d();
    }

    public boolean e() {
        return this.f104078d != 0;
    }

    public boolean f() {
        return this.f104079e != 0;
    }

    public void g(AttributeSet attributeSet, int i10) {
        Context context = this.f104077c.getContext();
        int[] iArr = b.n.SwitchCompat;
        m E = m.E(context, attributeSet, iArr, i10, 0);
        SwitchMaterial switchMaterial = this.f104077c;
        ViewCompat.z1(switchMaterial, switchMaterial.getContext(), iArr, attributeSet, E.z(), i10, 0);
        int i11 = b.n.SwitchCompat_thumbTint;
        if (E.A(i11)) {
            this.f104078d = E.s(i11, 0);
        }
        int i12 = b.n.SwitchCompat_trackTint;
        if (E.A(i12)) {
            this.f104079e = E.s(i12, 0);
        }
        E.G();
        a();
    }

    public void h(@Nullable ColorStateList colorStateList) {
        this.f104078d = 0;
        c();
    }

    public void i(@Nullable ColorStateList colorStateList) {
        this.f104079e = 0;
        d();
    }
}
