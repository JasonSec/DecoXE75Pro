package com.tplink.apps.network.cloud.nbu.repo.notification;

import ae.k;
import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.nbu.bean.notification.NotificationClientDeleteParams;
import com.tplink.nbu.bean.notification.NotificationClientUpdateParams;
import com.tplink.nbu.bean.notification.NotificationDeviceBean;
import com.tplink.nbu.bean.notification.NotificationFeatureBatchParams;
import com.tplink.nbu.bean.notification.NotificationFeatureBatchResult;
import com.tplink.nbu.bean.notification.NotificationFeatureParams;
import com.tplink.nbu.bean.notification.NotificationInfoParams;
import com.tplink.nbu.bean.notification.NotificationInfoResult;
import com.tplink.nbu.bean.notification.NotificationInfoUpdateParams;
import com.tplink.nbu.bean.notification.NotificationResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import mb.d;
import ob.c;
import ol.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0001_B\u0017\u0012\u0006\u0010Y\u001a\u00020X\u0012\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J4\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0002J4\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0002J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0002J9\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000b2\u0006\u0010\u001e\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b!\u0010\"J=\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u000b2\u0006\u0010\u001e\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u000fH\u0002¢\u0006\u0004\b$\u0010%J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0002J\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\"\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0-2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002J\b\u00100\u001a\u00020/H\u0002J\u0014\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0-H\u0002J\u001a\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000*03\"\u0004\b\u0000\u00102H\u0002J\u0012\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030*03H\u0002J4\u00106\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016J0\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0-0\b2\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J$\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u000f0\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J3\u0010;\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b;\u0010<J3\u0010=\u001a\u00020:2\u0006\u0010\u001e\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b=\u0010>J7\u0010?\u001a\u00020:2\u0006\u0010\u001e\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u000fH\u0016¢\u0006\u0004\b?\u0010@J\u0018\u0010A\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J\u0010\u0010C\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0003H\u0016J\u0010\u0010D\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010E\u001a\u00020/H\u0016J\b\u0010F\u001a\u00020\u0003H\u0016R\u001b\u0010L\u001a\u00020G8BX\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR0\u0010Q\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100Mj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010`N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001c\u0010U\u001a\n R*\u0004\u0018\u00010\u00030\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\bV\u0010T¨\u0006`"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/notification/NbuNotificationIntegratedRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/notification/j;", "", "deviceId", "fwVer", "hwId", "oemId", "Lio/reactivex/z;", "", "k3", "Lcom/tplink/cloud/bean/common/CloudParams;", "Lcom/tplink/nbu/bean/notification/NotificationFeatureParams;", "h3", "userDeviceToken", "", "Lcom/tplink/nbu/bean/notification/NotificationDeviceBean;", "deviceList", "Lcom/tplink/nbu/bean/notification/NotificationFeatureBatchParams;", "g3", "token", "Lcom/tplink/nbu/bean/notification/NotificationInfoParams;", "i3", "", "notificationType", "notificationStatus", "alertMethod", "Lcom/tplink/nbu/bean/notification/NotificationInfoUpdateParams;", "j3", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/cloud/bean/common/CloudParams;", "clientId", "clientStatus", "Lcom/tplink/nbu/bean/notification/NotificationClientUpdateParams;", "d3", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tplink/cloud/bean/common/CloudParams;", "clientStatusList", "f3", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lcom/tplink/cloud/bean/common/CloudParams;", "Lcom/tplink/nbu/bean/notification/NotificationClientDeleteParams;", "e3", "notificationDeviceBeans", "m3", "Lcom/tplink/nbu/bean/notification/NotificationResult;", "Lcom/tplink/nbu/bean/notification/NotificationFeatureBatchResult;", "result", "", "y3", "Lkotlin/d1;", "w3", "x3", "T", "Lol/r;", "s3", "u3", "e1", "m0", "Lcom/tplink/nbu/bean/notification/NotificationInfoResult;", "n0", "Lio/reactivex/a;", "J1", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;)Lio/reactivex/a;", "H1", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lio/reactivex/a;", "c0", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lio/reactivex/a;", "b2", "networkDeviceGroupId", "V1", "N", "T0", "p3", "Lae/k;", "e", "Lkotlin/p;", "n3", "()Lae/k;", "mNotificationApi", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "f", "Ljava/util/HashMap;", "mDeviceConnectionAlertStateMap", "kotlin.jvm.PlatformType", "g", "Ljava/lang/String;", "mAppName", "h", "mNotificationCloudUrl", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "i", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public class NbuNotificationIntegratedRepository extends AbstractNbuCloudStoreRepository implements j {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f44028i = new a((u) null);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f44029j = "nbu_notification_cloud_url";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final String f44030k = "nbuNotification";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final String f44031l = "deviceNotificationList";
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final String f44032m = "connection_alerts_first_open_";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f44033e = r.a(new NbuNotificationIntegratedRepository$mNotificationApi$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final HashMap<String, NotificationDeviceBean> f44034f = new HashMap<>();

    /* renamed from: g  reason: collision with root package name */
    private final String f44035g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final String f44036h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/notification/NbuNotificationIntegratedRepository$a;", "", "", "CONNECTION_ALERTS_FIRST_OPEN_PREFIX", "Ljava/lang/String;", "EXTRA_TAG_DEVICE_NOTIFICATIONS", "MODULE_TAG", "NBU_NOTIFICATION_CLOUD_URL", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NbuNotificationIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudCacheStore");
        this.f44035g = dVar.i().d();
        String str = this.mAccountContext.i().i().get(f44029j);
        this.f44036h = (String) (str == null ? "" : str);
    }

    /* access modifiers changed from: private */
    public static final boolean a3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final e0 b3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Map c3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    private final CloudParams<NotificationClientUpdateParams> d3(String str, Integer num, Integer num2, String str2) {
        return new CloudParams<>(k.f53531e, new NotificationClientUpdateParams(str, num, num2, str2, this.mAccountContext.d().getToken(), this.f44035g));
    }

    private final CloudParams<NotificationClientDeleteParams> e3(String str, String str2) {
        return new CloudParams<>(k.f53533g, new NotificationClientDeleteParams(str, this.mAccountContext.d().getToken(), this.f44035g, str2));
    }

    private final CloudParams<NotificationClientUpdateParams> f3(String str, Integer num, String str2, List<Integer> list) {
        return new CloudParams<>(k.f53532f, new NotificationClientUpdateParams(str, num, list, str2, this.mAccountContext.d().getToken(), this.f44035g));
    }

    /* access modifiers changed from: private */
    public final CloudParams<NotificationFeatureBatchParams> g3(String str, List<? extends NotificationDeviceBean> list) {
        return new CloudParams<>(k.f53528b, new NotificationFeatureBatchParams(this.f44035g, p3(), this.mAccountContext.d().getToken(), c.a(Locale.getDefault()), str, list));
    }

    private final CloudParams<NotificationFeatureParams> h3(String str, String str2, String str3, String str4) {
        return new CloudParams<>(k.f53527a, new NotificationFeatureParams(str, this.f44035g, p3(), str2, str3, str4, CollectionsKt__CollectionsKt.M(1, 2), this.mAccountContext.d().getToken()));
    }

    private final CloudParams<NotificationInfoParams> i3(String str, String str2) {
        return new CloudParams<>(k.f53529c, new NotificationInfoParams(str, str2, this.f44035g, CollectionsKt__CollectionsKt.M(1, 2)));
    }

    private final CloudParams<NotificationInfoUpdateParams> j3(String str, int i10, Integer num, Integer num2) {
        return new CloudParams<>(k.f53530d, new NotificationInfoUpdateParams(str, this.mAccountContext.d().getToken(), this.f44035g, c.a(Locale.getDefault()), i10, num, num2));
    }

    /* access modifiers changed from: private */
    public final z<Boolean> k3(String str, String str2, String str3, String str4) {
        z<R> map = n3().a(this.f44036h, h3(str, str2, str3, str4)).filter(s3()).map(new f(new NbuNotificationIntegratedRepository$checkNotificationFeature$1(str, str2, str3, str4, this)));
        f0.o(map, "private fun checkNotific…    }\n            }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final Boolean l3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    private final List<NotificationDeviceBean> m3(List<? extends NotificationDeviceBean> list) {
        ArrayList<String> arrayList = new ArrayList<>(this.f44034f.keySet());
        ArrayList arrayList2 = new ArrayList();
        for (NotificationDeviceBean notificationDeviceBean : list) {
            arrayList.remove(notificationDeviceBean.getDeviceId());
            NotificationDeviceBean notificationDeviceBean2 = this.f44034f.get(notificationDeviceBean.getDeviceId());
            if (notificationDeviceBean2 == null || notificationDeviceBean2.getFwVer() == null || !f0.g(notificationDeviceBean2.getFwVer(), notificationDeviceBean.getFwVer()) || notificationDeviceBean2.getFeatureList() == null) {
                HashMap<String, NotificationDeviceBean> hashMap = this.f44034f;
                String deviceId = notificationDeviceBean.getDeviceId();
                f0.o(deviceId, "bean.deviceId");
                hashMap.put(deviceId, notificationDeviceBean);
                arrayList2.add(notificationDeviceBean);
            }
        }
        for (String remove : arrayList) {
            this.f44034f.remove(remove);
        }
        return arrayList2;
    }

    /* access modifiers changed from: private */
    public final k n3() {
        Object value = this.f44033e.getValue();
        f0.o(value, "<get-mNotificationApi>(...)");
        return (k) value;
    }

    /* access modifiers changed from: private */
    public static final e0 o3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List q3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final <T> r<NotificationResult<T>> s3() {
        return new i();
    }

    /* access modifiers changed from: private */
    public static final boolean t3(NotificationResult notificationResult) {
        f0.p(notificationResult, "result");
        if (notificationResult.getErrorCode() == 0) {
            return true;
        }
        throw new NbuCloudException(notificationResult.getErrorCode(), notificationResult.getMsg());
    }

    private final r<NotificationResult<?>> u3() {
        return new h();
    }

    /* access modifiers changed from: private */
    public static final boolean v3(NotificationResult notificationResult) {
        f0.p(notificationResult, "result");
        if (notificationResult.getErrorCode() == 0) {
            return true;
        }
        throw new NbuCloudException(notificationResult.getErrorCode(), notificationResult.getMsg());
    }

    private final void w3() {
        String cloudUserName;
        TCAccountBean d10 = this.mAccountContext.d();
        if (d10 != null && (cloudUserName = d10.getCloudUserName()) != null) {
            if (!(cloudUserName.length() == 0)) {
                ArrayList arrayList = new ArrayList(this.f44034f.values());
                H2(cloudUserName + '_' + cloudUserName, f44030k, f44031l, arrayList);
            }
        }
    }

    private final Map<String, Boolean> x3() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f44034f.entrySet()) {
            hashMap.put((String) next.getKey(), Boolean.valueOf(((NotificationDeviceBean) next.getValue()).isNotificationFeatureEnable()));
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public final Map<String, Boolean> y3(NotificationResult<NotificationFeatureBatchResult> notificationResult) {
        if (notificationResult.getErrorCode() == 0 && notificationResult.getResult().getDeviceList() != null) {
            for (NotificationDeviceBean next : notificationResult.getResult().getDeviceList()) {
                NotificationDeviceBean notificationDeviceBean = this.f44034f.get(next.getDeviceId());
                if (notificationDeviceBean != null) {
                    notificationDeviceBean.setFeatureList(next.getFeatureList());
                } else {
                    HashMap<String, NotificationDeviceBean> hashMap = this.f44034f;
                    String deviceId = next.getDeviceId();
                    f0.o(deviceId, "bean.deviceId");
                    f0.o(next, "bean");
                    hashMap.put(deviceId, next);
                }
            }
            w3();
        }
        return x3();
    }

    @NotNull
    public io.reactivex.a H1(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull String str2) {
        f0.p(str, e.f17503d);
        f0.p(str2, "deviceId");
        io.reactivex.a N0 = n3().b(this.f44036h, d3(str, num, num2, str2)).filter(u3()).ignoreElements().N0(b.d());
        f0.o(N0, "mNotificationApi.addNoti…scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public io.reactivex.a J1(@NotNull String str, int i10, @Nullable Integer num, @Nullable Integer num2) {
        f0.p(str, "deviceId");
        io.reactivex.a N0 = n3().f(this.f44036h, j3(str, i10, num, num2)).filter(u3()).ignoreElements().N0(b.d());
        f0.o(N0, "mNotificationApi.setNoti…scribeOn(Schedulers.io())");
        return N0;
    }

    public boolean N(@NotNull String str) {
        f0.p(str, "deviceId");
        NotificationDeviceBean notificationDeviceBean = this.f44034f.get(str);
        return notificationDeviceBean != null && notificationDeviceBean.isNotificationFeatureEnable();
    }

    public void T0() {
        String cloudUserName;
        TCAccountBean d10 = this.mAccountContext.d();
        if (d10 != null && (cloudUserName = d10.getCloudUserName()) != null) {
            if (!(cloudUserName.length() == 0)) {
                C2(cloudUserName + '_' + cloudUserName, f44030k, f44031l, NotificationDeviceBean.class).V(new e(new NbuNotificationIntegratedRepository$loadDeviceNotificationFeatureInfo$1(this))).o1();
            }
        }
    }

    public boolean V1(@NotNull String str) {
        f0.p(str, "networkDeviceGroupId");
        Boolean bool = Boolean.TRUE;
        boolean g10 = f0.g(A2().d(f44032m + str, bool), bool);
        if (g10) {
            A2().c(f44032m + str, Boolean.FALSE);
        }
        return g10;
    }

    @NotNull
    public io.reactivex.a b2(@NotNull String str, @NotNull String str2) {
        f0.p(str, "deviceId");
        f0.p(str2, e.f17503d);
        io.reactivex.a N0 = n3().d(this.f44036h, e3(str, str2)).filter(u3()).ignoreElements().N0(b.d());
        f0.o(N0, "mNotificationApi.deleteC…scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public io.reactivex.a c0(@NotNull String str, @Nullable Integer num, @NotNull String str2, @NotNull List<Integer> list) {
        f0.p(str, e.f17503d);
        f0.p(str2, "deviceId");
        f0.p(list, "clientStatusList");
        io.reactivex.a N0 = n3().e(this.f44036h, f3(str, num, str2, list)).filter(u3()).ignoreElements().N0(b.d());
        f0.o(N0, "mNotificationApi.modifyN…scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public z<Boolean> e1(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        f0.p(str, "deviceId");
        z<Boolean> flatMap = z.just(str).flatMap(new a(new NbuNotificationIntegratedRepository$getNotificationFeature$1(this, str2, str3, str4)));
        f0.o(flatMap, "override fun getNotifica…d, oemId)\n        }\n    }");
        return flatMap;
    }

    @NotNull
    public z<Map<String, Boolean>> m0(@NotNull String str, @NotNull List<? extends NotificationDeviceBean> list) {
        f0.p(str, "userDeviceToken");
        f0.p(list, "deviceList");
        z<R> onErrorReturnItem = z.just(m3(list)).filter(new b(NbuNotificationIntegratedRepository$batchCheckNotificationFeature$1.f44037a)).flatMap(new c(new NbuNotificationIntegratedRepository$batchCheckNotificationFeature$2(this, str))).filter(s3()).map(new d(new NbuNotificationIntegratedRepository$batchCheckNotificationFeature$3(this))).defaultIfEmpty(x3()).onErrorReturnItem(x3());
        f0.o(onErrorReturnItem, "override fun batchCheckN…ficationStateMap())\n    }");
        return onErrorReturnItem;
    }

    @NotNull
    public z<List<NotificationInfoResult>> n0(@NotNull String str, @NotNull String str2) {
        f0.p(str, "deviceId");
        f0.p(str2, "token");
        z<R> map = n3().g(this.f44036h, i3(str, str2)).filter(s3()).map(new g(NbuNotificationIntegratedRepository$getNotificationInfoList$1.f44038a));
        f0.o(map, "mNotificationApi.getNoti…icationList\n            }");
        return map;
    }

    @NotNull
    public String p3() {
        return "47b1575a28104d4bb58d801f51dba2ef";
    }
}
