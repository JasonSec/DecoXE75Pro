package com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import androidx.annotation.DrawableRes;
import androidx.core.app.FrameMetricsAggregator;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.google.gson.Gson;
import com.tplink.base.entity.wireless.wirelessdata.NetworkData;
import com.tplink.base.entity.wireless.wirelessdata.PingTestData;
import com.tplink.base.entity.wireless.wirelessdata.SafeData;
import com.tplink.base.entity.wireless.wirelessdata.SpeedData;
import com.tplink.base.entity.wireless.wirelessdata.SpeedRealtimeData;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceScanResult;
import com.tplink.base.module.q;
import com.tplink.base.module.w;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GANetworkInfo;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAPingData;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GASpeedData;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAWiFiDiagnosistic;
import com.tplink.lib.networktoolsbox.ui.monitor.model.AllSafeData;
import com.tplink.lib.networktoolsbox.ui.monitor.model.AllSpeedData;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ApData;
import com.tplink.lib.networktoolsbox.ui.monitor.model.Detail;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData;
import com.tplink.lib.networktoolsbox.ui.monitor.model.NetworkInfo;
import com.tplink.lib.networktoolsbox.ui.monitor.model.PingData;
import com.tplink.lib.networktoolsbox.ui.monitor.model.SignalData;
import com.tplink.lib.networktoolsbox.ui.monitor.model.WebpageData;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.model.ExamRating;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.b;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.c;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.d;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.e;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.f;
import ec.a;
import gm.l;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.d1;
import kotlin.j0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import up.a;

