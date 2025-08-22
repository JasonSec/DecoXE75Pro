package com.tplink.tpm5.component.more.sms.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsOverviewResult;
import com.tplink.tpm5.component.more.sms.repository.w;
import org.jetbrains.annotations.NotNull;

public class z extends h {

    /* renamed from: e  reason: collision with root package name */
    private final w f65218e = ((w) t.a(this.f60585c, e()));

    public z(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    public LiveData<k<SmsOverviewResult>> c() {
        return this.f65218e.O();
    }

    public void d() {
        this.f65218e.P().subscribe();
    }

    /* access modifiers changed from: protected */
    public Class<? extends w> e() {
        return w.class;
    }

    public boolean f() {
        return this.f60585c.P7();
    }
}
