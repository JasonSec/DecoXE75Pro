package com.tplink.apps.data.report.model;

import androidx.annotation.Keep;
import androidx.core.view.s1;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.net.bsd.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B£\u0001\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n¢\u0006\u0002\u0010\u0012J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nHÆ\u0003J¥\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lcom/tplink/apps/data/report/model/DpiProfileReportBean;", "Ljava/io/Serializable;", "profileId", "", "profileName", "trafficInfo", "Lcom/tplink/apps/data/report/model/TrafficInfo;", "elapsedTimeInfo", "Lcom/tplink/apps/data/report/model/ElapsedTimeInfo;", "mostUsedCategoriesByTraffic", "", "Lcom/tplink/apps/data/report/model/DpiReportAppInfo;", "mostUsedCategoriesByTime", "mostUsedAppsByTraffic", "mostUsedAppsByTime", "mostVisitedWebsites", "Lcom/tplink/apps/data/report/model/WebsiteBean;", "mostBlockedWebsites", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/data/report/model/TrafficInfo;Lcom/tplink/apps/data/report/model/ElapsedTimeInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getElapsedTimeInfo", "()Lcom/tplink/apps/data/report/model/ElapsedTimeInfo;", "getMostBlockedWebsites", "()Ljava/util/List;", "getMostUsedAppsByTime", "getMostUsedAppsByTraffic", "getMostUsedCategoriesByTime", "getMostUsedCategoriesByTraffic", "getMostVisitedWebsites", "getProfileId", "()Ljava/lang/String;", "setProfileId", "(Ljava/lang/String;)V", "getProfileName", "setProfileName", "getTrafficInfo", "()Lcom/tplink/apps/data/report/model/TrafficInfo;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class DpiProfileReportBean implements Serializable {
    @Nullable
    private final ElapsedTimeInfo elapsedTimeInfo;
    @Nullable
    private final List<WebsiteBean> mostBlockedWebsites;
    @Nullable
    private final List<DpiReportAppInfo> mostUsedAppsByTime;
    @Nullable
    private final List<DpiReportAppInfo> mostUsedAppsByTraffic;
    @Nullable
    private final List<DpiReportAppInfo> mostUsedCategoriesByTime;
    @Nullable
    private final List<DpiReportAppInfo> mostUsedCategoriesByTraffic;
    @Nullable
    private final List<WebsiteBean> mostVisitedWebsites;
    @Nullable
    private String profileId;
    @Nullable
    private String profileName;
    @Nullable
    private final TrafficInfo trafficInfo;

    @JvmOverloads
    public DpiProfileReportBean() {
        this((String) null, (String) null, (TrafficInfo) null, (ElapsedTimeInfo) null, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, a.A, (u) null);
    }

    @JvmOverloads
    public DpiProfileReportBean(@Nullable String str) {
        this(str, (String) null, (TrafficInfo) null, (ElapsedTimeInfo) null, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, 1022, (u) null);
    }

    @JvmOverloads
    public DpiProfileReportBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, (TrafficInfo) null, (ElapsedTimeInfo) null, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, s1.f9989v, (u) null);
    }

    @JvmOverloads
    public DpiProfileReportBean(@Nullable String str, @Nullable String str2, @Nullable TrafficInfo trafficInfo2) {
        this(str, str2, trafficInfo2, (ElapsedTimeInfo) null, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, s1.f9985r, (u) null);
    }

    @JvmOverloads
    public DpiProfileReportBean(@Nullable String str, @Nullable String str2, @Nullable TrafficInfo trafficInfo2, @Nullable ElapsedTimeInfo elapsedTimeInfo2) {
        this(str, str2, trafficInfo2, elapsedTimeInfo2, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, 1008, (u) null);
    }

    @JvmOverloads
    public DpiProfileReportBean(@Nullable String str, @Nullable String str2, @Nullable TrafficInfo trafficInfo2, @Nullable ElapsedTimeInfo elapsedTimeInfo2, @Nullable List<DpiReportAppInfo> list) {
        this(str, str2, trafficInfo2, elapsedTimeInfo2, list, (List) null, (List) null, (List) null, (List) null, (List) null, 992, (u) null);
    }

    @JvmOverloads
    public DpiProfileReportBean(@Nullable String str, @Nullable String str2, @Nullable TrafficInfo trafficInfo2, @Nullable ElapsedTimeInfo elapsedTimeInfo2, @Nullable List<DpiReportAppInfo> list, @Nullable List<DpiReportAppInfo> list2) {
        this(str, str2, trafficInfo2, elapsedTimeInfo2, list, list2, (List) null, (List) null, (List) null, (List) null, 960, (u) null);
    }

    @JvmOverloads
    public DpiProfileReportBean(@Nullable String str, @Nullable String str2, @Nullable TrafficInfo trafficInfo2, @Nullable ElapsedTimeInfo elapsedTimeInfo2, @Nullable List<DpiReportAppInfo> list, @Nullable List<DpiReportAppInfo> list2, @Nullable List<DpiReportAppInfo> list3) {
        this(str, str2, trafficInfo2, elapsedTimeInfo2, list, list2, list3, (List) null, (List) null, (List) null, 896, (u) null);
    }

    @JvmOverloads
    public DpiProfileReportBean(@Nullable String str, @Nullable String str2, @Nullable TrafficInfo trafficInfo2, @Nullable ElapsedTimeInfo elapsedTimeInfo2, @Nullable List<DpiReportAppInfo> list, @Nullable List<DpiReportAppInfo> list2, @Nullable List<DpiReportAppInfo> list3, @Nullable List<DpiReportAppInfo> list4) {
        this(str, str2, trafficInfo2, elapsedTimeInfo2, list, list2, list3, list4, (List) null, (List) null, 768, (u) null);
    }

    @JvmOverloads
    public DpiProfileReportBean(@Nullable String str, @Nullable String str2, @Nullable TrafficInfo trafficInfo2, @Nullable ElapsedTimeInfo elapsedTimeInfo2, @Nullable List<DpiReportAppInfo> list, @Nullable List<DpiReportAppInfo> list2, @Nullable List<DpiReportAppInfo> list3, @Nullable List<DpiReportAppInfo> list4, @Nullable List<WebsiteBean> list5) {
        this(str, str2, trafficInfo2, elapsedTimeInfo2, list, list2, list3, list4, list5, (List) null, 512, (u) null);
    }

    @JvmOverloads
    public DpiProfileReportBean(@Nullable String str, @Nullable String str2, @Nullable TrafficInfo trafficInfo2, @Nullable ElapsedTimeInfo elapsedTimeInfo2, @Nullable List<DpiReportAppInfo> list, @Nullable List<DpiReportAppInfo> list2, @Nullable List<DpiReportAppInfo> list3, @Nullable List<DpiReportAppInfo> list4, @Nullable List<WebsiteBean> list5, @Nullable List<WebsiteBean> list6) {
        this.profileId = str;
        this.profileName = str2;
        this.trafficInfo = trafficInfo2;
        this.elapsedTimeInfo = elapsedTimeInfo2;
        this.mostUsedCategoriesByTraffic = list;
        this.mostUsedCategoriesByTime = list2;
        this.mostUsedAppsByTraffic = list3;
        this.mostUsedAppsByTime = list4;
        this.mostVisitedWebsites = list5;
        this.mostBlockedWebsites = list6;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DpiProfileReportBean(java.lang.String r11, java.lang.String r12, com.tplink.apps.data.report.model.TrafficInfo r13, com.tplink.apps.data.report.model.ElapsedTimeInfo r14, java.util.List r15, java.util.List r16, java.util.List r17, java.util.List r18, java.util.List r19, java.util.List r20, int r21, kotlin.jvm.internal.u r22) {
        /*
            r10 = this;
            r0 = r21
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r2 = r14
        L_0x001e:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x0027
            java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            goto L_0x0028
        L_0x0027:
            r5 = r15
        L_0x0028:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0031
            java.util.List r6 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            goto L_0x0033
        L_0x0031:
            r6 = r16
        L_0x0033:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x003c
            java.util.List r7 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            goto L_0x003e
        L_0x003c:
            r7 = r17
        L_0x003e:
            r8 = r0 & 128(0x80, float:1.794E-43)
            if (r8 == 0) goto L_0x0047
            java.util.List r8 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            goto L_0x0049
        L_0x0047:
            r8 = r18
        L_0x0049:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L_0x0052
            java.util.List r9 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            goto L_0x0054
        L_0x0052:
            r9 = r19
        L_0x0054:
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x005d
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            goto L_0x005f
        L_0x005d:
            r0 = r20
        L_0x005f:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r2
            r16 = r5
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.report.model.DpiProfileReportBean.<init>(java.lang.String, java.lang.String, com.tplink.apps.data.report.model.TrafficInfo, com.tplink.apps.data.report.model.ElapsedTimeInfo, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ DpiProfileReportBean copy$default(DpiProfileReportBean dpiProfileReportBean, String str, String str2, TrafficInfo trafficInfo2, ElapsedTimeInfo elapsedTimeInfo2, List list, List list2, List list3, List list4, List list5, List list6, int i10, Object obj) {
        DpiProfileReportBean dpiProfileReportBean2 = dpiProfileReportBean;
        int i11 = i10;
        return dpiProfileReportBean.copy((i11 & 1) != 0 ? dpiProfileReportBean2.profileId : str, (i11 & 2) != 0 ? dpiProfileReportBean2.profileName : str2, (i11 & 4) != 0 ? dpiProfileReportBean2.trafficInfo : trafficInfo2, (i11 & 8) != 0 ? dpiProfileReportBean2.elapsedTimeInfo : elapsedTimeInfo2, (i11 & 16) != 0 ? dpiProfileReportBean2.mostUsedCategoriesByTraffic : list, (i11 & 32) != 0 ? dpiProfileReportBean2.mostUsedCategoriesByTime : list2, (i11 & 64) != 0 ? dpiProfileReportBean2.mostUsedAppsByTraffic : list3, (i11 & 128) != 0 ? dpiProfileReportBean2.mostUsedAppsByTime : list4, (i11 & 256) != 0 ? dpiProfileReportBean2.mostVisitedWebsites : list5, (i11 & 512) != 0 ? dpiProfileReportBean2.mostBlockedWebsites : list6);
    }

    @Nullable
    public final String component1() {
        return this.profileId;
    }

    @Nullable
    public final List<WebsiteBean> component10() {
        return this.mostBlockedWebsites;
    }

    @Nullable
    public final String component2() {
        return this.profileName;
    }

    @Nullable
    public final TrafficInfo component3() {
        return this.trafficInfo;
    }

    @Nullable
    public final ElapsedTimeInfo component4() {
        return this.elapsedTimeInfo;
    }

    @Nullable
    public final List<DpiReportAppInfo> component5() {
        return this.mostUsedCategoriesByTraffic;
    }

    @Nullable
    public final List<DpiReportAppInfo> component6() {
        return this.mostUsedCategoriesByTime;
    }

    @Nullable
    public final List<DpiReportAppInfo> component7() {
        return this.mostUsedAppsByTraffic;
    }

    @Nullable
    public final List<DpiReportAppInfo> component8() {
        return this.mostUsedAppsByTime;
    }

    @Nullable
    public final List<WebsiteBean> component9() {
        return this.mostVisitedWebsites;
    }

    @NotNull
    public final DpiProfileReportBean copy(@Nullable String str, @Nullable String str2, @Nullable TrafficInfo trafficInfo2, @Nullable ElapsedTimeInfo elapsedTimeInfo2, @Nullable List<DpiReportAppInfo> list, @Nullable List<DpiReportAppInfo> list2, @Nullable List<DpiReportAppInfo> list3, @Nullable List<DpiReportAppInfo> list4, @Nullable List<WebsiteBean> list5, @Nullable List<WebsiteBean> list6) {
        return new DpiProfileReportBean(str, str2, trafficInfo2, elapsedTimeInfo2, list, list2, list3, list4, list5, list6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DpiProfileReportBean)) {
            return false;
        }
        DpiProfileReportBean dpiProfileReportBean = (DpiProfileReportBean) obj;
        return f0.g(this.profileId, dpiProfileReportBean.profileId) && f0.g(this.profileName, dpiProfileReportBean.profileName) && f0.g(this.trafficInfo, dpiProfileReportBean.trafficInfo) && f0.g(this.elapsedTimeInfo, dpiProfileReportBean.elapsedTimeInfo) && f0.g(this.mostUsedCategoriesByTraffic, dpiProfileReportBean.mostUsedCategoriesByTraffic) && f0.g(this.mostUsedCategoriesByTime, dpiProfileReportBean.mostUsedCategoriesByTime) && f0.g(this.mostUsedAppsByTraffic, dpiProfileReportBean.mostUsedAppsByTraffic) && f0.g(this.mostUsedAppsByTime, dpiProfileReportBean.mostUsedAppsByTime) && f0.g(this.mostVisitedWebsites, dpiProfileReportBean.mostVisitedWebsites) && f0.g(this.mostBlockedWebsites, dpiProfileReportBean.mostBlockedWebsites);
    }

    @Nullable
    public final ElapsedTimeInfo getElapsedTimeInfo() {
        return this.elapsedTimeInfo;
    }

    @Nullable
    public final List<WebsiteBean> getMostBlockedWebsites() {
        return this.mostBlockedWebsites;
    }

    @Nullable
    public final List<DpiReportAppInfo> getMostUsedAppsByTime() {
        return this.mostUsedAppsByTime;
    }

    @Nullable
    public final List<DpiReportAppInfo> getMostUsedAppsByTraffic() {
        return this.mostUsedAppsByTraffic;
    }

    @Nullable
    public final List<DpiReportAppInfo> getMostUsedCategoriesByTime() {
        return this.mostUsedCategoriesByTime;
    }

    @Nullable
    public final List<DpiReportAppInfo> getMostUsedCategoriesByTraffic() {
        return this.mostUsedCategoriesByTraffic;
    }

    @Nullable
    public final List<WebsiteBean> getMostVisitedWebsites() {
        return this.mostVisitedWebsites;
    }

    @Nullable
    public final String getProfileId() {
        return this.profileId;
    }

    @Nullable
    public final String getProfileName() {
        return this.profileName;
    }

    @Nullable
    public final TrafficInfo getTrafficInfo() {
        return this.trafficInfo;
    }

    public int hashCode() {
        String str = this.profileId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.profileName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TrafficInfo trafficInfo2 = this.trafficInfo;
        int hashCode3 = (hashCode2 + (trafficInfo2 == null ? 0 : trafficInfo2.hashCode())) * 31;
        ElapsedTimeInfo elapsedTimeInfo2 = this.elapsedTimeInfo;
        int hashCode4 = (hashCode3 + (elapsedTimeInfo2 == null ? 0 : elapsedTimeInfo2.hashCode())) * 31;
        List<DpiReportAppInfo> list = this.mostUsedCategoriesByTraffic;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<DpiReportAppInfo> list2 = this.mostUsedCategoriesByTime;
        int hashCode6 = (hashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<DpiReportAppInfo> list3 = this.mostUsedAppsByTraffic;
        int hashCode7 = (hashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<DpiReportAppInfo> list4 = this.mostUsedAppsByTime;
        int hashCode8 = (hashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<WebsiteBean> list5 = this.mostVisitedWebsites;
        int hashCode9 = (hashCode8 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<WebsiteBean> list6 = this.mostBlockedWebsites;
        if (list6 != null) {
            i10 = list6.hashCode();
        }
        return hashCode9 + i10;
    }

    public final void setProfileId(@Nullable String str) {
        this.profileId = str;
    }

    public final void setProfileName(@Nullable String str) {
        this.profileName = str;
    }

    @NotNull
    public String toString() {
        return "DpiProfileReportBean(profileId=" + this.profileId + ", profileName=" + this.profileName + ", trafficInfo=" + this.trafficInfo + ", elapsedTimeInfo=" + this.elapsedTimeInfo + ", mostUsedCategoriesByTraffic=" + this.mostUsedCategoriesByTraffic + ", mostUsedCategoriesByTime=" + this.mostUsedCategoriesByTime + ", mostUsedAppsByTraffic=" + this.mostUsedAppsByTraffic + ", mostUsedAppsByTime=" + this.mostUsedAppsByTime + ", mostVisitedWebsites=" + this.mostVisitedWebsites + ", mostBlockedWebsites=" + this.mostBlockedWebsites + ')';
    }
}
