package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.IntegerRes;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.content.res.h;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.m;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.g0;
import androidx.lifecycle.y;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.l;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.base.entity.wireless.wirelessdata.SpeedRealtimeData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceScanResult;
import com.tplink.base.module.q;
import com.tplink.base.util.a0;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.ui.dashboardview.view.DashboardView;
import com.tplink.lib.networktoolsbox.common.widget.TPRatingBar;
import com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel;
import ec.a;
import ic.t;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.d1;
import kotlin.j0;
import kotlin.jvm.internal.f0;
import kotlin.p;
import kotlin.random.Random;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.apache.commons.net.telnet.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xbill.DNS.WKSRecord;
import sb.c;
import sb.d;

@Route(path = "/wifi/Main")
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0001B\b¢\u0006\u0005\b\u0010\u0001J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0003J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0002J$\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002J\u0012\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u000fH\u0002J\b\u0010\u001e\u001a\u00020\u0004H\u0002J\b\u0010\u001f\u001a\u00020\u0004H\u0002J\b\u0010 \u001a\u00020\u0004H\u0002J/\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u0010\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H\u0002J\b\u0010*\u001a\u00020\u0004H\u0002J+\u0010/\u001a\u00020\u00042\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\b/\u00100J+\u00101\u001a\u00020\u00042\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\b1\u00100JI\u00106\u001a\u00020\u00042\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\f\u00102\u001a\b\u0012\u0004\u0012\u00020,0+2\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001032\b\b\u0002\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b6\u00107J\u0016\u00109\u001a\u00020\u00042\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000403H\u0002J\b\u0010:\u001a\u00020\u0004H\u0002J\u001a\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020;2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002J\u0012\u0010@\u001a\u00020\u00022\b\u0010?\u001a\u0004\u0018\u00010>H\u0014J\u0012\u0010A\u001a\u00020\u00042\b\u0010?\u001a\u0004\u0018\u00010>H\u0014J\b\u0010B\u001a\u00020\u0004H\u0014J\b\u0010C\u001a\u00020\u000fH\u0014J\b\u0010D\u001a\u00020\u0004H\u0014J\b\u0010E\u001a\u00020\u0004H\u0007J\u0006\u0010F\u001a\u00020\u0004R\u0016\u0010I\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0016\u0010M\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010HR\u0016\u0010O\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010HR\u001b\u0010U\u001a\u00020P8BX\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0002¢\u0006\f\n\u0004\bW\u0010R\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0002¢\u0006\f\n\u0004\b\\\u0010R\u001a\u0004\b]\u0010^R\u001b\u0010b\u001a\u00020[8BX\u0002¢\u0006\f\n\u0004\b`\u0010R\u001a\u0004\ba\u0010^R\u001b\u0010e\u001a\u00020[8BX\u0002¢\u0006\f\n\u0004\bc\u0010R\u001a\u0004\bd\u0010^R<\u0010j\u001a*\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0fj\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+`g8\u0002X\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010m\u001a\u00020\u00168\u0002XD¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010o\u001a\u00020\u00168\u0002XD¢\u0006\u0006\n\u0004\bn\u0010lR0\u0010q\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020,0fj\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020,`g8\u0002X\u0004¢\u0006\u0006\n\u0004\bp\u0010iR\u0016\u0010s\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010LR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020u0t8\u0002X\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020u0t8\u0002X\u0004¢\u0006\u0006\n\u0004\by\u0010wR\u0014\u0010~\u001a\u00020{8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b|\u0010}¨\u0006\u0001"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/t;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "f4", "Y3", "c4", "q4", "b4", "a4", "R4", "Z4", "N4", "G4", "", "it", "k4", "j4", "S4", "Landroid/widget/TextView;", "contentTv", "", "text", "Landroid/graphics/drawable/Drawable;", "drawable", "w4", "E4", "autoStart", "n4", "l4", "e5", "f5", "", "speed", "unit", "", "A4", "(FLjava/lang/String;Ljava/lang/Integer;)V", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "interfereData", "Z3", "x4", "", "Landroid/view/View;", "viewAnims", "views", "y4", "([Landroid/view/View;[Landroid/view/View;)V", "i4", "viewContents", "Lkotlin/Function0;", "endBlock", "isIncreacePercent", "g4", "([Landroid/view/View;[Landroid/view/View;Lgm/a;Z)V", "successBlock", "m4", "X3", "Lcom/github/mikephil/charting/charts/LineChart;", "chart", "p4", "Landroid/os/Bundle;", "savedInstanceState", "R3", "e2", "onResume", "O1", "Z1", "Q3", "D4", "X", "I", "maxChannelNum", "Y", "minChannelNum", "Z", "maxSignalStrength", "b1", "minSignalStrength", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineViewModel;", "i1", "Lkotlin/p;", "V3", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryModalFragment;", "v1", "U3", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryModalFragment;", "historyModalSheet", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity$a;", "x1", "S3", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity$a;", "bandAnimListener", "y1", "T3", "downloadAnimListener", "V1", "W3", "uploadAnimListener", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "b2", "Ljava/util/HashMap;", "moduleViewMap", "i2", "Ljava/lang/String;", "ANIM_VIEW_ARRAY", "v2", "VIEW_ARRAY", "w2", "moduleLayoutMap", "x2", "mLocationPermissionNeedUpdate", "Landroidx/lifecycle/g0;", "Lcom/tplink/base/entity/wireless/wirelessdata/SpeedRealtimeData;", "y2", "Landroidx/lifecycle/g0;", "speedDownloadDataObserver", "O2", "speedUploadDataObserver", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "()V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WirelessExamineActivity extends BaseActivity<t> implements CoroutineScope {
    private static c V2;
    @NotNull
    @SuppressLint({"ResourceType"})
    private final g0<SpeedRealtimeData> O2 = new b0(this);
    @NotNull
    private final p V1 = r.a(new WirelessExamineActivity$uploadAnimListener$2(this));
    private final /* synthetic */ CoroutineScope W = CoroutineScopeKt.MainScope();
    /* access modifiers changed from: private */
    public int X;
    /* access modifiers changed from: private */
    public int Y;
    /* access modifiers changed from: private */
    public int Z;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public int f55079b1;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public final HashMap<String, View[]> f55080b2 = new HashMap<>();
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    private final p f55081i1 = r.a(new WirelessExamineActivity$mViewModel$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public final String f55082i2 = "animView";
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private final p f55083v1 = r.a(WirelessExamineActivity$historyModalSheet$2.f55091a);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    public final String f55084v2 = "view";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    public final HashMap<String, View> f55085w2 = new HashMap<>();
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    private final p f55086x1 = r.a(new WirelessExamineActivity$bandAnimListener$2(this));
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public boolean f55087x2;
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    private final p f55088y1 = r.a(new WirelessExamineActivity$downloadAnimListener$2(this));
    @NotNull
    @SuppressLint({"ResourceType"})

    /* renamed from: y2  reason: collision with root package name */
    private final g0<SpeedRealtimeData> f55089y2 = new a0(this);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016J(\u0010\n\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J0\u0010\r\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J(\u0010\u000e\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J(\u0010\u000f\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity$a;", "Landroidx/databinding/m$a;", "Landroidx/databinding/ObservableArrayList;", "Lcom/tplink/base/entity/wireless/wirelessdata/SpeedRealtimeData;", "sender", "Lkotlin/d1;", "j", "", "positionStart", "itemCount", "n", "fromPosition", "toPosition", "m", "l", "k", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/SpeedTestShowView;", "a", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/SpeedTestShowView;", "pingTestShowView", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/SpeedTestShowView;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    private static final class a extends m.a<ObservableArrayList<SpeedRealtimeData>> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final SpeedTestShowView f55090a;

        public a(@NotNull SpeedTestShowView speedTestShowView) {
            f0.p(speedTestShowView, "pingTestShowView");
            this.f55090a = speedTestShowView;
        }

        /* renamed from: j */
        public void a(@Nullable ObservableArrayList<SpeedRealtimeData> observableArrayList) {
            td.a.c("RTTChangeListenner onchange");
        }

        /* renamed from: k */
        public void f(@Nullable ObservableArrayList<SpeedRealtimeData> observableArrayList, int i10, int i11) {
            td.a.c("RTTChangeListenner onItemRangeChanged");
        }

        /* renamed from: l */
        public void g(@Nullable ObservableArrayList<SpeedRealtimeData> observableArrayList, int i10, int i11) {
            if (observableArrayList != null) {
                ArrayList arrayList = new ArrayList();
                int size = observableArrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    arrayList.add(Float.valueOf(((SpeedRealtimeData) observableArrayList.get(i12)).speed));
                }
                this.f55090a.setSpeedList(arrayList);
            }
            td.a.c("RTTChangeListenner insert");
        }

        /* renamed from: m */
        public void h(@Nullable ObservableArrayList<SpeedRealtimeData> observableArrayList, int i10, int i11, int i12) {
            td.a.c("RTTChangeListenner move");
        }

        /* renamed from: n */
        public void i(@Nullable ObservableArrayList<SpeedRealtimeData> observableArrayList, int i10, int i11) {
            if (observableArrayList != null) {
                ArrayList arrayList = new ArrayList();
                int size = observableArrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    arrayList.add(Float.valueOf(((SpeedRealtimeData) observableArrayList.get(i12)).speed));
                }
                this.f55090a.setSpeedList(arrayList);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity$b", "Lcom/github/mikephil/charting/formatter/l;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "j", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends l {
        b() {
        }

        @NotNull
        public String j(@Nullable Entry entry) {
            return String.valueOf(entry != null ? entry.b() : null);
        }
    }

    private final void A4(float f10, String str, @IntegerRes Integer num) {
        ((t) J1()).S4.setPercent(V3().getSpeedPercent(f10), String.valueOf(new BigDecimal((double) f10).setScale(1, 4).floatValue()));
        if (str != null) {
            ((t) J1()).S4.setText(str);
        }
        if (num != null) {
            ((t) J1()).S4.setTextDrawable(num.intValue());
        }
    }

    static /* synthetic */ void B4(WirelessExamineActivity wirelessExamineActivity, float f10, String str, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        wirelessExamineActivity.A4(f10, str, num);
    }

    public static final /* synthetic */ t C3(WirelessExamineActivity wirelessExamineActivity) {
        return (t) wirelessExamineActivity.J1();
    }

    /* access modifiers changed from: private */
    public static final void C4(WirelessExamineActivity wirelessExamineActivity, SpeedRealtimeData speedRealtimeData) {
        f0.p(wirelessExamineActivity, "this$0");
        wirelessExamineActivity.A4(speedRealtimeData.speed, wirelessExamineActivity.getString(c.r.tools_Mbps), Integer.valueOf(c.h.tools_speed_pannel_upload));
        wirelessExamineActivity.V3().getUploadResultArray().add(speedRealtimeData);
    }

    private final void E4() {
        V3().getLocationPermissionGranted().j(this, new c0(new WirelessExamineActivity$subscribeLocationPermissionGranted$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void F4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void G4() {
        V3().getSignalComplete().j(this, new m0(new WirelessExamineActivity$subscribeTestComplete$1(this)));
        V3().getSafeComplete().j(this, new n0(new WirelessExamineActivity$subscribeTestComplete$2(this)));
        V3().getSpeedComplete().j(this, new m(new WirelessExamineActivity$subscribeTestComplete$3(this)));
        V3().getPingComplete().j(this, new n(new WirelessExamineActivity$subscribeTestComplete$4(this)));
        V3().getInterfereComplete().j(this, new o(new WirelessExamineActivity$subscribeTestComplete$5(this)));
        V3().getExamineComplete().j(this, new p(new WirelessExamineActivity$subscribeTestComplete$6(this)));
    }

    /* access modifiers changed from: private */
    public static final void H4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void K4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void N4() {
        V3().getTestControlStatus().j(this, new d0(new WirelessExamineActivity$subscribeTestLiveData$1(this)));
        for (com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a aVar : V3().getTestControlList()) {
            aVar.d().j(this, new e0(new WirelessExamineActivity$subscribeTestLiveData$2$1(aVar)));
        }
        V3().getErrorCodeLiveData().j(this, new f0(new WirelessExamineActivity$subscribeTestLiveData$3(this)));
    }

    /* access modifiers changed from: private */
    public static final void O4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void P4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Q4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @SuppressLint({"SetTextI18n"})
    private final void R4() {
        Z4();
        N4();
        G4();
        S4();
        E4();
    }

    /* access modifiers changed from: private */
    public final a S3() {
        return (a) this.f55086x1.getValue();
    }

    private final void S4() {
        V3().getSignalTestViewData().j(this, new l(new WirelessExamineActivity$subscribeViewData$1(this)));
        V3().getSafeTestViewData().j(this, new w(new WirelessExamineActivity$subscribeViewData$2(this)));
        V3().getDownloadSpeedData().j(this, this.f55089y2);
        V3().getUploadSpeedData().j(this, this.O2);
        V3().getSpeedTestViewData().j(this, new g0(new WirelessExamineActivity$subscribeViewData$3(this)));
        V3().getPingTestViewData().j(this, new h0(new WirelessExamineActivity$subscribeViewData$4(this)));
        V3().getInterferenceTestViewData().j(this, new i0(new WirelessExamineActivity$subscribeViewData$5(this)));
        V3().getInfoTestViewData().j(this, new j0(new WirelessExamineActivity$subscribeViewData$6(this)));
    }

    /* access modifiers changed from: private */
    public final a T3() {
        return (a) this.f55088y1.getValue();
    }

    /* access modifiers changed from: private */
    public static final void T4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final ExamHistoryModalFragment U3() {
        return (ExamHistoryModalFragment) this.f55083v1.getValue();
    }

    /* access modifiers changed from: private */
    public static final void U4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final WirelessExamineViewModel V3() {
        return (WirelessExamineViewModel) this.f55081i1.getValue();
    }

    /* access modifiers changed from: private */
    public static final void V4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final a W3() {
        return (a) this.V1.getValue();
    }

    /* access modifiers changed from: private */
    public static final void W4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void X3() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getPackageName(), (String) null));
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public static final void X4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void Y3() {
        V3().doInit();
        V3().initTestControlList(NetworkToolsBox.Companion.d());
    }

    /* access modifiers changed from: private */
    public static final void Y4(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void Z3(InterfereData interfereData) {
        int i10;
        LineChart lineChart = ((t) J1()).f66792q;
        f0.o(lineChart, "viewBinding.interfereChart");
        ArrayList arrayList = new ArrayList();
        InterferenceData source = interfereData.getSource();
        if (source != null) {
            arrayList.addAll(source.getIdenticalFrequencies());
            arrayList.addAll(source.getAdjacentFrequencies());
            InterferenceScanResult selfInterferenceScanResult = source.getSelfInterferenceScanResult();
            if (selfInterferenceScanResult != null) {
                f0.o(selfInterferenceScanResult, "selfInterferenceScanResult");
                arrayList.add(new InterferenceScanResult(selfInterferenceScanResult.getChannel(), selfInterferenceScanResult.getChannelWidth(), selfInterferenceScanResult.getStartChannel(), selfInterferenceScanResult.getEndChannel(), selfInterferenceScanResult.getRssi(), selfInterferenceScanResult.getScanResult()));
            }
        }
        Integer startChannel = arrayList.isEmpty() ^ true ? ((InterferenceScanResult) arrayList.get(0)).getStartChannel() : 0;
        if (!arrayList.isEmpty()) {
            Integer rssi = ((InterferenceScanResult) arrayList.get(0)).getRssi();
            f0.o(rssi, "{\n            source[0].rssi\n        }");
            i10 = rssi.intValue();
        } else {
            i10 = 0;
        }
        this.f55079b1 = i10;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = -100;
        for (int i13 = 0; i13 < size; i13++) {
            Object obj = arrayList.get(i13);
            f0.o(obj, "source[i]");
            InterferenceScanResult interferenceScanResult = (InterferenceScanResult) obj;
            Integer rssi2 = interferenceScanResult.getRssi();
            f0.o(rssi2, "item.rssi");
            if (rssi2.intValue() >= -100) {
                Integer startChannel2 = interferenceScanResult.getStartChannel();
                f0.o(startChannel2, "item.startChannel");
                int intValue = startChannel2.intValue();
                f0.o(startChannel, "minChannel");
                if (intValue < startChannel.intValue()) {
                    startChannel = interferenceScanResult.getStartChannel();
                }
                Integer endChannel = interferenceScanResult.getEndChannel();
                f0.o(endChannel, "item.endChannel");
                if (endChannel.intValue() > i11) {
                    Integer endChannel2 = interferenceScanResult.getEndChannel();
                    f0.o(endChannel2, "item.endChannel");
                    i11 = endChannel2.intValue();
                }
                Integer rssi3 = interferenceScanResult.getRssi();
                f0.o(rssi3, "item.rssi");
                if (rssi3.intValue() > i12) {
                    Integer rssi4 = interferenceScanResult.getRssi();
                    f0.o(rssi4, "item.rssi");
                    i12 = rssi4.intValue();
                }
                Integer rssi5 = interferenceScanResult.getRssi();
                f0.o(rssi5, "item.rssi");
                if (rssi5.intValue() < this.f55079b1) {
                    Integer rssi6 = interferenceScanResult.getRssi();
                    f0.o(rssi6, "item.rssi");
                    this.f55079b1 = rssi6.intValue();
                }
            }
        }
        f0.o(startChannel, "minChannel");
        if (startChannel.intValue() < 1) {
            startChannel = 1;
        }
        this.Z = i12;
        this.X = i11;
        f0.o(startChannel, "minChannel");
        this.Y = startChannel.intValue();
        XAxis xAxis = lineChart.getXAxis();
        if (f0.g(interfereData.getCurrentFrequency(), "2.4G")) {
            xAxis.c0(13.0f);
            xAxis.e0(1.0f);
            xAxis.q0(13);
        } else {
            xAxis.G = (float) i11;
            xAxis.H = (float) startChannel.intValue();
            xAxis.q0(0);
        }
        xAxis.l0(1.0f);
        xAxis.m0(false);
        xAxis.j0(true);
        Resources resources = getResources();
        int i14 = c.f.tools_chart_text_color;
        xAxis.h(h.e(resources, i14, (Resources.Theme) null));
        xAxis.h0(false);
        xAxis.n0(Color.parseColor("#E0E0E0"));
        xAxis.g0(true);
        xAxis.a0(1.0f);
        xAxis.Y(Color.parseColor("#E0E0E0"));
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        YAxis axisLeft = lineChart.getAxisLeft();
        axisLeft.G = (float) (i12 + 10);
        axisLeft.e0(-100.0f);
        axisLeft.l0(5.0f);
        axisLeft.m0(false);
        axisLeft.h0(true);
        axisLeft.n0(Color.parseColor("#E0E0E0"));
        axisLeft.o0(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        axisLeft.h(h.e(getResources(), i14, (Resources.Theme) null));
        lineChart.getAxisRight().g(false);
        Legend legend = lineChart.getLegend();
        legend.g(false);
        legend.h(h.e(getResources(), i14, (Resources.Theme) null));
        com.github.mikephil.charting.components.c description = lineChart.getDescription();
        description.g(false);
        description.q(getString(c.r.tools_interfer_line_chart_legend_x));
        lineChart.setTouchEnabled(false);
    }

    private final void Z4() {
        V3().getWifiStatus().j(this, new q(new WirelessExamineActivity$subscribeWifiInfo$1(this)));
        V3().getProgress().j(this, new r(new WirelessExamineActivity$subscribeWifiInfo$2(this)));
        V3().getWifiRating().j(this, new s(new WirelessExamineActivity$subscribeWifiInfo$3(this)));
        V3().getExamining().j(this, new t(new WirelessExamineActivity$subscribeWifiInfo$4(this)));
    }

    private final void a4() {
        this.f55085w2.putAll(u0.W(j0.a(TestControlEnum.SIGNAL_TEST.toString(), ((t) J1()).O2), j0.a(TestControlEnum.SAFE_TEST.toString(), ((t) J1()).V1), j0.a(TestControlEnum.SPEED_TEST.toString(), ((t) J1()).P9), j0.a(TestControlEnum.PING_TEST.toString(), ((t) J1()).I), j0.a(TestControlEnum.INTERFERENCE_TEST.toString(), ((t) J1()).f66796s), j0.a(TestControlEnum.INFO_TEST.toString(), ((t) J1()).f66814xd)));
    }

    /* access modifiers changed from: private */
    public static final void a5(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void b4() {
        HashMap<String, View[]> hashMap = this.f55080b2;
        StringBuilder sb2 = new StringBuilder();
        TestControlEnum testControlEnum = TestControlEnum.SIGNAL_TEST;
        sb2.append(testControlEnum);
        sb2.append(this.f55082i2);
        String str = testControlEnum + this.f55084v2;
        TextView textView = ((t) J1()).f66813x2;
        f0.o(textView, "viewBinding.signalContentTv");
        ImageView imageView = ((t) J1()).f66817y2;
        f0.o(imageView, "viewBinding.signalImg");
        View[] viewArr = {textView, imageView};
        StringBuilder sb3 = new StringBuilder();
        TestControlEnum testControlEnum2 = TestControlEnum.SAFE_TEST;
        sb3.append(testControlEnum2);
        sb3.append(this.f55082i2);
        String sb4 = sb3.toString();
        LottieAnimationView lottieAnimationView = ((t) J1()).Y;
        f0.o(lottieAnimationView, "viewBinding.safeAnim");
        View[] viewArr2 = {lottieAnimationView};
        String str2 = testControlEnum2 + this.f55084v2;
        TextView textView2 = ((t) J1()).f66812x1;
        f0.o(textView2, "viewBinding.safeContentTv");
        TextView textView3 = ((t) J1()).Z;
        f0.o(textView3, "viewBinding.safeContentSub1");
        TextView textView4 = ((t) J1()).f66759b1;
        f0.o(textView4, "viewBinding.safeContentSub2");
        TextView textView5 = ((t) J1()).f66774i1;
        f0.o(textView5, "viewBinding.safeContentSub3");
        TextView textView6 = ((t) J1()).f66804v1;
        f0.o(textView6, "viewBinding.safeContentSub4");
        ImageView imageView2 = ((t) J1()).f66816y1;
        f0.o(imageView2, "viewBinding.safeImg");
        StringBuilder sb5 = new StringBuilder();
        TestControlEnum testControlEnum3 = TestControlEnum.SPEED_TEST;
        sb5.append(testControlEnum3);
        sb5.append(this.f55082i2);
        String sb6 = sb5.toString();
        DashboardView dashboardView = ((t) J1()).S4;
        f0.o(dashboardView, "viewBinding.speedDashview");
        SpeedTestShowView speedTestShowView = ((t) J1()).E3;
        f0.o(speedTestShowView, "viewBinding.speedBandAnim");
        SpeedTestShowView speedTestShowView2 = ((t) J1()).M5;
        f0.o(speedTestShowView2, "viewBinding.speedDownloadAnim");
        SpeedTestShowView speedTestShowView3 = ((t) J1()).f66764dc;
        f0.o(speedTestShowView3, "viewBinding.speedUpAnim");
        String str3 = testControlEnum3 + this.f55084v2;
        ImageView imageView3 = ((t) J1()).S7;
        f0.o(imageView3, "viewBinding.speedImg");
        TextView textView7 = ((t) J1()).M4;
        f0.o(textView7, "viewBinding.speedContentTv");
        TextView textView8 = ((t) J1()).f66797sa;
        f0.o(textView8, "viewBinding.speedSubContentTv");
        TextView textView9 = ((t) J1()).G6;
        f0.o(textView9, "viewBinding.speedDownloadContentTv");
        TextView textView10 = ((t) J1()).M3;
        f0.o(textView10, "viewBinding.speedBandContentTv");
        TextView textView11 = ((t) J1()).f66790pc;
        f0.o(textView11, "viewBinding.speedUploadContentTv");
        StringBuilder sb7 = new StringBuilder();
        TestControlEnum testControlEnum4 = TestControlEnum.PING_TEST;
        sb7.append(testControlEnum4);
        sb7.append(this.f55082i2);
        String sb8 = sb7.toString();
        LottieAnimationView lottieAnimationView2 = ((t) J1()).A;
        f0.o(lottieAnimationView2, "viewBinding.pingAnim");
        LottieAnimationView lottieAnimationView3 = ((t) J1()).D;
        f0.o(lottieAnimationView3, "viewBinding.pingGatewayAnim");
        LottieAnimationView lottieAnimationView4 = ((t) J1()).L;
        f0.o(lottieAnimationView4, "viewBinding.pingWebpageAnim");
        String str4 = testControlEnum4 + this.f55084v2;
        TextView textView12 = ((t) J1()).B;
        f0.o(textView12, "viewBinding.pingContentTv");
        TextView textView13 = ((t) J1()).E;
        f0.o(textView13, "viewBinding.pingGatewayContentTv");
        TextView textView14 = ((t) J1()).M;
        f0.o(textView14, "viewBinding.pingWebpageContentTv");
        StringBuilder sb9 = new StringBuilder();
        TestControlEnum testControlEnum5 = TestControlEnum.INTERFERENCE_TEST;
        sb9.append(testControlEnum5);
        sb9.append(this.f55082i2);
        String sb10 = sb9.toString();
        LottieAnimationView lottieAnimationView5 = ((t) J1()).f66779k;
        f0.o(lottieAnimationView5, "viewBinding.interferAnim");
        String str5 = testControlEnum5 + this.f55084v2;
        TextView textView15 = ((t) J1()).f66794r;
        f0.o(textView15, "viewBinding.interferenceContentTv");
        TextView textView16 = ((t) J1()).f66785n;
        f0.o(textView16, "viewBinding.interferSubContent1Tv");
        TextView textView17 = ((t) J1()).f66787o;
        f0.o(textView17, "viewBinding.interferSubContent2Tv");
        LineChart lineChart = ((t) J1()).f66792q;
        f0.o(lineChart, "viewBinding.interfereChart");
        View[] viewArr3 = {textView15, textView16, textView17, lineChart};
        StringBuilder sb11 = new StringBuilder();
        TestControlEnum testControlEnum6 = TestControlEnum.INFO_TEST;
        sb11.append(testControlEnum6);
        sb11.append(this.f55082i2);
        hashMap.putAll(u0.W(j0.a(sb2.toString(), new View[0]), j0.a(str, viewArr), j0.a(sb4, viewArr2), j0.a(str2, new View[]{textView2, textView3, textView4, textView5, textView6, imageView2}), j0.a(sb6, new View[]{dashboardView, speedTestShowView, speedTestShowView2, speedTestShowView3}), j0.a(str3, new View[]{imageView3, textView7, textView8, textView9, textView10, textView11}), j0.a(sb8, new View[]{lottieAnimationView2, lottieAnimationView3, lottieAnimationView4}), j0.a(str4, new View[]{textView12, textView13, textView14}), j0.a(sb10, new View[]{lottieAnimationView5}), j0.a(str5, viewArr3), j0.a(sb11.toString(), new View[0]), j0.a(testControlEnum6 + this.f55084v2, new View[0])));
    }

    /* access modifiers changed from: private */
    public static final void b5(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void c4() {
        ((t) J1()).f66768fd.setNavigationOnClickListener(new k0(this));
        ((t) J1()).f66758b.e(new l0(this));
    }

    /* access modifiers changed from: private */
    public static final void c5(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d4(WirelessExamineActivity wirelessExamineActivity, View view) {
        if (V2 == null) {
            V2 = new sb.c();
        }
        if (!V2.b(d.b("com/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity", "initToolbar$lambda$0", new Object[]{view}))) {
            f0.p(wirelessExamineActivity, "this$0");
            wirelessExamineActivity.onBackPressed();
        }
    }

    /* access modifiers changed from: private */
    public static final void d5(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e4(WirelessExamineActivity wirelessExamineActivity, AppBarLayout appBarLayout, int i10) {
        TextView textView;
        f0.p(wirelessExamineActivity, "this$0");
        float abs = ((float) 1) - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
        Boolean f10 = wirelessExamineActivity.V3().getExamineComplete().f();
        f0.m(f10);
        if (f10.booleanValue()) {
            ((t) wirelessExamineActivity.J1()).Cd.setAlpha(abs);
            textView = ((t) wirelessExamineActivity.J1()).f66765e;
        } else {
            ((t) wirelessExamineActivity.J1()).f66766ed.setAlpha(abs);
            textView = ((t) wirelessExamineActivity.J1()).f66819z;
        }
        textView.setAlpha(abs);
    }

    /* access modifiers changed from: private */
    public final synchronized void e5() {
        td.a.c("hxw wifiAvailable");
        V3().resetWifiInfo();
        n4(true);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new WirelessExamineActivity$wifiAvailable$1(this, (kotlin.coroutines.c<? super WirelessExamineActivity$wifiAvailable$1>) null), 3, (Object) null);
    }

    private final void f4() {
        LinearLayout linearLayout = ((t) J1()).P9;
        NetworkToolsBox.a aVar = NetworkToolsBox.Companion;
        linearLayout.setVisibility(aVar.d() ? 0 : 8);
        c4();
        E2(false);
        if (com.tplink.libtputility.platform.a.o(this)) {
            ((t) J1()).f66763d.setExpandedTitleGravity(8388661);
        }
        if (aVar.d()) {
            ((t) J1()).P9.setVisibility(0);
        } else {
            ((t) J1()).P9.setVisibility(8);
        }
        b4();
        a4();
        TextView textView = ((t) J1()).f66819z;
        f0.o(textView, "viewBinding.percentTv");
        g.g(textView).o(new WirelessExamineActivity$initView$1(this));
        TextView textView2 = ((t) J1()).G;
        f0.o(textView2, "viewBinding.pingGatewayTitleTv");
        g.g(textView2).r(new WirelessExamineActivity$initView$2(this));
        TextView textView3 = ((t) J1()).Q;
        f0.o(textView3, "viewBinding.pingWebpageTitleTv");
        g.g(textView3).r(new WirelessExamineActivity$initView$3(this));
        TPConstraintCardView tPConstraintCardView = ((t) J1()).f66811x;
        f0.o(tPConstraintCardView, "viewBinding.moreFatureCard");
        g.g(tPConstraintCardView).h(new WirelessExamineActivity$initView$4(this));
        TextView textView4 = ((t) J1()).f66794r;
        f0.o(textView4, "viewBinding.interferenceContentTv");
        g.g(textView4).r(new WirelessExamineActivity$initView$5(this));
        TextView textView5 = ((t) J1()).V2;
        f0.o(textView5, "viewBinding.signalTip");
        g.g(textView5).r(new WirelessExamineActivity$initView$6(this));
        TPRatingBar tPRatingBar = ((t) J1()).Cd;
        f0.o(tPRatingBar, "viewBinding.wifiRatingbar");
        g.g(tPRatingBar).r(new WirelessExamineActivity$initView$7(this));
        TextView textView6 = ((t) J1()).f66765e;
        f0.o(textView6, "viewBinding.gradeTipTv");
        g.g(textView6).r(new WirelessExamineActivity$initView$8(this));
        Layer layer = ((t) J1()).F;
        f0.o(layer, "viewBinding.pingGatewayLayer");
        g.g(layer).r(new WirelessExamineActivity$initView$9(this));
        Layer layer2 = ((t) J1()).P;
        f0.o(layer2, "viewBinding.pingWebpageLayer");
        g.g(layer2).r(new WirelessExamineActivity$initView$10(this));
        Layer layer3 = ((t) J1()).f66806vd;
        f0.o(layer3, "viewBinding.wifiInfoIpLayer");
        g.g(layer3).r(new WirelessExamineActivity$initView$11(this));
        Layer layer4 = ((t) J1()).f66820zd;
        f0.o(layer4, "viewBinding.wifiInfoMacLayer");
        g.g(layer4).r(new WirelessExamineActivity$initView$12(this));
        Layer layer5 = ((t) J1()).f66798sd;
        f0.o(layer5, "viewBinding.wifiInfoGatewayLayer");
        g.g(layer5).r(new WirelessExamineActivity$initView$13(this));
        Layer layer6 = ((t) J1()).f66791pd;
        f0.o(layer6, "viewBinding.wifiInfoDnsLayer");
        g.g(layer6).r(new WirelessExamineActivity$initView$14(this));
        Layer layer7 = ((t) J1()).f66782ld;
        f0.o(layer7, "viewBinding.wifiInfoCarrierLayer");
        g.g(layer7).r(new WirelessExamineActivity$initView$15(this));
        TextView textView7 = ((t) J1()).f66812x1;
        f0.o(textView7, "viewBinding.safeContentTv");
        g.g(textView7).r(new WirelessExamineActivity$initView$16(this));
        Layer layer8 = ((t) J1()).f66789p;
        f0.o(layer8, "viewBinding.interferSubContentLayer");
        g.g(layer8).r(new WirelessExamineActivity$initView$17(this));
        LineChart lineChart = ((t) J1()).f66792q;
        f0.o(lineChart, "viewBinding.interfereChart");
        g.g(lineChart).r(new WirelessExamineActivity$initView$18(this));
    }

    /* access modifiers changed from: private */
    public final synchronized void f5() {
        td.a.c("hxw wifiUnavailable");
        n4(false);
        V3().getExamining().n(Boolean.FALSE);
        ((t) J1()).f66758b.setExpanded(false);
        V3().resetWifiInfo();
    }

    private final void g4(View[] viewArr, View[] viewArr2, gm.a<d1> aVar, boolean z10) {
        View[] viewArr3 = viewArr;
        View[] viewArr4 = viewArr2;
        for (View view : viewArr3) {
            if (view instanceof LottieAnimationView) {
                LottieAnimationView lottieAnimationView = (LottieAnimationView) view;
                lottieAnimationView.n();
                lottieAnimationView.setProgress(1.0f);
            } else if (view instanceof DashboardView) {
                ((DashboardView) view).setPercent(0.0f, String.valueOf(new BigDecimal((double) 0.0f).setScale(1, 4).floatValue()));
            }
            WirelessExamineActivity$moduleEndAnim$1 wirelessExamineActivity$moduleEndAnim$1 = new WirelessExamineActivity$moduleEndAnim$1(view, viewArr3, this, aVar);
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 0.0f});
            ViewParent parent = view.getParent();
            f0.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationX", new float[]{0.0f, (float) ((ViewGroup) parent).getWidth()});
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.0f, 0.3f, 0.0f});
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.0f, 0.3f, 0.0f});
            animatorSet.setDuration(500);
            animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
            animatorSet.start();
            animatorSet.addListener(new ExtensionKt.d(wirelessExamineActivity$moduleEndAnim$1));
        }
        for (View view2 : viewArr4) {
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view2, "alpha", new float[]{0.0f, 0.3f, 1.0f});
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(view2, "scaleX", new float[]{0.0f, 0.3f, 1.0f});
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(view2, "scaleY", new float[]{0.0f, 0.3f, 1.0f});
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(ofFloat5).with(ofFloat6).with(ofFloat7);
            animatorSet2.start();
        }
        if (z10) {
            V3().setPercent2End();
        }
    }

    static /* synthetic */ void h4(WirelessExamineActivity wirelessExamineActivity, View[] viewArr, View[] viewArr2, gm.a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            viewArr = new View[0];
        }
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        wirelessExamineActivity.g4(viewArr, viewArr2, aVar, z10);
    }

    /* access modifiers changed from: private */
    public final void i4(View[] viewArr, View[] viewArr2) {
        View[] viewArr3 = viewArr2;
        for (View view : viewArr) {
            if (view.getAlpha() == 0.0f) {
                WirelessExamineActivity$moduleStartAnim$1 wirelessExamineActivity$moduleStartAnim$1 = new WirelessExamineActivity$moduleStartAnim$1(view);
                AnimatorSet animatorSet = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{0.0f, 1.0f});
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationX", new float[]{view.getX(), 0.0f});
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{0.0f, 0.3f, 1.0f});
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{0.0f, 0.3f, 1.0f});
                animatorSet.setDuration(500);
                animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
                animatorSet.start();
                animatorSet.addListener(new ExtensionKt.b(wirelessExamineActivity$moduleStartAnim$1));
            }
            if (view instanceof LottieAnimationView) {
                ((LottieAnimationView) view).A();
            }
        }
        for (View view2 : viewArr3) {
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view2, "alpha", new float[]{1.0f, 0.3f, 0.0f});
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(view2, "scaleX", new float[]{1.0f, 0.3f, 0.0f});
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(view2, "scaleY", new float[]{1.0f, 0.3f, 0.0f});
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(ofFloat5).with(ofFloat6).with(ofFloat7);
            animatorSet2.start();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j4(boolean r6) {
        /*
            r5 = this;
            r0 = 8
            r1 = 0
            if (r6 == 0) goto L_0x0007
            r2 = r0
            goto L_0x0008
        L_0x0007:
            r2 = r1
        L_0x0008:
            t1.c r3 = r5.J1()
            ic.t r3 = (ic.t) r3
            android.widget.ImageButton r3 = r3.X
            if (r6 == 0) goto L_0x0031
            com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel r4 = r5.V3()
            androidx.lifecycle.f0 r4 = r4.getWifiStatus()
            java.lang.Object r4 = r4.f()
            kotlin.jvm.internal.f0.m(r4)
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r4 = r4.getFirst()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x0031
            r4 = r1
            goto L_0x0032
        L_0x0031:
            r4 = r0
        L_0x0032:
            r3.setVisibility(r4)
            t1.c r3 = r5.J1()
            ic.t r3 = (ic.t) r3
            android.widget.TextView r3 = r3.f66766ed
            r3.setVisibility(r2)
            t1.c r3 = r5.J1()
            ic.t r3 = (ic.t) r3
            android.widget.TextView r3 = r3.f66819z
            r3.setVisibility(r2)
            t1.c r3 = r5.J1()
            ic.t r3 = (ic.t) r3
            com.skydoves.progressview.ProgressView r3 = r3.S
            r3.setVisibility(r2)
            t1.c r2 = r5.J1()
            ic.t r2 = (ic.t) r2
            android.widget.LinearLayout r2 = r2.W
            if (r6 == 0) goto L_0x0062
            r3 = r1
            goto L_0x0063
        L_0x0062:
            r3 = r0
        L_0x0063:
            r2.setVisibility(r3)
            t1.c r2 = r5.J1()
            ic.t r2 = (ic.t) r2
            android.widget.FrameLayout r2 = r2.f66776id
            if (r6 == 0) goto L_0x0080
            com.tplink.lib.networktoolsbox.NetworkToolsBox$a r3 = com.tplink.lib.networktoolsbox.NetworkToolsBox.Companion
            boolean r3 = r3.d()
            if (r3 == 0) goto L_0x0080
            boolean r3 = com.tplink.base.module.q.n()
            if (r3 == 0) goto L_0x0080
            r3 = r1
            goto L_0x0081
        L_0x0080:
            r3 = r0
        L_0x0081:
            r2.setVisibility(r3)
            t1.c r2 = r5.J1()
            ic.t r2 = (ic.t) r2
            com.tplink.design.card.TPConstraintCardView r2 = r2.f66811x
            if (r6 == 0) goto L_0x0097
            com.tplink.lib.networktoolsbox.NetworkToolsBox$a r3 = com.tplink.lib.networktoolsbox.NetworkToolsBox.Companion
            boolean r3 = r3.d()
            if (r3 != 0) goto L_0x0097
            r0 = r1
        L_0x0097:
            r2.setVisibility(r0)
            if (r6 == 0) goto L_0x00bb
            com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel r6 = r5.V3()
            r6.saveTestResult()
            t1.c r6 = r5.J1()
            ic.t r6 = (ic.t) r6
            com.google.android.material.appbar.AppBarLayout r6 = r6.f66758b
            r6.E(r1)
            t1.c r6 = r5.J1()
            ic.t r6 = (ic.t) r6
            androidx.core.widget.NestedScrollView r6 = r6.f66805v2
            r0 = 33
            r6.n(r0)
        L_0x00bb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.j4(boolean):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0057  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k4(boolean r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = 8
            if (r5 == 0) goto L_0x001e
            com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel r2 = r4.V3()
            androidx.lifecycle.f0 r2 = r2.getLocationPermissionGranted()
            java.lang.Object r2 = r2.f()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x001e
            r2 = r0
            goto L_0x001f
        L_0x001e:
            r2 = r1
        L_0x001f:
            t1.c r3 = r4.J1()
            ic.t r3 = (ic.t) r3
            android.widget.TextView r3 = r3.f66812x1
            r3.setVisibility(r2)
            t1.c r3 = r4.J1()
            ic.t r3 = (ic.t) r3
            android.widget.ImageView r3 = r3.f66816y1
            r3.setVisibility(r2)
            t1.c r3 = r4.J1()
            ic.t r3 = (ic.t) r3
            android.widget.TextView r3 = r3.Z
            r3.setVisibility(r2)
            t1.c r3 = r4.J1()
            ic.t r3 = (ic.t) r3
            android.widget.TextView r3 = r3.f66759b1
            r3.setVisibility(r2)
            t1.c r2 = r4.J1()
            ic.t r2 = (ic.t) r2
            android.widget.TextView r2 = r2.f66774i1
            if (r5 == 0) goto L_0x0057
            r3 = r0
            goto L_0x0058
        L_0x0057:
            r3 = r1
        L_0x0058:
            r2.setVisibility(r3)
            t1.c r2 = r4.J1()
            ic.t r2 = (ic.t) r2
            android.widget.TextView r2 = r2.f66804v1
            if (r5 == 0) goto L_0x0066
            goto L_0x0067
        L_0x0066:
            r0 = r1
        L_0x0067:
            r2.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.k4(boolean):void");
    }

    private final void l4() {
        super.y2(new WirelessExamineActivity$observeWifiChange$1(this), WirelessExamineActivity$observeWifiChange$2.f55092a, new WirelessExamineActivity$observeWifiChange$3(this), WirelessExamineActivity$observeWifiChange$4.f55093a);
    }

    /* access modifiers changed from: private */
    public final void m4(gm.a<d1> aVar) {
        ExtensionKt.h(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, new WirelessExamineActivity$requestLocationPermission$1(aVar)).b(new WirelessExamineActivity$requestLocationPermission$2(this, shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION")));
    }

    private final void n4(boolean z10) {
        D4();
        ((t) J1()).f66813x2.setVisibility(8);
        ((t) J1()).f66758b.setExpanded(true);
        ((t) J1()).f66805v2.n(33);
        if (z10) {
            Boolean f10 = V3().getExamining().f();
            f0.m(f10);
            if (!f10.booleanValue()) {
                Q3();
            }
        }
    }

    static /* synthetic */ void o4(WirelessExamineActivity wirelessExamineActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        wirelessExamineActivity.n4(z10);
    }

    /* access modifiers changed from: private */
    public final void p4(LineChart lineChart, InterfereData interfereData) {
        if (interfereData != null) {
            ArrayList arrayList = new ArrayList();
            InterferenceData source = interfereData.getSource();
            if (source != null) {
                arrayList.addAll(source.getIdenticalFrequencies());
                arrayList.addAll(source.getAdjacentFrequencies());
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = arrayList.get(i10);
                f0.o(obj, "source[i]");
                InterferenceScanResult interferenceScanResult = (InterferenceScanResult) obj;
                Integer rssi = interferenceScanResult.getRssi();
                f0.o(rssi, "item.rssi");
                if (rssi.intValue() >= -100) {
                    Entry entry = new Entry((float) interferenceScanResult.getStartChannel().intValue(), -100.0f);
                    int intValue = interferenceScanResult.getStartChannel().intValue();
                    Integer endChannel = interferenceScanResult.getEndChannel();
                    f0.o(endChannel, "item.endChannel");
                    Entry entry2 = new Entry(((float) (intValue + endChannel.intValue())) / ((float) 2), (float) interferenceScanResult.getRssi().intValue());
                    Entry entry3 = new Entry((float) interferenceScanResult.getEndChannel().intValue(), -100.0f);
                    int[] iArr = {Color.rgb(255, 62, 128), Color.rgb(84, 97, 240), Color.rgb(WKSRecord.Service.STATSRV, 174, 68), Color.rgb(255, 115, 184), Color.rgb(61, 121, 242), Color.rgb(77, 214, 64), Color.rgb(f.f95303t, 27, 167), Color.rgb(25, 148, 255), Color.rgb(148, org.apache.commons.net.ftp.l.f94880h, 0), Color.rgb(f.f95296m, 77, f.f95296m), Color.rgb(0, 182, 242), Color.rgb(240, 180, 0), Color.rgb(192, 0, 230), Color.rgb(27, 179, 173), Color.rgb(255, tj.a.L, 0), Color.rgb(202, 120, 255), Color.rgb(0, 204, 204), Color.rgb(217, WKSRecord.Service.BL_IDM, 76), Color.rgb(166, 103, 230), Color.rgb(0, 153, 97), Color.rgb(255, 128, 0), Color.rgb(168, 140, 255), Color.rgb(38, 191, 89), Color.rgb(245, 98, 0), Color.rgb(WKSRecord.Service.STATSRV, 83, 204), Color.rgb(20, 204, 143), Color.rgb(235, 51, 14), Color.rgb(115, 115, 255), Color.rgb(63, 179, 40), Color.rgb(255, 101, 101)};
                    LineDataSet lineDataSet = new LineDataSet(CollectionsKt__CollectionsKt.s(entry, entry2, entry3), String.valueOf(interferenceScanResult.getChannel()));
                    lineDataSet.N0(new b());
                    lineDataSet.w1(iArr[u.g1(new kotlin.ranges.l(0, 29), Random.Default)]);
                    lineDataSet.W(false);
                    lineDataSet.x2(LineDataSet.Mode.CUBIC_BEZIER);
                    lineDataSet.v2(false);
                    lineDataSet.e2(2.0f);
                    arrayList2.add(lineDataSet);
                }
            }
            lineChart.setData(new com.github.mikephil.charting.data.m((List<m2.f>) arrayList2));
        }
    }

    private final void q4() {
        ((t) J1()).f66777j.setOnClickListener(new u(this));
        ((t) J1()).X.setOnClickListener(new v(this));
        ((t) J1()).f66811x.setOnClickListener(new x(this));
        ((t) J1()).f66783m.setOnClickListener(new y(this));
        ((t) J1()).f66773i.setOnClickListener(new z());
    }

    /* access modifiers changed from: private */
    public static final void r4(View view) {
        if (V2 == null) {
            V2 = new sb.c();
        }
        if (!V2.b(d.b("com/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity", "setOnClick$lambda$11", new Object[]{view}))) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                if (q.n()) {
                    com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.VPN.PAGER_MAIN).navigation();
                    sk.c.k().v(a.b.f65999e, a.C0487a.f65985u, a.c.D);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void s4(WirelessExamineActivity wirelessExamineActivity, View view) {
        if (V2 == null) {
            V2 = new sb.c();
        }
        if (!V2.b(d.b("com/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity", "setOnClick$lambda$3", new Object[]{view}))) {
            f0.p(wirelessExamineActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                sk.c.k().v(a.b.f66000f, "ActionHistoryEnter", "HistoryCount");
                wirelessExamineActivity.x4();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void t4(WirelessExamineActivity wirelessExamineActivity, View view) {
        if (V2 == null) {
            V2 = new sb.c();
        }
        if (!V2.b(d.b("com/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity", "setOnClick$lambda$5", new Object[]{view}))) {
            f0.p(wirelessExamineActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                o4(wirelessExamineActivity, false, 1, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void u4(WirelessExamineActivity wirelessExamineActivity, View view) {
        if (V2 == null) {
            V2 = new sb.c();
        }
        if (!V2.b(d.b("com/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity", "setOnClick$lambda$7", new Object[]{view}))) {
            f0.p(wirelessExamineActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                sk.c.k().u(a.b.f66012r, a.C0487a.f65992x0);
                try {
                    com.tplink.libtputility.platform.a.l(wirelessExamineActivity, "com.tplink.networktoolsbox");
                } catch (ActivityNotFoundException unused) {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.tplink.networktoolsbox"));
                    intent.addFlags(268435456);
                    wirelessExamineActivity.startActivity(intent);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void v4(WirelessExamineActivity wirelessExamineActivity, View view) {
        if (V2 == null) {
            V2 = new sb.c();
        }
        if (!V2.b(d.b("com/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity", "setOnClick$lambda$9", new Object[]{view}))) {
            f0.p(wirelessExamineActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                if (wirelessExamineActivity.V3().isLocationEnable(wirelessExamineActivity)) {
                    wirelessExamineActivity.m4(new WirelessExamineActivity$setOnClick$4$1$1(wirelessExamineActivity));
                    return;
                }
                wirelessExamineActivity.f55087x2 = true;
                try {
                    wirelessExamineActivity.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                } catch (ActivityNotFoundException unused) {
                    wirelessExamineActivity.startActivity(new Intent("android.settings.SETTINGS"));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void w4(TextView textView, String str, Drawable drawable) {
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        }
        textView.setText(str);
        textView.setCompoundDrawablePadding(getResources().getDimensionPixelSize(c.g.tools_margin_10));
        textView.setCompoundDrawables(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    /* access modifiers changed from: private */
    public final void x4() {
        if (!U3().isAdded()) {
            ExamHistoryModalFragment U3 = U3();
            FragmentManager B0 = B0();
            f0.o(B0, "supportFragmentManager");
            U3.show(B0, "history");
        }
    }

    /* access modifiers changed from: private */
    public final void y4(View[] viewArr, View[] viewArr2) {
        View[] viewArr3 = viewArr2;
        for (View view : viewArr) {
            if (view instanceof LottieAnimationView) {
                LottieAnimationView lottieAnimationView = (LottieAnimationView) view;
                lottieAnimationView.n();
                lottieAnimationView.setProgress(1.0f);
            } else if (view instanceof DashboardView) {
                ((DashboardView) view).setPercent(0.0f, String.valueOf(new BigDecimal((double) 0.0f).setScale(1, 4).floatValue()));
            }
            if (view.getAlpha() == 0.0f) {
                WirelessExamineActivity$showViewAnim$1 wirelessExamineActivity$showViewAnim$1 = new WirelessExamineActivity$showViewAnim$1(view);
                AnimatorSet animatorSet = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{0.0f, 1.0f});
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationX", new float[]{view.getX(), 0.0f});
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{0.0f, 0.3f, 1.0f});
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{0.0f, 0.3f, 1.0f});
                animatorSet.setDuration(500);
                animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
                animatorSet.start();
                animatorSet.addListener(new ExtensionKt.b(wirelessExamineActivity$showViewAnim$1));
            }
        }
        for (View view2 : viewArr3) {
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view2, "alpha", new float[]{1.0f, 0.3f, 0.0f});
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(view2, "scaleX", new float[]{1.0f, 0.3f, 0.0f});
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(view2, "scaleY", new float[]{1.0f, 0.3f, 0.0f});
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(ofFloat5).with(ofFloat6).with(ofFloat7);
            animatorSet2.start();
        }
    }

    /* access modifiers changed from: private */
    public static final void z4(WirelessExamineActivity wirelessExamineActivity, SpeedRealtimeData speedRealtimeData) {
        f0.p(wirelessExamineActivity, "this$0");
        wirelessExamineActivity.V3().getBandWidthResultArray().add(new SpeedRealtimeData((float) wirelessExamineActivity.V3().calBandwidth(speedRealtimeData.speed), false));
        wirelessExamineActivity.V3().getDownloadResultArray().add(speedRealtimeData);
        wirelessExamineActivity.A4(speedRealtimeData.speed, wirelessExamineActivity.getString(c.r.tools_Mbps), Integer.valueOf(c.h.tools_speed_pannel_download));
    }

    public final synchronized void D4() {
        V3().stopTest();
        V3().resetExamData();
        LottieAnimationView lottieAnimationView = ((t) J1()).f66808w2;
        f0.o(lottieAnimationView, "viewBinding.signalAnim");
        LottieAnimationView lottieAnimationView2 = ((t) J1()).Y;
        f0.o(lottieAnimationView2, "viewBinding.safeAnim");
        DashboardView dashboardView = ((t) J1()).S4;
        f0.o(dashboardView, "viewBinding.speedDashview");
        LottieAnimationView lottieAnimationView3 = ((t) J1()).A;
        f0.o(lottieAnimationView3, "viewBinding.pingAnim");
        LottieAnimationView lottieAnimationView4 = ((t) J1()).f66779k;
        f0.o(lottieAnimationView4, "viewBinding.interferAnim");
        ImageView imageView = ((t) J1()).f66817y2;
        f0.o(imageView, "viewBinding.signalImg");
        TextView textView = ((t) J1()).f66813x2;
        f0.o(textView, "viewBinding.signalContentTv");
        ImageView imageView2 = ((t) J1()).f66816y1;
        f0.o(imageView2, "viewBinding.safeImg");
        TextView textView2 = ((t) J1()).f66812x1;
        f0.o(textView2, "viewBinding.safeContentTv");
        TextView textView3 = ((t) J1()).Z;
        f0.o(textView3, "viewBinding.safeContentSub1");
        ImageView imageView3 = ((t) J1()).S7;
        f0.o(imageView3, "viewBinding.speedImg");
        TextView textView4 = ((t) J1()).M4;
        f0.o(textView4, "viewBinding.speedContentTv");
        TextView textView5 = ((t) J1()).f66797sa;
        f0.o(textView5, "viewBinding.speedSubContentTv");
        TextView textView6 = ((t) J1()).M3;
        f0.o(textView6, "viewBinding.speedBandContentTv");
        TextView textView7 = ((t) J1()).G6;
        f0.o(textView7, "viewBinding.speedDownloadContentTv");
        TextView textView8 = ((t) J1()).f66790pc;
        f0.o(textView8, "viewBinding.speedUploadContentTv");
        TextView textView9 = ((t) J1()).B;
        f0.o(textView9, "viewBinding.pingContentTv");
        TextView textView10 = ((t) J1()).E;
        f0.o(textView10, "viewBinding.pingGatewayContentTv");
        TextView textView11 = ((t) J1()).M;
        f0.o(textView11, "viewBinding.pingWebpageContentTv");
        TextView textView12 = ((t) J1()).f66794r;
        f0.o(textView12, "viewBinding.interferenceContentTv");
        TextView textView13 = ((t) J1()).f66785n;
        f0.o(textView13, "viewBinding.interferSubContent1Tv");
        TextView textView14 = ((t) J1()).f66787o;
        f0.o(textView14, "viewBinding.interferSubContent2Tv");
        LineChart lineChart = ((t) J1()).f66792q;
        f0.o(lineChart, "viewBinding.interfereChart");
        y4(new View[]{lottieAnimationView, lottieAnimationView2, dashboardView, lottieAnimationView3, lottieAnimationView4}, new View[]{imageView, textView, imageView2, textView2, textView3, imageView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, lineChart});
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        Pair<Boolean, String> f10 = V3().getWifiStatus().f();
        f0.m(f10);
        if (((Boolean) f10.getFirst()).booleanValue()) {
            Boolean f11 = V3().getExamining().f();
            f0.m(f11);
            if (f11.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"ResourceType"})
    public final void Q3() {
        Boolean f10 = V3().getExamining().f();
        f0.m(f10);
        if (!f10.booleanValue()) {
            V3().getBandWidthResultArray().removeOnListChangedCallback(S3());
            V3().getDownloadResultArray().removeOnListChangedCallback(T3());
            V3().getUploadResultArray().removeOnListChangedCallback(W3());
            y.a(this).c(new WirelessExamineActivity$beginTest$1(this, (kotlin.coroutines.c<? super WirelessExamineActivity$beginTest$1>) null));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: R3 */
    public t t1(@Nullable Bundle bundle) {
        t c10 = t.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        TpToolsErrMsg b10 = TpToolsErrMsg.a.b(TpToolsErrMsg.Companion, this, TpToolsErrorCode.ERROR_CODE_EXAMINE_QUIT, new WirelessExamineActivity$onPageDataChanged$msg$1(this), (gm.a) null, 8, (Object) null);
        com.tplink.lib.networktoolsbox.common.base.q.f54007a.s(this, b10.getTitle(), b10.getErrMsg(), b10.getNegtiveStr(), b10.getPositiveStr(), b10.getPositiveAction(), b10.getNegtiveAction());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        f4();
        q4();
        Y3();
        R4();
        K2(V3());
        l4();
        a0 a0Var = new a0(this);
        a0Var.h(true);
        a0Var.e(0.1f);
        if (!NetworkToolsBox.Companion.d()) {
            sk.c.k().u(a.b.f66012r, a.C0487a.f65972n0);
        }
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.W.getCoroutineContext();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (this.f55087x2) {
            V3().updateLocationPermissionGranted(this);
            this.f55087x2 = false;
        }
    }
}
