package com.tplink.apps.data.report.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/report/model/FlowBean;", "Ljava/io/Serializable;", "profileId", "", "profileName", "flow", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getFlow", "()I", "getProfileId", "()Ljava/lang/String;", "setProfileId", "(Ljava/lang/String;)V", "getProfileName", "setProfileName", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FlowBean implements Serializable {
    private final int flow;
    @Nullable
    private String profileId;
    @Nullable
    private String profileName;

    @JvmOverloads
    public FlowBean() {
        this((String) null, (String) null, 0, 7, (u) null);
    }

    @JvmOverloads
    public FlowBean(@Nullable String str) {
        this(str, (String) null, 0, 6, (u) null);
    }

    @JvmOverloads
    public FlowBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, 0, 4, (u) null);
    }

    @JvmOverloads
    public FlowBean(@Nullable String str, @Nullable String str2, int i10) {
        this.profileId = str;
        this.profileName = str2;
        this.flow = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FlowBean(String str, String str2, int i10, int i11, u uVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ FlowBean copy$default(FlowBean flowBean, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = flowBean.profileId;
        }
        if ((i11 & 2) != 0) {
            str2 = flowBean.profileName;
        }
        if ((i11 & 4) != 0) {
            i10 = flowBean.flow;
        }
        return flowBean.copy(str, str2, i10);
    }

    @Nullable
    public final String component1() {
        return this.profileId;
    }

    @Nullable
    public final String component2() {
        return this.profileName;
    }

    public final int component3() {
        return this.flow;
    }

    @NotNull
    public final FlowBean copy(@Nullable String str, @Nullable String str2, int i10) {
        return new FlowBean(str, str2, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlowBean)) {
            return false;
        }
        FlowBean flowBean = (FlowBean) obj;
        return f0.g(this.profileId, flowBean.profileId) && f0.g(this.profileName, flowBean.profileName) && this.flow == flowBean.flow;
    }

    public final int getFlow() {
        return this.flow;
    }

    @Nullable
    public final String getProfileId() {
        return this.profileId;
    }

    @Nullable
    public final String getProfileName() {
        return this.profileName;
    }

    public int hashCode() {
        String str = this.profileId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.profileName;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((hashCode + i10) * 31) + Integer.hashCode(this.flow);
    }

    public final void setProfileId(@Nullable String str) {
        this.profileId = str;
    }

    public final void setProfileName(@Nullable String str) {
        this.profileName = str;
    }

    @NotNull
    public String toString() {
        return "FlowBean(profileId=" + this.profileId + ", profileName=" + this.profileName + ", flow=" + this.flow + ')';
    }
}
