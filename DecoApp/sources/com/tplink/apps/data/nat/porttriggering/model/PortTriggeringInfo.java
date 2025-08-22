package com.tplink.apps.data.nat.porttriggering.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014¨\u0006."}, d2 = {"Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "Ljava/io/Serializable;", "portTriggeringId", "", "enable", "", "serviceType", "externalPort", "externalProtocol", "triggeringPort", "triggeringProtocol", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnable", "()Ljava/lang/Boolean;", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getExternalPort", "()Ljava/lang/String;", "setExternalPort", "(Ljava/lang/String;)V", "getExternalProtocol", "setExternalProtocol", "getPortTriggeringId", "setPortTriggeringId", "getServiceType", "setServiceType", "getTriggeringPort", "setTriggeringPort", "getTriggeringProtocol", "setTriggeringProtocol", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "equals", "other", "", "hashCode", "", "toString", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PortTriggeringInfo implements Serializable {
    @Nullable
    private Boolean enable;
    @Nullable
    private String externalPort;
    @Nullable
    private String externalProtocol;
    @Nullable
    private String portTriggeringId;
    @Nullable
    private String serviceType;
    @Nullable
    private String triggeringPort;
    @Nullable
    private String triggeringProtocol;

    public PortTriggeringInfo() {
        this((String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (u) null);
    }

    public PortTriggeringInfo(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.portTriggeringId = str;
        this.enable = bool;
        this.serviceType = str2;
        this.externalPort = str3;
        this.externalProtocol = str4;
        this.triggeringPort = str5;
        this.triggeringProtocol = str6;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PortTriggeringInfo(java.lang.String r6, java.lang.Boolean r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, kotlin.jvm.internal.u r14) {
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
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
        L_0x000e:
            r1 = r7
            r6 = r13 & 4
            if (r6 == 0) goto L_0x0015
            java.lang.String r8 = "Dilpad"
        L_0x0015:
            r2 = r8
            r6 = r13 & 8
            if (r6 == 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r0 = r9
        L_0x001c:
            r6 = r13 & 16
            java.lang.String r7 = "ALL"
            if (r6 == 0) goto L_0x0024
            r3 = r7
            goto L_0x0025
        L_0x0024:
            r3 = r10
        L_0x0025:
            r6 = r13 & 32
            if (r6 == 0) goto L_0x002b
            java.lang.String r11 = ""
        L_0x002b:
            r4 = r11
            r6 = r13 & 64
            if (r6 == 0) goto L_0x0032
            r13 = r7
            goto L_0x0033
        L_0x0032:
            r13 = r12
        L_0x0033:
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo.<init>(java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ PortTriggeringInfo copy$default(PortTriggeringInfo portTriggeringInfo, String str, Boolean bool, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = portTriggeringInfo.portTriggeringId;
        }
        if ((i10 & 2) != 0) {
            bool = portTriggeringInfo.enable;
        }
        Boolean bool2 = bool;
        if ((i10 & 4) != 0) {
            str2 = portTriggeringInfo.serviceType;
        }
        String str7 = str2;
        if ((i10 & 8) != 0) {
            str3 = portTriggeringInfo.externalPort;
        }
        String str8 = str3;
        if ((i10 & 16) != 0) {
            str4 = portTriggeringInfo.externalProtocol;
        }
        String str9 = str4;
        if ((i10 & 32) != 0) {
            str5 = portTriggeringInfo.triggeringPort;
        }
        String str10 = str5;
        if ((i10 & 64) != 0) {
            str6 = portTriggeringInfo.triggeringProtocol;
        }
        return portTriggeringInfo.copy(str, bool2, str7, str8, str9, str10, str6);
    }

    @Nullable
    public final String component1() {
        return this.portTriggeringId;
    }

    @Nullable
    public final Boolean component2() {
        return this.enable;
    }

    @Nullable
    public final String component3() {
        return this.serviceType;
    }

    @Nullable
    public final String component4() {
        return this.externalPort;
    }

    @Nullable
    public final String component5() {
        return this.externalProtocol;
    }

    @Nullable
    public final String component6() {
        return this.triggeringPort;
    }

    @Nullable
    public final String component7() {
        return this.triggeringProtocol;
    }

    @NotNull
    public final PortTriggeringInfo copy(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        return new PortTriggeringInfo(str, bool, str2, str3, str4, str5, str6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PortTriggeringInfo)) {
            return false;
        }
        PortTriggeringInfo portTriggeringInfo = (PortTriggeringInfo) obj;
        return f0.g(this.portTriggeringId, portTriggeringInfo.portTriggeringId) && f0.g(this.enable, portTriggeringInfo.enable) && f0.g(this.serviceType, portTriggeringInfo.serviceType) && f0.g(this.externalPort, portTriggeringInfo.externalPort) && f0.g(this.externalProtocol, portTriggeringInfo.externalProtocol) && f0.g(this.triggeringPort, portTriggeringInfo.triggeringPort) && f0.g(this.triggeringProtocol, portTriggeringInfo.triggeringProtocol);
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final String getExternalPort() {
        return this.externalPort;
    }

    @Nullable
    public final String getExternalProtocol() {
        return this.externalProtocol;
    }

    @Nullable
    public final String getPortTriggeringId() {
        return this.portTriggeringId;
    }

    @Nullable
    public final String getServiceType() {
        return this.serviceType;
    }

    @Nullable
    public final String getTriggeringPort() {
        return this.triggeringPort;
    }

    @Nullable
    public final String getTriggeringProtocol() {
        return this.triggeringProtocol;
    }

    public int hashCode() {
        String str = this.portTriggeringId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.enable;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.serviceType;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.externalPort;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.externalProtocol;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.triggeringPort;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.triggeringProtocol;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return hashCode6 + i10;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setExternalPort(@Nullable String str) {
        this.externalPort = str;
    }

    public final void setExternalProtocol(@Nullable String str) {
        this.externalProtocol = str;
    }

    public final void setPortTriggeringId(@Nullable String str) {
        this.portTriggeringId = str;
    }

    public final void setServiceType(@Nullable String str) {
        this.serviceType = str;
    }

    public final void setTriggeringPort(@Nullable String str) {
        this.triggeringPort = str;
    }

    public final void setTriggeringProtocol(@Nullable String str) {
        this.triggeringProtocol = str;
    }

    @NotNull
    public String toString() {
        return "PortTriggeringInfo(portTriggeringId=" + this.portTriggeringId + ", enable=" + this.enable + ", serviceType=" + this.serviceType + ", externalPort=" + this.externalPort + ", externalProtocol=" + this.externalProtocol + ", triggeringPort=" + this.triggeringPort + ", triggeringProtocol=" + this.triggeringProtocol + ')';
    }
}
