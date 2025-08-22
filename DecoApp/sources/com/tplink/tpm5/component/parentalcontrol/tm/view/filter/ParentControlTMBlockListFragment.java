package com.tplink.tpm5.component.parentalcontrol.tm.view.filter;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.alibaba.android.arouter.utils.b;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.k3;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.base.ParentControlTMBaseFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.d;
import gk.cr;
import gk.nd;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sb.c;

public class ParentControlTMBlockListFragment extends ParentControlTMBaseFragment<nd> {

    /* renamed from: o  reason: collision with root package name */
    private nd f75977o;

    /* renamed from: p  reason: collision with root package name */
    private d f75978p;

    /* renamed from: q  reason: collision with root package name */
    private k3 f75979q;

    /* renamed from: r  reason: collision with root package name */
    private final List<String> f75980r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private final List<String> f75981s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    private boolean f75982t = false;

    /* renamed from: u  reason: collision with root package name */
    private c f75983u;

    public static class ParentControlAddBlockContentFragment extends BaseMvvmModalSheet<cr> {
        private a V1;

        /* renamed from: b2  reason: collision with root package name */
        private List<String> f75984b2 = new ArrayList();

        /* renamed from: i2  reason: collision with root package name */
        private List<String> f75985i2 = new ArrayList();

        /* renamed from: v2  reason: collision with root package name */
        private boolean f75986v2 = false;

        class a implements TextWatcher {
            a() {
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void b() {
                ((cr) ParentControlAddBlockContentFragment.this.Y).f81118b.setError((CharSequence) null);
            }

            public void afterTextChanged(Editable editable) {
                String trim = ((cr) ParentControlAddBlockContentFragment.this.Y).f81118b.getText().trim();
                if (ParentControlAddBlockContentFragment.this.isAdded()) {
                    ((cr) ParentControlAddBlockContentFragment.this.Y).f81118b.postDelayed(new j(this), 100);
                }
                ParentControlAddBlockContentFragment.this.h2(Boolean.valueOf(!TextUtils.isEmpty(trim)));
            }

            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        }

