package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.zyyoona7.wheel.WheelView;
import g8.c2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001f B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u001a\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u000e\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013R\u0016\u0010\u0018\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006!"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/view/insights/FlexibleBlockProfileFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lg8/c2;", "Lkotlin/d1;", "x3", "y3", "v3", "Landroid/content/Context;", "context", "", "", "w3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "u3", "q3", "Lcom/tplink/apps/feature/parentalcontrols/athome/view/insights/FlexibleBlockProfileFragment$b;", "listener", "A3", "V1", "Ljava/lang/String;", "profileName", "b2", "Lcom/tplink/apps/feature/parentalcontrols/athome/view/insights/FlexibleBlockProfileFragment$b;", "mDoSaveListener", "<init>", "()V", "i2", "a", "b", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class FlexibleBlockProfileFragment extends BaseMvvmModalSheet<c2> {
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public static final a f36772i2 = new a((u) null);
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    public static final String f36773v2 = "PROFILE_NAME";

    /* renamed from: w2  reason: collision with root package name */
    private static sb.c f36774w2;
    @NotNull
    private String V1 = "";
    @Nullable

    /* renamed from: b2  reason: collision with root package name */
    private b f36775b2;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/view/insights/FlexibleBlockProfileFragment$a;", "", "", "profileName", "Lcom/tplink/apps/feature/parentalcontrols/athome/view/insights/FlexibleBlockProfileFragment;", "a", "PROFILE_NAME", "Ljava/lang/String;", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final FlexibleBlockProfileFragment a(@Nullable String str) {
            Bundle bundle = new Bundle();
            bundle.putString(FlexibleBlockProfileFragment.f36773v2, str);
            FlexibleBlockProfileFragment flexibleBlockProfileFragment = new FlexibleBlockProfileFragment();
            flexibleBlockProfileFragment.setArguments(bundle);
            return flexibleBlockProfileFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/view/insights/FlexibleBlockProfileFragment$b;", "", "", "blockTimeType", "Lkotlin/d1;", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull String str);
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/parentalcontrols/athome/view/insights/FlexibleBlockProfileFragment$c", "Lvk/b;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements vk.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FlexibleBlockProfileFragment f36776a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List<String> f36777b;

        c(FlexibleBlockProfileFragment flexibleBlockProfileFragment, List<String> list) {
            this.f36776a = flexibleBlockProfileFragment;
            this.f36777b = list;
        }

        public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            FlexibleBlockProfileFragment.t3(this.f36776a).f47195d.announceForAccessibility(this.f36777b.get(i10));
        }
    }

    public static final /* synthetic */ c2 t3(FlexibleBlockProfileFragment flexibleBlockProfileFragment) {
        return (c2) flexibleBlockProfileFragment.Y2();
    }

    private final void v3() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString(f36773v2)) != null) {
            this.V1 = string;
        }
    }

    private final List<String> w3(Context context) {
        ArrayList arrayList = new ArrayList();
        String string = context.getString(c.h.family_care_hour_singular);
        f0.o(string, "context.getString(R.stri…amily_care_hour_singular)");
        arrayList.add(string);
        s0 s0Var = s0.f92571a;
        int i10 = c.k.common_hours;
        String format = String.format("%s%s", Arrays.copyOf(new Object[]{"2", context.getString(i10)}, 2));
        f0.o(format, "format(format, *args)");
        arrayList.add(format);
        String format2 = String.format("%s%s", Arrays.copyOf(new Object[]{TerminalMeta.IPAD, context.getString(i10)}, 2));
        f0.o(format2, "format(format, *args)");
        arrayList.add(format2);
        String string2 = context.getString(c.h.kid_shield_lock_for_today);
        f0.o(string2, "context.getString(R.stri…id_shield_lock_for_today)");
        arrayList.add(string2);
        String string3 = context.getString(c.h.kid_shield_lock_lock_until_allow);
        f0.o(string3, "context.getString(R.stri…ld_lock_lock_until_allow)");
        arrayList.add(string3);
        return arrayList;
    }

    private final void x3() {
        Y1(TPModalBottomSheet.ScreenType.HALF_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(c.C0330c.svg_parental_ctrl_block_time));
        k2(Integer.valueOf(c.f.mp_svg_cross_circle_surface));
        r2(bool);
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.e.sheet_parental_control_reward));
    }

    private final void y3() {
        TPWheelView tPWheelView = ((c2) Y2()).f47195d;
        f0.o(tPWheelView, "viewBinding.timesPicker");
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        List<String> w32 = w3(requireContext);
        tPWheelView.setData(w32);
        ((c2) Y2()).f47197f.setText(getString(c.h.kid_shield_lock_device, this.V1));
        ((c2) Y2()).f47196e.setText(c.h.kid_shield_lock_device_content_use_device);
        ((c2) Y2()).f47194c.setText(c.h.kid_shield_select_duration);
        ((c2) Y2()).f47195d.setContentDescription(w32.get(tPWheelView.getSelectedPosition()));
        TPWheelView tPWheelView2 = ((c2) Y2()).f47195d;
        f0.o(tPWheelView2, "viewBinding.timesPicker");
        WheelView.setSelectedPosition$default(tPWheelView2, 3, false, 0, 6, (Object) null);
        ((c2) Y2()).f47195d.setOnItemSelectedListener(new c(this, w32));
        ((c2) Y2()).f47193b.setOnClickListener(new y3(tPWheelView, this));
    }

    /* access modifiers changed from: private */
    public static final void z3(TPWheelView tPWheelView, FlexibleBlockProfileFragment flexibleBlockProfileFragment, View view) {
        String str;
        b bVar;
        if (f36774w2 == null) {
            f36774w2 = new sb.c();
        }
        if (!f36774w2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/FlexibleBlockProfileFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(tPWheelView, "$pickerView");
            f0.p(flexibleBlockProfileFragment, "this$0");
            int selectedPosition = tPWheelView.getSelectedPosition();
            if (selectedPosition == 0) {
                bVar = flexibleBlockProfileFragment.f36775b2;
                if (bVar != null) {
                    str = "BLOCK_1_HOUR";
                } else {
                    return;
                }
            } else if (selectedPosition == 1) {
                bVar = flexibleBlockProfileFragment.f36775b2;
                if (bVar != null) {
                    str = "BLOCK_2_HOUR";
                } else {
                    return;
                }
            } else if (selectedPosition == 2) {
                bVar = flexibleBlockProfileFragment.f36775b2;
                if (bVar != null) {
                    str = "BLOCK_4_HOUR";
                } else {
                    return;
                }
            } else if (selectedPosition == 3) {
                bVar = flexibleBlockProfileFragment.f36775b2;
                if (bVar != null) {
                    str = "BLOCK_FOR_TODAY";
                } else {
                    return;
                }
            } else if (selectedPosition == 4 && (bVar = flexibleBlockProfileFragment.f36775b2) != null) {
                str = "UNTIL_MANUALLY_ALLOW";
            } else {
                return;
            }
            bVar.a(str);
        }
    }

    public final void A3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f36775b2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        v3();
        x3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        y3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u3 */
    public c2 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        c2 a10 = c2.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
