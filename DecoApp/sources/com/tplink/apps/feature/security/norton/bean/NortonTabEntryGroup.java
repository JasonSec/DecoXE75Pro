package com.tplink.apps.feature.security.norton.bean;

import com.tplink.apps.feature.security.norton.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/security/norton/bean/NortonTabEntryGroup;", "", "stringId", "", "iconId", "entryType", "Lcom/tplink/apps/feature/security/norton/bean/NortonTabEntryType;", "(Ljava/lang/String;IIILcom/tplink/apps/feature/security/norton/bean/NortonTabEntryType;)V", "getEntryType", "()Lcom/tplink/apps/feature/security/norton/bean/NortonTabEntryType;", "getIconId", "()I", "getStringId", "PUBLIC_IP_LOOKUP", "MAC_LOOKUP", "REALTIME_PROTECTION", "norton_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum NortonTabEntryGroup {
    PUBLIC_IP_LOOKUP(c.g.mp_hs_security_norton_tab_entry_public_ip_lookup, c.b.mp_hs_security_norton_svg_norton_security_entry_publicip, NortonTabEntryType.PUBLIC_IP_LOOKUP),
    MAC_LOOKUP(c.g.mp_hs_security_norton_tab_entry_mac_lookup, c.b.mp_hs_security_norton_svg_norton_security_entry_mac, NortonTabEntryType.MAC_LOOKUP),
    REALTIME_PROTECTION(c.g.mp_hs_security_norton_tab_entry_real_time_protection, c.b.mp_hs_security_norton_svg_norton_security_entry_realtime, NortonTabEntryType.REALTIME_PROTECTION);
    
    @NotNull
    private final NortonTabEntryType entryType;
    private final int iconId;
    private final int stringId;

    private NortonTabEntryGroup(int i10, int i11, NortonTabEntryType nortonTabEntryType) {
        this.stringId = i10;
        this.iconId = i11;
        this.entryType = nortonTabEntryType;
    }

    @NotNull
    public final NortonTabEntryType getEntryType() {
        return this.entryType;
    }

    public final int getIconId() {
        return this.iconId;
    }

    public final int getStringId() {
        return this.stringId;
    }
}
