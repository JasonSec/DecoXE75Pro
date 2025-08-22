package com.tplink.apps.data.report.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/tplink/apps/data/report/model/AntivirusReportBean;", "Ljava/io/Serializable;", "defense", "Lcom/tplink/apps/data/report/model/AntivirusDefenseBean;", "scan", "Lcom/tplink/apps/data/report/model/AntivirusScanBean;", "client", "Lcom/tplink/apps/data/report/model/AntivirusClientBean;", "(Lcom/tplink/apps/data/report/model/AntivirusDefenseBean;Lcom/tplink/apps/data/report/model/AntivirusScanBean;Lcom/tplink/apps/data/report/model/AntivirusClientBean;)V", "getClient", "()Lcom/tplink/apps/data/report/model/AntivirusClientBean;", "setClient", "(Lcom/tplink/apps/data/report/model/AntivirusClientBean;)V", "getDefense", "()Lcom/tplink/apps/data/report/model/AntivirusDefenseBean;", "setDefense", "(Lcom/tplink/apps/data/report/model/AntivirusDefenseBean;)V", "getScan", "()Lcom/tplink/apps/data/report/model/AntivirusScanBean;", "setScan", "(Lcom/tplink/apps/data/report/model/AntivirusScanBean;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AntivirusReportBean implements Serializable {
    @Nullable
    private AntivirusClientBean client;
    @Nullable
    private AntivirusDefenseBean defense;
    @Nullable
    private AntivirusScanBean scan;

    @JvmOverloads
    public AntivirusReportBean() {
        this((AntivirusDefenseBean) null, (AntivirusScanBean) null, (AntivirusClientBean) null, 7, (u) null);
    }

    @JvmOverloads
    public AntivirusReportBean(@Nullable AntivirusDefenseBean antivirusDefenseBean) {
        this(antivirusDefenseBean, (AntivirusScanBean) null, (AntivirusClientBean) null, 6, (u) null);
    }

    @JvmOverloads
    public AntivirusReportBean(@Nullable AntivirusDefenseBean antivirusDefenseBean, @Nullable AntivirusScanBean antivirusScanBean) {
        this(antivirusDefenseBean, antivirusScanBean, (AntivirusClientBean) null, 4, (u) null);
    }

    @JvmOverloads
    public AntivirusReportBean(@Nullable AntivirusDefenseBean antivirusDefenseBean, @Nullable AntivirusScanBean antivirusScanBean, @Nullable AntivirusClientBean antivirusClientBean) {
        this.defense = antivirusDefenseBean;
        this.scan = antivirusScanBean;
        this.client = antivirusClientBean;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AntivirusReportBean(AntivirusDefenseBean antivirusDefenseBean, AntivirusScanBean antivirusScanBean, AntivirusClientBean antivirusClientBean, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : antivirusDefenseBean, (i10 & 2) != 0 ? null : antivirusScanBean, (i10 & 4) != 0 ? null : antivirusClientBean);
    }

    public static /* synthetic */ AntivirusReportBean copy$default(AntivirusReportBean antivirusReportBean, AntivirusDefenseBean antivirusDefenseBean, AntivirusScanBean antivirusScanBean, AntivirusClientBean antivirusClientBean, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            antivirusDefenseBean = antivirusReportBean.defense;
        }
        if ((i10 & 2) != 0) {
            antivirusScanBean = antivirusReportBean.scan;
        }
        if ((i10 & 4) != 0) {
            antivirusClientBean = antivirusReportBean.client;
        }
        return antivirusReportBean.copy(antivirusDefenseBean, antivirusScanBean, antivirusClientBean);
    }

    @Nullable
    public final AntivirusDefenseBean component1() {
        return this.defense;
    }

    @Nullable
    public final AntivirusScanBean component2() {
        return this.scan;
    }

    @Nullable
    public final AntivirusClientBean component3() {
        return this.client;
    }

    @NotNull
    public final AntivirusReportBean copy(@Nullable AntivirusDefenseBean antivirusDefenseBean, @Nullable AntivirusScanBean antivirusScanBean, @Nullable AntivirusClientBean antivirusClientBean) {
        return new AntivirusReportBean(antivirusDefenseBean, antivirusScanBean, antivirusClientBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntivirusReportBean)) {
            return false;
        }
        AntivirusReportBean antivirusReportBean = (AntivirusReportBean) obj;
        return f0.g(this.defense, antivirusReportBean.defense) && f0.g(this.scan, antivirusReportBean.scan) && f0.g(this.client, antivirusReportBean.client);
    }

    @Nullable
    public final AntivirusClientBean getClient() {
        return this.client;
    }

    @Nullable
    public final AntivirusDefenseBean getDefense() {
        return this.defense;
    }

    @Nullable
    public final AntivirusScanBean getScan() {
        return this.scan;
    }

    public int hashCode() {
        AntivirusDefenseBean antivirusDefenseBean = this.defense;
        int i10 = 0;
        int hashCode = (antivirusDefenseBean == null ? 0 : antivirusDefenseBean.hashCode()) * 31;
        AntivirusScanBean antivirusScanBean = this.scan;
        int hashCode2 = (hashCode + (antivirusScanBean == null ? 0 : antivirusScanBean.hashCode())) * 31;
        AntivirusClientBean antivirusClientBean = this.client;
        if (antivirusClientBean != null) {
            i10 = antivirusClientBean.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setClient(@Nullable AntivirusClientBean antivirusClientBean) {
        this.client = antivirusClientBean;
    }

    public final void setDefense(@Nullable AntivirusDefenseBean antivirusDefenseBean) {
        this.defense = antivirusDefenseBean;
    }

    public final void setScan(@Nullable AntivirusScanBean antivirusScanBean) {
        this.scan = antivirusScanBean;
    }

    @NotNull
    public String toString() {
        return "AntivirusReportBean(defense=" + this.defense + ", scan=" + this.scan + ", client=" + this.client + ')';
    }
}
