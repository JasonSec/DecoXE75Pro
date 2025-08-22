package com.tplink.apps.design.view.flow;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.d;
import java.util.List;
import rd.b;

public abstract class a<T, R extends d> implements b<T, R> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f29617a = "a";

    private c<T, R> j(c<T, R> cVar, R r10) {
        return new c.b(cVar).d(r10).c();
    }

    public R a() {
        List b10 = b();
        if (b10 == null || b10.isEmpty()) {
            return null;
        }
        return (d) b10.get(0);
    }

    public c<T, R> c(Activity activity, c<T, R> cVar, FlowControlState flowControlState) {
        return e(activity, j(cVar, h(cVar)), flowControlState);
    }

    public c<T, R> d(Activity activity, c<T, R> cVar, FlowControlState flowControlState) {
        return e(activity, j(cVar, g(cVar)), flowControlState);
    }

    public c<T, R> e(Activity activity, c<T, R> cVar, FlowControlState flowControlState) {
        R a10 = cVar.a();
        if (a10 == null) {
            return cVar;
        }
        boolean i10 = i(activity, cVar, a10, flowControlState);
        while (!i10) {
            String str = f29617a;
            td.a.B(str, "Could not launch Activity corresponding to step: " + a10.getStepTag() + ", try next step");
            R g10 = g(cVar);
            cVar = j(cVar, g10);
            if (g10 == null) {
                return cVar;
            }
            i10 = i(activity, cVar, g10, flowControlState);
        }
        return cVar;
    }

    public boolean f(c<T, R> cVar) {
        return false;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public R g(c<T, R> cVar) {
        int i10;
        List b10 = b();
        td.a.f("Flow test getNextStep  flowOrder = " + b.a().z(b10));
        R a10 = cVar.a();
        if (a10 != null) {
            td.a.f("Flow test getNextStep  CurrentStep = " + a10.getStepTag());
        }
        int indexOf = b10.indexOf(a10);
        if (indexOf < 0 || (i10 = indexOf + 1) >= b10.size()) {
            return null;
        }
        td.a.f("Flow test getNextStep  flowOrder.size() = " + b10.size());
        td.a.f("Flow test getNextStep  nextStepIndex = " + i10);
        return (d) b10.get(i10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public R h(c<T, R> cVar) {
        int i10;
        List b10 = b();
        int indexOf = b10.indexOf(cVar.a());
        if (indexOf > 0 && indexOf - 1 < b10.size()) {
            return (d) b10.get(i10);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public boolean i(Activity activity, c<T, R> cVar, R r10, FlowControlState flowControlState) {
        String str = f29617a;
        td.a.B(str, "Could not handle flow step - " + r10.getStepTag());
        return false;
    }
}
