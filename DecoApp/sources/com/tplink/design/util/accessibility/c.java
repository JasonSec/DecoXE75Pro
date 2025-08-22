package com.tplink.design.util.accessibility;

import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.f0;
import androidx.customview.widget.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;

public class c extends a {

    /* renamed from: t  reason: collision with root package name */
    private final View f46975t;

    /* renamed from: u  reason: collision with root package name */
    private final List<i> f46976u = Collections.synchronizedList(new ArrayList());

    /* renamed from: v  reason: collision with root package name */
    private final AtomicInteger f46977v = new AtomicInteger(0);

    /* renamed from: w  reason: collision with root package name */
    private boolean f46978w = false;

    /* renamed from: x  reason: collision with root package name */
    private final AtomicBoolean f46979x = new AtomicBoolean(false);

    /* renamed from: y  reason: collision with root package name */
    private final Lock f46980y = new ReentrantLock();

    /* renamed from: z  reason: collision with root package name */
    private int f46981z = Integer.MIN_VALUE;

    public c(View view) {
        super(view);
        this.f46975t = view;
        E0();
    }

    public c(View view, boolean z10) {
        super(view);
        this.f46975t = view;
        this.f46978w = z10;
        E0();
    }

    private void E0() {
    }

    private void J0() {
        i iVar;
        ArrayList arrayList = new ArrayList(this.f46976u);
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                iVar = null;
                break;
            }
            iVar = (i) arrayList.get(i10);
            if (this.f46981z == iVar.g()) {
                break;
            }
            i10++;
        }
        if (iVar == null && !this.f46976u.isEmpty()) {
            iVar = this.f46976u.get(0);
            this.f46981z = iVar.g();
        }
        int i11 = this.f46981z;
        if (i11 != Integer.MIN_VALUE) {
            Log.e("updateFocusView: ", String.valueOf(i11));
            H0(this.f46975t, iVar, 1);
            c0(this.f46981z);
            G0(this.f46981z);
        }
    }

    public void A0(i iVar) {
        this.f46980y.lock();
        if (!g.m(this.f46976u, iVar)) {
            this.f46976u.add(iVar);
            this.f46979x.set(true);
        }
        this.f46980y.unlock();
    }

    public void B0() {
        this.f46980y.lock();
        this.f46976u.clear();
        this.f46977v.set(0);
        this.f46980y.unlock();
    }

    public i C0(float f10, float f11) {
        ArrayList arrayList = new ArrayList(this.f46976u);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = (i) arrayList.get(i10);
            if (iVar.d().contains((int) f10, (int) f11)) {
                return iVar;
            }
        }
        return null;
    }

    public i D0(int i10) {
        ArrayList arrayList = new ArrayList(this.f46976u);
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = (i) arrayList.get(i11);
            if (iVar.g() == i10) {
                return iVar;
            }
        }
        return null;
    }

    public void F0() {
        if (!this.f46976u.isEmpty() || !this.f46979x.compareAndSet(true, false)) {
            b0();
            J0();
        }
    }

    public void G0(int i10) {
    }

    public void H0(View view, i iVar, int i10) {
        if (g.q(view.getContext())) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(i10);
            obtain.setPackageName(view.getContext().getPackageName());
            obtain.setClassName(iVar.getClass().getName());
            obtain.setSource(view, iVar.g());
            obtain.getText().add(iVar.h());
            view.getParent().requestSendAccessibilityEvent(view, obtain);
        }
    }

    public void I0(i iVar, boolean z10) {
        iVar.k(z10 ? 255 : 127);
    }

    public void K0(List<i> list) {
        B0();
        this.f46980y.lock();
        this.f46976u.addAll(list);
        this.f46979x.set(true);
        this.f46980y.unlock();
    }

    /* access modifiers changed from: protected */
    public int Y(float f10, float f11) {
        i C0 = C0(f10, f11);
        if (C0 == null) {
            return Integer.MIN_VALUE;
        }
        return C0.g();
    }

    /* access modifiers changed from: protected */
    public void Z(List<Integer> list) {
        ArrayList arrayList = new ArrayList(this.f46976u);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.add(Integer.valueOf(((i) arrayList.get(i10)).g()));
        }
    }

    /* access modifiers changed from: protected */
    public boolean j0(int i10, int i11, Bundle bundle) {
        i D0 = D0(i10);
        if (D0 == null) {
            return false;
        }
        if (i11 == 16) {
            if (this.f46978w) {
                I0(D0, D0.c() != 255);
            }
            u0(i10, 1);
            this.f46981z = i10;
            c0(i10);
        } else {
            b bVar = D0.f().get(Integer.valueOf(i11));
            if (!(bVar == null || bVar.e() == null)) {
                bVar.e().a();
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void l0(int i10, @NonNull AccessibilityEvent accessibilityEvent) {
        i D0 = D0(i10);
        if (D0 != null) {
            accessibilityEvent.setContentDescription(D0.h());
            accessibilityEvent.setClassName(D0.e());
        }
    }

    /* access modifiers changed from: protected */
    public void n0(int i10, @NonNull f0 f0Var) {
        int i11;
        i D0 = D0(i10);
        if (D0 == null && (i11 = this.f46981z) != Integer.MIN_VALUE) {
            D0 = D0(i11);
        }
        if (D0 == null && i10 < this.f46976u.size()) {
            D0 = this.f46976u.get(i10);
        }
        boolean z10 = false;
        if (D0 == null && !this.f46976u.isEmpty()) {
            D0 = this.f46976u.get(0);
        }
        if (D0 == null) {
            Log.e("onPopulateNode-NULL", String.valueOf(i10));
            f0Var.d1("");
            f0Var.U0(new Rect());
            f0Var.a(16);
            f0Var.a(1);
            return;
        }
        f0Var.Z0(D0.e());
        f0Var.n1(D0.j());
        f0Var.d1(D0.h());
        f0Var.U0(D0.d());
        f0Var.a(16);
        f0Var.a(32);
        f0Var.a(1);
        if (!D0.f().isEmpty()) {
            for (Integer next : D0.f().keySet()) {
                b bVar = D0.f().get(next);
                if (!(bVar == null || bVar.f() == null || bVar.e() == null)) {
                    f0Var.b2().addAction(new AccessibilityNodeInfo.AccessibilityAction(next.intValue(), bVar.f()));
                }
            }
        }
        f0Var.l1(true);
        if (this.f46978w && D0.i()) {
            f0Var.X0(true);
            if (D0.c() == 255) {
                z10 = true;
            }
            f0Var.Y0(z10);
        }
    }

    public void w0(int i10, @NotNull Rect rect, @NotNull String str) {
        x0(i10, rect, str, (String) null);
    }

    public void x0(int i10, @NotNull Rect rect, @NotNull String str, @Nullable String str2) {
        A0(new i(i10, rect, str, str2));
    }

    public void y0(@NotNull Rect rect, @NotNull String str) {
        z0(rect, str, (String) null);
    }

    public void z0(@NotNull Rect rect, @NotNull String str, @Nullable String str2) {
        this.f46980y.lock();
        i iVar = new i(this.f46977v.getAndIncrement(), rect, str, str2);
        if (g.m(this.f46976u, iVar)) {
            this.f46977v.decrementAndGet();
        } else {
            this.f46976u.add(iVar);
            this.f46979x.set(true);
        }
        this.f46980y.unlock();
    }
}
