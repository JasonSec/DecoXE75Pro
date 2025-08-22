package com.tplink.apps.feature.lan.ip.lanip.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b5\u00106J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\u0012\u0010\u001c\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\u0012\u0010\u001e\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\u0012\u0010 \u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\u0012\u0010\"\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\u0012\u0010$\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J$\u0010,\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0014J\u0012\u0010-\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010*H\u0014J\b\u0010.\u001a\u00020\u0003H\u0016R\u001b\u00104\u001a\u00020/8FX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/h;", "Lkotlin/d1;", "P1", "Lcom/tplink/apps/data/lan/ip/lanip/model/c;", "ipv6", "r2", "l2", "k2", "p2", "n2", "m2", "Lcom/tplink/apps/data/lan/ip/lanip/model/j;", "sitePrefixInfo", "o2", "", "isChecked", "h2", "x2", "y2", "A2", "Landroid/text/Editable;", "s", "z2", "B2", "hasFocus", "i2", "j2", "u2", "v2", "e2", "f2", "b2", "c2", "s2", "t2", "q2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "d2", "l1", "onResume", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "o", "Lkotlin/p;", "g2", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "viewModel", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class LanIpIpv6Fragment extends Hilt_LanIpIpv6Fragment<s7.h> {

    /* renamed from: p  reason: collision with root package name */
    private static sb.c f32124p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32125o = FragmentViewModelLazyKt.h(this, n0.d(LanIpViewModel.class), new LanIpIpv6Fragment$special$$inlined$activityViewModels$default$1(this), new LanIpIpv6Fragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new LanIpIpv6Fragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32126a;

        a(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32126a = lanIpIpv6Fragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32126a.j2(editable);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32127a;

        b(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32127a = lanIpIpv6Fragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32127a.v2(editable);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32128a;

        c(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32128a = lanIpIpv6Fragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32128a.f2(editable);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32129a;

        d(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32129a = lanIpIpv6Fragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32129a.c2(editable);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32130a;

        e(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32130a = lanIpIpv6Fragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32130a.t2(editable);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$f", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32131a;

        f(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32131a = lanIpIpv6Fragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                this.f32131a.h2(z10);
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$g", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32132a;

        g(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32132a = lanIpIpv6Fragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32132a.B2(editable);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$h", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class h implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32133a;

        h(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32133a = lanIpIpv6Fragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                this.f32133a.g2().A0(z10);
                this.f32133a.g2().j0().n(Boolean.valueOf(this.f32133a.g2().s()));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$i", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class i implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32134a;

        i(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32134a = lanIpIpv6Fragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                LanIpIpv6Fragment.G1(this.f32134a).f34884o.getActionSwitch().setChecked(z10);
                this.f32134a.g2().B0(z10);
                this.f32134a.g2().j0().n(Boolean.valueOf(this.f32134a.g2().s()));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$j", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class j implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32135a;

        j(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32135a = lanIpIpv6Fragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                this.f32135a.x2(z10);
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$k", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class k implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32136a;

        k(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32136a = lanIpIpv6Fragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32136a.z2(editable);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment$l", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class l implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv6Fragment f32137a;

        l(LanIpIpv6Fragment lanIpIpv6Fragment) {
            this.f32137a = lanIpIpv6Fragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                LanIpIpv6Fragment.G1(this.f32137a).f34879j.getActionSwitch().setChecked(z10);
                LanIpIpv6Fragment.G1(this.f32137a).f34879j.K(z10);
                LanIpIpv6Fragment.G1(this.f32137a).f34880k.setVisibility(z10 ? 0 : 8);
                this.f32137a.g2().z0(z10);
                this.f32137a.g2().j0().n(Boolean.valueOf(this.f32137a.g2().s()));
            }
        }
    }

    private final void A2() {
        int i10;
        TPTextField tPTextField;
        TPTextField tPTextField2 = ((s7.h) N0()).D;
        f0.o(tPTextField2, "viewBinding.ulaTf");
        if (tPTextField2.getVisibility() == 0) {
            if (!vd.b.l(((s7.h) N0()).D.getText()) || !g2().D(((s7.h) N0()).D.getText()) || !g2().I(((s7.h) N0()).D.getText())) {
                tPTextField = ((s7.h) N0()).D;
                i10 = c.e.mp_wl_lanip_invalid_ipv6_prefix_error;
            } else if (!g2().H(((s7.h) N0()).D.getText()) || !g2().I(((s7.h) N0()).D.getText())) {
                tPTextField = ((s7.h) N0()).D;
                i10 = c.e.mp_wl_lanip_invalid_ula_prefix_error;
            } else {
                g2().I0(((s7.h) N0()).D.getText());
                return;
            }
            tPTextField.setError((CharSequence) getString(i10));
            g2().Z0(false);
            g2().j0().n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public final void B2(Editable editable) {
        androidx.lifecycle.f0<Boolean> f0Var;
        Boolean bool;
        com.tplink.apps.data.lan.ip.lanip.model.j r10;
        com.tplink.apps.data.lan.ip.lanip.model.k j10;
        com.tplink.apps.data.lan.ip.lanip.model.j r11;
        com.tplink.apps.data.lan.ip.lanip.model.k j11;
        String str = null;
        if (editable == null || editable.length() == 0) {
            ((s7.h) N0()).D.setError((CharSequence) null);
            com.tplink.apps.data.lan.ip.lanip.model.c f10 = g2().N().f();
            if (!(f10 == null || (r11 = f10.r()) == null || (j11 = r11.j()) == null)) {
                str = j11.k();
            }
            if (f0.g(str, "static")) {
                g2().Z0(false);
            }
            g2().j0().n(Boolean.FALSE);
            return;
        }
        String obj = editable.toString();
        com.tplink.apps.data.lan.ip.lanip.model.c f11 = g2().N().f();
        if (f0.g(obj, (f11 == null || (r10 = f11.r()) == null || (j10 = r10.j()) == null) ? null : j10.i())) {
            ((s7.h) N0()).D.setError((CharSequence) null);
            g2().Z0(true);
            f0Var = g2().j0();
            bool = Boolean.valueOf(g2().s());
        } else {
            ((s7.h) N0()).D.setError((CharSequence) null);
            g2().Z0(true);
            f0Var = g2().j0();
            bool = Boolean.TRUE;
        }
        f0Var.n(bool);
    }

    public static final /* synthetic */ s7.h G1(LanIpIpv6Fragment lanIpIpv6Fragment) {
        return (s7.h) lanIpIpv6Fragment.N0();
    }

    private final void P1() {
        ((s7.h) N0()).f34877h.getActionSwitch().setOnUserCheckedChangeListener(new f(this));
        ((s7.h) N0()).f34873d.setOnClickListener(new d0(this));
        ((s7.h) N0()).f34884o.getActionSwitch().setOnUserCheckedChangeListener(new i(this));
        ((s7.h) N0()).f34894y.getActionSwitch().setOnUserCheckedChangeListener(new j(this));
        ((s7.h) N0()).B.setOnClickListener(new f0(this));
        EditText editText = ((s7.h) N0()).A.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new g0(this));
        }
        ((s7.h) N0()).A.addTextChangedListener(new k(this));
        ((s7.h) N0()).f34879j.getActionSwitch().setOnUserCheckedChangeListener(new l(this));
        EditText editText2 = ((s7.h) N0()).f34880k.getEditText();
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new h0(this));
        }
        ((s7.h) N0()).f34880k.addTextChangedListener(new a(this));
        EditText editText3 = ((s7.h) N0()).f34891v.getEditText();
        if (editText3 != null) {
            editText3.setFilters(new InputFilter[]{new InputFilter.AllCaps()});
        }
        EditText editText4 = ((s7.h) N0()).f34891v.getEditText();
        if (editText4 != null) {
            editText4.setOnFocusChangeListener(new i0(this));
        }
        ((s7.h) N0()).f34891v.addTextChangedListener(new b(this));
        EditText editText5 = ((s7.h) N0()).f34875f.getEditText();
        if (editText5 != null) {
            editText5.setFilters(new InputFilter[]{new InputFilter.AllCaps()});
        }
        EditText editText6 = ((s7.h) N0()).f34875f.getEditText();
        if (editText6 != null) {
            editText6.setOnFocusChangeListener(new j0(this));
        }
        ((s7.h) N0()).f34875f.addTextChangedListener(new c(this));
        EditText editText7 = ((s7.h) N0()).f34871b.getEditText();
        if (editText7 != null) {
            editText7.setOnFocusChangeListener(new k0(this));
        }
        ((s7.h) N0()).f34871b.addTextChangedListener(new d(this));
        ((s7.h) N0()).f34889t.setOnClickListener(new l0(this));
        EditText editText8 = ((s7.h) N0()).f34887r.getEditText();
        if (editText8 != null) {
            editText8.setOnFocusChangeListener(new b0(this));
        }
        ((s7.h) N0()).f34887r.addTextChangedListener(new e(this));
        ((s7.h) N0()).E.setOnClickListener(new c0(this));
        EditText editText9 = ((s7.h) N0()).D.getEditText();
        if (editText9 != null) {
            editText9.setOnFocusChangeListener(new e0(this));
        }
        ((s7.h) N0()).D.addTextChangedListener(new g(this));
        ((s7.h) N0()).f34882m.getActionSwitch().setOnUserCheckedChangeListener(new h(this));
    }

    /* access modifiers changed from: private */
    public static final void Q1(LanIpIpv6Fragment lanIpIpv6Fragment, View view, boolean z10) {
        f0.p(lanIpIpv6Fragment, "this$0");
        lanIpIpv6Fragment.s2(z10);
    }

    /* access modifiers changed from: private */
    public static final void R1(LanIpIpv6Fragment lanIpIpv6Fragment, View view) {
        if (f32124p == null) {
            f32124p = new sb.c();
        }
        if (!f32124p.b(sb.d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment", "addListener$lambda$11", new Object[]{view}))) {
            f0.p(lanIpIpv6Fragment, "this$0");
            androidx.navigation.fragment.f.a(lanIpIpv6Fragment).V(c.b.action_lanIpFragment_to_ULAPrefixTypeFragment);
        }
    }

    /* access modifiers changed from: private */
    public static final void S1(LanIpIpv6Fragment lanIpIpv6Fragment, View view, boolean z10) {
        f0.p(lanIpIpv6Fragment, "this$0");
        if (!z10) {
            lanIpIpv6Fragment.A2();
        }
    }

    /* access modifiers changed from: private */
    public static final void T1(LanIpIpv6Fragment lanIpIpv6Fragment, View view) {
        if (f32124p == null) {
            f32124p = new sb.c();
        }
        if (!f32124p.b(sb.d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment", "addListener$lambda$2", new Object[]{view}))) {
            f0.p(lanIpIpv6Fragment, "this$0");
            androidx.navigation.fragment.f.a(lanIpIpv6Fragment).V(c.b.action_lanIpFragment_to_addressTypeFragment);
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(LanIpIpv6Fragment lanIpIpv6Fragment, View view) {
        if (f32124p == null) {
            f32124p = new sb.c();
        }
        if (!f32124p.b(sb.d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment", "addListener$lambda$3", new Object[]{view}))) {
            f0.p(lanIpIpv6Fragment, "this$0");
            androidx.navigation.fragment.f.a(lanIpIpv6Fragment).V(c.b.action_lanIpFragment_to_ULAPrefixTypeFragment);
        }
    }

    /* access modifiers changed from: private */
    public static final void V1(LanIpIpv6Fragment lanIpIpv6Fragment, View view, boolean z10) {
        f0.p(lanIpIpv6Fragment, "this$0");
        if (!z10) {
            lanIpIpv6Fragment.y2();
        }
    }

    /* access modifiers changed from: private */
    public static final void W1(LanIpIpv6Fragment lanIpIpv6Fragment, View view, boolean z10) {
        f0.p(lanIpIpv6Fragment, "this$0");
        lanIpIpv6Fragment.i2(z10);
    }

    /* access modifiers changed from: private */
    public static final void X1(LanIpIpv6Fragment lanIpIpv6Fragment, View view, boolean z10) {
        f0.p(lanIpIpv6Fragment, "this$0");
        lanIpIpv6Fragment.u2(z10);
    }

    /* access modifiers changed from: private */
    public static final void Y1(LanIpIpv6Fragment lanIpIpv6Fragment, View view, boolean z10) {
        f0.p(lanIpIpv6Fragment, "this$0");
        lanIpIpv6Fragment.e2(z10);
    }

    /* access modifiers changed from: private */
    public static final void Z1(LanIpIpv6Fragment lanIpIpv6Fragment, View view, boolean z10) {
        f0.p(lanIpIpv6Fragment, "this$0");
        lanIpIpv6Fragment.b2(z10);
    }

    /* access modifiers changed from: private */
    public static final void a2(LanIpIpv6Fragment lanIpIpv6Fragment, View view) {
        if (f32124p == null) {
            f32124p = new sb.c();
        }
        if (!f32124p.b(sb.d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv6Fragment", "addListener$lambda$9", new Object[]{view}))) {
            f0.p(lanIpIpv6Fragment, "this$0");
            androidx.navigation.fragment.f.a(lanIpIpv6Fragment).V(c.b.action_lanIpFragment_to_sitePrefixTypeFragment);
        }
    }

    private final void b2(boolean z10) {
        if (!z10) {
            int i10 = 0;
            if (!(((s7.h) N0()).f34871b.getText().length() == 0)) {
                Integer X0 = t.X0(((s7.h) N0()).f34871b.getText());
                if ((X0 != null ? X0.intValue() : 0) >= 1) {
                    Integer X02 = t.X0(((s7.h) N0()).f34871b.getText());
                    if ((X02 != null ? X02.intValue() : 0) <= 172800) {
                        LanIpViewModel g22 = g2();
                        Integer X03 = t.X0(((s7.h) N0()).f34871b.getText());
                        if (X03 != null) {
                            i10 = X03.intValue();
                        }
                        g22.x0(i10);
                        return;
                    }
                }
                ((s7.h) N0()).f34871b.setError((CharSequence) getString(c.e.mp_wl_lanip_lease_time_error));
                g2().S0(false);
                g2().j0().n(Boolean.FALSE);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void c2(Editable editable) {
        androidx.lifecycle.f0<Boolean> j02;
        Boolean bool;
        com.tplink.apps.data.lan.ip.lanip.model.a m10;
        if (editable == null || editable.length() == 0) {
            ((s7.h) N0()).f34871b.setError((CharSequence) getString(c.e.mp_wl_lanip_lease_time_error));
            g2().S0(false);
            j02 = g2().j0();
            bool = Boolean.FALSE;
        } else {
            Integer X0 = t.X0(editable.toString());
            com.tplink.apps.data.lan.ip.lanip.model.c f10 = g2().N().f();
            if (f0.g(X0, (f10 == null || (m10 = f10.m()) == null) ? null : m10.f())) {
                ((s7.h) N0()).f34871b.setError((CharSequence) null);
                g2().S0(true);
                j02 = g2().j0();
                bool = Boolean.valueOf(g2().s());
            } else {
                ((s7.h) N0()).f34871b.setError((CharSequence) null);
                g2().S0(true);
                j02 = g2().j0();
                bool = Boolean.TRUE;
            }
        }
        j02.n(bool);
    }

    private final void e2(boolean z10) {
        androidx.lifecycle.f0<Boolean> f0Var;
        Boolean bool;
        TPTextField tPTextField;
        int i10;
        if (!z10) {
            if (!g2().t(((s7.h) N0()).f34875f.getText()) || f0.g(((s7.h) N0()).f34875f.getText(), "0")) {
                tPTextField = ((s7.h) N0()).f34875f;
                i10 = c.e.mp_wl_lanip_dhcp_address_error;
            } else if (!g2().t(((s7.h) N0()).f34891v.getText()) || f0.g(((s7.h) N0()).f34891v.getText(), "0")) {
                g2().P0(true);
                f0Var = g2().j0();
                bool = Boolean.valueOf(g2().s());
                f0Var.n(bool);
            } else if (!g2().u(((s7.h) N0()).f34891v.getText(), ((s7.h) N0()).f34875f.getText())) {
                tPTextField = ((s7.h) N0()).f34875f;
                i10 = c.e.mp_wl_lanip_start_greater_than_end_error;
            } else {
                g2().X0(true);
                g2().P0(true);
                LanIpViewModel g22 = g2();
                g22.u0(g2().O() + ((s7.h) N0()).f34875f.getText());
                return;
            }
            tPTextField.setError((CharSequence) getString(i10));
            g2().P0(false);
            f0Var = g2().j0();
            bool = Boolean.FALSE;
            f0Var.n(bool);
        }
    }

    /* access modifiers changed from: private */
    public final void f2(Editable editable) {
        androidx.lifecycle.f0<Boolean> f0Var;
        Boolean bool;
        com.tplink.apps.data.lan.ip.lanip.model.a m10;
        if (editable == null || editable.length() == 0) {
            ((s7.h) N0()).f34875f.setError((CharSequence) getString(c.e.mp_wl_lanip_please_enter_ipv6_address));
            g2().P0(false);
            g2().j0().n(Boolean.FALSE);
            return;
        }
        String obj = editable.toString();
        com.tplink.apps.data.lan.ip.lanip.model.c f10 = g2().N().f();
        if (f0.g(obj, (f10 == null || (m10 = f10.m()) == null) ? null : m10.g())) {
            ((s7.h) N0()).f34875f.setError((CharSequence) null);
            g2().P0(true);
            f0Var = g2().j0();
            bool = Boolean.valueOf(g2().s());
        } else {
            ((s7.h) N0()).f34875f.setError((CharSequence) null);
            g2().P0(true);
            f0Var = g2().j0();
            bool = Boolean.TRUE;
        }
        f0Var.n(bool);
    }

    /* access modifiers changed from: private */
    public final void h2(boolean z10) {
        g2().v0(z10);
        com.tplink.apps.data.lan.ip.lanip.model.c f10 = g2().N().f();
        if (f10 != null) {
            r2(f10);
        }
        g2().j0().n(Boolean.valueOf(g2().s()));
    }

    private final void i2(boolean z10) {
        if (!z10) {
            int i10 = 0;
            if (!(((s7.h) N0()).f34880k.getText().length() == 0)) {
                Integer X0 = t.X0(((s7.h) N0()).f34880k.getText());
                if ((X0 != null ? X0.intValue() : 0) >= 10) {
                    Integer X02 = t.X0(((s7.h) N0()).f34880k.getText());
                    if ((X02 != null ? X02.intValue() : 0) <= 1440) {
                        LanIpViewModel g22 = g2();
                        Integer X03 = t.X0(((s7.h) N0()).f34880k.getText());
                        if (X03 != null) {
                            i10 = X03.intValue();
                        }
                        g22.y0(i10);
                        return;
                    }
                }
                ((s7.h) N0()).f34880k.setError((CharSequence) getString(c.e.mp_wl_lanip_life_time_error));
                g2().T0(false);
                g2().j0().n(Boolean.FALSE);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void j2(Editable editable) {
        androidx.lifecycle.f0<Boolean> f0Var;
        Boolean bool;
        com.tplink.apps.data.lan.ip.lanip.model.h o10;
        if (editable == null || editable.length() == 0) {
            ((s7.h) N0()).f34880k.setError((CharSequence) getString(c.e.mp_wl_lanip_life_time_error));
            g2().T0(false);
            g2().j0().n(Boolean.FALSE);
            return;
        }
        Integer X0 = t.X0(editable.toString());
        com.tplink.apps.data.lan.ip.lanip.model.c f10 = g2().N().f();
        if (f0.g(X0, (f10 == null || (o10 = f10.o()) == null) ? null : o10.j())) {
            ((s7.h) N0()).f34880k.setError((CharSequence) null);
            g2().T0(true);
            f0Var = g2().j0();
            bool = Boolean.valueOf(g2().s());
        } else {
            ((s7.h) N0()).f34880k.setError((CharSequence) null);
            g2().T0(true);
            f0Var = g2().j0();
            bool = Boolean.TRUE;
        }
        f0Var.n(bool);
    }

    private final void k2(com.tplink.apps.data.lan.ip.lanip.model.c cVar) {
        TPTextField tPTextField;
        String g10;
        String h10;
        int i10 = 0;
        ((s7.h) N0()).f34872c.setVisibility(0);
        Integer num = null;
        if (f0.g(cVar.l(), "radvd")) {
            ((s7.h) N0()).f34873d.setContentText(c.e.mp_wl_lanip_address_type_radvd);
            ((s7.h) N0()).f34883n.setVisibility(0);
            ((s7.h) N0()).f34892w.setVisibility(0);
            ((s7.h) N0()).f34878i.setVisibility(0);
            ((s7.h) N0()).f34874e.setVisibility(8);
            TPSwitch actionSwitch = ((s7.h) N0()).f34884o.getActionSwitch();
            com.tplink.apps.data.lan.ip.lanip.model.h o10 = cVar.o();
            actionSwitch.setChecked(o10 != null ? f0.g(o10.l(), Boolean.TRUE) : false);
            p2(cVar);
            TPSwitch actionSwitch2 = ((s7.h) N0()).f34879j.getActionSwitch();
            com.tplink.apps.data.lan.ip.lanip.model.h o11 = cVar.o();
            actionSwitch2.setChecked(o11 != null ? f0.g(o11.k(), Boolean.TRUE) : false);
            TPTwoLineItemView tPTwoLineItemView = ((s7.h) N0()).f34879j;
            com.tplink.apps.data.lan.ip.lanip.model.h o12 = cVar.o();
            tPTwoLineItemView.K(o12 != null ? f0.g(o12.k(), Boolean.TRUE) : false);
            TPTextField tPTextField2 = ((s7.h) N0()).f34880k;
            com.tplink.apps.data.lan.ip.lanip.model.h o13 = cVar.o();
            if (!(o13 != null ? f0.g(o13.k(), Boolean.TRUE) : false)) {
                i10 = 8;
            }
            tPTextField2.setVisibility(i10);
            tPTextField = ((s7.h) N0()).f34880k;
            com.tplink.apps.data.lan.ip.lanip.model.h o14 = cVar.o();
            if (o14 != null) {
                num = o14.j();
            }
        } else {
            ((s7.h) N0()).f34873d.setContentText(c.e.mp_wl_lanip_internet_connection_ipv6_dns_stateful);
            ((s7.h) N0()).f34883n.setVisibility(8);
            ((s7.h) N0()).f34892w.setVisibility(8);
            ((s7.h) N0()).f34878i.setVisibility(8);
            ((s7.h) N0()).f34874e.setVisibility(0);
            ((s7.h) N0()).f34891v.setPrefixText(g2().c0());
            TPTextField tPTextField3 = ((s7.h) N0()).f34891v;
            com.tplink.apps.data.lan.ip.lanip.model.a m10 = cVar.m();
            tPTextField3.setText((m10 == null || (h10 = m10.h()) == null) ? null : g2().R(h10));
            ((s7.h) N0()).f34875f.setPrefixText(g2().O());
            TPTextField tPTextField4 = ((s7.h) N0()).f34875f;
            com.tplink.apps.data.lan.ip.lanip.model.a m11 = cVar.m();
            tPTextField4.setText((m11 == null || (g10 = m11.g()) == null) ? null : g2().R(g10));
            tPTextField = ((s7.h) N0()).f34871b;
            com.tplink.apps.data.lan.ip.lanip.model.a m12 = cVar.m();
            if (m12 != null) {
                num = m12.f();
            }
        }
        tPTextField.setText(String.valueOf(num));
    }

    private final void l2(com.tplink.apps.data.lan.ip.lanip.model.c cVar) {
        ((s7.h) N0()).f34881l.setVisibility(8);
        TPSwitch actionSwitch = ((s7.h) N0()).f34877h.getActionSwitch();
        Boolean n10 = cVar.n();
        Boolean bool = Boolean.TRUE;
        actionSwitch.setChecked(f0.g(n10, bool));
        if (f0.g(cVar.n(), bool)) {
            k2(cVar);
            n2(cVar);
            return;
        }
        ((s7.h) N0()).f34872c.setVisibility(8);
        ((s7.h) N0()).f34883n.setVisibility(8);
        ((s7.h) N0()).f34892w.setVisibility(8);
        ((s7.h) N0()).f34878i.setVisibility(8);
        ((s7.h) N0()).f34874e.setVisibility(8);
        ((s7.h) N0()).f34888s.setVisibility(8);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x00d4, code lost:
        r1 = r1.h();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void m2(com.tplink.apps.data.lan.ip.lanip.model.c r6) {
        /*
            r5 = this;
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f34892w
            r1 = 8
            r0.setVisibility(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f34878i
            r0.setVisibility(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34877h
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            java.lang.Boolean r2 = r6.n()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r3)
            r0.setChecked(r2)
            java.lang.Boolean r0 = r6.n()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 == 0) goto L_0x013e
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f34872c
            r2 = 0
            r0.setVisibility(r2)
            java.lang.String r0 = r6.l()
            java.lang.String r4 = "radvd"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            if (r0 == 0) goto L_0x008f
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34873d
            int r4 = com.tplink.apps.feature.ip.c.e.mp_wl_lanip_address_type_radvd
            r0.setContentText((int) r4)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f34883n
            r0.setVisibility(r2)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f34874e
            r0.setVisibility(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34884o
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            java.lang.Boolean r1 = r6.p()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            r0.setChecked(r1)
            goto L_0x0134
        L_0x008f:
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34873d
            int r3 = com.tplink.apps.feature.ip.c.e.mp_wl_lanip_internet_connection_ipv6_dns_stateful
            r0.setContentText((int) r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f34883n
            r0.setVisibility(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f34874e
            r0.setVisibility(r2)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f34891v
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r1 = r5.g2()
            java.lang.String r1 = r1.c0()
            r0.setPrefixText(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f34891v
            com.tplink.apps.data.lan.ip.lanip.model.a r1 = r6.m()
            r2 = 0
            if (r1 == 0) goto L_0x00e3
            java.lang.String r1 = r1.h()
            if (r1 == 0) goto L_0x00e3
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r3 = r5.g2()
            java.lang.String r1 = r3.R(r1)
            goto L_0x00e4
        L_0x00e3:
            r1 = r2
        L_0x00e4:
            r0.setText(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f34875f
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r1 = r5.g2()
            java.lang.String r1 = r1.O()
            r0.setPrefixText(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f34875f
            com.tplink.apps.data.lan.ip.lanip.model.a r1 = r6.m()
            if (r1 == 0) goto L_0x0117
            java.lang.String r1 = r1.g()
            if (r1 == 0) goto L_0x0117
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r3 = r5.g2()
            java.lang.String r1 = r3.R(r1)
            goto L_0x0118
        L_0x0117:
            r1 = r2
        L_0x0118:
            r0.setText(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f34871b
            com.tplink.apps.data.lan.ip.lanip.model.a r1 = r6.m()
            if (r1 == 0) goto L_0x012d
            java.lang.Integer r2 = r1.f()
        L_0x012d:
            java.lang.String r1 = java.lang.String.valueOf(r2)
            r0.setText(r1)
        L_0x0134:
            com.tplink.apps.data.lan.ip.lanip.model.j r6 = r6.r()
            if (r6 == 0) goto L_0x0175
            r5.o2(r6)
            goto L_0x0175
        L_0x013e:
            t1.c r6 = r5.N0()
            s7.h r6 = (s7.h) r6
            com.tplink.design.card.TPConstraintCardView r6 = r6.f34872c
            r6.setVisibility(r1)
            t1.c r6 = r5.N0()
            s7.h r6 = (s7.h) r6
            com.tplink.design.card.TPConstraintCardView r6 = r6.f34883n
            r6.setVisibility(r1)
            t1.c r6 = r5.N0()
            s7.h r6 = (s7.h) r6
            com.tplink.design.card.TPConstraintCardView r6 = r6.f34874e
            r6.setVisibility(r1)
            t1.c r6 = r5.N0()
            s7.h r6 = (s7.h) r6
            com.tplink.design.card.TPConstraintCardView r6 = r6.f34888s
            r6.setVisibility(r1)
            t1.c r6 = r5.N0()
            s7.h r6 = (s7.h) r6
            com.tplink.design.card.TPConstraintCardView r6 = r6.f34881l
            r6.setVisibility(r1)
        L_0x0175:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanIpIpv6Fragment.m2(com.tplink.apps.data.lan.ip.lanip.model.c):void");
    }

    private final void n2(com.tplink.apps.data.lan.ip.lanip.model.c cVar) {
        if (f0.g(cVar.t(), "delegated")) {
            ((s7.h) N0()).f34889t.setContentText(c.e.mp_wl_lanip_delegated);
            ((s7.h) N0()).f34886q.setVisibility(8);
        } else {
            ((s7.h) N0()).f34889t.setContentText(c.k.common_static);
            ((s7.h) N0()).f34886q.setVisibility(0);
            ((s7.h) N0()).f34887r.setText(cVar.q());
            ((s7.h) N0()).f34885p.setContentText(String.valueOf(cVar.s()));
        }
        ((s7.h) N0()).f34890u.setVisibility(8);
    }

    private final void o2(com.tplink.apps.data.lan.ip.lanip.model.j jVar) {
        boolean z10 = false;
        ((s7.h) N0()).f34888s.setVisibility(0);
        String i10 = jVar.i();
        if (i10 != null) {
            int hashCode = i10.hashCode();
            int i11 = 8;
            if (hashCode != -892481938) {
                if (hashCode != -370814081) {
                    if (hashCode == 115882 && i10.equals("ula")) {
                        ((s7.h) N0()).f34889t.setContentText(c.e.mp_wl_lanip_ula);
                        ((s7.h) N0()).f34886q.setVisibility(8);
                        ((s7.h) N0()).f34890u.setVisibility(0);
                        com.tplink.apps.data.lan.ip.lanip.model.k j10 = jVar.j();
                        Integer num = null;
                        if (f0.g(j10 != null ? j10.k() : null, "auto")) {
                            ((s7.h) N0()).E.setContentText(c.e.mp_wl_lanip_auto_generated);
                            ((s7.h) N0()).E.K(false);
                            ((s7.h) N0()).f34889t.K(true);
                            ((s7.h) N0()).D.setVisibility(8);
                            ((s7.h) N0()).f34893x.setVisibility(8);
                        } else {
                            ((s7.h) N0()).E.setContentText(c.k.common_static);
                            ((s7.h) N0()).D.setVisibility(0);
                            TPTextField tPTextField = ((s7.h) N0()).D;
                            com.tplink.apps.data.lan.ip.lanip.model.k j11 = jVar.j();
                            tPTextField.setText(j11 != null ? j11.i() : null);
                            ((s7.h) N0()).f34893x.setVisibility(0);
                            TPTwoLineItemView tPTwoLineItemView = ((s7.h) N0()).f34893x;
                            com.tplink.apps.data.lan.ip.lanip.model.k j12 = jVar.j();
                            if (j12 != null) {
                                num = j12.j();
                            }
                            tPTwoLineItemView.setContentText(String.valueOf(num));
                        }
                        TPConstraintCardView tPConstraintCardView = ((s7.h) N0()).f34881l;
                        f0.o(tPConstraintCardView, "viewBinding.nat66Card");
                        com.tplink.apps.data.lan.ip.lanip.model.k j13 = jVar.j();
                        if (j13 != null ? f0.g(j13.l(), Boolean.TRUE) : false) {
                            i11 = 0;
                        }
                        tPConstraintCardView.setVisibility(i11);
                        TPSwitch actionSwitch = ((s7.h) N0()).f34882m.getActionSwitch();
                        com.tplink.apps.data.lan.ip.lanip.model.k j14 = jVar.j();
                        if (j14 != null) {
                            z10 = f0.g(j14.h(), Boolean.TRUE);
                        }
                        actionSwitch.setChecked(z10);
                        return;
                    }
                    return;
                } else if (i10.equals("delegated")) {
                    ((s7.h) N0()).f34889t.setContentText(c.e.mp_wl_lanip_delegated);
                    ((s7.h) N0()).f34886q.setVisibility(8);
                } else {
                    return;
                }
            } else if (i10.equals("static")) {
                ((s7.h) N0()).f34889t.setContentText(c.k.common_static);
                ((s7.h) N0()).f34886q.setVisibility(0);
                ((s7.h) N0()).f34887r.setText(jVar.g());
                ((s7.h) N0()).f34885p.setContentText(String.valueOf(jVar.h()));
            } else {
                return;
            }
            ((s7.h) N0()).f34890u.setVisibility(8);
            ((s7.h) N0()).f34881l.setVisibility(8);
        }
    }

    private final void p2(com.tplink.apps.data.lan.ip.lanip.model.c cVar) {
        TPSwitch actionSwitch = ((s7.h) N0()).f34894y.getActionSwitch();
        com.tplink.apps.data.lan.ip.lanip.model.h o10 = cVar.o();
        actionSwitch.setChecked(o10 != null ? f0.g(o10.n(), Boolean.TRUE) : false);
        TPTwoLineItemView tPTwoLineItemView = ((s7.h) N0()).f34894y;
        com.tplink.apps.data.lan.ip.lanip.model.h o11 = cVar.o();
        tPTwoLineItemView.K(o11 != null ? f0.g(o11.n(), Boolean.TRUE) : false);
        TPTwoLineItemView tPTwoLineItemView2 = ((s7.h) N0()).B;
        com.tplink.apps.data.lan.ip.lanip.model.h o12 = cVar.o();
        tPTwoLineItemView2.setVisibility(o12 != null ? f0.g(o12.n(), Boolean.TRUE) : false ? 0 : 8);
        com.tplink.apps.data.lan.ip.lanip.model.h o13 = cVar.o();
        Integer num = null;
        if (f0.g(o13 != null ? o13.p() : null, "static")) {
            ((s7.h) N0()).B.setContentText(c.k.common_static);
            ((s7.h) N0()).B.K(true);
            ((s7.h) N0()).C.setVisibility(0);
            TPTextField tPTextField = ((s7.h) N0()).A;
            com.tplink.apps.data.lan.ip.lanip.model.h o14 = cVar.o();
            tPTextField.setText(o14 != null ? o14.m() : null);
            TPTwoLineItemView tPTwoLineItemView3 = ((s7.h) N0()).f34895z;
            com.tplink.apps.data.lan.ip.lanip.model.h o15 = cVar.o();
            if (o15 != null) {
                num = o15.o();
            }
            tPTwoLineItemView3.setContentText(String.valueOf(num));
            return;
        }
        ((s7.h) N0()).B.setContentText(c.e.mp_wl_lanip_auto_generated);
        ((s7.h) N0()).B.K(false);
        ((s7.h) N0()).C.setVisibility(8);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x008d, code lost:
        if ((r0 != null ? kotlin.jvm.internal.f0.g(r0.l(), r2) : false) != false) goto L_0x008f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x01e1  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x01e4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void q2(com.tplink.apps.data.lan.ip.lanip.model.c r6) {
        /*
            r5 = this;
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34877h
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            r1 = 8
            r0.setVisibility(r1)
            java.lang.Boolean r0 = r6.n()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x0028
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34877h
            int r3 = com.tplink.apps.design.c.k.common_on
            goto L_0x0032
        L_0x0028:
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34877h
            int r3 = com.tplink.apps.design.c.k.common_off
        L_0x0032:
            r0.setContentText((int) r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34873d
            r3 = 0
            r0.setClickable(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34873d
            android.widget.ImageView r0 = r0.getEndIcon()
            r0.setVisibility(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34884o
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            r0.setVisibility(r1)
            java.lang.Boolean r0 = r6.p()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x0073
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r5.g2()
            boolean r0 = r0.h0()
            if (r0 != 0) goto L_0x008f
        L_0x0073:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r5.g2()
            boolean r0 = r0.h0()
            if (r0 != 0) goto L_0x009a
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r6.o()
            if (r0 == 0) goto L_0x008c
            java.lang.Boolean r0 = r0.l()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            goto L_0x008d
        L_0x008c:
            r0 = r3
        L_0x008d:
            if (r0 == 0) goto L_0x009a
        L_0x008f:
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34884o
            int r4 = com.tplink.apps.design.c.k.common_on
            goto L_0x00a4
        L_0x009a:
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34884o
            int r4 = com.tplink.apps.design.c.k.common_off
        L_0x00a4:
            r0.setContentText((int) r4)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34894y
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            r0.setVisibility(r1)
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r6.o()
            if (r0 == 0) goto L_0x00c5
            java.lang.Boolean r0 = r0.n()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            goto L_0x00c6
        L_0x00c5:
            r0 = r3
        L_0x00c6:
            if (r0 == 0) goto L_0x00d3
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34894y
            int r4 = com.tplink.apps.design.c.k.common_on
            goto L_0x00dd
        L_0x00d3:
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34894y
            int r4 = com.tplink.apps.design.c.k.common_off
        L_0x00dd:
            r0.setContentText((int) r4)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.B
            r0.setClickable(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.B
            android.widget.ImageView r0 = r0.getEndIcon()
            r0.setVisibility(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.A
            r0.setEnabled(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34879j
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            r0.setVisibility(r1)
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r6.o()
            if (r0 == 0) goto L_0x0123
            java.lang.Boolean r0 = r0.k()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            goto L_0x0124
        L_0x0123:
            r0 = r3
        L_0x0124:
            if (r0 == 0) goto L_0x0131
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34879j
            int r4 = com.tplink.apps.design.c.k.common_on
            goto L_0x013b
        L_0x0131:
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34879j
            int r4 = com.tplink.apps.design.c.k.common_off
        L_0x013b:
            r0.setContentText((int) r4)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f34880k
            r0.setEnabled(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f34891v
            r0.setEnabled(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f34875f
            r0.setEnabled(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f34871b
            r0.setEnabled(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34889t
            r0.setClickable(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34889t
            android.widget.ImageView r0 = r0.getEndIcon()
            r0.setVisibility(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f34887r
            r0.setEnabled(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.E
            r0.setClickable(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.E
            android.widget.ImageView r0 = r0.getEndIcon()
            r0.setVisibility(r1)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.D
            r0.setEnabled(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34882m
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            r0.setVisibility(r1)
            com.tplink.apps.data.lan.ip.lanip.model.j r6 = r6.r()
            if (r6 == 0) goto L_0x01d7
            com.tplink.apps.data.lan.ip.lanip.model.k r6 = r6.j()
            if (r6 == 0) goto L_0x01d7
            java.lang.Boolean r6 = r6.h()
            boolean r3 = kotlin.jvm.internal.f0.g(r6, r2)
        L_0x01d7:
            t1.c r6 = r5.N0()
            s7.h r6 = (s7.h) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f34882m
            if (r3 == 0) goto L_0x01e4
            int r0 = com.tplink.apps.design.c.k.common_on
            goto L_0x01e6
        L_0x01e4:
            int r0 = com.tplink.apps.design.c.k.common_off
        L_0x01e6:
            r6.setContentText((int) r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanIpIpv6Fragment.q2(com.tplink.apps.data.lan.ip.lanip.model.c):void");
    }

    /* access modifiers changed from: private */
    public final void r2(com.tplink.apps.data.lan.ip.lanip.model.c cVar) {
        if (g2().h0()) {
            m2(cVar);
        } else {
            l2(cVar);
        }
        if (g2().i0()) {
            q2(cVar);
        }
    }

    private final void s2(boolean z10) {
        TPTextField tPTextField;
        int i10;
        if (!z10) {
            if (!vd.b.l(((s7.h) N0()).f34887r.getText()) || !g2().D(((s7.h) N0()).f34887r.getText()) || !g2().G(((s7.h) N0()).f34887r.getText()) || f0.g(((s7.h) N0()).f34887r.getText(), "::")) {
                tPTextField = ((s7.h) N0()).f34887r;
                i10 = c.e.mp_wl_lanip_invalid_ipv6_prefix_error;
            } else if (!g2().F(((s7.h) N0()).f34887r.getText())) {
                tPTextField = ((s7.h) N0()).f34887r;
                i10 = c.e.mp_wl_lanip_invalid_site_prefix_error;
            } else {
                g2().E0(((s7.h) N0()).f34887r.getText());
                return;
            }
            tPTextField.setError((CharSequence) getString(i10));
            g2().V0(false);
            g2().j0().n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0054, code lost:
        if (kotlin.jvm.internal.f0.g(r3, "static") != false) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x009d, code lost:
        if (kotlin.jvm.internal.f0.g(r2, r4 != null ? r4.q() : null) == false) goto L_0x009f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00dd, code lost:
        if (kotlin.jvm.internal.f0.g(r6, (r2 == null || (r2 = r2.r()) == null) ? null : r2.g()) != false) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00df, code lost:
        r0 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void t2(android.text.Editable r6) {
        /*
            r5 = this;
            r0 = 0
            r1 = 1
            if (r6 == 0) goto L_0x000d
            int r2 = r6.length()
            if (r2 != 0) goto L_0x000b
            goto L_0x000d
        L_0x000b:
            r2 = r0
            goto L_0x000e
        L_0x000d:
            r2 = r1
        L_0x000e:
            r3 = 0
            if (r2 == 0) goto L_0x006b
            t1.c r6 = r5.N0()
            s7.h r6 = (s7.h) r6
            com.tplink.design.text.TPTextField r6 = r6.f34887r
            r6.setError((java.lang.CharSequence) r3)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r6 = r5.g2()
            com.tplink.apps.data.lan.ip.lanip.model.e r6 = r6.N()
            com.tplink.apps.data.lan.ip.lanip.model.c r6 = r6.f()
            if (r6 == 0) goto L_0x002f
            java.lang.String r6 = r6.t()
            goto L_0x0030
        L_0x002f:
            r6 = r3
        L_0x0030:
            java.lang.String r1 = "static"
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r1)
            if (r6 != 0) goto L_0x0056
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r6 = r5.g2()
            com.tplink.apps.data.lan.ip.lanip.model.e r6 = r6.N()
            com.tplink.apps.data.lan.ip.lanip.model.c r6 = r6.f()
            if (r6 == 0) goto L_0x0050
            com.tplink.apps.data.lan.ip.lanip.model.j r6 = r6.r()
            if (r6 == 0) goto L_0x0050
            java.lang.String r3 = r6.i()
        L_0x0050:
            boolean r6 = kotlin.jvm.internal.f0.g(r3, r1)
            if (r6 == 0) goto L_0x005d
        L_0x0056:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r6 = r5.g2()
            r6.V0(r0)
        L_0x005d:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r6 = r5.g2()
            androidx.lifecycle.f0 r6 = r6.j0()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r6.n(r0)
            return
        L_0x006b:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r2 = r5.g2()
            com.tplink.apps.data.lan.ip.lanip.model.e r2 = r2.N()
            com.tplink.apps.data.lan.ip.lanip.model.c r2 = r2.f()
            if (r2 == 0) goto L_0x007e
            java.lang.String r2 = r2.q()
            goto L_0x007f
        L_0x007e:
            r2 = r3
        L_0x007f:
            if (r2 == 0) goto L_0x009f
            java.lang.String r2 = r6.toString()
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r4 = r5.g2()
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r4.N()
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x0098
            java.lang.String r4 = r4.q()
            goto L_0x0099
        L_0x0098:
            r4 = r3
        L_0x0099:
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r4)
            if (r2 != 0) goto L_0x00df
        L_0x009f:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r2 = r5.g2()
            com.tplink.apps.data.lan.ip.lanip.model.e r2 = r2.N()
            com.tplink.apps.data.lan.ip.lanip.model.c r2 = r2.f()
            if (r2 == 0) goto L_0x00b8
            com.tplink.apps.data.lan.ip.lanip.model.j r2 = r2.r()
            if (r2 == 0) goto L_0x00b8
            java.lang.String r2 = r2.g()
            goto L_0x00b9
        L_0x00b8:
            r2 = r3
        L_0x00b9:
            if (r2 == 0) goto L_0x00e0
            java.lang.String r6 = r6.toString()
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r2 = r5.g2()
            com.tplink.apps.data.lan.ip.lanip.model.e r2 = r2.N()
            com.tplink.apps.data.lan.ip.lanip.model.c r2 = r2.f()
            if (r2 == 0) goto L_0x00d8
            com.tplink.apps.data.lan.ip.lanip.model.j r2 = r2.r()
            if (r2 == 0) goto L_0x00d8
            java.lang.String r2 = r2.g()
            goto L_0x00d9
        L_0x00d8:
            r2 = r3
        L_0x00d9:
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r2)
            if (r6 == 0) goto L_0x00e0
        L_0x00df:
            r0 = r1
        L_0x00e0:
            t1.c r6 = r5.N0()
            s7.h r6 = (s7.h) r6
            com.tplink.design.text.TPTextField r6 = r6.f34887r
            r6.setError((java.lang.CharSequence) r3)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r6 = r5.g2()
            r6.V0(r1)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r6 = r5.g2()
            androidx.lifecycle.f0 r6 = r6.j0()
            if (r0 == 0) goto L_0x0109
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r5.g2()
            boolean r0 = r0.s()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x010b
        L_0x0109:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
        L_0x010b:
            r6.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanIpIpv6Fragment.t2(android.text.Editable):void");
    }

    private final void u2(boolean z10) {
        androidx.lifecycle.f0<Boolean> f0Var;
        Boolean bool;
        if (!z10) {
            if (!g2().t(((s7.h) N0()).f34891v.getText()) || f0.g(((s7.h) N0()).f34891v.getText(), "0")) {
                ((s7.h) N0()).f34891v.setError((CharSequence) getString(c.e.mp_wl_lanip_dhcp_address_error));
                g2().X0(false);
            } else if (!g2().t(((s7.h) N0()).f34875f.getText()) || f0.g(((s7.h) N0()).f34875f.getText(), "0")) {
                g2().X0(true);
                f0Var = g2().j0();
                bool = Boolean.valueOf(g2().s());
                f0Var.n(bool);
            } else if (!g2().u(((s7.h) N0()).f34891v.getText(), ((s7.h) N0()).f34875f.getText())) {
                ((s7.h) N0()).f34875f.setError((CharSequence) getString(c.e.mp_wl_lanip_start_greater_than_end_error));
                g2().P0(false);
            } else {
                g2().X0(true);
                g2().P0(true);
                LanIpViewModel g22 = g2();
                g22.G0(g2().c0() + ((s7.h) N0()).f34891v.getText());
                return;
            }
            f0Var = g2().j0();
            bool = Boolean.FALSE;
            f0Var.n(bool);
        }
    }

    /* access modifiers changed from: private */
    public final void v2(Editable editable) {
        androidx.lifecycle.f0<Boolean> f0Var;
        Boolean bool;
        com.tplink.apps.data.lan.ip.lanip.model.a m10;
        if (f0.g(((s7.h) N0()).f34875f.getError(), getString(c.e.mp_wl_lanip_start_greater_than_end_error))) {
            ((s7.h) N0()).f34875f.setError((CharSequence) null);
        }
        if (editable == null || editable.length() == 0) {
            ((s7.h) N0()).f34891v.setError((CharSequence) getString(c.e.mp_wl_lanip_please_enter_ipv6_address));
            g2().X0(false);
            g2().j0().n(Boolean.FALSE);
            return;
        }
        String obj = editable.toString();
        com.tplink.apps.data.lan.ip.lanip.model.c f10 = g2().N().f();
        if (f0.g(obj, (f10 == null || (m10 = f10.m()) == null) ? null : m10.h())) {
            ((s7.h) N0()).f34891v.setError((CharSequence) null);
            g2().X0(true);
            f0Var = g2().j0();
            bool = Boolean.valueOf(g2().s());
        } else {
            ((s7.h) N0()).f34891v.setError((CharSequence) null);
            g2().X0(true);
            f0Var = g2().j0();
            bool = Boolean.TRUE;
        }
        f0Var.n(bool);
    }

    /* access modifiers changed from: private */
    public static final void w2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0057, code lost:
        if (kotlin.jvm.internal.f0.g((r3 == null || (r3 = r3.o()) == null) ? null : r3.p(), "static") != false) goto L_0x005b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x2(boolean r6) {
        /*
            r5 = this;
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34894y
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            r0.setChecked(r6)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34894y
            r0.K(r6)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.B
            r1 = 0
            r2 = 8
            if (r6 == 0) goto L_0x0029
            r3 = r1
            goto L_0x002a
        L_0x0029:
            r3 = r2
        L_0x002a:
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            s7.h r0 = (s7.h) r0
            androidx.constraintlayout.widget.Group r0 = r0.C
            if (r6 == 0) goto L_0x005a
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r3 = r5.g2()
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r3.N()
            com.tplink.apps.data.lan.ip.lanip.model.c r3 = r3.f()
            if (r3 == 0) goto L_0x0050
            com.tplink.apps.data.lan.ip.lanip.model.h r3 = r3.o()
            if (r3 == 0) goto L_0x0050
            java.lang.String r3 = r3.p()
            goto L_0x0051
        L_0x0050:
            r3 = 0
        L_0x0051:
            java.lang.String r4 = "static"
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r1 = r2
        L_0x005b:
            r0.setVisibility(r1)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r5.g2()
            r0.J0(r6)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r6 = r5.g2()
            androidx.lifecycle.f0 r6 = r6.j0()
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r5.g2()
            boolean r0 = r0.s()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanIpIpv6Fragment.x2(boolean):void");
    }

    private final void y2() {
        int i10;
        TPTextField tPTextField;
        if (!vd.b.l(((s7.h) N0()).A.getText()) || !g2().D(((s7.h) N0()).A.getText()) || !g2().I(((s7.h) N0()).A.getText())) {
            tPTextField = ((s7.h) N0()).A;
            i10 = c.e.mp_wl_lanip_invalid_ipv6_prefix_error;
        } else if (!g2().H(((s7.h) N0()).A.getText()) || !g2().I(((s7.h) N0()).A.getText())) {
            tPTextField = ((s7.h) N0()).A;
            i10 = c.e.mp_wl_lanip_invalid_ula_prefix_error;
        } else {
            g2().I0(((s7.h) N0()).A.getText());
            return;
        }
        tPTextField.setError((CharSequence) getString(i10));
        g2().Z0(false);
        g2().j0().n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public final void z2(Editable editable) {
        androidx.lifecycle.f0<Boolean> f0Var;
        Boolean bool;
        com.tplink.apps.data.lan.ip.lanip.model.h o10;
        com.tplink.apps.data.lan.ip.lanip.model.h o11;
        com.tplink.apps.data.lan.ip.lanip.model.h o12;
        String str = null;
        if (editable == null || editable.length() == 0) {
            ((s7.h) N0()).A.setError((CharSequence) null);
            com.tplink.apps.data.lan.ip.lanip.model.c f10 = g2().N().f();
            if ((f10 == null || (o12 = f10.o()) == null) ? false : f0.g(o12.n(), Boolean.TRUE)) {
                com.tplink.apps.data.lan.ip.lanip.model.c f11 = g2().N().f();
                if (!(f11 == null || (o11 = f11.o()) == null)) {
                    str = o11.p();
                }
                if (f0.g(str, "static")) {
                    g2().Z0(false);
                }
            }
            g2().j0().n(Boolean.FALSE);
            return;
        }
        String obj = editable.toString();
        com.tplink.apps.data.lan.ip.lanip.model.c f12 = g2().N().f();
        if (f0.g(obj, (f12 == null || (o10 = f12.o()) == null) ? null : o10.m())) {
            ((s7.h) N0()).A.setError((CharSequence) null);
            g2().Z0(true);
            f0Var = g2().j0();
            bool = Boolean.valueOf(g2().s());
        } else {
            ((s7.h) N0()).A.setError((CharSequence) null);
            g2().Z0(true);
            f0Var = g2().j0();
            bool = Boolean.TRUE;
        }
        f0Var.n(bool);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: d2 */
    public s7.h q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        s7.h d10 = s7.h.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    @NotNull
    public final LanIpViewModel g2() {
        return (LanIpViewModel) this.f32125o.getValue();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        P1();
        g2().Z().j(getViewLifecycleOwner(), new a0(new LanIpIpv6Fragment$subscribeViewModel$1(this)));
    }

    public void onResume() {
        super.onResume();
        g2().M0();
        com.tplink.apps.data.lan.ip.lanip.model.c f10 = g2().N().f();
        if (f10 != null) {
            r2(f10);
        }
        g2().p();
    }
}
