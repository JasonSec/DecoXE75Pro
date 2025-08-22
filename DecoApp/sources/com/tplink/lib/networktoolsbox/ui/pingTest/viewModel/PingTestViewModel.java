package com.tplink.lib.networktoolsbox.ui.pingTest.viewModel;

import android.app.Application;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import androidx.lifecycle.x;
import com.google.gson.Gson;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.entity.ping.PingSetting;
import com.tplink.base.util.WifiUtil;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.repository.StorageRepository;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAPingResult;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestRecord;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestSetting;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import ec.a;
import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import up.a;
import vd.b;

@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00012\u00020\u0001:\u0002\u0001B\u001c\u0012\u0007\u0010\u0001\u001a\u00020<\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002J-\u0010\u0013\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000eH\u0002J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000eH\u0002J\b\u0010\u001a\u001a\u00020\u0006H\u0002J\b\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0002J\u0006\u0010$\u001a\u00020\u0006J\u000e\u0010%\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010&\u001a\u00020\u0006J\u0006\u0010'\u001a\u00020\u0006J\u0006\u0010(\u001a\u00020\u0002J\u0006\u0010)\u001a\u00020\u0002J\u0006\u0010*\u001a\u00020\u0002J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0016\u001a\u00020\u0002J\u0006\u0010+\u001a\u00020\u0006J\u0006\u0010,\u001a\u00020\u0006J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020-J\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0/J\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0/J\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0/J\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e0/J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0/J\u0014\u00106\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000e0\u000e0/J\u0014\u00107\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000e0\u000e0/J\u0014\u00108\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000e0\u000e0/J\u0014\u00109\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000e0\u000e0/J\u0014\u0010:\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00020\u00020/J\u0014\u0010;\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00020\u00020/R\u0014\u0010=\u001a\u00020<8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020?8BX\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0006¢\u0006\f\n\u0004\bW\u0010T\u001a\u0004\bX\u0010VR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0/8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010YR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000e0/8\u0002X\u0004¢\u0006\u0006\n\u0004\bZ\u0010YR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u000e0/8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010YR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000e0/8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010YR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u000e0/8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010YR\"\u0010^\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000e0\u000e0/8\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010YR\"\u0010_\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000e0\u000e0/8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010YR\"\u0010`\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000e0\u000e0/8\u0002X\u0004¢\u0006\u0006\n\u0004\b`\u0010YR\"\u0010a\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000e0\u000e0/8\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010YR\"\u0010b\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00020\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010YR\"\u0010c\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00020\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\bc\u0010YR\"\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010\u0012\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010d\u001a\u0004\bi\u0010f\"\u0004\bj\u0010hR\"\u0010k\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bk\u0010m\"\u0004\bn\u0010oR\"\u0010p\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bp\u0010l\u001a\u0004\bp\u0010m\"\u0004\bq\u0010oR$\u0010r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\br\u0010d\u001a\u0004\bs\u0010f\"\u0004\bt\u0010hR\"\u0010v\u001a\u00020u8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\"\u0010|\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b|\u0010d\u001a\u0004\b}\u0010f\"\u0004\b~\u0010hR$\u0010\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u0010l\u001a\u0005\b\u0001\u0010m\"\u0005\b\u0001\u0010oR&\u0010\u0001\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010l\u001a\u0005\b\u0001\u0010m\"\u0005\b\u0001\u0010oR\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010dR\u0019\u0010\u0001\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010lR\u0018\u0010\u0001\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010lR\u001a\u0010\u0001\u001a\u00020\u000e8\u0006¢\u0006\u000e\n\u0005\b\u0001\u0010d\u001a\u0005\b\u0001\u0010fR\u001a\u0010\u0001\u001a\u00020\u000e8\u0006¢\u0006\u000e\n\u0005\b\u0001\u0010d\u001a\u0005\b\u0001\u0010fR\u001e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020R0\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020R0\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "", "isWiFiConnected", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lkotlin/d1;", "observeIPv4PingResult", "observeIPv6PingResult", "handlePingResult", "handleIPv6PingResult", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/model/PingTestSetting;", "pingTestSetting", "savePingTestSetting", "", "targetHost", "", "sendInterval", "packetSize", "startPingTest", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "url", "isUrlValid", "ip", "getIPInfo", "getIPv6Info", "savePingResult", "saveIPv6PingResult", "", "ping", "pingToStr", "packetLost", "packetLossToStr", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/model/PingTestRecord;", "pingTestRecord", "savePingTestHistory", "getNetInfo", "initPingModule", "resetToDefaultPingTestSetting", "getPingTestSettings", "checkSendIntervalValid", "checkPacketSizeValid", "saveCurrentPingTestSetting", "stopPingTest", "stopIPv6PingTest", "Landroidx/lifecycle/LiveData;", "getPingError", "Landroidx/lifecycle/f0;", "getTargetHost", "getPingIP", "getIpv6PingIP", "getIpLocation", "getIpIsp", "kotlin.jvm.PlatformType", "getAverageRTT", "getIpv6AverageRTT", "getPacketLoss", "getIpv6PacketLoss", "getShowInvalidUrlWarning", "getShowGateWay", "Landroid/app/Application;", "context", "Landroid/app/Application;", "Lcom/tplink/base/module/c;", "pingModule$delegate", "Lkotlin/p;", "getPingModule", "()Lcom/tplink/base/module/c;", "pingModule", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "wifiRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "storageRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "dataBaseStorageRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "cloudRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "Landroidx/databinding/ObservableArrayList;", "Lcom/tplink/base/entity/ping/PingResult;", "pingResultArray", "Landroidx/databinding/ObservableArrayList;", "getPingResultArray", "()Landroidx/databinding/ObservableArrayList;", "ipv6PingResultArray", "getIpv6PingResultArray", "Landroidx/lifecycle/f0;", "pingIP", "ipv6PingIP", "ipLocation", "ipISP", "averageRTT", "ipv6AverageRTT", "packetLoss", "ipv6PacketLoss", "showInvalidUrlWarning", "showGateway", "Ljava/lang/String;", "getSendInterval", "()Ljava/lang/String;", "setSendInterval", "(Ljava/lang/String;)V", "getPacketSize", "setPacketSize", "isTesting", "Z", "()Z", "setTesting", "(Z)V", "isIPv6Testing", "setIPv6Testing", "gateway", "getGateway", "setGateway", "", "startTime", "J", "getStartTime", "()J", "setStartTime", "(J)V", "targetType", "getTargetType", "setTargetType", "finishTest", "getFinishTest", "setFinishTest", "ipv6FinishTest", "getIpv6FinishTest", "setIpv6FinishTest", "pingHost", "averageRTTNum", "F", "ipv6AverageRTTNum", "shouldQueryIPInfo", "shouldQueryIPv6Info", "invalidSendInterval", "getInvalidSendInterval", "invalidPacketSize", "getInvalidPacketSize", "Ljava/util/ArrayList;", "pingResultList", "Ljava/util/ArrayList;", "ipv6PingResultList", "failedCount", "I", "ipv6FailedCount", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PingTestViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    private static final int DEFAULT_PACKET_SIZE = 32;
    private static final int DEFAULT_SEND_INTERVAL = 1;
    private static final int MAX_FAILED_COUNT = 11;
    private static final int MAX_PING_COUNT = 11;
    private static final int MAX_SHOW_COUNT = 11;
    @NotNull
    public static final String PING_TEST_HISTORY_TYPE = "ping_test_history";
    @NotNull
    private final f0<String> averageRTT = new f0<>("-");
    private float averageRTTNum;
    /* access modifiers changed from: private */
    @NotNull
    public final CloudRepository cloudRepo = ((CloudRepository) getKoin().y().t(n0.d(CloudRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final Application context;
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository dataBaseStorageRepository = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (a) null, (gm.a<tp.a>) null));
    private int failedCount;
    private boolean finishTest;
    @Nullable
    private String gateway;
    @NotNull
    private final String invalidPacketSize;
    @NotNull
    private final String invalidSendInterval;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<String> ipISP = new f0<>();
    /* access modifiers changed from: private */
    @NotNull
    public final f0<String> ipLocation = new f0<>();
    @NotNull
    private final f0<String> ipv6AverageRTT = new f0<>("-");
    private float ipv6AverageRTTNum;
    private int ipv6FailedCount;
    private boolean ipv6FinishTest;
    @NotNull
    private final f0<String> ipv6PacketLoss = new f0<>("-");
    @NotNull
    private final f0<String> ipv6PingIP = new f0<>();
    @NotNull
    private final ObservableArrayList<PingResult> ipv6PingResultArray = new ObservableArrayList<>();
    @NotNull
    private final ArrayList<PingResult> ipv6PingResultList;
    private boolean isIPv6Testing;
    private boolean isTesting;
    @NotNull
    private final f0<String> packetLoss = new f0<>("-");
    @NotNull
    private String packetSize;
    @Nullable
    private String pingHost;
    @NotNull
    private final f0<String> pingIP = new f0<>();
    @NotNull
    private final p pingModule$delegate = r.a(PingTestViewModel$pingModule$2.INSTANCE);
    @NotNull
    private final ObservableArrayList<PingResult> pingResultArray = new ObservableArrayList<>();
    @NotNull
    private final ArrayList<PingResult> pingResultList;
    @NotNull
    private String sendInterval;
    private boolean shouldQueryIPInfo;
    private boolean shouldQueryIPv6Info;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Boolean> showGateway;
    @NotNull
    private final f0<Boolean> showInvalidUrlWarning;
    private long startTime;
    /* access modifiers changed from: private */
    @NotNull
    public final StorageRepository storageRepository = ((StorageRepository) getKoin().y().t(n0.d(StorageRepository.class), (a) null, (gm.a<tp.a>) null));
    @NotNull
    private final f0<String> targetHost = new f0<>();
    @NotNull
    private String targetType;
    /* access modifiers changed from: private */
    @NotNull
    public final WifiRepository wifiRepo = ((WifiRepository) getKoin().y().t(n0.d(WifiRepository.class), (a) null, (gm.a<tp.a>) null));

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestViewModel$Companion;", "", "()V", "DEFAULT_PACKET_SIZE", "", "DEFAULT_SEND_INTERVAL", "MAX_FAILED_COUNT", "MAX_PING_COUNT", "MAX_SHOW_COUNT", "PING_TEST_HISTORY_TYPE", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PingTestViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        this.context = application;
        Boolean bool = Boolean.FALSE;
        this.showInvalidUrlWarning = new f0<>(bool);
        this.showGateway = new f0<>(bool);
        this.sendInterval = TerminalMeta.ANDROID;
        this.packetSize = "32";
        this.targetType = "custom";
        this.averageRTTNum = -1.0f;
        this.ipv6AverageRTTNum = -1.0f;
        s0 s0Var = s0.f92571a;
        int i10 = c.r.tools_common_invalid_integer_warning;
        String format = String.format(getString(i10), Arrays.copyOf(new Object[]{1, 9}, 2));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        this.invalidSendInterval = format;
        String format2 = String.format(getString(i10), Arrays.copyOf(new Object[]{1, 9999}, 2));
        kotlin.jvm.internal.f0.o(format2, "format(format, *args)");
        this.invalidPacketSize = format2;
        this.pingResultList = new ArrayList<>();
        this.ipv6PingResultList = new ArrayList<>();
        getPingTestSettings();
    }

    private final void getIPInfo(String str) {
        boolean z10 = true;
        if (!(str.length() == 0)) {
            this.shouldQueryIPInfo = false;
            if (str.length() <= 0) {
                z10 = false;
            }
            if (z10) {
                this.pingIP.n(str);
            }
            CoroutineLaunchExtensionKt.m(v0.a(this), new PingTestViewModel$getIPInfo$1(this, str, (kotlin.coroutines.c<? super PingTestViewModel$getIPInfo$1>) null), (l) null, 2, (Object) null);
        }
    }

    private final void getIPv6Info(String str) {
        boolean z10 = true;
        if (!(str.length() == 0)) {
            this.shouldQueryIPv6Info = false;
            if (str.length() <= 0) {
                z10 = false;
            }
            if (z10) {
                this.ipv6PingIP.n(str);
            }
            CoroutineLaunchExtensionKt.m(v0.a(this), new PingTestViewModel$getIPv6Info$1(this, str, (kotlin.coroutines.c<? super PingTestViewModel$getIPv6Info$1>) null), (l) null, 2, (Object) null);
        }
    }

    private final com.tplink.base.module.c getPingModule() {
        return (com.tplink.base.module.c) this.pingModule$delegate.getValue();
    }

    private final void handleIPv6PingResult() {
        Iterator<PingResult> it2 = this.ipv6PingResultList.iterator();
        float f10 = 0.0f;
        float f11 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        while (it2.hasNext()) {
            int i12 = i11 + 1;
            PingResult next = it2.next();
            if (i11 > 0) {
                Boolean success = next.getSuccess();
                kotlin.jvm.internal.f0.o(success, "pingResult.success");
                if (success.booleanValue()) {
                    Float rtt = next.getRtt();
                    kotlin.jvm.internal.f0.o(rtt, "pingResult.rtt");
                    f11 += rtt.floatValue();
                    i10++;
                }
            }
            i11 = i12;
        }
        if (i10 > 0) {
            f10 = f11 / ((float) i10);
            this.ipv6AverageRTTNum = f10;
            this.ipv6AverageRTT.q(pingToStr(f10));
        } else {
            this.ipv6AverageRTTNum = -1.0f;
            this.ipv6AverageRTT.q(getString(c.r.tools_ping_timeout));
        }
        int size = this.ipv6PingResultList.size() - 1;
        this.ipv6PacketLoss.q(packetLossToStr((((float) (size - i10)) / ((float) size)) * ((float) 100)));
        this.isIPv6Testing = false;
        saveIPv6PingResult();
        long currentTimeMillis = System.currentTimeMillis() - this.startTime;
        sk.c k10 = sk.c.k();
        Gson gson = new Gson();
        int i13 = (int) f10;
        String f12 = this.ipv6PacketLoss.f();
        kotlin.jvm.internal.f0.m(f12);
        k10.v(a.b.f66006l, "ActionTestSucceeded", gson.z(new GAPingResult(i13, f12, this.targetType, currentTimeMillis)));
    }

    private final void handlePingResult() {
        Iterator<PingResult> it2 = this.pingResultList.iterator();
        float f10 = 0.0f;
        float f11 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        while (it2.hasNext()) {
            int i12 = i11 + 1;
            PingResult next = it2.next();
            if (i11 > 0) {
                Boolean success = next.getSuccess();
                kotlin.jvm.internal.f0.o(success, "pingResult.success");
                if (success.booleanValue()) {
                    Float rtt = next.getRtt();
                    kotlin.jvm.internal.f0.o(rtt, "pingResult.rtt");
                    f11 += rtt.floatValue();
                    i10++;
                }
            }
            i11 = i12;
        }
        if (i10 > 0) {
            f10 = f11 / ((float) i10);
            this.averageRTTNum = f10;
            this.averageRTT.q(pingToStr(f10));
        } else {
            this.averageRTTNum = -1.0f;
            this.averageRTT.q(getString(c.r.tools_ping_timeout));
        }
        int size = this.pingResultList.size() - 1;
        this.packetLoss.q(packetLossToStr((((float) (size - i10)) / ((float) size)) * ((float) 100)));
        this.isTesting = false;
        savePingResult();
        long currentTimeMillis = System.currentTimeMillis() - this.startTime;
        sk.c k10 = sk.c.k();
        Gson gson = new Gson();
        int i13 = (int) f10;
        String f12 = this.packetLoss.f();
        kotlin.jvm.internal.f0.m(f12);
        k10.v(a.b.f66006l, "ActionTestSucceeded", gson.z(new GAPingResult(i13, f12, this.targetType, currentTimeMillis)));
    }

    /* access modifiers changed from: private */
    public static final void initPingModule$lambda$0(PingResult[] pingResultArr) {
    }

    private final boolean isUrlValid(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Pattern compile = Pattern.compile("^(http(s)?://)?(www\\.)?[a-zA-Z0-9][-a-zA-Z0-9]{0,62}(\\.[a-zA-Z0-9][-a-zA-Z0-9]{0,62})+(:\\d+)*(/.*)*$");
        kotlin.jvm.internal.f0.o(compile, "compile(regex)");
        Matcher matcher = compile.matcher(str);
        kotlin.jvm.internal.f0.o(matcher, "pattern.matcher(url)");
        return matcher.find();
    }

    private final boolean isWiFiConnected() {
        return WifiUtil.W(getApplication()) && WifiUtil.X(getApplication());
    }

    private final void observeIPv4PingResult(x xVar) {
        getPingModule().j().j(xVar, new b(this));
    }

    /* access modifiers changed from: private */
    public static final void observeIPv4PingResult$lambda$1(PingTestViewModel pingTestViewModel, PingResult pingResult) {
        kotlin.jvm.internal.f0.p(pingTestViewModel, "this$0");
        Boolean success = pingResult.getSuccess();
        kotlin.jvm.internal.f0.o(success, "it.success");
        if (success.booleanValue()) {
            pingTestViewModel.failedCount = 0;
        } else {
            int i10 = pingTestViewModel.failedCount + 1;
            pingTestViewModel.failedCount = i10;
            if (i10 == 11) {
                pingTestViewModel.stopPingTest();
            }
        }
        pingTestViewModel.pingResultArray.add(pingResult);
        if (pingTestViewModel.pingResultArray.size() > 11) {
            pingTestViewModel.pingResultArray.remove(0);
        }
        pingTestViewModel.pingResultList.add(pingResult);
        if (pingTestViewModel.shouldQueryIPInfo) {
            String targetHost2 = pingResult.getTargetHost();
            kotlin.jvm.internal.f0.o(targetHost2, "it.targetHost");
            pingTestViewModel.getIPInfo(targetHost2);
        }
        if (pingTestViewModel.pingResultList.size() == 11) {
            pingTestViewModel.finishTest = true;
            pingTestViewModel.handlePingResult();
        }
    }

    private final void observeIPv6PingResult(x xVar) {
        getPingModule().h().j(xVar, new a(this));
    }

    /* access modifiers changed from: private */
    public static final void observeIPv6PingResult$lambda$2(PingTestViewModel pingTestViewModel, PingResult pingResult) {
        kotlin.jvm.internal.f0.p(pingTestViewModel, "this$0");
        Boolean success = pingResult.getSuccess();
        kotlin.jvm.internal.f0.o(success, "it.success");
        if (success.booleanValue()) {
            pingTestViewModel.ipv6FailedCount = 0;
        } else {
            int i10 = pingTestViewModel.ipv6FailedCount + 1;
            pingTestViewModel.ipv6FailedCount = i10;
            if (i10 == 11) {
                pingTestViewModel.stopIPv6PingTest();
            }
        }
        pingTestViewModel.ipv6PingResultArray.add(pingResult);
        if (pingTestViewModel.ipv6PingResultArray.size() > 11) {
            pingTestViewModel.ipv6PingResultArray.remove(0);
        }
        pingTestViewModel.ipv6PingResultList.add(pingResult);
        if (pingTestViewModel.shouldQueryIPv6Info) {
            String url = pingResult.getUrl();
            kotlin.jvm.internal.f0.o(url, "it.url");
            pingTestViewModel.getIPv6Info(url);
        }
        if (pingTestViewModel.ipv6PingResultList.size() == 11) {
            pingTestViewModel.ipv6FinishTest = true;
            pingTestViewModel.handleIPv6PingResult();
        }
    }

    private final String packetLossToStr(float f10) {
        String format;
        if (f10 == 100.0f) {
            s0 s0Var = s0.f92571a;
            format = String.format("%.0f %%", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
        } else {
            if (f10 == 0.0f) {
                s0 s0Var2 = s0.f92571a;
                format = String.format("%.2f %%", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
            } else {
                s0 s0Var3 = s0.f92571a;
                format = String.format("%.1f %%", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
            }
        }
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        return format;
    }

    private final String pingToStr(float f10) {
        if (f10 <= 0.0f) {
            return getString(c.r.tools_ping_timeout);
        }
        s0 s0Var = s0.f92571a;
        String format = String.format("%.0f ms", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        return format;
    }

    private final void saveIPv6PingResult() {
        if (this.ipv6PingResultList.size() == 11) {
            String str = this.pingHost;
            float f10 = this.ipv6AverageRTTNum;
            String f11 = this.ipv6PacketLoss.f();
            if (str != null && f11 != null) {
                savePingTestHistory(getPingModule().i().f() == null ? new PingTestRecord(this.startTime, str, f10, f11, getString(c.r.tools_common_ipv6), Boolean.FALSE) : new PingTestRecord(this.startTime, str, f10, f11, getString(c.r.tools_common_ipv6), Boolean.TRUE));
            }
        }
    }

    private final void savePingResult() {
        if (this.pingResultList.size() == 11) {
            String str = this.pingHost;
            float f10 = this.averageRTTNum;
            String f11 = this.packetLoss.f();
            if (str != null && f11 != null) {
                savePingTestHistory(new PingTestRecord(1 + this.startTime, str, f10, f11, getString(c.r.tools_common_ipv4), Boolean.TRUE));
            }
        }
    }

    private final void savePingTestHistory(PingTestRecord pingTestRecord) {
        CoroutineLaunchExtensionKt.m(v0.a(this), new PingTestViewModel$savePingTestHistory$1(this, pingTestRecord, (kotlin.coroutines.c<? super PingTestViewModel$savePingTestHistory$1>) null), (l) null, 2, (Object) null);
    }

    private final boolean savePingTestSetting(PingTestSetting pingTestSetting) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        CoroutineLaunchExtensionKt.m(v0.a(this), new PingTestViewModel$savePingTestSetting$1(booleanRef, this, pingTestSetting, (kotlin.coroutines.c<? super PingTestViewModel$savePingTestSetting$1>) null), (l) null, 2, (Object) null);
        return booleanRef.element;
    }

    private final void startPingTest(String str, Integer num, Integer num2) {
        this.isTesting = true;
        this.isIPv6Testing = true;
        this.failedCount = 0;
        this.ipv6FailedCount = 0;
        this.pingResultArray.clear();
        this.ipv6PingResultArray.clear();
        this.pingResultList.clear();
        this.ipv6PingResultList.clear();
        this.shouldQueryIPInfo = true;
        this.shouldQueryIPv6Info = true;
        this.pingHost = str;
        PingSetting pingSetting = new PingSetting(str, 11);
        pingSetting.setPeriod(num != null ? Float.valueOf((float) num.intValue()) : null);
        pingSetting.setPayloadSize(num2);
        this.startTime = Calendar.getInstance().getTimeInMillis();
        getPingModule().m(pingSetting);
    }

    public final boolean checkPacketSizeValid() {
        try {
            int parseInt = Integer.parseInt(this.packetSize);
            return 1 <= parseInt && parseInt < 10000;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final boolean checkSendIntervalValid() {
        try {
            int parseInt = Integer.parseInt(this.sendInterval);
            return 1 <= parseInt && parseInt < 10;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @NotNull
    public final f0<String> getAverageRTT() {
        return this.averageRTT;
    }

    public final boolean getFinishTest() {
        return this.finishTest;
    }

    @Nullable
    public final String getGateway() {
        return this.gateway;
    }

    @NotNull
    public final String getInvalidPacketSize() {
        return this.invalidPacketSize;
    }

    @NotNull
    public final String getInvalidSendInterval() {
        return this.invalidSendInterval;
    }

    @NotNull
    public final f0<String> getIpIsp() {
        return this.ipISP;
    }

    @NotNull
    public final f0<String> getIpLocation() {
        return this.ipLocation;
    }

    @NotNull
    public final f0<String> getIpv6AverageRTT() {
        return this.ipv6AverageRTT;
    }

    public final boolean getIpv6FinishTest() {
        return this.ipv6FinishTest;
    }

    @NotNull
    public final f0<String> getIpv6PacketLoss() {
        return this.ipv6PacketLoss;
    }

    @NotNull
    public final f0<String> getIpv6PingIP() {
        return this.ipv6PingIP;
    }

    @NotNull
    public final ObservableArrayList<PingResult> getIpv6PingResultArray() {
        return this.ipv6PingResultArray;
    }

    public final void getNetInfo() {
        if (isWiFiConnected()) {
            CoroutineLaunchExtensionKt.m(v0.a(this), new PingTestViewModel$getNetInfo$1(this, (kotlin.coroutines.c<? super PingTestViewModel$getNetInfo$1>) null), (l) null, 2, (Object) null);
        } else {
            this.showGateway.q(Boolean.FALSE);
        }
    }

    @NotNull
    public final f0<String> getPacketLoss() {
        return this.packetLoss;
    }

    @NotNull
    public final String getPacketSize() {
        return this.packetSize;
    }

    @NotNull
    public final LiveData<Boolean> getPingError() {
        LiveData<Boolean> i10 = getPingModule().i();
        kotlin.jvm.internal.f0.o(i10, "pingModule.pingError");
        return i10;
    }

    @NotNull
    public final f0<String> getPingIP() {
        return this.pingIP;
    }

    @NotNull
    public final ObservableArrayList<PingResult> getPingResultArray() {
        return this.pingResultArray;
    }

    public final void getPingTestSettings() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new PingTestViewModel$getPingTestSettings$1(this, (kotlin.coroutines.c<? super PingTestViewModel$getPingTestSettings$1>) null), (l) null, 2, (Object) null);
    }

    @NotNull
    public final String getSendInterval() {
        return this.sendInterval;
    }

    @NotNull
    public final f0<Boolean> getShowGateWay() {
        return this.showGateway;
    }

    @NotNull
    public final f0<Boolean> getShowInvalidUrlWarning() {
        return this.showInvalidUrlWarning;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final f0<String> getTargetHost() {
        return this.targetHost;
    }

    @NotNull
    public final String getTargetType() {
        return this.targetType;
    }

    public final void initPingModule(@NotNull x xVar) {
        kotlin.jvm.internal.f0.p(xVar, "lifecycleOwner");
        observeIPv4PingResult(xVar);
        observeIPv6PingResult(xVar);
        getPingModule().k().j(xVar, new c());
    }

    public final boolean isIPv6Testing() {
        return this.isIPv6Testing;
    }

    public final boolean isTesting() {
        return this.isTesting;
    }

    public final boolean isUrlValid() {
        boolean z10 = isUrlValid(this.targetHost.f()) || b.l(this.targetHost.f());
        this.showInvalidUrlWarning.q(Boolean.valueOf(!z10));
        return z10;
    }

    public final void resetToDefaultPingTestSetting() {
        this.sendInterval = TerminalMeta.ANDROID;
        this.packetSize = "32";
    }

    public final boolean saveCurrentPingTestSetting() {
        if (!checkSendIntervalValid() || !checkPacketSizeValid()) {
            return false;
        }
        return savePingTestSetting(new PingTestSetting(Integer.parseInt(this.sendInterval), Integer.parseInt(this.packetSize)));
    }

    public final void setFinishTest(boolean z10) {
        this.finishTest = z10;
    }

    public final void setGateway(@Nullable String str) {
        this.gateway = str;
    }

    public final void setIPv6Testing(boolean z10) {
        this.isIPv6Testing = z10;
    }

    public final void setIpv6FinishTest(boolean z10) {
        this.ipv6FinishTest = z10;
    }

    public final void setPacketSize(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.packetSize = str;
    }

    public final void setSendInterval(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.sendInterval = str;
    }

    public final void setStartTime(long j10) {
        this.startTime = j10;
    }

    public final void setTargetType(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.targetType = str;
    }

    public final void setTesting(boolean z10) {
        this.isTesting = z10;
    }

    public final void startPingTest(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "targetHost");
        startPingTest(str, Integer.valueOf(Integer.parseInt(this.sendInterval)), Integer.valueOf(Integer.parseInt(this.packetSize)));
    }

    public final void stopIPv6PingTest() {
        this.isIPv6Testing = false;
        getPingModule().n();
    }

    public final void stopPingTest() {
        this.isTesting = false;
        getPingModule().o();
    }
}
