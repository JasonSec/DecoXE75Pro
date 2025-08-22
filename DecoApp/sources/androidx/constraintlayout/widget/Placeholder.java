package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import org.apache.commons.net.nntp.h;

public class Placeholder extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f7684a = -1;

    /* renamed from: b  reason: collision with root package name */
    private View f7685b = null;

    /* renamed from: c  reason: collision with root package name */
    private int f7686c = 4;

    public Placeholder(Context context) {
        super(context);
        a((AttributeSet) null);
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        a(attributeSet);
    }

    private void a(AttributeSet attributeSet) {
        super.setVisibility(this.f7686c);
        this.f7684a = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ConstraintLayout_placeholder);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ConstraintLayout_placeholder_content) {
                    this.f7684a = obtainStyledAttributes.getResourceId(index, this.f7684a);
                } else if (index == e.m.ConstraintLayout_placeholder_placeholder_emptyVisibility) {
                    this.f7686c = obtainStyledAttributes.getInt(index, this.f7686c);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f7685b != null) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
            ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f7685b.getLayoutParams();
            bVar2.f7624v0.b2(0);
            ConstraintWidget.DimensionBehaviour H = bVar.f7624v0.H();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
            if (H != dimensionBehaviour) {
                bVar.f7624v0.c2(bVar2.f7624v0.m0());
            }
            if (bVar.f7624v0.j0() != dimensionBehaviour) {
                bVar.f7624v0.y1(bVar2.f7624v0.D());
            }
            bVar2.f7624v0.b2(8);
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        if (this.f7684a == -1 && !isInEditMode()) {
            setVisibility(this.f7686c);
        }
        View findViewById = constraintLayout.findViewById(this.f7684a);
        this.f7685b = findViewById;
        if (findViewById != null) {
            ((ConstraintLayout.b) findViewById.getLayoutParams()).f7600j0 = true;
            this.f7685b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f7685b;
    }

    public int getEmptyVisibility() {
        return this.f7686c;
    }

    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(h.f95111k, h.f95111k, h.f95111k);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize((float) rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((((float) width) / 2.0f) - (((float) rect.width()) / 2.0f)) - ((float) rect.left), ((((float) height) / 2.0f) + (((float) rect.height()) / 2.0f)) - ((float) rect.bottom), paint);
        }
    }

    public void setContentId(int i10) {
        View findViewById;
        if (this.f7684a != i10) {
            View view = this.f7685b;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.b) this.f7685b.getLayoutParams()).f7600j0 = false;
                this.f7685b = null;
            }
            this.f7684a = i10;
            if (i10 != -1 && (findViewById = ((View) getParent()).findViewById(i10)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    public void setEmptyVisibility(int i10) {
        this.f7686c = i10;
    }
}
