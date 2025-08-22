package com.tplink.apps.feature.trafficusage.view;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.util.n;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.h;
import com.github.mikephil.charting.formatter.l;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.CompositeDateValidator;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.tplink.apps.data.trafficusage.model.TrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.design.widget.WeekDateSelector;
import com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAdapter;
import com.tplink.apps.feature.trafficusage.adapter.TrafficUsageDetailAdapter;
import com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.apps.feature.trafficusage.helper.a;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel;
import com.tplink.apps.feature.trafficusage.widget.TpBarChartTrafficUsageMarkerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\b\u0007\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0001B\b¢\u0006\u0005\b\u0001\u0010dJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\n\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0002JS\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ0\u0010%\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\"2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\"H\u0002J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010'\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020\u0003H\u0002J\u0018\u0010-\u001a\u00020\u00032\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0002J\u0012\u00100\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010.H\u0002J\u0010\u00102\u001a\u0002012\u0006\u0010+\u001a\u00020*H\u0002J)\u00106\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u00192\b\u00105\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b6\u00107J\b\u00108\u001a\u00020\u0003H\u0002J\b\u00109\u001a\u00020\u0003H\u0002J\b\u0010:\u001a\u00020\u0003H\u0002J\u0010\u0010<\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u001cH\u0002J\u0010\u0010=\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u001cH\u0002J\b\u0010>\u001a\u00020\u0003H\u0002J\b\u0010?\u001a\u00020\u001cH\u0002J\b\u0010@\u001a\u00020\u001cH\u0002J\b\u0010A\u001a\u00020\u0003H\u0002J\u0010\u0010B\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 H\u0002J\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000e0\"2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000e0\"H\u0002J&\u0010K\u001a\u0004\u0018\u00010*2\u0006\u0010F\u001a\u00020E2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016J\u0012\u0010L\u001a\u00020\u00032\b\u0010J\u001a\u0004\u0018\u00010IH\u0014J\u0006\u0010M\u001a\u00020\u0003J$\u0010N\u001a\u00020\u00022\u0006\u0010F\u001a\u00020E2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010IH\u0014J\u0018\u0010R\u001a\u00020\u00032\u0006\u0010P\u001a\u00020O2\u0006\u0010F\u001a\u00020QH\u0016J\u0010\u0010U\u001a\u00020\u001c2\u0006\u0010T\u001a\u00020SH\u0016R\u001b\u0010[\u001a\u00020V8BX\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0002¢\u0006\f\n\u0004\b]\u0010X\u001a\u0004\b^\u0010_R\u001c\u0010e\u001a\u00020\u000b8\u0002@\u0002X.¢\u0006\f\n\u0004\ba\u0010b\u0012\u0004\bc\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010bR\u0016\u0010i\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010bR\u0018\u0010l\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010n\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010kR\u0016\u0010s\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010u\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010rR\u001b\u0010z\u001a\u00020v8BX\u0002¢\u0006\f\n\u0004\bw\u0010X\u001a\u0004\bx\u0010yR\u0016\u0010|\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010rR\u0016\u0010~\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010rR\"\u0010\u0001\u001a\u000b \u0001*\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X.¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010rR\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002XD¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lu9/e;", "Lkotlin/d1;", "S2", "V2", "Y2", "H2", "q2", "G2", "d3", "", "countType", "r3", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "client", "q3", "C2", "Landroid/widget/TextView;", "uploadTv", "Landroid/widget/ImageView;", "uploadIv", "downloadTv", "downloadIv", "nameTv", "", "totalDownload", "totalUpload", "", "isSharing", "p3", "(Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/TextView;Ljava/lang/Long;Ljava/lang/Long;Z)V", "Lcom/tplink/apps/design/chart/BarChart;", "barChart", "", "downloadList", "uploadList", "m3", "Lcom/github/mikephil/charting/data/b;", "barDataSet", "n3", "f3", "Landroid/view/View;", "view", "parentView", "p2", "Landroid/net/Uri;", "uri", "j3", "Landroid/graphics/Bitmap;", "o2", "period", "startDate", "endDate", "w2", "(Ljava/lang/String;JLjava/lang/Long;)Ljava/lang/String;", "K2", "h3", "k3", "isClickArrow", "c3", "b3", "o3", "F2", "E2", "D2", "I2", "list", "x2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "l1", "J2", "n2", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAdapter;", "o", "Lkotlin/p;", "z2", "()Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAdapter;", "mAdapter", "Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageDetailAdapter;", "p", "A2", "()Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageDetailAdapter;", "mDetailAdapter", "q", "Ljava/lang/String;", "getDisplayMode$annotations", "()V", "displayMode", "r", "clientMac", "s", "mCountType", "t", "Landroid/view/MenuItem;", "mShareMenuItem", "u", "mSettingMenuItem", "v", "mShareOnlyMenuItem", "w", "Z", "mStatisticsDetailInfoSupport", "x", "mTrafficUsageCountTypeSupport", "Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageDetailViewModel;", "y", "B2", "()Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageDetailViewModel;", "mViewModel", "z", "initialDone", "A", "loadingDone", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "B", "Ljava/util/Calendar;", "curCalendar", "Lcom/tplink/apps/feature/trafficusage/bean/TrafficUsageParams;", "C", "Lcom/tplink/apps/feature/trafficusage/bean/TrafficUsageParams;", "mTrafficUsageParams", "D", "mHasSelect", "E", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "selectClient", "", "F", "lastTopbarTouchX", "G", "minMoveDistance", "<init>", "H", "a", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class TrafficUsageInfoFragment extends Hilt_TrafficUsageInfoFragment<u9.e> {
    @NotNull
    public static final a H = new a((u) null);
    @NotNull
    private static final String I = "DISPLAY_MODE";
    @NotNull
    private static final String J = "CLIENT_MAC";
    private static final float K = 16.0f;
    @NotNull
    private static final String L = "MaterialDatePicker";
    private static sb.c M;
    /* access modifiers changed from: private */
    public boolean A;
    /* access modifiers changed from: private */
    public Calendar B;
    /* access modifiers changed from: private */
    public TrafficUsageParams C;
    /* access modifiers changed from: private */
    public boolean D;
    @Nullable
    private TrafficUsageClientBean E;
    private float F;
    private final float G;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f43276o = r.a(new TrafficUsageInfoFragment$mAdapter$2(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f43277p = r.a(TrafficUsageInfoFragment$mDetailAdapter$2.f43294a);
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public String f43278q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public String f43279r;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public String f43280s = "all";
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private MenuItem f43281t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private MenuItem f43282u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private MenuItem f43283v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f43284w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public boolean f43285x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final p f43286y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public boolean f43287z;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment$a;", "", "", "displayMode", "clientMac", "Lcom/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment;", "a", "CLIENT_MAC", "Ljava/lang/String;", "", "DEFAULT_BARCHART_LEFT_OFFSET", "F", "DISPLAY_MODE", "MATERIAL_DATE_PICKER_TAG", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final TrafficUsageInfoFragment a(@NotNull String str, @Nullable String str2) {
            f0.p(str, "displayMode");
            TrafficUsageInfoFragment trafficUsageInfoFragment = new TrafficUsageInfoFragment();
            Bundle bundle = new Bundle();
            bundle.putString(TrafficUsageInfoFragment.I, str);
            bundle.putString(TrafficUsageInfoFragment.J, str2);
            trafficUsageInfoFragment.setArguments(bundle);
            return trafficUsageInfoFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment$b", "Lcom/github/mikephil/charting/listener/c;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/d;", "h", "Lkotlin/d1;", "a", "b", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements com.github.mikephil.charting.listener.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrafficUsageInfoFragment f43288a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BarChart f43289b;

        b(TrafficUsageInfoFragment trafficUsageInfoFragment, BarChart barChart) {
            this.f43288a = trafficUsageInfoFragment;
            this.f43289b = barChart;
        }

        public void a(@NotNull Entry entry, @NotNull com.github.mikephil.charting.highlight.d dVar) {
            f0.p(entry, "e");
            f0.p(dVar, "h");
            TrafficUsageParams Z1 = this.f43288a.C;
            TrafficUsageParams trafficUsageParams = null;
            if (Z1 == null) {
                f0.S("mTrafficUsageParams");
                Z1 = null;
            }
            long startDate = Z1.getStartDate();
            Context context = this.f43288a.getContext();
            TrafficUsageParams Z12 = this.f43288a.C;
            if (Z12 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams = Z12;
            }
            TpBarChartTrafficUsageMarkerView tpBarChartTrafficUsageMarkerView = new TpBarChartTrafficUsageMarkerView(context, trafficUsageParams.getPeriodMode(), startDate);
            tpBarChartTrafficUsageMarkerView.setChartView(this.f43289b);
            this.f43289b.setMarker(tpBarChartTrafficUsageMarkerView);
            this.f43289b.E(dVar);
            TrafficUsageInfoFragment.d2(this.f43288a).f52021j.setVisibility(4);
            TrafficUsageInfoFragment.d2(this.f43288a).f52020i.setVisibility(4);
            TrafficUsageInfoFragment.d2(this.f43288a).f52019h.setVisibility(4);
            TrafficUsageInfoFragment.d2(this.f43288a).f52018g.setVisibility(4);
        }

        public void b() {
            this.f43288a.G2();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment$c", "Lcom/github/mikephil/charting/formatter/h;", "", "value", "", "h", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TrafficUsageInfoFragment f43290c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ BarChart f43291d;

        c(TrafficUsageInfoFragment trafficUsageInfoFragment, BarChart barChart) {
            this.f43290c = trafficUsageInfoFragment;
            this.f43291d = barChart;
        }

        @NotNull
        public String h(float f10) {
            String string;
            String str;
            if (f10 == 0.0f) {
                string = this.f43290c.getString(FlowUnitUtils.f((double) (this.f43291d.getAxisLeft().G / ((float) 2))), "0");
                str = "getString(\n             …\"0\"\n                    )";
            } else {
                double d10 = (double) f10;
                string = this.f43290c.getString(FlowUnitUtils.f(d10), FlowUnitUtils.k(d10));
                str = "getString(\n             …uble())\n                )";
            }
            f0.o(string, str);
            return string;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment$d", "Lcom/github/mikephil/charting/formatter/h;", "", "value", "", "h", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TrafficUsageInfoFragment f43292c;

        d(TrafficUsageInfoFragment trafficUsageInfoFragment) {
            this.f43292c = trafficUsageInfoFragment;
        }

        @NotNull
        public String h(float f10) {
            String y10;
            String str;
            TrafficUsageParams Z1 = this.f43292c.C;
            if (Z1 == null) {
                f0.S("mTrafficUsageParams");
                Z1 = null;
            }
            if (f0.g("week", Z1.getPeriodMode())) {
                y10 = this.f43292c.getString(com.tplink.apps.feature.trafficusage.helper.a.f43219a.q((int) f10));
                str = "{\n                    ge…Int()))\n                }";
            } else {
                y10 = !((f10 > 24.0f ? 1 : (f10 == 24.0f ? 0 : -1)) == 0) ? b7.b.y((int) (f10 * ((float) 60))) : "";
                str = "{\n                    //…else \"\"\n                }";
            }
            f0.o(y10, str);
            return y10;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment$e", "Lcom/github/mikephil/charting/formatter/l;", "", "value", "", "h", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class e extends l {
        e() {
        }

        @NotNull
        public String h(float f10) {
            return "";
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment$f", "Lcom/github/mikephil/charting/formatter/l;", "", "value", "", "h", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class f extends l {
        f() {
        }

        @NotNull
        public String h(float f10) {
            return "";
        }
    }

    public TrafficUsageInfoFragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new TrafficUsageInfoFragment$special$$inlined$viewModels$default$2(new TrafficUsageInfoFragment$special$$inlined$viewModels$default$1(this)));
        this.f43286y = FragmentViewModelLazyKt.h(this, n0.d(TrafficUsageDetailViewModel.class), new TrafficUsageInfoFragment$special$$inlined$viewModels$default$3(c10), new TrafficUsageInfoFragment$special$$inlined$viewModels$default$4((gm.a) null, c10), new TrafficUsageInfoFragment$special$$inlined$viewModels$default$5(this, c10));
        this.B = b7.b.L();
        this.G = 100.0f;
    }

    /* access modifiers changed from: private */
    public final TrafficUsageDetailAdapter A2() {
        return (TrafficUsageDetailAdapter) this.f43277p.getValue();
    }

    /* access modifiers changed from: private */
    public final TrafficUsageDetailViewModel B2() {
        return (TrafficUsageDetailViewModel) this.f43286y.getValue();
    }

    /* access modifiers changed from: private */
    public final TrafficUsageClientBean C2() {
        ArrayList<TrafficUsageClientBean> clientTrafficUsageList;
        TrafficUsageBean I2 = B2().I();
        T t10 = null;
        if (I2 == null || (clientTrafficUsageList = I2.getClientTrafficUsageList()) == null) {
            return null;
        }
        Iterator<T> it2 = clientTrafficUsageList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            T next = it2.next();
            if (f0.g(((TrafficUsageClientBean) next).getClientMac(), this.f43279r)) {
                t10 = next;
                break;
            }
        }
        return (TrafficUsageClientBean) t10;
    }

    /* access modifiers changed from: private */
    public final void D2() {
        TrafficUsageDetailViewModel B2 = B2();
        TrafficUsageParams trafficUsageParams = this.C;
        TrafficUsageParams trafficUsageParams2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        String periodMode = trafficUsageParams.getPeriodMode();
        TrafficUsageParams trafficUsageParams3 = this.C;
        if (trafficUsageParams3 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams3 = null;
        }
        long startDate = trafficUsageParams3.getStartDate();
        TrafficUsageParams trafficUsageParams4 = this.C;
        if (trafficUsageParams4 == null) {
            f0.S("mTrafficUsageParams");
        } else {
            trafficUsageParams2 = trafficUsageParams4;
        }
        B2.K(periodMode, startDate, trafficUsageParams2.getEndDate());
    }

    private final boolean E2() {
        TrafficUsageParams trafficUsageParams = this.C;
        TrafficUsageParams trafficUsageParams2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        if (f0.g("week", trafficUsageParams.getPeriodMode())) {
            a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            TrafficUsageParams trafficUsageParams3 = this.C;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams2 = trafficUsageParams3;
            }
            if (!aVar.w(trafficUsageParams2.getStartDate())) {
                return true;
            }
        } else {
            TrafficUsageParams trafficUsageParams4 = this.C;
            if (trafficUsageParams4 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams2 = trafficUsageParams4;
            }
            if (pd.a.b(new Date(trafficUsageParams2.getStartDate()), this.B.getTime()) >= 1) {
                return true;
            }
        }
        return false;
    }

    private final boolean F2() {
        long j10;
        TrafficUsageParams trafficUsageParams = null;
        if (B2().W()) {
            a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            long timeInMillis = this.B.getTimeInMillis();
            TrafficUsageParams trafficUsageParams2 = this.C;
            if (trafficUsageParams2 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams2 = null;
            }
            j10 = aVar.n(timeInMillis, trafficUsageParams2.getPeriodMode());
        } else {
            a.C0365a aVar2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            long timeInMillis2 = this.B.getTimeInMillis();
            TrafficUsageParams trafficUsageParams3 = this.C;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            j10 = aVar2.m(timeInMillis2, trafficUsageParams3.getPeriodMode());
        }
        Date date = new Date(j10);
        TrafficUsageParams trafficUsageParams4 = this.C;
        if (trafficUsageParams4 == null) {
            f0.S("mTrafficUsageParams");
        } else {
            trafficUsageParams = trafficUsageParams4;
        }
        return pd.a.b(date, new Date(trafficUsageParams.getStartDate())) >= 1;
    }

    /* access modifiers changed from: private */
    public final void G2() {
        ((u9.e) N0()).f52017f.E((com.github.mikephil.charting.highlight.d) null);
        ((u9.e) N0()).f52017f.setMarker((com.github.mikephil.charting.components.d) null);
        String str = this.f43280s;
        int hashCode = str.hashCode();
        if (hashCode != -838595071) {
            if (hashCode != 96673) {
                if (hashCode == 1427818632 && str.equals("download")) {
                    ((u9.e) N0()).f52021j.setVisibility(8);
                    ((u9.e) N0()).f52019h.setVisibility(0);
                    ((u9.e) N0()).f52020i.setVisibility(8);
                } else {
                    return;
                }
            } else if (str.equals("all")) {
                ((u9.e) N0()).f52021j.setVisibility(0);
                ((u9.e) N0()).f52019h.setVisibility(0);
                ((u9.e) N0()).f52020i.setVisibility(0);
            } else {
                return;
            }
            ((u9.e) N0()).f52018g.setVisibility(0);
        } else if (str.equals("upload")) {
            ((u9.e) N0()).f52021j.setVisibility(0);
            ((u9.e) N0()).f52019h.setVisibility(8);
            ((u9.e) N0()).f52020i.setVisibility(0);
            ((u9.e) N0()).f52018g.setVisibility(8);
        }
    }

    private final void H2() {
        ImageView imageView = ((u9.e) N0()).f52032u.f52072c;
        f0.o(imageView, "viewBinding.topBar.topBarStartAction");
        g.g(imageView).g().r(new TrafficUsageInfoFragment$initAccessibility$1(this));
        ImageView imageView2 = ((u9.e) N0()).f52032u.f52071b;
        f0.o(imageView2, "viewBinding.topBar.topBarEndAction");
        g.g(imageView2).g().r(new TrafficUsageInfoFragment$initAccessibility$2(this));
        ConstraintLayout constraintLayout = ((u9.e) N0()).f52032u.f52075f;
        f0.o(constraintLayout, "viewBinding.topBar.topBarTitleCl");
        g.g(constraintLayout).t().r(new TrafficUsageInfoFragment$initAccessibility$3(this));
        TextView textView = ((u9.e) N0()).f52016e;
        f0.o(textView, "viewBinding.clientNameTv");
        com.tplink.design.util.accessibility.d r10 = g.g(textView).r(new TrafficUsageInfoFragment$initAccessibility$delegate$1(this));
        if (this.f43285x) {
            r10.g().h(new TrafficUsageInfoFragment$initAccessibility$4(this));
        } else {
            r10.t();
        }
        Layer layer = ((u9.e) N0()).f52025n;
        f0.o(layer, "viewBinding.layerTotalTraffic");
        g.g(layer).r(new TrafficUsageInfoFragment$initAccessibility$5(this));
        TextView textView2 = ((u9.e) N0()).f52014c;
        f0.o(textView2, "viewBinding.btnShowAll");
        g.g(textView2).g();
        TextView textView3 = ((u9.e) N0()).f52030s;
        f0.o(textView3, "viewBinding.subtitleRanking");
        g.g(textView3).t().r(new TrafficUsageInfoFragment$initAccessibility$6(this));
    }

    private final void I2(BarChart barChart) {
        barChart.getLegend().g(false);
        barChart.setScaleEnabled(false);
        barChart.getDescription().g(false);
        barChart.setExtraLeftOffset(16.0f);
        barChart.setOnChartValueSelectedListener(new b(this, barChart));
        YAxis axisLeft = barChart.getAxisLeft();
        f0.o(axisLeft, "barChart.axisLeft");
        axisLeft.h0(true);
        axisLeft.R0(YAxis.YAxisLabelPosition.OUTSIDE_CHART);
        axisLeft.e0(0.0f);
        axisLeft.c0(102400.0f);
        axisLeft.a0(1.0f);
        axisLeft.p0(1.0f);
        axisLeft.g0(false);
        axisLeft.r0(3, true);
        axisLeft.h(ContextCompat.getColor(requireContext(), b.e.tpds_color_text_color_secondary));
        Context requireContext = requireContext();
        int i10 = c.a.mp_gc_traffic_usage_top_bar_divider;
        axisLeft.Y(ContextCompat.getColor(requireContext, i10));
        axisLeft.n0(ContextCompat.getColor(requireContext(), i10));
        axisLeft.u0(new c(this, barChart));
        YAxis axisRight = barChart.getAxisRight();
        f0.o(axisRight, "barChart.axisRight");
        axisRight.h0(false);
        axisRight.e0(0.0f);
        axisRight.g(false);
        XAxis xAxis = barChart.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.r((float) com.tplink.libtputility.platform.a.b(requireContext(), 4.0f), (float) com.tplink.libtputility.platform.a.b(requireContext(), 4.0f), 0.0f);
        xAxis.p0(1.0f);
        xAxis.l0(50.0f);
        xAxis.m0(true);
        xAxis.a0(1.0f);
        xAxis.f0(true);
        TrafficUsageParams trafficUsageParams = this.C;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        xAxis.r0(f0.g("week", trafficUsageParams.getPeriodMode()) ? 8 : 5, true);
        xAxis.h(ContextCompat.getColor(requireContext(), b.e.tpds_color_text_color_hint));
        xAxis.n0(ContextCompat.getColor(requireContext(), i10));
        xAxis.Y(ContextCompat.getColor(requireContext(), i10));
        xAxis.u0(new d(this));
        com.tplink.apps.feature.trafficusage.widget.a aVar = new com.tplink.apps.feature.trafficusage.widget.a(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
        aVar.s((float) com.tplink.libtputility.platform.a.b(requireContext(), 2.0f));
        barChart.setHighlightFullBarEnabled(true);
        barChart.setRenderer(aVar);
        barChart.h(200);
        barChart.m(500);
        a.C0365a aVar2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        com.tplink.apps.design.chart.c o10 = aVar2.o(barChart, requireContext2, new TrafficUsageInfoFragment$initChartView$touchHelper$1(this));
        ViewCompat.B1(barChart, o10);
        barChart.setAccessibilityHelper(o10);
    }

    private final void K2() {
        String str;
        ((u9.e) N0()).f52032u.f52071b.setImageResource(c.b.mp_gc_svg_nav_arrow_end_solid_surface);
        ((u9.e) N0()).f52032u.f52071b.setClickable(false);
        ((u9.e) N0()).f52032u.f52072c.setImageResource(c.b.mp_gc_svg_nav_arrow_start_solid);
        TextView textView = ((u9.e) N0()).f52032u.f52074e;
        TrafficUsageParams trafficUsageParams = this.C;
        TrafficUsageParams trafficUsageParams2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        if (f0.g(trafficUsageParams.getPeriodMode(), "week")) {
            a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            TrafficUsageParams trafficUsageParams3 = this.C;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            long startDate = trafficUsageParams3.getStartDate();
            TrafficUsageParams trafficUsageParams4 = this.C;
            if (trafficUsageParams4 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams2 = trafficUsageParams4;
            }
            Long endDate = trafficUsageParams2.getEndDate();
            str = aVar.c(startDate, endDate != null ? endDate.longValue() : 0);
        } else {
            a.C0365a aVar2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            TrafficUsageParams trafficUsageParams5 = this.C;
            if (trafficUsageParams5 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams2 = trafficUsageParams5;
            }
            str = aVar2.b(trafficUsageParams2.getStartDate());
        }
        textView.setText(str);
        ((u9.e) N0()).f52032u.f52072c.setOnClickListener(new o0(this));
        ((u9.e) N0()).f52032u.f52071b.setOnClickListener(new z0(this));
        ((u9.e) N0()).f52032u.getRoot().setOnTouchListener(new c1(this));
        ((u9.e) N0()).f52032u.f52075f.setOnTouchListener(new d1(this));
        ((u9.e) N0()).f52035x.setOnTouchListener(new e1(this));
        TextView textView2 = ((u9.e) N0()).f52024m;
        com.tplink.apps.extensions.spannable.a aVar3 = com.tplink.apps.extensions.spannable.a.f29779a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        int i10 = c.f.mp_gc_detailed_traffic_usage_toast;
        String string = getString(c.f.mp_gc_detailed_traffic_usage_action);
        f0.o(string, "getString(R.string.mp_gc…led_traffic_usage_action)");
        textView2.setText(aVar3.r(requireContext, i10, string, true, B0(16842907), B0(b.c.textColorLinkVariant), new f1(this)));
        ((u9.e) N0()).f52024m.setMovementMethod(aVar3.I());
        ((u9.e) N0()).f52022k.setOnClickListener(new g1(this));
    }

    /* access modifiers changed from: private */
    public static final void L2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view) {
        if (M == null) {
            M = new sb.c();
        }
        if (!M.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment", "initTopBarLayout$lambda$27", new Object[]{view}))) {
            f0.p(trafficUsageInfoFragment, "this$0");
            trafficUsageInfoFragment.c3(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void M2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view) {
        if (M == null) {
            M = new sb.c();
        }
        if (!M.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment", "initTopBarLayout$lambda$28", new Object[]{view}))) {
            f0.p(trafficUsageInfoFragment, "this$0");
            trafficUsageInfoFragment.b3(true);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean N2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageInfoFragment, "this$0");
        if (motionEvent.getAction() == 0) {
            trafficUsageInfoFragment.F = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX() - trafficUsageInfoFragment.F;
            if (Math.abs(rawX) >= trafficUsageInfoFragment.G) {
                if (rawX < 0.0f && trafficUsageInfoFragment.E2()) {
                    trafficUsageInfoFragment.b3(false);
                } else if (rawX > 0.0f && trafficUsageInfoFragment.F2()) {
                    trafficUsageInfoFragment.c3(false);
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean O2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageInfoFragment, "this$0");
        if (motionEvent.getAction() == 0) {
            trafficUsageInfoFragment.F = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX() - trafficUsageInfoFragment.F;
            if (Math.abs(rawX) < trafficUsageInfoFragment.G) {
                TrafficUsageParams trafficUsageParams = trafficUsageInfoFragment.C;
                if (trafficUsageParams == null) {
                    f0.S("mTrafficUsageParams");
                    trafficUsageParams = null;
                }
                if (f0.g("week", trafficUsageParams.getPeriodMode())) {
                    trafficUsageInfoFragment.k3();
                } else {
                    trafficUsageInfoFragment.h3();
                }
            } else if (rawX < 0.0f && trafficUsageInfoFragment.E2()) {
                trafficUsageInfoFragment.b3(false);
            } else if (rawX > 0.0f && trafficUsageInfoFragment.F2()) {
                trafficUsageInfoFragment.c3(false);
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean P2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageInfoFragment, "this$0");
        if (motionEvent.getAction() == 0) {
            trafficUsageInfoFragment.F = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX() - trafficUsageInfoFragment.F;
            if (Math.abs(rawX) < trafficUsageInfoFragment.G) {
                trafficUsageInfoFragment.G2();
            } else if (rawX < 0.0f && trafficUsageInfoFragment.E2()) {
                trafficUsageInfoFragment.b3(false);
            } else if (rawX > 0.0f && trafficUsageInfoFragment.F2()) {
                trafficUsageInfoFragment.c3(false);
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void Q2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view) {
        f0.p(trafficUsageInfoFragment, "this$0");
        trafficUsageInfoFragment.O0(TrafficUsageSettingsActivity.class);
        trafficUsageInfoFragment.B2().k0();
    }

    /* access modifiers changed from: private */
    public static final void R2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view) {
        if (M == null) {
            M = new sb.c();
        }
        if (!M.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment", "initTopBarLayout$lambda$33", new Object[]{view}))) {
            f0.p(trafficUsageInfoFragment, "this$0");
            ((u9.e) trafficUsageInfoFragment.N0()).f52023l.setVisibility(8);
            trafficUsageInfoFragment.B2().z();
        }
    }

    private final void S2() {
        K2();
        BarChart barChart = ((u9.e) N0()).f52017f;
        f0.o(barChart, "viewBinding.clientUsageBarchart");
        I2(barChart);
        ((u9.e) N0()).f52033v.setOnTouchListener(new y0(this));
        ((u9.e) N0()).f52034w.P(new a1(this));
        if (this.f43285x) {
            Y2();
        } else {
            V2();
        }
        H2();
    }

    /* access modifiers changed from: private */
    public static final boolean T2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageInfoFragment, "this$0");
        if (motionEvent.getAction() != 0 || (view instanceof BarChart)) {
            return false;
        }
        trafficUsageInfoFragment.G2();
        return false;
    }

    /* access modifiers changed from: private */
    public static final void U2(TrafficUsageInfoFragment trafficUsageInfoFragment, z3.f fVar) {
        f0.p(trafficUsageInfoFragment, "this$0");
        f0.p(fVar, "it");
        trafficUsageInfoFragment.D2();
    }

    private final void V2() {
        q3(this.f43279r == null ? null : C2());
        ((u9.e) N0()).f52016e.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        ((u9.e) N0()).f52014c.setOnClickListener(new s0(this));
        z2().m(new t0(this));
        ((u9.e) N0()).f52015d.setAdapter(z2());
    }

    /* access modifiers changed from: private */
    public static final void W2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view) {
        if (M == null) {
            M = new sb.c();
        }
        if (!M.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment", "initViewCommon$lambda$3", new Object[]{view}))) {
            f0.p(trafficUsageInfoFragment, "this$0");
            trafficUsageInfoFragment.q3((TrafficUsageClientBean) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void X2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view) {
        if (M == null) {
            M = new sb.c();
        }
        if (!M.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment", "initViewCommon$lambda$4", new Object[]{view}))) {
            f0.p(trafficUsageInfoFragment, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean");
            trafficUsageInfoFragment.q3((TrafficUsageClientBean) tag);
        }
    }

    private final void Y2() {
        r3("all");
        ((u9.e) N0()).f52016e.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.b.mp_gc_svg_switch_two_arrows, 0);
        ((u9.e) N0()).f52016e.setOnClickListener(new u0(this));
        A2().m(new v0(this));
        ((u9.e) N0()).f52015d.setAdapter(A2());
    }

    /* access modifiers changed from: private */
    public static final void Z2(TrafficUsageInfoFragment trafficUsageInfoFragment, View view) {
        if (M == null) {
            M = new sb.c();
        }
        if (!M.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment", "initViewSupportTrafficCountType$lambda$5", new Object[]{view}))) {
            f0.p(trafficUsageInfoFragment, "this$0");
            trafficUsageInfoFragment.d3();
        }
    }

    /* access modifiers changed from: private */
    public static final void a3(TrafficUsageInfoFragment trafficUsageInfoFragment, View view) {
        if (M == null) {
            M = new sb.c();
        }
        if (!M.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageInfoFragment", "initViewSupportTrafficCountType$lambda$6", new Object[]{view}))) {
            f0.p(trafficUsageInfoFragment, "this$0");
            Intent intent = new Intent(trafficUsageInfoFragment.requireActivity(), TrafficUsageClientActivity.class);
            TrafficUsageParams trafficUsageParams = trafficUsageInfoFragment.C;
            if (trafficUsageParams == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams = null;
            }
            intent.putExtra(TrafficUsageClientActivity.f43248i1, trafficUsageParams);
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean");
            intent.putExtra(TrafficUsageClientActivity.f43249v1, (TrafficUsageClientBean) tag);
            trafficUsageInfoFragment.startActivity(intent);
        }
    }

    private final void b3(boolean z10) {
        this.f43287z = false;
        Calendar instance = Calendar.getInstance();
        TrafficUsageParams trafficUsageParams = this.C;
        String str = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        if (f0.g("week", trafficUsageParams.getPeriodMode())) {
            TrafficUsageParams trafficUsageParams2 = this.C;
            if (trafficUsageParams2 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams2 = null;
            }
            instance.setTimeInMillis(trafficUsageParams2.getStartDate());
            Calendar I2 = b7.b.I(instance, 7);
            I2.set(11, 12);
            TrafficUsageParams trafficUsageParams3 = this.C;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            trafficUsageParams3.setStartDate(I2.getTimeInMillis());
            Calendar I3 = b7.b.I(instance, 13);
            I3.set(11, 12);
            TrafficUsageParams trafficUsageParams4 = this.C;
            if (trafficUsageParams4 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams4 = null;
            }
            trafficUsageParams4.setEndDate(Long.valueOf(I3.getTimeInMillis()));
        } else {
            TrafficUsageParams trafficUsageParams5 = this.C;
            if (trafficUsageParams5 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams5 = null;
            }
            instance.setTimeInMillis(trafficUsageParams5.getStartDate());
            Calendar I4 = b7.b.I(instance, 1);
            I4.set(11, 12);
            TrafficUsageParams trafficUsageParams6 = this.C;
            if (trafficUsageParams6 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams6 = null;
            }
            trafficUsageParams6.setStartDate(I4.getTimeInMillis());
        }
        o3();
        D2();
        TrafficUsageDetailViewModel B2 = B2();
        String str2 = this.f43278q;
        if (str2 == null) {
            f0.S("displayMode");
        } else {
            str = str2;
        }
        B2.n0(str, z10);
    }

    private final void c3(boolean z10) {
        this.f43287z = false;
        Calendar instance = Calendar.getInstance();
        TrafficUsageParams trafficUsageParams = this.C;
        String str = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        if (f0.g("week", trafficUsageParams.getPeriodMode())) {
            TrafficUsageParams trafficUsageParams2 = this.C;
            if (trafficUsageParams2 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams2 = null;
            }
            instance.setTimeInMillis(trafficUsageParams2.getStartDate());
            Calendar I2 = b7.b.I(instance, -7);
            I2.set(11, 12);
            TrafficUsageParams trafficUsageParams3 = this.C;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            trafficUsageParams3.setStartDate(I2.getTimeInMillis());
            Calendar I3 = b7.b.I(instance, -1);
            I3.set(11, 12);
            TrafficUsageParams trafficUsageParams4 = this.C;
            if (trafficUsageParams4 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams4 = null;
            }
            trafficUsageParams4.setEndDate(Long.valueOf(I3.getTimeInMillis()));
        } else {
            TrafficUsageParams trafficUsageParams5 = this.C;
            if (trafficUsageParams5 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams5 = null;
            }
            instance.setTimeInMillis(trafficUsageParams5.getStartDate());
            Calendar I4 = b7.b.I(instance, -1);
            I4.set(11, 12);
            TrafficUsageParams trafficUsageParams6 = this.C;
            if (trafficUsageParams6 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams6 = null;
            }
            trafficUsageParams6.setStartDate(I4.getTimeInMillis());
        }
        o3();
        D2();
        TrafficUsageDetailViewModel B2 = B2();
        String str2 = this.f43278q;
        if (str2 == null) {
            f0.S("displayMode");
        } else {
            str = str2;
        }
        B2.n0(str, z10);
    }

    public static final /* synthetic */ u9.e d2(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        return (u9.e) trafficUsageInfoFragment.N0();
    }

    private final void d3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.f.mp_gc_count_type_total, 0, 2, (u) null));
        arrayList.add(new TPSimplePopupMenuItem(c.f.mp_gc_count_type_download, 0, 2, (u) null));
        arrayList.add(new TPSimplePopupMenuItem(c.f.mp_gc_count_type_upload, 0, 2, (u) null));
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        TextView textView = ((u9.e) N0()).f52016e;
        f0.o(textView, "viewBinding.clientNameTv");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(requireActivity, textView);
        FragmentActivity requireActivity2 = requireActivity();
        f0.o(requireActivity2, "requireActivity()");
        tPListPopupWindow.k(new TPSimplePopupAdapter(requireActivity2, arrayList)).l(d0.f9814b).o(new b1(this)).f().a();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void e3(com.tplink.apps.feature.trafficusage.view.TrafficUsageInfoFragment r0, android.widget.AdapterView r1, android.view.View r2, int r3, long r4) {
        /*
            java.lang.String r2 = "this$0"
            kotlin.jvm.internal.f0.p(r0, r2)
            java.lang.String r2 = "<anonymous parameter 0>"
            kotlin.jvm.internal.f0.p(r1, r2)
            if (r3 == 0) goto L_0x0019
            r1 = 1
            if (r3 == r1) goto L_0x0016
            r1 = 2
            if (r3 == r1) goto L_0x0013
            goto L_0x0025
        L_0x0013:
            java.lang.String r1 = "upload"
            goto L_0x001b
        L_0x0016:
            java.lang.String r1 = "download"
            goto L_0x001b
        L_0x0019:
            java.lang.String r1 = "all"
        L_0x001b:
            r0.r3(r1)
            com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel r2 = r0.B2()
            r2.p0(r1)
        L_0x0025:
            com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel r1 = r0.B2()
            com.tplink.apps.data.trafficusage.model.TrafficUsageBean r1 = r1.I()
            if (r1 == 0) goto L_0x004a
            java.util.ArrayList r1 = r1.getClientTrafficUsageList()
            if (r1 == 0) goto L_0x004a
            com.tplink.apps.feature.trafficusage.adapter.TrafficUsageDetailAdapter r2 = r0.A2()
            java.util.List r1 = r0.x2(r1)
            com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel r3 = r0.B2()
            com.tplink.apps.data.trafficusage.model.TrafficUsageBean r3 = r3.I()
            java.lang.String r0 = r0.f43280s
            r2.o(r1, r3, r0)
        L_0x004a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.view.TrafficUsageInfoFragment.e3(com.tplink.apps.feature.trafficusage.view.TrafficUsageInfoFragment, android.widget.AdapterView, android.view.View, int, long):void");
    }

    private final void f3() {
        u9.f c10 = u9.f.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        TrafficUsageDetailAdapter trafficUsageDetailAdapter = new TrafficUsageDetailAdapter();
        c10.f52039d.setAdapter(trafficUsageDetailAdapter);
        TrafficUsageBean I2 = B2().I();
        if (I2 != null) {
            if (I2.getClientTrafficUsageList().isEmpty()) {
                c10.f52047l.setVisibility(0);
                c10.f52039d.setVisibility(8);
            } else {
                c10.f52047l.setVisibility(8);
                c10.f52039d.setVisibility(0);
                trafficUsageDetailAdapter.o(x2(I2.getClientTrafficUsageList()), I2, this.f43280s);
            }
        }
        c10.f52049n.setText(B2().G());
        TextView textView = c10.f52053r;
        TrafficUsageParams trafficUsageParams = this.C;
        String str = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        String periodMode = trafficUsageParams.getPeriodMode();
        TrafficUsageParams trafficUsageParams2 = this.C;
        if (trafficUsageParams2 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams2 = null;
        }
        long startDate = trafficUsageParams2.getStartDate();
        TrafficUsageParams trafficUsageParams3 = this.C;
        if (trafficUsageParams3 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams3 = null;
        }
        textView.setText(w2(periodMode, startDate, trafficUsageParams3.getEndDate()));
        BarChart barChart = c10.f52041f;
        f0.o(barChart, "shareBinding.clientUsageBarchart");
        I2(barChart);
        TextView textView2 = c10.f52045j;
        f0.o(textView2, "shareBinding.clientUsageUploadTv");
        ImageView imageView = c10.f52044i;
        f0.o(imageView, "shareBinding.clientUsageUploadIv");
        TextView textView3 = c10.f52043h;
        f0.o(textView3, "shareBinding.clientUsageDownloadTv");
        ImageView imageView2 = c10.f52042g;
        f0.o(imageView2, "shareBinding.clientUsageDownloadIv");
        TextView textView4 = c10.f52040e;
        f0.o(textView4, "shareBinding.clientNameTv");
        TrafficUsageBean I3 = B2().I();
        Long valueOf = I3 != null ? Long.valueOf(I3.getTotalTrafficUsageDownload()) : null;
        TrafficUsageBean I4 = B2().I();
        p3(textView2, imageView, textView3, imageView2, textView4, valueOf, I4 != null ? Long.valueOf(I4.getTotalTrafficUsageUpload()) : null, true);
        BarChart barChart2 = c10.f52041f;
        f0.o(barChart2, "shareBinding.clientUsageBarchart");
        TrafficUsageBean I5 = B2().I();
        ArrayList<Long> totalTrafficUsedDownloadList = I5 != null ? I5.getTotalTrafficUsedDownloadList() : null;
        TrafficUsageBean I6 = B2().I();
        m3(barChart2, totalTrafficUsedDownloadList, I6 != null ? I6.getTotalTrafficUsedUploadList() : null);
        c10.f52046k.setImageResource(B2().A());
        c10.f52050o.setImageBitmap(f7.b.e("https://www.tp-link.com/en/deco-mesh-wifi/", getResources().getDimensionPixelSize(b.f.tpds_all_dp_58), (Bitmap) null, 0.2f));
        J0().postDelayed(new x0(this, c10), 500);
        TrafficUsageDetailViewModel B2 = B2();
        String str2 = this.f43278q;
        if (str2 == null) {
            f0.S("displayMode");
        } else {
            str = str2;
        }
        B2.m0(str, this.f43280s);
    }

    /* access modifiers changed from: private */
    public static final void g3(TrafficUsageInfoFragment trafficUsageInfoFragment, u9.f fVar) {
        f0.p(trafficUsageInfoFragment, "this$0");
        f0.p(fVar, "$shareBinding");
        TPConstraintCardView b10 = fVar.getRoot();
        f0.o(b10, "shareBinding.root");
        ConstraintLayout b11 = ((u9.e) trafficUsageInfoFragment.N0()).getRoot();
        f0.o(b11, "viewBinding.root");
        trafficUsageInfoFragment.p2(b10, b11);
        TPConstraintCardView b12 = fVar.getRoot();
        f0.o(b12, "shareBinding.root");
        Bitmap o22 = trafficUsageInfoFragment.o2(b12);
        TrafficUsageDetailViewModel B2 = trafficUsageInfoFragment.B2();
        Application application = trafficUsageInfoFragment.requireActivity().getApplication();
        f0.o(application, "requireActivity().application");
        B2.b0(application, o22);
    }

    private final void h3() {
        long j10;
        Calendar L2 = b7.b.L();
        L2.setTimeInMillis(this.B.getTimeInMillis());
        L2.set(11, 12);
        TrafficUsageParams trafficUsageParams = null;
        if (B2().W()) {
            a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            long timeInMillis = this.B.getTimeInMillis();
            TrafficUsageParams trafficUsageParams2 = this.C;
            if (trafficUsageParams2 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams2 = null;
            }
            j10 = aVar.n(timeInMillis, trafficUsageParams2.getPeriodMode());
        } else {
            a.C0365a aVar2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            long timeInMillis2 = this.B.getTimeInMillis();
            TrafficUsageParams trafficUsageParams3 = this.C;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            j10 = aVar2.m(timeInMillis2, trafficUsageParams3.getPeriodMode());
        }
        CalendarConstraints.b b10 = new CalendarConstraints.b().e(j10).b(L2.getTimeInMillis());
        TrafficUsageParams trafficUsageParams4 = this.C;
        if (trafficUsageParams4 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams4 = null;
        }
        CalendarConstraints.b d10 = b10.d(trafficUsageParams4.getStartDate());
        DateValidatorPointForward b11 = DateValidatorPointForward.b(L2.getTimeInMillis() - ((long) 604800000));
        f0.o(b11, "from(endPickerCal.timeIn… 7 * 24 * 60 * 60 * 1000)");
        DateValidatorPointBackward b12 = DateValidatorPointBackward.b(L2.getTimeInMillis());
        f0.o(b12, "before(endPickerCal.timeInMillis)");
        CalendarConstraints.b f10 = d10.f(CompositeDateValidator.d(CollectionsKt__CollectionsKt.M(b11, b12)));
        f0.o(f10, "Builder()\n            .s…          )\n            )");
        MaterialDatePicker.g<Long> i10 = MaterialDatePicker.g.d().i(0);
        TrafficUsageParams trafficUsageParams5 = this.C;
        if (trafficUsageParams5 == null) {
            f0.S("mTrafficUsageParams");
        } else {
            trafficUsageParams = trafficUsageParams5;
        }
        MaterialDatePicker<Long> a10 = i10.n(Long.valueOf(trafficUsageParams.getStartDate())).g(f10.a()).a();
        f0.o(a10, "datePicker()\n           …\n                .build()");
        a10.show(getChildFragmentManager(), L);
        a10.addOnPositiveButtonClickListener(new w0(new TrafficUsageInfoFragment$showDailyDatePicker$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void i3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void j3(Uri uri) {
        if (uri != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.putExtra("android.intent.extra.SUBJECT", "");
            intent.putExtra("android.intent.extra.TEXT", "");
            intent.setFlags(268435456);
            startActivity(Intent.createChooser(intent, (CharSequence) null));
        }
    }

    private final void k3() {
        long j10;
        long j11;
        TrafficUsageParams trafficUsageParams = this.C;
        TrafficUsageParams trafficUsageParams2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        Long endDate = trafficUsageParams.getEndDate();
        if (endDate != null) {
            j10 = endDate.longValue();
        } else {
            TrafficUsageParams trafficUsageParams3 = this.C;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            j10 = trafficUsageParams3.getStartDate();
        }
        if (B2().W()) {
            a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            long timeInMillis = this.B.getTimeInMillis();
            TrafficUsageParams trafficUsageParams4 = this.C;
            if (trafficUsageParams4 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams4 = null;
            }
            j11 = aVar.n(timeInMillis, trafficUsageParams4.getPeriodMode());
        } else {
            a.C0365a aVar2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            long timeInMillis2 = this.B.getTimeInMillis();
            TrafficUsageParams trafficUsageParams5 = this.C;
            if (trafficUsageParams5 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams5 = null;
            }
            j11 = aVar2.m(timeInMillis2, trafficUsageParams5.getPeriodMode());
        }
        CalendarConstraints.b e10 = new CalendarConstraints.b().e(com.tplink.apps.feature.trafficusage.helper.a.f43219a.h(j11));
        Calendar calendar = this.B;
        CalendarConstraints.b b10 = e10.b(b7.b.I(calendar, 7 - calendar.get(7)).getTimeInMillis());
        TrafficUsageParams trafficUsageParams6 = this.C;
        if (trafficUsageParams6 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams6 = null;
        }
        CalendarConstraints.b d10 = b10.d(trafficUsageParams6.getStartDate());
        DateValidatorPointForward b11 = DateValidatorPointForward.b(j11);
        f0.o(b11, "from(startLimitMills)");
        DateValidatorPointBackward b12 = DateValidatorPointBackward.b(this.B.getTimeInMillis());
        f0.o(b12, "before(curCalendar.timeInMillis)");
        CalendarConstraints a10 = d10.f(CompositeDateValidator.d(CollectionsKt__CollectionsKt.M(b11, b12))).a();
        f0.o(a10, "Builder()\n            .s…  )\n            ).build()");
        MaterialDatePicker.g i10 = MaterialDatePicker.g.c(new WeekDateSelector()).p(b.p.ThemeOverlay_TPDesign_Calendar_NoToggle).i(0);
        TrafficUsageParams trafficUsageParams7 = this.C;
        if (trafficUsageParams7 == null) {
            f0.S("mTrafficUsageParams");
        } else {
            trafficUsageParams2 = trafficUsageParams7;
        }
        MaterialDatePicker a11 = i10.n(new n(Long.valueOf(trafficUsageParams2.getStartDate()), Long.valueOf(j10))).g(a10).a();
        f0.o(a11, "customDatePicker(WeekDat…nts)\n            .build()");
        a11.show(getChildFragmentManager(), L);
        a11.addOnPositiveButtonClickListener(new h1(new TrafficUsageInfoFragment$showWeeklyDatePicker$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void l3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void m3(BarChart barChart, List<Long> list, List<Long> list2) {
        boolean z10;
        TrafficUsageParams trafficUsageParams;
        Float f10;
        boolean z11;
        BarEntry barEntry;
        Number number;
        Number number2;
        Number number3;
        Number number4;
        BarChart barChart2 = barChart;
        List<Long> list3 = list;
        List<Long> list4 = list2;
        ArrayList arrayList = new ArrayList();
        TrafficUsageParams trafficUsageParams2 = this.C;
        if (trafficUsageParams2 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams2 = null;
        }
        int i10 = f0.g("week", trafficUsageParams2.getPeriodMode()) ? 7 : 24;
        int i11 = 0;
        while (true) {
            z10 = true;
            if (i11 >= i10) {
                break;
            }
            String str = this.f43280s;
            int hashCode = str.hashCode();
            if (hashCode != -838595071) {
                if (hashCode != 96673) {
                    if (hashCode == 1427818632 && str.equals("download")) {
                        float f11 = ((float) i11) + 0.5f;
                        float[] fArr = new float[2];
                        if (list3 == null || (number4 = (Long) CollectionsKt___CollectionsKt.R2(list3, i11)) == null) {
                            number4 = Float.valueOf(0.0f);
                        }
                        fArr[0] = number4.floatValue();
                        fArr[1] = -1.0f;
                        barEntry = new BarEntry(f11, fArr);
                    }
                    i11++;
                } else if (!str.equals("all")) {
                    i11++;
                } else {
                    float f12 = ((float) i11) + 0.5f;
                    float[] fArr2 = new float[2];
                    if (list3 == null || (number2 = (Long) CollectionsKt___CollectionsKt.R2(list3, i11)) == null) {
                        number2 = Float.valueOf(0.0f);
                    }
                    fArr2[0] = number2.floatValue();
                    if (list4 == null || (number3 = (Long) CollectionsKt___CollectionsKt.R2(list4, i11)) == null) {
                        number3 = Float.valueOf(0.0f);
                    }
                    fArr2[1] = number3.floatValue();
                    barEntry = new BarEntry(f12, fArr2);
                }
            } else if (!str.equals("upload")) {
                i11++;
            } else {
                float f13 = ((float) i11) + 0.5f;
                float[] fArr3 = new float[2];
                fArr3[0] = -1.0f;
                if (list4 == null || (number = (Long) CollectionsKt___CollectionsKt.R2(list4, i11)) == null) {
                    number = Float.valueOf(0.0f);
                }
                fArr3[1] = number.floatValue();
                barEntry = new BarEntry(f13, fArr3);
            }
            arrayList.add(barEntry);
            i11++;
        }
        barChart2.E((com.github.mikephil.charting.highlight.d) null);
        barChart2.setMarker((com.github.mikephil.charting.components.d) null);
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                float[] K2 = ((BarEntry) it2.next()).K();
                f0.o(K2, "it.yVals");
                int length = K2.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        z11 = true;
                        continue;
                        break;
                    }
                    if (!(K2[i12] <= 0.0f)) {
                        z11 = false;
                        continue;
                        break;
                    }
                    i12++;
                }
                if (!z11) {
                    z10 = false;
                    break;
                }
            }
        }
        float f14 = 102400.0f;
        if (!z10) {
            YAxis axisLeft = barChart.getAxisLeft();
            Iterator it3 = arrayList.iterator();
            if (!it3.hasNext()) {
                f10 = null;
            } else {
                float[] K3 = ((BarEntry) it3.next()).K();
                f0.o(K3, "it.yVals");
                ArrayList arrayList2 = new ArrayList(K3.length);
                for (float f15 : K3) {
                    if (f15 < 0.0f) {
                        f15 = 0.0f;
                    }
                    arrayList2.add(Float.valueOf(f15));
                }
                float w52 = CollectionsKt___CollectionsKt.w5(arrayList2);
                while (it3.hasNext()) {
                    float[] K4 = ((BarEntry) it3.next()).K();
                    f0.o(K4, "it.yVals");
                    ArrayList arrayList3 = new ArrayList(K4.length);
                    for (float f16 : K4) {
                        if (f16 < 0.0f) {
                            f16 = 0.0f;
                        }
                        arrayList3.add(Float.valueOf(f16));
                    }
                    w52 = Math.max(w52, CollectionsKt___CollectionsKt.w5(arrayList3));
                }
                f10 = Float.valueOf(w52);
            }
            if (f10 != null) {
                f14 = f10.floatValue();
            }
            axisLeft.c0(f14);
        } else {
            barChart.getAxisLeft().c0(102400.0f);
        }
        if (barChart.getData() == null || ((com.github.mikephil.charting.data.a) barChart.getData()).m() <= 0) {
            com.github.mikephil.charting.data.b bVar = new com.github.mikephil.charting.data.b(arrayList, "total");
            bVar.b2(new String[]{"total", "client"});
            n3(bVar);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(bVar);
            com.github.mikephil.charting.data.a aVar = new com.github.mikephil.charting.data.a((List<m2.a>) arrayList4);
            aVar.L(new e());
            TrafficUsageParams trafficUsageParams3 = this.C;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams = null;
            } else {
                trafficUsageParams = trafficUsageParams3;
            }
            aVar.T(f0.g(trafficUsageParams.getPeriodMode(), "day") ? 0.8f : 0.5f);
            barChart2.setData(aVar);
        } else {
            m2.e k10 = ((com.github.mikephil.charting.data.a) barChart.getData()).k(0);
            f0.n(k10, "null cannot be cast to non-null type com.github.mikephil.charting.data.BarDataSet");
            com.github.mikephil.charting.data.b bVar2 = (com.github.mikephil.charting.data.b) k10;
            bVar2.O1(arrayList);
            n3(bVar2);
            ((com.github.mikephil.charting.data.a) barChart.getData()).E();
            barChart.O();
        }
        barChart.invalidate();
    }

    private final void n3(com.github.mikephil.charting.data.b bVar) {
        String str = this.f43280s;
        int hashCode = str.hashCode();
        if (hashCode != -838595071) {
            if (hashCode != 96673) {
                if (hashCode == 1427818632 && str.equals("download")) {
                    bVar.z1(ContextCompat.getColor(requireContext(), b.e.tpds_green));
                }
            } else if (str.equals("all")) {
                bVar.z1(ContextCompat.getColor(requireContext(), b.e.tpds_green), ContextCompat.getColor(requireContext(), b.e.tpds_orange));
            }
        } else if (str.equals("upload")) {
            bVar.z1(ContextCompat.getColor(requireContext(), b.e.tpds_orange));
        }
        bVar.a2(255);
        bVar.R1(ContextCompat.getColor(requireContext(), b.e.m3_ref_palette_black));
        bVar.a2(61);
    }

    private final Bitmap o2(View view) {
        Bitmap createBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        f0.o(createBitmap, "createBitmap(view.measur… Bitmap.Config.ARGB_8888)");
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0180  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0184  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o3() {
        /*
            r8 = this;
            t1.c r0 = r8.N0()
            u9.e r0 = (u9.e) r0
            u9.j r0 = r0.f52032u
            android.widget.ImageView r0 = r0.f52071b
            boolean r1 = r8.E2()
            if (r1 == 0) goto L_0x0013
            int r1 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_svg_nav_arrow_end_solid
            goto L_0x0015
        L_0x0013:
            int r1 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_svg_nav_arrow_end_solid_surface
        L_0x0015:
            r0.setImageResource(r1)
            t1.c r0 = r8.N0()
            u9.e r0 = (u9.e) r0
            u9.j r0 = r0.f52032u
            android.widget.ImageView r0 = r0.f52071b
            boolean r1 = r8.E2()
            r0.setEnabled(r1)
            t1.c r0 = r8.N0()
            u9.e r0 = (u9.e) r0
            u9.j r0 = r0.f52032u
            android.widget.ImageView r0 = r0.f52072c
            boolean r1 = r8.F2()
            if (r1 == 0) goto L_0x003c
            int r1 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_svg_nav_arrow_start_solid
            goto L_0x003e
        L_0x003c:
            int r1 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_svg_nav_arrow_start_solid_surface
        L_0x003e:
            r0.setImageResource(r1)
            t1.c r0 = r8.N0()
            u9.e r0 = (u9.e) r0
            u9.j r0 = r0.f52032u
            android.widget.ImageView r0 = r0.f52072c
            boolean r1 = r8.F2()
            r0.setEnabled(r1)
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r0 = r8.C
            r1 = 0
            java.lang.String r2 = "mTrafficUsageParams"
            if (r0 != 0) goto L_0x005d
            kotlin.jvm.internal.f0.S(r2)
            r0 = r1
        L_0x005d:
            java.lang.String r0 = r0.getPeriodMode()
            java.lang.String r3 = "week"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            r3 = 8
            r4 = 0
            java.lang.String r5 = "viewBinding.topBar.topBarSubtitle"
            if (r0 == 0) goto L_0x010b
            com.tplink.apps.feature.trafficusage.helper.a$a r0 = com.tplink.apps.feature.trafficusage.helper.a.f43219a
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r6 = r8.C
            if (r6 != 0) goto L_0x0078
            kotlin.jvm.internal.f0.S(r2)
            r6 = r1
        L_0x0078:
            long r6 = r6.getStartDate()
            boolean r6 = r0.w(r6)
            if (r6 == 0) goto L_0x00a6
            t1.c r3 = r8.N0()
            u9.e r3 = (u9.e) r3
            u9.j r3 = r3.f52032u
            android.widget.TextView r3 = r3.f52073d
            int r6 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_usage_this_week
        L_0x008e:
            java.lang.CharSequence r6 = r8.getText(r6)
            r3.setText(r6)
            t1.c r3 = r8.N0()
            u9.e r3 = (u9.e) r3
            u9.j r3 = r3.f52032u
            android.widget.TextView r3 = r3.f52073d
            kotlin.jvm.internal.f0.o(r3, r5)
            r3.setVisibility(r4)
            goto L_0x00d5
        L_0x00a6:
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r6 = r8.C
            if (r6 != 0) goto L_0x00ae
            kotlin.jvm.internal.f0.S(r2)
            r6 = r1
        L_0x00ae:
            long r6 = r6.getStartDate()
            boolean r6 = r0.t(r6)
            if (r6 == 0) goto L_0x00c5
            t1.c r3 = r8.N0()
            u9.e r3 = (u9.e) r3
            u9.j r3 = r3.f52032u
            android.widget.TextView r3 = r3.f52073d
            int r6 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_usage_last_week
            goto L_0x008e
        L_0x00c5:
            t1.c r4 = r8.N0()
            u9.e r4 = (u9.e) r4
            u9.j r4 = r4.f52032u
            android.widget.TextView r4 = r4.f52073d
            kotlin.jvm.internal.f0.o(r4, r5)
            r4.setVisibility(r3)
        L_0x00d5:
            t1.c r3 = r8.N0()
            u9.e r3 = (u9.e) r3
            u9.j r3 = r3.f52032u
            android.widget.TextView r3 = r3.f52074e
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r4 = r8.C
            if (r4 != 0) goto L_0x00e7
            kotlin.jvm.internal.f0.S(r2)
            r4 = r1
        L_0x00e7:
            long r4 = r4.getStartDate()
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r6 = r8.C
            if (r6 != 0) goto L_0x00f3
            kotlin.jvm.internal.f0.S(r2)
            goto L_0x00f4
        L_0x00f3:
            r1 = r6
        L_0x00f4:
            java.lang.Long r1 = r1.getEndDate()
            if (r1 == 0) goto L_0x00ff
            long r1 = r1.longValue()
            goto L_0x0105
        L_0x00ff:
            java.util.Calendar r1 = r8.B
            long r1 = r1.getTimeInMillis()
        L_0x0105:
            java.lang.String r0 = r0.c(r4, r1)
            goto L_0x018d
        L_0x010b:
            com.tplink.apps.feature.trafficusage.helper.a$a r0 = com.tplink.apps.feature.trafficusage.helper.a.f43219a
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r6 = r8.C
            if (r6 != 0) goto L_0x0115
            kotlin.jvm.internal.f0.S(r2)
            r6 = r1
        L_0x0115:
            long r6 = r6.getStartDate()
            boolean r6 = r0.v(r6)
            if (r6 == 0) goto L_0x0143
            t1.c r3 = r8.N0()
            u9.e r3 = (u9.e) r3
            u9.j r3 = r3.f52032u
            android.widget.TextView r3 = r3.f52073d
            int r6 = com.tplink.apps.design.c.k.common_today
        L_0x012b:
            java.lang.CharSequence r6 = r8.getText(r6)
            r3.setText(r6)
            t1.c r3 = r8.N0()
            u9.e r3 = (u9.e) r3
            u9.j r3 = r3.f52032u
            android.widget.TextView r3 = r3.f52073d
            kotlin.jvm.internal.f0.o(r3, r5)
            r3.setVisibility(r4)
            goto L_0x0172
        L_0x0143:
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r6 = r8.C
            if (r6 != 0) goto L_0x014b
            kotlin.jvm.internal.f0.S(r2)
            r6 = r1
        L_0x014b:
            long r6 = r6.getStartDate()
            boolean r6 = r0.s(r6)
            if (r6 == 0) goto L_0x0162
            t1.c r3 = r8.N0()
            u9.e r3 = (u9.e) r3
            u9.j r3 = r3.f52032u
            android.widget.TextView r3 = r3.f52073d
            int r6 = com.tplink.apps.design.c.k.common_yesterday
            goto L_0x012b
        L_0x0162:
            t1.c r4 = r8.N0()
            u9.e r4 = (u9.e) r4
            u9.j r4 = r4.f52032u
            android.widget.TextView r4 = r4.f52073d
            kotlin.jvm.internal.f0.o(r4, r5)
            r4.setVisibility(r3)
        L_0x0172:
            t1.c r3 = r8.N0()
            u9.e r3 = (u9.e) r3
            u9.j r3 = r3.f52032u
            android.widget.TextView r3 = r3.f52074e
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r4 = r8.C
            if (r4 != 0) goto L_0x0184
            kotlin.jvm.internal.f0.S(r2)
            goto L_0x0185
        L_0x0184:
            r1 = r4
        L_0x0185:
            long r1 = r1.getStartDate()
            java.lang.String r0 = r0.b(r1)
        L_0x018d:
            r3.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.view.TrafficUsageInfoFragment.o3():void");
    }

    private final void p2(View view, View view2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void p3(android.widget.TextView r6, android.widget.ImageView r7, android.widget.TextView r8, android.widget.ImageView r9, android.widget.TextView r10, java.lang.Long r11, java.lang.Long r12, boolean r13) {
        /*
            r5 = this;
            java.lang.String r0 = r5.f43280s
            int r1 = r0.hashCode()
            r2 = -838595071(0xffffffffce040e01, float:-5.5387757E8)
            r3 = 8
            r4 = 0
            if (r1 == r2) goto L_0x0053
            r2 = 96673(0x179a1, float:1.35468E-40)
            if (r1 == r2) goto L_0x0036
            r2 = 1427818632(0x551ac888, float:1.06366291E13)
            if (r1 == r2) goto L_0x0019
            goto L_0x0076
        L_0x0019:
            java.lang.String r1 = "download"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0022
            goto L_0x0076
        L_0x0022:
            r6.setVisibility(r3)
            r7.setVisibility(r3)
            r8.setVisibility(r4)
            r9.setVisibility(r4)
            if (r13 == 0) goto L_0x0033
            int r7 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_total_download_usage
            goto L_0x006f
        L_0x0033:
            int r7 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_total_download
            goto L_0x006f
        L_0x0036:
            java.lang.String r1 = "all"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003f
            goto L_0x0076
        L_0x003f:
            r6.setVisibility(r4)
            r7.setVisibility(r4)
            r8.setVisibility(r4)
            r9.setVisibility(r4)
            if (r13 == 0) goto L_0x0050
            int r7 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_total_usage
            goto L_0x006f
        L_0x0050:
            int r7 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_usage_total
            goto L_0x006f
        L_0x0053:
            java.lang.String r1 = "upload"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x005c
            goto L_0x0076
        L_0x005c:
            r6.setVisibility(r4)
            r7.setVisibility(r4)
            r8.setVisibility(r3)
            r9.setVisibility(r3)
            if (r13 == 0) goto L_0x006d
            int r7 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_total_upload_usage
            goto L_0x006f
        L_0x006d:
            int r7 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_total_upload
        L_0x006f:
            java.lang.String r7 = r5.getString(r7)
            r10.setText(r7)
        L_0x0076:
            com.tplink.apps.feature.trafficusage.helper.a$a r7 = com.tplink.apps.feature.trafficusage.helper.a.f43219a
            android.content.Context r9 = r5.requireContext()
            java.lang.String r10 = "requireContext()"
            kotlin.jvm.internal.f0.o(r9, r10)
            r0 = 0
            if (r11 == 0) goto L_0x008a
            long r2 = r11.longValue()
            goto L_0x008b
        L_0x008a:
            r2 = r0
        L_0x008b:
            android.text.SpannableString r9 = r7.d(r9, r2)
            r8.setText(r9)
            android.content.Context r8 = r5.requireContext()
            kotlin.jvm.internal.f0.o(r8, r10)
            if (r12 == 0) goto L_0x009f
            long r0 = r12.longValue()
        L_0x009f:
            android.text.SpannableString r7 = r7.d(r8, r0)
            r6.setText(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.view.TrafficUsageInfoFragment.p3(android.widget.TextView, android.widget.ImageView, android.widget.TextView, android.widget.ImageView, android.widget.TextView, java.lang.Long, java.lang.Long, boolean):void");
    }

    private final void q2() {
        B2().F().j(getViewLifecycleOwner(), new i1(new TrafficUsageInfoFragment$doSubscribeViewModel$1(this)));
        B2().R().j(getViewLifecycleOwner(), new j1(new TrafficUsageInfoFragment$doSubscribeViewModel$2(this)));
        B2().B().j(getViewLifecycleOwner(), new p0(new TrafficUsageInfoFragment$doSubscribeViewModel$3(this)));
        B2().Q().j(getViewLifecycleOwner(), new q0(new TrafficUsageInfoFragment$doSubscribeViewModel$4(this)));
        B2().D().j(getViewLifecycleOwner(), new r0(new TrafficUsageInfoFragment$doSubscribeViewModel$5(this)));
    }

    /* access modifiers changed from: private */
    public final void q3(TrafficUsageClientBean trafficUsageClientBean) {
        long j10;
        List list;
        List list2;
        float f10;
        boolean z10;
        Number number;
        Number number2;
        T clientName;
        TrafficUsageParams trafficUsageParams = null;
        String clientMac = trafficUsageClientBean != null ? trafficUsageClientBean.getClientMac() : null;
        TrafficUsageClientBean trafficUsageClientBean2 = this.E;
        if (f0.g(clientMac, trafficUsageClientBean2 != null ? trafficUsageClientBean2.getClientMac() : null)) {
            trafficUsageClientBean = null;
        }
        this.E = trafficUsageClientBean;
        ((u9.e) N0()).f52017f.E((com.github.mikephil.charting.highlight.d) null);
        ((u9.e) N0()).f52017f.setMarker((com.github.mikephil.charting.components.d) null);
        ((u9.e) N0()).f52020i.setVisibility(0);
        ((u9.e) N0()).f52021j.setVisibility(0);
        ((u9.e) N0()).f52019h.setVisibility(0);
        ((u9.e) N0()).f52018g.setVisibility(0);
        z2().o(this.E);
        ((u9.e) N0()).f52014c.setVisibility(this.E == null ? 8 : 0);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TrafficUsageClientBean trafficUsageClientBean3 = this.E;
        boolean z11 = true;
        if (!(trafficUsageClientBean3 == null || (clientName = trafficUsageClientBean3.getClientName()) == null)) {
            if (clientName.length() == 0) {
                clientName = getString(c.k.unknown_client_name);
                f0.o(clientName, "getString(com.tplink.app…ring.unknown_client_name)");
            }
            objectRef.element = clientName;
        }
        TextView textView = ((u9.e) N0()).f52016e;
        String str = (String) objectRef.element;
        if (str == null) {
            str = getString(c.f.mp_gc_traffic_usage_total);
        }
        textView.setText(str);
        TrafficUsageClientBean trafficUsageClientBean4 = this.E;
        long j11 = 0;
        if (trafficUsageClientBean4 != null) {
            j10 = trafficUsageClientBean4.getClientTrafficUsageDownload();
        } else {
            TrafficUsageBean I2 = B2().I();
            j10 = I2 != null ? I2.getTotalTrafficUsageDownload() : 0;
        }
        TrafficUsageClientBean trafficUsageClientBean5 = this.E;
        if (trafficUsageClientBean5 != null) {
            j11 = trafficUsageClientBean5.getClientTrafficUsageUpload();
        } else {
            TrafficUsageBean I3 = B2().I();
            if (I3 != null) {
                j11 = I3.getTotalTrafficUsageUpload();
            }
        }
        TextView textView2 = ((u9.e) N0()).f52019h;
        a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        textView2.setText(aVar.d(requireContext, j10));
        TextView textView3 = ((u9.e) N0()).f52021j;
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        textView3.setText(aVar.d(requireContext2, j11));
        ArrayList arrayList = new ArrayList();
        TrafficUsageClientBean trafficUsageClientBean6 = this.E;
        if (trafficUsageClientBean6 == null || (list = trafficUsageClientBean6.getTrafficUsedDownloadList()) == null) {
            TrafficUsageBean I4 = B2().I();
            list = I4 != null ? I4.getTotalTrafficUsedDownloadList() : null;
        }
        TrafficUsageClientBean trafficUsageClientBean7 = this.E;
        if (trafficUsageClientBean7 == null || (list2 = trafficUsageClientBean7.getTrafficUsedUploadList()) == null) {
            TrafficUsageBean I5 = B2().I();
            list2 = I5 != null ? I5.getTotalTrafficUsedUploadList() : null;
        }
        TrafficUsageParams trafficUsageParams2 = this.C;
        if (trafficUsageParams2 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams2 = null;
        }
        int i10 = f0.g("week", trafficUsageParams2.getPeriodMode()) ? 7 : 24;
        int i11 = 0;
        while (true) {
            f10 = 0.5f;
            if (i11 >= i10) {
                break;
            }
            float f11 = ((float) i11) + 0.5f;
            float[] fArr = new float[2];
            if (list == null || (number = (Long) CollectionsKt___CollectionsKt.R2(list, i11)) == null) {
                number = Float.valueOf(0.0f);
            }
            fArr[0] = number.floatValue();
            if (list2 == null || (number2 = (Long) CollectionsKt___CollectionsKt.R2(list2, i11)) == null) {
                number2 = Float.valueOf(0.0f);
            }
            fArr[1] = number2.floatValue();
            arrayList.add(new BarEntry(f11, fArr));
            i11++;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                float[] K2 = ((BarEntry) it2.next()).K();
                f0.o(K2, "it.yVals");
                int length = K2.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        z10 = true;
                        continue;
                        break;
                    }
                    if (!(K2[i12] <= 0.0f)) {
                        z10 = false;
                        continue;
                        break;
                    }
                    i12++;
                }
                if (!z10) {
                    z11 = false;
                    break;
                }
            }
        }
        YAxis axisLeft = ((u9.e) N0()).f52017f.getAxisLeft();
        if (!z11) {
            axisLeft.W();
        } else {
            axisLeft.c0(102400.0f);
        }
        if (((u9.e) N0()).f52017f.getData() == null || ((com.github.mikephil.charting.data.a) ((u9.e) N0()).f52017f.getData()).m() <= 0) {
            com.github.mikephil.charting.data.b bVar = new com.github.mikephil.charting.data.b(arrayList, "total");
            bVar.a2(0);
            n3(bVar);
            bVar.b2(new String[]{"total", "client"});
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bVar);
            com.github.mikephil.charting.data.a aVar2 = new com.github.mikephil.charting.data.a((List<m2.a>) arrayList2);
            aVar2.L(new f());
            TrafficUsageParams trafficUsageParams3 = this.C;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams = trafficUsageParams3;
            }
            if (f0.g(trafficUsageParams.getPeriodMode(), "day")) {
                f10 = 0.8f;
            }
            aVar2.T(f10);
            ((u9.e) N0()).f52017f.setData(aVar2);
        } else {
            m2.e k10 = ((com.github.mikephil.charting.data.a) ((u9.e) N0()).f52017f.getData()).k(0);
            f0.n(k10, "null cannot be cast to non-null type com.github.mikephil.charting.data.BarDataSet");
            ((com.github.mikephil.charting.data.b) k10).O1(arrayList);
            ((com.github.mikephil.charting.data.a) ((u9.e) N0()).f52017f.getData()).E();
            ((u9.e) N0()).f52017f.O();
        }
        ((u9.e) N0()).f52017f.invalidate();
    }

    /* access modifiers changed from: private */
    public static final void r2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void r3(String str) {
        MenuItem menuItem = this.f43281t;
        if (menuItem != null) {
            menuItem.setVisible(this.f43284w);
        }
        MenuItem menuItem2 = this.f43282u;
        if (menuItem2 != null) {
            menuItem2.setVisible(this.f43284w);
        }
        MenuItem menuItem3 = this.f43283v;
        if (menuItem3 != null) {
            menuItem3.setVisible(!this.f43284w);
        }
        this.f43280s = str;
        TextView textView = ((u9.e) N0()).f52021j;
        f0.o(textView, "viewBinding.clientUsageUploadTv");
        ImageView imageView = ((u9.e) N0()).f52020i;
        f0.o(imageView, "viewBinding.clientUsageUploadIv");
        TextView textView2 = ((u9.e) N0()).f52019h;
        f0.o(textView2, "viewBinding.clientUsageDownloadTv");
        ImageView imageView2 = ((u9.e) N0()).f52018g;
        f0.o(imageView2, "viewBinding.clientUsageDownloadIv");
        TextView textView3 = ((u9.e) N0()).f52016e;
        f0.o(textView3, "viewBinding.clientNameTv");
        TrafficUsageBean I2 = B2().I();
        ArrayList<Long> arrayList = null;
        Long valueOf = I2 != null ? Long.valueOf(I2.getTotalTrafficUsageDownload()) : null;
        TrafficUsageBean I3 = B2().I();
        p3(textView, imageView, textView2, imageView2, textView3, valueOf, I3 != null ? Long.valueOf(I3.getTotalTrafficUsageUpload()) : null, false);
        BarChart barChart = ((u9.e) N0()).f52017f;
        f0.o(barChart, "viewBinding.clientUsageBarchart");
        TrafficUsageBean I4 = B2().I();
        ArrayList<Long> totalTrafficUsedDownloadList = I4 != null ? I4.getTotalTrafficUsedDownloadList() : null;
        TrafficUsageBean I5 = B2().I();
        if (I5 != null) {
            arrayList = I5.getTotalTrafficUsedUploadList();
        }
        m3(barChart, totalTrafficUsedDownloadList, arrayList);
    }

    /* access modifiers changed from: private */
    public static final void s2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String w2(String str, long j10, Long l10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("MMM dd", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        if (!f0.g(str, "day") && f0.g(str, "week")) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(simpleDateFormat2.format(Long.valueOf(j10)));
            sb2.append(" - ");
            sb2.append(simpleDateFormat.format(Long.valueOf(l10 != null ? l10.longValue() : j10 + 604800000)));
            return sb2.toString();
        }
        String format = simpleDateFormat.format(Long.valueOf(j10));
        f0.o(format, "format1.format(startDate)");
        return format;
    }

    /* access modifiers changed from: private */
    public final List<TrafficUsageClientBean> x2(List<TrafficUsageClientBean> list) {
        ArrayList arrayList = new ArrayList();
        for (TrafficUsageClientBean copy$default : list) {
            arrayList.add(TrafficUsageClientBean.copy$default(copy$default, (String) null, (String) null, (String) null, 0, 0, (List) null, (List) null, this.f43280s, 127, (Object) null));
        }
        return arrayList;
    }

    private static /* synthetic */ void y2() {
    }

    /* access modifiers changed from: private */
    public final TrafficUsageAdapter z2() {
        return (TrafficUsageAdapter) this.f43276o.getValue();
    }

    public final void J2() {
        this.B.set(11, 12);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(I, "");
            f0.o(string, "it.getString(DISPLAY_MODE, \"\")");
            this.f43278q = string;
            this.f43279r = arguments.getString(J);
        }
        String str = this.f43278q;
        String str2 = null;
        if (str == null) {
            f0.S("displayMode");
            str = null;
        }
        String str3 = this.f43278q;
        if (str3 == null) {
            f0.S("displayMode");
            str3 = null;
        }
        long h10 = f0.g(str3, "week") ? com.tplink.apps.feature.trafficusage.helper.a.f43219a.h(this.B.getTimeInMillis()) : this.B.getTimeInMillis();
        String str4 = this.f43278q;
        if (str4 == null) {
            f0.S("displayMode");
        } else {
            str2 = str4;
        }
        this.C = new TrafficUsageParams(str, h10, Long.valueOf(f0.g(str2, "week") ? com.tplink.apps.feature.trafficusage.helper.a.f43219a.f(this.B.getTimeInMillis()) : this.B.getTimeInMillis()));
        B2().X();
        if (B2().T()) {
            B2().C();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        J2();
        this.f43285x = B2().W();
        this.f43284w = B2().T();
        S2();
        q2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: n2 */
    public u9.e q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        u9.e c10 = u9.e.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (this.f43285x) {
            menu.clear();
            menuInflater.inflate(c.e.mp_gc_menu_traffic_usage, menu);
            this.f43281t = menu.findItem(c.C0364c.mp_menu_traffic_usage_share);
            this.f43282u = menu.findItem(c.C0364c.mp_menu_traffic_usage_settings);
            this.f43283v = menu.findItem(c.C0364c.mp_menu_traffic_usage_share_only);
            boolean z10 = this.f43284w;
            MenuItem menuItem = this.f43281t;
            if (menuItem != null) {
                menuItem.setVisible(z10);
            }
            MenuItem menuItem2 = this.f43282u;
            if (menuItem2 != null) {
                menuItem2.setVisible(z10);
            }
            MenuItem menuItem3 = this.f43283v;
            if (menuItem3 != null) {
                menuItem3.setVisible(!z10);
            }
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        setHasOptionsMenu(true);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.C0364c.mp_menu_traffic_usage_share || menuItem.getItemId() == c.C0364c.mp_menu_traffic_usage_share_only) {
            f3();
        } else if (menuItem.getItemId() == c.C0364c.mp_menu_traffic_usage_settings) {
            O0(TrafficUsageSettingsActivity.class);
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
