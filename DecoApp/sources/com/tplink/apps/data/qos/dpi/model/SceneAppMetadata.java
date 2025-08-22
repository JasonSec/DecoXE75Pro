package com.tplink.apps.data.qos.dpi.model;

import android.content.Context;
import androidx.annotation.StringRes;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002BS\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\u0010\fJ\u0011\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0000H\u0002J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000bHÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000bHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010\u001d\u001a\u0004\u0018\u00010'HÖ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010(\u001a\u00020)J\b\u0010*\u001a\u0004\u0018\u00010\u0004J\t\u0010+\u001a\u00020\u0006HÖ\u0001J\"\u0010,\u001a\u00020&2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040.2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040.J\t\u00100\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u00061"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "Ljava/io/Serializable;", "", "categoryId", "", "categoryName", "", "appId", "appName", "appIcon", "localizeAppNameMap", "", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAppIcon", "()Ljava/lang/String;", "setAppIcon", "(Ljava/lang/String;)V", "getAppId", "getAppName", "getCategoryId", "getCategoryName", "()I", "setCategoryName", "(I)V", "getLocalizeAppNameMap", "()Ljava/util/Map;", "setLocalizeAppNameMap", "(Ljava/util/Map;)V", "compareTo", "other", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "", "context", "Landroid/content/Context;", "getLocalizeAppName", "hashCode", "isAppSelect", "categoryList", "", "appList", "toString", "dpi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SceneAppMetadata implements Serializable, Comparable<SceneAppMetadata> {
    @Nullable
    private String appIcon;
    @NotNull
    private final String appId;
    @Nullable
    private final String appName;
    @NotNull
    private final String categoryId;
    private int categoryName;
    @NotNull
    private Map<String, String> localizeAppNameMap;

    @JvmOverloads
    public SceneAppMetadata() {
        this((String) null, 0, (String) null, (String) null, (String) null, (Map) null, 63, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SceneAppMetadata(@NotNull String str) {
        this(str, 0, (String) null, (String) null, (String) null, (Map) null, 62, (u) null);
        f0.p(str, "categoryId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SceneAppMetadata(@NotNull String str, @StringRes int i10) {
        this(str, i10, (String) null, (String) null, (String) null, (Map) null, 60, (u) null);
        f0.p(str, "categoryId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SceneAppMetadata(@NotNull String str, @StringRes int i10, @NotNull String str2) {
        this(str, i10, str2, (String) null, (String) null, (Map) null, 56, (u) null);
        f0.p(str, "categoryId");
        f0.p(str2, "appId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SceneAppMetadata(@NotNull String str, @StringRes int i10, @NotNull String str2, @Nullable String str3) {
        this(str, i10, str2, str3, (String) null, (Map) null, 48, (u) null);
        f0.p(str, "categoryId");
        f0.p(str2, "appId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SceneAppMetadata(@NotNull String str, @StringRes int i10, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
        this(str, i10, str2, str3, str4, (Map) null, 32, (u) null);
        f0.p(str, "categoryId");
        f0.p(str2, "appId");
    }

    @JvmOverloads
    public SceneAppMetadata(@NotNull String str, @StringRes int i10, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Map<String, String> map) {
        f0.p(str, "categoryId");
        f0.p(str2, "appId");
        f0.p(map, "localizeAppNameMap");
        this.categoryId = str;
        this.categoryName = i10;
        this.appId = str2;
        this.appName = str3;
        this.appIcon = str4;
        this.localizeAppNameMap = map;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SceneAppMetadata(java.lang.String r5, int r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.util.Map r10, int r11, kotlin.jvm.internal.u r12) {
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
            if (r5 == 0) goto L_0x000e
            r6 = 0
        L_0x000e:
            r1 = r6
            r5 = r11 & 4
            if (r5 == 0) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r0 = r7
        L_0x0015:
            r5 = r11 & 8
            r6 = 0
            if (r5 == 0) goto L_0x001c
            r2 = r6
            goto L_0x001d
        L_0x001c:
            r2 = r8
        L_0x001d:
            r5 = r11 & 16
            if (r5 == 0) goto L_0x0023
            r3 = r6
            goto L_0x0024
        L_0x0023:
            r3 = r9
        L_0x0024:
            r5 = r11 & 32
            if (r5 == 0) goto L_0x002c
            java.util.Map r10 = kotlin.collections.u0.z()
        L_0x002c:
            r11 = r10
            r5 = r4
            r6 = r12
            r7 = r1
            r8 = r0
            r9 = r2
            r10 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.qos.dpi.model.SceneAppMetadata.<init>(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.util.Map, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ SceneAppMetadata copy$default(SceneAppMetadata sceneAppMetadata, String str, int i10, String str2, String str3, String str4, Map<String, String> map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = sceneAppMetadata.categoryId;
        }
        if ((i11 & 2) != 0) {
            i10 = sceneAppMetadata.categoryName;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            str2 = sceneAppMetadata.appId;
        }
        String str5 = str2;
        if ((i11 & 8) != 0) {
            str3 = sceneAppMetadata.appName;
        }
        String str6 = str3;
        if ((i11 & 16) != 0) {
            str4 = sceneAppMetadata.appIcon;
        }
        String str7 = str4;
        if ((i11 & 32) != 0) {
            map = sceneAppMetadata.localizeAppNameMap;
        }
        return sceneAppMetadata.copy(str, i12, str5, str6, str7, map);
    }

    public int compareTo(@NotNull SceneAppMetadata sceneAppMetadata) {
        f0.p(sceneAppMetadata, "other");
        String str = this.appName;
        if (str == null && sceneAppMetadata.appName == null) {
            return 0;
        }
        if (str == null) {
            return 1;
        }
        String str2 = sceneAppMetadata.appName;
        if (str2 == null) {
            return -1;
        }
        return u.r1(str, str2, true);
    }

    @NotNull
    public final String component1() {
        return this.categoryId;
    }

    public final int component2() {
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
    public final SceneAppMetadata copy(@NotNull String str, @StringRes int i10, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Map<String, String> map) {
        f0.p(str, "categoryId");
        f0.p(str2, "appId");
        f0.p(map, "localizeAppNameMap");
        return new SceneAppMetadata(str, i10, str2, str3, str4, map);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneAppMetadata)) {
            return false;
        }
        SceneAppMetadata sceneAppMetadata = (SceneAppMetadata) obj;
        return f0.g(this.categoryId, sceneAppMetadata.categoryId) && this.categoryName == sceneAppMetadata.categoryName && f0.g(this.appId, sceneAppMetadata.appId) && f0.g(this.appName, sceneAppMetadata.appName) && f0.g(this.appIcon, sceneAppMetadata.appIcon) && f0.g(this.localizeAppNameMap, sceneAppMetadata.localizeAppNameMap);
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

    public final int getCategoryName() {
        return this.categoryName;
    }

    @Nullable
    public final String getCategoryName(@NotNull Context context) {
        f0.p(context, "context");
        int i10 = this.categoryName;
        if (i10 > 0) {
            return context.getString(i10);
        }
        return null;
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
        int hashCode = ((((this.categoryId.hashCode() * 31) + Integer.hashCode(this.categoryName)) * 31) + this.appId.hashCode()) * 31;
        String str = this.appName;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.appIcon;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((hashCode2 + i10) * 31) + this.localizeAppNameMap.hashCode();
    }

    public final boolean isAppSelect(@NotNull List<String> list, @NotNull List<String> list2) {
        f0.p(list, "categoryList");
        f0.p(list2, "appList");
        return list.contains(this.categoryId) | list2.contains(this.appId);
    }

    public final void setAppIcon(@Nullable String str) {
        this.appIcon = str;
    }

    public final void setCategoryName(int i10) {
        this.categoryName = i10;
    }

    public final void setLocalizeAppNameMap(@NotNull Map<String, String> map) {
        f0.p(map, "<set-?>");
        this.localizeAppNameMap = map;
    }

    @NotNull
    public String toString() {
        return "SceneAppMetadata(categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", appId=" + this.appId + ", appName=" + this.appName + ", appIcon=" + this.appIcon + ", localizeAppNameMap=" + this.localizeAppNameMap + ')';
    }
}
