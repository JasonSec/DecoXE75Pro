package com.tplink.apps.feature.report.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eB\u001b\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001d\u0010!J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138BX\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178BX\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/report/widget/NestedScrollableHost;", "Landroid/widget/FrameLayout;", "", "orientation", "", "delta", "", "a", "Landroid/view/MotionEvent;", "e", "Lkotlin/d1;", "b", "onInterceptTouchEvent", "I", "touchSlop", "F", "initialX", "c", "initialY", "Landroidx/viewpager2/widget/ViewPager2;", "getParentViewPager", "()Landroidx/viewpager2/widget/ViewPager2;", "parentViewPager", "Landroid/view/View;", "getChild", "()Landroid/view/View;", "child", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "report_release"}, k = 1, mv = {1, 7, 1})
public final class NestedScrollableHost extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private int f39081a = ViewConfiguration.get(getContext()).getScaledTouchSlop();

    /* renamed from: b  reason: collision with root package name */
    private float f39082b;

    /* renamed from: c  reason: collision with root package name */
    private float f39083c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NestedScrollableHost(@NotNull Context context) {
        super(context);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NestedScrollableHost(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        f0.p(context, "context");
    }

    private final boolean a(int i10, float f10) {
        int i11 = -((int) Math.signum(f10));
        if (i10 == 0) {
            View child = getChild();
            if (child != null) {
                return child.canScrollHorizontally(i11);
            }
            return false;
        } else if (i10 == 1) {
            View child2 = getChild();
            if (child2 != null) {
                return child2.canScrollVertically(i11);
            }
            return false;
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008c, code lost:
        if (a(r0, r1) != false) goto L_0x002e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void b(android.view.MotionEvent r10) {
        /*
            r9 = this;
            androidx.viewpager2.widget.ViewPager2 r0 = r9.getParentViewPager()
            if (r0 == 0) goto L_0x008f
            int r0 = r0.getOrientation()
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            boolean r1 = r9.a(r0, r1)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 != 0) goto L_0x001b
            boolean r1 = r9.a(r0, r2)
            if (r1 != 0) goto L_0x001b
            return
        L_0x001b:
            int r1 = r10.getAction()
            r3 = 1
            if (r1 != 0) goto L_0x0037
            float r0 = r10.getX()
            r9.f39082b = r0
            float r10 = r10.getY()
            r9.f39083c = r10
        L_0x002e:
            android.view.ViewParent r10 = r9.getParent()
            r10.requestDisallowInterceptTouchEvent(r3)
            goto L_0x008f
        L_0x0037:
            int r1 = r10.getAction()
            r4 = 2
            if (r1 != r4) goto L_0x008f
            float r1 = r10.getX()
            float r4 = r9.f39082b
            float r1 = r1 - r4
            float r10 = r10.getY()
            float r4 = r9.f39083c
            float r10 = r10 - r4
            r4 = 0
            if (r0 != 0) goto L_0x0051
            r5 = r3
            goto L_0x0052
        L_0x0051:
            r5 = r4
        L_0x0052:
            float r6 = java.lang.Math.abs(r1)
            r7 = 1056964608(0x3f000000, float:0.5)
            if (r5 == 0) goto L_0x005c
            r8 = r7
            goto L_0x005d
        L_0x005c:
            r8 = r2
        L_0x005d:
            float r6 = r6 * r8
            float r8 = java.lang.Math.abs(r10)
            if (r5 == 0) goto L_0x0065
            goto L_0x0066
        L_0x0065:
            r2 = r7
        L_0x0066:
            float r8 = r8 * r2
            int r2 = r9.f39081a
            float r7 = (float) r2
            int r7 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r7 > 0) goto L_0x0073
            float r2 = (float) r2
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x008f
        L_0x0073:
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 <= 0) goto L_0x0079
            r2 = r3
            goto L_0x007a
        L_0x0079:
            r2 = r4
        L_0x007a:
            if (r5 != r2) goto L_0x0084
        L_0x007c:
            android.view.ViewParent r10 = r9.getParent()
            r10.requestDisallowInterceptTouchEvent(r4)
            goto L_0x008f
        L_0x0084:
            if (r5 == 0) goto L_0x0087
            goto L_0x0088
        L_0x0087:
            r1 = r10
        L_0x0088:
            boolean r10 = r9.a(r0, r1)
            if (r10 == 0) goto L_0x007c
            goto L_0x002e
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.report.widget.NestedScrollableHost.b(android.view.MotionEvent):void");
    }

    private final View getChild() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        if ((r0 instanceof androidx.viewpager2.widget.ViewPager2) == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        return (androidx.viewpager2.widget.ViewPager2) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0007, code lost:
        if ((r0 instanceof android.view.View) != false) goto L_0x0009;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r0 = (android.view.View) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000d, code lost:
        if (r0 == null) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0011, code lost:
        if ((r0 instanceof androidx.viewpager2.widget.ViewPager2) != false) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0013, code lost:
        r0 = r0.getParent();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        if ((r0 instanceof android.view.View) == false) goto L_0x000c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final androidx.viewpager2.widget.ViewPager2 getParentViewPager() {
        /*
            r3 = this;
            android.view.ViewParent r0 = r3.getParent()
            boolean r1 = r0 instanceof android.view.View
            r2 = 0
            if (r1 == 0) goto L_0x000c
        L_0x0009:
            android.view.View r0 = (android.view.View) r0
            goto L_0x000d
        L_0x000c:
            r0 = r2
        L_0x000d:
            if (r0 == 0) goto L_0x001c
            boolean r1 = r0 instanceof androidx.viewpager2.widget.ViewPager2
            if (r1 != 0) goto L_0x001c
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L_0x000c
            goto L_0x0009
        L_0x001c:
            boolean r1 = r0 instanceof androidx.viewpager2.widget.ViewPager2
            if (r1 == 0) goto L_0x0023
            r2 = r0
            androidx.viewpager2.widget.ViewPager2 r2 = (androidx.viewpager2.widget.ViewPager2) r2
        L_0x0023:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.report.widget.NestedScrollableHost.getParentViewPager():androidx.viewpager2.widget.ViewPager2");
    }

    public boolean onInterceptTouchEvent(@NotNull MotionEvent motionEvent) {
        f0.p(motionEvent, "e");
        b(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
