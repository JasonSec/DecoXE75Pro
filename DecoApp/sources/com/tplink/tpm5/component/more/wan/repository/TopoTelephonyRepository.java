package com.tplink.tpm5.component.more.wan.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.tplink.apps.data.telephony.model.TelephonyFeature;
import com.tplink.apps.data.telephony.model.TelephonyFeatureCategory;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallBlockingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallForwardingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DndBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.EmergencyBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailSettingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailListResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.k1;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import s6.b;
import t6.a;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\u0016J\u001a\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\u0005H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001d\u0010\u001eR \u0010$\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00070 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0 8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010#R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R&\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010)¨\u0006/"}, d2 = {"Lcom/tplink/tpm5/component/more/wan/repository/TopoTelephonyRepository;", "Lt6/a;", "Lkotlin/d1;", "z", "s", "Landroidx/lifecycle/LiveData;", "", "Ls6/a;", "d", "", "Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "Ls6/b;", "a", "c", "", "b", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/voip/scaffold/repository/p;", "Lkotlin/p;", "p", "()Lcom/tplink/tpm5/component/more/voip/scaffold/repository/p;", "mCallRepository", "Lcom/tplink/tpm5/component/more/voip/scaffold/repository/v0;", "q", "()Lcom/tplink/tpm5/component/more/voip/scaffold/repository/v0;", "mTelephoneRepository", "Lcom/tplink/tpm5/component/more/voip/scaffold/repository/k1;", "r", "()Lcom/tplink/tpm5/component/more/voip/scaffold/repository/k1;", "mVoiceMailRepository", "", "Lcom/tplink/apps/data/telephony/model/TelephonyFeature;", "e", "Ljava/util/Map;", "mTelephonyFeatureMap", "f", "mTelephonyTipMap", "Landroidx/lifecycle/d0;", "g", "Landroidx/lifecycle/d0;", "mTelephonyFeatureData", "h", "mTelephonyTipData", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoTelephonyRepository implements a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f70414a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f70415b = r.a(new TopoTelephonyRepository$mCallRepository$2(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f70416c = r.a(new TopoTelephonyRepository$mTelephoneRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f70417d = r.a(new TopoTelephonyRepository$mVoiceMailRepository$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final Map<TelephonyFeature, s6.a> f70418e = new EnumMap(TelephonyFeature.class);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final Map<TelephonyFeatureCategory, b> f70419f = new EnumMap(TelephonyFeatureCategory.class);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final d0<List<s6.a>> f70420g = new d0<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final d0<Map<TelephonyFeatureCategory, b>> f70421h = new d0<>();

    @Inject
    public TopoTelephonyRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f70414a = cVar;
        z();
        s();
    }

    private final com.tplink.tpm5.component.more.voip.scaffold.repository.p p() {
        Object value = this.f70415b.getValue();
        f0.o(value, "<get-mCallRepository>(...)");
        return (com.tplink.tpm5.component.more.voip.scaffold.repository.p) value;
    }

    private final v0 q() {
        Object value = this.f70416c.getValue();
        f0.o(value, "<get-mTelephoneRepository>(...)");
        return (v0) value;
    }

    private final k1 r() {
        Object value = this.f70417d.getValue();
        f0.o(value, "<get-mVoiceMailRepository>(...)");
        return (k1) value;
    }

    private final void s() {
        this.f70420g.r(p().G(), new h0(new TopoTelephonyRepository$initTelephonyFeatureData$1(this)));
        this.f70420g.r(q().Z(), new i0(new TopoTelephonyRepository$initTelephonyFeatureData$2(this)));
        this.f70420g.r(r().H(), new j0(new TopoTelephonyRepository$initTelephonyFeatureData$3(this)));
        if (this.f70414a.o8()) {
            this.f70420g.r(q().m0(), new k0(new TopoTelephonyRepository$initTelephonyFeatureData$4(this)));
            this.f70420g.r(this.f70414a.w(), new l0(new TopoTelephonyRepository$initTelephonyFeatureData$5(this)));
            this.f70421h.r(this.f70414a.w(), new m0(new TopoTelephonyRepository$initTelephonyFeatureData$6(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final void t(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void z() {
        Map<TelephonyFeature, s6.a> map = this.f70418e;
        TelephonyFeature telephonyFeature = TelephonyFeature.TELEPHONE_NUMBER;
        Integer valueOf = Integer.valueOf(R.string.mp_dsl_telephone_numbers);
        TelephonyFeatureCategory telephonyFeatureCategory = TelephonyFeatureCategory.TELEPHONY;
        map.put(telephonyFeature, new s6.a(telephonyFeature, valueOf, (Integer) null, (String) null, telephonyFeatureCategory, (Class) null, "tplink://modular.platform/feature/more/telephone_number", (Boolean) null, 172, (u) null));
        Map<TelephonyFeature, s6.a> map2 = this.f70418e;
        TelephonyFeature telephonyFeature2 = TelephonyFeature.TELEPHONE_BOOK;
        TelephonyFeatureCategory telephonyFeatureCategory2 = telephonyFeatureCategory;
        map2.put(telephonyFeature2, new s6.a(telephonyFeature2, Integer.valueOf(R.string.mp_dsl_voip_telephone_book), (Integer) null, (String) null, telephonyFeatureCategory2, (Class) null, "tplink://modular.platform/feature/more/telephone_book", (Boolean) null, 172, (u) null));
        Map<TelephonyFeature, s6.a> map3 = this.f70418e;
        TelephonyFeature telephonyFeature3 = TelephonyFeature.CALL_LOG;
        map3.put(telephonyFeature3, new s6.a(telephonyFeature3, Integer.valueOf(R.string.mp_dsl_voip_call_log), (Integer) null, (String) null, telephonyFeatureCategory2, (Class) null, "tplink://modular.platform/feature/more/call_log", (Boolean) null, 172, (u) null));
        Map<TelephonyFeature, s6.a> map4 = this.f70418e;
        TelephonyFeature telephonyFeature4 = TelephonyFeature.EMERGENCY_NUMBER;
        Integer valueOf2 = Integer.valueOf(R.string.mp_dsl_voip_emergency_number);
        Integer valueOf3 = Integer.valueOf(R.string.common_off);
        map4.put(telephonyFeature4, new s6.a(telephonyFeature4, valueOf2, valueOf3, (String) null, telephonyFeatureCategory2, (Class) null, "tplink://modular.platform/feature/more/emergency_number", (Boolean) null, 168, (u) null));
        Map<TelephonyFeature, s6.a> map5 = this.f70418e;
        TelephonyFeature telephonyFeature5 = TelephonyFeature.TELEPHONY_DEVICES;
        map5.put(telephonyFeature5, new s6.a(telephonyFeature5, Integer.valueOf(R.string.mp_dsl_voip_telephony_devices), (Integer) null, (String) null, telephonyFeatureCategory2, (Class) null, "tplink://modular.platform/feature/more/telephony_device", (Boolean) null, 172, (u) null));
        Map<TelephonyFeature, s6.a> map6 = this.f70418e;
        TelephonyFeature telephonyFeature6 = TelephonyFeature.VOICE_MAIL;
        map6.put(telephonyFeature6, new s6.a(telephonyFeature6, Integer.valueOf(R.string.mp_dsl_voip_voice_mail), valueOf3, (String) null, telephonyFeatureCategory2, (Class) null, "tplink://modular.platform/feature/more/voice_mail", (Boolean) null, 168, (u) null));
        if (!this.f70414a.U8()) {
            Map<TelephonyFeature, s6.a> map7 = this.f70418e;
            TelephonyFeature telephonyFeature7 = TelephonyFeature.CALL_FORWARDING;
            map7.put(telephonyFeature7, new s6.a(telephonyFeature7, Integer.valueOf(R.string.mp_dsl_voip_call_forwarding), (Integer) null, (String) null, telephonyFeatureCategory, (Class) null, "tplink://modular.platform/feature/more/call_forwarding", (Boolean) null, 172, (u) null));
        }
        Map<TelephonyFeature, s6.a> map8 = this.f70418e;
        TelephonyFeature telephonyFeature8 = TelephonyFeature.DO_NOT_DISTURB;
        TelephonyFeatureCategory telephonyFeatureCategory3 = telephonyFeatureCategory;
        map8.put(telephonyFeature8, new s6.a(telephonyFeature8, Integer.valueOf(R.string.mp_dsl_voip_do_not_disturb), valueOf3, (String) null, telephonyFeatureCategory3, (Class) null, "tplink://modular.platform/feature/more/do_not_disturb", (Boolean) null, 168, (u) null));
        Map<TelephonyFeature, s6.a> map9 = this.f70418e;
        TelephonyFeature telephonyFeature9 = TelephonyFeature.CALL_BLOCKING;
        map9.put(telephonyFeature9, new s6.a(telephonyFeature9, Integer.valueOf(R.string.mp_dsl_call_blocking_calls), (Integer) null, (String) null, telephonyFeatureCategory3, (Class) null, "tplink://modular.platform/feature/more/call_blocking", (Boolean) null, 172, (u) null));
        if (this.f70414a.K7()) {
            Map<TelephonyFeature, s6.a> map10 = this.f70418e;
            TelephonyFeature telephonyFeature10 = TelephonyFeature.SIP_INFO;
            map10.put(telephonyFeature10, new s6.a(telephonyFeature10, Integer.valueOf(R.string.mp_dsl_sip_info_title), (Integer) null, (String) null, telephonyFeatureCategory, (Class) null, "tplink://modular.platform/feature/more/sip_info", (Boolean) null, 172, (u) null));
        }
        if (this.f70414a.o8()) {
            Map<TelephonyFeature, s6.a> map11 = this.f70418e;
            TelephonyFeature telephonyFeature11 = TelephonyFeature.VOIP_PROFILE;
            map11.put(telephonyFeature11, new s6.a(telephonyFeature11, Integer.valueOf(R.string.mp_dsl_voip_profile), (Integer) null, (String) null, TelephonyFeatureCategory.VOIP, (Class) null, "tplink://modular.platform/feature/wan/voip_multiwan_profile", Boolean.valueOf(this.f70414a.G()), 44, (u) null));
        }
        this.f70420g.n(new ArrayList(this.f70418e.values()));
    }

    @NotNull
    public LiveData<Map<TelephonyFeatureCategory, b>> a() {
        return this.f70421h;
    }

    public boolean b() {
        return this.f70414a.Q4();
    }

    public void c() {
        ArrayList arrayList = new ArrayList();
        z<ContactInfoResult> S = q().S();
        f0.o(S, "mTelephoneRepository.contactInfo");
        arrayList.add(S);
        z<CallLogResult> D = p().D(0);
        f0.o(D, "mCallRepository.getCallLogInfo(0)");
        arrayList.add(D);
        z<PhoneDeviceResult> d02 = q().d0();
        f0.o(d02, "mTelephoneRepository.phoneDeviceInfo");
        arrayList.add(d02);
        if (this.f70414a.J2()) {
            z<DectDeviceResult> V = q().V();
            f0.o(V, "mTelephoneRepository.dectDeviceInfo");
            arrayList.add(V);
        }
        z<EmergencyBean> a02 = q().a0();
        f0.o(a02, "mTelephoneRepository.emergencyInfo");
        arrayList.add(a02);
        z<DndBean> H = p().H();
        f0.o(H, "mCallRepository.dndInfo");
        arrayList.add(H);
        z<CallBlockingBean> y10 = p().y();
        f0.o(y10, "mCallRepository.callBlockingInfo");
        arrayList.add(y10);
        z<CallForwardingBean> A = p().A();
        f0.o(A, "mCallRepository.callForwardingInfo");
        arrayList.add(A);
        z<VoiceMailListResult> D2 = r().D(0);
        f0.o(D2, "mVoiceMailRepository.getVoiceMailList(0)");
        arrayList.add(D2);
        z<VoiceMailSettingBean> G = r().G();
        f0.o(G, "mVoiceMailRepository.voiceMailSettingInfo");
        arrayList.add(G);
        if (this.f70414a.o8()) {
            z<VoIPMultiWanInfoResult> l02 = q().l0();
            f0.o(l02, "mTelephoneRepository.voIPMultiWanInfo");
            arrayList.add(l02);
        }
        z.mergeDelayError(arrayList).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    @NotNull
    public LiveData<List<s6.a>> d() {
        return this.f70420g;
    }
}
