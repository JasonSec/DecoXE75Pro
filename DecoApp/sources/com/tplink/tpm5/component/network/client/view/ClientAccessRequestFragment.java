package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.ClientAccessControlAdapter;
import com.tplink.tpm5.component.network.client.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.network.client.viewmodel.b0;
import gk.an;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;

public class ClientAccessRequestFragment extends BaseMvvmModalSheet<an> {
    private ClientAccessControlAdapter V1;

    /* renamed from: b2  reason: collision with root package name */
    private b0 f72558b2;

    /* renamed from: i2  reason: collision with root package name */
    private b f72559i2;

    class a implements ClientAccessControlAdapter.a {
        a() {
        }

        public void a(View view) {
            kj.b bVar = (kj.b) view.getTag();
            if (bVar != null) {
                ClientAccessRequestFragment.this.E3(bVar.b(), true);
            }
        }

        public void b(View view) {
            kj.b bVar = (kj.b) view.getTag();
            if (bVar != null) {
                ClientAccessRequestFragment.this.T3(bVar.b());
            }
        }
    }

    public interface b {
        void onFinish();
    }

    /* access modifiers changed from: private */
    public void E3(String str, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.f72558b2.F0(z10, arrayList);
    }

    private ArrayList<kj.b> G3(List<ClientAccessBean> list) {
        ArrayList<kj.b> arrayList = new ArrayList<>();
        if (list != null) {
            for (ClientAccessBean next : list) {
                arrayList.add(new kj.b(next.getMac(), next.getClientType(), next.getTimestamp()));
            }
        }
        return arrayList;
    }

    private void H3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        D2(getString(R.string.wifi_access_requests, ""));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        f2(getString(R.string.common_close));
        U1(Boolean.FALSE);
        V1(new a1(this));
        S1(Integer.valueOf(R.layout.sheet_client_access_request));
    }

    private void I3() {
        ClientAccessControlAdapter clientAccessControlAdapter = new ClientAccessControlAdapter(requireContext(), G3(this.f72558b2.N().f()));
        this.V1 = clientAccessControlAdapter;
        ((an) this.Y).f80570b.setAdapter(clientAccessControlAdapter);
        this.V1.m(new a());
        if (getDialog() != null) {
            getDialog().setOnDismissListener(new z0(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(TPModalBottomSheet tPModalBottomSheet) {
        b bVar = this.f72559i2;
        if (bVar != null) {
            bVar.onFinish();
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(DialogInterface dialogInterface) {
        b bVar = this.f72559i2;
        if (bVar != null) {
            bVar.onFinish();
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(String str, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        E3(str, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(String str, DialogInterface dialogInterface, int i10) {
        this.V1.n(str, false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(String str, DialogInterface dialogInterface) {
        this.V1.n(str, false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 O3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(Pair pair) {
        String str;
        if (pair != null) {
            if (((Integer) pair.second).intValue() == -5701) {
                W3((String) pair.first, getString(R.string.allowlist_limit_reached, Integer.valueOf(this.f72558b2.W())));
                str = null;
            } else if (((Integer) pair.second).intValue() == 1) {
                str = getString(R.string.client_approved_to_join_this_network, pair.first);
            } else if (((Integer) pair.second).intValue() == 2) {
                str = getString(R.string.client_rejected_to_join_this_network, pair.first);
            } else {
                str = getString(R.string.common_save_failed);
            }
            if (str != null) {
                TPSnackBar.p(((an) this.Y).getRoot(), str, new y0());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent(requireContext(), ClientAccessControlActivity.class));
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(String str, DialogInterface dialogInterface, int i10) {
        this.V1.n(str, true);
        dialogInterface.dismiss();
    }

    public static ClientAccessRequestFragment S3() {
        return new ClientAccessRequestFragment();
    }

    /* access modifiers changed from: private */
    public void T3(String str) {
        new x2.b(requireContext()).m(R.string.reject_client_access_request_dashboard).B(R.string.common_reject, new v0(this, str)).r(R.string.common_cancel, new w0(this, str)).x(new x0(this, str)).O();
    }

    private void V3() {
        this.f72558b2.N().j(getViewLifecycleOwner(), new t0(this));
        this.f72558b2.C().j(getViewLifecycleOwner(), new u0(this));
    }

    private void W3(String str, String str2) {
        new x2.b(requireContext()).J(R.string.allowlist_limit_reached_title).n(str2).r(R.string.go_to_wifi_access_control, new r0(this)).B(R.string.common_cancel, new s0(this, str)).O();
    }

    /* access modifiers changed from: private */
    public void X3(List<ClientAccessBean> list) {
        if (list == null || list.isEmpty()) {
            dismiss();
            return;
        }
        this.V1.o(G3(list));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: F3 */
    public an G2(@NonNull View view, @Nullable Bundle bundle) {
        return an.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        H3();
    }

    public void U3(b bVar) {
        this.f72559i2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f72558b2 = (b0) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(b0.class);
        I3();
        V3();
    }
}
