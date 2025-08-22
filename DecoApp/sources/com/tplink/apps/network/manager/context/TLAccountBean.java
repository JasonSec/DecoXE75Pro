package com.tplink.apps.network.manager.context;

import com.tplink.cloud.context.TCAccountBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/network/manager/context/TLAccountBean;", "Lcom/tplink/cloud/context/TCAccountBean;", "deviceId", "", "deviceMac", "deviceModel", "localAccountUserName", "localAccountPassword", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getDeviceMac", "getDeviceModel", "getLocalAccountPassword", "getLocalAccountUserName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "manager_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TLAccountBean extends TCAccountBean {
    @NotNull
    private final String deviceId;
    @Nullable
    private final String deviceMac;
    @Nullable
    private final String deviceModel;
    @NotNull
    private final String localAccountPassword;
    @NotNull
    private final String localAccountUserName;

    public TLAccountBean(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5) {
        f0.p(str, "deviceId");
        f0.p(str4, "localAccountUserName");
        f0.p(str5, "localAccountPassword");
        this.deviceId = str;
        this.deviceMac = str2;
        this.deviceModel = str3;
        this.localAccountUserName = str4;
        this.localAccountPassword = str5;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TLAccountBean(String str, String str2, String str3, String str4, String str5, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, str4, str5);
    }

    public static /* synthetic */ TLAccountBean copy$default(TLAccountBean tLAccountBean, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = tLAccountBean.deviceId;
        }
        if ((i10 & 2) != 0) {
            str2 = tLAccountBean.deviceMac;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = tLAccountBean.deviceModel;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = tLAccountBean.localAccountUserName;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = tLAccountBean.localAccountPassword;
        }
        return tLAccountBean.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.deviceId;
    }

    @Nullable
    public final String component2() {
        return this.deviceMac;
    }

    @Nullable
    public final String component3() {
        return this.deviceModel;
    }

    @NotNull
    public final String component4() {
        return this.localAccountUserName;
    }

    @NotNull
    public final String component5() {
        return this.localAccountPassword;
    }

    @NotNull
    public final TLAccountBean copy(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5) {
        f0.p(str, "deviceId");
        f0.p(str4, "localAccountUserName");
        f0.p(str5, "localAccountPassword");
        return new TLAccountBean(str, str2, str3, str4, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TLAccountBean)) {
            return false;
        }
        TLAccountBean tLAccountBean = (TLAccountBean) obj;
        return f0.g(this.deviceId, tLAccountBean.deviceId) && f0.g(this.deviceMac, tLAccountBean.deviceMac) && f0.g(this.deviceModel, tLAccountBean.deviceModel) && f0.g(this.localAccountUserName, tLAccountBean.localAccountUserName) && f0.g(this.localAccountPassword, tLAccountBean.localAccountPassword);
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @NotNull
    public final String getLocalAccountPassword() {
        return this.localAccountPassword;
    }

    @NotNull
    public final String getLocalAccountUserName() {
        return this.localAccountUserName;
    }

    public int hashCode() {
        int hashCode = this.deviceId.hashCode() * 31;
        String str = this.deviceMac;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deviceModel;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((((hashCode2 + i10) * 31) + this.localAccountUserName.hashCode()) * 31) + this.localAccountPassword.hashCode();
    }

    @NotNull
    public String toString() {
        return "TLAccountBean(deviceId=" + this.deviceId + ", deviceMac=" + this.deviceMac + ", deviceModel=" + this.deviceModel + ", localAccountUserName=" + this.localAccountUserName + ", localAccountPassword=" + this.localAccountPassword + ')';
    }
}
