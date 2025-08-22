package com.tplink.apps.feature.ecomode.advanced.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.m;
import com.github.mikephil.charting.formatter.h;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.i;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.adapter.EcoDeviceStatusAdapter;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import j7.d0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import m2.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 X2\u00020\u0001:\u0002YZB'\b\u0007\u0012\u0006\u00107\u001a\u000204\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010S\u0012\b\b\u0002\u0010U\u001a\u00020\u0007¢\u0006\u0004\bV\u0010WJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J&\u0010\u0018\u001a\u00020\u00172\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\u000e\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001eJ8\u0010&\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00072\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u000f2\b\b\u0002\u0010%\u001a\u00020\u000fJ'\u0010)\u001a\u00020\u00022\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00122\b\u0010(\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b)\u0010*J\u0016\u0010,\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0007J\u0016\u0010.\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010+\u001a\u00020-J\u0016\u00101\u001a\u00020\u00022\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\fJ\u000e\u00103\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0007R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u00105R\u0016\u0010?\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010&R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010FR:\u0010J\u001a&\u0012\f\u0012\n H*\u0004\u0018\u00010\u00070\u0007 H*\u0012\u0012\f\u0012\n H*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00120\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010IR\u0016\u0010L\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u00105R\u0016\u0010N\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u00105R\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006["}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/d1;", "V", "U", "N", "T", "", "xIndex", "", "S", "currentHour", "", "R", "currentTime", "", "is24Format", "O", "", "Lcom/github/mikephil/charting/data/Entry;", "entries", "colorId", "fillBg", "Lcom/github/mikephil/charting/data/LineDataSet;", "Q", "count", "P", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter$a;", "listener", "setOnDeviceClickListener", "Lcom/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView$b;", "setOnExpandStatusChangeListener", "status", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "ecoDevices", "ecoActiveDeviceCount", "showDivider", "isExpanded", "Z", "smartList", "maxData", "d0", "(Ljava/util/List;Ljava/lang/Integer;)V", "minute", "g0", "", "f0", "Lcom/tplink/apps/data/ecomode/advanced/model/d;", "periodList", "Y", "current", "X", "Landroid/content/Context;", "I", "Landroid/content/Context;", "context", "Lj7/d0;", "J", "Lj7/d0;", "mBinding", "K", "mStatus", "L", "mIsExpanded", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter;", "M", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter;", "mAdapter", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter$a;", "mListener", "Lcom/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView$b;", "mExpandedListener", "kotlin.jvm.PlatformType", "Ljava/util/List;", "mInitSmartList", "W", "mCurrentHour", "b1", "mCurrentMinute", "Lcom/tplink/apps/design/chart/i;", "i1", "Lcom/tplink/apps/design/chart/i;", "lineChatTouchHelper", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "v1", "a", "b", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoScheduleStatusView extends ConstraintLayout {
    public static final int E3 = 7;
    private static final int E4 = 60;
    private static sb.c G5 = null;
    private static final int M3 = 15;
    private static final int M4 = 1440;
    public static final int O2 = 2;
    private static final int S4 = 24;
    public static final int V1 = 24;
    public static final int V2 = 5;

    /* renamed from: b2  reason: collision with root package name */
    public static final float f30995b2 = 25.0f;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f30996i2 = 96;
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    public static final a f30997v1 = new a((u) null);

    /* renamed from: v2  reason: collision with root package name */
    public static final float f30998v2 = 16.0f;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f30999w2 = 9;

    /* renamed from: w3  reason: collision with root package name */
    public static final int f31000w3 = 6;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f31001x1 = 8;

    /* renamed from: x2  reason: collision with root package name */
    public static final float f31002x2 = 12.0f;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f31003y1 = 3;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f31004y2 = 4;
    /* access modifiers changed from: private */
    @NotNull
    public final Context I;
    @Nullable
    private d0 J;
    private int K;
    /* access modifiers changed from: private */
    public boolean L;
    @NotNull
    private EcoDeviceStatusAdapter M;
    /* access modifiers changed from: private */
    @Nullable
    public EcoDeviceStatusAdapter.a P;
    @Nullable
    private b Q;
    private List<Integer> S;
    private int W;

    /* renamed from: b1  reason: collision with root package name */
    private int f31005b1;
    @Nullable

    /* renamed from: i1  reason: collision with root package name */
    private i f31006i1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView$a;", "", "", "DAY_TO_HOUR", "I", "DAY_TO_MINUTE", "HOUR_TO_MINUTE", "", "NUM_12", "F", "NUM_16", "NUM_2", "NUM_24", "NUM_25", "NUM_3", "NUM_4", "NUM_5", "NUM_6", "NUM_7", "NUM_8", "NUM_9", "NUM_96", "ONE_MOMENT_TO_MINUTE", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView$b;", "", "", "expanded", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(boolean z10);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView$c", "Lcom/tplink/apps/design/chart/i$b;", "", "index", "", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements i.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LineChart f31007a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ EcoScheduleStatusView f31008b;

        c(LineChart lineChart, EcoScheduleStatusView ecoScheduleStatusView) {
            this.f31007a = lineChart;
            this.f31008b = ecoScheduleStatusView;
        }

        @NotNull
        public String a(int i10) {
            int i11;
            Context context;
            int d10 = (int) ((f) ((m) this.f31007a.getData()).q().get(0)).w(i10).d();
            if (d10 == 0) {
                context = this.f31008b.I;
                i11 = c.h.mp_ad_eco_mode_accessibility_not_in_smart_eco_mode;
            } else if (d10 == 1) {
                context = this.f31008b.I;
                i11 = c.h.mp_ad_eco_mode_accessibility_low_eco_level;
            } else if (d10 != 2) {
                context = this.f31008b.I;
                i11 = c.h.mp_ad_eco_mode_accessibility_high_eco_level;
            } else {
                context = this.f31008b.I;
                i11 = c.h.mp_ad_eco_mode_accessibility_medium_eco_level;
            }
            String string = context.getString(i11);
            f0.o(string, "when (level) {\n         …                        }");
            String string2 = this.f31008b.I.getString(c.h.mp_ad_eco_mode_accessibility_time_to_time, new Object[]{this.f31008b.S(i10), this.f31008b.S(i10 + 1)});
            f0.o(string2, "context.getString(\n     …                        )");
            if (i10 == 0) {
                String string3 = this.f31008b.I.getString(c.h.mp_ad_eco_mode_accessibility_x_is_time_y_is_eco_level);
                f0.o(string3, "context.getString(R.stri…x_is_time_y_is_eco_level)");
                return g.u(new String[]{string2, string, string3}, (Boolean) null, 2, (Object) null);
            }
            return g.u(new String[]{string2, string}, (Boolean) null, 2, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView$d", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter$a;", "", "deviceId", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements EcoDeviceStatusAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoScheduleStatusView f31009a;

        d(EcoScheduleStatusView ecoScheduleStatusView) {
            this.f31009a = ecoScheduleStatusView;
        }

        public void a(@Nullable String str) {
            EcoDeviceStatusAdapter.a L = this.f31009a.P;
            if (L != null) {
                L.a(str);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView$e", "Lcom/github/mikephil/charting/formatter/h;", "", "value", "", "h", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class e extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f31010c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ List<String> f31011d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ EcoScheduleStatusView f31012e;

        e(float f10, List<String> list, EcoScheduleStatusView ecoScheduleStatusView) {
            this.f31010c = f10;
            this.f31011d = list;
            this.f31012e = ecoScheduleStatusView;
        }

        @NotNull
        public String h(float f10) {
            List list;
            int i10;
            Object obj;
            float f11 = this.f31010c;
            boolean z10 = true;
            if (f10 == f11) {
                obj = this.f31011d.get(0);
            } else {
                if (f10 == ((float) 12) + f11) {
                    obj = this.f31011d.get(1);
                } else {
                    if (f10 == ((float) 24) + f11) {
                        list = this.f31011d;
                        i10 = 2;
                    } else {
                        if (f10 == ((float) 36) + f11) {
                            list = this.f31011d;
                            i10 = 3;
                        } else {
                            if (f10 == ((float) 48) + f11) {
                                list = this.f31011d;
                                i10 = 4;
                            } else {
                                if (f10 == ((float) 60) + f11) {
                                    list = this.f31011d;
                                    i10 = 5;
                                } else {
                                    if (f10 == ((float) 72) + f11) {
                                        list = this.f31011d;
                                        i10 = 6;
                                    } else {
                                        if (f10 == f11 + ((float) 84)) {
                                            list = this.f31011d;
                                            i10 = 7;
                                        } else {
                                            if (f10 != 96.0f) {
                                                z10 = false;
                                            }
                                            if (!z10) {
                                                return "";
                                            }
                                            String string = this.f31012e.I.getString(c.h.mp_ad_common_now);
                                            f0.o(string, "{\n                      …                        }");
                                            return string;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    obj = list.get(i10);
                }
            }
            return (String) obj;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EcoScheduleStatusView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EcoScheduleStatusView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EcoScheduleStatusView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.I = context;
        this.K = 3;
        this.M = new EcoDeviceStatusAdapter(new ArrayList(), context);
        this.S = Collections.nCopies(96, 0);
        this.J = d0.a(LayoutInflater.from(context).inflate(c.f.mp_ad_layout_schedule_status, this));
        V();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EcoScheduleStatusView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void N() {
        View view;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        int i10 = 0;
        if (this.L) {
            d0 d0Var = this.J;
            if (!(d0Var == null || (textView4 = d0Var.f33307h) == null)) {
                textView4.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.f.mp_svg_arrow_down, 0);
            }
            d0 d0Var2 = this.J;
            if (!(d0Var2 == null || (textView3 = d0Var2.f33307h) == null)) {
                textView3.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.f.mp_svg_arrow_down, 0);
            }
        } else {
            d0 d0Var3 = this.J;
            if (!(d0Var3 == null || (textView2 = d0Var3.f33307h) == null)) {
                textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.f.mp_svg_arrow_end, 0);
            }
            d0 d0Var4 = this.J;
            if (!(d0Var4 == null || (textView = d0Var4.f33307h) == null)) {
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.f.mp_svg_arrow_end, 0);
            }
            i10 = 8;
        }
        d0 d0Var5 = this.J;
        View view2 = d0Var5 != null ? d0Var5.f33303d : null;
        if (view2 != null) {
            view2.setVisibility(i10);
        }
        int i11 = this.K;
        if (i11 != 2) {
            if (i11 != 3) {
                if (i11 == 4) {
                    d0 d0Var6 = this.J;
                    if (d0Var6 != null) {
                        view = d0Var6.f33305f;
                        view.setVisibility(i10);
                    }
                    return;
                } else if (i11 != 5) {
                    if (i11 != 6) {
                        d0 d0Var7 = this.J;
                        if (d0Var7 != null) {
                            d0Var7.f33302c.setVisibility(8);
                            d0Var7.f33301b.setVisibility(8);
                            d0Var7.f33306g.setVisibility(8);
                            d0Var7.f33305f.setVisibility(8);
                            return;
                        }
                        return;
                    }
                }
            }
            d0 d0Var8 = this.J;
            if (d0Var8 != null) {
                d0Var8.f33302c.setVisibility(i10);
                view = d0Var8.f33301b;
                view.setVisibility(i10);
            }
            return;
        }
        d0 d0Var9 = this.J;
        if (d0Var9 != null) {
            view = d0Var9.f33306g;
            view.setVisibility(i10);
        }
    }

    private final String O(int i10, boolean z10) {
        String str;
        if (z10) {
            return String.valueOf(i10);
        }
        if (i10 == 0) {
            str = this.I.getString(c.h.mp_ad_no_blank_am, new Object[]{"12"});
        } else if (i10 == 12) {
            str = this.I.getString(c.h.mp_ad_no_blank_pm, new Object[]{"12"});
        } else {
            Context context = this.I;
            if (i10 > 12) {
                str = context.getString(c.h.mp_ad_no_blank_pm, new Object[]{String.valueOf(i10 - 12)});
            } else {
                str = context.getString(c.h.mp_ad_no_blank_am, new Object[]{String.valueOf(i10)});
            }
        }
        f0.o(str, "when {\n            curre…ime.toString())\n        }");
        return str;
    }

    private final String P(int i10) {
        String str;
        String str2;
        if (i10 == 0) {
            str = this.I.getString(c.h.mp_ad_eco_mode_no_device_active);
            str2 = "context.getString(R.stri…co_mode_no_device_active)";
        } else if (i10 != 1) {
            str = this.I.getString(c.h.mp_ad_eco_mode_multiple_device_active, new Object[]{Integer.valueOf(i10)});
            str2 = "context.getString(R.stri…ple_device_active, count)";
        } else {
            str = this.I.getString(c.h.mp_ad_eco_mode_one_device_active);
            str2 = "context.getString(R.stri…o_mode_one_device_active)";
        }
        f0.o(str, str2);
        return str;
    }

    private final LineDataSet Q(List<? extends Entry> list, int i10, int i11) {
        LineDataSet lineDataSet = new LineDataSet(list, "");
        lineDataSet.v2(false);
        lineDataSet.x2(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.e2(1.0f);
        lineDataSet.w1(ContextCompat.getColor(this.I, i10));
        lineDataSet.d2(ContextCompat.getDrawable(this.I, i11));
        lineDataSet.M0(true);
        lineDataSet.W(false);
        lineDataSet.W1(false);
        return lineDataSet;
    }

    private final List<String> R(int i10) {
        boolean h10 = PlatformUtils.h(this.I);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 9; i11++) {
            arrayList.add(O(((i11 * 3) + i10) % 24, h10));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final String S(int i10) {
        int i11 = (((this.W * 60) + 1440) + this.f31005b1) - ((96 - i10) * 15);
        String v10 = b7.b.v(this.I, (((i11 / 60) % 24) * 60) + (i11 % 60));
        f0.o(v10, "formatMinuteToHHmmWithUn…UR_TO_MINUTE + minOfHour)");
        return v10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0032, code lost:
        r0 = r0.f33302c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void T() {
        /*
            r9 = this;
            j7.d0 r0 = r9.J
            r1 = 1098907648(0x41800000, float:16.0)
            r2 = 0
            if (r0 == 0) goto L_0x002d
            com.github.mikephil.charting.charts.LineChart r0 = r0.f33302c
            if (r0 == 0) goto L_0x002d
            r0.setDrawBorders(r2)
            com.github.mikephil.charting.components.Legend r3 = r0.getLegend()
            r3.g(r2)
            com.github.mikephil.charting.components.c r3 = r0.getDescription()
            r3.g(r2)
            r0.setDoubleTapToZoomEnabled(r2)
            r0.setPinchZoom(r2)
            r3 = 1103626240(0x41c80000, float:25.0)
            r0.setExtraBottomOffset(r3)
            r0.setExtraLeftOffset(r1)
            r0.setExtraRightOffset(r1)
        L_0x002d:
            j7.d0 r0 = r9.J
            r3 = 0
            if (r0 == 0) goto L_0x003b
            com.github.mikephil.charting.charts.LineChart r0 = r0.f33302c
            if (r0 == 0) goto L_0x003b
            com.github.mikephil.charting.components.XAxis r0 = r0.getXAxis()
            goto L_0x003c
        L_0x003b:
            r0 = r3
        L_0x003c:
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L_0x007b
            com.github.mikephil.charting.components.XAxis$XAxisPosition r6 = com.github.mikephil.charting.components.XAxis.XAxisPosition.BOTTOM
            r0.A0(r6)
            r6 = 1065353216(0x3f800000, float:1.0)
            r0.a0(r6)
            r0.h0(r2)
            r0.l0(r6)
            r0.e0(r5)
            r6 = 25
            r0.r0(r6, r4)
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.Context r7 = r9.I
            android.content.res.Resources$Theme r7 = r7.getTheme()
            if (r7 == 0) goto L_0x006b
            r8 = 16842808(0x1010038, float:2.3693715E-38)
            r7.resolveAttribute(r8, r6, r4)
        L_0x006b:
            android.content.Context r7 = r9.I
            int r6 = r6.resourceId
            int r6 = androidx.core.content.ContextCompat.getColor(r7, r6)
            r0.h(r6)
            r6 = 1094713344(0x41400000, float:12.0)
            r0.i(r6)
        L_0x007b:
            j7.d0 r0 = r9.J
            if (r0 == 0) goto L_0x0087
            com.github.mikephil.charting.charts.LineChart r0 = r0.f33302c
            if (r0 == 0) goto L_0x0087
            com.github.mikephil.charting.components.YAxis r3 = r0.getAxisLeft()
        L_0x0087:
            if (r3 == 0) goto L_0x00a0
            r3.e0(r5)
            r3.h0(r2)
            float r0 = com.tplink.apps.design.chart.g.e(r1)
            float r1 = com.tplink.apps.design.chart.g.e(r1)
            r3.r(r0, r1, r5)
            r3.g0(r2)
            r3.j0(r2)
        L_0x00a0:
            j7.d0 r0 = r9.J
            if (r0 == 0) goto L_0x00b1
            com.github.mikephil.charting.charts.LineChart r0 = r0.f33302c
            if (r0 == 0) goto L_0x00b1
            com.github.mikephil.charting.components.YAxis r0 = r0.getAxisRight()
            if (r0 == 0) goto L_0x00b1
            r0.g(r2)
        L_0x00b1:
            java.util.List<java.lang.Integer> r0 = r9.S
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r9.d0(r0, r1)
            j7.d0 r0 = r9.J
            if (r0 == 0) goto L_0x00d4
            com.github.mikephil.charting.charts.LineChart r0 = r0.f33302c
            if (r0 == 0) goto L_0x00d4
            com.tplink.apps.design.chart.i r1 = new com.tplink.apps.design.chart.i
            com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView$c r2 = new com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView$c
            r2.<init>(r0, r9)
            r1.<init>(r0, r2)
            r9.f31006i1 = r1
            androidx.core.view.ViewCompat.B1(r0, r1)
            androidx.core.view.ViewCompat.R1(r0, r4)
        L_0x00d4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView.T():void");
    }

    private final void U() {
        TextView textView;
        d0 d0Var = this.J;
        if (d0Var != null && (textView = d0Var.f33307h) != null) {
            g.g(textView).r(new EcoScheduleStatusView$initTalkBack$1$1(this, textView)).h(new EcoScheduleStatusView$initTalkBack$1$2(this));
        }
    }

    private final void V() {
        d0 d0Var = this.J;
        if (d0Var != null) {
            d0Var.f33307h.setOnClickListener(new e(this));
            d0Var.f33305f.setAdapter(this.M);
            TextView textView = d0Var.f33307h;
            int i10 = c.f.mp_svg_arrow_down;
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, i10, 0);
            d0Var.f33307h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, i10, 0);
        }
        T();
        U();
    }

    /* access modifiers changed from: private */
    public static final void W(EcoScheduleStatusView ecoScheduleStatusView, View view) {
        if (G5 == null) {
            G5 = new sb.c();
        }
        if (!G5.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView", "initView$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(ecoScheduleStatusView, "this$0");
            boolean z10 = !ecoScheduleStatusView.L;
            ecoScheduleStatusView.L = z10;
            b bVar = ecoScheduleStatusView.Q;
            if (bVar != null) {
                bVar.a(z10);
            }
            ecoScheduleStatusView.N();
        }
    }

    public static /* synthetic */ void a0(EcoScheduleStatusView ecoScheduleStatusView, int i10, List list, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = true;
        }
        ecoScheduleStatusView.Z(i10, list, i11, z10, z11);
    }

    /* access modifiers changed from: private */
    public static final void b0(EcoScheduleStatusView ecoScheduleStatusView, View view) {
        if (G5 == null) {
            G5 = new sb.c();
        }
        if (!G5.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView", "updateEcoStatus$lambda$17$lambda$15", new Object[]{view}))) {
            f0.p(ecoScheduleStatusView, "this$0");
            boolean z10 = !ecoScheduleStatusView.L;
            ecoScheduleStatusView.L = z10;
            b bVar = ecoScheduleStatusView.Q;
            if (bVar != null) {
                bVar.a(z10);
            }
            ecoScheduleStatusView.N();
        }
    }

    /* access modifiers changed from: private */
    public static final void c0(View view) {
        if (G5 == null) {
            G5 = new sb.c();
        }
        G5.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView", "updateEcoStatus$lambda$17$lambda$16", new Object[]{view}));
    }

    /* access modifiers changed from: private */
    public static final void e0(EcoScheduleStatusView ecoScheduleStatusView) {
        f0.p(ecoScheduleStatusView, "this$0");
        i iVar = ecoScheduleStatusView.f31006i1;
        if (iVar != null) {
            i.I0(iVar, 0, 1, (Object) null);
        }
    }

    public final void X(int i10) {
        EcoModePowerSavedView ecoModePowerSavedView;
        d0 d0Var = this.J;
        if (d0Var != null && (ecoModePowerSavedView = d0Var.f33306g) != null) {
            ecoModePowerSavedView.m(i10);
        }
    }

    public final void Y(@Nullable List<com.tplink.apps.data.ecomode.advanced.model.d> list) {
        EcoModePowerSavedView ecoModePowerSavedView;
        d0 d0Var = this.J;
        if (d0Var != null && (ecoModePowerSavedView = d0Var.f33306g) != null) {
            ecoModePowerSavedView.n(list, true);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Z(int r4, @org.jetbrains.annotations.Nullable java.util.List<com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem> r5, int r6, boolean r7, boolean r8) {
        /*
            r3 = this;
            r3.K = r4
            r0 = 3
            r1 = 0
            r2 = 8
            if (r0 == r4) goto L_0x007b
            r0 = 5
            if (r0 != r4) goto L_0x000c
            goto L_0x007b
        L_0x000c:
            r0 = 2
            if (r0 == r4) goto L_0x0056
            r0 = 6
            if (r0 != r4) goto L_0x0013
            goto L_0x0056
        L_0x0013:
            r0 = 4
            if (r0 != r4) goto L_0x00a4
            j7.d0 r4 = r3.J
            if (r4 == 0) goto L_0x00a4
            android.widget.TextView r0 = r4.f33308i
            java.lang.String r6 = r3.P(r6)
            r0.setText(r6)
            android.widget.TextView r6 = r4.f33308i
            r6.setVisibility(r1)
            android.widget.TextView r6 = r4.f33307h
            r6.setVisibility(r2)
            com.github.mikephil.charting.charts.LineChart r6 = r4.f33302c
            r6.setVisibility(r2)
            android.widget.TextView r6 = r4.f33301b
            r6.setVisibility(r2)
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r6 = r4.f33306g
            r6.setVisibility(r2)
            androidx.recyclerview.widget.RecyclerView r4 = r4.f33305f
            r4.setVisibility(r1)
            if (r5 == 0) goto L_0x0046
            kotlin.collections.y.k0(r5)
        L_0x0046:
            com.tplink.apps.feature.ecomode.advanced.adapter.EcoDeviceStatusAdapter r4 = r3.M
            r4.j(r5)
            com.tplink.apps.feature.ecomode.advanced.adapter.EcoDeviceStatusAdapter r4 = r3.M
            com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView$d r5 = new com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView$d
            r5.<init>(r3)
            r4.i(r5)
            goto L_0x00a4
        L_0x0056:
            j7.d0 r4 = r3.J
            if (r4 == 0) goto L_0x00a4
            android.widget.TextView r5 = r4.f33307h
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_status_schedule
            r5.setText(r6)
            android.widget.TextView r5 = r4.f33308i
            r5.setVisibility(r2)
            android.widget.TextView r5 = r4.f33307h
            r5.setVisibility(r1)
            com.github.mikephil.charting.charts.LineChart r5 = r4.f33302c
            r5.setVisibility(r2)
            android.widget.TextView r5 = r4.f33301b
            r5.setVisibility(r2)
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r5 = r4.f33306g
            r5.setVisibility(r1)
            goto L_0x009f
        L_0x007b:
            j7.d0 r4 = r3.J
            if (r4 == 0) goto L_0x00a4
            android.widget.TextView r5 = r4.f33307h
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_status
            r5.setText(r6)
            android.widget.TextView r5 = r4.f33308i
            r5.setVisibility(r2)
            android.widget.TextView r5 = r4.f33307h
            r5.setVisibility(r1)
            com.github.mikephil.charting.charts.LineChart r5 = r4.f33302c
            r5.setVisibility(r1)
            android.widget.TextView r5 = r4.f33301b
            r5.setVisibility(r1)
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r5 = r4.f33306g
            r5.setVisibility(r2)
        L_0x009f:
            androidx.recyclerview.widget.RecyclerView r4 = r4.f33305f
            r4.setVisibility(r2)
        L_0x00a4:
            j7.d0 r4 = r3.J
            if (r4 == 0) goto L_0x00ce
            com.tplink.design.divider.MaterialDivider r5 = r4.f33304e
            if (r7 == 0) goto L_0x00bc
            r5.setVisibility(r1)
            r3.L = r8
            r3.N()
            android.widget.TextView r4 = r4.f33307h
            com.tplink.apps.feature.ecomode.advanced.widget.b r5 = new com.tplink.apps.feature.ecomode.advanced.widget.b
            r5.<init>(r3)
            goto L_0x00cb
        L_0x00bc:
            r5.setVisibility(r2)
            android.widget.TextView r5 = r4.f33307h
            r5.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r1, r1, r1)
            android.widget.TextView r4 = r4.f33307h
            com.tplink.apps.feature.ecomode.advanced.widget.c r5 = new com.tplink.apps.feature.ecomode.advanced.widget.c
            r5.<init>()
        L_0x00cb:
            r4.setOnClickListener(r5)
        L_0x00ce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView.Z(int, java.util.List, int, boolean, boolean):void");
    }

    public final void d0(@Nullable List<Integer> list, @Nullable Integer num) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                arrayList.add(new Entry((float) i11, (float) list.get(i10).intValue()));
                i10 = i11;
            }
            m mVar = new m(Q(arrayList, c.b.mp_ad_color_eco_green, c.d.mp_ad_shape_eco_linechart_fill_bg));
            d0 d0Var = this.J;
            if (d0Var != null) {
                if (num != null && num.intValue() > 0) {
                    d0Var.f33302c.getAxisLeft().h0(true);
                    d0Var.f33302c.getAxisLeft().c0((float) num.intValue());
                    d0Var.f33302c.getAxisLeft().r0(num.intValue() + 1, true);
                }
                d0Var.f33302c.setData(mVar);
                d0Var.f33302c.h(500);
                d0Var.f33302c.invalidate();
                d0Var.f33302c.post(new d(this));
            }
        }
    }

    public final void f0(int i10, float f10) {
        LineChart lineChart;
        d0 d0Var = this.J;
        if (d0Var != null && (lineChart = d0Var.f33302c) != null) {
            lineChart.getXAxis().u0(new e(f10, R(i10), this));
            lineChart.invalidate();
        }
    }

    public final void g0(int i10, int i11) {
        this.W = i10;
        this.f31005b1 = i11 - (i11 % 15);
    }

    public final void setOnDeviceClickListener(@NotNull EcoDeviceStatusAdapter.a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.P = aVar;
    }

    public final void setOnExpandStatusChangeListener(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.Q = bVar;
    }
}
