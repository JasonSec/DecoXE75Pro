package com.tplink.tpm5.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.bean.NotificationTestAnalysisBean;
import com.tplink.tpm5.d;

public class WordIndexView extends View {

    /* renamed from: a  reason: collision with root package name */
    private a f79803a;

    /* renamed from: b  reason: collision with root package name */
    private String[] f79804b;

    /* renamed from: c  reason: collision with root package name */
    private int f79805c;

    /* renamed from: d  reason: collision with root package name */
    private Paint f79806d;

    /* renamed from: e  reason: collision with root package name */
    private float f79807e;

    /* renamed from: f  reason: collision with root package name */
    private int f79808f;

    public interface a {
        void a(String str);
    }

    public WordIndexView(Context context) {
        this(context, (AttributeSet) null);
    }

    public WordIndexView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WordIndexView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Context context2 = context;
        this.f79804b = new String[]{"A", NotificationTestAnalysisBean.PLAN_B, "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z"};
        this.f79805c = -1;
        this.f79806d = new Paint();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, d.t.WordIndexView);
        this.f79808f = obtainStyledAttributes.getColor(1, ContextCompat.getColor(context2, R.color.tpds_gray_dark_alpha_40));
        this.f79807e = obtainStyledAttributes.getDimension(0, (float) com.tplink.libtputility.platform.a.y(context2, 12.0f));
        obtainStyledAttributes.recycle();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001c, code lost:
        if (r0 != 2) goto L_0x0034;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getAction()
            float r6 = r6.getY()
            int r1 = r5.f79805c
            int r2 = r5.getHeight()
            float r2 = (float) r2
            float r6 = r6 / r2
            java.lang.String[] r2 = r5.f79804b
            int r3 = r2.length
            float r3 = (float) r3
            float r6 = r6 * r3
            int r6 = (int) r6
            r3 = 1
            if (r0 == 0) goto L_0x0023
            if (r0 == r3) goto L_0x001f
            r4 = 2
            if (r0 == r4) goto L_0x0023
            goto L_0x0034
        L_0x001f:
            r6 = -1
        L_0x0020:
            r5.f79805c = r6
            goto L_0x0034
        L_0x0023:
            if (r1 == r6) goto L_0x0034
            com.tplink.tpm5.widget.WordIndexView$a r0 = r5.f79803a
            if (r0 == 0) goto L_0x0034
            if (r6 < 0) goto L_0x0034
            int r1 = r2.length
            if (r6 >= r1) goto L_0x0034
            r1 = r2[r6]
            r0.a(r1)
            goto L_0x0020
        L_0x0034:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.widget.WordIndexView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        int length = height / this.f79804b.length;
        for (int i10 = 0; i10 < this.f79804b.length; i10++) {
            this.f79806d.setColor(this.f79808f);
            this.f79806d.setTextSize(this.f79807e);
            this.f79806d.setTypeface(Typeface.DEFAULT);
            this.f79806d.setAntiAlias(true);
            canvas.drawText(this.f79804b[i10], (((float) width) / 2.0f) - (this.f79806d.measureText(this.f79804b[i10]) / 2.0f), (float) ((length * i10) + length), this.f79806d);
            this.f79806d.reset();
        }
    }

    public void setOnTouchingLetterChangedListener(a aVar) {
        this.f79803a = aVar;
    }
}
