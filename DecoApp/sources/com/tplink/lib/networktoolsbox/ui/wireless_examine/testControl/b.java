package com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl;

import android.content.Context;
import androidx.lifecycle.f0;
import com.tplink.base.entity.wireless.wirelessdata.NetworkData;
import com.tplink.base.module.w;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u00013B\u001f\u0012\u0006\u0010.\u001a\u00020\u0013\u0012\u0006\u0010/\u001a\u00020\u0016\u0012\u0006\u00100\u001a\u00020\u0019¢\u0006\u0004\b1\u00102J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\f\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u0016\u0010+\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010(R\u0016\u0010,\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u0016\u0010-\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010(¨\u00064"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b;", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/a;", "Lcom/tplink/base/entity/wireless/wirelessdata/NetworkData;", "data", "Lkotlin/d1;", "r", "n", "Landroidx/lifecycle/f0;", "d", "", "f", "info", "e", "o", "b", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b$a;", "q", "p", "Ljava/lang/ref/WeakReference;", "Lcom/tplink/base/module/w;", "Ljava/lang/ref/WeakReference;", "mWirelessModule", "Landroid/content/Context;", "g", "mContext", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "h", "mCloudRepo", "i", "Landroidx/lifecycle/f0;", "infoTestData", "j", "Lcom/tplink/base/entity/wireless/wirelessdata/NetworkData;", "mData", "k", "infoTestViewData", "l", "infoHistoryViewData", "", "m", "Ljava/lang/String;", "wifiInfoIPContent", "wifiInfoMacContent", "wifiInfoGatewayContent", "wifiInfoDnsContent", "wifiInfoCarrierContent", "module", "context", "cloudRepository", "<init>", "(Lcom/tplink/base/module/w;Landroid/content/Context;Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;)V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class b extends a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final WeakReference<w> f54944f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final WeakReference<Context> f54945g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final WeakReference<CloudRepository> f54946h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final f0<NetworkData> f54947i = new f0<>();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private NetworkData f54948j = new NetworkData();
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final f0<a> f54949k = new f0<>();
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final f0<a> f54950l = new f0<>();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private String f54951m = "-";
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private String f54952n = "-";
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private String f54953o = "-";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private String f54954p = "-";
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private String f54955q = "-";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u0011\u0010\bR\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0013\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b$a;", "", "", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "i", "(Ljava/lang/String;)V", "wifiInfoIPContent", "b", "e", "j", "wifiInfoMacContent", "c", "h", "wifiInfoGatewayContent", "g", "wifiInfoDnsContent", "f", "wifiInfoCarrierContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private String f54956a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private String f54957b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private String f54958c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private String f54959d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private String f54960e;

        public a() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (u) null);
        }

        public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            kotlin.jvm.internal.f0.p(str, "wifiInfoIPContent");
            kotlin.jvm.internal.f0.p(str2, "wifiInfoMacContent");
            kotlin.jvm.internal.f0.p(str3, "wifiInfoGatewayContent");
            kotlin.jvm.internal.f0.p(str4, "wifiInfoDnsContent");
            kotlin.jvm.internal.f0.p(str5, "wifiInfoCarrierContent");
            this.f54956a = str;
            this.f54957b = str2;
            this.f54958c = str3;
            this.f54959d = str4;
            this.f54960e = str5;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ a(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, kotlin.jvm.internal.u r11) {
            /*
                r4 = this;
                r11 = r10 & 1
                java.lang.String r0 = "-"
                if (r11 == 0) goto L_0x0008
                r11 = r0
                goto L_0x0009
            L_0x0008:
                r11 = r5
            L_0x0009:
                r5 = r10 & 2
                if (r5 == 0) goto L_0x000f
                r1 = r0
                goto L_0x0010
            L_0x000f:
                r1 = r6
            L_0x0010:
                r5 = r10 & 4
                if (r5 == 0) goto L_0x0016
                r2 = r0
                goto L_0x0017
            L_0x0016:
                r2 = r7
            L_0x0017:
                r5 = r10 & 8
                if (r5 == 0) goto L_0x001d
                r3 = r0
                goto L_0x001e
            L_0x001d:
                r3 = r8
            L_0x001e:
                r5 = r10 & 16
                if (r5 == 0) goto L_0x0024
                r10 = r0
                goto L_0x0025
            L_0x0024:
                r10 = r9
            L_0x0025:
                r5 = r4
                r6 = r11
                r7 = r1
                r8 = r2
                r9 = r3
                r5.<init>(r6, r7, r8, r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.b.a.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
        }

        @NotNull
        public final String a() {
            return this.f54960e;
        }

        @NotNull
        public final String b() {
            return this.f54959d;
        }

        @NotNull
        public final String c() {
            return this.f54958c;
        }

        @NotNull
        public final String d() {
            return this.f54956a;
        }

        @NotNull
        public final String e() {
            return this.f54957b;
        }

        public final void f(@NotNull String str) {
            kotlin.jvm.internal.f0.p(str, "<set-?>");
            this.f54960e = str;
        }

        public final void g(@NotNull String str) {
            kotlin.jvm.internal.f0.p(str, "<set-?>");
            this.f54959d = str;
        }

        public final void h(@NotNull String str) {
            kotlin.jvm.internal.f0.p(str, "<set-?>");
            this.f54958c = str;
        }

        public final void i(@NotNull String str) {
            kotlin.jvm.internal.f0.p(str, "<set-?>");
            this.f54956a = str;
        }

        public final void j(@NotNull String str) {
            kotlin.jvm.internal.f0.p(str, "<set-?>");
            this.f54957b = str;
        }
    }

    public b(@NotNull w wVar, @NotNull Context context, @NotNull CloudRepository cloudRepository) {
        kotlin.jvm.internal.f0.p(wVar, "module");
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(cloudRepository, "cloudRepository");
        this.f54944f = new WeakReference<>(wVar);
        this.f54945g = new WeakReference<>(context);
        this.f54946h = new WeakReference<>(cloudRepository);
        l(TestControlEnum.INFO_TEST);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x002e, code lost:
        r3 = r3.getConnectionIpInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void r(com.tplink.base.entity.wireless.wirelessdata.NetworkData r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.f45020ip
            java.lang.String r1 = "data.ip"
            kotlin.jvm.internal.f0.o(r0, r1)
            r2.f54951m = r0
            java.lang.String r0 = r3.mac
            java.lang.String r1 = "data.mac"
            kotlin.jvm.internal.f0.o(r0, r1)
            r2.f54952n = r0
            java.lang.String r0 = r3.gateway
            java.lang.String r1 = "data.gateway"
            kotlin.jvm.internal.f0.o(r0, r1)
            r2.f54953o = r0
            java.lang.String r3 = r3.dns
            java.lang.String r0 = "data.dns"
            kotlin.jvm.internal.f0.o(r3, r0)
            r2.f54954p = r3
            java.lang.ref.WeakReference<com.tplink.lib.networktoolsbox.common.repository.CloudRepository> r3 = r2.f54946h
            java.lang.Object r3 = r3.get()
            com.tplink.lib.networktoolsbox.common.repository.CloudRepository r3 = (com.tplink.lib.networktoolsbox.common.repository.CloudRepository) r3
            if (r3 == 0) goto L_0x0039
            com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult r3 = r3.getConnectionIpInfo()
            if (r3 == 0) goto L_0x0039
            java.lang.String r3 = r3.getTelecomCarrier()
            goto L_0x003a
        L_0x0039:
            r3 = 0
        L_0x003a:
            if (r3 != 0) goto L_0x003e
            java.lang.String r3 = "-"
        L_0x003e:
            r2.f54955q = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.b.r(com.tplink.base.entity.wireless.wirelessdata.NetworkData):void");
    }

    @NotNull
    public Object b() {
        return this.f54948j;
    }

    @NotNull
    public f0<?> d() {
        return this.f54947i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x002c, code lost:
        r11 = r11.getConnectionIpInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.String r0 = "info"
            kotlin.jvm.internal.f0.p(r11, r0)
            com.tplink.lib.networktoolsbox.ui.monitor.model.NetworkInfo r11 = (com.tplink.lib.networktoolsbox.ui.monitor.model.NetworkInfo) r11
            com.tplink.base.entity.wireless.wirelessdata.NetworkData r9 = new com.tplink.base.entity.wireless.wirelessdata.NetworkData
            java.lang.String r1 = r11.getIP()
            java.lang.String r2 = r11.getMAC()
            java.lang.String r3 = r11.getEncryptType()
            int r4 = r11.getSpeed()
            java.lang.String r5 = r11.getGateway()
            java.lang.String r6 = r11.getDNS()
            java.lang.ref.WeakReference<com.tplink.lib.networktoolsbox.common.repository.CloudRepository> r11 = r10.f54946h
            java.lang.Object r11 = r11.get()
            com.tplink.lib.networktoolsbox.common.repository.CloudRepository r11 = (com.tplink.lib.networktoolsbox.common.repository.CloudRepository) r11
            r0 = 0
            if (r11 == 0) goto L_0x0038
            com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult r11 = r11.getConnectionIpInfo()
            if (r11 == 0) goto L_0x0038
            java.lang.String r11 = r11.getTelecomCarrier()
            r7 = r11
            goto L_0x0039
        L_0x0038:
            r7 = r0
        L_0x0039:
            java.lang.ref.WeakReference<com.tplink.lib.networktoolsbox.common.repository.CloudRepository> r11 = r10.f54946h
            java.lang.Object r11 = r11.get()
            com.tplink.lib.networktoolsbox.common.repository.CloudRepository r11 = (com.tplink.lib.networktoolsbox.common.repository.CloudRepository) r11
            if (r11 == 0) goto L_0x004f
            com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult r11 = r11.getConnectionIpInfo()
            if (r11 == 0) goto L_0x004f
            java.lang.String r11 = r11.getRegion()
            r8 = r11
            goto L_0x0050
        L_0x004f:
            r8 = r0
        L_0x0050:
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.r(r9)
            androidx.lifecycle.f0<com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.b$a> r11 = r10.f54950l
            com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.b$a r6 = new com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.b$a
            java.lang.String r1 = r10.f54951m
            java.lang.String r2 = r10.f54952n
            java.lang.String r3 = r10.f54953o
            java.lang.String r4 = r10.f54954p
            java.lang.String r5 = r10.f54955q
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            r11.n(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.b.e(java.lang.Object):void");
    }

    public void f(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "data");
        NetworkData networkData = (NetworkData) obj;
        this.f54948j = networkData;
        r(networkData);
        this.f54949k.n(new a(this.f54951m, this.f54952n, this.f54953o, this.f54954p, this.f54955q));
        m(false);
        k();
    }

    public void n() {
        m(true);
        w wVar = this.f54944f.get();
        NetworkData w10 = wVar != null ? wVar.w() : null;
        if (w10 != null) {
            this.f54947i.n(w10);
        }
    }

    public void o() {
        m(false);
    }

    @NotNull
    public final f0<a> p() {
        return this.f54950l;
    }

    @NotNull
    public final f0<a> q() {
        return this.f54949k;
    }
}
