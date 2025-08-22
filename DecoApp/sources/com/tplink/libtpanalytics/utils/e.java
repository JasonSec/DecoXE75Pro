package com.tplink.libtpanalytics.utils;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.d0;
import androidx.fragment.app.z;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public class e extends FragmentManager.m {

    /* renamed from: c  reason: collision with root package name */
    private static final String f55266c = "FragmentStateReceiver";

    /* renamed from: d  reason: collision with root package name */
    private static e f55267d;

    /* renamed from: e  reason: collision with root package name */
    private static final b f55268e = new a();
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<Fragment> f55269a = new WeakReference<>((Object) null);

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<b> f55270b = new ArrayList<>();

    class a implements b {
        a() {
        }

        public void a(Fragment fragment, Fragment fragment2) {
            String str = "";
            String simpleName = fragment != null ? fragment.getClass().getSimpleName() : str;
            if (fragment2 != null) {
                str = fragment2.getClass().getSimpleName();
            }
            k.c("last Fragment:" + simpleName + "  current Fragment:" + str);
        }

        public void b(Fragment fragment) {
        }
    }

    public interface b {
        void a(Fragment fragment, Fragment fragment2);

        void b(Fragment fragment);
    }

    private class c implements FragmentManager.o {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<FragmentManager> f55271a;

        public c(FragmentManager fragmentManager) {
            this.f55271a = new WeakReference<>(fragmentManager);
        }

        public void a() {
            Fragment fragment;
            if (this.f55271a.get() != null) {
                FragmentManager fragmentManager = this.f55271a.get();
                int size = fragmentManager.I0().size() - 1;
                while (true) {
                    if (size >= 0) {
                        if (fragmentManager.I0().get(size) != null && fragmentManager.I0().get(size).getView() != null) {
                            fragment = fragmentManager.I0().get(size);
                            break;
                        }
                        size--;
                    } else {
                        fragment = null;
                        break;
                    }
                }
                if (fragment != null && fragment != e.this.f55269a.get() && e.this.x(fragment)) {
                    e.this.z(fragment, false);
                }
            }
        }
    }

    private class d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<Fragment> f55273a;

        /* renamed from: b  reason: collision with root package name */
        private WeakReference<View> f55274b;

        /* renamed from: c  reason: collision with root package name */
        private int f55275c;

        public d(View view, Fragment fragment) {
            this.f55273a = new WeakReference<>(fragment);
            this.f55274b = new WeakReference<>(view);
            this.f55275c = view.getVisibility();
        }

        private void a(Fragment fragment) {
            if (fragment != null && fragment.getHost() != null) {
                for (Fragment next : fragment.getChildFragmentManager().I0()) {
                    if (e.this.x(next)) {
                        e.this.z(next, false);
                        a(next);
                    }
                }
            }
        }

        public void onGlobalLayout() {
            if (this.f55274b.get() != null && this.f55274b.get().getVisibility() != this.f55275c) {
                int visibility = this.f55274b.get().getVisibility();
                this.f55275c = visibility;
                if (visibility == 0) {
                    e.this.z(this.f55273a.get(), false);
                    a(this.f55273a.get());
                }
            }
        }
    }

    /* renamed from: com.tplink.libtpanalytics.utils.e$e  reason: collision with other inner class name */
    private class C0443e implements ViewPager.i {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<androidx.viewpager.widget.a> f55277a;

        public C0443e(androidx.viewpager.widget.a aVar) {
            this.f55277a = new WeakReference<>(aVar);
        }

        public void a(int i10) {
            e eVar;
            Fragment v10;
            androidx.viewpager.widget.a aVar = this.f55277a.get();
            if (aVar != null && i10 < aVar.e()) {
                if (aVar instanceof z) {
                    eVar = e.this;
                    v10 = ((z) aVar).v(i10);
                } else if (aVar instanceof d0) {
                    eVar = e.this;
                    v10 = ((d0) aVar).v(i10);
                } else {
                    return;
                }
                eVar.z(v10, false);
            }
        }

        public void b(int i10, float f10, int i11) {
        }

        public void c(int i10) {
        }
    }

    private void s(Fragment fragment, View view) {
        if (fragment != null && view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new d(view, fragment));
        }
    }

    private void t(Fragment fragment) {
        if (fragment != null && fragment.getHost() != null) {
            fragment.getChildFragmentManager().p(new c(fragment.getChildFragmentManager()));
        }
    }

    private void u(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            fragmentActivity.B0().p(new c(fragmentActivity.B0()));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: v */
    public void y(View view) {
        if (view != null && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i10 = 0;
            while (i10 < childCount) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    if (childAt instanceof ViewPager) {
                        ViewPager viewPager = (ViewPager) childAt;
                        if (((viewPager.getAdapter() instanceof z) || (viewPager.getAdapter() instanceof d0)) && viewPager.getAdapter() != null) {
                            viewPager.c(new C0443e(viewPager.getAdapter()));
                        }
                    }
                    y(childAt);
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public static e w() {
        if (f55267d == null) {
            synchronized (e.class) {
                if (f55267d == null) {
                    f55267d = new e();
                }
            }
        }
        return f55267d;
    }

    /* access modifiers changed from: private */
    public boolean x(Fragment fragment) {
        return fragment != null && !fragment.isHidden() && fragment.getUserVisibleHint() && fragment.getView() != null;
    }

    /* access modifiers changed from: private */
    public void z(Fragment fragment, boolean z10) {
        if (z10 || this.f55269a.get() == null || fragment == null || this.f55269a.get() != fragment) {
            Iterator<b> it2 = this.f55270b.iterator();
            while (it2.hasNext()) {
                b next = it2.next();
                next.b(fragment);
                next.a(this.f55269a.get(), fragment);
            }
            this.f55269a = new WeakReference<>(fragment);
        }
    }

    public void A(Activity activity) {
        View findViewById;
        if (activity != null && (activity instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            fragmentActivity.B0().B1(this, true);
            u(fragmentActivity);
            if (activity.getWindow() != null && (findViewById = activity.getWindow().getDecorView().findViewById(16908290)) != null) {
                findViewById.post(new d(this, findViewById));
            }
        }
    }

    public void B(b bVar) {
        if (bVar != null && !this.f55270b.contains(bVar)) {
            this.f55270b.add(bVar);
        }
    }

    public void C(Activity activity) {
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).B0().f2(this);
        }
    }

    public void D(b bVar) {
        if (bVar != null) {
            this.f55270b.remove(bVar);
        }
    }

    public void c(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        t(fragment);
    }

    public void i(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        boolean z10;
        Fragment fragment2 = fragment;
        while (true) {
            if (fragment2 == null) {
                z10 = true;
                break;
            } else if (!x(fragment2)) {
                z10 = false;
                break;
            } else {
                fragment2 = fragment2.getParentFragment();
            }
        }
        if (z10) {
            z(fragment, false);
        }
    }

    public void m(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        y(view);
        s(fragment, view);
    }
}
