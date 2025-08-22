package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerPeriodSetFragment;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoTimeSyncViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import j7.a0;
import j7.b0;
import j7.l;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010\n\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0018\n\u0002\b\t\b\u0007\u0018\u0000 P2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002QRB\u0007¢\u0006\u0004\bN\u0010OJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\f\u0010\u0006\u001a\u00020\u0003*\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J2\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u001c\u0010\u0019\u001a\u00020\f2\n\u0010\u0017\u001a\u00060\u0015R\u00020\u00162\u0006\u0010\u0018\u001a\u00020\fH\u0002J\b\u0010\u001a\u001a\u00020\u0003H\u0002J\b\u0010\u001b\u001a\u00020\u0003H\u0002J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\fH\u0002J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J\b\u0010 \u001a\u00020\u0003H\u0002J\u0018\u0010$\u001a\u00020\u000f2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0002J\u0016\u0010%\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J\u0016\u0010'\u001a\u00020\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0!H\u0002J\u0010\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\fH\u0002J\b\u0010*\u001a\u00020\u0003H\u0002J\b\u0010+\u001a\u00020\u0003H\u0002J$\u00102\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u000100H\u0014J\u0012\u00103\u001a\u00020\u00032\b\u00101\u001a\u0004\u0018\u000100H\u0014R\u001b\u00109\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0002¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006S"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/l;", "Lkotlin/d1;", "k2", "Lcom/tplink/design/list/TPTwoLineItemView;", "B2", "j2", "Landroid/text/SpannableStringBuilder;", "c2", "Landroid/content/Context;", "context", "", "resourceId", "iconResourceId", "", "formatData", "Lcom/tplink/apps/extensions/spannable/a$c;", "listener", "a2", "e2", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "attrResId", "b2", "E2", "I2", "dataSource", "C2", "type", "A2", "O2", "", "", "editOffTime", "Y1", "Z1", "newSelectTimes", "g2", "index", "f2", "D2", "X1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "W1", "l1", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "o", "Lkotlin/p;", "h2", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "syncViewModel", "Lj7/b0;", "p", "Lj7/b0;", "weekdayBinding", "Lj7/a0;", "q", "Lj7/a0;", "customBinding", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "r", "i2", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "s", "Ljava/lang/String;", "defaultMode", "", "t", "[Z", "selectTimes", "<init>", "()V", "u", "a", "b", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoGuideScheduleTimeFragment extends Hilt_EcoGuideScheduleTimeFragment<l> {
    public static final int A = 4;
    public static final int B = 6;
    public static final int C = 12;
    public static final int D = 30;
    private static final int E = 60;
    private static sb.c F = null;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f30376u = new a((u) null);

    /* renamed from: v  reason: collision with root package name */
    public static final int f30377v = 48;

    /* renamed from: w  reason: collision with root package name */
    public static final int f30378w = 5;

    /* renamed from: x  reason: collision with root package name */
    public static final int f30379x = 7;

    /* renamed from: y  reason: collision with root package name */
    public static final int f30380y = 8;

    /* renamed from: z  reason: collision with root package name */
    public static final int f30381z = 2;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30382o = FragmentViewModelLazyKt.h(this, n0.d(EcoTimeSyncViewModel.class), new EcoGuideScheduleTimeFragment$special$$inlined$activityViewModels$default$1(this), new EcoGuideScheduleTimeFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoGuideScheduleTimeFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private b0 f30383p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private a0 f30384q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final p f30385r = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoGuideScheduleTimeFragment$special$$inlined$activityViewModels$default$4(this), new EcoGuideScheduleTimeFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new EcoGuideScheduleTimeFragment$special$$inlined$activityViewModels$default$6(this));
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private String f30386s = "daily";
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final boolean[] f30387t = new boolean[48];

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment$a;", "", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment;", "a", "", "COL_SIZE", "I", "HOUR_TO_MINUTE", "MAX_COL", "MAX_LINE", "MAX_SIZE", "NUM_FOUR", "NUM_THIRTY", "NUM_TWELVE", "NUM_TWO", "TIME_SIZE", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final EcoGuideScheduleTimeFragment a() {
            return new EcoGuideScheduleTimeFragment();
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ2\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016JP\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment$b;", "Landroid/text/style/ImageSpan;", "Landroid/graphics/Paint;", "paint", "", "text", "", "start", "end", "Landroid/graphics/Paint$FontMetricsInt;", "fm", "getSize", "Landroid/graphics/Canvas;", "canvas", "", "x", "top", "y", "bottom", "Lkotlin/d1;", "draw", "a", "I", "tintColor", "Landroid/content/Context;", "context", "resourceId", "<init>", "(Landroid/content/Context;II)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ImageSpan {
        @ColorInt

        /* renamed from: a  reason: collision with root package name */
        private final int f30388a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull Context context, int i10, int i11) {
            super(context, i10);
            f0.p(context, "context");
            this.f30388a = i11;
        }

        public void draw(@NotNull Canvas canvas, @NotNull CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @NotNull Paint paint) {
            f0.p(canvas, "canvas");
            f0.p(charSequence, e.f16351i);
            f0.p(paint, "paint");
            Drawable drawable = getDrawable();
            int i15 = this.f30388a;
            if (i15 != 0) {
                drawable.setTint(i15);
            }
            canvas.save();
            canvas.translate(f10, (float) ((((i14 - i12) - drawable.getBounds().bottom) / 2) + i12));
            drawable.draw(canvas);
            canvas.restore();
        }

        public int getSize(@NotNull Paint paint, @NotNull CharSequence charSequence, int i10, int i11, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            f0.p(paint, "paint");
            f0.p(charSequence, e.f16351i);
            Rect bounds = getDrawable().getBounds();
            f0.o(bounds, "d.bounds");
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                int i12 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                int i13 = (bounds.bottom - bounds.top) / 2;
                int i14 = i12 / 4;
                int i15 = i13 - i14;
                int i16 = -(i13 + i14);
                fontMetricsInt.ascent = i16;
                fontMetricsInt.top = i16;
                fontMetricsInt.bottom = i15;
                fontMetricsInt.descent = i15;
            }
            return bounds.right;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment$c", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends a.d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ a.c f30389e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a.c cVar, int i10, int i11) {
            super(i10, i11, true);
            this.f30389e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f30389e.onClick(view);
        }
    }

    private final void A2(String str) {
        int i10 = 0;
        PowerModeBean powerModeBean = null;
        if (f0.g("daily", str)) {
            ((l) N0()).f33429h.setEndIcon(c.f.mp_svg_hook);
            ((l) N0()).f33429h.setSelected(true);
        } else {
            ((l) N0()).f33429h.setEndIcon((Drawable) null);
            ((l) N0()).f33429h.setSelected(false);
        }
        if (f0.g("workday", str)) {
            ((l) N0()).f33431j.setEndIcon(c.f.mp_svg_hook);
            ((l) N0()).f33431j.setSelected(true);
        } else {
            ((l) N0()).f33431j.setEndIcon((Drawable) null);
            ((l) N0()).f33431j.setSelected(false);
        }
        if (f0.g("custom", str)) {
            ((l) N0()).f33427f.setEndIcon(c.f.mp_svg_hook);
            ((l) N0()).f33427f.setSelected(true);
        } else {
            ((l) N0()).f33427f.setEndIcon((Drawable) null);
            ((l) N0()).f33427f.setSelected(false);
        }
        ((l) N0()).f33425d.setVisibility(f0.g("daily", str) ? 0 : 8);
        b0 b0Var = this.f30383p;
        ConstraintLayout b10 = b0Var != null ? b0Var.getRoot() : null;
        if (b10 != null) {
            b10.setVisibility(f0.g("workday", str) ? 0 : 8);
        }
        a0 a0Var = this.f30384q;
        TPConstraintCardView b11 = a0Var != null ? a0Var.getRoot() : null;
        if (b11 != null) {
            if (!f0.g("custom", str)) {
                i10 = 8;
            }
            b11.setVisibility(i10);
        }
        if (i2().z1() == null) {
            i2().P1().setScheduleMode(str);
        } else {
            EcoModeDeviceItem i12 = i2().i1();
            if (i12 != null) {
                powerModeBean = i12.getPowerMode();
            }
            if (powerModeBean != null) {
                powerModeBean.setScheduleMode(str);
            }
        }
        X1();
    }

    private final void B2(TPTwoLineItemView tPTwoLineItemView) {
        g.g(tPTwoLineItemView).r(new EcoGuideScheduleTimeFragment$replaceTo$1(tPTwoLineItemView, this));
    }

    private final void C2(int i10) {
        EcoGuidePowerPeriodSetFragment b10 = EcoGuidePowerPeriodSetFragment.a.b(EcoGuidePowerPeriodSetFragment.f30373w3, i10, (String) null, 2, (Object) null);
        if (i2().z1() != null) {
            Bundle bundle = new Bundle();
            bundle.putString("device_id", i2().z1());
            b10.setArguments(bundle);
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        b10.show(childFragmentManager, EcoGuidePowerPeriodSetFragment.class.getName());
    }

    private final void D2() {
        PowerModeBean powerMode;
        Byte workdayConfig;
        if (i2().z1() == null) {
            workdayConfig = i2().P1().getWorkdayConfig();
            if (workdayConfig == null) {
                return;
            }
        } else {
            EcoModeDeviceItem i12 = i2().i1();
            if (i12 == null || (powerMode = i12.getPowerMode()) == null || (workdayConfig = powerMode.getWorkdayConfig()) == null) {
                return;
            }
        }
        EcoGuideAdvancedWorkdayEditFragment a10 = EcoGuideAdvancedWorkdayEditFragment.f30331y2.a(workdayConfig.byteValue());
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, EcoGuideAdvancedWorkdayEditFragment.class.getName());
    }

    private final void E2() {
        new x2.b(requireContext()).m(c.h.mp_ad_eco_mode_adjust_non_schedule).B(c.h.mp_ad_eco_mode_turn_off, new n1(this)).r(c.h.mp_ad_eco_mode_smart, new o1(this)).u(c.k.common_cancel, new q1()).O();
    }

    /* access modifiers changed from: private */
    public static final void F2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoGuideScheduleTimeFragment, "this$0");
        ecoGuideScheduleTimeFragment.i2().P1().setBeyondScheduleMode("off");
        ((l) ecoGuideScheduleTimeFragment.N0()).f33428g.setText(ecoGuideScheduleTimeFragment.c2());
    }

    /* access modifiers changed from: private */
    public static final void G2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoGuideScheduleTimeFragment, "this$0");
        ecoGuideScheduleTimeFragment.i2().P1().setBeyondScheduleMode("auto");
        ((l) ecoGuideScheduleTimeFragment.N0()).f33428g.setText(ecoGuideScheduleTimeFragment.c2());
    }

    /* access modifiers changed from: private */
    public static final void H2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void I2() {
        new x2.b(requireContext()).m(c.h.mp_ad_eco_mode_switch_to_always).B(c.k.common_continue, new s1(this)).r(c.k.common_cancel, new t1()).O();
    }

    /* access modifiers changed from: private */
    public static final void J2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoGuideScheduleTimeFragment, "this$0");
        ecoGuideScheduleTimeFragment.A2("always");
        ecoGuideScheduleTimeFragment.i2().G0();
        ((l) ecoGuideScheduleTimeFragment.N0()).f33423b.setInProgress(true);
    }

    /* access modifiers changed from: private */
    public static final void K2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void L2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void N2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void O2() {
        PowerModeBean powerModeBean;
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        TPTwoLineItemView tPTwoLineItemView3;
        TPTwoLineItemView tPTwoLineItemView4;
        TPTwoLineItemView tPTwoLineItemView5;
        TPTwoLineItemView tPTwoLineItemView6;
        TPTwoLineItemView tPTwoLineItemView7;
        TPTwoLineItemView tPTwoLineItemView8;
        TPTwoLineItemView tPTwoLineItemView9;
        if (i2().z1() == null) {
            powerModeBean = i2().P1();
        } else {
            EcoModeDeviceItem i12 = i2().i1();
            if (i12 == null || (powerModeBean = i12.getPowerMode()) == null) {
                powerModeBean = new PowerModeBean();
            }
        }
        ((l) N0()).f33426e.setContentText(Y1(powerModeBean.getDailyTime()));
        b0 b0Var = this.f30383p;
        if (!(b0Var == null || (tPTwoLineItemView9 = b0Var.f33271c) == null)) {
            tPTwoLineItemView9.setContentText(Y1(powerModeBean.getWorkdayTime()));
        }
        b0 b0Var2 = this.f30383p;
        if (!(b0Var2 == null || (tPTwoLineItemView8 = b0Var2.f33273e) == null)) {
            tPTwoLineItemView8.setContentText(Y1(powerModeBean.getWeekendTime()));
        }
        a0 a0Var = this.f30384q;
        if (!(a0Var == null || (tPTwoLineItemView7 = a0Var.f33239f) == null)) {
            tPTwoLineItemView7.setContentText(Y1(powerModeBean.getCustomTimeFromIndex(0)));
        }
        a0 a0Var2 = this.f30384q;
        if (!(a0Var2 == null || (tPTwoLineItemView6 = a0Var2.f33237d) == null)) {
            tPTwoLineItemView6.setContentText(Y1(powerModeBean.getCustomTimeFromIndex(1)));
        }
        a0 a0Var3 = this.f30384q;
        if (!(a0Var3 == null || (tPTwoLineItemView5 = a0Var3.f33241h) == null)) {
            tPTwoLineItemView5.setContentText(Y1(powerModeBean.getCustomTimeFromIndex(2)));
        }
        a0 a0Var4 = this.f30384q;
        if (!(a0Var4 == null || (tPTwoLineItemView4 = a0Var4.f33242i) == null)) {
            tPTwoLineItemView4.setContentText(Y1(powerModeBean.getCustomTimeFromIndex(3)));
        }
        a0 a0Var5 = this.f30384q;
        if (!(a0Var5 == null || (tPTwoLineItemView3 = a0Var5.f33240g) == null)) {
            tPTwoLineItemView3.setContentText(Y1(powerModeBean.getCustomTimeFromIndex(4)));
        }
        a0 a0Var6 = this.f30384q;
        if (!(a0Var6 == null || (tPTwoLineItemView2 = a0Var6.f33236c) == null)) {
            tPTwoLineItemView2.setContentText(Y1(powerModeBean.getCustomTimeFromIndex(5)));
        }
        a0 a0Var7 = this.f30384q;
        if (a0Var7 != null && (tPTwoLineItemView = a0Var7.f33238e) != null) {
            tPTwoLineItemView.setContentText(Y1(powerModeBean.getCustomTimeFromIndex(6)));
        }
    }

    public static final /* synthetic */ l S1(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment) {
        return (l) ecoGuideScheduleTimeFragment.N0();
    }

    /* access modifiers changed from: private */
    public final void X1() {
        ((l) N0()).f33423b.setEnabled(!i2().c3());
    }

    private final String Y1(List<Short> list) {
        Integer num;
        if (list == null || list.size() < 6) {
            String string = getString(c.k.advanced_mac_clone_client_please_select);
            f0.o(string, "getString(com.tplink.app…one_client_please_select)");
            return string;
        }
        Z1(list);
        ArrayList arrayList = new ArrayList();
        int length = this.f30387t.length;
        for (int i10 = 0; i10 < length; i10++) {
            boolean[] zArr = this.f30387t;
            if (i10 != 0) {
                boolean z10 = zArr[i10];
                if (z10 != zArr[i10 - 1]) {
                    arrayList.add(Integer.valueOf(i10));
                }
                int i11 = i10 + 1;
                if (i11 == this.f30387t.length && z10 && arrayList.size() % 2 == 1) {
                    num = Integer.valueOf(i11);
                }
            } else if (zArr[i10]) {
                num = Integer.valueOf(i10);
            }
            arrayList.add(num);
        }
        return g2(arrayList);
    }

    private final void Z1(List<Short> list) {
        for (int i10 = 0; i10 < 6; i10++) {
            for (int i11 = 0; i11 < 8; i11++) {
                boolean[] zArr = this.f30387t;
                int i12 = (i10 * 8) + i11;
                boolean z10 = true;
                if (((list.get(i10).shortValue() >> i11) & 1) != 1) {
                    z10 = false;
                }
                zArr[i12] = z10;
            }
        }
    }

    private final SpannableStringBuilder a2(Context context, int i10, int i11, String str, a.c cVar) {
        String string = context.getString(i10, new Object[]{EcoModeEffectiveTimeSelectFragment.f30416y});
        f0.o(string, "context.getString(\n     …ent.SPAN_SYMBOL\n        )");
        int r32 = StringsKt__StringsKt.r3(string, EcoModeEffectiveTimeSelectFragment.f30416y, 0, false, 6, (Object) null);
        String str2 = str + ' ' + "icon";
        int length = str2.length() + r32;
        String string2 = context.getString(i10, new Object[]{str2});
        f0.o(string2, "context.getString(resourceId, formatDataIcon)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
        Matcher matcher = Pattern.compile("icon").matcher(string2);
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b bVar = new b(context, i11, ContextCompat.getColor(context, e2(requireContext)));
        if (cVar != null) {
            spannableStringBuilder.setSpan(new c(cVar, ContextCompat.getColor(requireContext(), B0(16842907)), ContextCompat.getColor(requireContext(), B0(b.c.textColorLinkVariant))), r32, length, 33);
            while (matcher.find()) {
                spannableStringBuilder.setSpan(bVar, matcher.start(), matcher.end(), 33);
            }
        }
        return spannableStringBuilder;
    }

    private final int b2(Resources.Theme theme, int i10) {
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    /* access modifiers changed from: private */
    public final SpannableStringBuilder c2() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        int i10 = c.h.mp_ad_set_schedule_time_tips;
        int i11 = c.d.mp_ad_svg_ic_pop_menu;
        EcoModeViewModel i22 = i2();
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        return a2(requireContext, i10, i11, i22.W0(requireContext2, i2().P1().getBeyondScheduleMode()), new r1(this));
    }

    /* access modifiers changed from: private */
    public static final void d2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        f0.p(ecoGuideScheduleTimeFragment, "this$0");
        ecoGuideScheduleTimeFragment.E2();
    }

    private final int e2(Context context) {
        Resources.Theme theme = context.getTheme();
        f0.o(theme, "context.theme");
        return b2(theme, b.c.colorPrimary);
    }

    private final String f2(int i10) {
        if (com.tplink.libtputility.platform.a.o(requireContext())) {
            i10 = (((i10 / 12) + 1) * 12) - (i10 % 12);
        }
        String v10 = b7.b.v(requireContext(), ((i10 / 2) * 60) + (i10 % 2 == 0 ? 0 : 30));
        f0.o(v10, "formatMinuteToHHmmWithUn…TO_MINUTE + min\n        )");
        return v10;
    }

    private final String g2(List<Integer> list) {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < list.size()) {
            sb2.append(f2(list.get(i10).intValue()));
            sb2.append(" - ");
            sb2.append(f2(list.get(i10 + 1).intValue()));
            i10 += 2;
            if (i10 < list.size()) {
                sb2.append(", ");
            }
        }
        if (list.isEmpty()) {
            str = getString(c.k.advanced_mac_clone_client_please_select);
            str2 = "{\n            getString(…_please_select)\n        }";
        } else {
            str = sb2.toString();
            str2 = "{\n            text.toString()\n        }";
        }
        f0.o(str, str2);
        return str;
    }

    private final EcoTimeSyncViewModel h2() {
        return (EcoTimeSyncViewModel) this.f30382o.getValue();
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel i2() {
        return (EcoModeViewModel) this.f30385r.getValue();
    }

    private final void j2() {
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        TPTwoLineItemView tPTwoLineItemView3;
        TPTwoLineItemView tPTwoLineItemView4;
        TPTwoLineItemView tPTwoLineItemView5;
        TPTwoLineItemView tPTwoLineItemView6;
        TPTwoLineItemView tPTwoLineItemView7;
        TPTwoLineItemView tPTwoLineItemView8;
        TPTwoLineItemView tPTwoLineItemView9;
        TPSingleLineItemView tPSingleLineItemView;
        d g10;
        b0 b0Var = this.f30383p;
        if (!(b0Var == null || (tPSingleLineItemView = b0Var.f33272d) == null || (g10 = g.g(tPSingleLineItemView)) == null)) {
            g10.g();
        }
        b0 b0Var2 = this.f30383p;
        if (!(b0Var2 == null || (tPTwoLineItemView9 = b0Var2.f33271c) == null)) {
            B2(tPTwoLineItemView9);
        }
        b0 b0Var3 = this.f30383p;
        if (!(b0Var3 == null || (tPTwoLineItemView8 = b0Var3.f33273e) == null)) {
            B2(tPTwoLineItemView8);
        }
        a0 a0Var = this.f30384q;
        if (!(a0Var == null || (tPTwoLineItemView7 = a0Var.f33239f) == null)) {
            B2(tPTwoLineItemView7);
        }
        a0 a0Var2 = this.f30384q;
        if (!(a0Var2 == null || (tPTwoLineItemView6 = a0Var2.f33237d) == null)) {
            B2(tPTwoLineItemView6);
        }
        a0 a0Var3 = this.f30384q;
        if (!(a0Var3 == null || (tPTwoLineItemView5 = a0Var3.f33241h) == null)) {
            B2(tPTwoLineItemView5);
        }
        a0 a0Var4 = this.f30384q;
        if (!(a0Var4 == null || (tPTwoLineItemView4 = a0Var4.f33242i) == null)) {
            B2(tPTwoLineItemView4);
        }
        a0 a0Var5 = this.f30384q;
        if (!(a0Var5 == null || (tPTwoLineItemView3 = a0Var5.f33240g) == null)) {
            B2(tPTwoLineItemView3);
        }
        a0 a0Var6 = this.f30384q;
        if (!(a0Var6 == null || (tPTwoLineItemView2 = a0Var6.f33236c) == null)) {
            B2(tPTwoLineItemView2);
        }
        a0 a0Var7 = this.f30384q;
        if (a0Var7 != null && (tPTwoLineItemView = a0Var7.f33238e) != null) {
            B2(tPTwoLineItemView);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0036, code lost:
        r0 = r0.getPowerMode();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void k2() {
        /*
            r3 = this;
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            j7.b0 r0 = r0.f33433l
            r3.f30383p = r0
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            j7.a0 r0 = r0.f33424c
            r3.f30384q = r0
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f33423b
            r1 = 0
            r0.setInProgress(r1)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.i2()
            java.lang.String r0 = r0.z1()
            java.lang.String r1 = "always"
            if (r0 == 0) goto L_0x0066
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.i2()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r0.i1()
            if (r0 == 0) goto L_0x0041
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            if (r0 == 0) goto L_0x0041
            java.lang.String r0 = r0.getScheduleMode()
            goto L_0x0042
        L_0x0041:
            r0 = 0
        L_0x0042:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            java.lang.String r2 = "daily"
            if (r0 == 0) goto L_0x004b
            goto L_0x0063
        L_0x004b:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.i2()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r0.i1()
            if (r0 == 0) goto L_0x0063
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            if (r0 == 0) goto L_0x0063
            java.lang.String r0 = r0.getScheduleMode()
            if (r0 != 0) goto L_0x0062
            goto L_0x0063
        L_0x0062:
            r2 = r0
        L_0x0063:
            r3.f30386s = r2
            goto L_0x0097
        L_0x0066:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.i2()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            java.lang.String r0 = r0.getScheduleMode()
            if (r0 == 0) goto L_0x0097
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.i2()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            java.lang.String r0 = r0.getScheduleMode()
            boolean r0 = kotlin.jvm.internal.f0.g(r1, r0)
            if (r0 != 0) goto L_0x0097
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.i2()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            java.lang.String r0 = r0.getScheduleMode()
            kotlin.jvm.internal.f0.m(r0)
            r3.f30386s = r0
        L_0x0097:
            java.lang.String r0 = r3.f30386s
            r3.A2(r0)
            r3.O2()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.i2()
            boolean r0 = r0.N2()
            if (r0 == 0) goto L_0x00bb
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            android.widget.TextView r0 = r0.f33428g
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_set_schedule_description
        L_0x00b3:
            java.lang.String r1 = r3.getString(r1)
            r0.setText(r1)
            goto L_0x00f6
        L_0x00bb:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.i2()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            java.lang.String r0 = r0.getScheduleMode()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x00d8
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            android.widget.TextView r0 = r0.f33428g
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_set_always_on_tips
            goto L_0x00b3
        L_0x00d8:
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            android.widget.TextView r0 = r0.f33428g
            android.text.SpannableStringBuilder r1 = r3.c2()
            r0.setText(r1)
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            android.widget.TextView r0 = r0.f33428g
            android.text.method.MovementMethod r1 = android.text.method.LinkMovementMethod.getInstance()
            r0.setMovementMethod(r1)
        L_0x00f6:
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33429h
            com.tplink.apps.feature.ecomode.advanced.view.v1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.v1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33431j
            com.tplink.apps.feature.ecomode.advanced.view.b2 r1 = new com.tplink.apps.feature.ecomode.advanced.view.b2
            r1.<init>(r3)
            r0.setOnClickListener(r1)
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33427f
            com.tplink.apps.feature.ecomode.advanced.view.f1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.f1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33426e
            com.tplink.apps.feature.ecomode.advanced.view.g1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.g1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
            j7.b0 r0 = r3.f30383p
            if (r0 == 0) goto L_0x0146
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33271c
            if (r0 == 0) goto L_0x0146
            com.tplink.apps.feature.ecomode.advanced.view.h1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.h1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L_0x0146:
            j7.b0 r0 = r3.f30383p
            if (r0 == 0) goto L_0x0156
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33273e
            if (r0 == 0) goto L_0x0156
            com.tplink.apps.feature.ecomode.advanced.view.i1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.i1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L_0x0156:
            j7.a0 r0 = r3.f30384q
            if (r0 == 0) goto L_0x0166
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33237d
            if (r0 == 0) goto L_0x0166
            com.tplink.apps.feature.ecomode.advanced.view.j1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.j1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L_0x0166:
            j7.a0 r0 = r3.f30384q
            if (r0 == 0) goto L_0x0176
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33241h
            if (r0 == 0) goto L_0x0176
            com.tplink.apps.feature.ecomode.advanced.view.k1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.k1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L_0x0176:
            j7.a0 r0 = r3.f30384q
            if (r0 == 0) goto L_0x0186
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33242i
            if (r0 == 0) goto L_0x0186
            com.tplink.apps.feature.ecomode.advanced.view.l1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.l1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L_0x0186:
            j7.a0 r0 = r3.f30384q
            if (r0 == 0) goto L_0x0196
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33240g
            if (r0 == 0) goto L_0x0196
            com.tplink.apps.feature.ecomode.advanced.view.m1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.m1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L_0x0196:
            j7.a0 r0 = r3.f30384q
            if (r0 == 0) goto L_0x01a6
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33236c
            if (r0 == 0) goto L_0x01a6
            com.tplink.apps.feature.ecomode.advanced.view.w1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.w1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L_0x01a6:
            j7.a0 r0 = r3.f30384q
            if (r0 == 0) goto L_0x01b6
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33238e
            if (r0 == 0) goto L_0x01b6
            com.tplink.apps.feature.ecomode.advanced.view.x1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.x1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L_0x01b6:
            j7.a0 r0 = r3.f30384q
            if (r0 == 0) goto L_0x01c6
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33239f
            if (r0 == 0) goto L_0x01c6
            com.tplink.apps.feature.ecomode.advanced.view.y1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.y1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L_0x01c6:
            j7.b0 r0 = r3.f30383p
            if (r0 == 0) goto L_0x01d6
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33272d
            if (r0 == 0) goto L_0x01d6
            com.tplink.apps.feature.ecomode.advanced.view.z1 r1 = new com.tplink.apps.feature.ecomode.advanced.view.z1
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L_0x01d6:
            t1.c r0 = r3.N0()
            j7.l r0 = (j7.l) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f33423b
            com.tplink.apps.feature.ecomode.advanced.view.a2 r1 = new com.tplink.apps.feature.ecomode.advanced.view.a2
            r1.<init>(r3)
            r0.setOnClickListener(r1)
            j7.b0 r0 = r3.f30383p
            if (r0 == 0) goto L_0x0202
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33272d
            if (r0 == 0) goto L_0x0202
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            if (r0 == 0) goto L_0x0202
            com.tplink.design.util.accessibility.d r0 = r0.g()
            if (r0 == 0) goto L_0x0202
            com.tplink.apps.feature.ecomode.advanced.view.EcoGuideScheduleTimeFragment$initView$16 r1 = new com.tplink.apps.feature.ecomode.advanced.view.EcoGuideScheduleTimeFragment$initView$16
            r1.<init>(r3)
            r0.r(r1)
        L_0x0202:
            r3.j2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoGuideScheduleTimeFragment.k2():void");
    }

    /* access modifiers changed from: private */
    public static final void l2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$10", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.C2(36);
        }
    }

    /* access modifiers changed from: private */
    public static final void m2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$11", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.C2(37);
        }
    }

    /* access modifiers changed from: private */
    public static final void n2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$12", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.C2(38);
        }
    }

    /* access modifiers changed from: private */
    public static final void o2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$13", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.C2(39);
        }
    }

    /* access modifiers changed from: private */
    public static final void p2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$14", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.C2(40);
        }
    }

    /* access modifiers changed from: private */
    public static final void q2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$15", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.C2(41);
        }
    }

    /* access modifiers changed from: private */
    public static final void r2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$16", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.D2();
        }
    }

    /* access modifiers changed from: private */
    public static final void s2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$17", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            if (ecoGuideScheduleTimeFragment.i2().Q2()) {
                ecoGuideScheduleTimeFragment.I2();
                ((l) ecoGuideScheduleTimeFragment.N0()).f33423b.setInProgress(false);
                return;
            }
            ecoGuideScheduleTimeFragment.i2().G0();
            ((l) ecoGuideScheduleTimeFragment.N0()).f33423b.setInProgress(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void t2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.A2("daily");
        }
    }

    /* access modifiers changed from: private */
    public static final void u2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.A2("workday");
        }
    }

    /* access modifiers changed from: private */
    public static final void v2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.A2("custom");
        }
    }

    /* access modifiers changed from: private */
    public static final void w2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$6", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.C2(32);
        }
    }

    /* access modifiers changed from: private */
    public static final void x2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$7", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.C2(33);
        }
    }

    /* access modifiers changed from: private */
    public static final void y2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$8", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.C2(34);
        }
    }

    /* access modifiers changed from: private */
    public static final void z2(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment, View view) {
        if (F == null) {
            F = new sb.c();
        }
        if (!F.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideScheduleTimeFragment", "initView$lambda$9", new Object[]{view}))) {
            f0.p(ecoGuideScheduleTimeFragment, "this$0");
            ecoGuideScheduleTimeFragment.C2(35);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: W1 */
    public l q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        l c10 = l.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        k2();
        i2().p1().j(getViewLifecycleOwner(), new e1(new EcoGuideScheduleTimeFragment$subscribeViewModel$1(this)));
        h2().k().j(getViewLifecycleOwner(), new p1(new EcoGuideScheduleTimeFragment$subscribeViewModel$2(this)));
        i2().N1().j(getViewLifecycleOwner(), new u1(new EcoGuideScheduleTimeFragment$subscribeViewModel$3(this)));
    }
}
