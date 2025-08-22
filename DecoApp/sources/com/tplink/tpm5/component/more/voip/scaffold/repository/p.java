package com.tplink.tpm5.component.more.voip.scaffold.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallBlockingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallForwardingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallLogBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DndBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.NumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.OutgoingType;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RuleBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.SpecifyNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.CallLogModifyParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.CallLogParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.CallLogRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.RuleRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailUnreadListParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogRemoveResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogUnreadResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.NumberIdResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.NumberRemoveResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.RuleIdRemoveResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.RuleIdResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;

public class p extends d {

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<CallBlockingBean>> f68855a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<CallForwardingBean>> f68856b = new f0<>();

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<DndBean>> f68857c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<CallLogResult>> f68858d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private final f0<k<CallLogUnreadResult>> f68859e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private CallBlockingBean f68860f;

    /* renamed from: g  reason: collision with root package name */
    private CallForwardingBean f68861g;

    /* renamed from: h  reason: collision with root package name */
    private CallLogResult f68862h;

    protected p(c cVar) {
        super(cVar);
    }

    private boolean I(String str, String str2) {
        if (!"incoming".equals(str)) {
            return OutgoingType.SPECIFY_NUMBER.equals(str2) ? (this.f68860f.getOutgoing() == null || this.f68860f.getOutgoing().getSpecifyNumber() == null || this.f68860f.getOutgoing().getSpecifyNumber().getNumberList() == null) ? false : true : (this.f68860f.getOutgoing() == null || this.f68860f.getOutgoing().getSpecifyPrefix() == null || this.f68860f.getOutgoing().getSpecifyPrefix().getNumberList() == null) ? false : true;
        }
        if (OutgoingType.SPECIFY_NUMBER.equals(str2)) {
            return (this.f68860f.getIncoming() == null || this.f68860f.getIncoming().getSpecifyNumber() == null || this.f68860f.getIncoming().getSpecifyNumber().getNumberList() == null) ? false : true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallBlockingBean J(NumberParams numberParams, NumberIdResult numberIdResult) throws Exception {
        m0(numberParams, numberIdResult);
        return this.f68860f;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallForwardingBean K(RuleBean ruleBean, RuleIdResult ruleIdResult) throws Exception {
        n0(ruleBean, ruleIdResult);
        return this.f68861g;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallLogResult L(Boolean bool) throws Exception {
        synchronized (this.f68862h.getCallLogList()) {
            this.f68862h.getCallLogList().clear();
        }
        return this.f68862h;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallBlockingBean M(CallBlockingBean callBlockingBean) throws Exception {
        this.f68860f = callBlockingBean;
        return callBlockingBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallForwardingBean N(CallForwardingBean callForwardingBean) throws Exception {
        this.f68861g = callForwardingBean;
        return callForwardingBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallLogResult O(CallLogResult callLogResult) throws Exception {
        this.f68862h = callLogResult;
        return callLogResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallBlockingBean P(NumberParams numberParams, Boolean bool) throws Exception {
        p0(numberParams);
        return this.f68860f;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallForwardingBean Q(RuleBean ruleBean, Boolean bool) throws Exception {
        q0(ruleBean);
        return this.f68861g;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallLogResult R(List list, Boolean bool) throws Exception {
        b0(list);
        return this.f68862h;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallBlockingBean S(NumberParams numberParams, NumberRemoveResult numberRemoveResult) throws Exception {
        r0(numberParams, numberRemoveResult);
        return this.f68860f;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallForwardingBean T(RuleRemoveParams ruleRemoveParams, RuleIdRemoveResult ruleIdRemoveResult) throws Exception {
        s0(ruleRemoveParams, ruleIdRemoveResult);
        return this.f68861g;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallLogResult U(List list, CallLogRemoveResult callLogRemoveResult) throws Exception {
        o0(list, callLogRemoveResult);
        return this.f68862h;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallBlockingBean V(CallBlockingBean callBlockingBean, Boolean bool) throws Exception {
        t0(callBlockingBean);
        return this.f68860f;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CallBlockingBean W(Throwable th2) throws Exception {
        return this.f68860f;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DndBean X(DndBean dndBean, Boolean bool) throws Exception {
        return dndBean;
    }

    private void b0(List<String> list) {
        for (String next : list) {
            synchronized (this.f68862h.getCallLogList()) {
                for (CallLogBean next2 : this.f68862h.getCallLogList()) {
                    if (next2.getId().contains(next)) {
                        next2.setStatus("read");
                    }
                }
            }
        }
    }

    private void f0(List<String> list) {
        for (String next : list) {
            Iterator<NumberBean> it2 = this.f68860f.getIncoming().getSpecifyNumber().getNumberList().iterator();
            while (it2.hasNext()) {
                if (next.equals(it2.next().getId())) {
                    it2.remove();
                }
            }
        }
    }

    private void g0(List<String> list) {
        for (String next : list) {
            Iterator<NumberBean> it2 = this.f68860f.getOutgoing().getSpecifyNumber().getNumberList().iterator();
            while (it2.hasNext()) {
                if (next.equals(it2.next().getId())) {
                    it2.remove();
                }
            }
        }
    }

    private void h0(List<String> list) {
        for (String next : list) {
            Iterator<NumberBean> it2 = this.f68860f.getOutgoing().getSpecifyPrefix().getNumberList().iterator();
            while (it2.hasNext()) {
                if (next.equals(it2.next().getId())) {
                    it2.remove();
                }
            }
        }
    }

    private void i0(List<String> list) {
        for (String next : list) {
            Iterator<RuleBean> it2 = this.f68861g.getRuleList().iterator();
            while (it2.hasNext()) {
                if (next.equals(it2.next().getRuleID())) {
                    it2.remove();
                }
            }
        }
    }

    private void k0(NumberParams numberParams, List<NumberBean> list) {
        for (NumberBean next : list) {
            if (numberParams.getId().equals(next.getId())) {
                next.setNumber(numberParams.getNumber());
            }
        }
    }

    private void m0(NumberParams numberParams, NumberIdResult numberIdResult) {
        NumberBean numberBean;
        SpecifyNumberBean specifyNumber;
        if (numberParams != null && this.f68860f != null && numberIdResult != null && I(numberParams.getType(), numberParams.getIncomingType())) {
            if ("incoming".equals(numberParams.getType())) {
                if (OutgoingType.SPECIFY_NUMBER.equals(numberParams.getIncomingType())) {
                    numberBean = new NumberBean(numberIdResult.getId(), numberParams.getNumber());
                    specifyNumber = this.f68860f.getIncoming().getSpecifyNumber();
                } else {
                    return;
                }
            } else if ("outgoing".equals(numberParams.getType())) {
                numberBean = new NumberBean(numberIdResult.getId(), numberParams.getNumber());
                specifyNumber = OutgoingType.SPECIFY_NUMBER.equals(numberParams.getOutgoingType()) ? this.f68860f.getOutgoing().getSpecifyNumber() : this.f68860f.getOutgoing().getSpecifyPrefix();
            } else {
                return;
            }
            specifyNumber.getNumberList().add(numberBean);
        }
    }

    private void n0(RuleBean ruleBean, RuleIdResult ruleIdResult) {
        CallForwardingBean callForwardingBean;
        if (ruleBean != null && (callForwardingBean = this.f68861g) != null && ruleIdResult != null) {
            if (callForwardingBean.getRuleList() == null) {
                this.f68861g.setRuleList(new ArrayList());
            }
            ruleBean.setRuleID(ruleIdResult.getRuleId());
            this.f68861g.getRuleList().add(ruleBean);
        }
    }

    private void o0(List<String> list, CallLogRemoveResult callLogRemoveResult) {
        ArrayList arrayList = new ArrayList();
        if (callLogRemoveResult == null || callLogRemoveResult.getCallLogList() == null) {
            arrayList.addAll(list);
        } else {
            for (CallLogRemoveResult.CallLogRemoveBean next : callLogRemoveResult.getCallLogList()) {
                if (next.getErrorCode() == 0) {
                    arrayList.add(next.getId());
                }
            }
        }
        synchronized (this.f68862h.getCallLogList()) {
            Iterator<CallLogBean> it2 = this.f68862h.getCallLogList().iterator();
            while (it2.hasNext()) {
                if (arrayList.contains(it2.next().getId())) {
                    it2.remove();
                }
            }
        }
    }

    private void p0(NumberParams numberParams) {
        SpecifyNumberBean specifyNumber;
        if (numberParams != null && this.f68860f != null && I(numberParams.getType(), numberParams.getIncomingType())) {
            if ("incoming".equals(numberParams.getType())) {
                if (OutgoingType.SPECIFY_NUMBER.equals(numberParams.getIncomingType())) {
                    specifyNumber = this.f68860f.getIncoming().getSpecifyNumber();
                } else {
                    return;
                }
            } else if ("outgoing".equals(numberParams.getType())) {
                specifyNumber = OutgoingType.SPECIFY_NUMBER.equals(numberParams.getOutgoingType()) ? this.f68860f.getOutgoing().getSpecifyNumber() : this.f68860f.getOutgoing().getSpecifyPrefix();
            } else {
                return;
            }
            k0(numberParams, specifyNumber.getNumberList());
        }
    }

    private void q0(RuleBean ruleBean) {
        CallForwardingBean callForwardingBean;
        if (ruleBean != null && (callForwardingBean = this.f68861g) != null && callForwardingBean.getRuleList() != null) {
            for (RuleBean next : this.f68861g.getRuleList()) {
                if (next.getRuleID().equals(ruleBean.getRuleID())) {
                    next.setCondition(ruleBean.getCondition());
                    next.setEnable(ruleBean.isEnable());
                    next.setForwardToNumber(ruleBean.getForwardToNumber());
                    next.setForwardVia(ruleBean.getForwardVia());
                    next.setFromPersonsNumber(ruleBean.getFromPersonsNumber());
                    next.setToDevices(ruleBean.getToDevices());
                    next.setToNumbers(ruleBean.getToNumbers());
                    next.setType(ruleBean.getType());
                    return;
                }
            }
        }
    }

    private void r0(NumberParams numberParams, NumberRemoveResult numberRemoveResult) {
        if (numberParams != null && this.f68860f != null && I(numberParams.getType(), numberParams.getIncomingType())) {
            ArrayList arrayList = new ArrayList();
            if (numberRemoveResult == null || numberRemoveResult.getNumberList() == null) {
                arrayList.addAll(numberParams.getNumberList());
            } else {
                v(arrayList, numberRemoveResult);
            }
            if ("incoming".equals(numberParams.getType())) {
                if (OutgoingType.SPECIFY_NUMBER.equals(numberParams.getIncomingType())) {
                    f0(arrayList);
                }
            } else if (!"outgoing".equals(numberParams.getType())) {
            } else {
                if (OutgoingType.SPECIFY_NUMBER.equals(numberParams.getOutgoingType())) {
                    g0(arrayList);
                } else {
                    h0(arrayList);
                }
            }
        }
    }

    private void s0(RuleRemoveParams ruleRemoveParams, RuleIdRemoveResult ruleIdRemoveResult) {
        if (ruleRemoveParams != null && this.f68861g != null) {
            ArrayList arrayList = new ArrayList();
            if (ruleIdRemoveResult == null || ruleIdRemoveResult.getRuleList() == null) {
                arrayList.addAll(ruleRemoveParams.getRuleList());
            } else {
                w(arrayList, ruleIdRemoveResult);
            }
            i0(arrayList);
        }
    }

    private void t0(CallBlockingBean callBlockingBean) {
        if (callBlockingBean != null && this.f68860f != null) {
            if (callBlockingBean.getIncoming() != null) {
                if (callBlockingBean.getIncoming().getSpecifyNumber() != null) {
                    this.f68860f.getIncoming().getSpecifyNumber().setEnable(callBlockingBean.getIncoming().getSpecifyNumber().isEnable());
                }
                if (callBlockingBean.getIncoming().getAnonymous() != null) {
                    this.f68860f.getIncoming().getAnonymous().setEnable(callBlockingBean.getIncoming().getAnonymous().isEnable());
                }
            }
            if (callBlockingBean.getOutgoing() != null) {
                if (callBlockingBean.getOutgoing().getSpecifyNumber() != null) {
                    this.f68860f.getOutgoing().getSpecifyNumber().setEnable(callBlockingBean.getOutgoing().getSpecifyNumber().isEnable());
                }
                if (callBlockingBean.getOutgoing().getInternational() != null) {
                    this.f68860f.getOutgoing().getInternational().setEnable(callBlockingBean.getOutgoing().getInternational().isEnable());
                }
                if (callBlockingBean.getOutgoing().getLongDistance() != null) {
                    this.f68860f.getOutgoing().getLongDistance().setEnable(callBlockingBean.getOutgoing().getLongDistance().isEnable());
                }
                if (callBlockingBean.getOutgoing().getTelephone() != null) {
                    this.f68860f.getOutgoing().getTelephone().setEnable(callBlockingBean.getOutgoing().getTelephone().isEnable());
                }
                if (callBlockingBean.getOutgoing().getMobilePhone() != null) {
                    this.f68860f.getOutgoing().getMobilePhone().setEnable(callBlockingBean.getOutgoing().getMobilePhone().isEnable());
                }
                if (callBlockingBean.getOutgoing().getSpecifyPrefix() != null) {
                    this.f68860f.getOutgoing().getSpecifyPrefix().setEnable(callBlockingBean.getOutgoing().getSpecifyPrefix().isEnable());
                }
            }
        }
    }

    private void v(List<String> list, NumberRemoveResult numberRemoveResult) {
        for (NumberRemoveResult.Number next : numberRemoveResult.getNumberList()) {
            if (next.getErrorCode() == 0) {
                list.add(next.getId());
            }
        }
    }

    private void w(List<String> list, RuleIdRemoveResult ruleIdRemoveResult) {
        for (RuleIdRemoveResult.RuleIdBean next : ruleIdRemoveResult.getRuleList()) {
            if (next.getErrorCode() == 0) {
                list.add(next.getRuleId());
            }
        }
    }

    public z<CallForwardingBean> A() {
        return postRequestForGet(r.f56317i5, null, CallForwardingBean.class, new i(this), (g<Throwable>) null, (String) null, this.f68856b).N1();
    }

    public LiveData<k<CallForwardingBean>> B() {
        return this.f68856b;
    }

    public LiveData<k<CallLogResult>> C() {
        return this.f68858d;
    }

    public z<CallLogResult> D(int i10) {
        return postRequestForGet(r.P4, new CallLogParams(i10), CallLogResult.class, new j(this), (g<Throwable>) null, (String) null, this.f68858d).N1();
    }

    public LiveData<k<CallLogUnreadResult>> E() {
        return this.f68859e;
    }

    public z<CallLogUnreadResult> F(int i10) {
        return postRequestForGet((short) r.f56451u5, new VoiceMailUnreadListParams(i10), CallLogUnreadResult.class, this.f68859e).N1();
    }

    public LiveData<k<DndBean>> G() {
        return this.f68857c;
    }

    public z<DndBean> H() {
        return postRequestForGet((short) r.G4, null, DndBean.class, this.f68857c).N1();
    }

    public a Y(NumberParams numberParams) {
        return postRequestForSet(r.f56293g5, numberParams, Boolean.class, CallBlockingBean.class, Boolean.TRUE, (Callable) null, new a(this, numberParams), (o) null, (String) null, this.f68855a).t0();
    }

    public a Z(RuleBean ruleBean) {
        return postRequestForSet(r.f56352l5, ruleBean, Boolean.class, CallForwardingBean.class, Boolean.TRUE, (Callable) null, new e(this, ruleBean), (o) null, (String) null, this.f68856b).t0();
    }

    public a a0(List<String> list) {
        return postRequestForSet(r.S4, new CallLogModifyParams(list), Boolean.class, CallLogResult.class, Boolean.TRUE, (Callable) null, new k(this, list), (o) null, (String) null, this.f68858d).t0();
    }

    public a c0(NumberParams numberParams) {
        return postRequestForSet(r.f56281f5, numberParams, NumberRemoveResult.class, CallBlockingBean.class, null, (Callable) null, new d(this, numberParams), (o) null, (String) null, this.f68855a).t0();
    }

    public a d0(RuleRemoveParams ruleRemoveParams) {
        return postRequestForSet(r.f56341k5, ruleRemoveParams, RuleIdRemoveResult.class, CallForwardingBean.class, null, (Callable) null, new h(this, ruleRemoveParams), (o) null, (String) null, this.f68856b).t0();
    }

    public z<CallLogRemoveResult> e0(List<String> list) {
        return postRequestForSet(r.Q4, new CallLogRemoveParams(list), CallLogRemoveResult.class, CallLogResult.class, new CallLogRemoveResult(), (Callable) null, new f(this, list), (o) null, (String) null, this.f68858d).N1();
    }

    public a j0(CallBlockingBean callBlockingBean) {
        return postRequestForSet(r.f56305h5, callBlockingBean, Boolean.class, CallBlockingBean.class, Boolean.TRUE, (Callable) null, new o(this, callBlockingBean), new b(this), (String) null, this.f68855a).t0();
    }

    public a l0(DndBean dndBean) {
        return postRequestForSet(r.H4, dndBean, Boolean.class, DndBean.class, Boolean.TRUE, (Callable) null, new l(dndBean), (o) null, (String) null, this.f68857c).t0();
    }

    public z<NumberIdResult> t(NumberParams numberParams) {
        return postRequestForSet(r.f56269e5, numberParams, NumberIdResult.class, CallBlockingBean.class, null, (Callable) null, new m(this, numberParams), (o) null, (String) null, this.f68855a).N1();
    }

    public z<RuleIdResult> u(RuleBean ruleBean) {
        return postRequestForSet(r.f56329j5, ruleBean, RuleIdResult.class, CallForwardingBean.class, null, (Callable) null, new g(this, ruleBean), (o) null, (String) null, this.f68856b).N1();
    }

    public a x() {
        return postRequestForSet(r.R4, null, Boolean.class, CallLogResult.class, Boolean.TRUE, (Callable) null, new n(this), (o) null, (String) null, this.f68858d).t0();
    }

    public z<CallBlockingBean> y() {
        return postRequestForGet(r.f56257d5, null, CallBlockingBean.class, new c(this), (g<Throwable>) null, (String) null, this.f68855a).N1();
    }

    public LiveData<k<CallBlockingBean>> z() {
        return this.f68855a;
    }
}
