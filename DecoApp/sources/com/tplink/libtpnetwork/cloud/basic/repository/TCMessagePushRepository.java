package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.apps.network.cloud.basic.repo.message.TcMessagePushIntegratedRepository;
import com.tplink.apps.network.cloud.c;
import com.tplink.cloud.bean.push.SubscribeMsgBean;
import com.tplink.cloud.bean.push.params.SubscribeItemParams;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.CloudDataStore;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean;
import com.tplink.libtpnetwork.cloud.basic.bean.UnsubscribeMsgBean;
import gm.l;
import io.reactivex.q;
import io.reactivex.schedulers.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010/\u001a\u00020.\u0012\b\b\u0002\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\b\u0010\u0003\u001a\u00020\u0002H\u0002J$\u0010\t\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002J \u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002J$\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0006\u0010\u0013\u001a\u00020\u0002J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\"\u0010\u0017\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004J<\u0010\u001d\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0019\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\fJ\u001c\u0010 \u001a\u00020\u000f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001eJ\b\u0010!\u001a\u00020\u0002H\u0014R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\"8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0011\u0010-\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00064"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/basic/repository/TCMessagePushRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/message/TcMessagePushIntegratedRepository;", "Lkotlin/d1;", "A3", "", "", "deviceIdList", "Lcom/tplink/libtpnetwork/cloud/basic/bean/SubscribeItemBean;", "list", "B3", "deviceId", "subscribeList", "", "t3", "subscribeInfoList", "Lio/reactivex/a;", "F3", "Lcom/tplink/cloud/bean/push/SubscribeMsgBean;", "q3", "u3", "Lio/reactivex/q;", "Lcom/tplink/libtpnetwork/cloud/basic/bean/UnsubscribeMsgBean;", "y3", "D3", "deviceIdListWithCloudData", "isConnectionAlertsAvailable", "Lcom/tplink/libtpnetwork/cloud/basic/bean/EnumMsgSubscribeType;", "subscribeType", "isSubscribe", "E3", "", "connectionAlertStateMap", "C3", "f3", "", "l", "Ljava/util/List;", "subscribeInfoBeanList", "m", "Z", "refreshSubscription", "r3", "()Ljava/util/List;", "s3", "()Lcom/tplink/libtpnetwork/cloud/basic/bean/UnsubscribeMsgBean;", "unsubscribeMsgBean", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "dataStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public class TCMessagePushRepository extends TcMessagePushIntegratedRepository {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final List<SubscribeItemBean> f56018l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f56019m;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f56020a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType[] r0 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.USAGE_ALERT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.AUTO_UPGRADE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f56020a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository.a.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TCMessagePushRepository(@NotNull d dVar) {
        this(dVar, (com.tplink.apps.network.cloud.basic.repo.a) null, 2, (u) null);
        f0.p(dVar, "accountContext");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TCMessagePushRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "dataStore");
        this.f56018l = new ArrayList();
        this.f56019m = true;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TCMessagePushRepository(d dVar, com.tplink.apps.network.cloud.basic.repo.a aVar, int i10, u uVar) {
        this(dVar, (i10 & 2) != 0 ? new CloudDataStore(dVar) : aVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004d, code lost:
        if (r6.f56019m == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004f, code lost:
        r6.f56019m = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0053, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void A3() {
        /*
            r6 = this;
            java.util.List<com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean> r0 = r6.f56018l
            monitor-enter(r0)
            mb.d r1 = r6.mAccountContext     // Catch:{ all -> 0x0054 }
            com.tplink.cloud.context.TCAccountBean r1 = r1.d()     // Catch:{ all -> 0x0054 }
            if (r1 != 0) goto L_0x000d
            monitor-exit(r0)
            return
        L_0x000d:
            java.lang.String r2 = "mAccountContext.account ?: return"
            kotlin.jvm.internal.f0.o(r1, r2)     // Catch:{ all -> 0x0054 }
            java.lang.String r1 = r1.getCloudUserName()     // Catch:{ all -> 0x0054 }
            if (r1 == 0) goto L_0x0052
            int r2 = r1.length()     // Catch:{ all -> 0x0054 }
            r3 = 0
            if (r2 != 0) goto L_0x0021
            r2 = 1
            goto L_0x0022
        L_0x0021:
            r2 = r3
        L_0x0022:
            if (r2 == 0) goto L_0x0025
            goto L_0x0052
        L_0x0025:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0054 }
            r2.<init>()     // Catch:{ all -> 0x0054 }
            r2.append(r1)     // Catch:{ all -> 0x0054 }
            r4 = 95
            r2.append(r4)     // Catch:{ all -> 0x0054 }
            r2.append(r1)     // Catch:{ all -> 0x0054 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0054 }
            com.tplink.apps.network.cloud.basic.repo.message.TcMessagePushIntegratedRepository$a r2 = com.tplink.apps.network.cloud.basic.repo.message.TcMessagePushIntegratedRepository.f43797f     // Catch:{ all -> 0x0054 }
            java.lang.String r4 = r2.g()     // Catch:{ all -> 0x0054 }
            java.lang.String r2 = r2.a()     // Catch:{ all -> 0x0054 }
            java.util.List<com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean> r5 = r6.f56018l     // Catch:{ all -> 0x0054 }
            r6.s2(r1, r4, r2, r5)     // Catch:{ all -> 0x0054 }
            kotlin.d1 r1 = kotlin.d1.f92397a     // Catch:{ all -> 0x0054 }
            monitor-exit(r0)
            boolean r0 = r6.f56019m
            if (r0 == 0) goto L_0x0051
            r6.f56019m = r3
        L_0x0051:
            return
        L_0x0052:
            monitor-exit(r0)
            return
        L_0x0054:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository.A3():void");
    }

    private final void B3(List<String> list, List<? extends SubscribeItemBean> list2) {
        f0.n(list2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean>");
        List<SubscribeItemBean> g10 = t0.g(list2);
        ArrayList arrayList = new ArrayList();
        d dVar = this.mAccountContext;
        f0.o(dVar, "mAccountContext");
        List<String> G1 = ((TCDeviceRepository) c.a(dVar, TCDeviceRepository.class)).G1(true);
        synchronized (this.f56018l) {
            for (SubscribeItemBean next : this.f56018l) {
                if (!next.isSubscribeNewFirmware()) {
                    if (!next.isSubscribeAutoUpgrade()) {
                        if (!list.contains(next.getDeviceId())) {
                        }
                        arrayList.add(next);
                    }
                }
                if (G1.contains(next.getDeviceId())) {
                    arrayList.add(next);
                }
            }
            d1 d1Var = d1.f92397a;
        }
        ArrayList arrayList2 = new ArrayList();
        for (String next2 : list) {
            if ((next2.length() > 0) && !t3(next2, arrayList)) {
                SubscribeItemBean subscribeItemBean = new SubscribeItemBean(next2, 0);
                subscribeItemBean.addSubscribeFunc(EnumMsgSubscribeType.ALL);
                if (!G1.contains(next2)) {
                    subscribeItemBean.removeSubscribeFunc(EnumMsgSubscribeType.AUTO_UPGRADE);
                    subscribeItemBean.removeSubscribeFunc(EnumMsgSubscribeType.NEW_FIRMWARE);
                    subscribeItemBean.removeSubscribeFunc(EnumMsgSubscribeType.NEW_FIRMWARE_DOWNLOAD);
                    subscribeItemBean.removeSubscribeFunc(EnumMsgSubscribeType.NEW_FIRMWARE_DOWNLOAD_FAILED);
                }
                arrayList2.add(subscribeItemBean);
            }
        }
        arrayList.addAll(arrayList2);
        for (SubscribeItemBean subscribeItemBean2 : g10) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                SubscribeItemBean subscribeItemBean3 = (SubscribeItemBean) it2.next();
                if (f0.g(subscribeItemBean3.getDeviceId(), subscribeItemBean2.getDeviceId())) {
                    subscribeItemBean3.setSubscribeBit(subscribeItemBean2.getSubscribeBit());
                    break;
                }
            }
        }
        synchronized (this.f56018l) {
            this.f56018l.clear();
            this.f56018l.addAll(arrayList);
        }
    }

    private final io.reactivex.a F3(List<String> list, List<? extends SubscribeItemBean> list2) {
        B3(list, list2);
        io.reactivex.a O = z1(q3()).M(new o(this)).O(new p(new TCMessagePushRepository$subscribeMsg$2(this)));
        f0.o(O, "private fun subscribeMsg…riptionSettings() }\n    }");
        return O;
    }

    /* access modifiers changed from: private */
    public static final void G3(TCMessagePushRepository tCMessagePushRepository) {
        f0.p(tCMessagePushRepository, "this$0");
        tCMessagePushRepository.A3();
    }

    /* access modifiers changed from: private */
    public static final void H3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final SubscribeMsgBean q3() {
        SubscribeMsgBean subscribeMsgBean;
        synchronized (this.f56018l) {
            ArrayList arrayList = new ArrayList();
            for (SubscribeItemBean next : this.f56018l) {
                arrayList.add(new SubscribeItemParams(next.getDeviceId(), next.toSubscribeList()));
            }
            subscribeMsgBean = new SubscribeMsgBean(arrayList);
        }
        return subscribeMsgBean;
    }

    private final boolean t3(String str, List<? extends SubscribeItemBean> list) {
        if (!(str == null || str.length() == 0)) {
            for (SubscribeItemBean deviceId : list) {
                if (f0.g(str, deviceId.getDeviceId())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final TCAccountBean v3(TCMessagePushRepository tCMessagePushRepository) {
        f0.p(tCMessagePushRepository, "this$0");
        return tCMessagePushRepository.mAccountContext.d();
    }

    /* access modifiers changed from: private */
    public static final q w3(TCMessagePushRepository tCMessagePushRepository, TCAccountBean tCAccountBean) {
        f0.p(tCMessagePushRepository, "this$0");
        if (tCAccountBean == null) {
            return q.X();
        }
        String cloudUserName = tCAccountBean.getCloudUserName();
        if (cloudUserName == null || cloudUserName.length() == 0) {
            return q.X();
        }
        String str = cloudUserName + '_' + cloudUserName;
        TcMessagePushIntegratedRepository.a aVar = TcMessagePushIntegratedRepository.f43797f;
        return tCMessagePushRepository.n2(str, aVar.g(), aVar.a(), SubscribeItemBean.class).V(new s(new TCMessagePushRepository$loadAccountSubscriptionSettings$2$1(tCMessagePushRepository)));
    }

    /* access modifiers changed from: private */
    public static final void x3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final UnsubscribeMsgBean z3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (UnsubscribeMsgBean) lVar.invoke(obj);
    }

    @NotNull
    public final io.reactivex.a C3(@NotNull Map<String, Boolean> map) {
        SubscribeItemBean subscribeItemBean;
        f0.p(map, "connectionAlertStateMap");
        ArrayList arrayList = new ArrayList();
        List<SubscribeItemBean> r32 = r3();
        d dVar = this.mAccountContext;
        f0.o(dVar, "mAccountContext");
        List<String> G1 = ((TCDeviceRepository) c.a(dVar, TCDeviceRepository.class)).G1(true);
        for (Map.Entry next : map.entrySet()) {
            String str = (String) next.getKey();
            Boolean bool = (Boolean) next.getValue();
            Iterator<SubscribeItemBean> it2 = r32.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    subscribeItemBean = null;
                    break;
                }
                subscribeItemBean = it2.next();
                if (f0.g(str, subscribeItemBean.getDeviceId())) {
                    break;
                }
            }
            if (subscribeItemBean == null) {
                subscribeItemBean = new SubscribeItemBean(str, 0);
                if (bool == null || !bool.booleanValue()) {
                    subscribeItemBean.addSubscribeFunc(EnumMsgSubscribeType.ALL);
                } else {
                    subscribeItemBean.setSubscribeNoNewClient();
                }
                if (!this.f56019m) {
                    this.f56019m = true;
                }
            } else if (bool != null && bool.booleanValue()) {
                subscribeItemBean.removeSubscribeFunc(EnumMsgSubscribeType.NEW_CLIENT_NOTIFY);
            }
            if (G1.contains(str) || (!subscribeItemBean.isSubscribeNewFirmware() && !subscribeItemBean.isSubscribeAutoUpgrade())) {
                arrayList.add(subscribeItemBean);
            }
        }
        if (!this.f56019m && arrayList.size() != r32.size()) {
            this.f56019m = true;
        }
        if (this.f56019m) {
            return F3(new ArrayList(map.keySet()), arrayList);
        }
        io.reactivex.a w10 = io.reactivex.a.w();
        f0.o(w10, "complete()");
        return w10;
    }

    public final void D3(@NotNull List<String> list, @NotNull List<? extends SubscribeItemBean> list2) {
        f0.p(list, "deviceIdList");
        f0.p(list2, "subscribeInfoList");
        F3(list, list2).N0(b.d()).J0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005c, code lost:
        if (r19 != false) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0061, code lost:
        if (r19 != false) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0067, code lost:
        r9.removeSubscribeFunc(r8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E3(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r15, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r16, boolean r17, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r18, boolean r19) {
        /*
            r14 = this;
            r0 = r15
            java.lang.String r1 = "deviceIdList"
            kotlin.jvm.internal.f0.p(r15, r1)
            java.lang.String r1 = "deviceIdListWithCloudData"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r3 = r14.r3()
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r4 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.DECO_NEW_FIRMWARE
            java.util.Iterator r2 = r16.iterator()
        L_0x001c:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x00a3
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            java.util.Iterator r6 = r3.iterator()
            r7 = 0
            r8 = r7
        L_0x002e:
            boolean r9 = r6.hasNext()
            r10 = 2
            r11 = -1
            r12 = 1
            if (r9 == 0) goto L_0x006c
            java.lang.Object r9 = r6.next()
            com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean r9 = (com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean) r9
            java.lang.String r13 = r9.getDeviceId()
            boolean r13 = kotlin.jvm.internal.f0.g(r5, r13)
            if (r13 == 0) goto L_0x002e
            if (r18 != 0) goto L_0x004a
            goto L_0x0052
        L_0x004a:
            int[] r8 = com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository.a.f56020a
            int r11 = r18.ordinal()
            r11 = r8[r11]
        L_0x0052:
            if (r11 == r12) goto L_0x005f
            if (r11 == r10) goto L_0x0057
            goto L_0x006a
        L_0x0057:
            r9.removeSubscribeFunc(r4)
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r8 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.AUTO_UPGRADE
            if (r19 == 0) goto L_0x0067
            goto L_0x0063
        L_0x005f:
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r8 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.USAGE_ALERT
            if (r19 == 0) goto L_0x0067
        L_0x0063:
            r9.addSubscribeFunc(r8)
            goto L_0x006a
        L_0x0067:
            r9.removeSubscribeFunc(r8)
        L_0x006a:
            r8 = r12
            goto L_0x002e
        L_0x006c:
            if (r8 != 0) goto L_0x001c
            com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean r6 = new com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean
            r6.<init>(r5, r7)
            if (r17 == 0) goto L_0x0079
            r6.setSubscribeNoNewClient()
            goto L_0x007e
        L_0x0079:
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r5 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.ALL
            r6.addSubscribeFunc(r5)
        L_0x007e:
            if (r18 != 0) goto L_0x0081
            goto L_0x0089
        L_0x0081:
            int[] r5 = com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository.a.f56020a
            int r7 = r18.ordinal()
            r11 = r5[r7]
        L_0x0089:
            if (r11 == r12) goto L_0x0097
            if (r11 == r10) goto L_0x008e
            goto L_0x009e
        L_0x008e:
            if (r19 == 0) goto L_0x0094
            r6.removeSubscribeFunc(r4)
            goto L_0x009e
        L_0x0094:
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r5 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.AUTO_UPGRADE
            goto L_0x009b
        L_0x0097:
            if (r19 != 0) goto L_0x009e
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r5 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.USAGE_ALERT
        L_0x009b:
            r6.removeSubscribeFunc(r5)
        L_0x009e:
            r1.add(r6)
            goto L_0x001c
        L_0x00a3:
            r3.addAll(r1)
            r1 = r14
            r14.D3(r15, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository.E3(java.util.List, java.util.List, boolean, com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType, boolean):void");
    }

    /* access modifiers changed from: protected */
    public void f3() {
        super.f3();
        if (this.f56019m) {
            this.f56019m = false;
        }
    }

    @NotNull
    public final List<SubscribeItemBean> r3() {
        ArrayList arrayList;
        synchronized (this.f56018l) {
            arrayList = new ArrayList();
            for (SubscribeItemBean a10 : this.f56018l) {
                Serializable a11 = com.tplink.libtputility.serialize.a.a(a10);
                f0.o(a11, "clone(\n                 …ean\n                    )");
                arrayList.add(a11);
            }
        }
        return arrayList;
    }

    @NotNull
    public final UnsubscribeMsgBean s3() {
        return u.b(F());
    }

    public final void u3() {
        q.m0(new q(this)).b0(new r(this)).o1();
    }

    @NotNull
    public final q<UnsubscribeMsgBean> y3() {
        q<R> x02 = d3().x0(new t(TCMessagePushRepository$loadUnsubscribedInfo$1.f56021a));
        f0.o(x02, "loadUnsubscribedMsgInfo(…{ it.asUnsubscribeMsg() }");
        return x02;
    }
}
