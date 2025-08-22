package jf;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.b2;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.a;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.Objects;
import mb.d;
import ol.g;

public class c extends a {

    /* renamed from: c  reason: collision with root package name */
    private final f0<Integer> f67071c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final AppDataStoreDAO f67072d = AppDataStoreDAO.f56849d;

    public c(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(int i10) throws Exception {
        if (this.f67071c.f() != null && this.f67071c.f().intValue() != i10) {
            this.f67071c.n(Integer.valueOf(i10));
            i(i10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void g(int i10) throws Exception {
        AppCompatDelegate.c0(i10);
        e.u();
    }

    public void d() {
        z<Integer> k10 = this.f67072d.k();
        f0<Integer> f0Var = this.f67071c;
        Objects.requireNonNull(f0Var);
        k10.subscribe((g<? super Integer>) new b2(f0Var));
    }

    public LiveData<Integer> e() {
        return this.f67071c;
    }

    public void h(int i10) {
        io.reactivex.a.V(new a(this, i10)).N0(b.d()).r0(io.reactivex.android.schedulers.a.c()).K0(new b(i10));
        p.t().U(i10);
    }

    public void i(int i10) {
        this.f67072d.O0(i10);
    }
}
