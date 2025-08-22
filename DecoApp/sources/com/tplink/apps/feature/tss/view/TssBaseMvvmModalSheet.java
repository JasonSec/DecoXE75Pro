package com.tplink.apps.feature.tss.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.tss.adapter.TssDeviceAdapter;
import com.tplink.apps.feature.tss.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v9.c;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b;\u0010<J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0014J\b\u0010\r\u001a\u00020\u0005H\u0014J\b\u0010\u000e\u001a\u00020\u0005H\u0014J\b\u0010\u000f\u001a\u00020\u0005H\u0014J\b\u0010\u0010\u001a\u00020\u0005H\u0014J\b\u0010\u0011\u001a\u00020\u0005H\u0014J\b\u0010\u0012\u001a\u00020\u0005H$J\b\u0010\u0014\u001a\u00020\u0013H$J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H$J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH$R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0004X\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010*\u001a\u00020\u00158\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00102\u001a\u0004\u0018\u00010+8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010:\u001a\u0004\u0018\u0001038\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/tplink/apps/feature/tss/view/TssBaseMvvmModalSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lv9/c;", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/d1;", "L2", "Landroid/view/View;", "container", "x3", "q3", "onDestroyView", "F3", "J3", "I3", "G3", "E3", "D3", "H3", "", "K3", "", "brandType", "y3", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "tssDevice", "L3", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "x2", "Ljava/util/List;", "C3", "()Ljava/util/List;", "tssDeviceList", "y2", "Ljava/lang/String;", "B3", "()Ljava/lang/String;", "O3", "(Ljava/lang/String;)V", "deviceType", "Landroid/view/animation/Animation;", "O2", "Landroid/view/animation/Animation;", "A3", "()Landroid/view/animation/Animation;", "N3", "(Landroid/view/animation/Animation;)V", "animation", "Lcom/tplink/apps/feature/tss/adapter/TssDeviceAdapter;", "V2", "Lcom/tplink/apps/feature/tss/adapter/TssDeviceAdapter;", "z3", "()Lcom/tplink/apps/feature/tss/adapter/TssDeviceAdapter;", "M3", "(Lcom/tplink/apps/feature/tss/adapter/TssDeviceAdapter;)V", "adapter", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public abstract class TssBaseMvvmModalSheet extends Hilt_TssBaseMvvmModalSheet<c> {
    @Nullable
    private Animation O2;
    @Nullable
    private TssDeviceAdapter V2;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final List<TssDeviceBean> f43490x2 = new ArrayList();
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private String f43491y2 = "TP-Link";

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/tss/view/TssBaseMvvmModalSheet$a", "Lx9/b;", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "tssResource", "Lkotlin/d1;", "a", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements x9.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TssBaseMvvmModalSheet f43492a;

        a(TssBaseMvvmModalSheet tssBaseMvvmModalSheet) {
            this.f43492a = tssBaseMvvmModalSheet;
        }

        public void a(@NotNull ImageView imageView, @NotNull TssResourceBean tssResourceBean) {
            f0.p(imageView, "imageView");
            f0.p(tssResourceBean, "tssResource");
            this.f43492a.L3(imageView, tssResourceBean);
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/tss/view/TssBaseMvvmModalSheet$b", "Landroidx/recyclerview/widget/RecyclerView$i;", "", "positionStart", "itemCount", "Lkotlin/d1;", "onItemRangeChanged", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TssBaseMvvmModalSheet f43493a;

        b(TssBaseMvvmModalSheet tssBaseMvvmModalSheet) {
            this.f43493a = tssBaseMvvmModalSheet;
        }

        public void onItemRangeChanged(int i10, int i11) {
            super.onItemRangeChanged(i10, i11);
            Button button = TssBaseMvvmModalSheet.w3(this.f43493a).f52622h;
            TssDeviceAdapter z32 = this.f43493a.z3();
            Collection f10 = z32 != null ? z32.f() : null;
            button.setEnabled(!(f10 == null || f10.isEmpty()));
        }
    }

    public static final /* synthetic */ c w3(TssBaseMvvmModalSheet tssBaseMvvmModalSheet) {
        return (c) tssBaseMvvmModalSheet.Y2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Animation A3() {
        return this.O2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String B3() {
        return this.f43491y2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final List<TssDeviceBean> C3() {
        return this.f43490x2;
    }

    /* access modifiers changed from: protected */
    public void D3() {
        if (getActivity() != null) {
            Intent intent = new Intent(getActivity(), DownloadAppGuideActivity.class);
            intent.putExtra(DownloadAppGuideActivity.Y, this.f43491y2);
            startActivity(intent);
            if (f0.g(this.f43491y2, "Tapo")) {
                y3(this.f43491y2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void E3() {
        TextView textView = ((c) Y2()).f52625k;
        f0.o(textView, "viewBinding.tssTitle");
        g.g(textView).t();
        ConstraintLayout constraintLayout = ((c) Y2()).f52623i;
        f0.o(constraintLayout, "viewBinding.singleDeviceCv");
        g.g(constraintLayout).r(new TssBaseMvvmModalSheet$initAccessibility$1(this));
        g.x(W0(), ((c) Y2()).f52625k);
    }

    /* access modifiers changed from: protected */
    public void F3() {
        Bundle arguments = getArguments();
        List list = (List) (arguments != null ? arguments.getSerializable(w9.a.f52659c) : null);
        if (list != null) {
            this.f43490x2.addAll(list);
        }
        if (this.f43490x2.isEmpty()) {
            dismiss();
        } else {
            this.f43491y2 = this.f43490x2.get(0).getBrandType();
        }
    }

    /* access modifiers changed from: protected */
    public void G3() {
        ((c) Y2()).f52625k.setText(f0.g("Deco", this.f43491y2) ? c.f.mp_tss_v2_multi_decos_found : c.f.mp_tss_v2_multi_devices_found);
        ((v9.c) Y2()).f52624j.setText(f0.g("Deco", this.f43491y2) ? c.f.mp_tss_v2_select_decos_to_setup : c.f.mp_tss_v2_select_devices_to_setup);
        ((v9.c) Y2()).f52616b.setVisibility(8);
        ((v9.c) Y2()).f52618d.setVisibility(8);
        ((v9.c) Y2()).f52617c.setVisibility(8);
        TssDeviceAdapter tssDeviceAdapter = new TssDeviceAdapter(this.f43490x2, K3(), new a(this));
        this.V2 = tssDeviceAdapter;
        tssDeviceAdapter.setHasStableIds(true);
        TssDeviceAdapter tssDeviceAdapter2 = this.V2;
        if (tssDeviceAdapter2 != null) {
            tssDeviceAdapter2.registerAdapterDataObserver(new b(this));
        }
        ((v9.c) Y2()).f52621g.setAdapter(this.V2);
    }

    /* access modifiers changed from: protected */
    public abstract void H3();

    /* access modifiers changed from: protected */
    public void I3() {
        TssDeviceBean tssDeviceBean = this.f43490x2.get(0);
        ((v9.c) Y2()).f52625k.setText(getString(c.f.mp_tss_v2_single_deco_found, tssDeviceBean.getDeviceDisplayName()));
        ((v9.c) Y2()).f52624j.setVisibility(8);
        ((v9.c) Y2()).f52620f.setVisibility(8);
        if (K3()) {
            ImageView imageView = ((v9.c) Y2()).f52616b;
            f0.o(imageView, "viewBinding.deviceIv");
            L3(imageView, x9.a.a(tssDeviceBean));
        } else {
            ((v9.c) Y2()).f52616b.setImageResource(tssDeviceBean.getDeviceImageRes());
        }
        ((v9.c) Y2()).f52618d.setText(tssDeviceBean.getDeviceDisplayName());
        ((v9.c) Y2()).f52617c.setText(tssDeviceBean.getDeviceDisplayMacAddress());
        Context context = getContext();
        if (context != null) {
            ((v9.c) Y2()).f52616b.startAnimation(AnimationUtils.loadAnimation(context, c.a.mp_tss_device_bounce));
        }
    }

    /* access modifiers changed from: protected */
    public void J3() {
        if (!this.f43490x2.isEmpty()) {
            if (this.f43490x2.size() == 1) {
                I3();
            } else {
                G3();
            }
            H3();
        }
    }

    /* access modifiers changed from: protected */
    public abstract boolean K3();

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        r2(bool);
        v2(0);
        u2(Integer.valueOf(c.b.mp_tss_svg_tplink_logo));
        C2(Integer.valueOf(c.f.mp_tss_v2_new_tplink_device));
        k2(Integer.valueOf(c.f.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.d.mp_tss_sheet_found_device));
    }

    /* access modifiers changed from: protected */
    public abstract void L3(@NotNull ImageView imageView, @NotNull TssResourceBean tssResourceBean);

    /* access modifiers changed from: protected */
    public final void M3(@Nullable TssDeviceAdapter tssDeviceAdapter) {
        this.V2 = tssDeviceAdapter;
    }

    /* access modifiers changed from: protected */
    public final void N3(@Nullable Animation animation) {
        this.O2 = animation;
    }

    /* access modifiers changed from: protected */
    public final void O3(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f43491y2 = str;
    }

    public void onDestroyView() {
        super.onDestroyView();
        Animation animation = this.O2;
        if (animation != null) {
            animation.cancel();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        F3();
        J3();
        E3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: x3 */
    public v9.c G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        v9.c a10 = v9.c.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public abstract void y3(@NotNull String str);

    /* access modifiers changed from: protected */
    @Nullable
    public final TssDeviceAdapter z3() {
        return this.V2;
    }
}
