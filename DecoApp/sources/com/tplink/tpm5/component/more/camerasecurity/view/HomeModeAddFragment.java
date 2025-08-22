package com.tplink.tpm5.component.more.camerasecurity.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.camerasecurity.adapter.a;
import com.tplink.tpm5.component.more.camerasecurity.adapter.i;
import com.tplink.tpm5.component.more.camerasecurity.adapter.j;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.i0;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import gk.rm;
import java.util.ArrayList;
import java.util.List;
import nk.b;
import sb.c;
import sb.d;

public class HomeModeAddFragment extends BaseMvvmModalSheet<rm> {
    public static final int G5 = 1;
    public static final String M4 = "home_mode_status";
    public static final int M5 = 2;
    public static final int S4 = 0;
    private int E3;
    private c E4;
    private int M3;
    private int O2;
    private y V1;
    private int V2;

    /* renamed from: b2  reason: collision with root package name */
    private i0 f61607b2;

    /* renamed from: i2  reason: collision with root package name */
    private List<String> f61608i2 = new ArrayList();

    /* renamed from: v2  reason: collision with root package name */
    private i f61609v2;

    /* renamed from: w2  reason: collision with root package name */
    private j f61610w2;

    /* renamed from: w3  reason: collision with root package name */
    private int f61611w3;

    /* renamed from: x2  reason: collision with root package name */
    private a f61612x2;

    /* renamed from: y2  reason: collision with root package name */
    private TPTopBar f61613y2;

    private void A3() {
        if (getArguments() != null && getArguments().containsKey(M4)) {
            this.O2 = getArguments().getInt(M4);
        }
    }

