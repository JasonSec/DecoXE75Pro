package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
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
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.e;

public class ImageFilterButton extends AppCompatImageButton {

    /* renamed from: d  reason: collision with root package name */
    private ImageFilterView.c f7418d = new ImageFilterView.c();

    /* renamed from: e  reason: collision with root package name */
    private float f7419e = 0.0f;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public float f7420f = 0.0f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public float f7421g = Float.NaN;

    /* renamed from: h  reason: collision with root package name */
    private Path f7422h;

    /* renamed from: i  reason: collision with root package name */
    ViewOutlineProvider f7423i;

    /* renamed from: j  reason: collision with root package name */
    RectF f7424j;

    /* renamed from: k  reason: collision with root package name */
    Drawable[] f7425k = new Drawable[2];

    /* renamed from: l  reason: collision with root package name */
    LayerDrawable f7426l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f7427m = true;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f7428n = null;

    /* renamed from: o  reason: collision with root package name */
    private Drawable f7429o = null;

    /* renamed from: p  reason: collision with root package name */
    private float f7430p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    private float f7431q = Float.NaN;

    /* renamed from: r  reason: collision with root package name */
    private float f7432r = Float.NaN;

    /* renamed from: s  reason: collision with root package name */
    private float f7433s = Float.NaN;

    class a extends ViewOutlineProvider {
        a() {
        }

