package com.tplink.tpm5.component.more.camerasecurity.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import gk.jm;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import nk.b;
import sb.c;
import sb.d;

public class HomeModeBlockTimeFragment extends BaseMvvmModalSheet<jm> {
    private y V1;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f61614b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f61615i2;

    /* renamed from: v2  reason: collision with root package name */
    private TPTopBar f61616v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f61617w2;

    private void E3() {
        g.g(((jm) this.Y).f83006j).t();
        g.g(((jm) this.Y).f83001e).t();
        g.g(((jm) this.Y).f83004h).g();
        g.g(((jm) this.Y).f83008l).g();
        g.g(((jm) this.Y).f83009m).t();
    }

    private void F3() {
        ((jm) this.Y).f83009m.setVisibility(0);
        ((jm) this.Y).f83002f.setOnClickListener(new n4(this));
        ((jm) this.Y).f83011o.setOnClickListener(new o4(this));
        ((jm) this.Y).f83007k.setOnClickListener(new p4(this));
        ((jm) this.Y).f82998b.setOnClickListener(new q4(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(TPModalBottomSheet tPModalBottomSheet) {
        this.V1.v(true);
        this.f61616v2.setEndOptionLoadingIndicatorVisible(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(TPModalBottomSheet tPModalBottomSheet) {
        if (this.f61615i2 || this.f61614b2) {
            U3();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.f61617w2 == null) {
            this.f61617w2 = new c();
        }
        if (!this.f61617w2.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeBlockTimeFragment", "lambda$initView$3", new Object[]{view}))) {
            R3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view) {
        if (this.f61617w2 == null) {
            this.f61617w2 = new c();
        }
        if (!this.f61617w2.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeBlockTimeFragment", "lambda$initView$4", new Object[]{view}))) {
            R3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        if (this.f61617w2 == null) {
            this.f61617w2 = new c();
        }
        if (!this.f61617w2.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeBlockTimeFragment", "lambda$initView$5", new Object[]{view}))) {
            if (this.f61615i2) {
                S3();
            } else {
                T3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.f61617w2 == null) {
            this.f61617w2 = new c();
        }
        if (!this.f61617w2.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeBlockTimeFragment", "lambda$initView$6", new Object[]{view}))) {
            T3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(TimeBlockBean timeBlockBean) {
        boolean z10 = true;
        if (timeBlockBean == null || timeBlockBean.getEnable() == null || Boolean.FALSE.equals(timeBlockBean.getEnable())) {
            ((jm) this.Y).f83003g.setVisibility(0);
            ((jm) this.Y).f83004h.setVisibility(8);
            ((jm) this.Y).f83004h.setContentText((int) R.string.common_off);
            this.f61614b2 = false;
        } else {
            ((jm) this.Y).f83003g.setVisibility(8);
            ((jm) this.Y).f83004h.setVisibility(0);
            ((jm) this.Y).f83004h.setContentText(Objects.equals(timeBlockBean.getMode(), "daily") ? R.string.smart_device_schedule_repeat_everyday : R.string.family_care_time_mode_workday);
            this.f61614b2 = true;
        }
        if (!this.f61614b2 && !this.f61615i2) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(List list) {
        if (list != null) {
            W3(list.size());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(List list) {
        if (list != null) {
            W3(list.size());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(Integer num) {
        if (num != null) {
            int i10 = 0;
            this.f61616v2.setEndOptionLoadingIndicatorVisible(false);
            if (num.intValue() == 0) {
                dismiss();
                return;
            }
            Dialog dialog = getDialog();
            String string = getString(R.string.advanced_setting_failed);
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            b.B(dialog, string, i10);
            h2(Boolean.TRUE);
        }
    }

    private void R3() {
        BlockScheduleSetFragment blockScheduleSetFragment = new BlockScheduleSetFragment();
        blockScheduleSetFragment.C3(new l4(this));
        blockScheduleSetFragment.show(getChildFragmentManager(), BlockScheduleSetFragment.class.getName());
    }

    private void S3() {
        BlockWhenArriveHomeFragment blockWhenArriveHomeFragment = new BlockWhenArriveHomeFragment();
        blockWhenArriveHomeFragment.G3(new h4(this));
        blockWhenArriveHomeFragment.show(getChildFragmentManager(), BlockWhenArriveHomeFragment.class.getName());
    }

    private void T3() {
        BlockWhenConnectedFragment J3 = BlockWhenConnectedFragment.J3(true, new ArrayList(), true);
        J3.K3(new k4(this));
        J3.show(getChildFragmentManager(), BlockWhenConnectedFragment.class.getName());
    }

    private void U3() {
        new x2.b(requireActivity(), 2132017852).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new m4(this)).m(R.string.parent_control_discard_change_message).O();
    }

    private void V3() {
        this.V1.I().j(getViewLifecycleOwner(), new j4(this));
    }

    private void W3(int i10) {
        String str;
        boolean z10 = true;
        if (i10 == 0) {
            ((jm) this.Y).f82999c.setVisibility(0);
            ((jm) this.Y).f83008l.setVisibility(8);
            ((jm) this.Y).f83008l.setContentText(getString(R.string.common_off));
            this.f61615i2 = false;
        } else {
            ((jm) this.Y).f82999c.setVisibility(8);
            ((jm) this.Y).f83008l.setVisibility(0);
            TPTwoLineItemView tPTwoLineItemView = ((jm) this.Y).f83008l;
            if (i10 == 1) {
                str = getString(R.string.camera_security_mobile_phone_added_single);
            } else {
                str = getString(R.string.camera_security_mobile_phone_added_multi, Integer.valueOf(i10));
            }
            tPTwoLineItemView.setContentText(str);
            this.f61615i2 = true;
        }
        if (!this.f61614b2 && !this.f61615i2) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: D3 */
    public jm G2(@NonNull View view, @Nullable Bundle bundle) {
        return jm.a(view);
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f61616v2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        Boolean bool = Boolean.FALSE;
        h2(bool);
        S1(Integer.valueOf(R.layout.sheet_block_time_set));
        U1(bool);
        V1(new g4(this));
        b2(new i4(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (y) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(y.class);
        F3();
        V3();
        E3();
    }
}
