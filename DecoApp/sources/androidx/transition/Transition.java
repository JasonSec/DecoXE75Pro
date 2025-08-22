package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.h;
import androidx.collection.l;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.content.res.q;
import androidx.core.view.ViewCompat;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public abstract class Transition implements Cloneable {
    private static final String G = "Transition";
    static final boolean H = false;
    public static final int I = 1;
    private static final int J = 1;
    public static final int K = 2;
    public static final int L = 3;
    public static final int M = 4;
    private static final int P = 4;
    private static final String Q = "instance";
    private static final String S = "name";
    private static final String W = "id";
    private static final String X = "itemId";
    private static final int[] Y = {2, 1, 3, 4};
    private static final z Z = new a();

    /* renamed from: b1  reason: collision with root package name */
    private static ThreadLocal<androidx.collection.a<Animator, d>> f14436b1 = new ThreadLocal<>();
    private ArrayList<g> A = null;
    private ArrayList<Animator> B = new ArrayList<>();
    l0 C;
    private f D;
    private androidx.collection.a<String, String> E;
    private z F = Z;

    /* renamed from: a  reason: collision with root package name */
    private String f14437a = getClass().getName();

    /* renamed from: b  reason: collision with root package name */
    private long f14438b = -1;

    /* renamed from: c  reason: collision with root package name */
    long f14439c = -1;

    /* renamed from: d  reason: collision with root package name */
    private TimeInterpolator f14440d = null;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<Integer> f14441e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    ArrayList<View> f14442f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<String> f14443g = null;

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<Class<?>> f14444h = null;

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<Integer> f14445i = null;

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<View> f14446j = null;

    /* renamed from: k  reason: collision with root package name */
    private ArrayList<Class<?>> f14447k = null;

    /* renamed from: l  reason: collision with root package name */
    private ArrayList<String> f14448l = null;

    /* renamed from: m  reason: collision with root package name */
    private ArrayList<Integer> f14449m = null;

    /* renamed from: n  reason: collision with root package name */
    private ArrayList<View> f14450n = null;

    /* renamed from: o  reason: collision with root package name */
    private ArrayList<Class<?>> f14451o = null;

    /* renamed from: p  reason: collision with root package name */
    private q0 f14452p = new q0();

    /* renamed from: q  reason: collision with root package name */
    private q0 f14453q = new q0();

    /* renamed from: r  reason: collision with root package name */
    m0 f14454r = null;

    /* renamed from: s  reason: collision with root package name */
    private int[] f14455s = Y;

    /* renamed from: t  reason: collision with root package name */
    private ArrayList<p0> f14456t;

    /* renamed from: u  reason: collision with root package name */
    private ArrayList<p0> f14457u;

    /* renamed from: v  reason: collision with root package name */
    boolean f14458v = false;

    /* renamed from: w  reason: collision with root package name */
    ArrayList<Animator> f14459w = new ArrayList<>();

    /* renamed from: x  reason: collision with root package name */
    private int f14460x = 0;

    /* renamed from: y  reason: collision with root package name */
    private boolean f14461y = false;

    /* renamed from: z  reason: collision with root package name */
    private boolean f14462z = false;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface MatchOrder {
    }

    class a extends z {
        a() {
        }

        public Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.collection.a f14463a;

        b(androidx.collection.a aVar) {
            this.f14463a = aVar;
        }

        public void onAnimationEnd(Animator animator) {
            this.f14463a.remove(animator);
            Transition.this.f14459w.remove(animator);
        }

        public void onAnimationStart(Animator animator) {
            Transition.this.f14459w.add(animator);
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        public void onAnimationEnd(Animator animator) {
            Transition.this.u();
            animator.removeListener(this);
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        View f14466a;

        /* renamed from: b  reason: collision with root package name */
        String f14467b;

        /* renamed from: c  reason: collision with root package name */
        p0 f14468c;

        /* renamed from: d  reason: collision with root package name */
        t1 f14469d;

        /* renamed from: e  reason: collision with root package name */
        Transition f14470e;

        d(View view, String str, Transition transition, t1 t1Var, p0 p0Var) {
            this.f14466a = view;
            this.f14467b = str;
            this.f14468c = p0Var;
            this.f14469d = t1Var;
            this.f14470e = transition;
        }
    }

    private static class e {
        private e() {
        }

        static <T> ArrayList<T> a(ArrayList<T> arrayList, T t10) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t10)) {
                arrayList.add(t10);
            }
            return arrayList;
        }

        static <T> ArrayList<T> b(ArrayList<T> arrayList, T t10) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(t10);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    public static abstract class f {
        public abstract Rect a(@NonNull Transition transition);
    }

    public interface g {
        void a(@NonNull Transition transition);

        void b(@NonNull Transition transition);

        void c(@NonNull Transition transition);

        void d(@NonNull Transition transition);

        void e(@NonNull Transition transition);
    }

    public Transition() {
    }

    @SuppressLint({"RestrictedApi"})
    public Transition(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.f14574c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long k10 = (long) q.k(obtainStyledAttributes, xmlResourceParser, v.h.f6266b, 1, -1);
        if (k10 >= 0) {
            u0(k10);
        }
        long k11 = (long) q.k(obtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (k11 > 0) {
            B0(k11);
        }
        int l10 = q.l(obtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (l10 > 0) {
            w0(AnimationUtils.loadInterpolator(context, l10));
        }
        String m10 = q.m(obtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (m10 != null) {
            y0(i0(m10));
        }
        obtainStyledAttributes.recycle();
    }

    private ArrayList<Class<?>> E(ArrayList<Class<?>> arrayList, Class<?> cls, boolean z10) {
        return cls != null ? z10 ? e.a(arrayList, cls) : e.b(arrayList, cls) : arrayList;
    }

    private ArrayList<View> F(ArrayList<View> arrayList, View view, boolean z10) {
        return view != null ? z10 ? e.a(arrayList, view) : e.b(arrayList, view) : arrayList;
    }

    private static androidx.collection.a<Animator, d> P() {
        androidx.collection.a<Animator, d> aVar = f14436b1.get();
        if (aVar != null) {
            return aVar;
        }
        androidx.collection.a<Animator, d> aVar2 = new androidx.collection.a<>();
        f14436b1.set(aVar2);
        return aVar2;
    }

    private static boolean Y(int i10) {
        return i10 >= 1 && i10 <= 4;
    }

    private static boolean a0(p0 p0Var, p0 p0Var2, String str) {
        Object obj = p0Var.f14718a.get(str);
        Object obj2 = p0Var2.f14718a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void c0(androidx.collection.a<View, p0> aVar, androidx.collection.a<View, p0> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View valueAt = sparseArray.valueAt(i10);
            if (valueAt != null && Z(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i10))) != null && Z(view)) {
                p0 p0Var = aVar.get(valueAt);
                p0 p0Var2 = aVar2.get(view);
                if (!(p0Var == null || p0Var2 == null)) {
                    this.f14456t.add(p0Var);
                    this.f14457u.add(p0Var2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void e0(androidx.collection.a<View, p0> aVar, androidx.collection.a<View, p0> aVar2) {
        p0 remove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View l10 = aVar.l(size);
            if (l10 != null && Z(l10) && (remove = aVar2.remove(l10)) != null && Z(remove.f14719b)) {
                this.f14456t.add(aVar.n(size));
                this.f14457u.add(remove);
            }
        }
    }

    private void f0(androidx.collection.a<View, p0> aVar, androidx.collection.a<View, p0> aVar2, h<View> hVar, h<View> hVar2) {
        View i10;
        int y10 = hVar.y();
        for (int i11 = 0; i11 < y10; i11++) {
            View z10 = hVar.z(i11);
            if (z10 != null && Z(z10) && (i10 = hVar2.i(hVar.o(i11))) != null && Z(i10)) {
                p0 p0Var = aVar.get(z10);
                p0 p0Var2 = aVar2.get(i10);
                if (!(p0Var == null || p0Var2 == null)) {
                    this.f14456t.add(p0Var);
                    this.f14457u.add(p0Var2);
                    aVar.remove(z10);
                    aVar2.remove(i10);
                }
            }
        }
    }

    private void g(androidx.collection.a<View, p0> aVar, androidx.collection.a<View, p0> aVar2) {
        for (int i10 = 0; i10 < aVar.size(); i10++) {
            p0 p10 = aVar.p(i10);
            if (Z(p10.f14719b)) {
                this.f14456t.add(p10);
                this.f14457u.add((Object) null);
            }
        }
        for (int i11 = 0; i11 < aVar2.size(); i11++) {
            p0 p11 = aVar2.p(i11);
            if (Z(p11.f14719b)) {
                this.f14457u.add(p11);
                this.f14456t.add((Object) null);
            }
        }
    }

    private void g0(androidx.collection.a<View, p0> aVar, androidx.collection.a<View, p0> aVar2, androidx.collection.a<String, View> aVar3, androidx.collection.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View p10 = aVar3.p(i10);
            if (p10 != null && Z(p10) && (view = aVar4.get(aVar3.l(i10))) != null && Z(view)) {
                p0 p0Var = aVar.get(p10);
                p0 p0Var2 = aVar2.get(view);
                if (!(p0Var == null || p0Var2 == null)) {
                    this.f14456t.add(p0Var);
                    this.f14457u.add(p0Var2);
                    aVar.remove(p10);
                    aVar2.remove(view);
                }
            }
        }
    }

    private static void h(q0 q0Var, View view, p0 p0Var) {
        q0Var.f14728a.put(view, p0Var);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (q0Var.f14729b.indexOfKey(id2) >= 0) {
                q0Var.f14729b.put(id2, (Object) null);
            } else {
                q0Var.f14729b.put(id2, view);
            }
        }
        String x02 = ViewCompat.x0(view);
        if (x02 != null) {
            if (q0Var.f14731d.containsKey(x02)) {
                q0Var.f14731d.put(x02, null);
            } else {
                q0Var.f14731d.put(x02, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (q0Var.f14730c.k(itemIdAtPosition) >= 0) {
                    View i10 = q0Var.f14730c.i(itemIdAtPosition);
                    if (i10 != null) {
                        ViewCompat.Q1(i10, false);
                        q0Var.f14730c.p(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.Q1(view, true);
                q0Var.f14730c.p(itemIdAtPosition, view);
            }
        }
    }

    private void h0(q0 q0Var, q0 q0Var2) {
        androidx.collection.a aVar = new androidx.collection.a((l) q0Var.f14728a);
        androidx.collection.a aVar2 = new androidx.collection.a((l) q0Var2.f14728a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f14455s;
            if (i10 < iArr.length) {
                int i11 = iArr[i10];
                if (i11 == 1) {
                    e0(aVar, aVar2);
                } else if (i11 == 2) {
                    g0(aVar, aVar2, q0Var.f14731d, q0Var2.f14731d);
                } else if (i11 == 3) {
                    c0(aVar, aVar2, q0Var.f14729b, q0Var2.f14729b);
                } else if (i11 == 4) {
                    f0(aVar, aVar2, q0Var.f14730c, q0Var2.f14730c);
                }
                i10++;
            } else {
                g(aVar, aVar2);
                return;
            }
        }
    }

    private static boolean i(int[] iArr, int i10) {
        int i11 = iArr[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            if (iArr[i12] == i11) {
                return true;
            }
        }
        return false;
    }

    private static int[] i0(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, AppInfo.f17638o);
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i10 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if (W.equalsIgnoreCase(trim)) {
                iArr[i10] = 3;
            } else if (Q.equalsIgnoreCase(trim)) {
                iArr[i10] = 1;
            } else if (S.equalsIgnoreCase(trim)) {
                iArr[i10] = 2;
            } else if (X.equalsIgnoreCase(trim)) {
                iArr[i10] = 4;
            } else if (trim.isEmpty()) {
                int[] iArr2 = new int[(iArr.length - 1)];
                System.arraycopy(iArr, 0, iArr2, 0, i10);
                i10--;
                iArr = iArr2;
            } else {
                throw new InflateException("Unknown match type in matchOrder: '" + trim + "'");
            }
            i10++;
        }
        return iArr;
    }

    private void l(View view, boolean z10) {
        if (view != null) {
            int id2 = view.getId();
            ArrayList<Integer> arrayList = this.f14445i;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id2))) {
                ArrayList<View> arrayList2 = this.f14446j;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class<?>> arrayList3 = this.f14447k;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size) {
                            if (!this.f14447k.get(i10).isInstance(view)) {
                                i10++;
                            } else {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        p0 p0Var = new p0(view);
                        if (z10) {
                            o(p0Var);
                        } else {
                            k(p0Var);
                        }
                        p0Var.f14720c.add(this);
                        n(p0Var);
                        h(z10 ? this.f14452p : this.f14453q, view, p0Var);
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f14449m;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id2))) {
                            ArrayList<View> arrayList5 = this.f14450n;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class<?>> arrayList6 = this.f14451o;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        if (!this.f14451o.get(i11).isInstance(view)) {
                                            i11++;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                    l(viewGroup.getChildAt(i12), z10);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void r0(Animator animator, androidx.collection.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            j(animator);
        }
    }

    private ArrayList<Integer> y(ArrayList<Integer> arrayList, int i10, boolean z10) {
        if (i10 <= 0) {
            return arrayList;
        }
        Integer valueOf = Integer.valueOf(i10);
        return z10 ? e.a(arrayList, valueOf) : e.b(arrayList, valueOf);
    }

    private static <T> ArrayList<T> z(ArrayList<T> arrayList, T t10, boolean z10) {
        return t10 != null ? z10 ? e.a(arrayList, t10) : e.b(arrayList, t10) : arrayList;
    }

    @NonNull
    public Transition A(@IdRes int i10, boolean z10) {
        this.f14445i = y(this.f14445i, i10, z10);
        return this;
    }

    public void A0(@Nullable l0 l0Var) {
        this.C = l0Var;
    }

    @NonNull
    public Transition B(@NonNull View view, boolean z10) {
        this.f14446j = F(this.f14446j, view, z10);
        return this;
    }

    @NonNull
    public Transition B0(long j10) {
        this.f14438b = j10;
        return this;
    }

    @NonNull
    public Transition C(@NonNull Class<?> cls, boolean z10) {
        this.f14447k = E(this.f14447k, cls, z10);
        return this;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void C0() {
        if (this.f14460x == 0) {
            ArrayList<g> arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((g) arrayList2.get(i10)).b(this);
                }
            }
            this.f14462z = false;
        }
        this.f14460x++;
    }

    @NonNull
    public Transition D(@NonNull String str, boolean z10) {
        this.f14448l = z(this.f14448l, str, z10);
        return this;
    }

    /* access modifiers changed from: package-private */
    public String D0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + kl.a.f87086c;
        if (this.f14439c != -1) {
            str2 = str2 + "dur(" + this.f14439c + ") ";
        }
        if (this.f14438b != -1) {
            str2 = str2 + "dly(" + this.f14438b + ") ";
        }
        if (this.f14440d != null) {
            str2 = str2 + "interp(" + this.f14440d + ") ";
        }
        if (this.f14441e.size() <= 0 && this.f14442f.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f14441e.size() > 0) {
            for (int i10 = 0; i10 < this.f14441e.size(); i10++) {
                if (i10 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f14441e.get(i10);
            }
        }
        if (this.f14442f.size() > 0) {
            for (int i11 = 0; i11 < this.f14442f.size(); i11++) {
                if (i11 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f14442f.get(i11);
            }
        }
        return str3 + ")";
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void G(ViewGroup viewGroup) {
        androidx.collection.a<Animator, d> P2 = P();
        int size = P2.size();
        if (viewGroup != null && size != 0) {
            t1 d10 = c1.d(viewGroup);
            androidx.collection.a aVar = new androidx.collection.a((l) P2);
            P2.clear();
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = (d) aVar.p(i10);
                if (!(dVar.f14466a == null || d10 == null || !d10.equals(dVar.f14469d))) {
                    ((Animator) aVar.l(i10)).end();
                }
            }
        }
    }

    public long H() {
        return this.f14439c;
    }

    @Nullable
    public Rect I() {
        f fVar = this.D;
        if (fVar == null) {
            return null;
        }
        return fVar.a(this);
    }

    @Nullable
    public f J() {
        return this.D;
    }

    @Nullable
    public TimeInterpolator K() {
        return this.f14440d;
    }

    /* access modifiers changed from: package-private */
    public p0 L(View view, boolean z10) {
        m0 m0Var = this.f14454r;
        if (m0Var != null) {
            return m0Var.L(view, z10);
        }
        ArrayList<p0> arrayList = z10 ? this.f14456t : this.f14457u;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            p0 p0Var = arrayList.get(i10);
            if (p0Var == null) {
                return null;
            }
            if (p0Var.f14719b == view) {
                break;
            }
            i10++;
        }
        if (i10 < 0) {
            return null;
        }
        return (z10 ? this.f14457u : this.f14456t).get(i10);
    }

    @NonNull
    public String M() {
        return this.f14437a;
    }

    @NonNull
    public z N() {
        return this.F;
    }

    @Nullable
    public l0 O() {
        return this.C;
    }

    public long Q() {
        return this.f14438b;
    }

    @NonNull
    public List<Integer> R() {
        return this.f14441e;
    }

    @Nullable
    public List<String> S() {
        return this.f14443g;
    }

    @Nullable
    public List<Class<?>> T() {
        return this.f14444h;
    }

    @NonNull
    public List<View> U() {
        return this.f14442f;
    }

    @Nullable
    public String[] V() {
        return null;
    }

    @Nullable
    public p0 W(@NonNull View view, boolean z10) {
        m0 m0Var = this.f14454r;
        if (m0Var != null) {
            return m0Var.W(view, z10);
        }
        return (z10 ? this.f14452p : this.f14453q).f14728a.get(view);
    }

    public boolean X(@Nullable p0 p0Var, @Nullable p0 p0Var2) {
        if (p0Var == null || p0Var2 == null) {
            return false;
        }
        String[] V = V();
        if (V != null) {
            int length = V.length;
            int i10 = 0;
            while (i10 < length) {
                if (!a0(p0Var, p0Var2, V[i10])) {
                    i10++;
                }
            }
            return false;
        }
        for (String a02 : p0Var.f14718a.keySet()) {
            if (a0(p0Var, p0Var2, a02)) {
            }
        }
        return false;
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean Z(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id2 = view.getId();
        ArrayList<Integer> arrayList3 = this.f14445i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f14446j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f14447k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f14447k.get(i10).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f14448l != null && ViewCompat.x0(view) != null && this.f14448l.contains(ViewCompat.x0(view))) {
            return false;
        }
        if ((this.f14441e.size() == 0 && this.f14442f.size() == 0 && (((arrayList = this.f14444h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f14443g) == null || arrayList2.isEmpty()))) || this.f14441e.contains(Integer.valueOf(id2)) || this.f14442f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f14443g;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.x0(view))) {
            return true;
        }
        if (this.f14444h != null) {
            for (int i11 = 0; i11 < this.f14444h.size(); i11++) {
                if (this.f14444h.get(i11).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    @NonNull
    public Transition a(@NonNull g gVar) {
        if (this.A == null) {
            this.A = new ArrayList<>();
        }
        this.A.add(gVar);
        return this;
    }

    @NonNull
    public Transition b(@IdRes int i10) {
        if (i10 != 0) {
            this.f14441e.add(Integer.valueOf(i10));
        }
        return this;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void cancel() {
        for (int size = this.f14459w.size() - 1; size >= 0; size--) {
            this.f14459w.get(size).cancel();
        }
        ArrayList<g> arrayList = this.A;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.A.clone();
            int size2 = arrayList2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ((g) arrayList2.get(i10)).e(this);
            }
        }
    }

    @NonNull
    public Transition d(@NonNull View view) {
        this.f14442f.add(view);
        return this;
    }

    @NonNull
    public Transition e(@NonNull Class<?> cls) {
        if (this.f14444h == null) {
            this.f14444h = new ArrayList<>();
        }
        this.f14444h.add(cls);
        return this;
    }

    @NonNull
    public Transition f(@NonNull String str) {
        if (this.f14443g == null) {
            this.f14443g = new ArrayList<>();
        }
        this.f14443g.add(str);
        return this;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void j(Animator animator) {
        if (animator == null) {
            u();
            return;
        }
        if (H() >= 0) {
            animator.setDuration(H());
        }
        if (Q() >= 0) {
            animator.setStartDelay(Q() + animator.getStartDelay());
        }
        if (K() != null) {
            animator.setInterpolator(K());
        }
        animator.addListener(new c());
        animator.start();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void j0(View view) {
        if (!this.f14462z) {
            for (int size = this.f14459w.size() - 1; size >= 0; size--) {
                a.b(this.f14459w.get(size));
            }
            ArrayList<g> arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size2 = arrayList2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    ((g) arrayList2.get(i10)).c(this);
                }
            }
            this.f14461y = true;
        }
    }

    public abstract void k(@NonNull p0 p0Var);

    /* access modifiers changed from: package-private */
    public void k0(ViewGroup viewGroup) {
        d dVar;
        this.f14456t = new ArrayList<>();
        this.f14457u = new ArrayList<>();
        h0(this.f14452p, this.f14453q);
        androidx.collection.a<Animator, d> P2 = P();
        int size = P2.size();
        t1 d10 = c1.d(viewGroup);
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator l10 = P2.l(i10);
            if (!(l10 == null || (dVar = P2.get(l10)) == null || dVar.f14466a == null || !d10.equals(dVar.f14469d))) {
                p0 p0Var = dVar.f14468c;
                View view = dVar.f14466a;
                p0 W2 = W(view, true);
                p0 L2 = L(view, true);
                if (W2 == null && L2 == null) {
                    L2 = this.f14453q.f14728a.get(view);
                }
                if (!(W2 == null && L2 == null) && dVar.f14470e.X(p0Var, L2)) {
                    if (l10.isRunning() || l10.isStarted()) {
                        l10.cancel();
                    } else {
                        P2.remove(l10);
                    }
                }
            }
        }
        t(viewGroup, this.f14452p, this.f14453q, this.f14456t, this.f14457u);
        s0();
    }

    @NonNull
    public Transition l0(@NonNull g gVar) {
        ArrayList<g> arrayList = this.A;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(gVar);
        if (this.A.size() == 0) {
            this.A = null;
        }
        return this;
    }

    @NonNull
    public Transition m0(@IdRes int i10) {
        if (i10 != 0) {
            this.f14441e.remove(Integer.valueOf(i10));
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public void n(p0 p0Var) {
        String[] b10;
        if (this.C != null && !p0Var.f14718a.isEmpty() && (b10 = this.C.b()) != null) {
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= b10.length) {
                    z10 = true;
                    break;
                } else if (!p0Var.f14718a.containsKey(b10[i10])) {
                    break;
                } else {
                    i10++;
                }
            }
            if (!z10) {
                this.C.a(p0Var);
            }
        }
    }

    @NonNull
    public Transition n0(@NonNull View view) {
        this.f14442f.remove(view);
        return this;
    }

    public abstract void o(@NonNull p0 p0Var);

    @NonNull
    public Transition o0(@NonNull Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.f14444h;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public void p(ViewGroup viewGroup, boolean z10) {
        androidx.collection.a<String, String> aVar;
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        q(z10);
        if ((this.f14441e.size() > 0 || this.f14442f.size() > 0) && (((arrayList = this.f14443g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f14444h) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f14441e.size(); i10++) {
                View findViewById = viewGroup.findViewById(this.f14441e.get(i10).intValue());
                if (findViewById != null) {
                    p0 p0Var = new p0(findViewById);
                    if (z10) {
                        o(p0Var);
                    } else {
                        k(p0Var);
                    }
                    p0Var.f14720c.add(this);
                    n(p0Var);
                    h(z10 ? this.f14452p : this.f14453q, findViewById, p0Var);
                }
            }
            for (int i11 = 0; i11 < this.f14442f.size(); i11++) {
                View view = this.f14442f.get(i11);
                p0 p0Var2 = new p0(view);
                if (z10) {
                    o(p0Var2);
                } else {
                    k(p0Var2);
                }
                p0Var2.f14720c.add(this);
                n(p0Var2);
                h(z10 ? this.f14452p : this.f14453q, view, p0Var2);
            }
        } else {
            l(viewGroup, z10);
        }
        if (!z10 && (aVar = this.E) != null) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i12 = 0; i12 < size; i12++) {
                arrayList3.add(this.f14452p.f14731d.remove(this.E.l(i12)));
            }
            for (int i13 = 0; i13 < size; i13++) {
                View view2 = (View) arrayList3.get(i13);
                if (view2 != null) {
                    this.f14452p.f14731d.put(this.E.p(i13), view2);
                }
            }
        }
    }

    @NonNull
    public Transition p0(@NonNull String str) {
        ArrayList<String> arrayList = this.f14443g;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public void q(boolean z10) {
        q0 q0Var;
        if (z10) {
            this.f14452p.f14728a.clear();
            this.f14452p.f14729b.clear();
            q0Var = this.f14452p;
        } else {
            this.f14453q.f14728a.clear();
            this.f14453q.f14729b.clear();
            q0Var = this.f14453q;
        }
        q0Var.f14730c.b();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void q0(View view) {
        if (this.f14461y) {
            if (!this.f14462z) {
                for (int size = this.f14459w.size() - 1; size >= 0; size--) {
                    a.c(this.f14459w.get(size));
                }
                ArrayList<g> arrayList = this.A;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.A.clone();
                    int size2 = arrayList2.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        ((g) arrayList2.get(i10)).a(this);
                    }
                }
            }
            this.f14461y = false;
        }
    }

    /* renamed from: r */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.B = new ArrayList<>();
            transition.f14452p = new q0();
            transition.f14453q = new q0();
            transition.f14456t = null;
            transition.f14457u = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Nullable
    public Animator s(@NonNull ViewGroup viewGroup, @Nullable p0 p0Var, @Nullable p0 p0Var2) {
        return null;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void s0() {
        C0();
        androidx.collection.a<Animator, d> P2 = P();
        Iterator<Animator> it2 = this.B.iterator();
        while (it2.hasNext()) {
            Animator next = it2.next();
            if (P2.containsKey(next)) {
                C0();
                r0(next, P2);
            }
        }
        this.B.clear();
        u();
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void t(ViewGroup viewGroup, q0 q0Var, q0 q0Var2, ArrayList<p0> arrayList, ArrayList<p0> arrayList2) {
        int i10;
        Animator s10;
        View view;
        Animator animator;
        p0 p0Var;
        p0 p0Var2;
        Animator animator2;
        ViewGroup viewGroup2 = viewGroup;
        androidx.collection.a<Animator, d> P2 = P();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j10 = Long.MAX_VALUE;
        int i11 = 0;
        while (i11 < size) {
            p0 p0Var3 = arrayList.get(i11);
            p0 p0Var4 = arrayList2.get(i11);
            if (p0Var3 != null && !p0Var3.f14720c.contains(this)) {
                p0Var3 = null;
            }
            if (p0Var4 != null && !p0Var4.f14720c.contains(this)) {
                p0Var4 = null;
            }
            if (!(p0Var3 == null && p0Var4 == null)) {
                if ((p0Var3 == null || p0Var4 == null || X(p0Var3, p0Var4)) && (s10 = s(viewGroup2, p0Var3, p0Var4)) != null) {
                    if (p0Var4 != null) {
                        view = p0Var4.f14719b;
                        String[] V = V();
                        if (V != null && V.length > 0) {
                            p0Var2 = new p0(view);
                            Animator animator3 = s10;
                            i10 = size;
                            p0 p0Var5 = q0Var2.f14728a.get(view);
                            if (p0Var5 != null) {
                                int i12 = 0;
                                while (i12 < V.length) {
                                    Map<String, Object> map = p0Var2.f14718a;
                                    String str = V[i12];
                                    map.put(str, p0Var5.f14718a.get(str));
                                    i12++;
                                    ArrayList<p0> arrayList3 = arrayList2;
                                    V = V;
                                }
                            }
                            int size2 = P2.size();
                            int i13 = 0;
                            while (true) {
                                if (i13 >= size2) {
                                    animator2 = animator3;
                                    break;
                                }
                                d dVar = P2.get(P2.l(i13));
                                if (dVar.f14468c != null && dVar.f14466a == view && dVar.f14467b.equals(M()) && dVar.f14468c.equals(p0Var2)) {
                                    animator2 = null;
                                    break;
                                }
                                i13++;
                            }
                        } else {
                            i10 = size;
                            animator2 = s10;
                            p0Var2 = null;
                        }
                        animator = animator2;
                        p0Var = p0Var2;
                    } else {
                        i10 = size;
                        view = p0Var3.f14719b;
                        animator = s10;
                        p0Var = null;
                    }
                    if (animator != null) {
                        l0 l0Var = this.C;
                        if (l0Var != null) {
                            long c10 = l0Var.c(viewGroup2, this, p0Var3, p0Var4);
                            sparseIntArray.put(this.B.size(), (int) c10);
                            j10 = Math.min(c10, j10);
                        }
                        P2.put(animator, new d(view, M(), this, c1.d(viewGroup), p0Var));
                        this.B.add(animator);
                        j10 = j10;
                    }
                    i11++;
                    size = i10;
                }
            }
            i10 = size;
            i11++;
            size = i10;
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                Animator animator4 = this.B.get(sparseIntArray.keyAt(i14));
                animator4.setStartDelay((((long) sparseIntArray.valueAt(i14)) - j10) + animator4.getStartDelay());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void t0(boolean z10) {
        this.f14458v = z10;
    }

    public String toString() {
        return D0("");
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void u() {
        int i10 = this.f14460x - 1;
        this.f14460x = i10;
        if (i10 == 0) {
            ArrayList<g> arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((g) arrayList2.get(i11)).d(this);
                }
            }
            for (int i12 = 0; i12 < this.f14452p.f14730c.y(); i12++) {
                View z10 = this.f14452p.f14730c.z(i12);
                if (z10 != null) {
                    ViewCompat.Q1(z10, false);
                }
            }
            for (int i13 = 0; i13 < this.f14453q.f14730c.y(); i13++) {
                View z11 = this.f14453q.f14730c.z(i13);
                if (z11 != null) {
                    ViewCompat.Q1(z11, false);
                }
            }
            this.f14462z = true;
        }
    }

    @NonNull
    public Transition u0(long j10) {
        this.f14439c = j10;
        return this;
    }

    @NonNull
    public Transition v(@IdRes int i10, boolean z10) {
        this.f14449m = y(this.f14449m, i10, z10);
        return this;
    }

    public void v0(@Nullable f fVar) {
        this.D = fVar;
    }

    @NonNull
    public Transition w(@NonNull View view, boolean z10) {
        this.f14450n = F(this.f14450n, view, z10);
        return this;
    }

    @NonNull
    public Transition w0(@Nullable TimeInterpolator timeInterpolator) {
        this.f14440d = timeInterpolator;
        return this;
    }

    @NonNull
    public Transition x(@NonNull Class<?> cls, boolean z10) {
        this.f14451o = E(this.f14451o, cls, z10);
        return this;
    }

    public void y0(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f14455s = Y;
            return;
        }
        int i10 = 0;
        while (i10 < iArr.length) {
            if (!Y(iArr[i10])) {
                throw new IllegalArgumentException("matches contains invalid value");
            } else if (!i(iArr, i10)) {
                i10++;
            } else {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.f14455s = (int[]) iArr.clone();
    }

    public void z0(@Nullable z zVar) {
        if (zVar == null) {
            zVar = Z;
        }
        this.F = zVar;
    }
}
