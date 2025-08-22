package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.e;

public class ImageFilterView extends AppCompatImageView {

    /* renamed from: d  reason: collision with root package name */
    private c f7436d = new c();

    /* renamed from: e  reason: collision with root package name */
    private boolean f7437e = true;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f7438f = null;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f7439g = null;

    /* renamed from: h  reason: collision with root package name */
    private float f7440h = 0.0f;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public float f7441i = 0.0f;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public float f7442j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    private Path f7443k;

    /* renamed from: l  reason: collision with root package name */
    ViewOutlineProvider f7444l;

    /* renamed from: m  reason: collision with root package name */
    RectF f7445m;

    /* renamed from: n  reason: collision with root package name */
    Drawable[] f7446n = new Drawable[2];

    /* renamed from: o  reason: collision with root package name */
    LayerDrawable f7447o;

    /* renamed from: p  reason: collision with root package name */
    float f7448p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    float f7449q = Float.NaN;

    /* renamed from: r  reason: collision with root package name */
    float f7450r = Float.NaN;

    /* renamed from: s  reason: collision with root package name */
    float f7451s = Float.NaN;

    class a extends ViewOutlineProvider {
        a() {
        }

        public void getOutline(View view, Outline outline) {
            int width = ImageFilterView.this.getWidth();
            int height = ImageFilterView.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (((float) Math.min(width, height)) * ImageFilterView.this.f7441i) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f7442j);
        }
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        float[] f7454a = new float[20];

        /* renamed from: b  reason: collision with root package name */
        ColorMatrix f7455b = new ColorMatrix();

        /* renamed from: c  reason: collision with root package name */
        ColorMatrix f7456c = new ColorMatrix();

        /* renamed from: d  reason: collision with root package name */
        float f7457d = 1.0f;

        /* renamed from: e  reason: collision with root package name */
        float f7458e = 1.0f;

        /* renamed from: f  reason: collision with root package name */
        float f7459f = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        float f7460g = 1.0f;

        c() {
        }

