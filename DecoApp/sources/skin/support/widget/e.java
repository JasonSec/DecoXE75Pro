package skin.support.widget;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.widget.l;
import skin.support.content.res.k;

public class e extends d {

    /* renamed from: c  reason: collision with root package name */
    private final ImageView f104333c;

    /* renamed from: d  reason: collision with root package name */
    private int f104334d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f104335e = 0;

    public e(ImageView imageView) {
        this.f104333c = imageView;
    }

    public void a() {
        Drawable a10;
        int b10 = d.b(this.f104334d);
        this.f104334d = b10;
        if (!(b10 == 0 || (a10 = k.a(this.f104333c.getContext(), this.f104334d)) == null)) {
            this.f104333c.setImageDrawable(a10);
        }
        c();
    }

    public void c() {
        int b10 = d.b(this.f104335e);
        this.f104335e = b10;
        if (b10 != 0) {
            l.c(this.f104333c, skin.support.content.res.e.f(this.f104333c.getContext(), this.f104335e));
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0041 A[Catch:{ all -> 0x004e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(android.util.AttributeSet r10, int r11) {
        /*
            r9 = this;
            android.widget.ImageView r0 = r9.f104333c
            android.content.Context r0 = r0.getContext()
            int[] r3 = yp.b.n.AppCompatImageView
            r8 = 0
            skin.support.widget.m r0 = skin.support.widget.m.E(r0, r10, r3, r11, r8)
            android.widget.ImageView r1 = r9.f104333c
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.z()
            r7 = 0
            r4 = r10
            r6 = r11
            androidx.core.view.ViewCompat.z1(r1, r2, r3, r4, r5, r6, r7)
            int r10 = yp.b.n.AppCompatImageView_android_src     // Catch:{ all -> 0x004e }
            boolean r11 = r0.A(r10)     // Catch:{ all -> 0x004e }
            if (r11 == 0) goto L_0x002c
            int r10 = r0.s(r10, r8)     // Catch:{ all -> 0x004e }
        L_0x0029:
            r9.f104334d = r10     // Catch:{ all -> 0x004e }
            goto L_0x0039
        L_0x002c:
            int r10 = yp.b.n.AppCompatImageView_srcCompat     // Catch:{ all -> 0x004e }
            boolean r11 = r0.A(r10)     // Catch:{ all -> 0x004e }
            if (r11 == 0) goto L_0x0039
            int r10 = r0.s(r10, r8)     // Catch:{ all -> 0x004e }
            goto L_0x0029
        L_0x0039:
            int r10 = yp.b.n.AppCompatImageView_tint     // Catch:{ all -> 0x004e }
            boolean r11 = r0.A(r10)     // Catch:{ all -> 0x004e }
            if (r11 == 0) goto L_0x0047
            int r10 = r0.s(r10, r8)     // Catch:{ all -> 0x004e }
            r9.f104335e = r10     // Catch:{ all -> 0x004e }
        L_0x0047:
            r0.G()
            r9.a()
            return
        L_0x004e:
            r10 = move-exception
            r0.G()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.widget.e.d(android.util.AttributeSet, int):void");
    }

    public void e(int i10) {
        this.f104334d = i10;
        a();
    }

    public void f(ColorStateList colorStateList) {
        this.f104335e = 0;
        c();
    }
}
