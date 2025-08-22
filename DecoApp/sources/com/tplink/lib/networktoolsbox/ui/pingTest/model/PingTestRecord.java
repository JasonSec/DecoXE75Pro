package com.tplink.lib.networktoolsbox.ui.pingTest.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0012JN\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\n\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/model/PingTestRecord;", "", "timeStamp", "", "host", "", "avgPing", "", "packetLoss", "ipType", "isShowDate", "", "(JLjava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAvgPing", "()F", "getHost", "()Ljava/lang/String;", "getIpType", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPacketLoss", "getTimeStamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(JLjava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tplink/lib/networktoolsbox/ui/pingTest/model/PingTestRecord;", "equals", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PingTestRecord {
    private final float avgPing;
    @NotNull
    private final String host;
    @Nullable
    private final String ipType;
    @Nullable
    private final Boolean isShowDate;
    @NotNull
    private final String packetLoss;
    private final long timeStamp;

    public PingTestRecord(long j10, @NotNull String str, float f10, @NotNull String str2, @Nullable String str3, @Nullable Boolean bool) {
        f0.p(str, "host");
        f0.p(str2, "packetLoss");
        this.timeStamp = j10;
        this.host = str;
        this.avgPing = f10;
        this.packetLoss = str2;
        this.ipType = str3;
        this.isShowDate = bool;
    }

    public static /* synthetic */ PingTestRecord copy$default(PingTestRecord pingTestRecord, long j10, String str, float f10, String str2, String str3, Boolean bool, int i10, Object obj) {
        PingTestRecord pingTestRecord2 = pingTestRecord;
        return pingTestRecord.copy((i10 & 1) != 0 ? pingTestRecord2.timeStamp : j10, (i10 & 2) != 0 ? pingTestRecord2.host : str, (i10 & 4) != 0 ? pingTestRecord2.avgPing : f10, (i10 & 8) != 0 ? pingTestRecord2.packetLoss : str2, (i10 & 16) != 0 ? pingTestRecord2.ipType : str3, (i10 & 32) != 0 ? pingTestRecord2.isShowDate : bool);
    }

    public final long component1() {
        return this.timeStamp;
    }

    @NotNull
    public final String component2() {
        return this.host;
    }

    public final float component3() {
        return this.avgPing;
    }

    @NotNull
    public final String component4() {
        return this.packetLoss;
    }

    @Nullable
    public final String component5() {
        return this.ipType;
    }

    @Nullable
    public final Boolean component6() {
        return this.isShowDate;
    }

    @NotNull
    public final PingTestRecord copy(long j10, @NotNull String str, float f10, @NotNull String str2, @Nullable String str3, @Nullable Boolean bool) {
        f0.p(str, "host");
        f0.p(str2, "packetLoss");
        return new PingTestRecord(j10, str, f10, str2, str3, bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PingTestRecord)) {
            return false;
        }
        PingTestRecord pingTestRecord = (PingTestRecord) obj;
        return this.timeStamp == pingTestRecord.timeStamp && f0.g(this.host, pingTestRecord.host) && Float.compare(this.avgPing, pingTestRecord.avgPing) == 0 && f0.g(this.packetLoss, pingTestRecord.packetLoss) && f0.g(this.ipType, pingTestRecord.ipType) && f0.g(this.isShowDate, pingTestRecord.isShowDate);
    }

    public final float getAvgPing() {
        return this.avgPing;
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    @Nullable
    public final String getIpType() {
        return this.ipType;
    }

    @NotNull
    public final String getPacketLoss() {
        return this.packetLoss;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        int hashCode = ((((((Long.hashCode(this.timeStamp) * 31) + this.host.hashCode()) * 31) + Float.hashCode(this.avgPing)) * 31) + this.packetLoss.hashCode()) * 31;
        String str = this.ipType;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isShowDate;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return hashCode2 + i10;
    }

    @Nullable
    public final Boolean isShowDate() {
        return this.isShowDate;
    }

    @NotNull
    public String toString() {
        return "PingTestRecord(timeStamp=" + this.timeStamp + ", host=" + this.host + ", avgPing=" + this.avgPing + ", packetLoss=" + this.packetLoss + ", ipType=" + this.ipType + ", isShowDate=" + this.isShowDate + ')';
    }
}
