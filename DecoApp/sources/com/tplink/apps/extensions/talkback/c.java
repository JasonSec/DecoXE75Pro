package com.tplink.apps.extensions.talkback;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.app.NotificationCompat;
import androidx.customview.widget.a;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010*\u001a\u00020\u001b¢\u0006\u0004\b+\u0010,B\u0019\b\u0016\u0012\u0006\u0010*\u001a\u00020\u001b\u0012\u0006\u0010-\u001a\u00020\u0019¢\u0006\u0004\b+\u0010.J\u0016\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014J\u0016\u0010\u000e\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0014J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014J\"\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u001e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\nJ\u0016\u0010!\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0019J\u0018\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u0010\u0010$\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020\nR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010\u000e¨\u0006/"}, d2 = {"Lcom/tplink/apps/extensions/talkback/c;", "Landroidx/customview/widget/a;", "", "Lcom/tplink/apps/extensions/talkback/f;", "children", "Lkotlin/d1;", "A0", "", "x", "y", "", "Y", "", "virtualViewIds", "Z", "virtualViewId", "Landroid/view/accessibility/AccessibilityEvent;", "event", "l0", "Landroidx/core/view/accessibility/f0;", "node", "n0", "action", "Landroid/os/Bundle;", "arguments", "", "j0", "Landroid/view/View;", "viewParent", "virtualView", "eventType", "y0", "selected", "z0", "w0", "id", "x0", "t", "Ljava/util/List;", "mChildren", "u", "isCheckEvent", "host", "<init>", "(Landroid/view/View;)V", "checkEvent", "(Landroid/view/View;Z)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public class c extends a {
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final List<f> f29809t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    private boolean f29810u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull View view) {
        super(view);
        f0.p(view, "host");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull View view, boolean z10) {
        super(view);
        f0.p(view, "host");
        this.f29810u = z10;
    }

    public final void A0(@Nullable List<f> list) {
        this.f29809t.clear();
        List<f> list2 = this.f29809t;
        f0.m(list);
        list2.addAll(list);
    }

    /* access modifiers changed from: protected */
    public int Y(float f10, float f11) {
        f w02 = w0(f10, f11);
        if (w02 == null) {
            return Integer.MIN_VALUE;
        }
        return w02.i();
    }

    /* access modifiers changed from: protected */
    public void Z(@NotNull List<Integer> list) {
        f0.p(list, "virtualViewIds");
        List<f> list2 = this.f29809t;
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.add(Integer.valueOf(list2.get(i10).i()));
        }
    }

    /* access modifiers changed from: protected */
    public boolean j0(int i10, int i11, @Nullable Bundle bundle) {
        b bVar;
        a e10;
        f x02 = x0(i10);
        if (x02 == null) {
            return false;
        }
        if (i11 == 16) {
            if (this.f29810u && x02.e()) {
                z0(x02, x02.c() != 255);
            }
            c0(i10);
            u0(i10, 1);
        } else {
            if (!(!x02.g().containsKey(Integer.valueOf(i11)) || (bVar = x02.g().get(Integer.valueOf(i11))) == null || (e10 = bVar.e()) == null)) {
                e10.a();
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void l0(int i10, @NotNull AccessibilityEvent accessibilityEvent) {
        f0.p(accessibilityEvent, NotificationCompat.f8192u0);
        f x02 = x0(i10);
        if (x02 != null) {
            accessibilityEvent.setContentDescription(x02.k());
        }
    }

    /* access modifiers changed from: protected */
    public void n0(int i10, @NotNull androidx.core.view.accessibility.f0 f0Var) {
        f0.p(f0Var, "node");
        f x02 = x0(i10);
        if (x02 == null) {
            f0Var.d1("");
            f0Var.U0(new Rect());
            return;
        }
        f0Var.d1(x02.k());
        f0Var.U0(x02.d());
        f0Var.n1(x02.h());
        for (Integer intValue : x02.j()) {
            f0Var.a(intValue.intValue());
        }
        boolean z10 = true;
        f0Var.l1(true);
        if (this.f29810u && x02.e()) {
            f0Var.X0(true);
            if (x02.c() != 255) {
                z10 = false;
            }
            f0Var.Y0(z10);
        }
        if (x02.f() != null) {
            f0Var.Z0(x02.f());
        }
        if (!x02.g().isEmpty()) {
            TreeMap<Integer, b> g10 = x02.g();
            for (Integer next : g10.keySet()) {
                if (g10.get(next) != null) {
                    b bVar = g10.get(next);
                    String str = null;
                    if ((bVar != null ? bVar.f() : null) != null) {
                        b bVar2 = g10.get(next);
                        if ((bVar2 != null ? bVar2.e() : null) != null) {
                            AccessibilityNodeInfo b22 = f0Var.b2();
                            f0.o(next, "actionID");
                            int intValue2 = next.intValue();
                            b bVar3 = g10.get(next);
                            if (bVar3 != null) {
                                str = bVar3.f();
                            }
                            b22.addAction(new AccessibilityNodeInfo.AccessibilityAction(intValue2, str));
                        }
                    }
                }
            }
        }
    }

    @Nullable
    public final f w0(float f10, float f11) {
        List<f> list = this.f29809t;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            f fVar = list.get(i10);
            if (fVar.d().contains((int) f10, (int) f11)) {
                return fVar;
            }
        }
        return null;
    }

    @Nullable
    public final f x0(int i10) {
        List<f> list = this.f29809t;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = list.get(i11);
            if (fVar.i() == i10) {
                return fVar;
            }
        }
        return null;
    }

    public final void y0(@NotNull View view, @NotNull f fVar, int i10) {
        f0.p(view, "viewParent");
        f0.p(fVar, "virtualView");
        Context context = view.getContext();
        f0.o(context, "viewParent.context");
        if (e.c(context)) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(i10);
            obtain.setPackageName(view.getContext().getPackageName());
            obtain.setClassName(fVar.getClass().getName());
            obtain.setSource(view, fVar.i());
            obtain.getText().add(fVar.k());
            view.getParent().requestSendAccessibilityEvent(view, obtain);
        }
    }

    public final void z0(@NotNull f fVar, boolean z10) {
        f0.p(fVar, "virtualView");
        fVar.l(z10 ? 255 : 127);
    }
}
