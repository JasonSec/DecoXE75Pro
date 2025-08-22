package com.tplink.tpm5.util.talkback;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.f0;
import java.util.ArrayList;
import java.util.List;

public class a extends androidx.customview.widget.a {

    /* renamed from: t  reason: collision with root package name */
    private final List<c> f79586t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f79587u;

    public a(View view) {
        super(view);
        this.f79586t = new ArrayList();
        this.f79587u = false;
    }

    public a(View view, boolean z10) {
        super(view);
        this.f79586t = new ArrayList();
        this.f79587u = z10;
    }

    public void A0(List<c> list) {
        this.f79586t.clear();
        this.f79586t.addAll(list);
    }

    /* access modifiers changed from: protected */
    public int Y(float f10, float f11) {
        c w02 = w0(f10, f11);
        if (w02 == null) {
            return Integer.MIN_VALUE;
        }
        return w02.c();
    }

    /* access modifiers changed from: protected */
    public void Z(List<Integer> list) {
        List<c> list2 = this.f79586t;
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.add(Integer.valueOf(list2.get(i10).c()));
        }
    }

    /* access modifiers changed from: protected */
    public boolean j0(int i10, int i11, Bundle bundle) {
        c x02;
        if (i11 != 16 || (x02 = x0(i10)) == null) {
            return false;
        }
        if (this.f79587u) {
            z0(x02, x02.a() != 255);
        }
        c0(i10);
        u0(i10, 1);
        return false;
    }

    /* access modifiers changed from: protected */
    public void l0(int i10, @NonNull AccessibilityEvent accessibilityEvent) {
        c x02 = x0(i10);
        if (x02 != null) {
            accessibilityEvent.setContentDescription(x02.d());
        }
    }

    /* access modifiers changed from: protected */
    public void n0(int i10, @NonNull f0 f0Var) {
        c x02 = x0(i10);
        if (x02 != null) {
            f0Var.d1(x02.d());
            f0Var.U0(x02.b());
            f0Var.a(16);
            f0Var.a(32);
            boolean z10 = true;
            f0Var.a(1);
            f0Var.l1(true);
            if (this.f79587u) {
                f0Var.X0(true);
                if (x02.a() != 255) {
                    z10 = false;
                }
                f0Var.Y0(z10);
            }
        }
    }

    public c w0(float f10, float f11) {
        List<c> list = this.f79586t;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = list.get(i10);
            if (cVar.b().contains((int) f10, (int) f11)) {
                return cVar;
            }
        }
        return null;
    }

    public c x0(int i10) {
        List<c> list = this.f79586t;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = list.get(i11);
            if (cVar.c() == i10) {
                return cVar;
            }
        }
        return null;
    }

    public void y0(View view, c cVar, int i10) {
        if (b.a(view.getContext())) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(i10);
            obtain.setPackageName(view.getContext().getPackageName());
            obtain.setClassName(cVar.getClass().getName());
            obtain.setSource(view, cVar.c());
            obtain.getText().add(cVar.d());
            view.getParent().requestSendAccessibilityEvent(view, obtain);
        }
    }

    public void z0(c cVar, boolean z10) {
        cVar.e(z10 ? 255 : 127);
    }
}
