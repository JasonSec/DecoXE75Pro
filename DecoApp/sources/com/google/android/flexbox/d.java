package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class d extends RecyclerView.l {

    /* renamed from: c  reason: collision with root package name */
    public static final int f21580c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f21581d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f21582e = 3;

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f21583f = {16843284};

    /* renamed from: a  reason: collision with root package name */
    private Drawable f21584a;

    /* renamed from: b  reason: collision with root package name */
    private int f21585b;

    public d(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f21583f);
        this.f21584a = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        r(3);
    }

    private void j(Canvas canvas, RecyclerView recyclerView) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        if (m()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left = recyclerView.getLeft() - recyclerView.getPaddingLeft();
            int right = recyclerView.getRight() + recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = recyclerView.getChildAt(i15);
                RecyclerView.m mVar = (RecyclerView.m) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    i11 = childAt.getBottom() + mVar.bottomMargin;
                    i10 = this.f21584a.getIntrinsicHeight() + i11;
                } else {
                    i10 = childAt.getTop() - mVar.topMargin;
                    i11 = i10 - this.f21584a.getIntrinsicHeight();
                }
                if (!flexboxLayoutManager.k()) {
                    i14 = childAt.getLeft() - mVar.leftMargin;
                } else if (flexboxLayoutManager.K()) {
                    i12 = Math.min(childAt.getRight() + mVar.rightMargin + this.f21584a.getIntrinsicWidth(), right);
                    i13 = childAt.getLeft() - mVar.leftMargin;
                    this.f21584a.setBounds(i13, i11, i12, i10);
                    this.f21584a.draw(canvas);
                } else {
                    i14 = Math.max((childAt.getLeft() - mVar.leftMargin) - this.f21584a.getIntrinsicWidth(), left);
                }
                int i16 = i14;
                i12 = childAt.getRight() + mVar.rightMargin;
                i13 = i16;
                this.f21584a.setBounds(i13, i11, i12, i10);
                this.f21584a.draw(canvas);
            }
        }
    }

    private void k(Canvas canvas, RecyclerView recyclerView) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (n()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int top = recyclerView.getTop() - recyclerView.getPaddingTop();
            int bottom = recyclerView.getBottom() + recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = recyclerView.getChildAt(i14);
                RecyclerView.m mVar = (RecyclerView.m) childAt.getLayoutParams();
                if (flexboxLayoutManager.K()) {
                    i11 = childAt.getRight() + mVar.rightMargin;
                    i10 = this.f21584a.getIntrinsicWidth() + i11;
                } else {
                    i10 = childAt.getLeft() - mVar.leftMargin;
                    i11 = i10 - this.f21584a.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.k()) {
                    i12 = childAt.getTop() - mVar.topMargin;
                } else if (flexDirection == 3) {
                    int min = Math.min(childAt.getBottom() + mVar.bottomMargin + this.f21584a.getIntrinsicHeight(), bottom);
                    i12 = childAt.getTop() - mVar.topMargin;
                    i13 = min;
                    this.f21584a.setBounds(i11, i12, i10, i13);
                    this.f21584a.draw(canvas);
                } else {
                    i12 = Math.max((childAt.getTop() - mVar.topMargin) - this.f21584a.getIntrinsicHeight(), top);
                }
                i13 = childAt.getBottom() + mVar.bottomMargin;
                this.f21584a.setBounds(i11, i12, i10, i13);
                this.f21584a.draw(canvas);
            }
        }
    }

    private boolean l(int i10, List<b> list, FlexboxLayoutManager flexboxLayoutManager) {
        int H = flexboxLayoutManager.H(i10);
        if ((H != -1 && H < flexboxLayoutManager.getFlexLinesInternal().size() && flexboxLayoutManager.getFlexLinesInternal().get(H).f21564o == i10) || i10 == 0) {
            return true;
        }
        if (list.size() == 0) {
            return false;
        }
        return list.get(list.size() - 1).f21565p == i10 - 1;
    }

    private boolean m() {
        return (this.f21585b & 1) > 0;
    }

    private boolean n() {
        return (this.f21585b & 2) > 0;
    }

    private void p(Rect rect, int i10, FlexboxLayoutManager flexboxLayoutManager, List<b> list) {
        if (list.size() != 0 && flexboxLayoutManager.H(i10) != 0) {
            if (flexboxLayoutManager.k()) {
                if (!m()) {
                    rect.top = 0;
                    rect.bottom = 0;
                    return;
                }
                rect.top = this.f21584a.getIntrinsicHeight();
                rect.bottom = 0;
            } else if (n()) {
                if (flexboxLayoutManager.K()) {
                    rect.right = this.f21584a.getIntrinsicWidth();
                    rect.left = 0;
                    return;
                }
                rect.left = this.f21584a.getIntrinsicWidth();
                rect.right = 0;
            }
        }
    }

    private void q(Rect rect, int i10, FlexboxLayoutManager flexboxLayoutManager, List<b> list, int i11) {
        if (!l(i10, list, flexboxLayoutManager)) {
            if (flexboxLayoutManager.k()) {
                if (!n()) {
                    rect.left = 0;
                    rect.right = 0;
                } else if (flexboxLayoutManager.K()) {
                    rect.right = this.f21584a.getIntrinsicWidth();
                    rect.left = 0;
                } else {
                    rect.left = this.f21584a.getIntrinsicWidth();
                    rect.right = 0;
                }
            } else if (!m()) {
                rect.top = 0;
                rect.bottom = 0;
            } else if (i11 == 3) {
                rect.bottom = this.f21584a.getIntrinsicHeight();
                rect.top = 0;
            } else {
                rect.top = this.f21584a.getIntrinsicHeight();
                rect.bottom = 0;
            }
        }
    }

    public void e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition != 0) {
            if (m() || n()) {
                FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
                List<b> flexLines = flexboxLayoutManager.getFlexLines();
                q(rect, childAdapterPosition, flexboxLayoutManager, flexLines, flexboxLayoutManager.getFlexDirection());
                p(rect, childAdapterPosition, flexboxLayoutManager, flexLines);
                return;
            }
            rect.set(0, 0, 0, 0);
        }
    }

    public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        j(canvas, recyclerView);
        k(canvas, recyclerView);
    }

    public void o(Drawable drawable) {
        if (drawable != null) {
            this.f21584a = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    public void r(int i10) {
        this.f21585b = i10;
    }
}
