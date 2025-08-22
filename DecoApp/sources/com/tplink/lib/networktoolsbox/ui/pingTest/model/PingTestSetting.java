package com.tplink.lib.networktoolsbox.ui.pingTest.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/model/PingTestSetting;", "", "sendInterval", "", "packetSize", "(II)V", "getPacketSize", "()I", "setPacketSize", "(I)V", "getSendInterval", "setSendInterval", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PingTestSetting {
    private int packetSize;
    private int sendInterval;

    public PingTestSetting(int i10, int i11) {
        this.sendInterval = i10;
        this.packetSize = i11;
    }

    public static /* synthetic */ PingTestSetting copy$default(PingTestSetting pingTestSetting, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = pingTestSetting.sendInterval;
        }
        if ((i12 & 2) != 0) {
            i11 = pingTestSetting.packetSize;
        }
        return pingTestSetting.copy(i10, i11);
    }

    public final int component1() {
        return this.sendInterval;
    }

    public final int component2() {
        return this.packetSize;
    }

    @NotNull
    public final PingTestSetting copy(int i10, int i11) {
        return new PingTestSetting(i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PingTestSetting)) {
            return false;
        }
        PingTestSetting pingTestSetting = (PingTestSetting) obj;
        return this.sendInterval == pingTestSetting.sendInterval && this.packetSize == pingTestSetting.packetSize;
    }

    public final int getPacketSize() {
        return this.packetSize;
    }

    public final int getSendInterval() {
        return this.sendInterval;
    }

    public int hashCode() {
        return (Integer.hashCode(this.sendInterval) * 31) + Integer.hashCode(this.packetSize);
    }

    public final void setPacketSize(int i10) {
        this.packetSize = i10;
    }

    public final void setSendInterval(int i10) {
        this.sendInterval = i10;
    }

    @NotNull
    public String toString() {
        return "PingTestSetting(sendInterval=" + this.sendInterval + ", packetSize=" + this.packetSize + ')';
    }
}
