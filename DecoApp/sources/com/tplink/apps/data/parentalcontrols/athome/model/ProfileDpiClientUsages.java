package com.tplink.apps.data.parentalcontrols.athome.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientUsages;", "Ljava/io/Serializable;", "clientsUsageList", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientElapsedTime;", "(Ljava/util/List;)V", "getClientsUsageList", "()Ljava/util/List;", "setClientsUsageList", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileDpiClientUsages implements Serializable {
    @Nullable
    private List<ProfileDpiClientElapsedTime> clientsUsageList;

    @JvmOverloads
    public ProfileDpiClientUsages() {
        this((List) null, 1, (u) null);
    }

    @JvmOverloads
    public ProfileDpiClientUsages(@Nullable List<ProfileDpiClientElapsedTime> list) {
        this.clientsUsageList = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProfileDpiClientUsages(List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list);
    }

    public static /* synthetic */ ProfileDpiClientUsages copy$default(ProfileDpiClientUsages profileDpiClientUsages, List<ProfileDpiClientElapsedTime> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = profileDpiClientUsages.clientsUsageList;
        }
        return profileDpiClientUsages.copy(list);
    }

    @Nullable
    public final List<ProfileDpiClientElapsedTime> component1() {
        return this.clientsUsageList;
    }

    @NotNull
    public final ProfileDpiClientUsages copy(@Nullable List<ProfileDpiClientElapsedTime> list) {
        return new ProfileDpiClientUsages(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProfileDpiClientUsages) && f0.g(this.clientsUsageList, ((ProfileDpiClientUsages) obj).clientsUsageList);
    }

    @Nullable
    public final List<ProfileDpiClientElapsedTime> getClientsUsageList() {
        return this.clientsUsageList;
    }

    public int hashCode() {
        List<ProfileDpiClientElapsedTime> list = this.clientsUsageList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setClientsUsageList(@Nullable List<ProfileDpiClientElapsedTime> list) {
        this.clientsUsageList = list;
    }

    @NotNull
    public String toString() {
        return "ProfileDpiClientUsages(clientsUsageList=" + this.clientsUsageList + ')';
    }
}
