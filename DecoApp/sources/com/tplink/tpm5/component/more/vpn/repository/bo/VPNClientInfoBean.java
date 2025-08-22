package com.tplink.tpm5.component.more.vpn.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\u000e\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003J\t\u0010&\u001a\u00020'HÖ\u0001R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;", "Ljava/io/Serializable;", "enable", "", "killEnable", "serverSetting", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "clientAccess", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientAccessBean;", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientAccessBean;)V", "getClientAccess", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientAccessBean;", "setClientAccess", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientAccessBean;)V", "getEnable", "()Ljava/lang/Boolean;", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getKillEnable", "setKillEnable", "getServerSetting", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "setServerSetting", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientAccessBean;)Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;", "equals", "other", "", "hashCode", "", "isVPNClientKillEnable", "isConnecting", "toString", "", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VPNClientInfoBean implements Serializable {
    @SerializedName("client_access")
    @Nullable
    private ClientAccessBean clientAccess;
    @Nullable
    private Boolean enable;
    @SerializedName("kill_enable")
    @Nullable
    private Boolean killEnable;
    @SerializedName("server_setting")
    @Nullable
    private ServerSettingBean serverSetting;

    public VPNClientInfoBean() {
        this((Boolean) null, (Boolean) null, (ServerSettingBean) null, (ClientAccessBean) null, 15, (u) null);
    }

    public VPNClientInfoBean(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable ServerSettingBean serverSettingBean, @Nullable ClientAccessBean clientAccessBean) {
        this.enable = bool;
        this.killEnable = bool2;
        this.serverSetting = serverSettingBean;
        this.clientAccess = clientAccessBean;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VPNClientInfoBean(Boolean bool, Boolean bool2, ServerSettingBean serverSettingBean, ClientAccessBean clientAccessBean, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2, (i10 & 4) != 0 ? null : serverSettingBean, (i10 & 8) != 0 ? null : clientAccessBean);
    }

    public static /* synthetic */ VPNClientInfoBean copy$default(VPNClientInfoBean vPNClientInfoBean, Boolean bool, Boolean bool2, ServerSettingBean serverSettingBean, ClientAccessBean clientAccessBean, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = vPNClientInfoBean.enable;
        }
        if ((i10 & 2) != 0) {
            bool2 = vPNClientInfoBean.killEnable;
        }
        if ((i10 & 4) != 0) {
            serverSettingBean = vPNClientInfoBean.serverSetting;
        }
        if ((i10 & 8) != 0) {
            clientAccessBean = vPNClientInfoBean.clientAccess;
        }
        return vPNClientInfoBean.copy(bool, bool2, serverSettingBean, clientAccessBean);
    }

    @Nullable
    public final Boolean component1() {
        return this.enable;
    }

    @Nullable
    public final Boolean component2() {
        return this.killEnable;
    }

    @Nullable
    public final ServerSettingBean component3() {
        return this.serverSetting;
    }

    @Nullable
    public final ClientAccessBean component4() {
        return this.clientAccess;
    }

    @NotNull
    public final VPNClientInfoBean copy(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable ServerSettingBean serverSettingBean, @Nullable ClientAccessBean clientAccessBean) {
        return new VPNClientInfoBean(bool, bool2, serverSettingBean, clientAccessBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VPNClientInfoBean)) {
            return false;
        }
        VPNClientInfoBean vPNClientInfoBean = (VPNClientInfoBean) obj;
        return f0.g(this.enable, vPNClientInfoBean.enable) && f0.g(this.killEnable, vPNClientInfoBean.killEnable) && f0.g(this.serverSetting, vPNClientInfoBean.serverSetting) && f0.g(this.clientAccess, vPNClientInfoBean.clientAccess);
    }

    @Nullable
    public final ClientAccessBean getClientAccess() {
        return this.clientAccess;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final Boolean getKillEnable() {
        return this.killEnable;
    }

    @Nullable
    public final ServerSettingBean getServerSetting() {
        return this.serverSetting;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.killEnable;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ServerSettingBean serverSettingBean = this.serverSetting;
        int hashCode3 = (hashCode2 + (serverSettingBean == null ? 0 : serverSettingBean.hashCode())) * 31;
        ClientAccessBean clientAccessBean = this.clientAccess;
        if (clientAccessBean != null) {
            i10 = clientAccessBean.hashCode();
        }
        return hashCode3 + i10;
    }

    public final boolean isVPNClientKillEnable(boolean z10) {
        Boolean bool = this.enable;
        Boolean bool2 = Boolean.TRUE;
        if (f0.g(bool, bool2) && f0.g(this.killEnable, bool2)) {
            ServerSettingBean serverSettingBean = this.serverSetting;
            String str = null;
            if (!f0.g("disconnected", serverSettingBean != null ? serverSettingBean.getStatus() : null)) {
                ServerSettingBean serverSettingBean2 = this.serverSetting;
                if (serverSettingBean2 != null) {
                    str = serverSettingBean2.getStatus();
                }
                if (!f0.g("connecting", str) || z10) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final void setClientAccess(@Nullable ClientAccessBean clientAccessBean) {
        this.clientAccess = clientAccessBean;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setKillEnable(@Nullable Boolean bool) {
        this.killEnable = bool;
    }

    public final void setServerSetting(@Nullable ServerSettingBean serverSettingBean) {
        this.serverSetting = serverSettingBean;
    }

    @NotNull
    public String toString() {
        return "VPNClientInfoBean(enable=" + this.enable + ", killEnable=" + this.killEnable + ", serverSetting=" + this.serverSetting + ", clientAccess=" + this.clientAccess + ')';
    }
}
