package com.tplink.lib.networktoolsbox.ui.speedTest.model;

import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestRecord;", "", "timeStamp", "", "ssid", "", "ping", "", "download", "upload", "(JLjava/lang/String;FFF)V", "getDownload", "()F", "getPing", "getSsid", "()Ljava/lang/String;", "getTimeStamp", "()J", "getUpload", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SpeedTestRecord {
    private final float download;
    private final float ping;
    @NotNull
    private final String ssid;
    private final long timeStamp;
    private final float upload;

    public SpeedTestRecord(long j10, @NotNull String str, float f10, float f11, float f12) {
        f0.p(str, SmartBulb.KEY_SSID);
        this.timeStamp = j10;
        this.ssid = str;
        this.ping = f10;
        this.download = f11;
        this.upload = f12;
    }

    public static /* synthetic */ SpeedTestRecord copy$default(SpeedTestRecord speedTestRecord, long j10, String str, float f10, float f11, float f12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = speedTestRecord.timeStamp;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = speedTestRecord.ssid;
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            f10 = speedTestRecord.ping;
        }
        float f13 = f10;
        if ((i10 & 8) != 0) {
            f11 = speedTestRecord.download;
        }
        float f14 = f11;
        if ((i10 & 16) != 0) {
            f12 = speedTestRecord.upload;
        }
        return speedTestRecord.copy(j11, str2, f13, f14, f12);
    }

    public final long component1() {
        return this.timeStamp;
    }

    @NotNull
    public final String component2() {
        return this.ssid;
    }

    public final float component3() {
        return this.ping;
    }

    public final float component4() {
        return this.download;
    }

    public final float component5() {
        return this.upload;
    }

    @NotNull
    public final SpeedTestRecord copy(long j10, @NotNull String str, float f10, float f11, float f12) {
        f0.p(str, SmartBulb.KEY_SSID);
        return new SpeedTestRecord(j10, str, f10, f11, f12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpeedTestRecord)) {
            return false;
        }
        SpeedTestRecord speedTestRecord = (SpeedTestRecord) obj;
        return this.timeStamp == speedTestRecord.timeStamp && f0.g(this.ssid, speedTestRecord.ssid) && Float.compare(this.ping, speedTestRecord.ping) == 0 && Float.compare(this.download, speedTestRecord.download) == 0 && Float.compare(this.upload, speedTestRecord.upload) == 0;
    }

    public final float getDownload() {
        return this.download;
    }

    public final float getPing() {
        return this.ping;
    }

    @NotNull
    public final String getSsid() {
        return this.ssid;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final float getUpload() {
        return this.upload;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.timeStamp) * 31) + this.ssid.hashCode()) * 31) + Float.hashCode(this.ping)) * 31) + Float.hashCode(this.download)) * 31) + Float.hashCode(this.upload);
    }

    @NotNull
    public String toString() {
        return "SpeedTestRecord(timeStamp=" + this.timeStamp + ", ssid=" + this.ssid + ", ping=" + this.ping + ", download=" + this.download + ", upload=" + this.upload + ')';
    }
}
