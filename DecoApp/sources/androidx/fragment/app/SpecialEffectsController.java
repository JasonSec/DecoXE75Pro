package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.d;
import androidx.core.view.ViewCompat;
import i0.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

abstract class SpecialEffectsController {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroup f11607a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<Operation> f11608b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<Operation> f11609c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    boolean f11610d = false;

    /* renamed from: e  reason: collision with root package name */
    boolean f11611e = false;

    static class Operation {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private State f11612a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private LifecycleImpact f11613b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        private final Fragment f11614c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        private final List<Runnable> f11615d = new ArrayList();
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        private final HashSet<androidx.core.os.d> f11616e = new HashSet<>();

        /* renamed from: f  reason: collision with root package name */
        private boolean f11617f = false;

        /* renamed from: g  reason: collision with root package name */
        private boolean f11618g = false;

        enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            @NonNull
            static State c(int i10) {
                if (i10 == 0) {
                    return VISIBLE;
                }
                if (i10 == 4) {
                    return INVISIBLE;
                }
                if (i10 == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i10);
            }

            @NonNull
            static State e(@NonNull View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : c(view.getVisibility());
            }

            /* access modifiers changed from: package-private */
            public void a(@NonNull View view) {
                int i10;
                int i11 = c.f11624a[ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        if (FragmentManager.W0(2)) {
                            Log.v(FragmentManager.Y, "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                        }
                        i10 = 0;
                    } else if (i11 == 3) {
                        if (FragmentManager.W0(2)) {
                            Log.v(FragmentManager.Y, "SpecialEffectsController: Setting view " + view + " to GONE");
                        }
                        i10 = 8;
                    } else if (i11 == 4) {
                        if (FragmentManager.W0(2)) {
                            Log.v(FragmentManager.Y, "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                        }
                        view.setVisibility(4);
                        return;
                    } else {
                        return;
                    }
                    view.setVisibility(i10);
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    if (FragmentManager.W0(2)) {
                        Log.v(FragmentManager.Y, "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                    }
                    viewGroup.removeView(view);
                }
            }
        }

        class a implements d.b {
            a() {
            }

            public void onCancel() {
                Operation.this.b();
            }
        }

        Operation(@NonNull State state, @NonNull LifecycleImpact lifecycleImpact, @NonNull Fragment fragment, @NonNull androidx.core.os.d dVar) {
            this.f11612a = state;
            this.f11613b = lifecycleImpact;
            this.f11614c = fragment;
            dVar.d(new a());
        }

        /* access modifiers changed from: package-private */
        public final void a(@NonNull Runnable runnable) {
            this.f11615d.add(runnable);
        }

        /* access modifiers changed from: package-private */
        public final void b() {
            if (!h()) {
                this.f11617f = true;
                if (this.f11616e.isEmpty()) {
                    c();
                    return;
                }
                Iterator it2 = new ArrayList(this.f11616e).iterator();
                while (it2.hasNext()) {
                    ((androidx.core.os.d) it2.next()).a();
                }
            }
        }

        @CallSuper
        public void c() {
            if (!this.f11618g) {
                if (FragmentManager.W0(2)) {
                    Log.v(FragmentManager.Y, "SpecialEffectsController: " + this + " has called complete.");
                }
                this.f11618g = true;
                for (Runnable run : this.f11615d) {
                    run.run();
                }
            }
        }

        public final void d(@NonNull androidx.core.os.d dVar) {
            if (this.f11616e.remove(dVar) && this.f11616e.isEmpty()) {
                c();
            }
        }

        @NonNull
        public State e() {
            return this.f11612a;
        }

        @NonNull
        public final Fragment f() {
            return this.f11614c;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public LifecycleImpact g() {
            return this.f11613b;
        }

        /* access modifiers changed from: package-private */
        public final boolean h() {
            return this.f11617f;
        }

        /* access modifiers changed from: package-private */
        public final boolean i() {
            return this.f11618g;
        }

        public final void j(@NonNull androidx.core.os.d dVar) {
            l();
            this.f11616e.add(dVar);
        }

        /* access modifiers changed from: package-private */
        public final void k(@NonNull State state, @NonNull LifecycleImpact lifecycleImpact) {
            LifecycleImpact lifecycleImpact2;
            int i10 = c.f11625b[lifecycleImpact.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    if (FragmentManager.W0(2)) {
                        Log.v(FragmentManager.Y, "SpecialEffectsController: For fragment " + this.f11614c + " mFinalState = " + this.f11612a + " -> REMOVED. mLifecycleImpact  = " + this.f11613b + " to REMOVING.");
                    }
                    this.f11612a = State.REMOVED;
                    lifecycleImpact2 = LifecycleImpact.REMOVING;
                } else if (i10 == 3 && this.f11612a != State.REMOVED) {
                    if (FragmentManager.W0(2)) {
                        Log.v(FragmentManager.Y, "SpecialEffectsController: For fragment " + this.f11614c + " mFinalState = " + this.f11612a + " -> " + state + ". ");
                    }
                    this.f11612a = state;
                    return;
                } else {
                    return;
                }
            } else if (this.f11612a == State.REMOVED) {
                if (FragmentManager.W0(2)) {
                    Log.v(FragmentManager.Y, "SpecialEffectsController: For fragment " + this.f11614c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f11613b + " to ADDING.");
                }
                this.f11612a = State.VISIBLE;
                lifecycleImpact2 = LifecycleImpact.ADDING;
            } else {
                return;
            }
            this.f11613b = lifecycleImpact2;
        }

        /* access modifiers changed from: package-private */
        public void l() {
        }

        @NonNull
        public String toString() {
            return "Operation " + "{" + Integer.toHexString(System.identityHashCode(this)) + "} " + "{" + "mFinalState = " + this.f11612a + "} " + "{" + "mLifecycleImpact = " + this.f11613b + "} " + "{" + "mFragment = " + this.f11614c + "}";
        }
    }

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f11620a;

        a(d dVar) {
            this.f11620a = dVar;
        }

        public void run() {
            if (SpecialEffectsController.this.f11608b.contains(this.f11620a)) {
                this.f11620a.e().a(this.f11620a.f().mView);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f11622a;

        b(d dVar) {
            this.f11622a = dVar;
        }

        public void run() {
            SpecialEffectsController.this.f11608b.remove(this.f11622a);
            SpecialEffectsController.this.f11609c.remove(this.f11622a);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11624a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f11625b;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004d */
        static {
            /*
                androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact[] r0 = androidx.fragment.app.SpecialEffectsController.Operation.LifecycleImpact.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f11625b = r0
                r1 = 1
                androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact r2 = androidx.fragment.app.SpecialEffectsController.Operation.LifecycleImpact.ADDING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f11625b     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact r3 = androidx.fragment.app.SpecialEffectsController.Operation.LifecycleImpact.REMOVING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f11625b     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact r4 = androidx.fragment.app.SpecialEffectsController.Operation.LifecycleImpact.NONE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                androidx.fragment.app.SpecialEffectsController$Operation$State[] r3 = androidx.fragment.app.SpecialEffectsController.Operation.State.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f11624a = r3
                androidx.fragment.app.SpecialEffectsController$Operation$State r4 = androidx.fragment.app.SpecialEffectsController.Operation.State.REMOVED     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r1 = f11624a     // Catch:{ NoSuchFieldError -> 0x0043 }
                androidx.fragment.app.SpecialEffectsController$Operation$State r3 = androidx.fragment.app.SpecialEffectsController.Operation.State.VISIBLE     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = f11624a     // Catch:{ NoSuchFieldError -> 0x004d }
                androidx.fragment.app.SpecialEffectsController$Operation$State r1 = androidx.fragment.app.SpecialEffectsController.Operation.State.GONE     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                int[] r0 = f11624a     // Catch:{ NoSuchFieldError -> 0x0058 }
                androidx.fragment.app.SpecialEffectsController$Operation$State r1 = androidx.fragment.app.SpecialEffectsController.Operation.State.INVISIBLE     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.SpecialEffectsController.c.<clinit>():void");
        }
    }

    private static class d extends Operation {
        @NonNull

        /* renamed from: h  reason: collision with root package name */
        private final c0 f11626h;

        d(@NonNull Operation.State state, @NonNull Operation.LifecycleImpact lifecycleImpact, @NonNull c0 c0Var, @NonNull androidx.core.os.d dVar) {
            super(state, lifecycleImpact, c0Var.k(), dVar);
            this.f11626h = c0Var;
        }

        public void c() {
            super.c();
            this.f11626h.m();
        }

        /* access modifiers changed from: package-private */
        public void l() {
            if (g() == Operation.LifecycleImpact.ADDING) {
                Fragment k10 = this.f11626h.k();
                View findFocus = k10.mView.findFocus();
                if (findFocus != null) {
                    k10.setFocusedView(findFocus);
                    if (FragmentManager.W0(2)) {
                        Log.v(FragmentManager.Y, "requestFocus: Saved focused view " + findFocus + " for Fragment " + k10);
                    }
                }
                View requireView = f().requireView();
                if (requireView.getParent() == null) {
                    this.f11626h.b();
                    requireView.setAlpha(0.0f);
                }
                if (requireView.getAlpha() == 0.0f && requireView.getVisibility() == 0) {
                    requireView.setVisibility(4);
                }
                requireView.setAlpha(k10.getPostOnViewCreatedAlpha());
            } else if (g() == Operation.LifecycleImpact.REMOVING) {
                Fragment k11 = this.f11626h.k();
                View requireView2 = k11.requireView();
                if (FragmentManager.W0(2)) {
                    Log.v(FragmentManager.Y, "Clearing focus " + requireView2.findFocus() + " on view " + requireView2 + " for Fragment " + k11);
                }
                requireView2.clearFocus();
            }
        }
    }

    SpecialEffectsController(@NonNull ViewGroup viewGroup) {
        this.f11607a = viewGroup;
    }

    private void a(@NonNull Operation.State state, @NonNull Operation.LifecycleImpact lifecycleImpact, @NonNull c0 c0Var) {
        synchronized (this.f11608b) {
            androidx.core.os.d dVar = new androidx.core.os.d();
            Operation h10 = h(c0Var.k());
            if (h10 != null) {
                h10.k(state, lifecycleImpact);
                return;
            }
            d dVar2 = new d(state, lifecycleImpact, c0Var, dVar);
            this.f11608b.add(dVar2);
            dVar2.a(new a(dVar2));
            dVar2.a(new b(dVar2));
        }
    }

    @Nullable
    private Operation h(@NonNull Fragment fragment) {
        Iterator<Operation> it2 = this.f11608b.iterator();
        while (it2.hasNext()) {
            Operation next = it2.next();
            if (next.f().equals(fragment) && !next.h()) {
                return next;
            }
        }
        return null;
    }

    @Nullable
    private Operation i(@NonNull Fragment fragment) {
        Iterator<Operation> it2 = this.f11609c.iterator();
        while (it2.hasNext()) {
            Operation next = it2.next();
            if (next.f().equals(fragment) && !next.h()) {
                return next;
            }
        }
        return null;
    }

    @NonNull
    static SpecialEffectsController n(@NonNull ViewGroup viewGroup, @NonNull FragmentManager fragmentManager) {
        return o(viewGroup, fragmentManager.O0());
    }

    @NonNull
    static SpecialEffectsController o(@NonNull ViewGroup viewGroup, @NonNull m0 m0Var) {
        int i10 = a.c.special_effects_controller_view_tag;
        Object tag = viewGroup.getTag(i10);
        if (tag instanceof SpecialEffectsController) {
            return (SpecialEffectsController) tag;
        }
        SpecialEffectsController a10 = m0Var.a(viewGroup);
        viewGroup.setTag(i10, a10);
        return a10;
    }

    private void q() {
        Iterator<Operation> it2 = this.f11608b.iterator();
        while (it2.hasNext()) {
            Operation next = it2.next();
            if (next.g() == Operation.LifecycleImpact.ADDING) {
                next.k(Operation.State.c(next.f().requireView().getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull Operation.State state, @NonNull c0 c0Var) {
        if (FragmentManager.W0(2)) {
            Log.v(FragmentManager.Y, "SpecialEffectsController: Enqueuing add operation for fragment " + c0Var.k());
        }
        a(state, Operation.LifecycleImpact.ADDING, c0Var);
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull c0 c0Var) {
        if (FragmentManager.W0(2)) {
            Log.v(FragmentManager.Y, "SpecialEffectsController: Enqueuing hide operation for fragment " + c0Var.k());
        }
        a(Operation.State.GONE, Operation.LifecycleImpact.NONE, c0Var);
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull c0 c0Var) {
        if (FragmentManager.W0(2)) {
            Log.v(FragmentManager.Y, "SpecialEffectsController: Enqueuing remove operation for fragment " + c0Var.k());
        }
        a(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, c0Var);
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull c0 c0Var) {
        if (FragmentManager.W0(2)) {
            Log.v(FragmentManager.Y, "SpecialEffectsController: Enqueuing show operation for fragment " + c0Var.k());
        }
        a(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, c0Var);
    }

    /* access modifiers changed from: package-private */
    public abstract void f(@NonNull List<Operation> list, boolean z10);

    /* access modifiers changed from: package-private */
    public void g() {
        if (!this.f11611e) {
            if (!ViewCompat.O0(this.f11607a)) {
                j();
                this.f11610d = false;
                return;
            }
            synchronized (this.f11608b) {
                if (!this.f11608b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f11609c);
                    this.f11609c.clear();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Operation operation = (Operation) it2.next();
                        if (FragmentManager.W0(2)) {
                            Log.v(FragmentManager.Y, "SpecialEffectsController: Cancelling operation " + operation);
                        }
                        operation.b();
                        if (!operation.i()) {
                            this.f11609c.add(operation);
                        }
                    }
                    q();
                    ArrayList arrayList2 = new ArrayList(this.f11608b);
                    this.f11608b.clear();
                    this.f11609c.addAll(arrayList2);
                    if (FragmentManager.W0(2)) {
                        Log.v(FragmentManager.Y, "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        ((Operation) it3.next()).l();
                    }
                    f(arrayList2, this.f11610d);
                    this.f11610d = false;
                    if (FragmentManager.W0(2)) {
                        Log.v(FragmentManager.Y, "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void j() {
        String str;
        String str2;
        if (FragmentManager.W0(2)) {
            Log.v(FragmentManager.Y, "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean O0 = ViewCompat.O0(this.f11607a);
        synchronized (this.f11608b) {
            q();
            Iterator<Operation> it2 = this.f11608b.iterator();
            while (it2.hasNext()) {
                it2.next().l();
            }
            Iterator it3 = new ArrayList(this.f11609c).iterator();
            while (it3.hasNext()) {
                Operation operation = (Operation) it3.next();
                if (FragmentManager.W0(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (O0) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f11607a + " is not attached to window. ";
                    }
                    sb2.append(str2);
                    sb2.append("Cancelling running operation ");
                    sb2.append(operation);
                    Log.v(FragmentManager.Y, sb2.toString());
                }
                operation.b();
            }
            Iterator it4 = new ArrayList(this.f11608b).iterator();
            while (it4.hasNext()) {
                Operation operation2 = (Operation) it4.next();
                if (FragmentManager.W0(2)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("SpecialEffectsController: ");
                    if (O0) {
                        str = "";
                    } else {
                        str = "Container " + this.f11607a + " is not attached to window. ";
                    }
                    sb3.append(str);
                    sb3.append("Cancelling pending operation ");
                    sb3.append(operation2);
                    Log.v(FragmentManager.Y, sb3.toString());
                }
                operation2.b();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void k() {
        if (this.f11611e) {
            if (FragmentManager.W0(2)) {
                Log.v(FragmentManager.Y, "SpecialEffectsController: Forcing postponed operations");
            }
            this.f11611e = false;
            g();
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Operation.LifecycleImpact l(@NonNull c0 c0Var) {
        Operation h10 = h(c0Var.k());
        Operation.LifecycleImpact g10 = h10 != null ? h10.g() : null;
        Operation i10 = i(c0Var.k());
        return (i10 == null || !(g10 == null || g10 == Operation.LifecycleImpact.NONE)) ? g10 : i10.g();
    }

    @NonNull
    public ViewGroup m() {
        return this.f11607a;
    }

    /* access modifiers changed from: package-private */
    public void p() {
        synchronized (this.f11608b) {
            q();
            this.f11611e = false;
            int size = this.f11608b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                Operation operation = this.f11608b.get(size);
                Operation.State e10 = Operation.State.e(operation.f().mView);
                Operation.State e11 = operation.e();
                Operation.State state = Operation.State.VISIBLE;
                if (e11 == state && e10 != state) {
                    this.f11611e = operation.f().isPostponed();
                    break;
                }
                size--;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void r(boolean z10) {
        this.f11610d = z10;
    }
}
