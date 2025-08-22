package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.e;

public class MotionButton extends AppCompatButton {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public float f7472d = 0.0f;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public float f7473e = Float.NaN;

    /* renamed from: f  reason: collision with root package name */
    private Path f7474f;

    /* renamed from: g  reason: collision with root package name */
    ViewOutlineProvider f7475g;

    /* renamed from: h  reason: collision with root package name */
    RectF f7476h;

    class a extends ViewOutlineProvider {
        a() {
        }

        public void getOutline(View view, Outline outline) {
            int width = MotionButton.this.getWidth();
            int height = MotionButton.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (((float) Math.min(width, height)) * MotionButton.this.f7472d) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), MotionButton.this.f7473e);
        }
    }

    public MotionButton(Context context) {
        super(context);
        d(context, (AttributeSet) null);
    }

    public MotionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d(context, attributeSet);
    }

    public MotionButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        d(context, attributeSet);
    }

    private void d(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ImageFilterView_round) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == e.m.ImageFilterView_roundPercent) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getRound() {
        return this.f7473e;
    }

    public float getRoundPercent() {
        return this.f7472d;
    }

    @RequiresApi(21)
    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f7473e = f10;
            float f11 = this.f7472d;
            this.f7472d = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f7473e != f10;
        this.f7473e = f10;
        if (f10 != 0.0f) {
            if (this.f7474f == null) {
                this.f7474f = new Path();
            }
            if (this.f7476h == null) {
                this.f7476h = new RectF();
            }
            if (this.f7475g == null) {
                b bVar = new b();
                this.f7475g = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f7476h.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
            this.f7474f.reset();
            Path path = this.f7474f;
            RectF rectF = this.f7476h;
            float f12 = this.f7473e;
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
        boolean z10 = this.f7472d != f10;
        this.f7472d = f10;
        if (f10 != 0.0f) {
            if (this.f7474f == null) {
                this.f7474f = new Path();
            }
            if (this.f7476h == null) {
                this.f7476h = new RectF();
            }
            if (this.f7475g == null) {
                a aVar = new a();
                this.f7475g = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (((float) Math.min(width, height)) * this.f7472d) / 2.0f;
            this.f7476h.set(0.0f, 0.0f, (float) width, (float) height);
            this.f7474f.reset();
            this.f7474f.addRoundRect(this.f7476h, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }
}
