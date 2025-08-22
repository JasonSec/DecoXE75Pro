package com.tplink.apps.network.tdp.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtputility.tlv.annotation.TLVStructure;
import com.tplink.libtputility.tlv.annotation.TLVType;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BS\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fHÆ\u0003JU\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0006\u0010#\u001a\u00020\u001fJ\u0006\u0010$\u001a\u00020\u001fJ\u0006\u0010%\u001a\u00020\u001fJ\u0006\u0010&\u001a\u00020\u001fJ\u0006\u0010'\u001a\u00020\u001fJ\u0006\u0010(\u001a\u00020\u001fJ\u0006\u0010)\u001a\u00020\u001fJ\u0006\u0010*\u001a\u00020\u001fJ\u0006\u0010+\u001a\u00020\u001fJ\u0006\u0010,\u001a\u00020\u001fJ\u0006\u0010-\u001a\u00020\u001fJ\t\u0010.\u001a\u00020/HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR&\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u00060"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;", "Ljava/io/Serializable;", "userHashType", "", "port", "", "tls", "dac", "noc", "pake", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "(ISIIILjava/util/ArrayList;)V", "getDac", "()I", "getNoc", "getPake", "()Ljava/util/ArrayList;", "getPort", "()S", "getTls", "getUserHashType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "isDacSupport", "isNocSupport", "isSpake2pPasscodeDefault", "isSpake2pPasscodeSetup", "isSpake2pPasscodeToken", "isSpake2pPasscodeUser", "isSpake2pSupport", "isTlsCertSupport", "isTlsSupport", "isUsernameMd5", "isUsernameSha256", "toString", "", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@TLVStructure
public final class LocalTransMetadata implements Serializable {
    private final int dac;
    @TLVType(2)
    private final int noc;
    @NotNull
    @TLVType(3)
    private final ArrayList<Byte> pake;
    @TLVType(4)
    private final short port;
    @TLVType(1)
    private final int tls;
    @SerializedName("user_hash_type")
    @TLVType(5)
    private final int userHashType;

    @JvmOverloads
    public LocalTransMetadata() {
        this(0, 0, 0, 0, 0, (ArrayList) null, 63, (u) null);
    }

    @JvmOverloads
    public LocalTransMetadata(int i10) {
        this(i10, 0, 0, 0, 0, (ArrayList) null, 62, (u) null);
    }

    @JvmOverloads
    public LocalTransMetadata(int i10, short s10) {
        this(i10, s10, 0, 0, 0, (ArrayList) null, 60, (u) null);
    }

    @JvmOverloads
    public LocalTransMetadata(int i10, short s10, int i11) {
        this(i10, s10, i11, 0, 0, (ArrayList) null, 56, (u) null);
    }

    @JvmOverloads
    public LocalTransMetadata(int i10, short s10, int i11, int i12) {
        this(i10, s10, i11, i12, 0, (ArrayList) null, 48, (u) null);
    }

    @JvmOverloads
    public LocalTransMetadata(int i10, short s10, int i11, int i12, int i13) {
        this(i10, s10, i11, i12, i13, (ArrayList) null, 32, (u) null);
    }