        public void getOutline(View view, Outline outline) {
            int width = ImageFilterButton.this.getWidth();
            int height = ImageFilterButton.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (((float) Math.min(width, height)) * ImageFilterButton.this.f7420f) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f7421g);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        c(context, (AttributeSet) null);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.f7428n = obtainStyledAttributes.getDrawable(e.m.ImageFilterView_altSrc);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ImageFilterView_crossfade) {
                    this.f7419e = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == e.m.ImageFilterView_warmth) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.m.ImageFilterView_saturation) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.m.ImageFilterView_contrast) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.m.ImageFilterView_round) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == e.m.ImageFilterView_roundPercent) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.m.ImageFilterView_overlay) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f7427m));
                } else if (index == e.m.ImageFilterView_imagePanX) {
                    setImagePanX(obtainStyledAttributes.getFloat(index, this.f7430p));
                } else if (index == e.m.ImageFilterView_imagePanY) {
                    setImagePanY(obtainStyledAttributes.getFloat(index, this.f7431q));
                } else if (index == e.m.ImageFilterView_imageRotate) {
                    setImageRotate(obtainStyledAttributes.getFloat(index, this.f7433s));
                } else if (index == e.m.ImageFilterView_imageZoom) {
                    setImageZoom(obtainStyledAttributes.getFloat(index, this.f7432r));
                }
            }
            obtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f7429o = drawable;
            if (this.f7428n == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f7429o = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f7425k;
                    Drawable mutate = drawable2.mutate();
                    this.f7429o = mutate;
                    drawableArr[0] = mutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f7425k;
            Drawable mutate2 = getDrawable().mutate();
            this.f7429o = mutate2;
            drawableArr2[0] = mutate2;
            this.f7425k[1] = this.f7428n.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f7425k);
            this.f7426l = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f7419e * 255.0f));
            if (!this.f7427m) {
                this.f7426l.getDrawable(0).setAlpha((int) ((1.0f - this.f7419e) * 255.0f));
            }
            super.setImageDrawable(this.f7426l);
        }
    }

    private void d() {
        if (!Float.isNaN(this.f7430p) || !Float.isNaN(this.f7431q) || !Float.isNaN(this.f7432r) || !Float.isNaN(this.f7433s)) {
            float f10 = 0.0f;
            float f11 = Float.isNaN(this.f7430p) ? 0.0f : this.f7430p;
            float f12 = Float.isNaN(this.f7431q) ? 0.0f : this.f7431q;
            float f13 = Float.isNaN(this.f7432r) ? 1.0f : this.f7432r;
            if (!Float.isNaN(this.f7433s)) {
                f10 = this.f7433s;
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

    private void e() {
        if (!Float.isNaN(this.f7430p) || !Float.isNaN(this.f7431q) || !Float.isNaN(this.f7432r) || !Float.isNaN(this.f7433s)) {
            d();
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    private void setOverlay(boolean z10) {
        this.f7427m = z10;
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.f7418d.f7459f;
    }

    public float getCrossfade() {
        return this.f7419e;
    }

    public float getImagePanX() {
        return this.f7430p;
    }

    public float getImagePanY() {
        return this.f7431q;
    }

    public float getImageRotate() {
        return this.f7433s;
    }

    public float getImageZoom() {
        return this.f7432r;
    }

    public float getRound() {
        return this.f7421g;
    }

    public float getRoundPercent() {
        return this.f7420f;
    }

    public float getSaturation() {
        return this.f7418d.f7458e;
    }

    public float getWarmth() {
        return this.f7418d.f7460g;
    }

    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        d();
    }

    public void setAltImageResource(int i10) {
        Drawable mutate = e.a.b(getContext(), i10).mutate();
        this.f7428n = mutate;
        Drawable[] drawableArr = this.f7425k;
        drawableArr[0] = this.f7429o;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f7425k);
        this.f7426l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f7419e);
    }

    public void setBrightness(float f10) {
        ImageFilterView.c cVar = this.f7418d;
        cVar.f7457d = f10;
        cVar.c(this);
    }

    public void setContrast(float f10) {
        ImageFilterView.c cVar = this.f7418d;
        cVar.f7459f = f10;
        cVar.c(this);
    }

    public void setCrossfade(float f10) {
        this.f7419e = f10;
        if (this.f7425k != null) {
            if (!this.f7427m) {
                this.f7426l.getDrawable(0).setAlpha((int) ((1.0f - this.f7419e) * 255.0f));
            }
            this.f7426l.getDrawable(1).setAlpha((int) (this.f7419e * 255.0f));
            super.setImageDrawable(this.f7426l);
        }
    }

    public void setImageDrawable(Drawable drawable) {
        if (this.f7428n == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable mutate = drawable.mutate();
        this.f7429o = mutate;
        Drawable[] drawableArr = this.f7425k;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f7428n;
        LayerDrawable layerDrawable = new LayerDrawable(this.f7425k);
        this.f7426l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f7419e);
    }

    public void setImagePanX(float f10) {
        this.f7430p = f10;
        e();
    }

    public void setImagePanY(float f10) {
        this.f7431q = f10;
        e();
    }

    public void setImageResource(int i10) {
        if (this.f7428n != null) {
            Drawable mutate = e.a.b(getContext(), i10).mutate();
            this.f7429o = mutate;
            Drawable[] drawableArr = this.f7425k;
            drawableArr[0] = mutate;
            drawableArr[1] = this.f7428n;
            LayerDrawable layerDrawable = new LayerDrawable(this.f7425k);
            this.f7426l = layerDrawable;
            super.setImageDrawable(layerDrawable);
            setCrossfade(this.f7419e);
            return;
        }
        super.setImageResource(i10);
    }

    public void setImageRotate(float f10) {
        this.f7433s = f10;
        e();
    }

    public void setImageZoom(float f10) {
        this.f7432r = f10;
        e();
    }

    @RequiresApi(21)
    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f7421g = f10;
            float f11 = this.f7420f;
            this.f7420f = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f7421g != f10;
        this.f7421g = f10;
        if (f10 != 0.0f) {
            if (this.f7422h == null) {
                this.f7422h = new Path();
            }
            if (this.f7424j == null) {
                this.f7424j = new RectF();
            }
            if (this.f7423i == null) {
                b bVar = new b();
                this.f7423i = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f7424j.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
            this.f7422h.reset();
            Path path = this.f7422h;
            RectF rectF = this.f7424j;
            float f12 = this.f7421g;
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
        boolean z10 = this.f7420f != f10;
        this.f7420f = f10;
        if (f10 != 0.0f) {
            if (this.f7422h == null) {
                this.f7422h = new Path();
            }
            if (this.f7424j == null) {
                this.f7424j = new RectF();
            }
            if (this.f7423i == null) {
                a aVar = new a();
                this.f7423i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (((float) Math.min(width, height)) * this.f7420f) / 2.0f;
            this.f7424j.set(0.0f, 0.0f, (float) width, (float) height);
            this.f7422h.reset();
            this.f7422h.addRoundRect(this.f7424j, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        ImageFilterView.c cVar = this.f7418d;
        cVar.f7458e = f10;
        cVar.c(this);
    }

    public void setWarmth(float f10) {
        ImageFilterView.c cVar = this.f7418d;
        cVar.f7460g = f10;
        cVar.c(this);
    }
}
