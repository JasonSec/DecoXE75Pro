package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/MacClone;", "Ljava/io/Serializable;", "enable", "", "mode", "", "mac", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getEnable", "()Ljava/lang/Boolean;", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getMac", "()Ljava/lang/String;", "setMac", "(Ljava/lang/String;)V", "getMode", "setMode", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/tplink/apps/data/internet/wan/model/MacClone;", "equals", "other", "", "hashCode", "", "toString", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MacClone implements Serializable {
    @Nullable
    private Boolean enable;
    @Nullable
    private String mac;
    @Nullable
    private String mode;

    public MacClone() {
        this((Boolean) null, (String) null, (String) null, 7, (u) null);
    }

    public MacClone(@Nullable Boolean bool, @Nullable String str, @Nullable String str2) {
        this.enable = bool;
        this.mode = str;
        this.mac = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MacClone(Boolean bool, String str, String str2, int i10, u uVar) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ MacClone copy$default(MacClone macClone, Boolean bool, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = macClone.enable;
        }
        if ((i10 & 2) != 0) {
            str = macClone.mode;
        }
        if ((i10 & 4) != 0) {
            str2 = macClone.mac;
        }
        return macClone.copy(bool, str, str2);
    }

    @Nullable
    public final Boolean component1() {
        return this.enable;
    }

    @Nullable
    public final String component2() {
        return this.mode;
    }

    @Nullable
    public final String component3() {
        return this.mac;
    }

    @NotNull
    public final MacClone copy(@Nullable Boolean bool, @Nullable String str, @Nullable String str2) {
        return new MacClone(bool, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MacClone)) {
            return false;
        }
        MacClone macClone = (MacClone) obj;
        return f0.g(this.enable, macClone.enable) && f0.g(this.mode, macClone.mode) && f0.g(this.mac, macClone.mac);
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public final String getMode() {
        return this.mode;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.mode;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mac;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setMac(@Nullable String str) {
        this.mac = str;
    }

    public final void setMode(@Nullable String str) {
        this.mode = str;
    }

    @NotNull
    public String toString() {
        return "MacClone(enable=" + this.enable + ", mode=" + this.mode + ", mac=" + this.mac + ')';
    }
}
