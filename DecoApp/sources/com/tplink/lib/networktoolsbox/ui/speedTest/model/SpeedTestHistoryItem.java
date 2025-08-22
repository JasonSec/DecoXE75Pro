package com.tplink.lib.networktoolsbox.ui.speedTest.model;

import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b¢\u0006\u0002\u0010\u0011J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000bHÆ\u0001J\u0013\u00103\u001a\u00020\u000b2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\r\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0010\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013R\u001a\u0010\u000e\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017¨\u00068"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestHistoryItem;", "", "time", "", "ssid", "remark", "ping", "", "download", "upload", "showSSID", "", "showSectionDivider", "collected", "showTriangle", "isExpand", "isSingle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFFZZZZZZ)V", "getCollected", "()Z", "setCollected", "(Z)V", "getDownload", "()F", "setExpand", "setSingle", "getPing", "getRemark", "()Ljava/lang/String;", "setRemark", "(Ljava/lang/String;)V", "getShowSSID", "getShowSectionDivider", "getShowTriangle", "setShowTriangle", "getSsid", "getTime", "getUpload", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SpeedTestHistoryItem {
    private boolean collected;
    private final float download;
    private boolean isExpand;
    private boolean isSingle;
    private final float ping;
    @NotNull
    private String remark;
    private final boolean showSSID;
    private final boolean showSectionDivider;
    private boolean showTriangle;
    @NotNull
    private final String ssid;
    @NotNull
    private final String time;
    private final float upload;

    public SpeedTestHistoryItem(@NotNull String str, @NotNull String str2, @NotNull String str3, float f10, float f11, float f12, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        f0.p(str, "time");
        f0.p(str2, SmartBulb.KEY_SSID);
        f0.p(str3, "remark");
        this.time = str;
        this.ssid = str2;
        this.remark = str3;
        this.ping = f10;
        this.download = f11;
        this.upload = f12;
        this.showSSID = z10;
        this.showSectionDivider = z11;
        this.collected = z12;
        this.showTriangle = z13;
        this.isExpand = z14;
        this.isSingle = z15;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SpeedTestHistoryItem(java.lang.String r17, java.lang.String r18, java.lang.String r19, float r20, float r21, float r22, boolean r23, boolean r24, boolean r25, boolean r26, boolean r27, boolean r28, int r29, kotlin.jvm.internal.u r30) {
        /*
            r16 = this;
            r0 = r29
            r1 = r0 & 512(0x200, float:7.175E-43)
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r13 = r2
            goto L_0x000b
        L_0x0009:
            r13 = r26
        L_0x000b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0011
            r14 = r2
            goto L_0x0013
        L_0x0011:
            r14 = r27
        L_0x0013:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x0019
            r15 = r2
            goto L_0x001b
        L_0x0019:
            r15 = r28
        L_0x001b:
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestHistoryItem.<init>(java.lang.String, java.lang.String, java.lang.String, float, float, float, boolean, boolean, boolean, boolean, boolean, boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ SpeedTestHistoryItem copy$default(SpeedTestHistoryItem speedTestHistoryItem, String str, String str2, String str3, float f10, float f11, float f12, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i10, Object obj) {
        SpeedTestHistoryItem speedTestHistoryItem2 = speedTestHistoryItem;
        int i11 = i10;
        return speedTestHistoryItem.copy((i11 & 1) != 0 ? speedTestHistoryItem2.time : str, (i11 & 2) != 0 ? speedTestHistoryItem2.ssid : str2, (i11 & 4) != 0 ? speedTestHistoryItem2.remark : str3, (i11 & 8) != 0 ? speedTestHistoryItem2.ping : f10, (i11 & 16) != 0 ? speedTestHistoryItem2.download : f11, (i11 & 32) != 0 ? speedTestHistoryItem2.upload : f12, (i11 & 64) != 0 ? speedTestHistoryItem2.showSSID : z10, (i11 & 128) != 0 ? speedTestHistoryItem2.showSectionDivider : z11, (i11 & 256) != 0 ? speedTestHistoryItem2.collected : z12, (i11 & 512) != 0 ? speedTestHistoryItem2.showTriangle : z13, (i11 & 1024) != 0 ? speedTestHistoryItem2.isExpand : z14, (i11 & 2048) != 0 ? speedTestHistoryItem2.isSingle : z15);
    }

    @NotNull
    public final String component1() {
        return this.time;
    }

    public final boolean component10() {
        return this.showTriangle;
    }

    public final boolean component11() {
        return this.isExpand;
    }

    public final boolean component12() {
        return this.isSingle;
    }

    @NotNull
    public final String component2() {
        return this.ssid;
    }

    @NotNull
    public final String component3() {
        return this.remark;
    }

    public final float component4() {
        return this.ping;
    }

    public final float component5() {
        return this.download;
    }

    public final float component6() {
        return this.upload;
    }

    public final boolean component7() {
        return this.showSSID;
    }

    public final boolean component8() {
        return this.showSectionDivider;
    }

    public final boolean component9() {
        return this.collected;
    }

    @NotNull
    public final SpeedTestHistoryItem copy(@NotNull String str, @NotNull String str2, @NotNull String str3, float f10, float f11, float f12, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        f0.p(str, "time");
        String str4 = str2;
        f0.p(str4, SmartBulb.KEY_SSID);
        String str5 = str3;
        f0.p(str5, "remark");
        return new SpeedTestHistoryItem(str, str4, str5, f10, f11, f12, z10, z11, z12, z13, z14, z15);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpeedTestHistoryItem)) {
            return false;
        }
        SpeedTestHistoryItem speedTestHistoryItem = (SpeedTestHistoryItem) obj;
        return f0.g(this.time, speedTestHistoryItem.time) && f0.g(this.ssid, speedTestHistoryItem.ssid) && f0.g(this.remark, speedTestHistoryItem.remark) && Float.compare(this.ping, speedTestHistoryItem.ping) == 0 && Float.compare(this.download, speedTestHistoryItem.download) == 0 && Float.compare(this.upload, speedTestHistoryItem.upload) == 0 && this.showSSID == speedTestHistoryItem.showSSID && this.showSectionDivider == speedTestHistoryItem.showSectionDivider && this.collected == speedTestHistoryItem.collected && this.showTriangle == speedTestHistoryItem.showTriangle && this.isExpand == speedTestHistoryItem.isExpand && this.isSingle == speedTestHistoryItem.isSingle;
    }

    public final boolean getCollected() {
        return this.collected;
    }

    public final float getDownload() {
        return this.download;
    }

    public final float getPing() {
        return this.ping;
    }

    @NotNull
    public final String getRemark() {
        return this.remark;
    }

    public final boolean getShowSSID() {
        return this.showSSID;
    }

    public final boolean getShowSectionDivider() {
        return this.showSectionDivider;
    }

    public final boolean getShowTriangle() {
        return this.showTriangle;
    }

    @NotNull
    public final String getSsid() {
        return this.ssid;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public final float getUpload() {
        return this.upload;
    }

    public int hashCode() {
        int hashCode = ((((((((((this.time.hashCode() * 31) + this.ssid.hashCode()) * 31) + this.remark.hashCode()) * 31) + Float.hashCode(this.ping)) * 31) + Float.hashCode(this.download)) * 31) + Float.hashCode(this.upload)) * 31;
        boolean z10 = this.showSSID;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.showSectionDivider;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.collected;
        if (z13) {
            z13 = true;
        }
        int i12 = (i11 + (z13 ? 1 : 0)) * 31;
        boolean z14 = this.showTriangle;
        if (z14) {
            z14 = true;
        }
        int i13 = (i12 + (z14 ? 1 : 0)) * 31;
        boolean z15 = this.isExpand;
        if (z15) {
            z15 = true;
        }
        int i14 = (i13 + (z15 ? 1 : 0)) * 31;
        boolean z16 = this.isSingle;
        if (!z16) {
            z11 = z16;
        }
        return i14 + (z11 ? 1 : 0);
    }

    public final boolean isExpand() {
        return this.isExpand;
    }

    public final boolean isSingle() {
        return this.isSingle;
    }

    public final void setCollected(boolean z10) {
        this.collected = z10;
    }

    public final void setExpand(boolean z10) {
        this.isExpand = z10;
    }

    public final void setRemark(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.remark = str;
    }

    public final void setShowTriangle(boolean z10) {
        this.showTriangle = z10;
    }

    public final void setSingle(boolean z10) {
        this.isSingle = z10;
    }

    @NotNull
    public String toString() {
        return "SpeedTestHistoryItem(time=" + this.time + ", ssid=" + this.ssid + ", remark=" + this.remark + ", ping=" + this.ping + ", download=" + this.download + ", upload=" + this.upload + ", showSSID=" + this.showSSID + ", showSectionDivider=" + this.showSectionDivider + ", collected=" + this.collected + ", showTriangle=" + this.showTriangle + ", isExpand=" + this.isExpand + ", isSingle=" + this.isSingle + ')';
    }
}
