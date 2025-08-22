package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.bean.CameraSecurityAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.adapter.o;
import com.tplink.tpm5.component.more.camerasecurity.view.CameraClientAddFragment;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import gk.km;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import x2.b;

public class BlockWhenArriveHomeFragment extends BaseMvvmModalSheet<km> {
    private y V1;

    /* renamed from: b2  reason: collision with root package name */
    private o f61544b2;

    /* renamed from: i2  reason: collision with root package name */
    private List<String> f61545i2 = new ArrayList();

    /* renamed from: v2  reason: collision with root package name */
    private CameraClientAddFragment.a f61546v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f61547w2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(TPModalBottomSheet tPModalBottomSheet) {
        CameraClientAddFragment.a aVar = this.f61546v2;
        if (aVar != null) {
            aVar.a(this.f61545i2);
        }
        this.V1.G0(this.f61545i2);
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(TPModalBottomSheet tPModalBottomSheet) {
        if (this.V1.Z(this.f61545i2)) {
            I3();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        if (this.f61547w2 == null) {
            this.f61547w2 = new c();
        }
        if (!this.f61547w2.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockWhenArriveHomeFragment", "lambda$initView$2", new Object[]{view}))) {
            this.f61545i2.remove((String) view.getTag());
            this.f61544b2.q(this.V1.N(this.f61545i2));
            ((km) this.Y).f83257f.setText(getString(R.string.camera_security_added_mobile_phone, Integer.valueOf(this.f61545i2.size())));
            J3();
            h2(Boolean.valueOf(this.V1.Z(this.f61545i2)));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f61547w2 == null) {
            this.f61547w2 = new c();
        }
        if (!this.f61547w2.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockWhenArriveHomeFragment", "lambda$initView$3", new Object[]{view}))) {
            H3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(List list) {
        this.f61545i2.addAll(list);
        h2(Boolean.valueOf(this.V1.Z(this.f61545i2)));
        this.f61544b2.q(this.V1.N(this.f61545i2));
        ((km) this.Y).f83257f.setText(getString(R.string.camera_security_added_mobile_phone, Integer.valueOf(this.f61545i2.size())));
        J3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(DialogInterface dialogInterface, int i10) {
        dismiss();
        p.t().a2(CameraSecurityAnalysisBean.QuitType.AUTO_BLOCK);
    }

    private void H3() {
        BlockWhenConnectedFragment J3 = BlockWhenConnectedFragment.J3(true, this.f61545i2, false);
        J3.K3(new x0(this));
        J3.show(getChildFragmentManager(), BlockWhenConnectedFragment.class.getName());
    }

    private void I3() {
        new b(requireActivity(), 2132017852).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new s0(this)).m(R.string.parent_control_discard_change_message).O();
    }

    private void J3() {
        int i10 = 8;
        ((km) this.Y).f83256e.setVisibility(this.f61545i2.isEmpty() ? 8 : 0);
        TPBlankView tPBlankView = ((km) this.Y).f83258g;
        if (this.f61545i2.isEmpty()) {
            i10 = 0;
        }
        tPBlankView.setVisibility(i10);
    }

    private void z3() {
        this.f61545i2.addAll(this.V1.A());
        ((km) this.Y).f83257f.setText(getString(R.string.camera_security_added_mobile_phone, Integer.valueOf(this.f61545i2.size())));
        J3();
        o oVar = new o(requireContext());
        this.f61544b2 = oVar;
        ((km) this.Y).f83259h.setAdapter(oVar);
        this.f61544b2.q(this.V1.N(this.f61545i2));
        this.f61544b2.o(new v0(this));
        ((km) this.Y).f83255d.setOnClickListener(new w0(this));
    }

    public void G3(CameraClientAddFragment.a aVar) {
        this.f61546v2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        C2(Integer.valueOf(R.string.camera_security_block_upon_arrive));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_done));
        h2(bool);
        V1(new t0(this));
        b2(new u0(this));
        S1(Integer.valueOf(R.layout.sheet_block_when_arrive_home));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (y) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(y.class);
        z3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public km G2(@NonNull View view, @Nullable Bundle bundle) {
        return km.a(view);
    }
}