    private void B3() {
        if (getContext() != null) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) ((rm) this.Y).f85049b.getLayoutParams();
            bVar.bottomMargin = requireContext().getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16);
            ((rm) this.Y).f85049b.setLayoutParams(bVar);
        }
        this.E3 = 32;
        this.M3 = 32;
        i iVar = new i(requireContext(), true);
        this.f61609v2 = iVar;
        iVar.setHasStableIds(true);
        j jVar = new j();
        this.f61610w2 = jVar;
        jVar.h(getString(R.string.camera_security_devices, 0));
        a aVar = new a();
        this.f61612x2 = aVar;
        aVar.g(false);
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(this.f61610w2);
        concatAdapter.f(this.f61612x2);
        concatAdapter.f(this.f61609v2);
        ((rm) this.Y).f85049b.setAdapter(concatAdapter);
        ((rm) this.Y).f85049b.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f61609v2.n(new b4(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        this.f61613y2.setEndOptionLoadingIndicatorVisible(true);
        int i10 = this.O2;
        if (i10 == 0) {
            this.V1.u(this.f61608i2);
        } else if (i10 == 1) {
            this.f61607b2.m(this.f61608i2);
        } else {
            this.f61607b2.l(this.f61608i2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        Boolean bool;
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeAddFragment", "lambda$initView$4", new Object[]{view}))) {
            ig.a aVar = (ig.a) view.getTag();
            if (this.f61608i2.contains(aVar.e())) {
                this.f61608i2.remove(aVar.e());
            } else if (this.O2 != 0 ? this.f61608i2.size() + this.f61611w3 < this.M3 : this.f61608i2.size() + this.V2 < this.E3) {
                this.f61608i2.add(aVar.e());
            } else {
                I3();
            }
            this.f61609v2.o(this.f61608i2);
            if (this.f61608i2.isEmpty()) {
                o2(Integer.valueOf(R.string.common_add));
                bool = Boolean.FALSE;
            } else {
                n2(getString(R.string.block_list_add, String.valueOf(this.f61608i2.size())));
                bool = Boolean.TRUE;
            }
            h2(bool);
            y3(this.f61608i2.size());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(Integer num) {
        if (num != null) {
            int i10 = 0;
            this.f61613y2.setEndOptionLoadingIndicatorVisible(false);
            if (num.intValue() == 0) {
                dismiss();
            } else if (num.intValue() == -5801) {
                I3();
            } else {
                Dialog dialog = getDialog();
                String string = getString(R.string.advanced_setting_failed);
                if (W0() != null) {
                    i10 = W0().getMeasuredHeight();
                }
                b.B(dialog, string, i10);
                h2(Boolean.TRUE);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(Integer num) {
        if (num != null) {
            int i10 = 0;
            this.f61613y2.setEndOptionLoadingIndicatorVisible(false);
            if (num.intValue() == 0) {
                dismiss();
            } else if (num.intValue() == -5802) {
                I3();
            } else {
                Dialog dialog = getDialog();
                String string = getString(R.string.advanced_setting_failed);
                if (W0() != null) {
                    i10 = W0().getMeasuredHeight();
                }
                b.B(dialog, string, i10);
                h2(Boolean.TRUE);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(k kVar) {
        if (kVar != null && kVar.c() != null) {
            if (!(((CameraSecurityBean) kVar.c()).getHomeMode() == null || ((CameraSecurityBean) kVar.c()).getHomeMode().getCameraList() == null)) {
                this.V2 = ((CameraSecurityBean) kVar.c()).getHomeMode().getCameraList().size();
            }
            if (((CameraSecurityBean) kVar.c()).getHomeModeCameraMaxCount() != null) {
                this.E3 = ((CameraSecurityBean) kVar.c()).getHomeModeCameraMaxCount().intValue();
            }
            if (!(((CameraSecurityBean) kVar.c()).getLocalOnlyMode() == null || ((CameraSecurityBean) kVar.c()).getLocalOnlyMode().getCameraList() == null)) {
                this.f61611w3 = ((CameraSecurityBean) kVar.c()).getLocalOnlyMode().getCameraList().size();
            }
            if (((CameraSecurityBean) kVar.c()).getLocalOnlyModeCameraMaxCount() != null) {
                this.M3 = ((CameraSecurityBean) kVar.c()).getLocalOnlyModeCameraMaxCount().intValue();
            }
        }
    }

    public static HomeModeAddFragment H3(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(M4, i10);
        HomeModeAddFragment homeModeAddFragment = new HomeModeAddFragment();
        homeModeAddFragment.setArguments(bundle);
        return homeModeAddFragment;
    }

    private void I3() {
        x2.b w02 = new x2.b(requireActivity()).B(R.string.common_ok, (DialogInterface.OnClickListener) null);
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(this.O2 == 0 ? this.E3 : this.M3);
        w02.n(getString(R.string.camera_security_limit_reached_v2, objArr)).O();
    }

    private void J3() {
        this.V1.I().j(getViewLifecycleOwner(), new c4(this));
        this.f61607b2.q().j(getViewLifecycleOwner(), new d4(this));
        this.V1.H().j(getViewLifecycleOwner(), new e4(this));
        this.V1.V().j(getViewLifecycleOwner(), new f4(this));
    }

    /* access modifiers changed from: private */
    public void K3(List<ig.a> list) {
        if (list != null) {
            this.f61610w2.h(getString(R.string.camera_security_devices, Integer.valueOf(list.size())));
            this.f61612x2.g(true ^ list.isEmpty());
            this.f61609v2.q(list, new ArrayList());
        }
    }

    private void y3(int i10) {
        int i11;
        String string;
        if (i10 == 1) {
            ((rm) this.Y).f85049b.announceForAccessibility(getString(R.string.mp_qos_dpi_client_selected));
            i11 = R.string.camera_security_add_1_client;
        } else {
            ((rm) this.Y).f85049b.announceForAccessibility(getString(R.string.mp_qos_dpi_clients_selected, Integer.valueOf(i10)));
            if (i10 != 0) {
                string = getString(R.string.camera_security_add_clients, Integer.valueOf(i10));
                f2(string);
            }
            i11 = R.string.common_add;
        }
        string = getString(i11);
        f2(string);
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f61613y2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        A3();
        C2(Integer.valueOf(R.string.camera_security_add_camera));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_add));
        Boolean bool = Boolean.FALSE;
        h2(bool);
        U1(bool);
        V1(new a4(this));
        S1(Integer.valueOf(R.layout.sheet_camera_client_add));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (y) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.i(requireActivity())).a(y.class);
        this.f61607b2 = (i0) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.i(requireActivity())).a(i0.class);
        B3();
        J3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public rm G2(@NonNull View view, @Nullable Bundle bundle) {
        return rm.a(view);
    }
}
