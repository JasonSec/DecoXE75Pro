package com.tplink.tpm5.component.more.sms.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b4.h;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.dialog.b;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.sms.adapter.k;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsSendResult;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2NumBean;
import com.tplink.tpm5.component.more.sms.viewmodel.k1;
import gk.sd;
import sb.c;
import sb.d;
import z3.f;

public class SmsV2ListFragment extends BaseFragment<sd> implements View.OnClickListener {

    /* renamed from: u  reason: collision with root package name */
    private static final float f65072u = 0.3f;

    /* renamed from: l  reason: collision with root package name */
    private MenuItem f65073l = null;

    /* renamed from: m  reason: collision with root package name */
    private MenuItem f65074m = null;

    /* renamed from: n  reason: collision with root package name */
    private MenuItem f65075n = null;

    /* renamed from: o  reason: collision with root package name */
    private MenuItem f65076o = null;

    /* renamed from: p  reason: collision with root package name */
    private boolean f65077p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f65078q = false;

    /* renamed from: r  reason: collision with root package name */
    private k f65079r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public k1 f65080s;

    /* renamed from: t  reason: collision with root package name */
    private c f65081t;

    class a implements h {
        a() {
        }

        public void b(@NonNull f fVar) {
            SmsV2ListFragment.this.f65080s.w();
        }

        public void m(@NonNull f fVar) {
        }
    }

    private void B1() {
        SmsEditFragment y12 = y1();
        y12.show(getChildFragmentManager(), SmsEditFragment.class.getName());
        y12.Q3(new e0(this));
    }

