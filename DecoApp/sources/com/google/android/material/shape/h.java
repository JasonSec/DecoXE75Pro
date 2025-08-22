package com.google.android.material.shape;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import androidx.annotation.NonNull;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private View f24722a;

    /* renamed from: b  reason: collision with root package name */
    private MaterialShapeDrawable f24723b;

    /* renamed from: c  reason: collision with root package name */
    private ScrollView f24724c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f24725d = new int[2];

    /* renamed from: e  reason: collision with root package name */
    private final int[] f24726e = new int[2];

    /* renamed from: f  reason: collision with root package name */
    private final ViewTreeObserver.OnScrollChangedListener f24727f = new a();

    class a implements ViewTreeObserver.OnScrollChangedListener {
        a() {
        }

        public void onScrollChanged() {
            h.this.e();
        }
    }

    public h(View view, MaterialShapeDrawable materialShapeDrawable, ScrollView scrollView) {
        this.f24722a = view;
        this.f24723b = materialShapeDrawable;
        this.f24724c = scrollView;
    }

    public void a(ScrollView scrollView) {
        this.f24724c = scrollView;
    }

    public void b(MaterialShapeDrawable materialShapeDrawable) {
        this.f24723b = materialShapeDrawable;
    }

    public void c(@NonNull ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.addOnScrollChangedListener(this.f24727f);
    }

    public void d(@NonNull ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.removeOnScrollChangedListener(this.f24727f);
    }

    public void e() {
        MaterialShapeDrawable materialShapeDrawable;
        float f10;
        ScrollView scrollView = this.f24724c;
        if (scrollView != null) {
            if (scrollView.getChildCount() != 0) {
                this.f24724c.getLocationInWindow(this.f24725d);
                this.f24724c.getChildAt(0).getLocationInWindow(this.f24726e);
                int top = (this.f24722a.getTop() - this.f24725d[1]) + this.f24726e[1];
                int height = this.f24722a.getHeight();
                int height2 = this.f24724c.getHeight();
                if (top < 0) {
                    materialShapeDrawable = this.f24723b;
                    f10 = (((float) top) / ((float) height)) + 1.0f;
                } else {
                    int i10 = top + height;
                    if (i10 > height2) {
                        int i11 = i10 - height2;
                        materialShapeDrawable = this.f24723b;
                        f10 = 1.0f - (((float) i11) / ((float) height));
                    } else if (this.f24723b.z() != 1.0f) {
                        this.f24723b.p0(1.0f);
                        this.f24722a.invalidate();
                        return;
                    } else {
                        return;
                    }
                }
                materialShapeDrawable.p0(Math.max(0.0f, Math.min(1.0f, f10)));
                this.f24722a.invalidate();
                return;
            }
            throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
        }
    }
}
