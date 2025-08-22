package com.tplink.apps.data.nat.ipmacbinding.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingListInfo;", "Ljava/io/Serializable;", "maxRules", "", "list", "", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;", "(Ljava/lang/Integer;Ljava/util/List;)V", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getMaxRules", "()Ljava/lang/Integer;", "setMaxRules", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingListInfo;", "equals", "", "other", "", "hashCode", "toString", "", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IpMacBindingListInfo implements Serializable {
    @Nullable
    private List<IpMacBindingItem> list;
    @Nullable
    private Integer maxRules;

    public IpMacBindingListInfo() {
        this((Integer) null, (List) null, 3, (u) null);
    }

    public IpMacBindingListInfo(@Nullable Integer num, @Nullable List<IpMacBindingItem> list2) {
        this.maxRules = num;
        this.list = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IpMacBindingListInfo(Integer num, List list2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : list2);
    }

    public static /* synthetic */ IpMacBindingListInfo copy$default(IpMacBindingListInfo ipMacBindingListInfo, Integer num, List<IpMacBindingItem> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = ipMacBindingListInfo.maxRules;
        }
        if ((i10 & 2) != 0) {
            list2 = ipMacBindingListInfo.list;
        }
        return ipMacBindingListInfo.copy(num, list2);
    }

    @Nullable
    public final Integer component1() {
        return this.maxRules;
    }

    @Nullable
    public final List<IpMacBindingItem> component2() {
        return this.list;
    }

    @NotNull
    public final IpMacBindingListInfo copy(@Nullable Integer num, @Nullable List<IpMacBindingItem> list2) {
        return new IpMacBindingListInfo(num, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IpMacBindingListInfo)) {
            return false;
        }
        IpMacBindingListInfo ipMacBindingListInfo = (IpMacBindingListInfo) obj;
        return f0.g(this.maxRules, ipMacBindingListInfo.maxRules) && f0.g(this.list, ipMacBindingListInfo.list);
    }

    @Nullable
    public final List<IpMacBindingItem> getList() {
        return this.list;
    }

    @Nullable
    public final Integer getMaxRules() {
        return this.maxRules;
    }

    public int hashCode() {
        Integer num = this.maxRules;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<IpMacBindingItem> list2 = this.list;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode + i10;
    }

    public final void setList(@Nullable List<IpMacBindingItem> list2) {
        this.list = list2;
    }

    public final void setMaxRules(@Nullable Integer num) {
        this.maxRules = num;
    }

    @NotNull
    public String toString() {
        return "IpMacBindingListInfo(maxRules=" + this.maxRules + ", list=" + this.list + ')';
    }
}
