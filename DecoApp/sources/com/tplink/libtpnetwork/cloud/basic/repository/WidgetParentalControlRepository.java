package com.tplink.libtpnetwork.cloud.basic.repository;

import ae.g;
import android.text.TextUtils;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.cloud.basic.bean.AppConfigureParams;
import com.tplink.libtpnetwork.cloud.basic.bean.AppConfigureResult;
import com.tplink.libtpnetwork.cloud.nbu.repository.AbstractStoreNbuCloudRepository;
import com.tplink.nbu.bean.homecare.ProfileElapsedTimeInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightParams;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import com.tplink.nbu.bean.homecare.ReportCommonResult;
import id.a;
import io.reactivex.e0;
import io.reactivex.q;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import mb.d;

public class WidgetParentalControlRepository extends AbstractStoreNbuCloudRepository {

    /* renamed from: i  reason: collision with root package name */
    private static final String f56022i = "module_tag_app_config";

    /* renamed from: j  reason: collision with root package name */
    private static final String f56023j = "widget_parent_control_profile_insights";

    /* renamed from: k  reason: collision with root package name */
    private static final int f56024k = 900;

    /* renamed from: h  reason: collision with root package name */
    private final c f56025h = ((c) this.f57358a.m(c.class));

    public WidgetParentalControlRepository(d dVar) {
        super(dVar);
    }

    private z<ProfileElapsedTimeInfo> Q2(String str, String str2, String str3, long j10) {
        long j11 = j10;
        String str4 = str;
        String str5 = str2;
        return P2(str3).observeOn(b.d()).flatMap(new y(this, j11, str4, str5)).onErrorResumeNext(new z(this, j11, str4, str5));
    }

    private z<ProfileElapsedTimeInfo> R2(String str, String str2, String str3) {
        return ((g) this.f57358a.m(g.class)).l(a.f67020q, new ProfileInsightParams(str2, pd.a.j("yyyyMMdd", System.currentTimeMillis()))).map(new v(this, str3, str)).onErrorResumeNext(new w(this, str, str2));
    }

    private z<ProfileElapsedTimeInfo> S2(String str, String str2, boolean z10, String str3) {
        return V2(str).Q0(b.d()).f0(new c0(this, z10, str, str2, str3));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AppConfigureResult W2(ReportCommonResult reportCommonResult) throws Exception {
        if (reportCommonResult.getCode() != -20000) {
            return (AppConfigureResult) reportCommonResult.getData();
        }
        throw new CloudException(Integer.MAX_VALUE, "");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean X2(Throwable th2) throws Exception {
        return (th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == Integer.MAX_VALUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 Y2(long j10, String str, String str2, AppConfigureResult appConfigureResult) throws Exception {
        String str3;
        if (appConfigureResult == null || appConfigureResult.getConfiguration() == null || appConfigureResult.getConfiguration().getWidgetParentalControl() == null || appConfigureResult.getConfiguration().getWidgetParentalControl().getRefreshInterval() == null) {
            str3 = j10 + AppInfo.f17638o + j10 + AppInfo.f17638o + 900;
        } else {
            str3 = j10 + AppInfo.f17638o + j10 + AppInfo.f17638o + appConfigureResult.getConfiguration().getWidgetParentalControl().getRefreshInterval();
        }
        return R2(str, str2, str3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 Z2(long j10, String str, String str2, Throwable th2) throws Exception {
        return R2(str, str2, j10 + AppInfo.f17638o + j10 + AppInfo.f17638o + 900);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ProfileElapsedTimeInfo a3(String str, String str2, ProfileInsightsResult profileInsightsResult) throws Exception {
        this.f56087d.I1(str);
        e3((ProfileElapsedTimeInfo) profileInsightsResult.getResult(), str2);
        return (ProfileElapsedTimeInfo) profileInsightsResult.getResult();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 b3(String str, String str2, Throwable th2) throws Exception {
        return S2(str, str2, false, (String) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 c3(boolean z10, String str, String str2, String str3, ProfileElapsedTimeInfo profileElapsedTimeInfo) throws Exception {
        if ((profileElapsedTimeInfo == null || profileElapsedTimeInfo.getProfileSpendTimeList() == null) && z10) {
            return R2(str, str2, str3);
        }
        if (profileElapsedTimeInfo == null || profileElapsedTimeInfo.getProfileSpendTimeList() == null) {
            profileElapsedTimeInfo = new ProfileElapsedTimeInfo();
            profileElapsedTimeInfo.setProfileSpendTimeList(new ArrayList());
        }
        return z.just(profileElapsedTimeInfo);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 d3(String str, String str2, String str3, String str4) throws Exception {
        String str5 = str;
        String str6 = str2;
        String str7 = str4;
        long currentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str4) && str7.contains(AppInfo.f17638o)) {
            String[] split = str7.split(AppInfo.f17638o);
            long parseLong = Long.parseLong(split[0]);
            long parseLong2 = Long.parseLong(split[1]);
            int parseInt = Integer.parseInt(split[2]);
            if (U2(86400000 + parseLong) > U2(currentTimeMillis)) {
                String str8 = parseLong + AppInfo.f17638o + currentTimeMillis + AppInfo.f17638o + parseInt;
                return U2(parseLong2) + (((long) parseInt) * 1000) < U2(currentTimeMillis) ? R2(str5, str6, str8) : S2(str5, str6, true, str8);
            }
        }
        return Q2(str, str2, str3, currentTimeMillis);
    }

    public z<AppConfigureResult> P2(String str) {
        AppConfigureParams appConfigureParams = new AppConfigureParams();
        appConfigureParams.setUserToken((this.mAccountContext.d() == null || this.mAccountContext.d().getToken() == null) ? "" : this.mAccountContext.d().getToken());
        appConfigureParams.setAppType(com.tplink.tpm5.b.f21605p);
        appConfigureParams.setAppVersion(str);
        appConfigureParams.setFunctionNameList(Collections.singletonList("widgetParentalControl"));
        return this.f56025h.a(a.f67008e, appConfigureParams).map(new a0()).retry(3, new b0()).subscribeOn(b.d());
    }

    public z<ProfileElapsedTimeInfo> T2(String str, String str2, String str3) {
        return this.f56087d.X().observeOn(b.d()).flatMap(new x(this, str, str2, str3));
    }

    public long U2(long j10) {
        String valueOf = String.valueOf(j10);
        return valueOf.length() == 10 ? j10 * 1000 : valueOf.length() == 13 ? j10 : valueOf.length() == 16 ? j10 / 1000 : valueOf.length() == 19 ? j10 / 1000000 : j10;
    }

    public q<ProfileElapsedTimeInfo> V2(String str) {
        String cloudUserName = this.mAccountContext.d().getCloudUserName();
        if (TextUtils.isEmpty(cloudUserName) || TextUtils.isEmpty(str)) {
            return q.v0(new ProfileElapsedTimeInfo());
        }
        return E2(cloudUserName + "_" + str, f56022i, f56023j, ProfileElapsedTimeInfo.class).F(new ProfileElapsedTimeInfo());
    }

    public void e3(ProfileElapsedTimeInfo profileElapsedTimeInfo, String str) {
        String cloudUserName = this.mAccountContext.d().getCloudUserName();
        if (cloudUserName != null && !cloudUserName.isEmpty()) {
            G2(cloudUserName + "_" + str, f56022i, f56023j, profileElapsedTimeInfo);
        }
    }
}
