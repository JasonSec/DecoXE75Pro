package com.tplink.tpm5.component.more.sms.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.more.sms.repository.bo.BoxType;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsBean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsBoxBean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsIdBean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsListResult;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsOverviewResult;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsSendResult;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2Bean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2NumBean;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsDeleteParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsListParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsMarkParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsSendParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2DeleteListParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2DeleteParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2LoadParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2MarkParams;
import com.tplink.tpm5.component.more.sms.repository.bo.result.SmsV2NewestResult;
import com.tplink.tpm5.component.more.sms.repository.bo.result.SmsV2NumMsgResult;
import com.tplink.tpm5.component.more.sms.repository.z;
import io.reactivex.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.TimeUnit;
import ol.g;
import ol.o;

public class w extends d {

    /* renamed from: i  reason: collision with root package name */
    private static final int f65017i = 1500;

    /* renamed from: j  reason: collision with root package name */
    private static final String f65018j = "smsModule";

    /* renamed from: k  reason: collision with root package name */
    private static final String f65019k = "smsV2Cache";

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<SmsOverviewResult>> f65020a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private final SingleLiveEvent<SmsSendResult> f65021b = new SingleLiveEvent<>();

    /* renamed from: c  reason: collision with root package name */
    private final Queue<SmsIdBean> f65022c = new ConcurrentLinkedDeque();

    /* renamed from: d  reason: collision with root package name */
    private final SmsBoxBean f65023d = new SmsBoxBean();

    /* renamed from: e  reason: collision with root package name */
    private final SmsBoxBean f65024e = new SmsBoxBean();

    /* renamed from: f  reason: collision with root package name */
    private b f65025f = null;

    /* renamed from: g  reason: collision with root package name */
    private SmsBean f65026g;

    /* renamed from: h  reason: collision with root package name */
    private z f65027h = new z();

    protected w(c cVar) {
        super(cVar);
        loadFromDatabase(f65019k, z.class).F(new z()).p1(new l(this));
    }

    private void A(SmsBoxBean smsBoxBean, String str, SmsListResult smsListResult) {
        for (SmsBean Z : smsListResult.getMessageList()) {
            if (Z(str, Z)) {
                smsBoxBean.setUpdateMore(false);
            }
        }
    }

