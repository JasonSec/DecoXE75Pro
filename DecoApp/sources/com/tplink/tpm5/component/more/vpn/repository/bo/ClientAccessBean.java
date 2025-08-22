package com.tplink.tpm5.component.more.vpn.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R&\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR&\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientAccessBean;", "Ljava/io/Serializable;", "type", "", "clientList", "", "addClientList", "removeClientList", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAddClientList", "()Ljava/util/List;", "setAddClientList", "(Ljava/util/List;)V", "getClientList", "setClientList", "getRemoveClientList", "setRemoveClientList", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ClientAccessBean implements Serializable {
    @SerializedName("add_client_list")
    @Nullable
    private List<String> addClientList;
    @SerializedName("client_list")
    @Nullable
    private List<String> clientList;
    @SerializedName("remove_client_list")
    @Nullable
    private List<String> removeClientList;
    @NotNull
    private String type;

    public ClientAccessBean(@NotNull String str, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3) {
        f0.p(str, "type");
        this.type = str;
        this.clientList = list;
        this.addClientList = list2;
        this.removeClientList = list3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ClientAccessBean(String str, List list, List list2, List list3, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : list2, (i10 & 8) != 0 ? null : list3);
    }

    public static /* synthetic */ ClientAccessBean copy$default(ClientAccessBean clientAccessBean, String str, List<String> list, List<String> list2, List<String> list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = clientAccessBean.type;
        }
        if ((i10 & 2) != 0) {
            list = clientAccessBean.clientList;
        }
        if ((i10 & 4) != 0) {
            list2 = clientAccessBean.addClientList;
        }
        if ((i10 & 8) != 0) {
            list3 = clientAccessBean.removeClientList;
        }
        return clientAccessBean.copy(str, list, list2, list3);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @Nullable
    public final List<String> component2() {
        return this.clientList;
    }

    @Nullable
    public final List<String> component3() {
        return this.addClientList;
    }

    @Nullable
    public final List<String> component4() {
        return this.removeClientList;
    }

    @NotNull
    public final ClientAccessBean copy(@NotNull String str, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3) {
        f0.p(str, "type");
        return new ClientAccessBean(str, list, list2, list3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientAccessBean)) {
            return false;
        }
        ClientAccessBean clientAccessBean = (ClientAccessBean) obj;
        return f0.g(this.type, clientAccessBean.type) && f0.g(this.clientList, clientAccessBean.clientList) && f0.g(this.addClientList, clientAccessBean.addClientList) && f0.g(this.removeClientList, clientAccessBean.removeClientList);
    }

    @Nullable
    public final List<String> getAddClientList() {
        return this.addClientList;
    }

    @Nullable
    public final List<String> getClientList() {
        return this.clientList;
    }

    @Nullable
    public final List<String> getRemoveClientList() {
        return this.removeClientList;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        List<String> list = this.clientList;
        int i10 = 0;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.addClientList;
        int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.removeClientList;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return hashCode3 + i10;
    }

    public final void setAddClientList(@Nullable List<String> list) {
        this.addClientList = list;
    }

    public final void setClientList(@Nullable List<String> list) {
        this.clientList = list;
    }

    public final void setRemoveClientList(@Nullable List<String> list) {
        this.removeClientList = list;
    }

    public final void setType(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "ClientAccessBean(type=" + this.type + ", clientList=" + this.clientList + ", addClientList=" + this.addClientList + ", removeClientList=" + this.removeClientList + ')';
    }
}
