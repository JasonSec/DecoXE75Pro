package com.tplink.apps.data.security.homeshield.model;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;", "", "state", "", "modulesStatus", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusModel;", "(ILcom/tplink/apps/data/security/homeshield/model/AntivirusModel;)V", "getModulesStatus", "()Lcom/tplink/apps/data/security/homeshield/model/AntivirusModel;", "getState", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class AntivirusDetail {
    @Nullable
    private final AntivirusModel modulesStatus;
    private final int state;

    @JvmOverloads
    public AntivirusDetail() {
        this(0, (AntivirusModel) null, 3, (u) null);
    }

    @JvmOverloads
    public AntivirusDetail(int i10) {
        this(i10, (AntivirusModel) null, 2, (u) null);
    }

    @JvmOverloads
    public AntivirusDetail(int i10, @Nullable AntivirusModel antivirusModel) {
        this.state = i10;
        this.modulesStatus = antivirusModel;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AntivirusDetail(int i10, AntivirusModel antivirusModel, int i11, u uVar) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : antivirusModel);
    }

    public static /* synthetic */ AntivirusDetail copy$default(AntivirusDetail antivirusDetail, int i10, AntivirusModel antivirusModel, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = antivirusDetail.state;
        }
        if ((i11 & 2) != 0) {
            antivirusModel = antivirusDetail.modulesStatus;
        }
        return antivirusDetail.copy(i10, antivirusModel);
    }

    public final int component1() {
        return this.state;
    }

    @Nullable
    public final AntivirusModel component2() {
        return this.modulesStatus;
    }

    @NotNull
    public final AntivirusDetail copy(int i10, @Nullable AntivirusModel antivirusModel) {
        return new AntivirusDetail(i10, antivirusModel);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntivirusDetail)) {
            return false;
        }
        AntivirusDetail antivirusDetail = (AntivirusDetail) obj;
        return this.state == antivirusDetail.state && f0.g(this.modulesStatus, antivirusDetail.modulesStatus);
    }

    @Nullable
    public final AntivirusModel getModulesStatus() {
        return this.modulesStatus;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.state) * 31;
        AntivirusModel antivirusModel = this.modulesStatus;
        return hashCode + (antivirusModel == null ? 0 : antivirusModel.hashCode());
    }

    @NotNull
    public String toString() {
        return "AntivirusDetail(state=" + this.state + ", modulesStatus=" + this.modulesStatus + ')';
    }
}
