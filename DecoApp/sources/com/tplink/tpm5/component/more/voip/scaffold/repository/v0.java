package com.tplink.tpm5.component.more.voip.scaffold.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.EmergencyBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberSettingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.SipInfoBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.TelephonyDeviceBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPMultiWanProfileBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPProfileInfoBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.ContactRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.DectRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.DectSettingsModifyParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.PhoneNumberRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactAddResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectPairResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneNumberAddResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneNumberResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanProfilesListResult;
import com.tplink.tpm5.component.more.wan.repository.bo.InternetProfileInfoBean;
import io.reactivex.g;
import io.reactivex.q;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import ol.o;

public class v0 extends d {

    /* renamed from: a  reason: collision with root package name */
    private int f68879a = 8;

    /* renamed from: b  reason: collision with root package name */
    private List<PhoneNumberBean> f68880b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<ContactInfoResult>> f68881c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<EmergencyBean>> f68882d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private final f0<k<PhoneDeviceResult>> f68883e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<k<DectDeviceResult>> f68884f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<DectPairResult> f68885g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<List<PhoneNumberBean>> f68886h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<k<PhoneNumberSettingBean>> f68887i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<k<SipInfoBean>> f68888j = new SingleLiveEvent2();

    /* renamed from: k  reason: collision with root package name */
    private final f0<k<VoIPMultiWanInfoResult>> f68889k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<k<VoIPMultiWanProfilesListResult>> f68890l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private ContactInfoResult f68891m;

    /* renamed from: n  reason: collision with root package name */
    private EmergencyBean f68892n;

    /* renamed from: o  reason: collision with root package name */
    private DectDeviceResult f68893o;

    /* renamed from: p  reason: collision with root package name */
    private PhoneDeviceResult f68894p;

    /* renamed from: q  reason: collision with root package name */
    private PhoneNumberSettingBean f68895q;

    /* renamed from: r  reason: collision with root package name */
    private SipInfoBean f68896r;

    /* renamed from: s  reason: collision with root package name */
    private VoIPMultiWanInfoResult f68897s;

    /* renamed from: t  reason: collision with root package name */
    private VoIPMultiWanProfilesListResult f68898t = new VoIPMultiWanProfilesListResult();

