package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.content.res.h;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.g0;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.m;
import com.github.mikephil.charting.formatter.l;
import com.google.android.material.button.MaterialButton;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceScanResult;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.base.q;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.widget.TPRatingBar;
import com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryStep;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.b;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.c;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.d;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.f;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineHistoryViewModel;
import ic.d0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xbill.DNS.WKSRecord;

@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 X2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\bV\u0010WJ$\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0002J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001a\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0016\u0010\u0017\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0015H\u0002J\u0016\u0010\u0018\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0015H\u0002J\b\u0010\u0019\u001a\u00020\tH\u0002J$\u0010 \u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010!\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\"\u001a\u00020\tH\u0016J\u0010\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020\tH\u0016R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8BX\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010<\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00107R\u0016\u0010>\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00107R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR*\u0010F\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070D0?8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010BR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020G0?8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010BR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020J0?8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010BR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020M0?8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010BR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020P0?8\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010BR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020S0?8\u0002X\u0004¢\u0006\u0006\n\u0004\bT\u0010B¨\u0006Z"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryDetailShareFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/d0;", "Landroid/widget/TextView;", "contentTv", "", "text", "Landroid/graphics/drawable/Drawable;", "drawable", "Lkotlin/d1;", "n1", "r1", "h1", "e1", "l1", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "interfereData", "d1", "Lcom/github/mikephil/charting/charts/LineChart;", "chart", "k1", "Lkotlin/Function0;", "successBlock", "o1", "i1", "b1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Z0", "G0", "onResume", "Landroid/content/Context;", "context", "onAttach", "onDestroy", "Lmc/a;", "f", "Lmc/a;", "historyCallBack", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineHistoryViewModel;", "g", "Lkotlin/p;", "a1", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineHistoryViewModel;", "mViewModel", "", "h", "Z", "mLocationPermissionNeedUpdate", "", "i", "I", "maxChannelNum", "j", "minChannelNum", "k", "maxSignalStrength", "l", "minSignalStrength", "Landroidx/lifecycle/g0;", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineHistoryViewModel$HistoryWifiTestInfo;", "m", "Landroidx/lifecycle/g0;", "wifiInfoObserver", "Lkotlin/Pair;", "n", "signalObserver", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d$a;", "o", "safeObserver", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f$b;", "p", "speedObserver", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/c$a;", "q", "pingObserver", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl$a;", "r", "interfereObserver", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b$a;", "s", "infoObserver", "<init>", "()V", "t", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ExamHistoryDetailShareFragment extends BaseFragment<d0> {
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final a f55041t = new a((u) null);

    /* renamed from: u  reason: collision with root package name */
    private static sb.c f55042u;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public mc.a f55043f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f55044g = r.a(new ExamHistoryDetailShareFragment$mViewModel$2(this));

    /* renamed from: h  reason: collision with root package name */
    private boolean f55045h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f55046i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f55047j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f55048k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f55049l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final g0<WirelessExamineHistoryViewModel.HistoryWifiTestInfo> f55050m = new a(this);
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final g0<Pair<String, Drawable>> f55051n = new b(this);
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final g0<d.a> f55052o = new c(this);
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final g0<f.b> f55053p = new d(this);
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final g0<c.a> f55054q = new e(this);
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final g0<InterferenceTestControl.a> f55055r = new f(this);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final g0<b.a> f55056s = new g(this);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryDetailShareFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryDetailShareFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ExamHistoryDetailShareFragment a() {
            return new ExamHistoryDetailShareFragment();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryDetailShareFragment$b", "Lcom/github/mikephil/charting/formatter/l;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "j", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends l {
        b() {
        }

        @NotNull
        public String j(@Nullable Entry entry) {
            return String.valueOf(entry != null ? entry.b() : null);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryDetailShareFragment$c", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TPTopBar.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ExamHistoryDetailShareFragment f55057a;

        c(ExamHistoryDetailShareFragment examHistoryDetailShareFragment) {
            this.f55057a = examHistoryDetailShareFragment;
        }

        public void a() {
            mc.a Q0 = this.f55057a.f55043f;
            if (Q0 == null) {
                f0.S("historyCallBack");
                Q0 = null;
            }
            Q0.b0(HistoryStep.HISTORY_DETAIL);
        }

        public void b() {
            mc.a Q0 = this.f55057a.f55043f;
            if (Q0 == null) {
                f0.S("historyCallBack");
                Q0 = null;
            }
            Q0.b0(HistoryStep.HISTORY_DETAIL);
        }
    }

    public static final /* synthetic */ d0 R0(ExamHistoryDetailShareFragment examHistoryDetailShareFragment) {
        return (d0) examHistoryDetailShareFragment.u0();
    }

    /* access modifiers changed from: private */
    public final WirelessExamineHistoryViewModel a1() {
        return (WirelessExamineHistoryViewModel) this.f55044g.getValue();
    }

    /* access modifiers changed from: private */
    public final void b1() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", requireContext().getPackageName(), (String) null));
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public static final void c1(ExamHistoryDetailShareFragment examHistoryDetailShareFragment, b.a aVar) {
        f0.p(examHistoryDetailShareFragment, "this$0");
        ((d0) examHistoryDetailShareFragment.u0()).S4.setText(aVar.d());
        ((d0) examHistoryDetailShareFragment.u0()).P7.setText(aVar.e());
        ((d0) examHistoryDetailShareFragment.u0()).M3.setText(aVar.c());
        ((d0) examHistoryDetailShareFragment.u0()).V2.setText(aVar.b());
        ((d0) examHistoryDetailShareFragment.u0()).f66352w2.setText(aVar.a());
    }

    private final void d1(InterfereData interfereData) {
        int i10;
        LineChart lineChart = ((d0) u0()).f66331h;
        f0.o(lineChart, "mViewBinding.interfereChart");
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
        this.f55049l = i10;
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
                if (rssi5.intValue() < this.f55049l) {
                    Integer rssi6 = interferenceScanResult.getRssi();
                    f0.o(rssi6, "item.rssi");
                    this.f55049l = rssi6.intValue();
                }
            }
        }
        f0.o(startChannel, "minChannel");
        if (startChannel.intValue() < 1) {
            startChannel = 1;
        }
        this.f55048k = i12;
        this.f55046i = i11;
        f0.o(startChannel, "minChannel");
        this.f55047j = startChannel.intValue();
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
        lineChart.invalidate();
    }

    private final void e1() {
        TextView textView = ((d0) u0()).f66332i;
        f0.o(textView, "mViewBinding.interferenceContentTv");
        g.g(textView).r(new ExamHistoryDetailShareFragment$initView$1(this));
        TextView textView2 = ((d0) u0()).M;
        f0.o(textView2, "mViewBinding.signalTip");
        g.g(textView2).r(new ExamHistoryDetailShareFragment$initView$2(this));
        TPRatingBar tPRatingBar = ((d0) u0()).f66327dc;
        f0.o(tPRatingBar, "mViewBinding.wifiRatingbar");
        g.g(tPRatingBar).r(new ExamHistoryDetailShareFragment$initView$3(this));
        TextView textView3 = ((d0) u0()).f66324c;
        f0.o(textView3, "mViewBinding.gradeTipTv");
        g.g(textView3).r(new ExamHistoryDetailShareFragment$initView$4(this));
        Layer layer = ((d0) u0()).f66341p;
        f0.o(layer, "mViewBinding.pingGatewayLayer");
        g.g(layer).r(new ExamHistoryDetailShareFragment$initView$5(this));
        Layer layer2 = ((d0) u0()).f66354x;
        f0.o(layer2, "mViewBinding.pingWebpageLayer");
        g.g(layer2).r(new ExamHistoryDetailShareFragment$initView$6(this));
        Layer layer3 = ((d0) u0()).G5;
        f0.o(layer3, "mViewBinding.wifiInfoIpLayer");
        g.g(layer3).r(new ExamHistoryDetailShareFragment$initView$7(this));
        Layer layer4 = ((d0) u0()).S7;
        f0.o(layer4, "mViewBinding.wifiInfoMacLayer");
        g.g(layer4).r(new ExamHistoryDetailShareFragment$initView$8(this));
        Layer layer5 = ((d0) u0()).E4;
        f0.o(layer5, "mViewBinding.wifiInfoGatewayLayer");
        g.g(layer5).r(new ExamHistoryDetailShareFragment$initView$9(this));
        Layer layer6 = ((d0) u0()).f66353w3;
        f0.o(layer6, "mViewBinding.wifiInfoDnsLayer");
        g.g(layer6).r(new ExamHistoryDetailShareFragment$initView$10(this));
        Layer layer7 = ((d0) u0()).f66356x2;
        f0.o(layer7, "mViewBinding.wifiInfoCarrierLayer");
        g.g(layer7).r(new ExamHistoryDetailShareFragment$initView$11(this));
        TextView textView4 = ((d0) u0()).D;
        f0.o(textView4, "mViewBinding.safeContentTv");
        g.g(textView4).r(new ExamHistoryDetailShareFragment$initView$12(this));
        Layer layer8 = ((d0) u0()).f66330g;
        f0.o(layer8, "mViewBinding.interferSubContentLayer");
        g.g(layer8).r(new ExamHistoryDetailShareFragment$initView$13(this));
        LineChart lineChart = ((d0) u0()).f66331h;
        f0.o(lineChart, "mViewBinding.interfereChart");
        g.g(lineChart).r(new ExamHistoryDetailShareFragment$initView$14(this));
    }

    /* access modifiers changed from: private */
    public static final void f1(ExamHistoryDetailShareFragment examHistoryDetailShareFragment, InterferenceTestControl.a aVar) {
        int i10;
        View view;
        f0.p(examHistoryDetailShareFragment, "this$0");
        if (aVar.a() == null) {
            view = ((d0) examHistoryDetailShareFragment.u0()).f66335j;
            i10 = 8;
        } else {
            InterfereData a10 = aVar.a();
            f0.m(a10);
            examHistoryDetailShareFragment.d1(a10);
            ((d0) examHistoryDetailShareFragment.u0()).f66332i.setText(aVar.b());
            ((d0) examHistoryDetailShareFragment.u0()).f66328e.setText(aVar.c());
            ((d0) examHistoryDetailShareFragment.u0()).f66329f.setText(aVar.d());
            LineChart lineChart = ((d0) examHistoryDetailShareFragment.u0()).f66331h;
            f0.o(lineChart, "mViewBinding.interfereChart");
            examHistoryDetailShareFragment.k1(lineChart, aVar.a());
            view = ((d0) examHistoryDetailShareFragment.u0()).f66331h;
            i10 = 0;
        }
        view.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public static final void g1(ExamHistoryDetailShareFragment examHistoryDetailShareFragment, c.a aVar) {
        f0.p(examHistoryDetailShareFragment, "this$0");
        ((d0) examHistoryDetailShareFragment.u0()).f66337l.setText(aVar.c());
        ((d0) examHistoryDetailShareFragment.u0()).f66343r.setImageDrawable(aVar.a());
        ((d0) examHistoryDetailShareFragment.u0()).f66340o.setText(aVar.b());
        ((d0) examHistoryDetailShareFragment.u0()).f66357y.setText(aVar.d());
        ((d0) examHistoryDetailShareFragment.u0()).f66351w.setText(aVar.e());
    }

    private final void h1() {
        a1().getHistoryWifiTestInfo().o(this.f55050m);
        a1().getSignalHistoryViewData().o(this.f55051n);
        a1().getSafeHistoryViewData().o(this.f55052o);
        a1().getSpeedHistoryViewData().o(this.f55053p);
        a1().getPingHistoryViewData().o(this.f55054q);
        a1().getInterferenceHistoryViewData().o(this.f55055r);
        a1().getInfoHistoryViewData().o(this.f55056s);
    }

    /* access modifiers changed from: private */
    public final void i1(gm.a<d1> aVar) {
        ExtensionKt.i(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, new ExamHistoryDetailShareFragment$requestLocationPermission$1(aVar)).c(new ExamHistoryDetailShareFragment$requestLocationPermission$2(this, shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION")));
    }

    /* access modifiers changed from: private */
    public static final void j1(ExamHistoryDetailShareFragment examHistoryDetailShareFragment, d.a aVar) {
        f0.p(examHistoryDetailShareFragment, "this$0");
        ((d0) examHistoryDetailShareFragment.u0()).D.setText(aVar.a());
        ((d0) examHistoryDetailShareFragment.u0()).E.setImageDrawable(aVar.j());
        TextView textView = ((d0) examHistoryDetailShareFragment.u0()).f66360z;
        f0.o(textView, "mViewBinding.safeContentSub1");
        examHistoryDetailShareFragment.n1(textView, aVar.f(), aVar.b());
        TextView textView2 = ((d0) examHistoryDetailShareFragment.u0()).A;
        f0.o(textView2, "mViewBinding.safeContentSub2");
        examHistoryDetailShareFragment.n1(textView2, aVar.g(), aVar.c());
        TextView textView3 = ((d0) examHistoryDetailShareFragment.u0()).B;
        f0.o(textView3, "mViewBinding.safeContentSub3");
        examHistoryDetailShareFragment.n1(textView3, aVar.h(), aVar.d());
        TextView textView4 = ((d0) examHistoryDetailShareFragment.u0()).C;
        f0.o(textView4, "mViewBinding.safeContentSub4");
        examHistoryDetailShareFragment.n1(textView4, aVar.i(), aVar.e());
        ((d0) examHistoryDetailShareFragment.u0()).C.setText(aVar.i());
    }

    private final void k1(LineChart lineChart, InterfereData interfereData) {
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
                    int[] iArr = {Color.rgb(255, 62, 128), Color.rgb(84, 97, 240), Color.rgb(WKSRecord.Service.STATSRV, 174, 68), Color.rgb(255, 115, 184), Color.rgb(61, 121, 242), Color.rgb(77, 214, 64), Color.rgb(org.apache.commons.net.telnet.f.f95303t, 27, 167), Color.rgb(25, 148, 255), Color.rgb(148, org.apache.commons.net.ftp.l.f94880h, 0), Color.rgb(org.apache.commons.net.telnet.f.f95296m, 77, org.apache.commons.net.telnet.f.f95296m), Color.rgb(0, 182, 242), Color.rgb(240, 180, 0), Color.rgb(192, 0, 230), Color.rgb(27, 179, 173), Color.rgb(255, tj.a.L, 0), Color.rgb(202, 120, 255), Color.rgb(0, 204, 204), Color.rgb(217, WKSRecord.Service.BL_IDM, 76), Color.rgb(166, 103, 230), Color.rgb(0, 153, 97), Color.rgb(255, 128, 0), Color.rgb(168, 140, 255), Color.rgb(38, 191, 89), Color.rgb(245, 98, 0), Color.rgb(WKSRecord.Service.STATSRV, 83, 204), Color.rgb(20, 204, 143), Color.rgb(235, 51, 14), Color.rgb(115, 115, 255), Color.rgb(63, 179, 40), Color.rgb(255, 101, 101)};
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
            lineChart.setData(new m((List<m2.f>) arrayList2));
            lineChart.invalidate();
        }
    }

    private final void l1() {
        MaterialButton startOptionView = ((d0) u0()).f66350v2.getStartOptionView();
        String string = getString(c.r.tools_common_close);
        f0.o(string, "getString(R.string.tools_common_close)");
        g.h(startOptionView, string);
        ((d0) u0()).f66350v2.setActionListener(new c(this));
        ((d0) u0()).f66326d.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: private */
    public static final void m1(ExamHistoryDetailShareFragment examHistoryDetailShareFragment, View view) {
        if (f55042u == null) {
            f55042u = new sb.c();
        }
        if (!f55042u.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryDetailShareFragment", "setOnClick$lambda$9", new Object[]{view}))) {
            f0.p(examHistoryDetailShareFragment, "this$0");
            WirelessExamineHistoryViewModel a12 = examHistoryDetailShareFragment.a1();
            Context requireContext = examHistoryDetailShareFragment.requireContext();
            f0.o(requireContext, "requireContext()");
            if (!a12.locationPermissionGranted(requireContext)) {
                boolean isLocationEnable = examHistoryDetailShareFragment.a1().isLocationEnable(examHistoryDetailShareFragment.requireContext());
                examHistoryDetailShareFragment.f55045h = true;
                if (isLocationEnable) {
                    examHistoryDetailShareFragment.o1(new ExamHistoryDetailShareFragment$setOnClick$2$1(examHistoryDetailShareFragment));
                    return;
                }
                examHistoryDetailShareFragment.requireActivity().O0(examHistoryDetailShareFragment, new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 0);
            }
        }
    }

    private final void n1(TextView textView, String str, Drawable drawable) {
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        }
        textView.setText(str);
        textView.setCompoundDrawablePadding(getResources().getDimensionPixelSize(c.g.tools_margin_10));
        textView.setCompoundDrawables(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private final void o1(gm.a<d1> aVar) {
        q.f54007a.l(requireContext(), new ExamHistoryDetailShareFragment$showLocationPermissionDialog$1(this, aVar), (gm.a<d1>) null);
    }

    /* access modifiers changed from: private */
    public static final void p1(ExamHistoryDetailShareFragment examHistoryDetailShareFragment, Pair pair) {
        f0.p(examHistoryDetailShareFragment, "this$0");
        ((d0) examHistoryDetailShareFragment.u0()).J.setText((CharSequence) pair.getFirst());
        ((d0) examHistoryDetailShareFragment.u0()).K.setImageDrawable((Drawable) pair.getSecond());
    }

    /* access modifiers changed from: private */
    public static final void q1(ExamHistoryDetailShareFragment examHistoryDetailShareFragment, f.b bVar) {
        f0.p(examHistoryDetailShareFragment, "this$0");
        ((d0) examHistoryDetailShareFragment.u0()).X.setText(bVar.c());
        ((d0) examHistoryDetailShareFragment.u0()).f66333i1.setImageDrawable(bVar.a());
        ((d0) examHistoryDetailShareFragment.u0()).f66355x1.setText(bVar.d());
        ((d0) examHistoryDetailShareFragment.u0()).S.setText(bVar.b());
        ((d0) examHistoryDetailShareFragment.u0()).Z.setText(bVar.e());
        ((d0) examHistoryDetailShareFragment.u0()).f66323b2.setText(bVar.f());
    }

    private final void r1() {
        a1().getHistoryWifiTestInfo().k(this.f55050m);
        a1().getSignalHistoryViewData().k(this.f55051n);
        a1().getSafeHistoryViewData().k(this.f55052o);
        a1().getSpeedHistoryViewData().k(this.f55053p);
        a1().getPingHistoryViewData().k(this.f55054q);
        a1().getInterferenceHistoryViewData().k(this.f55055r);
        a1().getInfoHistoryViewData().k(this.f55056s);
        a1().getLocationPermissionGranted().j(this, new h(new ExamHistoryDetailShareFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void s1(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t1(ExamHistoryDetailShareFragment examHistoryDetailShareFragment, WirelessExamineHistoryViewModel.HistoryWifiTestInfo historyWifiTestInfo) {
        f0.p(examHistoryDetailShareFragment, "this$0");
        if (historyWifiTestInfo != null) {
            ((d0) examHistoryDetailShareFragment.u0()).f66325cc.setText(historyWifiTestInfo.getSsid());
            ImageView imageView = ((d0) examHistoryDetailShareFragment.u0()).f66326d;
            String ssid = historyWifiTestInfo.getSsid();
            int i10 = c.r.tools_unknown_ssid;
            int i11 = 0;
            imageView.setVisibility(f0.g(ssid, examHistoryDetailShareFragment.getString(i10)) ? 0 : 8);
            if (f0.g(historyWifiTestInfo.getSsid(), examHistoryDetailShareFragment.getString(i10))) {
                WirelessExamineHistoryViewModel a12 = examHistoryDetailShareFragment.a1();
                Context requireContext = examHistoryDetailShareFragment.requireContext();
                f0.o(requireContext, "requireContext()");
                if (!a12.locationPermissionGranted(requireContext)) {
                    i11 = 8;
                }
            }
            ((d0) examHistoryDetailShareFragment.u0()).D.setVisibility(i11);
            ((d0) examHistoryDetailShareFragment.u0()).E.setVisibility(i11);
            ((d0) examHistoryDetailShareFragment.u0()).f66360z.setVisibility(i11);
            ((d0) examHistoryDetailShareFragment.u0()).A.setVisibility(i11);
            ((d0) examHistoryDetailShareFragment.u0()).f66327dc.setRating(historyWifiTestInfo.getRating());
            ((d0) examHistoryDetailShareFragment.u0()).f66324c.setText(historyWifiTestInfo.getGradeTip());
            ((d0) examHistoryDetailShareFragment.u0()).f66321b.setText(historyWifiTestInfo.getExamineTime());
        }
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        ((d0) u0()).f66349v1.setVisibility(NetworkToolsBox.Companion.d() ? 0 : 8);
        a1().getExamHistory();
        e1();
        l1();
        r1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: Z0 */
    public d0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        d0 d10 = d0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    public void onAttach(@NotNull Context context) {
        f0.p(context, "context");
        super.onAttach(context);
        Fragment parentFragment = getParentFragment();
        f0.n(parentFragment, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryCallBack");
        this.f55043f = (mc.a) parentFragment;
    }

    public void onDestroy() {
        super.onDestroy();
        h1();
    }

    public void onResume() {
        super.onResume();
        if (this.f55045h) {
            WirelessExamineHistoryViewModel a12 = a1();
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            a12.updateLocationPermissionGranted(requireContext);
            this.f55045h = false;
        }
    }
}
