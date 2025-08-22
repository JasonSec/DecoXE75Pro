package com.tplink.libtpinappmessaging.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import androidx.core.view.f1;
import androidx.core.view.i1;
import androidx.core.view.j1;

public class TPWebView extends WebView implements i1 {

    /* renamed from: a  reason: collision with root package name */
    private int f55792a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f55793b = new int[2];

    /* renamed from: c  reason: collision with root package name */
    private final int[] f55794c = new int[2];

    /* renamed from: d  reason: collision with root package name */
    private int f55795d;

    /* renamed from: e  reason: collision with root package name */
    private j1 f55796e;

    public TPWebView(Context context) {
        super(context);
        a();
    }

    public TPWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public TPWebView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a();
    }

    private void a() {
        this.f55796e = new j1(this);
        setNestedScrollingEnabled(true);
    }

    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f55796e.a(f10, f11, z10);
    }

    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f55796e.b(f10, f11);
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f55796e.c(i10, i11, iArr, iArr2);
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f55796e.f(i10, i11, i12, i13, iArr);
    }

    public boolean hasNestedScrollingParent() {
        return this.f55796e.k();
    }

    public boolean isNestedScrollingEnabled() {
        return this.f55796e.m();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int c10 = f1.c(motionEvent);
        if (c10 == 0) {
            this.f55795d = 0;
        }
        int y10 = (int) motionEvent.getY();
        motionEvent.offsetLocation(0.0f, (float) this.f55795d);
        if (c10 != 0) {
            if (c10 != 1) {
                if (c10 == 2) {
                    int i10 = this.f55792a - y10;
                    if (dispatchNestedPreScroll(0, i10, this.f55794c, this.f55793b)) {
                        i10 -= this.f55794c[1];
                        obtain.offsetLocation(0.0f, (float) this.f55793b[1]);
                        this.f55795d += this.f55793b[1];
                    }
                    int scrollY = getScrollY();
                    this.f55792a = y10 - this.f55793b[1];
                    int max = Math.max(0, scrollY + i10);
                    int i11 = i10 - (max - scrollY);
                    if (dispatchNestedScroll(0, max - i11, 0, i11, this.f55793b)) {
                        int i12 = this.f55792a;
                        int i13 = this.f55793b[1];
                        this.f55792a = i12 - i13;
                        obtain.offsetLocation(0.0f, (float) i13);
                        this.f55795d += this.f55793b[1];
                    }
                    if (this.f55794c[1] != 0 || this.f55793b[1] != 0) {
                        return false;
                    }
                    obtain.recycle();
                    return super.onTouchEvent(obtain);
                } else if (!(c10 == 3 || c10 == 5)) {
                    return false;
                }
            }
            stopNestedScroll();
        } else {
            this.f55792a = y10;
            startNestedScroll(3);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setNestedScrollingEnabled(boolean z10) {
        this.f55796e.p(z10);
    }

    public void setOverScrollMode(int i10) {
        try {
            super.setOverScrollMode(i10);
        } catch (Exception e10) {
            if (e10.getMessage() == null || !e10.getMessage().toLowerCase().contains("webview")) {
                throw e10;
            }
            e10.printStackTrace();
        }
    }

    public boolean startNestedScroll(int i10) {
        return this.f55796e.r(i10);
    }

    public void stopNestedScroll() {
        this.f55796e.t();
    }
}
