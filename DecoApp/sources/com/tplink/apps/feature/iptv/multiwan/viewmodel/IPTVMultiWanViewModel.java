package com.tplink.apps.feature.iptv.multiwan.viewmodel;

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
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.MacClone;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.ServiceInfo;
import com.tplink.apps.data.internet.wan.model.UserInfo;
import com.tplink.apps.data.internet.wan.model.VlanInfo;
import com.tplink.apps.data.internet.wan.model.e;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.apps.data.iptv.model.b;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import kotlin.p;
import o5.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010R\u001a\u00020Q\u0012\u0006\u00103\u001a\u000200\u0012\b\b\u0001\u00107\u001a\u000204¢\u0006\u0004\bS\u0010TJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u000f\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u000eH\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\u0015\u001a\u00020\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0012J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0019J\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001cJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019J\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0012J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\u0016\u0010#\u001a\u00020\"2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0012J\u0010\u0010%\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u0004J\u0006\u0010&\u001a\u00020\u0002J\u0006\u0010'\u001a\u00020\u0002J\u0006\u0010(\u001a\u00020\u0002J\u0006\u0010)\u001a\u00020\u0002J\u0006\u0010*\u001a\u00020\"J(\u0010+\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u000e\u0010,\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u0002J\u001e\u0010-\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010.\u001a\u00020\u000bR\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R+\u0010>\u001a\u0012\u0012\u0004\u0012\u00020\b08j\b\u0012\u0004\u0012\u00020\b`98BX\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010.\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001c\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u0010ER\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00040M8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006U"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "enable", "", "profileId", "Lio/reactivex/a;", "y", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "w", "Lcom/tplink/apps/data/iptv/model/b;", "info", "x", "Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;", "T", "wanInfo", "N", "", "Lcom/tplink/apps/data/iptv/model/PortItem;", "portList", "Q", "Lcom/tplink/apps/data/internet/wan/model/e;", "C", "G", "Landroidx/lifecycle/LiveData;", "A", "D", "Landroidx/lifecycle/f0;", "B", "F", "E", "z", "list", "Lkotlin/d1;", "c0", "vendor", "V", "P", "R", "U", "S", "J", "W", "d0", "O", "iptvPortInfo", "H", "Lo5/a;", "c", "Lo5/a;", "iptvRepository", "Lu4/a;", "d", "Lu4/a;", "iptvMultiWanRepository", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "e", "Lkotlin/p;", "I", "()Ljava/util/ArrayList;", "profileList", "f", "Lcom/tplink/apps/data/internet/wan/model/e;", "iptvInfo", "g", "Lcom/tplink/apps/data/iptv/model/b;", "h", "Landroidx/lifecycle/f0;", "iptvInfoSaveEvent", "i", "ipv4SettingStatusLiveData", "Lio/reactivex/disposables/b;", "j", "Lio/reactivex/disposables/b;", "ipv4WanSetDisposable", "", "k", "Ljava/util/List;", "vendorIdList", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lo5/a;Lu4/a;)V", "iptv_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class IPTVMultiWanViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f31820c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final u4.a f31821d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f31822e = r.a(IPTVMultiWanViewModel$profileList$2.f31829a);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public e f31823f = new e(false, (List) null, (List) null, (InternetMultiWanProfile) null, false, (Integer) null, 63, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public b f31824g = new b((PortItem) null, (Integer) null, (Integer) null, (List) null, 15, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final f0<Boolean> f31825h = new SingleLiveEvent();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final f0<Boolean> f31826i = new f0<>();
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private io.reactivex.disposables.b f31827j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final List<String> f31828k = new ArrayList();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public IPTVMultiWanViewModel(@NotNull m0 m0Var, @NotNull a aVar, @NotNull @Named("iptv") u4.a aVar2) {
        super(m0Var);
        a aVar3 = aVar;
        u4.a aVar4 = aVar2;
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar3, "iptvRepository");
        kotlin.jvm.internal.f0.p(aVar4, "iptvMultiWanRepository");
        this.f31820c = aVar3;
        this.f31821d = aVar4;
    }

    /* access modifiers changed from: private */
    public final ArrayList<InternetMultiWanProfile> I() {
        return (ArrayList) this.f31822e.getValue();
    }

    /* access modifiers changed from: private */
    public static final void K(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r1 = r8.getIptvInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean N(com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r8) {
        /*
            r7 = this;
            r0 = 0
            if (r8 == 0) goto L_0x000e
            com.tplink.apps.data.internet.wan.model.IPTVInfo r1 = r8.getIptvInfo()
            if (r1 == 0) goto L_0x000e
            java.lang.Boolean r1 = r1.getEnableDhcpOption()
            goto L_0x000f
        L_0x000e:
            r1 = r0
        L_0x000f:
            com.tplink.apps.data.internet.wan.model.e r2 = r7.f31823f
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r2 = r2.n()
            if (r2 == 0) goto L_0x0022
            com.tplink.apps.data.internet.wan.model.IPTVInfo r2 = r2.getIptvInfo()
            if (r2 == 0) goto L_0x0022
            java.lang.Boolean r2 = r2.getEnableDhcpOption()
            goto L_0x0023
        L_0x0022:
            r2 = r0
        L_0x0023:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            r2 = 1
            if (r1 != 0) goto L_0x002b
            return r2
        L_0x002b:
            r1 = 0
            if (r8 == 0) goto L_0x003f
            com.tplink.apps.data.internet.wan.model.IPTVInfo r3 = r8.getIptvInfo()
            if (r3 == 0) goto L_0x003f
            java.lang.Boolean r3 = r3.getEnableDhcpOption()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            goto L_0x0040
        L_0x003f:
            r3 = r1
        L_0x0040:
            if (r3 == 0) goto L_0x0043
            return r1
        L_0x0043:
            if (r8 == 0) goto L_0x005a
            com.tplink.apps.data.internet.wan.model.IPTVInfo r3 = r8.getIptvInfo()
            if (r3 == 0) goto L_0x005a
            java.util.List r3 = r3.getVendorIds()
            if (r3 == 0) goto L_0x005a
            int r3 = r3.size()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x005b
        L_0x005a:
            r3 = r0
        L_0x005b:
            com.tplink.apps.data.internet.wan.model.e r4 = r7.f31823f
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r4 = r4.n()
            if (r4 == 0) goto L_0x0078
            com.tplink.apps.data.internet.wan.model.IPTVInfo r4 = r4.getIptvInfo()
            if (r4 == 0) goto L_0x0078
            java.util.List r4 = r4.getVendorIds()
            if (r4 == 0) goto L_0x0078
            int r4 = r4.size()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L_0x0079
        L_0x0078:
            r4 = r0
        L_0x0079:
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 != 0) goto L_0x0080
            return r2
        L_0x0080:
            if (r8 == 0) goto L_0x00bf
            com.tplink.apps.data.internet.wan.model.IPTVInfo r8 = r8.getIptvInfo()
            if (r8 == 0) goto L_0x00bf
            java.util.List r8 = r8.getVendorIds()
            if (r8 == 0) goto L_0x00bf
            int r3 = r8.size()
            r4 = r1
        L_0x0093:
            if (r4 >= r3) goto L_0x00bf
            java.lang.Object r5 = r8.get(r4)
            com.tplink.apps.data.internet.wan.model.e r6 = r7.f31823f
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r6 = r6.n()
            if (r6 == 0) goto L_0x00b4
            com.tplink.apps.data.internet.wan.model.IPTVInfo r6 = r6.getIptvInfo()
            if (r6 == 0) goto L_0x00b4
            java.util.List r6 = r6.getVendorIds()
            if (r6 == 0) goto L_0x00b4
            java.lang.Object r6 = r6.get(r4)
            java.lang.String r6 = (java.lang.String) r6
            goto L_0x00b5
        L_0x00b4:
            r6 = r0
        L_0x00b5:
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 != 0) goto L_0x00bc
            return r2
        L_0x00bc:
            int r4 = r4 + 1
            goto L_0x0093
        L_0x00bf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel.N(com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile):boolean");
    }

    private final boolean Q(List<PortItem> list) {
        ArrayList arrayList;
        if (!P() || list == null) {
            return false;
        }
        List<PortItem> h10 = this.f31824g.h();
        if (h10 != null) {
            arrayList = new ArrayList();
            for (Object next : h10) {
                Integer port = ((PortItem) next).getPort();
                if (port == null || port.intValue() != -1) {
                    arrayList.add(next);
                }
            }
        } else {
            arrayList = null;
        }
        if (!list.isEmpty()) {
            Collection collection = arrayList;
            if (!(collection == null || collection.isEmpty())) {
                if (list.size() != arrayList.size()) {
                    return true;
                }
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (!kotlin.jvm.internal.f0.g(list.get(i10).getDeviceId(), ((PortItem) arrayList.get(i10)).getDeviceId()) || !kotlin.jvm.internal.f0.g(list.get(i10).getPort(), ((PortItem) arrayList.get(i10)).getPort())) {
                        return true;
                    }
                }
                return false;
            }
        }
        Collection collection2 = arrayList;
        return list.isEmpty() != (collection2 == null || collection2.isEmpty());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0039, code lost:
        if (kotlin.jvm.internal.f0.g(r1, (r4 == null || (r4 = r4.getProfileInfo()) == null) ? null : r4.getProfileId()) != false) goto L_0x003b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean T(com.tplink.apps.data.internet.wan.model.ProfileInfo r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L_0x0008
            java.lang.String r1 = r6.getProfileId()
            goto L_0x0009
        L_0x0008:
            r1 = r0
        L_0x0009:
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0016
            int r1 = r1.length()
            if (r1 != 0) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            r1 = r2
            goto L_0x0017
        L_0x0016:
            r1 = r3
        L_0x0017:
            if (r1 != 0) goto L_0x003b
            if (r6 == 0) goto L_0x0020
            java.lang.String r1 = r6.getProfileId()
            goto L_0x0021
        L_0x0020:
            r1 = r0
        L_0x0021:
            com.tplink.apps.data.internet.wan.model.e r4 = r5.f31823f
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r4 = r4.n()
            if (r4 == 0) goto L_0x0034
            com.tplink.apps.data.internet.wan.model.ProfileInfo r4 = r4.getProfileInfo()
            if (r4 == 0) goto L_0x0034
            java.lang.String r4 = r4.getProfileId()
            goto L_0x0035
        L_0x0034:
            r4 = r0
        L_0x0035:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r4)
            if (r1 == 0) goto L_0x0071
        L_0x003b:
            if (r6 == 0) goto L_0x0042
            java.lang.String r1 = r6.getProfileName()
            goto L_0x0043
        L_0x0042:
            r1 = r0
        L_0x0043:
            if (r1 == 0) goto L_0x004e
            int r1 = r1.length()
            if (r1 != 0) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            r1 = r2
            goto L_0x004f
        L_0x004e:
            r1 = r3
        L_0x004f:
            if (r1 != 0) goto L_0x0072
            if (r6 == 0) goto L_0x0058
            java.lang.String r6 = r6.getProfileName()
            goto L_0x0059
        L_0x0058:
            r6 = r0
        L_0x0059:
            com.tplink.apps.data.internet.wan.model.e r1 = r5.f31823f
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r1 = r1.n()
            if (r1 == 0) goto L_0x006b
            com.tplink.apps.data.internet.wan.model.ProfileInfo r1 = r1.getProfileInfo()
            if (r1 == 0) goto L_0x006b
            java.lang.String r0 = r1.getProfileName()
        L_0x006b:
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r0)
            if (r6 != 0) goto L_0x0072
        L_0x0071:
            r2 = r3
        L_0x0072:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel.T(com.tplink.apps.data.internet.wan.model.ProfileInfo):boolean");
    }

    /* access modifiers changed from: private */
    public static final g X(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Y(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z(IPTVMultiWanViewModel iPTVMultiWanViewModel) {
        kotlin.jvm.internal.f0.p(iPTVMultiWanViewModel, "this$0");
        iPTVMultiWanViewModel.J();
    }

    /* access modifiers changed from: private */
    public static final void a0(IPTVMultiWanViewModel iPTVMultiWanViewModel) {
        kotlin.jvm.internal.f0.p(iPTVMultiWanViewModel, "this$0");
        iPTVMultiWanViewModel.f31821d.C().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        iPTVMultiWanViewModel.f31825h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void b0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e0(IPTVMultiWanViewModel iPTVMultiWanViewModel) {
        kotlin.jvm.internal.f0.p(iPTVMultiWanViewModel, "this$0");
        iPTVMultiWanViewModel.f31826i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void f0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final io.reactivex.a w(InternetMultiWanProfile internetMultiWanProfile) {
        return this.f31821d.t(new InternetMultiWanProfile(internetMultiWanProfile != null ? internetMultiWanProfile.getProfileInfo() : null, (VlanInfo) null, (MacClone) null, (IPv4Info) null, (IPv6Info) null, internetMultiWanProfile != null ? internetMultiWanProfile.getIptvInfo() : null, 30, (u) null));
    }

    private final io.reactivex.a x(b bVar) {
        List<PortItem> h10 = bVar.h();
        if (h10 != null) {
            int size = h10.size();
            for (int i10 = 0; i10 < size; i10++) {
                h10.get(i10).setIndex(Integer.valueOf(i10));
            }
        }
        return this.f31820c.j(bVar);
    }

    /* access modifiers changed from: private */
    public final io.reactivex.a y(boolean z10, String str) {
        return this.f31821d.n(z10, str);
    }

    @NotNull
    public final LiveData<e> A() {
        return this.f31821d.m();
    }

    @NotNull
    public final f0<Boolean> B() {
        return this.f31825h;
    }

    @Nullable
    public final e C() {
        return this.f31821d.H("iptv");
    }

    @NotNull
    public final LiveData<b> D() {
        return this.f31820c.h();
    }

    @NotNull
    public final List<InternetMultiWanProfile> E() {
        List f10 = this.f31821d.O().f();
        if (f10 == null) {
            return I();
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : f10) {
            ProfileInfo profileInfo = ((InternetMultiWanProfile) next).getProfileInfo();
            if (kotlin.jvm.internal.f0.g(profileInfo != null ? profileInfo.getIspType() : null, "custom")) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @NotNull
    public final LiveData<Boolean> F() {
        return this.f31826i;
    }

    @NotNull
    public final List<InternetMultiWanProfile> G() {
        return this.f31821d.y();
    }

    @NotNull
    public final List<PortItem> H(@NotNull b bVar) {
        Object obj;
        List<PortItem> A;
        kotlin.jvm.internal.f0.p(bVar, "iptvPortInfo");
        ArrayList arrayList = new ArrayList();
        List<PortItem> h10 = bVar.h();
        if (h10 != null) {
            for (PortItem next : h10) {
                Iterator it2 = this.f31820c.g().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (kotlin.jvm.internal.f0.g(next.getDeviceId(), ((com.tplink.apps.data.iptv.model.a) obj).v())) {
                        break;
                    }
                }
                com.tplink.apps.data.iptv.model.a aVar = (com.tplink.apps.data.iptv.model.a) obj;
                if (!(aVar == null || (A = aVar.A()) == null)) {
                    Integer port = next.getPort();
                    arrayList.add(A.get(port != null ? port.intValue() : 0));
                }
            }
        }
        return arrayList;
    }

    public final void J() {
        z.mergeDelayError(this.f31821d.C().doOnNext(new j(new IPTVMultiWanViewModel$initData$1(this))), (z<e>) this.f31821d.g().doOnNext(new k(new IPTVMultiWanViewModel$initData$2(this))), (z<e>) this.f31820c.n().doOnNext(new l(new IPTVMultiWanViewModel$initData$3(this)))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public final boolean O(@Nullable InternetMultiWanProfile internetMultiWanProfile, @NotNull List<PortItem> list) {
        kotlin.jvm.internal.f0.p(list, "portList");
        if (internetMultiWanProfile == null) {
            return false;
        }
        if (T(internetMultiWanProfile.getProfileInfo())) {
            return true;
        }
        if (this.f31823f.j()) {
            IPTVInfo iptvInfo = internetMultiWanProfile.getIptvInfo();
            if (kotlin.jvm.internal.f0.g(iptvInfo != null ? iptvInfo.getType() : null, "nat") && N(internetMultiWanProfile)) {
                return true;
            }
        }
        return Q(list);
    }

    public final boolean P() {
        return this.f31820c.o();
    }

    public final boolean R() {
        return this.f31820c.g().size() == 1;
    }

    public final boolean S() {
        return this.f31820c.a();
    }

    public final boolean U() {
        return this.f31820c.isReadOnly();
    }

    public final void V(@Nullable String str) {
        int size = this.f31828k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (kotlin.jvm.internal.f0.g(this.f31828k.get(i10), str)) {
                this.f31828k.remove(i10);
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x008d, code lost:
        if (T(r10 != null ? r10.getProfileInfo() : null) != false) goto L_0x008f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W(boolean r9, @org.jetbrains.annotations.Nullable com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r10, @org.jetbrains.annotations.Nullable java.util.List<com.tplink.apps.data.iptv.model.PortItem> r11) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            if (r9 != 0) goto L_0x000a
            io.reactivex.a r9 = r8.y(r0, r1)
            goto L_0x0123
        L_0x000a:
            if (r10 == 0) goto L_0x0011
            com.tplink.apps.data.internet.wan.model.ProfileInfo r9 = r10.getProfileInfo()
            goto L_0x0012
        L_0x0011:
            r9 = r1
        L_0x0012:
            if (r9 == 0) goto L_0x0074
            com.tplink.apps.data.internet.wan.model.ProfileInfo r9 = r10.getProfileInfo()
            kotlin.jvm.internal.f0.m(r9)
            java.lang.String r9 = r9.getIspType()
            java.lang.String r2 = "app_preset"
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r2)
            if (r9 == 0) goto L_0x0074
            com.tplink.apps.data.internet.wan.model.ProfileInfo r9 = r10.getProfileInfo()
            kotlin.jvm.internal.f0.m(r9)
            boolean r9 = r8.T(r9)
            if (r9 == 0) goto L_0x0074
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            u4.a r0 = r8.f31821d
            io.reactivex.z r10 = r0.x(r10)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel$saveData$saveDataCompletable$1 r0 = new com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel$saveData$saveDataCompletable$1
            r0.<init>(r8)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.m r1 = new com.tplink.apps.feature.iptv.multiwan.viewmodel.m
            r1.<init>(r0)
            io.reactivex.a r10 = r10.flatMapCompletable(r1)
            r9.add(r10)
            boolean r10 = r8.Q(r11)
            if (r10 == 0) goto L_0x0069
            com.tplink.apps.data.iptv.model.b r10 = new com.tplink.apps.data.iptv.model.b
            r1 = 0
            r2 = 0
            r3 = 0
            r5 = 7
            r6 = 0
            r0 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            io.reactivex.a r10 = r8.x(r10)
            r9.add(r10)
        L_0x0069:
            io.reactivex.a r9 = io.reactivex.a.y(r9)
            java.lang.String r10 = "fun saveData(\n        en…lse)\n            })\n    }"
        L_0x006f:
            kotlin.jvm.internal.f0.o(r9, r10)
            goto L_0x0123
        L_0x0074:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            com.tplink.apps.data.internet.wan.model.e r2 = r8.f31823f
            boolean r2 = r2.i()
            if (r2 == 0) goto L_0x008f
            if (r10 == 0) goto L_0x0088
            com.tplink.apps.data.internet.wan.model.ProfileInfo r2 = r10.getProfileInfo()
            goto L_0x0089
        L_0x0088:
            r2 = r1
        L_0x0089:
            boolean r2 = r8.T(r2)
            if (r2 == 0) goto L_0x00a5
        L_0x008f:
            if (r10 == 0) goto L_0x009c
            com.tplink.apps.data.internet.wan.model.ProfileInfo r2 = r10.getProfileInfo()
            if (r2 == 0) goto L_0x009c
            java.lang.String r2 = r2.getProfileId()
            goto L_0x009d
        L_0x009c:
            r2 = r1
        L_0x009d:
            r3 = 1
            io.reactivex.a r2 = r8.y(r3, r2)
            r9.add(r2)
        L_0x00a5:
            com.tplink.apps.data.internet.wan.model.e r2 = r8.f31823f
            boolean r2 = r2.j()
            if (r2 == 0) goto L_0x00ee
            if (r10 == 0) goto L_0x00ba
            com.tplink.apps.data.internet.wan.model.IPTVInfo r2 = r10.getIptvInfo()
            if (r2 == 0) goto L_0x00ba
            java.lang.String r2 = r2.getType()
            goto L_0x00bb
        L_0x00ba:
            r2 = r1
        L_0x00bb:
            java.lang.String r3 = "nat"
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r3)
            if (r2 == 0) goto L_0x00ee
            boolean r2 = r8.N(r10)
            if (r2 == 0) goto L_0x00ee
            com.tplink.apps.data.internet.wan.model.IPTVInfo r2 = r10.getIptvInfo()
            if (r2 == 0) goto L_0x00da
            java.lang.Boolean r2 = r2.getEnableDhcpOption()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r3)
            goto L_0x00db
        L_0x00da:
            r2 = r0
        L_0x00db:
            if (r2 == 0) goto L_0x00e7
            com.tplink.apps.data.internet.wan.model.IPTVInfo r2 = r10.getIptvInfo()
            if (r2 != 0) goto L_0x00e4
            goto L_0x00e7
        L_0x00e4:
            r2.setVendorIds(r1)
        L_0x00e7:
            io.reactivex.a r1 = r8.w(r10)
            r9.add(r1)
        L_0x00ee:
            boolean r1 = r8.Q(r11)
            if (r1 == 0) goto L_0x011b
            if (r10 == 0) goto L_0x0106
            com.tplink.apps.data.internet.wan.model.IPTVInfo r10 = r10.getIptvInfo()
            if (r10 == 0) goto L_0x0106
            java.lang.Boolean r10 = r10.getEnableDhcpOption()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r10, r0)
        L_0x0106:
            if (r0 == 0) goto L_0x011b
            com.tplink.apps.data.iptv.model.b r10 = new com.tplink.apps.data.iptv.model.b
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 7
            r7 = 0
            r1 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            io.reactivex.a r10 = r8.x(r10)
            r9.add(r10)
        L_0x011b:
            io.reactivex.a r9 = io.reactivex.a.y(r9)
            java.lang.String r10 = "{\n            val tmpCom…tmpCompletable)\n        }"
            goto L_0x006f
        L_0x0123:
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel$saveData$1 r10 = new com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel$saveData$1
            r10.<init>(r8)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.n r11 = new com.tplink.apps.feature.iptv.multiwan.viewmodel.n
            r11.<init>(r10)
            io.reactivex.a r9 = r9.R(r11)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.o r10 = new com.tplink.apps.feature.iptv.multiwan.viewmodel.o
            r10.<init>(r8)
            io.reactivex.a r9 = r9.M(r10)
            io.reactivex.h0 r10 = io.reactivex.schedulers.b.d()
            io.reactivex.a r9 = r9.N0(r10)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.p r10 = new com.tplink.apps.feature.iptv.multiwan.viewmodel.p
            r10.<init>(r8)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel$saveData$4 r11 = new com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel$saveData$4
            r11.<init>(r8)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.q r0 = new com.tplink.apps.feature.iptv.multiwan.viewmodel.q
            r0.<init>(r11)
            r9.L0(r10, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel.W(boolean, com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile, java.util.List):void");
    }

    public final void c0(@Nullable List<String> list) {
        this.f31828k.clear();
        if (list != null) {
            this.f31828k.addAll(list);
        }
    }

    public final void d0(boolean z10) {
        io.reactivex.disposables.b bVar = this.f31827j;
        if (bVar != null) {
            kotlin.jvm.internal.f0.m(bVar);
            if (!bVar.isDisposed()) {
                io.reactivex.disposables.b bVar2 = this.f31827j;
                kotlin.jvm.internal.f0.m(bVar2);
                bVar2.dispose();
            }
        }
        u4.a aVar = this.f31821d;
        InternetMultiWanProfile n10 = this.f31823f.n();
        this.f31827j = aVar.t(new InternetMultiWanProfile(n10 != null ? n10.getProfileInfo() : null, (VlanInfo) null, (MacClone) null, new IPv4Info(new IPv4Wan((String) null, (IPInfo) null, Boolean.valueOf(z10), (Boolean) null, (UserInfo) null, (ServiceInfo) null, (String) null, (IPInfo) null, (IPInfo) null, (IPInfo) null, (String) null, (String) null, (Boolean) null, (Integer) null, 16379, (u) null), (IPv4Lan) null, 2, (u) null), (IPv6Info) null, (IPTVInfo) null, 54, (u) null)).N0(io.reactivex.schedulers.b.d()).L0(new r(this), new s(new IPTVMultiWanViewModel$setMultiWanIPv4PingInfo$2(this)));
    }

    @NotNull
    public final List<String> z() {
        return this.f31828k;
    }
}
