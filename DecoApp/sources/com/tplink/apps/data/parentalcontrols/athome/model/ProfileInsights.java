package com.tplink.apps.data.parentalcontrols.athome.model;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.app.FrameMetricsAggregator;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.net.nntp.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0001\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006¢\u0006\u0002\u0010\u0012J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006HÆ\u0003J\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00062\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020\u0003HÖ\u0001J\t\u0010>\u001a\u00020\u000bHÖ\u0001R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0014\"\u0004\b-\u0010\u0016¨\u0006?"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "Ljava/io/Serializable;", "totalElapsedTime", "", "elapsedTimeVariation", "visitWebsiteList", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightWebsite;", "filterWebsiteList", "elapsedTimeList", "profileId", "", "mostUsedCategoryList", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedAppCategory;", "mostUsedAppList", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedApp;", "clientElapsedTimeList", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedClient;", "(ILjava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getClientElapsedTimeList", "()Ljava/util/List;", "setClientElapsedTimeList", "(Ljava/util/List;)V", "getElapsedTimeList", "setElapsedTimeList", "getElapsedTimeVariation", "()Ljava/lang/Integer;", "setElapsedTimeVariation", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getFilterWebsiteList", "setFilterWebsiteList", "getMostUsedAppList", "setMostUsedAppList", "getMostUsedCategoryList", "setMostUsedCategoryList", "getProfileId", "()Ljava/lang/String;", "setProfileId", "(Ljava/lang/String;)V", "getTotalElapsedTime", "()I", "setTotalElapsedTime", "(I)V", "getVisitWebsiteList", "setVisitWebsiteList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "equals", "", "other", "", "hashCode", "toString", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileInsights implements Serializable {
    @Nullable
    private List<ProfileInsightDpiUsedClient> clientElapsedTimeList;
    @Nullable
    private List<Integer> elapsedTimeList;
    @Nullable
    private Integer elapsedTimeVariation;
    @Nullable
    private List<ProfileInsightWebsite> filterWebsiteList;
    @Nullable
    private List<ProfileInsightDpiUsedApp> mostUsedAppList;
    @Nullable
    private List<ProfileInsightDpiUsedAppCategory> mostUsedCategoryList;
    @Nullable
    private String profileId;
    private int totalElapsedTime;
    @Nullable
    private List<ProfileInsightWebsite> visitWebsiteList;

    @JvmOverloads
    public ProfileInsights() {
        this(0, (Integer) null, (List) null, (List) null, (List) null, (String) null, (List) null, (List) null, (List) null, FrameMetricsAggregator.f8108u, (u) null);
    }

    @JvmOverloads
    public ProfileInsights(int i10) {
        this(i10, (Integer) null, (List) null, (List) null, (List) null, (String) null, (List) null, (List) null, (List) null, v.g.f6263r, (u) null);
    }

    @JvmOverloads
    public ProfileInsights(int i10, @Nullable Integer num) {
        this(i10, num, (List) null, (List) null, (List) null, (String) null, (List) null, (List) null, (List) null, v.g.f6261p, (u) null);
    }

    @JvmOverloads
    public ProfileInsights(int i10, @Nullable Integer num, @Nullable List<ProfileInsightWebsite> list) {
        this(i10, num, list, (List) null, (List) null, (String) null, (List) null, (List) null, (List) null, 504, (u) null);
    }

    @JvmOverloads
    public ProfileInsights(int i10, @Nullable Integer num, @Nullable List<ProfileInsightWebsite> list, @Nullable List<ProfileInsightWebsite> list2) {
        this(i10, num, list, list2, (List) null, (String) null, (List) null, (List) null, (List) null, 496, (u) null);
    }

    @JvmOverloads
    public ProfileInsights(int i10, @Nullable Integer num, @Nullable List<ProfileInsightWebsite> list, @Nullable List<ProfileInsightWebsite> list2, @Nullable List<Integer> list3) {
        this(i10, num, list, list2, list3, (String) null, (List) null, (List) null, (List) null, h.G, (u) null);
    }

    @JvmOverloads
    public ProfileInsights(int i10, @Nullable Integer num, @Nullable List<ProfileInsightWebsite> list, @Nullable List<ProfileInsightWebsite> list2, @Nullable List<Integer> list3, @Nullable String str) {
        this(i10, num, list, list2, list3, str, (List) null, (List) null, (List) null, 448, (u) null);
    }

    @JvmOverloads
    public ProfileInsights(int i10, @Nullable Integer num, @Nullable List<ProfileInsightWebsite> list, @Nullable List<ProfileInsightWebsite> list2, @Nullable List<Integer> list3, @Nullable String str, @Nullable List<ProfileInsightDpiUsedAppCategory> list4) {
        this(i10, num, list, list2, list3, str, list4, (List) null, (List) null, 384, (u) null);
    }

    @JvmOverloads
    public ProfileInsights(int i10, @Nullable Integer num, @Nullable List<ProfileInsightWebsite> list, @Nullable List<ProfileInsightWebsite> list2, @Nullable List<Integer> list3, @Nullable String str, @Nullable List<ProfileInsightDpiUsedAppCategory> list4, @Nullable List<ProfileInsightDpiUsedApp> list5) {
        this(i10, num, list, list2, list3, str, list4, list5, (List) null, 256, (u) null);
    }

    @JvmOverloads
    public ProfileInsights(int i10, @Nullable Integer num, @Nullable List<ProfileInsightWebsite> list, @Nullable List<ProfileInsightWebsite> list2, @Nullable List<Integer> list3, @Nullable String str, @Nullable List<ProfileInsightDpiUsedAppCategory> list4, @Nullable List<ProfileInsightDpiUsedApp> list5, @Nullable List<ProfileInsightDpiUsedClient> list6) {
        this.totalElapsedTime = i10;
        this.elapsedTimeVariation = num;
        this.visitWebsiteList = list;
        this.filterWebsiteList = list2;
        this.elapsedTimeList = list3;
        this.profileId = str;
        this.mostUsedCategoryList = list4;
        this.mostUsedAppList = list5;
        this.clientElapsedTimeList = list6;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ProfileInsights(int r11, java.lang.Integer r12, java.util.List r13, java.util.List r14, java.util.List r15, java.lang.String r16, java.util.List r17, java.util.List r18, java.util.List r19, int r20, kotlin.jvm.internal.u r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x0009
        L_0x0008:
            r1 = r11
        L_0x0009:
            r2 = r0 & 2
            r3 = 0
            if (r2 == 0) goto L_0x0010
            r2 = r3
            goto L_0x0011
        L_0x0010:
            r2 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r3
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r3
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r3
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r3
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r3
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003c
            r9 = r3
            goto L_0x003e
        L_0x003c:
            r9 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r3 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r2
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r3
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights.<init>(int, java.lang.Integer, java.util.List, java.util.List, java.util.List, java.lang.String, java.util.List, java.util.List, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ProfileInsights copy$default(ProfileInsights profileInsights, int i10, Integer num, List list, List list2, List list3, String str, List list4, List list5, List list6, int i11, Object obj) {
        ProfileInsights profileInsights2 = profileInsights;
        int i12 = i11;
        return profileInsights.copy((i12 & 1) != 0 ? profileInsights2.totalElapsedTime : i10, (i12 & 2) != 0 ? profileInsights2.elapsedTimeVariation : num, (i12 & 4) != 0 ? profileInsights2.visitWebsiteList : list, (i12 & 8) != 0 ? profileInsights2.filterWebsiteList : list2, (i12 & 16) != 0 ? profileInsights2.elapsedTimeList : list3, (i12 & 32) != 0 ? profileInsights2.profileId : str, (i12 & 64) != 0 ? profileInsights2.mostUsedCategoryList : list4, (i12 & 128) != 0 ? profileInsights2.mostUsedAppList : list5, (i12 & 256) != 0 ? profileInsights2.clientElapsedTimeList : list6);
    }

    public final int component1() {
        return this.totalElapsedTime;
    }

    @Nullable
    public final Integer component2() {
        return this.elapsedTimeVariation;
    }

    @Nullable
    public final List<ProfileInsightWebsite> component3() {
        return this.visitWebsiteList;
    }

    @Nullable
    public final List<ProfileInsightWebsite> component4() {
        return this.filterWebsiteList;
    }

    @Nullable
    public final List<Integer> component5() {
        return this.elapsedTimeList;
    }

    @Nullable
    public final String component6() {
        return this.profileId;
    }

    @Nullable
    public final List<ProfileInsightDpiUsedAppCategory> component7() {
        return this.mostUsedCategoryList;
    }

    @Nullable
    public final List<ProfileInsightDpiUsedApp> component8() {
        return this.mostUsedAppList;
    }

    @Nullable
    public final List<ProfileInsightDpiUsedClient> component9() {
        return this.clientElapsedTimeList;
    }

    @NotNull
    public final ProfileInsights copy(int i10, @Nullable Integer num, @Nullable List<ProfileInsightWebsite> list, @Nullable List<ProfileInsightWebsite> list2, @Nullable List<Integer> list3, @Nullable String str, @Nullable List<ProfileInsightDpiUsedAppCategory> list4, @Nullable List<ProfileInsightDpiUsedApp> list5, @Nullable List<ProfileInsightDpiUsedClient> list6) {
        return new ProfileInsights(i10, num, list, list2, list3, str, list4, list5, list6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileInsights)) {
            return false;
        }
        ProfileInsights profileInsights = (ProfileInsights) obj;
        return this.totalElapsedTime == profileInsights.totalElapsedTime && f0.g(this.elapsedTimeVariation, profileInsights.elapsedTimeVariation) && f0.g(this.visitWebsiteList, profileInsights.visitWebsiteList) && f0.g(this.filterWebsiteList, profileInsights.filterWebsiteList) && f0.g(this.elapsedTimeList, profileInsights.elapsedTimeList) && f0.g(this.profileId, profileInsights.profileId) && f0.g(this.mostUsedCategoryList, profileInsights.mostUsedCategoryList) && f0.g(this.mostUsedAppList, profileInsights.mostUsedAppList) && f0.g(this.clientElapsedTimeList, profileInsights.clientElapsedTimeList);
    }

    @Nullable
    public final List<ProfileInsightDpiUsedClient> getClientElapsedTimeList() {
        return this.clientElapsedTimeList;
    }

    @Nullable
    public final List<Integer> getElapsedTimeList() {
        return this.elapsedTimeList;
    }

    @Nullable
    public final Integer getElapsedTimeVariation() {
        return this.elapsedTimeVariation;
    }

    @Nullable
    public final List<ProfileInsightWebsite> getFilterWebsiteList() {
        return this.filterWebsiteList;
    }

    @Nullable
    public final List<ProfileInsightDpiUsedApp> getMostUsedAppList() {
        return this.mostUsedAppList;
    }

    @Nullable
    public final List<ProfileInsightDpiUsedAppCategory> getMostUsedCategoryList() {
        return this.mostUsedCategoryList;
    }

    @Nullable
    public final String getProfileId() {
        return this.profileId;
    }

    public final int getTotalElapsedTime() {
        return this.totalElapsedTime;
    }

    @Nullable
    public final List<ProfileInsightWebsite> getVisitWebsiteList() {
        return this.visitWebsiteList;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.totalElapsedTime) * 31;
        Integer num = this.elapsedTimeVariation;
        int i10 = 0;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<ProfileInsightWebsite> list = this.visitWebsiteList;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<ProfileInsightWebsite> list2 = this.filterWebsiteList;
        int hashCode4 = (hashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.elapsedTimeList;
        int hashCode5 = (hashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.profileId;
        int hashCode6 = (hashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        List<ProfileInsightDpiUsedAppCategory> list4 = this.mostUsedCategoryList;
        int hashCode7 = (hashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<ProfileInsightDpiUsedApp> list5 = this.mostUsedAppList;
        int hashCode8 = (hashCode7 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<ProfileInsightDpiUsedClient> list6 = this.clientElapsedTimeList;
        if (list6 != null) {
            i10 = list6.hashCode();
        }
        return hashCode8 + i10;
    }

    public final void setClientElapsedTimeList(@Nullable List<ProfileInsightDpiUsedClient> list) {
        this.clientElapsedTimeList = list;
    }

    public final void setElapsedTimeList(@Nullable List<Integer> list) {
        this.elapsedTimeList = list;
    }

    public final void setElapsedTimeVariation(@Nullable Integer num) {
        this.elapsedTimeVariation = num;
    }

    public final void setFilterWebsiteList(@Nullable List<ProfileInsightWebsite> list) {
        this.filterWebsiteList = list;
    }

    public final void setMostUsedAppList(@Nullable List<ProfileInsightDpiUsedApp> list) {
        this.mostUsedAppList = list;
    }

    public final void setMostUsedCategoryList(@Nullable List<ProfileInsightDpiUsedAppCategory> list) {
        this.mostUsedCategoryList = list;
    }

    public final void setProfileId(@Nullable String str) {
        this.profileId = str;
    }

    public final void setTotalElapsedTime(int i10) {
        this.totalElapsedTime = i10;
    }

    public final void setVisitWebsiteList(@Nullable List<ProfileInsightWebsite> list) {
        this.visitWebsiteList = list;
    }

    @NotNull
    public String toString() {
        return "ProfileInsights(totalElapsedTime=" + this.totalElapsedTime + ", elapsedTimeVariation=" + this.elapsedTimeVariation + ", visitWebsiteList=" + this.visitWebsiteList + ", filterWebsiteList=" + this.filterWebsiteList + ", elapsedTimeList=" + this.elapsedTimeList + ", profileId=" + this.profileId + ", mostUsedCategoryList=" + this.mostUsedCategoryList + ", mostUsedAppList=" + this.mostUsedAppList + ", clientElapsedTimeList=" + this.clientElapsedTimeList + ')';
    }
}
