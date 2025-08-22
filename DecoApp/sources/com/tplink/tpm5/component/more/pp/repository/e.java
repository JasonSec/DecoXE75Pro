package com.tplink.tpm5.component.more.pp.repository;

import androidx.lifecycle.LiveData;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.more.firmware.viewmodel.a0;
import com.tplink.tpm5.component.more.pp.repository.bo.AcceptPpInfo;
import io.reactivex.a;
import io.reactivex.q;
import io.reactivex.z;
import java.util.Collections;
import java.util.Objects;
import kotlin.Pair;

public class e extends d {

    /* renamed from: b  reason: collision with root package name */
    private static final String f64376b = "clientFingEnableStatus";

    /* renamed from: c  reason: collision with root package name */
    private static final String f64377c = "privacyPolicy";

    /* renamed from: a  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f64378a;

    protected e(c cVar) {
        super(cVar);
        SingleLiveEvent2<Boolean> singleLiveEvent2 = new SingleLiveEvent2<>();
        this.f64378a = singleLiveEvent2;
        q<ResultType> loadFromDatabase = loadFromDatabase(f64376b, Boolean.class);
        Objects.requireNonNull(singleLiveEvent2);
        loadFromDatabase.p1(new a0(singleLiveEvent2));
    }

    private z<Integer> k() {
        return this.mAccountDataStoreDAO.j(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).z());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Pair o(Integer num, AcceptPpInfo acceptPpInfo) throws Exception {
        boolean z10 = false;
        boolean z11 = (acceptPpInfo == null || acceptPpInfo.getAcceptedPpList() == null || !acceptPpInfo.getAcceptedPpList().contains(AcceptPpInfo.PrivacyPolicy.FSECURE)) ? false : true;
        boolean z12 = (num.intValue() == 1 && !z11) || z11 || num.intValue() != 0;
        if (num.intValue() == 1 || z11) {
            z10 = true;
        }
        if (num.intValue() == 1 && !z11) {
            r().J0();
        } else if (z11) {
            u(true);
        }
        return new Pair(Boolean.valueOf(z12), Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean p(Boolean bool) throws Exception {
        return bool;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q() throws Exception {
        u(true);
    }

    /* access modifiers changed from: private */
    public void x(AcceptPpInfo acceptPpInfo) {
        y(acceptPpInfo != null && acceptPpInfo.isAcceptFingPp());
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f64377c;
    }

    public z<Pair<Boolean, Boolean>> i() {
        return z.zip(k(), j(), new d(this));
    }

    public z<AcceptPpInfo> j() {
        return postRequestForGet(r.X7, null, AcceptPpInfo.class).V(new a(this)).N1();
    }

    public z<Long> l() {
        return this.mNetworkDataStoreDAO.t();
    }

    public z<Boolean> m() {
        return this.mNetworkDataStoreDAO.u().map(new b());
    }

    public LiveData<Boolean> n() {
        return this.f64378a;
    }

    public a r() {
        AcceptPpInfo acceptPpInfo = new AcceptPpInfo();
        acceptPpInfo.setAcceptedPpList(Collections.singletonList(AcceptPpInfo.PrivacyPolicy.FSECURE));
        return s(acceptPpInfo).M(new c(this));
    }

    public a s(AcceptPpInfo acceptPpInfo) {
        return postRequestForSet(r.Y7, acceptPpInfo, Boolean.class).t0();
    }

    public void t(String str) {
        this.mAccountDataStoreDAO.H(((c) this.networkContext).g().d().getAccountId(), str, true);
    }

    public void u(boolean z10) {
        this.mAccountDataStoreDAO.H(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).z(), z10);
    }

    public void v(long j10) {
        this.mNetworkDataStoreDAO.I0(j10);
    }

    public void w(boolean z10) {
        this.mNetworkDataStoreDAO.J0(z10);
    }

    public void y(boolean z10) {
        saveToDatabase(f64376b, Boolean.valueOf(z10));
        this.f64378a.n(Boolean.valueOf(z10));
    }
}
