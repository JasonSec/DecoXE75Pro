package com.tplink.apps.data.report.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/data/report/model/ParentControlReportBean;", "Ljava/io/Serializable;", "ranking", "Lcom/tplink/apps/data/report/model/FamilyCareRankingBean;", "profileList", "", "Lcom/tplink/apps/data/report/model/FamilyCareProfileBean;", "(Lcom/tplink/apps/data/report/model/FamilyCareRankingBean;Ljava/util/List;)V", "getProfileList", "()Ljava/util/List;", "setProfileList", "(Ljava/util/List;)V", "getRanking", "()Lcom/tplink/apps/data/report/model/FamilyCareRankingBean;", "setRanking", "(Lcom/tplink/apps/data/report/model/FamilyCareRankingBean;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ParentControlReportBean implements Serializable {
    @NotNull
    private List<FamilyCareProfileBean> profileList;
    @Nullable
    private FamilyCareRankingBean ranking;

    @JvmOverloads
    public ParentControlReportBean() {
        this((FamilyCareRankingBean) null, (List) null, 3, (u) null);
    }

    @JvmOverloads
    public ParentControlReportBean(@Nullable FamilyCareRankingBean familyCareRankingBean) {
        this(familyCareRankingBean, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public ParentControlReportBean(@Nullable FamilyCareRankingBean familyCareRankingBean, @NotNull List<FamilyCareProfileBean> list) {
        f0.p(list, "profileList");
        this.ranking = familyCareRankingBean;
        this.profileList = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ParentControlReportBean(FamilyCareRankingBean familyCareRankingBean, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : familyCareRankingBean, (i10 & 2) != 0 ? CollectionsKt__CollectionsKt.F() : list);
    }

    public static /* synthetic */ ParentControlReportBean copy$default(ParentControlReportBean parentControlReportBean, FamilyCareRankingBean familyCareRankingBean, List<FamilyCareProfileBean> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            familyCareRankingBean = parentControlReportBean.ranking;
        }
        if ((i10 & 2) != 0) {
            list = parentControlReportBean.profileList;
        }
        return parentControlReportBean.copy(familyCareRankingBean, list);
    }

    @Nullable
    public final FamilyCareRankingBean component1() {
        return this.ranking;
    }

    @NotNull
    public final List<FamilyCareProfileBean> component2() {
        return this.profileList;
    }

    @NotNull
    public final ParentControlReportBean copy(@Nullable FamilyCareRankingBean familyCareRankingBean, @NotNull List<FamilyCareProfileBean> list) {
        f0.p(list, "profileList");
        return new ParentControlReportBean(familyCareRankingBean, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParentControlReportBean)) {
            return false;
        }
        ParentControlReportBean parentControlReportBean = (ParentControlReportBean) obj;
        return f0.g(this.ranking, parentControlReportBean.ranking) && f0.g(this.profileList, parentControlReportBean.profileList);
    }

    @NotNull
    public final List<FamilyCareProfileBean> getProfileList() {
        return this.profileList;
    }

    @Nullable
    public final FamilyCareRankingBean getRanking() {
        return this.ranking;
    }

    public int hashCode() {
        FamilyCareRankingBean familyCareRankingBean = this.ranking;
        return ((familyCareRankingBean == null ? 0 : familyCareRankingBean.hashCode()) * 31) + this.profileList.hashCode();
    }

    public final void setProfileList(@NotNull List<FamilyCareProfileBean> list) {
        f0.p(list, "<set-?>");
        this.profileList = list;
    }

    public final void setRanking(@Nullable FamilyCareRankingBean familyCareRankingBean) {
        this.ranking = familyCareRankingBean;
    }

    @NotNull
    public String toString() {
        return "ParentControlReportBean(ranking=" + this.ranking + ", profileList=" + this.profileList + ')';
    }
}
