package com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import androidx.annotation.DrawableRes;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import com.tplink.base.module.w;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.ui.monitor.model.Detail;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.b;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.c;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.d;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.e;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.f;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import up.a;

@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001fB\u0017\u0012\u0006\u0010a\u001a\u00020+\u0012\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bd\u0010eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bH\u0002J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0002J\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u001c\u0010\u001a\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00180\u0015J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0015J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0015J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0015J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0015J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0015J\u001c\u0010'\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00020%j\b\u0012\u0004\u0012\u00020\u0002`&0\u0015J\u0014\u0010*\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010(0(0\u0015R\u0014\u0010\u0013\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00105R$\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u00020%j\b\u0012\u0004\u0012\u00020\u0002`&8\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107R*\u00108\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00020%j\b\u0012\u0004\u0012\u00020\u0002`&0\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u00109R\"\u0010;\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010(0(0\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u00109R\u001b\u0010A\u001a\u00020<8BX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0002¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0002¢\u0006\f\n\u0004\bH\u0010>\u001a\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020L8BX\u0002¢\u0006\f\n\u0004\bM\u0010>\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8BX\u0002¢\u0006\f\n\u0004\bR\u0010>\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0002¢\u0006\f\n\u0004\bW\u0010>\u001a\u0004\bX\u0010YR\"\u0010[\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`¨\u0006g"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineHistoryViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "result", "Lkotlin/d1;", "handleHistoryTestInfo", "", "content", "", "drawable", "Landroid/text/SpannableString;", "getExamResultContentSpan", "getExamHistory", "getHistoryList", "clearHistory", "item", "deleteOneHistory", "getItemIndex", "Landroid/content/Context;", "context", "updateLocationPermissionGranted", "Landroidx/lifecycle/f0;", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineHistoryViewModel$HistoryWifiTestInfo;", "getHistoryWifiTestInfo", "Lkotlin/Pair;", "Landroid/graphics/drawable/Drawable;", "getSignalHistoryViewData", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d$a;", "getSafeHistoryViewData", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f$b;", "getSpeedHistoryViewData", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/c$a;", "getPingHistoryViewData", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl$a;", "getInterferenceHistoryViewData", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b$a;", "getInfoHistoryViewData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getHistoryListLiveData", "", "kotlin.jvm.PlatformType", "getLocationPermissionGranted", "Landroid/app/Application;", "Landroid/app/Application;", "Lcom/tplink/base/module/w;", "wirelessModule", "Lcom/tplink/base/module/w;", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "wifiRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "cloudRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "originalHistoryList", "Ljava/util/ArrayList;", "historyList", "Landroidx/lifecycle/f0;", "historyWifiTestInfo", "locationPermission", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/e;", "signalTestControl$delegate", "Lkotlin/p;", "getSignalTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/e;", "signalTestControl", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d;", "safeTestControl$delegate", "getSafeTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d;", "safeTestControl", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f;", "speedTestControl$delegate", "getSpeedTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f;", "speedTestControl", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/c;", "pingTestControl$delegate", "getPingTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/c;", "pingTestControl", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl;", "interferenceTestControl$delegate", "getInterferenceTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl;", "interferenceTestControl", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b;", "infoTestControl$delegate", "getInfoTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b;", "infoTestControl", "currentIndex", "I", "getCurrentIndex", "()I", "setCurrentIndex", "(I)V", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "HistoryWifiTestInfo", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WirelessExamineHistoryViewModel extends BaseViewModel {
    /* access modifiers changed from: private */
    @NotNull
    public final CloudRepository cloudRepository = ((CloudRepository) getKoin().y().t(n0.d(CloudRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final Application context;
    private int currentIndex = -1;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<ArrayList<ExamineResult>> historyList = new f0<>();
    @NotNull
    private final f0<HistoryWifiTestInfo> historyWifiTestInfo = new f0<>();
    @NotNull
    private final p infoTestControl$delegate = r.a(new WirelessExamineHistoryViewModel$infoTestControl$2(this));
    @NotNull
    private final p interferenceTestControl$delegate = r.a(new WirelessExamineHistoryViewModel$interferenceTestControl$2(this));
    @NotNull
    private final f0<Boolean> locationPermission = new f0<>(Boolean.FALSE);
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<ExamineResult> originalHistoryList = new ArrayList<>();
    @NotNull
    private final p pingTestControl$delegate = r.a(new WirelessExamineHistoryViewModel$pingTestControl$2(this));
    @NotNull
    private final p safeTestControl$delegate = r.a(new WirelessExamineHistoryViewModel$safeTestControl$2(this));
    @NotNull
    private final p signalTestControl$delegate = r.a(new WirelessExamineHistoryViewModel$signalTestControl$2(this));
    @NotNull
    private final p speedTestControl$delegate = r.a(new WirelessExamineHistoryViewModel$speedTestControl$2(this));
    /* access modifiers changed from: private */
    @NotNull
    public final WifiRepository wifiRepository = ((WifiRepository) getKoin().y().t(n0.d(WifiRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final w wirelessModule;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineHistoryViewModel$HistoryWifiTestInfo;", "", "ssid", "", "rating", "", "gradeTip", "Landroid/text/SpannableString;", "examineTime", "(Ljava/lang/String;ILandroid/text/SpannableString;Ljava/lang/String;)V", "getExamineTime", "()Ljava/lang/String;", "getGradeTip", "()Landroid/text/SpannableString;", "getRating", "()I", "getSsid", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HistoryWifiTestInfo {
        @NotNull
        private final String examineTime;
        @NotNull
        private final SpannableString gradeTip;
        private final int rating;
        @NotNull
        private final String ssid;

        public HistoryWifiTestInfo(@NotNull String str, int i10, @NotNull SpannableString spannableString, @NotNull String str2) {
            kotlin.jvm.internal.f0.p(str, SmartBulb.KEY_SSID);
            kotlin.jvm.internal.f0.p(spannableString, "gradeTip");
            kotlin.jvm.internal.f0.p(str2, "examineTime");
            this.ssid = str;
            this.rating = i10;
            this.gradeTip = spannableString;
            this.examineTime = str2;
        }

        @NotNull
        public final String getExamineTime() {
            return this.examineTime;
        }

        @NotNull
        public final SpannableString getGradeTip() {
            return this.gradeTip;
        }

        public final int getRating() {
            return this.rating;
        }

        @NotNull
        public final String getSsid() {
            return this.ssid;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WirelessExamineHistoryViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        this.context = application;
        this.wirelessModule = new w(application.getBaseContext());
        getHistoryList();
    }

    private final SpannableString getExamResultContentSpan(String str, @DrawableRes int i10) {
        ImageSpan imageSpan = new ImageSpan(this.context, i10);
        SpannableString spannableString = new SpannableString(str + "icon");
        spannableString.setSpan(imageSpan, str.length(), spannableString.length(), 17);
        return spannableString;
    }

    private final b getInfoTestControl() {
        return (b) this.infoTestControl$delegate.getValue();
    }

    private final InterferenceTestControl getInterferenceTestControl() {
        return (InterferenceTestControl) this.interferenceTestControl$delegate.getValue();
    }

    private final c getPingTestControl() {
        return (c) this.pingTestControl$delegate.getValue();
    }

    private final d getSafeTestControl() {
        return (d) this.safeTestControl$delegate.getValue();
    }

    private final e getSignalTestControl() {
        return (e) this.signalTestControl$delegate.getValue();
    }

    private final f getSpeedTestControl() {
        return (f) this.speedTestControl$delegate.getValue();
    }

    private final void handleHistoryTestInfo(ExamineResult examineResult) {
        f0<HistoryWifiTestInfo> f0Var = this.historyWifiTestInfo;
        String ssid = examineResult.getSsid();
        kotlin.jvm.internal.f0.m(ssid);
        WirelessExamineViewModel.Companion companion = WirelessExamineViewModel.Companion;
        f0Var.n(new HistoryWifiTestInfo(ssid, (int) examineResult.getExamineResult(), getExamResultContentSpan(getString(((Number) u0.K(companion.getGradeTipMap(), Float.valueOf(examineResult.getExamineResult()))).intValue()), ((Number) u0.K(companion.getGradeTipDrawableMap(), Float.valueOf(examineResult.getExamineResult()))).intValue()), getDataTimeString(examineResult.getTime())));
        Detail detail = examineResult.getDetail();
        getSignalTestControl().e(detail.getSignalData());
        getSafeTestControl().e(detail.getSafetyData());
        getSpeedTestControl().e(detail.getSpeedData());
        getPingTestControl().e(detail.getPingData());
        getInterferenceTestControl().e(detail.getInterfereData());
        getInfoTestControl().e(detail.getNetworkInfo());
    }

    public final void clearHistory() {
        CoroutineLaunchExtensionKt.l(v0.a(this), new WirelessExamineHistoryViewModel$clearHistory$1(this, (kotlin.coroutines.c<? super WirelessExamineHistoryViewModel$clearHistory$1>) null), WirelessExamineHistoryViewModel$clearHistory$2.INSTANCE);
    }

    public final void deleteOneHistory(@NotNull ExamineResult examineResult) {
        kotlin.jvm.internal.f0.p(examineResult, "item");
        CoroutineLaunchExtensionKt.l(v0.a(this), new WirelessExamineHistoryViewModel$deleteOneHistory$1(this, examineResult, (kotlin.coroutines.c<? super WirelessExamineHistoryViewModel$deleteOneHistory$1>) null), WirelessExamineHistoryViewModel$deleteOneHistory$2.INSTANCE);
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final void getExamHistory() {
        int size = this.originalHistoryList.size();
        int i10 = this.currentIndex;
        ExamineResult examineResult = (size <= i10 || i10 < 0) ? new ExamineResult((Long) null, (String) null, 0.0f, (Detail) null, 0, 31, (u) null) : this.originalHistoryList.get(i10);
        kotlin.jvm.internal.f0.o(examineResult, "if (originalHistoryList.…ExamineResult()\n        }");
        handleHistoryTestInfo(examineResult);
    }

    public final void getHistoryList() {
        CoroutineLaunchExtensionKt.l(v0.a(this), new WirelessExamineHistoryViewModel$getHistoryList$1(this, (kotlin.coroutines.c<? super WirelessExamineHistoryViewModel$getHistoryList$1>) null), WirelessExamineHistoryViewModel$getHistoryList$2.INSTANCE);
    }

    @NotNull
    public final f0<ArrayList<ExamineResult>> getHistoryListLiveData() {
        return this.historyList;
    }

    @NotNull
    public final f0<HistoryWifiTestInfo> getHistoryWifiTestInfo() {
        return this.historyWifiTestInfo;
    }

    @NotNull
    public final f0<b.a> getInfoHistoryViewData() {
        return getInfoTestControl().p();
    }

    @NotNull
    public final f0<InterferenceTestControl.a> getInterferenceHistoryViewData() {
        return getInterferenceTestControl().w();
    }

    public final int getItemIndex(@NotNull ExamineResult examineResult) {
        kotlin.jvm.internal.f0.p(examineResult, "item");
        return this.originalHistoryList.indexOf(examineResult);
    }

    @NotNull
    public final f0<Boolean> getLocationPermissionGranted() {
        return this.locationPermission;
    }

    @NotNull
    public final f0<c.a> getPingHistoryViewData() {
        return getPingTestControl().s();
    }

    @NotNull
    public final f0<d.a> getSafeHistoryViewData() {
        return getSafeTestControl().p();
    }

    @NotNull
    public final f0<Pair<String, Drawable>> getSignalHistoryViewData() {
        return getSignalTestControl().r();
    }

    @NotNull
    public final f0<f.b> getSpeedHistoryViewData() {
        return getSpeedTestControl().F();
    }

    public final void setCurrentIndex(int i10) {
        this.currentIndex = i10;
    }

    public final void updateLocationPermissionGranted(@NotNull Context context2) {
        kotlin.jvm.internal.f0.p(context2, "context");
        this.locationPermission.n(Boolean.valueOf(locationPermissionGranted(context2)));
    }
}
