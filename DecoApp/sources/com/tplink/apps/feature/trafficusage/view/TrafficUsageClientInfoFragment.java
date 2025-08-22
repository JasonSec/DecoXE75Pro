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
import androidx.appcompat.widget.ListPopupWindow;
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
import com.github.mikephil.charting.formatter.l;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.CompositeDateValidator;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.tplink.apps.data.trafficusage.model.DetailTrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.design.widget.WeekDateSelector;
import com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter;
import com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.apps.feature.trafficusage.helper.a;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel;
import com.tplink.apps.feature.trafficusage.widget.TpBarChartTrafficUsageMarkerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0001B\b¢\u0006\u0005\b\u0001\u0010iJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J9\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002JS\u0010#\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010!\u001a\u0004\u0018\u00010\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$J0\u0010*\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010'2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010'H\u0002J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+H\u0002J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0015H\u0002J\b\u00100\u001a\u00020\u0003H\u0002J\b\u00101\u001a\u00020\u0003H\u0002J\u0018\u00105\u001a\u00020\u00032\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0002J\u0012\u00108\u001a\u00020\u00032\b\u00107\u001a\u0004\u0018\u000106H\u0002J\u0010\u0010:\u001a\u0002092\u0006\u00103\u001a\u000202H\u0002J)\u0010>\u001a\u00020\n2\u0006\u0010;\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u00132\b\u0010=\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b>\u0010?J\b\u0010@\u001a\u00020\u0003H\u0002J\b\u0010A\u001a\u00020\u0003H\u0002J\b\u0010B\u001a\u00020\u0003H\u0002J\b\u0010C\u001a\u00020\u0003H\u0002J\u0010\u0010E\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\u0015H\u0002J\u0010\u0010F\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\u0015H\u0002J\b\u0010G\u001a\u00020\u0003H\u0002J\b\u0010H\u001a\u00020\u0015H\u0002J\b\u0010I\u001a\u00020\u0015H\u0002J\b\u0010J\u001a\u00020\u0003H\u0002J\b\u0010K\u001a\u00020\u0003H\u0002J\u0018\u0010L\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010M\u001a\u00020\u0003H\u0002J\u0010\u0010N\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%H\u0002J\u001c\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00190'2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00190'H\u0002J&\u0010W\u001a\u0004\u0018\u0001022\u0006\u0010R\u001a\u00020Q2\b\u0010T\u001a\u0004\u0018\u00010S2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016J\u0012\u0010X\u001a\u00020\u00032\b\u0010V\u001a\u0004\u0018\u00010UH\u0014J\u0006\u0010Y\u001a\u00020\u0003J$\u0010Z\u001a\u00020\u00022\u0006\u0010R\u001a\u00020Q2\b\u0010T\u001a\u0004\u0018\u00010S2\b\u0010V\u001a\u0004\u0018\u00010UH\u0014J\u0018\u0010^\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020[2\u0006\u0010R\u001a\u00020]H\u0016J\u0010\u0010a\u001a\u00020\u00152\u0006\u0010`\u001a\u00020_H\u0016R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001c\u0010j\u001a\u00020\n8\u0002@\u0002X.¢\u0006\f\n\u0004\bf\u0010g\u0012\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010gR\u0016\u0010o\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u001b\u0010w\u001a\u00020r8BX\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u001e\u0010|\u001a\n y*\u0004\u0018\u00010x0x8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0017\u0010\u0001\u001a\u00020}8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b~\u0010R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002XD¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u0018\u0010\u0001\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u0018\u0010\u0001\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lu9/c;", "Lkotlin/d1;", "v3", "T2", "g3", "X2", "R2", "z2", "", "countType", "Q2", "P2", "y3", "Q3", "Landroid/widget/TextView;", "usageTv", "nameTv", "", "totalUsage", "", "isSharing", "P3", "(Landroid/widget/TextView;Landroid/widget/TextView;Ljava/lang/Long;Ljava/lang/String;Z)V", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageAppCategoryBean;", "appCategoryBean", "M3", "uploadTv", "Landroid/widget/ImageView;", "uploadIv", "downloadTv", "downloadIv", "totalDownload", "totalUpload", "L3", "(Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/TextView;Ljava/lang/Long;Ljava/lang/Long;Z)V", "Lcom/tplink/apps/design/chart/BarChart;", "barChart", "", "downloadList", "uploadList", "K3", "Lcom/github/mikephil/charting/data/b;", "barDataSet", "N3", "commonRefresh", "J3", "C3", "A3", "Landroid/view/View;", "view", "parentView", "y2", "Landroid/net/Uri;", "uri", "G3", "Landroid/graphics/Bitmap;", "x2", "period", "startDate", "endDate", "G2", "(Ljava/lang/String;JLjava/lang/Long;)Ljava/lang/String;", "m3", "a3", "E3", "H3", "isClickArrow", "x3", "w3", "O3", "O2", "N2", "M2", "I2", "S2", "J2", "Z2", "list", "H2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "l1", "W2", "w2", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAppCategoryAdapter;", "o", "Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAppCategoryAdapter;", "mAppAdapter", "p", "Ljava/lang/String;", "getDisplayMode$annotations", "()V", "displayMode", "q", "mCountType", "r", "Z", "mStatisticsDetailInfoSupport", "s", "mStatisticsDetailInfoEnable", "Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageClientViewModel;", "t", "Lkotlin/p;", "L2", "()Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageClientViewModel;", "mViewModel", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "u", "Ljava/util/Calendar;", "curCalendar", "Lcom/tplink/apps/feature/trafficusage/bean/TrafficUsageParams;", "v", "Lcom/tplink/apps/feature/trafficusage/bean/TrafficUsageParams;", "mTrafficUsageParams", "", "w", "F", "lastTopbarTouchX", "x", "minMoveDistance", "y", "filterByApp", "z", "initialDone", "A", "loadingDone", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "B", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "mClient", "<init>", "C", "a", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class TrafficUsageClientInfoFragment extends Hilt_TrafficUsageClientInfoFragment<u9.c> {
    @NotNull
    public static final a C = new a((u) null);
    @NotNull
    private static final String D = "TrafficUsageParams";
    @NotNull
    private static final String E = "TrafficUsageClient";
    private static final float F = 16.0f;
    @NotNull
    private static final String G = "MaterialDatePicker";
    private static sb.c H;
    /* access modifiers changed from: private */
    public boolean A;
    /* access modifiers changed from: private */
    @Nullable
    public TrafficUsageClientBean B;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public TrafficUsageAppCategoryAdapter f43252o = new TrafficUsageAppCategoryAdapter();
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public String f43253p;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public String f43254q = "all";

    /* renamed from: r  reason: collision with root package name */
    private boolean f43255r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f43256s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final p f43257t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public Calendar f43258u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public TrafficUsageParams f43259v;

    /* renamed from: w  reason: collision with root package name */
    private float f43260w;

    /* renamed from: x  reason: collision with root package name */
    private final float f43261x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public boolean f43262y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public boolean f43263z;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment$a;", "", "Lcom/tplink/apps/feature/trafficusage/bean/TrafficUsageParams;", "params", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "client", "Lcom/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment;", "a", "", "DEFAULT_BARCHART_LEFT_OFFSET", "F", "", "MATERIAL_DATE_PICKER_TAG", "Ljava/lang/String;", "TRAFFIC_USAGE_CLIENT", "TRAFFIC_USAGE_PARAMS", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final TrafficUsageClientInfoFragment a(@Nullable TrafficUsageParams trafficUsageParams, @Nullable TrafficUsageClientBean trafficUsageClientBean) {
            TrafficUsageClientInfoFragment trafficUsageClientInfoFragment = new TrafficUsageClientInfoFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(TrafficUsageClientInfoFragment.D, trafficUsageParams);
            bundle.putSerializable(TrafficUsageClientInfoFragment.E, trafficUsageClientBean);
            trafficUsageClientInfoFragment.setArguments(bundle);
            return trafficUsageClientInfoFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment$b", "Lcom/github/mikephil/charting/listener/c;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/d;", "h", "Lkotlin/d1;", "a", "b", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements com.github.mikephil.charting.listener.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrafficUsageClientInfoFragment f43264a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BarChart f43265b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f43266c;

        b(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, BarChart barChart, String str) {
            this.f43264a = trafficUsageClientInfoFragment;
            this.f43265b = barChart;
            this.f43266c = str;
        }

        public void a(@NotNull Entry entry, @NotNull com.github.mikephil.charting.highlight.d dVar) {
            ImageView imageView;
            f0.p(entry, "e");
            f0.p(dVar, "h");
            TrafficUsageParams h22 = this.f43264a.f43259v;
            TrafficUsageParams trafficUsageParams = null;
            if (h22 == null) {
                f0.S("mTrafficUsageParams");
                h22 = null;
            }
            long startDate = h22.getStartDate();
            Context context = this.f43264a.getContext();
            TrafficUsageParams h23 = this.f43264a.f43259v;
            if (h23 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams = h23;
            }
            TpBarChartTrafficUsageMarkerView tpBarChartTrafficUsageMarkerView = new TpBarChartTrafficUsageMarkerView(context, trafficUsageParams.getPeriodMode(), startDate);
            tpBarChartTrafficUsageMarkerView.setChartView(this.f43265b);
            this.f43265b.setMarker(tpBarChartTrafficUsageMarkerView);
            if (f0.g(this.f43266c, "download")) {
                TrafficUsageClientInfoFragment.k2(this.f43264a).f51979m.setVisibility(4);
                imageView = TrafficUsageClientInfoFragment.k2(this.f43264a).f51978l;
            } else if (f0.g(this.f43266c, "upload")) {
                TrafficUsageClientInfoFragment.k2(this.f43264a).f51983q.setVisibility(4);
                imageView = TrafficUsageClientInfoFragment.k2(this.f43264a).f51982p;
            } else {
                return;
            }
            imageView.setVisibility(4);
        }

        public void b() {
            this.f43264a.Q2(this.f43266c);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment$c", "Lcom/github/mikephil/charting/formatter/h;", "", "value", "", "h", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.github.mikephil.charting.formatter.h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TrafficUsageClientInfoFragment f43267c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ BarChart f43268d;

        c(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, BarChart barChart) {
            this.f43267c = trafficUsageClientInfoFragment;
            this.f43268d = barChart;
        }

        @NotNull
        public String h(float f10) {
            String string;
            String str;
            if (f10 == 0.0f) {
                string = this.f43267c.getString(FlowUnitUtils.f((double) (this.f43268d.getAxisLeft().G / ((float) 2))), "0");
                str = "getString(\n             …\"0\"\n                    )";
            } else {
                double d10 = (double) f10;
                string = this.f43267c.getString(FlowUnitUtils.f(d10), FlowUnitUtils.k(d10));
                str = "getString(\n             …uble())\n                )";
            }
            f0.o(string, str);
            return string;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment$d", "Lcom/github/mikephil/charting/formatter/h;", "", "value", "", "h", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends com.github.mikephil.charting.formatter.h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TrafficUsageClientInfoFragment f43269c;

        d(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
            this.f43269c = trafficUsageClientInfoFragment;
        }

        @NotNull
        public String h(float f10) {
            String y10;
            String str;
            TrafficUsageParams h22 = this.f43269c.f43259v;
            if (h22 == null) {
                f0.S("mTrafficUsageParams");
                h22 = null;
            }
            if (f0.g("week", h22.getPeriodMode())) {
                y10 = this.f43269c.getString(com.tplink.apps.feature.trafficusage.helper.a.f43219a.q((int) f10));
                str = "{\n                    ge…Int()))\n                }";
            } else {
                y10 = !((f10 > 24.0f ? 1 : (f10 == 24.0f ? 0 : -1)) == 0) ? b7.b.y((int) (f10 * ((float) 60))) : "";
                str = "{\n                    //…else \"\"\n                }";
            }
            f0.o(y10, str);
            return y10;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment$e", "Lcom/github/mikephil/charting/listener/c;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/d;", "h", "Lkotlin/d1;", "a", "b", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements com.github.mikephil.charting.listener.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrafficUsageClientInfoFragment f43271a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BarChart f43272b;

        e(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, BarChart barChart) {
            this.f43271a = trafficUsageClientInfoFragment;
            this.f43272b = barChart;
        }

        public void a(@NotNull Entry entry, @NotNull com.github.mikephil.charting.highlight.d dVar) {
            f0.p(entry, "e");
            f0.p(dVar, "h");
            TrafficUsageParams h22 = this.f43271a.f43259v;
            TrafficUsageParams trafficUsageParams = null;
            if (h22 == null) {
                f0.S("mTrafficUsageParams");
                h22 = null;
            }
            long startDate = h22.getStartDate();
            Context context = this.f43271a.getContext();
            TrafficUsageParams h23 = this.f43271a.f43259v;
            if (h23 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams = h23;
            }
            TpBarChartTrafficUsageMarkerView tpBarChartTrafficUsageMarkerView = new TpBarChartTrafficUsageMarkerView(context, trafficUsageParams.getPeriodMode(), startDate);
            tpBarChartTrafficUsageMarkerView.setChartView(this.f43272b);
            this.f43272b.setMarker(tpBarChartTrafficUsageMarkerView);
            this.f43272b.E(dVar);
            TrafficUsageClientInfoFragment.k2(this.f43271a).f51980n.setVisibility(4);
            TrafficUsageClientInfoFragment.k2(this.f43271a).f51981o.setVisibility(4);
            TrafficUsageClientInfoFragment.k2(this.f43271a).f51976j.setVisibility(4);
            TrafficUsageClientInfoFragment.k2(this.f43271a).f51977k.setVisibility(4);
        }

        public void b() {
            this.f43271a.P2();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment$f", "Lcom/github/mikephil/charting/formatter/h;", "", "value", "", "h", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class f extends com.github.mikephil.charting.formatter.h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TrafficUsageClientInfoFragment f43273c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ BarChart f43274d;

        f(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, BarChart barChart) {
            this.f43273c = trafficUsageClientInfoFragment;
            this.f43274d = barChart;
        }

        @NotNull
        public String h(float f10) {
            String string;
            String str;
            if (f10 == 0.0f) {
                string = this.f43273c.getString(FlowUnitUtils.f((double) (this.f43274d.getAxisLeft().G / ((float) 2))), "0");
                str = "getString(\n             …\"0\"\n                    )";
            } else {
                double d10 = (double) f10;
                string = this.f43273c.getString(FlowUnitUtils.f(d10), FlowUnitUtils.k(d10));
                str = "getString(\n             …uble())\n                )";
            }
            f0.o(string, str);
            return string;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment$g", "Lcom/github/mikephil/charting/formatter/h;", "", "value", "", "h", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class g extends com.github.mikephil.charting.formatter.h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TrafficUsageClientInfoFragment f43275c;

        g(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
            this.f43275c = trafficUsageClientInfoFragment;
        }

        @NotNull
        public String h(float f10) {
            String y10;
            String str;
            TrafficUsageParams h22 = this.f43275c.f43259v;
            if (h22 == null) {
                f0.S("mTrafficUsageParams");
                h22 = null;
            }
            if (f0.g("week", h22.getPeriodMode())) {
                y10 = this.f43275c.getString(com.tplink.apps.feature.trafficusage.helper.a.f43219a.q((int) f10));
                str = "{\n                    ge…Int()))\n                }";
            } else {
                y10 = !((f10 > 24.0f ? 1 : (f10 == 24.0f ? 0 : -1)) == 0) ? b7.b.y((int) (f10 * ((float) 60))) : "";
                str = "{\n                    //…else \"\"\n                }";
            }
            f0.o(y10, str);
            return y10;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment$h", "Lcom/github/mikephil/charting/formatter/l;", "", "value", "", "h", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class h extends l {
        h() {
        }

        @NotNull
        public String h(float f10) {
            return "";
        }
    }

    public TrafficUsageClientInfoFragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new TrafficUsageClientInfoFragment$special$$inlined$viewModels$default$2(new TrafficUsageClientInfoFragment$special$$inlined$viewModels$default$1(this)));
        this.f43257t = FragmentViewModelLazyKt.h(this, n0.d(TrafficUsageClientViewModel.class), new TrafficUsageClientInfoFragment$special$$inlined$viewModels$default$3(c10), new TrafficUsageClientInfoFragment$special$$inlined$viewModels$default$4((gm.a) null, c10), new TrafficUsageClientInfoFragment$special$$inlined$viewModels$default$5(this, c10));
        this.f43258u = b7.b.L();
        this.f43261x = 100.0f;
        this.f43262y = true;
    }

    /* access modifiers changed from: private */
    public static final void A2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void A3() {
        String str;
        String str2;
        String str3;
        u9.f c10 = u9.f.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        c10.f52039d.setAdapter(this.f43252o);
        if (this.f43252o.e().isEmpty()) {
            c10.f52047l.setVisibility(0);
            c10.f52039d.setVisibility(8);
        } else {
            c10.f52047l.setVisibility(8);
            c10.f52039d.setVisibility(0);
        }
        TextView textView = c10.f52049n;
        TrafficUsageClientBean trafficUsageClientBean = this.B;
        if (trafficUsageClientBean == null || (str = trafficUsageClientBean.getClientName()) == null) {
            str = getString(c.k.unknown_client_name);
        }
        textView.setText(str);
        TextView textView2 = c10.f52053r;
        TrafficUsageParams trafficUsageParams = this.f43259v;
        String str4 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        String periodMode = trafficUsageParams.getPeriodMode();
        TrafficUsageParams trafficUsageParams2 = this.f43259v;
        if (trafficUsageParams2 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams2 = null;
        }
        long startDate = trafficUsageParams2.getStartDate();
        TrafficUsageParams trafficUsageParams3 = this.f43259v;
        if (trafficUsageParams3 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams3 = null;
        }
        textView2.setText(G2(periodMode, startDate, trafficUsageParams3.getEndDate()));
        BarChart barChart = c10.f52041f;
        f0.o(barChart, "shareBinding.clientUsageBarchart");
        Z2(barChart);
        if (this.f43252o.m() == null) {
            TextView textView3 = c10.f52045j;
            f0.o(textView3, "shareBinding.clientUsageUploadTv");
            ImageView imageView = c10.f52044i;
            f0.o(imageView, "shareBinding.clientUsageUploadIv");
            TextView textView4 = c10.f52043h;
            f0.o(textView4, "shareBinding.clientUsageDownloadTv");
            ImageView imageView2 = c10.f52042g;
            f0.o(imageView2, "shareBinding.clientUsageDownloadIv");
            TextView textView5 = c10.f52040e;
            f0.o(textView5, "shareBinding.clientNameTv");
            DetailTrafficUsageBean e02 = L2().e0();
            Long valueOf = e02 != null ? Long.valueOf(e02.getTotalTrafficUsageDownload()) : null;
            DetailTrafficUsageBean e03 = L2().e0();
            L3(textView3, imageView, textView4, imageView2, textView5, valueOf, e03 != null ? Long.valueOf(e03.getTotalTrafficUsageUpload()) : null, true);
            BarChart barChart2 = c10.f52041f;
            f0.o(barChart2, "shareBinding.clientUsageBarchart");
            DetailTrafficUsageBean e04 = L2().e0();
            ArrayList<Long> totalTrafficUsedDownloadList = e04 != null ? e04.getTotalTrafficUsedDownloadList() : null;
            DetailTrafficUsageBean e05 = L2().e0();
            K3(barChart2, totalTrafficUsedDownloadList, e05 != null ? e05.getTotalTrafficUsedUploadList() : null);
        } else {
            TrafficUsageAppCategoryBean m10 = this.f43252o.m();
            f0.m(m10);
            TextView textView6 = c10.f52045j;
            f0.o(textView6, "shareBinding.clientUsageUploadTv");
            ImageView imageView3 = c10.f52044i;
            f0.o(imageView3, "shareBinding.clientUsageUploadIv");
            TextView textView7 = c10.f52043h;
            f0.o(textView7, "shareBinding.clientUsageDownloadTv");
            ImageView imageView4 = c10.f52042g;
            f0.o(imageView4, "shareBinding.clientUsageDownloadIv");
            TextView textView8 = c10.f52040e;
            f0.o(textView8, "shareBinding.clientNameTv");
            L3(textView6, imageView3, textView7, imageView4, textView8, Long.valueOf(m10.getTrafficUsageDownload()), Long.valueOf(m10.getTrafficUsageUpload()), true);
            BarChart barChart3 = c10.f52041f;
            f0.o(barChart3, "shareBinding.clientUsageBarchart");
            K3(barChart3, m10.getTrafficUsedDownloadList(), m10.getTrafficUsedUploadList());
            c10.f52052q.setVisibility(8);
            c10.f52039d.setVisibility(8);
            c10.f52047l.setVisibility(8);
            TextView textView9 = c10.f52040e;
            s0 s0Var = s0.f92571a;
            Object[] objArr = new Object[2];
            objArr[0] = textView9.getText();
            if (this.f43262y) {
                Map<String, String> localizeAppNameMap = m10.getLocalizeAppNameMap();
                if (localizeAppNameMap == null || (str2 = localizeAppNameMap.get(Locale.getDefault().toString())) == null) {
                    str2 = getString(c.k.common_unknown);
                    str3 = "getString(\n             …own\n                    )";
                }
                objArr[1] = str2;
                String format = String.format("%s in %s", Arrays.copyOf(objArr, 2));
                f0.o(format, "format(format, *args)");
                textView9.setText(format);
            } else {
                Integer categoryNameRes = m10.getCategoryNameRes();
                str2 = getString(categoryNameRes != null ? categoryNameRes.intValue() : c.k.common_unknown);
                str3 = "{\n                    ge…      )\n                }";
            }
            f0.o(str2, str3);
            objArr[1] = str2;
            String format2 = String.format("%s in %s", Arrays.copyOf(objArr, 2));
            f0.o(format2, "format(format, *args)");
            textView9.setText(format2);
        }
        c10.f52046k.setImageResource(L2().G());
        c10.f52050o.setImageBitmap(f7.b.e("https://www.tp-link.com/en/deco-mesh-wifi/", getResources().getDimensionPixelSize(b.f.tpds_all_dp_58), (Bitmap) null, 0.2f));
        J0().postDelayed(new w(this, c10), 500);
        TrafficUsageClientViewModel L2 = L2();
        String str5 = this.f43253p;
        if (str5 == null) {
            f0.S("displayMode");
        } else {
            str4 = str5;
        }
        L2.A0(str4, this.f43254q, this.f43262y);
    }

    /* access modifiers changed from: private */
    public static final void B2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, u9.f fVar) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        f0.p(fVar, "$shareBinding");
        TPConstraintCardView b10 = fVar.getRoot();
        f0.o(b10, "shareBinding.root");
        ConstraintLayout b11 = ((u9.c) trafficUsageClientInfoFragment.N0()).getRoot();
        f0.o(b11, "viewBinding.root");
        trafficUsageClientInfoFragment.y2(b10, b11);
        TPConstraintCardView b12 = fVar.getRoot();
        f0.o(b12, "shareBinding.root");
        Bitmap x22 = trafficUsageClientInfoFragment.x2(b12);
        TrafficUsageClientViewModel L2 = trafficUsageClientInfoFragment.L2();
        Application application = trafficUsageClientInfoFragment.requireActivity().getApplication();
        f0.o(application, "requireActivity().application");
        L2.r0(application, x22);
    }

    /* access modifiers changed from: private */
    public static final void C2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void C3() {
        String str;
        u9.d c10 = u9.d.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        TextView textView = c10.f52003k;
        TrafficUsageClientBean trafficUsageClientBean = this.B;
        if (trafficUsageClientBean == null || (str = trafficUsageClientBean.getClientName()) == null) {
            str = getString(c.k.unknown_client_name);
        }
        textView.setText(str);
        TextView textView2 = c10.f52006n;
        TrafficUsageParams trafficUsageParams = this.f43259v;
        String str2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        String periodMode = trafficUsageParams.getPeriodMode();
        TrafficUsageParams trafficUsageParams2 = this.f43259v;
        if (trafficUsageParams2 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams2 = null;
        }
        long startDate = trafficUsageParams2.getStartDate();
        TrafficUsageParams trafficUsageParams3 = this.f43259v;
        if (trafficUsageParams3 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams3 = null;
        }
        textView2.setText(G2(periodMode, startDate, trafficUsageParams3.getEndDate()));
        BarChart barChart = c10.f51996d;
        f0.o(barChart, "shareBinding.clientUsageBarchartDownload");
        S2(barChart, "download");
        BarChart barChart2 = c10.f51997e;
        f0.o(barChart2, "shareBinding.clientUsageBarchartUpload");
        S2(barChart2, "upload");
        TextView textView3 = c10.f52001i;
        f0.o(textView3, "shareBinding.clientUsageUploadTv");
        TextView textView4 = c10.f51995c;
        f0.o(textView4, "shareBinding.clientNameUploadTv");
        TrafficUsageClientBean d02 = L2().d0();
        P3(textView3, textView4, d02 != null ? Long.valueOf(d02.getClientTrafficUsageUpload()) : null, "upload", true);
        TextView textView5 = c10.f51999g;
        f0.o(textView5, "shareBinding.clientUsageDownloadTv");
        TextView textView6 = c10.f51994b;
        f0.o(textView6, "shareBinding.clientNameDownloadTv");
        TrafficUsageClientBean d03 = L2().d0();
        P3(textView5, textView6, d03 != null ? Long.valueOf(d03.getClientTrafficUsageDownload()) : null, "download", true);
        BarChart barChart3 = c10.f51997e;
        f0.o(barChart3, "shareBinding.clientUsageBarchartUpload");
        ArrayList arrayList = new ArrayList();
        TrafficUsageClientBean d04 = L2().d0();
        K3(barChart3, arrayList, d04 != null ? d04.getTrafficUsedUploadList() : null);
        BarChart barChart4 = c10.f51996d;
        f0.o(barChart4, "shareBinding.clientUsageBarchartDownload");
        TrafficUsageClientBean d05 = L2().d0();
        K3(barChart4, d05 != null ? d05.getTrafficUsedUploadList() : null, new ArrayList());
        c10.f52002j.setImageResource(L2().G());
        c10.f52004l.setImageBitmap(f7.b.e("https://www.tp-link.com/en/deco-mesh-wifi/", getResources().getDimensionPixelSize(b.f.tpds_all_dp_58), (Bitmap) null, 0.2f));
        J0().postDelayed(new x(this, c10), 500);
        TrafficUsageClientViewModel L2 = L2();
        String str3 = this.f43253p;
        if (str3 == null) {
            f0.S("displayMode");
        } else {
            str2 = str3;
        }
        L2.B0(str2);
    }

    /* access modifiers changed from: private */
    public static final void D2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void D3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, u9.d dVar) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        f0.p(dVar, "$shareBinding");
        TPConstraintCardView b10 = dVar.getRoot();
        f0.o(b10, "shareBinding.root");
        ConstraintLayout b11 = ((u9.c) trafficUsageClientInfoFragment.N0()).getRoot();
        f0.o(b11, "viewBinding.root");
        trafficUsageClientInfoFragment.y2(b10, b11);
        TPConstraintCardView b12 = dVar.getRoot();
        f0.o(b12, "shareBinding.root");
        Bitmap x22 = trafficUsageClientInfoFragment.x2(b12);
        TrafficUsageClientViewModel L2 = trafficUsageClientInfoFragment.L2();
        Application application = trafficUsageClientInfoFragment.requireActivity().getApplication();
        f0.o(application, "requireActivity().application");
        L2.r0(application, x22);
    }

    /* access modifiers changed from: private */
    public static final void E2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void E3() {
        Calendar L = b7.b.L();
        L.setTimeInMillis(this.f43258u.getTimeInMillis());
        L.set(11, 12);
        a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
        long timeInMillis = this.f43258u.getTimeInMillis();
        TrafficUsageParams trafficUsageParams = this.f43259v;
        TrafficUsageParams trafficUsageParams2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        CalendarConstraints.b b10 = new CalendarConstraints.b().e(aVar.n(timeInMillis, trafficUsageParams.getPeriodMode())).b(L.getTimeInMillis());
        TrafficUsageParams trafficUsageParams3 = this.f43259v;
        if (trafficUsageParams3 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams3 = null;
        }
        CalendarConstraints.b d10 = b10.d(trafficUsageParams3.getStartDate());
        DateValidatorPointForward b11 = DateValidatorPointForward.b(L.getTimeInMillis() - ((long) 604800000));
        f0.o(b11, "from(endPickerCal.timeIn… 7 * 24 * 60 * 60 * 1000)");
        DateValidatorPointBackward b12 = DateValidatorPointBackward.b(L.getTimeInMillis());
        f0.o(b12, "before(endPickerCal.timeInMillis)");
        CalendarConstraints.b f10 = d10.f(CompositeDateValidator.d(CollectionsKt__CollectionsKt.M(b11, b12)));
        f0.o(f10, "Builder()\n            .s…          )\n            )");
        MaterialDatePicker.g<Long> i10 = MaterialDatePicker.g.d().i(0);
        TrafficUsageParams trafficUsageParams4 = this.f43259v;
        if (trafficUsageParams4 == null) {
            f0.S("mTrafficUsageParams");
        } else {
            trafficUsageParams2 = trafficUsageParams4;
        }
        MaterialDatePicker<Long> a10 = i10.n(Long.valueOf(trafficUsageParams2.getStartDate())).g(f10.a()).a();
        f0.o(a10, "datePicker()\n           …\n                .build()");
        a10.show(getChildFragmentManager(), G);
        a10.addOnPositiveButtonClickListener(new y(new TrafficUsageClientInfoFragment$showDailyDatePicker$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void F2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String G2(String str, long j10, Long l10) {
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
    public final void G3(Uri uri) {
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

    private final List<TrafficUsageAppCategoryBean> H2(List<TrafficUsageAppCategoryBean> list) {
        ArrayList arrayList = new ArrayList();
        for (TrafficUsageAppCategoryBean copy$default : list) {
            arrayList.add(TrafficUsageAppCategoryBean.copy$default(copy$default, (String) null, (String) null, (Map) null, (String) null, (Integer) null, (Integer) null, 0, 0, (List) null, (List) null, this.f43254q, org.apache.commons.net.bsd.a.A, (Object) null));
        }
        return arrayList;
    }

    private final void H3() {
        long j10;
        TrafficUsageParams trafficUsageParams = this.f43259v;
        TrafficUsageParams trafficUsageParams2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        Long endDate = trafficUsageParams.getEndDate();
        if (endDate != null) {
            j10 = endDate.longValue();
        } else {
            TrafficUsageParams trafficUsageParams3 = this.f43259v;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            j10 = trafficUsageParams3.getStartDate();
        }
        a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
        long timeInMillis = this.f43258u.getTimeInMillis();
        TrafficUsageParams trafficUsageParams4 = this.f43259v;
        if (trafficUsageParams4 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams4 = null;
        }
        long n10 = aVar.n(timeInMillis, trafficUsageParams4.getPeriodMode());
        CalendarConstraints.b e10 = new CalendarConstraints.b().e(aVar.h(n10));
        Calendar calendar = this.f43258u;
        CalendarConstraints.b b10 = e10.b(b7.b.I(calendar, 7 - calendar.get(7)).getTimeInMillis());
        TrafficUsageParams trafficUsageParams5 = this.f43259v;
        if (trafficUsageParams5 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams5 = null;
        }
        CalendarConstraints.b d10 = b10.d(trafficUsageParams5.getStartDate());
        DateValidatorPointForward b11 = DateValidatorPointForward.b(n10);
        f0.o(b11, "from(startLimitMills)");
        DateValidatorPointBackward b12 = DateValidatorPointBackward.b(this.f43258u.getTimeInMillis());
        f0.o(b12, "before(curCalendar.timeInMillis)");
        CalendarConstraints a10 = d10.f(CompositeDateValidator.d(CollectionsKt__CollectionsKt.M(b11, b12))).a();
        f0.o(a10, "Builder()\n            .s…  )\n            ).build()");
        MaterialDatePicker.g i10 = MaterialDatePicker.g.c(new WeekDateSelector()).p(b.p.ThemeOverlay_TPDesign_Calendar_NoToggle).i(0);
        TrafficUsageParams trafficUsageParams6 = this.f43259v;
        if (trafficUsageParams6 == null) {
            f0.S("mTrafficUsageParams");
        } else {
            trafficUsageParams2 = trafficUsageParams6;
        }
        MaterialDatePicker a11 = i10.n(new n(Long.valueOf(trafficUsageParams2.getStartDate()), Long.valueOf(j10))).g(a10).a();
        f0.o(a11, "customDatePicker(WeekDat…nts)\n            .build()");
        a11.show(getChildFragmentManager(), G);
        a11.addOnPositiveButtonClickListener(new k0(new TrafficUsageClientInfoFragment$showWeeklyDatePicker$1(this)));
    }

    private final void I2() {
        TrafficUsageClientViewModel L2 = L2();
        TrafficUsageParams trafficUsageParams = this.f43259v;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        String periodMode = trafficUsageParams.getPeriodMode();
        TrafficUsageParams trafficUsageParams2 = this.f43259v;
        if (trafficUsageParams2 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams2 = null;
        }
        long startDate = trafficUsageParams2.getStartDate();
        TrafficUsageParams trafficUsageParams3 = this.f43259v;
        if (trafficUsageParams3 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams3 = null;
        }
        Long endDate = trafficUsageParams3.getEndDate();
        TrafficUsageClientBean trafficUsageClientBean = this.B;
        L2.O(periodMode, startDate, endDate, trafficUsageClientBean != null ? trafficUsageClientBean.getClientMac() : null);
    }

    /* access modifiers changed from: private */
    public static final void I3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void J2() {
        TrafficUsageClientViewModel L2 = L2();
        TrafficUsageParams trafficUsageParams = this.f43259v;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        String periodMode = trafficUsageParams.getPeriodMode();
        TrafficUsageParams trafficUsageParams2 = this.f43259v;
        if (trafficUsageParams2 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams2 = null;
        }
        long startDate = trafficUsageParams2.getStartDate();
        TrafficUsageParams trafficUsageParams3 = this.f43259v;
        if (trafficUsageParams3 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams3 = null;
        }
        Long endDate = trafficUsageParams3.getEndDate();
        TrafficUsageClientBean trafficUsageClientBean = this.B;
        L2.I(periodMode, startDate, endDate, trafficUsageClientBean != null ? trafficUsageClientBean.getClientMac() : null);
    }

    /* access modifiers changed from: private */
    public final void J3(boolean z10) {
        DetailTrafficUsageBean e02 = L2().e0();
        if (e02 != null) {
            ArrayList<TrafficUsageAppCategoryBean> appTrafficUsageList = this.f43262y ? e02.getAppTrafficUsageList() : e02.getCategoryTrafficUsageList();
            boolean z11 = true;
            int i10 = 0;
            if (!(appTrafficUsageList == null || appTrafficUsageList.isEmpty())) {
                ((u9.c) N0()).f51990x.setVisibility(8);
                ((u9.c) N0()).f51969c.setVisibility(0);
                this.f43252o.s(H2(appTrafficUsageList), this.f43254q);
            } else if (!z10) {
                ((u9.c) N0()).f51990x.setVisibility(0);
                ((u9.c) N0()).f51969c.setVisibility(8);
                this.f43252o.s(new ArrayList(), this.f43254q);
                this.f43252o.l();
            }
            if (this.f43252o.m() != null) {
                ((u9.c) N0()).f51988v.setVisibility(8);
                ((u9.c) N0()).B.setVisibility(0);
                ((u9.c) N0()).f51992z.setVisibility(0);
            }
            if (this.f43252o.m() == null) {
                TextView textView = ((u9.c) N0()).f51988v;
                f0.o(textView, "viewBinding.filterTv");
                ArrayList<TrafficUsageAppCategoryBean> appTrafficUsageList2 = e02.getAppTrafficUsageList();
                if (appTrafficUsageList2 == null || appTrafficUsageList2.isEmpty()) {
                    ArrayList<TrafficUsageAppCategoryBean> categoryTrafficUsageList = e02.getCategoryTrafficUsageList();
                    if (categoryTrafficUsageList == null || categoryTrafficUsageList.isEmpty()) {
                        z11 = false;
                    }
                }
                if (!z11) {
                    i10 = 8;
                }
                textView.setVisibility(i10);
                ((u9.c) N0()).B.setVisibility(8);
                ((u9.c) N0()).f51992z.setVisibility(8);
                d1 d1Var = d1.f92397a;
            }
        }
    }

    private static /* synthetic */ void K2() {
    }

    private final void K3(BarChart barChart, List<Long> list, List<Long> list2) {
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
        TrafficUsageParams trafficUsageParams2 = this.f43259v;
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
            String str = this.f43254q;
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
                float[] K = ((BarEntry) it2.next()).K();
                f0.o(K, "it.yVals");
                int length = K.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        z11 = true;
                        continue;
                        break;
                    }
                    if (!(K[i12] <= 0.0f)) {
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
                float[] K2 = ((BarEntry) it3.next()).K();
                f0.o(K2, "it.yVals");
                ArrayList arrayList2 = new ArrayList(K2.length);
                for (float f15 : K2) {
                    if (f15 < 0.0f) {
                        f15 = 0.0f;
                    }
                    arrayList2.add(Float.valueOf(f15));
                }
                float w52 = CollectionsKt___CollectionsKt.w5(arrayList2);
                while (it3.hasNext()) {
                    float[] K3 = ((BarEntry) it3.next()).K();
                    f0.o(K3, "it.yVals");
                    ArrayList arrayList3 = new ArrayList(K3.length);
                    for (float f16 : K3) {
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
            N3(bVar);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(bVar);
            com.github.mikephil.charting.data.a aVar = new com.github.mikephil.charting.data.a((List<m2.a>) arrayList4);
            aVar.L(new h());
            TrafficUsageParams trafficUsageParams3 = this.f43259v;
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
            N3(bVar2);
            ((com.github.mikephil.charting.data.a) barChart.getData()).E();
            barChart.O();
        }
        barChart.invalidate();
    }

    /* access modifiers changed from: private */
    public final TrafficUsageClientViewModel L2() {
        return (TrafficUsageClientViewModel) this.f43257t.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void L3(android.widget.TextView r6, android.widget.ImageView r7, android.widget.TextView r8, android.widget.ImageView r9, android.widget.TextView r10, java.lang.Long r11, java.lang.Long r12, boolean r13) {
        /*
            r5 = this;
            java.lang.String r0 = r5.f43254q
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.view.TrafficUsageClientInfoFragment.L3(android.widget.TextView, android.widget.ImageView, android.widget.TextView, android.widget.ImageView, android.widget.TextView, java.lang.Long, java.lang.Long, boolean):void");
    }

    /* access modifiers changed from: private */
    public final void M2() {
        if (this.f43256s) {
            J2();
        } else {
            I2();
        }
    }

    /* access modifiers changed from: private */
    public final void M3(String str, TrafficUsageAppCategoryBean trafficUsageAppCategoryBean) {
        String str2;
        this.f43254q = str;
        TPConstraintCardView tPConstraintCardView = ((u9.c) N0()).f51986t;
        f0.o(tPConstraintCardView, "viewBinding.enableDetialTipCv");
        tPConstraintCardView.setVisibility(L2().k0() ? 0 : 8);
        TextView textView = ((u9.c) N0()).f51981o;
        f0.o(textView, "viewBinding.clientUsageUploadDetailTv");
        ImageView imageView = ((u9.c) N0()).f51980n;
        f0.o(imageView, "viewBinding.clientUsageUploadDetailIv");
        TextView textView2 = ((u9.c) N0()).f51977k;
        f0.o(textView2, "viewBinding.clientUsageDownloadDetailTv");
        ImageView imageView2 = ((u9.c) N0()).f51976j;
        f0.o(imageView2, "viewBinding.clientUsageDownloadDetailIv");
        TextView textView3 = ((u9.c) N0()).f51971e;
        f0.o(textView3, "viewBinding.clientNameTv");
        if (trafficUsageAppCategoryBean != null) {
            L3(textView, imageView, textView2, imageView2, textView3, Long.valueOf(trafficUsageAppCategoryBean.getTrafficUsageDownload()), Long.valueOf(trafficUsageAppCategoryBean.getTrafficUsageUpload()), false);
            BarChart barChart = ((u9.c) N0()).f51973g;
            f0.o(barChart, "viewBinding.clientUsageBarchart");
            K3(barChart, trafficUsageAppCategoryBean.getTrafficUsedDownloadList(), trafficUsageAppCategoryBean.getTrafficUsedUploadList());
            TextView textView4 = ((u9.c) N0()).A;
            if (this.f43262y) {
                Map<String, String> localizeAppNameMap = trafficUsageAppCategoryBean.getLocalizeAppNameMap();
                if (localizeAppNameMap == null || (str2 = localizeAppNameMap.get(Locale.getDefault().toString())) == null) {
                    str2 = getString(c.k.common_unknown);
                    f0.o(str2, "getString(\n             …unknown\n                )");
                }
            } else {
                Integer categoryNameRes = trafficUsageAppCategoryBean.getCategoryNameRes();
                str2 = getString(categoryNameRes != null ? categoryNameRes.intValue() : c.k.common_unknown);
            }
            textView4.setText(str2);
            return;
        }
        DetailTrafficUsageBean e02 = L2().e0();
        ArrayList<Long> arrayList = null;
        Long valueOf = e02 != null ? Long.valueOf(e02.getTotalTrafficUsageDownload()) : null;
        DetailTrafficUsageBean e03 = L2().e0();
        L3(textView, imageView, textView2, imageView2, textView3, valueOf, e03 != null ? Long.valueOf(e03.getTotalTrafficUsageUpload()) : null, false);
        BarChart barChart2 = ((u9.c) N0()).f51973g;
        f0.o(barChart2, "viewBinding.clientUsageBarchart");
        DetailTrafficUsageBean e04 = L2().e0();
        ArrayList<Long> totalTrafficUsedDownloadList = e04 != null ? e04.getTotalTrafficUsedDownloadList() : null;
        DetailTrafficUsageBean e05 = L2().e0();
        if (e05 != null) {
            arrayList = e05.getTotalTrafficUsedUploadList();
        }
        K3(barChart2, totalTrafficUsedDownloadList, arrayList);
        this.f43252o.l();
    }

    private final boolean N2() {
        TrafficUsageParams trafficUsageParams = this.f43259v;
        TrafficUsageParams trafficUsageParams2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        if (f0.g("week", trafficUsageParams.getPeriodMode())) {
            a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            TrafficUsageParams trafficUsageParams3 = this.f43259v;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams2 = trafficUsageParams3;
            }
            if (!aVar.w(trafficUsageParams2.getStartDate())) {
                return true;
            }
        } else {
            TrafficUsageParams trafficUsageParams4 = this.f43259v;
            if (trafficUsageParams4 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams2 = trafficUsageParams4;
            }
            if (pd.a.b(new Date(trafficUsageParams2.getStartDate()), this.f43258u.getTime()) >= 1) {
                return true;
            }
        }
        return false;
    }

    private final void N3(com.github.mikephil.charting.data.b bVar) {
        bVar.z1(ContextCompat.getColor(requireContext(), b.e.tpds_green), ContextCompat.getColor(requireContext(), b.e.tpds_orange));
        bVar.a2(255);
        bVar.R1(ContextCompat.getColor(requireContext(), b.e.m3_ref_palette_black));
        bVar.a2(61);
    }

    private final boolean O2() {
        a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
        long timeInMillis = this.f43258u.getTimeInMillis();
        TrafficUsageParams trafficUsageParams = this.f43259v;
        TrafficUsageParams trafficUsageParams2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        Date date = new Date(aVar.n(timeInMillis, trafficUsageParams.getPeriodMode()));
        TrafficUsageParams trafficUsageParams3 = this.f43259v;
        if (trafficUsageParams3 == null) {
            f0.S("mTrafficUsageParams");
        } else {
            trafficUsageParams2 = trafficUsageParams3;
        }
        return pd.a.b(date, new Date(trafficUsageParams2.getStartDate())) >= 1;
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
    public final void O3() {
        /*
            r8 = this;
            t1.c r0 = r8.N0()
            u9.c r0 = (u9.c) r0
            u9.j r0 = r0.H
            android.widget.ImageView r0 = r0.f52071b
            boolean r1 = r8.N2()
            if (r1 == 0) goto L_0x0013
            int r1 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_svg_nav_arrow_end_solid
            goto L_0x0015
        L_0x0013:
            int r1 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_svg_nav_arrow_end_solid_surface
        L_0x0015:
            r0.setImageResource(r1)
            t1.c r0 = r8.N0()
            u9.c r0 = (u9.c) r0
            u9.j r0 = r0.H
            android.widget.ImageView r0 = r0.f52071b
            boolean r1 = r8.N2()
            r0.setEnabled(r1)
            t1.c r0 = r8.N0()
            u9.c r0 = (u9.c) r0
            u9.j r0 = r0.H
            android.widget.ImageView r0 = r0.f52072c
            boolean r1 = r8.O2()
            if (r1 == 0) goto L_0x003c
            int r1 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_svg_nav_arrow_start_solid
            goto L_0x003e
        L_0x003c:
            int r1 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_svg_nav_arrow_start_solid_surface
        L_0x003e:
            r0.setImageResource(r1)
            t1.c r0 = r8.N0()
            u9.c r0 = (u9.c) r0
            u9.j r0 = r0.H
            android.widget.ImageView r0 = r0.f52072c
            boolean r1 = r8.O2()
            r0.setEnabled(r1)
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r0 = r8.f43259v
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
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r6 = r8.f43259v
            if (r6 != 0) goto L_0x0078
            kotlin.jvm.internal.f0.S(r2)
            r6 = r1
        L_0x0078:
            long r6 = r6.getStartDate()
            boolean r6 = r0.w(r6)
            if (r6 == 0) goto L_0x00a6
            t1.c r3 = r8.N0()
            u9.c r3 = (u9.c) r3
            u9.j r3 = r3.H
            android.widget.TextView r3 = r3.f52073d
            int r6 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_usage_this_week
        L_0x008e:
            java.lang.CharSequence r6 = r8.getText(r6)
            r3.setText(r6)
            t1.c r3 = r8.N0()
            u9.c r3 = (u9.c) r3
            u9.j r3 = r3.H
            android.widget.TextView r3 = r3.f52073d
            kotlin.jvm.internal.f0.o(r3, r5)
            r3.setVisibility(r4)
            goto L_0x00d5
        L_0x00a6:
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r6 = r8.f43259v
            if (r6 != 0) goto L_0x00ae
            kotlin.jvm.internal.f0.S(r2)
            r6 = r1
        L_0x00ae:
            long r6 = r6.getStartDate()
            boolean r6 = r0.t(r6)
            if (r6 == 0) goto L_0x00c5
            t1.c r3 = r8.N0()
            u9.c r3 = (u9.c) r3
            u9.j r3 = r3.H
            android.widget.TextView r3 = r3.f52073d
            int r6 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_usage_last_week
            goto L_0x008e
        L_0x00c5:
            t1.c r4 = r8.N0()
            u9.c r4 = (u9.c) r4
            u9.j r4 = r4.H
            android.widget.TextView r4 = r4.f52073d
            kotlin.jvm.internal.f0.o(r4, r5)
            r4.setVisibility(r3)
        L_0x00d5:
            t1.c r3 = r8.N0()
            u9.c r3 = (u9.c) r3
            u9.j r3 = r3.H
            android.widget.TextView r3 = r3.f52074e
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r4 = r8.f43259v
            if (r4 != 0) goto L_0x00e7
            kotlin.jvm.internal.f0.S(r2)
            r4 = r1
        L_0x00e7:
            long r4 = r4.getStartDate()
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r6 = r8.f43259v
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
            java.util.Calendar r1 = r8.f43258u
            long r1 = r1.getTimeInMillis()
        L_0x0105:
            java.lang.String r0 = r0.c(r4, r1)
            goto L_0x018d
        L_0x010b:
            com.tplink.apps.feature.trafficusage.helper.a$a r0 = com.tplink.apps.feature.trafficusage.helper.a.f43219a
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r6 = r8.f43259v
            if (r6 != 0) goto L_0x0115
            kotlin.jvm.internal.f0.S(r2)
            r6 = r1
        L_0x0115:
            long r6 = r6.getStartDate()
            boolean r6 = r0.v(r6)
            if (r6 == 0) goto L_0x0143
            t1.c r3 = r8.N0()
            u9.c r3 = (u9.c) r3
            u9.j r3 = r3.H
            android.widget.TextView r3 = r3.f52073d
            int r6 = com.tplink.apps.design.c.k.common_today
        L_0x012b:
            java.lang.CharSequence r6 = r8.getText(r6)
            r3.setText(r6)
            t1.c r3 = r8.N0()
            u9.c r3 = (u9.c) r3
            u9.j r3 = r3.H
            android.widget.TextView r3 = r3.f52073d
            kotlin.jvm.internal.f0.o(r3, r5)
            r3.setVisibility(r4)
            goto L_0x0172
        L_0x0143:
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r6 = r8.f43259v
            if (r6 != 0) goto L_0x014b
            kotlin.jvm.internal.f0.S(r2)
            r6 = r1
        L_0x014b:
            long r6 = r6.getStartDate()
            boolean r6 = r0.s(r6)
            if (r6 == 0) goto L_0x0162
            t1.c r3 = r8.N0()
            u9.c r3 = (u9.c) r3
            u9.j r3 = r3.H
            android.widget.TextView r3 = r3.f52073d
            int r6 = com.tplink.apps.design.c.k.common_yesterday
            goto L_0x012b
        L_0x0162:
            t1.c r4 = r8.N0()
            u9.c r4 = (u9.c) r4
            u9.j r4 = r4.H
            android.widget.TextView r4 = r4.f52073d
            kotlin.jvm.internal.f0.o(r4, r5)
            r4.setVisibility(r3)
        L_0x0172:
            t1.c r3 = r8.N0()
            u9.c r3 = (u9.c) r3
            u9.j r3 = r3.H
            android.widget.TextView r3 = r3.f52074e
            com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams r4 = r8.f43259v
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.view.TrafficUsageClientInfoFragment.O3():void");
    }

    /* access modifiers changed from: private */
    public final void P2() {
        ((u9.c) N0()).f51973g.E((com.github.mikephil.charting.highlight.d) null);
        ((u9.c) N0()).f51973g.setMarker((com.github.mikephil.charting.components.d) null);
        String str = this.f43254q;
        int hashCode = str.hashCode();
        if (hashCode != -838595071) {
            if (hashCode != 96673) {
                if (hashCode == 1427818632 && str.equals("download")) {
                    ((u9.c) N0()).f51981o.setVisibility(8);
                    ((u9.c) N0()).f51977k.setVisibility(0);
                    ((u9.c) N0()).f51980n.setVisibility(8);
                } else {
                    return;
                }
            } else if (str.equals("all")) {
                ((u9.c) N0()).f51981o.setVisibility(0);
                ((u9.c) N0()).f51977k.setVisibility(0);
                ((u9.c) N0()).f51980n.setVisibility(0);
            } else {
                return;
            }
            ((u9.c) N0()).f51976j.setVisibility(0);
        } else if (str.equals("upload")) {
            ((u9.c) N0()).f51981o.setVisibility(0);
            ((u9.c) N0()).f51977k.setVisibility(8);
            ((u9.c) N0()).f51982p.setVisibility(0);
            ((u9.c) N0()).f51976j.setVisibility(8);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0054  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void P3(android.widget.TextView r3, android.widget.TextView r4, java.lang.Long r5, java.lang.String r6, boolean r7) {
        /*
            r2 = this;
            int r0 = r6.hashCode()
            r1 = -838595071(0xffffffffce040e01, float:-5.5387757E8)
            if (r0 == r1) goto L_0x002b
            r1 = 96673(0x179a1, float:1.35468E-40)
            if (r0 == r1) goto L_0x0025
            r1 = 1427818632(0x551ac888, float:1.06366291E13)
            if (r0 == r1) goto L_0x0014
            goto L_0x0042
        L_0x0014:
            java.lang.String r0 = "download"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x001d
            goto L_0x0042
        L_0x001d:
            if (r7 == 0) goto L_0x0022
            int r6 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_total_download_usage
            goto L_0x003b
        L_0x0022:
            int r6 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_total_download
            goto L_0x003b
        L_0x0025:
            java.lang.String r4 = "all"
            r6.equals(r4)
            goto L_0x0042
        L_0x002b:
            java.lang.String r0 = "upload"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0034
            goto L_0x0042
        L_0x0034:
            if (r7 == 0) goto L_0x0039
            int r6 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_total_upload_usage
            goto L_0x003b
        L_0x0039:
            int r6 = com.tplink.apps.feature.trafficusage.c.f.mp_gc_traffic_total_upload
        L_0x003b:
            java.lang.String r6 = r2.getString(r6)
            r4.setText(r6)
        L_0x0042:
            com.tplink.apps.feature.trafficusage.helper.a$a r4 = com.tplink.apps.feature.trafficusage.helper.a.f43219a
            android.content.Context r6 = r2.requireContext()
            java.lang.String r7 = "requireContext()"
            kotlin.jvm.internal.f0.o(r6, r7)
            if (r5 == 0) goto L_0x0054
            long r0 = r5.longValue()
            goto L_0x0056
        L_0x0054:
            r0 = 0
        L_0x0056:
            android.text.SpannableString r4 = r4.d(r6, r0)
            r3.setText(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.view.TrafficUsageClientInfoFragment.P3(android.widget.TextView, android.widget.TextView, java.lang.Long, java.lang.String, boolean):void");
    }

    /* access modifiers changed from: private */
    public final void Q2(String str) {
        BarChart barChart;
        int hashCode = str.hashCode();
        if (hashCode != -838595071) {
            if (hashCode != 96673) {
                if (hashCode == 1427818632 && str.equals("download")) {
                    ((u9.c) N0()).f51979m.setVisibility(0);
                    ((u9.c) N0()).f51978l.setVisibility(0);
                    ((u9.c) N0()).f51974h.E((com.github.mikephil.charting.highlight.d) null);
                    barChart = ((u9.c) N0()).f51974h;
                    barChart.setMarker((com.github.mikephil.charting.components.d) null);
                }
                return;
            } else if (str.equals("all")) {
                ((u9.c) N0()).f51979m.setVisibility(0);
                ((u9.c) N0()).f51978l.setVisibility(0);
                ((u9.c) N0()).f51974h.E((com.github.mikephil.charting.highlight.d) null);
                ((u9.c) N0()).f51974h.setMarker((com.github.mikephil.charting.components.d) null);
            } else {
                return;
            }
        } else if (!str.equals("upload")) {
            return;
        }
        ((u9.c) N0()).f51983q.setVisibility(0);
        ((u9.c) N0()).f51982p.setVisibility(0);
        ((u9.c) N0()).f51975i.E((com.github.mikephil.charting.highlight.d) null);
        barChart = ((u9.c) N0()).f51975i;
        barChart.setMarker((com.github.mikephil.charting.components.d) null);
    }

    /* access modifiers changed from: private */
    public final void Q3() {
        List<Long> trafficUsedDownloadList;
        List<Long> trafficUsedUploadList;
        TPConstraintCardView tPConstraintCardView = ((u9.c) N0()).f51986t;
        f0.o(tPConstraintCardView, "viewBinding.enableDetialTipCv");
        tPConstraintCardView.setVisibility(L2().k0() ? 0 : 8);
        TextView textView = ((u9.c) N0()).f51983q;
        f0.o(textView, "viewBinding.clientUsageUploadTv");
        TextView textView2 = ((u9.c) N0()).f51972f;
        f0.o(textView2, "viewBinding.clientNameUploadTv");
        TrafficUsageClientBean d02 = L2().d0();
        List<Long> list = null;
        P3(textView, textView2, d02 != null ? Long.valueOf(d02.getClientTrafficUsageUpload()) : null, "upload", false);
        TextView textView3 = ((u9.c) N0()).f51979m;
        f0.o(textView3, "viewBinding.clientUsageDownloadTv");
        TextView textView4 = ((u9.c) N0()).f51970d;
        f0.o(textView4, "viewBinding.clientNameDownloadTv");
        TrafficUsageClientBean d03 = L2().d0();
        P3(textView3, textView4, d03 != null ? Long.valueOf(d03.getClientTrafficUsageDownload()) : null, "download", false);
        BarChart barChart = ((u9.c) N0()).f51975i;
        f0.o(barChart, "viewBinding.clientUsageBarchartUpload");
        TrafficUsageClientBean d04 = L2().d0();
        int size = (d04 == null || (trafficUsedUploadList = d04.getTrafficUsedUploadList()) == null) ? 0 : trafficUsedUploadList.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(-1L);
        }
        TrafficUsageClientBean d05 = L2().d0();
        K3(barChart, arrayList, d05 != null ? d05.getTrafficUsedUploadList() : null);
        BarChart barChart2 = ((u9.c) N0()).f51974h;
        f0.o(barChart2, "viewBinding.clientUsageBarchartDownload");
        TrafficUsageClientBean d06 = L2().d0();
        if (d06 != null) {
            list = d06.getTrafficUsedDownloadList();
        }
        TrafficUsageClientBean d07 = L2().d0();
        int size2 = (d07 == null || (trafficUsedDownloadList = d07.getTrafficUsedDownloadList()) == null) ? 0 : trafficUsedDownloadList.size();
        ArrayList arrayList2 = new ArrayList(size2);
        for (int i11 = 0; i11 < size2; i11++) {
            arrayList2.add(-1L);
        }
        K3(barChart2, list, arrayList2);
    }

    private final void R2() {
        ImageView imageView = ((u9.c) N0()).H.f52072c;
        f0.o(imageView, "viewBinding.topBar.topBarStartAction");
        com.tplink.design.util.accessibility.g.g(imageView).g().r(new TrafficUsageClientInfoFragment$initAccessibility$1(this));
        ImageView imageView2 = ((u9.c) N0()).H.f52071b;
        f0.o(imageView2, "viewBinding.topBar.topBarEndAction");
        com.tplink.design.util.accessibility.g.g(imageView2).g().r(new TrafficUsageClientInfoFragment$initAccessibility$2(this));
        ConstraintLayout constraintLayout = ((u9.c) N0()).H.f52075f;
        f0.o(constraintLayout, "viewBinding.topBar.topBarTitleCl");
        com.tplink.design.util.accessibility.g.g(constraintLayout).t().r(new TrafficUsageClientInfoFragment$initAccessibility$3(this));
        TextView textView = ((u9.c) N0()).f51971e;
        f0.o(textView, "viewBinding.clientNameTv");
        com.tplink.design.util.accessibility.g.g(textView).g().r(new TrafficUsageClientInfoFragment$initAccessibility$4(this)).h(new TrafficUsageClientInfoFragment$initAccessibility$5(this));
        Layer layer = ((u9.c) N0()).f51989w;
        f0.o(layer, "viewBinding.layerTotalTraffic");
        com.tplink.design.util.accessibility.g.g(layer).r(new TrafficUsageClientInfoFragment$initAccessibility$6(this));
        TextView textView2 = ((u9.c) N0()).f51983q;
        f0.o(textView2, "viewBinding.clientUsageUploadTv");
        com.tplink.design.util.accessibility.g.g(textView2).r(new TrafficUsageClientInfoFragment$initAccessibility$7(this));
        TextView textView3 = ((u9.c) N0()).f51979m;
        f0.o(textView3, "viewBinding.clientUsageDownloadTv");
        com.tplink.design.util.accessibility.g.g(textView3).r(new TrafficUsageClientInfoFragment$initAccessibility$8(this));
        TextView textView4 = ((u9.c) N0()).D;
        f0.o(textView4, "viewBinding.subtitleRanking");
        com.tplink.design.util.accessibility.g.g(textView4).t().r(new TrafficUsageClientInfoFragment$initAccessibility$9(this));
        TextView textView5 = ((u9.c) N0()).B;
        f0.o(textView5, "viewBinding.showAllTv");
        com.tplink.design.util.accessibility.g.g(textView5).g();
        TextView textView6 = ((u9.c) N0()).f51988v;
        f0.o(textView6, "viewBinding.filterTv");
        com.tplink.design.util.accessibility.g.g(textView6).g().r(new TrafficUsageClientInfoFragment$initAccessibility$10(this));
        TextView textView7 = ((u9.c) N0()).f51970d;
        f0.o(textView7, "viewBinding.clientNameDownloadTv");
        com.tplink.design.util.accessibility.g.g(textView7).t().r(new TrafficUsageClientInfoFragment$initAccessibility$11(this));
        TextView textView8 = ((u9.c) N0()).f51972f;
        f0.o(textView8, "viewBinding.clientNameUploadTv");
        com.tplink.design.util.accessibility.g.g(textView8).t().r(new TrafficUsageClientInfoFragment$initAccessibility$12(this));
    }

    private final void S2(BarChart barChart, String str) {
        barChart.getLegend().g(false);
        barChart.setScaleEnabled(false);
        barChart.getDescription().g(false);
        barChart.setExtraLeftOffset(16.0f);
        barChart.setOnChartValueSelectedListener(new b(this, barChart, str));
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
        TrafficUsageParams trafficUsageParams = this.f43259v;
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
        com.tplink.apps.design.chart.c o10 = aVar2.o(barChart, requireContext2, new TrafficUsageClientInfoFragment$initChartView$touchHelper$1(this));
        ViewCompat.B1(barChart, o10);
        barChart.setAccessibilityHelper(o10);
    }

    private final void T2() {
        ((u9.c) N0()).K.setVisibility(0);
        m3();
        BarChart barChart = ((u9.c) N0()).f51974h;
        f0.o(barChart, "viewBinding.clientUsageBarchartDownload");
        S2(barChart, "download");
        BarChart barChart2 = ((u9.c) N0()).f51975i;
        f0.o(barChart2, "viewBinding.clientUsageBarchartUpload");
        S2(barChart2, "upload");
        Q3();
        ((u9.c) N0()).I.setOnTouchListener(new h(this));
        ((u9.c) N0()).K.P(new s(this));
    }

    /* access modifiers changed from: private */
    public static final boolean U2(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        if (motionEvent.getAction() != 0 || (view instanceof BarChart)) {
            return false;
        }
        trafficUsageClientInfoFragment.Q2("all");
        return false;
    }

    /* access modifiers changed from: private */
    public static final void V2(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, z3.f fVar) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        f0.p(fVar, "it");
        trafficUsageClientInfoFragment.M2();
        fVar.i0(5000);
    }

    private final void X2() {
        TrafficUsageAppCategoryAdapter trafficUsageAppCategoryAdapter = new TrafficUsageAppCategoryAdapter();
        this.f43252o = trafficUsageAppCategoryAdapter;
        trafficUsageAppCategoryAdapter.q(new l0(this));
        ((u9.c) N0()).f51969c.setAdapter(this.f43252o);
    }

    /* access modifiers changed from: private */
    public static final void Y2(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment", "initDetailAdapter$lambda$8", new Object[]{view}))) {
            f0.p(trafficUsageClientInfoFragment, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean");
            TrafficUsageAppCategoryBean trafficUsageAppCategoryBean = (TrafficUsageAppCategoryBean) tag;
            trafficUsageClientInfoFragment.M3(trafficUsageClientInfoFragment.f43254q, trafficUsageAppCategoryBean);
            ((u9.c) trafficUsageClientInfoFragment.N0()).f51988v.setVisibility(8);
            ((u9.c) trafficUsageClientInfoFragment.N0()).B.setVisibility(0);
            ((u9.c) trafficUsageClientInfoFragment.N0()).f51992z.setVisibility(0);
            trafficUsageClientInfoFragment.L2().B(trafficUsageClientInfoFragment.B, trafficUsageAppCategoryBean);
            trafficUsageClientInfoFragment.L2().x0(trafficUsageClientInfoFragment.f43262y);
            ((u9.c) trafficUsageClientInfoFragment.N0()).A.announceForAccessibility(trafficUsageClientInfoFragment.getString(c.f.mp_gc_accessibility_show_traffic_statistics_in_chart, ((u9.c) trafficUsageClientInfoFragment.N0()).A.getText()));
        }
    }

    private final void Z2(BarChart barChart) {
        barChart.getLegend().g(false);
        barChart.setScaleEnabled(false);
        barChart.getDescription().g(false);
        barChart.setExtraLeftOffset(16.0f);
        barChart.setOnChartValueSelectedListener(new e(this, barChart));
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
        axisLeft.u0(new f(this, barChart));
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
        TrafficUsageParams trafficUsageParams = this.f43259v;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        xAxis.r0(f0.g("week", trafficUsageParams.getPeriodMode()) ? 8 : 5, true);
        xAxis.h(ContextCompat.getColor(requireContext(), b.e.tpds_color_text_color_hint));
        xAxis.n0(ContextCompat.getColor(requireContext(), i10));
        xAxis.Y(ContextCompat.getColor(requireContext(), i10));
        xAxis.u0(new g(this));
        com.tplink.apps.feature.trafficusage.widget.a aVar = new com.tplink.apps.feature.trafficusage.widget.a(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
        aVar.s((float) com.tplink.libtputility.platform.a.b(requireContext(), 2.0f));
        barChart.setHighlightFullBarEnabled(true);
        barChart.setRenderer(aVar);
        barChart.h(200);
        barChart.m(500);
        a.C0365a aVar2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        com.tplink.apps.design.chart.c o10 = aVar2.o(barChart, requireContext2, new TrafficUsageClientInfoFragment$initDetailChartView$touchHelper$1(this));
        ViewCompat.B1(barChart, o10);
        barChart.setAccessibilityHelper(o10);
    }

    private final void a3() {
        String str;
        ((u9.c) N0()).H.f52071b.setImageResource(c.b.mp_gc_svg_nav_arrow_end_solid_surface);
        ((u9.c) N0()).H.f52071b.setClickable(false);
        ((u9.c) N0()).H.f52072c.setImageResource(c.b.mp_gc_svg_nav_arrow_start_solid);
        TextView textView = ((u9.c) N0()).H.f52074e;
        TrafficUsageParams trafficUsageParams = this.f43259v;
        TrafficUsageParams trafficUsageParams2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        if (f0.g(trafficUsageParams.getPeriodMode(), "week")) {
            a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            TrafficUsageParams trafficUsageParams3 = this.f43259v;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            long startDate = trafficUsageParams3.getStartDate();
            TrafficUsageParams trafficUsageParams4 = this.f43259v;
            if (trafficUsageParams4 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams2 = trafficUsageParams4;
            }
            Long endDate = trafficUsageParams2.getEndDate();
            str = aVar.c(startDate, endDate != null ? endDate.longValue() : 0);
        } else {
            a.C0365a aVar2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            TrafficUsageParams trafficUsageParams5 = this.f43259v;
            if (trafficUsageParams5 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams2 = trafficUsageParams5;
            }
            str = aVar2.b(trafficUsageParams2.getStartDate());
        }
        textView.setText(str);
        ((u9.c) N0()).H.f52072c.setOnClickListener(new p(this));
        ((u9.c) N0()).H.f52071b.setOnClickListener(new q(this));
        ((u9.c) N0()).H.getRoot().setOnTouchListener(new r(this));
        ((u9.c) N0()).H.f52075f.setOnTouchListener(new t(this));
        ((u9.c) N0()).L.setOnTouchListener(new u(this));
    }

    /* access modifiers changed from: private */
    public static final void b3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment", "initDetailTopBarLayout$lambda$37", new Object[]{view}))) {
            f0.p(trafficUsageClientInfoFragment, "this$0");
            trafficUsageClientInfoFragment.x3(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void c3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment", "initDetailTopBarLayout$lambda$38", new Object[]{view}))) {
            f0.p(trafficUsageClientInfoFragment, "this$0");
            trafficUsageClientInfoFragment.w3(true);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean d3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        if (motionEvent.getAction() == 0) {
            trafficUsageClientInfoFragment.f43260w = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX() - trafficUsageClientInfoFragment.f43260w;
            if (Math.abs(rawX) >= trafficUsageClientInfoFragment.f43261x) {
                if (rawX < 0.0f && trafficUsageClientInfoFragment.N2()) {
                    trafficUsageClientInfoFragment.w3(false);
                } else if (rawX > 0.0f && trafficUsageClientInfoFragment.O2()) {
                    trafficUsageClientInfoFragment.x3(false);
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean e3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        if (motionEvent.getAction() == 0) {
            trafficUsageClientInfoFragment.f43260w = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX() - trafficUsageClientInfoFragment.f43260w;
            if (Math.abs(rawX) < trafficUsageClientInfoFragment.f43261x) {
                TrafficUsageParams trafficUsageParams = trafficUsageClientInfoFragment.f43259v;
                if (trafficUsageParams == null) {
                    f0.S("mTrafficUsageParams");
                    trafficUsageParams = null;
                }
                if (f0.g("week", trafficUsageParams.getPeriodMode())) {
                    trafficUsageClientInfoFragment.H3();
                } else {
                    trafficUsageClientInfoFragment.E3();
                }
            } else if (rawX < 0.0f && trafficUsageClientInfoFragment.N2()) {
                trafficUsageClientInfoFragment.w3(false);
            } else if (rawX > 0.0f && trafficUsageClientInfoFragment.O2()) {
                trafficUsageClientInfoFragment.x3(false);
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean f3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        if (motionEvent.getAction() == 0) {
            trafficUsageClientInfoFragment.f43260w = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX() - trafficUsageClientInfoFragment.f43260w;
            if (Math.abs(rawX) < trafficUsageClientInfoFragment.f43261x) {
                trafficUsageClientInfoFragment.P2();
            } else if (rawX < 0.0f && trafficUsageClientInfoFragment.N2()) {
                trafficUsageClientInfoFragment.w3(false);
            } else if (rawX > 0.0f && trafficUsageClientInfoFragment.O2()) {
                trafficUsageClientInfoFragment.x3(false);
            }
        }
        return true;
    }

    private final void g3() {
        ((u9.c) N0()).f51984r.setVisibility(0);
        a3();
        BarChart barChart = ((u9.c) N0()).f51973g;
        f0.o(barChart, "viewBinding.clientUsageBarchart");
        Z2(barChart);
        X2();
        M3("all", (TrafficUsageAppCategoryBean) null);
        ((u9.c) N0()).I.setOnTouchListener(new d0(this));
        ((u9.c) N0()).f51971e.setOnClickListener(new g0(this));
        ((u9.c) N0()).f51988v.setOnClickListener(new h0(this));
        ((u9.c) N0()).B.setOnClickListener(new i0(this));
        ((u9.c) N0()).f51984r.P(new j0(this));
    }

    /* access modifiers changed from: private */
    public static final boolean h3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        if (motionEvent.getAction() != 0 || (view instanceof BarChart)) {
            return false;
        }
        trafficUsageClientInfoFragment.P2();
        return false;
    }

    /* access modifiers changed from: private */
    public static final void i3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment", "initDetailView$lambda$4", new Object[]{view}))) {
            f0.p(trafficUsageClientInfoFragment, "this$0");
            trafficUsageClientInfoFragment.y3();
        }
    }

    /* access modifiers changed from: private */
    public static final void j3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment", "initDetailView$lambda$5", new Object[]{view}))) {
            f0.p(trafficUsageClientInfoFragment, "this$0");
            trafficUsageClientInfoFragment.f43262y = !trafficUsageClientInfoFragment.f43262y;
            ((u9.c) trafficUsageClientInfoFragment.N0()).f51988v.setText(trafficUsageClientInfoFragment.getString(trafficUsageClientInfoFragment.f43262y ? c.f.mp_gc_traffic_usage_gaming_type_by_category : c.f.mp_gc_traffic_usage_gaming_type_by_app));
            trafficUsageClientInfoFragment.X2();
            trafficUsageClientInfoFragment.J3(false);
            trafficUsageClientInfoFragment.L2().D0(trafficUsageClientInfoFragment.f43262y);
        }
    }

    public static final /* synthetic */ u9.c k2(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        return (u9.c) trafficUsageClientInfoFragment.N0();
    }

    /* access modifiers changed from: private */
    public static final void k3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment", "initDetailView$lambda$6", new Object[]{view}))) {
            f0.p(trafficUsageClientInfoFragment, "this$0");
            trafficUsageClientInfoFragment.M3(trafficUsageClientInfoFragment.f43254q, (TrafficUsageAppCategoryBean) null);
            ((u9.c) trafficUsageClientInfoFragment.N0()).f51988v.setVisibility(0);
            ((u9.c) trafficUsageClientInfoFragment.N0()).f51992z.setVisibility(8);
            ((u9.c) trafficUsageClientInfoFragment.N0()).B.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static final void l3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, z3.f fVar) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        f0.p(fVar, "it");
        trafficUsageClientInfoFragment.M2();
        fVar.i0(5000);
    }

    private final void m3() {
        String str;
        ((u9.c) N0()).H.f52071b.setImageResource(c.b.mp_gc_svg_nav_arrow_end_solid_surface);
        ((u9.c) N0()).H.f52071b.setClickable(false);
        ((u9.c) N0()).H.f52072c.setImageResource(c.b.mp_gc_svg_nav_arrow_start_solid);
        TextView textView = ((u9.c) N0()).H.f52074e;
        TrafficUsageParams trafficUsageParams = this.f43259v;
        TrafficUsageParams trafficUsageParams2 = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        if (f0.g(trafficUsageParams.getPeriodMode(), "week")) {
            a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            TrafficUsageParams trafficUsageParams3 = this.f43259v;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            long startDate = trafficUsageParams3.getStartDate();
            TrafficUsageParams trafficUsageParams4 = this.f43259v;
            if (trafficUsageParams4 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams2 = trafficUsageParams4;
            }
            Long endDate = trafficUsageParams2.getEndDate();
            str = aVar.c(startDate, endDate != null ? endDate.longValue() : 0);
        } else {
            a.C0365a aVar2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            TrafficUsageParams trafficUsageParams5 = this.f43259v;
            if (trafficUsageParams5 == null) {
                f0.S("mTrafficUsageParams");
            } else {
                trafficUsageParams2 = trafficUsageParams5;
            }
            str = aVar2.b(trafficUsageParams2.getStartDate());
        }
        textView.setText(str);
        ((u9.c) N0()).H.f52072c.setOnClickListener(new m0(this));
        ((u9.c) N0()).H.f52071b.setOnClickListener(new i(this));
        ((u9.c) N0()).H.getRoot().setOnTouchListener(new j(this));
        ((u9.c) N0()).H.f52075f.setOnTouchListener(new k(this));
        ((u9.c) N0()).M.setOnTouchListener(new l(this));
        ((u9.c) N0()).P.setOnTouchListener(new m(this));
        TextView textView2 = ((u9.c) N0()).f51987u;
        com.tplink.apps.extensions.spannable.a aVar3 = com.tplink.apps.extensions.spannable.a.f29779a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        int i10 = c.f.mp_gc_detailed_traffic_usage_toast;
        String string = getString(c.f.mp_gc_detailed_traffic_usage_action);
        f0.o(string, "getString(R.string.mp_gc…led_traffic_usage_action)");
        textView2.setText(aVar3.r(requireContext, i10, string, true, B0(16842907), B0(b.c.textColorLinkVariant), new n(this)));
        ((u9.c) N0()).f51987u.setMovementMethod(aVar3.I());
        ((u9.c) N0()).f51985s.setOnClickListener(new o(this));
    }

    /* access modifiers changed from: private */
    public static final void n3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment", "initTopBarLayout$lambda$29", new Object[]{view}))) {
            f0.p(trafficUsageClientInfoFragment, "this$0");
            trafficUsageClientInfoFragment.x3(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void o3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment", "initTopBarLayout$lambda$30", new Object[]{view}))) {
            f0.p(trafficUsageClientInfoFragment, "this$0");
            trafficUsageClientInfoFragment.w3(true);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean p3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        if (motionEvent.getAction() == 0) {
            trafficUsageClientInfoFragment.f43260w = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX() - trafficUsageClientInfoFragment.f43260w;
            if (Math.abs(rawX) >= trafficUsageClientInfoFragment.f43261x) {
                if (rawX < 0.0f && trafficUsageClientInfoFragment.N2()) {
                    trafficUsageClientInfoFragment.w3(false);
                } else if (rawX > 0.0f && trafficUsageClientInfoFragment.O2()) {
                    trafficUsageClientInfoFragment.x3(false);
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean q3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        if (motionEvent.getAction() == 0) {
            trafficUsageClientInfoFragment.f43260w = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX() - trafficUsageClientInfoFragment.f43260w;
            if (Math.abs(rawX) < trafficUsageClientInfoFragment.f43261x) {
                TrafficUsageParams trafficUsageParams = trafficUsageClientInfoFragment.f43259v;
                if (trafficUsageParams == null) {
                    f0.S("mTrafficUsageParams");
                    trafficUsageParams = null;
                }
                if (f0.g("week", trafficUsageParams.getPeriodMode())) {
                    trafficUsageClientInfoFragment.H3();
                } else {
                    trafficUsageClientInfoFragment.E3();
                }
            } else if (rawX < 0.0f && trafficUsageClientInfoFragment.N2()) {
                trafficUsageClientInfoFragment.w3(false);
            } else if (rawX > 0.0f && trafficUsageClientInfoFragment.O2()) {
                trafficUsageClientInfoFragment.x3(false);
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean r3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        if (motionEvent.getAction() == 0) {
            trafficUsageClientInfoFragment.f43260w = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX() - trafficUsageClientInfoFragment.f43260w;
            if (Math.abs(rawX) < trafficUsageClientInfoFragment.f43261x) {
                trafficUsageClientInfoFragment.Q2("download");
            } else if (rawX < 0.0f && trafficUsageClientInfoFragment.N2()) {
                trafficUsageClientInfoFragment.w3(false);
            } else if (rawX > 0.0f && trafficUsageClientInfoFragment.O2()) {
                trafficUsageClientInfoFragment.x3(false);
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean s3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view, MotionEvent motionEvent) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        if (motionEvent.getAction() == 1) {
            trafficUsageClientInfoFragment.Q2("upload");
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void t3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view) {
        f0.p(trafficUsageClientInfoFragment, "this$0");
        trafficUsageClientInfoFragment.O0(TrafficUsageSettingsActivity.class);
        trafficUsageClientInfoFragment.L2().y0();
    }

    /* access modifiers changed from: private */
    public static final void u3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/apps/feature/trafficusage/view/TrafficUsageClientInfoFragment", "initTopBarLayout$lambda$36", new Object[]{view}))) {
            f0.p(trafficUsageClientInfoFragment, "this$0");
            ((u9.c) trafficUsageClientInfoFragment.N0()).f51986t.setVisibility(8);
            trafficUsageClientInfoFragment.L2().F();
        }
    }

    /* access modifiers changed from: private */
    public final void v3() {
        ((u9.c) N0()).K.setVisibility(8);
        ((u9.c) N0()).f51984r.setVisibility(8);
        if (this.f43256s) {
            g3();
        } else {
            T2();
        }
        R2();
    }

    private final void w3(boolean z10) {
        this.f43263z = false;
        Calendar instance = Calendar.getInstance();
        TrafficUsageParams trafficUsageParams = this.f43259v;
        String str = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        if (f0.g("week", trafficUsageParams.getPeriodMode())) {
            TrafficUsageParams trafficUsageParams2 = this.f43259v;
            if (trafficUsageParams2 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams2 = null;
            }
            instance.setTimeInMillis(trafficUsageParams2.getStartDate());
            Calendar I = b7.b.I(instance, 7);
            I.set(11, 12);
            TrafficUsageParams trafficUsageParams3 = this.f43259v;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            trafficUsageParams3.setStartDate(I.getTimeInMillis());
            Calendar I2 = b7.b.I(instance, 13);
            I2.set(11, 12);
            TrafficUsageParams trafficUsageParams4 = this.f43259v;
            if (trafficUsageParams4 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams4 = null;
            }
            trafficUsageParams4.setEndDate(Long.valueOf(I2.getTimeInMillis()));
        } else {
            TrafficUsageParams trafficUsageParams5 = this.f43259v;
            if (trafficUsageParams5 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams5 = null;
            }
            instance.setTimeInMillis(trafficUsageParams5.getStartDate());
            Calendar I3 = b7.b.I(instance, 1);
            I3.set(11, 12);
            TrafficUsageParams trafficUsageParams6 = this.f43259v;
            if (trafficUsageParams6 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams6 = null;
            }
            trafficUsageParams6.setStartDate(I3.getTimeInMillis());
        }
        ((u9.c) N0()).f51973g.h(200);
        ((u9.c) N0()).f51973g.m(500);
        O3();
        M2();
        TrafficUsageClientViewModel L2 = L2();
        String str2 = this.f43253p;
        if (str2 == null) {
            f0.S("displayMode");
        } else {
            str = str2;
        }
        L2.C0(str, z10);
    }

    private final Bitmap x2(View view) {
        Bitmap createBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        f0.o(createBitmap, "createBitmap(view.measur… Bitmap.Config.ARGB_8888)");
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    private final void x3(boolean z10) {
        this.f43263z = false;
        Calendar instance = Calendar.getInstance();
        TrafficUsageParams trafficUsageParams = this.f43259v;
        String str = null;
        if (trafficUsageParams == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams = null;
        }
        if (f0.g("week", trafficUsageParams.getPeriodMode())) {
            TrafficUsageParams trafficUsageParams2 = this.f43259v;
            if (trafficUsageParams2 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams2 = null;
            }
            instance.setTimeInMillis(trafficUsageParams2.getStartDate());
            Calendar I = b7.b.I(instance, -7);
            I.set(11, 12);
            TrafficUsageParams trafficUsageParams3 = this.f43259v;
            if (trafficUsageParams3 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams3 = null;
            }
            trafficUsageParams3.setStartDate(I.getTimeInMillis());
            Calendar I2 = b7.b.I(instance, -1);
            I2.set(11, 12);
            TrafficUsageParams trafficUsageParams4 = this.f43259v;
            if (trafficUsageParams4 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams4 = null;
            }
            trafficUsageParams4.setEndDate(Long.valueOf(I2.getTimeInMillis()));
        } else {
            TrafficUsageParams trafficUsageParams5 = this.f43259v;
            if (trafficUsageParams5 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams5 = null;
            }
            instance.setTimeInMillis(trafficUsageParams5.getStartDate());
            Calendar I3 = b7.b.I(instance, -1);
            I3.set(11, 12);
            TrafficUsageParams trafficUsageParams6 = this.f43259v;
            if (trafficUsageParams6 == null) {
                f0.S("mTrafficUsageParams");
                trafficUsageParams6 = null;
            }
            trafficUsageParams6.setStartDate(I3.getTimeInMillis());
        }
        ((u9.c) N0()).f51973g.h(200);
        ((u9.c) N0()).f51973g.m(500);
        O3();
        M2();
        TrafficUsageClientViewModel L2 = L2();
        String str2 = this.f43253p;
        if (str2 == null) {
            f0.S("displayMode");
        } else {
            str = str2;
        }
        L2.C0(str, z10);
    }

    private final void y2(View view, View view2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    private final void y3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.f.mp_gc_count_type_total, 0, 2, (u) null));
        arrayList.add(new TPSimplePopupMenuItem(c.f.mp_gc_count_type_download, 0, 2, (u) null));
        arrayList.add(new TPSimplePopupMenuItem(c.f.mp_gc_count_type_upload, 0, 2, (u) null));
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        TextView textView = ((u9.c) N0()).f51971e;
        f0.o(textView, "viewBinding.clientNameTv");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(requireActivity, textView);
        FragmentActivity requireActivity2 = requireActivity();
        f0.o(requireActivity2, "requireActivity()");
        ListPopupWindow f10 = tPListPopupWindow.k(new TPSimplePopupAdapter(requireActivity2, arrayList)).l(d0.f9814b).o(new v(this)).f();
        f10.e(-getResources().getDimensionPixelSize(b.f.tpds_card_view_margin_horizontal));
        f10.a();
    }

    private final void z2() {
        L2().Y().j(getViewLifecycleOwner(), new z(new TrafficUsageClientInfoFragment$doSubscribeViewModel$1(this)));
        L2().g0().j(getViewLifecycleOwner(), new a0(new TrafficUsageClientInfoFragment$doSubscribeViewModel$2(this)));
        L2().H().j(getViewLifecycleOwner(), new b0(new TrafficUsageClientInfoFragment$doSubscribeViewModel$3(this)));
        L2().f0().j(getViewLifecycleOwner(), new c0(new TrafficUsageClientInfoFragment$doSubscribeViewModel$4(this)));
        L2().W().j(getViewLifecycleOwner(), new e0(new TrafficUsageClientInfoFragment$doSubscribeViewModel$5(this)));
        L2().b0().j(getViewLifecycleOwner(), new f0(new TrafficUsageClientInfoFragment$doSubscribeViewModel$6(this)));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void z3(com.tplink.apps.feature.trafficusage.view.TrafficUsageClientInfoFragment r0, android.widget.AdapterView r1, android.view.View r2, int r3, long r4) {
        /*
            java.lang.String r2 = "this$0"
            kotlin.jvm.internal.f0.p(r0, r2)
            java.lang.String r2 = "<anonymous parameter 0>"
            kotlin.jvm.internal.f0.p(r1, r2)
            if (r3 == 0) goto L_0x0025
            r1 = 1
            if (r3 == r1) goto L_0x001c
            r1 = 2
            if (r3 == r1) goto L_0x0013
            goto L_0x0037
        L_0x0013:
            com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter r1 = r0.f43252o
            com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean r1 = r1.m()
            java.lang.String r2 = "upload"
            goto L_0x002d
        L_0x001c:
            com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter r1 = r0.f43252o
            com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean r1 = r1.m()
            java.lang.String r2 = "download"
            goto L_0x002d
        L_0x0025:
            com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter r1 = r0.f43252o
            com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean r1 = r1.m()
            java.lang.String r2 = "all"
        L_0x002d:
            r0.M3(r2, r1)
            com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel r1 = r0.L2()
            r1.E0(r2)
        L_0x0037:
            com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel r1 = r0.L2()
            com.tplink.apps.data.trafficusage.model.DetailTrafficUsageBean r1 = r1.e0()
            if (r1 == 0) goto L_0x0061
            boolean r2 = r0.f43262y
            if (r2 == 0) goto L_0x004a
            java.util.ArrayList r1 = r1.getAppTrafficUsageList()
            goto L_0x004e
        L_0x004a:
            java.util.ArrayList r1 = r1.getCategoryTrafficUsageList()
        L_0x004e:
            com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter r2 = r0.f43252o
            if (r1 == 0) goto L_0x0053
            goto L_0x0058
        L_0x0053:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0058:
            java.util.List r1 = r0.H2(r1)
            java.lang.String r0 = r0.f43254q
            r2.s(r1, r0)
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.view.TrafficUsageClientInfoFragment.z3(com.tplink.apps.feature.trafficusage.view.TrafficUsageClientInfoFragment, android.widget.AdapterView, android.view.View, int, long):void");
    }

    public final void W2() {
        this.f43258u.set(11, 12);
        Bundle arguments = getArguments();
        if (arguments != null) {
            TrafficUsageParams trafficUsageParams = (TrafficUsageParams) arguments.getSerializable(D);
            if (trafficUsageParams == null) {
                trafficUsageParams = new TrafficUsageParams("day", this.f43258u.getTimeInMillis(), Long.valueOf(this.f43258u.getTimeInMillis()));
            }
            this.f43259v = trafficUsageParams;
            this.B = (TrafficUsageClientBean) arguments.getSerializable(E);
        }
        TrafficUsageParams trafficUsageParams2 = this.f43259v;
        if (trafficUsageParams2 == null) {
            f0.S("mTrafficUsageParams");
            trafficUsageParams2 = null;
        }
        this.f43253p = trafficUsageParams2.getPeriodMode();
        L2().n0();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        W2();
        this.f43255r = L2().i0();
        this.f43256s = L2().h0();
        v3();
        z2();
        O3();
        M2();
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menu.clear();
        menuInflater.inflate(c.e.mp_gc_menu_traffic_usage, menu);
        MenuItem findItem = menu.findItem(c.C0364c.mp_menu_traffic_usage_share);
        MenuItem findItem2 = menu.findItem(c.C0364c.mp_menu_traffic_usage_settings);
        MenuItem findItem3 = menu.findItem(c.C0364c.mp_menu_traffic_usage_share_only);
        if (findItem != null) {
            findItem.setVisible(false);
        }
        if (findItem2 != null) {
            findItem2.setVisible(false);
        }
        if (findItem3 != null) {
            findItem3.setVisible(true);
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
            if (this.f43256s) {
                A3();
            } else {
                C3();
            }
        } else if (menuItem.getItemId() == c.C0364c.mp_menu_traffic_usage_settings) {
            O0(TrafficUsageSettingsActivity.class);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w2 */
    public u9.c q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        u9.c c10 = u9.c.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
