package com.tplink.tpm5.component.more.vpn.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;", "Ljava/io/Serializable;", "maxCount", "", "serverList", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "(Ljava/lang/Integer;Ljava/util/List;)V", "getMaxCount", "()Ljava/lang/Integer;", "setMaxCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getServerList", "()Ljava/util/List;", "setServerList", "(Ljava/util/List;)V", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;", "equals", "", "other", "", "hashCode", "toString", "", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ServerListBean implements Serializable {
    @SerializedName("max_count")
    @Nullable
    private Integer maxCount;
    @SerializedName("server_list")
    @Nullable
    private List<ServerSettingBean> serverList;

    public ServerListBean() {
        this((Integer) null, (List) null, 3, (u) null);
    }

    public ServerListBean(@Nullable Integer num, @Nullable List<ServerSettingBean> list) {
        this.maxCount = num;
        this.serverList = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ServerListBean(Integer num, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : list);
    }

    public static /* synthetic */ ServerListBean copy$default(ServerListBean serverListBean, Integer num, List<ServerSettingBean> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = serverListBean.maxCount;
        }
        if ((i10 & 2) != 0) {
            list = serverListBean.serverList;
        }
        return serverListBean.copy(num, list);
    }

    @Nullable
    public final Integer component1() {
        return this.maxCount;
    }

    @Nullable
    public final List<ServerSettingBean> component2() {
        return this.serverList;
    }

    @NotNull
    public final ServerListBean copy(@Nullable Integer num, @Nullable List<ServerSettingBean> list) {
        return new ServerListBean(num, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerListBean)) {
            return false;
        }
        ServerListBean serverListBean = (ServerListBean) obj;
        return f0.g(this.maxCount, serverListBean.maxCount) && f0.g(this.serverList, serverListBean.serverList);
    }

    @Nullable
    public final Integer getMaxCount() {
        return this.maxCount;
    }

    @Nullable
    public final List<ServerSettingBean> getServerList() {
        return this.serverList;
    }

    public int hashCode() {
        Integer num = this.maxCount;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<ServerSettingBean> list = this.serverList;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode + i10;
    }

    public final void setMaxCount(@Nullable Integer num) {
        this.maxCount = num;
    }

    public final void setServerList(@Nullable List<ServerSettingBean> list) {
        this.serverList = list;
    }

    @NotNull
    public String toString() {
        return "ServerListBean(maxCount=" + this.maxCount + ", serverList=" + this.serverList + ')';
    }
}
