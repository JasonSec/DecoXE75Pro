package com.tplink.lib.networktoolsbox.ui.pingTest.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0002\u0010\u0011J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eHÆ\u0001J\u0013\u00103\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\f\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u001a\u0010\u0010\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0013¨\u00068"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/model/PingTestHistoryItem;", "", "id", "", "timeStamp", "year", "", "time", "month", "host", "avgPing", "packetLoss", "ipType", "isShowDate", "", "showYear", "showBottomLine", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "getAvgPing", "()Ljava/lang/String;", "getHost", "getId", "()J", "getIpType", "setIpType", "(Ljava/lang/String;)V", "()Z", "setShowDate", "(Z)V", "getMonth", "getPacketLoss", "getShowBottomLine", "setShowBottomLine", "getShowYear", "setShowYear", "getTime", "getTimeStamp", "getYear", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PingTestHistoryItem {
    @NotNull
    private final String avgPing;
    @NotNull
    private final String host;

    /* renamed from: id  reason: collision with root package name */
    private final long f54490id;
    @NotNull
    private String ipType;
    private boolean isShowDate;
    @NotNull
    private final String month;
    @NotNull
    private final String packetLoss;
    private boolean showBottomLine;
    private boolean showYear;
    @NotNull
    private final String time;
    private final long timeStamp;
    @NotNull
    private final String year;

    public PingTestHistoryItem(long j10, long j11, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, boolean z10, boolean z11, boolean z12) {
        f0.p(str, "year");
        f0.p(str2, "time");
        f0.p(str3, "month");
        f0.p(str4, "host");
        f0.p(str5, "avgPing");
        f0.p(str6, "packetLoss");
        f0.p(str7, "ipType");
        this.f54490id = j10;
        this.timeStamp = j11;
        this.year = str;
        this.time = str2;
        this.month = str3;
        this.host = str4;
        this.avgPing = str5;
        this.packetLoss = str6;
        this.ipType = str7;
        this.isShowDate = z10;
        this.showYear = z11;
        this.showBottomLine = z12;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PingTestHistoryItem(long r19, long r21, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, boolean r30, boolean r31, boolean r32, int r33, kotlin.jvm.internal.u r34) {
        /*
            r18 = this;
            r0 = r33
            r1 = r0 & 512(0x200, float:7.175E-43)
            r2 = 1
            if (r1 == 0) goto L_0x0009
            r15 = r2
            goto L_0x000b
        L_0x0009:
            r15 = r30
        L_0x000b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0012
            r16 = r2
            goto L_0x0014
        L_0x0012:
            r16 = r31
        L_0x0014:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x001b
            r17 = r2
            goto L_0x001d
        L_0x001b:
            r17 = r32
        L_0x001d:
            r3 = r18
            r4 = r19
            r6 = r21
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r26
            r12 = r27
            r13 = r28
            r14 = r29
            r3.<init>(r4, r6, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestHistoryItem.<init>(long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ PingTestHistoryItem copy$default(PingTestHistoryItem pingTestHistoryItem, long j10, long j11, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        PingTestHistoryItem pingTestHistoryItem2 = pingTestHistoryItem;
        int i11 = i10;
        return pingTestHistoryItem.copy((i11 & 1) != 0 ? pingTestHistoryItem2.f54490id : j10, (i11 & 2) != 0 ? pingTestHistoryItem2.timeStamp : j11, (i11 & 4) != 0 ? pingTestHistoryItem2.year : str, (i11 & 8) != 0 ? pingTestHistoryItem2.time : str2, (i11 & 16) != 0 ? pingTestHistoryItem2.month : str3, (i11 & 32) != 0 ? pingTestHistoryItem2.host : str4, (i11 & 64) != 0 ? pingTestHistoryItem2.avgPing : str5, (i11 & 128) != 0 ? pingTestHistoryItem2.packetLoss : str6, (i11 & 256) != 0 ? pingTestHistoryItem2.ipType : str7, (i11 & 512) != 0 ? pingTestHistoryItem2.isShowDate : z10, (i11 & 1024) != 0 ? pingTestHistoryItem2.showYear : z11, (i11 & 2048) != 0 ? pingTestHistoryItem2.showBottomLine : z12);
    }

    public final long component1() {
        return this.f54490id;
    }

    public final boolean component10() {
        return this.isShowDate;
    }

    public final boolean component11() {
        return this.showYear;
    }

    public final boolean component12() {
        return this.showBottomLine;
    }

    public final long component2() {
        return this.timeStamp;
    }

    @NotNull
    public final String component3() {
        return this.year;
    }

    @NotNull
    public final String component4() {
        return this.time;
    }

    @NotNull
    public final String component5() {
        return this.month;
    }

    @NotNull
    public final String component6() {
        return this.host;
    }

    @NotNull
    public final String component7() {
        return this.avgPing;
    }

    @NotNull
    public final String component8() {
        return this.packetLoss;
    }

    @NotNull
    public final String component9() {
        return this.ipType;
    }

    @NotNull
    public final PingTestHistoryItem copy(long j10, long j11, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, boolean z10, boolean z11, boolean z12) {
        String str8 = str;
        f0.p(str8, "year");
        String str9 = str2;
        f0.p(str9, "time");
        String str10 = str3;
        f0.p(str10, "month");
        String str11 = str4;
        f0.p(str11, "host");
        String str12 = str5;
        f0.p(str12, "avgPing");
        String str13 = str6;
        f0.p(str13, "packetLoss");
        String str14 = str7;
        f0.p(str14, "ipType");
        return new PingTestHistoryItem(j10, j11, str8, str9, str10, str11, str12, str13, str14, z10, z11, z12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PingTestHistoryItem)) {
            return false;
        }
        PingTestHistoryItem pingTestHistoryItem = (PingTestHistoryItem) obj;
        return this.f54490id == pingTestHistoryItem.f54490id && this.timeStamp == pingTestHistoryItem.timeStamp && f0.g(this.year, pingTestHistoryItem.year) && f0.g(this.time, pingTestHistoryItem.time) && f0.g(this.month, pingTestHistoryItem.month) && f0.g(this.host, pingTestHistoryItem.host) && f0.g(this.avgPing, pingTestHistoryItem.avgPing) && f0.g(this.packetLoss, pingTestHistoryItem.packetLoss) && f0.g(this.ipType, pingTestHistoryItem.ipType) && this.isShowDate == pingTestHistoryItem.isShowDate && this.showYear == pingTestHistoryItem.showYear && this.showBottomLine == pingTestHistoryItem.showBottomLine;
    }

    @NotNull
    public final String getAvgPing() {
        return this.avgPing;
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    public final long getId() {
        return this.f54490id;
    }

    @NotNull
    public final String getIpType() {
        return this.ipType;
    }

    @NotNull
    public final String getMonth() {
        return this.month;
    }

    @NotNull
    public final String getPacketLoss() {
        return this.packetLoss;
    }

    public final boolean getShowBottomLine() {
        return this.showBottomLine;
    }

    public final boolean getShowYear() {
        return this.showYear;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    @NotNull
    public final String getYear() {
        return this.year;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((Long.hashCode(this.f54490id) * 31) + Long.hashCode(this.timeStamp)) * 31) + this.year.hashCode()) * 31) + this.time.hashCode()) * 31) + this.month.hashCode()) * 31) + this.host.hashCode()) * 31) + this.avgPing.hashCode()) * 31) + this.packetLoss.hashCode()) * 31) + this.ipType.hashCode()) * 31;
        boolean z10 = this.isShowDate;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.showYear;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.showBottomLine;
        if (!z13) {
            z11 = z13;
        }
        return i11 + (z11 ? 1 : 0);
    }

    public final boolean isShowDate() {
        return this.isShowDate;
    }

    public final void setIpType(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.ipType = str;
    }

    public final void setShowBottomLine(boolean z10) {
        this.showBottomLine = z10;
    }

    public final void setShowDate(boolean z10) {
        this.isShowDate = z10;
    }

    public final void setShowYear(boolean z10) {
        this.showYear = z10;
    }

    @NotNull
    public String toString() {
        return "PingTestHistoryItem(id=" + this.f54490id + ", timeStamp=" + this.timeStamp + ", year=" + this.year + ", time=" + this.time + ", month=" + this.month + ", host=" + this.host + ", avgPing=" + this.avgPing + ", packetLoss=" + this.packetLoss + ", ipType=" + this.ipType + ", isShowDate=" + this.isShowDate + ", showYear=" + this.showYear + ", showBottomLine=" + this.showBottomLine + ')';
    }
}
