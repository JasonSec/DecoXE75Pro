package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AnimRes;
import androidx.annotation.AnimatorRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class f0 {
    static final int A = 7;
    static final int B = 8;
    static final int C = 9;
    static final int D = 10;
    public static final int E = 4096;
    public static final int F = 8192;
    public static final int G = -1;
    public static final int H = 0;
    public static final int I = 4097;
    public static final int J = 8194;
    public static final int K = 4099;
    public static final int L = 4100;
    public static final int M = 8197;

    /* renamed from: t  reason: collision with root package name */
    static final int f11707t = 0;

    /* renamed from: u  reason: collision with root package name */
    static final int f11708u = 1;

    /* renamed from: v  reason: collision with root package name */
    static final int f11709v = 2;

    /* renamed from: w  reason: collision with root package name */
    static final int f11710w = 3;

    /* renamed from: x  reason: collision with root package name */
    static final int f11711x = 4;

    /* renamed from: y  reason: collision with root package name */
    static final int f11712y = 5;

    /* renamed from: z  reason: collision with root package name */
    static final int f11713z = 6;

    /* renamed from: a  reason: collision with root package name */
    private final j f11714a;

    /* renamed from: b  reason: collision with root package name */
    private final ClassLoader f11715b;

    /* renamed from: c  reason: collision with root package name */
    ArrayList<a> f11716c;

    /* renamed from: d  reason: collision with root package name */
    int f11717d;

    /* renamed from: e  reason: collision with root package name */
    int f11718e;

    /* renamed from: f  reason: collision with root package name */
    int f11719f;

    /* renamed from: g  reason: collision with root package name */
    int f11720g;

    /* renamed from: h  reason: collision with root package name */
    int f11721h;

    /* renamed from: i  reason: collision with root package name */
    boolean f11722i;

    /* renamed from: j  reason: collision with root package name */
    boolean f11723j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    String f11724k;

    /* renamed from: l  reason: collision with root package name */
    int f11725l;

    /* renamed from: m  reason: collision with root package name */
    CharSequence f11726m;

    /* renamed from: n  reason: collision with root package name */
    int f11727n;

    /* renamed from: o  reason: collision with root package name */
    CharSequence f11728o;

    /* renamed from: p  reason: collision with root package name */
    ArrayList<String> f11729p;

    /* renamed from: q  reason: collision with root package name */
    ArrayList<String> f11730q;

    /* renamed from: r  reason: collision with root package name */
    boolean f11731r;

    /* renamed from: s  reason: collision with root package name */
    ArrayList<Runnable> f11732s;

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        int f11733a;

        /* renamed from: b  reason: collision with root package name */
        Fragment f11734b;

        /* renamed from: c  reason: collision with root package name */
        boolean f11735c;

        /* renamed from: d  reason: collision with root package name */
        int f11736d;

        /* renamed from: e  reason: collision with root package name */
        int f11737e;

        /* renamed from: f  reason: collision with root package name */
        int f11738f;

        /* renamed from: g  reason: collision with root package name */
        int f11739g;

        /* renamed from: h  reason: collision with root package name */
        Lifecycle.State f11740h;

        /* renamed from: i  reason: collision with root package name */
        Lifecycle.State f11741i;

        a() {
        }

        a(int i10, Fragment fragment) {
            this.f11733a = i10;
            this.f11734b = fragment;
            this.f11735c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f11740h = state;
            this.f11741i = state;
        }

        a(int i10, @NonNull Fragment fragment, Lifecycle.State state) {
            this.f11733a = i10;
            this.f11734b = fragment;
            this.f11735c = false;
            this.f11740h = fragment.mMaxState;
            this.f11741i = state;
        }

        a(int i10, Fragment fragment, boolean z10) {
            this.f11733a = i10;
            this.f11734b = fragment;
            this.f11735c = z10;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f11740h = state;
            this.f11741i = state;
        }

        a(a aVar) {
            this.f11733a = aVar.f11733a;
            this.f11734b = aVar.f11734b;
            this.f11735c = aVar.f11735c;
            this.f11736d = aVar.f11736d;
            this.f11737e = aVar.f11737e;
            this.f11738f = aVar.f11738f;
            this.f11739g = aVar.f11739g;
            this.f11740h = aVar.f11740h;
            this.f11741i = aVar.f11741i;
        }
    }

    @Deprecated
    public f0() {
        this.f11716c = new ArrayList<>();
        this.f11723j = true;
        this.f11731r = false;
        this.f11714a = null;
        this.f11715b = null;
    }

    f0(@NonNull j jVar, @Nullable ClassLoader classLoader) {
        this.f11716c = new ArrayList<>();
        this.f11723j = true;
        this.f11731r = false;
        this.f11714a = jVar;
        this.f11715b = classLoader;
    }

    f0(@NonNull j jVar, @Nullable ClassLoader classLoader, @NonNull f0 f0Var) {
        this(jVar, classLoader);
        Iterator<a> it2 = f0Var.f11716c.iterator();
        while (it2.hasNext()) {
            this.f11716c.add(new a(it2.next()));
        }
        this.f11717d = f0Var.f11717d;
        this.f11718e = f0Var.f11718e;
        this.f11719f = f0Var.f11719f;
        this.f11720g = f0Var.f11720g;
        this.f11721h = f0Var.f11721h;
        this.f11722i = f0Var.f11722i;
        this.f11723j = f0Var.f11723j;
        this.f11724k = f0Var.f11724k;
        this.f11727n = f0Var.f11727n;
        this.f11728o = f0Var.f11728o;
        this.f11725l = f0Var.f11725l;
        this.f11726m = f0Var.f11726m;
        if (f0Var.f11729p != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.f11729p = arrayList;
            arrayList.addAll(f0Var.f11729p);
        }
        if (f0Var.f11730q != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f11730q = arrayList2;
            arrayList2.addAll(f0Var.f11730q);
        }
        this.f11731r = f0Var.f11731r;
    }

    @NonNull
    private Fragment u(@NonNull Class<? extends Fragment> cls, @Nullable Bundle bundle) {
        j jVar = this.f11714a;
        if (jVar != null) {
            ClassLoader classLoader = this.f11715b;
            if (classLoader != null) {
                Fragment a10 = jVar.a(classLoader, cls.getName());
                if (bundle != null) {
                    a10.setArguments(bundle);
                }
                return a10;
            }
            throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
        }
        throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
    }

    public boolean A() {
        return this.f11716c.isEmpty();
    }

    @NonNull
    public f0 B(@NonNull Fragment fragment) {
        m(new a(3, fragment));
        return this;
    }

    @NonNull
    public f0 C(@IdRes int i10, @NonNull Fragment fragment) {
        return D(i10, fragment, (String) null);
    }

    @NonNull
    public f0 D(@IdRes int i10, @NonNull Fragment fragment, @Nullable String str) {
        if (i10 != 0) {
            x(i10, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    @NonNull
    public final f0 E(@IdRes int i10, @NonNull Class<? extends Fragment> cls, @Nullable Bundle bundle) {
        return F(i10, cls, bundle, (String) null);
    }

    @NonNull
    public final f0 F(@IdRes int i10, @NonNull Class<? extends Fragment> cls, @Nullable Bundle bundle, @Nullable String str) {
        return D(i10, u(cls, bundle), str);
    }

    @NonNull
    public f0 G(@NonNull Runnable runnable) {
        w();
        if (this.f11732s == null) {
            this.f11732s = new ArrayList<>();
        }
        this.f11732s.add(runnable);
        return this;
    }

    @NonNull
    @Deprecated
    public f0 H(boolean z10) {
        return Q(z10);
    }

    @NonNull
    @Deprecated
    public f0 I(@StringRes int i10) {
        this.f11727n = i10;
        this.f11728o = null;
        return this;
    }

    @NonNull
    @Deprecated
    public f0 J(@Nullable CharSequence charSequence) {
        this.f11727n = 0;
        this.f11728o = charSequence;
        return this;
    }

    @NonNull
    @Deprecated
    public f0 K(@StringRes int i10) {
        this.f11725l = i10;
        this.f11726m = null;
        return this;
    }

    @NonNull
    @Deprecated
    public f0 L(@Nullable CharSequence charSequence) {
        this.f11725l = 0;
        this.f11726m = charSequence;
        return this;
    }

    @NonNull
    public f0 M(@AnimRes @AnimatorRes int i10, @AnimRes @AnimatorRes int i11) {
        return N(i10, i11, 0, 0);
    }

    @NonNull
    public f0 N(@AnimRes @AnimatorRes int i10, @AnimRes @AnimatorRes int i11, @AnimRes @AnimatorRes int i12, @AnimRes @AnimatorRes int i13) {
        this.f11717d = i10;
        this.f11718e = i11;
        this.f11719f = i12;
        this.f11720g = i13;
        return this;
    }

    @NonNull
    public f0 O(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        m(new a(10, fragment, state));
        return this;
    }

    @NonNull
    public f0 P(@Nullable Fragment fragment) {
        m(new a(8, fragment));
        return this;
    }

    @NonNull
    public f0 Q(boolean z10) {
        this.f11731r = z10;
        return this;
    }

    @NonNull
    public f0 R(int i10) {
        this.f11721h = i10;
        return this;
    }

    @NonNull
    @Deprecated
    public f0 S(@StyleRes int i10) {
        return this;
    }

    @NonNull
    public f0 T(@NonNull Fragment fragment) {
        m(new a(5, fragment));
        return this;
    }

    @NonNull
    public f0 f(@IdRes int i10, @NonNull Fragment fragment) {
        x(i10, fragment, (String) null, 1);
        return this;
    }

    @NonNull
    public f0 g(@IdRes int i10, @NonNull Fragment fragment, @Nullable String str) {
        x(i10, fragment, str, 1);
        return this;
    }

    @NonNull
    public final f0 h(@IdRes int i10, @NonNull Class<? extends Fragment> cls, @Nullable Bundle bundle) {
        return f(i10, u(cls, bundle));
    }

    @NonNull
    public final f0 i(@IdRes int i10, @NonNull Class<? extends Fragment> cls, @Nullable Bundle bundle, @Nullable String str) {
        return g(i10, u(cls, bundle), str);
    }

    /* access modifiers changed from: package-private */
    public f0 j(@NonNull ViewGroup viewGroup, @NonNull Fragment fragment, @Nullable String str) {
        fragment.mContainer = viewGroup;
        return g(viewGroup.getId(), fragment, str);
    }

    @NonNull
    public f0 k(@NonNull Fragment fragment, @Nullable String str) {
        x(0, fragment, str, 1);
        return this;
    }

    @NonNull
    public final f0 l(@NonNull Class<? extends Fragment> cls, @Nullable Bundle bundle, @Nullable String str) {
        return k(u(cls, bundle), str);
    }

    /* access modifiers changed from: package-private */
    public void m(a aVar) {
        this.f11716c.add(aVar);
        aVar.f11736d = this.f11717d;
        aVar.f11737e = this.f11718e;
        aVar.f11738f = this.f11719f;
        aVar.f11739g = this.f11720g;
    }

    @NonNull
    public f0 n(@NonNull View view, @NonNull String str) {
        if (h0.f()) {
            String x02 = ViewCompat.x0(view);
            if (x02 != null) {
                if (this.f11729p == null) {
                    this.f11729p = new ArrayList<>();
                    this.f11730q = new ArrayList<>();
                } else if (this.f11730q.contains(str)) {
                    throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
                } else if (this.f11729p.contains(x02)) {
                    throw new IllegalArgumentException("A shared element with the source name '" + x02 + "' has already been added to the transaction.");
                }
                this.f11729p.add(x02);
                this.f11730q.add(str);
            } else {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
        }
        return this;
    }

    @NonNull
    public f0 o(@Nullable String str) {
        if (this.f11723j) {
            this.f11722i = true;
            this.f11724k = str;
            return this;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    @NonNull
    public f0 p(@NonNull Fragment fragment) {
        m(new a(7, fragment));
        return this;
    }

    public abstract int q();

    public abstract int r();

    public abstract void s();

    public abstract void t();

    @NonNull
    public f0 v(@NonNull Fragment fragment) {
        m(new a(6, fragment));
        return this;
    }

    @NonNull
    public f0 w() {
        if (!this.f11722i) {
            this.f11723j = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    /* access modifiers changed from: package-private */
    public void x(int i10, Fragment fragment, @Nullable String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            FragmentStrictMode.i(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 == null || str.equals(str3)) {
                fragment.mTag = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
        }
        if (i10 != 0) {
            if (i10 != -1) {
                int i12 = fragment.mFragmentId;
                if (i12 == 0 || i12 == i10) {
                    fragment.mFragmentId = i10;
                    fragment.mContainerId = i10;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
        }
        m(new a(i11, fragment));
    }

    @NonNull
    public f0 y(@NonNull Fragment fragment) {
        m(new a(4, fragment));
        return this;
    }

    public boolean z() {
        return this.f11723j;
    }
}
