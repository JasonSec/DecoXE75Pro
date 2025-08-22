package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kl.a;

class e0 {

    /* renamed from: e  reason: collision with root package name */
    private static final String f11701e = "FragmentManager";

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Fragment> f11702a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, c0> f11703b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, FragmentState> f11704c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private x f11705d;

    e0() {
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ArrayList<String> A() {
        synchronized (this.f11702a) {
            if (this.f11702a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f11702a.size());
            Iterator<Fragment> it2 = this.f11702a.iterator();
            while (it2.hasNext()) {
                Fragment next = it2.next();
                arrayList.add(next.mWho);
                if (FragmentManager.W0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.mWho + "): " + next);
                }
            }
            return arrayList;
        }
    }

    /* access modifiers changed from: package-private */
    public void B(@NonNull x xVar) {
        this.f11705d = xVar;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public FragmentState C(@NonNull String str, @Nullable FragmentState fragmentState) {
        return (FragmentState) (fragmentState != null ? this.f11704c.put(str, fragmentState) : this.f11704c.remove(str));
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull Fragment fragment) {
        if (!this.f11702a.contains(fragment)) {
            synchronized (this.f11702a) {
                this.f11702a.add(fragment);
            }
            fragment.mAdded = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f11703b.values().removeAll(Collections.singleton((Object) null));
    }

    /* access modifiers changed from: package-private */
    public boolean c(@NonNull String str) {
        return this.f11703b.get(str) != null;
    }

    /* access modifiers changed from: package-private */
    public void d(int i10) {
        for (c0 next : this.f11703b.values()) {
            if (next != null) {
                next.u(i10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        String str2 = str + "    ";
        if (!this.f11703b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (c0 next : this.f11703b.values()) {
                printWriter.print(str);
                if (next != null) {
                    Fragment k10 = next.k();
                    printWriter.println(k10);
                    k10.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f11702a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(a.f87086c);
                printWriter.println(this.f11702a.get(i10).toString());
            }
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment f(@NonNull String str) {
        c0 c0Var = this.f11703b.get(str);
        if (c0Var != null) {
            return c0Var.k();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment g(@IdRes int i10) {
        for (int size = this.f11702a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f11702a.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (c0 next : this.f11703b.values()) {
            if (next != null) {
                Fragment k10 = next.k();
                if (k10.mFragmentId == i10) {
                    return k10;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment h(@Nullable String str) {
        if (str != null) {
            for (int size = this.f11702a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f11702a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (c0 next : this.f11703b.values()) {
            if (next != null) {
                Fragment k10 = next.k();
                if (str.equals(k10.mTag)) {
                    return k10;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment i(@NonNull String str) {
        Fragment findFragmentByWho;
        for (c0 next : this.f11703b.values()) {
            if (next != null && (findFragmentByWho = next.k().findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public int j(@NonNull Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int indexOf = this.f11702a.indexOf(fragment);
        for (int i10 = indexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = this.f11702a.get(i10);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            indexOf++;
            if (indexOf >= this.f11702a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f11702a.get(indexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int k() {
        return this.f11703b.size();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<c0> l() {
        ArrayList arrayList = new ArrayList();
        for (c0 next : this.f11703b.values()) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<Fragment> m() {
        ArrayList arrayList = new ArrayList();
        Iterator<c0> it2 = this.f11703b.values().iterator();
        while (it2.hasNext()) {
            c0 next = it2.next();
            arrayList.add(next != null ? next.k() : null);
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ArrayList<FragmentState> n() {
        return new ArrayList<>(this.f11704c.values());
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public c0 o(@NonNull String str) {
        return this.f11703b.get(str);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<Fragment> p() {
        ArrayList arrayList;
        if (this.f11702a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f11702a) {
            arrayList = new ArrayList(this.f11702a);
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public x q() {
        return this.f11705d;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public FragmentState r(@NonNull String str) {
        return this.f11704c.get(str);
    }

    /* access modifiers changed from: package-private */
    public void s(@NonNull c0 c0Var) {
        Fragment k10 = c0Var.k();
        if (!c(k10.mWho)) {
            this.f11703b.put(k10.mWho, c0Var);
            if (k10.mRetainInstanceChangedWhileDetached) {
                if (k10.mRetainInstance) {
                    this.f11705d.b(k10);
                } else {
                    this.f11705d.m(k10);
                }
                k10.mRetainInstanceChangedWhileDetached = false;
            }
            if (FragmentManager.W0(2)) {
                Log.v("FragmentManager", "Added fragment to active set " + k10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void t(@NonNull c0 c0Var) {
        Fragment k10 = c0Var.k();
        if (k10.mRetainInstance) {
            this.f11705d.m(k10);
        }
        if (this.f11703b.put(k10.mWho, (Object) null) != null && FragmentManager.W0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + k10);
        }
    }

    /* access modifiers changed from: package-private */
    public void u() {
        Iterator<Fragment> it2 = this.f11702a.iterator();
        while (it2.hasNext()) {
            c0 c0Var = this.f11703b.get(it2.next().mWho);
            if (c0Var != null) {
                c0Var.m();
            }
        }
        for (c0 next : this.f11703b.values()) {
            if (next != null) {
                next.m();
                Fragment k10 = next.k();
                if (k10.mRemoving && !k10.isInBackStack()) {
                    if (k10.mBeingSaved && !this.f11704c.containsKey(k10.mWho)) {
                        next.s();
                    }
                    t(next);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void v(@NonNull Fragment fragment) {
        synchronized (this.f11702a) {
            this.f11702a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    /* access modifiers changed from: package-private */
    public void w() {
        this.f11703b.clear();
    }

    /* access modifiers changed from: package-private */
    public void x(@Nullable List<String> list) {
        this.f11702a.clear();
        if (list != null) {
            for (String next : list) {
                Fragment f10 = f(next);
                if (f10 != null) {
                    if (FragmentManager.W0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + next + "): " + f10);
                    }
                    a(f10);
                } else {
                    throw new IllegalStateException("No instantiated fragment for (" + next + ")");
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void y(@NonNull ArrayList<FragmentState> arrayList) {
        this.f11704c.clear();
        Iterator<FragmentState> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            FragmentState next = it2.next();
            this.f11704c.put(next.f11565b, next);
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ArrayList<String> z() {
        ArrayList<String> arrayList = new ArrayList<>(this.f11703b.size());
        for (c0 next : this.f11703b.values()) {
            if (next != null) {
                Fragment k10 = next.k();
                next.s();
                arrayList.add(k10.mWho);
                if (FragmentManager.W0(2)) {
                    Log.v("FragmentManager", "Saved state of " + k10 + a.f87086c + k10.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }
}
