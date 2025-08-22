package com.tplink.tpm5.component.smart.client.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterCompleteBean;", "", "typeName", "", "vendor", "vendorId", "", "productId", "mac", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getMac", "()Ljava/lang/String;", "getProductId", "()I", "getTypeName", "getVendor", "getVendorId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MatterCompleteBean {
    @SerializedName("mac")
    @NotNull
    private final String mac;
    @SerializedName("product_id")
    private final int productId;
    @SerializedName("type_name")
    @NotNull
    private final String typeName;
    @SerializedName("vendor")
    @NotNull
    private final String vendor;
    @SerializedName("vendor_id")
    private final int vendorId;

    public MatterCompleteBean(@NotNull String str, @NotNull String str2, int i10, int i11, @NotNull String str3) {
        f0.p(str, "typeName");
        f0.p(str2, "vendor");
        f0.p(str3, "mac");
        this.typeName = str;
        this.vendor = str2;
        this.vendorId = i10;
        this.productId = i11;
        this.mac = str3;
    }

    public static /* synthetic */ MatterCompleteBean copy$default(MatterCompleteBean matterCompleteBean, String str, String str2, int i10, int i11, String str3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = matterCompleteBean.typeName;
        }
        if ((i12 & 2) != 0) {
            str2 = matterCompleteBean.vendor;
        }
        String str4 = str2;
        if ((i12 & 4) != 0) {
            i10 = matterCompleteBean.vendorId;
        }
        int i13 = i10;
        if ((i12 & 8) != 0) {
            i11 = matterCompleteBean.productId;
        }
        int i14 = i11;
        if ((i12 & 16) != 0) {
            str3 = matterCompleteBean.mac;
        }
        return matterCompleteBean.copy(str, str4, i13, i14, str3);
    }

    @NotNull
    public final String component1() {
        return this.typeName;
    }

    @NotNull
    public final String component2() {
        return this.vendor;
    }

    public final int component3() {
        return this.vendorId;
    }

    public final int component4() {
        return this.productId;
    }

    @NotNull
    public final String component5() {
        return this.mac;
    }

    @NotNull
    public final MatterCompleteBean copy(@NotNull String str, @NotNull String str2, int i10, int i11, @NotNull String str3) {
        f0.p(str, "typeName");
        f0.p(str2, "vendor");
        f0.p(str3, "mac");
        return new MatterCompleteBean(str, str2, i10, i11, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatterCompleteBean)) {
            return false;
        }
        MatterCompleteBean matterCompleteBean = (MatterCompleteBean) obj;
        return f0.g(this.typeName, matterCompleteBean.typeName) && f0.g(this.vendor, matterCompleteBean.vendor) && this.vendorId == matterCompleteBean.vendorId && this.productId == matterCompleteBean.productId && f0.g(this.mac, matterCompleteBean.mac);
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    public final int getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getTypeName() {
        return this.typeName;
    }

    @NotNull
    public final String getVendor() {
        return this.vendor;
    }

    public final int getVendorId() {
        return this.vendorId;
    }

    public int hashCode() {
        return (((((((this.typeName.hashCode() * 31) + this.vendor.hashCode()) * 31) + Integer.hashCode(this.vendorId)) * 31) + Integer.hashCode(this.productId)) * 31) + this.mac.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatterCompleteBean(typeName=" + this.typeName + ", vendor=" + this.vendor + ", vendorId=" + this.vendorId + ", productId=" + this.productId + ", mac=" + this.mac + ')';
    }
}
