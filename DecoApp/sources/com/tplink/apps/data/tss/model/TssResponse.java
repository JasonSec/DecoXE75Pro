package com.tplink.apps.data.tss.model;

import com.tplink.libtputility.tlv.annotation.TLVStructure;
import com.tplink.libtputility.tlv.annotation.TLVType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003J]\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013¨\u0006,"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssResponse;", "", "owner", "", "systemMode", "provisioneeMac", "location", "timezone", "publicKey", "accountInfo", "Lcom/tplink/apps/data/tss/model/TssAccountInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/data/tss/model/TssAccountInfo;)V", "getAccountInfo", "()Lcom/tplink/apps/data/tss/model/TssAccountInfo;", "setAccountInfo", "(Lcom/tplink/apps/data/tss/model/TssAccountInfo;)V", "getLocation", "()Ljava/lang/String;", "setLocation", "(Ljava/lang/String;)V", "getOwner", "setOwner", "getProvisioneeMac", "setProvisioneeMac", "getPublicKey", "setPublicKey", "getSystemMode", "setSystemMode", "getTimezone", "setTimezone", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "tss_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@TLVStructure
public final class TssResponse {
    @Nullable
    @TLVType(6)
    private TssAccountInfo accountInfo;
    @Nullable
    @TLVType(54)
    private String location;
    @Nullable
    @TLVType(37)
    private String owner;
    @Nullable
    @TLVType(15)
    private String provisioneeMac;
    @Nullable
    @TLVType(39)
    private String publicKey;
    @Nullable
    @TLVType(4)
    private String systemMode;
    @Nullable
    @TLVType(41)
    private String timezone;

    public TssResponse() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (TssAccountInfo) null, 127, (u) null);
    }

    public TssResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable TssAccountInfo tssAccountInfo) {
        this.owner = str;
        this.systemMode = str2;
        this.provisioneeMac = str3;
        this.location = str4;
        this.timezone = str5;
        this.publicKey = str6;
        this.accountInfo = tssAccountInfo;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TssResponse(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, com.tplink.apps.data.tss.model.TssAccountInfo r13, int r14, kotlin.jvm.internal.u r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.TssResponse.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.tplink.apps.data.tss.model.TssAccountInfo, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ TssResponse copy$default(TssResponse tssResponse, String str, String str2, String str3, String str4, String str5, String str6, TssAccountInfo tssAccountInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = tssResponse.owner;
        }
        if ((i10 & 2) != 0) {
            str2 = tssResponse.systemMode;
        }
        String str7 = str2;
        if ((i10 & 4) != 0) {
            str3 = tssResponse.provisioneeMac;
        }
        String str8 = str3;
        if ((i10 & 8) != 0) {
            str4 = tssResponse.location;
        }
        String str9 = str4;
        if ((i10 & 16) != 0) {
            str5 = tssResponse.timezone;
        }
        String str10 = str5;
        if ((i10 & 32) != 0) {
            str6 = tssResponse.publicKey;
        }
        String str11 = str6;
        if ((i10 & 64) != 0) {
            tssAccountInfo = tssResponse.accountInfo;
        }
        return tssResponse.copy(str, str7, str8, str9, str10, str11, tssAccountInfo);
    }

    @Nullable
    public final String component1() {
        return this.owner;
    }

    @Nullable
    public final String component2() {
        return this.systemMode;
    }

    @Nullable
    public final String component3() {
        return this.provisioneeMac;
    }

    @Nullable
    public final String component4() {
        return this.location;
    }

    @Nullable
    public final String component5() {
        return this.timezone;
    }

    @Nullable
    public final String component6() {
        return this.publicKey;
    }

    @Nullable
    public final TssAccountInfo component7() {
        return this.accountInfo;
    }

    @NotNull
    public final TssResponse copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable TssAccountInfo tssAccountInfo) {
        return new TssResponse(str, str2, str3, str4, str5, str6, tssAccountInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TssResponse)) {
            return false;
        }
        TssResponse tssResponse = (TssResponse) obj;
        return f0.g(this.owner, tssResponse.owner) && f0.g(this.systemMode, tssResponse.systemMode) && f0.g(this.provisioneeMac, tssResponse.provisioneeMac) && f0.g(this.location, tssResponse.location) && f0.g(this.timezone, tssResponse.timezone) && f0.g(this.publicKey, tssResponse.publicKey) && f0.g(this.accountInfo, tssResponse.accountInfo);
    }

    @Nullable
    public final TssAccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    public final String getOwner() {
        return this.owner;
    }

    @Nullable
    public final String getProvisioneeMac() {
        return this.provisioneeMac;
    }

    @Nullable
    public final String getPublicKey() {
        return this.publicKey;
    }

    @Nullable
    public final String getSystemMode() {
        return this.systemMode;
    }

    @Nullable
    public final String getTimezone() {
        return this.timezone;
    }

    public int hashCode() {
        String str = this.owner;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.systemMode;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.provisioneeMac;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.location;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.timezone;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.publicKey;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        TssAccountInfo tssAccountInfo = this.accountInfo;
        if (tssAccountInfo != null) {
            i10 = tssAccountInfo.hashCode();
        }
        return hashCode6 + i10;
    }

    public final void setAccountInfo(@Nullable TssAccountInfo tssAccountInfo) {
        this.accountInfo = tssAccountInfo;
    }

    public final void setLocation(@Nullable String str) {
        this.location = str;
    }

    public final void setOwner(@Nullable String str) {
        this.owner = str;
    }

    public final void setProvisioneeMac(@Nullable String str) {
        this.provisioneeMac = str;
    }

    public final void setPublicKey(@Nullable String str) {
        this.publicKey = str;
    }

    public final void setSystemMode(@Nullable String str) {
        this.systemMode = str;
    }

    public final void setTimezone(@Nullable String str) {
        this.timezone = str;
    }

    @NotNull
    public String toString() {
        return "TssResponse(owner=" + this.owner + ", systemMode=" + this.systemMode + ", provisioneeMac=" + this.provisioneeMac + ", location=" + this.location + ", timezone=" + this.timezone + ", publicKey=" + this.publicKey + ", accountInfo=" + this.accountInfo + ')';
    }
}
