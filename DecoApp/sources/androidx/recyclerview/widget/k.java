package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

public class k extends RecyclerView.l {

    /* renamed from: d  reason: collision with root package name */
    public static final int f13559d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final int f13560e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final String f13561f = "DividerItem";

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f13562g = {16843284};

    /* renamed from: a  reason: collision with root package name */
    private Drawable f13563a;

    /* renamed from: b  reason: collision with root package name */
    private int f13564b;

    /* renamed from: c  reason: collision with root package name */
    private final Rect f13565c = new Rect();

    public k(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f13562g);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        this.f13563a = drawable;
        if (drawable == null) {
            Log.w(f13561f, "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        obtainStyledAttributes.recycle();
        n(i10);
    }

    private void j(Canvas canvas, RecyclerView recyclerView) {
        int i10;
        int i11;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            i11 = recyclerView.getPaddingTop();
            i10 = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), i11, recyclerView.getWidth() - recyclerView.getPaddingRight(), i10);
        } else {
            i10 = recyclerView.getHeight();
            i11 = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = recyclerView.getChildAt(i12);
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f13565c);
            int round = this.f13565c.right + Math.round(childAt.getTranslationX());
            this.f13563a.setBounds(round - this.f13563a.getIntrinsicWidth(), i11, round, i10);
            this.f13563a.draw(canvas);
        }
        canvas.restore();
    }

    private void k(Canvas canvas, RecyclerView recyclerView) {
        int i10;
        int i11;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            i11 = recyclerView.getPaddingLeft();
            i10 = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(i11, recyclerView.getPaddingTop(), i10, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            i10 = recyclerView.getWidth();
            i11 = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = recyclerView.getChildAt(i12);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.f13565c);
            int round = this.f13565c.bottom + Math.round(childAt.getTranslationY());
            this.f13563a.setBounds(i11, round - this.f13563a.getIntrinsicHeight(), i10, round);
            this.f13563a.draw(canvas);
        }
        canvas.restore();
    }

    public void e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        Drawable drawable = this.f13563a;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f13564b == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        if (recyclerView.getLayoutManager() != null && this.f13563a != null) {
            if (this.f13564b == 1) {
                k(canvas, recyclerView);
            } else {
                j(canvas, recyclerView);
            }
        }
    }

    @Nullable
    public Drawable l() {
        return this.f13563a;
    }

    public void m(@NonNull Drawable drawable) {
        if (drawable != null) {
            this.f13563a = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    public void n(int i10) {
        if (i10 == 0 || i10 == 1) {
            this.f13564b = i10;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
    }
}
