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
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideAdvancedWorkdayEditFragment;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoTimeSyncViewModel;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.a0;
import j7.b0;
import j7.o;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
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
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\n\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0018\n\u0002\b\u0012\b\u0007\u0018\u0000 }2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002~B\u0007¢\u0006\u0004\b{\u0010|J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\f\u0010\n\u001a\u00020\u0005*\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0012\u001a\u00020\u0005*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0002J!\u0010\u001a\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0005H\u0002J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0018\u0010$\u001a\u00020\u001d2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0002J\u0016\u0010%\u001a\u00020\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J\u0016\u0010'\u001a\u00020\u001d2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00170!H\u0002J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u0017H\u0002J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0017H\u0002J\b\u0010,\u001a\u00020\u0005H\u0002J\u0010\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0017H\u0002J\b\u0010/\u001a\u00020\u0005H\u0002J\b\u00100\u001a\u00020\u0005H\u0002J\b\u00101\u001a\u00020\u0005H\u0002J\b\u00102\u001a\u00020\u0005H\u0002J\b\u00103\u001a\u00020\u0005H\u0002J\b\u00105\u001a\u000204H\u0002J2\u0010=\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020\u00172\u0006\u0010:\u001a\u00020\u001d2\b\u0010<\u001a\u0004\u0018\u00010;H\u0002J\u0010\u0010>\u001a\u00020\u00172\u0006\u00107\u001a\u000206H\u0002J\u001c\u0010C\u001a\u00020\u00172\n\u0010A\u001a\u00060?R\u00020@2\u0006\u0010B\u001a\u00020\u0017H\u0002J\b\u0010D\u001a\u00020\u0005H\u0002J\u0012\u0010G\u001a\u00020\u00052\b\u0010F\u001a\u0004\u0018\u00010EH\u0014J\u0018\u0010L\u001a\u00020\u00052\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020JH\u0016J\u0010\u0010N\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u0010H\u0016J$\u0010R\u001a\u00020\u00022\u0006\u0010K\u001a\u00020O2\b\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010F\u001a\u0004\u0018\u00010EH\u0014J\b\u0010S\u001a\u00020\u0003H\u0016J\b\u0010T\u001a\u00020\u0005H\u0016J\u001a\u0010W\u001a\u00020\u00052\u0006\u0010V\u001a\u00020U2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016R\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001b\u0010e\u001a\u00020`8BX\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001b\u0010j\u001a\u00020f8BX\u0002¢\u0006\f\n\u0004\bg\u0010b\u001a\u0004\bh\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010q\u001a\u00020n8\u0002X\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010w\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010z\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/o;", "", "K2", "Lkotlin/d1;", "r2", "p2", "t2", "Lcom/tplink/design/list/TPTwoLineItemView;", "N2", "s2", "b3", "isSuccess", "q2", "(Ljava/lang/Boolean;)V", "Landroid/view/MenuItem;", "loading", "O2", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "resource", "h3", "g3", "", "timezone", "isTimeDifferent", "j3", "(Ljava/lang/Integer;Z)V", "i3", "", "mode", "M2", "L2", "", "", "editOffTime", "d2", "e2", "newSelectTimes", "l2", "index", "k2", "pageSource", "o2", "S2", "dataSource", "R2", "T2", "c2", "b2", "P2", "Y2", "Landroid/text/SpannableStringBuilder;", "h2", "Landroid/content/Context;", "context", "resourceId", "iconResourceId", "formatData", "Lcom/tplink/apps/extensions/spannable/a$c;", "listener", "f2", "j2", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "attrResId", "g2", "U2", "Landroid/os/Bundle;", "savedInstanceState", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "inflater", "onCreateOptionsMenu", "item", "onOptionsItemSelected", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "container", "a2", "m", "onResume", "Landroid/view/View;", "view", "onViewCreated", "Lj7/b0;", "o", "Lj7/b0;", "weekdayBinding", "Lj7/a0;", "p", "Lj7/a0;", "customBinding", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "q", "Lkotlin/p;", "n2", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "r", "m2", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "syncViewModel", "s", "Landroid/view/MenuItem;", "saveMenu", "", "t", "[Z", "selectTimes", "u", "Ljava/lang/Integer;", "timeZoneOffset", "v", "Z", "isDevicePhoneDifferent", "w", "Ljava/lang/String;", "deviceId", "<init>", "()V", "x", "a", "b", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModeEffectiveTimeSelectFragment extends Hilt_EcoModeEffectiveTimeSelectFragment<o> {
    public static final int A = 60;
    public static final int B = 1000;
    public static final int C = 5;
    public static final int D = 7;
    public static final int E = 8;
    public static final int F = 2;
    public static final int G = 12;
    public static final int H = 6;
    public static final int I = 30;
    private static final int J = 60;
    private static sb.c K = null;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final a f30415x = new a((u) null);
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public static final String f30416y = "deco_m6_divider-span-symbol";

    /* renamed from: z  reason: collision with root package name */
    public static final int f30417z = 48;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private b0 f30418o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private a0 f30419p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f30420q = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoModeEffectiveTimeSelectFragment$special$$inlined$activityViewModels$default$1(this), new EcoModeEffectiveTimeSelectFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoModeEffectiveTimeSelectFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final p f30421r = FragmentViewModelLazyKt.h(this, n0.d(EcoTimeSyncViewModel.class), new EcoModeEffectiveTimeSelectFragment$special$$inlined$activityViewModels$default$4(this), new EcoModeEffectiveTimeSelectFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new EcoModeEffectiveTimeSelectFragment$special$$inlined$activityViewModels$default$6(this));
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private MenuItem f30422s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final boolean[] f30423t = new boolean[48];
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private Integer f30424u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f30425v;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public String f30426w = "";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u000e8\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment$a;", "", "", "COL_SIZE", "I", "HOUR_TO_MINUTE", "MAX_COL", "MAX_LINE", "MAX_SIZE", "MILLISECONDS_TRANS", "MIN_SECOND", "NUM_THIRTY", "NUM_TWELVE", "NUM_TWO", "", "SPAN_SYMBOL", "Ljava/lang/String;", "TIME_SIZE", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ2\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016JP\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment$b;", "Landroid/text/style/ImageSpan;", "Landroid/graphics/Paint;", "paint", "", "text", "", "start", "end", "Landroid/graphics/Paint$FontMetricsInt;", "fm", "getSize", "Landroid/graphics/Canvas;", "canvas", "", "x", "top", "y", "bottom", "Lkotlin/d1;", "draw", "a", "I", "tintColor", "Landroid/content/Context;", "context", "resourceId", "<init>", "(Landroid/content/Context;II)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ImageSpan {
        @ColorInt

        /* renamed from: a  reason: collision with root package name */
        private final int f30427a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull Context context, int i10, int i11) {
            super(context, i10);
            f0.p(context, "context");
            this.f30427a = i11;
        }

        public void draw(@NotNull Canvas canvas, @NotNull CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @NotNull Paint paint) {
            f0.p(canvas, "canvas");
            f0.p(charSequence, e.f16351i);
            f0.p(paint, "paint");
            Drawable drawable = getDrawable();
            int i15 = this.f30427a;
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment$c", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends a.d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ a.c f30428e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a.c cVar, int i10, int i11) {
            super(i10, i11, true);
            this.f30428e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f30428e.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public static final void A2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$16", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.o2(41);
        }
    }

    /* access modifiers changed from: private */
    public static final void B2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$17", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.T2();
        }
    }

    /* access modifiers changed from: private */
    public static final void C2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            f.a(ecoModeEffectiveTimeSelectFragment).s0();
        }
    }

    /* access modifiers changed from: private */
    public static final void D2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.L2("always");
        }
    }

    /* access modifiers changed from: private */
    public static final void E2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.L2("daily");
        }
    }

    /* access modifiers changed from: private */
    public static final void F2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.L2("workday");
        }
    }

    /* access modifiers changed from: private */
    public static final void G2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$6", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.L2("custom");
        }
    }

    /* access modifiers changed from: private */
    public static final void H2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$7", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.o2(32);
        }
    }

    /* access modifiers changed from: private */
    public static final void I2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$8", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.o2(33);
        }
    }

    /* access modifiers changed from: private */
    public static final void J2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$9", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.o2(34);
        }
    }

    private final boolean K2() {
        if ((this.f30426w.length() == 0) && n2().z1() == null) {
            return n2().P2();
        }
        String z12 = n2().z1();
        if (z12 == null) {
            z12 = this.f30426w;
        }
        return n2().J2(z12);
    }

    private final void L2(String str) {
        if (!(this.f30426w.length() == 0) || n2().z1() != null) {
            EcoModeDeviceItem i12 = n2().i1();
            PowerModeBean powerMode = i12 != null ? i12.getPowerMode() : null;
            if (powerMode != null) {
                powerMode.setScheduleMode(str);
            }
            M2(str);
            b2();
            return;
        }
        n2().m1().setScheduleMode(str);
        M2(str);
        c2();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0168  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0170  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0190  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x01aa  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void M2(java.lang.String r10) {
        /*
            r9 = this;
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33464b
            com.tplink.design.radio.TPRadioButton r0 = r0.getActionRadio()
            java.lang.String r1 = "always"
            boolean r2 = kotlin.jvm.internal.f0.g(r1, r10)
            r0.setChecked(r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r9.n2()
            boolean r0 = r0.N2()
            if (r0 == 0) goto L_0x0031
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            com.tplink.design.text.TPTextView r0 = r0.f33471i
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_effective_tip
        L_0x0029:
            java.lang.String r2 = r9.getString(r2)
            r0.setText(r2)
            goto L_0x0079
        L_0x0031:
            boolean r0 = kotlin.jvm.internal.f0.g(r1, r10)
            if (r0 == 0) goto L_0x0042
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            com.tplink.design.text.TPTextView r0 = r0.f33471i
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_set_always_on_tips
            goto L_0x0029
        L_0x0042:
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            com.tplink.design.text.TPTextView r0 = r0.f33471i
            android.text.SpannableStringBuilder r2 = r9.h2()
            r0.setText(r2)
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            com.tplink.design.text.TPTextView r0 = r0.f33471i
            android.text.method.MovementMethod r2 = android.text.method.LinkMovementMethod.getInstance()
            r0.setMovementMethod(r2)
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            com.tplink.design.text.TPTextView r0 = r0.f33471i
            java.lang.String r2 = "viewBinding.timeDescriptionTv"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            com.tplink.apps.feature.ecomode.advanced.view.EcoModeEffectiveTimeSelectFragment$itemUpdate$1 r2 = new com.tplink.apps.feature.ecomode.advanced.view.EcoModeEffectiveTimeSelectFragment$itemUpdate$1
            r2.<init>(r9)
            r0.r(r2)
        L_0x0079:
            boolean r0 = kotlin.jvm.internal.f0.g(r1, r10)
            r2 = 1
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L_0x009b
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33464b
            int r5 = com.tplink.apps.design.c.f.mp_svg_hook
            r0.setEndIcon((int) r5)
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33464b
            r0.setSelected(r2)
            goto L_0x00b1
        L_0x009b:
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33464b
            r0.setEndIcon((android.graphics.drawable.Drawable) r3)
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33464b
            r0.setSelected(r4)
        L_0x00b1:
            java.lang.String r0 = "daily"
            boolean r5 = kotlin.jvm.internal.f0.g(r0, r10)
            if (r5 == 0) goto L_0x00d2
            t1.c r5 = r9.N0()
            j7.o r5 = (j7.o) r5
            com.tplink.design.list.TPSingleLineItemView r5 = r5.f33469g
            int r6 = com.tplink.apps.design.c.f.mp_svg_hook
            r5.setEndIcon((int) r6)
            t1.c r5 = r9.N0()
            j7.o r5 = (j7.o) r5
            com.tplink.design.list.TPSingleLineItemView r5 = r5.f33469g
            r5.setSelected(r2)
            goto L_0x00e8
        L_0x00d2:
            t1.c r5 = r9.N0()
            j7.o r5 = (j7.o) r5
            com.tplink.design.list.TPSingleLineItemView r5 = r5.f33469g
            r5.setEndIcon((android.graphics.drawable.Drawable) r3)
            t1.c r5 = r9.N0()
            j7.o r5 = (j7.o) r5
            com.tplink.design.list.TPSingleLineItemView r5 = r5.f33469g
            r5.setSelected(r4)
        L_0x00e8:
            java.lang.String r5 = "workday"
            boolean r6 = kotlin.jvm.internal.f0.g(r5, r10)
            if (r6 == 0) goto L_0x0109
            t1.c r6 = r9.N0()
            j7.o r6 = (j7.o) r6
            com.tplink.design.list.TPSingleLineItemView r6 = r6.f33474l
            int r7 = com.tplink.apps.design.c.f.mp_svg_hook
            r6.setEndIcon((int) r7)
            t1.c r6 = r9.N0()
            j7.o r6 = (j7.o) r6
            com.tplink.design.list.TPSingleLineItemView r6 = r6.f33474l
            r6.setSelected(r2)
            goto L_0x011f
        L_0x0109:
            t1.c r6 = r9.N0()
            j7.o r6 = (j7.o) r6
            com.tplink.design.list.TPSingleLineItemView r6 = r6.f33474l
            r6.setEndIcon((android.graphics.drawable.Drawable) r3)
            t1.c r6 = r9.N0()
            j7.o r6 = (j7.o) r6
            com.tplink.design.list.TPSingleLineItemView r6 = r6.f33474l
            r6.setSelected(r4)
        L_0x011f:
            java.lang.String r6 = "custom"
            boolean r7 = kotlin.jvm.internal.f0.g(r6, r10)
            if (r7 == 0) goto L_0x0140
            t1.c r7 = r9.N0()
            j7.o r7 = (j7.o) r7
            com.tplink.design.list.TPSingleLineItemView r7 = r7.f33465c
            int r8 = com.tplink.apps.design.c.f.mp_svg_hook
            r7.setEndIcon((int) r8)
            t1.c r7 = r9.N0()
            j7.o r7 = (j7.o) r7
            com.tplink.design.list.TPSingleLineItemView r7 = r7.f33465c
            r7.setSelected(r2)
            goto L_0x0156
        L_0x0140:
            t1.c r2 = r9.N0()
            j7.o r2 = (j7.o) r2
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f33465c
            r2.setEndIcon((android.graphics.drawable.Drawable) r3)
            t1.c r2 = r9.N0()
            j7.o r2 = (j7.o) r2
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f33465c
            r2.setSelected(r4)
        L_0x0156:
            t1.c r2 = r9.N0()
            j7.o r2 = (j7.o) r2
            com.google.android.material.card.MaterialCardView r2 = r2.f33467e
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r10)
            r7 = 8
            if (r0 == 0) goto L_0x0168
            r0 = r4
            goto L_0x0169
        L_0x0168:
            r0 = r7
        L_0x0169:
            r2.setVisibility(r0)
            j7.b0 r0 = r9.f30418o
            if (r0 == 0) goto L_0x0175
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            goto L_0x0176
        L_0x0175:
            r0 = r3
        L_0x0176:
            if (r0 != 0) goto L_0x0179
            goto L_0x0185
        L_0x0179:
            boolean r2 = kotlin.jvm.internal.f0.g(r5, r10)
            if (r2 == 0) goto L_0x0181
            r2 = r4
            goto L_0x0182
        L_0x0181:
            r2 = r7
        L_0x0182:
            r0.setVisibility(r2)
        L_0x0185:
            j7.a0 r0 = r9.f30419p
            if (r0 == 0) goto L_0x018d
            com.tplink.design.card.TPConstraintCardView r3 = r0.getRoot()
        L_0x018d:
            if (r3 != 0) goto L_0x0190
            goto L_0x019c
        L_0x0190:
            boolean r0 = kotlin.jvm.internal.f0.g(r6, r10)
            if (r0 == 0) goto L_0x0198
            r0 = r4
            goto L_0x0199
        L_0x0198:
            r0 = r7
        L_0x0199:
            r3.setVisibility(r0)
        L_0x019c:
            t1.c r0 = r9.N0()
            j7.o r0 = (j7.o) r0
            android.widget.TextView r0 = r0.f33470h
            boolean r10 = kotlin.jvm.internal.f0.g(r1, r10)
            if (r10 == 0) goto L_0x01ab
            r4 = r7
        L_0x01ab:
            r0.setVisibility(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeEffectiveTimeSelectFragment.M2(java.lang.String):void");
    }

    private final void N2(TPTwoLineItemView tPTwoLineItemView) {
        g.g(tPTwoLineItemView).r(new EcoModeEffectiveTimeSelectFragment$replaceTo$1(tPTwoLineItemView, this));
    }

    private final void O2(MenuItem menuItem, boolean z10) {
        if (z10) {
            menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
        } else {
            menuItem.setActionView((View) null);
        }
    }

    private final void P2() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).B(c.h.mp_ad_keep_editing, (DialogInterface.OnClickListener) null).r(c.h.mp_ad_discard, new p3(this)).m(c.h.mp_ad_discard_changes).O();
    }

    /* access modifiers changed from: private */
    public static final void Q2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
        f.a(ecoModeEffectiveTimeSelectFragment).s0();
        if (ecoModeEffectiveTimeSelectFragment.f30426w.length() == 0) {
            ecoModeEffectiveTimeSelectFragment.n2().w2();
        } else {
            ecoModeEffectiveTimeSelectFragment.n2().t3(ecoModeEffectiveTimeSelectFragment.f30426w);
        }
    }

    private final void R2(int i10) {
        if (isAdded()) {
            String z12 = n2().z1();
            if (z12 == null) {
                z12 = this.f30426w;
            }
            EcoGuidePowerPeriodSetFragment a10 = EcoGuidePowerPeriodSetFragment.f30373w3.a(i10, z12);
            FragmentManager childFragmentManager = getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            a10.show(childFragmentManager, EcoGuidePowerPeriodSetFragment.class.getName());
        }
    }

    private final void S2() {
        if (isAdded()) {
            EcoModeSavingPowerPeriodSetFragment ecoModeSavingPowerPeriodSetFragment = new EcoModeSavingPowerPeriodSetFragment();
            FragmentManager childFragmentManager = getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            ecoModeSavingPowerPeriodSetFragment.show(childFragmentManager, EcoModeSavingPowerPeriodSetFragment.class.getName());
        }
    }

    private final void T2() {
        EcoGuideAdvancedWorkdayEditFragment.a aVar;
        PowerModeBean powerMode;
        PowerModeBean powerMode2;
        if (!(this.f30426w.length() == 0)) {
            EcoModeDeviceItem i12 = n2().i1();
            if (((i12 == null || (powerMode2 = i12.getPowerMode()) == null) ? null : powerMode2.getWorkdayConfig()) != null) {
                aVar = EcoGuideAdvancedWorkdayEditFragment.f30331y2;
                EcoModeDeviceItem i13 = n2().i1();
                f0.m(i13);
                powerMode = i13.getPowerMode();
                f0.m(powerMode);
            } else {
                return;
            }
        } else if (n2().m1().getWorkdayConfig() != null) {
            aVar = EcoGuideAdvancedWorkdayEditFragment.f30331y2;
            powerMode = n2().m1();
        } else {
            return;
        }
        Byte workdayConfig = powerMode.getWorkdayConfig();
        f0.m(workdayConfig);
        EcoGuideAdvancedWorkdayEditFragment a10 = aVar.a(workdayConfig.byteValue());
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, EcoGuideAdvancedWorkdayEditFragment.class.getName());
    }

    private final void U2() {
        new x2.b(requireContext()).m(c.h.mp_ad_eco_mode_adjust_non_schedule).B(c.h.mp_ad_eco_mode_turn_off, new q3(this)).r(c.h.mp_ad_eco_mode_smart, new r3(this)).u(c.k.common_cancel, new s3()).O();
    }

    /* access modifiers changed from: private */
    public static final void V2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
        ecoModeEffectiveTimeSelectFragment.n2().m1().setBeyondScheduleMode("off");
        ((o) ecoModeEffectiveTimeSelectFragment.N0()).f33471i.setText(ecoModeEffectiveTimeSelectFragment.h2());
        ecoModeEffectiveTimeSelectFragment.c2();
    }

    /* access modifiers changed from: private */
    public static final void W2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
        ecoModeEffectiveTimeSelectFragment.n2().m1().setBeyondScheduleMode("auto");
        ((o) ecoModeEffectiveTimeSelectFragment.N0()).f33471i.setText(ecoModeEffectiveTimeSelectFragment.h2());
        ecoModeEffectiveTimeSelectFragment.c2();
    }

    /* access modifiers changed from: private */
    public static final void X2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void Y2() {
        new x2.b(requireContext()).m(c.h.mp_ad_eco_mode_switch_to_always).B(c.k.common_continue, new n3(this)).r(c.k.common_cancel, new o3()).O();
    }

    /* access modifiers changed from: private */
    public static final void Z2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
        ecoModeEffectiveTimeSelectFragment.L2("always");
        if (ecoModeEffectiveTimeSelectFragment.n2().z1() != null) {
            MenuItem menuItem = ecoModeEffectiveTimeSelectFragment.f30422s;
            if (menuItem != null) {
                ecoModeEffectiveTimeSelectFragment.O2(menuItem, true);
            }
            EcoModeViewModel n22 = ecoModeEffectiveTimeSelectFragment.n2();
            String z12 = ecoModeEffectiveTimeSelectFragment.n2().z1();
            f0.m(z12);
            n22.x0(z12);
            return;
        }
        if (ecoModeEffectiveTimeSelectFragment.f30426w.length() == 0) {
            MenuItem menuItem2 = ecoModeEffectiveTimeSelectFragment.f30422s;
            if (menuItem2 != null) {
                ecoModeEffectiveTimeSelectFragment.O2(menuItem2, true);
            }
            ecoModeEffectiveTimeSelectFragment.n2().t4(ecoModeEffectiveTimeSelectFragment.n2().m1());
            return;
        }
        f.a(ecoModeEffectiveTimeSelectFragment).s0();
    }

    /* access modifiers changed from: private */
    public static final void a3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public final void b2() {
        String z12 = n2().z1();
        if (z12 == null) {
            z12 = this.f30426w;
        }
        MenuItem menuItem = this.f30422s;
        if (menuItem != null) {
            menuItem.setEnabled(n2().J2(z12));
        }
    }

    private final void b3() {
        n2().l1().j(getViewLifecycleOwner(), new j3(new EcoModeEffectiveTimeSelectFragment$subscribeToViewModel$1(this)));
        SingleLiveEvent2<Boolean> l22 = n2().l2();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        l22.j(viewLifecycleOwner, new k3(new EcoModeEffectiveTimeSelectFragment$subscribeToViewModel$2(this)));
        n2().N1().j(getViewLifecycleOwner(), new l3(new EcoModeEffectiveTimeSelectFragment$subscribeToViewModel$3(this)));
    }

    /* access modifiers changed from: private */
    public final void c2() {
        MenuItem menuItem = this.f30422s;
        if (menuItem != null) {
            menuItem.setEnabled(n2().P2());
        }
    }

    /* access modifiers changed from: private */
    public static final void c3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String d2(List<Short> list) {
        Integer num;
        if (list == null || list.size() < 6) {
            String string = getString(c.k.advanced_mac_clone_client_please_select);
            f0.o(string, "getString(com.tplink.app…one_client_please_select)");
            return string;
        }
        e2(list);
        ArrayList arrayList = new ArrayList();
        int length = this.f30423t.length;
        for (int i10 = 0; i10 < length; i10++) {
            boolean[] zArr = this.f30423t;
            if (i10 != 0) {
                boolean z10 = zArr[i10];
                if (z10 != zArr[i10 - 1]) {
                    arrayList.add(Integer.valueOf(i10));
                }
                int i11 = i10 + 1;
                if (i11 == this.f30423t.length && z10 && arrayList.size() % 2 == 1) {
                    num = Integer.valueOf(i11);
                }
            } else if (zArr[i10]) {
                num = Integer.valueOf(i10);
            }
            arrayList.add(num);
        }
        return l2(arrayList);
    }

    /* access modifiers changed from: private */
    public static final void d3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void e2(List<Short> list) {
        for (int i10 = 0; i10 < 6; i10++) {
            for (int i11 = 0; i11 < 8; i11++) {
                boolean[] zArr = this.f30423t;
                int i12 = (i10 * 8) + i11;
                boolean z10 = true;
                if (((list.get(i10).shortValue() >> i11) & 1) != 1) {
                    z10 = false;
                }
                zArr[i12] = z10;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void e3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final SpannableStringBuilder f2(Context context, int i10, int i11, String str, a.c cVar) {
        String string = context.getString(i10, new Object[]{f30416y});
        f0.o(string, "context.getString(resourceId, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, f30416y, 0, false, 6, (Object) null);
        String str2 = str + ' ' + "icon";
        int length = str2.length() + r32;
        String string2 = context.getString(i10, new Object[]{str2});
        f0.o(string2, "context.getString(resourceId, formatDataIcon)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
        Matcher matcher = Pattern.compile("icon").matcher(string2);
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b bVar = new b(context, i11, ContextCompat.getColor(context, j2(requireContext)));
        if (cVar != null) {
            spannableStringBuilder.setSpan(new c(cVar, ContextCompat.getColor(requireContext(), B0(16842907)), ContextCompat.getColor(requireContext(), B0(b.c.textColorLinkVariant))), r32, length, 33);
            while (matcher.find()) {
                spannableStringBuilder.setSpan(bVar, matcher.start(), matcher.end(), 33);
            }
        }
        return spannableStringBuilder;
    }

    /* access modifiers changed from: private */
    public static final void f3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final int g2(Resources.Theme theme, int i10) {
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    /* access modifiers changed from: private */
    public final void g3() {
        String str;
        PowerModeBean powerMode;
        if (!(this.f30426w.length() == 0) || n2().z1() != null) {
            EcoModeDeviceItem i12 = n2().i1();
            if (i12 == null || (powerMode = i12.getPowerMode()) == null) {
                str = null;
                M2(str);
                i3();
            }
        } else {
            powerMode = n2().m1();
        }
        str = powerMode.getScheduleMode();
        M2(str);
        i3();
    }

    private final SpannableStringBuilder h2() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        int i10 = c.h.mp_ad_set_schedule_time_tips;
        int i11 = c.d.mp_ad_svg_ic_pop_menu;
        EcoModeViewModel n22 = n2();
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        return f2(requireContext, i10, i11, n22.W0(requireContext2, n2().m1().getBeyondScheduleMode()), new i3(this));
    }

    /* access modifiers changed from: private */
    public final void h3(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        if (ecoModeAdvancedSettingsInfo.getPowerMode() != null) {
            PowerModeBean powerMode = ecoModeAdvancedSettingsInfo.getPowerMode();
            if ((powerMode != null ? powerMode.getScheduleMode() : null) != null) {
                this.f30424u = ecoModeAdvancedSettingsInfo.getTimezone();
                this.f30425v = ecoModeAdvancedSettingsInfo.isDevicePhoneTimeDifferent();
                j3(ecoModeAdvancedSettingsInfo.getTimezone(), this.f30425v);
                g3();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void i2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
        ecoModeEffectiveTimeSelectFragment.U2();
    }

    private final void i3() {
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
        List<Short> list = null;
        if (!(this.f30426w.length() == 0) || n2().z1() != null) {
            EcoModeDeviceItem i12 = n2().i1();
            powerModeBean = i12 != null ? i12.getPowerMode() : null;
        } else {
            powerModeBean = n2().m1();
        }
        ((o) N0()).f33468f.setContentText(d2(powerModeBean != null ? powerModeBean.getDailyTime() : null));
        b0 b0Var = this.f30418o;
        if (!(b0Var == null || (tPTwoLineItemView9 = b0Var.f33271c) == null)) {
            tPTwoLineItemView9.setContentText(d2(powerModeBean != null ? powerModeBean.getWorkdayTime() : null));
        }
        b0 b0Var2 = this.f30418o;
        if (!(b0Var2 == null || (tPTwoLineItemView8 = b0Var2.f33273e) == null)) {
            tPTwoLineItemView8.setContentText(d2(powerModeBean != null ? powerModeBean.getWeekendTime() : null));
        }
        a0 a0Var = this.f30419p;
        if (!(a0Var == null || (tPTwoLineItemView7 = a0Var.f33239f) == null)) {
            tPTwoLineItemView7.setContentText(d2(powerModeBean != null ? powerModeBean.getCustomTimeFromIndex(0) : null));
        }
        a0 a0Var2 = this.f30419p;
        if (!(a0Var2 == null || (tPTwoLineItemView6 = a0Var2.f33237d) == null)) {
            tPTwoLineItemView6.setContentText(d2(powerModeBean != null ? powerModeBean.getCustomTimeFromIndex(1) : null));
        }
        a0 a0Var3 = this.f30419p;
        if (!(a0Var3 == null || (tPTwoLineItemView5 = a0Var3.f33241h) == null)) {
            tPTwoLineItemView5.setContentText(d2(powerModeBean != null ? powerModeBean.getCustomTimeFromIndex(2) : null));
        }
        a0 a0Var4 = this.f30419p;
        if (!(a0Var4 == null || (tPTwoLineItemView4 = a0Var4.f33242i) == null)) {
            tPTwoLineItemView4.setContentText(d2(powerModeBean != null ? powerModeBean.getCustomTimeFromIndex(3) : null));
        }
        a0 a0Var5 = this.f30419p;
        if (!(a0Var5 == null || (tPTwoLineItemView3 = a0Var5.f33240g) == null)) {
            tPTwoLineItemView3.setContentText(d2(powerModeBean != null ? powerModeBean.getCustomTimeFromIndex(4) : null));
        }
        a0 a0Var6 = this.f30419p;
        if (!(a0Var6 == null || (tPTwoLineItemView2 = a0Var6.f33236c) == null)) {
            tPTwoLineItemView2.setContentText(d2(powerModeBean != null ? powerModeBean.getCustomTimeFromIndex(5) : null));
        }
        a0 a0Var7 = this.f30419p;
        if (a0Var7 != null && (tPTwoLineItemView = a0Var7.f33238e) != null) {
            if (powerModeBean != null) {
                list = powerModeBean.getCustomTimeFromIndex(6);
            }
            tPTwoLineItemView.setContentText(d2(list));
        }
    }

    private final int j2(Context context) {
        Resources.Theme theme = context.getTheme();
        f0.o(theme, "context.theme");
        return g2(theme, b.c.colorPrimary);
    }

    private final void j3(Integer num, boolean z10) {
        if (num == null) {
            ((o) N0()).f33472j.setVisibility(8);
            return;
        }
        if (num.intValue() * 60 * 1000 != TimeZone.getDefault().getRawOffset() || z10) {
            ((o) N0()).f33472j.setVisibility(0);
            ((o) N0()).f33472j.setText(getString(n2().N2() ? c.h.mp_ad_eco_mode_v2_timezone_note_deco : c.h.mp_ad_eco_mode_timezone_note, n2().z4(num)));
            return;
        }
        ((o) N0()).f33472j.setVisibility(8);
    }

    private final String k2(int i10) {
        if (com.tplink.libtputility.platform.a.o(requireContext())) {
            i10 = (((i10 / 12) + 1) * 12) - (i10 % 12);
        }
        String v10 = b7.b.v(requireContext(), ((i10 / 2) * 60) + (i10 % 2 == 0 ? 0 : 30));
        f0.o(v10, "formatMinuteToHHmmWithUn…TO_MINUTE + min\n        )");
        return v10;
    }

    private final String l2(List<Integer> list) {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < list.size()) {
            sb2.append(k2(list.get(i10).intValue()));
            sb2.append(" - ");
            sb2.append(k2(list.get(i10 + 1).intValue()));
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

    private final EcoTimeSyncViewModel m2() {
        return (EcoTimeSyncViewModel) this.f30421r.getValue();
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel n2() {
        return (EcoModeViewModel) this.f30420q.getValue();
    }

    private final void o2(int i10) {
        n2().B3(i10);
        if (!(this.f30426w.length() == 0) || n2().z1() != null) {
            R2(i10);
        } else {
            S2();
        }
    }

    private final void p2() {
        if (!(this.f30426w.length() == 0) || n2().z1() != null) {
            EcoModeViewModel n22 = n2();
            EcoModeDeviceItem i12 = n2().i1();
            if (!n22.T2(i12 != null ? i12.getPowerMode() : null)) {
                if (n2().z1() != null) {
                    MenuItem menuItem = this.f30422s;
                    if (menuItem != null) {
                        O2(menuItem, true);
                    }
                    EcoModeViewModel n23 = n2();
                    String z12 = n2().z1();
                    f0.m(z12);
                    n23.x0(z12);
                    return;
                }
                f.a(this).s0();
                return;
            }
        } else if (!n2().T2(n2().m1())) {
            MenuItem menuItem2 = this.f30422s;
            if (menuItem2 != null) {
                O2(menuItem2, true);
            }
            n2().t4(n2().m1());
            return;
        }
        Y2();
    }

    /* access modifiers changed from: private */
    public final void q2(Boolean bool) {
        if (bool != null) {
            MenuItem menuItem = this.f30422s;
            if (menuItem != null) {
                O2(menuItem, false);
            }
            if (bool.booleanValue()) {
                f.a(this).s0();
            } else {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                LinearLayout b10 = ((o) N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                String string = getString(c.h.mp_ad_first_set_eco_failed);
                f0.o(string, "getString(R.string.mp_ad_first_set_eco_failed)");
                companion.b(b10, string, EcoModeEffectiveTimeSelectFragment$handleSwitchScheduleEvent$1.f30429a);
            }
            n2().l2().n(null);
        }
    }

    private final void r2() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("device_id", "");
            f0.o(string, "it.getString(DEVICE_ID, \"\")");
            this.f30426w = string;
        }
    }

    private final void s2() {
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        TPTwoLineItemView tPTwoLineItemView3;
        TPTwoLineItemView tPTwoLineItemView4;
        TPTwoLineItemView tPTwoLineItemView5;
        TPTwoLineItemView tPTwoLineItemView6;
        TPTwoLineItemView tPTwoLineItemView7;
        TPTwoLineItemView tPTwoLineItemView8;
        TPTwoLineItemView tPTwoLineItemView9;
        b0 b0Var = this.f30418o;
        if (!(b0Var == null || (tPTwoLineItemView9 = b0Var.f33271c) == null)) {
            N2(tPTwoLineItemView9);
        }
        b0 b0Var2 = this.f30418o;
        if (!(b0Var2 == null || (tPTwoLineItemView8 = b0Var2.f33273e) == null)) {
            N2(tPTwoLineItemView8);
        }
        a0 a0Var = this.f30419p;
        if (!(a0Var == null || (tPTwoLineItemView7 = a0Var.f33239f) == null)) {
            N2(tPTwoLineItemView7);
        }
        a0 a0Var2 = this.f30419p;
        if (!(a0Var2 == null || (tPTwoLineItemView6 = a0Var2.f33237d) == null)) {
            N2(tPTwoLineItemView6);
        }
        a0 a0Var3 = this.f30419p;
        if (!(a0Var3 == null || (tPTwoLineItemView5 = a0Var3.f33241h) == null)) {
            N2(tPTwoLineItemView5);
        }
        a0 a0Var4 = this.f30419p;
        if (!(a0Var4 == null || (tPTwoLineItemView4 = a0Var4.f33242i) == null)) {
            N2(tPTwoLineItemView4);
        }
        a0 a0Var5 = this.f30419p;
        if (!(a0Var5 == null || (tPTwoLineItemView3 = a0Var5.f33240g) == null)) {
            N2(tPTwoLineItemView3);
        }
        a0 a0Var6 = this.f30419p;
        if (!(a0Var6 == null || (tPTwoLineItemView2 = a0Var6.f33236c) == null)) {
            N2(tPTwoLineItemView2);
        }
        a0 a0Var7 = this.f30419p;
        if (a0Var7 != null && (tPTwoLineItemView = a0Var7.f33238e) != null) {
            N2(tPTwoLineItemView);
        }
    }

    private final void t2() {
        TPSingleLineItemView tPSingleLineItemView;
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        TPTwoLineItemView tPTwoLineItemView3;
        TPTwoLineItemView tPTwoLineItemView4;
        TPTwoLineItemView tPTwoLineItemView5;
        TPTwoLineItemView tPTwoLineItemView6;
        TPTwoLineItemView tPTwoLineItemView7;
        TPTwoLineItemView tPTwoLineItemView8;
        TPTwoLineItemView tPTwoLineItemView9;
        boolean z10 = true;
        setHasOptionsMenu(true);
        MenuItem menuItem = this.f30422s;
        if (menuItem != null) {
            if (this.f30426w.length() != 0) {
                z10 = false;
            }
            menuItem.setTitle(getString((z10 || n2().z1() != null) ? c.k.common_save : c.k.common_done));
        }
        ((o) N0()).f33473k.f22378b.setTitle(getString(c.h.mp_ad_eco_mode_effective_time));
        ((o) N0()).f33473k.f22378b.setNavigationOnClickListener(new b3(this));
        j1(((o) N0()).f33473k.f22378b);
        MenuItem menuItem2 = this.f30422s;
        if (menuItem2 != null) {
            O2(menuItem2, false);
        }
        this.f30418o = ((o) N0()).f33475m;
        this.f30419p = ((o) N0()).f33466d;
        ((o) N0()).f33464b.setOnClickListener(new z3(this));
        ((o) N0()).f33469g.setOnClickListener(new a4(this));
        ((o) N0()).f33474l.setOnClickListener(new b4(this));
        ((o) N0()).f33465c.setOnClickListener(new c3(this));
        ((o) N0()).f33468f.setOnClickListener(new d3(this));
        b0 b0Var = this.f30418o;
        if (!(b0Var == null || (tPTwoLineItemView9 = b0Var.f33271c) == null)) {
            tPTwoLineItemView9.setOnClickListener(new e3(this));
        }
        b0 b0Var2 = this.f30418o;
        if (!(b0Var2 == null || (tPTwoLineItemView8 = b0Var2.f33273e) == null)) {
            tPTwoLineItemView8.setOnClickListener(new f3(this));
        }
        a0 a0Var = this.f30419p;
        if (!(a0Var == null || (tPTwoLineItemView7 = a0Var.f33237d) == null)) {
            tPTwoLineItemView7.setOnClickListener(new g3(this));
        }
        a0 a0Var2 = this.f30419p;
        if (!(a0Var2 == null || (tPTwoLineItemView6 = a0Var2.f33241h) == null)) {
            tPTwoLineItemView6.setOnClickListener(new h3(this));
        }
        a0 a0Var3 = this.f30419p;
        if (!(a0Var3 == null || (tPTwoLineItemView5 = a0Var3.f33242i) == null)) {
            tPTwoLineItemView5.setOnClickListener(new m3(this));
        }
        a0 a0Var4 = this.f30419p;
        if (!(a0Var4 == null || (tPTwoLineItemView4 = a0Var4.f33240g) == null)) {
            tPTwoLineItemView4.setOnClickListener(new u3(this));
        }
        a0 a0Var5 = this.f30419p;
        if (!(a0Var5 == null || (tPTwoLineItemView3 = a0Var5.f33236c) == null)) {
            tPTwoLineItemView3.setOnClickListener(new v3(this));
        }
        a0 a0Var6 = this.f30419p;
        if (!(a0Var6 == null || (tPTwoLineItemView2 = a0Var6.f33238e) == null)) {
            tPTwoLineItemView2.setOnClickListener(new w3(this));
        }
        a0 a0Var7 = this.f30419p;
        if (!(a0Var7 == null || (tPTwoLineItemView = a0Var7.f33239f) == null)) {
            tPTwoLineItemView.setOnClickListener(new x3(this));
        }
        b0 b0Var3 = this.f30418o;
        if (!(b0Var3 == null || (tPSingleLineItemView = b0Var3.f33272d) == null)) {
            tPSingleLineItemView.setOnClickListener(new y3(this));
        }
        h3(n2().k1());
        s2();
    }

    /* access modifiers changed from: private */
    public static final void u2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$10", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.o2(35);
        }
    }

    /* access modifiers changed from: private */
    public static final void v2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$11", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.o2(36);
        }
    }

    /* access modifiers changed from: private */
    public static final void w2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$12", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.o2(37);
        }
    }

    /* access modifiers changed from: private */
    public static final void x2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$13", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.o2(38);
        }
    }

    /* access modifiers changed from: private */
    public static final void y2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$14", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.o2(39);
        }
    }

    /* access modifiers changed from: private */
    public static final void z2(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment, View view) {
        if (K == null) {
            K = new sb.c();
        }
        if (!K.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeEffectiveTimeSelectFragment", "initView$lambda$15", new Object[]{view}))) {
            f0.p(ecoModeEffectiveTimeSelectFragment, "this$0");
            ecoModeEffectiveTimeSelectFragment.o2(40);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a2 */
    public o q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        o c10 = o.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        r2();
        t2();
        b3();
        m2().k().j(getViewLifecycleOwner(), new t3(new EcoModeEffectiveTimeSelectFragment$subscribeViewModel$1(this)));
    }

    public boolean m() {
        MenuItem menuItem = this.f30422s;
        if ((menuItem != null ? menuItem.getActionView() : null) != null || !K2()) {
            return super.m();
        }
        P2();
        return true;
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.f30422s = findItem;
        boolean z10 = true;
        if (findItem != null) {
            findItem.setTitle(getString(this.f30426w.length() == 0 ? c.k.common_save : c.k.common_done));
        }
        if (this.f30426w.length() != 0) {
            z10 = false;
        }
        if (!z10 || n2().z1() != null) {
            b2();
        } else {
            c2();
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == b.h.home) {
            f.a(this).s0();
            return true;
        } else if (menuItem.getItemId() != c.g.common_save) {
            return true;
        } else {
            p2();
            return true;
        }
    }

    public void onResume() {
        super.onResume();
        j3(this.f30424u, this.f30425v);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.onViewCreated(view, bundle);
        if (!(this.f30426w.length() == 0) || n2().z1() != null) {
            b2();
        } else {
            c2();
        }
        g3();
    }
}
