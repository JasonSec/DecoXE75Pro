package com.tplink.apps.data.report.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002BI\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0011\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u0000H\u0002J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\t\u0010(\u001a\u00020\u0004HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u0015JZ\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u00020\rHÖ\u0001J\t\u00102\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001a\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010\u001d¨\u00063"}, d2 = {"Lcom/tplink/apps/data/report/model/NewConnectClient;", "Ljava/io/Serializable;", "", "name", "", "type", "mac", "timestamp", "", "host", "", "online", "iconMarkRes", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getHost", "()Ljava/lang/Boolean;", "setHost", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getIconMarkRes", "()Ljava/lang/Integer;", "setIconMarkRes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMac", "()Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getOnline", "setOnline", "getTimestamp", "()J", "getType", "setType", "compareTo", "other", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/tplink/apps/data/report/model/NewConnectClient;", "equals", "", "hashCode", "toString", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NewConnectClient implements Serializable, Comparable<NewConnectClient> {
    @Nullable
    private Boolean host;
    @Nullable
    private Integer iconMarkRes;
    @NotNull
    private final String mac;
    @NotNull
    private String name;
    @Nullable
    private Boolean online;
    private final long timestamp;
    @NotNull
    private String type;

    public NewConnectClient(@NotNull String str, @NotNull String str2, @NotNull String str3, long j10, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num) {
        f0.p(str, "name");
        f0.p(str2, "type");
        f0.p(str3, "mac");
        this.name = str;
        this.type = str2;
        this.mac = str3;
        this.timestamp = j10;
        this.host = bool;
        this.online = bool2;
        this.iconMarkRes = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NewConnectClient(String str, String str2, String str3, long j10, Boolean bool, Boolean bool2, Integer num, int i10, u uVar) {
        this(str, str2, str3, j10, (i10 & 16) != 0 ? Boolean.FALSE : bool, (i10 & 32) != 0 ? null : bool2, (i10 & 64) != 0 ? null : num);
    }

    public static /* synthetic */ NewConnectClient copy$default(NewConnectClient newConnectClient, String str, String str2, String str3, long j10, Boolean bool, Boolean bool2, Integer num, int i10, Object obj) {
        NewConnectClient newConnectClient2 = newConnectClient;
        return newConnectClient.copy((i10 & 1) != 0 ? newConnectClient2.name : str, (i10 & 2) != 0 ? newConnectClient2.type : str2, (i10 & 4) != 0 ? newConnectClient2.mac : str3, (i10 & 8) != 0 ? newConnectClient2.timestamp : j10, (i10 & 16) != 0 ? newConnectClient2.host : bool, (i10 & 32) != 0 ? newConnectClient2.online : bool2, (i10 & 64) != 0 ? newConnectClient2.iconMarkRes : num);
    }

    public int compareTo(@NotNull NewConnectClient newConnectClient) {
        f0.p(newConnectClient, "other");
        String str = this.name;
        String str2 = newConnectClient.name;
        Boolean bool = Boolean.TRUE;
        boolean g10 = f0.g(bool, this.online);
        boolean g11 = f0.g(bool, newConnectClient.online);
        boolean z10 = false;
        if (!f0.g(str, str2)) {
            if (!(str.length() == 0)) {
                if (str2.length() == 0) {
                    z10 = true;
                }
                if (z10) {
                    return -1;
                }
                return u.r1(str, str2, true);
            }
        } else if (g10 == g11) {
            return 0;
        } else {
            if (!g11) {
                return -1;
            }
        }
        return 1;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @NotNull
    public final String component3() {
        return this.mac;
    }

    public final long component4() {
        return this.timestamp;
    }

    @Nullable
    public final Boolean component5() {
        return this.host;
    }

    @Nullable
    public final Boolean component6() {
        return this.online;
    }

    @Nullable
    public final Integer component7() {
        return this.iconMarkRes;
    }

    @NotNull
    public final NewConnectClient copy(@NotNull String str, @NotNull String str2, @NotNull String str3, long j10, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num) {
        f0.p(str, "name");
        f0.p(str2, "type");
        f0.p(str3, "mac");
        return new NewConnectClient(str, str2, str3, j10, bool, bool2, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewConnectClient)) {
            return false;
        }
        NewConnectClient newConnectClient = (NewConnectClient) obj;
        return f0.g(this.name, newConnectClient.name) && f0.g(this.type, newConnectClient.type) && f0.g(this.mac, newConnectClient.mac) && this.timestamp == newConnectClient.timestamp && f0.g(this.host, newConnectClient.host) && f0.g(this.online, newConnectClient.online) && f0.g(this.iconMarkRes, newConnectClient.iconMarkRes);
    }

    @Nullable
    public final Boolean getHost() {
        return this.host;
    }

    @Nullable
    public final Integer getIconMarkRes() {
        return this.iconMarkRes;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Boolean getOnline() {
        return this.online;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = ((((((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + this.mac.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31;
        Boolean bool = this.host;
        int i10 = 0;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.online;
        int hashCode3 = (hashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.iconMarkRes;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode3 + i10;
    }

    public final void setHost(@Nullable Boolean bool) {
        this.host = bool;
    }

    public final void setIconMarkRes(@Nullable Integer num) {
        this.iconMarkRes = num;
    }

    public final void setName(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.name = str;
    }

    public final void setOnline(@Nullable Boolean bool) {
        this.online = bool;
    }

    public final void setType(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "NewConnectClient(name=" + this.name + ", type=" + this.type + ", mac=" + this.mac + ", timestamp=" + this.timestamp + ", host=" + this.host + ", online=" + this.online + ", iconMarkRes=" + this.iconMarkRes + ')';
    }
}
