package com.tplink.tpm5.component.network.dpiqos.repository;

import androidx.core.app.NotificationCompat;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.data.qos.dpi.model.b;
import com.tplink.apps.data.qos.dpi.model.c;
import com.tplink.apps.data.qos.dpi.model.d;
import com.tplink.apps.data.qos.dpi.model.e;
import com.tplink.apps.data.qos.dpi.model.f;
import com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosInfoResult;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosModeBean;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosModeInfo;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosModifyParams;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.SpeedUpAppBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0006\u001a\n\u0010\u000b\u001a\u00020\n*\u00020\t\u001a\n\u0010\f\u001a\u00020\t*\u00020\n\u001a\n\u0010\u000f\u001a\u00020\u000e*\u00020\r\u001a\n\u0010\u0010\u001a\u00020\r*\u00020\u000e\u001a\f\u0010\u0012\u001a\u00020\u0011*\u0004\u0018\u00010\u0011\u001a\f\u0010\u0013\u001a\u00020\u0011*\u0004\u0018\u00010\u0011\u001a\n\u0010\u0016\u001a\u00020\u0015*\u00020\u0014\u001a\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u0017\u001a\n\u0010\u001b\u001a\u00020\u0011*\u00020\u001a¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/d;", "Lcom/tplink/tpm5/component/network/dpiqos/repository/bo/DpiQosModifyParams;", "i", "Lcom/tplink/tpm5/component/network/dpiqos/repository/bo/DpiQosInfoResult;", "Lcom/tplink/apps/data/qos/dpi/model/b;", "d", "Lcom/tplink/tpm5/component/network/dpiqos/repository/bo/DpiQosModeInfo;", "Lcom/tplink/apps/data/qos/dpi/model/a;", "h", "Lcom/tplink/tpm5/component/network/dpiqos/repository/bo/DpiQosModeBean;", "Lcom/tplink/apps/data/qos/dpi/model/c;", "f", "g", "Lcom/tplink/tpm5/component/network/dpiqos/repository/bo/SpeedUpAppBean;", "Lcom/tplink/apps/data/qos/dpi/model/e;", "k", "l", "", "e", "c", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/DpiAppBlockBean;", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "j", "Lcom/tplink/tpm5/component/more/speedtest/repository/bo/SpeedTestBean;", "Lcom/tplink/apps/data/qos/dpi/model/f;", "a", "Lcom/tplink/tpm5/component/more/speedtest/repository/bo/EnumTMPSpeedTestStatus;", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class i {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f74048a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus[] r0 = com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus r1 = com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus.DOWNLOAD     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus r1 = com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus.UPLOAD     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus r1 = com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus.IDLE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f74048a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.dpiqos.repository.i.a.<clinit>():void");
        }
    }

    @Nullable
    public static final f a(@Nullable SpeedTestBean speedTestBean) {
        if (speedTestBean == null) {
            return null;
        }
        EnumTMPSpeedTestStatus status = speedTestBean.getStatus();
        f0.o(status, NotificationCompat.F0);
        return new f(b(status), speedTestBean.isEverTested(), speedTestBean.getDownloadSpeed(), speedTestBean.getUploadSpeed(), speedTestBean.getLastSpeedTestTime());
    }

    @NotNull
    public static final String b(@NotNull EnumTMPSpeedTestStatus enumTMPSpeedTestStatus) {
        f0.p(enumTMPSpeedTestStatus, "<this>");
        int i10 = a.f74048a[enumTMPSpeedTestStatus.ordinal()];
        if (i10 == 1) {
            return "down_test";
        }
        if (i10 == 2) {
            return "up_test";
        }
        if (i10 == 3) {
            return "idle";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0036 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String c(@org.jetbrains.annotations.Nullable java.lang.String r1) {
        /*
            if (r1 == 0) goto L_0x0036
            int r0 = r1.hashCode()
            switch(r0) {
                case -1287364786: goto L_0x002e;
                case -953378361: goto L_0x0025;
                case -897050771: goto L_0x001c;
                case 3165170: goto L_0x0013;
                case 1685963400: goto L_0x000a;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x0036
        L_0x000a:
            java.lang.String r0 = "online_conference"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0036
        L_0x0013:
            java.lang.String r0 = "game"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0036
        L_0x001c:
            java.lang.String r0 = "social"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0036
        L_0x0025:
            java.lang.String r0 = "streaming_media"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0036
        L_0x002e:
            java.lang.String r0 = "file_transfer"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
        L_0x0036:
            java.lang.String r0 = "custom"
        L_0x0038:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.dpiqos.repository.i.c(java.lang.String):java.lang.String");
    }

    @NotNull
    public static final b d(@NotNull DpiQosInfoResult dpiQosInfoResult) {
        ArrayList arrayList;
        f0.p(dpiQosInfoResult, "<this>");
        boolean isHasSetDpiQos = dpiQosInfoResult.isHasSetDpiQos();
        int dpiCustomModeMaxCount = dpiQosInfoResult.getDpiCustomModeMaxCount();
        List<Integer> mostUsedApps = dpiQosInfoResult.getMostUsedApps();
        boolean isEnable = dpiQosInfoResult.isEnable();
        Integer upstreamBandwidth = dpiQosInfoResult.getUpstreamBandwidth();
        Integer downstreamBandwidth = dpiQosInfoResult.getDownstreamBandwidth();
        List<DpiQosModeBean> dpiQosModeInfoList = dpiQosInfoResult.getDpiQosModeInfoList();
        if (dpiQosModeInfoList != null) {
            Iterable<DpiQosModeBean> iterable = dpiQosModeInfoList;
            ArrayList arrayList2 = new ArrayList(v.Z(iterable, 10));
            for (DpiQosModeBean dpiQosModeBean : iterable) {
                f0.o(dpiQosModeBean, "it");
                arrayList2.add(f(dpiQosModeBean));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new b(isHasSetDpiQos, dpiCustomModeMaxCount, mostUsedApps, isEnable, upstreamBandwidth, downstreamBandwidth, arrayList);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0036 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String e(@org.jetbrains.annotations.Nullable java.lang.String r1) {
        /*
            if (r1 == 0) goto L_0x0036
            int r0 = r1.hashCode()
            switch(r0) {
                case -1287364786: goto L_0x002e;
                case -953378361: goto L_0x0025;
                case -897050771: goto L_0x001c;
                case 3165170: goto L_0x0013;
                case 1685963400: goto L_0x000a;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x0036
        L_0x000a:
            java.lang.String r0 = "online_conference"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0036
        L_0x0013:
            java.lang.String r0 = "game"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0036
        L_0x001c:
            java.lang.String r0 = "social"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0036
        L_0x0025:
            java.lang.String r0 = "streaming_media"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0036
        L_0x002e:
            java.lang.String r0 = "file_transfer"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
        L_0x0036:
            java.lang.String r0 = "custom"
        L_0x0038:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.dpiqos.repository.i.e(java.lang.String):java.lang.String");
    }

    @NotNull
    public static final c f(@NotNull DpiQosModeBean dpiQosModeBean) {
        f0.p(dpiQosModeBean, "<this>");
        String id2 = dpiQosModeBean.getId();
        Boolean isSelected = dpiQosModeBean.isSelected();
        String name = dpiQosModeBean.getName();
        String e10 = e(dpiQosModeBean.getMode());
        Boolean speedUpMode = dpiQosModeBean.getSpeedUpMode();
        Integer priority = dpiQosModeBean.getPriority();
        String icon = dpiQosModeBean.getIcon();
        Boolean isAllAppApply = dpiQosModeBean.isAllAppApply();
        List<Integer> categoryList = dpiQosModeBean.getCategoryList();
        f0.o(categoryList, "categoryList");
        Iterable<Integer> iterable = categoryList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (Integer valueOf : iterable) {
            arrayList.add(String.valueOf(valueOf));
        }
        List<Integer> appList = dpiQosModeBean.getAppList();
        f0.o(appList, "appList");
        Iterable<Integer> iterable2 = appList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (Integer valueOf2 : iterable2) {
            arrayList2.add(String.valueOf(valueOf2));
        }
        SpeedUpAppBean speedUpApps = dpiQosModeBean.getSpeedUpApps();
        return new c(id2, isSelected, name, e10, speedUpMode, priority, icon, isAllAppApply, arrayList, arrayList2, speedUpApps != null ? k(speedUpApps) : null);
    }

    @NotNull
    public static final DpiQosModeBean g(@NotNull c cVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        f0.p(cVar, "<this>");
        String x10 = cVar.x();
        Boolean A = cVar.A();
        String name = cVar.getName();
        String c10 = c(cVar.y());
        Boolean D = cVar.D();
        Integer z10 = cVar.z();
        String w10 = cVar.w();
        Boolean C = cVar.C();
        List<String> v10 = cVar.v();
        if (v10 != null) {
            Iterable<String> iterable = v10;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (String parseInt : iterable) {
                arrayList.add(Integer.valueOf(Integer.parseInt(parseInt)));
            }
        } else {
            arrayList = null;
        }
        List<String> u10 = cVar.u();
        if (u10 != null) {
            Iterable<String> iterable2 = u10;
            arrayList2 = new ArrayList(v.Z(iterable2, 10));
            for (String parseInt2 : iterable2) {
                arrayList2.add(Integer.valueOf(Integer.parseInt(parseInt2)));
            }
        } else {
            arrayList2 = null;
        }
        e B = cVar.B();
        return new DpiQosModeBean(x10, A, name, c10, D, z10, w10, C, arrayList, arrayList2, B != null ? l(B) : null);
    }

    @NotNull
    public static final com.tplink.apps.data.qos.dpi.model.a h(@NotNull DpiQosModeInfo dpiQosModeInfo) {
        ArrayList arrayList;
        f0.p(dpiQosModeInfo, "<this>");
        List<DpiQosModeBean> dpiQosModeInfoList = dpiQosModeInfo.getDpiQosModeInfoList();
        if (dpiQosModeInfoList != null) {
            Iterable<DpiQosModeBean> iterable = dpiQosModeInfoList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (DpiQosModeBean dpiQosModeBean : iterable) {
                f0.o(dpiQosModeBean, "it");
                arrayList.add(f(dpiQosModeBean));
            }
        } else {
            arrayList = null;
        }
        return new com.tplink.apps.data.qos.dpi.model.a(arrayList);
    }

    @NotNull
    public static final DpiQosModifyParams i(@NotNull d dVar) {
        ArrayList arrayList;
        f0.p(dVar, "<this>");
        boolean d10 = dVar.d();
        Integer e10 = dVar.e();
        Integer c10 = dVar.c();
        List<c> a10 = dVar.a();
        if (a10 != null) {
            Iterable<c> iterable = a10;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (c g10 : iterable) {
                arrayList.add(g(g10));
            }
        } else {
            arrayList = null;
        }
        return new DpiQosModifyParams(d10, e10, c10, arrayList);
    }

    @NotNull
    public static final SceneAppMetadata j(@NotNull DpiAppBlockBean dpiAppBlockBean) {
        f0.p(dpiAppBlockBean, "<this>");
        return new SceneAppMetadata(String.valueOf(dpiAppBlockBean.getCategoryId()), com.tplink.apps.feature.parentalcontrols.athome.utils.e.c(Integer.valueOf(dpiAppBlockBean.getCategoryId())), String.valueOf(dpiAppBlockBean.getAppId()), dpiAppBlockBean.getAppName(), (String) null, (Map) null, 48, (u) null);
    }

    @NotNull
    public static final e k(@NotNull SpeedUpAppBean speedUpAppBean) {
        f0.p(speedUpAppBean, "<this>");
        List<Integer> categoryList = speedUpAppBean.getCategoryList();
        f0.o(categoryList, "categoryList");
        Iterable<Integer> iterable = categoryList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (Integer valueOf : iterable) {
            arrayList.add(String.valueOf(valueOf));
        }
        List<Integer> appList = speedUpAppBean.getAppList();
        f0.o(appList, "appList");
        Iterable<Integer> iterable2 = appList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (Integer valueOf2 : iterable2) {
            arrayList2.add(String.valueOf(valueOf2));
        }
        return new e(arrayList, arrayList2);
    }

    @NotNull
    public static final SpeedUpAppBean l(@NotNull e eVar) {
        f0.p(eVar, "<this>");
        Iterable<String> f10 = eVar.f();
        ArrayList arrayList = new ArrayList(v.Z(f10, 10));
        for (String parseInt : f10) {
            arrayList.add(Integer.valueOf(Integer.parseInt(parseInt)));
        }
        Iterable<String> e10 = eVar.e();
        ArrayList arrayList2 = new ArrayList(v.Z(e10, 10));
        for (String parseInt2 : e10) {
            arrayList2.add(Integer.valueOf(Integer.parseInt(parseInt2)));
        }
        return new SpeedUpAppBean(arrayList, arrayList2);
    }
}
