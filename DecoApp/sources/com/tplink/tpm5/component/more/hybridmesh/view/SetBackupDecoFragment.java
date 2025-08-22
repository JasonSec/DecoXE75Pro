package com.tplink.tpm5.component.more.hybridmesh.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.hybridmesh.adapter.d;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.f0;
import gk.ls;
import java.util.List;
import sb.c;

public class SetBackupDecoFragment extends BaseMvvmModalSheet<ls> {

    /* renamed from: w2  reason: collision with root package name */
    public static final String f63121w2 = "backup_device_id";
    private d V1 = null;

    /* renamed from: b2  reason: collision with root package name */
    private f0 f63122b2;

    /* renamed from: i2  reason: collision with root package name */
    private String f63123i2 = null;

    /* renamed from: v2  reason: collision with root package name */
    private c f63124v2;

    private void A3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f63123i2 = arguments.getString(f63121w2);
        }
        d dVar = new d();
        this.V1 = dVar;
        dVar.setHasStableIds(true);
        this.V1.l(this.f63123i2);
        ((ls) this.Y).f83594c.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((ls) this.Y).f83594c.setAdapter(this.V1);
        this.V1.m(new r(this));
        g.x(W0(), ((ls) this.Y).f83596e);
    }

    private boolean B3() {
        if (this.V1.g() == null) {
            return false;
        }
        return !this.V1.g().equals(this.f63123i2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        x3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f63124v2 == null) {
            this.f63124v2 = new c();
        }
        if (!this.f63124v2.b(sb.d.b("com/tplink/tpm5/component/more/hybridmesh/view/SetBackupDecoFragment", "lambda$initView$1", new Object[]{view}))) {
            h2(Boolean.valueOf(B3()));
        }
    }

    @NonNull
    public static SetBackupDecoFragment E3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f63121w2, str);
        SetBackupDecoFragment setBackupDecoFragment = new SetBackupDecoFragment();
        setBackupDecoFragment.setArguments(bundle);
        return setBackupDecoFragment;
    }

    private void F3() {
        this.f63122b2.q(this.V1.g());
    }

    private void G3() {
        this.f63122b2.h().j(getViewLifecycleOwner(), new p(this));
        this.f63122b2.k().j(getViewLifecycleOwner(), new q(this));
    }

    /* access modifiers changed from: private */
    public void H3(List<GenericDevice> list) {
        if (list != null) {
            this.V1.n(list);
        }
    }

    private void x3() {
        F3();
        h2(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public void y3(Boolean bool) {
        if (bool == null) {
            b.n(requireContext(), (Integer) null, (CharSequence) null);
            return;
        }
        boolean booleanValue = bool.booleanValue();
        b.d();
        if (booleanValue) {
            dismiss();
        } else {
            nk.b.D(getString(R.string.common_save_failed), ((ls) this.Y).getRoot());
        }
    }

    private void z3() {
        S1(Integer.valueOf(R.layout.sheet_set_backup_deco));
        C2(Integer.valueOf(R.string.hybrid_mesh_set_back_up));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        V1(new o(this));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        z3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63122b2 = (f0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(f0.class);
        A3();
        G3();
        this.f63122b2.j();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public ls G2(@NonNull View view, @Nullable Bundle bundle) {
        return ls.a(view);
    }
}
