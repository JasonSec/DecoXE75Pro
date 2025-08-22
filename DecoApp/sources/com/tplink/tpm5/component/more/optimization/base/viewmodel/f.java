package com.tplink.tpm5.component.more.optimization.base.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean;
import com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean;
import com.tplink.tpm5.component.more.optimization.base.repository.a;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.e;
import io.reactivex.disposables.b;
import java.util.Iterator;
import java.util.List;

public class f extends h {

    /* renamed from: n  reason: collision with root package name */
    public static final int f64077n = 0;

    /* renamed from: o  reason: collision with root package name */
    public static final int f64078o = 1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f64079p = 2;

    /* renamed from: q  reason: collision with root package name */
    public static final int f64080q = 3;

    /* renamed from: r  reason: collision with root package name */
    public static final int f64081r = 4;

    /* renamed from: e  reason: collision with root package name */
    protected final MeshWirelessRepository f64082e = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    /* renamed from: f  reason: collision with root package name */
    protected final a f64083f = ((a) t.a(this.f60585c, a.class));

    /* renamed from: g  reason: collision with root package name */
    private final e f64084g = ((e) t.a(this.f60585c, e.class));

    /* renamed from: h  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.backhaul.repository.f f64085h = ((com.tplink.tpm5.component.more.backhaul.repository.f) t.a(this.f60585c, com.tplink.tpm5.component.more.backhaul.repository.f.class));

    /* renamed from: i  reason: collision with root package name */
    private final MeshNetworkManager f64086i = ((MeshNetworkManager) com.tplink.cloud.repository.f.a(this.f60392b, MeshNetworkManager.class));

    /* renamed from: j  reason: collision with root package name */
    private final f0<List<BandChannelBean>> f64087j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<List<BandChannelBean>> f64088k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<Integer> f64089l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<Boolean> f64090m = new f0<>();

