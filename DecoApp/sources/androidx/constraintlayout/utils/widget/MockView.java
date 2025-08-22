package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.e;

public class MockView extends View {

    /* renamed from: a  reason: collision with root package name */
    private Paint f7461a = new Paint();

    /* renamed from: b  reason: collision with root package name */
    private Paint f7462b = new Paint();

    /* renamed from: c  reason: collision with root package name */
    private Paint f7463c = new Paint();

    /* renamed from: d  reason: collision with root package name */
    private boolean f7464d = true;

    /* renamed from: e  reason: collision with root package name */
    private boolean f7465e = true;

    /* renamed from: f  reason: collision with root package name */
    protected String f7466f = null;

    /* renamed from: g  reason: collision with root package name */
    private Rect f7467g = new Rect();

    /* renamed from: h  reason: collision with root package name */
    private int f7468h = Color.argb(255, 0, 0, 0);

    /* renamed from: i  reason: collision with root package name */
    private int f7469i = Color.argb(255, 200, 200, 200);

    /* renamed from: j  reason: collision with root package name */
    private int f7470j = Color.argb(255, 50, 50, 50);

    /* renamed from: k  reason: collision with root package name */
    private int f7471k = 4;

    public MockView(Context context) {
        super(context);
        a(context, (AttributeSet) null);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.m.MockView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.MockView_mock_label) {
                    this.f7466f = obtainStyledAttributes.getString(index);
                } else if (index == e.m.MockView_mock_showDiagonals) {
                    this.f7464d = obtainStyledAttributes.getBoolean(index, this.f7464d);
                } else if (index == e.m.MockView_mock_diagonalsColor) {
                    this.f7468h = obtainStyledAttributes.getColor(index, this.f7468h);
                } else if (index == e.m.MockView_mock_labelBackgroundColor) {
                    this.f7470j = obtainStyledAttributes.getColor(index, this.f7470j);
                } else if (index == e.m.MockView_mock_labelColor) {
                    this.f7469i = obtainStyledAttributes.getColor(index, this.f7469i);
                } else if (index == e.m.MockView_mock_showLabel) {
                    this.f7465e = obtainStyledAttributes.getBoolean(index, this.f7465e);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f7466f == null) {
            try {
                this.f7466f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f7461a.setColor(this.f7468h);
        this.f7461a.setAntiAlias(true);
        this.f7462b.setColor(this.f7469i);
        this.f7462b.setAntiAlias(true);
        this.f7463c.setColor(this.f7470j);
        this.f7471k = Math.round(((float) this.f7471k) * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f7464d) {
            width--;
            height--;
            float f10 = (float) width;
            float f11 = (float) height;
            canvas.drawLine(0.0f, 0.0f, f10, f11, this.f7461a);
            Canvas canvas2 = canvas;
            float f12 = f10;
            canvas2.drawLine(0.0f, f11, f12, 0.0f, this.f7461a);
            canvas2.drawLine(0.0f, 0.0f, f12, 0.0f, this.f7461a);
            float f13 = f10;
            float f14 = f11;
            canvas2.drawLine(f13, 0.0f, f12, f14, this.f7461a);
            float f15 = f11;
            canvas2.drawLine(f13, f15, 0.0f, f14, this.f7461a);
            canvas2.drawLine(0.0f, f15, 0.0f, 0.0f, this.f7461a);
        }
        String str = this.f7466f;
        if (str != null && this.f7465e) {
            this.f7462b.getTextBounds(str, 0, str.length(), this.f7467g);
            float width2 = ((float) (width - this.f7467g.width())) / 2.0f;
            float height2 = (((float) (height - this.f7467g.height())) / 2.0f) + ((float) this.f7467g.height());
            this.f7467g.offset((int) width2, (int) height2);
            Rect rect = this.f7467g;
            int i10 = rect.left;
            int i11 = this.f7471k;
            rect.set(i10 - i11, rect.top - i11, rect.right + i11, rect.bottom + i11);
            canvas.drawRect(this.f7467g, this.f7463c);
            canvas.drawText(this.f7466f, width2, height2, this.f7462b);
        }
    }
}
