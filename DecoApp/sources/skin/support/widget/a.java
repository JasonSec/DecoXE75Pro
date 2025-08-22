package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import skin.support.content.res.e;
import skin.support.content.res.k;
import yp.b;

public class a extends d {

    /* renamed from: c  reason: collision with root package name */
    private final View f104322c;

    /* renamed from: d  reason: collision with root package name */
    private int f104323d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f104324e = 0;

    public a(View view) {
        this.f104322c = view;
    }

    public void a() {
        int b10 = d.b(this.f104323d);
        this.f104323d = b10;
        if (b10 != 0) {
            Drawable a10 = k.a(this.f104322c.getContext(), this.f104323d);
            if (a10 != null) {
                int paddingLeft = this.f104322c.getPaddingLeft();
                int paddingTop = this.f104322c.getPaddingTop();
                int paddingRight = this.f104322c.getPaddingRight();
                int paddingBottom = this.f104322c.getPaddingBottom();
                ViewCompat.I1(this.f104322c, a10);
                this.f104322c.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
            }
            c();
        }
    }

    public void c() {
        ColorStateList f10;
        int b10 = d.b(this.f104324e);
        this.f104324e = b10;
        if (b10 != 0 && (f10 = e.f(this.f104322c.getContext(), this.f104324e)) != null) {
            ViewCompat.J1(this.f104322c, f10);
        }
    }

    public void d(AttributeSet attributeSet, int i10) {
        e(attributeSet, i10, 0);
    }

    /* JADX INFO: finally extract failed */
    public void e(AttributeSet attributeSet, int i10, int i11) {
        Context context = this.f104322c.getContext();
        int[] iArr = b.n.ViewBackgroundHelper;
        m E = m.E(context, attributeSet, iArr, i10, i11);
        View view = this.f104322c;
        ViewCompat.z1(view, view.getContext(), iArr, attributeSet, E.z(), i10, i11);
        try {
            int i12 = b.n.ViewBackgroundHelper_android_background;
            if (E.A(i12)) {
                this.f104323d = E.s(i12, 0);
            }
            int i13 = b.n.ViewBackgroundHelper_backgroundTint;
            if (E.A(i13)) {
                this.f104324e = E.s(i13, 0);
            }
            E.G();
            a();
        } catch (Throwable th2) {
            E.G();
            throw th2;
        }
    }

    public void f(int i10) {
        this.f104323d = i10;
        a();
    }

    public void g(int i10) {
        this.f104324e = i10;
        c();
    }

    public void h(ColorStateList colorStateList) {
        g(0);
    }
}
