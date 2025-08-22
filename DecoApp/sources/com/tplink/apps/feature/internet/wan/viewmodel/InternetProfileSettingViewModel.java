package com.tplink.apps.feature.internet.wan.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.internet.wan.model.IPInfo;
import com.tplink.apps.data.internet.wan.model.IPTVInfo;
import com.tplink.apps.data.internet.wan.model.IPv4Info;
import com.tplink.apps.data.internet.wan.model.IPv4Lan;
import com.tplink.apps.data.internet.wan.model.IPv4Wan;
import com.tplink.apps.data.internet.wan.model.IPv6Info;
import com.tplink.apps.data.internet.wan.model.IPv6Lan;
import com.tplink.apps.data.internet.wan.model.IPv6Wan;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.MacClone;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.UserInfo;
import com.tplink.apps.data.internet.wan.model.VlanInfo;
import com.tplink.apps.data.internet.wan.model.e;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import gm.l;
import io.reactivex.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vd.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00012\u00020\u0001:\u0002Ø\u0001B\u001d\u0012\b\u0010Õ\u0001\u001a\u00030Ô\u0001\u0012\b\u0010 \u0001\u001a\u00030\u0001¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001c\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u001c\u0010\u000f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0006\u0010\u0017\u001a\u00020\u0016J\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0018J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018J\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0018J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018J\u0006\u0010\u001f\u001a\u00020\u0013J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u0018J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018J\u000e\u0010$\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0004J\u000e\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u0013J\u0006\u0010'\u001a\u00020\u0016J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00192\u0006\u0010(\u001a\u00020\u0004J\u0006\u0010*\u001a\u00020\u0002J\b\u0010+\u001a\u0004\u0018\u00010\u0007J\b\u0010-\u001a\u0004\u0018\u00010,J\u0010\u0010/\u001a\u00020\u00162\b\u0010.\u001a\u0004\u0018\u00010\u0002J\u000e\u00101\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u0004J\u000e\u00103\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0004J\u0006\u00104\u001a\u00020\u0004J\u0006\u00105\u001a\u00020\u0004J\u0018\u00108\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00042\b\u00107\u001a\u0004\u0018\u00010\u0007J\u0018\u0010:\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00042\b\u00109\u001a\u0004\u0018\u00010,J\u0018\u0010=\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00042\b\u0010<\u001a\u0004\u0018\u00010;J\u0018\u0010@\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00042\b\u0010?\u001a\u0004\u0018\u00010>J\u0018\u0010B\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00042\b\u0010A\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010E\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00042\b\u0010D\u001a\u0004\u0018\u00010CJ\u0006\u0010F\u001a\u00020\u0004J\u0006\u0010G\u001a\u00020\u0004J\u0006\u0010H\u001a\u00020\u0004J\u0006\u0010I\u001a\u00020\u0004J\u0006\u0010J\u001a\u00020\u0004J\u0006\u0010K\u001a\u00020\u0004J\b\u0010L\u001a\u0004\u0018\u00010\u000bJ\b\u0010M\u001a\u0004\u0018\u00010;J\b\u0010N\u001a\u0004\u0018\u00010>J\u0006\u0010O\u001a\u00020\u0004J\u0006\u0010P\u001a\u00020\u0004J\u0006\u0010Q\u001a\u00020\u0004J\u0006\u0010R\u001a\u00020\u0004J\u0006\u0010S\u001a\u00020\u0004J\u0006\u0010T\u001a\u00020\u0004J\u0006\u0010U\u001a\u00020\u0004J\u0006\u0010V\u001a\u00020\u0004J\u0006\u0010W\u001a\u00020\u0004J\u0006\u0010X\u001a\u00020\u0004J\u0006\u0010Y\u001a\u00020\u0004J\u0006\u0010Z\u001a\u00020\u0004J\u0006\u0010[\u001a\u00020\u0004J\u0006\u0010\\\u001a\u00020\u0004J\u0006\u0010]\u001a\u00020\u0016J\u0006\u0010^\u001a\u00020\u0016J\u000e\u0010`\u001a\u00020\u00162\u0006\u0010_\u001a\u00020\u0004J\u000e\u0010b\u001a\u00020\u00162\u0006\u0010a\u001a\u00020\u000bJ\b\u0010d\u001a\u0004\u0018\u00010cJ\u0010\u0010e\u001a\u00020\u00042\b\u0010<\u001a\u0004\u0018\u00010;J\u0010\u0010f\u001a\u00020\u00042\b\u0010?\u001a\u0004\u0018\u00010>J\u000e\u0010h\u001a\u00020\u00042\u0006\u0010g\u001a\u00020\u0004J\u0010\u0010i\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ3\u0010n\u001a\u00020\u00042\u0006\u0010j\u001a\u00020\u00042\b\u0010k\u001a\u0004\u0018\u00010\u000b2\b\u0010l\u001a\u0004\u0018\u00010\u000b2\b\u0010m\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bn\u0010oJ?\u0010u\u001a\u00020\u00042\u0006\u0010p\u001a\u00020\u000b2\u0006\u0010q\u001a\u00020\u000b2\u0006\u0010r\u001a\u00020\u00042\u0006\u0010s\u001a\u00020\u000b2\u0006\u0010t\u001a\u00020\u000b2\b\u0010m\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bu\u0010vJI\u0010|\u001a\u00020\u00042\b\u0010w\u001a\u0004\u0018\u00010\u000b2\b\u0010x\u001a\u0004\u0018\u00010\u000b2\b\u0010y\u001a\u0004\u0018\u00010\u000b2\b\u0010z\u001a\u0004\u0018\u00010\u000b2\b\u0010{\u001a\u0004\u0018\u00010\u000b2\b\u0010m\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b|\u0010}Jr\u0010\u0001\u001a\u00020\u00042\b\u0010p\u001a\u0004\u0018\u00010\u000b2\b\u0010q\u001a\u0004\u0018\u00010\u000b2\b\u0010~\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u00020\u000b2\b\u0010w\u001a\u0004\u0018\u00010\u000b2\b\u0010x\u001a\u0004\u0018\u00010\u000b2\b\u0010y\u001a\u0004\u0018\u00010\u000b2\b\u0010z\u001a\u0004\u0018\u00010\u000b2\b\u0010{\u001a\u0004\u0018\u00010\u000b2\b\u0010m\u001a\u0004\u0018\u00010\u0013¢\u0006\u0006\b\u0001\u0010\u0001J\u001b\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u00042\t\u0010\u0001\u001a\u0004\u0018\u00010\u000bJ\u001b\u0010\u0001\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0017\u0010\u0001\u001a\u00020\u00042\u0006\u0010z\u001a\u00020\u000b2\u0006\u0010{\u001a\u00020\u000bJ:\u0010\u0001\u001a\u00020\u00042\t\u0010\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010\u0001\u001a\u00020\u00132\u0007\u0010\u0001\u001a\u00020\u0013J\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0019J\u0012\u0010\u0001\u001a\u00020\u00042\t\u0010\u0001\u001a\u0004\u0018\u00010,J\u0017\u0010\u0001\u001a\u00020\u00042\u0006\u0010z\u001a\u00020\u000b2\u0006\u0010{\u001a\u00020\u000bJl\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\u00042\u0006\u0010p\u001a\u00020\u000b2\u0006\u0010q\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\u00042\t\u0010\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u000bJ\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004R\u0018\u0010 \u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R \u0010¤\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040¡\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001e\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040¡\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010£\u0001R$\u0010¨\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190¡\u00018\u0002X\u0004¢\u0006\b\n\u0006\b§\u0001\u0010£\u0001R\u001e\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040¡\u00018\u0002X\u0004¢\u0006\b\n\u0006\b©\u0001\u0010£\u0001R\u001e\u0010¬\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130¡\u00018\u0002X\u0004¢\u0006\b\n\u0006\b«\u0001\u0010£\u0001R\u001e\u0010®\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130¡\u00018\u0002X\u0004¢\u0006\b\n\u0006\b­\u0001\u0010£\u0001R\u001e\u0010°\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130¡\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010£\u0001R\u0018\u0010²\u0001\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010\u000fR\u0017\u00100\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b³\u0001\u0010]R\u0018\u0010µ\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b´\u0001\u0010]R\u001b\u0010¸\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001b\u0010»\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001b\u0010¾\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001a\u0010É\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b`\u0010È\u0001R\u0018\u0010Ë\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bÊ\u0001\u0010]R\u0018\u0010Í\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bÌ\u0001\u0010]R\u0018\u0010Ï\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bÎ\u0001\u0010]R\u0018\u0010Ñ\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bÐ\u0001\u0010]R\u0018\u0010Ò\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010]R\u0017\u0010Ó\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010]¨\u0006Ù\u0001"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "L", "", "enableDial", "M", "Lcom/tplink/apps/data/internet/wan/model/IPv4Wan;", "iPv4WanBean", "B", "G", "", "connectType", "F", "H", "I", "K", "J", "z", "", "mtuMax", "E", "Lkotlin/d1;", "m0", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/apps/data/internet/wan/model/a;", "b0", "Q", "k0", "R", "j0", "T", "X", "h0", "needCheck", "U0", "newPageState", "V0", "W0", "isFirstConnectType", "S", "g0", "d0", "Lcom/tplink/apps/data/internet/wan/model/IPv6Info;", "e0", "profile", "Z0", "isCreateProfile", "Y0", "isReadOnly", "a1", "o0", "H0", "dataChanged", "iPv4Wan", "b1", "iPv6Info", "c1", "Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "vlanInfo", "g1", "Lcom/tplink/apps/data/internet/wan/model/MacClone;", "macClone", "e1", "profileName", "f1", "Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;", "iptvInfo", "d1", "U", "W", "l0", "c0", "i0", "Y", "O", "P", "N", "I0", "z0", "r0", "q0", "p0", "F0", "J0", "M0", "L0", "P0", "O0", "C0", "B0", "D0", "Z", "Q0", "isDial", "t", "profileId", "X0", "Lcom/tplink/apps/data/internet/wan/model/e;", "f0", "N0", "A0", "enablePing", "x0", "n0", "enableAutoDNS", "primaryDns", "secondaryDns", "mtuSize", "t0", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Z", "username", "password", "advancedEnable", "serverName", "serviceName", "E0", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Z", "ip", "mask", "gateway", "primaryDNS", "secondaryDNS", "K0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Z", "vpnServer", "secondaryInetConnType", "y0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Z", "autoAftrType", "afterName", "s0", "u0", "C", "subMask", "wanPrimaryDns", "wanSecondaryDns", "firstDnsErrorCode", "secondDnsErrorCode", "A", "V", "iPv6InfoBean", "w0", "D", "ipv6Enable", "inetConnType", "ipv6AddrType", "isShareIpv4", "isAutoDNS", "priDNS", "secDNS", "prefixDelegt", "asgType", "G0", "v0", "y", "Lu4/a;", "c", "Lu4/a;", "multiWanRepository", "Landroidx/lifecycle/f0;", "d", "Landroidx/lifecycle/f0;", "mProfileSaveEvent", "e", "mFinishSettingEvent", "f", "mMacClientsData", "g", "mDataChangeEvent", "h", "mPageStateChangeEvent", "i", "ipv4InputInvalidLiveData", "j", "ipv6InputInvalidLiveData", "k", "mProfileSaveErrorCode", "l", "m", "isProfileReadOnly", "n", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "oriProfile", "o", "Lcom/tplink/apps/data/internet/wan/model/IPv4Wan;", "cacheIPv4Wan", "p", "Lcom/tplink/apps/data/internet/wan/model/IPv6Info;", "cacheIPv6Info", "q", "Ljava/lang/String;", "cacheProfileName", "r", "Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "cacheVlanInfo", "s", "Lcom/tplink/apps/data/internet/wan/model/MacClone;", "cacheMacClone", "Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;", "cacheIptvInfo", "u", "ipv4WanChanged", "v", "ipv6InfoChanged", "w", "vlanInfoChanged", "x", "macCloneChanged", "profileNameChanged", "iptvInfoChanged", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lu4/a;)V", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class InternetProfileSettingViewModel extends BaseSavedStateViewModel {
    @NotNull
    public static final a A = new a((u) null);
    public static final int B = 1500;
    public static final int C = 1492;
    public static final int D = 1420;
    public static final int E = 1460;
    public static final int F = 576;
    public static final int G = 1480;
    public static final int H = 8848;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final u4.a f31618c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final f0<Boolean> f31619d = new SingleLiveEvent();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final f0<Boolean> f31620e = new SingleLiveEvent();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final f0<List<com.tplink.apps.data.internet.wan.model.a>> f31621f = new SingleLiveEvent();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f31622g = new SingleLiveEvent();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final f0<Integer> f31623h = new SingleLiveEvent();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final f0<Integer> f31624i = new SingleLiveEvent();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final f0<Integer> f31625j = new SingleLiveEvent();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f31626k = 1;

    /* renamed from: l  reason: collision with root package name */
    private boolean f31627l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f31628m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private InternetMultiWanProfile f31629n;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public IPv4Wan f31630o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private IPv6Info f31631p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private String f31632q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private VlanInfo f31633r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private MacClone f31634s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private IPTVInfo f31635t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f31636u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f31637v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f31638w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f31639x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f31640y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f31641z;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel$a;", "", "", "MUT_SIZE_DEFAULT_PPPOE", "I", "MUT_SIZE_MAX_DYNAMIC_STATIC_IP", "MUT_SIZE_MAX_L2TP", "MUT_SIZE_MAX_PPPOE", "MUT_SIZE_MAX_PPTP", "MUT_SIZE_MIN", "SYNC_IPV4_PPPOE_ERROR", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InternetProfileSettingViewModel(@NotNull m0 m0Var, @NotNull u4.a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "multiWanRepository");
        this.f31618c = aVar;
    }

    private final boolean B(IPv4Wan iPv4Wan) {
        f0<Integer> f0Var;
        int i10;
        int i11;
        if (!kotlin.jvm.internal.f0.g(iPv4Wan.isEnableAutoDNS(), Boolean.TRUE) && iPv4Wan.getIpInfo() != null) {
            IPInfo ipInfo = iPv4Wan.getIpInfo();
            String str = null;
            String mask = ipInfo != null ? ipInfo.getMask() : null;
            IPInfo ipInfo2 = iPv4Wan.getIpInfo();
            String primaryDNS = ipInfo2 != null ? ipInfo2.getPrimaryDNS() : null;
            IPInfo ipInfo3 = iPv4Wan.getIpInfo();
            if (ipInfo3 != null) {
                str = ipInfo3.getSecondaryDNS();
            }
            String str2 = str;
            if (!b.j(primaryDNS) || !b.i(primaryDNS) || !b.e(primaryDNS)) {
                f0Var = this.f31624i;
                i10 = 1;
            } else {
                if (!TextUtils.isEmpty(str2) && !b.e(str2)) {
                    f0Var = this.f31624i;
                    i11 = 2;
                } else if (kotlin.jvm.internal.f0.g(primaryDNS, str2)) {
                    f0Var = this.f31624i;
                    i11 = 32;
                } else if (A(mask, primaryDNS, str2, 27, 28)) {
                    return false;
                }
                i10 = Integer.valueOf(i11);
            }
            f0Var.q(i10);
            return false;
        }
        return E(iPv4Wan, 1500);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000b, code lost:
        r0 = (r0 = r0.getIpv4Info()).getWanInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean E(com.tplink.apps.data.internet.wan.model.IPv4Wan r4, int r5) {
        /*
            r3 = this;
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r3.f31629n
            r1 = 0
            if (r0 == 0) goto L_0x001c
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            if (r0 == 0) goto L_0x001c
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            if (r0 == 0) goto L_0x001c
            java.lang.Boolean r0 = r0.getSupportMtuSize()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            goto L_0x001d
        L_0x001c:
            r0 = r1
        L_0x001d:
            if (r0 == 0) goto L_0x004f
            if (r4 == 0) goto L_0x004f
            java.lang.Integer r0 = r4.getMtuSize()
            if (r0 == 0) goto L_0x0043
            java.lang.Integer r0 = r4.getMtuSize()
            kotlin.jvm.internal.f0.m(r0)
            int r0 = r0.intValue()
            r2 = 576(0x240, float:8.07E-43)
            if (r0 < r2) goto L_0x0043
            java.lang.Integer r4 = r4.getMtuSize()
            kotlin.jvm.internal.f0.m(r4)
            int r4 = r4.intValue()
            if (r4 <= r5) goto L_0x004f
        L_0x0043:
            androidx.lifecycle.f0<java.lang.Integer> r4 = r3.f31624i
            r5 = 34
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.q(r5)
            return r1
        L_0x004f:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.E(com.tplink.apps.data.internet.wan.model.IPv4Wan, int):boolean");
    }

    private final boolean F(IPv4Wan iPv4Wan, String str) {
        int i10;
        f0<Integer> f0Var;
        int i11;
        if (!(iPv4Wan == null || str == null)) {
            if (!H(iPv4Wan)) {
                return false;
            }
            if (!kotlin.jvm.internal.f0.g(iPv4Wan.isEnableAutoDNS(), Boolean.TRUE) && iPv4Wan.getIpInfo() != null) {
                IPInfo ipInfo = iPv4Wan.getIpInfo();
                kotlin.jvm.internal.f0.m(ipInfo);
                String mask = ipInfo.getMask();
                IPInfo ipInfo2 = iPv4Wan.getIpInfo();
                kotlin.jvm.internal.f0.m(ipInfo2);
                String primaryDNS = ipInfo2.getPrimaryDNS();
                IPInfo ipInfo3 = iPv4Wan.getIpInfo();
                kotlin.jvm.internal.f0.m(ipInfo3);
                String secondaryDNS = ipInfo3.getSecondaryDNS();
                if (!b.j(primaryDNS) || !b.i(primaryDNS) || !b.e(primaryDNS)) {
                    f0Var = this.f31624i;
                    i10 = 1;
                } else {
                    if (!TextUtils.isEmpty(secondaryDNS) && !b.e(secondaryDNS)) {
                        f0Var = this.f31624i;
                        i11 = 2;
                    } else if (kotlin.jvm.internal.f0.g(primaryDNS, secondaryDNS)) {
                        f0Var = this.f31624i;
                        i11 = 32;
                    } else if (A(mask, primaryDNS, secondaryDNS, 27, 28)) {
                        return false;
                    }
                    i10 = Integer.valueOf(i11);
                }
                f0Var.q(i10);
                return false;
            }
        }
        return E(iPv4Wan, 1492);
    }

    private final boolean G(IPv4Wan iPv4Wan) {
        f0<Integer> f0Var;
        int i10;
        Integer valueOf;
        String str;
        String mask;
        if (iPv4Wan.getIpInfo() != null) {
            IPInfo ipInfo = iPv4Wan.getIpInfo();
            kotlin.jvm.internal.f0.m(ipInfo);
            String ip2 = ipInfo.getIp();
            IPInfo ipInfo2 = iPv4Wan.getIpInfo();
            kotlin.jvm.internal.f0.m(ipInfo2);
            String mask2 = ipInfo2.getMask();
            IPInfo ipInfo3 = iPv4Wan.getIpInfo();
            kotlin.jvm.internal.f0.m(ipInfo3);
            String gateway = ipInfo3.getGateway();
            IPInfo ipInfo4 = iPv4Wan.getIpInfo();
            kotlin.jvm.internal.f0.m(ipInfo4);
            String primaryDNS = ipInfo4.getPrimaryDNS();
            IPInfo ipInfo5 = iPv4Wan.getIpInfo();
            kotlin.jvm.internal.f0.m(ipInfo5);
            String secondaryDNS = ipInfo5.getSecondaryDNS();
            if (!b.j(ip2) || !b.i(ip2)) {
                f0Var = this.f31624i;
                i10 = 3;
                valueOf = Integer.valueOf(i10);
            } else {
                int i11 = 4;
                if (b.j(mask2) && b.r(mask2) && b.s(mask2)) {
                    if (!b.j(gateway) || !b.i(gateway)) {
                        f0Var = this.f31624i;
                        i10 = 5;
                        valueOf = Integer.valueOf(i10);
                    } else {
                        i11 = 6;
                        if (b.j(primaryDNS) && b.i(primaryDNS) && b.e(primaryDNS)) {
                            if (TextUtils.isEmpty(secondaryDNS) || b.e(secondaryDNS)) {
                                IPv4Lan K = this.f31618c.K();
                                if (K != null) {
                                    IPInfo ipInfo6 = K.getIpInfo();
                                    String str2 = "";
                                    if (ipInfo6 == null || (str = ipInfo6.getIp()) == null) {
                                        str = str2;
                                    }
                                    IPInfo ipInfo7 = K.getIpInfo();
                                    if (!(ipInfo7 == null || (mask = ipInfo7.getMask()) == null)) {
                                        str2 = mask;
                                    }
                                    if (TextUtils.isEmpty(str2) || b.a(mask2) < b.a(str2)) {
                                        str2 = mask2;
                                    }
                                    if ((b.a(ip2) & b.a(str2)) == (b.a(str) & b.a(str2))) {
                                        f0Var = this.f31624i;
                                        i10 = 22;
                                        valueOf = Integer.valueOf(i10);
                                    }
                                }
                                if (kotlin.jvm.internal.f0.g(primaryDNS, secondaryDNS)) {
                                    f0Var = this.f31624i;
                                    i10 = 31;
                                    valueOf = Integer.valueOf(i10);
                                } else if (A(mask2, primaryDNS, secondaryDNS, 25, 26)) {
                                    return false;
                                } else {
                                    b.a(ip2);
                                    b.a(mask2);
                                    b.a(gateway);
                                    b.a(mask2);
                                }
                            } else {
                                f0Var = this.f31624i;
                                i10 = 7;
                                valueOf = Integer.valueOf(i10);
                            }
                        }
                    }
                }
                f0Var = this.f31624i;
                valueOf = Integer.valueOf(i11);
            }
            f0Var.q(valueOf);
            return false;
        }
        return E(iPv4Wan, 1500);
    }

    private final boolean H(IPv4Wan iPv4Wan) {
        f0<Integer> f0Var;
        int i10;
        if ((iPv4Wan != null ? iPv4Wan.getUserInfo() : null) == null) {
            return true;
        }
        UserInfo userInfo = iPv4Wan.getUserInfo();
        kotlin.jvm.internal.f0.m(userInfo);
        String username = userInfo.getUsername();
        UserInfo userInfo2 = iPv4Wan.getUserInfo();
        kotlin.jvm.internal.f0.m(userInfo2);
        String password = userInfo2.getPassword();
        if (!TextUtils.isEmpty(username) && xd.b.d(username) > 255) {
            f0Var = this.f31624i;
            i10 = 8;
        } else if (TextUtils.isEmpty(password) || xd.b.d(password) <= 255) {
            return true;
        } else {
            f0Var = this.f31624i;
            i10 = 9;
        }
        f0Var.q(Integer.valueOf(i10));
        return false;
    }

    private final boolean I(IPv4Wan iPv4Wan, String str) {
        if (!(iPv4Wan == null || str == null)) {
            if (!K(iPv4Wan)) {
                return false;
            }
            if (kotlin.jvm.internal.f0.g("static_ip", iPv4Wan.getSecondaryConnection()) && !J(iPv4Wan)) {
                return false;
            }
        }
        return E(iPv4Wan, kotlin.jvm.internal.f0.g(iPv4Wan != null ? iPv4Wan.getWanConnectType() : null, "pptp") ? 1420 : 1460);
    }

    private final boolean J(IPv4Wan iPv4Wan) {
        f0<Integer> f0Var;
        int i10;
        int valueOf;
        String str;
        String mask;
        if (iPv4Wan.getConnectionInfo() == null) {
            return true;
        }
        IPInfo connectionInfo = iPv4Wan.getConnectionInfo();
        kotlin.jvm.internal.f0.m(connectionInfo);
        String ip2 = connectionInfo.getIp();
        IPInfo connectionInfo2 = iPv4Wan.getConnectionInfo();
        kotlin.jvm.internal.f0.m(connectionInfo2);
        String mask2 = connectionInfo2.getMask();
        IPInfo connectionInfo3 = iPv4Wan.getConnectionInfo();
        kotlin.jvm.internal.f0.m(connectionInfo3);
        String gateway = connectionInfo3.getGateway();
        IPInfo connectionInfo4 = iPv4Wan.getConnectionInfo();
        kotlin.jvm.internal.f0.m(connectionInfo4);
        String primaryDNS = connectionInfo4.getPrimaryDNS();
        IPInfo connectionInfo5 = iPv4Wan.getConnectionInfo();
        kotlin.jvm.internal.f0.m(connectionInfo5);
        String secondaryDNS = connectionInfo5.getSecondaryDNS();
        if (!b.j(ip2) || !b.i(ip2)) {
            f0Var = this.f31624i;
            i10 = 17;
            valueOf = Integer.valueOf(i10);
        } else if (!b.j(mask2) || !b.r(mask2) || !b.s(mask2)) {
            f0Var = this.f31624i;
            i10 = 18;
            valueOf = Integer.valueOf(i10);
        } else if (!b.j(gateway) || !b.i(gateway)) {
            f0Var = this.f31624i;
            i10 = 19;
            valueOf = Integer.valueOf(i10);
        } else if (!b.j(primaryDNS) || !b.i(primaryDNS) || !b.e(primaryDNS)) {
            f0Var = this.f31624i;
            valueOf = 20;
        } else if (TextUtils.isEmpty(secondaryDNS) || b.e(secondaryDNS)) {
            IPv4Lan K = this.f31618c.K();
            if (K != null) {
                IPInfo ipInfo = K.getIpInfo();
                String str2 = "";
                if (ipInfo == null || (str = ipInfo.getIp()) == null) {
                    str = str2;
                }
                IPInfo ipInfo2 = K.getIpInfo();
                if (!(ipInfo2 == null || (mask = ipInfo2.getMask()) == null)) {
                    str2 = mask;
                }
                if (TextUtils.isEmpty(str2) || b.a(mask2) < b.a(str2)) {
                    str2 = mask2;
                }
                if ((b.a(ip2) & b.a(str2)) == (b.a(str) & b.a(str2))) {
                    f0Var = this.f31624i;
                    i10 = 23;
                    valueOf = Integer.valueOf(i10);
                }
            }
            if (!kotlin.jvm.internal.f0.g(primaryDNS, secondaryDNS)) {
                return !A(mask2, primaryDNS, secondaryDNS, 29, 30);
            }
            f0Var = this.f31624i;
            i10 = 33;
            valueOf = Integer.valueOf(i10);
        } else {
            f0Var = this.f31624i;
            i10 = 21;
            valueOf = Integer.valueOf(i10);
        }
        f0Var.q(valueOf);
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0088, code lost:
        if (vd.b.v(r10) != false) goto L_0x008b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean K(com.tplink.apps.data.internet.wan.model.IPv4Wan r10) {
        /*
            r9 = this;
            if (r10 == 0) goto L_0x0007
            com.tplink.apps.data.internet.wan.model.UserInfo r0 = r10.getUserInfo()
            goto L_0x0008
        L_0x0007:
            r0 = 0
        L_0x0008:
            r1 = 1
            if (r0 == 0) goto L_0x008b
            com.tplink.apps.data.internet.wan.model.UserInfo r0 = r10.getUserInfo()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getUsername()
            com.tplink.apps.data.internet.wan.model.UserInfo r2 = r10.getUserInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getPassword()
            com.tplink.apps.data.internet.wan.model.UserInfo r10 = r10.getUserInfo()
            kotlin.jvm.internal.f0.m(r10)
            java.lang.String r10 = r10.getVpnServer()
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            if (r3 != 0) goto L_0x0049
            long r7 = xd.b.d(r0)
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0049
            androidx.lifecycle.f0<java.lang.Integer> r10 = r9.f31624i
            r0 = 14
        L_0x0041:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x0045:
            r10.q(r0)
            return r6
        L_0x0049:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L_0x005c
            long r2 = xd.b.d(r2)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x005c
            androidx.lifecycle.f0<java.lang.Integer> r10 = r9.f31624i
            r0 = 15
            goto L_0x0041
        L_0x005c:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            r2 = 16
            if (r0 == 0) goto L_0x006b
        L_0x0064:
            androidx.lifecycle.f0<java.lang.Integer> r10 = r9.f31624i
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            goto L_0x0045
        L_0x006b:
            if (r10 == 0) goto L_0x0076
            int r0 = r10.length()
            if (r0 != 0) goto L_0x0074
            goto L_0x0076
        L_0x0074:
            r0 = r6
            goto L_0x0077
        L_0x0076:
            r0 = r1
        L_0x0077:
            if (r0 != 0) goto L_0x0064
            long r3 = xd.b.d(r10)
            r7 = 63
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 <= 0) goto L_0x0084
            goto L_0x0064
        L_0x0084:
            boolean r10 = vd.b.v(r10)
            if (r10 != 0) goto L_0x008b
            goto L_0x0064
        L_0x008b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.K(com.tplink.apps.data.internet.wan.model.IPv4Wan):boolean");
    }

    private final InternetMultiWanProfile L() {
        String str;
        ProfileInfo profileInfo;
        InternetMultiWanProfile internetMultiWanProfile = this.f31629n;
        if (internetMultiWanProfile == null || (profileInfo = internetMultiWanProfile.getProfileInfo()) == null || (str = profileInfo.getProfileId()) == null) {
            str = "";
        }
        InternetMultiWanProfile internetMultiWanProfile2 = new InternetMultiWanProfile(new ProfileInfo(str, (String) null, (String) null, (String) null, 14, (u) null), (VlanInfo) null, (MacClone) null, (IPv4Info) null, (IPv6Info) null, (IPTVInfo) null, 62, (u) null);
        if (this.f31640y) {
            ProfileInfo profileInfo2 = internetMultiWanProfile2.getProfileInfo();
            kotlin.jvm.internal.f0.m(profileInfo2);
            profileInfo2.setProfileName(this.f31632q);
        }
        if (this.f31636u) {
            internetMultiWanProfile2.setIpv4Info(new IPv4Info(this.f31630o, (IPv4Lan) null, 2, (u) null));
        }
        if (this.f31637v) {
            internetMultiWanProfile2.setIpv6Info(this.f31631p);
        }
        if (this.f31638w) {
            internetMultiWanProfile2.setVlanInfo(this.f31633r);
        }
        if (this.f31639x) {
            internetMultiWanProfile2.setMacClone(this.f31634s);
        }
        if (this.f31641z) {
            internetMultiWanProfile2.setIptvInfo(this.f31635t);
        }
        return internetMultiWanProfile2;
    }

    private final InternetMultiWanProfile M(boolean z10) {
        if (!z10) {
            return new InternetMultiWanProfile(new ProfileInfo((String) null, this.f31632q, "custom", (String) null, 9, (u) null), (VlanInfo) null, (MacClone) null, (IPv4Info) null, (IPv6Info) null, this.f31635t, 30, (u) null);
        }
        ProfileInfo profileInfo = new ProfileInfo((String) null, this.f31632q, "custom", (String) null, 9, (u) null);
        IPv4Info iPv4Info = new IPv4Info(this.f31630o, (IPv4Lan) null, 2, (u) null);
        IPv6Info iPv6Info = this.f31631p;
        if (iPv6Info == null) {
            iPv6Info = new IPv6Info(Boolean.FALSE, (IPv6Wan) null, (IPv6Lan) null, 6, (u) null);
        }
        IPv6Info iPv6Info2 = iPv6Info;
        VlanInfo vlanInfo = this.f31633r;
        if (vlanInfo == null) {
            vlanInfo = new VlanInfo(Boolean.FALSE, (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, 30, (u) null);
        }
        VlanInfo vlanInfo2 = vlanInfo;
        MacClone macClone = this.f31634s;
        if (macClone == null) {
            macClone = new MacClone(Boolean.FALSE, (String) null, (String) null, 6, (u) null);
        }
        return new InternetMultiWanProfile(profileInfo, vlanInfo2, macClone, iPv4Info, iPv6Info2, new IPTVInfo((Boolean) null, (Boolean) null, "nat", (Integer) null, (Integer) null, (Boolean) null, (List) null, 123, (u) null));
    }

    /* access modifiers changed from: private */
    public static final void R0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void S0(InternetProfileSettingViewModel internetProfileSettingViewModel) {
        kotlin.jvm.internal.f0.p(internetProfileSettingViewModel, "this$0");
        internetProfileSettingViewModel.f31619d.n(Boolean.TRUE);
        internetProfileSettingViewModel.U0(false);
    }

    /* access modifiers changed from: private */
    public static final void T0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void a0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g u(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w(InternetProfileSettingViewModel internetProfileSettingViewModel) {
        kotlin.jvm.internal.f0.p(internetProfileSettingViewModel, "this$0");
        internetProfileSettingViewModel.f31619d.n(Boolean.TRUE);
        internetProfileSettingViewModel.U0(false);
    }

    /* access modifiers changed from: private */
    public static final void x(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean z(IPv4Wan iPv4Wan) {
        if (p0() && kotlin.jvm.internal.f0.g("auto", iPv4Wan.getAftrType())) {
            return true;
        }
        String aftrName = iPv4Wan.getAftrName();
        if (!TextUtils.isEmpty(aftrName)) {
            if (xd.b.d(aftrName) > 63) {
                this.f31624i.q(24);
                return false;
            } else if (b.t(aftrName)) {
                return true;
            }
        }
        this.f31624i.q(24);
        return false;
    }

    public final boolean A(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, int i11) {
        String str4;
        boolean z10;
        boolean z11;
        String mask;
        IPv4Lan K = this.f31618c.K();
        if (K == null) {
            return false;
        }
        IPInfo ipInfo = K.getIpInfo();
        String str5 = "";
        if (ipInfo == null || (str4 = ipInfo.getIp()) == null) {
            str4 = str5;
        }
        IPInfo ipInfo2 = K.getIpInfo();
        if (!(ipInfo2 == null || (mask = ipInfo2.getMask()) == null)) {
            str5 = mask;
        }
        if (!TextUtils.isEmpty(str5) && b.a(str) >= b.a(str5)) {
            str = str5;
        }
        int a10 = b.a(str2) & b.a(str);
        int a11 = b.a(str4) & b.a(str);
        if (a10 == a11) {
            this.f31624i.q(Integer.valueOf(i10));
            z10 = true;
        } else {
            z10 = false;
        }
        if (!TextUtils.isEmpty(str3)) {
            if ((b.a(str) & b.a(str3)) == a11) {
                this.f31624i.q(Integer.valueOf(i11));
                z11 = true;
                return !z10 || z11;
            }
        }
        z11 = false;
        if (!z10) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        r2 = r2.getMacClone();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean A0(@org.jetbrains.annotations.Nullable com.tplink.apps.data.internet.wan.model.MacClone r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.Boolean r1 = r6.getEnable()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r2 = r5.f31629n
            r3 = 0
            if (r2 == 0) goto L_0x0018
            com.tplink.apps.data.internet.wan.model.MacClone r2 = r2.getMacClone()
            if (r2 == 0) goto L_0x0018
            java.lang.Boolean r2 = r2.getEnable()
            goto L_0x0019
        L_0x0018:
            r2 = r3
        L_0x0019:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            r2 = 1
            if (r1 != 0) goto L_0x0021
            return r2
        L_0x0021:
            java.lang.Boolean r1 = r6.getEnable()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r4)
            if (r1 == 0) goto L_0x005b
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r1 = r5.f31629n
            if (r1 == 0) goto L_0x0040
            com.tplink.apps.data.internet.wan.model.MacClone r1 = r1.getMacClone()
            if (r1 == 0) goto L_0x0040
            java.lang.Boolean r1 = r1.getEnable()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r4)
            goto L_0x0041
        L_0x0040:
            r1 = r0
        L_0x0041:
            if (r1 == 0) goto L_0x005b
            java.lang.String r6 = r6.getMac()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r5.f31629n
            if (r0 == 0) goto L_0x0055
            com.tplink.apps.data.internet.wan.model.MacClone r0 = r0.getMacClone()
            if (r0 == 0) goto L_0x0055
            java.lang.String r3 = r0.getMac()
        L_0x0055:
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r3)
            r6 = r6 ^ r2
            return r6
        L_0x005b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.A0(com.tplink.apps.data.internet.wan.model.MacClone):boolean");
    }

    public final boolean B0() {
        return this.f31618c.G();
    }

    public final boolean C(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "primaryDNS");
        kotlin.jvm.internal.f0.p(str2, "secondaryDNS");
        if (!b.j(str) || !b.i(str)) {
            this.f31624i.q(1);
            return false;
        } else if (!b.e(str)) {
            this.f31624i.q(1);
            return false;
        } else if (!TextUtils.isEmpty(str2) && !b.e(str2)) {
            this.f31624i.q(2);
            return false;
        } else if (!kotlin.jvm.internal.f0.g(str, str2)) {
            return !A("", str, str2, 27, 28);
        } else {
            this.f31624i.q(32);
            return false;
        }
    }

    public final boolean C0() {
        return this.f31618c.w();
    }

    public final boolean D(@NotNull String str, @NotNull String str2) {
        f0<Integer> f0Var;
        int i10;
        kotlin.jvm.internal.f0.p(str, "primaryDNS");
        kotlin.jvm.internal.f0.p(str2, "secondaryDNS");
        if (!b.k(str)) {
            f0Var = this.f31625j;
            i10 = 10;
        } else if (!TextUtils.isEmpty(str2) && !b.k(str2)) {
            f0Var = this.f31625j;
            i10 = 11;
        } else if (!kotlin.jvm.internal.f0.g(str, str2)) {
            return true;
        } else {
            f0Var = this.f31625j;
            i10 = 32;
        }
        f0Var.q(Integer.valueOf(i10));
        return false;
    }

    public final boolean D0() {
        return this.f31618c.v();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0018, code lost:
        r0 = r0.getIpv4Info();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean E0(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, boolean r8, @org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.Nullable java.lang.Integer r11) {
        /*
            r5 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "password"
            kotlin.jvm.internal.f0.p(r7, r0)
            java.lang.String r0 = "serverName"
            kotlin.jvm.internal.f0.p(r9, r0)
            java.lang.String r0 = "serviceName"
            kotlin.jvm.internal.f0.p(r10, r0)
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r5.f31629n
            if (r0 == 0) goto L_0x0023
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            if (r0 == 0) goto L_0x0023
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            goto L_0x0024
        L_0x0023:
            r0 = 0
        L_0x0024:
            r1 = 1
            if (r0 != 0) goto L_0x0028
            return r1
        L_0x0028:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r5.f31629n
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.UserInfo r2 = r0.getUserInfo()
            if (r2 != 0) goto L_0x0042
            return r1
        L_0x0042:
            com.tplink.apps.data.internet.wan.model.UserInfo r2 = r0.getUserInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getUsername()
            java.lang.String r3 = ""
            if (r2 != 0) goto L_0x0052
            r2 = r3
        L_0x0052:
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 != 0) goto L_0x005a
            java.lang.String r3 = "********"
        L_0x005a:
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r2)
            if (r6 != 0) goto L_0x0061
            return r1
        L_0x0061:
            boolean r6 = kotlin.jvm.internal.f0.g(r7, r3)
            if (r6 != 0) goto L_0x0068
            return r1
        L_0x0068:
            boolean r6 = r5.F0()
            if (r6 == 0) goto L_0x00aa
            com.tplink.apps.data.internet.wan.model.ServiceInfo r6 = r0.getServiceInfo()
            if (r6 != 0) goto L_0x0075
            return r1
        L_0x0075:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r8)
            java.lang.Boolean r2 = r6.getEnable()
            boolean r7 = kotlin.jvm.internal.f0.g(r7, r2)
            if (r7 != 0) goto L_0x0084
            return r1
        L_0x0084:
            if (r8 == 0) goto L_0x0097
            java.lang.String r7 = r6.getServiceName()
            if (r7 == 0) goto L_0x0096
            java.lang.String r7 = r6.getServiceName()
            boolean r7 = kotlin.jvm.internal.f0.g(r10, r7)
            if (r7 != 0) goto L_0x0097
        L_0x0096:
            return r1
        L_0x0097:
            if (r8 == 0) goto L_0x00aa
            java.lang.String r7 = r6.getServerName()
            if (r7 == 0) goto L_0x00a9
            java.lang.String r6 = r6.getServerName()
            boolean r6 = kotlin.jvm.internal.f0.g(r9, r6)
            if (r6 != 0) goto L_0x00aa
        L_0x00a9:
            return r1
        L_0x00aa:
            java.lang.Integer r6 = r0.getMtuSize()
            if (r6 == 0) goto L_0x00b7
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r11)
            if (r6 != 0) goto L_0x00b7
            goto L_0x00b8
        L_0x00b7:
            r1 = 0
        L_0x00b8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.E0(java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.Integer):boolean");
    }

    public final boolean F0() {
        return this.f31618c.f();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x001d, code lost:
        r0 = r0.getIpv6Info();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean G0(boolean r4, @org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.lang.String r6, boolean r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull java.lang.String r9, boolean r10, @org.jetbrains.annotations.Nullable java.lang.String r11, @org.jetbrains.annotations.Nullable java.lang.String r12, boolean r13, @org.jetbrains.annotations.NotNull java.lang.String r14) {
        /*
            r3 = this;
            java.lang.String r0 = "inetConnType"
            kotlin.jvm.internal.f0.p(r5, r0)
            java.lang.String r0 = "ipv6AddrType"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "username"
            kotlin.jvm.internal.f0.p(r8, r0)
            java.lang.String r0 = "password"
            kotlin.jvm.internal.f0.p(r9, r0)
            java.lang.String r0 = "asgType"
            kotlin.jvm.internal.f0.p(r14, r0)
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r3.f31629n
            if (r0 == 0) goto L_0x0028
            com.tplink.apps.data.internet.wan.model.IPv6Info r0 = r0.getIpv6Info()
            if (r0 == 0) goto L_0x0028
            com.tplink.apps.data.internet.wan.model.IPv6Wan r0 = r0.getWanInfo()
            goto L_0x0029
        L_0x0028:
            r0 = 0
        L_0x0029:
            if (r0 != 0) goto L_0x002c
            return r4
        L_0x002c:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r3.f31629n
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv6Info r0 = r0.getIpv6Info()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Boolean r1 = r0.getEnable()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r1)
            r1 = 1
            if (r4 != 0) goto L_0x0048
            return r1
        L_0x0048:
            com.tplink.apps.data.internet.wan.model.IPv6Wan r4 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r4)
            java.lang.String r4 = r4.getWanConnectType()
            boolean r4 = kotlin.jvm.internal.f0.g(r5, r4)
            if (r4 != 0) goto L_0x005a
            return r1
        L_0x005a:
            java.lang.String r4 = "dynamic_ipv6"
            boolean r4 = kotlin.jvm.internal.f0.g(r5, r4)
            java.lang.String r2 = "pppoev6"
            if (r4 != 0) goto L_0x006a
            boolean r4 = kotlin.jvm.internal.f0.g(r5, r2)
            if (r4 == 0) goto L_0x0098
        L_0x006a:
            com.tplink.apps.data.internet.wan.model.IPv6Wan r4 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r4)
            java.lang.String r4 = r4.getAddressType()
            boolean r4 = kotlin.jvm.internal.f0.g(r6, r4)
            if (r4 != 0) goto L_0x007c
            return r1
        L_0x007c:
            boolean r4 = r3.P0()
            if (r4 == 0) goto L_0x0098
            com.tplink.apps.data.internet.wan.model.IPv6Wan r4 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r4)
            java.lang.Boolean r4 = r4.getEnablePrefixDelegation()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r13)
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r6)
            if (r4 != 0) goto L_0x0098
            return r1
        L_0x0098:
            boolean r4 = kotlin.jvm.internal.f0.g(r5, r2)
            if (r4 == 0) goto L_0x00e6
            com.tplink.apps.data.internet.wan.model.IPv6Wan r4 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r4)
            java.lang.Boolean r4 = r4.isEnableShareIPv4UserInfo()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r7)
            boolean r4 = kotlin.jvm.internal.f0.g(r6, r4)
            if (r4 != 0) goto L_0x00b4
            return r1
        L_0x00b4:
            if (r7 != 0) goto L_0x00e6
            com.tplink.apps.data.internet.wan.model.IPv6Wan r4 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r4)
            com.tplink.apps.data.internet.wan.model.UserInfo r4 = r4.getUserInfo()
            if (r4 != 0) goto L_0x00c4
            return r1
        L_0x00c4:
            com.tplink.apps.data.internet.wan.model.IPv6Wan r4 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r4)
            com.tplink.apps.data.internet.wan.model.UserInfo r4 = r4.getUserInfo()
            kotlin.jvm.internal.f0.m(r4)
            java.lang.String r4 = r4.getUsername()
            boolean r4 = kotlin.jvm.internal.f0.g(r8, r4)
            if (r4 != 0) goto L_0x00dd
            return r1
        L_0x00dd:
            java.lang.String r4 = "********"
            boolean r4 = kotlin.jvm.internal.f0.g(r9, r4)
            if (r4 != 0) goto L_0x00e6
            return r1
        L_0x00e6:
            java.lang.String r4 = "bridge"
            boolean r4 = kotlin.jvm.internal.f0.g(r5, r4)
            r5 = 0
            if (r4 != 0) goto L_0x0169
            com.tplink.apps.data.internet.wan.model.IPv6Wan r4 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r4)
            java.lang.Boolean r4 = r4.isEnableAutoDNS()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r10)
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r6)
            if (r4 != 0) goto L_0x0105
            return r1
        L_0x0105:
            com.tplink.apps.data.internet.wan.model.IPv6Wan r4 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r4)
            com.tplink.apps.data.internet.wan.model.IPInfo r4 = r4.getIpInfo()
            if (r4 != 0) goto L_0x0113
            return r1
        L_0x0113:
            if (r10 != 0) goto L_0x0146
            com.tplink.apps.data.internet.wan.model.IPv6Wan r4 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r4)
            com.tplink.apps.data.internet.wan.model.IPInfo r4 = r4.getIpInfo()
            kotlin.jvm.internal.f0.m(r4)
            java.lang.String r4 = r4.getPrimaryDNS()
            com.tplink.apps.data.internet.wan.model.IPv6Wan r6 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r6)
            com.tplink.apps.data.internet.wan.model.IPInfo r6 = r6.getIpInfo()
            kotlin.jvm.internal.f0.m(r6)
            java.lang.String r6 = r6.getSecondaryDNS()
            boolean r4 = kotlin.jvm.internal.f0.g(r11, r4)
            if (r4 == 0) goto L_0x0145
            boolean r4 = kotlin.jvm.internal.f0.g(r12, r6)
            if (r4 != 0) goto L_0x0146
        L_0x0145:
            return r1
        L_0x0146:
            boolean r4 = r3.P0()
            if (r4 == 0) goto L_0x0169
            com.tplink.apps.data.internet.wan.model.IPv6Lan r4 = r0.getLanInfo()
            if (r4 != 0) goto L_0x0153
            return r1
        L_0x0153:
            com.tplink.apps.data.internet.wan.model.IPv6Lan r4 = r0.getLanInfo()
            kotlin.jvm.internal.f0.m(r4)
            java.lang.String r4 = r4.getAssignedType()
            if (r4 == 0) goto L_0x0168
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r14)
            if (r4 != 0) goto L_0x0167
            goto L_0x0168
        L_0x0167:
            r1 = r5
        L_0x0168:
            return r1
        L_0x0169:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.G0(boolean, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, java.lang.String):boolean");
    }

    public final boolean H0() {
        return this.f31628m;
    }

    public final boolean I0() {
        return this.f31636u || this.f31637v || this.f31641z || this.f31638w || this.f31639x || this.f31640y;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
        r0 = (r0 = (r0 = r0.n()).getIpv4Info()).getWanInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean J0() {
        /*
            r1 = this;
            com.tplink.apps.data.internet.wan.model.e r0 = r1.f0()
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r0.n()
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            if (r0 == 0) goto L_0x001d
            java.lang.Boolean r0 = r0.isEnablePing()
            goto L_0x001e
        L_0x001d:
            r0 = 0
        L_0x001e:
            if (r0 == 0) goto L_0x0022
            r0 = 1
            goto L_0x0023
        L_0x0022:
            r0 = 0
        L_0x0023:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.J0():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getIpv4Info();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean K0(@org.jetbrains.annotations.Nullable java.lang.String r9, @org.jetbrains.annotations.Nullable java.lang.String r10, @org.jetbrains.annotations.Nullable java.lang.String r11, @org.jetbrains.annotations.Nullable java.lang.String r12, @org.jetbrains.annotations.Nullable java.lang.String r13, @org.jetbrains.annotations.Nullable java.lang.Integer r14) {
        /*
            r8 = this;
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r8.f31629n
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            goto L_0x0010
        L_0x000f:
            r0 = 0
        L_0x0010:
            r1 = 1
            if (r0 != 0) goto L_0x0014
            return r1
        L_0x0014:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r8.f31629n
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r0.getIpInfo()
            if (r2 != 0) goto L_0x002e
            return r1
        L_0x002e:
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r0.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getIp()
            java.lang.String r3 = ""
            if (r2 != 0) goto L_0x003e
            r2 = r3
        L_0x003e:
            com.tplink.apps.data.internet.wan.model.IPInfo r4 = r0.getIpInfo()
            kotlin.jvm.internal.f0.m(r4)
            java.lang.String r4 = r4.getMask()
            if (r4 != 0) goto L_0x004c
            r4 = r3
        L_0x004c:
            com.tplink.apps.data.internet.wan.model.IPInfo r5 = r0.getIpInfo()
            kotlin.jvm.internal.f0.m(r5)
            java.lang.String r5 = r5.getGateway()
            if (r5 != 0) goto L_0x005a
            r5 = r3
        L_0x005a:
            com.tplink.apps.data.internet.wan.model.IPInfo r6 = r0.getIpInfo()
            kotlin.jvm.internal.f0.m(r6)
            java.lang.String r6 = r6.getPrimaryDNS()
            if (r6 != 0) goto L_0x0068
            r6 = r3
        L_0x0068:
            com.tplink.apps.data.internet.wan.model.IPInfo r7 = r0.getIpInfo()
            kotlin.jvm.internal.f0.m(r7)
            java.lang.String r7 = r7.getSecondaryDNS()
            if (r7 != 0) goto L_0x0076
            goto L_0x0077
        L_0x0076:
            r3 = r7
        L_0x0077:
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r2)
            if (r9 != 0) goto L_0x007e
            return r1
        L_0x007e:
            boolean r9 = kotlin.jvm.internal.f0.g(r10, r4)
            if (r9 != 0) goto L_0x0085
            return r1
        L_0x0085:
            boolean r9 = kotlin.jvm.internal.f0.g(r11, r5)
            if (r9 != 0) goto L_0x008c
            return r1
        L_0x008c:
            boolean r9 = kotlin.jvm.internal.f0.g(r12, r6)
            if (r9 != 0) goto L_0x0093
            return r1
        L_0x0093:
            boolean r9 = kotlin.jvm.internal.f0.g(r13, r3)
            if (r9 != 0) goto L_0x009a
            return r1
        L_0x009a:
            java.lang.Integer r9 = r0.getMtuSize()
            if (r9 == 0) goto L_0x00a7
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r14)
            if (r9 != 0) goto L_0x00a7
            goto L_0x00a8
        L_0x00a7:
            r1 = 0
        L_0x00a8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.K0(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer):boolean");
    }

    public final boolean L0() {
        List<String> l10;
        e f02 = f0();
        if (f02 == null || (l10 = f02.l()) == null) {
            return false;
        }
        return !l10.isEmpty();
    }

    public final boolean M0() {
        InternetMultiWanProfile n10;
        IPv4Info ipv4Info;
        IPv4Wan wanInfo;
        Boolean supportMtuSize;
        e f02 = f0();
        if (f02 == null || (n10 = f02.n()) == null || (ipv4Info = n10.getIpv4Info()) == null || (wanInfo = ipv4Info.getWanInfo()) == null || (supportMtuSize = wanInfo.getSupportMtuSize()) == null) {
            return false;
        }
        return supportMtuSize.booleanValue();
    }

    @Nullable
    public final MacClone N() {
        return this.f31634s;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        r2 = r2.getVlanInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean N0(@org.jetbrains.annotations.Nullable com.tplink.apps.data.internet.wan.model.VlanInfo r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.Boolean r1 = r6.getEnable()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r2 = r5.f31629n
            r3 = 0
            if (r2 == 0) goto L_0x0018
            com.tplink.apps.data.internet.wan.model.VlanInfo r2 = r2.getVlanInfo()
            if (r2 == 0) goto L_0x0018
            java.lang.Boolean r2 = r2.getEnable()
            goto L_0x0019
        L_0x0018:
            r2 = r3
        L_0x0019:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            r2 = 1
            if (r1 != 0) goto L_0x0021
            return r2
        L_0x0021:
            java.lang.Boolean r1 = r6.getEnable()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r4)
            if (r1 == 0) goto L_0x0076
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r1 = r5.f31629n
            if (r1 == 0) goto L_0x0040
            com.tplink.apps.data.internet.wan.model.VlanInfo r1 = r1.getVlanInfo()
            if (r1 == 0) goto L_0x0040
            java.lang.Boolean r1 = r1.getEnable()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r4)
            goto L_0x0041
        L_0x0040:
            r1 = r0
        L_0x0041:
            if (r1 == 0) goto L_0x0076
            java.lang.Integer r1 = r6.getId()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r4 = r5.f31629n
            if (r4 == 0) goto L_0x0056
            com.tplink.apps.data.internet.wan.model.VlanInfo r4 = r4.getVlanInfo()
            if (r4 == 0) goto L_0x0056
            java.lang.Integer r4 = r4.getId()
            goto L_0x0057
        L_0x0056:
            r4 = r3
        L_0x0057:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r4)
            if (r1 == 0) goto L_0x0075
            java.lang.Integer r6 = r6.getPriority()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r1 = r5.f31629n
            if (r1 == 0) goto L_0x006f
            com.tplink.apps.data.internet.wan.model.VlanInfo r1 = r1.getVlanInfo()
            if (r1 == 0) goto L_0x006f
            java.lang.Integer r3 = r1.getPriority()
        L_0x006f:
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r3)
            if (r6 != 0) goto L_0x0076
        L_0x0075:
            r0 = r2
        L_0x0076:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.N0(com.tplink.apps.data.internet.wan.model.VlanInfo):boolean");
    }

    @Nullable
    public final String O() {
        return this.f31632q;
    }

    public final boolean O0() {
        return this.f31618c.s();
    }

    @Nullable
    public final VlanInfo P() {
        return this.f31633r;
    }

    public final boolean P0() {
        return this.f31618c.S();
    }

    @NotNull
    public final LiveData<Boolean> Q() {
        return this.f31622g;
    }

    public final void Q0() {
        this.f31618c.t(L()).R(new r(new InternetProfileSettingViewModel$modifyProfile$1(this))).N0(io.reactivex.schedulers.b.d()).L0(new s(this), new t(new InternetProfileSettingViewModel$modifyProfile$3(this)));
    }

    @NotNull
    public final LiveData<Boolean> R() {
        return this.f31620e;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0075, code lost:
        r0.add(r4);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<java.lang.String> S(boolean r6) {
        /*
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "static_ip"
            java.lang.String r2 = "dynamic_ip"
            if (r6 == 0) goto L_0x0084
            com.tplink.apps.data.internet.wan.model.e r6 = r5.f0()
            if (r6 == 0) goto L_0x0017
            java.util.List r6 = r6.k()
            if (r6 != 0) goto L_0x001c
        L_0x0017:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x001c:
            java.util.Iterator r6 = r6.iterator()
        L_0x0020:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L_0x008a
            java.lang.Object r3 = r6.next()
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r3.hashCode()
            switch(r4) {
                case -2081758056: goto L_0x0079;
                case -1322525251: goto L_0x006c;
                case -1011595271: goto L_0x0063;
                case -285428441: goto L_0x0058;
                case 109850: goto L_0x004f;
                case 3269186: goto L_0x0046;
                case 3447932: goto L_0x003d;
                case 106882118: goto L_0x0034;
                default: goto L_0x0033;
            }
        L_0x0033:
            goto L_0x0020
        L_0x0034:
            java.lang.String r4 = "pppoe"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0075
            goto L_0x0020
        L_0x003d:
            java.lang.String r4 = "pptp"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0075
            goto L_0x0020
        L_0x0046:
            java.lang.String r4 = "l2tp"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0075
            goto L_0x0020
        L_0x004f:
            java.lang.String r4 = "ocn"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0075
            goto L_0x0020
        L_0x0058:
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L_0x005f
            goto L_0x0020
        L_0x005f:
            r0.add(r2)
            goto L_0x0020
        L_0x0063:
            java.lang.String r4 = "v6_plus"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0075
            goto L_0x0020
        L_0x006c:
            java.lang.String r4 = "dslite"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0075
            goto L_0x0020
        L_0x0075:
            r0.add(r4)
            goto L_0x0020
        L_0x0079:
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0080
            goto L_0x0020
        L_0x0080:
            r0.add(r1)
            goto L_0x0020
        L_0x0084:
            r0.add(r2)
            r0.add(r1)
        L_0x008a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.S(boolean):java.util.List");
    }

    @NotNull
    public final LiveData<Integer> T() {
        return this.f31624i;
    }

    public final boolean U() {
        return this.f31636u;
    }

    public final void U0(boolean z10) {
        this.f31620e.n(Boolean.valueOf(z10));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0049, code lost:
        r0.add(r3);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<java.lang.String> V() {
        /*
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.tplink.apps.data.internet.wan.model.e r1 = r4.f0()
            if (r1 == 0) goto L_0x0011
            java.util.List r1 = r1.l()
            if (r1 != 0) goto L_0x0016
        L_0x0011:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0016:
            java.util.Iterator r1 = r1.iterator()
        L_0x001a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0056
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r2.hashCode()
            switch(r3) {
                case -1380801655: goto L_0x004d;
                case -365495994: goto L_0x0040;
                case 1723683: goto L_0x0037;
                case 581178855: goto L_0x002e;
                default: goto L_0x002d;
            }
        L_0x002d:
            goto L_0x001a
        L_0x002e:
            java.lang.String r3 = "dynamic_ipv6"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0049
            goto L_0x001a
        L_0x0037:
            java.lang.String r3 = "6to4"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0049
            goto L_0x001a
        L_0x0040:
            java.lang.String r3 = "pppoev6"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0049
            goto L_0x001a
        L_0x0049:
            r0.add(r3)
            goto L_0x001a
        L_0x004d:
            java.lang.String r3 = "bridge"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0049
            goto L_0x001a
        L_0x0056:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.V():java.util.List");
    }

    public final void V0(int i10) {
        this.f31623h.n(Integer.valueOf(i10));
    }

    public final boolean W() {
        return this.f31637v;
    }

    public final void W0() {
        this.f31625j.n(Integer.valueOf(H));
    }

    @NotNull
    public final LiveData<Integer> X() {
        return this.f31625j;
    }

    public final void X0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "profileId");
        this.f31618c.M(str).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public final boolean Y() {
        return this.f31641z;
    }

    public final void Y0(boolean z10) {
        this.f31627l = z10;
    }

    public final void Z() {
        this.f31618c.a().subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new u(new InternetProfileSettingViewModel$getMacClientInfo$1(this)));
    }

    public final void Z0(@Nullable InternetMultiWanProfile internetMultiWanProfile) {
        this.f31629n = internetMultiWanProfile;
    }

    public final void a1(boolean z10) {
        this.f31628m = z10;
    }

    @NotNull
    public final LiveData<List<com.tplink.apps.data.internet.wan.model.a>> b0() {
        return this.f31621f;
    }

    public final void b1(boolean z10, @Nullable IPv4Wan iPv4Wan) {
        this.f31630o = iPv4Wan;
        this.f31636u = z10;
        this.f31622g.n(Boolean.TRUE);
    }

    public final boolean c0() {
        return this.f31639x;
    }

    public final void c1(boolean z10, @Nullable IPv6Info iPv6Info) {
        this.f31631p = iPv6Info;
        this.f31637v = z10;
        this.f31622g.n(Boolean.TRUE);
    }

    @Nullable
    public final IPv4Wan d0() {
        IPv4Info ipv4Info;
        InternetMultiWanProfile internetMultiWanProfile = this.f31629n;
        if (internetMultiWanProfile == null || (ipv4Info = internetMultiWanProfile.getIpv4Info()) == null) {
            return null;
        }
        return ipv4Info.getWanInfo();
    }

    public final void d1(boolean z10, @Nullable IPTVInfo iPTVInfo) {
        this.f31641z = z10;
        this.f31635t = iPTVInfo;
        this.f31622g.n(Boolean.TRUE);
    }

    @Nullable
    public final IPv6Info e0() {
        InternetMultiWanProfile internetMultiWanProfile = this.f31629n;
        if (internetMultiWanProfile != null) {
            return internetMultiWanProfile.getIpv6Info();
        }
        return null;
    }

    public final void e1(boolean z10, @Nullable MacClone macClone) {
        this.f31634s = macClone;
        this.f31639x = z10;
        this.f31622g.n(Boolean.TRUE);
    }

    @Nullable
    public final e f0() {
        u4.a aVar = this.f31618c;
        ProfileInfo profileInfo = g0().getProfileInfo();
        return aVar.H(profileInfo != null ? profileInfo.getProfileType() : null);
    }

    public final void f1(boolean z10, @Nullable String str) {
        this.f31632q = str;
        this.f31640y = z10;
        this.f31622g.n(Boolean.TRUE);
    }

    @NotNull
    public final InternetMultiWanProfile g0() {
        if (this.f31629n == null) {
            this.f31629n = new InternetMultiWanProfile(new ProfileInfo((String) null, (String) null, "custom", (String) null, 11, (u) null), (VlanInfo) null, (MacClone) null, (IPv4Info) null, (IPv6Info) null, (IPTVInfo) null, 62, (u) null);
        }
        InternetMultiWanProfile internetMultiWanProfile = this.f31629n;
        kotlin.jvm.internal.f0.m(internetMultiWanProfile);
        return internetMultiWanProfile;
    }

    public final void g1(boolean z10, @Nullable VlanInfo vlanInfo) {
        this.f31633r = vlanInfo;
        this.f31638w = z10;
        this.f31622g.n(Boolean.TRUE);
    }

    @NotNull
    public final LiveData<Integer> h0() {
        return this.f31623h;
    }

    public final boolean i0() {
        return this.f31640y;
    }

    public final int j0() {
        return this.f31626k;
    }

    @NotNull
    public final LiveData<Boolean> k0() {
        return this.f31619d;
    }

    public final boolean l0() {
        return this.f31638w;
    }

    public final void m0() {
        this.f31618c.C().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getIpv4Info();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean n0(@org.jetbrains.annotations.Nullable java.lang.String r4) {
        /*
            r3 = this;
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r3.f31629n
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            goto L_0x0010
        L_0x000f:
            r0 = 0
        L_0x0010:
            r1 = 1
            if (r0 != 0) goto L_0x0014
            return r1
        L_0x0014:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r3.f31629n
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r0)
            r2 = 0
            if (r4 != 0) goto L_0x002c
        L_0x002a:
            r1 = r2
            goto L_0x0036
        L_0x002c:
            java.lang.String r0 = r0.getWanConnectType()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r4 != 0) goto L_0x002a
        L_0x0036:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.n0(java.lang.String):boolean");
    }

    public final boolean o0() {
        return this.f31627l;
    }

    public final boolean p0() {
        return this.f31618c.A();
    }

    public final boolean q0() {
        return this.f31618c.h();
    }

    public final boolean r0() {
        return this.f31618c.I();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getIpv4Info();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean s0(boolean r6, @org.jetbrains.annotations.Nullable java.lang.String r7) {
        /*
            r5 = this;
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r5.f31629n
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            goto L_0x0010
        L_0x000f:
            r0 = 0
        L_0x0010:
            r1 = 1
            if (r0 != 0) goto L_0x0014
            return r1
        L_0x0014:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r5.f31629n
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r0)
            boolean r2 = r5.p0()
            r3 = 0
            if (r2 == 0) goto L_0x004f
            java.lang.String r2 = r0.getAftrType()
            if (r2 != 0) goto L_0x0035
            return r1
        L_0x0035:
            java.lang.String r2 = "auto"
            java.lang.String r4 = r0.getAftrType()
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r4)
            if (r6 == r2) goto L_0x0042
            goto L_0x005b
        L_0x0042:
            if (r2 != 0) goto L_0x005a
            java.lang.String r6 = r0.getAftrName()
            boolean r6 = kotlin.jvm.internal.f0.g(r7, r6)
            if (r6 != 0) goto L_0x005a
            goto L_0x005b
        L_0x004f:
            java.lang.String r6 = r0.getAftrName()
            boolean r6 = kotlin.jvm.internal.f0.g(r7, r6)
            if (r6 != 0) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r1 = r3
        L_0x005b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.s0(boolean, java.lang.String):boolean");
    }

    public final void t(boolean z10) {
        this.f31618c.x(M(z10)).flatMapCompletable(new v(new InternetProfileSettingViewModel$addProfile$1(this))).R(new w(new InternetProfileSettingViewModel$addProfile$2(this))).N0(io.reactivex.schedulers.b.d()).L0(new x(this), new y(new InternetProfileSettingViewModel$addProfile$4(this)));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.getIpv4Info();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean t0(boolean r6, @org.jetbrains.annotations.Nullable java.lang.String r7, @org.jetbrains.annotations.Nullable java.lang.String r8, @org.jetbrains.annotations.Nullable java.lang.Integer r9) {
        /*
            r5 = this;
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r5.f31629n
            r1 = 0
            if (r0 == 0) goto L_0x0010
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            if (r0 == 0) goto L_0x0010
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            r2 = 1
            if (r0 != 0) goto L_0x0015
            return r2
        L_0x0015:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r5.f31629n
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r6)
            java.lang.Boolean r4 = r0.isEnableAutoDNS()
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 != 0) goto L_0x0037
            return r2
        L_0x0037:
            com.tplink.apps.data.internet.wan.model.IPInfo r3 = r0.getIpInfo()
            if (r3 != 0) goto L_0x003e
            return r2
        L_0x003e:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            boolean r6 = kotlin.jvm.internal.f0.g(r3, r6)
            if (r6 != 0) goto L_0x006e
            com.tplink.apps.data.internet.wan.model.IPInfo r6 = r0.getIpInfo()
            if (r6 == 0) goto L_0x0055
            java.lang.String r6 = r6.getPrimaryDNS()
            goto L_0x0056
        L_0x0055:
            r6 = r1
        L_0x0056:
            boolean r6 = kotlin.jvm.internal.f0.g(r7, r6)
            if (r6 != 0) goto L_0x005d
            return r2
        L_0x005d:
            com.tplink.apps.data.internet.wan.model.IPInfo r6 = r0.getIpInfo()
            if (r6 == 0) goto L_0x0067
            java.lang.String r1 = r6.getSecondaryDNS()
        L_0x0067:
            boolean r6 = kotlin.jvm.internal.f0.g(r8, r1)
            if (r6 != 0) goto L_0x006e
            return r2
        L_0x006e:
            java.lang.Integer r6 = r0.getMtuSize()
            if (r6 == 0) goto L_0x007b
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r9)
            if (r6 != 0) goto L_0x007b
            goto L_0x007c
        L_0x007b:
            r2 = 0
        L_0x007c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.t0(boolean, java.lang.String, java.lang.String, java.lang.Integer):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0040, code lost:
        if (I(r4, r5) != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0042, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0045, code lost:
        r0.equals(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean u0(@org.jetbrains.annotations.Nullable com.tplink.apps.data.internet.wan.model.IPv4Wan r4, @org.jetbrains.annotations.Nullable java.lang.String r5) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x0007
            java.lang.String r0 = r4.getWanConnectType()
            goto L_0x0008
        L_0x0007:
            r0 = 0
        L_0x0008:
            if (r0 == 0) goto L_0x007c
            java.lang.String r0 = r4.getWanConnectType()
            if (r0 == 0) goto L_0x007c
            int r1 = r0.hashCode()
            r2 = 0
            switch(r1) {
                case -2081758056: goto L_0x006c;
                case -1322525251: goto L_0x005c;
                case -1011595271: goto L_0x0059;
                case -285428441: goto L_0x0049;
                case 109850: goto L_0x0043;
                case 3269186: goto L_0x0033;
                case 3447932: goto L_0x002a;
                case 106882118: goto L_0x001a;
                default: goto L_0x0018;
            }
        L_0x0018:
            goto L_0x007c
        L_0x001a:
            java.lang.String r1 = "pppoe"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0023
            goto L_0x007c
        L_0x0023:
            boolean r4 = r3.F(r4, r5)
            if (r4 != 0) goto L_0x007c
            return r2
        L_0x002a:
            java.lang.String r1 = "pptp"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003c
            goto L_0x007c
        L_0x0033:
            java.lang.String r1 = "l2tp"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003c
            goto L_0x007c
        L_0x003c:
            boolean r4 = r3.I(r4, r5)
            if (r4 != 0) goto L_0x007c
            return r2
        L_0x0043:
            java.lang.String r4 = "ocn"
        L_0x0045:
            r0.equals(r4)
            goto L_0x007c
        L_0x0049:
            java.lang.String r5 = "dynamic_ip"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x0052
            goto L_0x007c
        L_0x0052:
            boolean r4 = r3.B(r4)
            if (r4 != 0) goto L_0x007c
            return r2
        L_0x0059:
            java.lang.String r4 = "v6_plus"
            goto L_0x0045
        L_0x005c:
            java.lang.String r5 = "dslite"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x0065
            goto L_0x007c
        L_0x0065:
            boolean r4 = r3.z(r4)
            if (r4 != 0) goto L_0x007c
            return r2
        L_0x006c:
            java.lang.String r5 = "static_ip"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x0075
            goto L_0x007c
        L_0x0075:
            boolean r4 = r3.G(r4)
            if (r4 != 0) goto L_0x007c
            return r2
        L_0x007c:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.u0(com.tplink.apps.data.internet.wan.model.IPv4Wan, java.lang.String):boolean");
    }

    public final boolean v0() {
        String str;
        IPv4Info ipv4Info;
        IPv4Wan iPv4Wan = this.f31630o;
        if (iPv4Wan == null) {
            InternetMultiWanProfile internetMultiWanProfile = this.f31629n;
            if (internetMultiWanProfile == null || (ipv4Info = internetMultiWanProfile.getIpv4Info()) == null || (iPv4Wan = ipv4Info.getWanInfo()) == null) {
                str = null;
                return kotlin.jvm.internal.f0.g(str, "pppoe");
            }
        } else {
            kotlin.jvm.internal.f0.m(iPv4Wan);
        }
        str = iPv4Wan.getWanConnectType();
        return kotlin.jvm.internal.f0.g(str, "pppoe");
    }

    public final boolean w0(@Nullable IPv6Info iPv6Info) {
        f0<Integer> f0Var;
        int i10;
        IPv6Wan wanInfo;
        if (iPv6Info != null ? kotlin.jvm.internal.f0.g(iPv6Info.getEnable(), Boolean.FALSE) : false) {
            return true;
        }
        if (((iPv6Info == null || (wanInfo = iPv6Info.getWanInfo()) == null) ? null : wanInfo.getWanConnectType()) == null) {
            return false;
        }
        IPv6Wan wanInfo2 = iPv6Info.getWanInfo();
        kotlin.jvm.internal.f0.m(wanInfo2);
        if (kotlin.jvm.internal.f0.g(wanInfo2.getWanConnectType(), "bridge")) {
            return true;
        }
        IPv6Wan wanInfo3 = iPv6Info.getWanInfo();
        kotlin.jvm.internal.f0.m(wanInfo3);
        if (kotlin.jvm.internal.f0.g(wanInfo3.getWanConnectType(), "pppoev6")) {
            IPv6Wan wanInfo4 = iPv6Info.getWanInfo();
            kotlin.jvm.internal.f0.m(wanInfo4);
            if (kotlin.jvm.internal.f0.g(wanInfo4.isEnableShareIPv4UserInfo(), Boolean.FALSE)) {
                IPv6Wan wanInfo5 = iPv6Info.getWanInfo();
                kotlin.jvm.internal.f0.m(wanInfo5);
                UserInfo userInfo = wanInfo5.getUserInfo();
                if (userInfo == null) {
                    return true;
                }
                String username = userInfo.getUsername();
                String password = userInfo.getPassword();
                if (!TextUtils.isEmpty(username) && xd.b.d(username) > 255) {
                    f0Var = this.f31625j;
                    i10 = 12;
                    f0Var.q(Integer.valueOf(i10));
                    return false;
                } else if (!TextUtils.isEmpty(password) && xd.b.d(password) > 255) {
                    f0Var = this.f31625j;
                    i10 = 13;
                    f0Var.q(Integer.valueOf(i10));
                    return false;
                }
            }
        }
        IPv6Wan wanInfo6 = iPv6Info.getWanInfo();
        kotlin.jvm.internal.f0.m(wanInfo6);
        if (kotlin.jvm.internal.f0.g(wanInfo6.isEnableAutoDNS(), Boolean.FALSE)) {
            IPv6Wan wanInfo7 = iPv6Info.getWanInfo();
            kotlin.jvm.internal.f0.m(wanInfo7);
            if (wanInfo7.getIpInfo() == null) {
                return false;
            }
            IPv6Wan wanInfo8 = iPv6Info.getWanInfo();
            kotlin.jvm.internal.f0.m(wanInfo8);
            IPInfo ipInfo = wanInfo8.getIpInfo();
            kotlin.jvm.internal.f0.m(ipInfo);
            String primaryDNS = ipInfo.getPrimaryDNS();
            IPv6Wan wanInfo9 = iPv6Info.getWanInfo();
            kotlin.jvm.internal.f0.m(wanInfo9);
            IPInfo ipInfo2 = wanInfo9.getIpInfo();
            kotlin.jvm.internal.f0.m(ipInfo2);
            String secondaryDNS = ipInfo2.getSecondaryDNS();
            if (!b.k(primaryDNS)) {
                f0Var = this.f31625j;
                i10 = 10;
            } else if (!TextUtils.isEmpty(secondaryDNS) && !b.k(secondaryDNS)) {
                f0Var = this.f31625j;
                i10 = 11;
            } else if (kotlin.jvm.internal.f0.g(primaryDNS, secondaryDNS)) {
                f0Var = this.f31625j;
                i10 = 32;
            }
            f0Var.q(Integer.valueOf(i10));
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getIpv4Info();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean x0(boolean r3) {
        /*
            r2 = this;
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r2.f31629n
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            goto L_0x0010
        L_0x000f:
            r0 = 0
        L_0x0010:
            r1 = 1
            if (r0 != 0) goto L_0x0014
            return r1
        L_0x0014:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r2.f31629n
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r0.getIpv4Info()
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.Boolean r0 = r0.isEnablePing()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r3 = kotlin.jvm.internal.f0.g(r0, r3)
            r3 = r3 ^ r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.x0(boolean):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0012, code lost:
        if (u0(r0, r0 != null ? r0.getWanConnectType() : null) != false) goto L_0x0014;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean y() {
        /*
            r2 = this;
            boolean r0 = r2.f31636u
            if (r0 == 0) goto L_0x0014
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r2.f31630o
            if (r0 == 0) goto L_0x000d
            java.lang.String r1 = r0.getWanConnectType()
            goto L_0x000e
        L_0x000d:
            r1 = 0
        L_0x000e:
            boolean r0 = r2.u0(r0, r1)
            if (r0 == 0) goto L_0x0021
        L_0x0014:
            boolean r0 = r2.f31637v
            if (r0 == 0) goto L_0x0023
            com.tplink.apps.data.internet.wan.model.IPv6Info r0 = r2.f31631p
            boolean r0 = r2.w0(r0)
            if (r0 == 0) goto L_0x0021
            goto L_0x0023
        L_0x0021:
            r0 = 0
            goto L_0x0024
        L_0x0023:
            r0 = 1
        L_0x0024:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.y():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r2 = r2.getIpv4Info();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean y0(@org.jetbrains.annotations.Nullable java.lang.String r9, @org.jetbrains.annotations.Nullable java.lang.String r10, @org.jetbrains.annotations.Nullable java.lang.String r11, @org.jetbrains.annotations.NotNull java.lang.String r12, @org.jetbrains.annotations.Nullable java.lang.String r13, @org.jetbrains.annotations.Nullable java.lang.String r14, @org.jetbrains.annotations.Nullable java.lang.String r15, @org.jetbrains.annotations.Nullable java.lang.String r16, @org.jetbrains.annotations.Nullable java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.Integer r18) {
        /*
            r8 = this;
            r0 = r8
            r1 = r12
            java.lang.String r2 = "secondaryInetConnType"
            kotlin.jvm.internal.f0.p(r12, r2)
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r2 = r0.f31629n
            if (r2 == 0) goto L_0x0016
            com.tplink.apps.data.internet.wan.model.IPv4Info r2 = r2.getIpv4Info()
            if (r2 == 0) goto L_0x0016
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r2.getWanInfo()
            goto L_0x0017
        L_0x0016:
            r2 = 0
        L_0x0017:
            r3 = 1
            if (r2 != 0) goto L_0x001b
            return r3
        L_0x001b:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r2 = r0.f31629n
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPv4Info r2 = r2.getIpv4Info()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r2.getWanInfo()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.UserInfo r4 = r2.getUserInfo()
            if (r4 != 0) goto L_0x0035
            return r3
        L_0x0035:
            com.tplink.apps.data.internet.wan.model.UserInfo r4 = r2.getUserInfo()
            kotlin.jvm.internal.f0.m(r4)
            java.lang.String r4 = r4.getUsername()
            java.lang.String r5 = ""
            if (r4 != 0) goto L_0x0045
            r4 = r5
        L_0x0045:
            com.tplink.apps.data.internet.wan.model.UserInfo r6 = r2.getUserInfo()
            kotlin.jvm.internal.f0.m(r6)
            java.lang.String r6 = r6.getVpnServer()
            if (r6 != 0) goto L_0x0053
            r6 = r5
        L_0x0053:
            boolean r7 = android.text.TextUtils.isEmpty(r4)
            if (r7 != 0) goto L_0x005b
            java.lang.String r5 = "********"
        L_0x005b:
            r7 = r9
            boolean r4 = kotlin.jvm.internal.f0.g(r9, r4)
            if (r4 != 0) goto L_0x0063
            return r3
        L_0x0063:
            r4 = r10
            boolean r4 = kotlin.jvm.internal.f0.g(r10, r5)
            if (r4 != 0) goto L_0x006b
            return r3
        L_0x006b:
            r4 = r11
            boolean r4 = kotlin.jvm.internal.f0.g(r11, r6)
            if (r4 != 0) goto L_0x0073
            return r3
        L_0x0073:
            java.lang.String r4 = r2.getSecondaryConnection()
            boolean r1 = kotlin.jvm.internal.f0.g(r12, r4)
            if (r1 != 0) goto L_0x007e
            return r3
        L_0x007e:
            java.lang.String r1 = "static_ip"
            boolean r1 = kotlin.jvm.internal.f0.g(r4, r1)
            r4 = 0
            if (r1 == 0) goto L_0x00f1
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r2.getIpInfo2()
            if (r1 != 0) goto L_0x008e
            return r3
        L_0x008e:
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r2.getIpInfo2()
            kotlin.jvm.internal.f0.m(r1)
            java.lang.String r1 = r1.getIp()
            r5 = r13
            boolean r1 = kotlin.jvm.internal.f0.g(r13, r1)
            if (r1 != 0) goto L_0x00a1
            return r3
        L_0x00a1:
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r2.getIpInfo2()
            kotlin.jvm.internal.f0.m(r1)
            java.lang.String r1 = r1.getMask()
            r5 = r14
            boolean r1 = kotlin.jvm.internal.f0.g(r14, r1)
            if (r1 != 0) goto L_0x00b4
            return r3
        L_0x00b4:
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r2.getIpInfo2()
            kotlin.jvm.internal.f0.m(r1)
            java.lang.String r1 = r1.getGateway()
            r5 = r15
            boolean r1 = kotlin.jvm.internal.f0.g(r15, r1)
            if (r1 != 0) goto L_0x00c7
            return r3
        L_0x00c7:
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r2.getIpInfo2()
            kotlin.jvm.internal.f0.m(r1)
            java.lang.String r1 = r1.getPrimaryDNS()
            r5 = r16
            boolean r1 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r1 != 0) goto L_0x00db
            goto L_0x00f0
        L_0x00db:
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r2.getIpInfo2()
            kotlin.jvm.internal.f0.m(r1)
            java.lang.String r1 = r1.getSecondaryDNS()
            r2 = r17
            boolean r1 = kotlin.jvm.internal.f0.g(r2, r1)
            if (r1 != 0) goto L_0x00ef
            goto L_0x00f0
        L_0x00ef:
            r3 = r4
        L_0x00f0:
            return r3
        L_0x00f1:
            java.lang.Integer r1 = r2.getMtuSize()
            if (r1 == 0) goto L_0x0100
            r2 = r18
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            if (r1 != 0) goto L_0x0100
            goto L_0x0101
        L_0x0100:
            r3 = r4
        L_0x0101:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel.y0(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer):boolean");
    }

    public final boolean z0() {
        return this.f31618c.N();
    }
}
