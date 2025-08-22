package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.content.res.h;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.m;
import com.github.mikephil.charting.formatter.l;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer.DirtyLevelListAdapter;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ChannelInterferResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.DirtyLevelItem;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel;
import ic.y1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import m2.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.a;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001BB\u0007¢\u0006\u0004\b?\u0010@J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J \u0010\u000e\u001a\u00020\u00042\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J(\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0002J,\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00172\u0006\u0010\u0019\u001a\u00020\u000fH\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J$\u0010'\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0014J\u0012\u0010(\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%H\u0014J\u0010\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0016R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010<\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00107R\u0016\u0010>\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00107¨\u0006C"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferApTestFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/y1;", "Lorg/koin/core/a;", "Lkotlin/d1;", "i1", "f1", "l1", "o1", "j1", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ChannelInterferResult;", "Lkotlin/collections/ArrayList;", "interfereDatas", "g1", "", "columns", "h1", "Lcom/github/mikephil/charting/charts/LineChart;", "chart", "n1", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "allItems", "tab", "k1", "e1", "", "timeStr", "d1", "str", "c1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "a1", "G0", "", "hidden", "onHiddenChanged", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/DirtyLevelListAdapter;", "f", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/DirtyLevelListAdapter;", "adapter", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;", "g", "Lkotlin/p;", "b1", "()Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;", "mViewModel", "h", "I", "maxChannelNum", "i", "minChannelNum", "j", "maxSignalStrength", "k", "minSignalStrength", "<init>", "()V", "l", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiInterferApTestFragment extends BaseFragment<y1> implements org.koin.core.a {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final a f54835l = new a((u) null);
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final String f54836m = "tab";
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private static final String f54837n = "history";

    /* renamed from: o  reason: collision with root package name */
    private static sb.c f54838o;

    /* renamed from: f  reason: collision with root package name */
    private DirtyLevelListAdapter f54839f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f54840g = r.a(new WifiInterferApTestFragment$mViewModel$2(this));
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f54841h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f54842i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f54843j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f54844k;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferApTestFragment$a;", "", "", "page", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestResult;", "history", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferApTestFragment;", "a", "", "HISTORY", "Ljava/lang/String;", "TAB", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ WifiInterferApTestFragment b(a aVar, int i10, ApTestResult apTestResult, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                apTestResult = null;
            }
            return aVar.a(i10, apTestResult);
        }

        @NotNull
        public final WifiInterferApTestFragment a(int i10, @Nullable ApTestResult apTestResult) {
            WifiInterferApTestFragment wifiInterferApTestFragment = new WifiInterferApTestFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(WifiInterferApTestFragment.f54836m, i10);
            bundle.putParcelable(WifiInterferApTestFragment.f54837n, apTestResult);
            wifiInterferApTestFragment.setArguments(bundle);
            return wifiInterferApTestFragment;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(Integer.valueOf(((DirtyLevelItem) t10).getIndex()), Integer.valueOf(((DirtyLevelItem) t11).getIndex()));
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferApTestFragment$c", "Lcom/tplink/design/topbar/TPTopBar$e;", "Lkotlin/d1;", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TPTopBar.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiInterferApTestFragment f54845a;

        c(WifiInterferApTestFragment wifiInterferApTestFragment) {
            this.f54845a = wifiInterferApTestFragment;
        }

        public void b() {
            FragmentActivity activity = this.f54845a.getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferApTestFragment$d", "Lcom/github/mikephil/charting/formatter/l;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "j", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends l {
        d() {
        }

        @NotNull
        public String j(@Nullable Entry entry) {
            return String.valueOf(entry != null ? entry.b() : null);
        }
    }

    public static final /* synthetic */ y1 O0(WifiInterferApTestFragment wifiInterferApTestFragment) {
        return (y1) wifiInterferApTestFragment.u0();
    }

    /* access modifiers changed from: private */
    public final WifiInterferViewModel b1() {
        return (WifiInterferViewModel) this.f54840g.getValue();
    }

    /* access modifiers changed from: private */
    public final String c1(String str) {
        return u.k2(str, "-", getString(c.r.tools_wifi_interfer_ada_minus) + ' ', false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final String d1(String str) {
        return u.k2(str, ":", ' ' + getString(c.r.common_unit_seconds) + ' ', false, 4, (Object) null) + ' ' + getString(c.r.tools_wifi_interfer_ada_milliseconds);
    }

    private final void e1() {
        ((y1) u0()).W.setStartContentDescription(c.r.talkback_back);
        TextView textView = ((y1) u0()).f66929b;
        f0.o(textView, "mViewBinding.animText");
        g.g(textView).r(new WifiInterferApTestFragment$initAccessibility$1(this));
        TPTextView tPTextView = ((y1) u0()).f66943p;
        f0.o(tPTextView, "mViewBinding.apTestResultTitleTv");
        g.g(tPTextView).r(new WifiInterferApTestFragment$initAccessibility$2(this));
        Layer layer = ((y1) u0()).A;
        f0.o(layer, "mViewBinding.clSsid");
        g.g(layer).r(new WifiInterferApTestFragment$initAccessibility$3(this));
        Layer layer2 = ((y1) u0()).f66951x;
        f0.o(layer2, "mViewBinding.clBssid");
        g.g(layer2).r(new WifiInterferApTestFragment$initAccessibility$4(this));
        Layer layer3 = ((y1) u0()).B;
        f0.o(layer3, "mViewBinding.clTestTime");
        g.g(layer3).r(new WifiInterferApTestFragment$initAccessibility$5(this));
        Layer layer4 = ((y1) u0()).f66953z;
        f0.o(layer4, "mViewBinding.clSignalStrength");
        g.g(layer4).r(new WifiInterferApTestFragment$initAccessibility$6(this));
        Layer layer5 = ((y1) u0()).f66952y;
        f0.o(layer5, "mViewBinding.clCoChannel");
        g.g(layer5).r(new WifiInterferApTestFragment$initAccessibility$7(this));
        Layer layer6 = ((y1) u0()).f66950w;
        f0.o(layer6, "mViewBinding.clAdjChannel");
        g.g(layer6).r(new WifiInterferApTestFragment$initAccessibility$8(this));
        TPTextView tPTextView2 = ((y1) u0()).S;
        f0.o(tPTextView2, "mViewBinding.signalTip");
        g.g(tPTextView2).r(new WifiInterferApTestFragment$initAccessibility$9(this));
        TextView textView2 = ((y1) u0()).Y;
        f0.o(textView2, "mViewBinding.tvLow");
        g.g(textView2).r(new WifiInterferApTestFragment$initAccessibility$10(this));
        TextView textView3 = ((y1) u0()).Z;
        f0.o(textView3, "mViewBinding.tvMedium");
        g.g(textView3).r(new WifiInterferApTestFragment$initAccessibility$11(this));
        TextView textView4 = ((y1) u0()).X;
        f0.o(textView4, "mViewBinding.tvHigh");
        g.g(textView4).r(new WifiInterferApTestFragment$initAccessibility$12(this));
        LineChart lineChart = ((y1) u0()).H;
        f0.o(lineChart, "mViewBinding.interferChart");
        g.g(lineChart).r(new WifiInterferApTestFragment$initAccessibility$13(this));
    }

    private final void f1() {
        y.a(this).c(new WifiInterferApTestFragment$initData$1(this, (kotlin.coroutines.c<? super WifiInterferApTestFragment$initData$1>) null));
    }

    private final void g1(ArrayList<ChannelInterferResult> arrayList) {
        int currentBand = b1().getCurrentBand();
        LineChart lineChart = ((y1) u0()).H;
        f0.o(lineChart, "mViewBinding.interferChart");
        Integer num = b1().getMaxChannels().get(currentBand);
        f0.o(num, "mViewModel.maxChannels[currentBand]");
        int intValue = num.intValue();
        Integer num2 = b1().getMinChannels().get(currentBand);
        f0.o(num2, "mViewModel.minChannels[currentBand]");
        int intValue2 = num2.intValue();
        if (!arrayList.isEmpty()) {
            this.f54844k = arrayList.get(0).getRssi();
        }
        int size = arrayList.size();
        int i10 = -100;
        for (int i11 = 0; i11 < size; i11++) {
            ChannelInterferResult channelInterferResult = arrayList.get(i11);
            f0.o(channelInterferResult, "interfereDatas[i]");
            ChannelInterferResult channelInterferResult2 = channelInterferResult;
            if (channelInterferResult2.getRssi() >= -100 && channelInterferResult2.getRssi() > i10) {
                i10 = channelInterferResult2.getRssi();
            }
            if (channelInterferResult2.getRssi() < this.f54844k) {
                this.f54844k = channelInterferResult2.getRssi();
            }
        }
        this.f54843j = i10;
        this.f54841h = intValue;
        this.f54842i = intValue2;
        XAxis xAxis = lineChart.getXAxis();
        xAxis.e0((float) intValue2);
        xAxis.c0((float) intValue);
        Integer num3 = b1().getLabelCount().get(0);
        f0.o(num3, "mViewModel.labelCount[0]");
        xAxis.r0(num3.intValue(), true);
        xAxis.l0(1.0f);
        xAxis.m0(false);
        xAxis.j0(false);
        Resources resources = getResources();
        int i12 = c.f.tools_chart_text_color;
        xAxis.h(h.e(resources, i12, (Resources.Theme) null));
        xAxis.h0(false);
        xAxis.o0(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        xAxis.n0(Color.parseColor("#E0E0E0"));
        xAxis.g0(true);
        xAxis.a0(1.0f);
        xAxis.Y(Color.parseColor("#E0E0E0"));
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        YAxis axisLeft = lineChart.getAxisLeft();
        axisLeft.G = (float) (i10 + 10);
        axisLeft.e0(-100.0f);
        axisLeft.l0(5.0f);
        axisLeft.m0(false);
        axisLeft.h0(true);
        axisLeft.n0(Color.parseColor("#E0E0E0"));
        axisLeft.o0(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        axisLeft.h(h.e(getResources(), i12, (Resources.Theme) null));
        lineChart.getAxisRight().g(false);
        Legend legend = lineChart.getLegend();
        legend.g(false);
        legend.h(h.e(getResources(), i12, (Resources.Theme) null));
        com.github.mikephil.charting.components.c description = lineChart.getDescription();
        description.g(false);
        description.q(getString(c.r.tools_interfer_line_chart_legend_x));
        lineChart.setTouchEnabled(false);
        lineChart.setMaxVisibleValueCount(300);
        lineChart.invalidate();
    }

    /* access modifiers changed from: private */
    public final void h1(int i10) {
        if (i10 != 0 && getActivity() != null) {
            int e10 = ((com.tplink.base.util.g.e() - com.tplink.base.util.g.a(20.0f)) / i10) + com.tplink.base.util.g.a(20.0f);
            this.f54839f = new DirtyLevelListAdapter();
            ((y1) u0()).D.setPaddingRelative(e10, 0, 0, 0);
            RecyclerView recyclerView = ((y1) u0()).D;
            DirtyLevelListAdapter dirtyLevelListAdapter = this.f54839f;
            if (dirtyLevelListAdapter == null) {
                f0.S("adapter");
                dirtyLevelListAdapter = null;
            }
            recyclerView.setAdapter(dirtyLevelListAdapter);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), i10);
            gridLayoutManager.setOrientation(1);
            ((y1) u0()).D.setLayoutManager(gridLayoutManager);
            ((y1) u0()).D.invalidateItemDecorations();
        }
    }

    private final void i1() {
        int i10 = 0;
        ((y1) u0()).f66935h.setVisibility(b1().getCoChannelInterfer() ? 0 : 8);
        ((y1) u0()).f66934g.setVisibility(b1().getCoChannelInterfer() ? 0 : 8);
        ((y1) u0()).f66931d.setVisibility(b1().getAdjChannelInterfer() ? 0 : 8);
        TextView textView = ((y1) u0()).f66930c;
        if (!b1().getAdjChannelInterfer()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        l1();
    }

    /* access modifiers changed from: private */
    public final void j1() {
        ArrayList<ChannelInterferResult> f10 = b1().getApTestAllData().f();
        f0.m(f10);
        g1(f10);
    }

    /* access modifiers changed from: private */
    public final void k1(RecyclerView recyclerView, Map<Integer, Integer> map, int i10) {
        int i11;
        Drawable g10;
        String string;
        String str;
        int intValue;
        int intValue2;
        int intValue3;
        int intValue4;
        if (!map.isEmpty()) {
            Context context = recyclerView.getContext();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<Map.Entry<Integer, Integer>> it2 = map.entrySet().iterator();
            while (true) {
                boolean z10 = true;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry next = it2.next();
                if (i10 == 0 ? (intValue = ((Number) next.getKey()).intValue()) < 0 || intValue >= 14 : i10 == 1 ? 32 > (intValue2 = ((Number) next.getKey()).intValue()) || intValue2 >= 65 : i10 == 2 ? 145 > (intValue3 = ((Number) next.getKey()).intValue()) || intValue3 >= 166 : (intValue4 = ((Number) next.getKey()).intValue()) < 0 || intValue4 >= 14) {
                    z10 = false;
                }
                if (z10) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
            ArrayList arrayList = new ArrayList();
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            DirtyLevelListAdapter dirtyLevelListAdapter = adapter instanceof DirtyLevelListAdapter ? (DirtyLevelListAdapter) adapter : null;
            int[] P5 = CollectionsKt___CollectionsKt.P5(linkedHashMap.keySet());
            int[] P52 = CollectionsKt___CollectionsKt.P5(linkedHashMap.values());
            int yl2 = P52.length == 0 ? 0 : ArraysKt___ArraysKt.yl(P52);
            int Wn = P52.length == 0 ? 0 : ArraysKt___ArraysKt.Wn(P52);
            int length = P52.length;
            for (i11 = 0; i11 < length; i11++) {
                int i12 = P5[i11];
                int i13 = P52[i11];
                if (i13 == Wn) {
                    g10 = h.g(context.getResources(), c.h.tools_shape_interfer_circle_good, (Resources.Theme) null);
                    string = getString(c.r.tools_wifi_interfer_good);
                    str = "getString(R.string.tools_wifi_interfer_good)";
                } else if (i13 == yl2) {
                    g10 = h.g(context.getResources(), c.h.tools_shape_interfer_circle_bad, (Resources.Theme) null);
                    string = getString(c.r.tools_wifi_interfer_bad);
                    str = "getString(R.string.tools_wifi_interfer_bad)";
                } else {
                    g10 = h.g(context.getResources(), c.h.tools_shape_interfer_circle_normal, (Resources.Theme) null);
                    string = getString(c.r.tools_wifi_interfer_normal);
                    str = "getString(R.string.tools_wifi_interfer_normal)";
                }
                f0.o(string, str);
                if (g10 != null) {
                    arrayList.add(new DirtyLevelItem(i12, g10, string));
                }
                if (arrayList.size() > 1) {
                    y.n0(arrayList, new b());
                }
            }
            if (dirtyLevelListAdapter != null) {
                dirtyLevelListAdapter.g(arrayList);
            }
        }
    }

    private final void l1() {
        ((y1) u0()).f66949v.setOnClickListener(new h(this));
        ((y1) u0()).W.setStartActionListener(new c(this));
    }

    /* access modifiers changed from: private */
    public static final void m1(WifiInterferApTestFragment wifiInterferApTestFragment, View view) {
        if (f54838o == null) {
            f54838o = new sb.c();
        }
        if (!f54838o.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferApTestFragment", "setOnClick$lambda$0", new Object[]{view}))) {
            f0.p(wifiInterferApTestFragment, "this$0");
            FragmentActivity activity = wifiInterferApTestFragment.getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void n1(LineChart lineChart, ArrayList<ChannelInterferResult> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ChannelInterferResult channelInterferResult = arrayList.get(i10);
            f0.o(channelInterferResult, "interfereDatas[i]");
            ChannelInterferResult channelInterferResult2 = channelInterferResult;
            if (channelInterferResult2.getSelected() && channelInterferResult2.getRssi() >= -100) {
                LineDataSet lineDataSet = new LineDataSet(CollectionsKt__CollectionsKt.s(new Entry((float) channelInterferResult2.getStartChannel(), -100.0f, (Object) ""), new Entry((float) ((channelInterferResult2.getStartChannel() + channelInterferResult2.getEndChannel()) / 2), (float) channelInterferResult2.getRssi(), (Object) channelInterferResult2.getSsid()), new Entry((float) channelInterferResult2.getEndChannel(), -100.0f, (Object) "")), channelInterferResult2.getSsid());
                int color = channelInterferResult2.getColor();
                lineDataSet.N0(new d());
                lineDataSet.w1(color);
                lineDataSet.W(true);
                lineDataSet.H(10.0f);
                lineDataSet.w0(color);
                lineDataSet.x2(LineDataSet.Mode.CUBIC_BEZIER);
                lineDataSet.v2(false);
                lineDataSet.u2(false);
                lineDataSet.e2(2.0f);
                arrayList2.add(lineDataSet);
            }
        }
        lineChart.setData(new m((List<f>) arrayList2));
        lineChart.invalidate();
    }

    private final void o1() {
        b1().observeError(this, new WifiInterferApTestFragment$subscribeToViewModel$1(this));
        b1().getStatusBarColor().j(this, new b(new WifiInterferApTestFragment$subscribeToViewModel$2(this)));
        b1().getApTestComplete().j(this, new c(new WifiInterferApTestFragment$subscribeToViewModel$3(this)));
        b1().getApTestInfo().j(this, new d(new WifiInterferApTestFragment$subscribeToViewModel$4(this)));
        b1().getApTestAllData().j(this, new e(new WifiInterferApTestFragment$subscribeToViewModel$5(this)));
        b1().getApDirtyLevelList().j(this, new f(new WifiInterferApTestFragment$subscribeToViewModel$6(this)));
        b1().getGradientColor().j(this, new g(new WifiInterferApTestFragment$subscribeToViewModel$7(this)));
    }

    /* access modifiers changed from: private */
    public static final void p1(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q1(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r1(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s1(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t1(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u1(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        i1();
        f1();
        o1();
        e1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public y1 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        y1 d10 = y1.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    @NotNull
    public Koin getKoin() {
        return a.C0728a.a(this);
    }

    public void onHiddenChanged(boolean z10) {
        androidx.lifecycle.f0<Integer> f0Var;
        int i10;
        Resources resources;
        super.onHiddenChanged(z10);
        if (z10) {
            f0Var = b1().getStatusBarColor();
            resources = getResources();
            i10 = c.f.tools_common_background;
        } else {
            f0Var = b1().getStatusBarColor();
            resources = getResources();
            i10 = c.f.tools_white;
        }
        f0Var.q(Integer.valueOf(h.e(resources, i10, (Resources.Theme) null)));
    }
}