    /* access modifiers changed from: private */
    public void C1(Boolean bool) {
        if (bool == null) {
            b.n(requireContext(), (Integer) null, (CharSequence) null);
            return;
        }
        b.d();
        if (bool.booleanValue()) {
            K1(false);
        } else {
            nk.b.D(getString(R.string.common_failed), ((sd) this.f21616j).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public void D1(Boolean bool) {
        if (bool == null) {
            L1(!this.f65080s.B());
            ((sd) this.f21616j).f85285g.setLoading(true);
        } else if (Boolean.TRUE.equals(bool)) {
            ((sd) this.f21616j).f85285g.setLoading(false);
            ((sd) this.f21616j).f85285g.setBlankLabel((int) R.string.sms_v2_empty_tip);
            L1(!this.f65080s.B());
        } else {
            ((sd) this.f21616j).f85285g.setBlankLabel((int) R.string.sms_load_failed);
            ((sd) this.f21616j).f85285g.setLoading(false);
            L1(false);
        }
    }

    /* access modifiers changed from: private */
    public void E1(SmsSendResult smsSendResult) {
        int intValue;
        Integer reasonCode = smsSendResult.getReasonCode();
        if (reasonCode != null && (intValue = reasonCode.intValue()) != 0) {
            N1(getString(intValue != 4 ? intValue != 6 ? intValue != 9 ? intValue != 12 ? intValue != 15 ? R.string.sms_send_error_code_unknown : R.string.sms_send_error_code_capacity : R.string.sms_send_timeout_tip : R.string.sms_send_error_code_network : R.string.sms_send_error_code_sim : R.string.sms_send_error_code_memory));
        }
    }

    private void F1() {
        if (this.f65080s.A()) {
            ((sd) this.f21616j).f85284f.getRoot().setVisibility(0);
        }
        k kVar = new k(requireContext());
        this.f65079r = kVar;
        kVar.z(new f0(this));
        ((sd) this.f21616j).f85286h.setAdapter(this.f65079r);
        ((sd) this.f21616j).f85282d.setOnClickListener(this);
        ((sd) this.f21616j).f85280b.setOnClickListener(this);
        J1(false);
        ((sd) this.f21616j).f85288j.a0(new a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view, String str) {
        if (this.f65080s.A()) {
            e1(((sd) this.f21616j).getRoot());
        } else if (this.f65077p) {
            J1(true);
        } else {
            Intent intent = new Intent(requireContext(), z1());
            intent.putExtra(SmsV2DetailActivity.V1, str);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(DialogInterface dialogInterface, int i10) {
        x1();
    }

    private void I1() {
        this.f65080s.R(this.f65079r.o());
        this.f65079r.s();
    }

    private void J1(boolean z10) {
        TextView textView;
        float f10;
        if (z10) {
            ((sd) this.f21616j).f85281c.setVisibility(0);
            ((sd) this.f21616j).f85288j.setEnabled(false);
        } else {
            ((sd) this.f21616j).f85281c.setVisibility(8);
            ((sd) this.f21616j).f85288j.setEnabled(true);
        }
        if (this.f65079r.p().isEmpty()) {
            ((sd) this.f21616j).f85280b.setClickable(false);
            textView = ((sd) this.f21616j).f85280b;
            f10 = 0.3f;
        } else {
            ((sd) this.f21616j).f85280b.setClickable(true);
            textView = ((sd) this.f21616j).f85280b;
            f10 = 1.0f;
        }
        textView.setAlpha(f10);
        if (this.f65079r.p().size() < this.f65079r.getItemCount()) {
            ((sd) this.f21616j).f85282d.setText(R.string.m6_automation_add_new_task_trigger_select_all);
            this.f65078q = false;
            return;
        }
        ((sd) this.f21616j).f85282d.setText(R.string.m6_automation_add_new_task_trigger_deselect_all);
        this.f65078q = true;
    }

    private void K1(boolean z10) {
        this.f65077p = z10;
        if (z10) {
            P1();
        } else {
            O1();
        }
        this.f65079r.v(z10);
        this.f65078q = false;
        R1(z10);
        J1(z10);
    }

    private void L1(boolean z10) {
        ((sd) this.f21616j).f85288j.w();
        TPBlankView tPBlankView = ((sd) this.f21616j).f85285g;
        if (z10) {
            tPBlankView.setVisibility(8);
            ((sd) this.f21616j).f85288j.setVisibility(0);
        } else {
            tPBlankView.setVisibility(0);
            ((sd) this.f21616j).f85288j.setVisibility(8);
        }
        S1(z10);
    }

    private void M1() {
        x2.b m02 = new x2.b(requireContext(), 2132017987).B(R.string.common_delete, new d0(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null);
        k kVar = this.f65079r;
        m02.m((kVar == null || kVar.p().size() <= 1) ? R.string.sms_delete_selected_num_messages_confirm : R.string.sms_delete_selected_mutli_num_messages_confirm).O();
    }

    private void N1(String str) {
        nk.b.D(str, ((sd) this.f28066b).getRoot());
    }

    /* access modifiers changed from: private */
    public void O1() {
        this.f65080s.S();
        this.f65080s.U();
    }

    private void P1() {
        this.f65080s.V();
    }

    private void Q1() {
        this.f65080s.z().j(getViewLifecycleOwner(), new g0(this));
        this.f65080s.s().j(getViewLifecycleOwner(), new h0(this));
        this.f65080s.t().j(getViewLifecycleOwner(), new i0(this));
        this.f65080s.y().j(getViewLifecycleOwner(), new j0(this));
        this.f65080s.x();
    }

    private void R1(boolean z10) {
        MenuItem menuItem = this.f65076o;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
        MenuItem menuItem2 = this.f65073l;
        if (menuItem2 != null) {
            menuItem2.setVisible(!z10);
        }
        MenuItem menuItem3 = this.f65074m;
        if (menuItem3 != null) {
            menuItem3.setVisible(!z10);
        }
        MenuItem menuItem4 = this.f65075n;
        if (menuItem4 != null) {
            menuItem4.setVisible(!z10);
        }
    }

    private void S1(boolean z10) {
        R1(z10 ? this.f65077p : false);
    }

    /* access modifiers changed from: private */
    public void T1(androidx.paging.h<SmsV2NumBean> hVar) {
        this.f65079r.i(hVar);
        L1(!this.f65080s.B());
        ((sd) this.f21616j).f85288j.w();
    }

    private void x1() {
        b.n(requireContext(), (Integer) null, (CharSequence) null);
        this.f65080s.T(this.f65079r.p());
    }

    /* access modifiers changed from: protected */
    public Class<? extends k1> A1() {
        return k1.class;
    }

    /* access modifiers changed from: protected */
    public void f1() {
        P1();
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        O1();
        super.g1();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f65080s = (k1) new w0((a1) this, (w0.b) new i((Fragment) this)).a(A1());
        F1();
        Q1();
        g.g(((sd) this.f28066b).f85282d).g();
        g.g(((sd) this.f28066b).f85280b).g();
    }

    public void onClick(View view) {
        if (this.f65081t == null) {
            this.f65081t = new c();
        }
        if (!this.f65081t.b(d.b("com/tplink/tpm5/component/more/sms/view/SmsV2ListFragment", "onClick", new Object[]{view}))) {
            if (this.f65080s.A()) {
                e1(((sd) this.f21616j).getRoot());
            } else if (view.getId() == R.id.bottom_delete_right_tv) {
                M1();
            } else if (view.getId() == R.id.bottom_select_all_tv) {
                if (this.f65078q) {
                    this.f65079r.A();
                } else {
                    this.f65079r.x();
                }
                J1(this.f65077p);
            }
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        menuInflater.inflate(R.menu.menu_sms, menu);
        this.f65073l = menu.findItem(R.id.menu_new_message);
        this.f65074m = menu.findItem(R.id.menu_select_message);
        this.f65075n = menu.findItem(R.id.menu_mark_all_read);
        this.f65076o = menu.findItem(R.id.menu_done);
        this.f65073l.setVisible(true);
        this.f65074m.setVisible(true);
        this.f65075n.setVisible(true);
        this.f65076o.setVisible(false);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (this.f65080s.A()) {
            e1(((sd) this.f21616j).getRoot());
            return true;
        } else if (itemId == R.id.menu_new_message) {
            B1();
            return true;
        } else if (itemId == R.id.menu_select_message) {
            K1(true);
            return true;
        } else if (itemId == R.id.menu_mark_all_read) {
            I1();
            return true;
        } else if (itemId != R.id.menu_done) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            this.f65079r.A();
            K1(false);
            return true;
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: w1 */
    public sd q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return sd.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public SmsEditFragment y1() {
        return SmsEditFragment.M3();
    }

    /* access modifiers changed from: protected */
    public Class<? extends SmsV2DetailActivity> z1() {
        return SmsV2DetailActivity.class;
    }
}
