package skin.support.widget;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.SeekBar;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import skin.support.content.res.e;
import skin.support.content.res.k;

public class g extends f {

    /* renamed from: k  reason: collision with root package name */
    private final SeekBar f104344k;

    /* renamed from: l  reason: collision with root package name */
    private int f104345l = 0;

    /* renamed from: m  reason: collision with root package name */
    private int f104346m = 0;

    /* renamed from: n  reason: collision with root package name */
    private int f104347n = 0;

    /* renamed from: o  reason: collision with root package name */
    private int f104348o = 0;

    /* renamed from: p  reason: collision with root package name */
    private Drawable f104349p;

    public g(SeekBar seekBar) {
        super(seekBar);
        this.f104344k = seekBar;
    }

    private void n() {
        this.f104346m = d.b(this.f104346m);
        Drawable thumb = this.f104344k.getThumb();
        if (thumb != null && this.f104346m != 0) {
            Drawable r10 = d.r(thumb.mutate());
            d.o(r10, e.f(this.f104344k.getContext(), this.f104346m));
            if (r10.isStateful()) {
                r10.setState(this.f104344k.getDrawableState());
            }
        }
    }

    private void o() {
        int b10 = d.b(this.f104348o);
        this.f104348o = b10;
        Drawable drawable = this.f104349p;
        if (drawable != null && b10 != 0) {
            Drawable r10 = d.r(drawable.mutate());
            this.f104349p = r10;
            d.o(r10, e.f(this.f104344k.getContext(), this.f104348o));
            if (this.f104349p.isStateful()) {
                this.f104349p.setState(this.f104344k.getDrawableState());
            }
        }
    }

    private void s() {
        int b10 = d.b(this.f104347n);
        this.f104347n = b10;
        if (b10 != 0) {
            Drawable a10 = k.a(this.f104344k.getContext(), this.f104347n);
            Drawable drawable = this.f104349p;
            if (drawable != null) {
                drawable.setCallback((Drawable.Callback) null);
            }
            this.f104349p = a10;
            if (a10 != null) {
                a10.setCallback(this.f104344k);
                d.m(a10, ViewCompat.Z(this.f104344k));
                if (a10.isStateful()) {
                    a10.setState(this.f104344k.getDrawableState());
                }
                o();
            }
            this.f104344k.invalidate();
        }
    }

    public void a() {
        super.a();
        int b10 = d.b(this.f104345l);
        this.f104345l = b10;
        if (b10 != 0) {
            SeekBar seekBar = this.f104344k;
            seekBar.setThumb(k.a(seekBar.getContext(), this.f104345l));
        }
        s();
        n();
        o();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0051, code lost:
        if (r0.A(r10) != false) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0069, code lost:
        if (r0.A(r10) != false) goto L_0x005c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(android.util.AttributeSet r10, int r11) {
        /*
            r9 = this;
            super.j(r10, r11)
            android.widget.SeekBar r0 = r9.f104344k
            android.content.Context r0 = r0.getContext()
            int[] r3 = yp.b.n.SkinCompatSeekBar
            r8 = 0
            skin.support.widget.m r0 = skin.support.widget.m.E(r0, r10, r3, r11, r8)
            android.widget.SeekBar r1 = r9.f104344k
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.z()
            r7 = 0
            r4 = r10
            r6 = r11
            androidx.core.view.ViewCompat.z1(r1, r2, r3, r4, r5, r6, r7)
            int r10 = yp.b.n.SkinCompatSeekBar_android_thumb
            boolean r11 = r0.A(r10)
            if (r11 == 0) goto L_0x002e
            int r10 = r0.s(r10, r8)
            r9.f104345l = r10
        L_0x002e:
            int r10 = yp.b.n.SkinCompatSeekBar_android_thumbTint
            boolean r11 = r0.A(r10)
            if (r11 == 0) goto L_0x003c
            int r10 = r0.s(r10, r8)
            r9.f104346m = r10
        L_0x003c:
            int r10 = yp.b.n.SkinCompatSeekBar_tickMark
            boolean r11 = r0.A(r10)
            if (r11 == 0) goto L_0x004b
        L_0x0044:
            int r10 = r0.s(r10, r8)
            r9.f104347n = r10
            goto L_0x0054
        L_0x004b:
            int r10 = yp.b.n.SkinCompatSeekBar_android_tickMark
            boolean r11 = r0.A(r10)
            if (r11 == 0) goto L_0x0054
            goto L_0x0044
        L_0x0054:
            int r10 = yp.b.n.SkinCompatSeekBar_tickMarkTint
            boolean r11 = r0.A(r10)
            if (r11 == 0) goto L_0x0063
        L_0x005c:
            int r10 = r0.s(r10, r8)
            r9.f104348o = r10
            goto L_0x006c
        L_0x0063:
            int r10 = yp.b.n.SkinCompatSeekBar_android_tickMarkTint
            boolean r11 = r0.A(r10)
            if (r11 == 0) goto L_0x006c
            goto L_0x005c
        L_0x006c:
            r0.G()
            r9.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.widget.g.j(android.util.AttributeSet, int):void");
    }

    public void p(Canvas canvas) {
        if (this.f104349p != null) {
            int max = this.f104344k.getMax();
            int i10 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f104349p.getIntrinsicWidth();
                int intrinsicHeight = this.f104349p.getIntrinsicHeight();
                int i11 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i10 = intrinsicHeight / 2;
                }
                this.f104349p.setBounds(-i11, -i10, i11, i10);
                float width = ((float) ((this.f104344k.getWidth() - this.f104344k.getPaddingLeft()) - this.f104344k.getPaddingRight())) / ((float) max);
                int save = canvas.save();
                canvas.translate((float) this.f104344k.getPaddingLeft(), ((float) this.f104344k.getHeight()) / 2.0f);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f104349p.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    public void q() {
        Drawable drawable = this.f104349p;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f104344k.getDrawableState())) {
            this.f104344k.invalidateDrawable(drawable);
        }
    }

    public void r() {
        Drawable drawable = this.f104349p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }
}
