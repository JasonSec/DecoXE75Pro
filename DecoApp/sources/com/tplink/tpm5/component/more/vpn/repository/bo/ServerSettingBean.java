package com.tplink.tpm5.component.more.vpn.repository.bo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import jcifs.ntlmssp.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bG\b\b\u0018\u00002\u00020\u00012\u00020\u0002BÍ\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u001f¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0006\u0010\u0005\u001a\u00020\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010 \u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\b \u0010!J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010%\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\b&\u0010!JÔ\u0002\u0010B\u001a\u00020\u00002\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u001fHÆ\u0001¢\u0006\u0004\bB\u0010CJ\t\u0010D\u001a\u00020\u001fHÖ\u0001J\u0013\u0010G\u001a\u00020\u00182\b\u0010F\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010H\u001a\u00020\u001fHÖ\u0001J\u0019\u0010M\u001a\u00020L2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\u001fHÖ\u0001R$\u0010'\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010(\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010N\u001a\u0004\bS\u0010P\"\u0004\bT\u0010RR$\u0010)\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010N\u001a\u0004\bU\u0010P\"\u0004\bV\u0010RR$\u0010*\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010N\u001a\u0004\bW\u0010P\"\u0004\bX\u0010RR$\u0010+\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010N\u001a\u0004\bY\u0010P\"\u0004\bZ\u0010RR$\u0010,\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010N\u001a\u0004\b[\u0010P\"\u0004\b\\\u0010RR$\u0010-\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010N\u001a\u0004\b]\u0010P\"\u0004\b^\u0010RR$\u0010.\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010N\u001a\u0004\b_\u0010P\"\u0004\b`\u0010RR$\u0010/\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u00100\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b0\u0010N\u001a\u0004\bf\u0010P\"\u0004\bg\u0010RR$\u00101\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u0010N\u001a\u0004\bh\u0010P\"\u0004\bi\u0010RR$\u00102\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b2\u0010N\u001a\u0004\bj\u0010P\"\u0004\bk\u0010RR$\u00103\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010N\u001a\u0004\bl\u0010P\"\u0004\bm\u0010RR$\u00104\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b4\u0010N\u001a\u0004\bn\u0010P\"\u0004\bo\u0010RR$\u00105\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u0010N\u001a\u0004\bp\u0010P\"\u0004\bq\u0010RR$\u00106\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b6\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR$\u00107\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u0010w\u001a\u0004\bx\u0010\u001a\"\u0004\by\u0010zR$\u00108\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b8\u0010N\u001a\u0004\b{\u0010P\"\u0004\b|\u0010RR$\u00109\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b9\u0010N\u001a\u0004\b}\u0010P\"\u0004\b~\u0010RR%\u0010:\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0013\n\u0004\b:\u0010N\u001a\u0004\b\u0010P\"\u0005\b\u0001\u0010RR&\u0010;\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b;\u0010N\u001a\u0005\b\u0001\u0010P\"\u0005\b\u0001\u0010RR(\u0010<\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b<\u0010\u0001\u001a\u0005\b\u0001\u0010!\"\u0006\b\u0001\u0010\u0001R&\u0010=\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b=\u0010N\u001a\u0005\b\u0001\u0010P\"\u0005\b\u0001\u0010RR&\u0010>\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b>\u0010N\u001a\u0005\b\u0001\u0010P\"\u0005\b\u0001\u0010RR&\u0010?\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b?\u0010N\u001a\u0005\b\u0001\u0010P\"\u0005\b\u0001\u0010RR(\u0010@\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b@\u0010\u0001\u001a\u0005\b\u0001\u0010!\"\u0006\b\u0001\u0010\u0001R(\u0010A\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\bA\u0010\u0001\u001a\u0005\b\u0001\u0010!\"\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "toString", "getThirdPartyDisplayName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VpnServerConfigBean;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientIpSecBean;", "component16", "", "component17", "()Ljava/lang/Boolean;", "component18", "component19", "component20", "component21", "", "component22", "()Ljava/lang/Integer;", "component23", "component24", "component25", "component26", "component27", "id", "type", "vendors", "name", "status", "serverIP", "serverDNS", "vpnServer", "vpnServerInfo", "username", "password", "cert", "md5", "filename", "encryption", "ipSec", "natEnable", "privateKey", "address", "firstDnsServer", "secondaryDnsServer", "mtuSize", "publicKey", "allowIps", "endpointAddress", "endpointPort", "keepAlive", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/tpm5/component/more/vpn/repository/bo/VpnServerConfigBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientIpSecBean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getType", "setType", "getVendors", "setVendors", "getName", "setName", "getStatus", "setStatus", "getServerIP", "setServerIP", "getServerDNS", "setServerDNS", "getVpnServer", "setVpnServer", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VpnServerConfigBean;", "getVpnServerInfo", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/VpnServerConfigBean;", "setVpnServerInfo", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/VpnServerConfigBean;)V", "getUsername", "setUsername", "getPassword", "setPassword", "getCert", "setCert", "getMd5", "setMd5", "getFilename", "setFilename", "getEncryption", "setEncryption", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientIpSecBean;", "getIpSec", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientIpSecBean;", "setIpSec", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientIpSecBean;)V", "Ljava/lang/Boolean;", "getNatEnable", "setNatEnable", "(Ljava/lang/Boolean;)V", "getPrivateKey", "setPrivateKey", "getAddress", "setAddress", "getFirstDnsServer", "setFirstDnsServer", "getSecondaryDnsServer", "setSecondaryDnsServer", "Ljava/lang/Integer;", "getMtuSize", "setMtuSize", "(Ljava/lang/Integer;)V", "getPublicKey", "setPublicKey", "getAllowIps", "setAllowIps", "getEndpointAddress", "setEndpointAddress", "getEndpointPort", "setEndpointPort", "getKeepAlive", "setKeepAlive", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/tpm5/component/more/vpn/repository/bo/VpnServerConfigBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientIpSecBean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ServerSettingBean implements Parcelable, Serializable {
    @NotNull
    public static final Parcelable.Creator<ServerSettingBean> CREATOR = new Creator();
    @SerializedName("address")
    @Nullable
    private String address;
    @SerializedName("allow_ips")
    @Nullable
    private String allowIps;
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String cert;
    @Nullable
    private String encryption;
    @SerializedName("endpoint_address")
    @Nullable
    private String endpointAddress;
    @SerializedName("endpoint_port")
    @Nullable
    private Integer endpointPort;
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String filename;
    @SerializedName("dns1")
    @Nullable
    private String firstDnsServer;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private String f69451id;
    @SerializedName("ipsec")
    @Nullable
    private ClientIpSecBean ipSec;
    @SerializedName("persistent_keep_alive")
    @Nullable
    private Integer keepAlive;
    @Nullable
    private String md5;
    @SerializedName("mtu_size")
    @Nullable
    private Integer mtuSize;
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String name;
    @SerializedName("nat_enable")
    @Nullable
    private Boolean natEnable;
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String password;
    @SerializedName("private_key")
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String privateKey;
    @SerializedName("public_key")
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String publicKey;
    @SerializedName("dns2")
    @Nullable
    private String secondaryDnsServer;
    @SerializedName("server_dns")
    @Nullable
    private String serverDNS;
    @SerializedName("server_ip")
    @Nullable
    private String serverIP;
    @Nullable
    private String status;
    @Nullable
    private String type;
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String username;
    @Nullable
    private String vendors;
    @SerializedName("vpn_server")
    @Nullable
    private String vpnServer;
    @SerializedName("vpn_server_info")
    @Nullable
    private VpnServerConfigBean vpnServerInfo;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ServerSettingBean> {
        @NotNull
        public final ServerSettingBean createFromParcel(@NotNull Parcel parcel) {
            Boolean bool;
            Parcel parcel2 = parcel;
            f0.p(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            VpnServerConfigBean createFromParcel = parcel.readInt() == 0 ? null : VpnServerConfigBean.CREATOR.createFromParcel(parcel2);
            String readString9 = parcel.readString();
            String readString10 = parcel.readString();
            String readString11 = parcel.readString();
            String readString12 = parcel.readString();
            String readString13 = parcel.readString();
            String readString14 = parcel.readString();
            ClientIpSecBean createFromParcel2 = parcel.readInt() == 0 ? null : ClientIpSecBean.CREATOR.createFromParcel(parcel2);
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ServerSettingBean(readString, readString2, readString3, readString4, readString5, readString6, readString7, readString8, createFromParcel, readString9, readString10, readString11, readString12, readString13, readString14, createFromParcel2, bool, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        @NotNull
        public final ServerSettingBean[] newArray(int i10) {
            return new ServerSettingBean[i10];
        }
    }

    public ServerSettingBean() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217727, (u) null);
    }

    public ServerSettingBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable VpnServerConfigBean vpnServerConfigBean, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable ClientIpSecBean clientIpSecBean, @Nullable Boolean bool, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable Integer num, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable Integer num2, @Nullable Integer num3) {
        this.f69451id = str;
        this.type = str2;
        this.vendors = str3;
        this.name = str4;
        this.status = str5;
        this.serverIP = str6;
        this.serverDNS = str7;
        this.vpnServer = str8;
        this.vpnServerInfo = vpnServerConfigBean;
        this.username = str9;
        this.password = str10;
        this.cert = str11;
        this.md5 = str12;
        this.filename = str13;
        this.encryption = str14;
        this.ipSec = clientIpSecBean;
        this.natEnable = bool;
        this.privateKey = str15;
        this.address = str16;
        this.firstDnsServer = str17;
        this.secondaryDnsServer = str18;
        this.mtuSize = num;
        this.publicKey = str19;
        this.allowIps = str20;
        this.endpointAddress = str21;
        this.endpointPort = num2;
        this.keepAlive = num3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ServerSettingBean(java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean r44, java.lang.Boolean r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, java.lang.String r49, java.lang.Integer r50, java.lang.String r51, java.lang.String r52, java.lang.String r53, java.lang.Integer r54, java.lang.Integer r55, int r56, kotlin.jvm.internal.u r57) {
        /*
            r28 = this;
            r0 = r56
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r29
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r30
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r31
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r32
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r33
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r34
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r35
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r36
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r37
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r38
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r39
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r40
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r41
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r42
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r43
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r44
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r45
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009a
            r18 = 0
            goto L_0x009c
        L_0x009a:
            r18 = r46
        L_0x009c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a5
            r19 = 0
            goto L_0x00a7
        L_0x00a5:
            r19 = r47
        L_0x00a7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b0
            r20 = 0
            goto L_0x00b2
        L_0x00b0:
            r20 = r48
        L_0x00b2:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00bb
            r21 = 0
            goto L_0x00bd
        L_0x00bb:
            r21 = r49
        L_0x00bd:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c6
            r22 = 0
            goto L_0x00c8
        L_0x00c6:
            r22 = r50
        L_0x00c8:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d1
            r23 = 0
            goto L_0x00d3
        L_0x00d1:
            r23 = r51
        L_0x00d3:
            r24 = 8388608(0x800000, float:1.17549435E-38)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00dc
            r24 = 0
            goto L_0x00de
        L_0x00dc:
            r24 = r52
        L_0x00de:
            r25 = 16777216(0x1000000, float:2.3509887E-38)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00e7
            r25 = 0
            goto L_0x00e9
        L_0x00e7:
            r25 = r53
        L_0x00e9:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00f2
            r26 = 0
            goto L_0x00f4
        L_0x00f2:
            r26 = r54
        L_0x00f4:
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            r0 = r0 & r27
            if (r0 == 0) goto L_0x00fc
            r0 = 0
            goto L_0x00fe
        L_0x00fc:
            r0 = r55
        L_0x00fe:
            r29 = r28
            r30 = r1
            r31 = r3
            r32 = r4
            r33 = r5
            r34 = r6
            r35 = r7
            r36 = r8
            r37 = r9
            r38 = r10
            r39 = r11
            r40 = r12
            r41 = r13
            r42 = r14
            r43 = r15
            r44 = r2
            r45 = r16
            r46 = r17
            r47 = r18
            r48 = r19
            r49 = r20
            r50 = r21
            r51 = r22
            r52 = r23
            r53 = r24
            r54 = r25
            r55 = r26
            r56 = r0
            r29.<init>(r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ServerSettingBean copy$default(ServerSettingBean serverSettingBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, VpnServerConfigBean vpnServerConfigBean, String str9, String str10, String str11, String str12, String str13, String str14, ClientIpSecBean clientIpSecBean, Boolean bool, String str15, String str16, String str17, String str18, Integer num, String str19, String str20, String str21, Integer num2, Integer num3, int i10, Object obj) {
        ServerSettingBean serverSettingBean2 = serverSettingBean;
        int i11 = i10;
        return serverSettingBean.copy((i11 & 1) != 0 ? serverSettingBean2.f69451id : str, (i11 & 2) != 0 ? serverSettingBean2.type : str2, (i11 & 4) != 0 ? serverSettingBean2.vendors : str3, (i11 & 8) != 0 ? serverSettingBean2.name : str4, (i11 & 16) != 0 ? serverSettingBean2.status : str5, (i11 & 32) != 0 ? serverSettingBean2.serverIP : str6, (i11 & 64) != 0 ? serverSettingBean2.serverDNS : str7, (i11 & 128) != 0 ? serverSettingBean2.vpnServer : str8, (i11 & 256) != 0 ? serverSettingBean2.vpnServerInfo : vpnServerConfigBean, (i11 & 512) != 0 ? serverSettingBean2.username : str9, (i11 & 1024) != 0 ? serverSettingBean2.password : str10, (i11 & 2048) != 0 ? serverSettingBean2.cert : str11, (i11 & 4096) != 0 ? serverSettingBean2.md5 : str12, (i11 & 8192) != 0 ? serverSettingBean2.filename : str13, (i11 & 16384) != 0 ? serverSettingBean2.encryption : str14, (i11 & 32768) != 0 ? serverSettingBean2.ipSec : clientIpSecBean, (i11 & 65536) != 0 ? serverSettingBean2.natEnable : bool, (i11 & 131072) != 0 ? serverSettingBean2.privateKey : str15, (i11 & 262144) != 0 ? serverSettingBean2.address : str16, (i11 & 524288) != 0 ? serverSettingBean2.firstDnsServer : str17, (i11 & 1048576) != 0 ? serverSettingBean2.secondaryDnsServer : str18, (i11 & 2097152) != 0 ? serverSettingBean2.mtuSize : num, (i11 & 4194304) != 0 ? serverSettingBean2.publicKey : str19, (i11 & 8388608) != 0 ? serverSettingBean2.allowIps : str20, (i11 & 16777216) != 0 ? serverSettingBean2.endpointAddress : str21, (i11 & a.f91728w) != 0 ? serverSettingBean2.endpointPort : num2, (i11 & 67108864) != 0 ? serverSettingBean2.keepAlive : num3);
    }

    @Nullable
    public final String component1() {
        return this.f69451id;
    }

    @Nullable
    public final String component10() {
        return this.username;
    }

    @Nullable
    public final String component11() {
        return this.password;
    }

    @Nullable
    public final String component12() {
        return this.cert;
    }

    @Nullable
    public final String component13() {
        return this.md5;
    }

    @Nullable
    public final String component14() {
        return this.filename;
    }

    @Nullable
    public final String component15() {
        return this.encryption;
    }

    @Nullable
    public final ClientIpSecBean component16() {
        return this.ipSec;
    }

    @Nullable
    public final Boolean component17() {
        return this.natEnable;
    }

    @Nullable
    public final String component18() {
        return this.privateKey;
    }

    @Nullable
    public final String component19() {
        return this.address;
    }

    @Nullable
    public final String component2() {
        return this.type;
    }

    @Nullable
    public final String component20() {
        return this.firstDnsServer;
    }

    @Nullable
    public final String component21() {
        return this.secondaryDnsServer;
    }

    @Nullable
    public final Integer component22() {
        return this.mtuSize;
    }

    @Nullable
    public final String component23() {
        return this.publicKey;
    }

    @Nullable
    public final String component24() {
        return this.allowIps;
    }

    @Nullable
    public final String component25() {
        return this.endpointAddress;
    }

    @Nullable
    public final Integer component26() {
        return this.endpointPort;
    }

    @Nullable
    public final Integer component27() {
        return this.keepAlive;
    }

    @Nullable
    public final String component3() {
        return this.vendors;
    }

    @Nullable
    public final String component4() {
        return this.name;
    }

    @Nullable
    public final String component5() {
        return this.status;
    }

    @Nullable
    public final String component6() {
        return this.serverIP;
    }

    @Nullable
    public final String component7() {
        return this.serverDNS;
    }

    @Nullable
    public final String component8() {
        return this.vpnServer;
    }

    @Nullable
    public final VpnServerConfigBean component9() {
        return this.vpnServerInfo;
    }

    @NotNull
    public final ServerSettingBean copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable VpnServerConfigBean vpnServerConfigBean, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable ClientIpSecBean clientIpSecBean, @Nullable Boolean bool, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable Integer num, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable Integer num2, @Nullable Integer num3) {
        return new ServerSettingBean(str, str2, str3, str4, str5, str6, str7, str8, vpnServerConfigBean, str9, str10, str11, str12, str13, str14, clientIpSecBean, bool, str15, str16, str17, str18, num, str19, str20, str21, num2, num3);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerSettingBean)) {
            return false;
        }
        ServerSettingBean serverSettingBean = (ServerSettingBean) obj;
        return f0.g(this.f69451id, serverSettingBean.f69451id) && f0.g(this.type, serverSettingBean.type) && f0.g(this.vendors, serverSettingBean.vendors) && f0.g(this.name, serverSettingBean.name) && f0.g(this.status, serverSettingBean.status) && f0.g(this.serverIP, serverSettingBean.serverIP) && f0.g(this.serverDNS, serverSettingBean.serverDNS) && f0.g(this.vpnServer, serverSettingBean.vpnServer) && f0.g(this.vpnServerInfo, serverSettingBean.vpnServerInfo) && f0.g(this.username, serverSettingBean.username) && f0.g(this.password, serverSettingBean.password) && f0.g(this.cert, serverSettingBean.cert) && f0.g(this.md5, serverSettingBean.md5) && f0.g(this.filename, serverSettingBean.filename) && f0.g(this.encryption, serverSettingBean.encryption) && f0.g(this.ipSec, serverSettingBean.ipSec) && f0.g(this.natEnable, serverSettingBean.natEnable) && f0.g(this.privateKey, serverSettingBean.privateKey) && f0.g(this.address, serverSettingBean.address) && f0.g(this.firstDnsServer, serverSettingBean.firstDnsServer) && f0.g(this.secondaryDnsServer, serverSettingBean.secondaryDnsServer) && f0.g(this.mtuSize, serverSettingBean.mtuSize) && f0.g(this.publicKey, serverSettingBean.publicKey) && f0.g(this.allowIps, serverSettingBean.allowIps) && f0.g(this.endpointAddress, serverSettingBean.endpointAddress) && f0.g(this.endpointPort, serverSettingBean.endpointPort) && f0.g(this.keepAlive, serverSettingBean.keepAlive);
    }

    @Nullable
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    public final String getAllowIps() {
        return this.allowIps;
    }

    @Nullable
    public final String getCert() {
        return this.cert;
    }

    @Nullable
    public final String getEncryption() {
        return this.encryption;
    }

    @Nullable
    public final String getEndpointAddress() {
        return this.endpointAddress;
    }

    @Nullable
    public final Integer getEndpointPort() {
        return this.endpointPort;
    }

    @Nullable
    public final String getFilename() {
        return this.filename;
    }

    @Nullable
    public final String getFirstDnsServer() {
        return this.firstDnsServer;
    }

    @Nullable
    public final String getId() {
        return this.f69451id;
    }

    @Nullable
    public final ClientIpSecBean getIpSec() {
        return this.ipSec;
    }

    @Nullable
    public final Integer getKeepAlive() {
        return this.keepAlive;
    }

    @Nullable
    public final String getMd5() {
        return this.md5;
    }

    @Nullable
    public final Integer getMtuSize() {
        return this.mtuSize;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Boolean getNatEnable() {
        return this.natEnable;
    }

    @Nullable
    public final String getPassword() {
        return this.password;
    }

    @Nullable
    public final String getPrivateKey() {
        return this.privateKey;
    }

    @Nullable
    public final String getPublicKey() {
        return this.publicKey;
    }

    @Nullable
    public final String getSecondaryDnsServer() {
        return this.secondaryDnsServer;
    }

    @Nullable
    public final String getServerDNS() {
        return this.serverDNS;
    }

    @Nullable
    public final String getServerIP() {
        return this.serverIP;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getThirdPartyDisplayName() {
        String country;
        VpnServerConfigBean vpnServerConfigBean = this.vpnServerInfo;
        if (vpnServerConfigBean == null) {
            return "";
        }
        String str = null;
        String region = vpnServerConfigBean != null ? vpnServerConfigBean.getRegion() : null;
        if (region == null || region.length() == 0) {
            VpnServerConfigBean vpnServerConfigBean2 = this.vpnServerInfo;
            return (vpnServerConfigBean2 == null || (country = vpnServerConfigBean2.getCountry()) == null) ? "" : country;
        }
        StringBuilder sb2 = new StringBuilder();
        VpnServerConfigBean vpnServerConfigBean3 = this.vpnServerInfo;
        sb2.append(vpnServerConfigBean3 != null ? vpnServerConfigBean3.getCountry() : null);
        sb2.append(" - ");
        VpnServerConfigBean vpnServerConfigBean4 = this.vpnServerInfo;
        if (vpnServerConfigBean4 != null) {
            str = vpnServerConfigBean4.getRegion();
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getUsername() {
        return this.username;
    }

    @Nullable
    public final String getVendors() {
        return this.vendors;
    }

    @Nullable
    public final String getVpnServer() {
        return this.vpnServer;
    }

    @Nullable
    public final VpnServerConfigBean getVpnServerInfo() {
        return this.vpnServerInfo;
    }

    public int hashCode() {
        String str = this.f69451id;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vendors;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.name;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.status;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.serverIP;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.serverDNS;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.vpnServer;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        VpnServerConfigBean vpnServerConfigBean = this.vpnServerInfo;
        int hashCode9 = (hashCode8 + (vpnServerConfigBean == null ? 0 : vpnServerConfigBean.hashCode())) * 31;
        String str9 = this.username;
        int hashCode10 = (hashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.password;
        int hashCode11 = (hashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.cert;
        int hashCode12 = (hashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.md5;
        int hashCode13 = (hashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.filename;
        int hashCode14 = (hashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.encryption;
        int hashCode15 = (hashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        ClientIpSecBean clientIpSecBean = this.ipSec;
        int hashCode16 = (hashCode15 + (clientIpSecBean == null ? 0 : clientIpSecBean.hashCode())) * 31;
        Boolean bool = this.natEnable;
        int hashCode17 = (hashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str15 = this.privateKey;
        int hashCode18 = (hashCode17 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.address;
        int hashCode19 = (hashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.firstDnsServer;
        int hashCode20 = (hashCode19 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.secondaryDnsServer;
        int hashCode21 = (hashCode20 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Integer num = this.mtuSize;
        int hashCode22 = (hashCode21 + (num == null ? 0 : num.hashCode())) * 31;
        String str19 = this.publicKey;
        int hashCode23 = (hashCode22 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.allowIps;
        int hashCode24 = (hashCode23 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.endpointAddress;
        int hashCode25 = (hashCode24 + (str21 == null ? 0 : str21.hashCode())) * 31;
        Integer num2 = this.endpointPort;
        int hashCode26 = (hashCode25 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.keepAlive;
        if (num3 != null) {
            i10 = num3.hashCode();
        }
        return hashCode26 + i10;
    }

    public final void setAddress(@Nullable String str) {
        this.address = str;
    }

    public final void setAllowIps(@Nullable String str) {
        this.allowIps = str;
    }

    public final void setCert(@Nullable String str) {
        this.cert = str;
    }

    public final void setEncryption(@Nullable String str) {
        this.encryption = str;
    }

    public final void setEndpointAddress(@Nullable String str) {
        this.endpointAddress = str;
    }

    public final void setEndpointPort(@Nullable Integer num) {
        this.endpointPort = num;
    }

    public final void setFilename(@Nullable String str) {
        this.filename = str;
    }

    public final void setFirstDnsServer(@Nullable String str) {
        this.firstDnsServer = str;
    }

    public final void setId(@Nullable String str) {
        this.f69451id = str;
    }

    public final void setIpSec(@Nullable ClientIpSecBean clientIpSecBean) {
        this.ipSec = clientIpSecBean;
    }

    public final void setKeepAlive(@Nullable Integer num) {
        this.keepAlive = num;
    }

    public final void setMd5(@Nullable String str) {
        this.md5 = str;
    }

    public final void setMtuSize(@Nullable Integer num) {
        this.mtuSize = num;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setNatEnable(@Nullable Boolean bool) {
        this.natEnable = bool;
    }

    public final void setPassword(@Nullable String str) {
        this.password = str;
    }

    public final void setPrivateKey(@Nullable String str) {
        this.privateKey = str;
    }

    public final void setPublicKey(@Nullable String str) {
        this.publicKey = str;
    }

    public final void setSecondaryDnsServer(@Nullable String str) {
        this.secondaryDnsServer = str;
    }

    public final void setServerDNS(@Nullable String str) {
        this.serverDNS = str;
    }

    public final void setServerIP(@Nullable String str) {
        this.serverIP = str;
    }

    public final void setStatus(@Nullable String str) {
        this.status = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    public final void setUsername(@Nullable String str) {
        this.username = str;
    }

    public final void setVendors(@Nullable String str) {
        this.vendors = str;
    }

    public final void setVpnServer(@Nullable String str) {
        this.vpnServer = str;
    }

    public final void setVpnServerInfo(@Nullable VpnServerConfigBean vpnServerConfigBean) {
        this.vpnServerInfo = vpnServerConfigBean;
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.f69451id);
        parcel.writeString(this.type);
        parcel.writeString(this.vendors);
        parcel.writeString(this.name);
        parcel.writeString(this.status);
        parcel.writeString(this.serverIP);
        parcel.writeString(this.serverDNS);
        parcel.writeString(this.vpnServer);
        VpnServerConfigBean vpnServerConfigBean = this.vpnServerInfo;
        if (vpnServerConfigBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            vpnServerConfigBean.writeToParcel(parcel, i10);
        }
        parcel.writeString(this.username);
        parcel.writeString(this.password);
        parcel.writeString(this.cert);
        parcel.writeString(this.md5);
        parcel.writeString(this.filename);
        parcel.writeString(this.encryption);
        ClientIpSecBean clientIpSecBean = this.ipSec;
        if (clientIpSecBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            clientIpSecBean.writeToParcel(parcel, i10);
        }
        Boolean bool = this.natEnable;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.privateKey);
        parcel.writeString(this.address);
        parcel.writeString(this.firstDnsServer);
        parcel.writeString(this.secondaryDnsServer);
        Integer num = this.mtuSize;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.publicKey);
        parcel.writeString(this.allowIps);
        parcel.writeString(this.endpointAddress);
        Integer num2 = this.endpointPort;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.keepAlive;
        if (num3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(num3.intValue());
    }
}
