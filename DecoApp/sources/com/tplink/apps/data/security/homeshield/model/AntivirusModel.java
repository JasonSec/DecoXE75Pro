package com.tplink.apps.data.security.homeshield.model;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\u0006\u0010\u0015\u001a\u00020\u0010J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/AntivirusModel;", "", "webProtection", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusModelDetail;", "intrusionPrevention", "iotPrevention", "(Lcom/tplink/apps/data/security/homeshield/model/AntivirusModelDetail;Lcom/tplink/apps/data/security/homeshield/model/AntivirusModelDetail;Lcom/tplink/apps/data/security/homeshield/model/AntivirusModelDetail;)V", "getIntrusionPrevention", "()Lcom/tplink/apps/data/security/homeshield/model/AntivirusModelDetail;", "getIotPrevention", "getWebProtection", "component1", "component2", "component3", "copy", "equals", "", "other", "getTotalLastWeek", "", "hashCode", "isAllProtectionOff", "toString", "", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class AntivirusModel {
    @Nullable
    private final AntivirusModelDetail intrusionPrevention;
    @Nullable
    private final AntivirusModelDetail iotPrevention;
    @Nullable
    private final AntivirusModelDetail webProtection;

    @JvmOverloads
    public AntivirusModel() {
        this((AntivirusModelDetail) null, (AntivirusModelDetail) null, (AntivirusModelDetail) null, 7, (u) null);
    }

    @JvmOverloads
    public AntivirusModel(@Nullable AntivirusModelDetail antivirusModelDetail) {
        this(antivirusModelDetail, (AntivirusModelDetail) null, (AntivirusModelDetail) null, 6, (u) null);
    }

    @JvmOverloads
    public AntivirusModel(@Nullable AntivirusModelDetail antivirusModelDetail, @Nullable AntivirusModelDetail antivirusModelDetail2) {
        this(antivirusModelDetail, antivirusModelDetail2, (AntivirusModelDetail) null, 4, (u) null);
    }

    @JvmOverloads
    public AntivirusModel(@Nullable AntivirusModelDetail antivirusModelDetail, @Nullable AntivirusModelDetail antivirusModelDetail2, @Nullable AntivirusModelDetail antivirusModelDetail3) {
        this.webProtection = antivirusModelDetail;
        this.intrusionPrevention = antivirusModelDetail2;
        this.iotPrevention = antivirusModelDetail3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AntivirusModel(AntivirusModelDetail antivirusModelDetail, AntivirusModelDetail antivirusModelDetail2, AntivirusModelDetail antivirusModelDetail3, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : antivirusModelDetail, (i10 & 2) != 0 ? null : antivirusModelDetail2, (i10 & 4) != 0 ? null : antivirusModelDetail3);
    }

    public static /* synthetic */ AntivirusModel copy$default(AntivirusModel antivirusModel, AntivirusModelDetail antivirusModelDetail, AntivirusModelDetail antivirusModelDetail2, AntivirusModelDetail antivirusModelDetail3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            antivirusModelDetail = antivirusModel.webProtection;
        }
        if ((i10 & 2) != 0) {
            antivirusModelDetail2 = antivirusModel.intrusionPrevention;
        }
        if ((i10 & 4) != 0) {
            antivirusModelDetail3 = antivirusModel.iotPrevention;
        }
        return antivirusModel.copy(antivirusModelDetail, antivirusModelDetail2, antivirusModelDetail3);
    }

    @Nullable
    public final AntivirusModelDetail component1() {
        return this.webProtection;
    }

    @Nullable
    public final AntivirusModelDetail component2() {
        return this.intrusionPrevention;
    }

    @Nullable
    public final AntivirusModelDetail component3() {
        return this.iotPrevention;
    }

    @NotNull
    public final AntivirusModel copy(@Nullable AntivirusModelDetail antivirusModelDetail, @Nullable AntivirusModelDetail antivirusModelDetail2, @Nullable AntivirusModelDetail antivirusModelDetail3) {
        return new AntivirusModel(antivirusModelDetail, antivirusModelDetail2, antivirusModelDetail3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntivirusModel)) {
            return false;
        }
        AntivirusModel antivirusModel = (AntivirusModel) obj;
        return f0.g(this.webProtection, antivirusModel.webProtection) && f0.g(this.intrusionPrevention, antivirusModel.intrusionPrevention) && f0.g(this.iotPrevention, antivirusModel.iotPrevention);
    }

    @Nullable
    public final AntivirusModelDetail getIntrusionPrevention() {
        return this.intrusionPrevention;
    }

    @Nullable
    public final AntivirusModelDetail getIotPrevention() {
        return this.iotPrevention;
    }

    public final int getTotalLastWeek() {
        AntivirusModelDetail antivirusModelDetail = this.webProtection;
        int i10 = 0;
        int countInRecent7days = antivirusModelDetail != null ? antivirusModelDetail.getCountInRecent7days() : 0;
        AntivirusModelDetail antivirusModelDetail2 = this.intrusionPrevention;
        int countInRecent7days2 = countInRecent7days + (antivirusModelDetail2 != null ? antivirusModelDetail2.getCountInRecent7days() : 0);
        AntivirusModelDetail antivirusModelDetail3 = this.iotPrevention;
        if (antivirusModelDetail3 != null) {
            i10 = antivirusModelDetail3.getCountInRecent7days();
        }
        return countInRecent7days2 + i10;
    }

    @Nullable
    public final AntivirusModelDetail getWebProtection() {
        return this.webProtection;
    }

    public int hashCode() {
        AntivirusModelDetail antivirusModelDetail = this.webProtection;
        int i10 = 0;
        int hashCode = (antivirusModelDetail == null ? 0 : antivirusModelDetail.hashCode()) * 31;
        AntivirusModelDetail antivirusModelDetail2 = this.intrusionPrevention;
        int hashCode2 = (hashCode + (antivirusModelDetail2 == null ? 0 : antivirusModelDetail2.hashCode())) * 31;
        AntivirusModelDetail antivirusModelDetail3 = this.iotPrevention;
        if (antivirusModelDetail3 != null) {
            i10 = antivirusModelDetail3.hashCode();
        }
        return hashCode2 + i10;
    }

    public final boolean isAllProtectionOff() {
        AntivirusModelDetail antivirusModelDetail = this.webProtection;
        if (!(antivirusModelDetail != null ? antivirusModelDetail.getEnabled() : true)) {
            AntivirusModelDetail antivirusModelDetail2 = this.intrusionPrevention;
            if (!(antivirusModelDetail2 != null ? antivirusModelDetail2.getEnabled() : true)) {
                AntivirusModelDetail antivirusModelDetail3 = this.iotPrevention;
                if (!(antivirusModelDetail3 != null ? antivirusModelDetail3.getEnabled() : true)) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    public String toString() {
        return "AntivirusModel(webProtection=" + this.webProtection + ", intrusionPrevention=" + this.intrusionPrevention + ", iotPrevention=" + this.iotPrevention + ')';
    }
}
