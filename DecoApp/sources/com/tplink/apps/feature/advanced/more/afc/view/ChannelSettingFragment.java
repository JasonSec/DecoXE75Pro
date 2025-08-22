package com.tplink.apps.feature.advanced.more.afc.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.afc.adapter.d;
import com.tplink.apps.feature.advanced.more.afc.viewmodel.AfcViewModel;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
import java.util.Locale;
import k7.u;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u001a\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/afc/view/ChannelSettingFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lk7/u;", "Lkotlin/d1;", "C3", "", "F3", "G3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "B3", "q3", "Lcom/tplink/apps/feature/advanced/more/afc/viewmodel/AfcViewModel;", "x2", "Lkotlin/p;", "E3", "()Lcom/tplink/apps/feature/advanced/more/afc/viewmodel/AfcViewModel;", "viewModel", "Lcom/tplink/apps/feature/advanced/more/afc/adapter/d;", "y2", "Lcom/tplink/apps/feature/advanced/more/afc/adapter/d;", "channelAdapter", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class ChannelSettingFragment extends Hilt_ChannelSettingFragment<u> {
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f29901x2 = r.a(new ChannelSettingFragment$viewModel$2(this));
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private d f29902y2;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/advanced/more/afc/view/ChannelSettingFragment$a", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ChannelSettingFragment f29903a;

        a(ChannelSettingFragment channelSettingFragment) {
            this.f29903a = channelSettingFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            int i10 = 0;
            if (z11) {
                ChannelSettingFragment.A3(this.f29903a).f33789c.getActionSwitch().setLoadingEnable(false);
            }
            Group group = ChannelSettingFragment.A3(this.f29903a).f33792f;
            if (z10) {
                i10 = 8;
            }
            group.setVisibility(i10);
            this.f29903a.C3();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/advanced/more/afc/view/ChannelSettingFragment$b", "Lcom/tplink/apps/feature/advanced/more/afc/adapter/d$a;", "", "channel", "Lkotlin/d1;", "a", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements d.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ChannelSettingFragment f29904a;

        b(ChannelSettingFragment channelSettingFragment) {
            this.f29904a = channelSettingFragment;
        }

        public void a(int i10) {
            TPTextView tPTextView = ChannelSettingFragment.A3(this.f29904a).f33794h;
            s0 s0Var = s0.f92571a;
            String format = String.format(Locale.getDefault(), "%s (%d)", Arrays.copyOf(new Object[]{this.f29904a.getString(c.g.mp_ad_afc_channel_select_title), Integer.valueOf(i10)}, 2));
            f0.o(format, "format(locale, format, *args)");
            tPTextView.setText(format);
            this.f29904a.C3();
        }
    }

    public static final /* synthetic */ u A3(ChannelSettingFragment channelSettingFragment) {
        return (u) channelSettingFragment.Y2();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0058, code lost:
        if ((r0 != null && r0.g() == E3().D().i()) == false) goto L_0x005c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C3() {
        /*
            r4 = this;
            t1.c r0 = r4.Y2()
            k7.u r0 = (k7.u) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33789c
            boolean r0 = r0.I()
            r1 = 1
            if (r0 == 0) goto L_0x0021
            com.tplink.apps.feature.advanced.more.afc.viewmodel.AfcViewModel r0 = r4.E3()
            com.tplink.apps.data.advanced.more.afc.model.c r0 = r0.D()
            boolean r0 = r0.h()
            r0 = r0 ^ r1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x0060
        L_0x0021:
            com.tplink.apps.feature.advanced.more.afc.viewmodel.AfcViewModel r0 = r4.E3()
            com.tplink.apps.data.advanced.more.afc.model.c r0 = r0.D()
            boolean r0 = r0.h()
            if (r0 != 0) goto L_0x005c
            com.tplink.apps.feature.advanced.more.afc.adapter.d r0 = r4.f29902y2
            r2 = 0
            if (r0 == 0) goto L_0x003c
            int r0 = r0.g()
            if (r0 != 0) goto L_0x003c
            r0 = r1
            goto L_0x003d
        L_0x003c:
            r0 = r2
        L_0x003d:
            if (r0 != 0) goto L_0x005b
            com.tplink.apps.feature.advanced.more.afc.adapter.d r0 = r4.f29902y2
            if (r0 == 0) goto L_0x0057
            int r0 = r0.g()
            com.tplink.apps.feature.advanced.more.afc.viewmodel.AfcViewModel r3 = r4.E3()
            com.tplink.apps.data.advanced.more.afc.model.c r3 = r3.D()
            int r3 = r3.i()
            if (r0 != r3) goto L_0x0057
            r0 = r1
            goto L_0x0058
        L_0x0057:
            r0 = r2
        L_0x0058:
            if (r0 != 0) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r1 = r2
        L_0x005c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
        L_0x0060:
            r4.h2(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.afc.view.ChannelSettingFragment.C3():void");
    }

    /* access modifiers changed from: private */
    public static final void D3(ChannelSettingFragment channelSettingFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(channelSettingFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        if (channelSettingFragment.F3()) {
            channelSettingFragment.G3();
            return;
        }
        AfcViewModel E3 = channelSettingFragment.E3();
        boolean I = ((u) channelSettingFragment.Y2()).f33789c.I();
        d dVar = channelSettingFragment.f29902y2;
        E3.Q(I, dVar != null ? Integer.valueOf(dVar.g()) : null);
        channelSettingFragment.dismiss();
    }

    private final AfcViewModel E3() {
        return (AfcViewModel) this.f29901x2.getValue();
    }

    private final boolean F3() {
        boolean z10 = false;
        if (((u) Y2()).f33789c.I()) {
            return false;
        }
        d dVar = this.f29902y2;
        if (dVar != null && dVar.h()) {
            z10 = true;
        }
        return !z10;
    }

    private final void G3() {
        new x2.b(requireContext()).J(c.g.mp_ad_afc_channel_switch_non_afc_title).m(c.g.mp_ad_afc_channel_switch_non_afc_message).B(c.g.mp_ad_afc_channel_switch_anyway, new v(this)).r(c.k.common_cancel, new w()).O();
    }

    /* access modifiers changed from: private */
    public static final void H3(ChannelSettingFragment channelSettingFragment, DialogInterface dialogInterface, int i10) {
        f0.p(channelSettingFragment, "this$0");
        AfcViewModel E3 = channelSettingFragment.E3();
        boolean I = ((u) channelSettingFragment.Y2()).f33789c.I();
        d dVar = channelSettingFragment.f29902y2;
        E3.Q(I, dVar != null ? Integer.valueOf(dVar.g()) : null);
        dialogInterface.dismiss();
        channelSettingFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void I3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: B3 */
    public u G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        u a10 = u.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(c.d.mp_ad_sheet_channel_setting));
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        C2(Integer.valueOf(c.g.mp_ad_afc_channel));
        o2(Integer.valueOf(c.k.common_save));
        h2(Boolean.FALSE);
        V1(new x(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ((u) Y2()).f33789c.setActionCheckedChangeListener(new a(this));
        d dVar = new d();
        this.f29902y2 = dVar;
        dVar.setHasStableIds(true);
        d dVar2 = this.f29902y2;
        if (dVar2 != null) {
            dVar2.l(new b(this));
        }
        ((u) Y2()).f33793g.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((u) Y2()).f33793g.setAdapter(this.f29902y2);
        d dVar3 = this.f29902y2;
        if (dVar3 != null) {
            dVar3.m(Integer.valueOf(E3().D().i()), E3().D().g(), E3().D().j());
        }
        if (E3().D().h()) {
            ((u) Y2()).f33789c.setActionChecked(true);
            ((u) Y2()).f33792f.setVisibility(8);
        } else {
            ((u) Y2()).f33789c.setActionChecked(false);
            ((u) Y2()).f33792f.setVisibility(0);
            TPTextView tPTextView = ((u) Y2()).f33794h;
            s0 s0Var = s0.f92571a;
            String format = String.format(Locale.getDefault(), "%s (%d)", Arrays.copyOf(new Object[]{getString(c.g.mp_ad_afc_channel_select_title), Integer.valueOf(E3().D().i())}, 2));
            f0.o(format, "format(locale, format, *args)");
            tPTextView.setText(format);
        }
        C3();
    }
}