        private boolean A3(String str) {
            List<String> list = this.f75985i2;
            if (list != null) {
                for (String equals : list) {
                    if (str.equals(equals)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void B3() {
            if (((cr) this.Y).f81118b.getError() == null) {
                String y32 = y3();
                if (TextUtils.isEmpty(y32)) {
                    return;
                }
                if (uj.a.f(y32)) {
                    ((cr) this.Y).f81118b.setError((CharSequence) C3());
                } else if (A3(y32)) {
                    ((cr) this.Y).f81118b.setError((CharSequence) D3());
                } else {
                    a aVar = this.V1;
                    if (aVar != null) {
                        aVar.a(y32);
                    }
                    dismiss();
                }
            }
        }

        private String C3() {
            if (this.f75986v2) {
                return getString(R.string.parent_control_website_cannot_be_block, getString(R.string.parent_control_website));
            }
            return getString(R.string.parent_control_website_cannot_be_block, getString(R.string.parent_control_website_app));
        }

        private String D3() {
            if (this.f75986v2) {
                return getString(R.string.parent_control_block_website_already_exist, getString(R.string.parent_control_website));
            }
            return getString(R.string.parent_control_block_website_already_exist, getString(R.string.parent_control_website_app));
        }

        private void E3() {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) ((cr) this.Y).f81118b.getEditText();
            List<String> list = this.f75984b2;
            if (!(list == null || list.size() <= 0 || autoCompleteTextView == null)) {
                autoCompleteTextView.setAdapter(new ArrayAdapter(requireContext(), R.layout.layout_auto_poup_drop_down, this.f75984b2));
                autoCompleteTextView.setThreshold(1);
            }
            ((cr) this.Y).f81118b.getEditText().setSingleLine(true);
            ((cr) this.Y).f81118b.addTextChangedListener(new a());
            ((cr) this.Y).f81118b.setText("");
            ((cr) this.Y).f81118b.setFocusable(true);
            ((cr) this.Y).f81118b.requestFocus();
            com.tplink.libtputility.platform.a.u(getActivity(), getDialog());
            EditText editText = ((cr) this.Y).f81118b.getEditText();
            Objects.requireNonNull(editText);
            editText.setOnEditorActionListener(new i(this));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void F3(TPModalBottomSheet tPModalBottomSheet) {
            B3();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ boolean G3(TextView textView, int i10, KeyEvent keyEvent) {
            if (6 != i10) {
                return false;
            }
            B3();
            return false;
        }

        private String y3() {
            String text = ((cr) this.Y).f81118b.getText();
            if (!TextUtils.isEmpty(text) && (text.contains(b.f17338h) || this.f75984b2.contains(text))) {
                return text;
            }
            ((cr) this.Y).f81118b.setError((CharSequence) getString(R.string.parent_control_webapp_not_in_database));
            return "";
        }

        public void H3(List<String> list) {
            this.f75985i2 = list;
        }

        public void I3(boolean z10) {
            this.f75986v2 = z10;
        }

        public void J3(a aVar) {
            this.V1 = aVar;
        }

        public void K3(List<String> list) {
            this.f75984b2 = list;
        }

        /* access modifiers changed from: protected */
        public void L2(@Nullable Bundle bundle) {
            super.L2(bundle);
            u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
            q2(Integer.valueOf(R.string.talkback_back));
            Boolean bool = Boolean.FALSE;
            U1(bool);
            o2(Integer.valueOf(R.string.common_done));
            Object[] objArr = new Object[1];
            objArr[0] = getString(this.f75986v2 ? R.string.parent_control_website_single : R.string.parent_control_website_app_single);
            D2(getString(R.string.parent_control_add_website_app, objArr));
            h2(bool);
            S1(Integer.valueOf(R.layout.sheet_parent_control_add_block_content));
            V1(new h(this));
        }

        /* access modifiers changed from: protected */
        public void q3(@Nullable Bundle bundle) {
            E3();
        }

        /* access modifiers changed from: protected */
        @NonNull
        /* renamed from: z3 */
        public cr G2(@NonNull View view, @Nullable Bundle bundle) {
            return cr.a(view);
        }
    }

    public interface a {
        void a(String str);
    }

    /* access modifiers changed from: private */
    public void I1(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f75979q.h().size() >= this.f75978p.o()) {
                String string = getString(R.string.parent_control_websites);
                String string2 = getString(R.string.parent_control_website_apps);
                String string3 = getString(R.string.parent_control_block_website_up_to_limit, "" + this.f75978p.o(), string2);
                if (this.f75982t) {
                    string3 = getString(R.string.parent_control_block_website_up_to_limit, "" + this.f75978p.o(), string);
                }
                com.tplink.design.dialog.b.k(requireContext(), (Integer) null, string3);
                return;
            }
            this.f75979q.g(str);
            p1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f75983u == null) {
            this.f75983u = new c();
        }
        if (!this.f75983u.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/filter/ParentControlTMBlockListFragment", "lambda$initEditView$1", new Object[]{view}))) {
            R1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(Boolean bool) {
        if (bool != null) {
            com.tplink.design.dialog.b.d();
            if (bool.booleanValue()) {
                q1();
                return;
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.common_failed_to_save_changes, getString(R.string.parent_control_tm_block_title)), ((nd) this.f21616j).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(List list) {
        if (list != null && this.f75981s.isEmpty()) {
            this.f75981s.addAll(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            this.f75982t = true;
            Q1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean O1(String str, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_delete) {
            return false;
        }
        this.f75980r.remove(str);
        this.f75979q.o(this.f75980r);
        p1();
        return false;
    }

    public static ParentControlTMBlockListFragment P1(OwnerBean ownerBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ParentControlTMProfileSettingFragment.M4, ownerBean);
        ParentControlTMBlockListFragment parentControlTMBlockListFragment = new ParentControlTMBlockListFragment();
        parentControlTMBlockListFragment.setArguments(bundle);
        return parentControlTMBlockListFragment;
    }

    private void Q1() {
        TextView textView = this.f75977o.f83903e;
        Object[] objArr = new Object[1];
        objArr[0] = getString(this.f75982t ? R.string.parent_control_filter_website : R.string.parent_control_websites_apps);
        textView.setText(getString(R.string.parent_control_block_content_tips, objArr));
        TPSingleLineItemView tPSingleLineItemView = this.f75977o.f83900b;
        Object[] objArr2 = new Object[1];
        objArr2[0] = getString(this.f75982t ? R.string.parent_control_website_single : R.string.parent_control_website_app_single);
        tPSingleLineItemView.setTitleText(getString(R.string.parent_control_add_website_app, objArr2));
    }

    private void R1() {
        ParentControlAddBlockContentFragment parentControlAddBlockContentFragment = new ParentControlAddBlockContentFragment();
        parentControlAddBlockContentFragment.K3(this.f75981s);
        parentControlAddBlockContentFragment.H3(this.f75979q.h());
        parentControlAddBlockContentFragment.I3(this.f75982t);
        parentControlAddBlockContentFragment.J3(new g(this));
        parentControlAddBlockContentFragment.show(getChildFragmentManager(), ParentControlAddBlockContentFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void S1(View view) {
        if (this.f75983u == null) {
            this.f75983u = new c();
        }
        if (!this.f75983u.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/filter/ParentControlTMBlockListFragment", "showRemovePop", new Object[]{view}))) {
            new TPPopupMenu(requireContext(), view, R.menu.mp_menu_delete).i(d0.f9815c).l(new c(this, (String) view.getTag())).o();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: J1 */
    public nd q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        nd d10 = nd.d(layoutInflater, viewGroup, false);
        this.f75977o = d10;
        d10.f83901c.f22382d.setTitle((int) R.string.parent_control_tm_block_title);
        setHasOptionsMenu(true);
        j1(this.f75977o.f83901c.f22382d);
        return this.f75977o;
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem = this.f75916n;
        if (menuItem != null) {
            menuItem.setEnabled(com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f75914l.getFilterLevelDetailBean().getWebsiteList(), this.f75979q.h()));
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        super.r1();
        this.f75980r.clear();
        this.f75980r.addAll(this.f75914l.getFilterLevelDetailBean().getWebsiteList());
    }

    /* access modifiers changed from: protected */
    public int s1() {
        return R.menu.mp_menu_save;
    }

    /* access modifiers changed from: protected */
    public int t1() {
        return R.id.common_save;
    }

    /* access modifiers changed from: protected */
    public void u1() {
        if (com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f75914l.getFilterLevelDetailBean().getWebsiteList(), this.f75979q.h())) {
            A1();
        } else {
            q1();
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
        if (com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f75914l.getFilterLevelDetailBean().getWebsiteList(), this.f75979q.h())) {
            this.f75914l.getFilterLevelDetailBean().setWebsiteList(this.f75979q.h());
            this.f75978p.x(this.f75914l);
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            return;
        }
        q1();
    }

    /* access modifiers changed from: protected */
    public void w1() {
        this.f75977o.f83900b.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: protected */
    public void x1() {
        Q1();
        k3 k3Var = new k3();
        this.f75979q = k3Var;
        k3Var.o(this.f75980r);
        this.f75979q.n(new a(this));
        this.f75977o.f83904f.setAdapter(this.f75979q);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        d dVar = (d) new w0((a1) this, (w0.b) new i((Fragment) this)).a(d.class);
        this.f75978p = dVar;
        dVar.m().j(getViewLifecycleOwner(), new d(this));
        this.f75978p.i().j(getViewLifecycleOwner(), new e(this));
        this.f75978p.j().j(getViewLifecycleOwner(), new f(this));
    }
}
