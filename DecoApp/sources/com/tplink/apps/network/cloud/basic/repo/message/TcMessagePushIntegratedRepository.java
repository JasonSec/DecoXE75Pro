package com.tplink.apps.network.cloud.basic.repo.message;

import androidx.lifecycle.f0;
import com.tplink.apps.network.cloud.basic.model.message.UnsubscribeMsgBean;
import com.tplink.apps.network.cloud.basic.repo.AbstractCloudStoreRepository;
import com.tplink.cloud.bean.push.AccountSubscribeMsgBean;
import com.tplink.cloud.bean.push.SubscribeMsgBean;
import com.tplink.cloud.bean.push.params.AccountSubscribeMsgParams;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.cloud.bean.push.params.PushInfoParams;
import com.tplink.cloud.bean.push.params.UnsubscribeMsgParams;
import com.tplink.cloud.bean.push.result.NotificationMsgListResult;
import com.tplink.cloud.context.TCAccountBean;
import gm.l;
import io.reactivex.g;
import io.reactivex.q;
import io.reactivex.z;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.u;
import lb.j;
import mb.d;
import ol.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001DB\u0017\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u0018\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002J\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0003H\u0002J\u0016\u0010\u0011\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0016JB\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0016JL\u0010\u001e\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u0016J\u0018\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\u0016\u0010$\u001a\u00020\u001b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\b\u0010%\u001a\u00020\u001bH\u0016J\u0014\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050&H\u0016J\u0010\u0010*\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020(H\u0016J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120+H\u0004J\b\u0010-\u001a\u00020\u0010H\u0014J\u001a\u0010/\u001a\u00020\u001b2\u0010\u0010.\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005H\u0016R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050&8\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010<\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006E"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/message/TcMessagePushIntegratedRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/AbstractCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/message/k;", "", "R2", "", "Lcom/tplink/cloud/bean/push/AccountSubscribeMsgBean;", "subscribeMsgList", "Lcom/tplink/cloud/bean/push/params/AccountSubscribeMsgParams;", "O2", "Lea/a;", "appPostPushInfo", "appPostPushInfoMD5", "", "a3", "", "Lkotlin/d1;", "i3", "Lcom/tplink/apps/network/cloud/basic/model/message/UnsubscribeMsgBean;", "F", "mobileType", "", "versionCode", "appPackageName", "deviceToken", "appType", "locale", "Lio/reactivex/a;", "E1", "terminalUUID", "D", "Lcom/tplink/cloud/bean/push/params/NotificationMsgParam;", "param", "Lio/reactivex/z;", "Lcom/tplink/cloud/bean/push/result/NotificationMsgListResult;", "I0", "X", "C1", "Landroidx/lifecycle/f0;", "P0", "Lcom/tplink/cloud/bean/push/SubscribeMsgBean;", "subscribeInfo", "z1", "Lio/reactivex/q;", "d3", "f3", "msgTypes", "S1", "b", "Ljava/util/List;", "mAccountSubscribeMsgList", "c", "Landroidx/lifecycle/f0;", "mAccountSubscribeMsgListData", "Llb/j;", "d", "Llb/j;", "mMessagePushApi", "e", "Lcom/tplink/apps/network/cloud/basic/model/message/UnsubscribeMsgBean;", "mUnsubscribeMsgBean", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "dataStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "f", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public class TcMessagePushIntegratedRepository extends AbstractCloudStoreRepository implements k {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f43797f = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f43798g = "subscribed";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f43799h = "unsubscribed";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f43800i = "subscribedInfoList";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f43801j = "unsubscribeMsg";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final String f43802k = "last_post_push_key";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final List<AccountSubscribeMsgBean> f43803b = new ArrayList();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final f0<List<AccountSubscribeMsgBean>> f43804c = new f0<>();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final j f43805d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final UnsubscribeMsgBean f43806e;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R \u0010\f\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R \u0010\u000f\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\u0006R \u0010\u0012\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/message/TcMessagePushIntegratedRepository$a;", "", "", "MODULE_TAG_SUBSCRIBED", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "getMODULE_TAG_SUBSCRIBED$annotations", "()V", "MODULE_TAG_UNSUBSCRIBED", "i", "getMODULE_TAG_UNSUBSCRIBED$annotations", "EXTRA_TAG_SUBSCRIBED_INFO_LIST", "a", "getEXTRA_TAG_SUBSCRIBED_INFO_LIST$annotations", "EXTRA_TAG_UNSUBSCRIBE_MSG", "c", "getEXTRA_TAG_UNSUBSCRIBE_MSG$annotations", "LAST_POST_PUSH_KEY", "e", "getLAST_POST_PUSH_KEY$annotations", "<init>", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void b() {
        }

        @JvmStatic
        public static /* synthetic */ void d() {
        }

        @JvmStatic
        public static /* synthetic */ void f() {
        }

        @JvmStatic
        public static /* synthetic */ void h() {
        }

        @JvmStatic
        public static /* synthetic */ void j() {
        }

        @NotNull
        public final String a() {
            return TcMessagePushIntegratedRepository.f43800i;
        }

        @NotNull
        public final String c() {
            return TcMessagePushIntegratedRepository.f43801j;
        }

        @NotNull
        public final String e() {
            return TcMessagePushIntegratedRepository.f43802k;
        }

        @NotNull
        public final String g() {
            return TcMessagePushIntegratedRepository.f43798g;
        }

        @NotNull
        public final String i() {
            return TcMessagePushIntegratedRepository.f43799h;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TcMessagePushIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "dataStore");
        Object m10 = dVar.h().m(j.class);
        kotlin.jvm.internal.f0.o(m10, "accountContext.cloudClie…agePushV2Api::class.java)");
        this.f43805d = (j) m10;
        this.f43806e = new UnsubscribeMsgBean((List) null, 1, (u) null);
    }

    private final AccountSubscribeMsgParams O2(List<? extends AccountSubscribeMsgBean> list) {
        AccountSubscribeMsgParams accountSubscribeMsgParams = new AccountSubscribeMsgParams();
        accountSubscribeMsgParams.setToken(this.mAccountContext.d() == null ? null : this.mAccountContext.d().getToken());
        accountSubscribeMsgParams.setAppCategory("aria");
        accountSubscribeMsgParams.setSubscriptions(list);
        return accountSubscribeMsgParams;
    }

    /* access modifiers changed from: private */
    public static final g P2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Q2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String R2() {
        return (this.mAccountContext.d() == null || this.mAccountContext.d().getToken() == null) ? "" : this.mAccountContext.d().getToken();
    }

    /* access modifiers changed from: private */
    public static final NotificationMsgListResult S2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (NotificationMsgListResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean T2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final void U2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public static final String V2() {
        return f43797f.a();
    }

    @NotNull
    public static final String W2() {
        return f43797f.c();
    }

    @NotNull
    public static final String X2() {
        return f43797f.e();
    }

    @NotNull
    public static final String Y2() {
        return f43797f.g();
    }

    @NotNull
    public static final String Z2() {
        return f43797f.i();
    }

    private final boolean a3(ea.a aVar, String str) {
        return aVar == null || !kotlin.jvm.internal.f0.g(aVar.e(), str) || (System.currentTimeMillis() / ((long) 1000)) - aVar.f() > 86400;
    }

    /* access modifiers changed from: private */
    public static final g b3(TcMessagePushIntegratedRepository tcMessagePushIntegratedRepository, String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7) {
        TcMessagePushIntegratedRepository tcMessagePushIntegratedRepository2 = tcMessagePushIntegratedRepository;
        String str8 = str;
        String str9 = str7;
        kotlin.jvm.internal.f0.p(tcMessagePushIntegratedRepository, "this$0");
        kotlin.jvm.internal.f0.p(str, "$appPostPushInfoMD5");
        kotlin.jvm.internal.f0.p(str9, "appPostPushInfoStr");
        if (!tcMessagePushIntegratedRepository.a3((ea.a) b.a().n(str9, ea.a.class), str)) {
            return io.reactivex.a.w();
        }
        return tcMessagePushIntegratedRepository.D(str2, i10, str3, str4, str5, str6, tcMessagePushIntegratedRepository2.mAccountContext.i().v());
    }

    /* access modifiers changed from: private */
    public static final void c3(TcMessagePushIntegratedRepository tcMessagePushIntegratedRepository, String str) {
        kotlin.jvm.internal.f0.p(tcMessagePushIntegratedRepository, "this$0");
        kotlin.jvm.internal.f0.p(str, "$appPostPushInfoMD5");
        tcMessagePushIntegratedRepository.u2(f43802k, new ea.a(str, System.currentTimeMillis() / ((long) 1000)));
    }

    /* access modifiers changed from: private */
    public static final void e3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g3(TcMessagePushIntegratedRepository tcMessagePushIntegratedRepository, List list) {
        kotlin.jvm.internal.f0.p(tcMessagePushIntegratedRepository, "this$0");
        kotlin.jvm.internal.f0.p(list, "$subscribeMsgList");
        tcMessagePushIntegratedRepository.f43803b.clear();
        tcMessagePushIntegratedRepository.f43803b.addAll(list);
        tcMessagePushIntegratedRepository.f43804c.n(tcMessagePushIntegratedRepository.f43803b);
        tcMessagePushIntegratedRepository.i3(tcMessagePushIntegratedRepository.f43803b);
        tcMessagePushIntegratedRepository.f3();
    }

    /* access modifiers changed from: private */
    public static final void h3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void i3(List<AccountSubscribeMsgBean> list) {
        boolean z10;
        boolean z11;
        UnsubscribeMsgBean unsubscribeMsgBean;
        List arrayList;
        Iterator<AccountSubscribeMsgBean> it2 = list.iterator();
        while (true) {
            z10 = false;
            if (!it2.hasNext()) {
                z11 = false;
                break;
            }
            AccountSubscribeMsgBean next = it2.next();
            if (kotlin.jvm.internal.f0.g(next.getMsgType(), "marketPromotion")) {
                if (next.getStatus() == 1 || next.getStatus() == -2) {
                    z10 = true;
                }
                z11 = z10;
                z10 = true;
            }
        }
        if (z10) {
            synchronized (this.f43806e) {
                if (z11) {
                    unsubscribeMsgBean = this.f43806e;
                    arrayList = u.l("marketPromotion");
                } else {
                    unsubscribeMsgBean = this.f43806e;
                    arrayList = new ArrayList();
                }
                unsubscribeMsgBean.setMsgTypes(arrayList);
                d1 d1Var = d1.f92397a;
            }
        }
    }

    @NotNull
    public io.reactivex.a C1() {
        io.reactivex.a N0 = this.f43805d.l(this.mAccountContext.g(), O2((List<? extends AccountSubscribeMsgBean>) null)).flatMapCompletable(new h(new TcMessagePushIntegratedRepository$getAccountSubscription$1(this))).O(new i(new TcMessagePushIntegratedRepository$getAccountSubscription$2(this))).N0(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(N0, "override fun getAccountS…On(Schedulers.io())\n    }");
        return N0;
    }

    @NotNull
    public io.reactivex.a D(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        io.reactivex.a ignoreElements = this.f43805d.i(this.mAccountContext.g(), new PushInfoParams(str, i10, str2, str3, str4, str5, str6)).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMessagePushApi.postPush…       ).ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a E1(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(R2());
        String str6 = str3;
        sb2.append(str6);
        String str7 = str5;
        sb2.append(str7);
        sb2.append(i10);
        String r10 = xd.a.r(sb2.toString());
        kotlin.jvm.internal.f0.o(r10, "getMD5String(getAccountT…n + locale + versionCode)");
        io.reactivex.a M = r2(f43802k, "").flatMapCompletable(new f(this, r10, str, i10, str2, str6, str4, str7)).M(new g(this, r10));
        kotlin.jvm.internal.f0.o(M, "readFromAppDataStoreObse…          )\n            }");
        return M;
    }

    @NotNull
    public UnsubscribeMsgBean F() {
        UnsubscribeMsgBean unsubscribeMsgBean;
        synchronized (this.f43806e) {
            Serializable a10 = com.tplink.libtputility.serialize.a.a(this.f43806e);
            kotlin.jvm.internal.f0.o(a10, "clone(\n                m…ribeMsgBean\n            )");
            unsubscribeMsgBean = (UnsubscribeMsgBean) a10;
        }
        return unsubscribeMsgBean;
    }

    @NotNull
    public z<NotificationMsgListResult> I0(@Nullable NotificationMsgParam notificationMsgParam) {
        z<R> doOnError = this.f43805d.h(this.mAccountContext.g(), notificationMsgParam).subscribeOn(io.reactivex.schedulers.b.d()).map(new a(new TcMessagePushIntegratedRepository$getCloudMessageByPage$1(new ArrayList(), notificationMsgParam))).retry((r<? super Throwable>) new b(TcMessagePushIntegratedRepository$getCloudMessageByPage$2.f43807a)).doOnError(new c(TcMessagePushIntegratedRepository$getCloudMessageByPage$3.f43808a));
        kotlin.jvm.internal.f0.o(doOnError, "param: NotificationMsgPa…ationByPage$throwable\") }");
        return doOnError;
    }

    @NotNull
    public f0<List<AccountSubscribeMsgBean>> P0() {
        return this.f43804c;
    }

    @NotNull
    public io.reactivex.a S1(@Nullable List<String> list) {
        UnsubscribeMsgParams unsubscribeMsgParams = new UnsubscribeMsgParams();
        unsubscribeMsgParams.setMsgTypes(list);
        io.reactivex.a ignoreElements = this.f43805d.d(this.mAccountContext.g(), unsubscribeMsgParams).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMessagePushApi.unsubscr…        .ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a X(@NotNull List<? extends AccountSubscribeMsgBean> list) {
        kotlin.jvm.internal.f0.p(list, "subscribeMsgList");
        io.reactivex.a O = this.f43805d.m(this.mAccountContext.g(), O2(list)).subscribeOn(io.reactivex.schedulers.b.d()).ignoreElements().M(new d(this, list)).O(new e(new TcMessagePushIntegratedRepository$setAccountSubscription$2(this)));
        kotlin.jvm.internal.f0.o(O, "override fun setAccountS…eMsgList)\n        }\n    }");
        return O;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final q<UnsubscribeMsgBean> d3() {
        String str;
        q<R> qVar;
        TCAccountBean d10 = this.mAccountContext.d();
        if (d10 == null) {
            q<UnsubscribeMsgBean> X = q.X();
            kotlin.jvm.internal.f0.o(X, "empty()");
            return X;
        }
        String cloudUserName = d10.getCloudUserName();
        if (cloudUserName != null) {
            if (!(cloudUserName.length() == 0)) {
                qVar = m2(cloudUserName + '_' + cloudUserName, f43799h, f43801j, UnsubscribeMsgBean.class).V(new j(new TcMessagePushIntegratedRepository$loadUnsubscribedMsgInfo$1(this)));
                str = "protected fun loadUnsubs…        }\n        }\n    }";
                kotlin.jvm.internal.f0.o(qVar, str);
                return qVar;
            }
        }
        qVar = q.X();
        str = "{\n            Maybe.empty()\n        }";
        kotlin.jvm.internal.f0.o(qVar, str);
        return qVar;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0046, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f3() {
        /*
            r5 = this;
            com.tplink.apps.network.cloud.basic.model.message.UnsubscribeMsgBean r0 = r5.f43806e
            monitor-enter(r0)
            mb.d r1 = r5.mAccountContext     // Catch:{ all -> 0x0047 }
            com.tplink.cloud.context.TCAccountBean r1 = r1.d()     // Catch:{ all -> 0x0047 }
            if (r1 != 0) goto L_0x000d
            monitor-exit(r0)
            return
        L_0x000d:
            java.lang.String r2 = "mAccountContext.account ?: return"
            kotlin.jvm.internal.f0.o(r1, r2)     // Catch:{ all -> 0x0047 }
            java.lang.String r1 = r1.getCloudUserName()     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x0045
            int r2 = r1.length()     // Catch:{ all -> 0x0047 }
            if (r2 != 0) goto L_0x0020
            r2 = 1
            goto L_0x0021
        L_0x0020:
            r2 = 0
        L_0x0021:
            if (r2 == 0) goto L_0x0024
            goto L_0x0045
        L_0x0024:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0047 }
            r2.<init>()     // Catch:{ all -> 0x0047 }
            r2.append(r1)     // Catch:{ all -> 0x0047 }
            r3 = 95
            r2.append(r3)     // Catch:{ all -> 0x0047 }
            r2.append(r1)     // Catch:{ all -> 0x0047 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0047 }
            java.lang.String r2 = f43799h     // Catch:{ all -> 0x0047 }
            java.lang.String r3 = f43801j     // Catch:{ all -> 0x0047 }
            com.tplink.apps.network.cloud.basic.model.message.UnsubscribeMsgBean r4 = r5.f43806e     // Catch:{ all -> 0x0047 }
            r5.s2(r1, r2, r3, r4)     // Catch:{ all -> 0x0047 }
            kotlin.d1 r1 = kotlin.d1.f92397a     // Catch:{ all -> 0x0047 }
            monitor-exit(r0)
            return
        L_0x0045:
            monitor-exit(r0)
            return
        L_0x0047:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.message.TcMessagePushIntegratedRepository.f3():void");
    }

    @NotNull
    public io.reactivex.a z1(@NotNull SubscribeMsgBean subscribeMsgBean) {
        kotlin.jvm.internal.f0.p(subscribeMsgBean, "subscribeInfo");
        io.reactivex.a ignoreElements = this.f43805d.a(this.mAccountContext.g(), subscribeMsgBean).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMessagePushApi.subscrib…        .ignoreElements()");
        return ignoreElements;
    }
}
