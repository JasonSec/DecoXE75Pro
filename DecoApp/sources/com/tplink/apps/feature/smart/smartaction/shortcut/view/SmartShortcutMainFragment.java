package com.tplink.apps.feature.smart.smartaction.shortcut.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSetBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.shortcut.adapter.j;
import com.tplink.apps.feature.smart.smartaction.shortcut.bean.AnimatorSceneBean;
import com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel.SmartShortcutViewModel;
import com.tplink.design.layout.TPRefreshLayout;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import p9.h;
import sb.c;
import sb.d;
import x2.b;
import z3.f;

@AndroidEntryPoint
public class SmartShortcutMainFragment extends b<h> {

    /* renamed from: s  reason: collision with root package name */
    private static final String f42731s = "TAG_SMART_DETAIL_EDIT";

    /* renamed from: o  reason: collision with root package name */
    private final List<AnimatorSceneBean> f42732o = new ArrayList();

    /* renamed from: p  reason: collision with root package name */
    private j f42733p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public SmartShortcutViewModel f42734q;

    /* renamed from: r  reason: collision with root package name */
    private c f42735r;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f42736a;

        a(List list) {
            this.f42736a = list;
        }

        public void onGlobalLayout() {
            DialogFragment dialogFragment;
            if (!this.f42736a.isEmpty() && this.f42736a.get(0) != null && (dialogFragment = (DialogFragment) this.f42736a.get(0)) != null && Objects.equals(dialogFragment.getTag(), SmartShortcutMainFragment.f42731s)) {
                dialogFragment.dismissAllowingStateLoss();
                SmartShortcutMainFragment smartShortcutMainFragment = SmartShortcutMainFragment.this;
                smartShortcutMainFragment.I1(smartShortcutMainFragment.f42734q.D());
                ((h) SmartShortcutMainFragment.this.f28066b).getRoot().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    private void F1() {
        if (this.f42734q.L()) {
            e1(((h) this.f28066b).getRoot());
        } else if (this.f42734q.M()) {
            Y1(getString(c.f.mp_iot_m6_shortcut_create_normal_max, Integer.valueOf(this.f42734q.w())));
        } else {
            Y0("CategoryButtonClicks", "ActionOneClick", "OneClickAddShortcut");
            SmartShortcutSettingFragment.h4(SmartShortcutSettingFragment.G5, (ShortcutSceneBean) null).show(getChildFragmentManager(), SmartShortcutSettingFragment.class.getName());
        }
    }

    private void H1() {
        this.f42734q.B();
    }

    /* access modifiers changed from: private */
    public void I1(ShortcutSceneBean shortcutSceneBean) {
        Y0("CategoryButtonClicks", "ActionOneClick", "OneClickEdit");
        SmartShortcutSettingFragment.h4(SmartShortcutSettingFragment.M5, shortcutSceneBean).show(getChildFragmentManager(), f42731s);
    }

    private void J1() {
        Y0("CategoryButtonClicks", "ActionOneClick", "OneClickHistory");
        O0(SmartShortcutHistoryActivity.class);
    }

    private void K1(String str, int i10) {
        if (!TextUtils.isEmpty(str) && !this.f42732o.isEmpty()) {
            for (int i11 = 0; i11 < this.f42732o.size(); i11++) {
                AnimatorSceneBean animatorSceneBean = this.f42732o.get(i11);
                if (str.equals(animatorSceneBean.getSceneBean().getScene_id())) {
                    animatorSceneBean.setState(i10);
                    this.f42733p.notifyItemChanged(i11);
                    return;
                }
            }
        }
    }

    private void L1() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        gridLayoutManager.setSmoothScrollbarEnabled(true);
        ((h) this.f28066b).f51446g.setLayoutManager(gridLayoutManager);
        j jVar = new j(this.f42732o);
        this.f42733p = jVar;
        jVar.setHasStableIds(true);
        ((h) this.f28066b).f51446g.setAdapter(this.f42733p);
        a2();
        this.f42733p.t(new n(this));
        this.f42733p.s(new o(this));
        ((h) this.f28066b).f51444e.setOnClickListener(new p(this));
        ((h) this.f28066b).f51445f.P(new q(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f42735r == null) {
            this.f42735r = new sb.c();
        }
        if (!this.f42735r.b(d.b("com/tplink/apps/feature/smart/smartaction/shortcut/view/SmartShortcutMainFragment", "lambda$initView$0", new Object[]{view}))) {
            boolean L = this.f42734q.L();
            String scene_id = ((AnimatorSceneBean) view.getTag()).getSceneBean().getScene_id();
            if (L) {
                K1(scene_id, 1);
                e1(((h) this.f28066b).getRoot());
                return;
            }
            W1(scene_id);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f42735r == null) {
            this.f42735r = new sb.c();
        }
        if (!this.f42735r.b(d.b("com/tplink/apps/feature/smart/smartaction/shortcut/view/SmartShortcutMainFragment", "lambda$initView$1", new Object[]{view}))) {
            I1(((AnimatorSceneBean) view.getTag()).getSceneBean());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        if (this.f42735r == null) {
            this.f42735r = new sb.c();
        }
        if (!this.f42735r.b(d.b("com/tplink/apps/feature/smart/smartaction/shortcut/view/SmartShortcutMainFragment", "lambda$initView$2", new Object[]{view}))) {
            J1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(f fVar) {
        H1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(List list) {
        if (((h) this.f28066b).f51445f.g0()) {
            ((h) this.f28066b).f51445f.w();
        }
        if (list != null && !this.f42733p.k()) {
            a2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(ShortcutSetBean shortcutSetBean) {
        int i10;
        TPRefreshLayout tPRefreshLayout;
        if (shortcutSetBean != null) {
            String scene_id = shortcutSetBean.getScene_id();
            if (!TextUtils.isEmpty(scene_id)) {
                if (shortcutSetBean.is_success()) {
                    tPRefreshLayout = ((h) this.f28066b).getRoot();
                    i10 = c.k.common_succeeded;
                } else {
                    tPRefreshLayout = ((h) this.f28066b).getRoot();
                    i10 = c.k.common_failed;
                }
                tPRefreshLayout.announceForAccessibility(getString(i10));
                K1(scene_id, shortcutSetBean.is_success() ? 4 : 6);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f42735r == null) {
            this.f42735r = new sb.c();
        }
        if (!this.f42735r.b(d.b("com/tplink/apps/feature/smart/smartaction/shortcut/view/SmartShortcutMainFragment", "lambda$showShortcutEmpty$7", new Object[]{view}))) {
            F1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f42735r == null) {
            this.f42735r = new sb.c();
        }
        if (!this.f42735r.b(d.b("com/tplink/apps/feature/smart/smartaction/shortcut/view/SmartShortcutMainFragment", "lambda$showShortcutEmpty$8", new Object[]{view}))) {
            J1();
        }
    }

    private void V1() {
        ((h) this.f28066b).getRoot().getViewTreeObserver().addOnGlobalLayoutListener(new a(getChildFragmentManager().I0()));
    }

    private void W1(String str) {
        Y0("CategoryButtonClicks", "ActionOneClick", "OneClickExecute");
        this.f42734q.e0(str);
    }

    private void X1() {
        this.f42734q.C().j(this, new l(this));
        this.f42734q.G().j(this, new m(this));
    }

    private void Y1(String str) {
        new b(getContext()).n(str).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void Z1(boolean z10) {
        int i10 = 8;
        ((h) this.f28066b).f51446g.setVisibility(z10 ? 8 : 0);
        ((h) this.f28066b).f51443d.setVisibility(z10 ? 8 : 0);
        ConstraintLayout b10 = ((h) this.f28066b).f51442c.getRoot();
        if (z10) {
            i10 = 0;
        }
        b10.setVisibility(i10);
        if (z10) {
            ((h) this.f28066b).f51442c.f51504c.setBlankLabel(c.f.mp_iot_smart_shortcut_empty_content);
            ((h) this.f28066b).f51442c.f51503b.setText(c.f.mp_iot_smart_shortcut_add);
            ((h) this.f28066b).f51442c.f51503b.setOnClickListener(new i(this));
            ((h) this.f28066b).f51442c.f51505d.setOnClickListener(new j(this));
        }
    }

    private void a2() {
        boolean z10;
        this.f42732o.clear();
        List<ShortcutSceneBean> x10 = this.f42734q.x();
        if (x10 == null || x10.size() == 0) {
            z10 = true;
        } else {
            for (ShortcutSceneBean animatorSceneBean : x10) {
                this.f42732o.add(new AnimatorSceneBean(animatorSceneBean));
            }
            z10 = false;
        }
        Z1(z10);
        Collections.sort(this.f42732o, new k());
        this.f42733p.notifyDataSetChanged();
    }

    /* access modifiers changed from: protected */
    /* renamed from: G1 */
    public h q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return h.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f42734q = (SmartShortcutViewModel) new w0(requireActivity()).a(SmartShortcutViewModel.class);
        L1();
        X1();
        if (bundle != null) {
            V1();
        }
    }

    /* access modifiers changed from: protected */
    public void o1() {
        H1();
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (J0() != null) {
            J0().removeCallbacksAndMessages((Object) null);
        }
    }
}
