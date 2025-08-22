package com.tplink.apps.network.cloud.basic.repo.device.bo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B)\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0011\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0000H\u0002J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ0\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/NegotiationComponentBean;", "Ljava/io/Serializable;", "", "componentId", "", "verCode", "", "lock", "(Ljava/lang/String;ILjava/lang/Integer;)V", "getComponentId", "()Ljava/lang/String;", "getLock", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVerCode", "()I", "compareTo", "other", "component1", "component2", "component3", "copy", "(Ljava/lang/String;ILjava/lang/Integer;)Lcom/tplink/apps/network/cloud/basic/repo/device/bo/NegotiationComponentBean;", "equals", "", "", "hashCode", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class NegotiationComponentBean implements Serializable, Comparable<NegotiationComponentBean> {
    @SerializedName(alternate = {"component"}, value = "id")
    @Nullable
    private final String componentId;
    @SerializedName("lock")
    @Nullable
    private final Integer lock;
    @SerializedName("ver_code")
    private final int verCode;

    @JvmOverloads
    public NegotiationComponentBean() {
        this((String) null, 0, (Integer) null, 7, (u) null);
    }

    @JvmOverloads
    public NegotiationComponentBean(@Nullable String str) {
        this(str, 0, (Integer) null, 6, (u) null);
    }

    @JvmOverloads
    public NegotiationComponentBean(@Nullable String str, int i10) {
        this(str, i10, (Integer) null, 4, (u) null);
    }

    @JvmOverloads
    public NegotiationComponentBean(@Nullable String str, int i10, @Nullable Integer num) {
        this.componentId = str;
        this.verCode = i10;
        this.lock = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NegotiationComponentBean(String str, int i10, Integer num, int i11, u uVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? null : num);
    }

    public static /* synthetic */ NegotiationComponentBean copy$default(NegotiationComponentBean negotiationComponentBean, String str, int i10, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = negotiationComponentBean.componentId;
        }
        if ((i11 & 2) != 0) {
            i10 = negotiationComponentBean.verCode;
        }
        if ((i11 & 4) != 0) {
            num = negotiationComponentBean.lock;
        }
        return negotiationComponentBean.copy(str, i10, num);
    }

    public int compareTo(@NotNull NegotiationComponentBean negotiationComponentBean) {
        f0.p(negotiationComponentBean, "other");
        return this.verCode - negotiationComponentBean.verCode;
    }

    @Nullable
    public final String component1() {
        return this.componentId;
    }

    public final int component2() {
        return this.verCode;
    }

    @Nullable
    public final Integer component3() {
        return this.lock;
    }

    @NotNull
    public final NegotiationComponentBean copy(@Nullable String str, int i10, @Nullable Integer num) {
        return new NegotiationComponentBean(str, i10, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NegotiationComponentBean)) {
            return false;
        }
        NegotiationComponentBean negotiationComponentBean = (NegotiationComponentBean) obj;
        return f0.g(this.componentId, negotiationComponentBean.componentId) && this.verCode == negotiationComponentBean.verCode && f0.g(this.lock, negotiationComponentBean.lock);
    }

    @Nullable
    public final String getComponentId() {
        return this.componentId;
    }

    @Nullable
    public final Integer getLock() {
        return this.lock;
    }

    public final int getVerCode() {
        return this.verCode;
    }

    public int hashCode() {
        String str = this.componentId;
        int i10 = 0;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.verCode)) * 31;
        Integer num = this.lock;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "NegotiationComponentBean(componentId=" + this.componentId + ", verCode=" + this.verCode + ", lock=" + this.lock + ')';
    }
}
