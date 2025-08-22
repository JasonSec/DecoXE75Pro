package com.tplink.apps.network.cloud.nbu.model.homecare;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppIconBean;", "", "appId", "", "appIcons", "Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppIconParams;", "(ILcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppIconParams;)V", "getAppIcons", "()Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppIconParams;", "getAppId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class DpiAppIconBean {
    @NotNull
    private final DpiAppIconParams appIcons;
    private final int appId;

    public DpiAppIconBean(int i10, @NotNull DpiAppIconParams dpiAppIconParams) {
        f0.p(dpiAppIconParams, "appIcons");
        this.appId = i10;
        this.appIcons = dpiAppIconParams;
    }

    public static /* synthetic */ DpiAppIconBean copy$default(DpiAppIconBean dpiAppIconBean, int i10, DpiAppIconParams dpiAppIconParams, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = dpiAppIconBean.appId;
        }
        if ((i11 & 2) != 0) {
            dpiAppIconParams = dpiAppIconBean.appIcons;
        }
        return dpiAppIconBean.copy(i10, dpiAppIconParams);
    }

    public final int component1() {
        return this.appId;
    }

    @NotNull
    public final DpiAppIconParams component2() {
        return this.appIcons;
    }

    @NotNull
    public final DpiAppIconBean copy(int i10, @NotNull DpiAppIconParams dpiAppIconParams) {
        f0.p(dpiAppIconParams, "appIcons");
        return new DpiAppIconBean(i10, dpiAppIconParams);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DpiAppIconBean)) {
            return false;
        }
        DpiAppIconBean dpiAppIconBean = (DpiAppIconBean) obj;
        return this.appId == dpiAppIconBean.appId && f0.g(this.appIcons, dpiAppIconBean.appIcons);
    }

    @NotNull
    public final DpiAppIconParams getAppIcons() {
        return this.appIcons;
    }

    public final int getAppId() {
        return this.appId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.appId) * 31) + this.appIcons.hashCode();
    }

    @NotNull
    public String toString() {
        return "DpiAppIconBean(appId=" + this.appId + ", appIcons=" + this.appIcons + ')';
    }
}
