package com.tplink.tpm5.component.more.vpn.repository.bo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b8\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\t\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\bu\u0010vJ\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\bJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0010J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0002\u00104\u001a\u00020\u00002\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\t2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b4\u00105J\t\u00106\u001a\u00020\u0003HÖ\u0001J\t\u00107\u001a\u00020\u000eHÖ\u0001J\u0013\u0010:\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u000108HÖ\u0003J\t\u0010;\u001a\u00020\u000eHÖ\u0001J\u0019\u0010@\u001a\u00020?2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u000eHÖ\u0001R$\u0010 \u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0019\u0010!\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b!\u0010A\u001a\u0004\bF\u0010CR$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010G\u001a\u0004\bH\u0010\b\"\u0004\bI\u0010JR*\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010$\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010A\u001a\u0004\bP\u0010C\"\u0004\bQ\u0010ER$\u0010%\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010A\u001a\u0004\bR\u0010C\"\u0004\bS\u0010ER$\u0010&\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010T\u001a\u0004\bU\u0010\u0010\"\u0004\bV\u0010WR$\u0010'\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010A\u001a\u0004\bX\u0010C\"\u0004\bY\u0010ER$\u0010(\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010A\u001a\u0004\bZ\u0010C\"\u0004\b[\u0010ER$\u0010)\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010G\u001a\u0004\b\\\u0010\b\"\u0004\b]\u0010JR$\u0010*\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010G\u001a\u0004\b^\u0010\b\"\u0004\b_\u0010JR$\u0010+\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010,\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010A\u001a\u0004\be\u0010C\"\u0004\bf\u0010ER*\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010K\u001a\u0004\bg\u0010M\"\u0004\bh\u0010OR$\u0010.\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010A\u001a\u0004\bi\u0010C\"\u0004\bj\u0010ER$\u0010/\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u0010T\u001a\u0004\bk\u0010\u0010\"\u0004\bl\u0010WR$\u00100\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b0\u0010G\u001a\u0004\bm\u0010\b\"\u0004\bn\u0010JR$\u00101\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u0010T\u001a\u0004\bo\u0010\u0010\"\u0004\bp\u0010WR$\u00102\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b2\u0010A\u001a\u0004\bq\u0010C\"\u0004\br\u0010ER$\u00103\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010A\u001a\u0004\bs\u0010C\"\u0004\bt\u0010E¨\u0006w"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "component1", "component2", "", "component3", "()Ljava/lang/Boolean;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientBean;", "component4", "component5", "component6", "", "component7", "()Ljava/lang/Integer;", "component8", "component9", "component10", "component11", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/IpSecBean;", "component12", "component13", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "name", "type", "enable", "clientList", "protocol", "clientAccessType", "port", "subnet", "mask", "netBIOS", "unencryptedAccess", "ipSec", "clientIP", "accountList", "tunnelIp", "listenPort", "dnsAllowed", "keepAlive", "privateKey", "publicKey", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/tpm5/component/more/vpn/repository/bo/IpSecBean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getType", "Ljava/lang/Boolean;", "getEnable", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "getClientList", "()Ljava/util/List;", "setClientList", "(Ljava/util/List;)V", "getProtocol", "setProtocol", "getClientAccessType", "setClientAccessType", "Ljava/lang/Integer;", "getPort", "setPort", "(Ljava/lang/Integer;)V", "getSubnet", "setSubnet", "getMask", "setMask", "getNetBIOS", "setNetBIOS", "getUnencryptedAccess", "setUnencryptedAccess", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/IpSecBean;", "getIpSec", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/IpSecBean;", "setIpSec", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/IpSecBean;)V", "getClientIP", "setClientIP", "getAccountList", "setAccountList", "getTunnelIp", "setTunnelIp", "getListenPort", "setListenPort", "getDnsAllowed", "setDnsAllowed", "getKeepAlive", "setKeepAlive", "getPrivateKey", "setPrivateKey", "getPublicKey", "setPublicKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/tpm5/component/more/vpn/repository/bo/IpSecBean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class VPNServerBean implements Parcelable, Serializable {
    @NotNull
    public static final Parcelable.Creator<VPNServerBean> CREATOR = new Creator();
    @SerializedName("account_list")
    @Nullable
    private List<AccountBean> accountList;
    @SerializedName("client_access_type")
    @Nullable
    private String clientAccessType;
    @SerializedName("client_ip")
    @Nullable
    private String clientIP;
    @SerializedName("client_list")
    @Nullable
    private List<ClientBean> clientList;
    @SerializedName("allow_dns")
    @Nullable
    private Boolean dnsAllowed;
    @Nullable
    private Boolean enable;
    @SerializedName("ipsec")
    @Nullable
    private IpSecBean ipSec;
    @SerializedName("persistent_keep_alive")
    @Nullable
    private Integer keepAlive;
    @SerializedName("listen_port")
    @Nullable
    private Integer listenPort;
    @Nullable
    private String mask;
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String name;
    @SerializedName("net_bios_pass")
    @Nullable
    private Boolean netBIOS;
    @Nullable
    private Integer port;
    @SerializedName("private_key")
    @Nullable
    private String privateKey;
    @Nullable
    private String protocol;
    @SerializedName("public_key")
    @Nullable
    private String publicKey;
    @Nullable
    private String subnet;
    @SerializedName("tunnel_ip")
    @Nullable
    private String tunnelIp;
    @Nullable
    private final String type;
    @SerializedName("unencrypted_access")
    @Nullable
    private Boolean unencryptedAccess;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VPNServerBean> {
        @NotNull
        public final VPNServerBean createFromParcel(@NotNull Parcel parcel) {
            Boolean bool;
            ArrayList arrayList;
            Boolean bool2;
            Boolean bool3;
            ArrayList arrayList2;
            Boolean bool4;
            Parcel parcel2 = parcel;
            f0.p(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    arrayList.add(ClientBean.CREATOR.createFromParcel(parcel2));
                }
            }
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool2 = null;
            } else {
                bool2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool3 = null;
            } else {
                bool3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            IpSecBean createFromParcel = parcel.readInt() == 0 ? null : IpSecBean.CREATOR.createFromParcel(parcel2);
            String readString7 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int readInt2 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(readInt2);
                int i11 = 0;
                while (i11 != readInt2) {
                    arrayList3.add(AccountBean.CREATOR.createFromParcel(parcel2));
                    i11++;
                    readInt2 = readInt2;
                }
                arrayList2 = arrayList3;
            }
            String readString8 = parcel.readString();
            Integer valueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                bool4 = null;
            } else {
                bool4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new VPNServerBean(readString, readString2, bool, arrayList, readString3, readString4, valueOf, readString5, readString6, bool2, bool3, createFromParcel, readString7, arrayList2, readString8, valueOf2, bool4, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final VPNServerBean[] newArray(int i10) {
            return new VPNServerBean[i10];
        }
    }

    public VPNServerBean() {
        this((String) null, (String) null, (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1048575, (u) null);
    }

    public VPNServerBean(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable List<ClientBean> list, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable IpSecBean ipSecBean, @Nullable String str7, @Nullable List<AccountBean> list2, @Nullable String str8, @Nullable Integer num2, @Nullable Boolean bool4, @Nullable Integer num3, @Nullable String str9, @Nullable String str10) {
        this.name = str;
        this.type = str2;
        this.enable = bool;
        this.clientList = list;
        this.protocol = str3;
        this.clientAccessType = str4;
        this.port = num;
        this.subnet = str5;
        this.mask = str6;
        this.netBIOS = bool2;
        this.unencryptedAccess = bool3;
        this.ipSec = ipSecBean;
        this.clientIP = str7;
        this.accountList = list2;
        this.tunnelIp = str8;
        this.listenPort = num2;
        this.dnsAllowed = bool4;
        this.keepAlive = num3;
        this.privateKey = str9;
        this.publicKey = str10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ VPNServerBean(java.lang.String r22, java.lang.String r23, java.lang.Boolean r24, java.util.List r25, java.lang.String r26, java.lang.String r27, java.lang.Integer r28, java.lang.String r29, java.lang.String r30, java.lang.Boolean r31, java.lang.Boolean r32, com.tplink.tpm5.component.more.vpn.repository.bo.IpSecBean r33, java.lang.String r34, java.util.List r35, java.lang.String r36, java.lang.Integer r37, java.lang.Boolean r38, java.lang.Integer r39, java.lang.String r40, java.lang.String r41, int r42, kotlin.jvm.internal.u r43) {
        /*
            r21 = this;
            r0 = r42
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r22
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r23
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r24
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r25
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r26
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r27
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r28
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r29
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r30
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r31
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r32
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r33
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r34
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r35
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r36
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r37
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r38
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009a
            r18 = 0
            goto L_0x009c
        L_0x009a:
            r18 = r39
        L_0x009c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a5
            r19 = 0
            goto L_0x00a7
        L_0x00a5:
            r19 = r40
        L_0x00a7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r20
            if (r0 == 0) goto L_0x00af
            r0 = 0
            goto L_0x00b1
        L_0x00af:
            r0 = r41
        L_0x00b1:
            r22 = r21
            r23 = r1
            r24 = r3
            r25 = r4
            r26 = r5
            r27 = r6
            r28 = r7
            r29 = r8
            r30 = r9
            r31 = r10
            r32 = r11
            r33 = r12
            r34 = r13
            r35 = r14
            r36 = r15
            r37 = r2
            r38 = r16
            r39 = r17
            r40 = r18
            r41 = r19
            r42 = r0
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean.<init>(java.lang.String, java.lang.String, java.lang.Boolean, java.util.List, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean, com.tplink.tpm5.component.more.vpn.repository.bo.IpSecBean, java.lang.String, java.util.List, java.lang.String, java.lang.Integer, java.lang.Boolean, java.lang.Integer, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ VPNServerBean copy$default(VPNServerBean vPNServerBean, String str, String str2, Boolean bool, List list, String str3, String str4, Integer num, String str5, String str6, Boolean bool2, Boolean bool3, IpSecBean ipSecBean, String str7, List list2, String str8, Integer num2, Boolean bool4, Integer num3, String str9, String str10, int i10, Object obj) {
        VPNServerBean vPNServerBean2 = vPNServerBean;
        int i11 = i10;
        return vPNServerBean.copy((i11 & 1) != 0 ? vPNServerBean2.name : str, (i11 & 2) != 0 ? vPNServerBean2.type : str2, (i11 & 4) != 0 ? vPNServerBean2.enable : bool, (i11 & 8) != 0 ? vPNServerBean2.clientList : list, (i11 & 16) != 0 ? vPNServerBean2.protocol : str3, (i11 & 32) != 0 ? vPNServerBean2.clientAccessType : str4, (i11 & 64) != 0 ? vPNServerBean2.port : num, (i11 & 128) != 0 ? vPNServerBean2.subnet : str5, (i11 & 256) != 0 ? vPNServerBean2.mask : str6, (i11 & 512) != 0 ? vPNServerBean2.netBIOS : bool2, (i11 & 1024) != 0 ? vPNServerBean2.unencryptedAccess : bool3, (i11 & 2048) != 0 ? vPNServerBean2.ipSec : ipSecBean, (i11 & 4096) != 0 ? vPNServerBean2.clientIP : str7, (i11 & 8192) != 0 ? vPNServerBean2.accountList : list2, (i11 & 16384) != 0 ? vPNServerBean2.tunnelIp : str8, (i11 & 32768) != 0 ? vPNServerBean2.listenPort : num2, (i11 & 65536) != 0 ? vPNServerBean2.dnsAllowed : bool4, (i11 & 131072) != 0 ? vPNServerBean2.keepAlive : num3, (i11 & 262144) != 0 ? vPNServerBean2.privateKey : str9, (i11 & 524288) != 0 ? vPNServerBean2.publicKey : str10);
    }

    @Nullable
    public final String component1() {
        return this.name;
    }

    @Nullable
    public final Boolean component10() {
        return this.netBIOS;
    }

    @Nullable
    public final Boolean component11() {
        return this.unencryptedAccess;
    }

    @Nullable
    public final IpSecBean component12() {
        return this.ipSec;
    }

    @Nullable
    public final String component13() {
        return this.clientIP;
    }

    @Nullable
    public final List<AccountBean> component14() {
        return this.accountList;
    }

    @Nullable
    public final String component15() {
        return this.tunnelIp;
    }

    @Nullable
    public final Integer component16() {
        return this.listenPort;
    }

    @Nullable
    public final Boolean component17() {
        return this.dnsAllowed;
    }

    @Nullable
    public final Integer component18() {
        return this.keepAlive;
    }

    @Nullable
    public final String component19() {
        return this.privateKey;
    }

    @Nullable
    public final String component2() {
        return this.type;
    }

    @Nullable
    public final String component20() {
        return this.publicKey;
    }

    @Nullable
    public final Boolean component3() {
        return this.enable;
    }

    @Nullable
    public final List<ClientBean> component4() {
        return this.clientList;
    }

    @Nullable
    public final String component5() {
        return this.protocol;
    }

    @Nullable
    public final String component6() {
        return this.clientAccessType;
    }

    @Nullable
    public final Integer component7() {
        return this.port;
    }

    @Nullable
    public final String component8() {
        return this.subnet;
    }

    @Nullable
    public final String component9() {
        return this.mask;
    }

    @NotNull
    public final VPNServerBean copy(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable List<ClientBean> list, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable IpSecBean ipSecBean, @Nullable String str7, @Nullable List<AccountBean> list2, @Nullable String str8, @Nullable Integer num2, @Nullable Boolean bool4, @Nullable Integer num3, @Nullable String str9, @Nullable String str10) {
        return new VPNServerBean(str, str2, bool, list, str3, str4, num, str5, str6, bool2, bool3, ipSecBean, str7, list2, str8, num2, bool4, num3, str9, str10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VPNServerBean)) {
            return false;
        }
        VPNServerBean vPNServerBean = (VPNServerBean) obj;
        return f0.g(this.name, vPNServerBean.name) && f0.g(this.type, vPNServerBean.type) && f0.g(this.enable, vPNServerBean.enable) && f0.g(this.clientList, vPNServerBean.clientList) && f0.g(this.protocol, vPNServerBean.protocol) && f0.g(this.clientAccessType, vPNServerBean.clientAccessType) && f0.g(this.port, vPNServerBean.port) && f0.g(this.subnet, vPNServerBean.subnet) && f0.g(this.mask, vPNServerBean.mask) && f0.g(this.netBIOS, vPNServerBean.netBIOS) && f0.g(this.unencryptedAccess, vPNServerBean.unencryptedAccess) && f0.g(this.ipSec, vPNServerBean.ipSec) && f0.g(this.clientIP, vPNServerBean.clientIP) && f0.g(this.accountList, vPNServerBean.accountList) && f0.g(this.tunnelIp, vPNServerBean.tunnelIp) && f0.g(this.listenPort, vPNServerBean.listenPort) && f0.g(this.dnsAllowed, vPNServerBean.dnsAllowed) && f0.g(this.keepAlive, vPNServerBean.keepAlive) && f0.g(this.privateKey, vPNServerBean.privateKey) && f0.g(this.publicKey, vPNServerBean.publicKey);
    }

    @Nullable
    public final List<AccountBean> getAccountList() {
        return this.accountList;
    }

    @Nullable
    public final String getClientAccessType() {
        return this.clientAccessType;
    }

    @Nullable
    public final String getClientIP() {
        return this.clientIP;
    }

    @Nullable
    public final List<ClientBean> getClientList() {
        return this.clientList;
    }

    @Nullable
    public final Boolean getDnsAllowed() {
        return this.dnsAllowed;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final IpSecBean getIpSec() {
        return this.ipSec;
    }

    @Nullable
    public final Integer getKeepAlive() {
        return this.keepAlive;
    }

    @Nullable
    public final Integer getListenPort() {
        return this.listenPort;
    }

    @Nullable
    public final String getMask() {
        return this.mask;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Boolean getNetBIOS() {
        return this.netBIOS;
    }

    @Nullable
    public final Integer getPort() {
        return this.port;
    }

    @Nullable
    public final String getPrivateKey() {
        return this.privateKey;
    }

    @Nullable
    public final String getProtocol() {
        return this.protocol;
    }

    @Nullable
    public final String getPublicKey() {
        return this.publicKey;
    }

    @Nullable
    public final String getSubnet() {
        return this.subnet;
    }

    @Nullable
    public final String getTunnelIp() {
        return this.tunnelIp;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final Boolean getUnencryptedAccess() {
        return this.unencryptedAccess;
    }

    public int hashCode() {
        String str = this.name;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.enable;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<ClientBean> list = this.clientList;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.protocol;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.clientAccessType;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.port;
        int hashCode7 = (hashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.subnet;
        int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mask;
        int hashCode9 = (hashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool2 = this.netBIOS;
        int hashCode10 = (hashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.unencryptedAccess;
        int hashCode11 = (hashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        IpSecBean ipSecBean = this.ipSec;
        int hashCode12 = (hashCode11 + (ipSecBean == null ? 0 : ipSecBean.hashCode())) * 31;
        String str7 = this.clientIP;
        int hashCode13 = (hashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<AccountBean> list2 = this.accountList;
        int hashCode14 = (hashCode13 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str8 = this.tunnelIp;
        int hashCode15 = (hashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num2 = this.listenPort;
        int hashCode16 = (hashCode15 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool4 = this.dnsAllowed;
        int hashCode17 = (hashCode16 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num3 = this.keepAlive;
        int hashCode18 = (hashCode17 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str9 = this.privateKey;
        int hashCode19 = (hashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.publicKey;
        if (str10 != null) {
            i10 = str10.hashCode();
        }
        return hashCode19 + i10;
    }

    public final void setAccountList(@Nullable List<AccountBean> list) {
        this.accountList = list;
    }

    public final void setClientAccessType(@Nullable String str) {
        this.clientAccessType = str;
    }

    public final void setClientIP(@Nullable String str) {
        this.clientIP = str;
    }

    public final void setClientList(@Nullable List<ClientBean> list) {
        this.clientList = list;
    }

    public final void setDnsAllowed(@Nullable Boolean bool) {
        this.dnsAllowed = bool;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setIpSec(@Nullable IpSecBean ipSecBean) {
        this.ipSec = ipSecBean;
    }

    public final void setKeepAlive(@Nullable Integer num) {
        this.keepAlive = num;
    }

    public final void setListenPort(@Nullable Integer num) {
        this.listenPort = num;
    }

    public final void setMask(@Nullable String str) {
        this.mask = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setNetBIOS(@Nullable Boolean bool) {
        this.netBIOS = bool;
    }

    public final void setPort(@Nullable Integer num) {
        this.port = num;
    }

    public final void setPrivateKey(@Nullable String str) {
        this.privateKey = str;
    }

    public final void setProtocol(@Nullable String str) {
        this.protocol = str;
    }

    public final void setPublicKey(@Nullable String str) {
        this.publicKey = str;
    }

    public final void setSubnet(@Nullable String str) {
        this.subnet = str;
    }

    public final void setTunnelIp(@Nullable String str) {
        this.tunnelIp = str;
    }

    public final void setUnencryptedAccess(@Nullable Boolean bool) {
        this.unencryptedAccess = bool;
    }

    @NotNull
    public String toString() {
        return "VPNServerBean(name=" + this.name + ", type=" + this.type + ", enable=" + this.enable + ", clientList=" + this.clientList + ", protocol=" + this.protocol + ", clientAccessType=" + this.clientAccessType + ", port=" + this.port + ", subnet=" + this.subnet + ", mask=" + this.mask + ", netBIOS=" + this.netBIOS + ", unencryptedAccess=" + this.unencryptedAccess + ", ipSec=" + this.ipSec + ", clientIP=" + this.clientIP + ", accountList=" + this.accountList + ", tunnelIp=" + this.tunnelIp + ", listenPort=" + this.listenPort + ", dnsAllowed=" + this.dnsAllowed + ", keepAlive=" + this.keepAlive + ", privateKey=" + this.privateKey + ", publicKey=" + this.publicKey + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.name);
        parcel.writeString(this.type);
        Boolean bool = this.enable;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<ClientBean> list = this.clientList;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (ClientBean writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i10);
            }
        }
        parcel.writeString(this.protocol);
        parcel.writeString(this.clientAccessType);
        Integer num = this.port;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.subnet);
        parcel.writeString(this.mask);
        Boolean bool2 = this.netBIOS;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.unencryptedAccess;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        IpSecBean ipSecBean = this.ipSec;
        if (ipSecBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            ipSecBean.writeToParcel(parcel, i10);
        }
        parcel.writeString(this.clientIP);
        List<AccountBean> list2 = this.accountList;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (AccountBean writeToParcel2 : list2) {
                writeToParcel2.writeToParcel(parcel, i10);
            }
        }
        parcel.writeString(this.tunnelIp);
        Integer num2 = this.listenPort;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Boolean bool4 = this.dnsAllowed;
        if (bool4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Integer num3 = this.keepAlive;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        parcel.writeString(this.privateKey);
        parcel.writeString(this.publicKey);
    }
}
