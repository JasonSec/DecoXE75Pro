package com.tplink.apps.data.ecomode.advanced.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b)\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0001\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010$\u001a\u00020\u0006\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bP\u0010QB;\b\u0016\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bP\u0010RB\u001d\b\u0016\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bP\u0010SB)\b\u0016\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bP\u0010TJ\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000J\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0000J\u0011\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0000H\u0002J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010$\u001a\u00020\u00062\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b(\u0010)J\t\u0010*\u001a\u00020\u000fHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0013\u0010-\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010,HÖ\u0003R$\u0010\u001d\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010\u001e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010.\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\"\u0010\u001f\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010:\u001a\u0004\b;\u0010\u0014\"\u0004\b<\u0010=R$\u0010!\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010:\u001a\u0004\b\"\u0010\u0014\"\u0004\bC\u0010=R$\u0010#\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010:\u001a\u0004\bD\u0010\u0014\"\u0004\bE\u0010=R\"\u0010$\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010F\u001a\u0004\b$\u0010G\"\u0004\bH\u0010IR$\u0010%\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010.\u001a\u0004\bJ\u00100\"\u0004\bK\u00102R$\u0010&\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010:\u001a\u0004\bL\u0010\u0014\"\u0004\bM\u0010=R$\u0010'\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010.\u001a\u0004\bN\u00100\"\u0004\bO\u00102¨\u0006U"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "Ljava/io/Serializable;", "", "", "getDeviceConfigureType", "other", "", "isDeviceConfigureChanged", "Lkotlin/d1;", "checkTurnOnParams", "isEcoLevel1", "isItemEcoLevelHigh", "that", "merge", "compareTo", "", "component1", "component2", "component3", "component4", "()Ljava/lang/Boolean;", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "deviceId", "deviceName", "deviceModelResId", "enable", "powerMode", "isActive", "canSkip", "isMaster", "mac", "supportAutoMode", "deviceModel", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "toString", "hashCode", "", "equals", "Ljava/lang/String;", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "getDeviceName", "setDeviceName", "I", "getDeviceModelResId", "()I", "setDeviceModelResId", "(I)V", "Ljava/lang/Boolean;", "getEnable", "setEnable", "(Ljava/lang/Boolean;)V", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "getPowerMode", "()Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "setPowerMode", "(Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;)V", "setActive", "getCanSkip", "setCanSkip", "Z", "()Z", "setMaster", "(Z)V", "getMac", "setMac", "getSupportAutoMode", "setSupportAutoMode", "getDeviceModel", "setDeviceModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModeDeviceItem implements Serializable, Comparable<EcoModeDeviceItem> {
    @Nullable
    private Boolean canSkip;
    @Nullable
    private String deviceId;
    @Nullable
    private String deviceModel;
    private int deviceModelResId;
    @Nullable
    private String deviceName;
    @Nullable
    private Boolean enable;
    @Nullable
    private Boolean isActive;
    private boolean isMaster;
    @Nullable
    private String mac;
    @Nullable
    private PowerModeBean powerMode;
    @Nullable
    private Boolean supportAutoMode;

    public EcoModeDeviceItem() {
        this((String) null, (String) null, 0, (Boolean) null, (PowerModeBean) null, (Boolean) null, (Boolean) null, false, (String) null, (Boolean) null, (String) null, 2047, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public EcoModeDeviceItem(@Nullable Boolean bool, @Nullable String str, @Nullable PowerModeBean powerModeBean) {
        this((String) null, (String) null, 0, (Boolean) null, (PowerModeBean) null, (Boolean) null, (Boolean) null, false, (String) null, (Boolean) null, (String) null, 2047, (u) null);
        this.deviceId = str;
        this.enable = bool;
        this.powerMode = powerModeBean;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EcoModeDeviceItem(Boolean bool, String str, PowerModeBean powerModeBean, int i10, u uVar) {
        this(bool, str, (i10 & 4) != 0 ? null : powerModeBean);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public EcoModeDeviceItem(@Nullable String str, @Nullable Boolean bool) {
        this((String) null, (String) null, 0, (Boolean) null, (PowerModeBean) null, (Boolean) null, (Boolean) null, false, (String) null, (Boolean) null, (String) null, 2047, (u) null);
        this.deviceId = str;
        this.supportAutoMode = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public EcoModeDeviceItem(@Nullable String str, @Nullable Boolean bool, @Nullable PowerModeBean powerModeBean, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        this((String) null, (String) null, 0, (Boolean) null, (PowerModeBean) null, (Boolean) null, (Boolean) null, false, (String) null, (Boolean) null, (String) null, 2047, (u) null);
        this.deviceId = str;
        this.enable = bool;
        this.powerMode = powerModeBean;
        this.isActive = bool2;
        this.canSkip = bool3;
    }

    public EcoModeDeviceItem(@Nullable String str, @Nullable String str2, int i10, @Nullable Boolean bool, @Nullable PowerModeBean powerModeBean, @Nullable Boolean bool2, @Nullable Boolean bool3, boolean z10, @Nullable String str3, @Nullable Boolean bool4, @Nullable String str4) {
        this.deviceId = str;
        this.deviceName = str2;
        this.deviceModelResId = i10;
        this.enable = bool;
        this.powerMode = powerModeBean;
        this.isActive = bool2;
        this.canSkip = bool3;
        this.isMaster = z10;
        this.mac = str3;
        this.supportAutoMode = bool4;
        this.deviceModel = str4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ EcoModeDeviceItem(java.lang.String r13, java.lang.String r14, int r15, java.lang.Boolean r16, com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r17, java.lang.Boolean r18, java.lang.Boolean r19, boolean r20, java.lang.String r21, java.lang.Boolean r22, java.lang.String r23, int r24, kotlin.jvm.internal.u r25) {
        /*
            r12 = this;
            r0 = r24
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r13
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r14
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = -1
            goto L_0x0018
        L_0x0017:
            r4 = r15
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x0020
        L_0x001e:
            r5 = r16
        L_0x0020:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0026
            r6 = r2
            goto L_0x0028
        L_0x0026:
            r6 = r17
        L_0x0028:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002e
            r7 = r2
            goto L_0x0030
        L_0x002e:
            r7 = r18
        L_0x0030:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0036
            r8 = r2
            goto L_0x0038
        L_0x0036:
            r8 = r19
        L_0x0038:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003e
            r9 = 0
            goto L_0x0040
        L_0x003e:
            r9 = r20
        L_0x0040:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0046
            r10 = r2
            goto L_0x0048
        L_0x0046:
            r10 = r21
        L_0x0048:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x004e
            r11 = r2
            goto L_0x0050
        L_0x004e:
            r11 = r22
        L_0x0050:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            r2 = r23
        L_0x0057:
            r13 = r12
            r14 = r1
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r2
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem.<init>(java.lang.String, java.lang.String, int, java.lang.Boolean, com.tplink.apps.data.ecomode.advanced.model.PowerModeBean, java.lang.Boolean, java.lang.Boolean, boolean, java.lang.String, java.lang.Boolean, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ EcoModeDeviceItem copy$default(EcoModeDeviceItem ecoModeDeviceItem, String str, String str2, int i10, Boolean bool, PowerModeBean powerModeBean, Boolean bool2, Boolean bool3, boolean z10, String str3, Boolean bool4, String str4, int i11, Object obj) {
        EcoModeDeviceItem ecoModeDeviceItem2 = ecoModeDeviceItem;
        int i12 = i11;
        return ecoModeDeviceItem.copy((i12 & 1) != 0 ? ecoModeDeviceItem2.deviceId : str, (i12 & 2) != 0 ? ecoModeDeviceItem2.deviceName : str2, (i12 & 4) != 0 ? ecoModeDeviceItem2.deviceModelResId : i10, (i12 & 8) != 0 ? ecoModeDeviceItem2.enable : bool, (i12 & 16) != 0 ? ecoModeDeviceItem2.powerMode : powerModeBean, (i12 & 32) != 0 ? ecoModeDeviceItem2.isActive : bool2, (i12 & 64) != 0 ? ecoModeDeviceItem2.canSkip : bool3, (i12 & 128) != 0 ? ecoModeDeviceItem2.isMaster : z10, (i12 & 256) != 0 ? ecoModeDeviceItem2.mac : str3, (i12 & 512) != 0 ? ecoModeDeviceItem2.supportAutoMode : bool4, (i12 & 1024) != 0 ? ecoModeDeviceItem2.deviceModel : str4);
    }

    public final void checkTurnOnParams() {
        this.enable = Boolean.TRUE;
        PowerModeBean powerModeBean = this.powerMode;
        if (powerModeBean == null) {
            this.powerMode = new PowerModeBean("auto_power");
        } else if (powerModeBean != null) {
            powerModeBean.checkTurnOnPowerMode();
        }
    }

    public int compareTo(@NotNull EcoModeDeviceItem ecoModeDeviceItem) {
        f0.p(ecoModeDeviceItem, "other");
        boolean z10 = this.isMaster;
        boolean z11 = ecoModeDeviceItem.isMaster;
        if (z10 == z11) {
            if (f0.g(this.isActive, ecoModeDeviceItem.isActive)) {
                String str = this.deviceName;
                if (str != null && ecoModeDeviceItem.deviceName != null) {
                    f0.m(str);
                    String str2 = ecoModeDeviceItem.deviceName;
                    f0.m(str2);
                    return u.r1(str, str2, true);
                } else if (str != null) {
                    return -1;
                }
            } else if (!f0.g(ecoModeDeviceItem.isActive, Boolean.TRUE)) {
                return -1;
            }
        } else if (!z11) {
            return -1;
        }
        return 1;
    }

    @Nullable
    public final String component1() {
        return this.deviceId;
    }

    @Nullable
    public final Boolean component10() {
        return this.supportAutoMode;
    }

    @Nullable
    public final String component11() {
        return this.deviceModel;
    }

    @Nullable
    public final String component2() {
        return this.deviceName;
    }

    public final int component3() {
        return this.deviceModelResId;
    }

    @Nullable
    public final Boolean component4() {
        return this.enable;
    }

    @Nullable
    public final PowerModeBean component5() {
        return this.powerMode;
    }

    @Nullable
    public final Boolean component6() {
        return this.isActive;
    }

    @Nullable
    public final Boolean component7() {
        return this.canSkip;
    }

    public final boolean component8() {
        return this.isMaster;
    }

    @Nullable
    public final String component9() {
        return this.mac;
    }

    @NotNull
    public final EcoModeDeviceItem copy(@Nullable String str, @Nullable String str2, int i10, @Nullable Boolean bool, @Nullable PowerModeBean powerModeBean, @Nullable Boolean bool2, @Nullable Boolean bool3, boolean z10, @Nullable String str3, @Nullable Boolean bool4, @Nullable String str4) {
        return new EcoModeDeviceItem(str, str2, i10, bool, powerModeBean, bool2, bool3, z10, str3, bool4, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcoModeDeviceItem)) {
            return false;
        }
        EcoModeDeviceItem ecoModeDeviceItem = (EcoModeDeviceItem) obj;
        return f0.g(this.deviceId, ecoModeDeviceItem.deviceId) && f0.g(this.deviceName, ecoModeDeviceItem.deviceName) && this.deviceModelResId == ecoModeDeviceItem.deviceModelResId && f0.g(this.enable, ecoModeDeviceItem.enable) && f0.g(this.powerMode, ecoModeDeviceItem.powerMode) && f0.g(this.isActive, ecoModeDeviceItem.isActive) && f0.g(this.canSkip, ecoModeDeviceItem.canSkip) && this.isMaster == ecoModeDeviceItem.isMaster && f0.g(this.mac, ecoModeDeviceItem.mac) && f0.g(this.supportAutoMode, ecoModeDeviceItem.supportAutoMode) && f0.g(this.deviceModel, ecoModeDeviceItem.deviceModel);
    }

    @Nullable
    public final Boolean getCanSkip() {
        return this.canSkip;
    }

    public final int getDeviceConfigureType() {
        if (!f0.g(this.enable, Boolean.TRUE)) {
            return 7;
        }
        PowerModeBean powerModeBean = this.powerMode;
        String str = null;
        if (f0.g(powerModeBean != null ? powerModeBean.getType() : null, "auto_power")) {
            return 5;
        }
        PowerModeBean powerModeBean2 = this.powerMode;
        if (powerModeBean2 != null) {
            str = powerModeBean2.getScheduleMode();
        }
        return f0.g(str, "always") ? 8 : 6;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final int getDeviceModelResId() {
        return this.deviceModelResId;
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public final PowerModeBean getPowerMode() {
        return this.powerMode;
    }

    @Nullable
    public final Boolean getSupportAutoMode() {
        return this.supportAutoMode;
    }

    public int hashCode() {
        String str = this.deviceId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deviceName;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.deviceModelResId)) * 31;
        Boolean bool = this.enable;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        PowerModeBean powerModeBean = this.powerMode;
        int hashCode4 = (hashCode3 + (powerModeBean == null ? 0 : powerModeBean.hashCode())) * 31;
        Boolean bool2 = this.isActive;
        int hashCode5 = (hashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.canSkip;
        int hashCode6 = (hashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        boolean z10 = this.isMaster;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode6 + (z10 ? 1 : 0)) * 31;
        String str3 = this.mac;
        int hashCode7 = (i11 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool4 = this.supportAutoMode;
        int hashCode8 = (hashCode7 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str4 = this.deviceModel;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return hashCode8 + i10;
    }

    @Nullable
    public final Boolean isActive() {
        return this.isActive;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0043, code lost:
        if (kotlin.jvm.internal.f0.g(r1 != null ? r1.getType() : null, "auto_power") != false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00b8, code lost:
        if ((r1 != null && r1.checkParamsAvailable()) == false) goto L_0x00ba;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isDeviceConfigureChanged(@org.jetbrains.annotations.Nullable com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.Boolean r1 = r6.enable
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            if (r1 == 0) goto L_0x0017
            java.lang.Boolean r6 = r5.enable
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r0)
            return r6
        L_0x0017:
            java.lang.Boolean r1 = r5.enable
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            r2 = 1
            java.lang.String r3 = "auto_power"
            r4 = 0
            if (r1 == 0) goto L_0x00cb
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r5.powerMode
            if (r1 == 0) goto L_0x002e
            java.lang.String r1 = r1.getType()
            goto L_0x002f
        L_0x002e:
            r1 = r4
        L_0x002f:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 != 0) goto L_0x0048
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r6.powerMode
            if (r1 == 0) goto L_0x003e
            java.lang.String r1 = r1.getType()
            goto L_0x003f
        L_0x003e:
            r1 = r4
        L_0x003f:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 == 0) goto L_0x0048
        L_0x0045:
            r0 = r2
            goto L_0x00ca
        L_0x0048:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r5.powerMode
            if (r1 == 0) goto L_0x0051
            java.lang.String r1 = r1.getType()
            goto L_0x0052
        L_0x0051:
            r1 = r4
        L_0x0052:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 == 0) goto L_0x006a
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r6.powerMode
            if (r1 == 0) goto L_0x0061
            java.lang.String r1 = r1.getType()
            goto L_0x0062
        L_0x0061:
            r1 = r4
        L_0x0062:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 == 0) goto L_0x006a
            goto L_0x00ca
        L_0x006a:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r5.powerMode
            if (r1 == 0) goto L_0x0073
            java.lang.String r1 = r1.getType()
            goto L_0x0074
        L_0x0073:
            r1 = r4
        L_0x0074:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 == 0) goto L_0x0093
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r6.powerMode
            if (r1 == 0) goto L_0x0083
            java.lang.String r1 = r1.getType()
            goto L_0x0084
        L_0x0083:
            r1 = r4
        L_0x0084:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 != 0) goto L_0x0093
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r6 = r6.powerMode
            if (r6 == 0) goto L_0x00ca
            boolean r0 = r6.checkParamsAvailable()
            goto L_0x00ca
        L_0x0093:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r5.powerMode
            if (r1 == 0) goto L_0x009c
            java.lang.String r1 = r1.getType()
            goto L_0x009d
        L_0x009c:
            r1 = r4
        L_0x009d:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r3 = r6.powerMode
            if (r3 == 0) goto L_0x00a5
            java.lang.String r4 = r3.getType()
        L_0x00a5:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r4)
            if (r1 != 0) goto L_0x00ba
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r6.powerMode
            if (r1 == 0) goto L_0x00b7
            boolean r1 = r1.checkParamsAvailable()
            if (r1 != r2) goto L_0x00b7
            r1 = r2
            goto L_0x00b8
        L_0x00b7:
            r1 = r0
        L_0x00b8:
            if (r1 != 0) goto L_0x0045
        L_0x00ba:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r5.powerMode
            if (r1 == 0) goto L_0x00c5
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r6 = r6.powerMode
            boolean r6 = r1.isScheduleTypeChanged(r6)
            goto L_0x00c6
        L_0x00c5:
            r6 = r2
        L_0x00c6:
            if (r6 == 0) goto L_0x00ca
            goto L_0x0045
        L_0x00ca:
            return r0
        L_0x00cb:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r6.powerMode
            if (r1 == 0) goto L_0x00d3
            java.lang.String r4 = r1.getType()
        L_0x00d3:
            boolean r1 = kotlin.jvm.internal.f0.g(r4, r3)
            if (r1 == 0) goto L_0x00db
            r0 = r2
            goto L_0x00e3
        L_0x00db:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r6 = r6.powerMode
            if (r6 == 0) goto L_0x00e3
            boolean r0 = r6.checkParamsAvailable()
        L_0x00e3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem.isDeviceConfigureChanged(com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem):boolean");
    }

    public final boolean isEcoLevel1() {
        PowerModeBean powerModeBean = this.powerMode;
        if (powerModeBean != null) {
            f0.m(powerModeBean);
            if (f0.g("normal_power", powerModeBean.getType())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isItemEcoLevelHigh() {
        PowerModeBean powerModeBean = this.powerMode;
        String str = null;
        if (!f0.g("low_power", powerModeBean != null ? powerModeBean.getType() : null)) {
            PowerModeBean powerModeBean2 = this.powerMode;
            if (powerModeBean2 != null) {
                str = powerModeBean2.getType();
            }
            return f0.g("super_low_power", str);
        }
    }

    public final boolean isMaster() {
        return this.isMaster;
    }

    public final void merge(@NotNull EcoModeDeviceItem ecoModeDeviceItem) {
        f0.p(ecoModeDeviceItem, "that");
        Boolean bool = ecoModeDeviceItem.enable;
        if (bool != null) {
            this.enable = bool;
        }
        Boolean bool2 = ecoModeDeviceItem.isActive;
        if (bool2 != null) {
            this.isActive = bool2;
        }
        Boolean bool3 = ecoModeDeviceItem.canSkip;
        if (bool3 != null) {
            this.canSkip = bool3;
        }
        PowerModeBean powerModeBean = ecoModeDeviceItem.powerMode;
        if (powerModeBean != null) {
            this.powerMode = powerModeBean;
        }
    }

    public final void setActive(@Nullable Boolean bool) {
        this.isActive = bool;
    }

    public final void setCanSkip(@Nullable Boolean bool) {
        this.canSkip = bool;
    }

    public final void setDeviceId(@Nullable String str) {
        this.deviceId = str;
    }

    public final void setDeviceModel(@Nullable String str) {
        this.deviceModel = str;
    }

    public final void setDeviceModelResId(int i10) {
        this.deviceModelResId = i10;
    }

    public final void setDeviceName(@Nullable String str) {
        this.deviceName = str;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setMac(@Nullable String str) {
        this.mac = str;
    }

    public final void setMaster(boolean z10) {
        this.isMaster = z10;
    }

    public final void setPowerMode(@Nullable PowerModeBean powerModeBean) {
        this.powerMode = powerModeBean;
    }

    public final void setSupportAutoMode(@Nullable Boolean bool) {
        this.supportAutoMode = bool;
    }

    @NotNull
    public String toString() {
        return "EcoModeDeviceItem(deviceId=" + this.deviceId + ", deviceName=" + this.deviceName + ", deviceModelResId=" + this.deviceModelResId + ", enable=" + this.enable + ", powerMode=" + this.powerMode + ", isActive=" + this.isActive + ", canSkip=" + this.canSkip + ", isMaster=" + this.isMaster + ", mac=" + this.mac + ", supportAutoMode=" + this.supportAutoMode + ", deviceModel=" + this.deviceModel + ')';
    }
}
