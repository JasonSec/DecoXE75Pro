package skin.support.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.core.view.ViewCompat;
import hq.b;
import skin.support.content.res.e;
import skin.support.content.res.k;
import yp.b;

public class f extends d {

    /* renamed from: c  reason: collision with root package name */
    private final ProgressBar f104336c;

    /* renamed from: d  reason: collision with root package name */
    private Bitmap f104337d;

    /* renamed from: e  reason: collision with root package name */
    private int f104338e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f104339f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f104340g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f104341h = 0;

    /* renamed from: i  reason: collision with root package name */
    private int f104342i = 0;

    /* renamed from: j  reason: collision with root package name */
    private int f104343j = 0;

    f(ProgressBar progressBar) {
        this.f104336c = progressBar;
    }

    private void c() {
        this.f104340g = d.b(this.f104340g);
        Drawable indeterminateDrawable = this.f104336c.getIndeterminateDrawable();
        if (indeterminateDrawable != null && this.f104340g != 0) {
            indeterminateDrawable.setTintList(e.f(this.f104336c.getContext(), this.f104340g));
            if (indeterminateDrawable.isStateful()) {
                indeterminateDrawable.setState(this.f104336c.getDrawableState());
            }
        }
    }

    private void d() {
        Drawable i10;
        int b10 = d.b(this.f104341h);
        this.f104341h = b10;
        if (b10 != 0 && (i10 = i(16908301, true)) != null) {
            i10.setTintList(e.f(this.f104336c.getContext(), this.f104341h));
            if (i10.isStateful()) {
                i10.setState(this.f104336c.getDrawableState());
            }
        }
    }

    private void e() {
        Drawable i10;
        int b10 = d.b(this.f104342i);
        this.f104342i = b10;
        if (b10 != 0 && (i10 = i(16908288, true)) != null) {
            i10.setTintList(e.f(this.f104336c.getContext(), this.f104342i));
            if (i10.isStateful()) {
                i10.setState(this.f104336c.getDrawableState());
            }
        }
    }

    private void f() {
        if (this.f104336c.getProgressDrawable() != null) {
            d();
            e();
            g();
        }
    }

    private void g() {
        Drawable i10;
        int b10 = d.b(this.f104343j);
        this.f104343j = b10;
        if (b10 != 0 && (i10 = i(16908303, true)) != null) {
            i10.setTintList(e.f(this.f104336c.getContext(), this.f104343j));
            if (i10.isStateful()) {
                i10.setState(this.f104336c.getDrawableState());
            }
        }
    }

    private Shape h() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, (RectF) null, (float[]) null);
    }

    private Drawable i(int i10, boolean z10) {
        Drawable progressDrawable = this.f104336c.getProgressDrawable();
        Drawable drawable = null;
        if (progressDrawable != null) {
            progressDrawable.mutate();
            if (progressDrawable instanceof LayerDrawable) {
                drawable = ((LayerDrawable) progressDrawable).findDrawableByLayerId(i10);
            }
            if (z10 && drawable == null) {
                return progressDrawable;
            }
        }
        return drawable;
    }

    private Drawable l(Drawable drawable, boolean z10) {
        if (b.h(drawable)) {
            Drawable b10 = b.b(drawable);
            if (b10 != null) {
                b.k(drawable, l(b10, z10));
            }
        } else if (b.g(drawable)) {
            Drawable a10 = b.a(drawable);
            if (a10 != null) {
                b.j(drawable, l(a10, z10));
            }
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                int id2 = layerDrawable.getId(i10);
                drawableArr[i10] = l(layerDrawable.getDrawable(i10), id2 == 16908301 || id2 == 16908303);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i11 = 0; i11 < numberOfLayers; i11++) {
                layerDrawable2.setId(i11, layerDrawable.getId(i11));
            }
            return layerDrawable2;
        } else if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (this.f104337d == null) {
                this.f104337d = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(h());
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z10 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        return drawable;
    }

    private Drawable m(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i10 = 0; i10 < numberOfFrames; i10++) {
            Drawable l10 = l(animationDrawable.getFrame(i10), true);
            l10.setLevel(10000);
            animationDrawable2.addFrame(l10, animationDrawable.getDuration(i10));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }

    public void a() {
        int b10 = d.b(this.f104338e);
        this.f104338e = b10;
        if (b10 != 0) {
            Drawable a10 = k.a(this.f104336c.getContext(), this.f104338e);
            a10.setBounds(this.f104336c.getIndeterminateDrawable().getBounds());
            this.f104336c.setIndeterminateDrawable(m(a10));
        }
        int b11 = d.b(this.f104339f);
        this.f104339f = b11;
        if (b11 != 0) {
            this.f104336c.setProgressDrawable(l(k.a(this.f104336c.getContext(), this.f104339f), false));
        }
        f();
        c();
    }

    /* access modifiers changed from: package-private */
    public void j(AttributeSet attributeSet, int i10) {
        k(attributeSet, i10, 0);
    }

    /* access modifiers changed from: package-private */
    public void k(AttributeSet attributeSet, int i10, int i11) {
        Context context = this.f104336c.getContext();
        int[] iArr = b.n.SkinCompatProgressBar;
        m E = m.E(context, attributeSet, iArr, i10, i11);
        ProgressBar progressBar = this.f104336c;
        ViewCompat.z1(progressBar, progressBar.getContext(), iArr, attributeSet, E.z(), i10, i11);
        int i12 = b.n.SkinCompatProgressBar_android_progressDrawable;
        if (E.A(i12)) {
            this.f104339f = E.s(i12, 0);
        }
        int i13 = b.n.SkinCompatProgressBar_android_indeterminateDrawable;
        if (E.A(i13)) {
            this.f104338e = E.s(i13, 0);
        }
        int i14 = b.n.SkinCompatProgressBar_android_progressTint;
        if (E.A(i14)) {
            this.f104341h = E.s(i14, 0);
        }
        int i15 = b.n.SkinCompatProgressBar_android_progressBackgroundTint;
        if (E.A(i15)) {
            this.f104342i = E.s(i15, 0);
        }
        int i16 = b.n.SkinCompatProgressBar_android_secondaryProgressTint;
        if (E.A(i16)) {
            this.f104343j = E.s(i16, 0);
        }
        int i17 = b.n.SkinCompatProgressBar_android_indeterminateTint;
        if (E.A(i17)) {
            this.f104340g = E.s(i17, 0);
        }
        E.G();
        a();
    }
}
