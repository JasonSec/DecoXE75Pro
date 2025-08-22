package com.tplink.apps.data.parentalcontrols.onthego.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.nbu.bean.kidshield.PairTokenCheckResult;
import com.tplink.nbu.bean.kidshield.ParentApprovalParams;
import com.tplink.nbu.bean.kidshield.ProfileAppManagementBean;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfilePairResult;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import io.reactivex.z;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H&J\u0016\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002H&J\u0010\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002H&J\u0016\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f0\u0002H&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002H&J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u0002H&J\b\u0010\u0013\u001a\u00020\u000fH&J\b\u0010\u0014\u001a\u00020\u000fH&J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\u000fH&J\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\b\u0010\u001a\u001a\u00020\u0019H&J\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b2\u0006\u0010\u001e\u001a\u00020\nH&J\u0014\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001bH&J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH&J\u0010\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H&J\u0010\u0010(\u001a\u00020&2\u0006\u0010%\u001a\u00020$H&J \u0010+\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H&J\u0010\u0010,\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\nH&J\u0010\u0010.\u001a\u00020-2\u0006\u0010\"\u001a\u00020\nH&J\u001e\u00100\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u000fH&J\u0018\u00102\u001a\u00020-2\u0006\u0010\"\u001a\u00020\n2\u0006\u00101\u001a\u00020\rH&J\u0018\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\"\u001a\u00020\nH&J\u0010\u00104\u001a\u00020-2\u0006\u0010\"\u001a\u00020\nH&J\u0010\u00105\u001a\u00020&2\u0006\u0010\"\u001a\u00020\nH&J\u0018\u00106\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH&J*\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u00050\u001b2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u0006\u00109\u001a\u000208H&J&\u0010<\u001a\b\u0012\u0004\u0012\u00020:0\u001b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u00109\u001a\u000208H&J.\u0010?\u001a\b\u0012\u0004\u0012\u00020:0\u001b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010=\u001a\u0002082\u0006\u0010>\u001a\u000208H&J.\u0010@\u001a\b\u0012\u0004\u0012\u00020:0\u001b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010=\u001a\u0002082\u0006\u0010>\u001a\u000208H&J\u0010\u0010B\u001a\u00020&2\u0006\u0010%\u001a\u00020AH&J\u0010\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0002H&J\u0010\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0\u0002H&J\u0011\u0010F\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\bF\u0010GJ\u0012\u0010I\u001a\u00020-2\b\u0010H\u001a\u0004\u0018\u00010DH&¨\u0006JÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/onthego/repository/v0;", "", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/nbu/bean/kidshield/ServiceVersionInfo;", "d", "", "Lcom/tplink/apps/data/parentalcontrols/onthego/model/ProfileSummaryBean;", "K", "Lcom/tplink/nbu/bean/kidshield/ProfileDetailBean;", "E", "", "s", "Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/nbu/bean/kidshield/TerminalLocationBean;", "e", "", "H", "", "u", "f", "I", "j", "k", "profileId", "i", "", "D", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/kidshield/ProfilePairResult;", "r", "pairToken", "Lcom/tplink/nbu/bean/kidshield/PairTokenCheckResult;", "C", "m", "terminalId", "B", "Lcom/tplink/nbu/bean/kidshield/ProfileUpdateParams;", "params", "Lio/reactivex/a;", "x", "A", "Lcom/tplink/nbu/bean/kidshield/ProfileAppManagementBean;", "appManagementBean", "w", "F", "Lkotlin/d1;", "g", "isRequestByUser", "L", "terminalLocationBean", "a", "n", "z", "c", "t", "profileIdList", "Ljava/util/Date;", "date", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "l", "q", "startDate", "endDate", "v", "y", "Lcom/tplink/nbu/bean/kidshield/ParentApprovalParams;", "b", "J", "Lcom/tplink/apps/data/parentalcontrols/onthego/model/a;", "o", "p", "()Ljava/lang/Boolean;", "lastCanaryInfoBean", "h", "kidshield_release"}, k = 1, mv = {1, 7, 1})
public interface v0 {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@NotNull v0 v0Var) {
            return v0.super.j();
        }
    }

    @NotNull
    io.reactivex.a A(@NotNull ProfileUpdateParams profileUpdateParams);

    @NotNull
    z<ProfileDetailBean> B(@NotNull String str, @NotNull String str2);

    @NotNull
    z<PairTokenCheckResult> C(@NotNull String str);

    int D();

    @NotNull
    LiveData<ProfileDetailBean> E();

    @NotNull
    io.reactivex.a F(@NotNull String str);

    @NotNull
    LiveData<Boolean> H();

    boolean I();

    @NotNull
    LiveData<Boolean> J();

    @NotNull
    LiveData<List<ProfileSummaryBean>> K();

    @NotNull
    z<TerminalLocationBean> L(@NotNull String str, boolean z10);

    void a(@NotNull String str, @NotNull TerminalLocationBean terminalLocationBean);

    @NotNull
    io.reactivex.a b(@NotNull ParentApprovalParams parentApprovalParams);

    @NotNull
    io.reactivex.a c(@NotNull String str);

    @NotNull
    LiveData<ServiceVersionInfo> d();

    @NotNull
    LiveData<k<TerminalLocationBean>> e();

    boolean f();

    void g(@NotNull String str);

    void h(@Nullable com.tplink.apps.data.parentalcontrols.onthego.model.a aVar);

    @Nullable
    ProfileSummaryBean i(@Nullable String str);

    boolean j() {
        return true;
    }

    boolean k();

    @NotNull
    z<List<ProfileInsights>> l(@NotNull List<String> list, @NotNull Date date);

    @NotNull
    z<List<ProfileSummaryBean>> m();

    @NotNull
    k<TerminalLocationBean> n(@NotNull String str);

    @NotNull
    LiveData<com.tplink.apps.data.parentalcontrols.onthego.model.a> o();

    @Nullable
    Boolean p();

    @NotNull
    z<ProfileInsights> q(@NotNull String str, @NotNull String str2, @NotNull Date date);

    @NotNull
    z<ProfilePairResult> r(@Nullable String str);

    @NotNull
    LiveData<String> s();

    @NotNull
    io.reactivex.a t(@NotNull String str, @NotNull String str2);

    @NotNull
    LiveData<k<Long>> u();

    @NotNull
    z<ProfileInsights> v(@NotNull String str, @NotNull String str2, @NotNull Date date, @NotNull Date date2);

    @NotNull
    io.reactivex.a w(@NotNull String str, @NotNull String str2, @NotNull ProfileAppManagementBean profileAppManagementBean);

    @NotNull
    io.reactivex.a x(@NotNull ProfileUpdateParams profileUpdateParams);

    @NotNull
    z<ProfileInsights> y(@NotNull String str, @NotNull String str2, @NotNull Date date, @NotNull Date date2);

    void z(@NotNull String str);
}
