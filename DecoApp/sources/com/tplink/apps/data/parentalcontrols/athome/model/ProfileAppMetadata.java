package com.tplink.apps.data.parentalcontrols.athome.model;

import java.io.Serializable;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002BU\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u0002J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nHÆ\u0003JW\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010\u001b\u001a\u0004\u0018\u00010%HÖ\u0003J\b\u0010&\u001a\u0004\u0018\u00010\u0004J\t\u0010'\u001a\u00020\u001aHÖ\u0001J\u0010\u0010(\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010*J\u0010\u0010(\u001a\u00020$2\b\u0010+\u001a\u0004\u0018\u00010,J\t\u0010-\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u000fR&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006."}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileAppMetadata;", "Ljava/io/Serializable;", "", "categoryId", "", "categoryName", "appId", "appName", "appIcon", "localizeAppNameMap", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAppIcon", "()Ljava/lang/String;", "setAppIcon", "(Ljava/lang/String;)V", "getAppId", "getAppName", "getCategoryId", "getCategoryName", "setCategoryName", "getLocalizeAppNameMap", "()Ljava/util/Map;", "setLocalizeAppNameMap", "(Ljava/util/Map;)V", "compareTo", "", "other", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "", "getLocalizeAppName", "hashCode", "isAppSelect", "dpiAppAllow", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppAllow;", "appLimitRule", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppLimitRule;", "toString", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileAppMetadata implements Serializable, Comparable<ProfileAppMetadata> {
    @Nullable
    private String appIcon;
    @NotNull
    private final String appId;
    @Nullable
    private final String appName;
    @NotNull
    private final String categoryId;
    @Nullable
    private String categoryName;
    @NotNull
    private Map<String, String> localizeAppNameMap;

    @JvmOverloads
    public ProfileAppMetadata() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (Map) null, 63, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProfileAppMetadata(@NotNull String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, (Map) null, 62, (u) null);
        f0.p(str, "categoryId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProfileAppMetadata(@NotNull String str, @Nullable String str2) {
        this(str, str2, (String) null, (String) null, (String) null, (Map) null, 60, (u) null);
        f0.p(str, "categoryId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProfileAppMetadata(@NotNull String str, @Nullable String str2, @NotNull String str3) {
        this(str, str2, str3, (String) null, (String) null, (Map) null, 56, (u) null);
        f0.p(str, "categoryId");
        f0.p(str3, "appId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProfileAppMetadata(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, (Map) null, 48, (u) null);
        f0.p(str, "categoryId");
        f0.p(str3, "appId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProfileAppMetadata(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, (Map) null, 32, (u) null);
        f0.p(str, "categoryId");
        f0.p(str3, "appId");
    }

    @JvmOverloads
    public ProfileAppMetadata(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull Map<String, String> map) {
        f0.p(str, "categoryId");
        f0.p(str3, "appId");
        f0.p(map, "localizeAppNameMap");
        this.categoryId = str;
        this.categoryName = str2;
        this.appId = str3;
        this.appName = str4;
        this.appIcon = str5;
        this.localizeAppNameMap = map;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ProfileAppMetadata(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.util.Map r10, int r11, kotlin.jvm.internal.u r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            java.lang.String r0 = ""
            if (r12 == 0) goto L_0x0008
            r12 = r0
            goto L_0x0009
        L_0x0008:
            r12 = r5
        L_0x0009:
            r5 = r11 & 2
            r1 = 0
            if (r5 == 0) goto L_0x0010
            r2 = r1
            goto L_0x0011
        L_0x0010:
            r2 = r6
        L_0x0011:
            r5 = r11 & 4
            if (r5 == 0) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r0 = r7
        L_0x0017:
            r5 = r11 & 8
            if (r5 == 0) goto L_0x001d
            r3 = r1
            goto L_0x001e
        L_0x001d:
            r3 = r8
        L_0x001e:
            r5 = r11 & 16
            if (r5 == 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r1 = r9
        L_0x0024:
            r5 = r11 & 32
            if (r5 == 0) goto L_0x002c
            java.util.Map r10 = kotlin.collections.u0.z()
        L_0x002c:
            r11 = r10
            r5 = r4
            r6 = r12
            r7 = r2
            r8 = r0
            r9 = r3
            r10 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ProfileAppMetadata copy$default(ProfileAppMetadata profileAppMetadata, String str, String str2, String str3, String str4, String str5, Map<String, String> map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = profileAppMetadata.categoryId;
        }
        if ((i10 & 2) != 0) {
            str2 = profileAppMetadata.categoryName;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = profileAppMetadata.appId;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = profileAppMetadata.appName;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = profileAppMetadata.appIcon;
        }
        String str9 = str5;
        if ((i10 & 32) != 0) {
            map = profileAppMetadata.localizeAppNameMap;
        }
        return profileAppMetadata.copy(str, str6, str7, str8, str9, map);
    }

    public int compareTo(@NotNull ProfileAppMetadata profileAppMetadata) {
        f0.p(profileAppMetadata, "other");
        String localizeAppName = getLocalizeAppName();
        String localizeAppName2 = profileAppMetadata.getLocalizeAppName();
        if (localizeAppName == null && localizeAppName2 == null) {
            return 0;
        }
        if (localizeAppName == null) {
            return 1;
        }
        if (localizeAppName2 == null) {
            return -1;
        }
        return u.r1(localizeAppName, localizeAppName2, true);
    }

    @NotNull
    public final String component1() {
        return this.categoryId;
    }

    @Nullable
    public final String component2() {
        return this.categoryName;
    }

    @NotNull
    public final String component3() {
        return this.appId;
    }

    @Nullable
    public final String component4() {
        return this.appName;
    }

    @Nullable
    public final String component5() {
        return this.appIcon;
    }

    @NotNull
    public final Map<String, String> component6() {
        return this.localizeAppNameMap;
    }

    @NotNull
    public final ProfileAppMetadata copy(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull Map<String, String> map) {
        f0.p(str, "categoryId");
        f0.p(str3, "appId");
        f0.p(map, "localizeAppNameMap");
        return new ProfileAppMetadata(str, str2, str3, str4, str5, map);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileAppMetadata)) {
            return false;
        }
        ProfileAppMetadata profileAppMetadata = (ProfileAppMetadata) obj;
        return f0.g(this.categoryId, profileAppMetadata.categoryId) && f0.g(this.categoryName, profileAppMetadata.categoryName) && f0.g(this.appId, profileAppMetadata.appId) && f0.g(this.appName, profileAppMetadata.appName) && f0.g(this.appIcon, profileAppMetadata.appIcon) && f0.g(this.localizeAppNameMap, profileAppMetadata.localizeAppNameMap);
    }

    @Nullable
    public final String getAppIcon() {
        return this.appIcon;
    }

    @NotNull
    public final String getAppId() {
        return this.appId;
    }

    @Nullable
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    public final String getCategoryName() {
        return this.categoryName;
    }

    @Nullable
    public final String getLocalizeAppName() {
        String locale = Locale.getDefault().toString();
        f0.o(locale, "getDefault().toString()");
        if (locale.length() >= 5) {
            locale = locale.substring(0, 5);
            f0.o(locale, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        String str = this.localizeAppNameMap.get(locale);
        return str == null ? this.appName : str;
    }

    @NotNull
    public final Map<String, String> getLocalizeAppNameMap() {
        return this.localizeAppNameMap;
    }

    public int hashCode() {
        int hashCode = this.categoryId.hashCode() * 31;
        String str = this.categoryName;
        int i10 = 0;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.appId.hashCode()) * 31;
        String str2 = this.appName;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.appIcon;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return ((hashCode3 + i10) * 31) + this.localizeAppNameMap.hashCode();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r1 = r4.getCategoryList();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isAppSelect(@org.jetbrains.annotations.Nullable com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L_0x0010
            java.util.List r1 = r4.getCategoryList()
            if (r1 == 0) goto L_0x0010
            java.lang.String r2 = r3.categoryId
            boolean r1 = r1.contains(r2)
            goto L_0x0011
        L_0x0010:
            r1 = r0
        L_0x0011:
            if (r4 == 0) goto L_0x001f
            java.util.List r4 = r4.getAppList()
            if (r4 == 0) goto L_0x001f
            java.lang.String r0 = r3.appId
            boolean r0 = r4.contains(r0)
        L_0x001f:
            r4 = r1 | r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata.isAppSelect(com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r1 = r4.getCategoryList();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isAppSelect(@org.jetbrains.annotations.Nullable com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L_0x0010
            java.util.List r1 = r4.getCategoryList()
            if (r1 == 0) goto L_0x0010
            java.lang.String r2 = r3.categoryId
            boolean r1 = r1.contains(r2)
            goto L_0x0011
        L_0x0010:
            r1 = r0
        L_0x0011:
            if (r4 == 0) goto L_0x001f
            java.util.List r4 = r4.getAppList()
            if (r4 == 0) goto L_0x001f
            java.lang.String r0 = r3.appId
            boolean r0 = r4.contains(r0)
        L_0x001f:
            r4 = r1 | r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata.isAppSelect(com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule):boolean");
    }

    public final void setAppIcon(@Nullable String str) {
        this.appIcon = str;
    }

    public final void setCategoryName(@Nullable String str) {
        this.categoryName = str;
    }

    public final void setLocalizeAppNameMap(@NotNull Map<String, String> map) {
        f0.p(map, "<set-?>");
        this.localizeAppNameMap = map;
    }

    @NotNull
    public String toString() {
        return "ProfileAppMetadata(categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", appId=" + this.appId + ", appName=" + this.appName + ", appIcon=" + this.appIcon + ", localizeAppNameMap=" + this.localizeAppNameMap + ')';
    }
}
