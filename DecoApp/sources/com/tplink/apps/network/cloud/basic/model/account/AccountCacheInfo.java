package com.tplink.apps.network.cloud.basic.model.account;

import android.util.Pair;
import androidx.annotation.Keep;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.EnumAccountStatus;
import com.tplink.libtputility.security.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xd.b;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b+\b\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010#\u001a\u00020\u0010\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010'\u001a\u00020\u0010\u0012 \b\u0002\u0010(\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00180\u00170\u0016¢\u0006\u0004\bT\u0010UB\u0019\b\u0016\u0012\u0006\u0010V\u001a\u00020\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\bT\u0010WJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0010HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÆ\u0003J!\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00180\u00170\u0016HÆ\u0003JÏ\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010#\u001a\u00020\u00102\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010'\u001a\u00020\u00102 \b\u0002\u0010(\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00180\u00170\u0016HÆ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001J\t\u0010+\u001a\u00020\u0010HÖ\u0001J\u0013\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010/\u001a\u0004\b4\u00101\"\u0004\b5\u00103R$\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103R$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010/\u001a\u0004\b8\u00101\"\u0004\b9\u00103R$\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010/\u001a\u0004\b:\u00101\"\u0004\b;\u00103R$\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010/\u001a\u0004\b<\u00101\"\u0004\b=\u00103R$\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010/\u001a\u0004\b>\u00101\"\u0004\b?\u00103R$\u0010!\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010/\u001a\u0004\b@\u00101\"\u0004\bA\u00103R$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010/\u001a\u0004\bB\u00101\"\u0004\bC\u00103R\"\u0010#\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010$\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010/\u001a\u0004\bI\u00101\"\u0004\bJ\u00103R$\u0010%\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010/\u001a\u0004\bK\u00101\"\u0004\bL\u00103R$\u0010&\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010/\u001a\u0004\bM\u00101\"\u0004\bN\u00103R\"\u0010'\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010D\u001a\u0004\bO\u0010F\"\u0004\bP\u0010HR/\u0010(\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00180\u00170\u00168\u0006¢\u0006\f\n\u0004\b(\u0010Q\u001a\u0004\bR\u0010S¨\u0006X"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/account/AccountCacheInfo;", "", "Lcom/tplink/libtputility/security/a;", "deprecatedEncrypter", "Lcom/tplink/cloud/context/TCAccountBean;", "toAccountBean", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "", "component10", "component11", "component12", "component13", "component14", "", "Landroid/util/Pair;", "", "component15", "email", "username", "phone", "nickname", "cloudPassword", "cloudUserName", "refreshToken", "token", "regTime", "status", "accountId", "countryCode", "appServerUrl", "riskDetected", "appServerMap", "copy", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "getUsername", "setUsername", "getPhone", "setPhone", "getNickname", "setNickname", "getCloudPassword", "setCloudPassword", "getCloudUserName", "setCloudUserName", "getRefreshToken", "setRefreshToken", "getToken", "setToken", "getRegTime", "setRegTime", "I", "getStatus", "()I", "setStatus", "(I)V", "getAccountId", "setAccountId", "getCountryCode", "setCountryCode", "getAppServerUrl", "setAppServerUrl", "getRiskDetected", "setRiskDetected", "Ljava/util/Map;", "getAppServerMap", "()Ljava/util/Map;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", "account", "(Lcom/tplink/cloud/context/TCAccountBean;Lcom/tplink/libtputility/security/a;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
@Keep
public final class AccountCacheInfo {
    @Nullable
    private String accountId;
    @NotNull
    private final Map<String, Pair<String, Long>> appServerMap;
    @Nullable
    private String appServerUrl;
    @Nullable
    private String cloudPassword;
    @Nullable
    private String cloudUserName;
    @Nullable
    private String countryCode;
    @Nullable
    private String email;
    @Nullable
    private String nickname;
    @Nullable
    private String phone;
    @Nullable
    private String refreshToken;
    @Nullable
    private String regTime;
    private int riskDetected;
    private int status;
    @Nullable
    private String token;
    @Nullable
    private String username;

