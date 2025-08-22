package com.tplink.tpm5.component.antivirus.tm.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.CategoryOrRuleBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityModuleStatus;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingModulesStatusBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.WhitelistItemBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.params.CategoryOrRuleListParams;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.params.HistoryRemoveParams;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.params.SecurityInfoSetParams;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.params.WhitelistParams;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.CategoryOrRuleListResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.HistoryListResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.SettingInfoResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.WhitelistResult;
import com.tplink.tpm5.component.more.wan.b;
import io.reactivex.q;
import io.reactivex.z;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;
import org.json.JSONException;
import org.json.JSONObject;
import td.a;

public class w extends d {

    /* renamed from: j  reason: collision with root package name */
    private static final String f59946j = "securityModel";

    /* renamed from: k  reason: collision with root package name */
    private static final String f59947k = "mSettingInfo";

    /* renamed from: l  reason: collision with root package name */
    private static final String f59948l = "mHistoryList";

    /* renamed from: m  reason: collision with root package name */
    private static final String f59949m = "mWhitelist";

    /* renamed from: n  reason: collision with root package name */
    private static final String f59950n = "mesh/antivirus/list_security_wrs_cats.db.json";

    /* renamed from: o  reason: collision with root package name */
    private static final String f59951o = "mesh/antivirus/list_security_rules.db.json";

    /* renamed from: p  reason: collision with root package name */
    private static final String f59952p = "category_version";

    /* renamed from: q  reason: collision with root package name */
    private static final String f59953q = "rule_version";

    /* renamed from: r  reason: collision with root package name */
    private static final int f59954r = 1;

    /* renamed from: s  reason: collision with root package name */
    private static final int f59955s = 1029;

    /* renamed from: t  reason: collision with root package name */
    private static final int f59956t = 64;

    /* renamed from: a  reason: collision with root package name */
    private SettingInfoResult f59957a;

    /* renamed from: b  reason: collision with root package name */
    private SettingInfoResult f59958b;

    /* renamed from: c  reason: collision with root package name */
    private HistoryListResult f59959c;

    /* renamed from: d  reason: collision with root package name */
    private WhitelistResult f59960d;

    /* renamed from: e  reason: collision with root package name */
    private final CategoryOrRuleListResult f59961e = new CategoryOrRuleListResult();

    /* renamed from: f  reason: collision with root package name */
    private final CategoryOrRuleListResult f59962f = new CategoryOrRuleListResult();

    /* renamed from: g  reason: collision with root package name */
    private final f0<k<SettingInfoResult>> f59963g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<k<HistoryListResult>> f59964h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<k<WhitelistResult>> f59965i = new f0<>();

