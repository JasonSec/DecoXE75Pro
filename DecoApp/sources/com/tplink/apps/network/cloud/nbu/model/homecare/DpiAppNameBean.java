package com.tplink.apps.network.cloud.nbu.model.homecare;

import androidx.annotation.Keep;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import ob.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppNameBean;", "", "appId", "", "appName", "", "nameMap", "", "(ILjava/lang/String;Ljava/util/Map;)V", "getAppId", "()I", "getAppName", "()Ljava/lang/String;", "getNameMap", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class DpiAppNameBean {
    private final int appId;
    @NotNull
    private final String appName;
    @NotNull
    private final Map<String, String> nameMap;

    public DpiAppNameBean(int i10, @NotNull String str, @NotNull Map<String, String> map) {
        f0.p(str, a.e.f49627a);
        f0.p(map, "nameMap");
        this.appId = i10;
        this.appName = str;
        this.nameMap = map;
    }

    public static /* synthetic */ DpiAppNameBean copy$default(DpiAppNameBean dpiAppNameBean, int i10, String str, Map<String, String> map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = dpiAppNameBean.appId;
        }
        if ((i11 & 2) != 0) {
            str = dpiAppNameBean.appName;
        }
        if ((i11 & 4) != 0) {
            map = dpiAppNameBean.nameMap;
        }
        return dpiAppNameBean.copy(i10, str, map);
    }

    public final int component1() {
        return this.appId;
    }

    @NotNull
    public final String component2() {
        return this.appName;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.nameMap;
    }

    @NotNull
    public final DpiAppNameBean copy(int i10, @NotNull String str, @NotNull Map<String, String> map) {
        f0.p(str, a.e.f49627a);
        f0.p(map, "nameMap");
        return new DpiAppNameBean(i10, str, map);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DpiAppNameBean)) {
            return false;
        }
        DpiAppNameBean dpiAppNameBean = (DpiAppNameBean) obj;
        return this.appId == dpiAppNameBean.appId && f0.g(this.appName, dpiAppNameBean.appName) && f0.g(this.nameMap, dpiAppNameBean.nameMap);
    }

    public final int getAppId() {
        return this.appId;
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    public final Map<String, String> getNameMap() {
        return this.nameMap;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.appId) * 31) + this.appName.hashCode()) * 31) + this.nameMap.hashCode();
    }

    @NotNull
    public String toString() {
        return "DpiAppNameBean(appId=" + this.appId + ", appName=" + this.appName + ", nameMap=" + this.nameMap + ')';
    }
}