    public AccountCacheInfo() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, (String) null, 0, (Map) null, 32767, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00bd A[SYNTHETIC, Splitter:B:15:0x00bd] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00e5 A[SYNTHETIC, Splitter:B:22:0x00e5] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x010d A[SYNTHETIC, Splitter:B:29:0x010d] */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AccountCacheInfo(@org.jetbrains.annotations.NotNull com.tplink.cloud.context.TCAccountBean r19, @org.jetbrains.annotations.NotNull com.tplink.libtputility.security.a r20) {
        /*
            r18 = this;
            r15 = r18
            r14 = r20
            r0 = r18
            java.lang.String r1 = "account"
            r13 = r19
            kotlin.jvm.internal.f0.p(r13, r1)
            java.lang.String r1 = "deprecatedEncrypter"
            kotlin.jvm.internal.f0.p(r14, r1)
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r16 = 0
            r13 = r16
            r16 = 0
            r14 = r16
            r16 = 0
            r15 = r16
            r16 = 32767(0x7fff, float:4.5916E-41)
            r17 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            java.lang.String r0 = r19.getEmail()
            r1 = r18
            r1.email = r0
            java.lang.String r0 = r19.getUserName()
            r1.username = r0
            java.lang.String r0 = r19.getPhone()
            r1.phone = r0
            java.lang.String r0 = r19.getNickName()
            r1.nickname = r0
            java.lang.String r0 = r19.getRegTime()
            r1.regTime = r0
            com.tplink.cloud.define.EnumAccountStatus r0 = r19.getAccountStatus()
            int r0 = r0.getValue()
            r1.status = r0
            java.lang.String r0 = r19.getAccountId()
            r1.accountId = r0
            java.lang.String r0 = r19.getCountryCode()
            r1.countryCode = r0
            java.lang.String r0 = r19.getAppServerUrl()
            r1.appServerUrl = r0
            int r0 = r19.getRiskDetected()
            r1.riskDetected = r0
            java.util.Map<java.lang.String, android.util.Pair<java.lang.String, java.lang.Long>> r0 = r1.appServerMap
            java.util.Map r2 = r19.getAppServerMap()
            java.lang.String r3 = "account.appServerMap"
            kotlin.jvm.internal.f0.o(r2, r3)
            r0.putAll(r2)
            java.lang.String r0 = r19.getCloudUserName()
            boolean r0 = xd.b.i(r0)
            java.lang.String r2 = "this as java.lang.String).getBytes(charset)"
            r3 = 0
            if (r0 != 0) goto L_0x00b1
            java.lang.String r0 = r19.getCloudUserName()     // Catch:{ Exception -> 0x00ab }
            java.lang.String r4 = "account.cloudUserName"
            kotlin.jvm.internal.f0.o(r0, r4)     // Catch:{ Exception -> 0x00ab }
            java.nio.charset.Charset r4 = kotlin.text.d.f92868b     // Catch:{ Exception -> 0x00ab }
            byte[] r0 = r0.getBytes(r4)     // Catch:{ Exception -> 0x00ab }
            kotlin.jvm.internal.f0.o(r0, r2)     // Catch:{ Exception -> 0x00ab }
            r4 = r20
            byte[] r0 = r4.f(r0)     // Catch:{ Exception -> 0x00ad }
            java.lang.String r0 = xd.a.z(r0)     // Catch:{ Exception -> 0x00ad }
            goto L_0x00ae
        L_0x00ab:
            r4 = r20
        L_0x00ad:
            r0 = r3
        L_0x00ae:
            r1.cloudUserName = r0
            goto L_0x00b3
        L_0x00b1:
            r4 = r20
        L_0x00b3:
            java.lang.String r0 = r19.getPassword()
            boolean r0 = xd.b.i(r0)
            if (r0 != 0) goto L_0x00db
            java.lang.String r0 = r19.getPassword()     // Catch:{ Exception -> 0x00d8 }
            java.lang.String r5 = "account.password"
            kotlin.jvm.internal.f0.o(r0, r5)     // Catch:{ Exception -> 0x00d8 }
            java.nio.charset.Charset r5 = kotlin.text.d.f92868b     // Catch:{ Exception -> 0x00d8 }
            byte[] r0 = r0.getBytes(r5)     // Catch:{ Exception -> 0x00d8 }
            kotlin.jvm.internal.f0.o(r0, r2)     // Catch:{ Exception -> 0x00d8 }
            byte[] r0 = r4.f(r0)     // Catch:{ Exception -> 0x00d8 }
            java.lang.String r0 = xd.a.z(r0)     // Catch:{ Exception -> 0x00d8 }
            goto L_0x00d9
        L_0x00d8:
            r0 = r3
        L_0x00d9:
            r1.cloudPassword = r0
        L_0x00db:
            java.lang.String r0 = r19.getToken()
            boolean r0 = xd.b.i(r0)
            if (r0 != 0) goto L_0x0103
            java.lang.String r0 = r19.getToken()     // Catch:{ Exception -> 0x0100 }
            java.lang.String r5 = "account.token"
            kotlin.jvm.internal.f0.o(r0, r5)     // Catch:{ Exception -> 0x0100 }
            java.nio.charset.Charset r5 = kotlin.text.d.f92868b     // Catch:{ Exception -> 0x0100 }
            byte[] r0 = r0.getBytes(r5)     // Catch:{ Exception -> 0x0100 }
            kotlin.jvm.internal.f0.o(r0, r2)     // Catch:{ Exception -> 0x0100 }
            byte[] r0 = r4.f(r0)     // Catch:{ Exception -> 0x0100 }
            java.lang.String r0 = xd.a.z(r0)     // Catch:{ Exception -> 0x0100 }
            goto L_0x0101
        L_0x0100:
            r0 = r3
        L_0x0101:
            r1.token = r0
        L_0x0103:
            java.lang.String r0 = r19.getRefreshToken()
            boolean r0 = xd.b.i(r0)
            if (r0 != 0) goto L_0x0129
            java.lang.String r0 = r19.getRefreshToken()     // Catch:{ Exception -> 0x0127 }
            java.lang.String r5 = "account.refreshToken"
            kotlin.jvm.internal.f0.o(r0, r5)     // Catch:{ Exception -> 0x0127 }
            java.nio.charset.Charset r5 = kotlin.text.d.f92868b     // Catch:{ Exception -> 0x0127 }
            byte[] r0 = r0.getBytes(r5)     // Catch:{ Exception -> 0x0127 }
            kotlin.jvm.internal.f0.o(r0, r2)     // Catch:{ Exception -> 0x0127 }
            byte[] r0 = r4.f(r0)     // Catch:{ Exception -> 0x0127 }
            java.lang.String r3 = xd.a.z(r0)     // Catch:{ Exception -> 0x0127 }
        L_0x0127:
            r1.refreshToken = r3
        L_0x0129:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.model.account.AccountCacheInfo.<init>(com.tplink.cloud.context.TCAccountBean, com.tplink.libtputility.security.a):void");
    }

    public AccountCacheInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, int i10, @Nullable String str10, @Nullable String str11, @Nullable String str12, int i11, @NotNull Map<String, Pair<String, Long>> map) {
        Map<String, Pair<String, Long>> map2 = map;
        f0.p(map2, "appServerMap");
        this.email = str;
        this.username = str2;
        this.phone = str3;
        this.nickname = str4;
        this.cloudPassword = str5;
        this.cloudUserName = str6;
        this.refreshToken = str7;
        this.token = str8;
        this.regTime = str9;
        this.status = i10;
        this.accountId = str10;
        this.countryCode = str11;
        this.appServerUrl = str12;
        this.riskDetected = i11;
        this.appServerMap = map2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AccountCacheInfo(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, int r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, int r30, java.util.Map r31, int r32, kotlin.jvm.internal.u r33) {
        /*
            r16 = this;
            r0 = r32
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r17
        L_0x000b:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r18
        L_0x0013:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            r4 = r2
            goto L_0x001b
        L_0x0019:
            r4 = r19
        L_0x001b:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0021
            r5 = r2
            goto L_0x0023
        L_0x0021:
            r5 = r20
        L_0x0023:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            r6 = r2
            goto L_0x002b
        L_0x0029:
            r6 = r21
        L_0x002b:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0031
            r7 = r2
            goto L_0x0033
        L_0x0031:
            r7 = r22
        L_0x0033:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0039
            r8 = r2
            goto L_0x003b
        L_0x0039:
            r8 = r23
        L_0x003b:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0041
            r9 = r2
            goto L_0x0043
        L_0x0041:
            r9 = r24
        L_0x0043:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0049
            r10 = r2
            goto L_0x004b
        L_0x0049:
            r10 = r25
        L_0x004b:
            r11 = r0 & 512(0x200, float:7.175E-43)
            r12 = 0
            if (r11 == 0) goto L_0x0052
            r11 = r12
            goto L_0x0054
        L_0x0052:
            r11 = r26
        L_0x0054:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x005a
            r13 = r2
            goto L_0x005c
        L_0x005a:
            r13 = r27
        L_0x005c:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0062
            r14 = r2
            goto L_0x0064
        L_0x0062:
            r14 = r28
        L_0x0064:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x0069
            goto L_0x006b
        L_0x0069:
            r2 = r29
        L_0x006b:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            goto L_0x0072
        L_0x0070:
            r12 = r30
        L_0x0072:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x007c
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            goto L_0x007e
        L_0x007c:
            r0 = r31
        L_0x007e:
            r17 = r16
            r18 = r1
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r13
            r29 = r14
            r30 = r2
            r31 = r12
            r32 = r0
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.model.account.AccountCacheInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, java.util.Map, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ AccountCacheInfo copy$default(AccountCacheInfo accountCacheInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, String str10, String str11, String str12, int i11, Map map, int i12, Object obj) {
        AccountCacheInfo accountCacheInfo2 = accountCacheInfo;
        int i13 = i12;
        return accountCacheInfo.copy((i13 & 1) != 0 ? accountCacheInfo2.email : str, (i13 & 2) != 0 ? accountCacheInfo2.username : str2, (i13 & 4) != 0 ? accountCacheInfo2.phone : str3, (i13 & 8) != 0 ? accountCacheInfo2.nickname : str4, (i13 & 16) != 0 ? accountCacheInfo2.cloudPassword : str5, (i13 & 32) != 0 ? accountCacheInfo2.cloudUserName : str6, (i13 & 64) != 0 ? accountCacheInfo2.refreshToken : str7, (i13 & 128) != 0 ? accountCacheInfo2.token : str8, (i13 & 256) != 0 ? accountCacheInfo2.regTime : str9, (i13 & 512) != 0 ? accountCacheInfo2.status : i10, (i13 & 1024) != 0 ? accountCacheInfo2.accountId : str10, (i13 & 2048) != 0 ? accountCacheInfo2.countryCode : str11, (i13 & 4096) != 0 ? accountCacheInfo2.appServerUrl : str12, (i13 & 8192) != 0 ? accountCacheInfo2.riskDetected : i11, (i13 & 16384) != 0 ? accountCacheInfo2.appServerMap : map);
    }

    @Nullable
    public final String component1() {
        return this.email;
    }

    public final int component10() {
        return this.status;
    }

    @Nullable
    public final String component11() {
        return this.accountId;
    }

    @Nullable
    public final String component12() {
        return this.countryCode;
    }

    @Nullable
    public final String component13() {
        return this.appServerUrl;
    }

    public final int component14() {
        return this.riskDetected;
    }

    @NotNull
    public final Map<String, Pair<String, Long>> component15() {
        return this.appServerMap;
    }

    @Nullable
    public final String component2() {
        return this.username;
    }

    @Nullable
    public final String component3() {
        return this.phone;
    }

    @Nullable
    public final String component4() {
        return this.nickname;
    }

    @Nullable
    public final String component5() {
        return this.cloudPassword;
    }

    @Nullable
    public final String component6() {
        return this.cloudUserName;
    }

    @Nullable
    public final String component7() {
        return this.refreshToken;
    }

    @Nullable
    public final String component8() {
        return this.token;
    }

    @Nullable
    public final String component9() {
        return this.regTime;
    }

    @NotNull
    public final AccountCacheInfo copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, int i10, @Nullable String str10, @Nullable String str11, @Nullable String str12, int i11, @NotNull Map<String, Pair<String, Long>> map) {
        f0.p(map, "appServerMap");
        return new AccountCacheInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, i10, str10, str11, str12, i11, map);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountCacheInfo)) {
            return false;
        }
        AccountCacheInfo accountCacheInfo = (AccountCacheInfo) obj;
        return f0.g(this.email, accountCacheInfo.email) && f0.g(this.username, accountCacheInfo.username) && f0.g(this.phone, accountCacheInfo.phone) && f0.g(this.nickname, accountCacheInfo.nickname) && f0.g(this.cloudPassword, accountCacheInfo.cloudPassword) && f0.g(this.cloudUserName, accountCacheInfo.cloudUserName) && f0.g(this.refreshToken, accountCacheInfo.refreshToken) && f0.g(this.token, accountCacheInfo.token) && f0.g(this.regTime, accountCacheInfo.regTime) && this.status == accountCacheInfo.status && f0.g(this.accountId, accountCacheInfo.accountId) && f0.g(this.countryCode, accountCacheInfo.countryCode) && f0.g(this.appServerUrl, accountCacheInfo.appServerUrl) && this.riskDetected == accountCacheInfo.riskDetected && f0.g(this.appServerMap, accountCacheInfo.appServerMap);
    }

    @Nullable
    public final String getAccountId() {
        return this.accountId;
    }

    @NotNull
    public final Map<String, Pair<String, Long>> getAppServerMap() {
        return this.appServerMap;
    }

    @Nullable
    public final String getAppServerUrl() {
        return this.appServerUrl;
    }

    @Nullable
    public final String getCloudPassword() {
        return this.cloudPassword;
    }

    @Nullable
    public final String getCloudUserName() {
        return this.cloudUserName;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @Nullable
    public final String getRegTime() {
        return this.regTime;
    }

    public final int getRiskDetected() {
        return this.riskDetected;
    }

    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    @Nullable
    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.email;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.username;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.phone;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nickname;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cloudPassword;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cloudUserName;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.refreshToken;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.token;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.regTime;
        int hashCode9 = (((hashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31) + Integer.hashCode(this.status)) * 31;
        String str10 = this.accountId;
        int hashCode10 = (hashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.countryCode;
        int hashCode11 = (hashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.appServerUrl;
        if (str12 != null) {
            i10 = str12.hashCode();
        }
        return ((((hashCode11 + i10) * 31) + Integer.hashCode(this.riskDetected)) * 31) + this.appServerMap.hashCode();
    }

    public final void setAccountId(@Nullable String str) {
        this.accountId = str;
    }

    public final void setAppServerUrl(@Nullable String str) {
        this.appServerUrl = str;
    }

    public final void setCloudPassword(@Nullable String str) {
        this.cloudPassword = str;
    }

    public final void setCloudUserName(@Nullable String str) {
        this.cloudUserName = str;
    }

    public final void setCountryCode(@Nullable String str) {
        this.countryCode = str;
    }

    public final void setEmail(@Nullable String str) {
        this.email = str;
    }

    public final void setNickname(@Nullable String str) {
        this.nickname = str;
    }

    public final void setPhone(@Nullable String str) {
        this.phone = str;
    }

    public final void setRefreshToken(@Nullable String str) {
        this.refreshToken = str;
    }

    public final void setRegTime(@Nullable String str) {
        this.regTime = str;
    }

    public final void setRiskDetected(int i10) {
        this.riskDetected = i10;
    }

    public final void setStatus(int i10) {
        this.status = i10;
    }

    public final void setToken(@Nullable String str) {
        this.token = str;
    }

    public final void setUsername(@Nullable String str) {
        this.username = str;
    }

    @Nullable
    public final TCAccountBean toAccountBean(@NotNull a aVar) {
        f0.p(aVar, "deprecatedEncrypter");
        TCAccountBean tCAccountBean = new TCAccountBean();
        tCAccountBean.setEmail(this.email);
        tCAccountBean.setUserName(this.username);
        tCAccountBean.setPhone(this.phone);
        tCAccountBean.setNickName(this.nickname);
        tCAccountBean.setRegTime(this.regTime);
        tCAccountBean.setAccountId(this.accountId);
        tCAccountBean.setCountryCode(this.countryCode);
        tCAccountBean.setAccountStatus(EnumAccountStatus.getStatusByInt(this.status));
        tCAccountBean.setAppServerUrl(this.appServerUrl);
        tCAccountBean.setRiskDetected(this.riskDetected);
        tCAccountBean.setAppServerMap(this.appServerMap);
        try {
            if (!b.i(this.cloudUserName)) {
                byte[] c10 = aVar.c(xd.a.v(this.cloudUserName));
                f0.o(c10, "deprecatedEncrypter.decr…ByteArray(cloudUserName))");
                tCAccountBean.setCloudUserName(new String(c10, d.f92868b));
            }
            if (!b.i(this.cloudPassword)) {
                byte[] c11 = aVar.c(xd.a.v(this.cloudPassword));
                f0.o(c11, "deprecatedEncrypter.decr…ByteArray(cloudPassword))");
                tCAccountBean.setPassword(new String(c11, d.f92868b));
            }
            if (!b.i(this.token)) {
                byte[] c12 = aVar.c(xd.a.v(this.token));
                f0.o(c12, "deprecatedEncrypter.decr…StringToByteArray(token))");
                tCAccountBean.setToken(new String(c12, d.f92868b));
            }
            if (b.i(this.refreshToken)) {
                return tCAccountBean;
            }
            byte[] c13 = aVar.c(xd.a.v(this.refreshToken));
            f0.o(c13, "deprecatedEncrypter.decr…oByteArray(refreshToken))");
            tCAccountBean.setRefreshToken(new String(c13, d.f92868b));
            return tCAccountBean;
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public String toString() {
        return "AccountCacheInfo(email=" + this.email + ", username=" + this.username + ", phone=" + this.phone + ", nickname=" + this.nickname + ", cloudPassword=" + this.cloudPassword + ", cloudUserName=" + this.cloudUserName + ", refreshToken=" + this.refreshToken + ", token=" + this.token + ", regTime=" + this.regTime + ", status=" + this.status + ", accountId=" + this.accountId + ", countryCode=" + this.countryCode + ", appServerUrl=" + this.appServerUrl + ", riskDetected=" + this.riskDetected + ", appServerMap=" + this.appServerMap + ')';
    }
}
