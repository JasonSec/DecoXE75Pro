package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j0;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"RestrictedApi"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class p extends j0 {

    class a extends Transition.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f14700a;

        a(Rect rect) {
            this.f14700a = rect;
        }

        public Rect a(@NonNull Transition transition) {
            return this.f14700a;
        }
    }

    class b implements Transition.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f14702a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f14703b;

        b(View view, ArrayList arrayList) {
            this.f14702a = view;
            this.f14703b = arrayList;
        }

        public void a(@NonNull Transition transition) {
        }

        public void b(@NonNull Transition transition) {
            transition.l0(this);
            transition.a(this);
        }

        public void c(@NonNull Transition transition) {
        }

        public void d(@NonNull Transition transition) {
            transition.l0(this);
            this.f14702a.setVisibility(8);
            int size = this.f14703b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f14703b.get(i10)).setVisibility(0);
            }
        }

        public void e(@NonNull Transition transition) {
        }
    }

    class c extends j0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f14705a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f14706b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f14707c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ArrayList f14708d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Object f14709e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ArrayList f14710f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f14705a = obj;
            this.f14706b = arrayList;
            this.f14707c = obj2;
            this.f14708d = arrayList2;
            this.f14709e = obj3;
            this.f14710f = arrayList3;
        }

        public void b(@NonNull Transition transition) {
            Object obj = this.f14705a;
            if (obj != null) {
                p.this.n(obj, this.f14706b, (ArrayList<View>) null);
            }
            Object obj2 = this.f14707c;
            if (obj2 != null) {
                p.this.n(obj2, this.f14708d, (ArrayList<View>) null);
            }
            Object obj3 = this.f14709e;
            if (obj3 != null) {
                p.this.n(obj3, this.f14710f, (ArrayList<View>) null);
            }
        }

        public void d(@NonNull Transition transition) {
            transition.l0(this);
        }
    }

    class d implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Transition f14712a;

        d(Transition transition) {
            this.f14712a = transition;
        }

        public void onCancel() {
            this.f14712a.cancel();
        }
    }

    class e implements Transition.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f14714a;

        e(Runnable runnable) {
            this.f14714a = runnable;
        }

        public void a(@NonNull Transition transition) {
        }

        public void b(@NonNull Transition transition) {
        }

        public void c(@NonNull Transition transition) {
        }

        public void d(@NonNull Transition transition) {
            this.f14714a.run();
        }

        public void e(@NonNull Transition transition) {
        }
    }

    class f extends Transition.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f14716a;

        f(Rect rect) {
            this.f14716a = rect;
        }

        public Rect a(@NonNull Transition transition) {
            Rect rect = this.f14716a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f14716a;
        }
    }

    private static boolean x(Transition transition) {
        return !j0.i(transition.R()) || !j0.i(transition.S()) || !j0.i(transition.T());
    }

    public void a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).d(view);
        }
    }

    public void b(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i10 = 0;
            if (transition instanceof m0) {
                m0 m0Var = (m0) transition;
                int N0 = m0Var.N0();
                while (i10 < N0) {
                    b(m0Var.M0(i10), arrayList);
                    i10++;
                }
            } else if (!x(transition) && j0.i(transition.U())) {
                int size = arrayList.size();
                while (i10 < size) {
                    transition.d(arrayList.get(i10));
                    i10++;
                }
            }
        }
    }

    public void c(ViewGroup viewGroup, Object obj) {
        k0.b(viewGroup, (Transition) obj);
    }

    public boolean e(Object obj) {
        return obj instanceof Transition;
    }

    public Object f(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    public Object j(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new m0().J0(transition).J0(transition2).W0(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        m0 m0Var = new m0();
        if (transition != null) {
            m0Var.J0(transition);
        }
        m0Var.J0(transition3);
        return m0Var;
    }

    public Object k(Object obj, Object obj2, Object obj3) {
        m0 m0Var = new m0();
        if (obj != null) {
            m0Var.J0((Transition) obj);
        }
        if (obj2 != null) {
            m0Var.J0((Transition) obj2);
        }
        if (obj3 != null) {
            m0Var.J0((Transition) obj3);
        }
        return m0Var;
    }

    public void m(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).n0(view);
        }
    }

    public void n(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i10 = 0;
        if (transition instanceof m0) {
            m0 m0Var = (m0) transition;
            int N0 = m0Var.N0();
            while (i10 < N0) {
                n(m0Var.M0(i10), arrayList, arrayList2);
                i10++;
            }
        } else if (!x(transition)) {
            List<View> U = transition.U();
            if (U.size() == arrayList.size() && U.containsAll(arrayList)) {
                int size = arrayList2 == null ? 0 : arrayList2.size();
                while (i10 < size) {
                    transition.d(arrayList2.get(i10));
                    i10++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    transition.n0(arrayList.get(size2));
                }
            }
        }
    }

    public void o(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).a(new b(view, arrayList));
    }

    public void p(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    public void q(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).v0(new f(rect));
        }
    }

    public void r(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((Transition) obj).v0(new a(rect));
        }
    }

    public void s(@NonNull Fragment fragment, @NonNull Object obj, @NonNull androidx.core.os.d dVar, @NonNull Runnable runnable) {
        Transition transition = (Transition) obj;
        dVar.d(new d(transition));
        transition.a(new e(runnable));
    }

    public void u(Object obj, View view, ArrayList<View> arrayList) {
        m0 m0Var = (m0) obj;
        List<View> U = m0Var.U();
        U.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            j0.d(U, arrayList.get(i10));
        }
        U.add(view);
        arrayList.add(view);
        b(m0Var, arrayList);
    }

    public void v(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        m0 m0Var = (m0) obj;
        if (m0Var != null) {
            m0Var.U().clear();
            m0Var.U().addAll(arrayList2);
            n(m0Var, arrayList, arrayList2);
        }
    }

    public Object w(Object obj) {
        if (obj == null) {
            return null;
        }
        m0 m0Var = new m0();
        m0Var.J0((Transition) obj);
        return m0Var;
    }
}
