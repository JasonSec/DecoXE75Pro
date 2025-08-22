package com.tplink.apps.network.cloud.basic.repo.account;

import androidx.lifecycle.LiveData;
import com.tplink.apps.network.cloud.basic.model.account.MFAInfoBean;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfoResult;
import com.tplink.cloud.bean.mfa.result.CheckOldMFAEmailResult;
import com.tplink.cloud.bean.mfa.result.MfaResult;
import com.tplink.cloud.bean.mfa.result.TerminalInfoListByPageResult;
import com.tplink.cloud.bean.webservice.result.MultiVersionConfigResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH&J\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0005H&J6\u0010\u0015\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\tH&J.\u0010\u0017\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\tH&J\u001c\u0010\u0018\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH&J\u001c\u0010\u0019\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH&J\u001c\u0010\u001a\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH&J\u001c\u0010\u001b\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH&J\u001c\u0010\u001c\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH&J2\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\f0\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\tH&J\u001c\u0010!\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010\tH&J&\u0010\"\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\tH&J.\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\f0\u00052\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010\tH&J(\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\f0\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH&J,\u0010+\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010H&JG\u00102\u001a\b\u0012\u0004\u0012\u0002010\u00052\b\u0010,\u001a\u0004\u0018\u00010\t2\b\u0010-\u001a\u0004\u0018\u00010\t2\b\u0010.\u001a\u0004\u0018\u00010\t2\b\u0010/\u001a\u0004\u0018\u00010\u00112\b\u00100\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\u00020\u00142\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010H&J\u0018\u00105\u001a\u00020\u00142\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010H&¨\u00066À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/account/e1;", "", "Landroidx/lifecycle/LiveData;", "", "Q1", "Lio/reactivex/z;", "Lcom/tplink/apps/network/cloud/basic/model/account/MFAInfoBean;", "N1", "r", "", "cloudUserName", "y", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/mfa/result/MfaResult;", "H", "cloudPassword", "", "", "enabledMFATypes", "code", "Lio/reactivex/a;", "B", "mfaType", "B0", "N0", "v", "y1", "r1", "w", "Lcom/tplink/cloud/bean/mfa/result/CheckOldMFAEmailResult;", "S", "newMFAEmail", "mfaEmailChangeId", "U0", "g0", "index", "limit", "queryType", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfoListByPageResult;", "h0", "Lcom/tplink/cloud/bean/mfa/result/CandidateTerminalInfoResult;", "X0", "terminalList", "J", "appType", "grayFieldType", "grayFieldValue", "configVersion", "configFileName", "Lcom/tplink/cloud/bean/webservice/result/MultiVersionConfigResult;", "F1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lio/reactivex/z;", "W0", "J0", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface e1 {
    @NotNull
    a B(@Nullable String str, @Nullable String str2, @Nullable List<Integer> list, @Nullable String str3);

    @NotNull
    a B0(@Nullable String str, @Nullable String str2, int i10, @Nullable String str3);

    @NotNull
    z<MultiVersionConfigResult> F1(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4);

    @NotNull
    z<CloudResult<MfaResult>> H();

    @NotNull
    a J(@Nullable String str, @Nullable String str2, @Nullable List<String> list);

    @NotNull
    a J0(@Nullable List<String> list);

    @NotNull
    a N0(@Nullable String str, @Nullable String str2);

    @NotNull
    z<MFAInfoBean> N1();

    @NotNull
    LiveData<Boolean> Q1();

    @NotNull
    z<CloudResult<CheckOldMFAEmailResult>> S(@Nullable String str, @Nullable String str2, @Nullable String str3);

    @NotNull
    a U0(@Nullable String str, @Nullable String str2);

    @NotNull
    a W0(@Nullable List<String> list);

    @NotNull
    z<CloudResult<CandidateTerminalInfoResult>> X0(@Nullable String str, @Nullable String str2);

    @NotNull
    a g0(@Nullable String str, @Nullable String str2, @Nullable String str3);

    @NotNull
    z<CloudResult<TerminalInfoListByPageResult>> h0(int i10, int i11, @Nullable String str);

    @NotNull
    z<Boolean> r();

    @NotNull
    a r1(@Nullable String str, @Nullable String str2);

    @NotNull
    a v(@Nullable String str, @Nullable String str2);

    @NotNull
    a w(@Nullable String str, @Nullable String str2);

    @NotNull
    z<Boolean> y(@Nullable String str);

    @NotNull
    a y1(@Nullable String str, @Nullable String str2);
}
