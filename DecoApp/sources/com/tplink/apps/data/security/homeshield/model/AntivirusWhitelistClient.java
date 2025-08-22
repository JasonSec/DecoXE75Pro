package com.tplink.apps.data.security.homeshield.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B5\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0000H\u0002J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0013HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelistClient;", "Ljava/io/Serializable;", "", "mac", "", "name", "type", "iot", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getIot", "()Z", "getMac", "()Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getType", "compareTo", "", "other", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AntivirusWhitelistClient implements Serializable, Comparable<AntivirusWhitelistClient> {
    private final boolean iot;
    @Nullable
    private final String mac;
    @Nullable
    private String name;
    @Nullable
    private final String type;

    @JvmOverloads
    public AntivirusWhitelistClient() {
        this((String) null, (String) null, (String) null, false, 15, (u) null);
    }

    @JvmOverloads
    public AntivirusWhitelistClient(@Nullable String str) {
        this(str, (String) null, (String) null, false, 14, (u) null);
    }

    @JvmOverloads
    public AntivirusWhitelistClient(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, false, 12, (u) null);
    }

    @JvmOverloads
    public AntivirusWhitelistClient(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, false, 8, (u) null);
    }

    @JvmOverloads
    public AntivirusWhitelistClient(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10) {
        this.mac = str;
        this.name = str2;
        this.type = str3;
        this.iot = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AntivirusWhitelistClient(String str, String str2, String str3, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10);
    }

    public static /* synthetic */ AntivirusWhitelistClient copy$default(AntivirusWhitelistClient antivirusWhitelistClient, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = antivirusWhitelistClient.mac;
        }
        if ((i10 & 2) != 0) {
            str2 = antivirusWhitelistClient.name;
        }
        if ((i10 & 4) != 0) {
            str3 = antivirusWhitelistClient.type;
        }
        if ((i10 & 8) != 0) {
            z10 = antivirusWhitelistClient.iot;
        }
        return antivirusWhitelistClient.copy(str, str2, str3, z10);
    }

    public int compareTo(@NotNull AntivirusWhitelistClient antivirusWhitelistClient) {
        f0.p(antivirusWhitelistClient, "other");
        String str = this.name;
        String str2 = antivirusWhitelistClient.name;
        boolean z10 = false;
        if (str == null || str.length() == 0) {
            if (str2 == null || str2.length() == 0) {
                String str3 = this.mac;
                String str4 = "";
                if (str3 == null) {
                    str3 = str4;
                }
                String str5 = antivirusWhitelistClient.mac;
                if (str5 != null) {
                    str4 = str5;
                }
                return u.r1(str3, str4, true);
            }
        }
        if (str == null || str.length() == 0) {
            return 1;
        }
        if (str2 == null || str2.length() == 0) {
            z10 = true;
        }
        if (z10) {
            return -1;
        }
        return u.r1(str, str2, true);
    }

    @Nullable
    public final String component1() {
        return this.mac;
    }

    @Nullable
    public final String component2() {
        return this.name;
    }

    @Nullable
    public final String component3() {
        return this.type;
    }

    public final boolean component4() {
        return this.iot;
    }

    @NotNull
    public final AntivirusWhitelistClient copy(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10) {
        return new AntivirusWhitelistClient(str, str2, str3, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntivirusWhitelistClient)) {
            return false;
        }
        AntivirusWhitelistClient antivirusWhitelistClient = (AntivirusWhitelistClient) obj;
        return f0.g(this.mac, antivirusWhitelistClient.mac) && f0.g(this.name, antivirusWhitelistClient.name) && f0.g(this.type, antivirusWhitelistClient.type) && this.iot == antivirusWhitelistClient.iot;
    }

    public final boolean getIot() {
        return this.iot;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.mac;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        int i11 = (hashCode2 + i10) * 31;
        boolean z10 = this.iot;
        if (z10) {
            z10 = true;
        }
        return i11 + (z10 ? 1 : 0);
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    @NotNull
    public String toString() {
        return "AntivirusWhitelistClient(mac=" + this.mac + ", name=" + this.name + ", type=" + this.type + ", iot=" + this.iot + ')';
    }
}
