package com.tplink.tpm5.base.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.s;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.w;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.basic.repo.app.TcProtocolIntegratedRepository;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.libtpinappmessaging.core.h;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.appearance.view.AppearanceSettingsActivity;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.account.iac.g;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import com.tplink.tpm5.component.core.lifecycle.g0;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import java.util.List;
import kotlin.Pair;
import kotlin.d1;
import kotlin.p;

public class e implements a.C0285a, a.c {

    /* renamed from: a  reason: collision with root package name */
    private com.tplink.tpm5.component.core.lifecycle.e f21636a;

    /* renamed from: b  reason: collision with root package name */
    private com.tplink.tpm5.component.core.lifecycle.b f21637b;

    /* renamed from: c  reason: collision with root package name */
    private g0 f21638c;

    /* renamed from: d  reason: collision with root package name */
    private qj.b f21639d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f21640e;

    class a implements a.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Application f21641a;

        /* renamed from: com.tplink.tpm5.base.lifecycle.e$a$a  reason: collision with other inner class name */
        class C0245a implements p<AppCompatDelegate> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Activity f21642a;

            C0245a(Activity activity) {
                this.f21642a = activity;
            }

            /* renamed from: a */
            public AppCompatDelegate getValue() {
                Activity activity = this.f21642a;
                return s.G1(activity, (androidx.appcompat.app.d) activity);
            }

