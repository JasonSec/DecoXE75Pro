package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.bean.CameraSecurityAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.camerasecurity.adapter.a;
import com.tplink.tpm5.component.more.camerasecurity.adapter.i;
import com.tplink.tpm5.component.more.camerasecurity.adapter.j;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.view.CameraClientAddFragment;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import gk.lm;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import x2.b;

public class BlockWhenConnectedFragment extends BaseMvvmModalSheet<lm> {
    private static final String G5 = "is_first_enter";
    private static final String M4 = "is_configure";
    private static final String S4 = "selected_auto_block";
    private List<String> E3 = new ArrayList();
    private c E4;
    private CameraClientAddFragment.a M3;
    private boolean O2;
    private y V1;
    private int V2 = 16;

    /* renamed from: b2  reason: collision with root package name */
    private j f61548b2;

    /* renamed from: i2  reason: collision with root package name */
    private j f61549i2;

    /* renamed from: v2  reason: collision with root package name */
    private i f61550v2;

    /* renamed from: w2  reason: collision with root package name */
    private i f61551w2;

    /* renamed from: w3  reason: collision with root package name */
    private List<String> f61552w3 = new ArrayList();

    /* renamed from: x2  reason: collision with root package name */
    private a f61553x2;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f61554y2;

    private void B3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(M4)) {
                this.f61554y2 = getArguments().getBoolean(M4);
            }
            if (getArguments().containsKey(S4)) {
                this.E3 = (List) getArguments().getSerializable(S4);
            }
            if (getArguments().containsKey(G5)) {
                this.O2 = getArguments().getBoolean(G5);
            }
        }
    }

    private void C3() {
        this.f61550v2 = new i(requireContext(), true);
        this.f61551w2 = new i(requireContext(), true);
        this.f61548b2 = new j();
        this.f61549i2 = new j();
        this.f61553x2 = new a();
        this.V1.B(this.E3, this.f61554y2);
        this.f61553x2.g(false);
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(this.f61548b2);
        concatAdapter.f(this.f61551w2);
        concatAdapter.f(this.f61553x2);
        concatAdapter.f(this.f61549i2);
        concatAdapter.f(this.f61550v2);
        ((lm) this.Y).f83543b.setAdapter(concatAdapter);
        c0 c0Var = (c0) ((lm) this.Y).f83543b.getItemAnimator();
        if (c0Var != null) {
            c0Var.Y(false);
        }
        if (this.f61552w3.isEmpty()) {
            o2(Integer.valueOf(R.string.common_add));
        } else {
            n2(getString(R.string.block_list_add, String.valueOf(this.f61552w3.size())));
        }
        this.f61551w2.n(new g1(this));
        this.f61550v2.n(new h1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(TPModalBottomSheet tPModalBottomSheet) {
        CameraClientAddFragment.a aVar = this.M3;
        if (aVar != null) {
            aVar.a(this.f61552w3);
        }
        if (this.O2) {
            this.V1.G0(this.f61552w3);
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(TPModalBottomSheet tPModalBottomSheet) {
        if (!this.f61552w3.isEmpty()) {
            L3();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockWhenConnectedFragment", "lambda$initView$3", new Object[]{view}))) {
            ig.a aVar = (ig.a) view.getTag();
            if (this.f61552w3.contains(aVar.e())) {
                this.f61552w3.remove(aVar.e());
            } else if (this.E3.size() + this.f61552w3.size() >= this.V2) {
                M3();
            } else {
                this.f61552w3.add(aVar.e());
            }
            this.f61551w2.o(this.f61552w3);
            if (this.f61552w3.isEmpty()) {
                h2(Boolean.FALSE);
                o2(Integer.valueOf(R.string.common_add));
            } else {
                h2(Boolean.TRUE);
                n2(getString(R.string.block_list_add, String.valueOf(this.f61552w3.size())));
            }
            z3(this.f61552w3.size());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockWhenConnectedFragment", "lambda$initView$4", new Object[]{view}))) {
            ig.a aVar = (ig.a) view.getTag();
            if (this.f61552w3.contains(aVar.e())) {
                this.f61552w3.remove(aVar.e());
            } else if (this.E3.size() + this.f61552w3.size() >= this.V2) {
                M3();
            } else {
                this.f61552w3.add(aVar.e());
            }
            this.f61550v2.o(this.f61552w3);
            if (this.f61552w3.isEmpty()) {
                h2(Boolean.FALSE);
                o2(Integer.valueOf(R.string.common_add));
            } else {
                h2(Boolean.TRUE);
                n2(getString(R.string.block_list_add, String.valueOf(this.f61552w3.size())));
            }
            z3(this.f61552w3.size());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(DialogInterface dialogInterface, int i10) {
        dismiss();
        p.t().a2(CameraSecurityAnalysisBean.QuitType.AUTO_BLOCK);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(k kVar) {
        if (kVar != null && kVar.c() != null && ((CameraSecurityBean) kVar.c()).getTriggerClientMaxCount() != null) {
            this.V2 = ((CameraSecurityBean) kVar.c()).getTriggerClientMaxCount().intValue();
        }
    }

    public static BlockWhenConnectedFragment J3(boolean z10, List<String> list, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(M4, z10);
        bundle.putBoolean(G5, z11);
        bundle.putSerializable(S4, (Serializable) list);
        BlockWhenConnectedFragment blockWhenConnectedFragment = new BlockWhenConnectedFragment();
        blockWhenConnectedFragment.setArguments(bundle);
        return blockWhenConnectedFragment;
    }

    private void L3() {
        new b(requireActivity(), 2132017852).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new f1(this)).m(R.string.parent_control_discard_change_message).O();
    }

    private void M3() {
        new b(requireActivity()).B(R.string.common_ok, (DialogInterface.OnClickListener) null).n(getString(R.string.camera_security_limit_reached_v2, Integer.valueOf(this.V2))).O();
    }

    /* access modifiers changed from: private */
    public void N3(n<List<ig.a>, List<ig.a>> nVar) {
        if (nVar != null) {
            List list = (List) nVar.f9452a;
            List list2 = (List) nVar.f9453b;
            this.f61548b2.h(getString(R.string.camera_security_phone_number, Integer.valueOf(list.size())));
            this.f61549i2.h(getString(R.string.parent_control_family_time_other_devices));
            this.f61553x2.g(true ^ list.isEmpty());
            this.f61551w2.q(list, this.f61552w3);
            this.f61550v2.q(list2, this.f61552w3);
            this.f61549i2.g(list2.isEmpty());
        }
    }

    private void z3(int i10) {
        int i11;
        String string;
        if (i10 == 1) {
            ((lm) this.Y).f83543b.announceForAccessibility(getString(R.string.mp_qos_dpi_client_selected));
            i11 = R.string.camera_security_add_1_client;
        } else {
            ((lm) this.Y).f83543b.announceForAccessibility(getString(R.string.mp_qos_dpi_clients_selected, Integer.valueOf(i10)));
            if (i10 != 0) {
                string = getString(R.string.camera_security_add_clients, Integer.valueOf(i10));
                f2(string);
            }
            i11 = R.string.common_add;
        }
        string = getString(i11);
        f2(string);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: A3 */
    public lm G2(@NonNull View view, @Nullable Bundle bundle) {
        return lm.a(view);
    }

    public void K3(CameraClientAddFragment.a aVar) {
        this.M3 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        B3();
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_add));
        Boolean bool = Boolean.FALSE;
        h2(bool);
        U1(bool);
        C2(Integer.valueOf(R.string.parent_control_add_device));
        V1(new d1(this));
        b2(new e1(this));
        S1(Integer.valueOf(R.layout.sheet_block_when_connected));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (y) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.i(requireActivity())).a(y.class);
        C3();
        this.V1.H().j(getViewLifecycleOwner(), new i1(this));
        this.V1.E().j(getViewLifecycleOwner(), new j1(this));
    }
}
