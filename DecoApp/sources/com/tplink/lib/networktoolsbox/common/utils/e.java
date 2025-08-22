package com.tplink.lib.networktoolsbox.common.utils;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public class e extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private Paint f54054a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f54055b;

    /* renamed from: c  reason: collision with root package name */
    private Paint f54056c;

    /* renamed from: d  reason: collision with root package name */
    private int f54057d;

    /* renamed from: e  reason: collision with root package name */
    private int f54058e;

    /* renamed from: f  reason: collision with root package name */
    private int f54059f;

    /* renamed from: g  reason: collision with root package name */
    private int f54060g;

    /* renamed from: h  reason: collision with root package name */
    private int f54061h;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f54062a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f54063b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f54064c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f54065d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f54066e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f54067f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public int f54068g;

        public e h() {
            return new e(this);
        }

        public b i(int i10) {
            this.f54068g = i10;
            return this;
        }

        public b j(int i10, int i11, int i12) {
            this.f54062a = i10;
            this.f54063b = i11;
            this.f54066e = i12;
            return this;
        }

        public b k(int i10, int i11) {
            this.f54065d = i10;
            this.f54064c = i11;
            return this;
        }

        public b l(int i10) {
            this.f54067f = i10;
            return this;
        }
    }

    private e(b bVar) {
        this.f54057d = bVar.f54062a;
        this.f54058e = bVar.f54066e;
        this.f54059f = bVar.f54067f;
        this.f54060g = bVar.f54068g;
        this.f54061h = bVar.f54065d;
        Paint paint = new Paint();
        this.f54054a = paint;
        paint.setColor(bVar.f54063b);
        Paint paint2 = new Paint();
        this.f54055b = paint2;
        paint2.setColor(bVar.f54063b);
        Paint paint3 = new Paint();
        this.f54056c = paint3;
        paint3.setColor(bVar.f54064c);
    }

    public void e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        int i10;
        super.e(rect, view, recyclerView, xVar);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            i10 = this.f54059f;
        } else if (childAdapterPosition != xVar.d() - 1) {
            i10 = this.f54057d;
        } else {
            rect.top = this.f54057d;
            rect.bottom = this.f54060g;
            return;
        }
        rect.top = i10;
    }

    public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        RecyclerView recyclerView2 = recyclerView;
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView2.getChildAt(i10);
            int bottom = childAt.getBottom() + ((RecyclerView.m) childAt.getLayoutParams()).bottomMargin;
            int i11 = this.f54057d + bottom;
            if (recyclerView2.getChildAdapterPosition(childAt) == xVar.d() - 1) {
                int i12 = this.f54061h;
                if (i12 > 0) {
                    canvas.drawRect((float) paddingLeft, (float) bottom, (float) width, (float) (bottom + i12), this.f54056c);
                }
            } else {
                int i13 = this.f54058e;
                float f10 = (float) bottom;
                float f11 = (float) (width - i13);
                float f12 = (float) i11;
                canvas.drawRect((float) (paddingLeft + i13), f10, f11, f12, this.f54054a);
                int i14 = this.f54058e;
                if (i14 > 0) {
                    Canvas canvas2 = canvas;
                    float f13 = f10;
                    float f14 = f12;
                    canvas2.drawRect((float) paddingLeft, f13, (float) i14, f14, this.f54055b);
                    canvas2.drawRect((float) (width - this.f54058e), f13, (float) width, f14, this.f54055b);
                }
            }
        }
    }
}
