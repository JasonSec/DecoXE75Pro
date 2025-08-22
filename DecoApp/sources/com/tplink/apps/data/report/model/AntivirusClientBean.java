package com.tplink.apps.data.report.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/data/report/model/AntivirusClientBean;", "Ljava/io/Serializable;", "newConnectList", "", "Lcom/tplink/apps/data/report/model/NewConnectClient;", "typeList", "Lcom/tplink/apps/data/report/model/Type;", "dailyConnectCountList", "", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDailyConnectCountList", "()Ljava/util/List;", "setDailyConnectCountList", "(Ljava/util/List;)V", "getNewConnectList", "setNewConnectList", "getTypeList", "setTypeList", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AntivirusClientBean implements Serializable {
    @Nullable
    private List<Integer> dailyConnectCountList;
    @Nullable
    private List<NewConnectClient> newConnectList;
    @Nullable
    private List<Type> typeList;

    @JvmOverloads
    public AntivirusClientBean() {
        this((List) null, (List) null, (List) null, 7, (u) null);
    }

    @JvmOverloads
    public AntivirusClientBean(@Nullable List<NewConnectClient> list) {
        this(list, (List) null, (List) null, 6, (u) null);
    }

    @JvmOverloads
    public AntivirusClientBean(@Nullable List<NewConnectClient> list, @Nullable List<Type> list2) {
        this(list, list2, (List) null, 4, (u) null);
    }

    @JvmOverloads
    public AntivirusClientBean(@Nullable List<NewConnectClient> list, @Nullable List<Type> list2, @Nullable List<Integer> list3) {
        this.newConnectList = list;
        this.typeList = list2;
        this.dailyConnectCountList = list3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AntivirusClientBean(List list, List list2, List list3, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : list3);
    }

    public static /* synthetic */ AntivirusClientBean copy$default(AntivirusClientBean antivirusClientBean, List<NewConnectClient> list, List<Type> list2, List<Integer> list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = antivirusClientBean.newConnectList;
        }
        if ((i10 & 2) != 0) {
            list2 = antivirusClientBean.typeList;
        }
        if ((i10 & 4) != 0) {
            list3 = antivirusClientBean.dailyConnectCountList;
        }
        return antivirusClientBean.copy(list, list2, list3);
    }

    @Nullable
    public final List<NewConnectClient> component1() {
        return this.newConnectList;
    }

    @Nullable
    public final List<Type> component2() {
        return this.typeList;
    }

    @Nullable
    public final List<Integer> component3() {
        return this.dailyConnectCountList;
    }

    @NotNull
    public final AntivirusClientBean copy(@Nullable List<NewConnectClient> list, @Nullable List<Type> list2, @Nullable List<Integer> list3) {
        return new AntivirusClientBean(list, list2, list3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntivirusClientBean)) {
            return false;
        }
        AntivirusClientBean antivirusClientBean = (AntivirusClientBean) obj;
        return f0.g(this.newConnectList, antivirusClientBean.newConnectList) && f0.g(this.typeList, antivirusClientBean.typeList) && f0.g(this.dailyConnectCountList, antivirusClientBean.dailyConnectCountList);
    }

    @Nullable
    public final List<Integer> getDailyConnectCountList() {
        return this.dailyConnectCountList;
    }

    @Nullable
    public final List<NewConnectClient> getNewConnectList() {
        return this.newConnectList;
    }

    @Nullable
    public final List<Type> getTypeList() {
        return this.typeList;
    }

    public int hashCode() {
        List<NewConnectClient> list = this.newConnectList;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Type> list2 = this.typeList;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.dailyConnectCountList;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setDailyConnectCountList(@Nullable List<Integer> list) {
        this.dailyConnectCountList = list;
    }

    public final void setNewConnectList(@Nullable List<NewConnectClient> list) {
        this.newConnectList = list;
    }

    public final void setTypeList(@Nullable List<Type> list) {
        this.typeList = list;
    }

    @NotNull
    public String toString() {
        return "AntivirusClientBean(newConnectList=" + this.newConnectList + ", typeList=" + this.typeList + ", dailyConnectCountList=" + this.dailyConnectCountList + ')';
    }
}
