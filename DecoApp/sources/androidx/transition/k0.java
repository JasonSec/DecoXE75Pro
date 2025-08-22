package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public class k0 {

    /* renamed from: c  reason: collision with root package name */
    private static final String f14654c = "TransitionManager";

    /* renamed from: d  reason: collision with root package name */
    private static Transition f14655d = new c();

    /* renamed from: e  reason: collision with root package name */
    private static ThreadLocal<WeakReference<androidx.collection.a<ViewGroup, ArrayList<Transition>>>> f14656e = new ThreadLocal<>();

    /* renamed from: f  reason: collision with root package name */
    static ArrayList<ViewGroup> f14657f = new ArrayList<>();

    /* renamed from: a  reason: collision with root package name */
    private androidx.collection.a<f0, Transition> f14658a = new androidx.collection.a<>();

    /* renamed from: b  reason: collision with root package name */
    private androidx.collection.a<f0, androidx.collection.a<f0, Transition>> f14659b = new androidx.collection.a<>();

    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        Transition f14660a;

        /* renamed from: b  reason: collision with root package name */
        ViewGroup f14661b;

        /* renamed from: androidx.transition.k0$a$a  reason: collision with other inner class name */
        class C0142a extends j0 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ androidx.collection.a f14662a;

            C0142a(androidx.collection.a aVar) {
                this.f14662a = aVar;
            }

            public void d(@NonNull Transition transition) {
                ((ArrayList) this.f14662a.get(a.this.f14661b)).remove(transition);
                transition.l0(this);
            }
        }

        a(Transition transition, ViewGroup viewGroup) {
            this.f14660a = transition;
            this.f14661b = viewGroup;
        }

        private void a() {
            this.f14661b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f14661b.removeOnAttachStateChangeListener(this);
        }

        public boolean onPreDraw() {
            a();
            if (!k0.f14657f.remove(this.f14661b)) {
                return true;
            }
            androidx.collection.a<ViewGroup, ArrayList<Transition>> e10 = k0.e();
            ArrayList arrayList = e10.get(this.f14661b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e10.put(this.f14661b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f14660a);
            this.f14660a.a(new C0142a(e10));
            this.f14660a.p(this.f14661b, false);
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((Transition) it2.next()).q0(this.f14661b);
                }
            }
            this.f14660a.k0(this.f14661b);
            return true;
        }

        public void onViewAttachedToWindow(View view) {
        }

        public void onViewDetachedFromWindow(View view) {
            a();
            k0.f14657f.remove(this.f14661b);
            ArrayList arrayList = k0.e().get(this.f14661b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Transition) it2.next()).q0(this.f14661b);
                }
            }
            this.f14660a.q(true);
        }
    }

    public static void a(@NonNull ViewGroup viewGroup) {
        b(viewGroup, (Transition) null);
    }

    public static void b(@NonNull ViewGroup viewGroup, @Nullable Transition transition) {
        if (!f14657f.contains(viewGroup) && ViewCompat.U0(viewGroup)) {
            f14657f.add(viewGroup);
            if (transition == null) {
                transition = f14655d;
            }
            Transition r10 = transition.clone();
            j(viewGroup, r10);
            f0.g(viewGroup, (f0) null);
            i(viewGroup, r10);
        }
    }

    private static void c(f0 f0Var, Transition transition) {
        ViewGroup e10 = f0Var.e();
        if (!f14657f.contains(e10)) {
            f0 c10 = f0.c(e10);
            if (transition == null) {
                if (c10 != null) {
                    c10.b();
                }
                f0Var.a();
                return;
            }
            f14657f.add(e10);
            Transition r10 = transition.clone();
            if (c10 != null && c10.f()) {
                r10.t0(true);
            }
            j(e10, r10);
            f0Var.a();
            i(e10, r10);
        }
    }

    public static void d(ViewGroup viewGroup) {
        f14657f.remove(viewGroup);
        ArrayList arrayList = e().get(viewGroup);
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((Transition) arrayList2.get(size)).G(viewGroup);
            }
        }
    }

    static androidx.collection.a<ViewGroup, ArrayList<Transition>> e() {
        androidx.collection.a<ViewGroup, ArrayList<Transition>> aVar;
        WeakReference weakReference = f14656e.get();
        if (weakReference != null && (aVar = (androidx.collection.a) weakReference.get()) != null) {
            return aVar;
        }
        androidx.collection.a<ViewGroup, ArrayList<Transition>> aVar2 = new androidx.collection.a<>();
        f14656e.set(new WeakReference(aVar2));
        return aVar2;
    }

    private Transition f(f0 f0Var) {
        f0 c10;
        androidx.collection.a aVar;
        Transition transition;
        ViewGroup e10 = f0Var.e();
        if (e10 != null && (c10 = f0.c(e10)) != null && (aVar = this.f14659b.get(f0Var)) != null && (transition = (Transition) aVar.get(c10)) != null) {
            return transition;
        }
        Transition transition2 = this.f14658a.get(f0Var);
        return transition2 != null ? transition2 : f14655d;
    }

    public static void g(@NonNull f0 f0Var) {
        c(f0Var, f14655d);
    }

    public static void h(@NonNull f0 f0Var, @Nullable Transition transition) {
        c(f0Var, transition);
    }

    private static void i(ViewGroup viewGroup, Transition transition) {
        if (transition != null && viewGroup != null) {
            a aVar = new a(transition, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    private static void j(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = e().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Transition) it2.next()).j0(viewGroup);
            }
        }
        if (transition != null) {
            transition.p(viewGroup, true);
        }
        f0 c10 = f0.c(viewGroup);
        if (c10 != null) {
            c10.b();
        }
    }

    public void k(@NonNull f0 f0Var, @NonNull f0 f0Var2, @Nullable Transition transition) {
        androidx.collection.a aVar = this.f14659b.get(f0Var2);
        if (aVar == null) {
            aVar = new androidx.collection.a();
            this.f14659b.put(f0Var2, aVar);
        }
        aVar.put(f0Var, transition);
    }

    public void l(@NonNull f0 f0Var, @Nullable Transition transition) {
        this.f14658a.put(f0Var, transition);
    }

    public void m(@NonNull f0 f0Var) {
        c(f0Var, f(f0Var));
    }
}
