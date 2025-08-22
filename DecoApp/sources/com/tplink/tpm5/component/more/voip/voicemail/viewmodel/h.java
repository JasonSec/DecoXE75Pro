package com.tplink.tpm5.component.more.voip.voicemail.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceFileBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailSettingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.k1;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.io.File;
import java.util.Objects;
import ol.g;
import org.jetbrains.annotations.NotNull;

public class h extends com.tplink.tpm5.component.core.h {

    /* renamed from: j  reason: collision with root package name */
    private static final String f69241j = "/VoiceMailFile/";

    /* renamed from: e  reason: collision with root package name */
    private final String f69242e = (getApplication().getApplicationContext().getCacheDir().getAbsolutePath() + f69241j + this.f60585c.z() + System.getProperty(File.separator));

    /* renamed from: f  reason: collision with root package name */
    private final k1 f69243f = ((k1) t.a(this.f60585c, k1.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f69244g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<VoiceFileBean> f69245h = new SingleLiveEvent<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<VoiceMailSettingBean> f69246i = new f0<>();

    public h(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(String str, String str2, b bVar) throws Exception {
        if (str == null || str.isEmpty()) {
            this.f69245h.n(null);
        } else {
            this.f69245h.n(new VoiceFileBean(str2, (String) null));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Throwable th2) throws Exception {
        this.f69245h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(b bVar) throws Exception {
        this.f69244g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() throws Exception {
        this.f69244g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Throwable th2) throws Exception {
        this.f69244g.n(Boolean.FALSE);
    }

    public void A(VoiceMailSettingBean voiceMailSettingBean) {
        this.f69243f.c0(voiceMailSettingBean).R(new a(this)).L0(new b(this), new c(this));
    }

    public void h(boolean z10, String str, String str2) {
        z<VoiceFileBean> doOnSubscribe = this.f69243f.y(z10, str, str2, this.f69242e).doOnSubscribe(new d(this, str2, str));
        SingleLiveEvent<VoiceFileBean> singleLiveEvent = this.f69245h;
        Objects.requireNonNull(singleLiveEvent);
        doOnSubscribe.subscribe(new e(singleLiveEvent), new f(this));
    }

    public String i() {
        return OnboardingDeviceModel.fromCloudModelOrDefault(this.f60585c.r()).getModelDisplay();
    }

    public LiveData<VoiceFileBean> j() {
        return this.f69245h;
    }

    public LiveData<VoiceMailSettingBean> k() {
        return this.f69246i;
    }

    public LiveData<Boolean> l() {
        return this.f69244g;
    }

    public void m() {
        z<VoiceMailSettingBean> G = this.f69243f.G();
        f0<VoiceMailSettingBean> f0Var = this.f69246i;
        Objects.requireNonNull(f0Var);
        G.subscribe((g<? super VoiceMailSettingBean>) new g(f0Var));
    }

    public LiveData<k<VoiceMailSettingBean>> n() {
        return this.f69243f.H();
    }

    public boolean o() {
        return this.f60585c.J2();
    }

    public boolean p() {
        return this.f60585c.U8();
    }

    public void v(int i10) {
        VoiceMailSettingBean I = this.f69243f.I();
        I.setDuration(i10);
        A(I);
    }

    public void w(String str) {
        VoiceMailSettingBean I = this.f69243f.I();
        I.setDefaultGreeting(str);
        A(I);
    }

    public void x(int i10) {
        VoiceMailSettingBean I = this.f69243f.I();
        I.setNoAnswerTime(i10);
        A(I);
    }

    public void y(boolean z10, String str) {
        VoiceMailSettingBean I = this.f69243f.I();
        I.setRemoteAccess(new VoiceMailSettingBean.RemoteAccess(z10, str));
        A(I);
    }

    public void z(boolean z10) {
        VoiceMailSettingBean I = this.f69243f.I();
        I.setEnable(z10);
        A(I);
    }
}
