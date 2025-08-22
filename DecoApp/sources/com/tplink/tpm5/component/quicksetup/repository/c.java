package com.tplink.tpm5.component.quicksetup.repository;

import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsCloudAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsEasyMeshAgentBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsEasyMeshAliasBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsEasyMeshBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.DeviceAliasBatchParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.EponymousParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsDiscoveredDeviceListParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsEasyMeshAgentParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsHeartBeatParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsMasterParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsMasterTryParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsModeParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsReplaceFapParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsSlaverParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsSlaverTryParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsSyncConfigParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsWanParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.DeviceAliasBatchResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.DiscoveredDeviceListResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.EponymousResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsEasyMeshControllerResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsLocationResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsReplaceFapResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsSlaverResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsSyncConfigResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsTssSyncResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsWifiStatusResult;
import io.reactivex.android.schedulers.a;
import io.reactivex.z;
import java.util.List;

public class c extends d {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static EponymousResult f76496a = new EponymousResult();

    protected c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w() throws Exception {
        ((MeshNetworkManager) com.tplink.apps.network.cloud.c.c(((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).g()).a(MeshNetworkManager.class)).M2();
    }

    public z<EponymousResult> A(EponymousParams eponymousParams) {
        return postRequestForGet(r.N1, eponymousParams, EponymousResult.class).N1().observeOn(a.c()).doOnNext(new a());
    }

    public z<QsSlaverResult> B(QsSlaverParams qsSlaverParams) {
        return postRequestForSet(r.K, qsSlaverParams, QsSlaverResult.class).N1().observeOn(a.c());
    }

    public z<QsMasterResult> C(QsMasterParams qsMasterParams, long j10) {
        return postRequestForSet(r.J, qsMasterParams, QsMasterResult.class, j10).P(new b(this)).N1().observeOn(a.c());
    }

    public io.reactivex.a D(QsWanParams qsWanParams) {
        return postRequestForSet(r.L1, qsWanParams, Boolean.class).t0();
    }

    public io.reactivex.a E() {
        return postRequestForSet(r.V8, null, Boolean.class).t0();
    }

    public io.reactivex.a F() {
        return postRequestForSet(r.U8, null, Boolean.class).t0();
    }

    public io.reactivex.a G(QsEasyMeshBean qsEasyMeshBean) {
        return postRequestForSet(r.N8, qsEasyMeshBean, Boolean.class).t0();
    }

    public io.reactivex.a H(QsEasyMeshBean qsEasyMeshBean) {
        return postRequestForSet(r.P8, qsEasyMeshBean, Boolean.class).t0();
    }

    public io.reactivex.a I(QsWanBean qsWanBean) {
        return postRequestForSet(r.I, new QsMasterTryParams(qsWanBean), Boolean.class).t0();
    }

    public io.reactivex.a J(QsSlaverTryParams qsSlaverTryParams) {
        return postRequestForSet(r.f56379o, qsSlaverTryParams, Boolean.class).t0();
    }

    public z<QsMasterResult> g(QsEasyMeshAgentParams qsEasyMeshAgentParams, long j10) {
        return postRequestForSet(r.X8, qsEasyMeshAgentParams, QsMasterResult.class, j10).N1();
    }

    public z<DiscoveredDeviceListResult> h(QsDiscoveredDeviceListParams qsDiscoveredDeviceListParams) {
        return postRequestForGet(r.O1, qsDiscoveredDeviceListParams, DiscoveredDeviceListResult.class).N1().observeOn(a.c());
    }

    public z<QsEasyMeshAgentBean> i() {
        return postRequestForGet(r.W8, null, QsEasyMeshAgentBean.class).N1();
    }

    public z<QsEasyMeshControllerResult> j() {
        return postRequestForGet(r.T8, null, QsEasyMeshControllerResult.class).N1();
    }

    public z<QsEasyMeshBean> k() {
        return postRequestForGet(r.O8, null, QsEasyMeshBean.class).N1();
    }

    public boolean l() {
        return this.mAppDataStoreDAO.u();
    }

    public EponymousResult m() {
        return f76496a;
    }

    public io.reactivex.a n(QsHeartBeatParams qsHeartBeatParams) {
        return postRequestForGet(r.M1, qsHeartBeatParams, Boolean.class).t0();
    }

    public z<InternetBean> o(QsModeParams qsModeParams) {
        return postRequestForGet(r.f56390p, qsModeParams, InternetBean.class).N1();
    }

    public z<QsLocationResult> p() {
        return postRequestForGet(r.f56368n, null, QsLocationResult.class).N1();
    }

    public z<QsTssSyncResult> q() {
        return postRequestForSet(r.R9, null, QsTssSyncResult.class).N1();
    }

    public z<QsNegotiationResult> r(QsModeParams qsModeParams) {
        return postRequestForGet(r.f56275f, qsModeParams, QsNegotiationResult.class).N1();
    }

    public z<QsReplaceFapResult> s(QsReplaceFapParams qsReplaceFapParams) {
        return postRequestForGet(r.W9, qsReplaceFapParams, QsReplaceFapResult.class).N1();
    }

    public z<QsSyncConfigResult> t(QsSyncConfigParams qsSyncConfigParams) {
        return postRequestForSet(r.f56510z9, qsSyncConfigParams, QsSyncConfigResult.class).N1();
    }

    public z<QsWifiStatusResult> u() {
        return postRequestForGet(r.A9, null, QsWifiStatusResult.class).N1();
    }

    public z<DeviceAliasBatchResult> x(List<DeviceAliasBatchParams.DeviceAliasBean> list, QsCloudAccountBean qsCloudAccountBean) {
        return postRequestForSet(r.P1, new DeviceAliasBatchParams(list, qsCloudAccountBean), DeviceAliasBatchResult.class, 60).N1().observeOn(a.c());
    }

    public void y() {
        this.appClient.A0();
    }

    public io.reactivex.a z(QsEasyMeshAliasBean qsEasyMeshAliasBean) {
        return postRequestForSet(r.Q8, qsEasyMeshAliasBean, QsEasyMeshAliasBean.class).t0();
    }
}
