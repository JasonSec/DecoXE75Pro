package com.tplink.tpm5.component.more.voip.voicemail.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceFileBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailSettingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailModifyParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailListResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.k1;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class s extends h {

    /* renamed from: l  reason: collision with root package name */
    private static final String f69260l = "/VoiceMailFile/";

    /* renamed from: e  reason: collision with root package name */
    private final String f69261e = (getApplication().getApplicationContext().getCacheDir().getAbsolutePath() + f69260l + this.f60585c.z() + File.separator);

    /* renamed from: f  reason: collision with root package name */
    private final k1 f69262f = ((k1) t.a(this.f60585c, k1.class));

    /* renamed from: g  reason: collision with root package name */
    private final v0 f69263g = ((v0) t.a(this.f60585c, v0.class));

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<VoiceFileBean> f69264h = new SingleLiveEvent<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f69265i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<String> f69266j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private b f69267k = null;

    public s(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(b bVar) throws Exception {
        this.f69265i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f69265i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        this.f69265i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(String str, String str2, b bVar) throws Exception {
        VoiceFileBean voiceFileBean;
        SingleLiveEvent<VoiceFileBean> singleLiveEvent;
        if (str == null || str.isEmpty()) {
            singleLiveEvent = this.f69264h;
            voiceFileBean = new VoiceFileBean(str2, -1);
        } else {
            singleLiveEvent = this.f69264h;
            voiceFileBean = new VoiceFileBean(str2, (String) null);
        }
        singleLiveEvent.n(voiceFileBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(String str, Throwable th2) throws Exception {
        this.f69264h.n(new VoiceFileBean(str, -1));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Map H(k kVar) {
        return (kVar == null || kVar.c() == null) ? new HashMap() : ((ContactInfoResult) kVar.c()).getContactMap();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(b bVar) throws Exception {
        this.f69265i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J() throws Exception {
        this.f69265i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f69265i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(String str, Long l10) throws Exception {
        this.f69266j.n(str);
    }

    public boolean A() {
        k f10 = w().f();
        VoiceMailSettingBean voiceMailSettingBean = f10 != null ? (VoiceMailSettingBean) f10.c() : null;
        if (voiceMailSettingBean != null) {
            return voiceMailSettingBean.isEnable();
        }
        return false;
    }

    public boolean B(String str) {
        VoiceMailListResult F = this.f69262f.F();
        if (F == null || F.getVoiceMailList() == null) {
            return false;
        }
        for (VoiceMailBean next : F.getVoiceMailList()) {
            if (str.equals(next.getId()) && VoiceMailBean.MailStatus.UNREAD.equals(next.getStatus())) {
                return true;
            }
        }
        return false;
    }

    public void M(VoiceMailModifyParams voiceMailModifyParams) {
        this.f69262f.Z(voiceMailModifyParams).J0();
    }

    public void N(VoiceMailRemoveParams voiceMailRemoveParams) {
        this.f69262f.a0(this.f69261e, voiceMailRemoveParams).R(new i(this)).L0(new j(this), new k(this));
    }

    public void O(String str) {
        n();
        this.f69267k = z.interval(0, 1, TimeUnit.SECONDS).subscribeOn(io.reactivex.schedulers.b.d()).observeOn(io.reactivex.schedulers.b.d()).subscribe(new r(this, str));
    }

    public void m() {
        this.f69262f.v(this.f69261e).R(new m(this)).L0(new n(this), new o(this));
    }

    public void n() {
        b bVar = this.f69267k;
        if (bVar != null) {
            bVar.dispose();
            this.f69267k = null;
        }
    }

    public void o(boolean z10, String str, String str2) {
        z<VoiceFileBean> doOnSubscribe = this.f69262f.y(z10, str, str2, this.f69261e).doOnSubscribe(new p(this, str2, str));
        SingleLiveEvent<VoiceFileBean> singleLiveEvent = this.f69264h;
        Objects.requireNonNull(singleLiveEvent);
        doOnSubscribe.subscribe(new e(singleLiveEvent), new q(this, str));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        b bVar = this.f69267k;
        if (bVar != null) {
            bVar.dispose();
            this.f69267k = null;
        }
    }

    public LiveData<Map<String, String>> p() {
        return r0.b(this.f69263g.R(), new l());
    }

    public LiveData<String> q() {
        return this.f69266j;
    }

    public LiveData<Boolean> r() {
        return this.f69265i;
    }

    public LiveData<VoiceFileBean> s() {
        return this.f69264h;
    }

    public void t(int i10) {
        this.f69262f.D(i10).subscribe();
    }

    public LiveData<k<VoiceMailListResult>> u() {
        return this.f69262f.E();
    }

    public void v() {
        this.f69262f.G().subscribe();
    }

    public LiveData<k<VoiceMailSettingBean>> w() {
        return this.f69262f.H();
    }

    public boolean x() {
        return this.f60585c.J2();
    }

    public boolean y() {
        return this.f60585c.p8();
    }

    public boolean z() {
        k f10 = u().f();
        VoiceMailListResult voiceMailListResult = f10 != null ? (VoiceMailListResult) f10.c() : null;
        if (voiceMailListResult != null) {
            return voiceMailListResult.getAmount() == 0 || voiceMailListResult.getVoiceMailList() == null;
        }
        return false;
    }
}
