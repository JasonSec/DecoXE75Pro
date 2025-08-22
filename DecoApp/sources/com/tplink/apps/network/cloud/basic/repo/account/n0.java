package com.tplink.apps.network.cloud.basic.repo.account;

import androidx.lifecycle.LiveData;
import com.tplink.cloud.bean.account.result.AccountStatusAndUrlResult;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.cloud.bean.account.result.CloudUserResult;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.webservice.result.AccountAvatarResult;
import com.tplink.cloud.context.TCAccountBean;
import io.reactivex.a;
import io.reactivex.j;
import io.reactivex.z;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.s;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0002H&J\b\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tH&J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H&J\b\u0010\u0012\u001a\u00020\u000eH&J\"\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&J>\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u0002H&J\u001c\u0010\u001e\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000bH&J\"\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH&J&\u0010#\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u000bH&J\"\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010%\u001a\u0004\u0018\u00010$H&J\b\u0010'\u001a\u00020\u001cH&J\u0018\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH&J&\u0010,\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\b\u0010*\u001a\u0004\u0018\u00010\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010-\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000bH&J\b\u0010.\u001a\u00020\u000eH&J\u0012\u0010/\u001a\u00020\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&J(\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00142\u0006\u00100\u001a\u00020\u000b2\u0006\u00102\u001a\u0002012\b\u00104\u001a\u0004\u0018\u000103H&J\"\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00142\b\u00107\u001a\u0004\u0018\u00010\u00072\b\u00104\u001a\u0004\u0018\u000103H&J\u000e\u00109\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H&J\u0010\u0010:\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H&JZ\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C0B2\b\u0010;\u001a\u0004\u0018\u00010\u000b2\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010<2\u0006\u0010>\u001a\u00020\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u000b2\b\u0010@\u001a\u0004\u0018\u00010\u000b2\b\u0010A\u001a\u0004\u0018\u00010\u000bH&J\"\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&JC\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u00142\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\b\u0010H\u001a\u0004\u0018\u00010\u000b2\b\u0010I\u001a\u0004\u0018\u00010\u00152\b\u0010J\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\bL\u0010MJ\u0018\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH&J\u001e\u0010O\u001a\b\u0012\u0004\u0012\u00020K0\u00142\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH&¨\u0006PÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/account/n0;", "", "", "q", "d1", "M0", "t1", "Lcom/tplink/cloud/context/TCAccountBean;", "i1", "Landroidx/lifecycle/LiveData;", "L", "", "f1", "countryCode", "Lkotlin/d1;", "O1", "accountInfo", "i0", "D0", "cloudUserName", "Lio/reactivex/z;", "", "K", "email", "cloudPassword", "nickname", "locale", "enableSubscription", "Lio/reactivex/a;", "D1", "s", "cloudUsername", "Lcom/tplink/cloud/bean/account/result/CheckPasswordV2Result;", "b1", "regionCode", "T1", "Lba/a;", "mfaMetadata", "n1", "L1", "Lcom/tplink/cloud/bean/account/result/CloudUserResult;", "R0", "oldPassword", "newPassword", "Q0", "j0", "P", "G", "bufType", "", "avatarBuf", "Ljava/io/File;", "cacheDir", "Lcom/tplink/cloud/bean/webservice/result/AccountAvatarResult;", "v0", "accountBean", "V0", "d0", "e0", "fileUrl", "", "fileDownloadHeader", "fileCachePath", "referer", "etag", "lastModify", "Lio/reactivex/j;", "Lretrofit2/s;", "Lokhttp3/e0;", "j", "Lcom/tplink/cloud/bean/account/result/AccountStatusAndUrlResult;", "c", "mfaProcessId", "mfaType", "code", "Lcom/tplink/cloud/bean/account/result/LoginV2Result;", "a1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lio/reactivex/z;", "A0", "z", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface n0 {
    @NotNull
    z<Boolean> A0(@Nullable String str);

    void D0();

    @NotNull
    a D1(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z10);

    @NotNull
    a G(@Nullable String str);

    @NotNull
    z<Integer> K(@Nullable String str, @Nullable String str2);

    @NotNull
    LiveData<TCAccountBean> L();

    @NotNull
    a L1();

    boolean M0();

    void O1(@Nullable String str);

    void P();

    @NotNull
    a Q0(@Nullable String str, @Nullable String str2, @Nullable String str3);

    @NotNull
    z<CloudUserResult> R0(@Nullable String str);

    @NotNull
    a T1(@Nullable String str, @Nullable String str2, @Nullable String str3);

    @NotNull
    z<String> V0(@Nullable TCAccountBean tCAccountBean, @Nullable File file);

    @NotNull
    z<LoginV2Result> a1(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4);

    @NotNull
    z<CheckPasswordV2Result> b1(@Nullable String str, @Nullable String str2);

    @NotNull
    z<AccountStatusAndUrlResult> c(@Nullable String str, @Nullable String str2);

    @NotNull
    z<Boolean> d0();

    boolean d1();

    @NotNull
    a e0(boolean z10);

    @Nullable
    String f1();

    void i0(@NotNull TCAccountBean tCAccountBean);

    @NotNull
    TCAccountBean i1();

    @NotNull
    j<s<e0>> j(@Nullable String str, @Nullable Map<String, String> map, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5);

    @NotNull
    a j0(@Nullable String str);

    @NotNull
    z<Boolean> n1(@Nullable TCAccountBean tCAccountBean, @Nullable ba.a aVar);

    boolean q();

    @NotNull
    a s(@Nullable String str, @Nullable String str2);

    boolean t1();

    @NotNull
    z<AccountAvatarResult> v0(@NotNull String str, @NotNull byte[] bArr, @Nullable File file);

    @NotNull
    z<LoginV2Result> z(@NotNull String str, @NotNull String str2);
}
