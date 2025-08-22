package com.tplink.tpm5.component.more.vpn.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerConfigBean;", "Ljava/io/Serializable;", "openConfig", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ConfigBean;", "pptpConfig", "l2tpConfig", "wireGuardConfig", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ConfigBean;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ConfigBean;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ConfigBean;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ConfigBean;)V", "getL2tpConfig", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/ConfigBean;", "getOpenConfig", "getPptpConfig", "getWireGuardConfig", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ServerConfigBean implements Serializable {
    @SerializedName("l2tpvpn")
    @Nullable
    private final ConfigBean l2tpConfig;
    @SerializedName("openvpn")
    @Nullable
    private final ConfigBean openConfig;
    @SerializedName("pptpvpn")
    @Nullable
    private final ConfigBean pptpConfig;
    @SerializedName("wireguardvpn")
    @Nullable
    private final ConfigBean wireGuardConfig;

    public ServerConfigBean() {
        this((ConfigBean) null, (ConfigBean) null, (ConfigBean) null, (ConfigBean) null, 15, (u) null);
    }

    public ServerConfigBean(@Nullable ConfigBean configBean, @Nullable ConfigBean configBean2, @Nullable ConfigBean configBean3, @Nullable ConfigBean configBean4) {
        this.openConfig = configBean;
        this.pptpConfig = configBean2;
        this.l2tpConfig = configBean3;
        this.wireGuardConfig = configBean4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ServerConfigBean(ConfigBean configBean, ConfigBean configBean2, ConfigBean configBean3, ConfigBean configBean4, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : configBean, (i10 & 2) != 0 ? null : configBean2, (i10 & 4) != 0 ? null : configBean3, (i10 & 8) != 0 ? null : configBean4);
    }

    public static /* synthetic */ ServerConfigBean copy$default(ServerConfigBean serverConfigBean, ConfigBean configBean, ConfigBean configBean2, ConfigBean configBean3, ConfigBean configBean4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            configBean = serverConfigBean.openConfig;
        }
        if ((i10 & 2) != 0) {
            configBean2 = serverConfigBean.pptpConfig;
        }
        if ((i10 & 4) != 0) {
            configBean3 = serverConfigBean.l2tpConfig;
        }
        if ((i10 & 8) != 0) {
            configBean4 = serverConfigBean.wireGuardConfig;
        }
        return serverConfigBean.copy(configBean, configBean2, configBean3, configBean4);
    }

    @Nullable
    public final ConfigBean component1() {
        return this.openConfig;
    }

    @Nullable
    public final ConfigBean component2() {
        return this.pptpConfig;
    }

    @Nullable
    public final ConfigBean component3() {
        return this.l2tpConfig;
    }

    @Nullable
    public final ConfigBean component4() {
        return this.wireGuardConfig;
    }

    @NotNull
    public final ServerConfigBean copy(@Nullable ConfigBean configBean, @Nullable ConfigBean configBean2, @Nullable ConfigBean configBean3, @Nullable ConfigBean configBean4) {
        return new ServerConfigBean(configBean, configBean2, configBean3, configBean4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerConfigBean)) {
            return false;
        }
        ServerConfigBean serverConfigBean = (ServerConfigBean) obj;
        return f0.g(this.openConfig, serverConfigBean.openConfig) && f0.g(this.pptpConfig, serverConfigBean.pptpConfig) && f0.g(this.l2tpConfig, serverConfigBean.l2tpConfig) && f0.g(this.wireGuardConfig, serverConfigBean.wireGuardConfig);
    }

    @Nullable
    public final ConfigBean getL2tpConfig() {
        return this.l2tpConfig;
    }

    @Nullable
    public final ConfigBean getOpenConfig() {
        return this.openConfig;
    }

    @Nullable
    public final ConfigBean getPptpConfig() {
        return this.pptpConfig;
    }

    @Nullable
    public final ConfigBean getWireGuardConfig() {
        return this.wireGuardConfig;
    }

    public int hashCode() {
        ConfigBean configBean = this.openConfig;
        int i10 = 0;
        int hashCode = (configBean == null ? 0 : configBean.hashCode()) * 31;
        ConfigBean configBean2 = this.pptpConfig;
        int hashCode2 = (hashCode + (configBean2 == null ? 0 : configBean2.hashCode())) * 31;
        ConfigBean configBean3 = this.l2tpConfig;
        int hashCode3 = (hashCode2 + (configBean3 == null ? 0 : configBean3.hashCode())) * 31;
        ConfigBean configBean4 = this.wireGuardConfig;
        if (configBean4 != null) {
            i10 = configBean4.hashCode();
        }
        return hashCode3 + i10;
    }

    @NotNull
    public String toString() {
        return "ServerConfigBean(openConfig=" + this.openConfig + ", pptpConfig=" + this.pptpConfig + ", l2tpConfig=" + this.l2tpConfig + ", wireGuardConfig=" + this.wireGuardConfig + ')';
    }
}
