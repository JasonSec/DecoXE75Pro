package com.tplink.apps.data.security.homeshield.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelist;", "Ljava/io/Serializable;", "webProtection", "", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelistClient;", "intrusionPrevention", "iotProtection", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getIntrusionPrevention", "()Ljava/util/List;", "getIotProtection", "getWebProtection", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AntivirusWhitelist implements Serializable {
    @Nullable
    private final List<AntivirusWhitelistClient> intrusionPrevention;
    @Nullable
    private final List<AntivirusWhitelistClient> iotProtection;
    @Nullable
    private final List<AntivirusWhitelistClient> webProtection;

    @JvmOverloads
    public AntivirusWhitelist() {
        this((List) null, (List) null, (List) null, 7, (u) null);
    }

    @JvmOverloads
    public AntivirusWhitelist(@Nullable List<AntivirusWhitelistClient> list) {
        this(list, (List) null, (List) null, 6, (u) null);
    }

    @JvmOverloads
    public AntivirusWhitelist(@Nullable List<AntivirusWhitelistClient> list, @Nullable List<AntivirusWhitelistClient> list2) {
        this(list, list2, (List) null, 4, (u) null);
    }

    @JvmOverloads
    public AntivirusWhitelist(@Nullable List<AntivirusWhitelistClient> list, @Nullable List<AntivirusWhitelistClient> list2, @Nullable List<AntivirusWhitelistClient> list3) {
        this.webProtection = list;
        this.intrusionPrevention = list2;
        this.iotProtection = list3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AntivirusWhitelist(List list, List list2, List list3, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : list3);
    }

    public static /* synthetic */ AntivirusWhitelist copy$default(AntivirusWhitelist antivirusWhitelist, List<AntivirusWhitelistClient> list, List<AntivirusWhitelistClient> list2, List<AntivirusWhitelistClient> list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = antivirusWhitelist.webProtection;
        }
        if ((i10 & 2) != 0) {
            list2 = antivirusWhitelist.intrusionPrevention;
        }
        if ((i10 & 4) != 0) {
            list3 = antivirusWhitelist.iotProtection;
        }
        return antivirusWhitelist.copy(list, list2, list3);
    }

    @Nullable
    public final List<AntivirusWhitelistClient> component1() {
        return this.webProtection;
    }

    @Nullable
    public final List<AntivirusWhitelistClient> component2() {
        return this.intrusionPrevention;
    }

    @Nullable
    public final List<AntivirusWhitelistClient> component3() {
        return this.iotProtection;
    }

    @NotNull
    public final AntivirusWhitelist copy(@Nullable List<AntivirusWhitelistClient> list, @Nullable List<AntivirusWhitelistClient> list2, @Nullable List<AntivirusWhitelistClient> list3) {
        return new AntivirusWhitelist(list, list2, list3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntivirusWhitelist)) {
            return false;
        }
        AntivirusWhitelist antivirusWhitelist = (AntivirusWhitelist) obj;
        return f0.g(this.webProtection, antivirusWhitelist.webProtection) && f0.g(this.intrusionPrevention, antivirusWhitelist.intrusionPrevention) && f0.g(this.iotProtection, antivirusWhitelist.iotProtection);
    }

    @Nullable
    public final List<AntivirusWhitelistClient> getIntrusionPrevention() {
        return this.intrusionPrevention;
    }

    @Nullable
    public final List<AntivirusWhitelistClient> getIotProtection() {
        return this.iotProtection;
    }

    @Nullable
    public final List<AntivirusWhitelistClient> getWebProtection() {
        return this.webProtection;
    }

    public int hashCode() {
        List<AntivirusWhitelistClient> list = this.webProtection;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<AntivirusWhitelistClient> list2 = this.intrusionPrevention;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AntivirusWhitelistClient> list3 = this.iotProtection;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "AntivirusWhitelist(webProtection=" + this.webProtection + ", intrusionPrevention=" + this.intrusionPrevention + ", iotProtection=" + this.iotProtection + ')';
    }
}
