package com.tplink.tpm5.component.core.lifecycle;

import androidx.appcompat.app.AppCompatDelegate;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.analysis.p;
import io.reactivex.schedulers.b;

public class g0 implements a.C0285a {

    /* renamed from: c  reason: collision with root package name */
    public static boolean f60632c = false;

    /* renamed from: a  reason: collision with root package name */
    private final AppDataStoreDAO f60633a = AppDataStoreDAO.f56849d;

    /* renamed from: b  reason: collision with root package name */
    private boolean f60634b = true;

    /* access modifiers changed from: private */
    public /* synthetic */ void k(boolean z10, boolean z11, Integer num) throws Exception {
        int intValue = num.intValue();
        if (intValue == -1) {
            n(z10, z11);
        } else if (intValue != 2) {
            m(false);
        } else {
            o(z10, z11);
        }
        p.t().T(num.intValue());
    }

    private void m(boolean z10) {
        if (AppCompatDelegate.v() != 1 && this.f60634b) {
            this.f60634b = false;
            AppCompatDelegate.c0(1);
            this.f60633a.O0(1);
            if (z10) {
                e.u();
            }
            this.f60634b = true;
        }
    }

    private void n(boolean z10, boolean z11) {
        if (z10) {
            m(z11);
        } else if (AppCompatDelegate.v() != -1 && this.f60634b) {
            this.f60634b = false;
            AppCompatDelegate.c0(-1);
            if (z11) {
                e.u();
            }
            this.f60634b = true;
        }
    }

    private void o(boolean z10, boolean z11) {
        if (z10) {
            m(z11);
        } else if (AppCompatDelegate.v() != 2 && this.f60634b) {
            this.f60634b = false;
            AppCompatDelegate.c0(2);
            if (z11) {
                e.u();
            }
            this.f60634b = true;
        }
    }

    public void d(boolean z10, boolean z11) {
        this.f60633a.k().subscribeOn(b.d()).observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new f0(this, z10, z11)).subscribe();
    }

    public void e() {
        f60632c = true;
        d(false, false);
    }
}
