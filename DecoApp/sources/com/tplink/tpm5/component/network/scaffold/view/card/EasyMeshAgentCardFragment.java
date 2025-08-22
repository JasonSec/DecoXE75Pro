package com.tplink.tpm5.component.network.scaffold.view.card;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.scaffold.view.CardViewFragment;
import gk.m9;
import sb.c;
import sb.d;

public class EasyMeshAgentCardFragment extends CardViewFragment<m9> {

    /* renamed from: n  reason: collision with root package name */
    private static c f74845n;

    /* renamed from: m  reason: collision with root package name */
    private c f74846m;

    /* access modifiers changed from: private */
    public static /* synthetic */ void v1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f74845n == null) {
            f74845n = new c();
        }
        if (!f74845n.b(d.b("com/tplink/tpm5/component/network/scaffold/view/card/EasyMeshAgentCardFragment", "lambda$showEasyMeshAgentWorkingGuideFragment$1", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(View view) {
        if (this.f74846m == null) {
            this.f74846m = new c();
        }
        if (!this.f74846m.b(d.b("com/tplink/tpm5/component/network/scaffold/view/card/EasyMeshAgentCardFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            y1();
        }
    }

    private void y1() {
        if (isAdded()) {
            new TPModalBottomSheet.Builder().h(false).u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_warning_ring_error).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_easy_mesh_agent_working_guide).g(new c()).L(getChildFragmentManager(), "EasyMeshAgentWorkingGuideModalBottomSheet");
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        ((m9) this.f74768l).f83673c.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: u1 */
    public m9 o1(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return m9.d(layoutInflater, viewGroup, true);
    }
}
