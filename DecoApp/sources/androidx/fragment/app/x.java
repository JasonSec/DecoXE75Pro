package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import androidx.lifecycle.z0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

final class x extends u0 {

    /* renamed from: h  reason: collision with root package name */
    private static final String f11815h = "FragmentManager";

    /* renamed from: i  reason: collision with root package name */
    private static final w0.b f11816i = new a();

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, Fragment> f11817a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, x> f11818b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, z0> f11819c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final boolean f11820d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f11821e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11822f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f11823g = false;

    class a implements w0.b {
        a() {
        }

        @NonNull
        public <T extends u0> T a(@NonNull Class<T> cls) {
            return new x(true);
        }
    }

    x(boolean z10) {
        this.f11820d = z10;
    }

    private void e(@NonNull String str) {
        x xVar = this.f11818b.get(str);
        if (xVar != null) {
            xVar.onCleared();
            this.f11818b.remove(str);
        }
        z0 z0Var = this.f11819c.get(str);
        if (z0Var != null) {
            z0Var.a();
            this.f11819c.remove(str);
        }
    }

    @NonNull
    static x h(z0 z0Var) {
        return (x) new w0(z0Var, f11816i).a(x.class);
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull Fragment fragment) {
        if (this.f11823g) {
            if (FragmentManager.W0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (!this.f11817a.containsKey(fragment.mWho)) {
            this.f11817a.put(fragment.mWho, fragment);
            if (FragmentManager.W0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull Fragment fragment) {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        e(fragment.mWho);
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull String str) {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x.class != obj.getClass()) {
            return false;
        }
        x xVar = (x) obj;
        return this.f11817a.equals(xVar.f11817a) && this.f11818b.equals(xVar.f11818b) && this.f11819c.equals(xVar.f11819c);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment f(String str) {
        return this.f11817a.get(str);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public x g(@NonNull Fragment fragment) {
        x xVar = this.f11818b.get(fragment.mWho);
        if (xVar != null) {
            return xVar;
        }
        x xVar2 = new x(this.f11820d);
        this.f11818b.put(fragment.mWho, xVar2);
        return xVar2;
    }

    public int hashCode() {
        return (((this.f11817a.hashCode() * 31) + this.f11818b.hashCode()) * 31) + this.f11819c.hashCode();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Collection<Fragment> i() {
        return new ArrayList(this.f11817a.values());
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    @Nullable
    public w j() {
        if (this.f11817a.isEmpty() && this.f11818b.isEmpty() && this.f11819c.isEmpty()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f11818b.entrySet()) {
            w j10 = ((x) next.getValue()).j();
            if (j10 != null) {
                hashMap.put((String) next.getKey(), j10);
            }
        }
        this.f11822f = true;
        if (!this.f11817a.isEmpty() || !hashMap.isEmpty() || !this.f11819c.isEmpty()) {
            return new w(new ArrayList(this.f11817a.values()), hashMap, new HashMap(this.f11819c));
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public z0 k(@NonNull Fragment fragment) {
        z0 z0Var = this.f11819c.get(fragment.mWho);
        if (z0Var != null) {
            return z0Var;
        }
        z0 z0Var2 = new z0();
        this.f11819c.put(fragment.mWho, z0Var2);
        return z0Var2;
    }

    /* access modifiers changed from: package-private */
    public boolean l() {
        return this.f11821e;
    }

    /* access modifiers changed from: package-private */
    public void m(@NonNull Fragment fragment) {
        if (!this.f11823g) {
            if ((this.f11817a.remove(fragment.mWho) != null) && FragmentManager.W0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
            }
        } else if (FragmentManager.W0(2)) {
            Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
        }
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public void n(@Nullable w wVar) {
        this.f11817a.clear();
        this.f11818b.clear();
        this.f11819c.clear();
        if (wVar != null) {
            Collection<Fragment> b10 = wVar.b();
            if (b10 != null) {
                for (Fragment next : b10) {
                    if (next != null) {
                        this.f11817a.put(next.mWho, next);
                    }
                }
            }
            Map<String, w> a10 = wVar.a();
            if (a10 != null) {
                for (Map.Entry next2 : a10.entrySet()) {
                    x xVar = new x(this.f11820d);
                    xVar.n((w) next2.getValue());
                    this.f11818b.put((String) next2.getKey(), xVar);
                }
            }
            Map<String, z0> c10 = wVar.c();
            if (c10 != null) {
                this.f11819c.putAll(c10);
            }
        }
        this.f11822f = false;
    }

    /* access modifiers changed from: package-private */
    public void o(boolean z10) {
        this.f11823g = z10;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f11821e = true;
    }

    /* access modifiers changed from: package-private */
    public boolean p(@NonNull Fragment fragment) {
        if (!this.f11817a.containsKey(fragment.mWho)) {
            return true;
        }
        return this.f11820d ? this.f11821e : !this.f11822f;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<Fragment> it2 = this.f11817a.values().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it3 = this.f11818b.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it4 = this.f11819c.keySet().iterator();
        while (it4.hasNext()) {
            sb2.append(it4.next());
            if (it4.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
