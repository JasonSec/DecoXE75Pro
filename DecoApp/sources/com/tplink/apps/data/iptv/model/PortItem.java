package com.tplink.apps.data.iptv.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018Jb\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\n\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\n\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u000b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\b\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016¨\u0006."}, d2 = {"Lcom/tplink/apps/data/iptv/model/PortItem;", "Ljava/io/Serializable;", "index", "", "deviceId", "", "port", "deviceName", "isInUse", "", "isBackhaulPort", "isComboPort", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "getDeviceName", "setDeviceName", "getIndex", "()Ljava/lang/Integer;", "setIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "setBackhaulPort", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setComboPort", "setInUse", "getPort", "setPort", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tplink/apps/data/iptv/model/PortItem;", "equals", "other", "", "hashCode", "toString", "iptv_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PortItem implements Serializable {
    @Nullable
    private String deviceId;
    @Nullable
    private String deviceName;
    @Nullable
    private Integer index;
    @Nullable
    private Boolean isBackhaulPort;
    @Nullable
    private Boolean isComboPort;
    @Nullable
    private Boolean isInUse;
    @Nullable
    private Integer port;

    public PortItem() {
        this((Integer) null, (String) null, (Integer) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, 127, (u) null);
    }

    public PortItem(@Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        this.index = num;
        this.deviceId = str;
        this.port = num2;
        this.deviceName = str2;
        this.isInUse = bool;
        this.isBackhaulPort = bool2;
        this.isComboPort = bool3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PortItem(java.lang.Integer r6, java.lang.String r7, java.lang.Integer r8, java.lang.String r9, java.lang.Boolean r10, java.lang.Boolean r11, java.lang.Boolean r12, int r13, kotlin.jvm.internal.u r14) {
        /*
            r5 = this;
            r14 = r13 & 1
            r0 = 0
            if (r14 == 0) goto L_0x0007
            r14 = r0
            goto L_0x0008
        L_0x0007:
            r14 = r6
        L_0x0008:
            r6 = r13 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r13 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r13 & 8
            if (r6 == 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r0 = r9
        L_0x001c:
            r6 = r13 & 16
            if (r6 == 0) goto L_0x0022
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
        L_0x0022:
            r3 = r10
            r6 = r13 & 32
            if (r6 == 0) goto L_0x0029
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
        L_0x0029:
            r4 = r11
            r6 = r13 & 64
            if (r6 == 0) goto L_0x0030
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
        L_0x0030:
            r13 = r12
            r6 = r5
            r7 = r14
            r8 = r1
            r9 = r2
            r10 = r0
            r11 = r3
            r12 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.iptv.model.PortItem.<init>(java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ PortItem copy$default(PortItem portItem, Integer num, String str, Integer num2, String str2, Boolean bool, Boolean bool2, Boolean bool3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = portItem.index;
        }
        if ((i10 & 2) != 0) {
            str = portItem.deviceId;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            num2 = portItem.port;
        }
        Integer num3 = num2;
        if ((i10 & 8) != 0) {
            str2 = portItem.deviceName;
        }
        String str4 = str2;
        if ((i10 & 16) != 0) {
            bool = portItem.isInUse;
        }
        Boolean bool4 = bool;
        if ((i10 & 32) != 0) {
            bool2 = portItem.isBackhaulPort;
        }
        Boolean bool5 = bool2;
        if ((i10 & 64) != 0) {
            bool3 = portItem.isComboPort;
        }
        return portItem.copy(num, str3, num3, str4, bool4, bool5, bool3);
    }

    @Nullable
    public final Integer component1() {
        return this.index;
    }

    @Nullable
    public final String component2() {
        return this.deviceId;
    }

    @Nullable
    public final Integer component3() {
        return this.port;
    }

    @Nullable
    public final String component4() {
        return this.deviceName;
    }

    @Nullable
    public final Boolean component5() {
        return this.isInUse;
    }

    @Nullable
    public final Boolean component6() {
        return this.isBackhaulPort;
    }

    @Nullable
    public final Boolean component7() {
        return this.isComboPort;
    }

    @NotNull
    public final PortItem copy(@Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        return new PortItem(num, str, num2, str2, bool, bool2, bool3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PortItem)) {
            return false;
        }
        PortItem portItem = (PortItem) obj;
        return f0.g(this.index, portItem.index) && f0.g(this.deviceId, portItem.deviceId) && f0.g(this.port, portItem.port) && f0.g(this.deviceName, portItem.deviceName) && f0.g(this.isInUse, portItem.isInUse) && f0.g(this.isBackhaulPort, portItem.isBackhaulPort) && f0.g(this.isComboPort, portItem.isComboPort);
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    public final Integer getIndex() {
        return this.index;
    }

    @Nullable
    public final Integer getPort() {
        return this.port;
    }

    public int hashCode() {
        Integer num = this.index;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.deviceId;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.port;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.deviceName;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isInUse;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isBackhaulPort;
        int hashCode6 = (hashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isComboPort;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return hashCode6 + i10;
    }

    @Nullable
    public final Boolean isBackhaulPort() {
        return this.isBackhaulPort;
    }

    @Nullable
    public final Boolean isComboPort() {
        return this.isComboPort;
    }

    @Nullable
    public final Boolean isInUse() {
        return this.isInUse;
    }

    public final void setBackhaulPort(@Nullable Boolean bool) {
        this.isBackhaulPort = bool;
    }

    public final void setComboPort(@Nullable Boolean bool) {
        this.isComboPort = bool;
    }

    public final void setDeviceId(@Nullable String str) {
        this.deviceId = str;
    }

    public final void setDeviceName(@Nullable String str) {
        this.deviceName = str;
    }

    public final void setInUse(@Nullable Boolean bool) {
        this.isInUse = bool;
    }

    public final void setIndex(@Nullable Integer num) {
        this.index = num;
    }

    public final void setPort(@Nullable Integer num) {
        this.port = num;
    }

    @NotNull
    public String toString() {
        return "PortItem(index=" + this.index + ", deviceId=" + this.deviceId + ", port=" + this.port + ", deviceName=" + this.deviceName + ", isInUse=" + this.isInUse + ", isBackhaulPort=" + this.isBackhaulPort + ", isComboPort=" + this.isComboPort + ')';
    }
}
