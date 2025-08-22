package com.tplink.tpm5.component.more.vpn.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/ServerRemoveResultItemBean;", "", "id", "", "errorCode", "", "(Ljava/lang/String;I)V", "getErrorCode", "()I", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ServerRemoveResultItemBean {
    @SerializedName("error_code")
    private final int errorCode;
    @NotNull

    /* renamed from: id  reason: collision with root package name */
    private final String f69452id;

    public ServerRemoveResultItemBean(@NotNull String str, int i10) {
        f0.p(str, "id");
        this.f69452id = str;
        this.errorCode = i10;
    }

    public static /* synthetic */ ServerRemoveResultItemBean copy$default(ServerRemoveResultItemBean serverRemoveResultItemBean, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = serverRemoveResultItemBean.f69452id;
        }
        if ((i11 & 2) != 0) {
            i10 = serverRemoveResultItemBean.errorCode;
        }
        return serverRemoveResultItemBean.copy(str, i10);
    }

    @NotNull
    public final String component1() {
        return this.f69452id;
    }

    public final int component2() {
        return this.errorCode;
    }

    @NotNull
    public final ServerRemoveResultItemBean copy(@NotNull String str, int i10) {
        f0.p(str, "id");
        return new ServerRemoveResultItemBean(str, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerRemoveResultItemBean)) {
            return false;
        }
        ServerRemoveResultItemBean serverRemoveResultItemBean = (ServerRemoveResultItemBean) obj;
        return f0.g(this.f69452id, serverRemoveResultItemBean.f69452id) && this.errorCode == serverRemoveResultItemBean.errorCode;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final String getId() {
        return this.f69452id;
    }

    public int hashCode() {
        return (this.f69452id.hashCode() * 31) + Integer.hashCode(this.errorCode);
    }

    @NotNull
    public String toString() {
        return "ServerRemoveResultItemBean(id=" + this.f69452id + ", errorCode=" + this.errorCode + ')';
    }
}
