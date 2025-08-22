package com.github.florent37.runtimepermission;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.github.florent37.runtimepermission.PermissionFragment;
import j2.c;
import j2.d;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class e {

    /* renamed from: i  reason: collision with root package name */
    private static final String f20327i = "PERMISSION_FRAGMENT_WEEEEE";

    /* renamed from: a  reason: collision with root package name */
    private final Reference<FragmentActivity> f20328a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f20329b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<j2.e> f20330c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final List<j2.a> f20331d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final List<c> f20332e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final List<j2.b> f20333f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final List<d> f20334g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final PermissionFragment.a f20335h = new a();

    class a implements PermissionFragment.a {
        a() {
        }

        public void a(List<String> list, List<String> list2, List<String> list3) {
            e.this.o(list, list2, list3);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f20337a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PermissionFragment f20338b;

        b(FragmentActivity fragmentActivity, PermissionFragment permissionFragment) {
            this.f20337a = fragmentActivity;
            this.f20338b = permissionFragment;
        }

        public void run() {
            this.f20337a.B0().u().k(this.f20338b, e.f20327i).r();
        }
    }

    public e(@Nullable FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            this.f20328a = new WeakReference(fragmentActivity);
        } else {
            this.f20328a = new WeakReference((Object) null);
        }
    }

    private boolean b(@NonNull Context context, @NonNull List<String> list) {
        for (String checkSelfPermission : list) {
            if (ContextCompat.checkSelfPermission(context, checkSelfPermission) == -1) {
                return false;
            }
        }
        return true;
    }

    public static e g(@Nullable Fragment fragment, String... strArr) {
        return h(fragment != null ? fragment.getActivity() : null, new String[0]).s(strArr);
    }

    public static e h(@Nullable FragmentActivity fragmentActivity, String... strArr) {
        return new e(fragmentActivity).s(strArr);
    }

    private List<String> i(@NonNull Context context) {
        return this.f20329b.isEmpty() ? b.a(context) : this.f20329b;
    }

    private void l(@NonNull List<String> list) {
        o(list, (List<String>) null, (List<String>) null);
    }

    /* access modifiers changed from: private */
    public void o(List<String> list, List<String> list2, List<String> list3) {
        c cVar = new c(this, list, list2, list3);
        if (cVar.i()) {
            for (j2.a a10 : this.f20331d) {
                a10.a(cVar);
            }
            for (d b10 : this.f20334g) {
                b10.b(cVar, cVar.b());
            }
        }
        if (cVar.g()) {
            for (j2.b a11 : this.f20333f) {
                a11.a(cVar);
            }
        }
        if (cVar.h()) {
            for (c a12 : this.f20332e) {
                a12.a(cVar);
            }
        }
        if (cVar.h() || cVar.g()) {
            for (d a13 : this.f20334g) {
                a13.a(cVar, cVar.c(), cVar.d());
            }
        }
        for (j2.e a14 : this.f20330c) {
            a14.a(cVar);
        }
    }

    public void c() {
        FragmentActivity fragmentActivity = this.f20328a.get();
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            List<String> i10 = i(fragmentActivity);
            if (i10.isEmpty() || b(fragmentActivity, i10)) {
                l(i10);
                return;
            }
            PermissionFragment permissionFragment = (PermissionFragment) fragmentActivity.B0().s0(f20327i);
            if (permissionFragment != null) {
                permissionFragment.p0(this.f20335h);
                return;
            }
            PermissionFragment o02 = PermissionFragment.o0(i10);
            o02.p0(this.f20335h);
            fragmentActivity.runOnUiThread(new b(fragmentActivity, o02));
        }
    }

    public void d(@Nullable d dVar) {
        p(dVar).c();
    }

    public void e(@Nullable j2.e eVar) {
        q(eVar).c();
    }

    public void f() {
    }

    public void j() {
        FragmentActivity fragmentActivity = this.f20328a.get();
        if (fragmentActivity != null) {
            fragmentActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", fragmentActivity.getPackageName(), (String) null)));
        }
    }

    public e k(@Nullable j2.a aVar) {
        if (aVar != null) {
            this.f20331d.add(aVar);
        }
        return this;
    }

    public e m(@Nullable j2.b bVar) {
        if (bVar != null) {
            this.f20333f.add(bVar);
        }
        return this;
    }

    public e n(@Nullable c cVar) {
        if (cVar != null) {
            this.f20332e.add(cVar);
        }
        return this;
    }

    public e p(@Nullable d dVar) {
        if (dVar != null) {
            this.f20334g.add(dVar);
        }
        return this;
    }

    public e q(@Nullable j2.e eVar) {
        if (eVar != null) {
            this.f20330c.add(eVar);
        }
        return this;
    }

    public e r(@Nullable List<String> list) {
        if (list != null) {
            this.f20329b.clear();
            this.f20329b.addAll(list);
        }
        return this;
    }

    public e s(@Nullable String... strArr) {
        return strArr != null ? r(Arrays.asList(strArr)) : this;
    }
}
