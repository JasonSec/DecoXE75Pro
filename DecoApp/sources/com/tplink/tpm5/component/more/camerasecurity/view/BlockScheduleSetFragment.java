package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.bean.CameraSecurityAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean;
import com.tplink.tpm5.component.more.camerasecurity.view.BlockScheduleFragment;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import gk.im;
import x2.b;

public class BlockScheduleSetFragment extends BaseMvvmModalSheet<im> {
    private y V1;

    /* renamed from: b2  reason: collision with root package name */
    private BlockScheduleFragment.a f61519b2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(TimeBlockBean timeBlockBean) {
        this.V1.Q0(timeBlockBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(DialogInterface dialogInterface, int i10) {
        dismiss();
        p.t().a2(CameraSecurityAnalysisBean.QuitType.TIMING_BLOCK);
    }

    private void D3(String str, BlockScheduleFragment blockScheduleFragment) {
        f0 u10 = getChildFragmentManager().u();
        BlockScheduleFragment blockScheduleFragment2 = (BlockScheduleFragment) getChildFragmentManager().s0(str);
        blockScheduleFragment.v2(new f0(this));
        if (blockScheduleFragment2 == null || !blockScheduleFragment2.isAdded()) {
            u10.g(R.id.set_block_schedule_fcv, blockScheduleFragment, str);
        } else {
            u10.T(blockScheduleFragment2);
        }
        u10.r();
    }

    private void E3() {
        new b(requireActivity(), 2132017852).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new g0(this)).m(R.string.parent_control_discard_change_message).O();
    }

    private void x3() {
        D3(BlockScheduleFragment.class.getName(), BlockScheduleFragment.r2(true));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(TPModalBottomSheet tPModalBottomSheet) {
        BlockScheduleFragment.a aVar = this.f61519b2;
        if (aVar != null) {
            aVar.a(this.V1.T());
        }
        this.V1.E0();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(TPModalBottomSheet tPModalBottomSheet) {
        if (this.V1.c0()) {
            E3();
        } else {
            dismiss();
        }
    }

    public void C3(BlockScheduleFragment.a aVar) {
        this.f61519b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        C2(Integer.valueOf(R.string.camera_security_block_schedule));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_done));
        h2(Boolean.TRUE);
        V1(new d0(this));
        b2(new e0(this));
        S1(Integer.valueOf(R.layout.sheet_block_schedule_set));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (y) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(y.class);
        x3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public im G2(@NonNull View view, @Nullable Bundle bundle) {
        return im.a(view);
    }
}
