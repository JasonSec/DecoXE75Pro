package com.tplink.apps.data.report.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BO\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JQ\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006)"}, d2 = {"Lcom/tplink/apps/data/report/model/FamilyCareProfileBean;", "Ljava/io/Serializable;", "profileId", "", "profileName", "spendTimeSlot", "Lcom/tplink/apps/data/report/model/SpentTimeSlotBean;", "visitWebsiteList", "", "Lcom/tplink/apps/data/report/model/WebsiteBean;", "filterWebsiteList", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/data/report/model/SpentTimeSlotBean;Ljava/util/List;Ljava/util/List;)V", "getFilterWebsiteList", "()Ljava/util/List;", "setFilterWebsiteList", "(Ljava/util/List;)V", "getProfileId", "()Ljava/lang/String;", "setProfileId", "(Ljava/lang/String;)V", "getProfileName", "setProfileName", "getSpendTimeSlot", "()Lcom/tplink/apps/data/report/model/SpentTimeSlotBean;", "setSpendTimeSlot", "(Lcom/tplink/apps/data/report/model/SpentTimeSlotBean;)V", "getVisitWebsiteList", "setVisitWebsiteList", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FamilyCareProfileBean implements Serializable {
    @Nullable
    private List<WebsiteBean> filterWebsiteList;
    @Nullable
    private String profileId;
    @Nullable
    private String profileName;
    @Nullable
    private SpentTimeSlotBean spendTimeSlot;
    @Nullable
    private List<WebsiteBean> visitWebsiteList;

    @JvmOverloads
    public FamilyCareProfileBean() {
        this((String) null, (String) null, (SpentTimeSlotBean) null, (List) null, (List) null, 31, (u) null);
    }

    @JvmOverloads
    public FamilyCareProfileBean(@Nullable String str) {
        this(str, (String) null, (SpentTimeSlotBean) null, (List) null, (List) null, 30, (u) null);
    }

    @JvmOverloads
    public FamilyCareProfileBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, (SpentTimeSlotBean) null, (List) null, (List) null, 28, (u) null);
    }

    @JvmOverloads
    public FamilyCareProfileBean(@Nullable String str, @Nullable String str2, @Nullable SpentTimeSlotBean spentTimeSlotBean) {
        this(str, str2, spentTimeSlotBean, (List) null, (List) null, 24, (u) null);
    }

    @JvmOverloads
    public FamilyCareProfileBean(@Nullable String str, @Nullable String str2, @Nullable SpentTimeSlotBean spentTimeSlotBean, @Nullable List<WebsiteBean> list) {
        this(str, str2, spentTimeSlotBean, list, (List) null, 16, (u) null);
    }

    @JvmOverloads
    public FamilyCareProfileBean(@Nullable String str, @Nullable String str2, @Nullable SpentTimeSlotBean spentTimeSlotBean, @Nullable List<WebsiteBean> list, @Nullable List<WebsiteBean> list2) {
        this.profileId = str;
        this.profileName = str2;
        this.spendTimeSlot = spentTimeSlotBean;
        this.visitWebsiteList = list;
        this.filterWebsiteList = list2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FamilyCareProfileBean(java.lang.String r5, java.lang.String r6, com.tplink.apps.data.report.model.SpentTimeSlotBean r7, java.util.List r8, java.util.List r9, int r10, kotlin.jvm.internal.u r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.report.model.FamilyCareProfileBean.<init>(java.lang.String, java.lang.String, com.tplink.apps.data.report.model.SpentTimeSlotBean, java.util.List, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ FamilyCareProfileBean copy$default(FamilyCareProfileBean familyCareProfileBean, String str, String str2, SpentTimeSlotBean spentTimeSlotBean, List<WebsiteBean> list, List<WebsiteBean> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = familyCareProfileBean.profileId;
        }
        if ((i10 & 2) != 0) {
            str2 = familyCareProfileBean.profileName;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            spentTimeSlotBean = familyCareProfileBean.spendTimeSlot;
        }
        SpentTimeSlotBean spentTimeSlotBean2 = spentTimeSlotBean;
        if ((i10 & 8) != 0) {
            list = familyCareProfileBean.visitWebsiteList;
        }
        List<WebsiteBean> list3 = list;
        if ((i10 & 16) != 0) {
            list2 = familyCareProfileBean.filterWebsiteList;
        }
        return familyCareProfileBean.copy(str, str3, spentTimeSlotBean2, list3, list2);
    }

    @Nullable
    public final String component1() {
        return this.profileId;
    }

    @Nullable
    public final String component2() {
        return this.profileName;
    }

    @Nullable
    public final SpentTimeSlotBean component3() {
        return this.spendTimeSlot;
    }

    @Nullable
    public final List<WebsiteBean> component4() {
        return this.visitWebsiteList;
    }

    @Nullable
    public final List<WebsiteBean> component5() {
        return this.filterWebsiteList;
    }

    @NotNull
    public final FamilyCareProfileBean copy(@Nullable String str, @Nullable String str2, @Nullable SpentTimeSlotBean spentTimeSlotBean, @Nullable List<WebsiteBean> list, @Nullable List<WebsiteBean> list2) {
        return new FamilyCareProfileBean(str, str2, spentTimeSlotBean, list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FamilyCareProfileBean)) {
            return false;
        }
        FamilyCareProfileBean familyCareProfileBean = (FamilyCareProfileBean) obj;
        return f0.g(this.profileId, familyCareProfileBean.profileId) && f0.g(this.profileName, familyCareProfileBean.profileName) && f0.g(this.spendTimeSlot, familyCareProfileBean.spendTimeSlot) && f0.g(this.visitWebsiteList, familyCareProfileBean.visitWebsiteList) && f0.g(this.filterWebsiteList, familyCareProfileBean.filterWebsiteList);
    }

    @Nullable
    public final List<WebsiteBean> getFilterWebsiteList() {
        return this.filterWebsiteList;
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
    public final SpentTimeSlotBean getSpendTimeSlot() {
        return this.spendTimeSlot;
    }

    @Nullable
    public final List<WebsiteBean> getVisitWebsiteList() {
        return this.visitWebsiteList;
    }

    public int hashCode() {
        String str = this.profileId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.profileName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SpentTimeSlotBean spentTimeSlotBean = this.spendTimeSlot;
        int hashCode3 = (hashCode2 + (spentTimeSlotBean == null ? 0 : spentTimeSlotBean.hashCode())) * 31;
        List<WebsiteBean> list = this.visitWebsiteList;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<WebsiteBean> list2 = this.filterWebsiteList;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode4 + i10;
    }

    public final void setFilterWebsiteList(@Nullable List<WebsiteBean> list) {
        this.filterWebsiteList = list;
    }

    public final void setProfileId(@Nullable String str) {
        this.profileId = str;
    }

    public final void setProfileName(@Nullable String str) {
        this.profileName = str;
    }

    public final void setSpendTimeSlot(@Nullable SpentTimeSlotBean spentTimeSlotBean) {
        this.spendTimeSlot = spentTimeSlotBean;
    }

    public final void setVisitWebsiteList(@Nullable List<WebsiteBean> list) {
        this.visitWebsiteList = list;
    }

    @NotNull
    public String toString() {
        return "FamilyCareProfileBean(profileId=" + this.profileId + ", profileName=" + this.profileName + ", spendTimeSlot=" + this.spendTimeSlot + ", visitWebsiteList=" + this.visitWebsiteList + ", filterWebsiteList=" + this.filterWebsiteList + ')';
    }
}
