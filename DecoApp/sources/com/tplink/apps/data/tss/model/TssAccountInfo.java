package com.tplink.apps.data.tss.model;

import com.tplink.libtputility.tlv.annotation.TLVStructure;
import com.tplink.libtputility.tlv.annotation.TLVType;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssAccountInfo;", "", "username", "", "password", "(Ljava/lang/String;Ljava/lang/String;)V", "getPassword", "()Ljava/lang/String;", "setPassword", "(Ljava/lang/String;)V", "getUsername", "setUsername", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tss_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@TLVStructure
public final class TssAccountInfo {
    @NotNull
    @TLVType(22)
    private String password;
    @NotNull
    @TLVType(19)
    private String username;

    public TssAccountInfo(@NotNull String str, @NotNull String str2) {
        f0.p(str, "username");
        f0.p(str2, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        this.username = str;
        this.password = str2;
    }

    public static /* synthetic */ TssAccountInfo copy$default(TssAccountInfo tssAccountInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = tssAccountInfo.username;
        }
        if ((i10 & 2) != 0) {
            str2 = tssAccountInfo.password;
        }
        return tssAccountInfo.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.username;
    }

    @NotNull
    public final String component2() {
        return this.password;
    }

    @NotNull
    public final TssAccountInfo copy(@NotNull String str, @NotNull String str2) {
        f0.p(str, "username");
        f0.p(str2, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        return new TssAccountInfo(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TssAccountInfo)) {
            return false;
        }
        TssAccountInfo tssAccountInfo = (TssAccountInfo) obj;
        return f0.g(this.username, tssAccountInfo.username) && f0.g(this.password, tssAccountInfo.password);
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (this.username.hashCode() * 31) + this.password.hashCode();
    }

    public final void setPassword(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.password = str;
    }

    public final void setUsername(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.username = str;
    }

    @NotNull
    public String toString() {
        return "TssAccountInfo(username=" + this.username + ", password=" + this.password + ')';
    }
}
