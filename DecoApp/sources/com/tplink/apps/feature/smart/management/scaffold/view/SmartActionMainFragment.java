package com.tplink.apps.feature.smart.management.scaffold.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSetBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.bean.AnimatorSceneBean;
import com.tplink.apps.feature.smart.management.scaffold.adapter.f;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartShortcutMainViewModel;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutSettingFragment;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import sb.c;
import v8.n;

@AndroidEntryPoint
public class SmartActionMainFragment extends a<n> {

    /* renamed from: o  reason: collision with root package name */
    private n f40511o;

    /* renamed from: p  reason: collision with root package name */
    private SmartShortcutMainViewModel f40512p;

    /* renamed from: q  reason: collision with root package name */
    private f f40513q;

    /* renamed from: r  reason: collision with root package name */
    private final List<AnimatorSceneBean> f40514r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private c f40515s;

    private void H1(String str, int i10) {
        if (!TextUtils.isEmpty(str) && !this.f40514r.isEmpty()) {
            for (int i11 = 0; i11 < this.f40514r.size(); i11++) {
                AnimatorSceneBean animatorSceneBean = this.f40514r.get(i11);
                if (str.equals(animatorSceneBean.getSceneBean().getScene_id())) {
                    animatorSceneBean.setState(i10);
                    this.f40513q.notifyItemChanged(i11);
                    return;
                }
            }
        }
    }

    private void I1() {
        this.f40514r.clear();
        List<ShortcutSceneBean> i10 = this.f40512p.i();
        if (i10 != null && !i10.isEmpty()) {
            for (ShortcutSceneBean animatorSceneBean : i10) {
                this.f40514r.add(new AnimatorSceneBean(animatorSceneBean));
            }
        }
    }

    private void J1() {
        d r10 = g.g(this.f40511o.f52392d).g().r(new h(this));
        int i10 = c.h.mp_iot_smart_guide_new_action;
        r10.q(i10, getString(i10), new l(this));
        g.g(this.f40511o.f52397i).m(true).h(new m(this));
        g.g(this.f40511o.f52390b).g().r(new n(this));
        this.f40511o.f52393e.setText(String.format(getString(c.h.mp_iot_smart_guide_empty_action_tip_place_holder), new Object[]{e7.c.b(requireContext())}));
        this.f40511o.f52396h.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        f fVar = new f(this.f40514r);
        this.f40513q = fVar;
        fVar.setHasStableIds(true);
        this.f40511o.f52396h.setAdapter(this.f40513q);
        this.f40513q.s(new o(this));
        this.f40511o.f52390b.setOnClickListener(new p(this));
        this.f40511o.f52397i.setOnClickListener(new q(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K1() {
        return this.f40511o.f52393e.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 L1() {
        this.f40511o.f52392d.setVisibility(8);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M1() {
        return getString(c.h.mp_iot_smart_action_more_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N1() {
        return this.f40511o.f52395g.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        if (this.f40515s == null) {
            this.f40515s = new sb.c();
        }
        if (!this.f40515s.b(sb.d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartActionMainFragment", "lambda$initView$8", new Object[]{view}))) {
            if (this.f40512p.n()) {
                e1(this.f40511o.getRoot());
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(SmartShortcutSettingFragment.S4, SmartShortcutSettingFragment.G5);
            bundle.putString(SmartShortcutSettingFragment.G6, (String) null);
            T0("tplink://modular.platform/feature/iotsmartaction/shortcut_setting");
            getActivity().overridePendingTransition(0, 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        if (this.f40515s == null) {
            this.f40515s = new sb.c();
        }
        if (!this.f40515s.b(sb.d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartActionMainFragment", "lambda$initView$9", new Object[]{view}))) {
            T0("tplink://modular.platform/feature/iotsmartaction/smartaction_home");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f40515s == null) {
            this.f40515s = new sb.c();
        }
        if (!this.f40515s.b(sb.d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartActionMainFragment", "lambda$showGuideView$10", new Object[]{view}))) {
            new SmartGuideFragment().show(getChildFragmentManager(), SmartGuideFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f40515s == null) {
            this.f40515s = new sb.c();
        }
        if (!this.f40515s.b(sb.d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartActionMainFragment", "lambda$showGuideView$11", new Object[]{view}))) {
            this.f40511o.f52392d.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(Boolean bool) {
        if (!this.f40513q.k()) {
            Z1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(Boolean bool) {
        this.f40511o.f52392d.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(ShortcutSetBean shortcutSetBean) {
        int i10;
        ConstraintLayout constraintLayout;
        if (shortcutSetBean != null) {
            String scene_id = shortcutSetBean.getScene_id();
            if (!TextUtils.isEmpty(scene_id)) {
                if (shortcutSetBean.is_success()) {
                    constraintLayout = ((n) this.f28066b).getRoot();
                    i10 = c.k.common_succeeded;
                } else {
                    constraintLayout = ((n) this.f28066b).getRoot();
                    i10 = c.k.common_failed;
                }
                constraintLayout.announceForAccessibility(getString(i10));
                H1(scene_id, shortcutSetBean.is_success() ? 4 : 6);
                this.f40512p.p();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(Boolean bool) {
        if (bool.booleanValue()) {
            X1();
        }
    }

    /* access modifiers changed from: private */
    public void W1(View view) {
        if (this.f40515s == null) {
            this.f40515s = new sb.c();
        }
        if (!this.f40515s.b(sb.d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartActionMainFragment", "setShortcut", new Object[]{view}))) {
            ShortcutSceneBean shortcutSceneBean = (ShortcutSceneBean) view.getTag();
            if (this.f40512p.n()) {
                e1(this.f40511o.getRoot());
                H1(shortcutSceneBean.getScene_id(), 1);
                return;
            }
            this.f40512p.r(shortcutSceneBean.getScene_id());
        }
    }

    private void X1() {
        this.f40512p.s();
        this.f40511o.f52392d.setVisibility(0);
        this.f40511o.f52392d.setOnClickListener(new r(this));
        this.f40511o.f52391c.setOnClickListener(new s(this));
    }

    private void Y1() {
        this.f40512p.k().j(this, new t(this));
        this.f40512p.h().j(this, new i(this));
        this.f40512p.l().j(this, new j(this));
        this.f40512p.m().j(this, new k(this));
    }

    private void Z1() {
        this.f40514r.clear();
        List<ShortcutSceneBean> i10 = this.f40512p.i();
        if (i10 != null && !i10.isEmpty()) {
            for (ShortcutSceneBean animatorSceneBean : i10) {
                this.f40514r.add(new AnimatorSceneBean(animatorSceneBean));
            }
        }
        this.f40513q.u(this.f40514r);
    }

    /* access modifiers changed from: protected */
    /* renamed from: G1 */
    public n q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        n d10 = n.d(layoutInflater, viewGroup, false);
        this.f40511o = d10;
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f40512p = (SmartShortcutMainViewModel) new w0(this).a(SmartShortcutMainViewModel.class);
        I1();
        J1();
        Y1();
    }

    /* access modifiers changed from: protected */
    public void o1() {
        this.f40512p.j();
    }
}
