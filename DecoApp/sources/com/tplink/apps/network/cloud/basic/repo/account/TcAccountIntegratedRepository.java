package com.tplink.apps.network.cloud.basic.repo.account;

import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.rx.d;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.basic.model.account.AccountCacheInfo;
import com.tplink.apps.network.cloud.basic.repo.AbstractCloudStoreRepository;
import com.tplink.cloud.bean.account.params.AccountStatusAndUrlParams;
import com.tplink.cloud.bean.account.params.CheckMFACodeParams;
import com.tplink.cloud.bean.account.params.CheckPasswordParams;
import com.tplink.cloud.bean.account.params.CloudUserEmailParams;
import com.tplink.cloud.bean.account.params.CloudUserParams;
import com.tplink.cloud.bean.account.params.LoginV2Params;
import com.tplink.cloud.bean.account.params.ModifyCloudPasswordParams;
import com.tplink.cloud.bean.account.params.RegisterV2Params;
import com.tplink.cloud.bean.account.params.UpdateAccountInfoParams;
import com.tplink.cloud.bean.account.params.UpdateTopicSubscriptionParams;
import com.tplink.cloud.bean.account.result.AccountStatusAndUrlResult;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.cloud.bean.account.result.CloudUserResult;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.account.result.RegisterV2Result;
import com.tplink.cloud.bean.common.CloudBusinessResult;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.params.WebServiceInfoParams;
import com.tplink.cloud.bean.webservice.result.AccountAvatarResult;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlListResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.cloud.define.EnumAccountStatus;
import gm.l;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.h0;
import io.reactivex.j;
import io.reactivex.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.o;
import retrofit2.s;

