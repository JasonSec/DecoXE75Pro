package com.tplink.tpm5.component.quicksetup.view.common.tips;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.viewmodel.f;
import gk.bp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import sb.c;
import sb.d;

public class GrantLocationPermissionFragment extends BaseMvvmModalSheet<bp> {

    /* renamed from: x2  reason: collision with root package name */
    private static final long f78001x2 = 300;

    /* renamed from: y2  reason: collision with root package name */
    private static final String f78002y2 = "EXTRA_AUTO_SHOW";
    private g<String[]> V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f78003b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f78004i2;

    /* renamed from: v2  reason: collision with root package name */
    private f f78005v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f78006w2;

    public interface a {
        void a();

        void b();

        void c();

        void onDismiss();
    }

    private void A3() {
        a aVar = this.f78003b2;
        if (aVar != null) {
            aVar.a();
        }
    }

    private void B3() {
        a aVar = this.f78003b2;
        if (aVar != null) {
            aVar.b();
        }
        U2().postDelayed(new e(this), 300);
    }

    /* access modifiers changed from: private */
    public void C3(@NonNull Map<String, Boolean> map) {
        this.f78005v2.y();
        boolean z10 = true;
        boolean z11 = true;
        for (Map.Entry next : map.entrySet()) {
            if ("android.permission.ACCESS_FINE_LOCATION".equals(next.getKey()) && Boolean.FALSE.equals(next.getValue())) {
                z10 = false;
            } else if ("android.permission.ACCESS_COARSE_LOCATION".equals(next.getKey()) && Boolean.FALSE.equals(next.getValue())) {
                z11 = false;
            }
        }
        if (!z10 || !z11) {
            dismiss();
        } else {
            D3();
        }
    }

    private void D3() {
        a aVar = this.f78003b2;
        if (aVar != null) {
            aVar.c();
        }
        dismiss();
    }

    private void E3() {
        com.tplink.design.util.accessibility.g.x(W0(), ((bp) this.Y).f80818h);
    }

    private void F3() {
        this.f78004i2 = false;
        if (getArguments() != null) {
            this.f78004i2 = getArguments().getBoolean(f78002y2, false);
        }
        this.V1 = registerForActivityResult(new b.l(), new b(this));
    }

    private void G3() {
        ((bp) this.Y).f80814d.setOnClickListener(new c(this));
        ((bp) this.Y).f80813c.setOnClickListener(new d(this));
        ((bp) this.Y).f80813c.setVisibility(8);
    }

    private boolean H3() {
        return ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(TPModalBottomSheet tPModalBottomSheet) {
        if (this.f78004i2) {
            tPModalBottomSheet.dismiss();
        } else {
            A3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view) {
        if (this.f78006w2 == null) {
            this.f78006w2 = new c();
        }
        if (!this.f78006w2.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/tips/GrantLocationPermissionFragment", "lambda$initView$1", new Object[]{view}))) {
            if (H3()) {
                D3();
            } else if (this.f78005v2.q() || P3()) {
                ArrayList arrayList = new ArrayList();
                y3(arrayList, "android.permission.ACCESS_COARSE_LOCATION");
                y3(arrayList, "android.permission.ACCESS_FINE_LOCATION");
                this.V1.b((String[]) arrayList.toArray(new String[0]));
            } else {
                Q3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        if (this.f78006w2 == null) {
            this.f78006w2 = new c();
        }
        if (!this.f78006w2.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/tips/GrantLocationPermissionFragment", "lambda$initView$2", new Object[]{view}))) {
            B3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(DialogInterface dialogInterface, int i10) {
        if (getActivity() != null) {
            startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getActivity().getPackageName())));
        }
        dialogInterface.dismiss();
    }

    @NonNull
    public static GrantLocationPermissionFragment N3(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f78002y2, z10);
        GrantLocationPermissionFragment grantLocationPermissionFragment = new GrantLocationPermissionFragment();
        grantLocationPermissionFragment.setArguments(bundle);
        return grantLocationPermissionFragment;
    }

    private boolean P3() {
        return androidx.core.app.b.r(requireActivity(), "android.permission.ACCESS_COARSE_LOCATION") && androidx.core.app.b.r(requireActivity(), "android.permission.ACCESS_FINE_LOCATION");
    }

    private void Q3() {
        new x2.b(requireContext()).L(R.layout.layout_top_image_dlg).B(R.string.common_go_to_settings, new g(this)).r(R.string.common_cancel, new h()).O();
    }

    private void y3(List<String> list, String str) {
        if (ContextCompat.checkSelfPermission(requireContext(), str) != 0) {
            list.add(str);
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        setCancelable(false);
        a2(false);
        Y1(TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN);
        q2(Integer.valueOf(R.string.talkback_close));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        S1(Integer.valueOf(R.layout.sheet_grant_location_permission));
        b2(new f(this));
    }

    public void O3(a aVar) {
        this.f78003b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        return true;
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f78003b2;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    public void onStart() {
        if (H3()) {
            D3();
        }
        super.onStart();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f78005v2 = (f) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((Fragment) this)).a(f.class);
        F3();
        G3();
        E3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public bp G2(@NonNull View view, @Nullable Bundle bundle) {
        return bp.a(view);
    }
}
