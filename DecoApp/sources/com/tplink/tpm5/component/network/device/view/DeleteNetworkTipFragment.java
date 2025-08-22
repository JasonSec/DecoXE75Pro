package com.tplink.tpm5.component.network.device.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import g7.b;
import gk.go;
import sb.c;
import sb.d;

public class DeleteNetworkTipFragment extends TPModalBottomSheet {
    private static final String V1 = "EXTRA_IS_FAST_SWITCH_SUPPORT";

    /* renamed from: b2  reason: collision with root package name */
    private static final String f73288b2 = "EXTRA_IS_OWNER";

    /* renamed from: i2  reason: collision with root package name */
    private static final long f73289i2 = 5;
    private go X;
    private a Y;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f73290b1 = true;

    /* renamed from: i1  reason: collision with root package name */
    private final b f73291i1 = new b((b.a) null);

    /* renamed from: v1  reason: collision with root package name */
    private Runnable f73292v1;

    /* renamed from: x1  reason: collision with root package name */
    private long f73293x1 = 5;

    /* renamed from: y1  reason: collision with root package name */
    private c f73294y1;

    public interface a {
        void a();

        void b();
    }

    private void J2() {
        this.f73293x1 = 5;
        this.f73292v1 = new b(this);
    }

    private void K2() {
        int i10 = 0;
        if (getArguments() != null) {
            this.Z = getArguments().getBoolean(V1, false);
            this.f73290b1 = getArguments().getBoolean(f73288b2, true);
        }
        this.X.f82205c.setText(this.f73290b1 ? R.string.fast_switch_delete_network_tip_1 : R.string.manager_unbind_network_tip);
        this.X.f82206d.setText(this.Z ? getString(R.string.fast_switch_delete_network_tip_2) : "");
        this.X.f82206d.setVisibility(this.Z ? 0 : 4);
        this.X.f82204b.setOnClickListener(new c(this));
        TPUnderlineButton tPUnderlineButton = this.X.f82208f;
        if (!this.Z) {
            i10 = 8;
        }
        tPUnderlineButton.setVisibility(i10);
        this.X.f82208f.setOnClickListener(new d(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2() {
        long j10 = this.f73293x1 - 1;
        this.f73293x1 = j10;
        if (j10 <= 0) {
            this.X.f82204b.setEnabled(true);
            this.X.f82204b.setText(R.string.common_delete);
            this.f73291i1.removeCallbacks(this.f73292v1);
            return;
        }
        Q2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.f73294y1 == null) {
            this.f73294y1 = new c();
        }
        if (!this.f73294y1.b(d.b("com/tplink/tpm5/component/network/device/view/DeleteNetworkTipFragment", "lambda$initView$0", new Object[]{view})) && this.Y != null) {
            dismiss();
            this.Y.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.f73294y1 == null) {
            this.f73294y1 = new c();
        }
        if (!this.f73294y1.b(d.b("com/tplink/tpm5/component/network/device/view/DeleteNetworkTipFragment", "lambda$initView$1", new Object[]{view})) && this.Y != null) {
            dismiss();
            this.Y.b();
        }
    }

    public static DeleteNetworkTipFragment O2(boolean z10, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(V1, z10);
        bundle.putBoolean(f73288b2, z11);
        DeleteNetworkTipFragment deleteNetworkTipFragment = new DeleteNetworkTipFragment();
        deleteNetworkTipFragment.setArguments(bundle);
        return deleteNetworkTipFragment;
    }

    private void Q2() {
        this.X.f82204b.setEnabled(false);
        this.X.f82204b.setText(getString(R.string.delete_delay, Long.valueOf(this.f73293x1)));
        this.f73291i1.postDelayed(this.f73292v1, 1000);
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.X = go.a(view);
        J2();
        K2();
        Q2();
    }

    public void P2(a aVar) {
        this.Y = aVar;
    }

    public void onCreate(@Nullable Bundle bundle) {
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.mipmap.ic_delete));
        r2(bool);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        S1(Integer.valueOf(R.layout.sheet_delete_network_tip));
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f73291i1.removeCallbacks(this.f73292v1);
    }
}
