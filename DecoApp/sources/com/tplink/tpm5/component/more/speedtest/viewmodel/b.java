package com.tplink.tpm5.component.more.speedtest.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;
import java.util.Iterator;

public class b extends h {

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f65370e = new SingleLiveEvent<>();

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f65371f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private SpeedTestServerResult f65372g;

    public b(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    public void c() {
        if (this.f65372g.isAutoSelect()) {
            this.f65372g.getSelectServerIdList().clear();
            this.f65372g.setServerId((String) null);
        }
    }

    public LiveData<Integer> d() {
        return this.f65370e;
    }

    public SpeedTestServerResult e() {
        return this.f65372g;
    }

    public LiveData<Boolean> f() {
        return this.f65371f;
    }

    public boolean g() {
        return this.f60585c.U7();
    }

    public void h() {
        boolean z10 = false;
        if (!g()) {
            Iterator<SpeedTestServerBean> it2 = this.f65372g.getServerList().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (TextUtils.equals(it2.next().getServerId(), this.f65372g.getServerId())) {
                        break;
                    }
                } else {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                this.f65372g.setServerId((String) null);
            } else {
                return;
            }
        } else if (this.f65372g.getSelectServerIdList().size() == 0) {
            this.f65372g.setAutoSelect(Boolean.TRUE);
            return;
        } else {
            Iterator<SpeedTestServerBean> it3 = this.f65372g.getSingleServerList().iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (TextUtils.equals(it3.next().getServerId(), this.f65372g.getSelectServerIdList().get(0))) {
                        break;
                    }
                } else {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                this.f65372g.getSelectServerIdList().clear();
            } else {
                return;
            }
        }
        this.f65372g.setAutoSelect(Boolean.TRUE);
    }

    public void i(int i10) {
        this.f65370e.n(Integer.valueOf(i10));
    }

    public void j(SpeedTestServerResult speedTestServerResult) {
        this.f65372g = speedTestServerResult;
    }

    public void k() {
        this.f65372g.setModeType("single");
        boolean z10 = true;
        if (this.f65372g.getSelectServerIdList().size() > 1) {
            this.f65372g.getSelectServerIdList().clear();
        }
        SpeedTestServerResult speedTestServerResult = this.f65372g;
        if (speedTestServerResult.getSelectServerIdList().size() == 1) {
            z10 = false;
        }
        speedTestServerResult.setAutoSelect(Boolean.valueOf(z10));
        this.f65371f.n(Boolean.TRUE);
    }
}