@Metadata(d1 = {"\u0000Ø\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 Â\u00012\u00020\u0001:\u0002Â\u0001B\u001c\u0012\u0007\u0010½\u0001\u001a\u00020g\u0012\b\u0010¿\u0001\u001a\u00030¾\u0001¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0002H\u0002J\u000e\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001e\u001a\u00020\u0002J\u0006\u0010\u001f\u001a\u00020\u0002J\u0006\u0010 \u001a\u00020\u0002J\u0006\u0010!\u001a\u00020\u0002J/\u0010(\u001a\u00020\u00022'\b\u0002\u0010'\u001a!\u0012\u0015\u0012\u0013\u0018\u00010#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0002\u0018\u00010\"J\u000e\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)J\u0006\u0010,\u001a\u00020\u0002J\u0006\u0010-\u001a\u00020\u0002J\u0006\u0010.\u001a\u00020\u0002J\u0006\u0010/\u001a\u00020\u0002J\u000e\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\nJ\u000e\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u00020\nJ\u0016\u00107\u001a\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`6J\u001c\u0010;\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010:0908J\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<08J\f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>J\f\u0010A\u001a\b\u0012\u0004\u0012\u00020?0>J\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B08J\f\u0010E\u001a\b\u0012\u0004\u0012\u00020D08J\f\u0010G\u001a\b\u0012\u0004\u0012\u00020F08J\f\u0010I\u001a\b\u0012\u0004\u0012\u00020H08J\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060>J\u0018\u0010K\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00040908J\u0014\u0010M\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b08J\u0014\u0010N\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b08J,\u0010O\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004 L*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u0001090908J\u0018\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\u001b0908J\u0014\u0010R\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b08J\u0014\u0010S\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b08J\u0014\u0010T\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b08J\u0014\u0010U\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b08J\u0014\u0010V\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b08J\u0014\u0010W\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b08J\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020X08J\f\u0010[\u001a\b\u0012\u0004\u0012\u00020?0ZJ\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020?0ZJ\f\u0010]\u001a\b\u0012\u0004\u0012\u00020?0ZR\u0014\u0010_\u001a\u00020^8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010e\u001a\u00020d8\u0002X\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010*\u001a\u00020g8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010hR\u0016\u0010i\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR$\u0010k\u001a\u0012\u0012\u0004\u0012\u00020\u000604j\b\u0012\u0004\u0012\u00020\u0006`68\u0002X\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010m\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\bm\u0010jR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020?0Z8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020?0Z8\u0002X\u0004¢\u0006\u0006\n\u0004\bp\u0010oR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020?0Z8\u0002X\u0004¢\u0006\u0006\n\u0004\bq\u0010oR&\u0010r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000409088\u0002X\u0004¢\u0006\u0006\n\u0004\br\u0010sR\"\u0010t\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b088\u0002X\u0004¢\u0006\u0006\n\u0004\bt\u0010sR\"\u0010u\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b088\u0002X\u0004¢\u0006\u0006\n\u0004\bu\u0010sR:\u0010v\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004 L*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010909088\u0002X\u0004¢\u0006\u0006\n\u0004\bv\u0010sR&\u0010w\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\u001b09088\u0002X\u0004¢\u0006\u0006\n\u0004\bw\u0010sR\"\u0010x\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b088\u0002X\u0004¢\u0006\u0006\n\u0004\bx\u0010sR\"\u0010y\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b088\u0002X\u0004¢\u0006\u0006\n\u0004\by\u0010sR\"\u0010z\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b088\u0002X\u0004¢\u0006\u0006\n\u0004\bz\u0010sR\"\u0010{\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b088\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010sR\"\u0010|\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b088\u0002X\u0004¢\u0006\u0006\n\u0004\b|\u0010sR\"\u0010}\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u001b0\u001b088\u0002X\u0004¢\u0006\u0006\n\u0004\b}\u0010sR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020X088\u0002X\u0004¢\u0006\u0006\n\u0004\b~\u0010sR\u001b\u0010\u0001\u001a\u0004\u0018\u000108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010jR\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010jR\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010jR+\u0010\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R!\u0010¢\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b \u0001\u0010¡\u0001R!\u0010§\u0001\u001a\u00030£\u00018BX\u0002¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R!\u0010¬\u0001\u001a\u00030¨\u00018BX\u0002¢\u0006\u0010\n\u0006\b©\u0001\u0010\u0001\u001a\u0006\bª\u0001\u0010«\u0001R!\u0010±\u0001\u001a\u00030­\u00018BX\u0002¢\u0006\u0010\n\u0006\b®\u0001\u0010\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R!\u0010¶\u0001\u001a\u00030²\u00018BX\u0002¢\u0006\u0010\n\u0006\b³\u0001\u0010\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R!\u0010»\u0001\u001a\u00030·\u00018BX\u0002¢\u0006\u0010\n\u0006\b¸\u0001\u0010\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R&\u0010¼\u0001\u001a\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`68\u0002X\u0004¢\u0006\u0007\n\u0005\b¼\u0001\u0010l¨\u0006Ã\u0001"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lkotlin/d1;", "getTestResult", "", "content", "", "drawable", "Landroid/text/SpannableString;", "getExamResultContentSpan", "", "getExamineResult", "getSafeStar", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSafeData;", "convertSafeData", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSpeedData;", "convertSpeedData", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/PingData;", "convertPingData", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/NetworkInfo;", "convertNetworkData", "ping", "calPingLevel", "Lcom/tplink/base/entity/wireless/wirelessdata/interference/InterferenceData;", "data", "calInterfereLevel", "increatePercentByPoll", "", "isApp", "initTestControlList", "startTest", "stopTest", "doInit", "resetWifiInfo", "Lkotlin/Function1;", "Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;", "Lkotlin/ParameterName;", "name", "info", "successBlock", "getCurrentWifiInfo", "Landroid/content/Context;", "context", "updateLocationPermissionGranted", "resetExamData", "saveTestResult", "increasePercent", "setPercent2End", "speed", "getSpeedPercent", "originSpeed", "calBandwidth", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/a;", "Lkotlin/collections/ArrayList;", "getTestControlList", "Landroidx/lifecycle/f0;", "Lkotlin/Pair;", "Landroid/graphics/drawable/Drawable;", "getSignalTestViewData", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d$a;", "getSafeTestViewData", "Lcom/tplink/base/lib/b;", "Lcom/tplink/base/entity/wireless/wirelessdata/SpeedRealtimeData;", "getDownloadSpeedData", "getUploadSpeedData", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f$b;", "getSpeedTestViewData", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/c$a;", "getPingTestViewData", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl$a;", "getInterferenceTestViewData", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b$a;", "getInfoTestViewData", "getErrorCodeLiveData", "getWifiStatus", "kotlin.jvm.PlatformType", "getExamining", "getLocationPermissionGranted", "getProgress", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/TestControlEnum;", "getTestControlStatus", "getSignalComplete", "getSafeComplete", "getSpeedComplete", "getPingComplete", "getInterfereComplete", "getExamineComplete", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/model/ExamRating;", "getWifiRating", "Landroidx/databinding/ObservableArrayList;", "getBandWidthResultArray", "getDownloadResultArray", "getUploadResultArray", "Lcom/tplink/base/module/w;", "wirelessModule", "Lcom/tplink/base/module/w;", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "wifiRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "cloudRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "Landroid/app/Application;", "Landroid/app/Application;", "currentPercentIndex", "I", "percentList", "Ljava/util/ArrayList;", "tipsList", "bandWidthResultArray", "Landroidx/databinding/ObservableArrayList;", "downloadResultArray", "uploadResultArray", "wifiStatus", "Landroidx/lifecycle/f0;", "examining", "locationPermission", "progress", "testControlStatus", "signalComplete", "safeComplete", "speedComplete", "pingComplete", "interfereComplete", "examineComplete", "wifiRating", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "examData", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SignalData;", "signalData", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SignalData;", "Lcom/tplink/base/entity/wireless/wirelessdata/SafeData;", "safeData", "Lcom/tplink/base/entity/wireless/wirelessdata/SafeData;", "Lcom/tplink/base/entity/wireless/wirelessdata/SpeedData;", "speedData", "Lcom/tplink/base/entity/wireless/wirelessdata/SpeedData;", "Lcom/tplink/base/entity/wireless/wirelessdata/PingTestData;", "pingTestData", "Lcom/tplink/base/entity/wireless/wirelessdata/PingTestData;", "pingDataLevel", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "interfereData", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "interfereLevel", "Lcom/tplink/base/entity/wireless/wirelessdata/NetworkData;", "networkData", "Lcom/tplink/base/entity/wireless/wirelessdata/NetworkData;", "score", "signalContent", "Ljava/lang/String;", "getSignalContent", "()Ljava/lang/String;", "setSignalContent", "(Ljava/lang/String;)V", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/e;", "signalTestControl$delegate", "Lkotlin/p;", "getSignalTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/e;", "signalTestControl", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d;", "safeTestControl$delegate", "getSafeTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d;", "safeTestControl", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f;", "speedTestControl$delegate", "getSpeedTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f;", "speedTestControl", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/c;", "pingTestControl$delegate", "getPingTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/c;", "pingTestControl", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl;", "interferenceTestControl$delegate", "getInterferenceTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl;", "interferenceTestControl", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b;", "infoTestControl$delegate", "getInfoTestControl", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b;", "infoTestControl", "testControlList", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WirelessExamineViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    public static final int PING_TEST_TIMEOUT = 15000;
    /* access modifiers changed from: private */
    @NotNull
    public static final HashMap<Float, Integer> gradeTipDrawableMap;
    /* access modifiers changed from: private */
    @NotNull
    public static final HashMap<Float, Integer> gradeTipMap;
    @NotNull
    private final ObservableArrayList<SpeedRealtimeData> bandWidthResultArray;
    /* access modifiers changed from: private */
    @NotNull
    public final CloudRepository cloudRepository = ((CloudRepository) getKoin().y().t(n0.d(CloudRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final Application context;
    /* access modifiers changed from: private */
    public int currentPercentIndex;
    @NotNull
    private final ObservableArrayList<SpeedRealtimeData> downloadResultArray;
    @Nullable
    private ExamineResult examData;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Boolean> examineComplete;
    @NotNull
    private final f0<Boolean> examining;
    @NotNull
    private final p infoTestControl$delegate;
    @NotNull
    private final f0<Boolean> interfereComplete;
    @Nullable
    private InterfereData interfereData;
    private int interfereLevel;
    @NotNull
    private final p interferenceTestControl$delegate;
    @NotNull
    private final f0<Boolean> locationPermission;
    @Nullable
    private NetworkData networkData;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<Integer> percentList;
    @NotNull
    private final f0<Boolean> pingComplete;
    private int pingDataLevel;
    @NotNull
    private final p pingTestControl$delegate;
    @Nullable
    private PingTestData pingTestData;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Pair<Integer, String>> progress;
    @NotNull
    private final f0<Boolean> safeComplete;
    @Nullable
    private SafeData safeData;
    @NotNull
    private final p safeTestControl$delegate;
    private int score;
    @NotNull
    private final f0<Boolean> signalComplete;
    @Nullable
    private String signalContent;
    @Nullable
    private SignalData signalData;
    @NotNull
    private final p signalTestControl$delegate;
    @NotNull
    private final f0<Boolean> speedComplete;
    @Nullable
    private SpeedData speedData;
    @NotNull
    private final p speedTestControl$delegate;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a> testControlList;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Pair<TestControlEnum, Boolean>> testControlStatus;
    private final int tipsList;
    @NotNull
    private final ObservableArrayList<SpeedRealtimeData> uploadResultArray;
    @NotNull
    private final f0<ExamRating> wifiRating;
    /* access modifiers changed from: private */
    @NotNull
    public final WifiRepository wifiRepository = ((WifiRepository) getKoin().y().t(n0.d(WifiRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Pair<Boolean, String>> wifiStatus;
    /* access modifiers changed from: private */
    @NotNull
    public final w wirelessModule;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R-\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004`\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR-\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004`\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineViewModel$Companion;", "", "()V", "PING_TEST_TIMEOUT", "", "gradeTipDrawableMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getGradeTipDrawableMap", "()Ljava/util/HashMap;", "gradeTipMap", "getGradeTipMap", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }

        @NotNull
        public final HashMap<Float, Integer> getGradeTipDrawableMap() {
            return WirelessExamineViewModel.gradeTipDrawableMap;
        }

        @NotNull
        public final HashMap<Float, Integer> getGradeTipMap() {
            return WirelessExamineViewModel.gradeTipMap;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|1|2|3|4|5|6|7|8|9|10|11|12|13|15) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum[] r0 = com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum r1 = com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum.SIGNAL_TEST     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum r1 = com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum.SAFE_TEST     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum r1 = com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum.SPEED_TEST     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum r1 = com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum.PING_TEST     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum r1 = com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum.INTERFERENCE_TEST     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum r1 = com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum.INFO_TEST     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel.WhenMappings.<clinit>():void");
        }
    }

    static {
        Float valueOf = Float.valueOf(0.0f);
        Float valueOf2 = Float.valueOf(1.0f);
        Float valueOf3 = Float.valueOf(1.5f);
        Float valueOf4 = Float.valueOf(2.0f);
        int i10 = c.r.tools_wireless_exam_grade_tip_good;
        Float valueOf5 = Float.valueOf(3.0f);
        Float valueOf6 = Float.valueOf(4.0f);
        int i11 = c.r.tools_wireless_exam_grade_tip_best;
        Float valueOf7 = Float.valueOf(5.0f);
        gradeTipMap = u0.M(j0.a(valueOf, Integer.valueOf(c.r.tools_wireless_exam_grade_tip_fail)), j0.a(valueOf2, Integer.valueOf(c.r.tools_wireless_exam_grade_tip_risk)), j0.a(valueOf3, Integer.valueOf(c.r.tools_wireless_exam_grade_tip_bad)), j0.a(valueOf4, Integer.valueOf(i10)), j0.a(valueOf5, Integer.valueOf(i10)), j0.a(valueOf6, Integer.valueOf(i11)), j0.a(valueOf7, Integer.valueOf(i11)));
        int i12 = c.h.tools_emoji_exam_result_okay;
        int i13 = c.h.tools_emoji_exam_result_safe_fast;
        gradeTipDrawableMap = u0.M(j0.a(valueOf, Integer.valueOf(c.h.tools_emoji_exam_result_failed)), j0.a(valueOf2, Integer.valueOf(c.h.tools_emoji_exam_result_risk)), j0.a(valueOf3, Integer.valueOf(c.h.tools_emoji_exam_result_not_good)), j0.a(valueOf4, Integer.valueOf(i12)), j0.a(valueOf5, Integer.valueOf(i12)), j0.a(valueOf6, Integer.valueOf(i13)), j0.a(valueOf7, Integer.valueOf(i13)));
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WirelessExamineViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        this.wirelessModule = new w(application.getBaseContext());
        this.context = application;
        this.percentList = CollectionsKt__CollectionsKt.s(0, 1, 45, 90, 98, 99, 100);
        this.tipsList = c.C0432c.tools_wireless_examine_array;
        this.bandWidthResultArray = new ObservableArrayList<>();
        this.downloadResultArray = new ObservableArrayList<>();
        this.uploadResultArray = new ObservableArrayList<>();
        this.wifiStatus = new f0<>();
        Boolean bool = Boolean.FALSE;
        this.examining = new f0<>(bool);
        this.locationPermission = new f0<>(bool);
        this.progress = new f0<>(new Pair(0, getString(c.r.tools_wireless_exam_signal_test)));
        this.testControlStatus = new f0<>();
        this.signalComplete = new f0<>(bool);
        this.safeComplete = new f0<>(bool);
        this.speedComplete = new f0<>(bool);
        this.pingComplete = new f0<>(bool);
        this.interfereComplete = new f0<>(bool);
        this.examineComplete = new f0<>(bool);
        this.wifiRating = new f0<>();
        this.pingDataLevel = -1;
        this.interfereLevel = -1;
        this.signalContent = getString(c.r.tools_signal_strong);
        this.signalTestControl$delegate = r.a(new WirelessExamineViewModel$signalTestControl$2(this));
        this.safeTestControl$delegate = r.a(new WirelessExamineViewModel$safeTestControl$2(this));
        this.speedTestControl$delegate = r.a(new WirelessExamineViewModel$speedTestControl$2(this));
        this.pingTestControl$delegate = r.a(new WirelessExamineViewModel$pingTestControl$2(this));
        this.interferenceTestControl$delegate = r.a(new WirelessExamineViewModel$interferenceTestControl$2(this));
        this.infoTestControl$delegate = r.a(new WirelessExamineViewModel$infoTestControl$2(this));
        this.testControlList = new ArrayList<>();
    }

    private final int calInterfereLevel(InterferenceData interferenceData) {
        if (interferenceData.getIdenticalFrequencies().isEmpty() || interferenceData.getAdjacentFrequencies().isEmpty()) {
            return 0;
        }
        Integer identicalFrequencyCount = interferenceData.getIdenticalFrequencyCount();
        kotlin.jvm.internal.f0.o(identicalFrequencyCount, "data.identicalFrequencyCount");
        if (identicalFrequencyCount.intValue() < 5) {
            List<InterferenceScanResult> identicalFrequencies = interferenceData.getIdenticalFrequencies();
            kotlin.jvm.internal.f0.o(identicalFrequencies, "data.identicalFrequencies");
            int i10 = 0;
            for (InterferenceScanResult rssi : identicalFrequencies) {
                Integer rssi2 = rssi.getRssi();
                kotlin.jvm.internal.f0.o(rssi2, "it.rssi");
                if (rssi2.intValue() > -50) {
                    i10++;
                }
            }
            if (i10 < 2) {
                return 0;
            }
        }
        return 2;
    }

    private final int calPingLevel(int i10) {
        boolean z10 = true;
        if (i10 >= 0 && i10 < 51) {
            return 0;
        }
        if (51 <= i10 && i10 < 101) {
            return 1;
        }
        if (101 > i10 || i10 >= 201) {
            z10 = false;
        }
        return z10 ? 2 : 3;
    }

    private final NetworkInfo convertNetworkData() {
        NetworkData networkData2 = this.networkData;
        if (networkData2 == null) {
            return new NetworkInfo((String) null, (String) null, (String) null, 0, (String) null, (String) null, (String) null, 127, (u) null);
        }
        String str = networkData2.f45020ip;
        kotlin.jvm.internal.f0.o(str, "it.ip");
        String str2 = networkData2.mac;
        kotlin.jvm.internal.f0.o(str2, "it.mac");
        String str3 = networkData2.encryption;
        kotlin.jvm.internal.f0.o(str3, "it.encryption");
        int i10 = networkData2.speed;
        String str4 = networkData2.gateway;
        kotlin.jvm.internal.f0.o(str4, "it.gateway");
        String str5 = networkData2.dns;
        kotlin.jvm.internal.f0.o(str5, "it.dns");
        String str6 = networkData2.region;
        kotlin.jvm.internal.f0.o(str6, "it.region");
        return new NetworkInfo(str, str2, str3, i10, str4, str5, str6);
    }

    private final PingData convertPingData() {
        PingTestData pingTestData2 = this.pingTestData;
        return pingTestData2 != null ? new PingData(this.pingDataLevel, pingTestData2.ping, pingTestData2.gateway, pingTestData2.gatewayDelay) : new PingData(0, 0.0f, (String) null, 0.0f, 15, (u) null);
    }

    private final AllSafeData convertSafeData() {
        SafeData safeData2 = this.safeData;
        return safeData2 != null ? new AllSafeData(safeData2.isEncrypted, safeData2.isFishing, safeData2.isArpAttack, safeData2.isDNSHijack, safeData2.isConfigurationEmpty) : new AllSafeData(false, false, false, false, false, 31, (u) null);
    }

    private final AllSpeedData convertSpeedData() {
        SpeedData speedData2 = this.speedData;
        if (speedData2 == null) {
            return new AllSpeedData(0, 0.0f, 0.0f, false, 15, (u) null);
        }
        int calBandwidth = calBandwidth(u.t(speedData2.downSpeed, speedData2.upSpeed));
        float f10 = speedData2.upSpeed;
        float f11 = speedData2.downSpeed;
        Boolean f12 = this.speedComplete.f();
        kotlin.jvm.internal.f0.m(f12);
        return new AllSpeedData(calBandwidth, f10, f11, !f12.booleanValue());
    }

    public static /* synthetic */ void getCurrentWifiInfo$default(WirelessExamineViewModel wirelessExamineViewModel, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        wirelessExamineViewModel.getCurrentWifiInfo(lVar);
    }

    private final SpannableString getExamResultContentSpan(String str, @DrawableRes int i10) {
        ImageSpan imageSpan = new ImageSpan(this.context, i10);
        SpannableString spannableString = new SpannableString(str + "icon");
        spannableString.setSpan(imageSpan, str.length(), spannableString.length(), 17);
        return spannableString;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00c8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final float getExamineResult() {
        /*
            r14 = this;
            float r0 = r14.getSafeStar()
            com.tplink.lib.networktoolsbox.ui.monitor.model.SignalData r1 = r14.signalData
            r2 = 2
            r3 = 30
            r4 = 10
            r5 = 20
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L_0x0025
            int r1 = r1.getLevel()
            if (r1 == 0) goto L_0x0022
            if (r1 == r6) goto L_0x001f
            if (r1 == r2) goto L_0x001c
            goto L_0x0025
        L_0x001c:
            r8 = r4
            r1 = r7
            goto L_0x0027
        L_0x001f:
            r1 = r4
            r8 = r5
            goto L_0x0027
        L_0x0022:
            r8 = r3
            r1 = r5
            goto L_0x0027
        L_0x0025:
            r1 = r7
            r8 = r1
        L_0x0027:
            com.tplink.base.entity.wireless.wirelessdata.SpeedData r9 = r14.speedData
            r10 = 40
            r11 = 15
            if (r9 == 0) goto L_0x007e
            float r12 = r9.downSpeed
            float r9 = r9.upSpeed
            float r9 = kotlin.ranges.u.t(r12, r9)
            int r9 = r14.calBandwidth(r9)
            r12 = 100
            if (r9 < r12) goto L_0x0043
            r9 = 60
            goto L_0x007f
        L_0x0043:
            r13 = 50
            if (r13 > r9) goto L_0x004b
            if (r9 >= r12) goto L_0x004b
            r12 = r6
            goto L_0x004c
        L_0x004b:
            r12 = r7
        L_0x004c:
            if (r12 == 0) goto L_0x0050
            r9 = r13
            goto L_0x007f
        L_0x0050:
            if (r3 > r9) goto L_0x0056
            if (r9 >= r13) goto L_0x0056
            r12 = r6
            goto L_0x0057
        L_0x0056:
            r12 = r7
        L_0x0057:
            if (r12 == 0) goto L_0x005b
            r9 = r10
            goto L_0x007f
        L_0x005b:
            if (r11 > r9) goto L_0x0061
            if (r9 >= r3) goto L_0x0061
            r12 = r6
            goto L_0x0062
        L_0x0061:
            r12 = r7
        L_0x0062:
            if (r12 == 0) goto L_0x0066
            r9 = r3
            goto L_0x007f
        L_0x0066:
            r12 = 8
            if (r12 > r9) goto L_0x006e
            if (r9 >= r11) goto L_0x006e
            r13 = r6
            goto L_0x006f
        L_0x006e:
            r13 = r7
        L_0x006f:
            if (r13 == 0) goto L_0x0073
            r9 = r5
            goto L_0x007f
        L_0x0073:
            if (r6 > r9) goto L_0x0079
            if (r9 >= r12) goto L_0x0079
            r9 = r6
            goto L_0x007a
        L_0x0079:
            r9 = r7
        L_0x007a:
            if (r9 == 0) goto L_0x007e
            r9 = r4
            goto L_0x007f
        L_0x007e:
            r9 = r7
        L_0x007f:
            com.tplink.base.entity.wireless.wirelessdata.PingTestData r12 = r14.pingTestData
            if (r12 == 0) goto L_0x0099
            float r12 = r12.ping
            int r12 = (int) r12
            int r12 = r14.calPingLevel(r12)
            r14.pingDataLevel = r12
            if (r12 == 0) goto L_0x0097
            if (r12 == r6) goto L_0x0095
            if (r12 == r2) goto L_0x0093
            goto L_0x0099
        L_0x0093:
            r3 = r4
            goto L_0x009a
        L_0x0095:
            r3 = r5
            goto L_0x009b
        L_0x0097:
            r11 = r5
            goto L_0x009b
        L_0x0099:
            r3 = r7
        L_0x009a:
            r11 = r3
        L_0x009b:
            com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData r12 = r14.interfereData
            if (r12 == 0) goto L_0x00bd
            com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData r13 = r12.getSource()
            if (r13 != 0) goto L_0x00a7
            r12 = r7
            goto L_0x00af
        L_0x00a7:
            com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData r12 = r12.getSource()
            int r12 = r14.calInterfereLevel(r12)
        L_0x00af:
            r14.interfereLevel = r12
            if (r12 == 0) goto L_0x00bb
            if (r12 == r6) goto L_0x00b9
            if (r12 == r2) goto L_0x00bc
            r4 = r7
            goto L_0x00bc
        L_0x00b9:
            r4 = r5
            goto L_0x00bc
        L_0x00bb:
            r4 = r10
        L_0x00bc:
            r7 = r4
        L_0x00bd:
            com.tplink.lib.networktoolsbox.NetworkToolsBox$a r2 = com.tplink.lib.networktoolsbox.NetworkToolsBox.Companion
            boolean r2 = r2.d()
            if (r2 == 0) goto L_0x00c8
            int r1 = r1 + r11
            int r1 = r1 + r9
            goto L_0x00cb
        L_0x00c8:
            int r8 = r8 + r3
            int r1 = r8 + r7
        L_0x00cb:
            r14.score = r1
            com.tplink.lib.networktoolsbox.common.repository.WifiRepository r2 = r14.wifiRepository
            float r1 = r2.getStarRate(r1)
            float r0 = kotlin.ranges.u.A(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel.getExamineResult():float");
    }

    private final b getInfoTestControl() {
        return (b) this.infoTestControl$delegate.getValue();
    }

    private final InterferenceTestControl getInterferenceTestControl() {
        return (InterferenceTestControl) this.interferenceTestControl$delegate.getValue();
    }

    private final com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.c getPingTestControl() {
        return (com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.c) this.pingTestControl$delegate.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
        if (r0.isConfigurationEmpty == false) goto L_0x002d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final float getSafeStar() {
        /*
            r2 = this;
            com.tplink.base.entity.wireless.wirelessdata.SafeData r0 = r2.safeData
            if (r0 == 0) goto L_0x0030
            boolean r1 = r0.isEncrypted
            if (r1 != 0) goto L_0x001d
            androidx.lifecycle.f0<java.lang.Boolean> r1 = r2.locationPermission
            java.lang.Object r1 = r1.f()
            kotlin.jvm.internal.f0.m(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x001d
            boolean r1 = r0.isConfigurationEmpty
            if (r1 == 0) goto L_0x002d
        L_0x001d:
            boolean r1 = r0.isFishing
            if (r1 != 0) goto L_0x002d
            boolean r1 = r0.isArpAttack
            if (r1 != 0) goto L_0x002d
            boolean r0 = r0.isDNSHijack
            if (r0 == 0) goto L_0x002a
            goto L_0x002d
        L_0x002a:
            r0 = 1084227584(0x40a00000, float:5.0)
            goto L_0x0031
        L_0x002d:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0031
        L_0x0030:
            r0 = 0
        L_0x0031:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel.getSafeStar():float");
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

    private final void getTestResult() {
        for (com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a aVar : this.testControlList) {
            switch (WhenMappings.$EnumSwitchMapping$0[aVar.a().ordinal()]) {
                case 1:
                    Object b10 = aVar.b();
                    kotlin.jvm.internal.f0.n(b10, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.ui.monitor.model.SignalData");
                    this.signalData = (SignalData) b10;
                    break;
                case 2:
                    Object b11 = aVar.b();
                    kotlin.jvm.internal.f0.n(b11, "null cannot be cast to non-null type com.tplink.base.entity.wireless.wirelessdata.SafeData");
                    this.safeData = (SafeData) b11;
                    break;
                case 3:
                    Object b12 = aVar.b();
                    kotlin.jvm.internal.f0.n(b12, "null cannot be cast to non-null type com.tplink.base.entity.wireless.wirelessdata.SpeedData");
                    this.speedData = (SpeedData) b12;
                    break;
                case 4:
                    Object b13 = aVar.b();
                    kotlin.jvm.internal.f0.n(b13, "null cannot be cast to non-null type com.tplink.base.entity.wireless.wirelessdata.PingTestData");
                    this.pingTestData = (PingTestData) b13;
                    break;
                case 5:
                    Object b14 = aVar.b();
                    kotlin.jvm.internal.f0.n(b14, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData");
                    this.interfereData = (InterfereData) b14;
                    break;
                case 6:
                    Object b15 = aVar.b();
                    kotlin.jvm.internal.f0.n(b15, "null cannot be cast to non-null type com.tplink.base.entity.wireless.wirelessdata.NetworkData");
                    this.networkData = (NetworkData) b15;
                    break;
            }
        }
    }

    private final void increatePercentByPoll() {
        CoroutineLaunchExtensionKt.i(v0.a(this), 333, new WirelessExamineViewModel$increatePercentByPoll$1(this), (CoroutineContext) null, (CoroutineStart) null, new WirelessExamineViewModel$increatePercentByPoll$2(this, (kotlin.coroutines.c<? super WirelessExamineViewModel$increatePercentByPoll$2>) null), WirelessExamineViewModel$increatePercentByPoll$3.INSTANCE, 12, (Object) null);
    }

    public final int calBandwidth(float f10) {
        float f11 = f10 / ((float) 8);
        if (f11 <= 0.0f) {
            return 0;
        }
        double d10 = (double) f11;
        if (d10 <= 1.28d) {
            return 10;
        }
        if (d10 <= 2.56d) {
            return 20;
        }
        if (d10 <= 6.4d) {
            return 50;
        }
        if (d10 <= 12.8d) {
            return 100;
        }
        if (f11 <= 25.0f) {
            return 200;
        }
        int i10 = (d10 > 62.5d ? 1 : (d10 == 62.5d ? 0 : -1));
        return 1000;
    }

    public final void doInit() {
        this.locationPermission.q(Boolean.valueOf(locationPermissionGranted(this.context)));
        resetWifiInfo();
    }

    @NotNull
    public final ObservableArrayList<SpeedRealtimeData> getBandWidthResultArray() {
        return this.bandWidthResultArray;
    }

    public final void getCurrentWifiInfo(@Nullable l<? super WiFiData, d1> lVar) {
        CoroutineLaunchExtensionKt.l(v0.a(this), new WirelessExamineViewModel$getCurrentWifiInfo$1(this, lVar, (kotlin.coroutines.c<? super WirelessExamineViewModel$getCurrentWifiInfo$1>) null), WirelessExamineViewModel$getCurrentWifiInfo$2.INSTANCE);
    }

    @NotNull
    public final ObservableArrayList<SpeedRealtimeData> getDownloadResultArray() {
        return this.downloadResultArray;
    }

    @NotNull
    public final com.tplink.base.lib.b<SpeedRealtimeData> getDownloadSpeedData() {
        return getSpeedTestControl().z();
    }

    @NotNull
    public final com.tplink.base.lib.b<Integer> getErrorCodeLiveData() {
        com.tplink.base.lib.b<Integer> o10 = this.wirelessModule.o();
        kotlin.jvm.internal.f0.o(o10, "wirelessModule.errorCodeLiveData");
        return o10;
    }

    @NotNull
    public final f0<Boolean> getExamineComplete() {
        return this.examineComplete;
    }

    @NotNull
    public final f0<Boolean> getExamining() {
        return this.examining;
    }

    @NotNull
    public final f0<b.a> getInfoTestViewData() {
        return getInfoTestControl().q();
    }

    @NotNull
    public final f0<Boolean> getInterfereComplete() {
        return this.interfereComplete;
    }

    @NotNull
    public final f0<InterferenceTestControl.a> getInterferenceTestViewData() {
        return getInterferenceTestControl().x();
    }

    @NotNull
    public final f0<Boolean> getLocationPermissionGranted() {
        return this.locationPermission;
    }

    @NotNull
    public final f0<Boolean> getPingComplete() {
        return this.pingComplete;
    }

    @NotNull
    public final f0<c.a> getPingTestViewData() {
        return getPingTestControl().t();
    }

    @NotNull
    public final f0<Pair<Integer, String>> getProgress() {
        return this.progress;
    }

    @NotNull
    public final f0<Boolean> getSafeComplete() {
        return this.safeComplete;
    }

    @NotNull
    public final f0<d.a> getSafeTestViewData() {
        return getSafeTestControl().r();
    }

    @NotNull
    public final f0<Boolean> getSignalComplete() {
        return this.signalComplete;
    }

    @Nullable
    public final String getSignalContent() {
        return this.signalContent;
    }

    @NotNull
    public final f0<Pair<String, Drawable>> getSignalTestViewData() {
        return getSignalTestControl().s();
    }

    @NotNull
    public final f0<Boolean> getSpeedComplete() {
        return this.speedComplete;
    }

    public final float getSpeedPercent(float f10) {
        float f11;
        float f12;
        float f13;
        boolean z10 = true;
        if (0.0f <= f10 && f10 <= 5.0f) {
            return (f10 / 5.0f) * 16.666666f;
        }
        if (5.0f <= f10 && f10 <= 15.0f) {
            return (((f10 - ((float) 5)) / 10.0f) * 16.666666f) + 16.666666f;
        }
        if (15.0f <= f10 && f10 <= 25.0f) {
            f11 = ((float) 2) * 16.666666f;
            f13 = (f10 - ((float) 15)) / 10.0f;
        } else {
            float f14 = 75.0f;
            if (25.0f <= f10 && f10 <= 75.0f) {
                f11 = ((float) 3) * 16.666666f;
                f12 = f10 - ((float) 25);
                f14 = 50.0f;
            } else {
                if (75.0f <= f10 && f10 <= 150.0f) {
                    f11 = ((float) 4) * 16.666666f;
                    f12 = f10 - ((float) 75);
                } else {
                    if (150.0f > f10 || f10 > 500.0f) {
                        z10 = false;
                    }
                    if (!z10) {
                        return 100.0f;
                    }
                    f11 = ((float) 5) * 16.666666f;
                    f12 = f10 - ((float) 150);
                    f14 = 350.0f;
                }
            }
            f13 = f12 / f14;
        }
        return (f13 * 16.666666f) + f11;
    }

    @NotNull
    public final f0<f.b> getSpeedTestViewData() {
        return getSpeedTestControl().I();
    }

    @NotNull
    public final ArrayList<com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a> getTestControlList() {
        return this.testControlList;
    }

    @NotNull
    public final f0<Pair<TestControlEnum, Boolean>> getTestControlStatus() {
        return this.testControlStatus;
    }

    @NotNull
    public final ObservableArrayList<SpeedRealtimeData> getUploadResultArray() {
        return this.uploadResultArray;
    }

    @NotNull
    public final com.tplink.base.lib.b<SpeedRealtimeData> getUploadSpeedData() {
        return getSpeedTestControl().J();
    }

    @NotNull
    public final f0<ExamRating> getWifiRating() {
        return this.wifiRating;
    }

    @NotNull
    public final f0<Pair<Boolean, String>> getWifiStatus() {
        return this.wifiStatus;
    }

    public final void increasePercent() {
        if (this.currentPercentIndex + 1 < this.percentList.size()) {
            this.currentPercentIndex++;
            increatePercentByPoll();
            return;
        }
        this.progress.n(new Pair(CollectionsKt___CollectionsKt.k3(this.percentList), ArraysKt___ArraysKt.bi(getStringArray(this.tipsList))));
    }

    public final void initTestControlList(boolean z10) {
        ArrayList<com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a> arrayList;
        List list;
        this.testControlList.clear();
        if (z10) {
            arrayList = this.testControlList;
            list = CollectionsKt__CollectionsKt.M(getSignalTestControl(), getSafeTestControl(), getSpeedTestControl(), getPingTestControl(), getInterferenceTestControl(), getInfoTestControl());
        } else {
            arrayList = this.testControlList;
            list = CollectionsKt__CollectionsKt.M(getSignalTestControl(), getSafeTestControl(), getPingTestControl(), getInterferenceTestControl(), getInfoTestControl());
        }
        arrayList.addAll(list);
        for (com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a aVar : this.testControlList) {
            com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a.h(aVar, new WirelessExamineViewModel$initTestControlList$1$1(this, aVar), (l) null, 2, (Object) null);
        }
    }

    public final void resetExamData() {
        this.currentPercentIndex = 0;
        this.progress.n(new Pair(this.percentList.get(0), getStringArray(this.tipsList)[this.currentPercentIndex]));
        this.examining.n(Boolean.TRUE);
        f0<Boolean> f0Var = this.signalComplete;
        Boolean bool = Boolean.FALSE;
        f0Var.n(bool);
        this.safeComplete.n(bool);
        this.speedComplete.n(bool);
        this.pingComplete.n(bool);
        this.interfereComplete.n(bool);
        this.examineComplete.n(bool);
        this.examData = null;
        this.signalData = null;
        this.safeData = null;
        this.speedData = null;
        this.pingTestData = null;
        this.pingDataLevel = -1;
        this.interfereData = null;
        this.interfereLevel = -1;
        this.networkData = null;
        this.score = 0;
        this.bandWidthResultArray.clear();
        this.downloadResultArray.clear();
        this.uploadResultArray.clear();
    }

    public final void resetWifiInfo() {
        if (!wiFiConnected()) {
            this.wifiStatus.n(new Pair(Boolean.FALSE, getString(c.r.tools_not_connect_to_wifi)));
        } else {
            getCurrentWifiInfo(new WirelessExamineViewModel$resetWifiInfo$1(this));
        }
    }

    public final void saveTestResult() {
        this.examining.q(Boolean.FALSE);
        getTestResult();
        float examineResult = getExamineResult();
        int i10 = (int) examineResult;
        this.wifiRating.q(new ExamRating(i10, getString(c.r.tools_talkback_quantity_star, i10), getExamResultContentSpan(getString(((Number) u0.K(gradeTipMap, Float.valueOf(examineResult))).intValue()), ((Number) u0.K(gradeTipDrawableMap, Float.valueOf(examineResult))).intValue())));
        WiFiData wifiData = this.wifiRepository.getWifiData();
        String ssid = wifiData != null ? wifiData.getSsid() : null;
        AllSafeData convertSafeData = convertSafeData();
        SignalData signalData2 = this.signalData;
        if (signalData2 == null) {
            signalData2 = new SignalData((Integer) null, 0, 3, (u) null);
        }
        SignalData signalData3 = signalData2;
        AllSpeedData convertSpeedData = convertSpeedData();
        PingData convertPingData = convertPingData();
        InterfereData interfereData2 = this.interfereData;
        InterfereData interfereData3 = interfereData2 == null ? new InterfereData(0, (Integer) null, (Integer) null, (String) null, (Integer) null, (InterferenceData) null, false, false, false, FrameMetricsAggregator.f8108u, (u) null) : interfereData2;
        WebpageData webpageData = new WebpageData(0, (Long) null, (Long) null, false, 15, (u) null);
        ApData apData = new ApData(0, 0, false, 7, (u) null);
        NetworkInfo convertNetworkData = convertNetworkData();
        ConnectionIpInfoResult connectionIpInfo = this.cloudRepository.getConnectionIpInfo();
        ExamineResult examineResult2 = new ExamineResult((Long) null, ssid, examineResult, new Detail(convertSafeData, signalData3, convertSpeedData, convertPingData, interfereData3, webpageData, apData, convertNetworkData, connectionIpInfo != null ? connectionIpInfo.getTelecomCarrier() : null), new Date().getTime(), 1, (u) null);
        this.examData = examineResult2;
        Job unused = BuildersKt__Builders_commonKt.launch$default(v0.a(this), (CoroutineContext) null, (CoroutineStart) null, new WirelessExamineViewModel$saveTestResult$1(this, examineResult2, (kotlin.coroutines.c<? super WirelessExamineViewModel$saveTestResult$1>) null), 3, (Object) null);
        sk.c k10 = sk.c.k();
        Gson gson = new Gson();
        String ssid2 = examineResult2.getSsid();
        String str = ssid2 == null ? "" : ssid2;
        int i11 = this.score;
        String str2 = this.signalContent;
        if (str2 == null) {
            str2 = getString(c.r.tools_unknown).toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.f0.o(str2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        }
        String str3 = str2;
        AllSafeData safetyData = examineResult2.getDetail().getSafetyData();
        GASpeedData gASpeedData = new GASpeedData(examineResult2.getDetail().getSpeedData().getNetworkBandwidth(), examineResult2.getDetail().getSpeedData().getUpstreamSpeed(), examineResult2.getDetail().getSpeedData().getDownstreamSpeed(), examineResult2.getDetail().getNetworkInfo().getRegion(), q.g(this.context));
        GAPingData gAPingData = new GAPingData(examineResult2.getDetail().getPingData().getPing(), examineResult2.getDetail().getPingData().getGatewayDelay());
        InterfereData interfereData4 = examineResult2.getDetail().getInterfereData();
        String ip2 = examineResult2.getDetail().getNetworkInfo().getIP();
        String mac = examineResult2.getDetail().getNetworkInfo().getMAC();
        String gateway = examineResult2.getDetail().getNetworkInfo().getGateway();
        String dns = examineResult2.getDetail().getNetworkInfo().getDNS();
        String operator = examineResult2.getDetail().getOperator();
        k10.v(a.b.f66000f, a.C0487a.A, gson.z(new GAWiFiDiagnosistic(str, i11, i10, str3, safetyData, gASpeedData, gAPingData, interfereData4, new GANetworkInfo(ip2, mac, gateway, dns, operator == null ? "" : operator))));
    }

    public final void setPercent2End() {
        Pair pair;
        f0<Pair<Integer, String>> f0Var;
        if (this.currentPercentIndex + 1 < this.percentList.size()) {
            f0Var = this.progress;
            pair = new Pair(this.percentList.get(this.currentPercentIndex), getStringArray(this.tipsList)[this.currentPercentIndex]);
        } else {
            f0Var = this.progress;
            pair = new Pair(CollectionsKt___CollectionsKt.k3(this.percentList), ArraysKt___ArraysKt.bi(getStringArray(this.tipsList)));
        }
        f0Var.n(pair);
    }

    public final void setSignalContent(@Nullable String str) {
        this.signalContent = str;
    }

    public final void startTest() {
        if (!this.testControlList.isEmpty()) {
            com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a aVar = this.testControlList.get(0);
            kotlin.jvm.internal.f0.o(aVar, "testControlList[0]");
            com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a aVar2 = aVar;
            this.testControlStatus.n(new Pair(aVar2.a(), Boolean.FALSE));
            aVar2.n();
            this.examining.n(Boolean.TRUE);
        }
    }

    public final void stopTest() {
        for (com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a o10 : this.testControlList) {
            o10.o();
        }
        this.examining.n(Boolean.FALSE);
    }

    public final void updateLocationPermissionGranted(@NotNull Context context2) {
        kotlin.jvm.internal.f0.p(context2, "context");
        this.locationPermission.n(Boolean.valueOf(locationPermissionGranted(context2)));
    }
}
