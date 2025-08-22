package com.tplink.libtpnetwork.cloud.nbu.repository;

import android.content.Context;
import com.tplink.apps.network.cloud.basic.repo.a;
import com.tplink.apps.network.cloud.nbu.model.homecare.DpiAppIconInfo;
import com.tplink.apps.network.cloud.nbu.model.homecare.DpiAppNameInfo;
import com.tplink.apps.network.cloud.nbu.repo.homecare.NbuHomeCareIntegratedRepository;
import com.tplink.libtpnetwork.cloud.CloudDataStore;
import com.tplink.nbu.bean.homecare.DpiAppUsagesInfo;
import com.tplink.nbu.bean.homecare.DpiClientUsagesInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u00101\u001a\u000200\u0012\b\b\u0002\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J8\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bJ<\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fJ.\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bJ2\u0010\u0017\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fJ8\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bJ<\u0010\u0019\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fJS\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001e\u0010\u001fJW\u0010!\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0010\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u000f¢\u0006\u0004\b!\u0010\"J8\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bJ<\u0010%\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0010\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u000fR*\u0010)\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f0&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R*\u0010+\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f0&8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010(R*\u0010-\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u000f0&8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010(R*\u0010/\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u000f0&8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010(¨\u00066"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuHomeCareCloudRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/homecare/NbuHomeCareIntegratedRepository;", "Landroid/content/Context;", "context", "Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppIconInfo;", "n3", "Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppNameInfo;", "o3", "", "groupId", "profileId", "Ljava/util/Date;", "startDate", "endDate", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsInfo;", "l4", "insightsResult", "Lkotlin/d1;", "s4", "date", "Z3", "o4", "f4", "q4", "", "appId", "categoryId", "Lcom/tplink/nbu/bean/homecare/DpiAppUsagesInfo;", "i4", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;)Lio/reactivex/z;", "result", "r4", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;)V", "Lcom/tplink/nbu/bean/homecare/DpiClientUsagesInfo;", "c4", "p4", "", "s", "Ljava/util/Map;", "mPeriodInsightsResultMap", "t", "mDpiInsightsResultMap", "u", "mDpiAppUsageMap", "v", "mDpiClientUsageMap", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class NbuHomeCareCloudRepository extends NbuHomeCareIntegratedRepository {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final Map<String, ProfileInsightsResult<ProfileInsightsInfo>> f56098s;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public final Map<String, ProfileInsightsResult<ProfileInsightsInfo>> f56099t;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public final Map<String, ProfileInsightsResult<DpiAppUsagesInfo>> f56100u;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public final Map<String, ProfileInsightsResult<DpiClientUsagesInfo>> f56101v;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NbuHomeCareCloudRepository(@NotNull d dVar) {
        this(dVar, (a) null, 2, (u) null);
        f0.p(dVar, "accountContext");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NbuHomeCareCloudRepository(@NotNull d dVar, @NotNull a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudCacheStore");
        this.f56098s = new HashMap();
        this.f56099t = new HashMap();
        this.f56100u = new HashMap();
        this.f56101v = new HashMap();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NbuHomeCareCloudRepository(d dVar, a aVar, int i10, u uVar) {
        this(dVar, (i10 & 2) != 0 ? new CloudDataStore(dVar) : aVar);
    }

    /* access modifiers changed from: private */
    public static final String a4(String str, String str2, Date date) {
        f0.p(str, "$groupId");
        f0.p(str2, "$profileId");
        return str + '_' + str2 + '_' + pd.a.l("yyyyMMdd", date);
    }

    /* access modifiers changed from: private */
    public static final e0 b4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final String d4(Date date, Date date2, String str, String str2) {
        f0.p(str, "$groupId");
        f0.p(str2, "$profileId");
        String l10 = pd.a.l("yyyyMMdd", date);
        if (date2 != null) {
            l10 = l10 + '_' + pd.a.l("yyyyMMdd", date2);
        }
        return str + '_' + str2 + '_' + l10;
    }

    /* access modifiers changed from: private */
    public static final e0 e4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final String g4(String str, String str2, Date date, Date date2) {
        f0.p(str, "$groupId");
        f0.p(str2, "$profileId");
        return str + '_' + str2 + '_' + pd.a.l("yyyyMMdd", date) + '_' + pd.a.l("yyyyMMdd", date2);
    }

    /* access modifiers changed from: private */
    public static final e0 h4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final String j4(Date date, Date date2, String str, String str2, Integer num, Integer num2) {
        StringBuilder sb2;
        f0.p(str, "$groupId");
        f0.p(str2, "$profileId");
        String l10 = pd.a.l("yyyyMMdd", date);
        if (date2 != null) {
            l10 = l10 + '_' + pd.a.l("yyyyMMdd", date2);
        }
        String str3 = str + '_' + str2 + '_' + l10;
        if (num != null) {
            sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append('_');
            sb2.append(num);
        } else if (num2 == null) {
            return str3;
        } else {
            sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append('_');
            sb2.append(num2);
        }
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public static final e0 k4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final String m4(String str, String str2, Date date, Date date2) {
        f0.p(str, "$groupId");
        f0.p(str2, "$profileId");
        return str + '_' + str2 + '_' + pd.a.l("yyyyMMdd", date) + '_' + pd.a.l("yyyyMMdd", date2);
    }

    /* access modifiers changed from: private */
    public static final e0 n4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    @NotNull
    public final z<ProfileInsightsResult<ProfileInsightsInfo>> Z3(@NotNull String str, @NotNull String str2, @Nullable Date date) {
        f0.p(str, "groupId");
        f0.p(str2, "profileId");
        z<ProfileInsightsResult<ProfileInsightsInfo>> flatMap = z.fromCallable(new m(str, str2, date)).flatMap(new n(new NbuHomeCareCloudRepository$getDailyDpiInsightCache$2(this)));
        f0.o(flatMap, "fun getDailyDpiInsightCa…        }\n        }\n    }");
        return flatMap;
    }

    @NotNull
    public final z<ProfileInsightsResult<DpiClientUsagesInfo>> c4(@NotNull String str, @NotNull String str2, @Nullable Date date, @Nullable Date date2) {
        f0.p(str, "groupId");
        f0.p(str2, "profileId");
        z<ProfileInsightsResult<DpiClientUsagesInfo>> flatMap = z.fromCallable(new k(date, date2, str, str2)).flatMap(new l(new NbuHomeCareCloudRepository$getPeriodDpiClientUsageCache$2(this)));
        f0.o(flatMap, "fun getPeriodDpiClientUs…        }\n        }\n    }");
        return flatMap;
    }

    @NotNull
    public final z<ProfileInsightsResult<ProfileInsightsInfo>> f4(@NotNull String str, @NotNull String str2, @Nullable Date date, @Nullable Date date2) {
        f0.p(str, "groupId");
        f0.p(str2, "profileId");
        z<ProfileInsightsResult<ProfileInsightsInfo>> flatMap = z.fromCallable(new i(str, str2, date, date2)).flatMap(new j(new NbuHomeCareCloudRepository$getPeriodDpiInsightCache$2(this)));
        f0.o(flatMap, "fun getPeriodDpiInsightC…        }\n        }\n    }");
        return flatMap;
    }

    @NotNull
    public final z<ProfileInsightsResult<DpiAppUsagesInfo>> i4(@NotNull String str, @NotNull String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable Date date, @Nullable Date date2) {
        f0.p(str, "groupId");
        f0.p(str2, "profileId");
        z<ProfileInsightsResult<DpiAppUsagesInfo>> flatMap = z.fromCallable(new g(date, date2, str, str2, num, num2)).flatMap(new h(new NbuHomeCareCloudRepository$getPeriodDpiUsageCache$2(this)));
        f0.o(flatMap, "fun getPeriodDpiUsageCac…        }\n        }\n    }");
        return flatMap;
    }

    @NotNull
    public final z<ProfileInsightsResult<ProfileInsightsInfo>> l4(@NotNull String str, @NotNull String str2, @Nullable Date date, @Nullable Date date2) {
        f0.p(str, "groupId");
        f0.p(str2, "profileId");
        z<ProfileInsightsResult<ProfileInsightsInfo>> flatMap = z.fromCallable(new e(str, str2, date, date2)).flatMap(new f(new NbuHomeCareCloudRepository$getPeriodInsightCache$2(this)));
        f0.o(flatMap, "fun getPeriodInsightCach…        }\n        }\n    }");
        return flatMap;
    }

    @Nullable
    public DpiAppIconInfo n3(@NotNull Context context) {
        f0.p(context, "context");
        return (DpiAppIconInfo) com.tplink.libtpnetwork.utils.a.a(context, "mesh/parentalcontrol/dpi_app_block_list_icon.json", DpiAppIconInfo.class);
    }

    @Nullable
    public DpiAppNameInfo o3(@NotNull Context context) {
        f0.p(context, "context");
        return (DpiAppNameInfo) com.tplink.libtpnetwork.utils.a.a(context, "mesh/parentalcontrol/dpi_app_name.json", DpiAppNameInfo.class);
    }

    public final void o4(@NotNull String str, @NotNull String str2, @Nullable Date date, @Nullable ProfileInsightsResult<ProfileInsightsInfo> profileInsightsResult) {
        f0.p(str, "groupId");
        f0.p(str2, "profileId");
        Map<String, ProfileInsightsResult<ProfileInsightsInfo>> map = this.f56099t;
        map.put(str + '_' + str2 + '_' + pd.a.l("yyyyMMdd", date), profileInsightsResult);
    }

    public final void p4(@NotNull String str, @NotNull String str2, @Nullable Date date, @Nullable Date date2, @Nullable ProfileInsightsResult<DpiClientUsagesInfo> profileInsightsResult) {
        f0.p(str, "groupId");
        f0.p(str2, "profileId");
        String l10 = pd.a.l("yyyyMMdd", date);
        if (date2 != null) {
            l10 = l10 + '_' + pd.a.l("yyyyMMdd", date2);
        }
        this.f56101v.put(str + '_' + str2 + '_' + l10, profileInsightsResult);
    }

    public final void q4(@NotNull String str, @NotNull String str2, @Nullable Date date, @Nullable Date date2, @Nullable ProfileInsightsResult<ProfileInsightsInfo> profileInsightsResult) {
        f0.p(str, "groupId");
        f0.p(str2, "profileId");
        Map<String, ProfileInsightsResult<ProfileInsightsInfo>> map = this.f56099t;
        map.put(str + '_' + str2 + '_' + pd.a.l("yyyyMMdd", date) + '_' + pd.a.l("yyyyMMdd", date2), profileInsightsResult);
    }

    public final void r4(@NotNull String str, @NotNull String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable Date date, @Nullable Date date2, @Nullable ProfileInsightsResult<DpiAppUsagesInfo> profileInsightsResult) {
        StringBuilder sb2;
        f0.p(str, "groupId");
        f0.p(str2, "profileId");
        String l10 = pd.a.l("yyyyMMdd", date);
        if (date2 != null) {
            l10 = l10 + '_' + pd.a.l("yyyyMMdd", date2);
        }
        String str3 = str + '_' + str2 + '_' + l10;
        if (num != null) {
            sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append('_');
            sb2.append(num);
        } else {
            if (num2 != null) {
                sb2 = new StringBuilder();
                sb2.append(str3);
                sb2.append('_');
                sb2.append(num2);
            }
            this.f56100u.put(str3, profileInsightsResult);
        }
        str3 = sb2.toString();
        this.f56100u.put(str3, profileInsightsResult);
    }

    public final void s4(@NotNull String str, @NotNull String str2, @Nullable Date date, @Nullable Date date2, @Nullable ProfileInsightsResult<ProfileInsightsInfo> profileInsightsResult) {
        f0.p(str, "groupId");
        f0.p(str2, "profileId");
        Map<String, ProfileInsightsResult<ProfileInsightsInfo>> map = this.f56098s;
        map.put(str + '_' + str2 + '_' + pd.a.l("yyyyMMdd", date) + '_' + pd.a.l("yyyyMMdd", date2), profileInsightsResult);
    }
}
