package com.tplink.tpm5.component.more.cpe.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.RadioFrequencyResult;
import com.tplink.tpm5.component.more.cpe.repository.r;

public class l1 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final r f62237e = ((r) t.a(this.f60585c, f()));

    public l1(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ RadioFrequencyResult g(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (RadioFrequencyResult) kVar.c();
    }

    public LiveData<RadioFrequencyResult> d() {
        return r0.b(this.f62237e.f(), new k1());
    }

    public void e() {
        this.f62237e.g().subscribe();
    }

    /* access modifiers changed from: protected */
    public Class<? extends r> f() {
        return r.class;
    }
}
