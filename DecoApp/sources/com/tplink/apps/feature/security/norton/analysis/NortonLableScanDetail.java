package com.tplink.apps.feature.security.norton.analysis;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/security/norton/analysis/NortonLableScanDetail;", "", "totalRisk", "", "passwordStrength", "", "", "encryption", "hasTPIDBindRisk", "", "has2FARisk", "(ILjava/util/List;Ljava/util/List;ZZ)V", "getEncryption", "()Ljava/util/List;", "getHas2FARisk", "()Z", "getHasTPIDBindRisk", "getPasswordStrength", "getTotalRisk", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "norton_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NortonLableScanDetail {
    @Nullable
    private final List<String> encryption;
    private final boolean has2FARisk;
    private final boolean hasTPIDBindRisk;
    @Nullable
    private final List<String> passwordStrength;
    private final int totalRisk;

    public NortonLableScanDetail(int i10, @Nullable List<String> list, @Nullable List<String> list2, boolean z10, boolean z11) {
        this.totalRisk = i10;
        this.passwordStrength = list;
        this.encryption = list2;
        this.hasTPIDBindRisk = z10;
        this.has2FARisk = z11;
    }

    public static /* synthetic */ NortonLableScanDetail copy$default(NortonLableScanDetail nortonLableScanDetail, int i10, List<String> list, List<String> list2, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = nortonLableScanDetail.totalRisk;
        }
        if ((i11 & 2) != 0) {
            list = nortonLableScanDetail.passwordStrength;
        }
        List<String> list3 = list;
        if ((i11 & 4) != 0) {
            list2 = nortonLableScanDetail.encryption;
        }
        List<String> list4 = list2;
        if ((i11 & 8) != 0) {
            z10 = nortonLableScanDetail.hasTPIDBindRisk;
        }
        boolean z12 = z10;
        if ((i11 & 16) != 0) {
            z11 = nortonLableScanDetail.has2FARisk;
        }
        return nortonLableScanDetail.copy(i10, list3, list4, z12, z11);
    }

    public final int component1() {
        return this.totalRisk;
    }

    @Nullable
    public final List<String> component2() {
        return this.passwordStrength;
    }

    @Nullable
    public final List<String> component3() {
        return this.encryption;
    }

    public final boolean component4() {
        return this.hasTPIDBindRisk;
    }

    public final boolean component5() {
        return this.has2FARisk;
    }

    @NotNull
    public final NortonLableScanDetail copy(int i10, @Nullable List<String> list, @Nullable List<String> list2, boolean z10, boolean z11) {
        return new NortonLableScanDetail(i10, list, list2, z10, z11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NortonLableScanDetail)) {
            return false;
        }
        NortonLableScanDetail nortonLableScanDetail = (NortonLableScanDetail) obj;
        return this.totalRisk == nortonLableScanDetail.totalRisk && f0.g(this.passwordStrength, nortonLableScanDetail.passwordStrength) && f0.g(this.encryption, nortonLableScanDetail.encryption) && this.hasTPIDBindRisk == nortonLableScanDetail.hasTPIDBindRisk && this.has2FARisk == nortonLableScanDetail.has2FARisk;
    }

    @Nullable
    public final List<String> getEncryption() {
        return this.encryption;
    }

    public final boolean getHas2FARisk() {
        return this.has2FARisk;
    }

    public final boolean getHasTPIDBindRisk() {
        return this.hasTPIDBindRisk;
    }

    @Nullable
    public final List<String> getPasswordStrength() {
        return this.passwordStrength;
    }

    public final int getTotalRisk() {
        return this.totalRisk;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.totalRisk) * 31;
        List<String> list = this.passwordStrength;
        int i10 = 0;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.encryption;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        int i11 = (hashCode2 + i10) * 31;
        boolean z10 = this.hasTPIDBindRisk;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i12 = (i11 + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.has2FARisk;
        if (!z12) {
            z11 = z12;
        }
        return i12 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "NortonLableScanDetail(totalRisk=" + this.totalRisk + ", passwordStrength=" + this.passwordStrength + ", encryption=" + this.encryption + ", hasTPIDBindRisk=" + this.hasTPIDBindRisk + ", has2FARisk=" + this.has2FARisk + ')';
    }
}
