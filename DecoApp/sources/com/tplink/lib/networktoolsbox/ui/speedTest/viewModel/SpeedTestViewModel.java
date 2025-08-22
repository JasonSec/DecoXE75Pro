package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import android.app.Application;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.alibaba.android.arouter.utils.b;
import com.google.gson.Gson;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.entity.ping.PingSetting;
import com.tplink.base.entity.speed.SpeedTestStatue;
import com.tplink.base.module.m;
import com.tplink.base.module.q;
import com.tplink.base.ndt7.NDTTest;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.repository.StorageRepository;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GASpeedTestResult;
import com.tplink.lib.networktoolsbox.ui.speedTest.g;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestServerSimpleItem;
import ec.a;
import gb.d;
import gb.i;
import gm.l;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.d1;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import up.a;

@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ´\u00012\u00020\u0001:\u0006´\u0001µ\u0001¶\u0001B\u001c\u0012\u0007\u0010¯\u0001\u001a\u00020S\u0012\b\u0010±\u0001\u001a\u00030°\u0001¢\u0006\u0006\b²\u0001\u0010³\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J!\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\u0005H\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J \u0010\u001b\u001a\u00020\u001a2\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0017j\b\u0012\u0004\u0012\u00020\t`\u0018H\u0002J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001fH\u0002J$\u0010'\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050$H\u0002J\u0014\u0010)\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050$J\u0006\u0010*\u001a\u00020\u0005J\u0006\u0010+\u001a\u00020\u0005J\u000e\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u000eJ\u000e\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0003J\u0010\u00101\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\u000eJ\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u0005J\b\u00104\u001a\u00020\u0005H\u0014J\f\u00107\u001a\b\u0012\u0004\u0012\u00020605J\f\u00109\u001a\b\u0012\u0004\u0012\u00020\t08J\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\t08J\u0014\u0010<\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000e0\u000e05J\u0014\u0010=\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000e0\u000e05J\u0014\u0010>\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000e0\u000e05J\u0014\u0010?\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u0001060605J\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001a05J\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001a05J\u0014\u0010B\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000e0\u000e05J\u0014\u0010C\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u0001060605J\u0014\u0010D\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u001a0\u001a05J\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001f05J\u0014\u0010F\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000e0\u000e05R\u0014\u0010H\u001a\u00020G8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020P8\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020S8\u0002X\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bW\u0010XR\u001b\u0010^\u001a\u00020Y8BX\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\"\u0010_\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010k\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010q\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bq\u0010l\u001a\u0004\br\u0010n\"\u0004\bs\u0010pR\"\u0010t\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bt\u0010l\u001a\u0004\bu\u0010n\"\u0004\bv\u0010pR\"\u0010w\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\bw\u0010y\"\u0004\bz\u0010{R\u001a\u0010|\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020\t088\u0002X\u0004¢\u0006\u0006\n\u0004\b~\u0010R\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\t088\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010R$\u0010\u0001\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000e0\u000e058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R$\u0010\u0001\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000e0\u000e058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R$\u0010\u0001\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000e0\u000e058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R$\u0010\u0001\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010606058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R$\u0010\u0001\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000e0\u000e058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R$\u0010\u0001\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010606058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R$\u0010\u0001\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u001a0\u001a058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R$\u0010\u0001\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000e0\u000e058\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}R+\u0010\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0017j\b\u0012\u0004\u0012\u00020\u0003`\u00188\u0006¢\u0006\u000f\n\u0006\b\u0001\u0010\u0001\u001a\u0005\b\u0006\u0010\u0001R.\u0010\u0001\u001a\u0014\u0012\u0005\u0012\u00030\u00010\u0017j\t\u0012\u0005\u0012\u00030\u0001`\u00188\u0006¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R&\u0010\u0001\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010x\u001a\u0005\b\u0001\u0010y\"\u0005\b\u0001\u0010{R)\u0010\u0001\u001a\u0002068\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R*\u0010\u0001\u001a\u00030\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b \u0001\u0010¡\u0001R#\u0010,\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0013\n\u0004\b,\u0010x\u001a\u0004\b,\u0010y\"\u0005\b¢\u0001\u0010{R\u001f\u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050$8\u0002@\u0002X.¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R)\u0010¦\u0001\u001a\u0014\u0012\u0005\u0012\u00030¥\u00010\u0017j\t\u0012\u0005\u0012\u00030¥\u0001`\u00188\u0002X\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010\u0001R\u0018\u0010§\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b§\u0001\u0010xR\u001a\u0010¨\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010lR \u0010ª\u0001\u001a\t\u0018\u00010©\u0001R\u00020\u00008\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001f\u0010­\u0001\u001a\n\u0012\u0005\u0012\u00030¥\u00010¬\u00018\u0002X\u0004¢\u0006\b\n\u0006\b­\u0001\u0010®\u0001¨\u0006·\u0001"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "", "Lgb/i;", "servers", "Lkotlin/d1;", "getServerList", "Lcom/tplink/base/entity/speed/SpeedTestStatue;", "statue", "", "speed", "updateSpeed", "(Lcom/tplink/base/entity/speed/SpeedTestStatue;Ljava/lang/Double;)V", "initPingModule", "", "success", "onTestFinish", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestRecord;", "item", "saveHistory", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel$SpeedTestType;", "type", "showSpeed", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "resultList", "", "getAvgSpeed", "Lcom/tplink/cloud/bean/tool/result/ConnectionIpInfoResult;", "connInfo", "getBestServer", "", "host", "getPingUrl", "targetHost", "startPingTest", "Lkotlin/Function0;", "connectBlock", "disconnectBlock", "checkWifiAvailable", "finishBlock", "initData", "getIsFirstEnter", "setEnterSpeedTest", "isMuted", "setSpeedTestMuteSetting", "server", "setServer", "connect", "getWifiInfo", "startSpeedTest", "stopTest", "onCleared", "Landroidx/lifecycle/f0;", "", "getTestServerLayoutStatus", "Landroidx/databinding/ObservableArrayList;", "getDownloadResultList", "getUploadResultList", "kotlin.jvm.PlatformType", "getShowTestingBg", "getShowScoreTvGroup", "getShowGameResult", "getBestScore", "getDownloadSpeed", "getUploadSpeed", "getAnimViewVisible", "getCurrentScore", "getSpeedValue", "getAvgPingStr", "getWifiConnect", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "storageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "dataBaseRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "wifiRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "cloudRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "Landroid/app/Application;", "context", "Landroid/app/Application;", "Lcom/tplink/base/module/m;", "speedModule", "Lcom/tplink/base/module/m;", "Lcom/tplink/base/module/c;", "pingModule$delegate", "Lkotlin/p;", "getPingModule", "()Lcom/tplink/base/module/c;", "pingModule", "avgPing", "F", "getAvgPing", "()F", "setAvgPing", "(F)V", "selectedServer", "Lgb/i;", "getSelectedServer", "()Lgb/i;", "setSelectedServer", "(Lgb/i;)V", "wifiName", "Ljava/lang/String;", "getWifiName", "()Ljava/lang/String;", "setWifiName", "(Ljava/lang/String;)V", "serverName", "getServerName", "setServerName", "serverDetail", "getServerDetail", "setServerDetail", "isTesting", "Z", "()Z", "setTesting", "(Z)V", "testServerLayoutStatus", "Landroidx/lifecycle/f0;", "downloadResultList", "Landroidx/databinding/ObservableArrayList;", "uploadResultList", "showTestingBg", "showScoreTvGroup", "showGameResult", "bestScore", "downloadSpeed", "uploadSpeed", "animViewVisible", "currentScore", "speedValue", "avgPingStr", "wifiConnect", "serverList", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestServerSimpleItem;", "serverItemList", "getServerItemList", "firstEnter", "getFirstEnter", "setFirstEnter", "coinCount", "I", "getCoinCount", "()I", "setCoinCount", "(I)V", "", "startTime", "J", "getStartTime", "()J", "setStartTime", "(J)V", "setMuted", "testFinishBlock", "Lgm/a;", "Lcom/tplink/base/entity/ping/PingResult;", "pingResultList", "gettingServer", "connectInfoIp", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel$NDTTestImpl;", "ndtTestImpl", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel$NDTTestImpl;", "Landroidx/lifecycle/g0;", "pingObserver", "Landroidx/lifecycle/g0;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "NDTTestImpl", "SpeedTestType", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedTestViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    private static final int MAX_SHOW_COUNT = 10;
    @NotNull
    private final f0<Boolean> animViewVisible;
    private float avgPing;
    @NotNull
    private final f0<String> avgPingStr;
    @NotNull
    private final f0<Integer> bestScore;
    /* access modifiers changed from: private */
    @NotNull
    public final CloudRepository cloudRepo = ((CloudRepository) getKoin().y().t(n0.d(CloudRepository.class), (a) null, (gm.a<tp.a>) null));
    private int coinCount;
    @Nullable
    private String connectInfoIp;
    /* access modifiers changed from: private */
    @NotNull
    public final Application context;
    @NotNull
    private final f0<Integer> currentScore;
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository dataBaseRepo = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (a) null, (gm.a<tp.a>) null));
    @NotNull
    private final ObservableArrayList<Double> downloadResultList;
    @NotNull
    private final f0<Float> downloadSpeed;
    private boolean firstEnter;
    /* access modifiers changed from: private */
    public boolean gettingServer;
    private boolean isMuted;
    private boolean isTesting;
    @Nullable
    private NDTTestImpl ndtTestImpl;
    @NotNull
    private final p pingModule$delegate;
    @NotNull
    private final g0<PingResult> pingObserver;
    @NotNull
    private final ArrayList<PingResult> pingResultList;
    @Nullable
    private i selectedServer;
    @NotNull
    private String serverDetail;
    @NotNull
    private final ArrayList<SpeedTestServerSimpleItem> serverItemList;
    @NotNull
    private final ArrayList<i> serverList;
    @NotNull
    private String serverName;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Boolean> showGameResult;
    @NotNull
    private final f0<Boolean> showScoreTvGroup;
    @NotNull
    private final f0<Boolean> showTestingBg;
    private m speedModule;
    @NotNull
    private final f0<Float> speedValue;
    private long startTime;
    @NotNull
    private final StorageRepository storageRepo;
    /* access modifiers changed from: private */
    public gm.a<d1> testFinishBlock;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Integer> testServerLayoutStatus;
    @NotNull
    private final ObservableArrayList<Double> uploadResultList;
    @NotNull
    private final f0<Float> uploadSpeed;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Boolean> wifiConnect;
    @NotNull
    private String wifiName;
    /* access modifiers changed from: private */
    @NotNull
    public final WifiRepository wifiRepo = ((WifiRepository) getKoin().y().t(n0.d(WifiRepository.class), (a) null, (gm.a<tp.a>) null));

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel$Companion;", "", "()V", "MAX_SHOW_COUNT", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J&\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u000f\u001a\u00020\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel$NDTTestImpl;", "Lcom/tplink/base/ndt7/NDTTest;", "Lgb/d;", "clientResponse", "Lkotlin/d1;", "onDownloadProgress", "onUploadProgress", "", "error", "Lcom/tplink/base/ndt7/NDTTest$TestType;", "testType", "onFinished", "", "Lgb/i;", "serverList", "onServerListGet", "onServerGetFinish", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    private final class NDTTestImpl extends NDTTest {
        public NDTTestImpl() {
        }

        public void onDownloadProgress(@NotNull d dVar) {
            kotlin.jvm.internal.f0.p(dVar, "clientResponse");
            super.onDownloadProgress(dVar);
            SpeedTestViewModel.this.updateSpeed(SpeedTestStatue.DOWNLOAD, Double.valueOf(hb.a.b(dVar)));
        }

        public void onFinished(@Nullable d dVar, @Nullable Throwable th2, @Nullable NDTTest.TestType testType) {
            SpeedTestViewModel speedTestViewModel;
            SpeedTestStatue speedTestStatue;
            super.onFinished(dVar, th2, testType);
            if (testType != NDTTest.TestType.DOWNLOAD) {
                Double d10 = null;
                if (th2 == null) {
                    if (dVar != null) {
                        d10 = Double.valueOf(hb.a.b(dVar));
                    }
                    speedTestViewModel = SpeedTestViewModel.this;
                    speedTestStatue = SpeedTestStatue.COMPLETION;
                } else {
                    if (dVar != null) {
                        d10 = Double.valueOf(hb.a.b(dVar));
                    }
                    speedTestViewModel = SpeedTestViewModel.this;
                    speedTestStatue = SpeedTestStatue.ERROR;
                }
                speedTestViewModel.updateSpeed(speedTestStatue, d10);
                System.out.println(th2);
                if (th2 != null) {
                    th2.printStackTrace();
                }
            }
        }

        public void onServerGetFinish(@Nullable Throwable th2) {
            super.onServerGetFinish(th2);
            SpeedTestViewModel.this.gettingServer = false;
            SpeedTestViewModel.this.testServerLayoutStatus.n(3);
            System.out.println(th2);
            if (th2 != null) {
                th2.printStackTrace();
            }
            if (SpeedTestViewModel.this.isTesting()) {
                SpeedTestViewModel.this.onTestFinish(false);
                gm.a access$getTestFinishBlock$p = SpeedTestViewModel.this.testFinishBlock;
                if (access$getTestFinishBlock$p == null) {
                    kotlin.jvm.internal.f0.S("testFinishBlock");
                    access$getTestFinishBlock$p = null;
                }
                access$getTestFinishBlock$p.invoke();
            }
        }

        public void onServerListGet(@Nullable List<i> list) {
            super.onServerListGet(list);
            SpeedTestViewModel.this.getServerList(list);
        }

        public void onUploadProgress(@NotNull d dVar) {
            kotlin.jvm.internal.f0.p(dVar, "clientResponse");
            super.onUploadProgress(dVar);
            SpeedTestViewModel.this.updateSpeed(SpeedTestStatue.UPLOAD, Double.valueOf(hb.a.b(dVar)));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel$SpeedTestType;", "", "(Ljava/lang/String;I)V", "UPLOAD", "DOWNLOAD", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private enum SpeedTestType {
        UPLOAD,
        DOWNLOAD
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|(2:1|2)|3|5|6|7|8|9|10|(2:11|12)|13|15|16|17|18|19|21) */
        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|(2:1|2)|3|5|6|7|8|9|10|11|12|13|15|16|17|18|19|21) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0045 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0022 */
        static {
            /*
                com.tplink.base.entity.speed.SpeedTestStatue[] r0 = com.tplink.base.entity.speed.SpeedTestStatue.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tplink.base.entity.speed.SpeedTestStatue r2 = com.tplink.base.entity.speed.SpeedTestStatue.DOWNLOAD     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tplink.base.entity.speed.SpeedTestStatue r3 = com.tplink.base.entity.speed.SpeedTestStatue.UPLOAD     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.base.entity.speed.SpeedTestStatue r3 = com.tplink.base.entity.speed.SpeedTestStatue.ERROR     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r4 = 3
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.base.entity.speed.SpeedTestStatue r3 = com.tplink.base.entity.speed.SpeedTestStatue.COMPLETION     // Catch:{ NoSuchFieldError -> 0x002b }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r4 = 4
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.base.entity.speed.SpeedTestStatue r3 = com.tplink.base.entity.speed.SpeedTestStatue.DOWNLOADFINISH     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r4 = 5
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                $EnumSwitchMapping$0 = r0
                com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel$SpeedTestType[] r0 = com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel.SpeedTestType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel$SpeedTestType r3 = com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel.SpeedTestType.DOWNLOAD     // Catch:{ NoSuchFieldError -> 0x0045 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0045 }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0045 }
            L_0x0045:
                com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel$SpeedTestType r1 = com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel.SpeedTestType.UPLOAD     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                $EnumSwitchMapping$1 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel.WhenMappings.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SpeedTestViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        StorageRepository storageRepository = (StorageRepository) getKoin().y().t(n0.d(StorageRepository.class), (a) null, (gm.a<tp.a>) null);
        this.storageRepo = storageRepository;
        this.context = application;
        this.pingModule$delegate = r.a(SpeedTestViewModel$pingModule$2.INSTANCE);
        this.wifiName = "";
        this.serverName = getString(c.r.tools_speed_test_finding_server);
        this.serverDetail = "";
        this.testServerLayoutStatus = new f0<>();
        this.downloadResultList = new ObservableArrayList<>();
        this.uploadResultList = new ObservableArrayList<>();
        Boolean bool = Boolean.FALSE;
        this.showTestingBg = new f0<>(bool);
        this.showScoreTvGroup = new f0<>(bool);
        this.showGameResult = new f0<>(bool);
        f0<Integer> f0Var = new f0<>(0);
        this.bestScore = f0Var;
        this.downloadSpeed = new f0<>();
        this.uploadSpeed = new f0<>();
        this.animViewVisible = new f0<>(bool);
        this.currentScore = new f0<>(0);
        this.speedValue = new f0<>(Float.valueOf(0.0f));
        this.avgPingStr = new f0<>();
        this.wifiConnect = new f0<>(bool);
        this.serverList = new ArrayList<>();
        this.serverItemList = new ArrayList<>();
        this.firstEnter = true;
        this.pingResultList = new ArrayList<>();
        f0Var.q(Integer.valueOf(storageRepository.getBestSpeedTestScore()));
        this.isMuted = storageRepository.getSpeedTestMuteSetting();
        this.pingObserver = new a(this);
    }

    private final void checkWifiAvailable(gm.a<d1> aVar, gm.a<d1> aVar2) {
        CoroutineLaunchExtensionKt.l(v0.a(this), new SpeedTestViewModel$checkWifiAvailable$1(aVar2, aVar, this, (kotlin.coroutines.c<? super SpeedTestViewModel$checkWifiAvailable$1>) null), SpeedTestViewModel$checkWifiAvailable$2.INSTANCE);
    }

    private final float getAvgSpeed(ArrayList<Double> arrayList) {
        int size = arrayList.size() - 1;
        int i10 = 0;
        float f10 = 0.0f;
        if (size >= 0) {
            while (true) {
                int i11 = size - 1;
                f10 += (float) arrayList.get(size).doubleValue();
                i10++;
                if (i10 >= 5 || i11 < 0) {
                    break;
                }
                size = i11;
            }
        }
        if (i10 > 0) {
            return f10 / ((float) i10);
        }
        return 0.0f;
    }

    /* access modifiers changed from: private */
    public final void getBestServer(ConnectionIpInfoResult connectionIpInfoResult) {
        if (!this.gettingServer || !kotlin.jvm.internal.f0.g(this.connectInfoIp, connectionIpInfoResult.getIp())) {
            this.gettingServer = true;
            this.connectInfoIp = connectionIpInfoResult.getIp();
            NDTTestImpl nDTTestImpl = new NDTTestImpl();
            this.ndtTestImpl = nDTTestImpl;
            kotlin.jvm.internal.f0.m(nDTTestImpl);
            nDTTestImpl.getSpeedTestServer();
        }
    }

    private final com.tplink.base.module.c getPingModule() {
        return (com.tplink.base.module.c) this.pingModule$delegate.getValue();
    }

    private final String getPingUrl(String str) {
        int F3 = StringsKt__StringsKt.F3(str, ":", 0, false, 6, (Object) null);
        if (F3 == -1) {
            return str;
        }
        String substring = str.substring(0, F3);
        kotlin.jvm.internal.f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* access modifiers changed from: private */
    public final void getServerList(List<i> list) {
        if (list != null) {
            this.gettingServer = false;
            this.serverList.clear();
            Collection collection = list;
            this.serverList.addAll(collection);
            if (!collection.isEmpty()) {
                setServer(list.get(0));
            } else {
                this.testServerLayoutStatus.n(3);
            }
        }
    }

    public static /* synthetic */ void getWifiInfo$default(SpeedTestViewModel speedTestViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        speedTestViewModel.getWifiInfo(z10);
    }

    private final void initPingModule() {
        getPingModule().j().k(this.pingObserver);
    }

    /* access modifiers changed from: private */
    public final void onTestFinish(boolean z10) {
        getPingModule().o();
        boolean z11 = false;
        this.isTesting = false;
        Boolean f10 = this.wifiConnect.f();
        kotlin.jvm.internal.f0.m(f10);
        if (f10.booleanValue()) {
            if (z10) {
                Integer f11 = this.currentScore.f();
                kotlin.jvm.internal.f0.m(f11);
                int intValue = f11.intValue();
                Integer f12 = this.bestScore.f();
                kotlin.jvm.internal.f0.m(f12);
                if (intValue > f12.intValue()) {
                    this.bestScore.n(this.currentScore.f());
                    StorageRepository storageRepository = this.storageRepo;
                    Integer f13 = this.currentScore.f();
                    kotlin.jvm.internal.f0.m(f13);
                    storageRepository.saveBestSpeedTestScore(f13.intValue());
                }
                long timeInMillis = Calendar.getInstance().getTimeInMillis();
                if (this.wifiName.length() > 0) {
                    z11 = true;
                }
                if (z11) {
                    String str = this.wifiName;
                    float f14 = this.avgPing;
                    Float f15 = this.downloadSpeed.f();
                    kotlin.jvm.internal.f0.m(f15);
                    float floatValue = f15.floatValue();
                    Float f16 = this.uploadSpeed.f();
                    kotlin.jvm.internal.f0.m(f16);
                    saveHistory(new SpeedTestRecord(timeInMillis, str, f14, floatValue, f16.floatValue()));
                }
            }
            String str2 = null;
            CoroutineLaunchExtensionKt.g(v0.a(this), 2000, (CoroutineContext) null, (CoroutineStart) null, new SpeedTestViewModel$onTestFinish$1(this, (kotlin.coroutines.c<? super SpeedTestViewModel$onTestFinish$1>) null), 6, (Object) null);
            Float f17 = this.uploadSpeed.f();
            kotlin.jvm.internal.f0.m(f17);
            String valueOf = String.valueOf(new BigDecimal((double) f17.floatValue()).setScale(1, 4).floatValue());
            Float f18 = this.downloadSpeed.f();
            kotlin.jvm.internal.f0.m(f18);
            String valueOf2 = String.valueOf(new BigDecimal((double) f18.floatValue()).setScale(1, 4).floatValue());
            long currentTimeMillis = System.currentTimeMillis() - this.startTime;
            sk.c k10 = sk.c.k();
            Gson gson = new Gson();
            int i10 = (int) this.avgPing;
            int i11 = this.coinCount;
            Integer f19 = this.currentScore.f();
            kotlin.jvm.internal.f0.m(f19);
            int intValue2 = f19.intValue();
            ConnectionIpInfoResult connectionIpInfo = this.cloudRepo.getConnectionIpInfo();
            if (connectionIpInfo != null) {
                str2 = connectionIpInfo.getRegion();
            }
            k10.v(a.b.f66008n, "ActionTestSucceeded", gson.z(new GASpeedTestResult(i10, valueOf, valueOf2, i11, intValue2, currentTimeMillis, str2, q.g(this.context))));
        }
    }

    /* access modifiers changed from: private */
    public static final void pingObserver$lambda$0(SpeedTestViewModel speedTestViewModel, PingResult pingResult) {
        f0<String> f0Var;
        String str;
        kotlin.jvm.internal.f0.p(speedTestViewModel, "this$0");
        speedTestViewModel.pingResultList.add(pingResult);
        int i10 = 0;
        if (speedTestViewModel.pingResultList.size() > 10) {
            speedTestViewModel.pingResultList.remove(0);
        }
        Iterator<PingResult> it2 = speedTestViewModel.pingResultList.iterator();
        float f10 = 0.0f;
        while (it2.hasNext()) {
            PingResult next = it2.next();
            Boolean success = next.getSuccess();
            kotlin.jvm.internal.f0.o(success, "pingResult.success");
            if (success.booleanValue()) {
                Float rtt = next.getRtt();
                kotlin.jvm.internal.f0.o(rtt, "pingResult.rtt");
                f10 += rtt.floatValue();
                i10++;
            }
        }
        if (i10 > 0) {
            float f11 = f10 / ((float) i10);
            speedTestViewModel.avgPing = f11;
            f0Var = speedTestViewModel.avgPingStr;
            str = g.f54651a.a(f11, speedTestViewModel.context);
        } else {
            f0Var = speedTestViewModel.avgPingStr;
            str = speedTestViewModel.getString(c.r.tools_ping_timeout);
        }
        f0Var.q(str);
    }

    private final void saveHistory(SpeedTestRecord speedTestRecord) {
        CoroutineLaunchExtensionKt.m(v0.a(this), new SpeedTestViewModel$saveHistory$1(this, speedTestRecord, (kotlin.coroutines.c<? super SpeedTestViewModel$saveHistory$1>) null), (l) null, 2, (Object) null);
    }

    private final void showSpeed(SpeedTestType speedTestType) {
        float f10;
        f0<Float> f0Var;
        int i10 = WhenMappings.$EnumSwitchMapping$1[speedTestType.ordinal()];
        if (i10 == 1) {
            f10 = getAvgSpeed(this.downloadResultList);
            this.speedValue.n(Float.valueOf(f10));
            f0Var = this.downloadSpeed;
        } else if (i10 == 2) {
            f10 = getAvgSpeed(this.uploadResultList);
            this.speedValue.n(Float.valueOf(f10));
            f0Var = this.uploadSpeed;
        } else {
            return;
        }
        f0Var.n(Float.valueOf(f10));
    }

    private final void startPingTest(String str) {
        this.pingResultList.clear();
        PingSetting pingSetting = new PingSetting(str, Integer.MAX_VALUE);
        pingSetting.setPeriod(Float.valueOf(1.0f));
        pingSetting.setPayloadSize(32);
        getPingModule().m(pingSetting);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0021, code lost:
        if (r4 == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002e, code lost:
        if (r4 == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0034, code lost:
        r1 = r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void updateSpeed(com.tplink.base.entity.speed.SpeedTestStatue r4, java.lang.Double r5) {
        /*
            r3 = this;
            int[] r0 = com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L_0x0045
            r1 = 2
            if (r4 == r1) goto L_0x0039
            r5 = 3
            r1 = 0
            java.lang.String r2 = "testFinishBlock"
            if (r4 == r5) goto L_0x0024
            r5 = 4
            if (r4 == r5) goto L_0x0018
            goto L_0x0053
        L_0x0018:
            boolean r4 = r3.isTesting
            if (r4 == 0) goto L_0x0053
            r3.onTestFinish(r0)
            gm.a<kotlin.d1> r4 = r3.testFinishBlock
            if (r4 != 0) goto L_0x0034
            goto L_0x0030
        L_0x0024:
            boolean r4 = r3.isTesting
            if (r4 == 0) goto L_0x0053
            r4 = 0
            r3.onTestFinish(r4)
            gm.a<kotlin.d1> r4 = r3.testFinishBlock
            if (r4 != 0) goto L_0x0034
        L_0x0030:
            kotlin.jvm.internal.f0.S(r2)
            goto L_0x0035
        L_0x0034:
            r1 = r4
        L_0x0035:
            r1.invoke()
            goto L_0x0053
        L_0x0039:
            boolean r4 = r3.isTesting
            if (r4 == 0) goto L_0x0053
            androidx.databinding.ObservableArrayList<java.lang.Double> r4 = r3.uploadResultList
            r4.add(r5)
            com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel$SpeedTestType r4 = com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel.SpeedTestType.UPLOAD
            goto L_0x0050
        L_0x0045:
            boolean r4 = r3.isTesting
            if (r4 == 0) goto L_0x0053
            androidx.databinding.ObservableArrayList<java.lang.Double> r4 = r3.downloadResultList
            r4.add(r5)
            com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel$SpeedTestType r4 = com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel.SpeedTestType.DOWNLOAD
        L_0x0050:
            r3.showSpeed(r4)
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel.updateSpeed(com.tplink.base.entity.speed.SpeedTestStatue, java.lang.Double):void");
    }

    @NotNull
    public final f0<Boolean> getAnimViewVisible() {
        return this.animViewVisible;
    }

    public final float getAvgPing() {
        return this.avgPing;
    }

    @NotNull
    public final f0<String> getAvgPingStr() {
        return this.avgPingStr;
    }

    @NotNull
    public final f0<Integer> getBestScore() {
        return this.bestScore;
    }

    public final int getCoinCount() {
        return this.coinCount;
    }

    @NotNull
    public final f0<Integer> getCurrentScore() {
        return this.currentScore;
    }

    @NotNull
    public final ObservableArrayList<Double> getDownloadResultList() {
        return this.downloadResultList;
    }

    @NotNull
    public final f0<Float> getDownloadSpeed() {
        return this.downloadSpeed;
    }

    public final boolean getFirstEnter() {
        return this.firstEnter;
    }

    public final void getIsFirstEnter() {
        this.firstEnter = this.storageRepo.getIsFirstEnteredSpeedTest();
    }

    @Nullable
    public final i getSelectedServer() {
        return this.selectedServer;
    }

    @NotNull
    public final String getServerDetail() {
        return this.serverDetail;
    }

    @NotNull
    public final ArrayList<SpeedTestServerSimpleItem> getServerItemList() {
        return this.serverItemList;
    }

    @NotNull
    public final ArrayList<i> getServerList() {
        return this.serverList;
    }

    @NotNull
    public final String getServerName() {
        return this.serverName;
    }

    @NotNull
    public final f0<Boolean> getShowGameResult() {
        return this.showGameResult;
    }

    @NotNull
    public final f0<Boolean> getShowScoreTvGroup() {
        return this.showScoreTvGroup;
    }

    @NotNull
    public final f0<Boolean> getShowTestingBg() {
        return this.showTestingBg;
    }

    @NotNull
    public final f0<Float> getSpeedValue() {
        return this.speedValue;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final f0<Integer> getTestServerLayoutStatus() {
        return this.testServerLayoutStatus;
    }

    @NotNull
    public final ObservableArrayList<Double> getUploadResultList() {
        return this.uploadResultList;
    }

    @NotNull
    public final f0<Float> getUploadSpeed() {
        return this.uploadSpeed;
    }

    @NotNull
    public final f0<Boolean> getWifiConnect() {
        return this.wifiConnect;
    }

    public final void getWifiInfo(boolean z10) {
        if (!wiFiConnected()) {
            this.testServerLayoutStatus.q(0);
            this.wifiName = getString(c.r.tools_network_scanner_no_wifi_connected);
            stopTest();
            f0<Boolean> f0Var = this.showTestingBg;
            Boolean bool = Boolean.FALSE;
            f0Var.q(bool);
            this.showScoreTvGroup.q(bool);
            this.avgPingStr.q("-");
            this.wifiConnect.q(bool);
        } else if (z10) {
            CoroutineLaunchExtensionKt.l(v0.a(this), new SpeedTestViewModel$getWifiInfo$1(this, (kotlin.coroutines.c<? super SpeedTestViewModel$getWifiInfo$1>) null), new SpeedTestViewModel$getWifiInfo$2(this));
        } else {
            this.testServerLayoutStatus.q(0);
            this.wifiName = getString(c.r.tools_network_scanner_no_wifi_connected);
            f0<Boolean> f0Var2 = this.wifiConnect;
            Boolean bool2 = Boolean.FALSE;
            f0Var2.q(bool2);
            stopTest();
            this.showTestingBg.q(bool2);
            this.showScoreTvGroup.q(bool2);
            this.avgPingStr.q("-");
        }
    }

    @NotNull
    public final String getWifiName() {
        return this.wifiName;
    }

    public final void initData(@NotNull gm.a<d1> aVar) {
        kotlin.jvm.internal.f0.p(aVar, "finishBlock");
        this.testFinishBlock = aVar;
        this.speedModule = new m(this.context);
        initPingModule();
        checkWifiAvailable(new SpeedTestViewModel$initData$1(this), new SpeedTestViewModel$initData$2(this));
    }

    public final boolean isMuted() {
        return this.isMuted;
    }

    public final boolean isTesting() {
        return this.isTesting;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        getPingModule().j().o(this.pingObserver);
    }

    public final void setAvgPing(float f10) {
        this.avgPing = f10;
    }

    public final void setCoinCount(int i10) {
        this.coinCount = i10;
    }

    public final void setEnterSpeedTest() {
        this.storageRepo.setEnterSpeedTest();
    }

    public final void setFirstEnter(boolean z10) {
        this.firstEnter = z10;
    }

    public final void setMuted(boolean z10) {
        this.isMuted = z10;
    }

    public final void setSelectedServer(@Nullable i iVar) {
        this.selectedServer = iVar;
    }

    public final void setServer(@NotNull i iVar) {
        kotlin.jvm.internal.f0.p(iVar, "server");
        this.selectedServer = iVar;
        this.serverName = (String) StringsKt__StringsKt.T4(iVar.g(), new String[]{b.f17338h}, false, 0, 6, (Object) null).get(0);
        s0 s0Var = s0.f92571a;
        String format = String.format("%s, %s", Arrays.copyOf(new Object[]{iVar.f().e(), iVar.f().f()}, 2));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        this.serverDetail = format;
        this.testServerLayoutStatus.n(1);
    }

    public final void setServerDetail(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.serverDetail = str;
    }

    public final void setServerName(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.serverName = str;
    }

    public final void setSpeedTestMuteSetting(boolean z10) {
        this.storageRepo.saveSpeedTestMuteSetting(z10);
    }

    public final void setStartTime(long j10) {
        this.startTime = j10;
    }

    public final void setTesting(boolean z10) {
        this.isTesting = z10;
    }

    public final void setWifiName(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.wifiName = str;
    }

    public final void startSpeedTest() {
        i iVar = this.selectedServer;
        if (iVar != null) {
            getPingModule().o();
            NDTTestImpl nDTTestImpl = this.ndtTestImpl;
            if (nDTTestImpl != null) {
                nDTTestImpl.stopTest();
            }
            this.isTesting = true;
            f0<Boolean> f0Var = this.showTestingBg;
            Boolean bool = Boolean.TRUE;
            f0Var.q(bool);
            this.showScoreTvGroup.q(bool);
            this.currentScore.q(0);
            this.downloadResultList.clear();
            this.uploadResultList.clear();
            this.uploadSpeed.q(Float.valueOf(1.0f));
            this.downloadSpeed.q(Float.valueOf(0.0f));
            this.avgPing = 0.0f;
            this.speedValue.q(Float.valueOf(0.0f));
            this.startTime = System.currentTimeMillis();
            startPingTest(getPingUrl(iVar.g()));
            NDTTestImpl nDTTestImpl2 = this.ndtTestImpl;
            if (nDTTestImpl2 != null) {
                nDTTestImpl2.getSpeedTestServerAndStart();
            }
        }
    }

    public final void stopTest() {
        this.isTesting = false;
        getPingModule().o();
        NDTTestImpl nDTTestImpl = this.ndtTestImpl;
        if (nDTTestImpl != null) {
            nDTTestImpl.stopTest();
        }
    }
}
