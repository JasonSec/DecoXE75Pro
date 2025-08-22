package com.tplink.apps.data.security.homeshield.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/AntivirusSeparateSettings;", "Ljava/io/Serializable;", "webProtection", "", "intrusionPrevention", "iotPrevention", "(ZZZ)V", "getIntrusionPrevention", "()Z", "getIotPrevention", "getWebProtection", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AntivirusSeparateSettings implements Serializable {
    private final boolean intrusionPrevention;
    private final boolean iotPrevention;
    private final boolean webProtection;

    @JvmOverloads
    public AntivirusSeparateSettings() {
        this(false, false, false, 7, (u) null);
    }

    @JvmOverloads
    public AntivirusSeparateSettings(boolean z10) {
        this(z10, false, false, 6, (u) null);
    }

    @JvmOverloads
    public AntivirusSeparateSettings(boolean z10, boolean z11) {
        this(z10, z11, false, 4, (u) null);
    }

    @JvmOverloads
    public AntivirusSeparateSettings(boolean z10, boolean z11, boolean z12) {
        this.webProtection = z10;
        this.intrusionPrevention = z11;
        this.iotPrevention = z12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AntivirusSeparateSettings(boolean z10, boolean z11, boolean z12, int i10, u uVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12);
    }

    public static /* synthetic */ AntivirusSeparateSettings copy$default(AntivirusSeparateSettings antivirusSeparateSettings, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = antivirusSeparateSettings.webProtection;
        }
        if ((i10 & 2) != 0) {
            z11 = antivirusSeparateSettings.intrusionPrevention;
        }
        if ((i10 & 4) != 0) {
            z12 = antivirusSeparateSettings.iotPrevention;
        }
        return antivirusSeparateSettings.copy(z10, z11, z12);
    }

    public final boolean component1() {
        return this.webProtection;
    }

    public final boolean component2() {
        return this.intrusionPrevention;
    }

    public final boolean component3() {
        return this.iotPrevention;
    }

    @NotNull
    public final AntivirusSeparateSettings copy(boolean z10, boolean z11, boolean z12) {
        return new AntivirusSeparateSettings(z10, z11, z12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntivirusSeparateSettings)) {
            return false;
        }
        AntivirusSeparateSettings antivirusSeparateSettings = (AntivirusSeparateSettings) obj;
        return this.webProtection == antivirusSeparateSettings.webProtection && this.intrusionPrevention == antivirusSeparateSettings.intrusionPrevention && this.iotPrevention == antivirusSeparateSettings.iotPrevention;
    }

    public final boolean getIntrusionPrevention() {
        return this.intrusionPrevention;
    }

    public final boolean getIotPrevention() {
        return this.iotPrevention;
    }

    public final boolean getWebProtection() {
        return this.webProtection;
    }

    public int hashCode() {
        boolean z10 = this.webProtection;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.intrusionPrevention;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.iotPrevention;
        if (!z13) {
            z11 = z13;
        }
        return i11 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "AntivirusSeparateSettings(webProtection=" + this.webProtection + ", intrusionPrevention=" + this.intrusionPrevention + ", iotPrevention=" + this.iotPrevention + ')';
    }
}