    public f(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    private void E(List<BandChannelBean> list, int i10, BandChannelBean bandChannelBean) {
        if (bandChannelBean != null) {
            BandChannelBean bandChannelBean2 = (BandChannelBean) com.tplink.libtputility.serialize.a.a(bandChannelBean);
            if (i10 == bandChannelBean.getChannel()) {
                bandChannelBean2.setChannelStatus(BandChannelBean.BandChannelStatus.PERFECT);
                bandChannelBean2.setContentDescription((String) null);
            } else {
                bandChannelBean2.setContent(getApplication().getString(R.string.network_optimization_channel_optimized, new Object[]{Integer.valueOf(bandChannelBean.getChannel()), "%s", getApplication().getString(R.string.network_optimization_channel_optimized, new Object[]{Integer.valueOf(i10), "", ""})}));
                bandChannelBean2.setContentDescription(getApplication().getString(R.string.more_network_optimization_detail_channel_switch_label, new Object[]{String.valueOf(bandChannelBean.getChannel()), String.valueOf(i10)}));
                bandChannelBean2.setChannel(i10);
                bandChannelBean2.setChannelStatus(BandChannelBean.BandChannelStatus.OPTIMIZED);
            }
            list.add(bandChannelBean2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01f9  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01fe  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void F(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r14) {
        /*
            r13 = this;
            if (r14 != 0) goto L_0x0003
            return
        L_0x0003:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn2G4()
            java.lang.String r2 = "waiting"
            r3 = 0
            r4 = 2131957990(0x7f1318e6, float:1.955258E38)
            r5 = 2
            r6 = 2131953220(0x7f130644, float:1.9542905E38)
            r7 = 1
            r8 = 0
            if (r1 == 0) goto L_0x0063
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r1 = r1.getBackhaul()
            if (r1 == 0) goto L_0x0063
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn2G4()
            boolean r1 = r1.isWirelessBandEnable()
            if (r1 == 0) goto L_0x0063
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r1 = r1.getBackhaul()
            int r1 = r1.getChannel()
            android.app.Application r9 = r13.getApplication()
            java.lang.Object[] r10 = new java.lang.Object[r5]
            android.app.Application r11 = r13.getApplication()
            r12 = 2131961084(0x7f1324fc, float:1.9558855E38)
            java.lang.String r11 = r11.getString(r12)
            r10[r8] = r11
            android.app.Application r11 = r13.getApplication()
            java.lang.String r11 = r11.getString(r4)
            r10[r7] = r11
            java.lang.String r9 = r9.getString(r6, r10)
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r10 = new com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean
            r10.<init>(r9, r3, r1, r2)
            r0.add(r10)
        L_0x0063:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn5G1()
            if (r1 == 0) goto L_0x007f
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r1 = r1.getBackhaul()
            if (r1 == 0) goto L_0x007f
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn5G1()
            boolean r1 = r1.isWirelessBandEnable()
            if (r1 == 0) goto L_0x007f
            r1 = r7
            goto L_0x0080
        L_0x007f:
            r1 = r8
        L_0x0080:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r9 = r14.getBandOn5G2()
            if (r9 == 0) goto L_0x009c
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r9 = r14.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r9 = r9.getBackhaul()
            if (r9 == 0) goto L_0x009c
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r9 = r14.getBandOn5G2()
            boolean r9 = r9.isWirelessBandEnable()
            if (r9 == 0) goto L_0x009c
            r9 = r7
            goto L_0x009d
        L_0x009c:
            r9 = r8
        L_0x009d:
            if (r1 == 0) goto L_0x010c
            if (r9 == 0) goto L_0x010c
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r1 = r1.getBackhaul()
            int r1 = r1.getChannel()
            android.app.Application r9 = r13.getApplication()
            java.lang.Object[] r10 = new java.lang.Object[r5]
            android.app.Application r11 = r13.getApplication()
            r12 = 2131961100(0x7f13250c, float:1.9558887E38)
            java.lang.String r11 = r11.getString(r12)
            r10[r8] = r11
            android.app.Application r11 = r13.getApplication()
            java.lang.String r11 = r11.getString(r4)
            r10[r7] = r11
            java.lang.String r9 = r9.getString(r6, r10)
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r10 = new com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean
            r10.<init>(r9, r3, r1, r2)
            r0.add(r10)
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r1 = r1.getBackhaul()
            int r1 = r1.getChannel()
            android.app.Application r9 = r13.getApplication()
            java.lang.Object[] r10 = new java.lang.Object[r5]
            android.app.Application r11 = r13.getApplication()
            r12 = 2131961102(0x7f13250e, float:1.9558891E38)
            java.lang.String r11 = r11.getString(r12)
            r10[r8] = r11
            android.app.Application r11 = r13.getApplication()
            java.lang.String r11 = r11.getString(r4)
            r10[r7] = r11
            java.lang.String r9 = r9.getString(r6, r10)
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r10 = new com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean
            r10.<init>(r9, r3, r1, r2)
        L_0x0108:
            r0.add(r10)
            goto L_0x014a
        L_0x010c:
            if (r1 != 0) goto L_0x0110
            if (r9 == 0) goto L_0x014a
        L_0x0110:
            if (r1 == 0) goto L_0x0117
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn5G1()
            goto L_0x011b
        L_0x0117:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn5G2()
        L_0x011b:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r1 = r1.getBackhaul()
            int r1 = r1.getChannel()
            android.app.Application r9 = r13.getApplication()
            java.lang.Object[] r10 = new java.lang.Object[r5]
            android.app.Application r11 = r13.getApplication()
            r12 = 2131961096(0x7f132508, float:1.955888E38)
            java.lang.String r11 = r11.getString(r12)
            r10[r8] = r11
            android.app.Application r11 = r13.getApplication()
            java.lang.String r11 = r11.getString(r4)
            r10[r7] = r11
            java.lang.String r9 = r9.getString(r6, r10)
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r10 = new com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean
            r10.<init>(r9, r3, r1, r2)
            goto L_0x0108
        L_0x014a:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn6G()
            if (r1 == 0) goto L_0x0166
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r1 = r1.getBackhaul()
            if (r1 == 0) goto L_0x0166
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn6G()
            boolean r1 = r1.isWirelessBandEnable()
            if (r1 == 0) goto L_0x0166
            r1 = r7
            goto L_0x0167
        L_0x0166:
            r1 = r8
        L_0x0167:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r9 = r14.getBandOn6G2()
            if (r9 == 0) goto L_0x0183
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r9 = r14.getBandOn6G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r9 = r9.getBackhaul()
            if (r9 == 0) goto L_0x0183
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r9 = r14.getBandOn6G2()
            boolean r9 = r9.isWirelessBandEnable()
            if (r9 == 0) goto L_0x0183
            r9 = r7
            goto L_0x0184
        L_0x0183:
            r9 = r8
        L_0x0184:
            if (r1 == 0) goto L_0x01f3
            if (r9 == 0) goto L_0x01f3
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r14.getBandOn6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r1 = r1.getBackhaul()
            int r1 = r1.getChannel()
            android.app.Application r9 = r13.getApplication()
            java.lang.Object[] r10 = new java.lang.Object[r5]
            android.app.Application r11 = r13.getApplication()
            r12 = 2131961113(0x7f132519, float:1.9558914E38)
            java.lang.String r11 = r11.getString(r12)
            r10[r8] = r11
            android.app.Application r11 = r13.getApplication()
            java.lang.String r11 = r11.getString(r4)
            r10[r7] = r11
            java.lang.String r9 = r9.getString(r6, r10)
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r10 = new com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean
            r10.<init>(r9, r3, r1, r2)
            r0.add(r10)
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r14 = r14.getBandOn6G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r14 = r14.getBackhaul()
            int r14 = r14.getChannel()
            android.app.Application r1 = r13.getApplication()
            java.lang.Object[] r5 = new java.lang.Object[r5]
            android.app.Application r9 = r13.getApplication()
            r10 = 2131961114(0x7f13251a, float:1.9558916E38)
            java.lang.String r9 = r9.getString(r10)
            r5[r8] = r9
            android.app.Application r8 = r13.getApplication()
            java.lang.String r4 = r8.getString(r4)
            r5[r7] = r4
            java.lang.String r1 = r1.getString(r6, r5)
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r4 = new com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean
            r4.<init>(r1, r3, r14, r2)
        L_0x01ef:
            r0.add(r4)
            goto L_0x0231
        L_0x01f3:
            if (r1 != 0) goto L_0x01f7
            if (r9 == 0) goto L_0x0231
        L_0x01f7:
            if (r1 == 0) goto L_0x01fe
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r14 = r14.getBandOn6G()
            goto L_0x0202
        L_0x01fe:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r14 = r14.getBandOn6G2()
        L_0x0202:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r14 = r14.getBackhaul()
            int r14 = r14.getChannel()
            android.app.Application r1 = r13.getApplication()
            java.lang.Object[] r5 = new java.lang.Object[r5]
            android.app.Application r9 = r13.getApplication()
            r10 = 2131961107(0x7f132513, float:1.9558902E38)
            java.lang.String r9 = r9.getString(r10)
            r5[r8] = r9
            android.app.Application r8 = r13.getApplication()
            java.lang.String r4 = r8.getString(r4)
            r5[r7] = r4
            java.lang.String r1 = r1.getString(r6, r5)
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r4 = new com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean
            r4.<init>(r1, r3, r14, r2)
            goto L_0x01ef
        L_0x0231:
            androidx.lifecycle.f0<java.util.List<com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean>> r14 = r13.f64087j
            r14.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.optimization.base.viewmodel.f.F(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0180  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01a4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void G(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r8) {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            androidx.lifecycle.f0<java.util.List<com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean>> r1 = r7.f64087j
            java.lang.Object r1 = r1.f()
            if (r1 == 0) goto L_0x001b
            java.util.ArrayList r1 = new java.util.ArrayList
            androidx.lifecycle.f0<java.util.List<com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean>> r2 = r7.f64087j
            java.lang.Object r2 = r2.f()
            java.util.Collection r2 = (java.util.Collection) r2
            r1.<init>(r2)
            goto L_0x0020
        L_0x001b:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0020:
            java.lang.String r2 = "perfect"
            if (r8 != 0) goto L_0x003e
            java.util.Iterator r8 = r1.iterator()
        L_0x0028:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x0038
            java.lang.Object r0 = r8.next()
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r0 = (com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean) r0
            r0.setChannelStatus(r2)
            goto L_0x0028
        L_0x0038:
            androidx.lifecycle.f0<java.util.List<com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean>> r8 = r7.f64088k
            r8.n(r1)
            return
        L_0x003e:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn2G4()
            if (r3 == 0) goto L_0x006e
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r3 = r3.getBackhaul()
            if (r3 == 0) goto L_0x006e
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn2G4()
            boolean r3 = r3.isWirelessBandEnable()
            if (r3 == 0) goto L_0x006e
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r3 = r3.getBackhaul()
            int r3 = r3.getChannel()
            r4 = 2131961084(0x7f1324fc, float:1.9558855E38)
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r4 = r7.k(r4, r1)
            r7.E(r0, r3, r4)
        L_0x006e:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G1()
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x008c
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r3 = r3.getBackhaul()
            if (r3 == 0) goto L_0x008c
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G1()
            boolean r3 = r3.isWirelessBandEnable()
            if (r3 == 0) goto L_0x008c
            r3 = r5
            goto L_0x008d
        L_0x008c:
            r3 = r4
        L_0x008d:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r6 = r8.getBandOn5G2()
            if (r6 == 0) goto L_0x00a9
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r6 = r8.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r6 = r6.getBackhaul()
            if (r6 == 0) goto L_0x00a9
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r6 = r8.getBandOn5G2()
            boolean r6 = r6.isWirelessBandEnable()
            if (r6 == 0) goto L_0x00a9
            r6 = r5
            goto L_0x00aa
        L_0x00a9:
            r6 = r4
        L_0x00aa:
            if (r3 == 0) goto L_0x00db
            if (r6 == 0) goto L_0x00db
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r3 = r3.getBackhaul()
            int r3 = r3.getChannel()
            r6 = 2131961100(0x7f13250c, float:1.9558887E38)
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r6 = r7.k(r6, r1)
            r7.E(r0, r3, r6)
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r3 = r3.getBackhaul()
            int r3 = r3.getChannel()
            r6 = 2131961102(0x7f13250e, float:1.9558891E38)
        L_0x00d3:
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r6 = r7.k(r6, r1)
            r7.E(r0, r3, r6)
            goto L_0x00f6
        L_0x00db:
            if (r3 != 0) goto L_0x00df
            if (r6 == 0) goto L_0x00f6
        L_0x00df:
            if (r3 == 0) goto L_0x00e6
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G1()
            goto L_0x00ea
        L_0x00e6:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G2()
        L_0x00ea:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r3 = r3.getBackhaul()
            int r3 = r3.getChannel()
            r6 = 2131961096(0x7f132508, float:1.955888E38)
            goto L_0x00d3
        L_0x00f6:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn6G()
            if (r3 == 0) goto L_0x0112
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r3 = r3.getBackhaul()
            if (r3 == 0) goto L_0x0112
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn6G()
            boolean r3 = r3.isWirelessBandEnable()
            if (r3 == 0) goto L_0x0112
            r3 = r5
            goto L_0x0113
        L_0x0112:
            r3 = r4
        L_0x0113:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r6 = r8.getBandOn6G2()
            if (r6 == 0) goto L_0x012e
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r6 = r8.getBandOn6G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r6 = r6.getBackhaul()
            if (r6 == 0) goto L_0x012e
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r6 = r8.getBandOn6G2()
            boolean r6 = r6.isWirelessBandEnable()
            if (r6 == 0) goto L_0x012e
            r4 = r5
        L_0x012e:
            if (r3 == 0) goto L_0x015f
            if (r4 == 0) goto L_0x015f
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r3 = r3.getBackhaul()
            int r3 = r3.getChannel()
            r4 = 2131961113(0x7f132519, float:1.9558914E38)
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r4 = r7.k(r4, r1)
            r7.E(r0, r3, r4)
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r8 = r8.getBandOn6G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r8 = r8.getBackhaul()
            int r8 = r8.getChannel()
            r3 = 2131961114(0x7f13251a, float:1.9558916E38)
        L_0x0157:
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r3 = r7.k(r3, r1)
            r7.E(r0, r8, r3)
            goto L_0x017a
        L_0x015f:
            if (r3 != 0) goto L_0x0163
            if (r4 == 0) goto L_0x017a
        L_0x0163:
            if (r3 == 0) goto L_0x016a
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r8 = r8.getBandOn6G()
            goto L_0x016e
        L_0x016a:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r8 = r8.getBandOn6G2()
        L_0x016e:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBackhaulBean r8 = r8.getBackhaul()
            int r8 = r8.getChannel()
            r3 = 2131961107(0x7f132513, float:1.9558902E38)
            goto L_0x0157
        L_0x017a:
            boolean r8 = r0.isEmpty()
            if (r8 == 0) goto L_0x01a4
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r1)
            java.util.Iterator r8 = r8.iterator()
        L_0x0189:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x01a7
            java.lang.Object r1 = r8.next()
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r1 = (com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean) r1
            if (r1 != 0) goto L_0x0198
            goto L_0x0189
        L_0x0198:
            com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean r3 = new com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean
            r3.<init>(r1)
            r3.setChannelStatus(r2)
            r0.add(r3)
            goto L_0x0189
        L_0x01a4:
            r7.H(r5)
        L_0x01a7:
            androidx.lifecycle.f0<java.util.List<com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean>> r8 = r7.f64088k
            r8.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.optimization.base.viewmodel.f.G(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean):void");
    }

    private BandChannelBean k(int i10, List<BandChannelBean> list) {
        for (BandChannelBean next : list) {
            if (getApplication().getString(R.string.common_placeholder_within_blank, new Object[]{getApplication().getString(i10), getApplication().getString(R.string.network_optimization_wifi_interference_success)}).equals(next.getBand())) {
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(boolean z10, WirelessInfoBean wirelessInfoBean) throws Exception {
        if (z10) {
            G(wirelessInfoBean);
        } else {
            F(wirelessInfoBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(boolean z10, Throwable th2) throws Exception {
        if (z10) {
            G(new WirelessInfoBean());
        } else {
            F(new WirelessInfoBean());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(b bVar) throws Exception {
        this.f64089l.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Boolean bool) throws Exception {
        f0<Integer> f0Var;
        int i10;
        if (bool == null || Boolean.TRUE.equals(bool)) {
            f0Var = this.f64089l;
            i10 = 0;
        } else {
            f0Var = this.f64089l;
            i10 = 1;
        }
        f0Var.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        this.f64089l.n(1);
    }

    /* access modifiers changed from: protected */
    public io.reactivex.a A() {
        td.a.e("NetworkOptimize", "connectNetworkAction");
        return this.f64086i.P2(this.f60585c).s0();
    }

    public void B(boolean z10) {
        this.f64083f.f(z10);
    }

    public void C(int i10) {
        this.f64089l.n(Integer.valueOf(i10));
    }

    public void D(boolean z10) {
        this.f64090m.n(Boolean.valueOf(z10));
    }

    public void H(boolean z10) {
        p.t().c3(z10, this.f64088k.f());
    }

    public void h(boolean z10) {
        this.f64082e.n0().subscribe(new a(this, z10), new b(this, z10));
    }

    public LiveData<Integer> i() {
        return this.f64089l;
    }

    public LiveData<List<BandChannelBean>> j() {
        return this.f64088k;
    }

    public LiveData<Boolean> l() {
        return this.f64090m;
    }

    public void m() {
        this.f64083f.e().doOnSubscribe(new c(this)).subscribe(new d(this), new e(this));
    }

    public void n() {
        if (p()) {
            td.a.e("NetworkOptimize", "getBackhaulOptimizationInfo");
            this.f64085h.k().subscribe();
        }
        k f10 = this.f64082e.p0().f();
        if (f10 == null || f10.c() == null) {
            h(false);
        } else {
            F((WirelessInfoBean) f10.c());
        }
    }

    public LiveData<List<BandChannelBean>> o() {
        return this.f64087j;
    }

    public boolean p() {
        return this.f60585c.x1();
    }

    public boolean q() {
        return this.f60585c.D1(2);
    }

    public boolean r() {
        WirelessBandwidthSwitchBean o10 = this.f64084g.o();
        if (o10 == null || !q()) {
            return false;
        }
        return o10.hasAnyManuallyChannel();
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return this.f60585c.m7();
    }

    public boolean u(List<BandChannelBean> list) {
        k f10;
        boolean z10;
        if (!p() || list == null || list.isEmpty() || (f10 = this.f64085h.j().f()) == null || f10.c() == null) {
            return false;
        }
        String string = getApplication().getString(R.string.common_placeholder_within_blank, new Object[]{getApplication().getString(R.string.wireless_band_2_4), getApplication().getString(R.string.network_optimization_wifi_interference_success)});
        Iterator<BandChannelBean> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z10 = false;
                break;
            }
            BandChannelBean next = it2.next();
            if (next != null && string.equals(next.getBand()) && BandChannelBean.BandChannelStatus.OPTIMIZED.equals(next.getChannelStatus())) {
                z10 = true;
                break;
            }
        }
        return z10 && BackhaulOptimizationBean.LinkMode.MODE_WIRELESS_LINK_UP.equals(((BackhaulOptimizationBean) f10.c()).getMode()) && !this.f60585c.M2();
    }
}
