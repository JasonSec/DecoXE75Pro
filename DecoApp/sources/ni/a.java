package ni;

import com.tplink.apps.data.trafficusage.model.DetailTrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import com.tplink.apps.feature.parentalcontrols.athome.utils.e;
import com.tplink.nbu.bean.traffic.TrafficUsageAppResult;
import com.tplink.nbu.bean.traffic.TrafficUsageCategoryResult;
import com.tplink.nbu.bean.traffic.TrafficUsageClientResult;
import com.tplink.nbu.bean.traffic.TrafficUsageDetailResult;
import com.tplink.nbu.bean.traffic.TrafficUsageRecordResult;
import com.tplink.nbu.bean.traffic.TrafficUsageResult;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.AppCategoryTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.ClientTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageClientInfoResult;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003\u001a>\u0010\r\u001a\u00020\f*\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00070\u0007\u001a>\u0010\u0010\u001a\u00020\u000f*\u00020\u000e2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00070\u0007\u001a\n\u0010\u0012\u001a\u00020\u0000*\u00020\u0011\u001a\n\u0010\u0014\u001a\u00020\u0003*\u00020\u0013\u001a\n\u0010\u0016\u001a\u00020\u000e*\u00020\u0015\u001a\n\u0010\u0018\u001a\u00020\u000e*\u00020\u0017\u001a\n\u0010\u001a\u001a\u00020\u0006*\u00020\u0019\u001a\u0012\u0010\u001c\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\t\u001a\u0012\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u001f"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "g", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/ClientTrafficUsageBean;", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "h", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;", "", "", "", "appIconMap", "appNameMap", "Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;", "e", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/AppCategoryTrafficUsageBean;", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageAppCategoryBean;", "f", "Lcom/tplink/nbu/bean/traffic/TrafficUsageResult;", "j", "Lcom/tplink/nbu/bean/traffic/TrafficUsageClientResult;", "c", "Lcom/tplink/nbu/bean/traffic/TrafficUsageAppResult;", "a", "Lcom/tplink/nbu/bean/traffic/TrafficUsageCategoryResult;", "b", "Lcom/tplink/nbu/bean/traffic/TrafficUsageDetailResult;", "i", "clientMac", "d", "period", "k", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    @NotNull
    public static final AppCategoryTrafficUsageBean a(@NotNull TrafficUsageAppResult trafficUsageAppResult) {
        ArrayList arrayList;
        ArrayList arrayList2;
        f0.p(trafficUsageAppResult, "<this>");
        String appId = trafficUsageAppResult.getAppId();
        long totalDownloadTraffic = trafficUsageAppResult.getTotalDownloadTraffic();
        long totalUploadTraffic = trafficUsageAppResult.getTotalUploadTraffic();
        List<TrafficUsageRecordResult> downloadTraffic = trafficUsageAppResult.getDownloadTraffic();
        if (downloadTraffic != null) {
            Iterable<TrafficUsageRecordResult> iterable = downloadTraffic;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (TrafficUsageRecordResult traffic : iterable) {
                arrayList.add(Long.valueOf(traffic.getTraffic()));
            }
        } else {
            arrayList = new ArrayList();
        }
        List<TrafficUsageRecordResult> uploadTraffic = trafficUsageAppResult.getUploadTraffic();
        if (uploadTraffic != null) {
            Iterable<TrafficUsageRecordResult> iterable2 = uploadTraffic;
            ArrayList arrayList3 = new ArrayList(v.Z(iterable2, 10));
            for (TrafficUsageRecordResult traffic2 : iterable2) {
                arrayList3.add(Long.valueOf(traffic2.getTraffic()));
            }
            arrayList2 = arrayList3;
        } else {
            arrayList2 = new ArrayList();
        }
        return new AppCategoryTrafficUsageBean(appId, (String) null, totalDownloadTraffic, totalUploadTraffic, arrayList, arrayList2);
    }

    @NotNull
    public static final AppCategoryTrafficUsageBean b(@NotNull TrafficUsageCategoryResult trafficUsageCategoryResult) {
        ArrayList arrayList;
        ArrayList arrayList2;
        f0.p(trafficUsageCategoryResult, "<this>");
        String categoryId = trafficUsageCategoryResult.getCategoryId();
        long totalDownloadTraffic = trafficUsageCategoryResult.getTotalDownloadTraffic();
        long totalUploadTraffic = trafficUsageCategoryResult.getTotalUploadTraffic();
        List<TrafficUsageRecordResult> downloadTraffic = trafficUsageCategoryResult.getDownloadTraffic();
        if (downloadTraffic != null) {
            Iterable<TrafficUsageRecordResult> iterable = downloadTraffic;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (TrafficUsageRecordResult traffic : iterable) {
                arrayList.add(Long.valueOf(traffic.getTraffic()));
            }
        } else {
            arrayList = new ArrayList();
        }
        List<TrafficUsageRecordResult> uploadTraffic = trafficUsageCategoryResult.getUploadTraffic();
        if (uploadTraffic != null) {
            Iterable<TrafficUsageRecordResult> iterable2 = uploadTraffic;
            ArrayList arrayList3 = new ArrayList(v.Z(iterable2, 10));
            for (TrafficUsageRecordResult traffic2 : iterable2) {
                arrayList3.add(Long.valueOf(traffic2.getTraffic()));
            }
            arrayList2 = arrayList3;
        } else {
            arrayList2 = new ArrayList();
        }
        return new AppCategoryTrafficUsageBean((String) null, categoryId, totalDownloadTraffic, totalUploadTraffic, arrayList, arrayList2);
    }

    @NotNull
    public static final ClientTrafficUsageBean c(@NotNull TrafficUsageClientResult trafficUsageClientResult) {
        f0.p(trafficUsageClientResult, "<this>");
        return new ClientTrafficUsageBean(xd.a.a(trafficUsageClientResult.getClientName()), trafficUsageClientResult.getClientType(), (String) null, trafficUsageClientResult.getClientId(), trafficUsageClientResult.getTotalDownloadTraffic(), trafficUsageClientResult.getTotalUploadTraffic(), new ArrayList(), new ArrayList());
    }

    @NotNull
    public static final ClientTrafficUsageBean d(@NotNull TrafficUsageDetailResult trafficUsageDetailResult, @NotNull String str) {
        long j10;
        f0.p(trafficUsageDetailResult, "<this>");
        f0.p(str, "clientMac");
        ClientTrafficUsageBean clientTrafficUsageBean = new ClientTrafficUsageBean();
        clientTrafficUsageBean.setClientMac(str);
        List<TrafficUsageRecordResult> uploadTraffic = trafficUsageDetailResult.getUploadTraffic();
        if (uploadTraffic != null) {
            Iterable<TrafficUsageRecordResult> iterable = uploadTraffic;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (TrafficUsageRecordResult traffic : iterable) {
                arrayList.add(Long.valueOf(traffic.getTraffic()));
            }
            clientTrafficUsageBean.getTrafficUsedListUpload().addAll(arrayList);
        }
        List<TrafficUsageRecordResult> downloadTraffic = trafficUsageDetailResult.getDownloadTraffic();
        if (downloadTraffic != null) {
            Iterable<TrafficUsageRecordResult> iterable2 = downloadTraffic;
            ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
            for (TrafficUsageRecordResult traffic2 : iterable2) {
                arrayList2.add(Long.valueOf(traffic2.getTraffic()));
            }
            clientTrafficUsageBean.getTrafficUsedListDownload().addAll(arrayList2);
        }
        List<TrafficUsageRecordResult> uploadTraffic2 = trafficUsageDetailResult.getUploadTraffic();
        long j11 = 0;
        if (uploadTraffic2 != null) {
            j10 = 0;
            for (TrafficUsageRecordResult traffic3 : uploadTraffic2) {
                j10 += traffic3.getTraffic();
            }
        } else {
            j10 = 0;
        }
        clientTrafficUsageBean.setTrafficUsageUpload(j10);
        List<TrafficUsageRecordResult> downloadTraffic2 = trafficUsageDetailResult.getDownloadTraffic();
        if (downloadTraffic2 != null) {
            for (TrafficUsageRecordResult traffic4 : downloadTraffic2) {
                j11 += traffic4.getTraffic();
            }
        }
        clientTrafficUsageBean.setTrafficUsageDownload(j11);
        return clientTrafficUsageBean;
    }

    @NotNull
    public static final DetailTrafficUsageBean e(@NotNull TrafficUsageClientInfoResult trafficUsageClientInfoResult, @NotNull Map<Integer, String> map, @NotNull Map<Integer, ? extends Map<String, String>> map2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Map<Integer, String> map3 = map;
        Map<Integer, ? extends Map<String, String>> map4 = map2;
        f0.p(trafficUsageClientInfoResult, "<this>");
        f0.p(map3, "appIconMap");
        f0.p(map4, "appNameMap");
        int sum = trafficUsageClientInfoResult.getSum();
        String k10 = k(trafficUsageClientInfoResult.getPeriodMode());
        long trafficUsageDownload = trafficUsageClientInfoResult.getTrafficUsageDownload();
        long trafficUsageUpload = trafficUsageClientInfoResult.getTrafficUsageUpload();
        ArrayList arrayList3 = new ArrayList(trafficUsageClientInfoResult.getTotalTrafficUsedListDownload());
        ArrayList arrayList4 = new ArrayList(trafficUsageClientInfoResult.getTotalTrafficUsedListUpload());
        List<AppCategoryTrafficUsageBean> appTrafficUsageList = trafficUsageClientInfoResult.getAppTrafficUsageList();
        if (appTrafficUsageList != null) {
            Iterable<AppCategoryTrafficUsageBean> iterable = appTrafficUsageList;
            ArrayList arrayList5 = new ArrayList(v.Z(iterable, 10));
            for (AppCategoryTrafficUsageBean appCategoryTrafficUsageBean : iterable) {
                f0.o(appCategoryTrafficUsageBean, "bean");
                arrayList5.add(f(appCategoryTrafficUsageBean, map3, map4));
            }
            arrayList = new ArrayList(arrayList5);
        } else {
            arrayList = null;
        }
        List<AppCategoryTrafficUsageBean> categoryTrafficUsageList = trafficUsageClientInfoResult.getCategoryTrafficUsageList();
        if (categoryTrafficUsageList != null) {
            Iterable<AppCategoryTrafficUsageBean> iterable2 = categoryTrafficUsageList;
            ArrayList arrayList6 = new ArrayList(v.Z(iterable2, 10));
            for (AppCategoryTrafficUsageBean appCategoryTrafficUsageBean2 : iterable2) {
                f0.o(appCategoryTrafficUsageBean2, "bean");
                arrayList6.add(f(appCategoryTrafficUsageBean2, map3, map4));
            }
            arrayList2 = new ArrayList(arrayList6);
        } else {
            arrayList2 = null;
        }
        return new DetailTrafficUsageBean(sum, k10, trafficUsageDownload, trafficUsageUpload, arrayList3, arrayList4, arrayList, arrayList2);
    }

    @NotNull
    public static final TrafficUsageAppCategoryBean f(@NotNull AppCategoryTrafficUsageBean appCategoryTrafficUsageBean, @NotNull Map<Integer, String> map, @NotNull Map<Integer, ? extends Map<String, String>> map2) {
        Map<Integer, String> map3 = map;
        Map<Integer, ? extends Map<String, String>> map4 = map2;
        f0.p(appCategoryTrafficUsageBean, "<this>");
        f0.p(map3, "appIconMap");
        f0.p(map4, "appNameMap");
        String appId = appCategoryTrafficUsageBean.getAppId();
        String appId2 = appCategoryTrafficUsageBean.getAppId();
        String str = appId2 != null ? map3.get(Integer.valueOf(Integer.parseInt(appId2))) : null;
        String appId3 = appCategoryTrafficUsageBean.getAppId();
        Map map5 = appId3 != null ? (Map) map4.get(Integer.valueOf(Integer.parseInt(appId3))) : null;
        String categoryId = appCategoryTrafficUsageBean.getCategoryId();
        String categoryId2 = appCategoryTrafficUsageBean.getCategoryId();
        Integer valueOf = categoryId2 != null ? Integer.valueOf(e.b(categoryId2)) : null;
        String categoryId3 = appCategoryTrafficUsageBean.getCategoryId();
        Integer valueOf2 = categoryId3 != null ? Integer.valueOf(e.c(Integer.valueOf(Integer.parseInt(categoryId3)))) : null;
        long trafficUsageDownload = appCategoryTrafficUsageBean.getTrafficUsageDownload();
        long trafficUsageUpload = appCategoryTrafficUsageBean.getTrafficUsageUpload();
        List<Long> trafficUsedListDownload = appCategoryTrafficUsageBean.getTrafficUsedListDownload();
        f0.o(trafficUsedListDownload, "trafficUsedListDownload");
        List<Long> trafficUsedListUpload = appCategoryTrafficUsageBean.getTrafficUsedListUpload();
        f0.o(trafficUsedListUpload, "trafficUsedListUpload");
        return new TrafficUsageAppCategoryBean(appId, str, map5, categoryId, valueOf, valueOf2, trafficUsageDownload, trafficUsageUpload, trafficUsedListDownload, trafficUsedListUpload, (String) null, 1024, (u) null);
    }

    @NotNull
    public static final TrafficUsageBean g(@NotNull TrafficUsageInfoResult trafficUsageInfoResult) {
        f0.p(trafficUsageInfoResult, "<this>");
        int sum = trafficUsageInfoResult.getSum();
        String k10 = k(trafficUsageInfoResult.getPeriodMode());
        long totalTrafficUsageDownload = trafficUsageInfoResult.getTotalTrafficUsageDownload();
        long totalTrafficUsageUpload = trafficUsageInfoResult.getTotalTrafficUsageUpload();
        ArrayList arrayList = new ArrayList(trafficUsageInfoResult.getTotalTrafficUsedListDownload());
        ArrayList arrayList2 = new ArrayList(trafficUsageInfoResult.getTotalTrafficUsedListUpload());
        List<ClientTrafficUsageBean> clientTrafficUsageList = trafficUsageInfoResult.getClientTrafficUsageList();
        f0.o(clientTrafficUsageList, "clientTrafficUsageList");
        Iterable<ClientTrafficUsageBean> iterable = clientTrafficUsageList;
        ArrayList arrayList3 = new ArrayList(v.Z(iterable, 10));
        for (ClientTrafficUsageBean clientTrafficUsageBean : iterable) {
            f0.o(clientTrafficUsageBean, "it");
            arrayList3.add(h(clientTrafficUsageBean));
        }
        return new TrafficUsageBean(sum, Integer.MAX_VALUE, k10, totalTrafficUsageDownload, totalTrafficUsageUpload, arrayList, arrayList2, new ArrayList(arrayList3));
    }

    @NotNull
    public static final TrafficUsageClientBean h(@NotNull ClientTrafficUsageBean clientTrafficUsageBean) {
        f0.p(clientTrafficUsageBean, "<this>");
        String clientName = clientTrafficUsageBean.getClientName();
        String str = clientName == null ? "" : clientName;
        String customClientType = clientTrafficUsageBean.getCustomClientType();
        if (customClientType == null) {
            customClientType = clientTrafficUsageBean.getClientType();
        }
        if (customClientType == null) {
            customClientType = "phone";
        }
        String str2 = customClientType;
        String clientMac = clientTrafficUsageBean.getClientMac();
        String str3 = clientMac == null ? "" : clientMac;
        long trafficUsageDownload = clientTrafficUsageBean.getTrafficUsageDownload();
        long trafficUsageUpload = clientTrafficUsageBean.getTrafficUsageUpload();
        List<Long> trafficUsedListDownload = clientTrafficUsageBean.getTrafficUsedListDownload();
        f0.o(trafficUsedListDownload, "trafficUsedListDownload");
        List<Long> trafficUsedListUpload = clientTrafficUsageBean.getTrafficUsedListUpload();
        f0.o(trafficUsedListUpload, "trafficUsedListUpload");
        return new TrafficUsageClientBean(str, str2, str3, trafficUsageDownload, trafficUsageUpload, trafficUsedListDownload, trafficUsedListUpload, (String) null, 128, (u) null);
    }

    @NotNull
    public static final TrafficUsageClientInfoResult i(@NotNull TrafficUsageDetailResult trafficUsageDetailResult) {
        long j10;
        f0.p(trafficUsageDetailResult, "<this>");
        TrafficUsageClientInfoResult trafficUsageClientInfoResult = new TrafficUsageClientInfoResult();
        List<TrafficUsageRecordResult> uploadTraffic = trafficUsageDetailResult.getUploadTraffic();
        if (uploadTraffic != null) {
            Iterable<TrafficUsageRecordResult> iterable = uploadTraffic;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (TrafficUsageRecordResult traffic : iterable) {
                arrayList.add(Long.valueOf(traffic.getTraffic()));
            }
            trafficUsageClientInfoResult.getTotalTrafficUsedListUpload().addAll(arrayList);
        }
        List<TrafficUsageRecordResult> downloadTraffic = trafficUsageDetailResult.getDownloadTraffic();
        if (downloadTraffic != null) {
            Iterable<TrafficUsageRecordResult> iterable2 = downloadTraffic;
            ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
            for (TrafficUsageRecordResult traffic2 : iterable2) {
                arrayList2.add(Long.valueOf(traffic2.getTraffic()));
            }
            trafficUsageClientInfoResult.getTotalTrafficUsedListDownload().addAll(arrayList2);
        }
        List<TrafficUsageRecordResult> uploadTraffic2 = trafficUsageDetailResult.getUploadTraffic();
        long j11 = 0;
        if (uploadTraffic2 != null) {
            j10 = 0;
            for (TrafficUsageRecordResult traffic3 : uploadTraffic2) {
                j10 += traffic3.getTraffic();
            }
        } else {
            j10 = 0;
        }
        trafficUsageClientInfoResult.setTrafficUsageUpload(j10);
        List<TrafficUsageRecordResult> downloadTraffic2 = trafficUsageDetailResult.getDownloadTraffic();
        if (downloadTraffic2 != null) {
            for (TrafficUsageRecordResult traffic4 : downloadTraffic2) {
                j11 += traffic4.getTraffic();
            }
        }
        trafficUsageClientInfoResult.setTrafficUsageDownload(j11);
        List<TrafficUsageAppResult> appUsageList = trafficUsageDetailResult.getAppUsageList();
        if (appUsageList != null) {
            Iterable<TrafficUsageAppResult> iterable3 = appUsageList;
            ArrayList arrayList3 = new ArrayList(v.Z(iterable3, 10));
            for (TrafficUsageAppResult trafficUsageAppResult : iterable3) {
                f0.o(trafficUsageAppResult, "it");
                arrayList3.add(a(trafficUsageAppResult));
            }
            trafficUsageClientInfoResult.getAppTrafficUsageList().addAll(arrayList3);
        }
        List<TrafficUsageCategoryResult> categoryUsageList = trafficUsageDetailResult.getCategoryUsageList();
        if (categoryUsageList != null) {
            Iterable<TrafficUsageCategoryResult> iterable4 = categoryUsageList;
            ArrayList arrayList4 = new ArrayList(v.Z(iterable4, 10));
            for (TrafficUsageCategoryResult trafficUsageCategoryResult : iterable4) {
                f0.o(trafficUsageCategoryResult, "it");
                arrayList4.add(b(trafficUsageCategoryResult));
            }
            trafficUsageClientInfoResult.getCategoryTrafficUsageList().addAll(arrayList4);
        }
        return trafficUsageClientInfoResult;
    }

    @NotNull
    public static final TrafficUsageInfoResult j(@NotNull TrafficUsageResult trafficUsageResult) {
        f0.p(trafficUsageResult, "<this>");
        TrafficUsageInfoResult trafficUsageInfoResult = new TrafficUsageInfoResult();
        trafficUsageInfoResult.setStartIndex(trafficUsageResult.getPaginator().getPage());
        trafficUsageInfoResult.setSum(trafficUsageResult.getPaginator().getTotal());
        trafficUsageInfoResult.setTotalTrafficUsageUpload(trafficUsageResult.getTotalUploadTraffic());
        trafficUsageInfoResult.setTotalTrafficUsageDownload(trafficUsageResult.getTotalDownloadTraffic());
        List<TrafficUsageRecordResult> uploadTraffic = trafficUsageResult.getUploadTraffic();
        if (uploadTraffic != null) {
            Iterable<TrafficUsageRecordResult> iterable = uploadTraffic;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (TrafficUsageRecordResult traffic : iterable) {
                arrayList.add(Long.valueOf(traffic.getTraffic()));
            }
            trafficUsageInfoResult.getTotalTrafficUsedListUpload().addAll(arrayList);
        }
        List<TrafficUsageRecordResult> downloadTraffic = trafficUsageResult.getDownloadTraffic();
        if (downloadTraffic != null) {
            Iterable<TrafficUsageRecordResult> iterable2 = downloadTraffic;
            ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
            for (TrafficUsageRecordResult traffic2 : iterable2) {
                arrayList2.add(Long.valueOf(traffic2.getTraffic()));
            }
            trafficUsageInfoResult.getTotalTrafficUsedListDownload().addAll(arrayList2);
        }
        List<TrafficUsageClientResult> clientUsageList = trafficUsageResult.getClientUsageList();
        if (clientUsageList != null) {
            Iterable<TrafficUsageClientResult> iterable3 = clientUsageList;
            ArrayList arrayList3 = new ArrayList(v.Z(iterable3, 10));
            for (TrafficUsageClientResult trafficUsageClientResult : iterable3) {
                f0.o(trafficUsageClientResult, "it");
                arrayList3.add(c(trafficUsageClientResult));
            }
            trafficUsageInfoResult.getClientTrafficUsageList().addAll(arrayList3);
        }
        return trafficUsageInfoResult;
    }

    private static final String k(String str) {
        return f0.g("week", str) ? "week" : "day";
    }
}
