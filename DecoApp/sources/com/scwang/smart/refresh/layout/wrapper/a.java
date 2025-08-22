package com.scwang.smart.refresh.layout.wrapper;

import a4.b;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.core.view.i1;
import androidx.core.view.m1;
import androidx.viewpager.widget.ViewPager;
import b4.j;
import com.scwang.smart.refresh.layout.util.DesignUtil;
import java.util.LinkedList;
import z3.b;
import z3.e;

public class a implements b, b4.a, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    protected View f28052a;

    /* renamed from: b  reason: collision with root package name */
    protected View f28053b;

    /* renamed from: c  reason: collision with root package name */
    protected View f28054c;

    /* renamed from: d  reason: collision with root package name */
    protected View f28055d;

    /* renamed from: e  reason: collision with root package name */
    protected View f28056e;

    /* renamed from: f  reason: collision with root package name */
    protected int f28057f = 0;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f28058g = true;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f28059h = true;

    /* renamed from: i  reason: collision with root package name */
    protected com.scwang.smart.refresh.layout.simple.a f28060i = new com.scwang.smart.refresh.layout.simple.a();

    public a(@NonNull View view) {
        this.f28054c = view;
        this.f28053b = view;
        this.f28052a = view;
    }

    public void a(boolean z10, boolean z11) {
        this.f28058g = z10;
        this.f28059h = z11;
    }

    public void b(boolean z10) {
        this.f28060i.f28043c = z10;
    }

    public void c(j jVar) {
        if (jVar instanceof com.scwang.smart.refresh.layout.simple.a) {
            this.f28060i = (com.scwang.smart.refresh.layout.simple.a) jVar;
        } else {
            this.f28060i.f28042b = jVar;
        }
    }

    public void d(MotionEvent motionEvent) {
        com.scwang.smart.refresh.layout.simple.a aVar;
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset((float) (-this.f28052a.getLeft()), (float) (-this.f28052a.getTop()));
        View view = this.f28054c;
        View view2 = this.f28052a;
        if (view != view2) {
            this.f28054c = l(view2, pointF, view);
        }
        if (this.f28054c == this.f28052a) {
            aVar = this.f28060i;
            pointF = null;
        } else {
            aVar = this.f28060i;
        }
        aVar.f28041a = pointF;
    }

    public ValueAnimator.AnimatorUpdateListener e(int i10) {
        View view = this.f28054c;
        if (view == null || i10 == 0) {
            return null;
        }
        if ((i10 >= 0 || !view.canScrollVertically(1)) && (i10 <= 0 || !this.f28054c.canScrollVertically(-1))) {
            return null;
        }
        this.f28057f = i10;
        return this;
    }

    public void f(e eVar, View view, View view2) {
        k(this.f28052a, eVar);
        if (view != null || view2 != null) {
            this.f28055d = view;
            this.f28056e = view2;
            FrameLayout frameLayout = new FrameLayout(this.f28052a.getContext());
            int indexOfChild = eVar.k().getLayout().indexOfChild(this.f28052a);
            eVar.k().getLayout().removeView(this.f28052a);
            frameLayout.addView(this.f28052a, 0, new ViewGroup.LayoutParams(-1, -1));
            eVar.k().getLayout().addView(frameLayout, indexOfChild, this.f28052a.getLayoutParams());
            this.f28052a = frameLayout;
            if (view != null) {
                view.setTag(b.C0252b.srl_tag, "fixed-top");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild2 = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams.height = com.scwang.smart.refresh.layout.util.a.h(view);
                viewGroup.addView(new Space(this.f28052a.getContext()), indexOfChild2, layoutParams);
                frameLayout.addView(view, 1, layoutParams);
            }
            if (view2 != null) {
                view2.setTag(b.C0252b.srl_tag, "fixed-bottom");
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild3 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
                layoutParams2.height = com.scwang.smart.refresh.layout.util.a.h(view2);
                viewGroup2.addView(new Space(this.f28052a.getContext()), indexOfChild3, layoutParams2);
                layoutParams3.gravity = 80;
                frameLayout.addView(view2, 1, layoutParams3);
            }
        }
    }

    @NonNull
    public View g() {
        return this.f28054c;
    }

    @NonNull
    public View getView() {
        return this.f28052a;
    }

    public boolean h() {
        return this.f28058g && this.f28060i.a(this.f28052a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3 = -1
            if (r7 == r3) goto L_0x0021
            android.view.View r4 = r5.f28053b
            android.view.View r7 = r4.findViewById(r7)
            if (r7 == 0) goto L_0x0021
            if (r6 <= 0) goto L_0x0016
            float r4 = (float) r6
            r7.setTranslationY(r4)
            r7 = r0
            goto L_0x0022
        L_0x0016:
            float r4 = r7.getTranslationY()
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0021
            r7.setTranslationY(r1)
        L_0x0021:
            r7 = r2
        L_0x0022:
            if (r8 == r3) goto L_0x003e
            android.view.View r3 = r5.f28053b
            android.view.View r8 = r3.findViewById(r8)
            if (r8 == 0) goto L_0x003e
            if (r6 >= 0) goto L_0x0033
            float r7 = (float) r6
            r8.setTranslationY(r7)
            goto L_0x003f
        L_0x0033:
            float r0 = r8.getTranslationY()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x003e
            r8.setTranslationY(r1)
        L_0x003e:
            r0 = r7
        L_0x003f:
            android.view.View r7 = r5.f28053b
            if (r0 != 0) goto L_0x0048
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L_0x004b
        L_0x0048:
            r7.setTranslationY(r1)
        L_0x004b:
            android.view.View r7 = r5.f28055d
            if (r7 == 0) goto L_0x0057
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L_0x0057:
            android.view.View r7 = r5.f28056e
            if (r7 == 0) goto L_0x0063
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.wrapper.a.i(int, int, int):void");
    }

    public boolean j() {
        return this.f28059h && this.f28060i.b(this.f28052a);
    }

    /* access modifiers changed from: protected */
    public void k(View view, e eVar) {
        boolean isInEditMode = this.f28052a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof m1) || (view2 instanceof i1))) {
                break;
            }
            view = m(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                DesignUtil.a(view, eVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f28054c = view2;
        }
    }

    /* access modifiers changed from: protected */
    public View l(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            PointF pointF2 = new PointF();
            while (childCount > 0) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (!com.scwang.smart.refresh.layout.util.a.g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    childCount--;
                } else if (!(childAt instanceof ViewPager) && com.scwang.smart.refresh.layout.util.a.e(childAt)) {
                    return childAt;
                } else {
                    pointF.offset(pointF2.x, pointF2.y);
                    View l10 = l(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return l10;
                }
            }
        }
        return view2;
    }

    /* access modifiers changed from: protected */
    public View m(View view, boolean z10) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z10 || view3 != view) && com.scwang.smart.refresh.layout.util.a.e(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                        linkedList.add(viewGroup.getChildAt(i10));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = ((float) (intValue - this.f28057f)) * this.f28054c.getScaleY();
            View view = this.f28054c;
            if (view instanceof AbsListView) {
                com.scwang.smart.refresh.layout.util.a.j((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f28057f = intValue;
    }
}
