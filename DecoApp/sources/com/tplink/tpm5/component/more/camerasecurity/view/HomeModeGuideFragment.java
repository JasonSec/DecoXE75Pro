package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.bean.CameraSecurityAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import gk.dp;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class HomeModeGuideFragment extends BaseMvvmModalSheet<dp> {
    /* access modifiers changed from: private */
    public y V1;

    /* renamed from: b2  reason: collision with root package name */
    private int f61618b2 = 0;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public int f61619i2;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public boolean f61620v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f61621w2;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void A(boolean z10) {
            boolean unused = HomeModeGuideFragment.this.f61620v2 = z10;
            ((dp) HomeModeGuideFragment.this.Y).f81397c.setEnabled(z10 && HomeModeGuideFragment.this.f61619i2 > 0);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void B(List list) {
            if (list == null || list.isEmpty()) {
                ((dp) HomeModeGuideFragment.this.Y).f81397c.setText(HomeModeGuideFragment.this.getString(R.string.common_add));
                ((dp) HomeModeGuideFragment.this.Y).f81397c.setEnabled(false);
                int unused = HomeModeGuideFragment.this.f61619i2 = 0;
                HomeModeGuideFragment.this.J3(0);
                return;
            }
            ((dp) HomeModeGuideFragment.this.Y).f81397c.setText(HomeModeGuideFragment.this.getString(R.string.block_list_add, String.valueOf(list.size())));
            ((dp) HomeModeGuideFragment.this.Y).f81397c.setEnabled(true);
            HomeModeGuideFragment.this.V1.N0(list);
            int unused2 = HomeModeGuideFragment.this.f61619i2 = list.size();
            HomeModeGuideFragment.this.J3(list.size());
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            if (i10 != 1) {
                CameraClientAddFragment cameraClientAddFragment = new CameraClientAddFragment();
                cameraClientAddFragment.v1(new z4(this));
                return cameraClientAddFragment;
            }
            BlockTimeSetFragment blockTimeSetFragment = new BlockTimeSetFragment();
            blockTimeSetFragment.K1(new y4(this));
            return blockTimeSetFragment;
        }

        public int getItemCount() {
            return 2;
        }
    }

    /* access modifiers changed from: private */
    public void J3(int i10) {
        if (i10 == 1) {
            ((dp) this.Y).f81398d.announceForAccessibility(getString(R.string.mp_qos_dpi_client_selected));
            return;
        }
        ((dp) this.Y).f81398d.announceForAccessibility(getString(R.string.mp_qos_dpi_clients_selected, Integer.valueOf(i10)));
    }

    private void L3() {
        ((dp) this.Y).f81398d.setAdapter(new a(this));
        ((dp) this.Y).f81398d.setOffscreenPageLimit(2);
        ((dp) this.Y).f81398d.setCurrentItem(this.f61618b2);
        ((dp) this.Y).f81398d.setUserInputEnabled(false);
    }

    private void M3() {
        L3();
        ((dp) this.Y).f81397c.setOnClickListener(new s4(this));
        ((dp) this.Y).f81400f.setOnClickListener(new t4(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(TPModalBottomSheet tPModalBottomSheet) {
        int i10 = this.f61618b2;
        if (i10 != 0) {
            if (i10 != 1) {
                tPModalBottomSheet.dismiss();
            } else {
                U3();
            }
        } else if (this.f61619i2 != 0) {
            V3();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.f61621w2 == null) {
            this.f61621w2 = new c();
        }
        if (!this.f61621w2.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            int i10 = this.f61618b2;
            if (i10 == 0) {
                u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
                q2(Integer.valueOf(R.string.talkback_back));
                this.f61618b2 = 1;
                ((dp) this.Y).f81397c.setEnabled(this.f61620v2);
                ((dp) this.Y).f81398d.setCurrentItem(this.f61618b2);
                ((dp) this.Y).f81397c.setText(R.string.biometric_complete);
                ((dp) this.Y).f81400f.setVisibility(0);
                ((dp) this.Y).f81399e.setText(R.string.camera_security_set_block_rule);
            } else if (i10 == 1) {
                this.V1.v(true);
                b.n(requireContext(), (Integer) null, (CharSequence) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.f61621w2 == null) {
            this.f61621w2 = new c();
        }
        if (!this.f61621w2.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeGuideFragment", "lambda$initView$3", new Object[]{view}))) {
            W3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(DialogInterface dialogInterface, int i10) {
        dismiss();
        p.t().a2(CameraSecurityAnalysisBean.QuitType.ADD_CAMERA);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(DialogInterface dialogInterface, int i10) {
        b.n(requireContext(), (Integer) null, (CharSequence) null);
        this.V1.v(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(Integer num) {
        if (num != null) {
            b.d();
            if (num.intValue() == 0) {
                dismiss();
            } else if (num.intValue() == -5801) {
                X3();
            } else {
                nk.b.B(getDialog(), getString(R.string.advanced_setting_failed), W0() != null ? W0().getMeasuredHeight() : 0);
            }
        }
    }

    private void U3() {
        this.f61618b2 = 0;
        ((dp) this.Y).f81398d.setCurrentItem(0);
        if (this.f61619i2 == 0) {
            ((dp) this.Y).f81397c.setEnabled(false);
            ((dp) this.Y).f81397c.setText(getString(R.string.common_add));
        } else {
            ((dp) this.Y).f81397c.setEnabled(true);
            ((dp) this.Y).f81397c.setText(getString(R.string.block_list_add, String.valueOf(this.f61619i2)));
        }
        ((dp) this.Y).f81399e.setText(getString(R.string.camera_security_add_camera));
        ((dp) this.Y).f81400f.setVisibility(8);
        q2(Integer.valueOf(R.string.talkback_close));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
    }

    private void V3() {
        new x2.b(requireActivity(), 2132017852).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new r4(this)).m(R.string.parent_control_discard_change_message).O();
    }

    private void W3() {
        new x2.b(getContext()).J(R.string.camera_security_not_set_block_time_title_v2).m(R.string.camera_security_not_set_block_time_message_v2).B(R.string.biometric_complete, new v4(this)).r(R.string.common_cancel, new w4()).O();
    }

    private void X3() {
        new x2.b(requireActivity()).B(R.string.common_ok, (DialogInterface.OnClickListener) null).n(getString(R.string.camera_security_limit_reached_v2, 32)).O();
    }

    private void Y3() {
        this.V1.I().j(getViewLifecycleOwner(), new x4(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: K3 */
    public dp G2(@NonNull View view, @Nullable Bundle bundle) {
        return dp.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_home_mode_guide));
        U1(Boolean.FALSE);
        b2(new u4(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (y) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(y.class);
        M3();
        Y3();
        g.g(((dp) this.Y).f81399e).t();
    }
}
