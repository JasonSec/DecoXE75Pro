package com.tplink.tpm5.component.account.security.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.apps.network.cloud.c;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.account.guide.view.LoginGuideContainerActivity;
import com.tplink.tpm5.component.core.a;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.List;
import mb.d;

public class p extends a {

    /* renamed from: c  reason: collision with root package name */
    private final MeshNetworkManager f58984c = ((MeshNetworkManager) c.a(this.f60392b, MeshNetworkManager.class));

    /* renamed from: d  reason: collision with root package name */
    private final TCAccountRepository f58985d = ((TCAccountRepository) c.a(this.f60392b, TCAccountRepository.class));

    /* renamed from: e  reason: collision with root package name */
    private final TcMFAIntegratedRepository f58986e = ((TcMFAIntegratedRepository) c.a(this.f60392b, TcMFAIntegratedRepository.class));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f58987f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f58988g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f58989h = new SingleLiveEvent<>();

    /* renamed from: i  reason: collision with root package name */
    private String f58990i;

    public p(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f58987f.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f58987f.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        this.f58988g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f58988g.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f58988g.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f58988g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f58988g.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f58988g.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(b bVar) throws Exception {
        this.f58990i = null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean y(Boolean bool) throws Exception {
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            this.f58990i = LoginGuideContainerActivity.W;
        }
        return bool2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f58989h.n(Boolean.TRUE);
        this.f58986e.N1().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void F() {
        this.f58985d.t5();
    }

    public void G() {
        this.f58985d.G(this.f58985d.i1().getCountryCode()).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void H() {
        this.f58986e.A3(Boolean.TRUE, (Boolean) null, (Boolean) null);
    }

    public z<Boolean> j() {
        return this.f58986e.r().doOnSubscribe(new g(this)).map(new h(this));
    }

    public void k(List<z<?>> list) {
        z.mergeDelayError(list, 1).doFinally(new i(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void l(String str, String str2, String str3, int i10, String str4, boolean z10) {
        this.f58984c.K3(getApplication(), new TCAccountBean(str, str2), new ba.a(str4, i10, str3), z10).N0(io.reactivex.schedulers.b.d()).L0(new n(this), new o(this));
    }

    public void m() {
        this.f58985d.f5(TCAccountRepository.f56005v).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public LiveData<Boolean> n() {
        return this.f58989h;
    }

    public void o(String str, String str2) {
        this.f58986e.v(str, str2).N0(io.reactivex.schedulers.b.d()).L0(new l(this), new m(this));
    }

    public String p(@NonNull String str) {
        StringBuilder sb2;
        String str2;
        String[] split = str.split("@");
        if (split.length == 2 && split[0].length() >= 6) {
            sb2 = new StringBuilder();
            sb2.append(split[0].substring(0, 3));
            sb2.append("*****");
            String str3 = split[0];
            sb2.append(str3.substring(str3.length() - 3));
            sb2.append("@");
            str2 = split[1];
        } else if (split.length == 2 && split[0].length() >= 2) {
            sb2 = new StringBuilder();
            sb2.append(split[0].charAt(0));
            sb2.append("*****");
            String str4 = split[0];
            sb2.append(str4.substring(str4.length() - 1));
            sb2.append("@");
            str2 = split[1];
        } else if (split.length != 2 || split[0].length() <= 0) {
            return str;
        } else {
            sb2 = new StringBuilder();
            sb2.append(split[0].substring(1));
            sb2.append("*****");
            sb2.append("@");
            str2 = split[1];
        }
        sb2.append(str2);
        return sb2.toString();
    }

    public LiveData<Integer> q() {
        return this.f58987f;
    }

    public String r() {
        return this.f58990i;
    }

    public void s(String str, String str2) {
        this.f58986e.N0(str, str2).N0(io.reactivex.schedulers.b.d()).L0(new j(this), new k(this));
    }

    public LiveData<Boolean> t() {
        return this.f58985d.j5();
    }

    public LiveData<Integer> u() {
        return this.f58988g;
    }

    public void v() {
        this.f58987f.n(0);
        e.o(this.f58984c.j3(), false);
    }

    public boolean w() {
        return this.f58984c.f3();
    }
}