    protected w(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    /* renamed from: A0 */
    public void q0(Context context, CategoryOrRuleListResult categoryOrRuleListResult) {
        if (categoryOrRuleListResult.isNeedUpToDate()) {
            this.f59962f.setVersion(categoryOrRuleListResult.getVersion());
            for (CategoryOrRuleBean add : categoryOrRuleListResult.getList()) {
                this.f59962f.add(add);
            }
            y0(context, f59951o, false);
        }
    }

    private SettingInfoResult C0(long j10) {
        SettingModulesStatusBean modulesStatus = this.f59957a.getModulesStatus();
        SettingModulesStatusBean modulesStatus2 = this.f59958b.getModulesStatus();
        if (j10 < modulesStatus2.getTimestamp()) {
            return this.f59958b;
        }
        modulesStatus.setTimestamp(Math.max(j10, modulesStatus.getTimestamp()));
        modulesStatus.setMaliciousSitesBlocking(modulesStatus2.getMaliciousSitesBlocking());
        modulesStatus.setIntrusionPreventionSystem(modulesStatus2.getIntrusionPreventionSystem());
        modulesStatus.setInfectedDevicePreventionBlocking(modulesStatus2.getInfectedDevicePreventionBlocking());
        this.f59957a.setProtectedDays(this.f59958b.getProtectedDays());
        SettingInfoResult settingInfoResult = this.f59957a;
        settingInfoResult.setTimestamp(Math.max(j10, settingInfoResult.getTimestamp()));
        return this.f59957a;
    }

    private SettingInfoResult D0(long j10, SettingModulesStatusBean settingModulesStatusBean) {
        SettingModulesStatusBean modulesStatus = this.f59958b.getModulesStatus();
        modulesStatus.setMaliciousSitesBlocking(settingModulesStatusBean.getMaliciousSitesBlocking());
        modulesStatus.setIntrusionPreventionSystem(settingModulesStatusBean.getIntrusionPreventionSystem());
        modulesStatus.setInfectedDevicePreventionBlocking(settingModulesStatusBean.getInfectedDevicePreventionBlocking());
        modulesStatus.setTimestamp(j10);
        if (!settingModulesStatusBean.isMaliciousSitesBlocking() && !settingModulesStatusBean.isIntrusionPreventionSystem() && !settingModulesStatusBean.isInfectedDevicePreventionBlocking()) {
            this.f59958b.setProtectedDays(0);
        }
        this.f59958b.setTimestamp(j10);
        return this.f59958b;
    }

    /* access modifiers changed from: private */
    public q<CategoryOrRuleListResult> J(int i10) {
        return postRequestForGet(r.f56402q0, new CategoryOrRuleListParams(i10), CategoryOrRuleListResult.class);
    }

    /* access modifiers changed from: private */
    public q<CategoryOrRuleListResult> L(int i10) {
        return postRequestForGet((short) r.f56413r0, new CategoryOrRuleListParams(i10), CategoryOrRuleListResult.class, 60);
    }

    private int U(Context context, String str, CategoryOrRuleListResult categoryOrRuleListResult, boolean z10) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        if (categoryOrRuleListResult.getVersion() > 0) {
            return categoryOrRuleListResult.getVersion();
        }
        String replace = str.replace(b.K, "_");
        File file = new File(context.getFilesDir(), replace);
        if ((z10 ? 1 : f59955s) >= this.mAppDataStoreDAO.B(z10 ? f59952p : f59953q, 0)) {
            try {
                InputStream open = context.getAssets().open(str);
                try {
                    bufferedReader2 = new BufferedReader(new InputStreamReader(open));
                    r0(bufferedReader2.readLine(), z10);
                    bufferedReader2.close();
                    if (open != null) {
                        open.close();
                    }
                } catch (Throwable th2) {
                    if (open != null) {
                        open.close();
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                a.f(e10.toString());
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
        }
        if (file.exists()) {
            try {
                FileInputStream openFileInput = context.openFileInput(replace);
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(openFileInput));
                    r0(bufferedReader.readLine(), z10);
                    bufferedReader.close();
                    if (openFileInput != null) {
                        openFileInput.close();
                    }
                } catch (Throwable th4) {
                    if (openFileInput != null) {
                        openFileInput.close();
                    }
                    throw th4;
                }
            } catch (IOException e11) {
                a.f(e11.toString());
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
        }
        return categoryOrRuleListResult.getVersion();
        throw th;
        throw th;
    }

    /* access modifiers changed from: private */
    public SettingInfoResult V(SettingInfoResult settingInfoResult) {
        this.f59957a = settingInfoResult;
        W();
        return this.f59957a;
    }

    private void W() {
        if (this.f59958b == null) {
            this.f59958b = (SettingInfoResult) com.tplink.libtputility.serialize.a.a(this.f59957a);
        } else if (this.f59957a.getDbUpdate() != null && this.f59958b.getDbUpdate() != null) {
            this.f59958b.getDbUpdate().setCheckedTime(this.f59957a.getDbUpdate().getCheckedTime());
            this.f59958b.getDbUpdate().setUpdating(this.f59957a.getDbUpdate().isUpdating());
            this.f59958b.getDbUpdate().setTimestamp(System.currentTimeMillis());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WhitelistResult Y(List list, Boolean bool) throws Exception {
        if (this.f59960d == null) {
            this.f59960d = new WhitelistResult(64);
        }
        this.f59960d.addWhitelist(list);
        return this.f59960d;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WhitelistResult Z(Throwable th2) throws Exception {
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -4102) {
            return null;
        }
        if (this.f59960d == null) {
            this.f59960d = new WhitelistResult(64);
        }
        return this.f59960d;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ HistoryListResult a0(Boolean bool) throws Exception {
        HistoryListResult historyListResult = this.f59959c;
        if (historyListResult != null) {
            historyListResult.clear();
        }
        return this.f59959c;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ HistoryListResult b0(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (HistoryListResult) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ HistoryListResult c0(HistoryListResult historyListResult) throws Exception {
        this.f59959c = historyListResult;
        return historyListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WhitelistResult d0(WhitelistResult whitelistResult) throws Exception {
        this.f59960d = whitelistResult;
        return whitelistResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ SettingInfoResult e0(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (SettingInfoResult) kVar.c();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List f0(k kVar) {
        if (kVar == null || kVar.c() == null) {
            return null;
        }
        return ((WhitelistResult) kVar.c()).getWhitelist();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ HistoryListResult g0(List list, Boolean bool) throws Exception {
        HistoryListResult historyListResult = this.f59959c;
        if (historyListResult != null) {
            historyListResult.remove(list);
        }
        return this.f59959c;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WhitelistResult h0(List list, Boolean bool) throws Exception {
        WhitelistResult whitelistResult = this.f59960d;
        if (whitelistResult != null) {
            whitelistResult.removeWhitelist(list);
        }
        return this.f59960d;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SettingInfoResult i0(long j10, SecurityInfoSetParams securityInfoSetParams) throws Exception {
        return D0(j10, securityInfoSetParams.getModulesStatus());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SettingInfoResult j0(long j10, Boolean bool) throws Exception {
        return C0(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SettingInfoResult k0(long j10, Throwable th2) throws Exception {
        u0(j10);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean l0(boolean z10, Integer num) throws Exception {
        return z10 && !((c) this.networkContext).s4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer n0(Context context) throws Exception {
        return Integer.valueOf(U(context, f59950n, this.f59961e, true));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer o0(Context context) throws Exception {
        return Integer.valueOf(U(context, f59951o, this.f59962f, false));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean p0(boolean z10, Integer num) throws Exception {
        return z10 && !((c) this.networkContext).s4();
    }

    private void r0(String str, boolean z10) {
        CategoryOrRuleListResult categoryOrRuleListResult;
        int i10;
        String str2;
        if (z10) {
            categoryOrRuleListResult = this.f59961e;
            str2 = f59952p;
            i10 = 1;
        } else {
            categoryOrRuleListResult = this.f59962f;
            str2 = f59953q;
            i10 = f59955s;
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String optString = jSONObject.optString(next);
                    if (!xd.b.i(optString)) {
                        categoryOrRuleListResult.add(next, optString);
                    }
                }
                categoryOrRuleListResult.setVersion(this.mAppDataStoreDAO.B(str2, i10));
            } catch (JSONException e10) {
                a.f(e10.toString());
            }
        }
    }

    private void u0(long j10) {
        SettingModulesStatusBean modulesStatus = this.f59957a.getModulesStatus();
        SettingModulesStatusBean modulesStatus2 = this.f59958b.getModulesStatus();
        if (j10 >= modulesStatus2.getTimestamp()) {
            modulesStatus2.setTimestamp(Math.min(modulesStatus2.getTimestamp(), modulesStatus.getTimestamp()));
            modulesStatus2.setMaliciousSitesBlocking(modulesStatus.getMaliciousSitesBlocking());
            modulesStatus2.setIntrusionPreventionSystem(modulesStatus.getIntrusionPreventionSystem());
            modulesStatus2.setInfectedDevicePreventionBlocking(modulesStatus.getInfectedDevicePreventionBlocking());
            this.f59958b.setProtectedDays(this.f59957a.getProtectedDays());
            SettingInfoResult settingInfoResult = this.f59958b;
            settingInfoResult.setTimestamp(Math.min(j10, settingInfoResult.getTimestamp()));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: w0 */
    public void m0(Context context, CategoryOrRuleListResult categoryOrRuleListResult) {
        if (categoryOrRuleListResult.isNeedUpToDate()) {
            this.f59961e.setVersion(categoryOrRuleListResult.getVersion());
            for (CategoryOrRuleBean add : categoryOrRuleListResult.getList()) {
                this.f59961e.add(add);
            }
            y0(context, f59950n, true);
        }
    }

    private void y0(Context context, String str, boolean z10) {
        CategoryOrRuleListResult categoryOrRuleListResult;
        String str2;
        BufferedWriter bufferedWriter;
        String replace = str.replace(b.K, "_");
        if (z10) {
            categoryOrRuleListResult = this.f59961e;
            str2 = f59952p;
        } else {
            categoryOrRuleListResult = this.f59962f;
            str2 = f59953q;
        }
        try {
            FileOutputStream openFileOutput = context.openFileOutput(replace, 0);
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(openFileOutput));
                bufferedWriter.write(rd.b.a().z(categoryOrRuleListResult.getDataMap()));
                bufferedWriter.flush();
                openFileOutput.flush();
                bufferedWriter.close();
                openFileOutput.close();
            } catch (Throwable th2) {
                if (openFileOutput != null) {
                    openFileOutput.close();
                }
                throw th2;
            }
        } catch (IOException e10) {
            a.f(e10.toString());
        } catch (Throwable th3) {
            th2.addSuppressed(th3);
        }
        this.mAppDataStoreDAO.F0(str2, categoryOrRuleListResult.getVersion());
        return;
        throw th;
    }

    public io.reactivex.a A(List<String> list) {
        return postRequestForSet(r.J2, new WhitelistParams(list), Boolean.class, WhitelistResult.class, Boolean.TRUE, (Callable) null, new q(this, list), new r(this), f59949m, this.f59965i).t0();
    }

    public io.reactivex.a B() {
        return postRequestForSet(r.f56380o0, null, Boolean.class, HistoryListResult.class, Boolean.TRUE, (Callable) null, new p(this), (o) null, f59948l, this.f59964h).t0();
    }

    public z<CategoryOrRuleListResult> B0(Context context, boolean z10) {
        return z.fromCallable(new f(this, context)).filter(new g(this, z10)).flatMapMaybe(new h(this)).doOnNext(new i(this, context)).subscribeOn(io.reactivex.schedulers.b.d());
    }

    public boolean C(String str) {
        WhitelistResult whitelistResult = this.f59960d;
        if (whitelistResult == null) {
            return false;
        }
        for (WhitelistItemBean website : whitelistResult.getWhitelist()) {
            if (website.getWebsite().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public String D(String str) {
        String categoryOrRule = this.f59961e.getCategoryOrRule(str);
        return categoryOrRule == null ? "" : categoryOrRule;
    }

    public CategoryOrRuleListResult E() {
        return this.f59961e;
    }

    public CategoryOrRuleListResult F() {
        return this.f59962f;
    }

    public HistoryListResult G() {
        return this.f59959c;
    }

    public LiveData<HistoryListResult> H() {
        return r0.b(this.f59964h, new e());
    }

    public String I(String str) {
        String categoryOrRule = this.f59962f.getCategoryOrRule(str);
        return categoryOrRule == null ? "" : categoryOrRule;
    }

    public z<HistoryListResult> K() {
        return postRequestForGet(r.f56369n0, null, HistoryListResult.class, HistoryListResult.class, new n(this), (g<Throwable>) null, f59948l, this.f59964h).N1();
    }

    public z<SettingInfoResult> M() {
        return postRequestForGet(r.f56347l0, null, SettingInfoResult.class, SettingInfoResult.class, new k(this), (g<Throwable>) null, f59947k, this.f59963g).N1();
    }

    public z<WhitelistResult> N() {
        return postRequestForGet(r.I2, null, WhitelistResult.class, new c(this), (g<Throwable>) null, f59949m, this.f59965i).N1();
    }

    public SettingInfoResult O() {
        return this.f59957a;
    }

    public SettingInfoResult P() {
        return this.f59958b;
    }

    public LiveData<SettingInfoResult> Q() {
        return r0.b(this.f59963g, new j());
    }

    public WhitelistResult R() {
        return this.f59960d;
    }

    public LiveData<List<WhitelistItemBean>> S() {
        return r0.b(this.f59965i, new b());
    }

    public int T() {
        WhitelistResult whitelistResult = this.f59960d;
        if (whitelistResult == null) {
            return 64;
        }
        return whitelistResult.getMaxCount();
    }

    public boolean X() {
        WhitelistResult whitelistResult = this.f59960d;
        return whitelistResult != null && whitelistResult.getWhitelist().size() >= this.f59960d.getMaxCount();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f59946j;
    }

    public io.reactivex.a s0(List<Integer> list) {
        return postRequestForSet(r.f56391p0, new HistoryRemoveParams(list), Boolean.class, HistoryListResult.class, Boolean.TRUE, (Callable) null, new d(this, list), (o) null, f59948l, this.f59964h).t0();
    }

    public io.reactivex.a t0(List<String> list) {
        return postRequestForSet(r.K2, new WhitelistParams(list), Boolean.class, WhitelistResult.class, Boolean.TRUE, (Callable) null, new m(this, list), (o) null, f59949m, this.f59965i).t0();
    }

    public io.reactivex.a v0(EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus, EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus2, EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus3) {
        long currentTimeMillis = System.currentTimeMillis();
        EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus4 = enumTMPSecurityModuleStatus;
        EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus5 = enumTMPSecurityModuleStatus2;
        SecurityInfoSetParams securityInfoSetParams = new SecurityInfoSetParams(enumTMPSecurityModuleStatus, enumTMPSecurityModuleStatus2, enumTMPSecurityModuleStatus3);
        return postRequestForSet(r.f56358m0, securityInfoSetParams, Boolean.class, SettingInfoResult.class, Boolean.TRUE, new a(this, currentTimeMillis, securityInfoSetParams), new l(this, currentTimeMillis), new o(this, currentTimeMillis), f59947k, this.f59963g).t0();
    }

    public z<CategoryOrRuleListResult> x0(Context context, boolean z10) {
        return z.fromCallable(new s(this, context)).filter(new t(this, z10)).flatMapMaybe(new u(this)).doOnNext(new v(this, context)).subscribeOn(io.reactivex.schedulers.b.d());
    }

    public io.reactivex.a z0() {
        return postRequestForSet(r.F2, null, Boolean.class).t0();
    }
}