    private List<SmsBean> C(String str, List<SmsBean> list) {
        ArrayList arrayList = new ArrayList();
        for (SmsBean next : list) {
            if (!Z(str, next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private void C0(SmsDeleteParams smsDeleteParams) {
        SmsBoxBean smsBoxBean = BoxType.IN_BOX.equals(smsDeleteParams.getBox()) ? this.f65024e : this.f65023d;
        for (Integer next : smsDeleteParams.getDeleteMessages()) {
            Iterator<SmsBean> it2 = smsBoxBean.getSmsList().iterator();
            while (it2.hasNext()) {
                if (it2.next().getId() == next.intValue()) {
                    it2.remove();
                }
            }
        }
    }

    private void H0(String str, Integer num, SmsV2NumMsgResult smsV2NumMsgResult) {
        if (num != null) {
            U(str).v(smsV2NumMsgResult.getMessageList(), smsV2NumMsgResult.getSum());
            if (!smsV2NumMsgResult.getMessageList().isEmpty()) {
                this.f65027h.B(new SmsV2NumBean(str, smsV2NumMsgResult.getMessageList().get(0), false));
                return;
            }
            return;
        }
        boolean m10 = U(str).m();
        z.a U = U(str);
        if (m10) {
            U.v(smsV2NumMsgResult.getMessageList(), smsV2NumMsgResult.getSum());
        } else {
            U.b(smsV2NumMsgResult.getMessageList(), smsV2NumMsgResult.getSum());
        }
    }

    private void I0(Integer num, SmsV2NewestResult smsV2NewestResult) {
        if (num == null && !this.f65027h.q()) {
            this.f65027h.c(smsV2NewestResult.getNumberInfoList(), smsV2NewestResult.getSum());
        } else {
            this.f65027h.C(smsV2NewestResult.getNumberInfoList(), smsV2NewestResult.getSum());
        }
    }

    private void N0() {
        b bVar = this.f65025f;
        if (bVar != null && !bVar.isDisposed()) {
            this.f65025f.dispose();
            this.f65025f = null;
        }
    }

    private void O0(SmsIdBean smsIdBean, SmsSendResult smsSendResult) {
        boolean z10 = true;
        if (!(smsSendResult.getStateCode() == 0 || smsSendResult.getStateCode() == 1)) {
            z10 = false;
        }
        this.f65027h.A(Integer.valueOf(smsIdBean.getId()), z10 ? null : Boolean.FALSE);
        if (smsSendResult.getStateCode() != 4) {
            Iterator<SmsIdBean> it2 = this.f65022c.iterator();
            while (it2.hasNext()) {
                if (it2.next().getId() == smsIdBean.getId()) {
                    it2.remove();
                    return;
                }
            }
        }
    }

    private void P0() {
        SmsBoxBean smsBoxBean = this.f65024e;
        if (smsBoxBean != null && smsBoxBean.getSmsList() != null) {
            int i10 = 0;
            for (SmsBean unread : this.f65024e.getSmsList()) {
                if (unread.getUnread()) {
                    i10++;
                }
            }
            this.f65020a.n(k.m(new SmsOverviewResult(i10)));
        }
    }

    private void Q0(SmsMarkParams smsMarkParams) {
        for (SmsBean next : this.f65024e.getSmsList()) {
            for (Integer intValue : smsMarkParams.getMarkReadMessages()) {
                if (next.getId() == intValue.intValue() && next.getUnread()) {
                    next.setUnread(false);
                }
            }
        }
        P0();
    }

    private void R0(SmsV2MarkParams smsV2MarkParams) {
        this.f65027h.s(smsV2MarkParams.getMarkMessagesNumberList());
    }

    private boolean Z(String str, SmsBean smsBean) {
        SmsBoxBean smsBoxBean = BoxType.IN_BOX.equals(str) ? this.f65024e : this.f65023d;
        if (smsBoxBean.getSmsList().isEmpty() || smsBean == null) {
            return false;
        }
        for (SmsBean id2 : smsBoxBean.getSmsList()) {
            if (id2.getId() == smsBean.getId()) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SmsListResult e0(SmsListParams smsListParams, SmsListResult smsListResult) throws Exception {
        F0(smsListParams.getBox(), smsListParams.getStartId(), smsListParams.getAmount(), smsListResult);
        if (BoxType.IN_BOX.equals(smsListParams.getBox())) {
            P0();
        }
        return smsListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SmsSendResult f0(SmsSendResult smsSendResult) throws Exception {
        if ((smsSendResult.getStateCode() == 0 || smsSendResult.getStateCode() == 1 || smsSendResult.getStateCode() == 2) && !Z(BoxType.OUT_BOX, this.f65026g)) {
            this.f65023d.getSmsList().add(0, this.f65026g);
        }
        return smsSendResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SmsV2NewestResult g0(SmsV2LoadParams smsV2LoadParams, SmsV2NewestResult smsV2NewestResult) throws Exception {
        I0(smsV2LoadParams.getStartId(), smsV2NewestResult);
        return smsV2NewestResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SmsV2NumMsgResult h0(SmsV2LoadParams smsV2LoadParams, SmsV2NumMsgResult smsV2NumMsgResult) throws Exception {
        H0(smsV2LoadParams.getPhoneNum(), smsV2LoadParams.getStartId(), smsV2NumMsgResult);
        return smsV2NumMsgResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SmsSendResult i0(SmsIdBean smsIdBean, SmsSendResult smsSendResult) throws Exception {
        O0(smsIdBean, smsSendResult);
        return smsSendResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean j0(SmsMarkParams smsMarkParams, Boolean bool) throws Exception {
        Q0(smsMarkParams);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean k0(SmsV2MarkParams smsV2MarkParams, Boolean bool) throws Exception {
        R0(smsV2MarkParams);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(z zVar) throws Exception {
        this.f65027h = zVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean m0(SmsDeleteParams smsDeleteParams, Boolean bool) throws Exception {
        C0(smsDeleteParams);
        P0();
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean n0(SmsV2DeleteParams smsV2DeleteParams, Boolean bool) throws Exception {
        if (smsV2DeleteParams.isDeleteAll()) {
            this.f65027h.d(smsV2DeleteParams.getPhoneNum());
        } else {
            this.f65027h.e(smsV2DeleteParams.getPhoneNum(), smsV2DeleteParams.getDeleteMessages());
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean o0(SmsV2DeleteListParams smsV2DeleteListParams, Boolean bool) throws Exception {
        this.f65027h.f(smsV2DeleteListParams.getPhoneNumList());
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0() throws Exception {
        saveToDatabase(f65019k, this.f65027h);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SmsIdBean q0(SmsSendParams smsSendParams, SmsIdBean smsIdBean) throws Exception {
        this.f65026g = new SmsBean(smsIdBean.getId(), smsSendParams.getContent(), smsSendParams.getTo(), smsSendParams.getTime());
        return smsIdBean;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ SmsIdBean r0(SmsIdBean smsIdBean) throws Exception {
        return smsIdBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(SmsSendParams smsSendParams, SmsIdBean smsIdBean) throws Exception {
        z(smsIdBean, smsSendParams);
        M0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 t0(int[] iArr, Long l10) throws Exception {
        SmsIdBean poll = this.f65022c.poll();
        iArr[0] = poll.getId();
        return Y(poll);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 u0(Throwable th2) throws Exception {
        return TMPException.isClientException(th2) ? io.reactivex.z.error(th2) : io.reactivex.z.just(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 w0(io.reactivex.z zVar) throws Exception {
        return zVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(int[] iArr, SmsSendResult smsSendResult) throws Exception {
        if (4 == smsSendResult.getStateCode()) {
            this.f65022c.add(new SmsIdBean(iArr[0]));
        }
        this.f65021b.n(smsSendResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(Throwable th2) throws Exception {
        this.f65021b.n(new SmsSendResult(3, 1));
    }

    private void z(SmsIdBean smsIdBean, SmsSendParams smsSendParams) {
        this.f65027h.b(new SmsV2NumBean(smsSendParams.getTo(), new SmsV2Bean(smsIdBean.getId(), smsSendParams.getContent(), BoxType.OUT_BOX, smsSendParams.getTime(), false, Boolean.TRUE), false));
        this.f65022c.add(smsIdBean);
    }

    public a A0(SmsV2MarkParams smsV2MarkParams) {
        return postRequestForSet(M(), smsV2MarkParams, Boolean.class, Boolean.class, Boolean.TRUE, (Callable) null, new v(this, smsV2MarkParams), (o) null, (String) null, (f0) null).t0();
    }

    public void B(int i10, String str) {
        z.a U = U(str);
        if (Objects.nonNull(U)) {
            U.d(Integer.valueOf(i10));
        }
    }

    public a B0(SmsDeleteParams smsDeleteParams) {
        return postRequestForSet(K(), smsDeleteParams, Boolean.class, Boolean.class, Boolean.TRUE, (Callable) null, new q(this, smsDeleteParams), (o) null, (String) null, (f0) null).t0();
    }

    public LiveData<SmsSendResult> D() {
        return this.f65021b;
    }

    public a D0(SmsV2DeleteParams smsV2DeleteParams) {
        return postRequestForSet(J(), smsV2DeleteParams, Boolean.class, Boolean.class, Boolean.TRUE, (Callable) null, new b(this, smsV2DeleteParams), (o) null, (String) null, (f0) null).t0();
    }

    /* access modifiers changed from: protected */
    public short E() {
        return r.f56487x8;
    }

    public a E0(SmsV2DeleteListParams smsV2DeleteListParams) {
        return postRequestForSet(I(), smsV2DeleteListParams, Boolean.class, Boolean.class, Boolean.TRUE, (Callable) null, new t(this, smsV2DeleteListParams), (o) null, (String) null, (f0) null).t0();
    }

    public SmsBoxBean F(String str) {
        return BoxType.IN_BOX.equals(str) ? this.f65024e : this.f65023d;
    }

    public void F0(String str, Integer num, int i10, SmsListResult smsListResult) {
        SmsBoxBean smsBoxBean = BoxType.IN_BOX.equals(str) ? this.f65024e : this.f65023d;
        if (num != null) {
            smsBoxBean.getSmsList().addAll(0, C(str, smsListResult.getMessageList()));
            if (!smsBoxBean.getSmsList().isEmpty()) {
                smsBoxBean.setStartId(smsBoxBean.getSmsList().get(0).getId());
            }
            if (smsListResult.getSum() > smsBoxBean.getSmsList().size()) {
                smsBoxBean.setUpdateMore(true);
            } else {
                smsBoxBean.setUpdateMore(smsListResult.getMore());
            }
            if (smsListResult.getMore()) {
                smsBoxBean.setPositionIndex(1);
            }
        } else if (smsBoxBean.isUpdateMore()) {
            if (smsBoxBean.getSmsList().size() <= i10 || smsListResult.getAmount() < i10) {
                smsBoxBean.setUpdateMore(false);
            } else {
                A(smsBoxBean, str, smsListResult);
            }
            smsBoxBean.getSmsList().addAll(smsBoxBean.getPositionIndex() * i10, C(str, smsListResult.getMessageList()));
            smsBoxBean.setPositionIncrease();
        } else {
            smsBoxBean.getSmsList().addAll(C(str, smsListResult.getMessageList()));
        }
        smsBoxBean.setMore(smsListResult.getMore());
    }

    /* access modifiers changed from: protected */
    public short G() {
        return r.R3;
    }

    public void G0() {
        a.V(new k(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public io.reactivex.z<SmsListResult> H(SmsListParams smsListParams) {
        return postRequestForGet(G(), smsListParams, SmsListResult.class, new u(this, smsListParams), (g<Throwable>) null, (String) null, (f0) null).N1();
    }

    /* access modifiers changed from: protected */
    public short I() {
        return r.B8;
    }

    /* access modifiers changed from: protected */
    public short J() {
        return r.A8;
    }

    public io.reactivex.z<SmsIdBean> J0(SmsSendParams smsSendParams) {
        return postRequestForSet(S(), smsSendParams, SmsIdBean.class, SmsIdBean.class, null, (Callable) null, new a(this, smsSendParams), (o) null, (String) null, (f0) null).N1();
    }

    /* access modifiers changed from: protected */
    public short K() {
        return r.T3;
    }

    public io.reactivex.z<SmsIdBean> K0(SmsSendParams smsSendParams) {
        return postRequestForSet(S(), smsSendParams, SmsIdBean.class, SmsIdBean.class, null, (Callable) null, new i(), (o) null, (String) null, (f0) null).N1();
    }

    /* access modifiers changed from: protected */
    public short L() {
        return r.U3;
    }

    public io.reactivex.z<SmsIdBean> L0(SmsSendParams smsSendParams) {
        return K0(smsSendParams).doOnNext(new n(this, smsSendParams));
    }

    /* access modifiers changed from: protected */
    public short M() {
        return r.f56509z8;
    }

    public void M0() {
        if (!this.f65022c.isEmpty()) {
            b bVar = this.f65025f;
            if (bVar == null || bVar.isDisposed()) {
                int[] iArr = {0};
                io.reactivex.z<R> repeatWhen = io.reactivex.z.timer(1500, TimeUnit.MILLISECONDS).flatMap(new c(this, iArr)).retryWhen(new d()).repeatWhen(new e());
                Queue<SmsIdBean> queue = this.f65022c;
                Objects.requireNonNull(queue);
                this.f65025f = repeatWhen.repeatUntil(new f(queue)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new g(this, iArr), new h(this));
            }
        }
    }

    /* access modifiers changed from: protected */
    public short N() {
        return r.f56498y8;
    }

    public LiveData<k<SmsOverviewResult>> O() {
        return this.f65020a;
    }

    public io.reactivex.z<SmsOverviewResult> P() {
        return postRequestForGet(Q(), null, SmsOverviewResult.class, this.f65020a).N1();
    }

    /* access modifiers changed from: protected */
    public short Q() {
        return r.Q3;
    }

    /* access modifiers changed from: protected */
    public short R() {
        return r.V3;
    }

    /* access modifiers changed from: protected */
    public short S() {
        return r.S3;
    }

    public io.reactivex.z<SmsSendResult> T(SmsIdBean smsIdBean) {
        return postRequestForGet(R(), smsIdBean, SmsSendResult.class, new s(this), (g<Throwable>) null, (String) null, (f0) null).N1();
    }

    public z.a U(String str) {
        return this.f65027h.i(str);
    }

    public z V() {
        return this.f65027h;
    }

    public io.reactivex.z<SmsV2NewestResult> W(SmsV2LoadParams smsV2LoadParams) {
        return postRequestForGet(E(), smsV2LoadParams, SmsV2NewestResult.class, new p(this, smsV2LoadParams), (g<Throwable>) null, (String) null, (f0) null).N1();
    }

    public io.reactivex.z<SmsV2NumMsgResult> X(SmsV2LoadParams smsV2LoadParams) {
        return postRequestForGet(N(), smsV2LoadParams, SmsV2NumMsgResult.class, new o(this, smsV2LoadParams), (g<Throwable>) null, (String) null, (f0) null).N1();
    }

    public io.reactivex.z<SmsSendResult> Y(SmsIdBean smsIdBean) {
        return postRequestForGet(R(), smsIdBean, SmsSendResult.class, new r(this, smsIdBean), (g<Throwable>) null, (String) null, (f0) null).N1();
    }

    public boolean a0(String str) {
        return BoxType.IN_BOX.equals(str) ? this.f65024e.isMore() || this.f65024e.isUpdateMore() : this.f65023d.isMore() || this.f65023d.isUpdateMore();
    }

    public boolean b0(String str) {
        return (BoxType.IN_BOX.equals(str) ? this.f65024e : this.f65023d).isUpdateMore();
    }

    public boolean c0(String str) {
        return U(str).k();
    }

    public boolean d0() {
        return this.f65027h.o();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f65018j;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        N0();
        super.onCleared();
    }

    public a z0(SmsMarkParams smsMarkParams) {
        return postRequestForSet(L(), smsMarkParams, Boolean.class, Boolean.class, Boolean.TRUE, (Callable) null, new j(this, smsMarkParams), (o) null, (String) null, (f0) null).t0();
    }
}