    protected v0(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ EmergencyBean A0(EmergencyBean emergencyBean) throws Exception {
        this.f68892n = emergencyBean;
        return emergencyBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PhoneDeviceResult B0(PhoneDeviceResult phoneDeviceResult) throws Exception {
        this.f68894p = phoneDeviceResult;
        return phoneDeviceResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PhoneNumberSettingBean C0(PhoneNumberSettingBean phoneNumberSettingBean) throws Exception {
        this.f68895q = phoneNumberSettingBean;
        return phoneNumberSettingBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SipInfoBean D0(SipInfoBean sipInfoBean) throws Exception {
        this.f68896r = sipInfoBean;
        return sipInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoIPMultiWanInfoResult E0(VoIPMultiWanInfoResult voIPMultiWanInfoResult) throws Exception {
        this.f68897s = voIPMultiWanInfoResult;
        return voIPMultiWanInfoResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoIPMultiWanProfilesListResult F0(VoIPMultiWanProfilesListResult voIPMultiWanProfilesListResult) throws Exception {
        this.f68898t = voIPMultiWanProfilesListResult;
        return voIPMultiWanProfilesListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ContactInfoResult G0(ContactBean contactBean, Boolean bool) throws Exception {
        synchronized (this.f68891m.getContactList()) {
            for (ContactBean next : this.f68891m.getContactList()) {
                if (next.getContactId().equals(contactBean.getContactId())) {
                    Collections.replaceAll(this.f68891m.getContactList(), next, contactBean);
                }
            }
        }
        return this.f68891m;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DectDeviceResult H0(TelephonyDeviceBean telephonyDeviceBean, Boolean bool) throws Exception {
        w1(telephonyDeviceBean);
        return this.f68893o;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DectDeviceResult I0(DectSettingsModifyParams dectSettingsModifyParams, Boolean bool) throws Exception {
        y1(dectSettingsModifyParams);
        return this.f68893o;
    }

    private void J(InternetProfileInfoBean internetProfileInfoBean, VoIPMultiWanProfileBean voIPMultiWanProfileBean) {
        voIPMultiWanProfileBean.setProfileInfo(new VoIPProfileInfoBean(internetProfileInfoBean.getProfileId(), internetProfileInfoBean.getProfileName(), (String) null, "custom"));
        this.f68898t.getProfileList().add(voIPMultiWanProfileBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ EmergencyBean J0(EmergencyBean emergencyBean, Boolean bool) throws Exception {
        b1(emergencyBean.getNumberList());
        return this.f68892n;
    }

    private void K(PhoneNumberBean phoneNumberBean) {
        this.f68880b.add(phoneNumberBean);
        this.f68886h.n(this.f68880b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PhoneDeviceResult K0(TelephonyDeviceBean telephonyDeviceBean, Boolean bool) throws Exception {
        d1(telephonyDeviceBean);
        return this.f68894p;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoIPMultiWanProfilesListResult M0(VoIPMultiWanProfileBean voIPMultiWanProfileBean, Boolean bool) throws Exception {
        c1(voIPMultiWanProfileBean);
        return this.f68898t;
    }

    private List<ContactBean> N() {
        ArrayList arrayList = new ArrayList();
        for (ContactBean a10 : this.f68891m.getContactList()) {
            arrayList.add((ContactBean) a.a(a10));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ContactInfoResult N0(List list) throws Exception {
        i1(list);
        this.f68891m.setContactList(N());
        return this.f68891m;
    }

    private List<PhoneNumberBean> O() {
        ArrayList arrayList = new ArrayList();
        for (PhoneNumberBean a10 : this.f68880b) {
            arrayList.add((PhoneNumberBean) a.a(a10));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ContactInfoResult O0(Boolean bool) throws Exception {
        return this.f68891m;
    }

    private List<VoIPMultiWanProfileBean> P() {
        ArrayList arrayList = new ArrayList();
        for (VoIPMultiWanProfileBean a10 : this.f68898t.getProfileList()) {
            arrayList.add((VoIPMultiWanProfileBean) a.a(a10));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ContactInfoResult P0(List list, Throwable th2) throws Exception {
        this.f68891m.setContactList(list);
        return this.f68891m;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DectDeviceResult Q0(List list, Boolean bool) throws Exception {
        x1(list);
        return this.f68893o;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R0(List list, Throwable th2) throws Exception {
        this.f68880b = list;
        this.f68886h.n(O());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ EmergencyBean S0(EmergencyBean emergencyBean, Boolean bool) throws Exception {
        Z0(emergencyBean);
        return this.f68892n;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PhoneNumberSettingBean T0(PhoneNumberSettingBean phoneNumberSettingBean, Boolean bool) throws Exception {
        this.f68895q.setCountry(phoneNumberSettingBean.getCountry());
        this.f68895q.setT38Support(phoneNumberSettingBean.isT38Support());
        this.f68895q.setViaIpv6(phoneNumberSettingBean.isViaIpv6());
        return this.f68895q;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SipInfoBean U0(SipInfoBean sipInfoBean, Boolean bool) throws Exception {
        this.f68896r.setEnable(sipInfoBean.getEnable());
        return this.f68896r;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SipInfoBean V0(Throwable th2) throws Exception {
        return this.f68896r;
    }

    private void Z0(EmergencyBean emergencyBean) {
        if (this.f68892n == null) {
            this.f68892n = new EmergencyBean();
        } else {
            r1(emergencyBean);
        }
    }

    private void b1(List<EmergencyBean.EmergencyNumberBean> list) {
        List<EmergencyBean.EmergencyNumberBean> numberList = this.f68892n.getNumberList();
        for (EmergencyBean.EmergencyNumberBean next : list) {
            for (EmergencyBean.EmergencyNumberBean next2 : numberList) {
                if (next.getNumberId().equals(next2.getNumberId())) {
                    next2.setNumber(next.getNumber());
                }
            }
        }
        this.f68892n.setNumberList(numberList);
    }

    private void c1(VoIPMultiWanProfileBean voIPMultiWanProfileBean) {
        for (VoIPMultiWanProfileBean next : this.f68898t.getProfileList()) {
            if (Objects.equals(next.getProfileInfo().getProfileId(), voIPMultiWanProfileBean.getProfileInfo().getProfileId())) {
                next.merge(voIPMultiWanProfileBean);
                return;
            }
        }
    }

    private void d1(TelephonyDeviceBean telephonyDeviceBean) {
        PhoneDeviceResult phoneDeviceResult = this.f68894p;
        if (phoneDeviceResult == null) {
            this.f68894p = new PhoneDeviceResult();
            return;
        }
        for (TelephonyDeviceBean next : phoneDeviceResult.getPhoneList()) {
            if (next.getPhoneId().equals(telephonyDeviceBean.getPhoneId())) {
                next.merge(telephonyDeviceBean);
            }
        }
    }

    private void i1(List<String> list) {
        for (String next : list) {
            Iterator<ContactBean> it2 = this.f68891m.getContactList().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (next.equals(it2.next().getContactId())) {
                        it2.remove();
                        break;
                    }
                } else {
                    break;
                }
            }
        }
    }

    private void k1(List<String> list) {
        for (String next : list) {
            ListIterator<PhoneNumberBean> listIterator = this.f68880b.listIterator();
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                PhoneNumberBean next2 = listIterator.next();
                if (!TextUtils.isEmpty(next) && next.equals(next2.getId())) {
                    listIterator.remove();
                    break;
                }
            }
        }
    }

    private void l1(InternetProfileInfoBean internetProfileInfoBean) {
        Iterator<VoIPMultiWanProfileBean> it2 = this.f68898t.getProfileList().iterator();
        while (it2.hasNext()) {
            if (Objects.equals(it2.next().getProfileInfo().getProfileId(), internetProfileInfoBean.getProfileId())) {
                it2.remove();
                return;
            }
        }
    }

    private void p1(DectSettingsModifyParams dectSettingsModifyParams) {
        if (dectSettingsModifyParams.getEnable() != null) {
            this.f68893o.setEnable(dectSettingsModifyParams.getEnable());
        }
        if (dectSettingsModifyParams.getPin() != null) {
            this.f68893o.setPin(dectSettingsModifyParams.getPin());
        }
    }

    /* access modifiers changed from: private */
    public void q0(PhoneNumberResult phoneNumberResult) {
        this.f68879a = phoneNumberResult.getMaxCount();
        this.f68880b.clear();
        this.f68880b.addAll(phoneNumberResult.getPhoneList());
        this.f68886h.n(this.f68880b);
    }

    private void r1(EmergencyBean emergencyBean) {
        if (emergencyBean.getEnable() != null) {
            this.f68892n.setEnable(emergencyBean.getEnable());
        }
        if (emergencyBean.getNoOperationTime() != null) {
            this.f68892n.setNoOperationTime(emergencyBean.getNoOperationTime());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ContactInfoResult t0(ContactBean contactBean, ContactAddResult contactAddResult) throws Exception {
        contactBean.setContactId(contactAddResult.getContactId());
        synchronized (this.f68891m.getContactList()) {
            this.f68891m.getContactList().add(contactBean);
        }
        return this.f68891m;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g u0(PhoneNumberBean phoneNumberBean, PhoneNumberAddResult phoneNumberAddResult) throws Exception {
        phoneNumberBean.setId(phoneNumberAddResult.getId());
        K(phoneNumberBean);
        return io.reactivex.a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoIPMultiWanProfilesListResult v0(VoIPMultiWanProfileBean voIPMultiWanProfileBean, InternetProfileInfoBean internetProfileInfoBean) throws Exception {
        J(internetProfileInfoBean, voIPMultiWanProfileBean);
        return this.f68898t;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoIPMultiWanProfilesListResult w0(Boolean bool) throws Exception {
        return this.f68898t;
    }

    private void w1(TelephonyDeviceBean telephonyDeviceBean) {
        DectDeviceResult dectDeviceResult = this.f68893o;
        if (dectDeviceResult == null) {
            this.f68893o = new DectDeviceResult();
            return;
        }
        for (TelephonyDeviceBean next : dectDeviceResult.getDectList()) {
            if (next.getDectId().equals(telephonyDeviceBean.getDectId())) {
                next.merge(telephonyDeviceBean);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoIPMultiWanProfilesListResult x0(List list, Throwable th2) throws Exception {
        this.f68898t.setProfileList(list);
        return this.f68898t;
    }

    private void x1(List<String> list) {
        for (String next : list) {
            Iterator<TelephonyDeviceBean> it2 = this.f68893o.getDectList().iterator();
            while (it2.hasNext()) {
                if (next.equals(it2.next().getDectId())) {
                    it2.remove();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ContactInfoResult y0(ContactInfoResult contactInfoResult) throws Exception {
        this.f68891m = contactInfoResult;
        return contactInfoResult;
    }

    private void y1(DectSettingsModifyParams dectSettingsModifyParams) {
        if (this.f68893o == null) {
            this.f68893o = new DectDeviceResult();
        } else {
            p1(dectSettingsModifyParams);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DectDeviceResult z0(DectDeviceResult dectDeviceResult) throws Exception {
        this.f68893o = dectDeviceResult;
        return dectDeviceResult;
    }

    /* access modifiers changed from: private */
    /* renamed from: z1 */
    public void L0(PhoneNumberBean phoneNumberBean) {
        Iterator<PhoneNumberBean> it2 = this.f68880b.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            PhoneNumberBean next = it2.next();
            if (next.getId().equals(phoneNumberBean.getId())) {
                next.merge(phoneNumberBean);
                break;
            }
        }
        this.f68886h.n(this.f68880b);
    }

    public z<ContactAddResult> I(ContactBean contactBean) {
        return postRequestForSet(r.M4, contactBean, ContactAddResult.class, ContactInfoResult.class, null, (Callable) null, new b0(this, contactBean), (o) null, (String) null, this.f68881c).N1();
    }

    public io.reactivex.a L(PhoneNumberBean phoneNumberBean) {
        return postRequestForSet(r.f56505z4, phoneNumberBean, PhoneNumberAddResult.class).e0(new x(this, phoneNumberBean));
    }

    public z<InternetProfileInfoBean> M(VoIPMultiWanProfileBean voIPMultiWanProfileBean) {
        return postRequestForSet(r.f56477w9, voIPMultiWanProfileBean, InternetProfileInfoBean.class, VoIPMultiWanProfilesListResult.class, null, (Callable) null, new j0(this, voIPMultiWanProfileBean), (o) null, (String) null, this.f68890l).N1();
    }

    public io.reactivex.a Q(InternetProfileInfoBean internetProfileInfoBean) {
        List<VoIPMultiWanProfileBean> P = P();
        l1(internetProfileInfoBean);
        this.f68890l.n(k.m(this.f68898t));
        return postRequestForSet(r.f56499y9, internetProfileInfoBean, Boolean.class, VoIPMultiWanProfilesListResult.class, null, (Callable) null, new u0(this), new r(this, P), (String) null, this.f68890l).t0();
    }

    public LiveData<k<ContactInfoResult>> R() {
        return this.f68881c;
    }

    public z<ContactInfoResult> S() {
        return postRequestForGet(r.L4, null, ContactInfoResult.class, new o0(this), (ol.g<Throwable>) null, (String) null, this.f68881c).N1();
    }

    public int T() {
        return this.f68891m.getMaxCount();
    }

    public LiveData<k<DectDeviceResult>> U() {
        return this.f68884f;
    }

    public z<DectDeviceResult> V() {
        return postRequestForGet(r.W4, null, DectDeviceResult.class, new q0(this), (ol.g<Throwable>) null, (String) null, this.f68884f).N1();
    }

    public int W() {
        DectDeviceResult dectDeviceResult = this.f68893o;
        if (dectDeviceResult == null || dectDeviceResult.getDectList() == null) {
            return 0;
        }
        return this.f68893o.getDectList().size();
    }

    public io.reactivex.a W0(ContactBean contactBean) {
        return postRequestForSet(r.O4, contactBean, Boolean.class, ContactInfoResult.class, Boolean.TRUE, (Callable) null, new i0(this, contactBean), (o) null, (String) null, this.f68881c).t0();
    }

    public LiveData<DectPairResult> X() {
        return this.f68885g;
    }

    public io.reactivex.a X0(TelephonyDeviceBean telephonyDeviceBean) {
        return postRequestForSet(r.Y4, telephonyDeviceBean, Boolean.class, DectDeviceResult.class, Boolean.TRUE, (Callable) null, new a0(this, telephonyDeviceBean), (o) null, (String) null, this.f68884f).t0();
    }

    public z<DectPairResult> Y() {
        q<R> postRequestForGet = postRequestForGet(r.f56233b5, null, DectPairResult.class);
        f0<DectPairResult> f0Var = this.f68885g;
        Objects.requireNonNull(f0Var);
        return postRequestForGet.V(new u(f0Var)).N1();
    }

    public io.reactivex.a Y0(DectSettingsModifyParams dectSettingsModifyParams) {
        return postRequestForSet(r.X4, dectSettingsModifyParams, Boolean.class, DectDeviceResult.class, Boolean.TRUE, (Callable) null, new w(this, dectSettingsModifyParams), (o) null, (String) null, this.f68884f).t0();
    }

    public LiveData<k<EmergencyBean>> Z() {
        return this.f68882d;
    }

    public z<EmergencyBean> a0() {
        return postRequestForGet(r.I4, null, EmergencyBean.class, new c0(this), (ol.g<Throwable>) null, (String) null, this.f68882d).N1();
    }

    public io.reactivex.a a1(EmergencyBean emergencyBean) {
        return postRequestForSet(r.J4, emergencyBean, Boolean.class, EmergencyBean.class, Boolean.TRUE, (Callable) null, new v(this, emergencyBean), (o) null, (String) null, this.f68882d).t0();
    }

    public int b0() {
        return this.f68893o.getMaxCount();
    }

    public LiveData<k<PhoneDeviceResult>> c0() {
        return this.f68883e;
    }

    public z<PhoneDeviceResult> d0() {
        return postRequestForGet(r.T4, null, PhoneDeviceResult.class, new e0(this), (ol.g<Throwable>) null, (String) null, this.f68883e).N1();
    }

    public LiveData<List<PhoneNumberBean>> e0() {
        return this.f68886h;
    }

    public io.reactivex.a e1(TelephonyDeviceBean telephonyDeviceBean) {
        return postRequestForSet(r.U4, telephonyDeviceBean, Boolean.class, PhoneDeviceResult.class, Boolean.TRUE, (Callable) null, new y(this, telephonyDeviceBean), (o) null, (String) null, this.f68883e).t0();
    }

    public int f0() {
        return this.f68879a;
    }

    public io.reactivex.a f1(PhoneNumberBean phoneNumberBean) {
        return postRequestForSet(r.A4, phoneNumberBean, Boolean.class).t0().M(new n0(this, phoneNumberBean));
    }

    public z<PhoneNumberResult> g0() {
        return postRequestForGet(r.f56494y4, null, PhoneNumberResult.class).V(new q(this)).N1();
    }

    public io.reactivex.a g1(VoIPMultiWanProfileBean voIPMultiWanProfileBean) {
        return postRequestForSet(r.f56488x9, voIPMultiWanProfileBean, Boolean.class, VoIPMultiWanProfilesListResult.class, Boolean.TRUE, (Callable) null, new l0(this, voIPMultiWanProfileBean), (o) null, (String) null, this.f68890l).t0();
    }

    public z<PhoneNumberSettingBean> h0() {
        return postRequestForGet(r.f56472w4, null, PhoneNumberSettingBean.class, new t(this), (ol.g<Throwable>) null, (String) null, this.f68887i).N1();
    }

    public io.reactivex.a h1(List<String> list) {
        return postRequestForSet(r.N4, new ContactRemoveParams(list), Boolean.class, ContactInfoResult.class, Boolean.TRUE, new r0(this, list), new s0(this), new t0(this, N()), (String) null, this.f68881c).t0();
    }

    public LiveData<k<PhoneNumberSettingBean>> i0() {
        return this.f68887i;
    }

    public z<SipInfoBean> j0() {
        return postRequestForGet(r.B7, null, SipInfoBean.class, new p0(this), (ol.g<Throwable>) null, (String) null, this.f68888j).N1();
    }

    public io.reactivex.a j1(List<String> list) {
        return postRequestForSet(r.f56245c5, new DectRemoveParams(list), Boolean.class, DectDeviceResult.class, Boolean.TRUE, (Callable) null, new d0(this, list), (o) null, (String) null, this.f68884f).t0();
    }

    public LiveData<k<SipInfoBean>> k0() {
        return this.f68888j;
    }

    public z<VoIPMultiWanInfoResult> l0() {
        return postRequestForGet(r.f56444t9, null, VoIPMultiWanInfoResult.class, new z(this), (ol.g<Throwable>) null, (String) null, this.f68889k).N1();
    }

    public LiveData<k<VoIPMultiWanInfoResult>> m0() {
        return this.f68889k;
    }

    public io.reactivex.a m1(List<String> list) {
        List<PhoneNumberBean> O = O();
        k1(list);
        this.f68886h.n(O());
        return postRequestForSet(r.B4, new PhoneNumberRemoveParams(list), Boolean.class).t0().O(new m0(this, O));
    }

    public VoIPMultiWanInfoResult n0() {
        return this.f68897s;
    }

    public io.reactivex.a n1(TelephonyDeviceBean telephonyDeviceBean) {
        return postRequestForSet(r.Z4, telephonyDeviceBean, Boolean.class).t0();
    }

    public z<VoIPMultiWanProfilesListResult> o0() {
        return postRequestForGet(r.f56466v9, null, VoIPMultiWanProfilesListResult.class, new s(this), (ol.g<Throwable>) null, (String) null, this.f68890l).N1();
    }

    public io.reactivex.a o1(TelephonyDeviceBean telephonyDeviceBean) {
        return postRequestForSet(r.V4, telephonyDeviceBean, Boolean.class).t0();
    }

    public LiveData<k<VoIPMultiWanProfilesListResult>> p0() {
        return this.f68890l;
    }

    public io.reactivex.a q1() {
        return postRequestForSet(r.f56221a5, null, Boolean.class).t0();
    }

    public boolean r0() {
        ContactInfoResult contactInfoResult = this.f68891m;
        return (contactInfoResult == null || contactInfoResult.getContactList() == null || this.f68891m.getContactList().size() < this.f68891m.getMaxCount()) ? false : true;
    }

    public boolean s0() {
        DectDeviceResult dectDeviceResult = this.f68893o;
        return (dectDeviceResult == null || dectDeviceResult.getDectList() == null || this.f68893o.getDectList().size() < this.f68893o.getMaxCount()) ? false : true;
    }

    public io.reactivex.a s1(EmergencyBean emergencyBean) {
        return postRequestForSet(r.K4, emergencyBean, Boolean.class, EmergencyBean.class, Boolean.TRUE, (Callable) null, new k0(this, emergencyBean), (o) null, (String) null, this.f68882d).t0();
    }

    public io.reactivex.a t1(PhoneNumberSettingBean phoneNumberSettingBean) {
        return postRequestForSet(r.f56483x4, phoneNumberSettingBean, Boolean.class, PhoneNumberSettingBean.class, Boolean.TRUE, (Callable) null, new h0(this, phoneNumberSettingBean), (o) null, (String) null, this.f68887i).t0();
    }

    public io.reactivex.a u1(SipInfoBean sipInfoBean) {
        return postRequestForSet(r.C7, sipInfoBean, Boolean.class, SipInfoBean.class, Boolean.TRUE, (Callable) null, new f0(this, sipInfoBean), new g0(this), (String) null, this.f68888j).t0();
    }

    public io.reactivex.a v1(VoIPProfileInfoBean voIPProfileInfoBean) {
        return postRequestForSet(r.f56455u9, voIPProfileInfoBean, Boolean.class).t0();
    }
}