            public boolean isInitialized() {
                return true;
            }
        }

        a(Application application) {
            this.f21641a = application;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void m(gm.a aVar, Activity activity, DialogInterface dialogInterface, int i10) {
            if (aVar == null) {
                activity.finish();
            } else {
                aVar.invoke();
            }
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void n(gm.a aVar, Fragment fragment, DialogInterface dialogInterface, int i10) {
            if (aVar == null && fragment.getActivity() != null) {
                fragment.requireActivity().finish();
            } else if (aVar != null) {
                aVar.invoke();
            }
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ d1 o(TPSnackBar.a aVar) {
            aVar.U(true);
            aVar.L(true);
            aVar.Q(-1);
            return null;
        }

        public void a(@NonNull View view, @Nullable String str) {
            String str2 = IAMPageId.PAGE_SECURITY;
            if (!str2.equals(str)) {
                str2 = IAMPageId.PAGE_HOME_SHIELD;
                if (!str2.equals(str)) {
                    String str3 = IAMPageId.PAGE_AVIRA_REPORT;
                    if (!str3.equals(str)) {
                        str3 = IAMPageId.PAGE_DPI_REPORT;
                        if (!str3.equals(str)) {
                            str3 = IAMPageId.PAGE_TM_REPORT;
                            if (!str3.equals(str)) {
                                str3 = IAMPageId.PAGE_SD_REPORT;
                                if (!str3.equals(str)) {
                                    return;
                                }
                            }
                        }
                    }
                    h.b0().C(str3, (ViewGroup) view);
                    return;
                }
            }
            h.b0().H(str2, (ViewGroup) view);
        }

        public void b(@NonNull Activity activity, @Nullable gm.a<d1> aVar) {
            new x2.b(activity, 2132017852).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new b(aVar, activity)).m(R.string.parent_control_discard_change_message).O();
        }

        public a.c c() {
            return d.f21644a;
        }

        public void d(@NonNull View view) {
        }

        @NonNull
        public Pair<Boolean, p<AppCompatDelegate>> e(@NonNull Activity activity) {
            return (!ik.b.i(activity) || !(activity instanceof androidx.appcompat.app.d)) ? new Pair<>(Boolean.FALSE, null) : new Pair<>(Boolean.TRUE, new C0245a(activity));
        }

        public void f(@NonNull View view, @Nullable gm.a<d1> aVar) {
            TPSnackBar.p(view, view.getContext().getString(R.string.manager_permission_toast), new d());
        }

        @NonNull
        public Integer g(@NonNull Activity activity) {
            return Integer.valueOf(R.id.toolbar);
        }

        public void h(@NonNull Fragment fragment, @Nullable gm.a<d1> aVar) {
            if (fragment.getContext() != null) {
                new x2.b(fragment.getContext(), 2132017852).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new c(aVar, fragment)).m(R.string.parent_control_discard_change_message).O();
            }
        }

        public boolean i(@Nullable String str, @Nullable String str2) {
            if (str == null) {
                return false;
            }
            return ExtensionsKt.C(this.f21641a, str, str2);
        }
    }

    class b implements a.e {
        b() {
        }

        @Nullable
        public Drawable a(@Nullable Context context, int i10) {
            return ik.b.e(context, i10);
        }

        public int b(@Nullable Context context, int i10) {
            return ik.b.c(context, i10);
        }

        public int d(@Nullable String str, boolean z10) {
            return z10 ? com.tplink.tpm5.util.extensions.b.q(str) : com.tplink.tpm5.util.extensions.b.r(str);
        }

        @Nullable
        public Integer e(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4) {
            int i10;
            if (bool.booleanValue()) {
                i10 = R.drawable.svg_client_block;
            } else if (bool2.booleanValue()) {
                i10 = R.drawable.svg_forbidden;
            } else if (bool3.booleanValue()) {
                i10 = R.drawable.svg_star;
            } else if (!bool4.booleanValue()) {
                return null;
            } else {
                i10 = R.drawable.svg_speed_limit;
            }
            return Integer.valueOf(i10);
        }

        @NonNull
        public String g(@Nullable Context context, int i10) {
            return ik.b.g(context, i10);
        }

        public Integer h(@Nullable String str) {
            return Integer.valueOf(com.tplink.tpm5.util.extensions.b.m(str));
        }

        public void i(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            if (fragment instanceof MaterialDatePicker) {
                w.d(fragmentManager, (MaterialDatePicker) fragment);
            }
        }

        public int j(@Nullable String str, boolean z10) {
            EnumIotCategoryType fromString = EnumIotCategoryType.fromString(str);
            return z10 ? com.tplink.tpm5.util.extensions.b.A(fromString) : com.tplink.tpm5.util.extensions.b.C(fromString);
        }
    }

    @EntryPoint
    @InstallIn({cl.a.class})
    interface c {
        qj.b e();
    }

    private static class d {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final e f21644a = new e((a) null);

        private d() {
        }
    }

    private e() {
        this.f21640e = false;
    }

    /* synthetic */ e(a aVar) {
        this();
    }

    public static void A(boolean z10) {
        d.f21644a.f21640e = z10;
    }

    private void B() {
        com.tplink.tpm5.component.core.lifecycle.b bVar = this.f21637b;
        if (bVar != null) {
            bVar.j();
            this.f21637b = null;
        }
    }

    private void C() {
        com.tplink.tpm5.component.core.lifecycle.e eVar = this.f21636a;
        if (eVar != null) {
            eVar.j();
            this.f21636a = null;
        }
    }

    private void D() {
        g0 g0Var = this.f21638c;
        if (g0Var != null) {
            g0Var.j();
            this.f21638c = null;
        }
    }

    public static void E(Application application) {
        com.tplink.apps.architecture.lifecycle.a.v(d.f21644a);
        com.tplink.apps.architecture.lifecycle.a.w(application);
    }

    public static void o(boolean z10, boolean z11) {
        if (d.f21644a.f21638c == null) {
            d.f21644a.f21638c = new g0();
        }
        d.f21644a.f21638c.d(z10, z11);
        d.f21644a.f21638c = null;
    }

    @Nullable
    public static Activity p() {
        return com.tplink.apps.architecture.lifecycle.a.f();
    }

    public static boolean q() {
        return com.tplink.apps.architecture.lifecycle.a.j();
    }

    public static boolean r() {
        return com.tplink.apps.architecture.lifecycle.a.k();
    }

    public static boolean s() {
        return d.f21644a.f21640e;
    }

    public static void u() {
        List<Activity> c10 = com.tplink.apps.architecture.lifecycle.a.c();
        for (int i10 = 0; i10 < c10.size(); i10++) {
            if (!(c10.get(i10) instanceof AppearanceSettingsActivity)) {
                c10.get(i10).recreate();
            }
        }
    }

    private void v() {
        if (this.f21637b == null) {
            this.f21637b = new com.tplink.tpm5.component.core.lifecycle.b();
        }
        this.f21637b.e();
    }

    private void w(mb.d dVar) {
        if (this.f21636a == null) {
            this.f21636a = new com.tplink.tpm5.component.core.lifecycle.e(dVar);
        }
        this.f21636a.e();
    }

    private void x() {
        if (!g0.f60632c) {
            if (this.f21638c == null) {
                this.f21638c = new g0();
            }
            this.f21638c.e();
        }
    }

    private void y(Context context) {
        if (this.f21639d == null) {
            this.f21639d = ((c) dagger.hilt.android.c.d(context, c.class)).e();
        }
    }

    public static void z(Application application) {
        com.tplink.apps.architecture.lifecycle.a.s(application, new a(application), new b());
        com.tplink.apps.architecture.lifecycle.a.p(d.f21644a);
    }

    public void a() {
        com.tplink.tpm5.component.core.lifecycle.b bVar = this.f21637b;
        if (bVar != null) {
            bVar.a();
        }
        g0 g0Var = this.f21638c;
        if (g0Var != null) {
            g0Var.a();
        }
        com.tplink.tpm5.component.core.lifecycle.e eVar = this.f21636a;
        if (eVar != null) {
            eVar.a();
        }
        qj.b bVar2 = this.f21639d;
        if (bVar2 != null) {
            bVar2.a();
        }
    }

    public void b(@NonNull BaseMvvmActivity<?> baseMvvmActivity, Bundle bundle) {
        if (baseMvvmActivity.getClass().isAssignableFrom(WelcomeActivity.class)) {
            v();
            x();
        }
        if (baseMvvmActivity.getClass().isAssignableFrom(MainActivity.class)) {
            v();
            w(AppCloudNetworkService.o());
        }
        if (baseMvvmActivity instanceof LoginActivity) {
            io.reactivex.a.V(new a()).N0(io.reactivex.schedulers.b.d()).J0();
            g.g();
        }
        com.tplink.tpm5.component.core.lifecycle.b bVar = this.f21637b;
        if (bVar != null) {
            bVar.b(baseMvvmActivity, bundle);
        }
        g0 g0Var = this.f21638c;
        if (g0Var != null) {
            g0Var.b(baseMvvmActivity, bundle);
        }
        com.tplink.tpm5.component.core.lifecycle.e eVar = this.f21636a;
        if (eVar != null) {
            eVar.b(baseMvvmActivity, bundle);
        }
        y(baseMvvmActivity);
        qj.b bVar2 = this.f21639d;
        if (bVar2 != null) {
            bVar2.b(baseMvvmActivity, bundle);
        }
    }

    public void c(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        if (str3 == null) {
            sk.c.k().u(str, str2);
        } else {
            sk.c.k().v(str, str2, str3);
        }
    }

    public void d(@NonNull Activity activity, @NonNull String str) {
        sk.c.k().y(str);
    }

    public void e() {
        com.tplink.tpm5.component.core.lifecycle.b bVar = this.f21637b;
        if (bVar != null) {
            bVar.e();
        }
        g0 g0Var = this.f21638c;
        if (g0Var != null) {
            g0Var.e();
        }
        com.tplink.tpm5.component.core.lifecycle.e eVar = this.f21636a;
        if (eVar != null) {
            eVar.e();
        }
        qj.b bVar2 = this.f21639d;
        if (bVar2 != null) {
            bVar2.e();
        }
    }

    public void f(@NonNull BaseMvvmActivity<?> baseMvvmActivity) {
        com.tplink.tpm5.component.core.lifecycle.b bVar = this.f21637b;
        if (bVar != null) {
            bVar.f(baseMvvmActivity);
        }
        g0 g0Var = this.f21638c;
        if (g0Var != null) {
            g0Var.f(baseMvvmActivity);
        }
        com.tplink.tpm5.component.core.lifecycle.e eVar = this.f21636a;
        if (eVar != null) {
            eVar.f(baseMvvmActivity);
        }
        qj.b bVar2 = this.f21639d;
        if (bVar2 != null) {
            bVar2.f(baseMvvmActivity);
        }
    }

    public void g(@NonNull BaseMvvmActivity<?> baseMvvmActivity) {
        qj.b bVar = this.f21639d;
        if (bVar != null) {
            bVar.g(baseMvvmActivity);
        }
        com.tplink.tpm5.component.core.lifecycle.e eVar = this.f21636a;
        if (eVar != null) {
            eVar.g(baseMvvmActivity);
        }
        g0 g0Var = this.f21638c;
        if (g0Var != null) {
            g0Var.g(baseMvvmActivity);
        }
        com.tplink.tpm5.component.core.lifecycle.b bVar2 = this.f21637b;
        if (bVar2 != null) {
            bVar2.g(baseMvvmActivity);
        }
        if (baseMvvmActivity.getClass().isAssignableFrom(MainActivity.class)) {
            C();
            B();
        }
        if (baseMvvmActivity.getClass().isAssignableFrom(WelcomeActivity.class)) {
            D();
        }
    }

    public void h(@NonNull BaseMvvmActivity<?> baseMvvmActivity, @Nullable Bundle bundle) {
        com.tplink.tpm5.component.core.lifecycle.b bVar = this.f21637b;
        if (bVar != null) {
            bVar.h(baseMvvmActivity, bundle);
        }
        g0 g0Var = this.f21638c;
        if (g0Var != null) {
            g0Var.h(baseMvvmActivity, bundle);
        }
        com.tplink.tpm5.component.core.lifecycle.e eVar = this.f21636a;
        if (eVar != null) {
            eVar.h(baseMvvmActivity, bundle);
        }
        qj.b bVar2 = this.f21639d;
        if (bVar2 != null) {
            bVar2.h(baseMvvmActivity, bundle);
        }
    }

    public void i(@NonNull Activity activity) {
        ((TcProtocolIntegratedRepository) com.tplink.apps.network.cloud.c.a(AppCloudNetworkService.o(), TcProtocolIntegratedRepository.class)).T2().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        com.tplink.tpm5.component.core.lifecycle.b bVar = this.f21637b;
        if (bVar != null) {
            bVar.i(activity);
        }
        g0 g0Var = this.f21638c;
        if (g0Var != null) {
            g0Var.i(activity);
        }
        com.tplink.tpm5.component.core.lifecycle.e eVar = this.f21636a;
        if (eVar != null) {
            eVar.i(activity);
        }
        y(activity);
        qj.b bVar2 = this.f21639d;
        if (bVar2 != null) {
            bVar2.i(activity);
        }
    }

    public void j() {
        qj.b bVar = this.f21639d;
        if (bVar != null) {
            bVar.j();
        }
        com.tplink.tpm5.component.core.lifecycle.e eVar = this.f21636a;
        if (eVar != null) {
            eVar.j();
        }
        g0 g0Var = this.f21638c;
        if (g0Var != null) {
            g0Var.j();
        }
        com.tplink.tpm5.component.core.lifecycle.b bVar2 = this.f21637b;
        if (bVar2 != null) {
            bVar2.j();
        }
    }

    public void l(@NonNull BaseMvvmActivity<?> baseMvvmActivity, Intent intent) {
        qj.b bVar;
        if (baseMvvmActivity.getClass().isAssignableFrom(MainActivity.class) && (bVar = this.f21639d) != null) {
            bVar.o(intent);
        }
    }

    public void m(@NonNull Fragment fragment, @NonNull String str) {
        sk.c.k().y(str);
    }
}
