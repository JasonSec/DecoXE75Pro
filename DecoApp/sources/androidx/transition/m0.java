package androidx.transition;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.q;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;

public class m0 extends Transition {

    /* renamed from: b2  reason: collision with root package name */
    private static final int f14670b2 = 1;

    /* renamed from: i2  reason: collision with root package name */
    private static final int f14671i2 = 2;

    /* renamed from: v2  reason: collision with root package name */
    private static final int f14672v2 = 4;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f14673w2 = 8;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f14674x2 = 0;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f14675y2 = 1;
    private int V1 = 0;

    /* renamed from: i1  reason: collision with root package name */
    private ArrayList<Transition> f14676i1 = new ArrayList<>();

    /* renamed from: v1  reason: collision with root package name */
    private boolean f14677v1 = true;

    /* renamed from: x1  reason: collision with root package name */
    int f14678x1;

    /* renamed from: y1  reason: collision with root package name */
    boolean f14679y1 = false;

    class a extends j0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Transition f14680a;

        a(Transition transition) {
            this.f14680a = transition;
        }

        public void d(@NonNull Transition transition) {
            this.f14680a.s0();
            transition.l0(this);
        }
    }

    static class b extends j0 {

        /* renamed from: a  reason: collision with root package name */
        m0 f14682a;

        b(m0 m0Var) {
            this.f14682a = m0Var;
        }

        public void b(@NonNull Transition transition) {
            m0 m0Var = this.f14682a;
            if (!m0Var.f14679y1) {
                m0Var.C0();
                this.f14682a.f14679y1 = true;
            }
        }

        public void d(@NonNull Transition transition) {
            m0 m0Var = this.f14682a;
            int i10 = m0Var.f14678x1 - 1;
            m0Var.f14678x1 = i10;
            if (i10 == 0) {
                m0Var.f14679y1 = false;
                m0Var.u();
            }
            transition.l0(this);
        }
    }

    public m0() {
    }

    @SuppressLint({"RestrictedApi"})
    public m0(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.f14580i);
        W0(q.k(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }

    private void K0(@NonNull Transition transition) {
        this.f14676i1.add(transition);
        transition.f14454r = this;
    }

    private void Y0() {
        b bVar = new b(this);
        Iterator<Transition> it2 = this.f14676i1.iterator();
        while (it2.hasNext()) {
            it2.next().a(bVar);
        }
        this.f14678x1 = this.f14676i1.size();
    }

    @NonNull
    public Transition A(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.f14676i1.size(); i11++) {
            this.f14676i1.get(i11).A(i10, z10);
        }
        return super.A(i10, z10);
    }

    public void A0(l0 l0Var) {
        super.A0(l0Var);
        this.V1 |= 2;
        int size = this.f14676i1.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14676i1.get(i10).A0(l0Var);
        }
    }

    @NonNull
    public Transition B(@NonNull View view, boolean z10) {
        for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
            this.f14676i1.get(i10).B(view, z10);
        }
        return super.B(view, z10);
    }

    @NonNull
    public Transition C(@NonNull Class<?> cls, boolean z10) {
        for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
            this.f14676i1.get(i10).C(cls, z10);
        }
        return super.C(cls, z10);
    }

    @NonNull
    public Transition D(@NonNull String str, boolean z10) {
        for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
            this.f14676i1.get(i10).D(str, z10);
        }
        return super.D(str, z10);
    }

    /* access modifiers changed from: package-private */
    public String D0(String str) {
        String D0 = super.D0(str);
        for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(D0);
            sb2.append("\n");
            sb2.append(this.f14676i1.get(i10).D0(str + "  "));
            D0 = sb2.toString();
        }
        return D0;
    }

    @NonNull
    /* renamed from: E0 */
    public m0 a(@NonNull Transition.g gVar) {
        return (m0) super.a(gVar);
    }

    @NonNull
    /* renamed from: F0 */
    public m0 b(@IdRes int i10) {
        for (int i11 = 0; i11 < this.f14676i1.size(); i11++) {
            this.f14676i1.get(i11).b(i10);
        }
        return (m0) super.b(i10);
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void G(ViewGroup viewGroup) {
        super.G(viewGroup);
        int size = this.f14676i1.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14676i1.get(i10).G(viewGroup);
        }
    }

    @NonNull
    /* renamed from: G0 */
    public m0 d(@NonNull View view) {
        for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
            this.f14676i1.get(i10).d(view);
        }
        return (m0) super.d(view);
    }

    @NonNull
    /* renamed from: H0 */
    public m0 e(@NonNull Class<?> cls) {
        for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
            this.f14676i1.get(i10).e(cls);
        }
        return (m0) super.e(cls);
    }

    @NonNull
    /* renamed from: I0 */
    public m0 f(@NonNull String str) {
        for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
            this.f14676i1.get(i10).f(str);
        }
        return (m0) super.f(str);
    }

    @NonNull
    public m0 J0(@NonNull Transition transition) {
        K0(transition);
        long j10 = this.f14439c;
        if (j10 >= 0) {
            transition.u0(j10);
        }
        if ((this.V1 & 1) != 0) {
            transition.w0(K());
        }
        if ((this.V1 & 2) != 0) {
            transition.A0(O());
        }
        if ((this.V1 & 4) != 0) {
            transition.z0(N());
        }
        if ((this.V1 & 8) != 0) {
            transition.v0(J());
        }
        return this;
    }

    public int L0() {
        return this.f14677v1 ^ true ? 1 : 0;
    }

    @Nullable
    public Transition M0(int i10) {
        if (i10 < 0 || i10 >= this.f14676i1.size()) {
            return null;
        }
        return this.f14676i1.get(i10);
    }

    public int N0() {
        return this.f14676i1.size();
    }

    @NonNull
    /* renamed from: O0 */
    public m0 l0(@NonNull Transition.g gVar) {
        return (m0) super.l0(gVar);
    }

    @NonNull
    /* renamed from: P0 */
    public m0 m0(@IdRes int i10) {
        for (int i11 = 0; i11 < this.f14676i1.size(); i11++) {
            this.f14676i1.get(i11).m0(i10);
        }
        return (m0) super.m0(i10);
    }

    @NonNull
    /* renamed from: Q0 */
    public m0 n0(@NonNull View view) {
        for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
            this.f14676i1.get(i10).n0(view);
        }
        return (m0) super.n0(view);
    }

    @NonNull
    /* renamed from: R0 */
    public m0 o0(@NonNull Class<?> cls) {
        for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
            this.f14676i1.get(i10).o0(cls);
        }
        return (m0) super.o0(cls);
    }

    @NonNull
    /* renamed from: S0 */
    public m0 p0(@NonNull String str) {
        for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
            this.f14676i1.get(i10).p0(str);
        }
        return (m0) super.p0(str);
    }

    @NonNull
    public m0 T0(@NonNull Transition transition) {
        this.f14676i1.remove(transition);
        transition.f14454r = null;
        return this;
    }

    @NonNull
    /* renamed from: U0 */
    public m0 u0(long j10) {
        ArrayList<Transition> arrayList;
        super.u0(j10);
        if (this.f14439c >= 0 && (arrayList = this.f14676i1) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f14676i1.get(i10).u0(j10);
            }
        }
        return this;
    }

    @NonNull
    /* renamed from: V0 */
    public m0 w0(@Nullable TimeInterpolator timeInterpolator) {
        this.V1 |= 1;
        ArrayList<Transition> arrayList = this.f14676i1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f14676i1.get(i10).w0(timeInterpolator);
            }
        }
        return (m0) super.w0(timeInterpolator);
    }

    @NonNull
    public m0 W0(int i10) {
        if (i10 == 0) {
            this.f14677v1 = true;
        } else if (i10 == 1) {
            this.f14677v1 = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
        }
        return this;
    }

    @NonNull
    /* renamed from: X0 */
    public m0 B0(long j10) {
        return (m0) super.B0(j10);
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void cancel() {
        super.cancel();
        int size = this.f14676i1.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14676i1.get(i10).cancel();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void j0(View view) {
        super.j0(view);
        int size = this.f14676i1.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14676i1.get(i10).j0(view);
        }
    }

    public void k(@NonNull p0 p0Var) {
        if (Z(p0Var.f14719b)) {
            Iterator<Transition> it2 = this.f14676i1.iterator();
            while (it2.hasNext()) {
                Transition next = it2.next();
                if (next.Z(p0Var.f14719b)) {
                    next.k(p0Var);
                    p0Var.f14720c.add(next);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void n(p0 p0Var) {
        super.n(p0Var);
        int size = this.f14676i1.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14676i1.get(i10).n(p0Var);
        }
    }

    public void o(@NonNull p0 p0Var) {
        if (Z(p0Var.f14719b)) {
            Iterator<Transition> it2 = this.f14676i1.iterator();
            while (it2.hasNext()) {
                Transition next = it2.next();
                if (next.Z(p0Var.f14719b)) {
                    next.o(p0Var);
                    p0Var.f14720c.add(next);
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void q0(View view) {
        super.q0(view);
        int size = this.f14676i1.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14676i1.get(i10).q0(view);
        }
    }

    /* renamed from: r */
    public Transition clone() {
        m0 m0Var = (m0) super.clone();
        m0Var.f14676i1 = new ArrayList<>();
        int size = this.f14676i1.size();
        for (int i10 = 0; i10 < size; i10++) {
            m0Var.K0(this.f14676i1.get(i10).clone());
        }
        return m0Var;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void s0() {
        if (this.f14676i1.isEmpty()) {
            C0();
            u();
            return;
        }
        Y0();
        if (!this.f14677v1) {
            for (int i10 = 1; i10 < this.f14676i1.size(); i10++) {
                this.f14676i1.get(i10 - 1).a(new a(this.f14676i1.get(i10)));
            }
            Transition transition = this.f14676i1.get(0);
            if (transition != null) {
                transition.s0();
                return;
            }
            return;
        }
        Iterator<Transition> it2 = this.f14676i1.iterator();
        while (it2.hasNext()) {
            it2.next().s0();
        }
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void t(ViewGroup viewGroup, q0 q0Var, q0 q0Var2, ArrayList<p0> arrayList, ArrayList<p0> arrayList2) {
        long Q = Q();
        int size = this.f14676i1.size();
        for (int i10 = 0; i10 < size; i10++) {
            Transition transition = this.f14676i1.get(i10);
            if (Q > 0 && (this.f14677v1 || i10 == 0)) {
                long Q2 = transition.Q();
                if (Q2 > 0) {
                    transition.B0(Q2 + Q);
                } else {
                    transition.B0(Q);
                }
            }
            transition.t(viewGroup, q0Var, q0Var2, arrayList, arrayList2);
        }
    }

    /* access modifiers changed from: package-private */
    public void t0(boolean z10) {
        super.t0(z10);
        int size = this.f14676i1.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14676i1.get(i10).t0(z10);
        }
    }

    public void v0(Transition.f fVar) {
        super.v0(fVar);
        this.V1 |= 8;
        int size = this.f14676i1.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14676i1.get(i10).v0(fVar);
        }
    }

    public void z0(z zVar) {
        super.z0(zVar);
        this.V1 |= 4;
        if (this.f14676i1 != null) {
            for (int i10 = 0; i10 < this.f14676i1.size(); i10++) {
                this.f14676i1.get(i10).z0(zVar);
            }
        }
    }
}
