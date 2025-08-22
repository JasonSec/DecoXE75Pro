package com.tplink.apps.feature.parentalcontrols.athome.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

public class f {

    public static class a extends c {
        public a(Context context, int i10) {
            super(context, i10);
        }

        public void a(View view) {
        }
    }

    public static class b extends LinkMovementMethod {

        private static class a {
            /* access modifiers changed from: private */

            /* renamed from: a  reason: collision with root package name */
            public static final b f36207a = new b();

            private a() {
            }
        }

        public static b a() {
            return a.f36207a;
        }

        public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 0) {
                int x10 = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
                int y10 = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
                int scrollX = x10 + textView.getScrollX();
                int scrollY = y10 + textView.getScrollY();
                Layout layout = textView.getLayout();
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), (float) scrollX);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        clickableSpanArr[0].onClick(textView);
                    } else {
                        Selection.setSelection(spannable, spannable.getSpanStart(clickableSpanArr[0]), spannable.getSpanEnd(clickableSpanArr[0]));
                    }
                    return true;
                }
                a[] aVarArr = (a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, a.class);
                if (aVarArr.length != 0) {
                    if (action == 1) {
                        aVarArr[0].a(textView);
                    } else {
                        Selection.setSelection(spannable, spannable.getSpanStart(aVarArr[0]), spannable.getSpanEnd(aVarArr[0]));
                    }
                    return true;
                }
                Selection.removeSelection(spannable);
            }
            return false;
        }
    }

    public static class c extends ImageSpan {
        @ColorInt

        /* renamed from: a  reason: collision with root package name */
        private final int f36208a;

        public c(Context context, int i10) {
            this(context, i10, 0);
        }

        public c(@NonNull Context context, int i10, int i11) {
            super(context, i10);
            this.f36208a = i11;
        }

        public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
            Drawable drawable = getDrawable();
            int i15 = this.f36208a;
            if (i15 != 0) {
                drawable.setTint(i15);
            }
            canvas.save();
            canvas.translate(f10, (float) ((((i14 - i12) - drawable.getBounds().bottom) / 2) + i12));
            drawable.draw(canvas);
            canvas.restore();
        }

        public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
            Rect bounds = getDrawable().getBounds();
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                int i12 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                int i13 = (bounds.bottom - bounds.top) / 2;
                int i14 = i12 / 4;
                int i15 = i13 - i14;
                int i16 = -(i13 + i14);
                fontMetricsInt.ascent = i16;
                fontMetricsInt.top = i16;
                fontMetricsInt.bottom = i15;
                fontMetricsInt.descent = i15;
            }
            return bounds.right;
        }
    }

    private f() {
    }
}