        private void a(float f10) {
            float[] fArr = this.f7454a;
            fArr[0] = f10;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f10;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void b(float f10) {
            float f11 = 1.0f - f10;
            float f12 = 0.2999f * f11;
            float f13 = 0.587f * f11;
            float f14 = f11 * 0.114f;
            float[] fArr = this.f7454a;
            fArr[0] = f12 + f10;
            fArr[1] = f13;
            fArr[2] = f14;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f12;
            fArr[6] = f13 + f10;
            fArr[7] = f14;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f12;
            fArr[11] = f13;
            fArr[12] = f14 + f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void d(float f10) {
            float f11;
            float f12;
            if (f10 <= 0.0f) {
                f10 = 0.01f;
            }
            float f13 = (5000.0f / f10) / 100.0f;
            if (f13 > 66.0f) {
                double d10 = (double) (f13 - 60.0f);
                f12 = ((float) Math.pow(d10, -0.13320475816726685d)) * 329.69873f;
                f11 = ((float) Math.pow(d10, 0.07551484555006027d)) * 288.12216f;
            } else {
                f11 = (((float) Math.log((double) f13)) * 99.4708f) - 161.11957f;
                f12 = 255.0f;
            }
            float log = f13 < 66.0f ? f13 > 19.0f ? (((float) Math.log((double) (f13 - 10.0f))) * 138.51773f) - 305.0448f : 0.0f : 255.0f;
            float min = Math.min(255.0f, Math.max(f12, 0.0f));
            float min2 = Math.min(255.0f, Math.max(f11, 0.0f));
            float min3 = Math.min(255.0f, Math.max(log, 0.0f));
            float min4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float min5 = Math.min(255.0f, Math.max((((float) Math.log((double) 50.0f)) * 99.4708f) - 161.11957f, 0.0f));
            float min6 = min3 / Math.min(255.0f, Math.max((((float) Math.log((double) 40.0f)) * 138.51773f) - 305.0448f, 0.0f));
            float[] fArr = this.f7454a;
            fArr[0] = min / min4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = min2 / min5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = min6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* access modifiers changed from: package-private */
        public void c(ImageView imageView) {
            boolean z10;
            this.f7455b.reset();
            float f10 = this.f7458e;
            boolean z11 = true;
            if (f10 != 1.0f) {
                b(f10);
                this.f7455b.set(this.f7454a);
                z10 = true;
            } else {
                z10 = false;
            }
            float f11 = this.f7459f;
            if (f11 != 1.0f) {
                this.f7456c.setScale(f11, f11, f11, 1.0f);
                this.f7455b.postConcat(this.f7456c);
                z10 = true;
            }
            float f12 = this.f7460g;
            if (f12 != 1.0f) {
                d(f12);
                this.f7456c.set(this.f7454a);
                this.f7455b.postConcat(this.f7456c);
                z10 = true;
            }
            float f13 = this.f7457d;
            if (f13 != 1.0f) {
                a(f13);
                this.f7456c.set(this.f7454a);
                this.f7455b.postConcat(this.f7456c);
            } else {
                z11 = z10;
            }
            if (z11) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f7455b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        h(context, (AttributeSet) null);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        h(context, attributeSet);
    }

    private void h(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.f7438f = obtainStyledAttributes.getDrawable(e.m.ImageFilterView_altSrc);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ImageFilterView_crossfade) {
                    this.f7440h = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == e.m.ImageFilterView_warmth) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.m.ImageFilterView_saturation) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.m.ImageFilterView_contrast) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.m.ImageFilterView_brightness) {
                    setBrightness(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.m.ImageFilterView_round) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == e.m.ImageFilterView_roundPercent) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.m.ImageFilterView_overlay) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f7437e));
                } else if (index == e.m.ImageFilterView_imagePanX) {
                    setImagePanX(obtainStyledAttributes.getFloat(index, this.f7448p));
                } else if (index == e.m.ImageFilterView_imagePanY) {
                    setImagePanY(obtainStyledAttributes.getFloat(index, this.f7449q));
                } else if (index == e.m.ImageFilterView_imageRotate) {
                    setImageRotate(obtainStyledAttributes.getFloat(index, this.f7451s));
                } else if (index == e.m.ImageFilterView_imageZoom) {
                    setImageZoom(obtainStyledAttributes.getFloat(index, this.f7450r));
                }
            }
            obtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f7439g = drawable;
            if (this.f7438f == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f7439g = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f7446n;
                    Drawable mutate = drawable2.mutate();
                    this.f7439g = mutate;
                    drawableArr[0] = mutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f7446n;
            Drawable mutate2 = getDrawable().mutate();
            this.f7439g = mutate2;
            drawableArr2[0] = mutate2;
            this.f7446n[1] = this.f7438f.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f7446n);
            this.f7447o = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f7440h * 255.0f));
            if (!this.f7437e) {
                this.f7447o.getDrawable(0).setAlpha((int) ((1.0f - this.f7440h) * 255.0f));
            }
            super.setImageDrawable(this.f7447o);
        }
    }

    private void i() {
        if (!Float.isNaN(this.f7448p) || !Float.isNaN(this.f7449q) || !Float.isNaN(this.f7450r) || !Float.isNaN(this.f7451s)) {
            float f10 = 0.0f;
            float f11 = Float.isNaN(this.f7448p) ? 0.0f : this.f7448p;
            float f12 = Float.isNaN(this.f7449q) ? 0.0f : this.f7449q;
            float f13 = Float.isNaN(this.f7450r) ? 1.0f : this.f7450r;
            if (!Float.isNaN(this.f7451s)) {
                f10 = this.f7451s;
            }
            Matrix matrix = new Matrix();
            matrix.reset();
            float intrinsicWidth = (float) getDrawable().getIntrinsicWidth();
            float intrinsicHeight = (float) getDrawable().getIntrinsicHeight();
            float width = (float) getWidth();
            float height = (float) getHeight();
            float f14 = f13 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
            matrix.postScale(f14, f14);
            float f15 = intrinsicWidth * f14;
            float f16 = f14 * intrinsicHeight;
            matrix.postTranslate((((f11 * (width - f15)) + width) - f15) * 0.5f, (((f12 * (height - f16)) + height) - f16) * 0.5f);
            matrix.postRotate(f10, width / 2.0f, height / 2.0f);
            setImageMatrix(matrix);
            setScaleType(ImageView.ScaleType.MATRIX);
        }
    }

    private void j() {
        if (!Float.isNaN(this.f7448p) || !Float.isNaN(this.f7449q) || !Float.isNaN(this.f7450r) || !Float.isNaN(this.f7451s)) {
            i();
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    private void setOverlay(boolean z10) {
        this.f7437e = z10;
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f7436d.f7457d;
    }

    public float getContrast() {
        return this.f7436d.f7459f;
    }

    public float getCrossfade() {
        return this.f7440h;
    }

    public float getImagePanX() {
        return this.f7448p;
    }

    public float getImagePanY() {
        return this.f7449q;
    }

    public float getImageRotate() {
        return this.f7451s;
    }

    public float getImageZoom() {
        return this.f7450r;
    }

    public float getRound() {
        return this.f7442j;
    }

    public float getRoundPercent() {
        return this.f7441i;
    }

    public float getSaturation() {
        return this.f7436d.f7458e;
    }

    public float getWarmth() {
        return this.f7436d.f7460g;
    }

    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        i();
    }

    public void setAltImageResource(int i10) {
        Drawable mutate = e.a.b(getContext(), i10).mutate();
        this.f7438f = mutate;
        Drawable[] drawableArr = this.f7446n;
        drawableArr[0] = this.f7439g;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f7446n);
        this.f7447o = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f7440h);
    }

    public void setBrightness(float f10) {
        c cVar = this.f7436d;
        cVar.f7457d = f10;
        cVar.c(this);
    }

    public void setContrast(float f10) {
        c cVar = this.f7436d;
        cVar.f7459f = f10;
        cVar.c(this);
    }

    public void setCrossfade(float f10) {
        this.f7440h = f10;
        if (this.f7446n != null) {
            if (!this.f7437e) {
                this.f7447o.getDrawable(0).setAlpha((int) ((1.0f - this.f7440h) * 255.0f));
            }
            this.f7447o.getDrawable(1).setAlpha((int) (this.f7440h * 255.0f));
            super.setImageDrawable(this.f7447o);
        }
    }

    public void setImageDrawable(Drawable drawable) {
        if (this.f7438f == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable mutate = drawable.mutate();
        this.f7439g = mutate;
        Drawable[] drawableArr = this.f7446n;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f7438f;
        LayerDrawable layerDrawable = new LayerDrawable(this.f7446n);
        this.f7447o = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f7440h);
    }

    public void setImagePanX(float f10) {
        this.f7448p = f10;
        j();
    }

    public void setImagePanY(float f10) {
        this.f7449q = f10;
        j();
    }

    public void setImageResource(int i10) {
        if (this.f7438f != null) {
            Drawable mutate = e.a.b(getContext(), i10).mutate();
            this.f7439g = mutate;
            Drawable[] drawableArr = this.f7446n;
            drawableArr[0] = mutate;
            drawableArr[1] = this.f7438f;
            LayerDrawable layerDrawable = new LayerDrawable(this.f7446n);
            this.f7447o = layerDrawable;
            super.setImageDrawable(layerDrawable);
            setCrossfade(this.f7440h);
            return;
        }
        super.setImageResource(i10);
    }

    public void setImageRotate(float f10) {
        this.f7451s = f10;
        j();
    }

    public void setImageZoom(float f10) {
        this.f7450r = f10;
        j();
    }

    @RequiresApi(21)
    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f7442j = f10;
            float f11 = this.f7441i;
            this.f7441i = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f7442j != f10;
        this.f7442j = f10;
        if (f10 != 0.0f) {
            if (this.f7443k == null) {
                this.f7443k = new Path();
            }
            if (this.f7445m == null) {
                this.f7445m = new RectF();
            }
            if (this.f7444l == null) {
                b bVar = new b();
                this.f7444l = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f7445m.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
            this.f7443k.reset();
            Path path = this.f7443k;
            RectF rectF = this.f7445m;
            float f12 = this.f7442j;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    @RequiresApi(21)
    public void setRoundPercent(float f10) {
        boolean z10 = this.f7441i != f10;
        this.f7441i = f10;
        if (f10 != 0.0f) {
            if (this.f7443k == null) {
                this.f7443k = new Path();
            }
            if (this.f7445m == null) {
                this.f7445m = new RectF();
            }
            if (this.f7444l == null) {
                a aVar = new a();
                this.f7444l = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (((float) Math.min(width, height)) * this.f7441i) / 2.0f;
            this.f7445m.set(0.0f, 0.0f, (float) width, (float) height);
            this.f7443k.reset();
            this.f7443k.addRoundRect(this.f7445m, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        c cVar = this.f7436d;
        cVar.f7458e = f10;
        cVar.c(this);
    }

    public void setWarmth(float f10) {
        c cVar = this.f7436d;
        cVar.f7460g = f10;
        cVar.c(this);
    }
}