@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u00012\u00020\u00012\u00020\u0002:\u0002\u0001B\u001d\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002J2\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0002J\u0018\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u0010\u001a\u001a\u00020\u0007H\u0002J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0002J\u001c\u0010\u001e\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u0002J\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u001c\u0010!\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0003H\u0002J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0010H\u0002J\u0010\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\"H\u0002J \u0010)\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'H\u0002J\u001a\u0010-\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010\u00032\u0006\u0010,\u001a\u00020+H\u0002J\u0010\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.H\u0002J\u0018\u00105\u001a\u00020\u00072\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0002J\b\u00106\u001a\u00020\u0007H\u0002J\b\u00107\u001a\u00020\u0007H\u0002J,\u0010<\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000;\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000;0:\"\n\b\u0000\u00109*\u0004\u0018\u000108H\u0002J\b\u0010>\u001a\u00020=H\u0016J\b\u0010?\u001a\u00020=H\u0016J\b\u0010@\u001a\u00020=H\u0016J\b\u0010A\u001a\u00020=H\u0016J\n\u0010B\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010D\u001a\u00020\u00072\b\u0010C\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010F\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u0016H\u0016J\b\u0010G\u001a\u00020\u0007H\u0016J\b\u0010H\u001a\u00020\u0016H\u0016J\u0010\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160IH\u0016J\"\u0010K\u001a\b\u0012\u0004\u0012\u00020+0\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010C\u001a\u0004\u0018\u00010\u0003H\u0016J>\u0010O\u001a\u00020\u00142\u0006\u0010L\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010M\u001a\u0004\u0018\u00010\u00032\b\u0010C\u001a\u0004\u0018\u00010\u00032\u0006\u0010N\u001a\u00020=H\u0016J\u001c\u0010P\u001a\u00020\u00142\b\u0010L\u001a\u0004\u0018\u00010\u00032\b\u0010M\u001a\u0004\u0018\u00010\u0003H\u0016J\"\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u00102\b\u0010Q\u001a\u0004\u0018\u00010\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0003H\u0016J&\u0010U\u001a\u00020\u00142\b\u0010L\u001a\u0004\u0018\u00010\u00032\b\u0010M\u001a\u0004\u0018\u00010\u00032\b\u0010T\u001a\u0004\u0018\u00010\u0003H\u0016J\"\u0010X\u001a\b\u0012\u0004\u0012\u00020=0\u00102\b\u0010E\u001a\u0004\u0018\u00010\u00162\b\u0010W\u001a\u0004\u0018\u00010VH\u0016J\b\u0010Y\u001a\u00020\u0014H\u0016J\u0018\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J&\u0010]\u001a\u00020\u00142\b\u0010Q\u001a\u0004\u0018\u00010\u00032\b\u0010[\u001a\u0004\u0018\u00010\u00032\b\u0010\\\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010^\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010_\u001a\u00020\u0007H\u0016J\u0012\u0010`\u001a\u00020\u00142\b\u0010C\u001a\u0004\u0018\u00010\u0003H\u0016J(\u0010d\u001a\b\u0012\u0004\u0012\u0002010\u00102\u0006\u0010a\u001a\u00020\u00032\u0006\u0010c\u001a\u00020b2\b\u00104\u001a\u0004\u0018\u000103H\u0016J\"\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\b\u0010e\u001a\u0004\u0018\u00010\u00162\b\u00104\u001a\u0004\u0018\u000103H\u0016J\u000e\u0010g\u001a\b\u0012\u0004\u0012\u00020=0\u0010H\u0016J\u0010\u0010h\u001a\u00020\u00142\u0006\u0010N\u001a\u00020=H\u0016JZ\u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020n0m0l2\b\u0010i\u001a\u0004\u0018\u00010\u00032\u0014\u0010j\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0006\u0010k\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016J\"\u0010q\u001a\b\u0012\u0004\u0012\u00020p0\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010C\u001a\u0004\u0018\u00010\u0003H\u0016JC\u0010u\u001a\b\u0012\u0004\u0012\u00020'0\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\b\u0010r\u001a\u0004\u0018\u00010\u00032\b\u0010s\u001a\u0004\u0018\u00010+2\b\u0010t\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bu\u0010vJ\u0018\u0010w\u001a\b\u0012\u0004\u0012\u00020=0\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u001e\u0010x\u001a\b\u0012\u0004\u0012\u00020'0\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0003H\u0016J\b\u0010y\u001a\u0004\u0018\u00010\u0003R\u001c\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160z8\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0015\u0010\u0001\u001a\u00020~8\u0002X\u0004¢\u0006\u0006\n\u0004\bq\u0010R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/account/TcAccountIntegratedRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/AbstractCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/account/n0;", "", "cloudUserName", "Lcom/tplink/cloud/bean/account/result/CloudUserResult;", "cloudUserResult", "Lkotlin/d1;", "B4", "nickname", "A4", "referer", "etag", "lastModify", "", "x3", "Lio/reactivex/z;", "R3", "Lcom/tplink/cloud/bean/account/params/UpdateAccountInfoParams;", "params", "Lio/reactivex/a;", "x4", "Lcom/tplink/cloud/context/TCAccountBean;", "V3", "account", "s4", "F3", "accountKey", "P3", "region", "v4", "J3", "avatarName", "t4", "", "N3", "timestamp", "u4", "cloudPassword", "Lcom/tplink/cloud/bean/account/result/LoginV2Result;", "loginResult", "C4", "targetUserName", "", "accountStatus", "F4", "Lcom/tplink/cloud/define/EnumAccountStatus;", "status", "z4", "Lcom/tplink/cloud/bean/webservice/result/AccountAvatarResult;", "avatarResult", "Ljava/io/File;", "cacheDir", "y4", "f4", "i4", "Lcom/tplink/cloud/bean/common/CloudBusinessResult;", "T", "Lio/reactivex/f0;", "Lcom/tplink/cloud/bean/common/CloudResult;", "o4", "", "q", "d1", "M0", "t1", "f1", "countryCode", "O1", "accountInfo", "i0", "D0", "i1", "Landroidx/lifecycle/LiveData;", "L", "K", "email", "locale", "enableSubscription", "D1", "s", "cloudUsername", "Lcom/tplink/cloud/bean/account/result/CheckPasswordV2Result;", "b1", "regionCode", "T1", "Lba/a;", "mfaMetadata", "n1", "L1", "R0", "oldPassword", "newPassword", "Q0", "j0", "P", "G", "bufType", "", "avatarBuf", "v0", "accountBean", "V0", "d0", "e0", "fileUrl", "fileDownloadHeader", "fileCachePath", "Lio/reactivex/j;", "Lretrofit2/s;", "Lokhttp3/e0;", "j", "Lcom/tplink/cloud/bean/account/result/AccountStatusAndUrlResult;", "c", "mfaProcessId", "mfaType", "code", "a1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lio/reactivex/z;", "A0", "z", "T3", "Landroidx/lifecycle/f0;", "b", "Landroidx/lifecycle/f0;", "accountData", "Llb/b;", "Llb/b;", "mAccountApi", "Llb/u;", "d", "Llb/u;", "mWebServiceApi", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "dataStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "e", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public abstract class TcAccountIntegratedRepository extends AbstractCloudStoreRepository implements n0 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f43623e = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final String f43624f = "NBU";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f43625g = "GlobalMarketing";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f43626h = "LAST_LOGIN_ACCOUNT_KEY";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f43627i = "user_region";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f43628j = "user_region_";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final String f43629k = "account_subscription_timestamp_";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final f0<TCAccountBean> f43630b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final lb.b f43631c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final lb.u f43632d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R \u0010\f\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R \u0010\u000f\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\u0006R \u0010\u0012\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\u0006R \u0010\u0015\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u0012\u0004\b\u0017\u0010\b\u001a\u0004\b\u0016\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/account/TcAccountIntegratedRepository$a;", "", "", "NBU_PRODUCT_LINE", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "getNBU_PRODUCT_LINE$annotations", "()V", "NBU_TOPIC_SUBSCRIPTION", "g", "getNBU_TOPIC_SUBSCRIPTION$annotations", "LAST_LOGIN_ACCOUNT_KEY", "c", "getLAST_LOGIN_ACCOUNT_KEY$annotations", "USER_REGION", "i", "getUSER_REGION$annotations", "USER_REGION_PREFIX", "k", "getUSER_REGION_PREFIX$annotations", "ACCOUNT_SUBSCRIPTION_TIMESTAMP_PREFIX", "a", "getACCOUNT_SUBSCRIPTION_TIMESTAMP_PREFIX$annotations", "<init>", "cloud_release"}, k = 1, mv = {1, 7, 1})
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

        @JvmStatic
        public static /* synthetic */ void l() {
        }

        @NotNull
        public final String a() {
            return TcAccountIntegratedRepository.f43629k;
        }

        @NotNull
        public final String c() {
            return TcAccountIntegratedRepository.f43626h;
        }

        @NotNull
        public final String e() {
            return TcAccountIntegratedRepository.f43624f;
        }

        @NotNull
        public final String g() {
            return TcAccountIntegratedRepository.f43625g;
        }

        @NotNull
        public final String i() {
            return TcAccountIntegratedRepository.f43627i;
        }

        @NotNull
        public final String k() {
            return TcAccountIntegratedRepository.f43628j;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/network/cloud/basic/repo/account/TcAccountIntegratedRepository$b", "Lcom/tplink/apps/extensions/rx/d;", "", "t", "", "d", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends d {
        b(z<String> zVar) {
            super(1, 0, zVar, (h0) null, 8, (u) null);
        }

        /* renamed from: d */
        public boolean test(@NotNull Throwable th2) {
            kotlin.jvm.internal.f0.p(th2, "t");
            return (th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20212;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/network/cloud/basic/repo/account/TcAccountIntegratedRepository$c", "Lcom/tplink/apps/extensions/rx/d;", "", "t", "", "d", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends d {
        c(z<String> zVar) {
            super(1, 0, zVar, (h0) null, 8, (u) null);
        }

        /* renamed from: d */
        public boolean test(@NotNull Throwable th2) {
            kotlin.jvm.internal.f0.p(th2, "t");
            return (th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20212;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TcAccountIntegratedRepository(@NotNull mb.d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "dataStore");
        f0<TCAccountBean> f0Var = new f0<>();
        this.f43630b = f0Var;
        Object m10 = dVar.h().m(lb.b.class);
        kotlin.jvm.internal.f0.o(m10, "accountContext.cloudClie…AccountV2Api::class.java)");
        this.f43631c = (lb.b) m10;
        Object m11 = dVar.h().m(lb.u.class);
        kotlin.jvm.internal.f0.o(m11, "accountContext.cloudClie…ServiceV2Api::class.java)");
        this.f43632d = (lb.u) m11;
        f0Var.n(this.mAccountContext.d());
        this.mAccountContext.h().p(getCloudEventListener());
    }

    /* access modifiers changed from: private */
    public static final LoginV2Result A3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (LoginV2Result) lVar.invoke(obj);
    }

    private final void A4(String str) {
        TCAccountBean i12 = i1();
        if (i12 != null) {
            i12.setNickName(str);
        }
        if (i12 != null) {
            s4(i12);
        }
        this.f43630b.n(i12);
    }

    /* access modifiers changed from: private */
    public static final CheckPasswordV2Result B3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (CheckPasswordV2Result) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0066, code lost:
        if (r0 == null) goto L_0x006c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0078  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B4(java.lang.String r4, com.tplink.cloud.bean.account.result.CloudUserResult r5) {
        /*
            r3 = this;
            com.tplink.cloud.context.TCAccountBean r0 = r3.i1()
            if (r0 != 0) goto L_0x0007
            goto L_0x000e
        L_0x0007:
            java.lang.String r1 = r5.getAccountId()
            r0.setAccountId(r1)
        L_0x000e:
            if (r0 != 0) goto L_0x0011
            goto L_0x0018
        L_0x0011:
            java.lang.String r1 = r5.getEmail()
            r0.setEmail(r1)
        L_0x0018:
            if (r0 != 0) goto L_0x001b
            goto L_0x0022
        L_0x001b:
            java.lang.String r1 = r5.getUsername()
            r0.setUserName(r1)
        L_0x0022:
            if (r0 != 0) goto L_0x0025
            goto L_0x002c
        L_0x0025:
            java.lang.String r1 = r5.getNickname()
            r0.setNickName(r1)
        L_0x002c:
            if (r0 != 0) goto L_0x002f
            goto L_0x0036
        L_0x002f:
            java.lang.String r1 = r5.getRegTime()
            r0.setRegTime(r1)
        L_0x0036:
            if (r0 != 0) goto L_0x0039
            goto L_0x0049
        L_0x0039:
            java.lang.String r1 = r5.getAvatarUrl()
            if (r1 != 0) goto L_0x0042
            java.lang.String r1 = ""
            goto L_0x0046
        L_0x0042:
            java.lang.String r1 = r5.getAvatarUrl()
        L_0x0046:
            r0.setAvatarUrl(r1)
        L_0x0049:
            if (r0 != 0) goto L_0x004c
            goto L_0x0053
        L_0x004c:
            java.lang.String r1 = r5.getCountryCode()
            r0.setCountryCode(r1)
        L_0x0053:
            java.lang.String r1 = r5.getEmail()
            r2 = 1
            boolean r1 = kotlin.text.u.K1(r4, r1, r2)
            if (r1 == 0) goto L_0x0066
            if (r0 != 0) goto L_0x0061
            goto L_0x006c
        L_0x0061:
            java.lang.String r4 = r5.getEmail()
            goto L_0x0069
        L_0x0066:
            if (r0 != 0) goto L_0x0069
            goto L_0x006c
        L_0x0069:
            r0.setCloudUserName(r4)
        L_0x006c:
            if (r0 != 0) goto L_0x006f
            goto L_0x0076
        L_0x006f:
            int r4 = r5.getRiskDetected()
            r0.setRiskDetected(r4)
        L_0x0076:
            if (r0 == 0) goto L_0x007b
            r3.s4(r0)
        L_0x007b:
            androidx.lifecycle.f0<com.tplink.cloud.context.TCAccountBean> r4 = r3.f43630b
            r4.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.account.TcAccountIntegratedRepository.B4(java.lang.String, com.tplink.cloud.bean.account.result.CloudUserResult):void");
    }

    /* access modifiers changed from: private */
    public static final String C3(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        kotlin.jvm.internal.f0.p(tcAccountIntegratedRepository, "this$0");
        return tcAccountIntegratedRepository.mAccountContext.g();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007a, code lost:
        if (r0 == null) goto L_0x0080;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C4(java.lang.String r4, java.lang.String r5, com.tplink.cloud.bean.account.result.LoginV2Result r6) {
        /*
            r3 = this;
            com.tplink.cloud.context.TCAccountBean r0 = r3.i1()
            if (r0 != 0) goto L_0x0007
            goto L_0x000e
        L_0x0007:
            java.lang.String r1 = r6.getAccountId()
            r0.setAccountId(r1)
        L_0x000e:
            if (r0 != 0) goto L_0x0011
            goto L_0x0018
        L_0x0011:
            java.lang.String r1 = r6.getEmail()
            r0.setEmail(r1)
        L_0x0018:
            if (r0 != 0) goto L_0x001b
            goto L_0x0022
        L_0x001b:
            java.lang.String r1 = r6.getToken()
            r0.setToken(r1)
        L_0x0022:
            if (r0 != 0) goto L_0x0025
            goto L_0x002c
        L_0x0025:
            java.lang.String r1 = r6.getUsername()
            r0.setUserName(r1)
        L_0x002c:
            if (r0 != 0) goto L_0x002f
            goto L_0x0036
        L_0x002f:
            java.lang.String r1 = r6.getNickname()
            r0.setNickName(r1)
        L_0x0036:
            if (r0 != 0) goto L_0x0039
            goto L_0x0040
        L_0x0039:
            java.lang.String r1 = r6.getRegTime()
            r0.setRegTime(r1)
        L_0x0040:
            if (r0 != 0) goto L_0x0043
            goto L_0x004a
        L_0x0043:
            java.lang.String r1 = r6.getRefreshToken()
            r0.setRefreshToken(r1)
        L_0x004a:
            if (r0 != 0) goto L_0x004d
            goto L_0x005d
        L_0x004d:
            java.lang.String r1 = r6.getAvatarUrl()
            if (r1 != 0) goto L_0x0056
            java.lang.String r1 = ""
            goto L_0x005a
        L_0x0056:
            java.lang.String r1 = r6.getAvatarUrl()
        L_0x005a:
            r0.setAvatarUrl(r1)
        L_0x005d:
            if (r0 != 0) goto L_0x0060
            goto L_0x0067
        L_0x0060:
            java.lang.String r1 = r6.getRegionCode()
            r0.setCountryCode(r1)
        L_0x0067:
            java.lang.String r1 = r6.getEmail()
            r2 = 1
            boolean r1 = kotlin.text.u.K1(r4, r1, r2)
            if (r1 == 0) goto L_0x007a
            if (r0 != 0) goto L_0x0075
            goto L_0x0080
        L_0x0075:
            java.lang.String r4 = r6.getEmail()
            goto L_0x007d
        L_0x007a:
            if (r0 != 0) goto L_0x007d
            goto L_0x0080
        L_0x007d:
            r0.setCloudUserName(r4)
        L_0x0080:
            if (r0 != 0) goto L_0x0083
            goto L_0x0086
        L_0x0083:
            r0.setPassword(r5)
        L_0x0086:
            if (r0 != 0) goto L_0x0089
            goto L_0x008e
        L_0x0089:
            com.tplink.cloud.define.EnumAccountStatus r4 = com.tplink.cloud.define.EnumAccountStatus.ACCOUNT_STATUS_NORMAL
            r0.setAccountStatus(r4)
        L_0x008e:
            if (r0 != 0) goto L_0x0091
            goto L_0x0098
        L_0x0091:
            java.lang.String r4 = r6.getAppServerUrl()
            r0.setAppServerUrl(r4)
        L_0x0098:
            if (r0 != 0) goto L_0x009b
            goto L_0x00a2
        L_0x009b:
            int r4 = r6.getRiskDetected()
            r0.setRiskDetected(r4)
        L_0x00a2:
            mb.d r4 = r3.mAccountContext
            r4.k(r0)
            r4 = 0
            if (r0 == 0) goto L_0x00af
            java.lang.String r5 = r0.getAccountId()
            goto L_0x00b0
        L_0x00af:
            r5 = r4
        L_0x00b0:
            if (r0 == 0) goto L_0x00b6
            java.lang.String r4 = r0.getCountryCode()
        L_0x00b6:
            r3.v4(r5, r4)
            r3.s4(r0)
            androidx.lifecycle.f0<com.tplink.cloud.context.TCAccountBean> r4 = r3.f43630b
            r4.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.account.TcAccountIntegratedRepository.C4(java.lang.String, java.lang.String, com.tplink.cloud.bean.account.result.LoginV2Result):void");
    }

    /* access modifiers changed from: private */
    public static final e0 D3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g D4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final LoginV2Result E3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (LoginV2Result) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void E4(String str, TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        kotlin.jvm.internal.f0.p(tcAccountIntegratedRepository, "this$0");
        if (str != null) {
            tcAccountIntegratedRepository.A4(str);
        }
    }

    private final void F3() {
        String str = f43626h;
        String str2 = (String) q2(str, "");
        if (!(str2 == null || str2.length() == 0)) {
            Object n10 = rd.b.a().n(str2, AccountCacheInfo.class);
            kotlin.jvm.internal.f0.o(n10, "getUnifiedGson().fromJso…untCacheInfo::class.java)");
            AccountCacheInfo accountCacheInfo = (AccountCacheInfo) n10;
            accountCacheInfo.setCloudPassword("");
            accountCacheInfo.setToken("");
            accountCacheInfo.setRefreshToken("");
            accountCacheInfo.setAppServerUrl("");
            accountCacheInfo.setRiskDetected(0);
            accountCacheInfo.getAppServerMap().clear();
            u2(str, rd.b.a().z(accountCacheInfo));
        }
    }

    /* access modifiers changed from: private */
    public final void F4(String str, int i10) {
        EnumAccountStatus enumAccountStatus;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    enumAccountStatus = EnumAccountStatus.ACCOUNT_STATUS_LOCKED;
                } else if (i10 == 3) {
                    enumAccountStatus = EnumAccountStatus.ACCOUNT_STATUS_UNACTIVATED;
                }
            }
            enumAccountStatus = EnumAccountStatus.ACCOUNT_STATUS_NORMAL;
        } else {
            enumAccountStatus = EnumAccountStatus.ACCOUNT_STATUS_UNREGISTERED;
        }
        TCAccountBean i12 = i1();
        if (kotlin.jvm.internal.f0.g(str, i12 != null ? i12.getCloudUserName() : null)) {
            z4(enumAccountStatus);
        }
    }

    /* access modifiers changed from: private */
    public static final o G3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (o) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 G4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    @NotNull
    public static final String H3() {
        return f43623e.a();
    }

    /* access modifiers changed from: private */
    public static final AccountAvatarResult H4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (AccountAvatarResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final String I3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    private final z<String> J3(String str) {
        return r2(str, "");
    }

    /* access modifiers changed from: private */
    public static final e0 K3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final CloudUserResult L3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (CloudUserResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final AccountStatusAndUrlResult M3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (AccountStatusAndUrlResult) lVar.invoke(obj);
    }

    private final z<Long> N3() {
        return p2(f43629k, 0L);
    }

    /* access modifiers changed from: private */
    public static final e0 O3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final String P3(String str) {
        return (String) o2(f43628j + str, "");
    }

    /* access modifiers changed from: private */
    public static final Integer Q3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Integer) lVar.invoke(obj);
    }

    private final z<String> R3(String str) {
        z<R> map = c(str, this.mAccountContext.d().getCountryCode()).map(new j0(TcAccountIntegratedRepository$getCloudServerUrl$1.f43635a));
        kotlin.jvm.internal.f0.o(map, "getAccountStatusAndUrl(c… .map { it.appServerUrl }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final String S3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    @NotNull
    public static final String U3() {
        return f43623e.c();
    }

    private final TCAccountBean V3() {
        AccountCacheInfo accountCacheInfo;
        String str = (String) q2(f43626h, "");
        com.tplink.libtputility.security.a g10 = l2().g();
        if ((str == null || str.length() == 0) || g10 == null) {
            return null;
        }
        try {
            accountCacheInfo = (AccountCacheInfo) rd.b.a().n(str, AccountCacheInfo.class);
        } catch (Exception unused) {
            td.a.c("getLastAccountInfo" + str);
            accountCacheInfo = null;
        }
        if (accountCacheInfo != null) {
            return accountCacheInfo.toAccountBean(g10);
        }
        return null;
    }

    @NotNull
    public static final String W3() {
        return f43623e.e();
    }

    @NotNull
    public static final String X3() {
        return f43623e.g();
    }

    @NotNull
    public static final String Y3() {
        return f43623e.i();
    }

    @NotNull
    public static final String Z3() {
        return f43623e.k();
    }

    /* access modifiers changed from: private */
    public static final Boolean a4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final TCAccountBean c4(TCAccountBean tCAccountBean) {
        td.a.A("login checkAccountInfo");
        if (tCAccountBean == null || !tCAccountBean.isAccountInfoValid()) {
            throw new CloudException(-20202, (String) null);
        }
        if (tCAccountBean.getToken() != null) {
            String token = tCAccountBean.getToken();
            kotlin.jvm.internal.f0.o(token, "accountInfo.token");
            boolean z10 = true;
            if (!(token.length() == 0) && tCAccountBean.getAppServerUrl() != null) {
                String appServerUrl = tCAccountBean.getAppServerUrl();
                kotlin.jvm.internal.f0.o(appServerUrl, "accountInfo.appServerUrl");
                if (appServerUrl.length() != 0) {
                    z10 = false;
                }
                if (!z10) {
                    return tCAccountBean;
                }
            }
        }
        throw new CloudException(-20651, (String) null);
    }

    /* access modifiers changed from: private */
    public static final e0 d4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 e4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final void f4() {
        Map<String, Pair<String, Long>> appServerMap;
        TCAccountBean i12 = i1();
        if (i12 != null) {
            i12.setPassword((String) null);
        }
        if (i12 != null) {
            i12.setToken((String) null);
        }
        if (i12 != null) {
            i12.setAppServerUrl((String) null);
        }
        if (!(i12 == null || (appServerMap = i12.getAppServerMap()) == null)) {
            appServerMap.clear();
        }
        this.mAccountContext.k(i12);
        F3();
    }

    /* access modifiers changed from: private */
    public static final void g4(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        kotlin.jvm.internal.f0.p(tcAccountIntegratedRepository, "this$0");
        tcAccountIntegratedRepository.f4();
    }

    /* access modifiers changed from: private */
    public static final g h4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void i4() {
        AppServiceUrlParams appServiceUrlParams = new AppServiceUrlParams(new ArrayList(this.mAccountContext.i().j().keySet()));
        appServiceUrlParams.setAccountId(this.mAccountContext.d().getAccountId());
        this.f43632d.m(this.mAccountContext.g(), appServiceUrlParams).map(new i0(new TcAccountIntegratedRepository$refreshIsolationDomainUrl$1(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public static final AppServiceUrlListResult j4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (AppServiceUrlListResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final String k4(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        kotlin.jvm.internal.f0.p(tcAccountIntegratedRepository, "this$0");
        return tcAccountIntegratedRepository.mAccountContext.g();
    }

    /* access modifiers changed from: private */
    public static final e0 l4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final RegisterV2Result m4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (RegisterV2Result) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 n4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final <T extends CloudBusinessResult> io.reactivex.f0<CloudResult<T>, CloudResult<T>> o4() {
        return new h0(this);
    }

    /* access modifiers changed from: private */
    public static final e0 p4(TcAccountIntegratedRepository tcAccountIntegratedRepository, z zVar) {
        kotlin.jvm.internal.f0.p(tcAccountIntegratedRepository, "this$0");
        kotlin.jvm.internal.f0.p(zVar, "upstream");
        return zVar.filter(new a0(TcAccountIntegratedRepository$retryServerUrl$1$1.f43639a)).retry(1, new b0(new TcAccountIntegratedRepository$retryServerUrl$1$2(tcAccountIntegratedRepository)));
    }

    /* access modifiers changed from: private */
    public static final boolean q4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final boolean r4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public final void s4(TCAccountBean tCAccountBean) {
        com.tplink.libtputility.security.a g10 = l2().g();
        if (tCAccountBean != null && g10 != null) {
            String cloudUserName = tCAccountBean.getCloudUserName();
            TCAccountBean d10 = AppCloudNetworkService.k().d();
            if (!kotlin.jvm.internal.f0.g(cloudUserName, d10 != null ? d10.getCloudUserName() : null)) {
                u2(f43626h, rd.b.a().z(new AccountCacheInfo(tCAccountBean, g10)));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void t4(String str, String str2) {
        u2(str, str2);
    }

    /* access modifiers changed from: private */
    public final void u4(long j10) {
        t2(f43629k, Long.valueOf(j10));
    }

    private final void v4(String str, String str2) {
        t2(f43628j + str, str2);
    }

    /* access modifiers changed from: private */
    public static final void w4(TcAccountIntegratedRepository tcAccountIntegratedRepository, String str) {
        kotlin.jvm.internal.f0.p(tcAccountIntegratedRepository, "this$0");
        TCAccountBean i12 = tcAccountIntegratedRepository.i1();
        if (i12 != null) {
            i12.setCountryCode(str);
        }
        tcAccountIntegratedRepository.u2(f43627i, str);
        tcAccountIntegratedRepository.s4(i12);
        tcAccountIntegratedRepository.v4(tcAccountIntegratedRepository.mAccountContext.d().getAccountId(), str);
        tcAccountIntegratedRepository.f43630b.n(i12);
        tcAccountIntegratedRepository.i4();
    }

    private final Map<String, String> x3(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        if (str == null) {
            str = "";
        }
        hashMap.put("Referer", str);
        if (!xd.b.i(str2) && !xd.b.i(str3)) {
            if (str2 == null) {
                str2 = "";
            }
            hashMap.put("If-None-Match", str2);
            if (str3 == null) {
                str3 = "";
            }
            hashMap.put("If-Modified-Since", str3);
        }
        return hashMap;
    }

    private final io.reactivex.a x4(UpdateAccountInfoParams updateAccountInfoParams) {
        io.reactivex.a ignoreElements = this.f43631c.p(this.mAccountContext.g(), updateAccountInfoParams).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mAccountApi.updateAccoun…        .ignoreElements()");
        return ignoreElements;
    }

    /* access modifiers changed from: private */
    public static final String y3(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        kotlin.jvm.internal.f0.p(tcAccountIntegratedRepository, "this$0");
        return tcAccountIntegratedRepository.mAccountContext.g();
    }

    /* access modifiers changed from: private */
    public final void y4(AccountAvatarResult accountAvatarResult, File file) {
        TCAccountBean i12 = i1();
        if (i12 != null) {
            i12.setAvatarUrl(accountAvatarResult.getAvatarUrl() == null ? "" : accountAvatarResult.getAvatarUrl());
        }
        String str = null;
        String avatarUrl = i12 != null ? i12.getAvatarUrl() : null;
        String cloudUserName = this.mAccountContext.d().getCloudUserName();
        if (avatarUrl != null) {
            str = avatarUrl.substring(StringsKt__StringsKt.E3(avatarUrl, i.c.f16177b, 0, false, 6, (Object) null) + 1);
            kotlin.jvm.internal.f0.o(str, "this as java.lang.String).substring(startIndex)");
        }
        J3(cloudUserName).flatMapCompletable(new n(new TcAccountIntegratedRepository$updateAccountInfo$1(str, file, this, cloudUserName, i12))).N0(io.reactivex.schedulers.b.d()).J0();
    }

    /* access modifiers changed from: private */
    public static final e0 z3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void z4(EnumAccountStatus enumAccountStatus) {
        TCAccountBean i12 = i1();
        if (i12 != null) {
            i12.setAccountStatus(enumAccountStatus);
        }
        this.f43630b.n(i12);
    }

    @NotNull
    public z<Boolean> A0(@Nullable String str) {
        z<R> doOnNext = this.f43631c.l(this.mAccountContext.g(), new CloudUserParams(str)).map(new y(new TcAccountIntegratedRepository$loginByToken$1(this))).doOnNext(new z(new TcAccountIntegratedRepository$loginByToken$2(this, str)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun loginByToke…ibe()\n            }\n    }");
        return doOnNext;
    }

    public void D0() {
        TCAccountBean i12 = i1();
        if (i12 != null) {
            i12.setToken((String) null);
            this.mAccountContext.k(i12);
            this.f43630b.n(i12);
        }
        F3();
    }

    @NotNull
    public io.reactivex.a D1(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z10) {
        kotlin.jvm.internal.f0.p(str, "email");
        kotlin.jvm.internal.f0.p(str2, "cloudPassword");
        RegisterV2Params registerV2Params = new RegisterV2Params();
        registerV2Params.setEmail(str);
        registerV2Params.setNickname(str3);
        registerV2Params.setCloudPassword(str2);
        registerV2Params.setLocale(str4);
        registerV2Params.setRegionCode(str5);
        registerV2Params.setProductLine(f43624f);
        registerV2Params.setTopicSubscription(Collections.singletonMap(f43625g, Boolean.valueOf(z10)));
        registerV2Params.setAppType(this.mAccountContext.i().d());
        registerV2Params.setMfaEnabled(true);
        registerV2Params.setEnabledMFATypes(CollectionsKt__CollectionsKt.s(1, 2));
        registerV2Params.setTerminalBindEnabled(true);
        registerV2Params.setTerminalBindParams(this.mAccountContext.i().v(), this.mAccountContext.i().x(), this.mAccountContext.i().w());
        io.reactivex.a ignoreElements = z.fromCallable(new o(this)).flatMap(new p(new TcAccountIntegratedRepository$registerCloudAccount$2(this, registerV2Params))).compose(o4()).map(new q(TcAccountIntegratedRepository$registerCloudAccount$3.f43638a)).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "override fun registerClo…  .ignoreElements()\n    }");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a G(@Nullable String str) {
        String str2;
        String cloudUserName = this.mAccountContext.d().getCloudUserName();
        if (str == null) {
            TCAccountBean i12 = i1();
            if ((i12 != null ? i12.getCountryCode() : null) == null) {
                TCAccountBean i13 = i1();
                str2 = P3(i13 != null ? i13.getAccountId() : null);
            } else {
                str2 = null;
            }
        } else {
            str2 = str;
        }
        io.reactivex.a M = x4(new UpdateAccountInfoParams(cloudUserName, (String) null, str2)).M(new v(this, str));
        kotlin.jvm.internal.f0.o(M, "updateAccountInfo(\n     …tionDomainUrl()\n        }");
        return M;
    }

    @NotNull
    public z<Integer> K(@Nullable String str, @Nullable String str2) {
        z<R> map = c(str, str2).map(new x(TcAccountIntegratedRepository$getCloudAccountStatus$1.f43634a));
        kotlin.jvm.internal.f0.o(map, "getAccountStatusAndUrl(c…ryCode).map { it.status }");
        return map;
    }

    @NotNull
    public LiveData<TCAccountBean> L() {
        return this.f43630b;
    }

    @NotNull
    public io.reactivex.a L1() {
        io.reactivex.a M = z.just(Boolean.valueOf(q())).flatMapCompletable(new d(new TcAccountIntegratedRepository$logoutCurrentAccount$1(this))).M(new e(this));
        kotlin.jvm.internal.f0.o(M, "override fun logoutCurre…goutAccountInfo() }\n    }");
        return M;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0045, code lost:
        if ((r2 == null || r2.length() == 0) != false) goto L_0x0047;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean M0() {
        /*
            r5 = this;
            com.tplink.cloud.context.TCAccountBean r0 = r5.i1()
            r1 = 0
            if (r0 == 0) goto L_0x005a
            java.lang.String r2 = r0.getCloudUserName()
            r3 = 1
            if (r2 == 0) goto L_0x0017
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0015
            goto L_0x0017
        L_0x0015:
            r2 = r1
            goto L_0x0018
        L_0x0017:
            r2 = r3
        L_0x0018:
            if (r2 == 0) goto L_0x001b
            goto L_0x005a
        L_0x001b:
            com.tplink.cloud.context.TCAccountBean r2 = r5.V3()
            java.lang.String r4 = r0.getPassword()
            if (r4 == 0) goto L_0x002e
            int r4 = r4.length()
            if (r4 != 0) goto L_0x002c
            goto L_0x002e
        L_0x002c:
            r4 = r1
            goto L_0x002f
        L_0x002e:
            r4 = r3
        L_0x002f:
            if (r4 != 0) goto L_0x0047
            if (r2 == 0) goto L_0x0038
            java.lang.String r2 = r2.getPassword()
            goto L_0x0039
        L_0x0038:
            r2 = 0
        L_0x0039:
            if (r2 == 0) goto L_0x0044
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0042
            goto L_0x0044
        L_0x0042:
            r2 = r1
            goto L_0x0045
        L_0x0044:
            r2 = r3
        L_0x0045:
            if (r2 == 0) goto L_0x0059
        L_0x0047:
            java.lang.String r0 = r0.getToken()
            if (r0 == 0) goto L_0x0056
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0054
            goto L_0x0056
        L_0x0054:
            r0 = r1
            goto L_0x0057
        L_0x0056:
            r0 = r3
        L_0x0057:
            if (r0 != 0) goto L_0x005a
        L_0x0059:
            r1 = r3
        L_0x005a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.account.TcAccountIntegratedRepository.M0():boolean");
    }

    public void O1(@Nullable String str) {
        u2(f43627i, str);
    }

    public void P() {
        String str;
        TCAccountBean i12 = i1();
        if (i12 == null || i12.getCountryCode() != null) {
            str = null;
        } else {
            Object o22 = o2(f43628j, "");
            kotlin.jvm.internal.f0.n(o22, "null cannot be cast to non-null type kotlin.String");
            str = (String) o22;
        }
        if (isCloudAvailable()) {
            if (!(str == null || str.length() == 0)) {
                G(str).N0(io.reactivex.schedulers.b.d()).J0();
            }
        }
    }

    @NotNull
    public io.reactivex.a Q0(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        io.reactivex.a ignoreElements = this.f43631c.b(this.mAccountContext.g(), new ModifyCloudPasswordParams(str, str2, str3)).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mAccountApi.modifyCloudP…       ).ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public z<CloudUserResult> R0(@Nullable String str) {
        z<CloudUserResult> retryWhen = z.fromCallable(new f(this.mAccountContext)).flatMap(new g(new TcAccountIntegratedRepository$getAccountInfo$2(this, str))).map(new h(new TcAccountIntegratedRepository$getAccountInfo$3(this, str))).retryWhen(new b(R3(str)));
        kotlin.jvm.internal.f0.o(retryWhen, "override fun getAccountI…   }\n            })\n    }");
        return retryWhen;
    }

    @NotNull
    public io.reactivex.a T1(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        io.reactivex.a ignoreElements = c(str, str3).flatMap(new b(new TcAccountIntegratedRepository$resetCloudAccountPassword$1(this, str, str2))).retryWhen(new c(R3(str))).subscribeOn(io.reactivex.schedulers.b.d()).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "override fun resetCloudA…  .ignoreElements()\n    }");
        return ignoreElements;
    }

    @Nullable
    public final String T3() {
        return P3(i1().getAccountId());
    }

    @NotNull
    public z<String> V0(@Nullable TCAccountBean tCAccountBean, @Nullable File file) {
        z<R> subscribeOn;
        String str;
        if (tCAccountBean == null && (this.mAccountContext.d() == null || this.mAccountContext.d().getCloudUserName() == null)) {
            subscribeOn = z.just("");
            str = "just(\"\")";
        } else {
            String cloudUserName = tCAccountBean != null ? tCAccountBean.getCloudUserName() : this.mAccountContext.d().getCloudUserName();
            if (tCAccountBean == null) {
                tCAccountBean = this.mAccountContext.d();
            }
            subscribeOn = J3(cloudUserName).map(new m(new TcAccountIntegratedRepository$getAccountAvatarCacheUrl$1(tCAccountBean.getAvatarUrl(), file, this, cloudUserName))).subscribeOn(io.reactivex.schedulers.b.d());
            str = "override fun getAccountA…On(Schedulers.io())\n    }";
        }
        kotlin.jvm.internal.f0.o(subscribeOn, str);
        return subscribeOn;
    }

    @NotNull
    public z<LoginV2Result> a1(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4) {
        kotlin.jvm.internal.f0.p(str, "cloudUserName");
        kotlin.jvm.internal.f0.p(str2, "cloudPassword");
        CheckMFACodeParams checkMFACodeParams = new CheckMFACodeParams();
        checkMFACodeParams.setCloudUserName(str);
        checkMFACodeParams.setAppType(this.mAccountContext.i().d());
        checkMFACodeParams.setMfaProcessId(str3);
        checkMFACodeParams.setTerminalBindEnabled(true);
        if (num != null) {
            checkMFACodeParams.setMfaType(num.intValue());
        }
        checkMFACodeParams.setCode(str4);
        z<LoginV2Result> map = z.fromCallable(new a(this)).flatMap(new l(new TcAccountIntegratedRepository$checkMFACodeAndLogin$2(this, checkMFACodeParams))).compose(o4()).map(new w(new TcAccountIntegratedRepository$checkMFACodeAndLogin$3(this, str, str2)));
        kotlin.jvm.internal.f0.o(map, "override fun checkMFACod…esult\n            }\n    }");
        return map;
    }

    @NotNull
    public z<CheckPasswordV2Result> b1(@Nullable String str, @Nullable String str2) {
        z<R> map = this.f43631c.u(this.mAccountContext.g(), new CheckPasswordParams(str, str2, this.mAccountContext.i().d())).compose(o4()).map(new r(TcAccountIntegratedRepository$checkCloudAccountPassword$1.f43633a));
        kotlin.jvm.internal.f0.o(map, "mAccountApi.checkPasswor…rUrl()).map { it.result }");
        return map;
    }

    @NotNull
    public z<AccountStatusAndUrlResult> c(@Nullable String str, @Nullable String str2) {
        AccountStatusAndUrlParams accountStatusAndUrlParams = new AccountStatusAndUrlParams();
        accountStatusAndUrlParams.setCloudUserName(str);
        accountStatusAndUrlParams.setAppType(this.mAccountContext.i().d());
        accountStatusAndUrlParams.setRegionCode(str2);
        z<R> map = this.f43631c.v(accountStatusAndUrlParams).map(new c0(new TcAccountIntegratedRepository$getAccountStatusAndUrl$1(this, str)));
        kotlin.jvm.internal.f0.o(map, "override fun getAccountS…esult\n            }\n    }");
        return map;
    }

    @NotNull
    public z<Boolean> d0() {
        z<R> flatMap = N3().flatMap(new c(new TcAccountIntegratedRepository$getAccountTopicSubscription$1(this)));
        kotlin.jvm.internal.f0.o(flatMap, "override fun getAccountT…        }\n        }\n    }");
        return flatMap;
    }

    public boolean d1() {
        TCAccountBean i12 = i1();
        return i12 != null && i12.isAccountInfoValid();
    }

    @NotNull
    public io.reactivex.a e0(boolean z10) {
        io.reactivex.a ignoreElements = this.f43631c.h(this.mAccountContext.g(), new UpdateTopicSubscriptionParams(this.mAccountContext.d().getEmail(), f43624f, Collections.singletonMap(f43625g, Boolean.valueOf(z10)))).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mAccountApi.updateTopicS…       ).ignoreElements()");
        return ignoreElements;
    }

    @Nullable
    public String f1() {
        return (String) q2(f43627i, "");
    }

    public void i0(@NotNull TCAccountBean tCAccountBean) {
        kotlin.jvm.internal.f0.p(tCAccountBean, "accountInfo");
        TCAccountBean V3 = V3();
        if (V3 != null && kotlin.jvm.internal.f0.g(tCAccountBean.getCloudUserName(), V3.getCloudUserName())) {
            tCAccountBean.setEmail(V3.getEmail());
            tCAccountBean.setUserName(V3.getUserName());
            tCAccountBean.setNickName(V3.getNickName());
            tCAccountBean.setRegTime(V3.getRegTime());
            tCAccountBean.setAccountStatus(V3.getAccountStatus());
            tCAccountBean.setAccountId(V3.getAccountId());
            tCAccountBean.setCountryCode(V3.getCountryCode());
            tCAccountBean.setAppServerUrl(V3.getAppServerUrl());
            tCAccountBean.setRiskDetected(V3.getRiskDetected());
            tCAccountBean.setAppServerMap(V3.getAppServerMap());
        }
        this.mAccountContext.k(tCAccountBean);
        s4(tCAccountBean);
        this.f43630b.n(tCAccountBean);
    }

    @NotNull
    public TCAccountBean i1() {
        TCAccountBean d10 = this.mAccountContext.d();
        kotlin.jvm.internal.f0.o(d10, "mAccountContext.account");
        return d10;
    }

    @NotNull
    public j<s<okhttp3.e0>> j(@Nullable String str, @Nullable Map<String, String> map, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        Map<String, String> map2;
        String str6 = str2;
        kotlin.jvm.internal.f0.p(str2, "fileCachePath");
        lb.u uVar = this.f43632d;
        String str7 = str3;
        String str8 = str4;
        String str9 = str5;
        if (map == null) {
            map2 = x3(str3, str8, str9);
            String str10 = str;
        } else {
            String str11 = str;
            map2 = map;
        }
        j<R> s22 = uVar.b(str, map2).s2(new k(new TcAccountIntegratedRepository$downloadFile$1(str4, str5, str2, this, str, map, str3)));
        kotlin.jvm.internal.f0.o(s22, "override fun downloadFil…        }\n        }\n    }");
        return s22;
    }

    @NotNull
    public io.reactivex.a j0(@Nullable String str) {
        io.reactivex.a M = x4(new UpdateAccountInfoParams(this.mAccountContext.d().getCloudUserName(), str)).M(new d0(str, this));
        kotlin.jvm.internal.f0.o(M, "updateAccountInfo(Update…updateAccountInfo(it) } }");
        return M;
    }

    @NotNull
    public z<Boolean> n1(@Nullable TCAccountBean tCAccountBean, @Nullable ba.a aVar) {
        z<Boolean> onErrorResumeNext = z.fromCallable(new e0(tCAccountBean)).flatMap(new f0(new TcAccountIntegratedRepository$loginCloudAccount$2(this))).onErrorResumeNext(new g0(new TcAccountIntegratedRepository$loginCloudAccount$3(aVar, this, tCAccountBean)));
        kotlin.jvm.internal.f0.o(onErrorResumeNext, "override fun loginCloudA…or(t)\n            }\n    }");
        return onErrorResumeNext;
    }

    public boolean q() {
        TCAccountBean i12 = i1();
        return ((i12 != null ? i12.getCloudUserName() : null) == null || i12.getToken() == null) ? false : true;
    }

    @NotNull
    public io.reactivex.a s(@Nullable String str, @Nullable String str2) {
        io.reactivex.a ignoreElements = this.f43631c.q(this.mAccountContext.g(), new CloudUserEmailParams(str, str2)).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mAccountApi.resendRegEma…       ).ignoreElements()");
        return ignoreElements;
    }

    public boolean t1() {
        if (!isCloudAvailable()) {
            return true;
        }
        TCAccountBean i12 = i1();
        if (i12 != null) {
            if (i12.getCountryCode() != null) {
                return true;
            }
            String P3 = P3(i12.getAccountId());
            if (!(P3 == null || P3.length() == 0)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public z<AccountAvatarResult> v0(@NotNull String str, @NotNull byte[] bArr, @Nullable File file) {
        kotlin.jvm.internal.f0.p(str, "bufType");
        kotlin.jvm.internal.f0.p(bArr, "avatarBuf");
        z<R> map = this.f43632d.i(this.mAccountContext.g(), new WebServiceInfoParams(u.l("account.avatar"))).flatMap(new i(new TcAccountIntegratedRepository$uploadAccountAvatar$1(str, bArr, this))).map(new j(new TcAccountIntegratedRepository$uploadAccountAvatar$2(file, this)));
        kotlin.jvm.internal.f0.o(map, "override fun uploadAccou…lt.result\n        }\n    }");
        return map;
    }

    @NotNull
    public z<LoginV2Result> z(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "cloudUserName");
        kotlin.jvm.internal.f0.p(str2, "cloudPassword");
        LoginV2Params loginV2Params = new LoginV2Params();
        loginV2Params.setCloudUserName(str);
        loginV2Params.setCloudPassword(str2);
        loginV2Params.setAppType(this.mAccountContext.i().d());
        loginV2Params.setTerminalUUID(this.mAccountContext.i().v());
        loginV2Params.setTerminalName(this.mAccountContext.i().x());
        loginV2Params.setTerminalMeta(this.mAccountContext.i().w());
        loginV2Params.setAppVersion(this.mAccountContext.i().f());
        loginV2Params.setPlatform(this.mAccountContext.i().r());
        loginV2Params.setRefreshTokenNeeded(false);
        z<LoginV2Result> map = z.fromCallable(new s(this)).flatMap(new t(new TcAccountIntegratedRepository$captchaLogin$2(this, loginV2Params))).compose(o4()).map(new u(new TcAccountIntegratedRepository$captchaLogin$3(this, str, str2)));
        kotlin.jvm.internal.f0.o(map, "override fun captchaLogi…esult\n            }\n    }");
        return map;
    }
}
