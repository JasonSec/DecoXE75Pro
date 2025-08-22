package com.tplink.tpm5.component.antivirus.tm.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityModuleStatus;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.HistoryInfoBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.HistoryListResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.SettingInfoResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.WhitelistResult;
import com.tplink.tpm5.component.antivirus.tm.repository.w;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class k extends h {

    /* renamed from: j  reason: collision with root package name */
    private static final int f60051j = 8;

    /* renamed from: k  reason: collision with root package name */
    private static final int f60052k = 60;

    /* renamed from: e  reason: collision with root package name */
    private final w f60053e = ((w) t.a(this.f60585c, w.class));

    /* renamed from: f  reason: collision with root package name */
    private final k0 f60054f = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f60055g = new SingleLiveEvent2<>();

    /* renamed from: h  reason: collision with root package name */
    private final io.reactivex.disposables.a f60056h = new io.reactivex.disposables.a();

    /* renamed from: i  reason: collision with root package name */
    private b f60057i = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f60058a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType[] r0 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f60058a = r0
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.BLOCK     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f60058a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.BLOCK_AUC     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f60058a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.INFECTED_BLOCK     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f60058a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.INFECTED_BLOCK_AUC     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f60058a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.PREVENT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f60058a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.PREVENT_AUC     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.antivirus.tm.viewmodel.k.a.<clinit>():void");
        }
    }

    public k(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Object obj) throws Exception {
        I();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 D(Long l10) throws Exception {
        return this.f60053e.N();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(WhitelistResult whitelistResult) throws Exception {
        I();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F() throws Exception {
        this.f60055g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th2) throws Exception {
        this.f60055g.n(Boolean.FALSE);
    }

    private void I() {
        p.t().F1((c) this.f60053e.getNetworkContext(), this.f60053e.O(), this.f60053e.G(), this.f60053e.R(), this.f60054f.d0(), this.f60053e.E().getDataMap(), this.f60053e.F().getDataMap(), this.f60585c.G7());
    }

    private void m() {
        b bVar = this.f60057i;
        if (bVar != null) {
            bVar.dispose();
            this.f60057i = null;
        }
    }

    private String n(String str) {
        return ExtensionsKt.k(this.f60053e.E(), str);
    }

    private String q(String str) {
        return ExtensionsKt.k(this.f60053e.F(), str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List x(HistoryListResult historyListResult) {
        return historyListResult != null ? historyListResult.getHistoryList() : new ArrayList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 y(Long l10) throws Exception {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f60053e.M());
        arrayList.add(this.f60053e.K());
        return z.mergeDelayError(arrayList, 1);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 z(int i10, Throwable th2) throws Exception {
        return ta.a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay((long) (60 - i10), TimeUnit.SECONDS, io.reactivex.schedulers.b.i());
    }

    public void H(boolean z10, boolean z11, boolean z12) {
        this.f60053e.v0(z10 ? EnumTMPSecurityModuleStatus.ENABLE : EnumTMPSecurityModuleStatus.DISABLE, z11 ? EnumTMPSecurityModuleStatus.ENABLE : EnumTMPSecurityModuleStatus.DISABLE, z12 ? EnumTMPSecurityModuleStatus.ENABLE : EnumTMPSecurityModuleStatus.DISABLE).L0(new b(this), new c(this));
    }

    public String o(HistoryInfoBean historyInfoBean) {
        int i10;
        Application application;
        StringBuilder sb2 = new StringBuilder(jk.a.H(getApplication(), historyInfoBean.getTimestamp() * 1000));
        if (historyInfoBean.getType() == null) {
            return sb2.toString();
        }
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        switch (a.f60058a[historyInfoBean.getType().ordinal()]) {
            case 1:
            case 2:
                application = getApplication();
                i10 = R.string.security_history_interception_item_malicious_content;
                break;
            case 3:
            case 4:
                application = getApplication();
                i10 = R.string.security_history_interception_item_infected_devices;
                break;
            case 5:
            case 6:
                application = getApplication();
                i10 = R.string.security_history_defense_item_title;
                break;
            default:
                return sb2.toString();
        }
        sb2.append(application.getString(i10));
        sb2.append(historyInfoBean.getBlockedHost());
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f60056h.e();
        m();
    }

    public LiveData<List<HistoryInfoBean>> p() {
        return r0.b(this.f60053e.H(), new d());
    }

    public void r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f60053e.x0(getApplication(), false));
        arrayList.add(this.f60053e.B0(getApplication(), false));
        z.mergeDelayError(arrayList, 1).subscribe();
    }

    public LiveData<Boolean> s() {
        return this.f60055g;
    }

    public void t(int i10) {
        this.f60056h.e();
        this.f60056h.b(z.timer((long) i10, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new g(this)).retryWhen(new h(i10)).repeatWhen(new i(i10)).subscribe(new j(this)));
    }

    public LiveData<SettingInfoResult> u() {
        return this.f60053e.Q();
    }

    public void v() {
        if (this.f60585c.G7()) {
            m();
            this.f60057i = z.timer(8, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new e(this)).doOnNext(new f(this)).subscribe();
        }
    }

    public boolean w() {
        return this.f60585c.s4();
    }
}
