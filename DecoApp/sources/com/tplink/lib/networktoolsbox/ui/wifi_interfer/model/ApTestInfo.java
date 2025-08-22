package com.tplink.lib.networktoolsbox.ui.wifi_interfer.model;

import com.tplink.tpm5.component.analysis.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jc\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000f¨\u0006-"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestInfo;", "", "title", "", "content", "ssid", "mac", "testTime", "signal", "coChannel", "adjChannel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdjChannel", "()Ljava/lang/String;", "setAdjChannel", "(Ljava/lang/String;)V", "getCoChannel", "setCoChannel", "getContent", "setContent", "getMac", "setMac", "getSignal", "setSignal", "getSsid", "setSsid", "getTestTime", "setTestTime", "getTitle", "setTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ApTestInfo {
    @Nullable
    private String adjChannel;
    @Nullable
    private String coChannel;
    @NotNull
    private String content;
    @Nullable
    private String mac;
    @NotNull
    private String signal;
    @Nullable
    private String ssid;
    @Nullable
    private String testTime;
    @NotNull
    private String title;

    public ApTestInfo(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull String str6, @Nullable String str7, @Nullable String str8) {
        f0.p(str, "title");
        f0.p(str2, "content");
        f0.p(str6, a.c.I4);
        this.title = str;
        this.content = str2;
        this.ssid = str3;
        this.mac = str4;
        this.testTime = str5;
        this.signal = str6;
        this.coChannel = str7;
        this.adjChannel = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ApTestInfo(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, int r21, kotlin.jvm.internal.u r22) {
        /*
            r12 = this;
            r0 = r21
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r10 = r2
            goto L_0x000b
        L_0x0009:
            r10 = r19
        L_0x000b:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0011
            r11 = r2
            goto L_0x0013
        L_0x0011:
            r11 = r20
        L_0x0013:
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ApTestInfo copy$default(ApTestInfo apTestInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        ApTestInfo apTestInfo2 = apTestInfo;
        int i11 = i10;
        return apTestInfo.copy((i11 & 1) != 0 ? apTestInfo2.title : str, (i11 & 2) != 0 ? apTestInfo2.content : str2, (i11 & 4) != 0 ? apTestInfo2.ssid : str3, (i11 & 8) != 0 ? apTestInfo2.mac : str4, (i11 & 16) != 0 ? apTestInfo2.testTime : str5, (i11 & 32) != 0 ? apTestInfo2.signal : str6, (i11 & 64) != 0 ? apTestInfo2.coChannel : str7, (i11 & 128) != 0 ? apTestInfo2.adjChannel : str8);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.content;
    }

    @Nullable
    public final String component3() {
        return this.ssid;
    }

    @Nullable
    public final String component4() {
        return this.mac;
    }

    @Nullable
    public final String component5() {
        return this.testTime;
    }

    @NotNull
    public final String component6() {
        return this.signal;
    }

    @Nullable
    public final String component7() {
        return this.coChannel;
    }

    @Nullable
    public final String component8() {
        return this.adjChannel;
    }

    @NotNull
    public final ApTestInfo copy(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull String str6, @Nullable String str7, @Nullable String str8) {
        f0.p(str, "title");
        f0.p(str2, "content");
        String str9 = str6;
        f0.p(str9, a.c.I4);
        return new ApTestInfo(str, str2, str3, str4, str5, str9, str7, str8);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApTestInfo)) {
            return false;
        }
        ApTestInfo apTestInfo = (ApTestInfo) obj;
        return f0.g(this.title, apTestInfo.title) && f0.g(this.content, apTestInfo.content) && f0.g(this.ssid, apTestInfo.ssid) && f0.g(this.mac, apTestInfo.mac) && f0.g(this.testTime, apTestInfo.testTime) && f0.g(this.signal, apTestInfo.signal) && f0.g(this.coChannel, apTestInfo.coChannel) && f0.g(this.adjChannel, apTestInfo.adjChannel);
    }

    @Nullable
    public final String getAdjChannel() {
        return this.adjChannel;
    }

    @Nullable
    public final String getCoChannel() {
        return this.coChannel;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    @NotNull
    public final String getSignal() {
        return this.signal;
    }

    @Nullable
    public final String getSsid() {
        return this.ssid;
    }

    @Nullable
    public final String getTestTime() {
        return this.testTime;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode = ((this.title.hashCode() * 31) + this.content.hashCode()) * 31;
        String str = this.ssid;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mac;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.testTime;
        int hashCode4 = (((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.signal.hashCode()) * 31;
        String str4 = this.coChannel;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.adjChannel;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return hashCode5 + i10;
    }

    public final void setAdjChannel(@Nullable String str) {
        this.adjChannel = str;
    }

    public final void setCoChannel(@Nullable String str) {
        this.coChannel = str;
    }

    public final void setContent(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.content = str;
    }

    public final void setMac(@Nullable String str) {
        this.mac = str;
    }

    public final void setSignal(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.signal = str;
    }

    public final void setSsid(@Nullable String str) {
        this.ssid = str;
    }

    public final void setTestTime(@Nullable String str) {
        this.testTime = str;
    }

    public final void setTitle(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.title = str;
    }

    @NotNull
    public String toString() {
        return "ApTestInfo(title=" + this.title + ", content=" + this.content + ", ssid=" + this.ssid + ", mac=" + this.mac + ", testTime=" + this.testTime + ", signal=" + this.signal + ", coChannel=" + this.coChannel + ", adjChannel=" + this.adjChannel + ')';
    }
}
