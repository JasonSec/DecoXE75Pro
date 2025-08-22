package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.Lifecycle;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintWriter;
import java.util.ArrayList;

final class a extends f0 implements FragmentManager.j, FragmentManager.p {
    private static final String R = "FragmentManager";
    final FragmentManager N;
    boolean O;
    int P;
    boolean Q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    a(@NonNull FragmentManager fragmentManager) {
        super(fragmentManager.G0(), fragmentManager.J0() != null ? fragmentManager.J0().i().getClassLoader() : null);
        this.P = -1;
        this.Q = false;
        this.N = fragmentManager;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    a(@NonNull a aVar) {
        super(aVar.N.G0(), aVar.N.J0() != null ? aVar.N.J0().i().getClassLoader() : null, aVar);
        this.P = -1;
        this.Q = false;
        this.N = aVar.N;
        this.O = aVar.O;
        this.P = aVar.P;
        this.Q = aVar.Q;
    }

    public boolean A() {
        return this.f11716c.isEmpty();
    }

    @NonNull
    public f0 B(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.N) {
            return super.B(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @NonNull
    public f0 O(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        if (fragment.mFragmentManager != this.N) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.N);
        } else if (state == Lifecycle.State.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + " after the Fragment has been created");
        } else if (state != Lifecycle.State.DESTROYED) {
            return super.O(fragment, state);
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
    }

    @NonNull
    public f0 P(@Nullable Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.mFragmentManager) == null || fragmentManager == this.N) {
            return super.P(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @NonNull
    public f0 T(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.N) {
            return super.T(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* access modifiers changed from: package-private */
    public void U(int i10) {
        if (this.f11722i) {
            if (FragmentManager.W0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f11716c.size();
            for (int i11 = 0; i11 < size; i11++) {
                f0.a aVar = this.f11716c.get(i11);
                Fragment fragment = aVar.f11734b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (FragmentManager.W0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f11734b + " to " + aVar.f11734b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void V() {
        int size = this.f11716c.size() - 1;
        while (size >= 0) {
            f0.a aVar = this.f11716c.get(size);
            if (aVar.f11735c) {
                if (aVar.f11733a == 8) {
                    aVar.f11735c = false;
                    this.f11716c.remove(size - 1);
                    size--;
                } else {
                    int i10 = aVar.f11734b.mContainerId;
                    aVar.f11733a = 2;
                    aVar.f11735c = false;
                    for (int i11 = size - 1; i11 >= 0; i11--) {
                        f0.a aVar2 = this.f11716c.get(i11);
                        if (aVar2.f11735c && aVar2.f11734b.mContainerId == i10) {
                            this.f11716c.remove(i11);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* access modifiers changed from: package-private */
    public int W(boolean z10) {
        if (!this.O) {
            if (FragmentManager.W0(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new l0("FragmentManager"));
                X("  ", printWriter);
                printWriter.close();
            }
            this.O = true;
            this.P = this.f11722i ? this.N.r() : -1;
            this.N.h0(this, z10);
            return this.P;
        }
        throw new IllegalStateException("commit already called");
    }

    public void X(String str, PrintWriter printWriter) {
        Y(str, printWriter, true);
    }

    public void Y(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f11724k);
            printWriter.print(" mIndex=");
            printWriter.print(this.P);
            printWriter.print(" mCommitted=");
            printWriter.println(this.O);
            if (this.f11721h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f11721h));
            }
            if (!(this.f11717d == 0 && this.f11718e == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f11717d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f11718e));
            }
            if (!(this.f11719f == 0 && this.f11720g == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f11719f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f11720g));
            }
            if (!(this.f11725l == 0 && this.f11726m == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f11725l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f11726m);
            }
            if (!(this.f11727n == 0 && this.f11728o == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f11727n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f11728o);
            }
        }
        if (!this.f11716c.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f11716c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f0.a aVar = this.f11716c.get(i10);
                switch (aVar.f11733a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + aVar.f11733a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i10);
                printWriter.print(kl.a.f87086c);
                printWriter.print(str2);
                printWriter.print(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                printWriter.println(aVar.f11734b);
                if (z10) {
                    if (!(aVar.f11736d == 0 && aVar.f11737e == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f11736d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f11737e));
                    }
                    if (aVar.f11738f != 0 || aVar.f11739g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f11738f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f11739g));
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void Z() {
        FragmentManager fragmentManager;
        int size = this.f11716c.size();
        for (int i10 = 0; i10 < size; i10++) {
            f0.a aVar = this.f11716c.get(i10);
            Fragment fragment = aVar.f11734b;
            if (fragment != null) {
                fragment.mBeingSaved = this.Q;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f11721h);
                fragment.setSharedElementNames(this.f11729p, this.f11730q);
            }
            switch (aVar.f11733a) {
                case 1:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.V1(fragment, false);
                    this.N.n(fragment);
                    continue;
                case 3:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.C1(fragment);
                    continue;
                case 4:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.T0(fragment);
                    continue;
                case 5:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.V1(fragment, false);
                    this.N.c2(fragment);
                    continue;
                case 6:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.E(fragment);
                    continue;
                case 7:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.V1(fragment, false);
                    this.N.t(fragment);
                    continue;
                case 8:
                    fragmentManager = this.N;
                    break;
                case 9:
                    fragmentManager = this.N;
                    fragment = null;
                    break;
                case 10:
                    this.N.X1(fragment, aVar.f11741i);
                    continue;
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f11733a);
            }
            fragmentManager.Y1(fragment);
        }
    }

    public boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (FragmentManager.W0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f11722i) {
            return true;
        }
        this.N.m(this);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void a0() {
        FragmentManager fragmentManager;
        for (int size = this.f11716c.size() - 1; size >= 0; size--) {
            f0.a aVar = this.f11716c.get(size);
            Fragment fragment = aVar.f11734b;
            if (fragment != null) {
                fragment.mBeingSaved = this.Q;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.O1(this.f11721h));
                fragment.setSharedElementNames(this.f11730q, this.f11729p);
            }
            switch (aVar.f11733a) {
                case 1:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.V1(fragment, true);
                    this.N.C1(fragment);
                    continue;
                case 3:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.n(fragment);
                    continue;
                case 4:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.c2(fragment);
                    continue;
                case 5:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.V1(fragment, true);
                    this.N.T0(fragment);
                    continue;
                case 6:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.t(fragment);
                    continue;
                case 7:
                    fragment.setAnimations(aVar.f11736d, aVar.f11737e, aVar.f11738f, aVar.f11739g);
                    this.N.V1(fragment, true);
                    this.N.E(fragment);
                    continue;
                case 8:
                    fragmentManager = this.N;
                    fragment = null;
                    break;
                case 9:
                    fragmentManager = this.N;
                    break;
                case 10:
                    this.N.X1(fragment, aVar.f11740h);
                    continue;
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f11733a);
            }
            fragmentManager.Y1(fragment);
        }
    }

    @Nullable
    public CharSequence b() {
        return this.f11725l != 0 ? this.N.J0().i().getText(this.f11725l) : this.f11726m;
    }

    /* access modifiers changed from: package-private */
    public Fragment b0(ArrayList<Fragment> arrayList, Fragment fragment) {
        ArrayList<Fragment> arrayList2 = arrayList;
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f11716c.size()) {
            f0.a aVar = this.f11716c.get(i10);
            int i11 = aVar.f11733a;
            if (i11 != 1) {
                if (i11 == 2) {
                    Fragment fragment3 = aVar.f11734b;
                    int i12 = fragment3.mContainerId;
                    boolean z10 = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = arrayList2.get(size);
                        if (fragment4.mContainerId == i12) {
                            if (fragment4 == fragment3) {
                                z10 = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.f11716c.add(i10, new f0.a(9, fragment4, true));
                                    i10++;
                                    fragment2 = null;
                                }
                                f0.a aVar2 = new f0.a(3, fragment4, true);
                                aVar2.f11736d = aVar.f11736d;
                                aVar2.f11738f = aVar.f11738f;
                                aVar2.f11737e = aVar.f11737e;
                                aVar2.f11739g = aVar.f11739g;
                                this.f11716c.add(i10, aVar2);
                                arrayList2.remove(fragment4);
                                i10++;
                            }
                        }
                    }
                    if (z10) {
                        this.f11716c.remove(i10);
                        i10--;
                    } else {
                        aVar.f11733a = 1;
                        aVar.f11735c = true;
                        arrayList2.add(fragment3);
                    }
                } else if (i11 == 3 || i11 == 6) {
                    arrayList2.remove(aVar.f11734b);
                    Fragment fragment5 = aVar.f11734b;
                    if (fragment5 == fragment2) {
                        this.f11716c.add(i10, new f0.a(9, fragment5));
                        i10++;
                        fragment2 = null;
                    }
                } else if (i11 != 7) {
                    if (i11 == 8) {
                        this.f11716c.add(i10, new f0.a(9, fragment2, true));
                        aVar.f11735c = true;
                        i10++;
                        fragment2 = aVar.f11734b;
                    }
                }
                i10++;
            }
            arrayList2.add(aVar.f11734b);
            i10++;
        }
        return fragment2;
    }

    public int c() {
        return this.f11727n;
    }

    public void c0() {
        if (this.f11732s != null) {
            for (int i10 = 0; i10 < this.f11732s.size(); i10++) {
                this.f11732s.get(i10).run();
            }
            this.f11732s = null;
        }
    }

    public int d() {
        return this.f11725l;
    }

    /* access modifiers changed from: package-private */
    public Fragment d0(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f11716c.size() - 1; size >= 0; size--) {
            f0.a aVar = this.f11716c.get(size);
            int i10 = aVar.f11733a;
            if (i10 != 1) {
                if (i10 != 3) {
                    switch (i10) {
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f11734b;
                            break;
                        case 10:
                            aVar.f11741i = aVar.f11740h;
                            break;
                    }
                }
                arrayList.add(aVar.f11734b);
            }
            arrayList.remove(aVar.f11734b);
        }
        return fragment;
    }

    @Nullable
    public CharSequence e() {
        return this.f11727n != 0 ? this.N.J0().i().getText(this.f11727n) : this.f11728o;
    }

    public int getId() {
        return this.P;
    }

    @Nullable
    public String getName() {
        return this.f11724k;
    }

    public int q() {
        return W(false);
    }

    public int r() {
        return W(true);
    }

    public void s() {
        w();
        this.N.k0(this, false);
    }

    public void t() {
        w();
        this.N.k0(this, true);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.P >= 0) {
            sb2.append(" #");
            sb2.append(this.P);
        }
        if (this.f11724k != null) {
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(this.f11724k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    @NonNull
    public f0 v(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.N) {
            return super.v(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* access modifiers changed from: package-private */
    public void x(int i10, Fragment fragment, @Nullable String str, int i11) {
        super.x(i10, fragment, str, i11);
        fragment.mFragmentManager = this.N;
    }

    @NonNull
    public f0 y(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.N) {
            return super.y(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }
}