    @JvmOverloads
    public LocalTransMetadata(int i10, short s10, int i11, int i12, int i13, @NotNull ArrayList<Byte> arrayList) {
        f0.p(arrayList, "pake");
        this.userHashType = i10;
        this.port = s10;
        this.tls = i11;
        this.dac = i12;
        this.noc = i13;
        this.pake = arrayList;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LocalTransMetadata(int r5, short r6, int r7, int r8, int r9, java.util.ArrayList r10, int r11, kotlin.jvm.internal.u r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            r0 = 0
            if (r12 == 0) goto L_0x0007
            r12 = r0
            goto L_0x0008
        L_0x0007:
            r12 = r5
        L_0x0008:
            r5 = r11 & 2
            if (r5 == 0) goto L_0x000e
            r6 = 30001(0x7531, float:4.204E-41)
        L_0x000e:
            r1 = r6
            r5 = r11 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r11 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r11 & 16
            if (r5 == 0) goto L_0x0022
            goto L_0x0023
        L_0x0022:
            r0 = r9
        L_0x0023:
            r5 = r11 & 32
            if (r5 == 0) goto L_0x002c
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L_0x002c:
            r11 = r10
            r5 = r4
            r6 = r12
            r7 = r1
            r8 = r2
            r9 = r3
            r10 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.LocalTransMetadata.<init>(int, short, int, int, int, java.util.ArrayList, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ LocalTransMetadata copy$default(LocalTransMetadata localTransMetadata, int i10, short s10, int i11, int i12, int i13, ArrayList<Byte> arrayList, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = localTransMetadata.userHashType;
        }
        if ((i14 & 2) != 0) {
            s10 = localTransMetadata.port;
        }
        short s11 = s10;
        if ((i14 & 4) != 0) {
            i11 = localTransMetadata.tls;
        }
        int i15 = i11;
        if ((i14 & 8) != 0) {
            i12 = localTransMetadata.dac;
        }
        int i16 = i12;
        if ((i14 & 16) != 0) {
            i13 = localTransMetadata.noc;
        }
        int i17 = i13;
        if ((i14 & 32) != 0) {
            arrayList = localTransMetadata.pake;
        }
        return localTransMetadata.copy(i10, s11, i15, i16, i17, arrayList);
    }

    public final int component1() {
        return this.userHashType;
    }

    public final short component2() {
        return this.port;
    }

    public final int component3() {
        return this.tls;
    }

    public final int component4() {
        return this.dac;
    }

    public final int component5() {
        return this.noc;
    }

    @NotNull
    public final ArrayList<Byte> component6() {
        return this.pake;
    }

    @NotNull
    public final LocalTransMetadata copy(int i10, short s10, int i11, int i12, int i13, @NotNull ArrayList<Byte> arrayList) {
        f0.p(arrayList, "pake");
        return new LocalTransMetadata(i10, s10, i11, i12, i13, arrayList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalTransMetadata)) {
            return false;
        }
        LocalTransMetadata localTransMetadata = (LocalTransMetadata) obj;
        return this.userHashType == localTransMetadata.userHashType && this.port == localTransMetadata.port && this.tls == localTransMetadata.tls && this.dac == localTransMetadata.dac && this.noc == localTransMetadata.noc && f0.g(this.pake, localTransMetadata.pake);
    }

    public final int getDac() {
        return this.dac;
    }

    public final int getNoc() {
        return this.noc;
    }

    @NotNull
    public final ArrayList<Byte> getPake() {
        return this.pake;
    }

    public final short getPort() {
        return this.port;
    }

    public final int getTls() {
        return this.tls;
    }

    public final int getUserHashType() {
        return this.userHashType;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.userHashType) * 31) + Short.hashCode(this.port)) * 31) + Integer.hashCode(this.tls)) * 31) + Integer.hashCode(this.dac)) * 31) + Integer.hashCode(this.noc)) * 31) + this.pake.hashCode();
    }

    public final boolean isDacSupport() {
        return !isTlsSupport() && this.dac > 0;
    }

    public final boolean isNocSupport() {
        return this.noc > 0;
    }

    public final boolean isSpake2pPasscodeDefault() {
        return this.pake.contains((byte) 0);
    }

    public final boolean isSpake2pPasscodeSetup() {
        return this.pake.contains((byte) 1);
    }

    public final boolean isSpake2pPasscodeToken() {
        return this.pake.contains((byte) 3);
    }

    public final boolean isSpake2pPasscodeUser() {
        return this.pake.contains((byte) 2);
    }

    public final boolean isSpake2pSupport() {
        return !this.pake.isEmpty();
    }

    public final boolean isTlsCertSupport() {
        return this.tls > 1;
    }

    public final boolean isTlsSupport() {
        return this.tls > 0;
    }

    public final boolean isUsernameMd5() {
        return this.userHashType == 0;
    }

    public final boolean isUsernameSha256() {
        return this.userHashType == 1;
    }

    @NotNull
    public String toString() {
        return "LocalTransMetadata(userHashType=" + this.userHashType + ", port=" + this.port + ", tls=" + this.tls + ", dac=" + this.dac + ", noc=" + this.noc + ", pake=" + this.pake + ')';
    }
}
