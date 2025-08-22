package com.tplink.lib.networktoolsbox.ui.monitor.viewModel;

import android.app.Application;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import cb.e;
import com.tplink.base.module.q;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.repository.GuidingRepository;
import com.tplink.lib.networktoolsbox.common.repository.StorageRepository;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.monitor.model.DiagnosisInfo;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ModuleItem;
import com.tplink.lib.networktoolsbox.ui.monitor.model.SettingCardItem;
import com.tplink.lib.networktoolsbox.ui.monitor.model.SettingCardType;
import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardInfo;
import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem;
import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType;
import com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem;
import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import up.a;

@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00012\u00020\u0001:\u0002\u0001B\u001c\u0012\u0007\u0010\u0001\u001a\u00020s\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002J*\u0010\u000e\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000bj\b\u0012\u0004\u0012\u00020\u0007`\fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000bj\b\u0012\u0004\u0012\u00020\u0007`\fH\u0002J\u0018\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000bj\b\u0012\u0004\u0012\u00020\u0007`\fH\u0002J\u0010\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u001a\u001a\u00020\u0002H\u0002J\u0010\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0013\u0010\u001e\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010\"\u001a\u00020\u00022\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020 0\u000bj\b\u0012\u0004\u0012\u00020 `\fH@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0018\u0010%\u001a\u0012\u0012\u0004\u0012\u00020$0\u000bj\b\u0012\u0004\u0012\u00020$`\fH\u0002J\u001b\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&H@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\"\u0010-\u001a\u00020\u00022\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020*J\b\u0010.\u001a\u0004\u0018\u00010\u0007J\u0018\u00101\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u00100\u001a\u00020/J\u000e\u00103\u001a\u00020\u00022\u0006\u00102\u001a\u00020/J\u0006\u00104\u001a\u00020\u0002J\u0006\u00105\u001a\u00020/J\u0006\u00106\u001a\u00020\u0002R\u0014\u00108\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER=\u0010I\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/ H*\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/\u0018\u00010G0G0F8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR-\u0010N\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020M0\u000bj\b\u0012\u0004\u0012\u00020M`\f0F8\u0006¢\u0006\f\n\u0004\bN\u0010J\u001a\u0004\bO\u0010LR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020M0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR%\u0010V\u001a\u0010\u0012\f\u0012\n H*\u0004\u0018\u00010U0U0F8\u0006¢\u0006\f\n\u0004\bV\u0010J\u001a\u0004\bW\u0010LR\u0017\u0010Y\u001a\u00020X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020$0]8\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010RR'\u0010`\u001a\u0012\u0012\u0004\u0012\u00020_0\u000bj\b\u0012\u0004\u0012\u00020_`\f8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR'\u0010d\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u000bj\b\u0012\u0004\u0012\u00020\u0013`\f8\u0006¢\u0006\f\n\u0004\bd\u0010a\u001a\u0004\be\u0010cR'\u0010f\u001a\u0012\u0012\u0004\u0012\u00020$0\u000bj\b\u0012\u0004\u0012\u00020$`\f8\u0006¢\u0006\f\n\u0004\bf\u0010a\u001a\u0004\bg\u0010cR\u0017\u0010h\u001a\u00020/8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bh\u0010jR\u0017\u0010k\u001a\u00020/8\u0006¢\u0006\f\n\u0004\bk\u0010i\u001a\u0004\bk\u0010jR%\u0010\u0006\u001a\u0010\u0012\f\u0012\n H*\u0004\u0018\u00010/0/0F8\u0006¢\u0006\f\n\u0004\b\u0006\u0010J\u001a\u0004\bl\u0010LR$\u0010m\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0014\u0010t\u001a\u00020s8\u0002X\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010v\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010x\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\bx\u0010wR\u0014\u0010y\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\by\u0010wR\u0014\u0010z\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\bz\u0010wR\u0014\u0010{\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010wR\u0014\u0010|\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b|\u0010wR\u0014\u0010}\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b}\u0010wR\u0014\u0010~\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b~\u0010wR$\u0010\u001a\u0012\u0012\u0004\u0012\u00020$0\u000bj\b\u0012\u0004\u0012\u00020$`\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010aR\u0016\u0010\u0001\u001a\u00020\u001b8\u0002XD¢\u0006\u0007\n\u0005\b\u0001\u0010wR \u0010\u0001\u001a\b\u0012\u0004\u0012\u00020/0F8\u0006¢\u0006\u000e\n\u0005\b\u0001\u0010J\u001a\u0005\b\u0001\u0010L\u0002\u0004\n\u0002\b\u0019¨\u0006\u0001"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lkotlin/d1;", "initToolkitList", "initDiscover", "initSettingCard", "showEduCard", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardInfo;", "getRecommendFuncCard", "getRecommendTipsCard", "recommendCard", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "cardsInfo", "handleCardShowCount", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardType;", "getRecommendFuncCardType", "getRecommendTipsCardType", "cardInfo", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardItem;", "getCardItem", "getDefaultFunctionCardsInfo", "getDefaultTipsCardsInfo", "type", "hideFunctionCard", "hideTipsCard", "noDiagnosisHistory", "", "num", "addModules", "getExamineHistory", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "resultList", "handleExamineHistory", "(Ljava/util/ArrayList;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ModuleItem;", "getCurrentModuleList", "", "lastTime", "updateSpeedInfoIfNeed", "(JLkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlin/Function0;", "connectBlock", "disconnectBlock", "checkWifiAvailable", "refreshCard", "", "isClose", "hideCard", "connect", "getWifiNetworkInfo", "updateExamineHistory", "isPPDialogShowed", "setPPDialogShowed", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "repo", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/GuidingRepository;", "guideRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/GuidingRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "storageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "dbRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "cloudRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "Landroidx/lifecycle/f0;", "Lkotlin/Pair;", "kotlin.jvm.PlatformType", "wifiConnectAndIsDiagnosed", "Landroidx/lifecycle/f0;", "getWifiConnectAndIsDiagnosed", "()Landroidx/lifecycle/f0;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/WifiInfoItem;", "wifiInfoList", "getWifiInfoList", "", "blankWifiInfoList", "Ljava/util/List;", "getBlankWifiInfoList", "()Ljava/util/List;", "", "wifiName", "getWifiName", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/DiagnosisInfo;", "diagnosisInfo", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/DiagnosisInfo;", "getDiagnosisInfo", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/DiagnosisInfo;", "", "modulesList", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SettingCardItem;", "settingItemList", "Ljava/util/ArrayList;", "getSettingItemList", "()Ljava/util/ArrayList;", "discoverCardItemList", "getDiscoverCardItemList", "toolkitItemList", "getToolkitItemList", "isNotIndependentApp", "Z", "()Z", "isVPNSupported", "getShowEduCard", "eduCardItem", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardItem;", "getEduCardItem", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardItem;", "setEduCardItem", "(Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardItem;)V", "Landroid/app/Application;", "context", "Landroid/app/Application;", "SPEED_TEST", "I", "CAMERA", "TERMINAL", "PING_TEST", "IP_LOOKUP", "MAC_LOOKUP", "PORT", "INTERFER_TEST", "ORIGEN_MODULE_LIST", "ORIGIN_SHOW_MODULE_NUM", "showCloseBtn", "getShowCloseBtn", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MonitorViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    @NotNull
    public static final String GA_CAMERA = "detectcamera";
    @NotNull
    public static final String GA_INTERFER_TEST = "interference";
    @NotNull
    public static final String GA_IP_LOOK_UP = "publicip";
    @NotNull
    public static final String GA_MAC_LOOKUP = "mac";
    @NotNull
    public static final String GA_PING_TEST = "pingtest";
    @NotNull
    public static final String GA_PORT = "openport";
    @NotNull
    public static final String GA_SPEED_TEST = "speedtest";
    @NotNull
    public static final String GA_TERMINAL = "scandevices";
    public static final int REQ_CODE_DIAGNOSIS = 1000;
    public static final int REQ_CODE_SPEED_TEST = 2000;
    private final int CAMERA;
    private final int INTERFER_TEST;
    private final int IP_LOOKUP;
    private final int MAC_LOOKUP;
    @NotNull
    private final ArrayList<ModuleItem> ORIGEN_MODULE_LIST;
    private final int ORIGIN_SHOW_MODULE_NUM;
    private final int PING_TEST;
    private final int PORT;
    private final int SPEED_TEST;
    private final int TERMINAL;
    @NotNull
    private final List<WifiInfoItem> blankWifiInfoList;
    /* access modifiers changed from: private */
    @NotNull
    public final CloudRepository cloudRepo = ((CloudRepository) getKoin().y().t(n0.d(CloudRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final Application context;
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository dbRepo = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (a) null, (gm.a<tp.a>) null));
    @NotNull
    private final DiagnosisInfo diagnosisInfo;
    @NotNull
    private final ArrayList<TipsCardItem> discoverCardItemList;
    @Nullable
    private TipsCardItem eduCardItem;
    @NotNull
    private final GuidingRepository guideRepo = ((GuidingRepository) getKoin().y().t(n0.d(GuidingRepository.class), (a) null, (gm.a<tp.a>) null));
    private final boolean isNotIndependentApp;
    private final boolean isVPNSupported;
    @NotNull
    private final List<ModuleItem> modulesList;
    /* access modifiers changed from: private */
    @NotNull
    public final WifiRepository repo = ((WifiRepository) getKoin().y().t(n0.d(WifiRepository.class), (a) null, (gm.a<tp.a>) null));
    @NotNull
    private final ArrayList<SettingCardItem> settingItemList;
    @NotNull
    private final f0<Boolean> showCloseBtn;
    @NotNull
    private final f0<Boolean> showEduCard;
    @NotNull
    private final StorageRepository storageRepo = ((StorageRepository) getKoin().y().t(n0.d(StorageRepository.class), (a) null, (gm.a<tp.a>) null));
    @NotNull
    private final ArrayList<ModuleItem> toolkitItemList;
    @NotNull
    private final f0<Pair<Boolean, Boolean>> wifiConnectAndIsDiagnosed;
    @NotNull
    private final f0<ArrayList<WifiInfoItem>> wifiInfoList;
    @NotNull
    private final f0<String> wifiName;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rXT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel$Companion;", "", "()V", "GA_CAMERA", "", "GA_INTERFER_TEST", "GA_IP_LOOK_UP", "GA_MAC_LOOKUP", "GA_PING_TEST", "GA_PORT", "GA_SPEED_TEST", "GA_TERMINAL", "REQ_CODE_DIAGNOSIS", "", "REQ_CODE_SPEED_TEST", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|19) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType[] r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.SPEED_TEST     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.CAMERA_DETECT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.WIFI_EXAM     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.ENCRYPT_WIFI     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.HTTPS     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.VPN     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.AIRDROP     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.VPN_DISCOVER     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.WhenMappings.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MonitorViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        ArrayList<ModuleItem> arrayList;
        Application application2 = application;
        kotlin.jvm.internal.f0.p(application2, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        this.wifiConnectAndIsDiagnosed = new f0<>(new Pair(bool, bool2));
        this.wifiInfoList = new f0<>();
        this.blankWifiInfoList = CollectionsKt__CollectionsKt.M(new WifiInfoItem(c.r.tools_common_wifi_info_ip, "-"), new WifiInfoItem(c.r.tools_common_gateway, "-"), new WifiInfoItem(c.r.tools_common_public_ip, "-"), new WifiInfoItem(c.r.tools_common_dns, "-"), new WifiInfoItem(c.r.tools_common_carrier, "-"), new WifiInfoItem(c.r.tools_ip_lookup_location, "-"));
        this.wifiName = new f0<>(getString(c.r.tools_network_scanner_current_wifi));
        this.diagnosisInfo = new DiagnosisInfo((String) null, 0, (String) null, (String) null, 15, (u) null);
        this.modulesList = new ArrayList();
        this.settingItemList = new ArrayList<>();
        this.discoverCardItemList = new ArrayList<>();
        this.toolkitItemList = new ArrayList<>();
        NetworkToolsBox.a aVar = NetworkToolsBox.Companion;
        this.isNotIndependentApp = !aVar.d();
        this.isVPNSupported = q.n();
        this.showEduCard = new f0<>(bool2);
        this.context = application2;
        int i10 = c.r.tools_landing_module_test_speed;
        this.SPEED_TEST = i10;
        int i11 = c.r.tools_landing_module_detect_camera;
        this.CAMERA = i11;
        int i12 = c.r.tools_landing_module_scan_devices;
        this.TERMINAL = i12;
        int i13 = c.r.tools_landing_module_ping_test;
        this.PING_TEST = i13;
        int i14 = c.r.tools_landing_module_public_ip;
        this.IP_LOOKUP = i14;
        int i15 = c.r.tools_landing_module_mac_lookup;
        this.MAC_LOOKUP = i15;
        int i16 = c.r.tools_landing_module_open_port;
        this.PORT = i16;
        int i17 = c.r.tools_landing_module_channel_analysis;
        this.INTERFER_TEST = i17;
        if (aVar.d()) {
            int i18 = i14;
            arrayList = CollectionsKt__CollectionsKt.s(new ModuleItem(i10, c.h.tools_monitor_speed, GA_SPEED_TEST, false, 8, (u) null), new ModuleItem(i11, c.h.tools_monitor_camera, GA_CAMERA, false, 8, (u) null), new ModuleItem(i12, c.h.tools_monitor_scan_device, GA_TERMINAL, false, 8, (u) null), new ModuleItem(i13, c.h.tools_monitor_ping, GA_PING_TEST, false, 8, (u) null), new ModuleItem(i18, c.h.tools_monitor_ip, GA_IP_LOOK_UP, false, 8, (u) null), new ModuleItem(i15, c.h.tools_mac, "mac", false, 8, (u) null), new ModuleItem(i16, c.h.tools_monitor_open_port, GA_PORT, false, 8, (u) null), new ModuleItem(i17, c.h.tools_monitor_wifi_interference, GA_INTERFER_TEST, false, 8, (u) null));
        } else {
            int i19 = i14;
            arrayList = CollectionsKt__CollectionsKt.s(new ModuleItem(i11, c.h.tools_monitor_camera, GA_CAMERA, false, 8, (u) null), new ModuleItem(i12, c.h.tools_monitor_scan_device, GA_TERMINAL, false, 8, (u) null), new ModuleItem(i13, c.h.tools_monitor_ping, GA_PING_TEST, false, 8, (u) null), new ModuleItem(i19, c.h.tools_monitor_ip, GA_IP_LOOK_UP, false, 8, (u) null), new ModuleItem(i15, c.h.tools_mac, "mac", false, 8, (u) null), new ModuleItem(i16, c.h.tools_monitor_open_port, GA_PORT, false, 8, (u) null), new ModuleItem(i17, c.h.tools_monitor_wifi_interference, GA_INTERFER_TEST, false, 8, (u) null));
        }
        this.ORIGEN_MODULE_LIST = arrayList;
        this.ORIGIN_SHOW_MODULE_NUM = 3;
        f0<Boolean> f0Var = new f0<>();
        this.showCloseBtn = f0Var;
        showEduCard();
        initSettingCard();
        initDiscover();
        initToolkitList();
        f0Var.q(Boolean.valueOf(!aVar.a()));
    }

    private final void addModules(int i10) {
        this.modulesList.clear();
        List<ModuleItem> list = this.modulesList;
        List<ModuleItem> subList = getCurrentModuleList().subList(0, i10);
        kotlin.jvm.internal.f0.o(subList, "getCurrentModuleList().subList(0, num)");
        list.addAll(subList);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem getCardItem(com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardInfo r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x0007
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = r9.getType()
            goto L_0x0008
        L_0x0007:
            r0 = 0
        L_0x0008:
            if (r0 != 0) goto L_0x0018
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem r9 = new com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_unknown
            r5 = 0
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r6 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.VPN
            r1 = r9
            r2 = r4
            r3 = r4
            r1.<init>(r2, r3, r4, r5, r6)
            return r9
        L_0x0018:
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = r9.getType()
            r1 = -1
            if (r0 != 0) goto L_0x0021
            r0 = r1
            goto L_0x0029
        L_0x0021:
            int[] r2 = com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r2[r0]
        L_0x0029:
            switch(r0) {
                case 1: goto L_0x0047;
                case 2: goto L_0x0044;
                case 3: goto L_0x0041;
                case 4: goto L_0x003e;
                case 5: goto L_0x003b;
                case 6: goto L_0x0038;
                case 7: goto L_0x0035;
                case 8: goto L_0x0032;
                default: goto L_0x002c;
            }
        L_0x002c:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L_0x0032:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_vpn_title
            goto L_0x0049
        L_0x0035:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_airdrop_title
            goto L_0x0049
        L_0x0038:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_vpn_guide_title_edu_card
            goto L_0x0049
        L_0x003b:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_https_title
            goto L_0x0049
        L_0x003e:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_wifi_encrypt_title
            goto L_0x0049
        L_0x0041:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_wifi_exam_title
            goto L_0x0049
        L_0x0044:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_camera_detect_title
            goto L_0x0049
        L_0x0047:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_speed_test_title
        L_0x0049:
            r3 = r0
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = r9.getType()
            if (r0 != 0) goto L_0x0052
            r0 = r1
            goto L_0x005a
        L_0x0052:
            int[] r2 = com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r2[r0]
        L_0x005a:
            switch(r0) {
                case 1: goto L_0x0078;
                case 2: goto L_0x0075;
                case 3: goto L_0x0072;
                case 4: goto L_0x006f;
                case 5: goto L_0x006c;
                case 6: goto L_0x0069;
                case 7: goto L_0x0066;
                case 8: goto L_0x0063;
                default: goto L_0x005d;
            }
        L_0x005d:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L_0x0063:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_vpn_content
            goto L_0x007a
        L_0x0066:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_airdrop_content
            goto L_0x007a
        L_0x0069:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_vpn_guide_content_edu_card
            goto L_0x007a
        L_0x006c:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_https_content
            goto L_0x007a
        L_0x006f:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_wifi_encrypt_content
            goto L_0x007a
        L_0x0072:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_wifi_exam_content
            goto L_0x007a
        L_0x0075:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_camera_detect_content
            goto L_0x007a
        L_0x0078:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_speed_test_content
        L_0x007a:
            r4 = r0
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = r9.getType()
            if (r0 != 0) goto L_0x0083
            r0 = r1
            goto L_0x008b
        L_0x0083:
            int[] r2 = com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r2[r0]
        L_0x008b:
            switch(r0) {
                case 1: goto L_0x00b3;
                case 2: goto L_0x00b0;
                case 3: goto L_0x00ad;
                case 4: goto L_0x00aa;
                case 5: goto L_0x00aa;
                case 6: goto L_0x009f;
                case 7: goto L_0x00aa;
                case 8: goto L_0x0094;
                default: goto L_0x008e;
            }
        L_0x008e:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L_0x0094:
            boolean r0 = r8.isNotIndependentApp
            if (r0 != 0) goto L_0x00aa
            boolean r0 = r8.isVPNSupported
            if (r0 == 0) goto L_0x00aa
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_guide_get_vpn
            goto L_0x00b5
        L_0x009f:
            boolean r0 = r8.isNotIndependentApp
            if (r0 != 0) goto L_0x00aa
            boolean r0 = r8.isVPNSupported
            if (r0 == 0) goto L_0x00aa
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_common_learn_more
            goto L_0x00b5
        L_0x00aa:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_common_got_it
            goto L_0x00b5
        L_0x00ad:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_wifi_exam_btn_text
            goto L_0x00b5
        L_0x00b0:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_camera_detect_btn_text
            goto L_0x00b5
        L_0x00b3:
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_card_speed_test_btn_text
        L_0x00b5:
            r5 = r0
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = r9.getType()
            if (r0 != 0) goto L_0x00bd
            goto L_0x00c5
        L_0x00bd:
            int[] r1 = com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r1 = r1[r0]
        L_0x00c5:
            switch(r1) {
                case 1: goto L_0x00e3;
                case 2: goto L_0x00e0;
                case 3: goto L_0x00dd;
                case 4: goto L_0x00da;
                case 5: goto L_0x00d7;
                case 6: goto L_0x00d4;
                case 7: goto L_0x00d1;
                case 8: goto L_0x00ce;
                default: goto L_0x00c8;
            }
        L_0x00c8:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L_0x00ce:
            int r0 = com.tplink.lib.networktoolsbox.c.h.tools_card_icon_vpn
            goto L_0x00e5
        L_0x00d1:
            int r0 = com.tplink.lib.networktoolsbox.c.h.tools_card_icon_airdrop
            goto L_0x00e5
        L_0x00d4:
            int r0 = com.tplink.lib.networktoolsbox.c.h.tools_bitmap_vpn_edu_card
            goto L_0x00e5
        L_0x00d7:
            int r0 = com.tplink.lib.networktoolsbox.c.h.tools_card_icon_https
            goto L_0x00e5
        L_0x00da:
            int r0 = com.tplink.lib.networktoolsbox.c.h.tools_card_icon_public_wifi
            goto L_0x00e5
        L_0x00dd:
            int r0 = com.tplink.lib.networktoolsbox.c.h.tools_card_icon_wifi_diagnosis
            goto L_0x00e5
        L_0x00e0:
            int r0 = com.tplink.lib.networktoolsbox.c.h.tools_card_icon_camera
            goto L_0x00e5
        L_0x00e3:
            int r0 = com.tplink.lib.networktoolsbox.c.h.tools_card_icon_speed_test
        L_0x00e5:
            android.graphics.drawable.Drawable r0 = com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt.C(r8, r0)
            r6 = r0
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem r0 = new com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r7 = r9.getType()
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.getCardItem(com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardInfo):com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem");
    }

    private final ArrayList<ModuleItem> getCurrentModuleList() {
        ArrayList<ModuleItem> moduleList = this.storageRepo.getModuleList();
        return moduleList.isEmpty() ? this.ORIGEN_MODULE_LIST : moduleList;
    }

    private final ArrayList<TipsCardInfo> getDefaultFunctionCardsInfo() {
        ArrayList<TipsCardInfo> arrayList = new ArrayList<>();
        arrayList.add(new TipsCardInfo(TipsCardType.CAMERA_DETECT, 0, false, 6, (u) null));
        if (NetworkToolsBox.Companion.d()) {
            arrayList.add(new TipsCardInfo(TipsCardType.SPEED_TEST, 0, false, 6, (u) null));
        }
        arrayList.add(new TipsCardInfo(TipsCardType.WIFI_EXAM, 0, false, 6, (u) null));
        return arrayList;
    }

    private final ArrayList<TipsCardInfo> getDefaultTipsCardsInfo() {
        ArrayList<TipsCardInfo> arrayList = new ArrayList<>();
        arrayList.add(new TipsCardInfo(TipsCardType.ENCRYPT_WIFI, 0, false, 6, (u) null));
        arrayList.add(new TipsCardInfo(TipsCardType.HTTPS, 0, false, 6, (u) null));
        arrayList.add(new TipsCardInfo(TipsCardType.VPN, 0, false, 6, (u) null));
        arrayList.add(new TipsCardInfo(TipsCardType.AIRDROP, 0, false, 6, (u) null));
        return arrayList;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0077 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getExamineHistory(kotlin.coroutines.c<? super kotlin.d1> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getExamineHistory$1
            if (r0 == 0) goto L_0x0013
            r0 = r13
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getExamineHistory$1 r0 = (com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getExamineHistory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getExamineHistory$1 r0 = new com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getExamineHistory$1
            r0.<init>(r12, r13)
        L_0x0018:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 == r5) goto L_0x0035
            if (r2 != r4) goto L_0x002d
            kotlin.d0.n(r13)
            goto L_0x0078
        L_0x002d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0035:
            java.lang.Object r2 = r0.L$0
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r2 = (com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel) r2
            kotlin.d0.n(r13)
            goto L_0x005d
        L_0x003d:
            kotlin.d0.n(r13)
            kotlinx.coroutines.CoroutineScope r6 = androidx.lifecycle.v0.a(r12)
            r7 = 0
            r8 = 0
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getExamineHistory$examineHistoryReq$1 r9 = new com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getExamineHistory$examineHistoryReq$1
            r9.<init>(r12, r3)
            r10 = 3
            r11 = 0
            kotlinx.coroutines.Deferred r13 = kotlinx.coroutines.BuildersKt__Builders_commonKt.async$default(r6, r7, r8, r9, r10, r11)
            r0.L$0 = r12
            r0.label = r5
            java.lang.Object r13 = r13.await(r0)
            if (r13 != r1) goto L_0x005c
            return r1
        L_0x005c:
            r2 = r12
        L_0x005d:
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r13 = (com.tplink.lib.networktoolsbox.common.model.GeneralResponse) r13
            boolean r5 = r13.isSuccess()
            if (r5 == 0) goto L_0x0078
            java.lang.Object r13 = r13.getResult()
            java.util.ArrayList r13 = (java.util.ArrayList) r13
            if (r13 == 0) goto L_0x0078
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r13 = r2.handleExamineHistory(r13, r0)
            if (r13 != r1) goto L_0x0078
            return r1
        L_0x0078:
            kotlin.d1 r13 = kotlin.d1.f92397a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.getExamineHistory(kotlin.coroutines.c):java.lang.Object");
    }

    private final TipsCardInfo getRecommendFuncCard() {
        TipsCardType tipsCardType;
        ArrayList<TipsCardInfo> functionCardsInfo = this.storageRepo.getFunctionCardsInfo();
        TipsCardInfo tipsCardInfo = null;
        if (functionCardsInfo.isEmpty()) {
            functionCardsInfo = getDefaultFunctionCardsInfo();
            tipsCardType = getRecommendFuncCardType();
        } else {
            tipsCardType = null;
        }
        Iterator<TipsCardInfo> it2 = functionCardsInfo.iterator();
        while (it2.hasNext()) {
            TipsCardInfo next = it2.next();
            if (next.getType() == TipsCardType.SPEED_TEST && !NetworkToolsBox.Companion.d()) {
                next.setHide(true);
            }
        }
        if (tipsCardType == null) {
            Iterator<TipsCardInfo> it3 = functionCardsInfo.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                TipsCardInfo next2 = it3.next();
                if (!next2.getHide()) {
                    tipsCardInfo = next2;
                    break;
                }
            }
        } else {
            Iterator<TipsCardInfo> it4 = functionCardsInfo.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                TipsCardInfo next3 = it4.next();
                if (next3.getType() == tipsCardType) {
                    tipsCardInfo = next3;
                    break;
                }
            }
        }
        handleCardShowCount(tipsCardInfo, functionCardsInfo);
        return tipsCardInfo;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00a0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType getRecommendFuncCardType() {
        /*
            r7 = this;
            com.tplink.lib.networktoolsbox.common.repository.GuidingRepository r0 = r7.guideRepo
            android.app.Application r1 = r7.context
            java.util.ArrayList r0 = r0.getCheckedPlaces(r1)
            com.tplink.lib.networktoolsbox.common.repository.GuidingRepository r1 = r7.guideRepo
            android.app.Application r2 = r7.context
            java.util.ArrayList r1 = r1.getCheckedConcerns(r2)
            java.util.Iterator r2 = r0.iterator()
        L_0x0014:
            boolean r3 = r2.hasNext()
            r4 = 2
            if (r3 == 0) goto L_0x002a
            java.lang.Object r3 = r2.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r3 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r3
            int r3 = r3.getType()
            if (r3 != r4) goto L_0x0014
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.CAMERA_DETECT
            return r0
        L_0x002a:
            java.util.Iterator r2 = r1.iterator()
        L_0x002e:
            boolean r3 = r2.hasNext()
            r5 = 3
            if (r3 == 0) goto L_0x0044
            java.lang.Object r3 = r2.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r3 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r3
            int r3 = r3.getType()
            if (r3 != r5) goto L_0x002e
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.CAMERA_DETECT
            return r0
        L_0x0044:
            java.util.Iterator r2 = r0.iterator()
        L_0x0048:
            boolean r3 = r2.hasNext()
            r6 = 4
            if (r3 == 0) goto L_0x0063
            java.lang.Object r3 = r2.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r3 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r3
            int r3 = r3.getType()
            if (r3 == 0) goto L_0x0060
            if (r3 == r5) goto L_0x0060
            if (r3 == r6) goto L_0x0060
            goto L_0x0048
        L_0x0060:
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.SPEED_TEST
            return r0
        L_0x0063:
            java.util.Iterator r2 = r1.iterator()
        L_0x0067:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x007c
            java.lang.Object r3 = r2.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r3 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r3
            int r3 = r3.getType()
            if (r3 != r4) goto L_0x0067
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.SPEED_TEST
            return r0
        L_0x007c:
            java.util.Iterator r0 = r0.iterator()
        L_0x0080:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0096
            java.lang.Object r2 = r0.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r2 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r2
            int r2 = r2.getType()
            r3 = 5
            if (r2 != r3) goto L_0x0080
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.WIFI_EXAM
            return r0
        L_0x0096:
            java.util.Iterator r0 = r1.iterator()
        L_0x009a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00bc
            java.lang.Object r1 = r0.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r1 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r1
            int r2 = r1.getType()
            if (r2 == 0) goto L_0x00b9
            int r2 = r1.getType()
            r3 = 1
            if (r2 == r3) goto L_0x00b9
            int r1 = r1.getType()
            if (r1 != r6) goto L_0x009a
        L_0x00b9:
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.WIFI_EXAM
            return r0
        L_0x00bc:
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.CAMERA_DETECT
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.getRecommendFuncCardType():com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType");
    }

    private final TipsCardInfo getRecommendTipsCard() {
        TipsCardType tipsCardType;
        ArrayList<TipsCardInfo> tipsCardsInfo = this.storageRepo.getTipsCardsInfo();
        TipsCardInfo tipsCardInfo = null;
        if (tipsCardsInfo.isEmpty()) {
            tipsCardsInfo = getDefaultTipsCardsInfo();
            tipsCardType = getRecommendTipsCardType();
        } else {
            tipsCardType = null;
        }
        if (tipsCardType == null) {
            Iterator<TipsCardInfo> it2 = tipsCardsInfo.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                TipsCardInfo next = it2.next();
                if (!next.getHide()) {
                    tipsCardInfo = next;
                    break;
                }
            }
        } else {
            Iterator<TipsCardInfo> it3 = tipsCardsInfo.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                TipsCardInfo next2 = it3.next();
                if (next2.getType() == tipsCardType) {
                    tipsCardInfo = next2;
                    break;
                }
            }
        }
        handleCardShowCount(tipsCardInfo, tipsCardsInfo);
        return tipsCardInfo;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0068  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType getRecommendTipsCardType() {
        /*
            r5 = this;
            com.tplink.lib.networktoolsbox.common.repository.GuidingRepository r0 = r5.guideRepo
            android.app.Application r1 = r5.context
            java.util.ArrayList r0 = r0.getCheckedPlaces(r1)
            com.tplink.lib.networktoolsbox.common.repository.GuidingRepository r1 = r5.guideRepo
            android.app.Application r2 = r5.context
            java.util.ArrayList r1 = r1.getCheckedConcerns(r2)
            java.util.Iterator r2 = r1.iterator()
        L_0x0014:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x002a
            java.lang.Object r3 = r2.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r3 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r3
            int r3 = r3.getType()
            r4 = 2
            if (r3 != r4) goto L_0x0014
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.ENCRYPT_WIFI
            return r0
        L_0x002a:
            java.util.Iterator r2 = r0.iterator()
        L_0x002e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0044
            java.lang.Object r3 = r2.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r3 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r3
            int r3 = r3.getType()
            r4 = 5
            if (r3 != r4) goto L_0x002e
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.HTTPS
            return r0
        L_0x0044:
            java.util.Iterator r1 = r1.iterator()
        L_0x0048:
            boolean r2 = r1.hasNext()
            r3 = 3
            if (r2 == 0) goto L_0x005e
            java.lang.Object r2 = r1.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r2 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r2
            int r2 = r2.getType()
            if (r2 != r3) goto L_0x0048
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.VPN
            return r0
        L_0x005e:
            java.util.Iterator r0 = r0.iterator()
        L_0x0062:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0084
            java.lang.Object r1 = r0.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r1 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r1
            int r2 = r1.getType()
            if (r2 == 0) goto L_0x0081
            int r2 = r1.getType()
            if (r2 == r3) goto L_0x0081
            int r1 = r1.getType()
            r2 = 4
            if (r1 != r2) goto L_0x0062
        L_0x0081:
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.AIRDROP
            return r0
        L_0x0084:
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.ENCRYPT_WIFI
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.getRecommendTipsCardType():com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType");
    }

    private final void handleCardShowCount(TipsCardInfo tipsCardInfo, ArrayList<TipsCardInfo> arrayList) {
        if (tipsCardInfo != null) {
            if (tipsCardInfo.getShowCount() == 2) {
                arrayList.remove(tipsCardInfo);
                tipsCardInfo.setShowCount(0);
                arrayList.add(tipsCardInfo);
            } else {
                tipsCardInfo.setShowCount(tipsCardInfo.getShowCount() + 1);
            }
            TipsCardType type = tipsCardInfo.getType();
            if (type != null) {
                int i10 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    this.storageRepo.saveFunctionCardsInfo(arrayList);
                } else {
                    this.storageRepo.saveTipsCardsInfo(arrayList);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object handleExamineHistory(java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult> r13, kotlin.coroutines.c<? super kotlin.d1> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$handleExamineHistory$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$handleExamineHistory$1 r0 = (com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$handleExamineHistory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$handleExamineHistory$1 r0 = new com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$handleExamineHistory$1
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r13 = r0.L$0
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r13 = (com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel) r13
            kotlin.d0.n(r14)
            goto L_0x012d
        L_0x002e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0036:
            kotlin.d0.n(r14)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r13 = r13.iterator()
        L_0x0047:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto L_0x0068
            java.lang.Object r4 = r13.next()
            r5 = r4
            com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult r5 = (com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult) r5
            java.lang.String r5 = r5.getSsid()
            androidx.lifecycle.f0<java.lang.String> r6 = r12.wifiName
            java.lang.Object r6 = r6.f()
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 == 0) goto L_0x0047
            r2.add(r4)
            goto L_0x0047
        L_0x0068:
            r14.addAll(r2)
            int r13 = r14.size()
            if (r13 <= 0) goto L_0x0145
            r13 = 0
            java.lang.Object r14 = r14.get(r13)
            java.lang.String r2 = "targetSsidHistory[0]"
            kotlin.jvm.internal.f0.o(r14, r2)
            com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult r14 = (com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult) r14
            com.tplink.lib.networktoolsbox.ui.monitor.model.DiagnosisInfo r2 = r12.diagnosisInfo
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_last_diagnosis_time
            long r5 = r14.getTime()
            java.lang.String r5 = r12.getDataTimeString(r5)
            java.lang.String r4 = r12.getFormatString(r4, r5)
            r2.setLastDiagnosisTimeStr(r4)
            com.tplink.lib.networktoolsbox.ui.monitor.model.DiagnosisInfo r2 = r12.diagnosisInfo
            float r4 = r14.getExamineResult()
            int r4 = (int) r4
            r2.setWifiRating(r4)
            com.tplink.lib.networktoolsbox.ui.monitor.model.Detail r2 = r14.getDetail()
            com.tplink.lib.networktoolsbox.ui.monitor.model.AllSpeedData r2 = r2.getSpeedData()
            boolean r2 = r2.isFailed()
            if (r2 == 0) goto L_0x00aa
            goto L_0x0145
        L_0x00aa:
            com.tplink.lib.networktoolsbox.ui.monitor.model.DiagnosisInfo r2 = r12.diagnosisInfo
            kotlin.jvm.internal.s0 r4 = kotlin.jvm.internal.s0.f92571a
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_Mbps_num
            java.lang.String r5 = r12.getString(r4)
            java.lang.Object[] r6 = new java.lang.Object[r3]
            com.tplink.lib.networktoolsbox.ui.monitor.model.Detail r7 = r14.getDetail()
            com.tplink.lib.networktoolsbox.ui.monitor.model.AllSpeedData r7 = r7.getSpeedData()
            float r7 = r7.getUpstreamSpeed()
            java.math.BigDecimal r8 = new java.math.BigDecimal
            double r9 = (double) r7
            r8.<init>(r9)
            r7 = 4
            java.math.BigDecimal r8 = r8.setScale(r3, r7)
            float r8 = r8.floatValue()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r6[r13] = r8
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r3)
            java.lang.String r5 = java.lang.String.format(r5, r6)
            java.lang.String r6 = "format(format, *args)"
            kotlin.jvm.internal.f0.o(r5, r6)
            r2.setWifiUpSpeed(r5)
            com.tplink.lib.networktoolsbox.ui.monitor.model.DiagnosisInfo r2 = r12.diagnosisInfo
            java.lang.String r4 = r12.getString(r4)
            java.lang.Object[] r5 = new java.lang.Object[r3]
            com.tplink.lib.networktoolsbox.ui.monitor.model.Detail r8 = r14.getDetail()
            com.tplink.lib.networktoolsbox.ui.monitor.model.AllSpeedData r8 = r8.getSpeedData()
            float r8 = r8.getDownstreamSpeed()
            java.math.BigDecimal r9 = new java.math.BigDecimal
            double r10 = (double) r8
            r9.<init>(r10)
            java.math.BigDecimal r7 = r9.setScale(r3, r7)
            float r7 = r7.floatValue()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r5[r13] = r7
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r5, r3)
            java.lang.String r13 = java.lang.String.format(r4, r13)
            kotlin.jvm.internal.f0.o(r13, r6)
            r2.setWifiDownSpeed(r13)
            long r13 = r14.getTime()
            r0.L$0 = r12
            r0.label = r3
            java.lang.Object r13 = r12.updateSpeedInfoIfNeed(r13, r0)
            if (r13 != r1) goto L_0x012c
            return r1
        L_0x012c:
            r13 = r12
        L_0x012d:
            androidx.lifecycle.f0<kotlin.Pair<java.lang.Boolean, java.lang.Boolean>> r13 = r13.wifiConnectAndIsDiagnosed
            java.lang.Object r14 = r13.f()
            kotlin.jvm.internal.f0.m(r14)
            kotlin.Pair r14 = (kotlin.Pair) r14
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.a.a(r3)
            r1 = 0
            kotlin.Pair r14 = kotlin.Pair.copy$default(r14, r1, r0, r3, r1)
            r13.q(r14)
            goto L_0x0148
        L_0x0145:
            r12.noDiagnosisHistory()
        L_0x0148:
            kotlin.d1 r13 = kotlin.d1.f92397a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.handleExamineHistory(java.util.ArrayList, kotlin.coroutines.c):java.lang.Object");
    }

    public static /* synthetic */ void hideCard$default(MonitorViewModel monitorViewModel, TipsCardType tipsCardType, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        monitorViewModel.hideCard(tipsCardType, z10);
    }

    private final void hideFunctionCard(TipsCardType tipsCardType) {
        ArrayList<TipsCardInfo> functionCardsInfo = this.storageRepo.getFunctionCardsInfo();
        Iterator<TipsCardInfo> it2 = functionCardsInfo.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TipsCardInfo next = it2.next();
            if (next.getType() == tipsCardType) {
                next.setHide(true);
                break;
            }
        }
        this.storageRepo.saveFunctionCardsInfo(functionCardsInfo);
    }

    private final void hideTipsCard(TipsCardType tipsCardType) {
        ArrayList<TipsCardInfo> tipsCardsInfo = this.storageRepo.getTipsCardsInfo();
        Iterator<TipsCardInfo> it2 = tipsCardsInfo.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TipsCardInfo next = it2.next();
            if (next.getType() == tipsCardType) {
                next.setHide(true);
                break;
            }
        }
        this.storageRepo.saveTipsCardsInfo(tipsCardsInfo);
    }

    private final void initDiscover() {
        TipsCardItem[] tipsCardItemArr = NetworkToolsBox.Companion.d() ? new TipsCardItem[]{getCardItem(new TipsCardInfo(TipsCardType.CAMERA_DETECT, 0, false, 6, (u) null)), getCardItem(new TipsCardInfo(TipsCardType.SPEED_TEST, 0, false, 6, (u) null)), getCardItem(new TipsCardInfo(TipsCardType.WIFI_EXAM, 0, false, 6, (u) null)), getCardItem(new TipsCardInfo(TipsCardType.ENCRYPT_WIFI, 0, false, 6, (u) null)), getCardItem(new TipsCardInfo(TipsCardType.HTTPS, 0, false, 6, (u) null)), getCardItem(new TipsCardInfo(TipsCardType.AIRDROP, 0, false, 6, (u) null))} : new TipsCardItem[]{getCardItem(new TipsCardInfo(TipsCardType.CAMERA_DETECT, 0, false, 6, (u) null)), getCardItem(new TipsCardInfo(TipsCardType.WIFI_EXAM, 0, false, 6, (u) null)), getCardItem(new TipsCardInfo(TipsCardType.ENCRYPT_WIFI, 0, false, 6, (u) null)), getCardItem(new TipsCardInfo(TipsCardType.HTTPS, 0, false, 6, (u) null)), getCardItem(new TipsCardInfo(TipsCardType.AIRDROP, 0, false, 6, (u) null))};
        if (!this.isNotIndependentApp) {
            this.discoverCardItemList.add(getCardItem(new TipsCardInfo(TipsCardType.VPN_DISCOVER, 0, false, 6, (u) null)));
        }
        boolean unused = z.q0(this.discoverCardItemList, tipsCardItemArr);
    }

    private final void initSettingCard() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SettingCardItem(ExtensionKt.C(this, c.h.tools_ic_feedback), c.r.tools_settings_feedback, SettingCardType.FEEDBACK, false, 8, (u) null));
        arrayList.add(new SettingCardItem(ExtensionKt.C(this, c.h.tools_ic_about), c.r.tools_settings_about, SettingCardType.ABOUT, false));
        this.settingItemList.clear();
        this.settingItemList.addAll(arrayList);
    }

    private final void initToolkitList() {
        this.toolkitItemList.addAll(this.ORIGEN_MODULE_LIST);
    }

    private final void noDiagnosisHistory() {
        this.diagnosisInfo.setLastDiagnosisTimeStr(getString(c.r.tools_first_time_connect_wifi));
        this.diagnosisInfo.setWifiRating(0);
        DiagnosisInfo diagnosisInfo2 = this.diagnosisInfo;
        s0 s0Var = s0.f92571a;
        int i10 = c.r.tools_Mbps_num;
        String format = String.format(getString(i10), Arrays.copyOf(new Object[]{"-"}, 1));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        diagnosisInfo2.setWifiUpSpeed(format);
        DiagnosisInfo diagnosisInfo3 = this.diagnosisInfo;
        String format2 = String.format(getString(i10), Arrays.copyOf(new Object[]{"-"}, 1));
        kotlin.jvm.internal.f0.o(format2, "format(format, *args)");
        diagnosisInfo3.setWifiDownSpeed(format2);
        f0<Pair<Boolean, Boolean>> f0Var = this.wifiConnectAndIsDiagnosed;
        Pair<Boolean, Boolean> f10 = f0Var.f();
        kotlin.jvm.internal.f0.m(f10);
        f0Var.q(Pair.copy$default(f10, (Object) null, Boolean.FALSE, 1, (Object) null));
    }

    private final void showEduCard() {
        refreshCard();
        Boolean f10 = this.showEduCard.f();
        kotlin.jvm.internal.f0.m(f10);
        addModules(!f10.booleanValue() ? this.ORIGEN_MODULE_LIST.size() : this.ORIGIN_SHOW_MODULE_NUM);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v16, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object updateSpeedInfoIfNeed(long r12, kotlin.coroutines.c<? super kotlin.d1> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$updateSpeedInfoIfNeed$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$updateSpeedInfoIfNeed$1 r0 = (com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$updateSpeedInfoIfNeed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$updateSpeedInfoIfNeed$1 r0 = new com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$updateSpeedInfoIfNeed$1
            r0.<init>(r11, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 != r4) goto L_0x0030
            long r12 = r0.J$0
            java.lang.Object r0 = r0.L$0
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r0 = (com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel) r0
            kotlin.d0.n(r14)
            goto L_0x005a
        L_0x0030:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0038:
            kotlin.d0.n(r14)
            kotlinx.coroutines.CoroutineScope r5 = androidx.lifecycle.v0.a(r11)
            r6 = 0
            r7 = 0
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$updateSpeedInfoIfNeed$speedTestRecordReq$1 r8 = new com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$updateSpeedInfoIfNeed$speedTestRecordReq$1
            r8.<init>(r11, r3)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.Deferred r14 = kotlinx.coroutines.BuildersKt__Builders_commonKt.async$default(r5, r6, r7, r8, r9, r10)
            r0.L$0 = r11
            r0.J$0 = r12
            r0.label = r4
            java.lang.Object r14 = r14.await(r0)
            if (r14 != r1) goto L_0x0059
            return r1
        L_0x0059:
            r0 = r11
        L_0x005a:
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r14 = (com.tplink.lib.networktoolsbox.common.model.GeneralResponse) r14
            boolean r1 = r14.isSuccess()
            if (r1 == 0) goto L_0x013a
            java.lang.Object r14 = r14.getResult()
            androidx.collection.a r14 = (androidx.collection.a) r14
            if (r14 == 0) goto L_0x013a
            java.util.Collection r14 = r14.values()
            java.lang.String r1 = "recordList.values"
            kotlin.jvm.internal.f0.o(r14, r1)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x007e:
            boolean r2 = r14.hasNext()
            if (r2 == 0) goto L_0x009f
            java.lang.Object r2 = r14.next()
            r5 = r2
            com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord r5 = (com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord) r5
            java.lang.String r5 = r5.getSsid()
            androidx.lifecycle.f0<java.lang.String> r6 = r0.wifiName
            java.lang.Object r6 = r6.f()
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 == 0) goto L_0x007e
            r1.add(r2)
            goto L_0x007e
        L_0x009f:
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$updateSpeedInfoIfNeed$lambda$9$$inlined$sortedByDescending$1 r14 = new com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$updateSpeedInfoIfNeed$lambda$9$$inlined$sortedByDescending$1
            r14.<init>()
            java.util.List r14 = kotlin.collections.CollectionsKt___CollectionsKt.p5(r1, r14)
            r1 = r14
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r4
            r2 = 0
            if (r1 == 0) goto L_0x00ba
            java.lang.Object r14 = r14.get(r2)
            r3 = r14
            com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord r3 = (com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord) r3
        L_0x00ba:
            if (r3 == 0) goto L_0x013a
            long r5 = r3.getTimeStamp()
            int r12 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r12 <= 0) goto L_0x013a
            com.tplink.lib.networktoolsbox.ui.monitor.model.DiagnosisInfo r12 = r0.diagnosisInfo
            int r13 = com.tplink.lib.networktoolsbox.c.r.tools_last_speed_test
            long r5 = r3.getTimeStamp()
            java.lang.String r14 = r0.getDataTimeString(r5)
            java.lang.String r13 = r0.getFormatString(r13, r14)
            r12.setLastDiagnosisTimeStr(r13)
            com.tplink.lib.networktoolsbox.ui.monitor.model.DiagnosisInfo r12 = r0.diagnosisInfo
            kotlin.jvm.internal.s0 r13 = kotlin.jvm.internal.s0.f92571a
            int r13 = com.tplink.lib.networktoolsbox.c.r.tools_Mbps_num
            java.lang.String r14 = r0.getString(r13)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            float r5 = r3.getUpload()
            java.math.BigDecimal r6 = new java.math.BigDecimal
            double r7 = (double) r5
            r6.<init>(r7)
            r5 = 4
            java.math.BigDecimal r6 = r6.setScale(r4, r5)
            float r6 = r6.floatValue()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r1[r2] = r6
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r14 = java.lang.String.format(r14, r1)
            java.lang.String r1 = "format(format, *args)"
            kotlin.jvm.internal.f0.o(r14, r1)
            r12.setWifiUpSpeed(r14)
            com.tplink.lib.networktoolsbox.ui.monitor.model.DiagnosisInfo r12 = r0.diagnosisInfo
            java.lang.String r13 = r0.getString(r13)
            java.lang.Object[] r14 = new java.lang.Object[r4]
            float r0 = r3.getDownload()
            java.math.BigDecimal r3 = new java.math.BigDecimal
            double r6 = (double) r0
            r3.<init>(r6)
            java.math.BigDecimal r0 = r3.setScale(r4, r5)
            float r0 = r0.floatValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r14[r2] = r0
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r4)
            java.lang.String r13 = java.lang.String.format(r13, r14)
            kotlin.jvm.internal.f0.o(r13, r1)
            r12.setWifiDownSpeed(r13)
        L_0x013a:
            kotlin.d1 r12 = kotlin.d1.f92397a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.updateSpeedInfoIfNeed(long, kotlin.coroutines.c):java.lang.Object");
    }

    public final void checkWifiAvailable(@NotNull gm.a<d1> aVar, @NotNull gm.a<d1> aVar2) {
        kotlin.jvm.internal.f0.p(aVar, "connectBlock");
        kotlin.jvm.internal.f0.p(aVar2, "disconnectBlock");
        CoroutineLaunchExtensionKt.l(v0.a(this), new MonitorViewModel$checkWifiAvailable$1(this, aVar, aVar2, (kotlin.coroutines.c<? super MonitorViewModel$checkWifiAvailable$1>) null), MonitorViewModel$checkWifiAvailable$2.INSTANCE);
    }

    @NotNull
    public final List<WifiInfoItem> getBlankWifiInfoList() {
        return this.blankWifiInfoList;
    }

    @NotNull
    public final DiagnosisInfo getDiagnosisInfo() {
        return this.diagnosisInfo;
    }

    @NotNull
    public final ArrayList<TipsCardItem> getDiscoverCardItemList() {
        return this.discoverCardItemList;
    }

    @Nullable
    public final TipsCardItem getEduCardItem() {
        return this.eduCardItem;
    }

    @NotNull
    public final ArrayList<SettingCardItem> getSettingItemList() {
        return this.settingItemList;
    }

    @NotNull
    public final f0<Boolean> getShowCloseBtn() {
        return this.showCloseBtn;
    }

    @NotNull
    public final f0<Boolean> getShowEduCard() {
        return this.showEduCard;
    }

    @NotNull
    public final ArrayList<ModuleItem> getToolkitItemList() {
        return this.toolkitItemList;
    }

    @NotNull
    public final f0<Pair<Boolean, Boolean>> getWifiConnectAndIsDiagnosed() {
        return this.wifiConnectAndIsDiagnosed;
    }

    @NotNull
    public final f0<ArrayList<WifiInfoItem>> getWifiInfoList() {
        return this.wifiInfoList;
    }

    @NotNull
    public final f0<String> getWifiName() {
        return this.wifiName;
    }

    public final void getWifiNetworkInfo(boolean z10) {
        if (z10) {
            CoroutineLaunchExtensionKt.l(v0.a(this), new MonitorViewModel$getWifiNetworkInfo$1(this, (kotlin.coroutines.c<? super MonitorViewModel$getWifiNetworkInfo$1>) null), MonitorViewModel$getWifiNetworkInfo$2.INSTANCE);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new WifiInfoItem(c.r.tools_common_wifi_info_ip, "-"));
        arrayList.add(new WifiInfoItem(c.r.tools_common_gateway, "-"));
        arrayList.add(new WifiInfoItem(c.r.tools_common_public_ip, "-"));
        arrayList.add(new WifiInfoItem(c.r.tools_common_dns, "-"));
        arrayList.add(new WifiInfoItem(c.r.tools_common_carrier, "-"));
        arrayList.add(new WifiInfoItem(c.r.tools_ip_lookup_location, "-"));
        this.wifiInfoList.q(arrayList);
        this.wifiName.q(getString(c.r.tools_not_connect_to_wifi));
        this.diagnosisInfo.setLastDiagnosisTimeStr(getString(c.r.tools_not_connect_last_diagnosis));
        this.diagnosisInfo.setWifiRating(0);
        f0<Pair<Boolean, Boolean>> f0Var = this.wifiConnectAndIsDiagnosed;
        Pair<Boolean, Boolean> f10 = f0Var.f();
        kotlin.jvm.internal.f0.m(f10);
        f0Var.q(Pair.copy$default(f10, Boolean.FALSE, (Object) null, 2, (Object) null));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0050, code lost:
        r6.v(ec.a.b.f65999e, r2, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0071, code lost:
        r6.v(ec.a.b.f65999e, ec.a.C0487a.f65987v, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void hideCard(@org.jetbrains.annotations.NotNull com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.f0.p(r6, r0)
            int[] r0 = com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.WhenMappings.$EnumSwitchMapping$0
            int r1 = r6.ordinal()
            r0 = r0[r1]
            java.lang.String r1 = "ActionFuncCardClose"
            java.lang.String r2 = "ActionEduCardClose"
            java.lang.String r3 = "ActionEduCardGotIt"
            java.lang.String r4 = "CategoryToolBoxLanding"
            switch(r0) {
                case 1: goto L_0x0068;
                case 2: goto L_0x005e;
                case 3: goto L_0x0054;
                case 4: goto L_0x0043;
                case 5: goto L_0x0035;
                case 6: goto L_0x0027;
                case 7: goto L_0x0019;
                case 8: goto L_0x0027;
                default: goto L_0x0018;
            }
        L_0x0018:
            goto L_0x0074
        L_0x0019:
            r5.hideTipsCard(r6)
            sk.c r6 = sk.c.k()
            if (r7 == 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r2 = r3
        L_0x0024:
            java.lang.String r7 = "airdrop"
            goto L_0x0050
        L_0x0027:
            r5.hideTipsCard(r6)
            sk.c r6 = sk.c.k()
            if (r7 == 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r2 = r3
        L_0x0032:
            java.lang.String r7 = "vpn"
            goto L_0x0050
        L_0x0035:
            r5.hideTipsCard(r6)
            sk.c r6 = sk.c.k()
            if (r7 == 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r2 = r3
        L_0x0040:
            java.lang.String r7 = "https"
            goto L_0x0050
        L_0x0043:
            r5.hideTipsCard(r6)
            sk.c r6 = sk.c.k()
            if (r7 == 0) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r2 = r3
        L_0x004e:
            java.lang.String r7 = "securedWiFi"
        L_0x0050:
            r6.v(r4, r2, r7)
            goto L_0x0074
        L_0x0054:
            r5.hideFunctionCard(r6)
            sk.c r6 = sk.c.k()
            java.lang.String r7 = "WiFiDiagnosistic"
            goto L_0x0071
        L_0x005e:
            r5.hideFunctionCard(r6)
            sk.c r6 = sk.c.k()
            java.lang.String r7 = "DetectCamera"
            goto L_0x0071
        L_0x0068:
            r5.hideFunctionCard(r6)
            sk.c r6 = sk.c.k()
            java.lang.String r7 = "SpeedTest"
        L_0x0071:
            r6.v(r4, r1, r7)
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel.hideCard(com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType, boolean):void");
    }

    public final boolean isNotIndependentApp() {
        return this.isNotIndependentApp;
    }

    public final boolean isPPDialogShowed() {
        return this.storageRepo.getSPBoolean(e.f35645k, false);
    }

    public final boolean isVPNSupported() {
        return this.isVPNSupported;
    }

    @Nullable
    public final TipsCardInfo refreshCard() {
        ArrayList<TipsCardInfo> functionCardsInfo = this.storageRepo.getFunctionCardsInfo();
        ArrayList<TipsCardInfo> tipsCardsInfo = this.storageRepo.getTipsCardsInfo();
        boolean z10 = true;
        TipsCardInfo tipsCardInfo = null;
        if (functionCardsInfo.isEmpty() && this.isVPNSupported && NetworkToolsBox.Companion.d()) {
            ArrayList<TipsCardInfo> defaultFunctionCardsInfo = getDefaultFunctionCardsInfo();
            if (tipsCardsInfo.isEmpty()) {
                tipsCardsInfo = getDefaultTipsCardsInfo();
            }
            for (TipsCardInfo tipsCardInfo2 : tipsCardsInfo) {
                if (tipsCardInfo2.getType() == TipsCardType.VPN) {
                    tipsCardInfo = tipsCardInfo2;
                }
            }
            if (tipsCardInfo != null) {
                if (tipsCardInfo.getShowCount() == 2) {
                    tipsCardsInfo.remove(tipsCardInfo);
                    tipsCardInfo.setShowCount(0);
                    tipsCardsInfo.add(tipsCardInfo);
                } else {
                    tipsCardInfo.setShowCount(tipsCardInfo.getShowCount() + 1);
                }
            }
            this.storageRepo.saveFunctionCardsInfo(defaultFunctionCardsInfo);
            this.storageRepo.saveTipsCardsInfo(tipsCardsInfo);
        }
        if (tipsCardInfo == null) {
            tipsCardInfo = getRecommendFuncCard();
        }
        if (tipsCardInfo == null) {
            tipsCardInfo = getRecommendTipsCard();
        }
        this.eduCardItem = getCardItem(tipsCardInfo);
        f0<Boolean> f0Var = this.showEduCard;
        if (tipsCardInfo == null) {
            z10 = false;
        }
        f0Var.q(Boolean.valueOf(z10));
        return tipsCardInfo;
    }

    public final void setEduCardItem(@Nullable TipsCardItem tipsCardItem) {
        this.eduCardItem = tipsCardItem;
    }

    public final void setPPDialogShowed() {
        this.storageRepo.setSPBoolean(e.f35645k, true);
    }

    public final void updateExamineHistory() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new MonitorViewModel$updateExamineHistory$1(this, (kotlin.coroutines.c<? super MonitorViewModel$updateExamineHistory$1>) null), (l) null, 2, (Object) null);
    }
}
