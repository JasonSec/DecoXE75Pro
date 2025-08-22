package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.z4;
import androidx.core.os.d;
import androidx.core.util.r;
import androidx.core.view.ViewCompat;
import androidx.core.view.l3;
import androidx.core.view.r1;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

class b extends SpecialEffectsController {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11627a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                androidx.fragment.app.SpecialEffectsController$Operation$State[] r0 = androidx.fragment.app.SpecialEffectsController.Operation.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f11627a = r0
                androidx.fragment.app.SpecialEffectsController$Operation$State r1 = androidx.fragment.app.SpecialEffectsController.Operation.State.GONE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f11627a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.fragment.app.SpecialEffectsController$Operation$State r1 = androidx.fragment.app.SpecialEffectsController.Operation.State.INVISIBLE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f11627a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.fragment.app.SpecialEffectsController$Operation$State r1 = androidx.fragment.app.SpecialEffectsController.Operation.State.REMOVED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f11627a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.fragment.app.SpecialEffectsController$Operation$State r1 = androidx.fragment.app.SpecialEffectsController.Operation.State.VISIBLE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.b.a.<clinit>():void");
        }
    }

    /* renamed from: androidx.fragment.app.b$b  reason: collision with other inner class name */
    class C0100b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f11628a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f11629b;

        C0100b(List list, SpecialEffectsController.Operation operation) {
            this.f11628a = list;
            this.f11629b = operation;
        }

        public void run() {
            if (this.f11628a.contains(this.f11629b)) {
                this.f11628a.remove(this.f11629b);
                b.this.s(this.f11629b);
            }
        }
    }

    class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f11631a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f11632b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f11633c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f11634d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ k f11635e;

        c(ViewGroup viewGroup, View view, boolean z10, SpecialEffectsController.Operation operation, k kVar) {
            this.f11631a = viewGroup;
            this.f11632b = view;
            this.f11633c = z10;
            this.f11634d = operation;
            this.f11635e = kVar;
        }

        public void onAnimationEnd(Animator animator) {
            this.f11631a.endViewTransition(this.f11632b);
            if (this.f11633c) {
                this.f11634d.e().a(this.f11632b);
            }
            this.f11635e.a();
            if (FragmentManager.W0(2)) {
                Log.v(FragmentManager.Y, "Animator from operation " + this.f11634d + " has ended.");
            }
        }
    }

    class d implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Animator f11637a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f11638b;

        d(Animator animator, SpecialEffectsController.Operation operation) {
            this.f11637a = animator;
            this.f11638b = operation;
        }

        public void onCancel() {
            this.f11637a.end();
            if (FragmentManager.W0(2)) {
                Log.v(FragmentManager.Y, "Animator from operation " + this.f11638b + " has been canceled.");
            }
        }
    }

    class e implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f11640a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f11641b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f11642c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ k f11643d;

        class a implements Runnable {
            a() {
            }

            public void run() {
                e eVar = e.this;
                eVar.f11641b.endViewTransition(eVar.f11642c);
                e.this.f11643d.a();
            }
        }

        e(SpecialEffectsController.Operation operation, ViewGroup viewGroup, View view, k kVar) {
            this.f11640a = operation;
            this.f11641b = viewGroup;
            this.f11642c = view;
            this.f11643d = kVar;
        }

        public void onAnimationEnd(Animation animation) {
            this.f11641b.post(new a());
            if (FragmentManager.W0(2)) {
                Log.v(FragmentManager.Y, "Animation from operation " + this.f11640a + " has ended.");
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
            if (FragmentManager.W0(2)) {
                Log.v(FragmentManager.Y, "Animation from operation " + this.f11640a + " has reached onAnimationStart.");
            }
        }
    }

    class f implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f11646a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f11647b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f11648c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f11649d;

        f(View view, ViewGroup viewGroup, k kVar, SpecialEffectsController.Operation operation) {
            this.f11646a = view;
            this.f11647b = viewGroup;
            this.f11648c = kVar;
            this.f11649d = operation;
        }

        public void onCancel() {
            this.f11646a.clearAnimation();
            this.f11647b.endViewTransition(this.f11646a);
            this.f11648c.a();
            if (FragmentManager.W0(2)) {
                Log.v(FragmentManager.Y, "Animation from operation " + this.f11649d + " has been cancelled.");
            }
        }
    }

    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f11651a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f11652b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f11653c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ androidx.collection.a f11654d;

        g(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z10, androidx.collection.a aVar) {
            this.f11651a = operation;
            this.f11652b = operation2;
            this.f11653c = z10;
            this.f11654d = aVar;
        }

        public void run() {
            h0.a(this.f11651a.f(), this.f11652b.f(), this.f11653c, this.f11654d, false);
        }
    }

    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j0 f11656a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f11657b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Rect f11658c;

        h(j0 j0Var, View view, Rect rect) {
            this.f11656a = j0Var;
            this.f11657b = view;
            this.f11658c = rect;
        }

        public void run() {
            this.f11656a.h(this.f11657b, this.f11658c);
        }
    }

    class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f11660a;

        i(ArrayList arrayList) {
            this.f11660a = arrayList;
        }

        public void run() {
            h0.e(this.f11660a, 4);
        }
    }

    class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f11662a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f11663b;

        j(m mVar, SpecialEffectsController.Operation operation) {
            this.f11662a = mVar;
            this.f11663b = operation;
        }

        public void run() {
            this.f11662a.a();
            if (FragmentManager.W0(2)) {
                Log.v(FragmentManager.Y, "Transition for operation " + this.f11663b + "has completed");
            }
        }
    }

    private static class k extends l {

        /* renamed from: c  reason: collision with root package name */
        private boolean f11665c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f11666d = false;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private g.a f11667e;

        k(@NonNull SpecialEffectsController.Operation operation, @NonNull androidx.core.os.d dVar, boolean z10) {
            super(operation, dVar);
            this.f11665c = z10;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public g.a e(@NonNull Context context) {
            if (this.f11666d) {
                return this.f11667e;
            }
            g.a b10 = g.b(context, b().f(), b().e() == SpecialEffectsController.Operation.State.VISIBLE, this.f11665c);
            this.f11667e = b10;
            this.f11666d = true;
            return b10;
        }
    }

    private static class l {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final SpecialEffectsController.Operation f11668a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.os.d f11669b;

        l(@NonNull SpecialEffectsController.Operation operation, @NonNull androidx.core.os.d dVar) {
            this.f11668a = operation;
            this.f11669b = dVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f11668a.d(this.f11669b);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public SpecialEffectsController.Operation b() {
            return this.f11668a;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public androidx.core.os.d c() {
            return this.f11669b;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0014, code lost:
            r2 = androidx.fragment.app.SpecialEffectsController.Operation.State.VISIBLE;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean d() {
            /*
                r3 = this;
                androidx.fragment.app.SpecialEffectsController$Operation r0 = r3.f11668a
                androidx.fragment.app.Fragment r0 = r0.f()
                android.view.View r0 = r0.mView
                androidx.fragment.app.SpecialEffectsController$Operation$State r0 = androidx.fragment.app.SpecialEffectsController.Operation.State.e(r0)
                androidx.fragment.app.SpecialEffectsController$Operation r1 = r3.f11668a
                androidx.fragment.app.SpecialEffectsController$Operation$State r1 = r1.e()
                if (r0 == r1) goto L_0x001d
                androidx.fragment.app.SpecialEffectsController$Operation$State r2 = androidx.fragment.app.SpecialEffectsController.Operation.State.VISIBLE
                if (r0 == r2) goto L_0x001b
                if (r1 == r2) goto L_0x001b
                goto L_0x001d
            L_0x001b:
                r0 = 0
                goto L_0x001e
            L_0x001d:
                r0 = 1
            L_0x001e:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.b.l.d():boolean");
        }
    }

    private static class m extends l {
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Object f11670c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f11671d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final Object f11672e;

        m(@NonNull SpecialEffectsController.Operation operation, @NonNull androidx.core.os.d dVar, boolean z10, boolean z11) {
            super(operation, dVar);
            boolean z12;
            Object obj;
            if (operation.e() == SpecialEffectsController.Operation.State.VISIBLE) {
                Fragment f10 = operation.f();
                this.f11670c = z10 ? f10.getReenterTransition() : f10.getEnterTransition();
                Fragment f11 = operation.f();
                z12 = z10 ? f11.getAllowReturnTransitionOverlap() : f11.getAllowEnterTransitionOverlap();
            } else {
                Fragment f12 = operation.f();
                this.f11670c = z10 ? f12.getReturnTransition() : f12.getExitTransition();
                z12 = true;
            }
            this.f11671d = z12;
            if (z11) {
                Fragment f13 = operation.f();
                obj = z10 ? f13.getSharedElementReturnTransition() : f13.getSharedElementEnterTransition();
            } else {
                obj = null;
            }
            this.f11672e = obj;
        }

        @Nullable
        private j0 f(Object obj) {
            if (obj == null) {
                return null;
            }
            j0 j0Var = h0.f11749a;
            if (j0Var != null && j0Var.e(obj)) {
                return j0Var;
            }
            j0 j0Var2 = h0.f11750b;
            if (j0Var2 != null && j0Var2.e(obj)) {
                return j0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public j0 e() {
            j0 f10 = f(this.f11670c);
            j0 f11 = f(this.f11672e);
            if (f10 == null || f11 == null || f10 == f11) {
                return f10 != null ? f10 : f11;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.f11670c + " which uses a different Transition  type than its shared element transition " + this.f11672e);
        }

        @Nullable
        public Object g() {
            return this.f11672e;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public Object h() {
            return this.f11670c;
        }

        public boolean i() {
            return this.f11672e != null;
        }

        /* access modifiers changed from: package-private */
        public boolean j() {
            return this.f11671d;
        }
    }

    b(@NonNull ViewGroup viewGroup) {
        super(viewGroup);
    }

    private void w(@NonNull List<k> list, @NonNull List<SpecialEffectsController.Operation> list2, boolean z10, @NonNull Map<SpecialEffectsController.Operation, Boolean> map) {
        int i10;
        Context context;
        boolean z11;
        View view;
        int i11;
        StringBuilder sb2;
        String str;
        g.a e10;
        SpecialEffectsController.Operation operation;
        ViewGroup m10 = m();
        Context context2 = m10.getContext();
        ArrayList arrayList = new ArrayList();
        Iterator<k> it2 = list.iterator();
        boolean z12 = false;
        while (true) {
            i10 = 2;
            if (!it2.hasNext()) {
                break;
            }
            k next = it2.next();
            if (!next.d() && (e10 = next.e(context2)) != null) {
                Animator animator = e10.f11743b;
                if (animator == null) {
                    arrayList.add(next);
                } else {
                    SpecialEffectsController.Operation b10 = next.b();
                    Fragment f10 = b10.f();
                    if (Boolean.TRUE.equals(map.get(b10))) {
                        if (FragmentManager.W0(2)) {
                            Log.v(FragmentManager.Y, "Ignoring Animator set on " + f10 + " as this Fragment was involved in a Transition.");
                        }
                        next.a();
                    } else {
                        boolean z13 = b10.e() == SpecialEffectsController.Operation.State.GONE;
                        List<SpecialEffectsController.Operation> list3 = list2;
                        if (z13) {
                            list3.remove(b10);
                        }
                        View view2 = f10.mView;
                        m10.startViewTransition(view2);
                        c cVar = r0;
                        View view3 = view2;
                        SpecialEffectsController.Operation operation2 = b10;
                        Animator animator2 = animator;
                        c cVar2 = new c(m10, view3, z13, operation2, next);
                        animator2.addListener(cVar2);
                        animator2.setTarget(view3);
                        animator2.start();
                        if (FragmentManager.W0(2)) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Animator from operation ");
                            operation = operation2;
                            sb3.append(operation);
                            sb3.append(" has started.");
                            Log.v(FragmentManager.Y, sb3.toString());
                        } else {
                            operation = operation2;
                        }
                        next.c().d(new d(animator2, operation));
                        z12 = true;
                    }
                }
            } else {
                next.a();
            }
            Map<SpecialEffectsController.Operation, Boolean> map2 = map;
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            k kVar = (k) it3.next();
            SpecialEffectsController.Operation b11 = kVar.b();
            Fragment f11 = b11.f();
            if (z10) {
                if (FragmentManager.W0(i10)) {
                    sb2 = new StringBuilder();
                    sb2.append("Ignoring Animation set on ");
                    sb2.append(f11);
                    str = " as Animations cannot run alongside Transitions.";
                }
                kVar.a();
            } else if (z12) {
                if (FragmentManager.W0(i10)) {
                    sb2 = new StringBuilder();
                    sb2.append("Ignoring Animation set on ");
                    sb2.append(f11);
                    str = " as Animations cannot run alongside Animators.";
                }
                kVar.a();
            } else {
                View view4 = f11.mView;
                Animation animation = (Animation) r.l(((g.a) r.l(kVar.e(context2))).f11742a);
                if (b11.e() != SpecialEffectsController.Operation.State.REMOVED) {
                    view4.startAnimation(animation);
                    kVar.a();
                    z11 = z12;
                    context = context2;
                    i11 = i10;
                    view = view4;
                } else {
                    m10.startViewTransition(view4);
                    e eVar = r0;
                    z11 = z12;
                    g.b bVar = new g.b(animation, m10, view4);
                    context = context2;
                    view = view4;
                    e eVar2 = new e(b11, m10, view4, kVar);
                    bVar.setAnimationListener(eVar);
                    view.startAnimation(bVar);
                    i11 = 2;
                    if (FragmentManager.W0(2)) {
                        Log.v(FragmentManager.Y, "Animation from operation " + b11 + " has started.");
                    }
                }
                androidx.core.os.d c10 = kVar.c();
                f fVar = r0;
                f fVar2 = new f(view, m10, kVar, b11);
                c10.d(fVar);
                i10 = i11;
                z12 = z11;
                context2 = context;
            }
            sb2.append(str);
            Log.v(FragmentManager.Y, sb2.toString());
            kVar.a();
        }
    }

    @NonNull
    private Map<SpecialEffectsController.Operation, Boolean> x(@NonNull List<m> list, @NonNull List<SpecialEffectsController.Operation> list2, boolean z10, @Nullable SpecialEffectsController.Operation operation, @Nullable SpecialEffectsController.Operation operation2) {
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        View view;
        String str3;
        Object obj;
        View view2;
        SpecialEffectsController.Operation operation3;
        Object obj2;
        Object obj3;
        androidx.collection.a aVar;
        j0 j0Var;
        ArrayList arrayList3;
        View view3;
        HashMap hashMap;
        ArrayList arrayList4;
        Rect rect;
        SpecialEffectsController.Operation operation4;
        SpecialEffectsController.Operation operation5;
        z4 z4Var;
        z4 z4Var2;
        ArrayList<String> arrayList5;
        int i10;
        View view4;
        View view5;
        String b10;
        ArrayList<String> arrayList6;
        boolean z11 = z10;
        SpecialEffectsController.Operation operation6 = operation;
        SpecialEffectsController.Operation operation7 = operation2;
        HashMap hashMap2 = new HashMap();
        j0 j0Var2 = null;
        for (m next : list) {
            if (!next.d()) {
                j0 e10 = next.e();
                if (j0Var2 == null) {
                    j0Var2 = e10;
                } else if (!(e10 == null || j0Var2 == e10)) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + next.b().f() + " returned Transition " + next.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (j0Var2 == null) {
            for (m next2 : list) {
                hashMap2.put(next2.b(), Boolean.FALSE);
                next2.a();
            }
            return hashMap2;
        }
        View view6 = new View(m().getContext());
        Rect rect2 = new Rect();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        androidx.collection.a aVar2 = new androidx.collection.a();
        Iterator<m> it2 = list.iterator();
        Object obj4 = null;
        View view7 = null;
        boolean z12 = false;
        while (true) {
            boolean hasNext = it2.hasNext();
            str = FragmentManager.Y;
            if (!hasNext) {
                break;
            }
            m next3 = it2.next();
            if (!next3.i() || operation6 == null || operation7 == null) {
                aVar = aVar2;
                operation4 = operation6;
                operation5 = operation7;
                hashMap = hashMap2;
                arrayList4 = arrayList7;
                view3 = view6;
                j0Var = j0Var2;
                arrayList3 = arrayList8;
                rect = rect2;
                view7 = view7;
            } else {
                Object w10 = j0Var2.w(j0Var2.f(next3.g()));
                ArrayList<String> sharedElementSourceNames = operation2.f().getSharedElementSourceNames();
                ArrayList<String> sharedElementSourceNames2 = operation.f().getSharedElementSourceNames();
                Object obj5 = w10;
                ArrayList<String> sharedElementTargetNames = operation.f().getSharedElementTargetNames();
                View view8 = view7;
                HashMap hashMap3 = hashMap2;
                int i11 = 0;
                while (i11 < sharedElementTargetNames.size()) {
                    int indexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i11));
                    ArrayList<String> arrayList9 = sharedElementTargetNames;
                    if (indexOf != -1) {
                        sharedElementSourceNames.set(indexOf, sharedElementSourceNames2.get(i11));
                    }
                    i11++;
                    sharedElementTargetNames = arrayList9;
                }
                ArrayList<String> sharedElementTargetNames2 = operation2.f().getSharedElementTargetNames();
                Fragment f10 = operation.f();
                if (!z11) {
                    z4Var2 = f10.getExitTransitionCallback();
                    z4Var = operation2.f().getEnterTransitionCallback();
                } else {
                    z4Var2 = f10.getEnterTransitionCallback();
                    z4Var = operation2.f().getExitTransitionCallback();
                }
                int size = sharedElementSourceNames.size();
                View view9 = view6;
                int i12 = 0;
                while (i12 < size) {
                    aVar2.put(sharedElementSourceNames.get(i12), sharedElementTargetNames2.get(i12));
                    i12++;
                    size = size;
                    rect2 = rect2;
                }
                Rect rect3 = rect2;
                if (FragmentManager.W0(2)) {
                    Log.v(str, ">>> entering view names <<<");
                    for (Iterator<String> it3 = sharedElementTargetNames2.iterator(); it3.hasNext(); it3 = it3) {
                        Log.v(str, "Name: " + it3.next());
                    }
                    Log.v(str, ">>> exiting view names <<<");
                    for (Iterator<String> it4 = sharedElementSourceNames.iterator(); it4.hasNext(); it4 = it4) {
                        Log.v(str, "Name: " + it4.next());
                    }
                }
                androidx.collection.a aVar3 = new androidx.collection.a();
                u(aVar3, operation.f().mView);
                aVar3.t(sharedElementSourceNames);
                if (z4Var2 != null) {
                    if (FragmentManager.W0(2)) {
                        Log.v(str, "Executing exit callback for operation " + operation6);
                    }
                    z4Var2.d(sharedElementSourceNames, aVar3);
                    int size2 = sharedElementSourceNames.size() - 1;
                    while (size2 >= 0) {
                        String str4 = sharedElementSourceNames.get(size2);
                        View view10 = (View) aVar3.get(str4);
                        if (view10 == null) {
                            aVar2.remove(str4);
                            arrayList6 = sharedElementSourceNames;
                        } else {
                            arrayList6 = sharedElementSourceNames;
                            if (!str4.equals(ViewCompat.x0(view10))) {
                                aVar2.put(ViewCompat.x0(view10), (String) aVar2.remove(str4));
                            }
                        }
                        size2--;
                        sharedElementSourceNames = arrayList6;
                    }
                    arrayList5 = sharedElementSourceNames;
                } else {
                    arrayList5 = sharedElementSourceNames;
                    aVar2.t(aVar3.keySet());
                }
                androidx.collection.a aVar4 = new androidx.collection.a();
                u(aVar4, operation2.f().mView);
                aVar4.t(sharedElementTargetNames2);
                aVar4.t(aVar2.values());
                if (z4Var != null) {
                    if (FragmentManager.W0(2)) {
                        Log.v(str, "Executing enter callback for operation " + operation7);
                    }
                    z4Var.d(sharedElementTargetNames2, aVar4);
                    for (int size3 = sharedElementTargetNames2.size() - 1; size3 >= 0; size3--) {
                        String str5 = sharedElementTargetNames2.get(size3);
                        View view11 = (View) aVar4.get(str5);
                        if (view11 == null) {
                            String b11 = h0.b(aVar2, str5);
                            if (b11 != null) {
                                aVar2.remove(b11);
                            }
                        } else if (!str5.equals(ViewCompat.x0(view11)) && (b10 = h0.b(aVar2, str5)) != null) {
                            aVar2.put(b10, ViewCompat.x0(view11));
                        }
                    }
                } else {
                    h0.d(aVar2, aVar4);
                }
                v(aVar3, aVar2.keySet());
                v(aVar4, aVar2.values());
                if (aVar2.isEmpty()) {
                    arrayList7.clear();
                    arrayList8.clear();
                    aVar = aVar2;
                    arrayList3 = arrayList8;
                    operation4 = operation6;
                    operation5 = operation7;
                    arrayList4 = arrayList7;
                    j0Var = j0Var2;
                    view7 = view8;
                    view3 = view9;
                    hashMap = hashMap3;
                    rect = rect3;
                    obj4 = null;
                } else {
                    h0.a(operation2.f(), operation.f(), z11, aVar3, true);
                    ArrayList<String> arrayList10 = arrayList5;
                    Object obj6 = obj5;
                    g gVar = r0;
                    View view12 = view8;
                    ViewGroup m10 = m();
                    aVar = aVar2;
                    ArrayList arrayList11 = arrayList8;
                    g gVar2 = new g(operation2, operation, z10, aVar4);
                    r1.a(m10, gVar);
                    arrayList7.addAll(aVar3.values());
                    if (!arrayList5.isEmpty()) {
                        i10 = 0;
                        View view13 = (View) aVar3.get(arrayList5.get(0));
                        j0Var2.r(obj6, view13);
                        view7 = view13;
                    } else {
                        i10 = 0;
                        view7 = view12;
                    }
                    arrayList11.addAll(aVar4.values());
                    if (sharedElementTargetNames2.isEmpty() || (view5 = (View) aVar4.get(sharedElementTargetNames2.get(i10))) == null) {
                        rect = rect3;
                        view4 = view9;
                    } else {
                        rect = rect3;
                        r1.a(m(), new h(j0Var2, view5, rect));
                        view4 = view9;
                        z12 = true;
                    }
                    j0Var2.u(obj6, view4, arrayList7);
                    arrayList4 = arrayList7;
                    view3 = view4;
                    obj4 = obj6;
                    j0Var = j0Var2;
                    j0Var2.p(obj6, (Object) null, (ArrayList<View>) null, (Object) null, (ArrayList<View>) null, obj4, arrayList11);
                    Boolean bool = Boolean.TRUE;
                    operation4 = operation;
                    arrayList3 = arrayList11;
                    hashMap = hashMap3;
                    hashMap.put(operation4, bool);
                    int i13 = i10;
                    operation5 = operation2;
                    hashMap.put(operation5, bool);
                }
            }
            rect2 = rect;
            arrayList7 = arrayList4;
            view6 = view3;
            arrayList8 = arrayList3;
            j0Var2 = j0Var;
            z11 = z10;
            operation7 = operation5;
            hashMap2 = hashMap;
            operation6 = operation4;
            aVar2 = aVar;
        }
        View view14 = view7;
        androidx.collection.a aVar5 = aVar2;
        SpecialEffectsController.Operation operation8 = operation6;
        SpecialEffectsController.Operation operation9 = operation7;
        HashMap hashMap4 = hashMap2;
        ArrayList arrayList12 = arrayList7;
        View view15 = view6;
        j0 j0Var3 = j0Var2;
        ArrayList arrayList13 = arrayList8;
        Rect rect4 = rect2;
        ArrayList arrayList14 = new ArrayList();
        Object obj7 = null;
        Object obj8 = null;
        for (m next4 : list) {
            if (next4.d()) {
                hashMap4.put(next4.b(), Boolean.FALSE);
                next4.a();
            } else {
                Object f11 = j0Var3.f(next4.h());
                SpecialEffectsController.Operation b12 = next4.b();
                boolean z13 = obj4 != null && (b12 == operation8 || b12 == operation9);
                if (f11 == null) {
                    if (!z13) {
                        hashMap4.put(b12, Boolean.FALSE);
                        next4.a();
                    }
                    List<SpecialEffectsController.Operation> list3 = list2;
                    str3 = str;
                    arrayList2 = arrayList12;
                    view = view15;
                    arrayList = arrayList13;
                    obj = obj7;
                    view2 = view14;
                } else {
                    str3 = str;
                    ArrayList arrayList15 = new ArrayList();
                    Object obj9 = obj7;
                    t(arrayList15, b12.f().mView);
                    if (z13) {
                        if (b12 == operation8) {
                            arrayList15.removeAll(arrayList12);
                        } else {
                            arrayList15.removeAll(arrayList13);
                        }
                    }
                    if (arrayList15.isEmpty()) {
                        j0Var3.a(f11, view15);
                        arrayList2 = arrayList12;
                        view = view15;
                        arrayList = arrayList13;
                        operation3 = b12;
                        obj3 = obj8;
                        obj2 = f11;
                        List<SpecialEffectsController.Operation> list4 = list2;
                        obj = obj9;
                    } else {
                        j0Var3.b(f11, arrayList15);
                        view = view15;
                        obj = obj9;
                        SpecialEffectsController.Operation operation10 = b12;
                        arrayList2 = arrayList12;
                        obj3 = obj8;
                        arrayList = arrayList13;
                        obj2 = f11;
                        j0Var3.p(f11, f11, arrayList15, (Object) null, (ArrayList<View>) null, (Object) null, (ArrayList<View>) null);
                        if (operation10.e() == SpecialEffectsController.Operation.State.GONE) {
                            operation3 = operation10;
                            list2.remove(operation3);
                            ArrayList arrayList16 = new ArrayList(arrayList15);
                            arrayList16.remove(operation3.f().mView);
                            j0Var3.o(obj2, operation3.f().mView, arrayList16);
                            r1.a(m(), new i(arrayList15));
                        } else {
                            List<SpecialEffectsController.Operation> list5 = list2;
                            operation3 = operation10;
                        }
                    }
                    if (operation3.e() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList14.addAll(arrayList15);
                        if (z12) {
                            j0Var3.q(obj2, rect4);
                        }
                        view2 = view14;
                    } else {
                        view2 = view14;
                        j0Var3.r(obj2, view2);
                    }
                    hashMap4.put(operation3, Boolean.TRUE);
                    if (next4.j()) {
                        obj3 = j0Var3.k(obj3, obj2, (Object) null);
                    } else {
                        obj = j0Var3.k(obj, obj2, (Object) null);
                    }
                    obj8 = obj3;
                }
                view14 = view2;
                obj7 = obj;
                str = str3;
                view15 = view;
                arrayList12 = arrayList2;
                arrayList13 = arrayList;
            }
        }
        String str6 = str;
        ArrayList arrayList17 = arrayList12;
        ArrayList arrayList18 = arrayList13;
        Object j10 = j0Var3.j(obj8, obj7, obj4);
        if (j10 == null) {
            return hashMap4;
        }
        for (m next5 : list) {
            if (!next5.d()) {
                Object h10 = next5.h();
                SpecialEffectsController.Operation b13 = next5.b();
                boolean z14 = obj4 != null && (b13 == operation8 || b13 == operation9);
                if (h10 == null && !z14) {
                    str2 = str6;
                } else if (!ViewCompat.U0(m())) {
                    if (FragmentManager.W0(2)) {
                        str2 = str6;
                        Log.v(str2, "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + b13);
                    } else {
                        str2 = str6;
                    }
                    next5.a();
                } else {
                    str2 = str6;
                    j0Var3.s(next5.b().f(), j10, next5.c(), new j(next5, b13));
                }
                str6 = str2;
            }
        }
        String str7 = str6;
        if (!ViewCompat.U0(m())) {
            return hashMap4;
        }
        h0.e(arrayList14, 4);
        ArrayList arrayList19 = arrayList18;
        ArrayList<String> l10 = j0Var3.l(arrayList19);
        if (FragmentManager.W0(2)) {
            Log.v(str7, ">>>>> Beginning transition <<<<<");
            Log.v(str7, ">>>>> SharedElementFirstOutViews <<<<<");
            Iterator it5 = arrayList17.iterator();
            while (it5.hasNext()) {
                View view16 = (View) it5.next();
                Log.v(str7, "View: " + view16 + " Name: " + ViewCompat.x0(view16));
            }
            Log.v(str7, ">>>>> SharedElementLastInViews <<<<<");
            Iterator it6 = arrayList19.iterator();
            while (it6.hasNext()) {
                View view17 = (View) it6.next();
                Log.v(str7, "View: " + view17 + " Name: " + ViewCompat.x0(view17));
            }
        }
        j0Var3.c(m(), j10);
        j0Var3.t(m(), arrayList17, arrayList19, l10, aVar5);
        h0.e(arrayList14, 0);
        j0Var3.v(obj4, arrayList17, arrayList19);
        return hashMap4;
    }

    private void y(@NonNull List<SpecialEffectsController.Operation> list) {
        Fragment f10 = list.get(list.size() - 1).f();
        for (SpecialEffectsController.Operation next : list) {
            next.f().mAnimationInfo.f11468c = f10.mAnimationInfo.f11468c;
            next.f().mAnimationInfo.f11469d = f10.mAnimationInfo.f11469d;
            next.f().mAnimationInfo.f11470e = f10.mAnimationInfo.f11470e;
            next.f().mAnimationInfo.f11471f = f10.mAnimationInfo.f11471f;
        }
    }

    /* access modifiers changed from: package-private */
    public void f(@NonNull List<SpecialEffectsController.Operation> list, boolean z10) {
        SpecialEffectsController.Operation operation = null;
        SpecialEffectsController.Operation operation2 = null;
        for (SpecialEffectsController.Operation next : list) {
            SpecialEffectsController.Operation.State e10 = SpecialEffectsController.Operation.State.e(next.f().mView);
            int i10 = a.f11627a[next.e().ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                if (e10 == SpecialEffectsController.Operation.State.VISIBLE && operation == null) {
                    operation = next;
                }
            } else if (i10 == 4 && e10 != SpecialEffectsController.Operation.State.VISIBLE) {
                operation2 = next;
            }
        }
        if (FragmentManager.W0(2)) {
            Log.v(FragmentManager.Y, "Executing operations from " + operation + " to " + operation2);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<SpecialEffectsController.Operation> arrayList3 = new ArrayList<>(list);
        y(list);
        for (SpecialEffectsController.Operation next2 : list) {
            androidx.core.os.d dVar = new androidx.core.os.d();
            next2.j(dVar);
            arrayList.add(new k(next2, dVar, z10));
            androidx.core.os.d dVar2 = new androidx.core.os.d();
            next2.j(dVar2);
            boolean z11 = false;
            if (z10) {
                if (next2 != operation) {
                    arrayList2.add(new m(next2, dVar2, z10, z11));
                    next2.a(new C0100b(arrayList3, next2));
                }
            } else if (next2 != operation2) {
                arrayList2.add(new m(next2, dVar2, z10, z11));
                next2.a(new C0100b(arrayList3, next2));
            }
            z11 = true;
            arrayList2.add(new m(next2, dVar2, z10, z11));
            next2.a(new C0100b(arrayList3, next2));
        }
        Map<SpecialEffectsController.Operation, Boolean> x10 = x(arrayList2, arrayList3, z10, operation, operation2);
        w(arrayList, arrayList3, x10.containsValue(Boolean.TRUE), x10);
        for (SpecialEffectsController.Operation s10 : arrayList3) {
            s(s10);
        }
        arrayList3.clear();
        if (FragmentManager.W0(2)) {
            Log.v(FragmentManager.Y, "Completed executing operations from " + operation + " to " + operation2);
        }
    }

    /* access modifiers changed from: package-private */
    public void s(@NonNull SpecialEffectsController.Operation operation) {
        operation.e().a(operation.f().mView);
    }

    /* access modifiers changed from: package-private */
    public void t(ArrayList<View> arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!l3.c(viewGroup)) {
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    if (childAt.getVisibility() == 0) {
                        t(arrayList, childAt);
                    }
                }
            } else if (!arrayList.contains(view)) {
                arrayList.add(viewGroup);
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    /* access modifiers changed from: package-private */
    public void u(Map<String, View> map, @NonNull View view) {
        String x02 = ViewCompat.x0(view);
        if (x02 != null) {
            map.put(x02, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void v(@NonNull androidx.collection.a<String, View> aVar, @NonNull Collection<String> collection) {
        Iterator<Map.Entry<String, View>> it2 = aVar.entrySet().iterator();
        while (it2.hasNext()) {
            if (!collection.contains(ViewCompat.x0((View) it2.next().getValue()))) {
                it2.remove();
            }
        }
    }
}
