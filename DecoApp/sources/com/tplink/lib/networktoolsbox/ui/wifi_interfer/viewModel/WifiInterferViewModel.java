package com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Color;
import androidx.collection.a;
import androidx.core.content.res.h;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import androidx.lifecycle.x;
import com.google.gson.Gson;
import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceScanResult;
import com.tplink.base.lib.b;
import com.tplink.base.module.w;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.repository.WifiInterferRepository;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAApInterferResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApInterferSettingParam;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestInfo;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ChannelInterferResult;
import ec.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.d1;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.random.Random;
import kotlinx.coroutines.CoroutineStart;
import org.apache.commons.net.ftp.l;
import org.apache.commons.net.telnet.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xbill.DNS.WKSRecord;
import yb.g;
import zl.c;

@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001c\u0012\u0007\u0010È\u0001\u001a\u00020J\u0012\b\u0010Ê\u0001\u001a\u00030É\u0001¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\"\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u001e\u0010\u0015\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002J\b\u0010\u0018\u001a\u00020\u0004H\u0002J\b\u0010\u0019\u001a\u00020\u0004H\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0002J\b\u0010\u001b\u001a\u00020\u0002H\u0002J\u0010\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\b\u0010\u001e\u001a\u00020\u0002H\u0002J(\u0010\"\u001a\u00020\u00022\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u0004H\u0002J\u0006\u0010#\u001a\u00020\u0002J\u0006\u0010$\u001a\u00020\u0002J\u0006\u0010%\u001a\u00020\u0002J \u0010&\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rJ\u0006\u0010'\u001a\u00020\u0004J\u000e\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020\u0004J\u0012\u0010-\u001a\u00020)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+J&\u0010.\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001fJ*\u00101\u001a\u00020\u00022\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rJ\u0014\u00105\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u0001030302J\f\u00107\u001a\b\u0012\u0004\u0012\u00020602J\u001c\u0010;\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020908j\b\u0012\u0004\u0012\u000209`:02J\u0018\u0010=\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040<02J\u0014\u0010>\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u0001030302J\u0018\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040?02J\u0014\u0010A\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010\u00040\u000402R\u0014\u0010C\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010H\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020M8BX\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR?\u0010W\u001a&\u0012\f\u0012\n 4*\u0004\u0018\u00010\u00040\u0004 4*\u0012\u0012\f\u0012\n 4*\u0004\u0018\u00010\u00040\u0004\u0018\u00010S0S8BX\u0002¢\u0006\f\n\u0004\bT\u0010O\u001a\u0004\bU\u0010VR'\u0010X\u001a\u0012\u0012\u0004\u0012\u00020\u000408j\b\u0012\u0004\u0012\u00020\u0004`:8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R'\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020\u000408j\b\u0012\u0004\u0012\u00020\u0004`:8\u0006¢\u0006\f\n\u0004\b\\\u0010Y\u001a\u0004\b]\u0010[R'\u0010^\u001a\u0012\u0012\u0004\u0012\u00020\u000408j\b\u0012\u0004\u0012\u00020\u0004`:8\u0006¢\u0006\f\n\u0004\b^\u0010Y\u001a\u0004\b_\u0010[R\u0014\u0010a\u001a\u00020`8\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010bR$\u0010c\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u001b\u0010m\u001a\u00020i8FX\u0002¢\u0006\f\n\u0004\bj\u0010O\u001a\u0004\bk\u0010lR\"\u0010n\u001a\u0002038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bn\u0010I\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010s\u001a\u0002038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bs\u0010I\u001a\u0004\bt\u0010p\"\u0004\bu\u0010rR$\u0010v\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bv\u0010d\u001a\u0004\bw\u0010f\"\u0004\bx\u0010hR\u001b\u0010{\u001a\u00020i8FX\u0002¢\u0006\f\n\u0004\by\u0010O\u001a\u0004\bz\u0010lR\"\u0010|\u001a\u0002038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b|\u0010I\u001a\u0004\b}\u0010p\"\u0004\b~\u0010rR&\u0010\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u0010d\u001a\u0005\b\u0001\u0010f\"\u0005\b\u0001\u0010hR\u001e\u0010\u0001\u001a\u00020i8FX\u0002¢\u0006\u000e\n\u0005\b\u0001\u0010O\u001a\u0005\b\u0001\u0010lR&\u0010\u0001\u001a\u0002038\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010I\u001a\u0005\b\u0001\u0010p\"\u0005\b\u0001\u0010rR&\u0010\u0001\u001a\u0002038\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010I\u001a\u0005\b\u0001\u0010p\"\u0005\b\u0001\u0010rR(\u0010\u0001\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010d\u001a\u0005\b\u0001\u0010f\"\u0005\b\u0001\u0010hR\u001e\u0010\u0001\u001a\u00020i8FX\u0002¢\u0006\u000e\n\u0005\b\u0001\u0010O\u001a\u0005\b\u0001\u0010lR&\u0010\u0001\u001a\u0002038\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010I\u001a\u0005\b\u0001\u0010p\"\u0005\b\u0001\u0010rR(\u0010\u0001\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010d\u001a\u0005\b\u0001\u0010f\"\u0005\b\u0001\u0010hR\u001e\u0010\u0001\u001a\u00020i8FX\u0002¢\u0006\u000e\n\u0005\b\u0001\u0010O\u001a\u0005\b\u0001\u0010lR&\u0010\u0001\u001a\u0002038\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010I\u001a\u0005\b\u0001\u0010p\"\u0005\b\u0001\u0010rR\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R&\u0010 \u0001\u001a\u0002038\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b \u0001\u0010I\u001a\u0005\b¡\u0001\u0010p\"\u0005\b¢\u0001\u0010rR)\u0010£\u0001\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R\u0019\u0010©\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b©\u0001\u0010¤\u0001R%\u0010­\u0001\u001a\b\u0012\u0004\u0012\u00020\u0010028BX\u0002¢\u0006\u000f\n\u0005\bª\u0001\u0010O\u001a\u0006\b«\u0001\u0010¬\u0001R&\u0010®\u0001\u001a\u0012\u0012\u0004\u0012\u00020908j\b\u0012\u0004\u0012\u000209`:8\u0002X\u0004¢\u0006\u0007\n\u0005\b®\u0001\u0010YR&\u0010¯\u0001\u001a\u0012\u0012\u0004\u0012\u00020908j\b\u0012\u0004\u0012\u000209`:8\u0002X\u0004¢\u0006\u0007\n\u0005\b¯\u0001\u0010YR&\u0010°\u0001\u001a\u0012\u0012\u0004\u0012\u00020908j\b\u0012\u0004\u0012\u000209`:8\u0002X\u0004¢\u0006\u0007\n\u0005\b°\u0001\u0010YR\u0019\u0010±\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b±\u0001\u0010¤\u0001R\u0019\u0010²\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b²\u0001\u0010¤\u0001R#\u0010³\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040<8\u0002X\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R&\u0010µ\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u000408j\b\u0012\u0004\u0012\u00020\u0004`:8\u0002X\u0004¢\u0006\u0007\n\u0005\bµ\u0001\u0010YR&\u0010¶\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u000408j\b\u0012\u0004\u0012\u00020\u0004`:8\u0002X\u0004¢\u0006\u0007\n\u0005\b¶\u0001\u0010YR\u001a\u0010¸\u0001\u001a\u00030·\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0019\u0010º\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¤\u0001R\u0019\u0010»\u0001\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R%\u0010½\u0001\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010303028\u0002X\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u001d\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u000206028\u0002X\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010¾\u0001R-\u0010À\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020908j\b\u0012\u0004\u0012\u000209`:028\u0002X\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010¾\u0001R)\u0010Á\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040<028\u0002X\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010¾\u0001R%\u0010Â\u0001\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010303028\u0002X\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010¾\u0001R)\u0010Ã\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040?028\u0002X\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010¾\u0001R%\u0010Ä\u0001\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010\u00040\u0004028\u0002X\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010¾\u0001R\u001a\u0010Æ\u0001\u001a\u00030Å\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001¨\u0006Í\u0001"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lkotlin/d1;", "getChannels", "", "band", "calMaxChannel", "calMinChannel", "channelLabelCount", "resetApTestData", "initApTestInfo", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lkotlin/Function0;", "successBlock", "startApInterferTest", "Lcom/tplink/base/entity/wireless/wirelessdata/interference/InterferenceData;", "data", "handleTestSetting", "Landroidx/lifecycle/g0;", "observer", "observeApInterfer", "frequency", "parseBand", "calIdenticalFrequenciesLevel", "calAdjacentFrequenciesLevel", "calLevel", "calRecommendChannel", "level", "renderColor", "saveAPTestData", "Lkotlin/Function1;", "block", "code", "showErrorDialog", "getApInterferSettingParam", "saveApInterferSettingParam", "getCurrentSsid", "initSignalRssi", "getApDirtyLevelColumns", "result", "", "getApTestResultTitle", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestResult;", "apTestResult", "getApTestResultContent", "observeError", "positiveBlock", "negativeBlock", "requireSdk23", "Landroidx/lifecycle/f0;", "", "kotlin.jvm.PlatformType", "getIsWifiAvailable", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestInfo;", "getApTestInfo", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ChannelInterferResult;", "Lkotlin/collections/ArrayList;", "getApTestAllData", "Landroidx/collection/a;", "getApDirtyLevelList", "getApTestComplete", "Lkotlin/Pair;", "getGradientColor", "getStatusBarColor", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "wifiRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiInterferRepository;", "wifiInterferRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiInterferRepository;", "locationPermission", "Z", "Landroid/app/Application;", "context", "Landroid/app/Application;", "Lcom/tplink/base/module/w;", "wirelessModule$delegate", "Lkotlin/p;", "getWirelessModule", "()Lcom/tplink/base/module/w;", "wirelessModule", "Lcom/tplink/base/lib/b;", "errorCodeLiveData$delegate", "getErrorCodeLiveData", "()Lcom/tplink/base/lib/b;", "errorCodeLiveData", "minChannels", "Ljava/util/ArrayList;", "getMinChannels", "()Ljava/util/ArrayList;", "maxChannels", "getMaxChannels", "labelCount", "getLabelCount", "", "colors", "[I", "signalTimes", "Ljava/lang/String;", "getSignalTimes", "()Ljava/lang/String;", "setSignalTimes", "(Ljava/lang/String;)V", "Lcom/tplink/lib/networktoolsbox/common/utils/ui/simple_Editor/a;", "signalTimesChecker$delegate", "getSignalTimesChecker", "()Lcom/tplink/lib/networktoolsbox/common/utils/ui/simple_Editor/a;", "signalTimesChecker", "signalValid", "getSignalValid", "()Z", "setSignalValid", "(Z)V", "coChannelInterfer", "getCoChannelInterfer", "setCoChannelInterfer", "coSignalMin", "getCoSignalMin", "setCoSignalMin", "coSignalChecker$delegate", "getCoSignalChecker", "coSignalChecker", "coSignalValid", "getCoSignalValid", "setCoSignalValid", "coChannelNum", "getCoChannelNum", "setCoChannelNum", "coChannelChecker$delegate", "getCoChannelChecker", "coChannelChecker", "coChannelValid", "getCoChannelValid", "setCoChannelValid", "adjChannelInterfer", "getAdjChannelInterfer", "setAdjChannelInterfer", "adjSignalMin", "getAdjSignalMin", "setAdjSignalMin", "adjSignalChecker$delegate", "getAdjSignalChecker", "adjSignalChecker", "adjSignalValid", "getAdjSignalValid", "setAdjSignalValid", "adjChannelNum", "getAdjChannelNum", "setAdjChannelNum", "adjChannelChecker$delegate", "getAdjChannelChecker", "adjChannelChecker", "adjChannelValid", "getAdjChannelValid", "setAdjChannelValid", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApInterferSettingParam;", "apInterferParam", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApInterferSettingParam;", "startApTest", "getStartApTest", "setStartApTest", "currentBand", "I", "getCurrentBand", "()I", "setCurrentBand", "(I)V", "apFinalResult", "interferApLiveData$delegate", "getInterferApLiveData", "()Landroidx/lifecycle/f0;", "interferApLiveData", "originalApTestAllData", "apTestIdenResult", "apTestAdjResult", "apCurrentChannel", "currentChannelLevel", "originalApDirtyLevelList", "Landroidx/collection/a;", "signalRssiArray", "bestChannelList", "", "averageSignalRssi", "F", "worseChannel", "originApTestInfo", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestInfo;", "isWifiAvailable", "Landroidx/lifecycle/f0;", "apTestInfo", "apTestAllData", "apDirtyLevelList", "apTestComplete", "gradientColor", "statusBarColor", "", "apTestStartTime", "J", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiInterferViewModel extends BaseViewModel {
    @NotNull
    private final p adjChannelChecker$delegate;
    private boolean adjChannelInterfer;
    @Nullable
    private String adjChannelNum;
    private boolean adjChannelValid;
    @NotNull
    private final p adjSignalChecker$delegate;
    @Nullable
    private String adjSignalMin;
    private boolean adjSignalValid;
    private int apCurrentChannel;
    @NotNull
    private final f0<a<Integer, Integer>> apDirtyLevelList;
    private int apFinalResult;
    @NotNull
    private ApInterferSettingParam apInterferParam;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<ChannelInterferResult> apTestAdjResult;
    @NotNull
    private final f0<ArrayList<ChannelInterferResult>> apTestAllData;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Boolean> apTestComplete;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<ChannelInterferResult> apTestIdenResult;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<ApTestInfo> apTestInfo;
    private long apTestStartTime;
    /* access modifiers changed from: private */
    public float averageSignalRssi;
    @NotNull
    private final ArrayList<Integer> bestChannelList;
    @NotNull
    private final p coChannelChecker$delegate;
    private boolean coChannelInterfer;
    @Nullable
    private String coChannelNum;
    private boolean coChannelValid;
    @NotNull
    private final p coSignalChecker$delegate;
    @Nullable
    private String coSignalMin;
    private boolean coSignalValid;
    @NotNull
    private final int[] colors;
    /* access modifiers changed from: private */
    @NotNull
    public final Application context;
    private int currentBand;
    private int currentChannelLevel;
    @NotNull
    private final p errorCodeLiveData$delegate;
    @NotNull
    private final f0<Pair<Integer, Integer>> gradientColor;
    @NotNull
    private final p interferApLiveData$delegate;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Boolean> isWifiAvailable;
    @NotNull
    private final ArrayList<Integer> labelCount;
    private boolean locationPermission;
    @NotNull
    private final ArrayList<Integer> maxChannels;
    @NotNull
    private final ArrayList<Integer> minChannels;
    /* access modifiers changed from: private */
    @NotNull
    public ApTestInfo originApTestInfo;
    @NotNull
    private final a<Integer, Integer> originalApDirtyLevelList;
    @NotNull
    private final ArrayList<ChannelInterferResult> originalApTestAllData;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<Integer> signalRssiArray;
    @Nullable
    private String signalTimes;
    @NotNull
    private final p signalTimesChecker$delegate;
    private boolean signalValid;
    private boolean startApTest;
    @NotNull
    private final f0<Integer> statusBarColor;
    /* access modifiers changed from: private */
    @NotNull
    public final WifiInterferRepository wifiInterferRepository = ((WifiInterferRepository) getKoin().y().t(n0.d(WifiInterferRepository.class), (up.a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final WifiRepository wifiRepository = ((WifiRepository) getKoin().y().t(n0.d(WifiRepository.class), (up.a) null, (gm.a<tp.a>) null));
    @NotNull
    private final p wirelessModule$delegate;
    private int worseChannel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WifiInterferViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        Application application2 = application;
        kotlin.jvm.internal.f0.p(application2, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        this.context = application2;
        this.wirelessModule$delegate = r.a(new WifiInterferViewModel$wirelessModule$2(this));
        this.errorCodeLiveData$delegate = r.a(new WifiInterferViewModel$errorCodeLiveData$2(this));
        this.minChannels = new ArrayList<>();
        this.maxChannels = new ArrayList<>();
        this.labelCount = new ArrayList<>();
        this.colors = new int[]{Color.rgb(255, 62, 128), Color.rgb(84, 97, 240), Color.rgb(WKSRecord.Service.STATSRV, 174, 68), Color.rgb(255, 115, 184), Color.rgb(61, 121, 242), Color.rgb(77, 214, 64), Color.rgb(f.f95303t, 27, 167), Color.rgb(25, 148, 255), Color.rgb(148, l.f94880h, 0), Color.rgb(f.f95296m, 77, f.f95296m), Color.rgb(0, 182, 242), Color.rgb(240, 180, 0), Color.rgb(192, 0, 230), Color.rgb(27, 179, 173), Color.rgb(255, tj.a.L, 0), Color.rgb(202, 120, 255), Color.rgb(0, 204, 204), Color.rgb(217, WKSRecord.Service.BL_IDM, 76), Color.rgb(166, 103, 230), Color.rgb(0, 153, 97), Color.rgb(255, 128, 0), Color.rgb(168, 140, 255), Color.rgb(38, 191, 89), Color.rgb(245, 98, 0), Color.rgb(WKSRecord.Service.STATSRV, 83, 204), Color.rgb(20, 204, 143), Color.rgb(235, 51, 14), Color.rgb(115, 115, 255), Color.rgb(63, 179, 40), Color.rgb(255, 101, 101)};
        this.signalTimes = "3";
        this.signalTimesChecker$delegate = r.a(new WifiInterferViewModel$signalTimesChecker$2(this));
        this.signalValid = true;
        this.coChannelInterfer = true;
        this.coSignalMin = "-90";
        this.coSignalChecker$delegate = r.a(new WifiInterferViewModel$coSignalChecker$2(this));
        this.coSignalValid = true;
        this.coChannelNum = c.f98594b;
        this.coChannelChecker$delegate = r.a(new WifiInterferViewModel$coChannelChecker$2(this));
        this.coChannelValid = true;
        this.adjChannelInterfer = true;
        this.adjSignalMin = "-90";
        this.adjSignalChecker$delegate = r.a(new WifiInterferViewModel$adjSignalChecker$2(this));
        this.adjSignalValid = true;
        this.adjChannelNum = c.f98594b;
        this.adjChannelChecker$delegate = r.a(new WifiInterferViewModel$adjChannelChecker$2(this));
        this.adjChannelValid = true;
        this.apInterferParam = new ApInterferSettingParam(0, false, 0, 0, false, 0, 0, 127, (u) null);
        this.interferApLiveData$delegate = r.a(new WifiInterferViewModel$interferApLiveData$2(this));
        this.originalApTestAllData = new ArrayList<>();
        this.apTestIdenResult = new ArrayList<>();
        this.apTestAdjResult = new ArrayList<>();
        this.originalApDirtyLevelList = new a<>();
        this.signalRssiArray = new ArrayList<>();
        this.bestChannelList = new ArrayList<>();
        this.averageSignalRssi = -70.0f;
        this.originApTestInfo = new ApTestInfo(getString(c.r.tools_connected_ssid), "", "", "", "-", "-", (String) null, (String) null, 192, (u) null);
        this.isWifiAvailable = new f0<>(Boolean.TRUE);
        this.apTestInfo = new f0<>();
        this.apTestAllData = new f0<>();
        this.apDirtyLevelList = new f0<>();
        this.apTestComplete = new f0<>(Boolean.FALSE);
        this.gradientColor = new f0<>();
        this.statusBarColor = new f0<>(Integer.valueOf(h.e(application.getResources(), c.f.tools_white, (Resources.Theme) null)));
        this.locationPermission = locationPermissionGranted(application);
        getChannels();
        getCurrentSsid();
        getApInterferSettingParam();
    }

    private final int calAdjacentFrequenciesLevel() {
        ArrayList<ChannelInterferResult> arrayList = this.apTestIdenResult;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = arrayList.iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            T next = it2.next();
            if (((ChannelInterferResult) next).getRssi() <= this.apInterferParam.getAdjacentMinSignal()) {
                z10 = false;
            }
            if (z10) {
                arrayList2.add(next);
            }
        }
        int size = arrayList2.size();
        int adjacentMax = this.apInterferParam.getAdjacentMax();
        if (size >= 0 && size <= adjacentMax) {
            return 0;
        }
        return size > adjacentMax * 2 ? 2 : 1;
    }

    private final int calIdenticalFrequenciesLevel() {
        ArrayList<ChannelInterferResult> arrayList = this.apTestIdenResult;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = arrayList.iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            T next = it2.next();
            if (((ChannelInterferResult) next).getRssi() <= this.apInterferParam.getIdenticalMinSignal()) {
                z10 = false;
            }
            if (z10) {
                arrayList2.add(next);
            }
        }
        int size = arrayList2.size();
        int identicalMax = this.apInterferParam.getIdenticalMax();
        if (size >= 0 && size <= identicalMax) {
            return 0;
        }
        return size > identicalMax * 2 ? 2 : 1;
    }

    private final int calLevel() {
        float f10 = this.averageSignalRssi;
        ArrayList s10 = CollectionsKt__CollectionsKt.s(Integer.valueOf(f10 <= -70.0f ? 2 : f10 > -50.0f ? 0 : 1));
        ApInterferSettingParam apInterferSettingParam = this.apInterferParam;
        if (apInterferSettingParam.getIdenticalTrigger()) {
            s10.add(Integer.valueOf(calIdenticalFrequenciesLevel()));
        }
        if (apInterferSettingParam.getAdjacentTrigger()) {
            s10.add(Integer.valueOf(calAdjacentFrequenciesLevel()));
        }
        return ((Number) CollectionsKt___CollectionsKt.P3(s10)).intValue();
    }

    private final int calMaxChannel(int i10) {
        if (i10 == 0) {
            return 13;
        }
        if (i10 != 1) {
            return i10 != 2 ? 13 : 165;
        }
        return 64;
    }

    private final int calMinChannel(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 != 1) {
            return i10 != 2 ? 0 : 145;
        }
        return 32;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0129  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void calRecommendChannel() {
        /*
            r12 = this;
            androidx.collection.a<java.lang.Integer, java.lang.Integer> r0 = r12.originalApDirtyLevelList
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0009
            return
        L_0x0009:
            androidx.collection.a<java.lang.Integer, java.lang.Integer> r0 = r12.originalApDirtyLevelList
            java.util.Set r0 = r0.keySet()
            java.lang.String r1 = "originalApDirtyLevelList.keys"
            kotlin.jvm.internal.f0.o(r0, r1)
            r1 = 0
            java.lang.Integer[] r2 = new java.lang.Integer[r1]
            java.lang.Object[] r0 = r0.toArray(r2)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
            kotlin.jvm.internal.f0.n(r0, r2)
            java.lang.Integer[] r0 = (java.lang.Integer[]) r0
            androidx.collection.a<java.lang.Integer, java.lang.Integer> r3 = r12.originalApDirtyLevelList
            java.util.Collection r3 = r3.values()
            java.lang.String r4 = "originalApDirtyLevelList.values"
            kotlin.jvm.internal.f0.o(r3, r4)
            java.lang.Integer[] r4 = new java.lang.Integer[r1]
            java.lang.Object[] r3 = r3.toArray(r4)
            kotlin.jvm.internal.f0.n(r3, r2)
            java.lang.Integer[] r3 = (java.lang.Integer[]) r3
            r4 = r3
            java.lang.Comparable[] r4 = (java.lang.Comparable[]) r4
            java.lang.Comparable r4 = kotlin.collections.ArraysKt___ArraysKt.Al(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            androidx.collection.a<java.lang.Integer, java.lang.Integer> r5 = r12.originalApDirtyLevelList
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
            r6 = 10000(0x2710, float:1.4013E-41)
        L_0x004d:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0096
            java.lang.Object r7 = r5.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getValue()
            java.lang.String r9 = "item.value"
            kotlin.jvm.internal.f0.o(r8, r9)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            if (r8 >= r6) goto L_0x004d
            java.lang.Object r8 = r7.getKey()
            java.lang.String r10 = "item.key"
            kotlin.jvm.internal.f0.o(r8, r10)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Boolean r8 = com.tplink.base.util.WifiUtil.d(r8)
            java.lang.String r10 = "channelSelect(item.key)"
            kotlin.jvm.internal.f0.o(r8, r10)
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x004d
            java.lang.Object r6 = r7.getValue()
            kotlin.jvm.internal.f0.o(r6, r9)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            goto L_0x004d
        L_0x0096:
            androidx.collection.a<java.lang.Integer, java.lang.Integer> r5 = r12.originalApDirtyLevelList
            int r7 = r12.apCurrentChannel
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object r5 = r5.get(r7)
            java.lang.Integer r5 = (java.lang.Integer) r5
            r7 = 1
            if (r5 != 0) goto L_0x00a8
            goto L_0x00b0
        L_0x00a8:
            int r5 = r5.intValue()
            if (r5 != r6) goto L_0x00b0
        L_0x00ae:
            r5 = r1
            goto L_0x00cf
        L_0x00b0:
            androidx.collection.a<java.lang.Integer, java.lang.Integer> r5 = r12.originalApDirtyLevelList
            int r8 = r12.apCurrentChannel
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r5 = r5.get(r8)
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r4)
            if (r5 == 0) goto L_0x00c4
            r5 = 2
            goto L_0x00cf
        L_0x00c4:
            if (r4 != 0) goto L_0x00c7
            goto L_0x00ce
        L_0x00c7:
            int r5 = r4.intValue()
            if (r5 != r6) goto L_0x00ce
            goto L_0x00ae
        L_0x00ce:
            r5 = r7
        L_0x00cf:
            r12.currentChannelLevel = r5
            androidx.collection.a<java.lang.Integer, java.lang.Integer> r5 = r12.originalApDirtyLevelList
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x00e0:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x010c
            java.lang.Object r9 = r5.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r10 = r9.getValue()
            java.lang.Integer r10 = (java.lang.Integer) r10
            if (r10 != 0) goto L_0x00f5
            goto L_0x00fd
        L_0x00f5:
            int r10 = r10.intValue()
            if (r10 != r6) goto L_0x00fd
            r10 = r7
            goto L_0x00fe
        L_0x00fd:
            r10 = r1
        L_0x00fe:
            if (r10 == 0) goto L_0x00e0
            java.lang.Object r10 = r9.getKey()
            java.lang.Object r9 = r9.getValue()
            r8.put(r10, r9)
            goto L_0x00e0
        L_0x010c:
            java.util.Set r5 = r8.keySet()
            java.lang.Integer[] r6 = new java.lang.Integer[r1]
            java.lang.Object[] r5 = r5.toArray(r6)
            kotlin.jvm.internal.f0.n(r5, r2)
            java.lang.Integer[] r5 = (java.lang.Integer[]) r5
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r6 = r5.length
            if (r6 != 0) goto L_0x0125
            r6 = r7
            goto L_0x0126
        L_0x0125:
            r6 = r1
        L_0x0126:
            r6 = r6 ^ r7
            if (r6 == 0) goto L_0x015e
            int r6 = r12.currentBand
            if (r6 != 0) goto L_0x0159
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r8 = r5.length
            r9 = r1
        L_0x0134:
            if (r9 >= r8) goto L_0x014c
            r10 = r5[r9]
            if (r10 != 0) goto L_0x013b
            goto L_0x0143
        L_0x013b:
            int r11 = r10.intValue()
            if (r11 != r7) goto L_0x0143
            r11 = r7
            goto L_0x0144
        L_0x0143:
            r11 = r1
        L_0x0144:
            if (r11 == 0) goto L_0x0149
            r6.add(r10)
        L_0x0149:
            int r9 = r9 + 1
            goto L_0x0134
        L_0x014c:
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L_0x0155
            r1 = r5[r1]
            goto L_0x015b
        L_0x0155:
            r2.addAll(r6)
            goto L_0x015e
        L_0x0159:
            r1 = r5[r1]
        L_0x015b:
            r2.add(r1)
        L_0x015e:
            java.util.ArrayList<java.lang.Integer> r1 = r12.bestChannelList
            r1.addAll(r2)
            int r1 = kotlin.collections.ArraysKt___ArraysKt.jg(r3, r4)
            r0 = r0[r1]
            java.lang.String r1 = "keys[values.indexOf(maxLevel)]"
            kotlin.jvm.internal.f0.o(r0, r1)
            int r0 = r0.intValue()
            r12.worseChannel = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel.calRecommendChannel():void");
    }

    private final int channelLabelCount(int i10) {
        if (i10 == 0) {
            return 14;
        }
        if (i10 != 1) {
            return i10 != 2 ? 14 : 6;
        }
        return 9;
    }

    public static /* synthetic */ String getApTestResultContent$default(WifiInterferViewModel wifiInterferViewModel, ApTestResult apTestResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            apTestResult = null;
        }
        return wifiInterferViewModel.getApTestResultContent(apTestResult);
    }

    private final void getChannels() {
        this.minChannels.add(Integer.valueOf(calMinChannel(0)));
        this.minChannels.add(Integer.valueOf(calMinChannel(1)));
        this.minChannels.add(Integer.valueOf(calMinChannel(2)));
        this.maxChannels.add(Integer.valueOf(calMaxChannel(0)));
        this.maxChannels.add(Integer.valueOf(calMaxChannel(1)));
        this.maxChannels.add(Integer.valueOf(calMaxChannel(2)));
        this.labelCount.add(Integer.valueOf(channelLabelCount(0)));
        this.labelCount.add(Integer.valueOf(channelLabelCount(1)));
        this.labelCount.add(Integer.valueOf(channelLabelCount(2)));
    }

    private final b<Integer> getErrorCodeLiveData() {
        return (b) this.errorCodeLiveData$delegate.getValue();
    }

    private final f0<InterferenceData> getInterferApLiveData() {
        Object value = this.interferApLiveData$delegate.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-interferApLiveData>(...)");
        return (f0) value;
    }

    /* access modifiers changed from: private */
    public final w getWirelessModule() {
        return (w) this.wirelessModule$delegate.getValue();
    }

    private final void handleTestSetting(InterferenceData interferenceData) {
        int i10;
        ApInterferSettingParam apInterferSettingParam = this.apInterferParam;
        List<InterferenceScanResult> identicalFrequencies = interferenceData.getIdenticalFrequencies();
        kotlin.jvm.internal.f0.o(identicalFrequencies, "data.identicalFrequencies");
        ArrayList<InterferenceScanResult> arrayList = new ArrayList<>();
        Iterator it2 = identicalFrequencies.iterator();
        while (true) {
            i10 = 0;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            Integer rssi = ((InterferenceScanResult) next).getRssi();
            kotlin.jvm.internal.f0.o(rssi, "it.rssi");
            if (rssi.intValue() >= apInterferSettingParam.getIdenticalMinSignal()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (InterferenceScanResult interferenceScanResult : arrayList) {
            String str = interferenceScanResult.getScanResult().SSID;
            String string = str == null || str.length() == 0 ? getString(c.r.tools_wifi_no_ssid) : interferenceScanResult.getScanResult().SSID;
            kotlin.jvm.internal.f0.o(string, "if (it.scanResult.SSID.i…SID\n                    }");
            Integer startChannel = interferenceScanResult.getStartChannel();
            kotlin.jvm.internal.f0.o(startChannel, "it.startChannel");
            int intValue = startChannel.intValue();
            Integer endChannel = interferenceScanResult.getEndChannel();
            kotlin.jvm.internal.f0.o(endChannel, "it.endChannel");
            int intValue2 = endChannel.intValue();
            Integer rssi2 = interferenceScanResult.getRssi();
            kotlin.jvm.internal.f0.o(rssi2, "it.rssi");
            ChannelInterferResult channelInterferResult = r13;
            ChannelInterferResult channelInterferResult2 = new ChannelInterferResult(0, string, intValue, intValue2, rssi2.intValue(), this.colors[u.g1(new kotlin.ranges.l(0, 29), Random.Default)], false, 64, (u) null);
            arrayList2.add(channelInterferResult);
        }
        List<InterferenceScanResult> adjacentFrequencies = interferenceData.getAdjacentFrequencies();
        kotlin.jvm.internal.f0.o(adjacentFrequencies, "data.adjacentFrequencies");
        ArrayList<InterferenceScanResult> arrayList3 = new ArrayList<>();
        for (Object next2 : adjacentFrequencies) {
            Integer rssi3 = ((InterferenceScanResult) next2).getRssi();
            kotlin.jvm.internal.f0.o(rssi3, "it.rssi");
            if (rssi3.intValue() >= apInterferSettingParam.getAdjacentMinSignal()) {
                arrayList3.add(next2);
            }
        }
        ArrayList arrayList4 = new ArrayList(v.Z(arrayList3, 10));
        for (InterferenceScanResult interferenceScanResult2 : arrayList3) {
            String str2 = interferenceScanResult2.getScanResult().SSID;
            String string2 = ((str2 == null || str2.length() == 0) ? 1 : i10) != 0 ? getString(c.r.tools_wifi_no_ssid) : interferenceScanResult2.getScanResult().SSID;
            kotlin.jvm.internal.f0.o(string2, "if (it.scanResult.SSID.i…SID\n                    }");
            Integer startChannel2 = interferenceScanResult2.getStartChannel();
            kotlin.jvm.internal.f0.o(startChannel2, "it.startChannel");
            int intValue3 = startChannel2.intValue();
            Integer endChannel2 = interferenceScanResult2.getEndChannel();
            kotlin.jvm.internal.f0.o(endChannel2, "it.endChannel");
            int intValue4 = endChannel2.intValue();
            Integer rssi4 = interferenceScanResult2.getRssi();
            kotlin.jvm.internal.f0.o(rssi4, "it.rssi");
            int intValue5 = rssi4.intValue();
            int i11 = this.colors[u.g1(new kotlin.ranges.l(i10, 29), Random.Default)];
            ChannelInterferResult channelInterferResult3 = r13;
            ChannelInterferResult channelInterferResult4 = new ChannelInterferResult(0, string2, intValue3, intValue4, intValue5, i11, false, 64, (u) null);
            arrayList4.add(channelInterferResult3);
            i10 = 0;
        }
        this.apTestIdenResult.addAll(arrayList2);
        this.apTestAdjResult.addAll(arrayList4);
        this.originalApTestAllData.clear();
        if (apInterferSettingParam.getIdenticalTrigger()) {
            this.originalApTestAllData.addAll(arrayList2);
        }
        if (apInterferSettingParam.getAdjacentTrigger()) {
            this.originalApTestAllData.addAll(arrayList4);
        }
    }

    private final void initApTestInfo() {
        getCurrentSsid();
        this.originApTestInfo.setTestTime(getDataTimeString(System.currentTimeMillis()));
    }

    public static /* synthetic */ void initSignalRssi$default(WifiInterferViewModel wifiInterferViewModel, x xVar, gm.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        wifiInterferViewModel.initSignalRssi(xVar, aVar);
    }

    private final void observeApInterfer(x xVar, g0<InterferenceData> g0Var) {
        getInterferApLiveData().p(xVar);
        getInterferApLiveData().j(xVar, g0Var);
    }

    public static /* synthetic */ void observeError$default(WifiInterferViewModel wifiInterferViewModel, x xVar, gm.l lVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = null;
        }
        wifiInterferViewModel.observeError(xVar, lVar);
    }

    /* access modifiers changed from: private */
    public static final void observeError$lambda$16(WifiInterferViewModel wifiInterferViewModel, gm.l lVar, Integer num) {
        kotlin.jvm.internal.f0.p(wifiInterferViewModel, "this$0");
        if (num == null || num.intValue() != -1002) {
            if ((num != null && num.intValue() == -1001) || (num != null && num.intValue() == -1003)) {
                kotlin.jvm.internal.f0.o(num, e.f17505f);
                wifiInterferViewModel.showErrorDialog(lVar, num.intValue());
            } else if (num != null) {
                num.intValue();
            }
        }
    }

    private final int parseBand(int i10) {
        boolean z10 = true;
        if (!(2400 <= i10 && i10 < 2501)) {
            if (5175 <= i10 && i10 < 5401) {
                return 1;
            }
            if (5740 > i10 || i10 >= 5901) {
                z10 = false;
            }
            if (z10) {
                return 2;
            }
        }
        return 0;
    }

    private final void renderColor(int i10) {
        f0<Pair<Integer, Integer>> f0Var;
        int i11;
        Pair pair;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    if (g.f53357a.f()) {
                        f0Var = this.gradientColor;
                        i11 = c.f.tools_ap_interfer_bad_gradient_high_contrast;
                        pair = new Pair(Integer.valueOf(getColor(i11)), Integer.valueOf(getColor(i11)));
                    } else {
                        f0Var = this.gradientColor;
                        i11 = c.f.tools_ap_interfer_bad_gradient_start;
                        pair = new Pair(Integer.valueOf(getColor(i11)), Integer.valueOf(getColor(c.f.tools_ap_interfer_bad_gradient_end)));
                    }
                } else {
                    return;
                }
            } else if (g.f53357a.f()) {
                f0Var = this.gradientColor;
                i11 = c.f.tools_ap_interfer_normal_gradient_high_contrast;
                pair = new Pair(Integer.valueOf(getColor(i11)), Integer.valueOf(getColor(i11)));
            } else {
                f0Var = this.gradientColor;
                i11 = c.f.tools_ap_interfer_normal_gradient_start;
                pair = new Pair(Integer.valueOf(getColor(i11)), Integer.valueOf(getColor(c.f.tools_ap_interfer_normal_gradient_end)));
            }
        } else if (g.f53357a.f()) {
            f0Var = this.gradientColor;
            i11 = c.f.tools_ap_interfer_good_gradient_high_contrast;
            pair = new Pair(Integer.valueOf(getColor(i11)), Integer.valueOf(getColor(i11)));
        } else {
            f0Var = this.gradientColor;
            i11 = c.f.tools_ap_interfer_good_gradient_start;
            pair = new Pair(Integer.valueOf(getColor(i11)), Integer.valueOf(getColor(c.f.tools_ap_interfer_good_gradient_end)));
        }
        f0Var.q(pair);
        this.statusBarColor.q(Integer.valueOf(h.e(this.context.getResources(), i11, (Resources.Theme) null)));
    }

    public static /* synthetic */ void requireSdk23$default(WifiInterferViewModel wifiInterferViewModel, gm.a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        wifiInterferViewModel.requireSdk23(aVar, aVar2);
    }

    private final void resetApTestData() {
        this.signalRssiArray.clear();
        this.apTestIdenResult.clear();
        this.apTestAdjResult.clear();
        this.originalApTestAllData.clear();
        this.apTestAllData.q(this.originalApTestAllData);
        this.originalApDirtyLevelList.clear();
        this.apDirtyLevelList.q(this.originalApDirtyLevelList);
        this.bestChannelList.clear();
        this.originApTestInfo = new ApTestInfo(getString(c.r.tools_connected_ssid), "", "", "", "-", "-", (String) null, (String) null, 192, (u) null);
    }

    /* access modifiers changed from: private */
    public final void saveAPTestData() {
        int i10 = this.apFinalResult;
        int i11 = this.apCurrentChannel;
        int calLevel = calLevel();
        ArrayList<Integer> arrayList = this.bestChannelList;
        int i12 = this.worseChannel;
        ApTestInfo f10 = this.apTestInfo.f();
        String ssid = f10 != null ? f10.getSsid() : null;
        ApTestInfo f11 = this.apTestInfo.f();
        String mac = f11 != null ? f11.getMac() : null;
        WiFiData wifiData = this.wifiRepository.getWifiData();
        Integer valueOf = wifiData != null ? Integer.valueOf(wifiData.getRssi()) : null;
        ApTestInfo f12 = this.apTestInfo.f();
        ApTestResult apTestResult = r1;
        ApTestResult apTestResult2 = new ApTestResult(i10, i11, calLevel, arrayList, i12, ssid, mac, valueOf, f12 != null ? f12.getTestTime() : null, this.averageSignalRssi, this.apTestIdenResult.size(), this.apTestAdjResult.size(), this.apInterferParam.getIdenticalTrigger(), this.apInterferParam.getAdjacentTrigger(), (String) null, this.originalApDirtyLevelList, this.currentBand, (Long) null, (String) null, this.originalApTestAllData, Long.valueOf(System.currentTimeMillis()), 409600, (u) null);
        ApTestResult apTestResult3 = apTestResult;
        CoroutineLaunchExtensionKt.l(v0.a(this), new WifiInterferViewModel$saveAPTestData$1(this, apTestResult3, (kotlin.coroutines.c<? super WifiInterferViewModel$saveAPTestData$1>) null), new WifiInterferViewModel$saveAPTestData$2(this));
        sk.c k10 = sk.c.k();
        Gson gson = new Gson();
        int level = apTestResult3.getLevel();
        int identicalFrequenciesNum = apTestResult3.getIdenticalFrequenciesNum();
        int adjacentFrequenciesNum = apTestResult3.getAdjacentFrequenciesNum();
        Long time = apTestResult3.getTime();
        k10.v(a.b.f66001g, "ActionTestSucceeded", gson.z(new GAApInterferResult(level, identicalFrequenciesNum, adjacentFrequenciesNum, time != null ? time.longValue() : System.currentTimeMillis() - this.apTestStartTime)));
    }

    private final void showErrorDialog(gm.l<? super Integer, d1> lVar, int i10) {
        getUiEvent().b().n(new com.tplink.lib.networktoolsbox.common.utils.c(new TpToolsErrMsg((String) null, (String) null, TpToolsErrorCode.ERROR_CODE_INTERFER_NO_FREQUENCY_INFO, (String) null, (String) null, (Integer) null, (Integer) null, new WifiInterferViewModel$showErrorDialog$1(lVar, i10), (gm.a) null, 379, (u) null)));
    }

    static /* synthetic */ void showErrorDialog$default(WifiInterferViewModel wifiInterferViewModel, gm.l lVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lVar = null;
        }
        wifiInterferViewModel.showErrorDialog(lVar, i10);
    }

    /* access modifiers changed from: private */
    public final void startApInterferTest(x xVar, gm.a<d1> aVar) {
        observeApInterfer(xVar, new a(this, aVar));
        getWirelessModule().t();
    }

    static /* synthetic */ void startApInterferTest$default(WifiInterferViewModel wifiInterferViewModel, x xVar, gm.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        wifiInterferViewModel.startApInterferTest(xVar, aVar);
    }

    /* access modifiers changed from: private */
    public static final void startApInterferTest$lambda$4(WifiInterferViewModel wifiInterferViewModel, gm.a aVar, InterferenceData interferenceData) {
        String str;
        WifiInterferViewModel wifiInterferViewModel2 = wifiInterferViewModel;
        InterferenceData interferenceData2 = interferenceData;
        kotlin.jvm.internal.f0.p(wifiInterferViewModel2, "this$0");
        int parseBand = wifiInterferViewModel2.parseBand(interferenceData.getSelfWifiInfo().getFrequency());
        wifiInterferViewModel2.currentBand = parseBand;
        if (parseBand == 1) {
            interferenceData.getChannelDirtyLevel().remove(38);
            interferenceData.getChannelDirtyLevel().remove(42);
            interferenceData.getChannelDirtyLevel().remove(46);
        }
        kotlin.jvm.internal.f0.o(interferenceData2, "data");
        wifiInterferViewModel2.handleTestSetting(interferenceData2);
        if (interferenceData.getSelfInterferenceScanResult() != null) {
            String ssid = interferenceData.getSelfWifiInfo().getSSID();
            int length = ssid.length();
            if (ssid.length() == 0) {
                str = wifiInterferViewModel2.getString(c.r.tools_wifi_no_ssid);
            } else {
                kotlin.jvm.internal.f0.o(ssid, SmartBulb.KEY_SSID);
                str = ssid.substring(1, length - 1);
                kotlin.jvm.internal.f0.o(str, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            String str2 = str;
            ArrayList<ChannelInterferResult> arrayList = wifiInterferViewModel2.originalApTestAllData;
            kotlin.jvm.internal.f0.o(str2, SmartBulb.KEY_SSID);
            Integer startChannel = interferenceData.getSelfInterferenceScanResult().getStartChannel();
            kotlin.jvm.internal.f0.o(startChannel, "data.selfInterferenceScanResult.startChannel");
            int intValue = startChannel.intValue();
            Integer endChannel = interferenceData.getSelfInterferenceScanResult().getEndChannel();
            kotlin.jvm.internal.f0.o(endChannel, "data.selfInterferenceScanResult.endChannel");
            int intValue2 = endChannel.intValue();
            Integer rssi = interferenceData.getSelfInterferenceScanResult().getRssi();
            kotlin.jvm.internal.f0.o(rssi, "data.selfInterferenceScanResult.rssi");
            arrayList.add(new ChannelInterferResult(0, str2, intValue, intValue2, rssi.intValue(), wifiInterferViewModel2.colors[u.g1(new kotlin.ranges.l(0, 29), Random.Default)], false, 64, (u) null));
            wifiInterferViewModel2.originalApDirtyLevelList.clear();
            wifiInterferViewModel2.originalApDirtyLevelList.putAll(interferenceData.getChannelDirtyLevel());
            wifiInterferViewModel2.apDirtyLevelList.q(wifiInterferViewModel2.originalApDirtyLevelList);
            Integer channel = interferenceData.getSelfInterferenceScanResult().getChannel();
            kotlin.jvm.internal.f0.o(channel, "data.selfInterferenceScanResult.channel");
            wifiInterferViewModel2.apCurrentChannel = channel.intValue();
        }
        wifiInterferViewModel2.apTestAllData.q(wifiInterferViewModel2.originalApTestAllData);
        int calLevel = wifiInterferViewModel.calLevel();
        wifiInterferViewModel2.apFinalResult = calLevel;
        wifiInterferViewModel.calRecommendChannel();
        wifiInterferViewModel2.renderColor(calLevel);
        ApTestInfo apTestInfo2 = wifiInterferViewModel2.originApTestInfo;
        apTestInfo2.setTitle(wifiInterferViewModel2.getApTestResultTitle(wifiInterferViewModel2.apFinalResult));
        apTestInfo2.setContent(getApTestResultContent$default(wifiInterferViewModel2, (ApTestResult) null, 1, (Object) null));
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @NotNull
    public final com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.a getAdjChannelChecker() {
        Object value = this.adjChannelChecker$delegate.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-adjChannelChecker>(...)");
        return (com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.a) value;
    }

    public final boolean getAdjChannelInterfer() {
        return this.adjChannelInterfer;
    }

    @Nullable
    public final String getAdjChannelNum() {
        return this.adjChannelNum;
    }

    public final boolean getAdjChannelValid() {
        return this.adjChannelValid;
    }

    @NotNull
    public final com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.a getAdjSignalChecker() {
        Object value = this.adjSignalChecker$delegate.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-adjSignalChecker>(...)");
        return (com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.a) value;
    }

    @Nullable
    public final String getAdjSignalMin() {
        return this.adjSignalMin;
    }

    public final boolean getAdjSignalValid() {
        return this.adjSignalValid;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0039, code lost:
        if (r5 < 14) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        if (r4 < 166) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0065, code lost:
        if (r4 < 65) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0077, code lost:
        if (r5 < 14) goto L_0x007b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getApDirtyLevelColumns() {
        /*
            r9 = this;
            int r0 = r9.currentBand
            androidx.collection.a<java.lang.Integer, java.lang.Integer> r1 = r9.originalApDirtyLevelList
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0011:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0089
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            r4 = 14
            java.lang.String r5 = "it.key"
            r6 = 1
            r7 = 0
            if (r0 == 0) goto L_0x0068
            if (r0 == r6) goto L_0x0052
            r8 = 2
            if (r0 == r8) goto L_0x003c
            java.lang.Object r8 = r3.getKey()
            kotlin.jvm.internal.f0.o(r8, r5)
            java.lang.Number r8 = (java.lang.Number) r8
            int r5 = r8.intValue()
            if (r5 < 0) goto L_0x007a
            if (r5 >= r4) goto L_0x007a
            goto L_0x007b
        L_0x003c:
            java.lang.Object r4 = r3.getKey()
            kotlin.jvm.internal.f0.o(r4, r5)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r5 = 145(0x91, float:2.03E-43)
            if (r5 > r4) goto L_0x007a
            r5 = 166(0xa6, float:2.33E-43)
            if (r4 >= r5) goto L_0x007a
            goto L_0x007b
        L_0x0052:
            java.lang.Object r4 = r3.getKey()
            kotlin.jvm.internal.f0.o(r4, r5)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r5 = 32
            if (r5 > r4) goto L_0x007a
            r5 = 65
            if (r4 >= r5) goto L_0x007a
            goto L_0x007b
        L_0x0068:
            java.lang.Object r8 = r3.getKey()
            kotlin.jvm.internal.f0.o(r8, r5)
            java.lang.Number r8 = (java.lang.Number) r8
            int r5 = r8.intValue()
            if (r5 < 0) goto L_0x007a
            if (r5 >= r4) goto L_0x007a
            goto L_0x007b
        L_0x007a:
            r6 = r7
        L_0x007b:
            if (r6 == 0) goto L_0x0011
            java.lang.Object r4 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            r2.put(r4, r3)
            goto L_0x0011
        L_0x0089:
            int r0 = r2.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel.getApDirtyLevelColumns():int");
    }

    @NotNull
    public final f0<androidx.collection.a<Integer, Integer>> getApDirtyLevelList() {
        return this.apDirtyLevelList;
    }

    public final void getApInterferSettingParam() {
        ApInterferSettingParam settingParams = this.wifiInterferRepository.getSettingParams(this.context);
        this.apInterferParam = settingParams;
        this.signalTimes = String.valueOf(settingParams.getSignalNum());
        this.signalValid = true;
        this.coChannelInterfer = settingParams.getIdenticalTrigger();
        this.coSignalMin = String.valueOf(settingParams.getIdenticalMinSignal());
        this.coSignalValid = true;
        this.coChannelNum = String.valueOf(settingParams.getIdenticalMax());
        this.coChannelValid = true;
        this.adjChannelInterfer = settingParams.getAdjacentTrigger();
        this.adjSignalMin = String.valueOf(settingParams.getAdjacentMinSignal());
        this.adjSignalValid = true;
        this.adjChannelNum = String.valueOf(settingParams.getAdjacentMax());
        this.adjChannelValid = true;
    }

    @NotNull
    public final f0<ArrayList<ChannelInterferResult>> getApTestAllData() {
        return this.apTestAllData;
    }

    @NotNull
    public final f0<Boolean> getApTestComplete() {
        return this.apTestComplete;
    }

    @NotNull
    public final f0<ApTestInfo> getApTestInfo() {
        return this.apTestInfo;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000c, code lost:
        if (r3 == 2) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
        if (r3 == 2) goto L_0x001a;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getApTestResultContent(@org.jetbrains.annotations.Nullable com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult r3) {
        /*
            r2 = this;
            r0 = 2
            r1 = 1
            if (r3 != 0) goto L_0x000f
            int r3 = r2.calLevel()
            if (r3 == 0) goto L_0x0020
            if (r3 == r1) goto L_0x001d
            if (r3 == r0) goto L_0x001a
            goto L_0x001d
        L_0x000f:
            int r3 = r3.getCurrentChannelLevel()
            if (r3 == 0) goto L_0x0020
            if (r3 == r1) goto L_0x001d
            if (r3 == r0) goto L_0x001a
            goto L_0x001d
        L_0x001a:
            int r3 = com.tplink.lib.networktoolsbox.c.r.tools_ap_test_content_high
            goto L_0x0022
        L_0x001d:
            int r3 = com.tplink.lib.networktoolsbox.c.r.tools_ap_test_content_medium
            goto L_0x0022
        L_0x0020:
            int r3 = com.tplink.lib.networktoolsbox.c.r.tools_ap_test_content_low
        L_0x0022:
            java.lang.String r3 = r2.getString(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel.getApTestResultContent(com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult):java.lang.String");
    }

    @NotNull
    public final String getApTestResultTitle(int i10) {
        return getString(i10 != 0 ? (i10 == 1 || i10 != 2) ? c.r.tools_ap_test_normal : c.r.tools_ap_test_bad : c.r.tools_ap_test_good);
    }

    @NotNull
    public final com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.a getCoChannelChecker() {
        Object value = this.coChannelChecker$delegate.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-coChannelChecker>(...)");
        return (com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.a) value;
    }

    public final boolean getCoChannelInterfer() {
        return this.coChannelInterfer;
    }

    @Nullable
    public final String getCoChannelNum() {
        return this.coChannelNum;
    }

    public final boolean getCoChannelValid() {
        return this.coChannelValid;
    }

    @NotNull
    public final com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.a getCoSignalChecker() {
        Object value = this.coSignalChecker$delegate.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-coSignalChecker>(...)");
        return (com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.a) value;
    }

    @Nullable
    public final String getCoSignalMin() {
        return this.coSignalMin;
    }

    public final boolean getCoSignalValid() {
        return this.coSignalValid;
    }

    public final int getCurrentBand() {
        return this.currentBand;
    }

    public final void getCurrentSsid() {
        CoroutineLaunchExtensionKt.l(v0.a(this), new WifiInterferViewModel$getCurrentSsid$1(this, (kotlin.coroutines.c<? super WifiInterferViewModel$getCurrentSsid$1>) null), WifiInterferViewModel$getCurrentSsid$2.INSTANCE);
    }

    @NotNull
    public final f0<Pair<Integer, Integer>> getGradientColor() {
        return this.gradientColor;
    }

    @NotNull
    public final f0<Boolean> getIsWifiAvailable() {
        return this.isWifiAvailable;
    }

    @NotNull
    public final ArrayList<Integer> getLabelCount() {
        return this.labelCount;
    }

    @NotNull
    public final ArrayList<Integer> getMaxChannels() {
        return this.maxChannels;
    }

    @NotNull
    public final ArrayList<Integer> getMinChannels() {
        return this.minChannels;
    }

    @Nullable
    public final String getSignalTimes() {
        return this.signalTimes;
    }

    @NotNull
    public final com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.a getSignalTimesChecker() {
        Object value = this.signalTimesChecker$delegate.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-signalTimesChecker>(...)");
        return (com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.a) value;
    }

    public final boolean getSignalValid() {
        return this.signalValid;
    }

    public final boolean getStartApTest() {
        return this.startApTest;
    }

    @NotNull
    public final f0<Integer> getStatusBarColor() {
        return this.statusBarColor;
    }

    public final void initSignalRssi(@NotNull x xVar, @Nullable gm.a<d1> aVar) {
        kotlin.jvm.internal.f0.p(xVar, "lifecycleOwner");
        this.apTestStartTime = System.currentTimeMillis();
        resetApTestData();
        this.apTestComplete.q(Boolean.FALSE);
        this.startApTest = true;
        initApTestInfo();
        CoroutineLaunchExtensionKt.k(v0.a(this), 200, this.apInterferParam.getSignalNum(), (CoroutineContext) null, (CoroutineStart) null, new WifiInterferViewModel$initSignalRssi$1(this, (kotlin.coroutines.c<? super WifiInterferViewModel$initSignalRssi$1>) null), new WifiInterferViewModel$initSignalRssi$2(this, xVar, aVar), 12, (Object) null);
    }

    public final void observeError(@NotNull x xVar, @Nullable gm.l<? super Integer, d1> lVar) {
        kotlin.jvm.internal.f0.p(xVar, "lifecycleOwner");
        getErrorCodeLiveData().p(xVar);
        getErrorCodeLiveData().j(xVar, new b(this, lVar));
    }

    public final void requireSdk23(@Nullable gm.a<d1> aVar, @Nullable gm.a<d1> aVar2) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = kotlin.text.t.X0(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void saveApInterferSettingParam() {
        /*
            r11 = this;
            com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApInterferSettingParam r8 = new com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApInterferSettingParam
            java.lang.String r0 = r11.signalTimes
            if (r0 == 0) goto L_0x0011
            java.lang.Integer r0 = kotlin.text.t.X0(r0)
            if (r0 == 0) goto L_0x0011
            int r0 = r0.intValue()
            goto L_0x0012
        L_0x0011:
            r0 = 3
        L_0x0012:
            r1 = r0
            boolean r2 = r11.coChannelInterfer
            java.lang.String r0 = r11.coSignalMin
            r3 = -90
            if (r0 == 0) goto L_0x0027
            java.lang.Integer r0 = kotlin.text.t.X0(r0)
            if (r0 == 0) goto L_0x0027
            int r0 = r0.intValue()
            r4 = r0
            goto L_0x0028
        L_0x0027:
            r4 = r3
        L_0x0028:
            java.lang.String r0 = r11.coChannelNum
            r5 = 5
            if (r0 == 0) goto L_0x0039
            java.lang.Integer r0 = kotlin.text.t.X0(r0)
            if (r0 == 0) goto L_0x0039
            int r0 = r0.intValue()
            r6 = r0
            goto L_0x003a
        L_0x0039:
            r6 = r5
        L_0x003a:
            boolean r7 = r11.adjChannelInterfer
            java.lang.String r0 = r11.adjSignalMin
            if (r0 == 0) goto L_0x004c
            java.lang.Integer r0 = kotlin.text.t.X0(r0)
            if (r0 == 0) goto L_0x004c
            int r0 = r0.intValue()
            r9 = r0
            goto L_0x004d
        L_0x004c:
            r9 = r3
        L_0x004d:
            java.lang.String r0 = r11.adjChannelNum
            if (r0 == 0) goto L_0x005d
            java.lang.Integer r0 = kotlin.text.t.X0(r0)
            if (r0 == 0) goto L_0x005d
            int r0 = r0.intValue()
            r10 = r0
            goto L_0x005e
        L_0x005d:
            r10 = r5
        L_0x005e:
            r0 = r8
            r3 = r4
            r4 = r6
            r5 = r7
            r6 = r9
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r11.apInterferParam = r8
            com.tplink.lib.networktoolsbox.common.repository.WifiInterferRepository r0 = r11.wifiInterferRepository
            android.app.Application r1 = r11.context
            r0.saveSettingParams(r1, r8)
            sk.c r0 = sk.c.k()
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApInterferSettingParam r2 = r11.apInterferParam
            java.lang.String r1 = r1.z(r2)
            java.lang.String r2 = "CategoryToolBoxApInterference"
            java.lang.String r3 = "ActionTestSettings"
            r0.v(r2, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel.saveApInterferSettingParam():void");
    }

    public final void setAdjChannelInterfer(boolean z10) {
        this.adjChannelInterfer = z10;
    }

    public final void setAdjChannelNum(@Nullable String str) {
        this.adjChannelNum = str;
    }

    public final void setAdjChannelValid(boolean z10) {
        this.adjChannelValid = z10;
    }

    public final void setAdjSignalMin(@Nullable String str) {
        this.adjSignalMin = str;
    }

    public final void setAdjSignalValid(boolean z10) {
        this.adjSignalValid = z10;
    }

    public final void setCoChannelInterfer(boolean z10) {
        this.coChannelInterfer = z10;
    }

    public final void setCoChannelNum(@Nullable String str) {
        this.coChannelNum = str;
    }

    public final void setCoChannelValid(boolean z10) {
        this.coChannelValid = z10;
    }

    public final void setCoSignalMin(@Nullable String str) {
        this.coSignalMin = str;
    }

    public final void setCoSignalValid(boolean z10) {
        this.coSignalValid = z10;
    }

    public final void setCurrentBand(int i10) {
        this.currentBand = i10;
    }

    public final void setSignalTimes(@Nullable String str) {
        this.signalTimes = str;
    }

    public final void setSignalValid(boolean z10) {
        this.signalValid = z10;
    }

    public final void setStartApTest(boolean z10) {
        this.startApTest = z10;
    }
}
