package com.tplink.apps.data.tss.model;

import com.tplink.libtputility.tlv.annotation.TLVStructure;
import com.tplink.libtputility.tlv.annotation.TLVType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BU\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\tJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JY\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001R$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006\""}, d2 = {"Lcom/tplink/apps/data/tss/model/TssCapability;", "", "meshType", "", "", "modemType", "band", "keyType", "frequency", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBand", "()Ljava/util/List;", "setBand", "(Ljava/util/List;)V", "getFrequency", "setFrequency", "getKeyType", "setKeyType", "getMeshType", "setMeshType", "getModemType", "setModemType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "tss_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@TLVStructure
public final class TssCapability {
    @NotNull
    @TLVType(6)
    private List<String> band;
    @NotNull
    @TLVType(5)
    private List<String> frequency;
    @NotNull
    @TLVType(8)
    private List<String> keyType;
    @NotNull
    @TLVType(7)
    private List<String> meshType;
    @NotNull
    @TLVType(10)
    private List<String> modemType;

    public TssCapability() {
        this((List) null, (List) null, (List) null, (List) null, (List) null, 31, (u) null);
    }

    public TssCapability(@NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull List<String> list4, @NotNull List<String> list5) {
        f0.p(list, "meshType");
        f0.p(list2, "modemType");
        f0.p(list3, "band");
        f0.p(list4, "keyType");
        f0.p(list5, "frequency");
        this.meshType = list;
        this.modemType = list2;
        this.band = list3;
        this.keyType = list4;
        this.frequency = list5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TssCapability(java.util.List r4, java.util.List r5, java.util.List r6, java.util.List r7, java.util.List r8, int r9, kotlin.jvm.internal.u r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L_0x0009
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x0009:
            r10 = r9 & 2
            if (r10 == 0) goto L_0x0012
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L_0x0012:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L_0x001c
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x001c:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L_0x0026
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x0026:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L_0x0030
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L_0x0030:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.TssCapability.<init>(java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ TssCapability copy$default(TssCapability tssCapability, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = tssCapability.meshType;
        }
        if ((i10 & 2) != 0) {
            list2 = tssCapability.modemType;
        }
        List<String> list6 = list2;
        if ((i10 & 4) != 0) {
            list3 = tssCapability.band;
        }
        List<String> list7 = list3;
        if ((i10 & 8) != 0) {
            list4 = tssCapability.keyType;
        }
        List<String> list8 = list4;
        if ((i10 & 16) != 0) {
            list5 = tssCapability.frequency;
        }
        return tssCapability.copy(list, list6, list7, list8, list5);
    }

    @NotNull
    public final List<String> component1() {
        return this.meshType;
    }

    @NotNull
    public final List<String> component2() {
        return this.modemType;
    }

    @NotNull
    public final List<String> component3() {
        return this.band;
    }

    @NotNull
    public final List<String> component4() {
        return this.keyType;
    }

    @NotNull
    public final List<String> component5() {
        return this.frequency;
    }

    @NotNull
    public final TssCapability copy(@NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull List<String> list4, @NotNull List<String> list5) {
        f0.p(list, "meshType");
        f0.p(list2, "modemType");
        f0.p(list3, "band");
        f0.p(list4, "keyType");
        f0.p(list5, "frequency");
        return new TssCapability(list, list2, list3, list4, list5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TssCapability)) {
            return false;
        }
        TssCapability tssCapability = (TssCapability) obj;
        return f0.g(this.meshType, tssCapability.meshType) && f0.g(this.modemType, tssCapability.modemType) && f0.g(this.band, tssCapability.band) && f0.g(this.keyType, tssCapability.keyType) && f0.g(this.frequency, tssCapability.frequency);
    }

    @NotNull
    public final List<String> getBand() {
        return this.band;
    }

    @NotNull
    public final List<String> getFrequency() {
        return this.frequency;
    }

    @NotNull
    public final List<String> getKeyType() {
        return this.keyType;
    }

    @NotNull
    public final List<String> getMeshType() {
        return this.meshType;
    }

    @NotNull
    public final List<String> getModemType() {
        return this.modemType;
    }

    public int hashCode() {
        return (((((((this.meshType.hashCode() * 31) + this.modemType.hashCode()) * 31) + this.band.hashCode()) * 31) + this.keyType.hashCode()) * 31) + this.frequency.hashCode();
    }

    public final void setBand(@NotNull List<String> list) {
        f0.p(list, "<set-?>");
        this.band = list;
    }

    public final void setFrequency(@NotNull List<String> list) {
        f0.p(list, "<set-?>");
        this.frequency = list;
    }

    public final void setKeyType(@NotNull List<String> list) {
        f0.p(list, "<set-?>");
        this.keyType = list;
    }

    public final void setMeshType(@NotNull List<String> list) {
        f0.p(list, "<set-?>");
        this.meshType = list;
    }

    public final void setModemType(@NotNull List<String> list) {
        f0.p(list, "<set-?>");
        this.modemType = list;
    }

    @NotNull
    public String toString() {
        return "TssCapability(meshType=" + this.meshType + ", modemType=" + this.modemType + ", band=" + this.band + ", keyType=" + this.keyType + ", frequency=" + this.frequency + ')';
    }
}
