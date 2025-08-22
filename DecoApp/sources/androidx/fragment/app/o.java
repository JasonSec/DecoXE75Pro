package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

class o {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f11792a = new CopyOnWriteArrayList<>();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final FragmentManager f11793b;

    private static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final FragmentManager.m f11794a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f11795b;

        a(@NonNull FragmentManager.m mVar, boolean z10) {
            this.f11794a = mVar;
            this.f11795b = z10;
        }
    }

    o(@NonNull FragmentManager fragmentManager) {
        this.f11793b = fragmentManager;
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().a(fragment, bundle, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.a(this.f11793b, fragment, bundle);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull Fragment fragment, boolean z10) {
        Context i10 = this.f11793b.J0().i();
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().b(fragment, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.b(this.f11793b, fragment, i10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().c(fragment, bundle, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.c(this.f11793b, fragment, bundle);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull Fragment fragment, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().d(fragment, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.d(this.f11793b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull Fragment fragment, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().e(fragment, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.e(this.f11793b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f(@NonNull Fragment fragment, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().f(fragment, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.f(this.f11793b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull Fragment fragment, boolean z10) {
        Context i10 = this.f11793b.J0().i();
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().g(fragment, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.g(this.f11793b, fragment, i10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().h(fragment, bundle, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.h(this.f11793b, fragment, bundle);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void i(@NonNull Fragment fragment, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().i(fragment, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.i(this.f11793b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void j(@NonNull Fragment fragment, @NonNull Bundle bundle, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().j(fragment, bundle, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.j(this.f11793b, fragment, bundle);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void k(@NonNull Fragment fragment, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().k(fragment, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.k(this.f11793b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void l(@NonNull Fragment fragment, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().l(fragment, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.l(this.f11793b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void m(@NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().m(fragment, view, bundle, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.m(this.f11793b, fragment, view, bundle);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void n(@NonNull Fragment fragment, boolean z10) {
        Fragment M0 = this.f11793b.M0();
        if (M0 != null) {
            M0.getParentFragmentManager().L0().n(fragment, true);
        }
        Iterator<a> it2 = this.f11792a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f11795b) {
                next.f11794a.n(this.f11793b, fragment);
            }
        }
    }

    public void o(@NonNull FragmentManager.m mVar, boolean z10) {
        this.f11792a.add(new a(mVar, z10));
    }

    public void p(@NonNull FragmentManager.m mVar) {
        synchronized (this.f11792a) {
            int size = this.f11792a.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                } else if (this.f11792a.get(i10).f11794a == mVar) {
                    this.f11792a.remove(i10);
                    break;
                } else {
                    i10++;
                }
            }
        }
    }
}
