package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class i extends c0 {
    private static TimeInterpolator A = null;

    /* renamed from: z  reason: collision with root package name */
    private static final boolean f13454z = false;

    /* renamed from: o  reason: collision with root package name */
    private ArrayList<RecyclerView.a0> f13455o = new ArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    private ArrayList<RecyclerView.a0> f13456p = new ArrayList<>();

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<j> f13457q = new ArrayList<>();

    /* renamed from: r  reason: collision with root package name */
    private ArrayList<C0128i> f13458r = new ArrayList<>();

    /* renamed from: s  reason: collision with root package name */
    ArrayList<ArrayList<RecyclerView.a0>> f13459s = new ArrayList<>();

    /* renamed from: t  reason: collision with root package name */
    ArrayList<ArrayList<j>> f13460t = new ArrayList<>();

    /* renamed from: u  reason: collision with root package name */
    ArrayList<ArrayList<C0128i>> f13461u = new ArrayList<>();

    /* renamed from: v  reason: collision with root package name */
    ArrayList<RecyclerView.a0> f13462v = new ArrayList<>();

    /* renamed from: w  reason: collision with root package name */
    ArrayList<RecyclerView.a0> f13463w = new ArrayList<>();

    /* renamed from: x  reason: collision with root package name */
    ArrayList<RecyclerView.a0> f13464x = new ArrayList<>();

    /* renamed from: y  reason: collision with root package name */
    ArrayList<RecyclerView.a0> f13465y = new ArrayList<>();

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f13466a;

        a(ArrayList arrayList) {
            this.f13466a = arrayList;
        }

        public void run() {
            Iterator it2 = this.f13466a.iterator();
            while (it2.hasNext()) {
                j jVar = (j) it2.next();
                i.this.b0(jVar.f13500a, jVar.f13501b, jVar.f13502c, jVar.f13503d, jVar.f13504e);
            }
            this.f13466a.clear();
            i.this.f13460t.remove(this.f13466a);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f13468a;

        b(ArrayList arrayList) {
            this.f13468a = arrayList;
        }

        public void run() {
            Iterator it2 = this.f13468a.iterator();
            while (it2.hasNext()) {
                i.this.a0((C0128i) it2.next());
            }
            this.f13468a.clear();
            i.this.f13461u.remove(this.f13468a);
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f13470a;

        c(ArrayList arrayList) {
            this.f13470a = arrayList;
        }

        public void run() {
            Iterator it2 = this.f13470a.iterator();
            while (it2.hasNext()) {
                i.this.Z((RecyclerView.a0) it2.next());
            }
            this.f13470a.clear();
            i.this.f13459s.remove(this.f13470a);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.a0 f13472a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f13473b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f13474c;

        d(RecyclerView.a0 a0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f13472a = a0Var;
            this.f13473b = viewPropertyAnimator;
            this.f13474c = view;
        }

        public void onAnimationEnd(Animator animator) {
            this.f13473b.setListener((Animator.AnimatorListener) null);
            this.f13474c.setAlpha(1.0f);
            i.this.N(this.f13472a);
            i.this.f13464x.remove(this.f13472a);
            i.this.e0();
        }

        public void onAnimationStart(Animator animator) {
            i.this.O(this.f13472a);
        }
    }

    class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.a0 f13476a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f13477b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f13478c;

        e(RecyclerView.a0 a0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f13476a = a0Var;
            this.f13477b = view;
            this.f13478c = viewPropertyAnimator;
        }

        public void onAnimationCancel(Animator animator) {
            this.f13477b.setAlpha(1.0f);
        }

        public void onAnimationEnd(Animator animator) {
            this.f13478c.setListener((Animator.AnimatorListener) null);
            i.this.H(this.f13476a);
            i.this.f13462v.remove(this.f13476a);
            i.this.e0();
        }

        public void onAnimationStart(Animator animator) {
            i.this.I(this.f13476a);
        }
    }

    class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.a0 f13480a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f13481b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f13482c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f13483d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f13484e;

        f(RecyclerView.a0 a0Var, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f13480a = a0Var;
            this.f13481b = i10;
            this.f13482c = view;
            this.f13483d = i11;
            this.f13484e = viewPropertyAnimator;
        }

        public void onAnimationCancel(Animator animator) {
            if (this.f13481b != 0) {
                this.f13482c.setTranslationX(0.0f);
            }
            if (this.f13483d != 0) {
                this.f13482c.setTranslationY(0.0f);
            }
        }

        public void onAnimationEnd(Animator animator) {
            this.f13484e.setListener((Animator.AnimatorListener) null);
            i.this.L(this.f13480a);
            i.this.f13463w.remove(this.f13480a);
            i.this.e0();
        }

        public void onAnimationStart(Animator animator) {
            i.this.M(this.f13480a);
        }
    }

    class g extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ C0128i f13486a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f13487b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f13488c;

        g(C0128i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f13486a = iVar;
            this.f13487b = viewPropertyAnimator;
            this.f13488c = view;
        }

        public void onAnimationEnd(Animator animator) {
            this.f13487b.setListener((Animator.AnimatorListener) null);
            this.f13488c.setAlpha(1.0f);
            this.f13488c.setTranslationX(0.0f);
            this.f13488c.setTranslationY(0.0f);
            i.this.J(this.f13486a.f13494a, true);
            i.this.f13465y.remove(this.f13486a.f13494a);
            i.this.e0();
        }

        public void onAnimationStart(Animator animator) {
            i.this.K(this.f13486a.f13494a, true);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ C0128i f13490a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f13491b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f13492c;

        h(C0128i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f13490a = iVar;
            this.f13491b = viewPropertyAnimator;
            this.f13492c = view;
        }

        public void onAnimationEnd(Animator animator) {
            this.f13491b.setListener((Animator.AnimatorListener) null);
            this.f13492c.setAlpha(1.0f);
            this.f13492c.setTranslationX(0.0f);
            this.f13492c.setTranslationY(0.0f);
            i.this.J(this.f13490a.f13495b, false);
            i.this.f13465y.remove(this.f13490a.f13495b);
            i.this.e0();
        }

        public void onAnimationStart(Animator animator) {
            i.this.K(this.f13490a.f13495b, false);
        }
    }

    /* renamed from: androidx.recyclerview.widget.i$i  reason: collision with other inner class name */
    private static class C0128i {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.a0 f13494a;

        /* renamed from: b  reason: collision with root package name */
        public RecyclerView.a0 f13495b;

        /* renamed from: c  reason: collision with root package name */
        public int f13496c;

        /* renamed from: d  reason: collision with root package name */
        public int f13497d;

        /* renamed from: e  reason: collision with root package name */
        public int f13498e;

        /* renamed from: f  reason: collision with root package name */
        public int f13499f;

        private C0128i(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2) {
            this.f13494a = a0Var;
            this.f13495b = a0Var2;
        }

        C0128i(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, int i10, int i11, int i12, int i13) {
            this(a0Var, a0Var2);
            this.f13496c = i10;
            this.f13497d = i11;
            this.f13498e = i12;
            this.f13499f = i13;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f13494a + ", newHolder=" + this.f13495b + ", fromX=" + this.f13496c + ", fromY=" + this.f13497d + ", toX=" + this.f13498e + ", toY=" + this.f13499f + '}';
        }
    }

    private static class j {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.a0 f13500a;

        /* renamed from: b  reason: collision with root package name */
        public int f13501b;

        /* renamed from: c  reason: collision with root package name */
        public int f13502c;

        /* renamed from: d  reason: collision with root package name */
        public int f13503d;

        /* renamed from: e  reason: collision with root package name */
        public int f13504e;

        j(RecyclerView.a0 a0Var, int i10, int i11, int i12, int i13) {
            this.f13500a = a0Var;
            this.f13501b = i10;
            this.f13502c = i11;
            this.f13503d = i12;
            this.f13504e = i13;
        }
    }

    private void c0(RecyclerView.a0 a0Var) {
        View view = a0Var.f13134a;
        ViewPropertyAnimator animate = view.animate();
        this.f13464x.add(a0Var);
        animate.setDuration(p()).alpha(0.0f).setListener(new d(a0Var, animate, view)).start();
    }

    private void f0(List<C0128i> list, RecyclerView.a0 a0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C0128i iVar = list.get(size);
            if (h0(iVar, a0Var) && iVar.f13494a == null && iVar.f13495b == null) {
                list.remove(iVar);
            }
        }
    }

    private void g0(C0128i iVar) {
        RecyclerView.a0 a0Var = iVar.f13494a;
        if (a0Var != null) {
            h0(iVar, a0Var);
        }
        RecyclerView.a0 a0Var2 = iVar.f13495b;
        if (a0Var2 != null) {
            h0(iVar, a0Var2);
        }
    }

    private boolean h0(C0128i iVar, RecyclerView.a0 a0Var) {
        boolean z10 = false;
        if (iVar.f13495b == a0Var) {
            iVar.f13495b = null;
        } else if (iVar.f13494a != a0Var) {
            return false;
        } else {
            iVar.f13494a = null;
            z10 = true;
        }
        a0Var.f13134a.setAlpha(1.0f);
        a0Var.f13134a.setTranslationX(0.0f);
        a0Var.f13134a.setTranslationY(0.0f);
        J(a0Var, z10);
        return true;
    }

    private void i0(RecyclerView.a0 a0Var) {
        if (A == null) {
            A = new ValueAnimator().getInterpolator();
        }
        a0Var.f13134a.animate().setInterpolator(A);
        k(a0Var);
    }

    public boolean D(RecyclerView.a0 a0Var) {
        i0(a0Var);
        a0Var.f13134a.setAlpha(0.0f);
        this.f13456p.add(a0Var);
        return true;
    }

    public boolean E(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, int i10, int i11, int i12, int i13) {
        if (a0Var == a0Var2) {
            return F(a0Var, i10, i11, i12, i13);
        }
        float translationX = a0Var.f13134a.getTranslationX();
        float translationY = a0Var.f13134a.getTranslationY();
        float alpha = a0Var.f13134a.getAlpha();
        i0(a0Var);
        int i14 = (int) (((float) (i12 - i10)) - translationX);
        int i15 = (int) (((float) (i13 - i11)) - translationY);
        a0Var.f13134a.setTranslationX(translationX);
        a0Var.f13134a.setTranslationY(translationY);
        a0Var.f13134a.setAlpha(alpha);
        if (a0Var2 != null) {
            i0(a0Var2);
            a0Var2.f13134a.setTranslationX((float) (-i14));
            a0Var2.f13134a.setTranslationY((float) (-i15));
            a0Var2.f13134a.setAlpha(0.0f);
        }
        this.f13458r.add(new C0128i(a0Var, a0Var2, i10, i11, i12, i13));
        return true;
    }

    public boolean F(RecyclerView.a0 a0Var, int i10, int i11, int i12, int i13) {
        View view = a0Var.f13134a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) a0Var.f13134a.getTranslationY());
        i0(a0Var);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            L(a0Var);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX((float) (-i14));
        }
        if (i15 != 0) {
            view.setTranslationY((float) (-i15));
        }
        this.f13457q.add(new j(a0Var, translationX, translationY, i12, i13));
        return true;
    }

    public boolean G(RecyclerView.a0 a0Var) {
        i0(a0Var);
        this.f13455o.add(a0Var);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void Z(RecyclerView.a0 a0Var) {
        View view = a0Var.f13134a;
        ViewPropertyAnimator animate = view.animate();
        this.f13462v.add(a0Var);
        animate.alpha(1.0f).setDuration(m()).setListener(new e(a0Var, view, animate)).start();
    }

    /* access modifiers changed from: package-private */
    public void a0(C0128i iVar) {
        RecyclerView.a0 a0Var = iVar.f13494a;
        View view = null;
        View view2 = a0Var == null ? null : a0Var.f13134a;
        RecyclerView.a0 a0Var2 = iVar.f13495b;
        if (a0Var2 != null) {
            view = a0Var2.f13134a;
        }
        if (view2 != null) {
            ViewPropertyAnimator duration = view2.animate().setDuration(n());
            this.f13465y.add(iVar.f13494a);
            duration.translationX((float) (iVar.f13498e - iVar.f13496c));
            duration.translationY((float) (iVar.f13499f - iVar.f13497d));
            duration.alpha(0.0f).setListener(new g(iVar, duration, view2)).start();
        }
        if (view != null) {
            ViewPropertyAnimator animate = view.animate();
            this.f13465y.add(iVar.f13495b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(n()).alpha(1.0f).setListener(new h(iVar, animate, view)).start();
        }
    }

    /* access modifiers changed from: package-private */
    public void b0(RecyclerView.a0 a0Var, int i10, int i11, int i12, int i13) {
        View view = a0Var.f13134a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.f13463w.add(a0Var);
        animate.setDuration(o()).setListener(new f(a0Var, i14, view, i15, animate)).start();
    }

    /* access modifiers changed from: package-private */
    public void d0(List<RecyclerView.a0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f13134a.animate().cancel();
        }
    }

    /* access modifiers changed from: package-private */
    public void e0() {
        if (!q()) {
            j();
        }
    }

    public boolean g(@NonNull RecyclerView.a0 a0Var, @NonNull List<Object> list) {
        return !list.isEmpty() || super.g(a0Var, list);
    }

    public void k(RecyclerView.a0 a0Var) {
        View view = a0Var.f13134a;
        view.animate().cancel();
        int size = this.f13457q.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f13457q.get(size).f13500a == a0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                L(a0Var);
                this.f13457q.remove(size);
            }
        }
        f0(this.f13458r, a0Var);
        if (this.f13455o.remove(a0Var)) {
            view.setAlpha(1.0f);
            N(a0Var);
        }
        if (this.f13456p.remove(a0Var)) {
            view.setAlpha(1.0f);
            H(a0Var);
        }
        for (int size2 = this.f13461u.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = this.f13461u.get(size2);
            f0(arrayList, a0Var);
            if (arrayList.isEmpty()) {
                this.f13461u.remove(size2);
            }
        }
        for (int size3 = this.f13460t.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = this.f13460t.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (((j) arrayList2.get(size4)).f13500a == a0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    L(a0Var);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f13460t.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f13459s.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = this.f13459s.get(size5);
            if (arrayList3.remove(a0Var)) {
                view.setAlpha(1.0f);
                H(a0Var);
                if (arrayList3.isEmpty()) {
                    this.f13459s.remove(size5);
                }
            }
        }
        this.f13464x.remove(a0Var);
        this.f13462v.remove(a0Var);
        this.f13465y.remove(a0Var);
        this.f13463w.remove(a0Var);
        e0();
    }

    public void l() {
        int size = this.f13457q.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f13457q.get(size);
            View view = jVar.f13500a.f13134a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            L(jVar.f13500a);
            this.f13457q.remove(size);
        }
        for (int size2 = this.f13455o.size() - 1; size2 >= 0; size2--) {
            N(this.f13455o.get(size2));
            this.f13455o.remove(size2);
        }
        int size3 = this.f13456p.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.a0 a0Var = this.f13456p.get(size3);
            a0Var.f13134a.setAlpha(1.0f);
            H(a0Var);
            this.f13456p.remove(size3);
        }
        for (int size4 = this.f13458r.size() - 1; size4 >= 0; size4--) {
            g0(this.f13458r.get(size4));
        }
        this.f13458r.clear();
        if (q()) {
            for (int size5 = this.f13460t.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = this.f13460t.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f13500a.f13134a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    L(jVar2.f13500a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f13460t.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f13459s.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = this.f13459s.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.a0 a0Var2 = (RecyclerView.a0) arrayList2.get(size8);
                    a0Var2.f13134a.setAlpha(1.0f);
                    H(a0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f13459s.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f13461u.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = this.f13461u.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    g0((C0128i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f13461u.remove(arrayList3);
                    }
                }
            }
            d0(this.f13464x);
            d0(this.f13463w);
            d0(this.f13462v);
            d0(this.f13465y);
            j();
        }
    }

    public boolean q() {
        return !this.f13456p.isEmpty() || !this.f13458r.isEmpty() || !this.f13457q.isEmpty() || !this.f13455o.isEmpty() || !this.f13463w.isEmpty() || !this.f13464x.isEmpty() || !this.f13462v.isEmpty() || !this.f13465y.isEmpty() || !this.f13460t.isEmpty() || !this.f13459s.isEmpty() || !this.f13461u.isEmpty();
    }

    public void x() {
        boolean z10 = !this.f13455o.isEmpty();
        boolean z11 = !this.f13457q.isEmpty();
        boolean z12 = !this.f13458r.isEmpty();
        boolean z13 = !this.f13456p.isEmpty();
        if (z10 || z11 || z13 || z12) {
            Iterator<RecyclerView.a0> it2 = this.f13455o.iterator();
            while (it2.hasNext()) {
                c0(it2.next());
            }
            this.f13455o.clear();
            if (z11) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.f13457q);
                this.f13460t.add(arrayList);
                this.f13457q.clear();
                a aVar = new a(arrayList);
                if (z10) {
                    ViewCompat.q1(((j) arrayList.get(0)).f13500a.f13134a, aVar, p());
                } else {
                    aVar.run();
                }
            }
            if (z12) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(this.f13458r);
                this.f13461u.add(arrayList2);
                this.f13458r.clear();
                b bVar = new b(arrayList2);
                if (z10) {
                    ViewCompat.q1(((C0128i) arrayList2.get(0)).f13494a.f13134a, bVar, p());
                } else {
                    bVar.run();
                }
            }
            if (z13) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(this.f13456p);
                this.f13459s.add(arrayList3);
                this.f13456p.clear();
                c cVar = new c(arrayList3);
                if (z10 || z11 || z12) {
                    long j10 = 0;
                    long p10 = z10 ? p() : 0;
                    long o10 = z11 ? o() : 0;
                    if (z12) {
                        j10 = n();
                    }
                    ViewCompat.q1(((RecyclerView.a0) arrayList3.get(0)).f13134a, cVar, p10 + Math.max(o10, j10));
                    return;
                }
                cVar.run();
            }
        }
    }
}
