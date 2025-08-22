package com.google.android.material.divider;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.b0;
import com.google.android.material.resources.c;
import v2.a;

public class MaterialDividerItemDecoration extends RecyclerView.l {

    /* renamed from: i  reason: collision with root package name */
    public static final int f23787i = 0;

    /* renamed from: j  reason: collision with root package name */
    public static final int f23788j = 1;

    /* renamed from: k  reason: collision with root package name */
    private static final int f23789k = a.n.Widget_MaterialComponents_MaterialDivider;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private Drawable f23790a;

    /* renamed from: b  reason: collision with root package name */
    private int f23791b;
    @ColorInt

    /* renamed from: c  reason: collision with root package name */
    private int f23792c;

    /* renamed from: d  reason: collision with root package name */
    private int f23793d;

    /* renamed from: e  reason: collision with root package name */
    private int f23794e;

    /* renamed from: f  reason: collision with root package name */
    private int f23795f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f23796g;

    /* renamed from: h  reason: collision with root package name */
    private final Rect f23797h;

    public MaterialDividerItemDecoration(@NonNull Context context, int i10) {
        this(context, (AttributeSet) null, i10);
    }

    public MaterialDividerItemDecoration(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, a.c.materialDividerStyle, i10);
    }

    public MaterialDividerItemDecoration(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        this.f23797h = new Rect();
        TypedArray k10 = b0.k(context, attributeSet, a.o.MaterialDivider, i10, f23789k, new int[0]);
        this.f23792c = c.a(context, k10, a.o.MaterialDivider_dividerColor).getDefaultColor();
        this.f23791b = k10.getDimensionPixelSize(a.o.MaterialDivider_dividerThickness, context.getResources().getDimensionPixelSize(a.f.material_divider_thickness));
        this.f23794e = k10.getDimensionPixelOffset(a.o.MaterialDivider_dividerInsetStart, 0);
        this.f23795f = k10.getDimensionPixelOffset(a.o.MaterialDivider_dividerInsetEnd, 0);
        this.f23796g = k10.getBoolean(a.o.MaterialDivider_lastItemDecorated, true);
        k10.recycle();
        this.f23790a = new ShapeDrawable();
        r(this.f23792c);
        A(i11);
    }

    private boolean C(@NonNull RecyclerView recyclerView, @NonNull View view) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        boolean z10 = adapter != null && childAdapterPosition == adapter.getItemCount() - 1;
        if (childAdapterPosition != -1) {
            return (!z10 || this.f23796g) && B(childAdapterPosition, adapter);
        }
        return false;
    }

    private void j(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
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
        int i12 = i11 + this.f23794e;
        int i13 = i10 - this.f23795f;
        int childCount = recyclerView.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = recyclerView.getChildAt(i14);
            if (C(recyclerView, childAt)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f23797h);
                int round = this.f23797h.right + Math.round(childAt.getTranslationX());
                this.f23790a.setBounds(round - this.f23791b, i12, round, i13);
                this.f23790a.draw(canvas);
            }
        }
        canvas.restore();
    }

    private void k(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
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
        boolean z10 = true;
        if (ViewCompat.Z(recyclerView) != 1) {
            z10 = false;
        }
        int i12 = i11 + (z10 ? this.f23795f : this.f23794e);
        int i13 = i10 - (z10 ? this.f23794e : this.f23795f);
        int childCount = recyclerView.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = recyclerView.getChildAt(i14);
            if (C(recyclerView, childAt)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f23797h);
                int round = this.f23797h.bottom + Math.round(childAt.getTranslationY());
                this.f23790a.setBounds(i12, round - this.f23791b, i13, round);
                this.f23790a.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void A(int i10) {
        if (i10 == 0 || i10 == 1) {
            this.f23793d = i10;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation: " + i10 + ". It should be either HORIZONTAL or VERTICAL");
    }

    /* access modifiers changed from: protected */
    public boolean B(int i10, @Nullable RecyclerView.Adapter<?> adapter) {
        return true;
    }

    public void e(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.x xVar) {
        rect.set(0, 0, 0, 0);
        if (!C(recyclerView, view)) {
            return;
        }
        if (this.f23793d == 1) {
            rect.bottom = this.f23791b;
        } else {
            rect.right = this.f23791b;
        }
    }

    public void g(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.x xVar) {
        if (recyclerView.getLayoutManager() != null) {
            if (this.f23793d == 1) {
                k(canvas, recyclerView);
            } else {
                j(canvas, recyclerView);
            }
        }
    }

    @ColorInt
    public int l() {
        return this.f23792c;
    }

    @Px
    public int m() {
        return this.f23795f;
    }

    @Px
    public int n() {
        return this.f23794e;
    }

    @Px
    public int o() {
        return this.f23791b;
    }

    public int p() {
        return this.f23793d;
    }

    public boolean q() {
        return this.f23796g;
    }

    public void r(@ColorInt int i10) {
        this.f23792c = i10;
        Drawable r10 = d.r(this.f23790a);
        this.f23790a = r10;
        d.n(r10, i10);
    }

    public void s(@NonNull Context context, @ColorRes int i10) {
        r(ContextCompat.getColor(context, i10));
    }

    public void t(@Px int i10) {
        this.f23795f = i10;
    }

    public void u(@NonNull Context context, @DimenRes int i10) {
        t(context.getResources().getDimensionPixelOffset(i10));
    }

    public void v(@Px int i10) {
        this.f23794e = i10;
    }

    public void w(@NonNull Context context, @DimenRes int i10) {
        v(context.getResources().getDimensionPixelOffset(i10));
    }

    public void x(@Px int i10) {
        this.f23791b = i10;
    }

    public void y(@NonNull Context context, @DimenRes int i10) {
        x(context.getResources().getDimensionPixelSize(i10));
    }

    public void z(boolean z10) {
        this.f23796g = z10;
    }
}
