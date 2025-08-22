package com.google.android.material.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.m0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import v2.a;

public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: m  reason: collision with root package name */
    private static final int f22937m = a.n.Widget_Material3_BottomSheet_DragHandle;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final AccessibilityManager f22938d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private BottomSheetBehavior<?> f22939e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f22940f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f22941g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f22942h;

    /* renamed from: i  reason: collision with root package name */
    private final String f22943i;

    /* renamed from: j  reason: collision with root package name */
    private final String f22944j;

    /* renamed from: k  reason: collision with root package name */
    private final String f22945k;

    /* renamed from: l  reason: collision with root package name */
    private final BottomSheetBehavior.f f22946l;

    class a extends BottomSheetBehavior.f {
        a() {
        }

        public void b(@NonNull View view, float f10) {
        }

        public void c(@NonNull View view, int i10) {
            BottomSheetDragHandleView.this.n(i10);
        }
    }

    class b extends androidx.core.view.a {
        b() {
        }

        public void D(View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.D(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                boolean unused = BottomSheetDragHandleView.this.j();
            }
        }
    }

    public BottomSheetDragHandleView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public BottomSheetDragHandleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.bottomSheetDragHandleStyle);
    }

    public BottomSheetDragHandleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(d3.a.c(context, attributeSet, i10, f22937m), attributeSet, i10);
        this.f22943i = getResources().getString(a.m.bottomsheet_action_expand);
        this.f22944j = getResources().getString(a.m.bottomsheet_action_collapse);
        this.f22945k = getResources().getString(a.m.bottomsheet_drag_handle_clicked);
        this.f22946l = new a();
        this.f22938d = (AccessibilityManager) getContext().getSystemService("accessibility");
        o();
        ViewCompat.B1(this, new b());
    }

    private void i(String str) {
        if (this.f22938d != null) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
            obtain.getText().add(str);
            this.f22938d.sendAccessibilityEvent(obtain);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0028, code lost:
        if (r1 != false) goto L_0x0039;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean j() {
        /*
            r6 = this;
            boolean r0 = r6.f22941g
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            java.lang.String r0 = r6.f22945k
            r6.i(r0)
            com.google.android.material.bottomsheet.BottomSheetBehavior<?> r0 = r6.f22939e
            boolean r0 = r0.J0()
            r2 = 1
            if (r0 != 0) goto L_0x001d
            com.google.android.material.bottomsheet.BottomSheetBehavior<?> r0 = r6.f22939e
            boolean r0 = r0.r1()
            if (r0 != 0) goto L_0x001d
            r1 = r2
        L_0x001d:
            com.google.android.material.bottomsheet.BottomSheetBehavior<?> r0 = r6.f22939e
            int r0 = r0.getState()
            r3 = 6
            r4 = 3
            r5 = 4
            if (r0 != r5) goto L_0x002b
            if (r1 == 0) goto L_0x0038
            goto L_0x0039
        L_0x002b:
            if (r0 != r4) goto L_0x0032
            if (r1 == 0) goto L_0x0030
            goto L_0x0039
        L_0x0030:
            r3 = r5
            goto L_0x0039
        L_0x0032:
            boolean r0 = r6.f22942h
            if (r0 == 0) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r4 = r5
        L_0x0038:
            r3 = r4
        L_0x0039:
            com.google.android.material.bottomsheet.BottomSheetBehavior<?> r0 = r6.f22939e
            r0.b(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetDragHandleView.j():boolean");
    }

    @Nullable
    private BottomSheetBehavior<?> k() {
        View view = this;
        while (true) {
            view = l(view);
            if (view == null) {
                return null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.e) {
                CoordinatorLayout.c f10 = ((CoordinatorLayout.e) layoutParams).f();
                if (f10 instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) f10;
                }
            }
        }
    }

    @Nullable
    private static View l(View view) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean m(View view, m0.a aVar) {
        return j();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0012  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void n(int r3) {
        /*
            r2 = this;
            r0 = 4
            if (r3 != r0) goto L_0x0007
            r3 = 1
        L_0x0004:
            r2.f22942h = r3
            goto L_0x000c
        L_0x0007:
            r0 = 3
            if (r3 != r0) goto L_0x000c
            r3 = 0
            goto L_0x0004
        L_0x000c:
            androidx.core.view.accessibility.f0$a r3 = androidx.core.view.accessibility.f0.a.f9726j
            boolean r0 = r2.f22942h
            if (r0 == 0) goto L_0x0015
            java.lang.String r0 = r2.f22943i
            goto L_0x0017
        L_0x0015:
            java.lang.String r0 = r2.f22944j
        L_0x0017:
            com.google.android.material.bottomsheet.b r1 = new com.google.android.material.bottomsheet.b
            r1.<init>(r2)
            androidx.core.view.ViewCompat.u1(r2, r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetDragHandleView.n(int):void");
    }

    private void o() {
        int i10 = 1;
        this.f22941g = this.f22940f && this.f22939e != null;
        if (this.f22939e == null) {
            i10 = 2;
        }
        ViewCompat.R1(this, i10);
        setClickable(this.f22941g);
    }

    private void setBottomSheetBehavior(@Nullable BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior<?> bottomSheetBehavior2 = this.f22939e;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.P0(this.f22946l);
            this.f22939e.U0((View) null);
        }
        this.f22939e = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.U0(this);
            n(this.f22939e.getState());
            this.f22939e.d0(this.f22946l);
        }
        o();
    }

    public void onAccessibilityStateChanged(boolean z10) {
        this.f22940f = z10;
        o();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBottomSheetBehavior(k());
        AccessibilityManager accessibilityManager = this.f22938d;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(this.f22938d.isEnabled());
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.f22938d;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior((BottomSheetBehavior<?>) null);
        super.onDetachedFromWindow();
    }
}
