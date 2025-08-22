package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.motion.widget.z;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class a0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final MotionLayout f6985a;

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<z> f6986b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private HashSet<View> f6987c;

    /* renamed from: d  reason: collision with root package name */
    private String f6988d = "ViewTransitionController";

    /* renamed from: e  reason: collision with root package name */
    ArrayList<z.b> f6989e;

    /* renamed from: f  reason: collision with root package name */
    ArrayList<z.b> f6990f = new ArrayList<>();

    class a implements f.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z f6991a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f6992b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f6993c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f6994d;

        a(z zVar, int i10, boolean z10, int i11) {
            this.f6991a = zVar;
            this.f6992b = i10;
            this.f6993c = z10;
            this.f6994d = i11;
        }

        public void a(int i10, int i11, int i12) {
            int h10 = this.f6991a.h();
            this.f6991a.r(i11);
            if (this.f6992b == i10 && h10 != i11) {
                if (this.f6993c) {
                    if (this.f6994d == i11) {
                        int childCount = a0.this.f6985a.getChildCount();
                        for (int i13 = 0; i13 < childCount; i13++) {
                            View childAt = a0.this.f6985a.getChildAt(i13);
                            if (this.f6991a.m(childAt)) {
                                int currentState = a0.this.f6985a.getCurrentState();
                                c B0 = a0.this.f6985a.B0(currentState);
                                z zVar = this.f6991a;
                                a0 a0Var = a0.this;
                                zVar.c(a0Var, a0Var.f6985a, currentState, B0, childAt);
                            }
                        }
                    }
                } else if (this.f6994d != i11) {
                    int childCount2 = a0.this.f6985a.getChildCount();
                    for (int i14 = 0; i14 < childCount2; i14++) {
                        View childAt2 = a0.this.f6985a.getChildAt(i14);
                        if (this.f6991a.m(childAt2)) {
                            int currentState2 = a0.this.f6985a.getCurrentState();
                            c B02 = a0.this.f6985a.B0(currentState2);
                            z zVar2 = this.f6991a;
                            a0 a0Var2 = a0.this;
                            zVar2.c(a0Var2, a0Var2.f6985a, currentState2, B02, childAt2);
                        }
                    }
                }
            }
        }
    }

    public a0(MotionLayout motionLayout) {
        this.f6985a = motionLayout;
    }

    private void i(z zVar, boolean z10) {
        ConstraintLayout.getSharedValues().a(zVar.i(), new a(zVar, zVar.i(), z10, zVar.g()));
    }

    private void n(z zVar, View... viewArr) {
        int currentState = this.f6985a.getCurrentState();
        if (zVar.f7384f == 2) {
            zVar.c(this, this.f6985a, currentState, (c) null, viewArr);
        } else if (currentState == -1) {
            String str = this.f6988d;
            Log.w(str, "No support for ViewTransition within transition yet. Currently: " + this.f6985a.toString());
        } else {
            c B0 = this.f6985a.B0(currentState);
            if (B0 != null) {
                zVar.c(this, this.f6985a, currentState, B0, viewArr);
            }
        }
    }

    public void b(z zVar) {
        boolean z10;
        this.f6986b.add(zVar);
        this.f6987c = null;
        if (zVar.j() == 4) {
            z10 = true;
        } else if (zVar.j() == 5) {
            z10 = false;
        } else {
            return;
        }
        i(zVar, z10);
    }

    /* access modifiers changed from: package-private */
    public void c(z.b bVar) {
        if (this.f6989e == null) {
            this.f6989e = new ArrayList<>();
        }
        this.f6989e.add(bVar);
    }

    /* access modifiers changed from: package-private */
    public void d() {
        ArrayList<z.b> arrayList = this.f6989e;
        if (arrayList != null) {
            Iterator<z.b> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
            this.f6989e.removeAll(this.f6990f);
            this.f6990f.clear();
            if (this.f6989e.isEmpty()) {
                this.f6989e = null;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean e(int i10, o oVar) {
        Iterator<z> it2 = this.f6986b.iterator();
        while (it2.hasNext()) {
            z next = it2.next();
            if (next.e() == i10) {
                next.f7385g.a(oVar);
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void f(int i10, boolean z10) {
        Iterator<z> it2 = this.f6986b.iterator();
        while (it2.hasNext()) {
            z next = it2.next();
            if (next.e() == i10) {
                next.o(z10);
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void g() {
        this.f6985a.invalidate();
    }

    /* access modifiers changed from: package-private */
    public boolean h(int i10) {
        Iterator<z> it2 = this.f6986b.iterator();
        while (it2.hasNext()) {
            z next = it2.next();
            if (next.e() == i10) {
                return next.k();
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void j(int i10) {
        z zVar;
        Iterator<z> it2 = this.f6986b.iterator();
        while (true) {
            if (!it2.hasNext()) {
                zVar = null;
                break;
            }
            zVar = it2.next();
            if (zVar.e() == i10) {
                break;
            }
        }
        if (zVar != null) {
            this.f6987c = null;
            this.f6986b.remove(zVar);
        }
    }

    /* access modifiers changed from: package-private */
    public void k(z.b bVar) {
        this.f6990f.add(bVar);
    }

    /* access modifiers changed from: package-private */
    public void l(MotionEvent motionEvent) {
        z zVar;
        int currentState = this.f6985a.getCurrentState();
        if (currentState != -1) {
            if (this.f6987c == null) {
                this.f6987c = new HashSet<>();
                Iterator<z> it2 = this.f6986b.iterator();
                while (it2.hasNext()) {
                    z next = it2.next();
                    int childCount = this.f6985a.getChildCount();
                    for (int i10 = 0; i10 < childCount; i10++) {
                        View childAt = this.f6985a.getChildAt(i10);
                        if (next.m(childAt)) {
                            childAt.getId();
                            this.f6987c.add(childAt);
                        }
                    }
                }
            }
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            Rect rect = new Rect();
            int action = motionEvent.getAction();
            ArrayList<z.b> arrayList = this.f6989e;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<z.b> it3 = this.f6989e.iterator();
                while (it3.hasNext()) {
                    it3.next().d(action, x10, y10);
                }
            }
            if (action == 0 || action == 1) {
                c B0 = this.f6985a.B0(currentState);
                Iterator<z> it4 = this.f6986b.iterator();
                while (it4.hasNext()) {
                    z next2 = it4.next();
                    if (next2.u(action)) {
                        Iterator<View> it5 = this.f6987c.iterator();
                        while (it5.hasNext()) {
                            View next3 = it5.next();
                            if (next2.m(next3)) {
                                next3.getHitRect(rect);
                                if (rect.contains((int) x10, (int) y10)) {
                                    zVar = next2;
                                    next2.c(this, this.f6985a, currentState, B0, next3);
                                } else {
                                    zVar = next2;
                                }
                                next2 = zVar;
                            }
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void m(int i10, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        Iterator<z> it2 = this.f6986b.iterator();
        z zVar = null;
        while (it2.hasNext()) {
            z next = it2.next();
            if (next.e() == i10) {
                for (View view : viewArr) {
                    if (next.d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    n(next, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                zVar = next;
            }
        }
        if (zVar == null) {
            Log.e(this.f6988d, " Could not find ViewTransition");
        }
    }
}
