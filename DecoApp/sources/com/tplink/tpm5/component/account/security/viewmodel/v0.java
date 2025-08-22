package com.tplink.tpm5.component.account.security.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.exception.LoginErrResult;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfoResult;
import com.tplink.cloud.bean.mfa.result.CheckOldMFAEmailResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.List;
import mb.d;

public class v0 extends a {

    /* renamed from: c  reason: collision with root package name */
    private final TCAccountRepository f59009c = ((TCAccountRepository) c.a(this.f60392b, TCAccountRepository.class));

    /* renamed from: d  reason: collision with root package name */
    private final TcMFAIntegratedRepository f59010d = ((TcMFAIntegratedRepository) c.a(this.f60392b, TcMFAIntegratedRepository.class));

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f59011e = new SingleLiveEvent<>();

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f59012f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f59013g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f59014h = new SingleLiveEvent<>();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent<List<CandidateTerminalInfo>> f59015i = new SingleLiveEvent<>();

    /* renamed from: j  reason: collision with root package name */
    private LoginErrResult f59016j = null;

    /* renamed from: k  reason: collision with root package name */
    private String f59017k = "";

    /* renamed from: l  reason: collision with root package name */
    private String f59018l = "";

    /* renamed from: m  reason: collision with root package name */
    private String f59019m = "";

    /* renamed from: n  reason: collision with root package name */
    private String f59020n = "";

    public v0(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(b bVar) throws Exception {
        this.f59013g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f59013g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f59013g.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f59013g.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(CloudResult cloudResult) throws Exception {
        this.f59019m = ((CheckOldMFAEmailResult) cloudResult.getResult()).getMfaEmailChangeID();
        this.f59013g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f59013g.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f59013g.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(b bVar) throws Exception {
        this.f59013g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(b bVar) throws Exception {
        this.f59012f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(CheckPasswordV2Result checkPasswordV2Result) throws Exception {
        this.f59012f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            this.f59016j = ta.a.b(cloudException);
            this.f59012f.n(Integer.valueOf(cloudException.getErrCode()));
            return;
        }
        this.f59012f.n(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(b bVar) throws Exception {
        this.f59013g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0() throws Exception {
        this.f59013g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f59013g.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f59013g.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(b bVar) throws Exception {
        this.f59015i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(CloudResult cloudResult) throws Exception {
        ArrayList arrayList = new ArrayList(((CandidateTerminalInfoResult) cloudResult.getResult()).getTerminalInfoList());
        v0(arrayList);
        this.f59015i.n(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(Throwable th2) throws Exception {
        this.f59015i.n(new ArrayList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        this.f59014h.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f59014h.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f59014h.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0() throws Exception {
        this.f59014h.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f59014h.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f59014h.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0() throws Exception {
        this.f59014h.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f59014h.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f59014h.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0() throws Exception {
        this.f59014h.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f59014h.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f59014h.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0(b bVar) throws Exception {
        this.f59013g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0() throws Exception {
        this.f59013g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f59013g.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f59013g.n(-1);
        }
    }

    private void v0(List<CandidateTerminalInfo> list) {
        String v10 = this.f60392b.i().v();
        int i10 = 0;
        while (true) {
            if (i10 >= list.size()) {
                i10 = -1;
                break;
            } else if (v10.equals(list.get(i10).getTerminalUUID())) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            CandidateTerminalInfo candidateTerminalInfo = new CandidateTerminalInfo();
            candidateTerminalInfo.setAppType(this.f60392b.i().d());
            candidateTerminalInfo.setTerminalMeta(TerminalMeta.ANDROID);
            candidateTerminalInfo.setTerminalUUID(v10);
            candidateTerminalInfo.setTerminalName(ExtensionsKt.j());
            list.add(0, candidateTerminalInfo);
        } else if (i10 > 0 && i10 < list.size()) {
            list.add(0, list.remove(i10));
        }
    }

    public void B(String str) {
        this.f59010d.g0(this.f59019m, this.f59020n, str).N0(io.reactivex.schedulers.b.d()).R(new t0(this)).L0(new u0(this), new w(this));
    }

    public void C(String str) {
        this.f59010d.S(this.f59017k, this.f59018l, str).subscribeOn(io.reactivex.schedulers.b.d()).doOnSubscribe(new b0(this)).subscribe(new c0(this), new d0(this));
    }

    public void D(String str, String str2) {
        this.f59017k = str;
        this.f59018l = str2;
        this.f59009c.b1(str, str2).subscribeOn(io.reactivex.schedulers.b.d()).doOnSubscribe(new q0(this)).subscribe(new r0(this), new s0(this));
    }

    public void E(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        arrayList.add(2);
        this.f59010d.B(this.f59017k, this.f59018l, arrayList, str).N0(io.reactivex.schedulers.b.d()).R(new n0(this)).L0(new o0(this), new p0(this));
    }

    public void F() {
        this.f59011e.q(Boolean.TRUE);
    }

    public void G() {
        this.f59010d.X0(this.f59017k, this.f59018l).subscribeOn(io.reactivex.schedulers.b.d()).doOnSubscribe(new k0(this)).subscribe(new l0(this), new m0(this));
    }

    public LiveData<Integer> H() {
        return this.f59012f;
    }

    public String I() {
        String cloudUserName = this.f59009c.i1().getCloudUserName();
        this.f59017k = cloudUserName;
        return cloudUserName;
    }

    public LiveData<Integer> J() {
        return this.f59014h;
    }

    public void K() {
        this.f59010d.r1(this.f59017k, this.f59018l).N0(io.reactivex.schedulers.b.d()).L0(new x(this), new y(this));
    }

    public void L() {
        this.f59010d.y1(this.f59017k, this.f59018l).N0(io.reactivex.schedulers.b.d()).L0(new v(this), new g0(this));
    }

    public LiveData<Boolean> M() {
        return this.f59011e;
    }

    public String N(@NonNull String str) {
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

    public LoginErrResult O() {
        return this.f59016j;
    }

    public String P() {
        String n32 = this.f59010d.n3();
        return xd.b.i(n32) ? this.f59009c.i1().getCloudUserName() : n32;
    }

    public void Q(String str) {
        this.f59020n = str;
        this.f59010d.U0(str, this.f59019m).N0(io.reactivex.schedulers.b.d()).L0(new z(this), new a0(this));
    }

    public void R() {
        this.f59010d.w(this.f59017k, this.f59018l).N0(io.reactivex.schedulers.b.d()).L0(new e0(this), new f0(this));
    }

    public LiveData<Integer> S() {
        return this.f59013g;
    }

    public LiveData<List<CandidateTerminalInfo>> T() {
        return this.f59015i;
    }

    public void u0(String str) {
        this.f59010d.B0(this.f59017k, this.f59018l, 2, str).N0(io.reactivex.schedulers.b.d()).R(new h0(this)).L0(new i0(this), new j0(this));
    }

    public void w0(List<String> list) {
        this.f59010d.J(this.f59017k, this.f59018l, list).N0(io.reactivex.schedulers.b.d()).J0();
    }
}
