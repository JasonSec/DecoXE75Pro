package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J]\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006'"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GASpeedTestResult;", "", "ping", "", "upload", "", "download", "coin", "score", "time", "", "region", "countryCode", "(ILjava/lang/String;Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;)V", "getCoin", "()I", "getCountryCode", "()Ljava/lang/String;", "getDownload", "getPing", "getRegion", "getScore", "getTime", "()J", "getUpload", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GASpeedTestResult {
    private final int coin;
    @Nullable
    private final String countryCode;
    @NotNull
    private final String download;
    private final int ping;
    @Nullable
    private final String region;
    private final int score;
    private final long time;
    @NotNull
    private final String upload;

    public GASpeedTestResult(int i10, @NotNull String str, @NotNull String str2, int i11, int i12, long j10, @Nullable String str3, @Nullable String str4) {
        f0.p(str, "upload");
        f0.p(str2, "download");
        this.ping = i10;
        this.upload = str;
        this.download = str2;
        this.coin = i11;
        this.score = i12;
        this.time = j10;
        this.region = str3;
        this.countryCode = str4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ GASpeedTestResult(int r14, java.lang.String r15, java.lang.String r16, int r17, int r18, long r19, java.lang.String r21, java.lang.String r22, int r23, kotlin.jvm.internal.u r24) {
        /*
            r13 = this;
            r0 = r23
            r1 = r0 & 64
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r11 = r2
            goto L_0x000c
        L_0x000a:
            r11 = r21
        L_0x000c:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0012
            r12 = r2
            goto L_0x0014
        L_0x0012:
            r12 = r22
        L_0x0014:
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.tracker.model.GASpeedTestResult.<init>(int, java.lang.String, java.lang.String, int, int, long, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ GASpeedTestResult copy$default(GASpeedTestResult gASpeedTestResult, int i10, String str, String str2, int i11, int i12, long j10, String str3, String str4, int i13, Object obj) {
        GASpeedTestResult gASpeedTestResult2 = gASpeedTestResult;
        int i14 = i13;
        return gASpeedTestResult.copy((i14 & 1) != 0 ? gASpeedTestResult2.ping : i10, (i14 & 2) != 0 ? gASpeedTestResult2.upload : str, (i14 & 4) != 0 ? gASpeedTestResult2.download : str2, (i14 & 8) != 0 ? gASpeedTestResult2.coin : i11, (i14 & 16) != 0 ? gASpeedTestResult2.score : i12, (i14 & 32) != 0 ? gASpeedTestResult2.time : j10, (i14 & 64) != 0 ? gASpeedTestResult2.region : str3, (i14 & 128) != 0 ? gASpeedTestResult2.countryCode : str4);
    }

    public final int component1() {
        return this.ping;
    }

    @NotNull
    public final String component2() {
        return this.upload;
    }

    @NotNull
    public final String component3() {
        return this.download;
    }

    public final int component4() {
        return this.coin;
    }

    public final int component5() {
        return this.score;
    }

    public final long component6() {
        return this.time;
    }

    @Nullable
    public final String component7() {
        return this.region;
    }

    @Nullable
    public final String component8() {
        return this.countryCode;
    }

    @NotNull
    public final GASpeedTestResult copy(int i10, @NotNull String str, @NotNull String str2, int i11, int i12, long j10, @Nullable String str3, @Nullable String str4) {
        f0.p(str, "upload");
        f0.p(str2, "download");
        return new GASpeedTestResult(i10, str, str2, i11, i12, j10, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GASpeedTestResult)) {
            return false;
        }
        GASpeedTestResult gASpeedTestResult = (GASpeedTestResult) obj;
        return this.ping == gASpeedTestResult.ping && f0.g(this.upload, gASpeedTestResult.upload) && f0.g(this.download, gASpeedTestResult.download) && this.coin == gASpeedTestResult.coin && this.score == gASpeedTestResult.score && this.time == gASpeedTestResult.time && f0.g(this.region, gASpeedTestResult.region) && f0.g(this.countryCode, gASpeedTestResult.countryCode);
    }

    public final int getCoin() {
        return this.coin;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getDownload() {
        return this.download;
    }

    public final int getPing() {
        return this.ping;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    public final int getScore() {
        return this.score;
    }

    public final long getTime() {
        return this.time;
    }

    @NotNull
    public final String getUpload() {
        return this.upload;
    }

    public int hashCode() {
        int hashCode = ((((((((((Integer.hashCode(this.ping) * 31) + this.upload.hashCode()) * 31) + this.download.hashCode()) * 31) + Integer.hashCode(this.coin)) * 31) + Integer.hashCode(this.score)) * 31) + Long.hashCode(this.time)) * 31;
        String str = this.region;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.countryCode;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "GASpeedTestResult(ping=" + this.ping + ", upload=" + this.upload + ", download=" + this.download + ", coin=" + this.coin + ", score=" + this.score + ", time=" + this.time + ", region=" + this.region + ", countryCode=" + this.countryCode + ')';
    }
}
