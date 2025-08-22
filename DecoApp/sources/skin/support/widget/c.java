package skin.support.widget;

import android.content.res.ColorStateList;
import android.widget.CompoundButton;
import androidx.core.widget.d;
import skin.support.content.res.e;
import skin.support.content.res.k;

public class c extends d {

    /* renamed from: c  reason: collision with root package name */
    private final CompoundButton f104328c;

    /* renamed from: d  reason: collision with root package name */
    private int f104329d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f104330e = 0;

    public c(CompoundButton compoundButton) {
        this.f104328c = compoundButton;
    }

    public void a() {
        int b10 = d.b(this.f104329d);
        this.f104329d = b10;
        if (b10 != 0) {
            CompoundButton compoundButton = this.f104328c;
            compoundButton.setButtonDrawable(k.a(compoundButton.getContext(), this.f104329d));
        }
        c();
    }

    public void c() {
        int b10 = d.b(this.f104330e);
        this.f104330e = b10;
        if (b10 != 0) {
            CompoundButton compoundButton = this.f104328c;
            d.d(compoundButton, e.f(compoundButton.getContext(), this.f104330e));
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0041 A[Catch:{ all -> 0x004e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(android.util.AttributeSet r10, int r11) {
        /*
            r9 = this;
            android.widget.CompoundButton r0 = r9.f104328c
            android.content.Context r0 = r0.getContext()
            int[] r3 = yp.b.n.CompoundButton
            r8 = 0
            skin.support.widget.m r0 = skin.support.widget.m.E(r0, r10, r3, r11, r8)
            android.widget.CompoundButton r1 = r9.f104328c
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.z()
            r7 = 0
            r4 = r10
            r6 = r11
            androidx.core.view.ViewCompat.z1(r1, r2, r3, r4, r5, r6, r7)
            int r10 = d.a.m.CompoundButton_buttonCompat     // Catch:{ all -> 0x004e }
            boolean r11 = r0.A(r10)     // Catch:{ all -> 0x004e }
            if (r11 == 0) goto L_0x002c
            int r10 = r0.s(r10, r8)     // Catch:{ all -> 0x004e }
        L_0x0029:
            r9.f104329d = r10     // Catch:{ all -> 0x004e }
            goto L_0x0039
        L_0x002c:
            int r10 = yp.b.n.CompoundButton_android_button     // Catch:{ all -> 0x004e }
            boolean r11 = r0.A(r10)     // Catch:{ all -> 0x004e }
            if (r11 == 0) goto L_0x0039
            int r10 = r0.s(r10, r8)     // Catch:{ all -> 0x004e }
            goto L_0x0029
        L_0x0039:
            int r10 = yp.b.n.CompoundButton_buttonTint     // Catch:{ all -> 0x004e }
            boolean r11 = r0.A(r10)     // Catch:{ all -> 0x004e }
            if (r11 == 0) goto L_0x0047
            int r10 = r0.s(r10, r8)     // Catch:{ all -> 0x004e }
            r9.f104330e = r10     // Catch:{ all -> 0x004e }
        L_0x0047:
            r0.G()
            r9.a()
            return
        L_0x004e:
            r10 = move-exception
            r0.G()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.widget.c.d(android.util.AttributeSet, int):void");
    }

    public void e(int i10) {
        this.f104329d = i10;
        a();
    }

    public void f(ColorStateList colorStateList) {
        this.f104330e = 0;
        c();
    }
}
