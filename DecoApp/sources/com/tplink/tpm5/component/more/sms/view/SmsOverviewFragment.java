package com.tplink.tpm5.component.more.sms.view;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.sms.repository.bo.BoxType;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsOverviewResult;
import com.tplink.tpm5.component.more.sms.viewmodel.z;
import gk.rd;
import sb.c;
import sb.d;

public class SmsOverviewFragment extends BaseFragment<rd> {

    /* renamed from: l  reason: collision with root package name */
    private z f65062l;

    /* renamed from: m  reason: collision with root package name */
    private BadgeDrawable f65063m;

    /* renamed from: n  reason: collision with root package name */
    private c f65064n;

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(View view) {
        if (this.f65064n == null) {
            this.f65064n = new c();
        }
        if (!this.f65064n.b(d.b("com/tplink/tpm5/component/more/sms/view/SmsOverviewFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f65062l.f()) {
                e1(((rd) this.f21616j).getRoot());
                return;
            }
            Intent intent = new Intent(requireContext(), w1());
            intent.putExtra("boxType", BoxType.IN_BOX);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f65064n == null) {
            this.f65064n = new c();
        }
        if (!this.f65064n.b(d.b("com/tplink/tpm5/component/more/sms/view/SmsOverviewFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f65062l.f()) {
                e1(((rd) this.f21616j).getRoot());
                return;
            }
            Intent intent = new Intent(requireContext(), w1());
            intent.putExtra("boxType", BoxType.OUT_BOX);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        if (this.f65064n == null) {
            this.f65064n = new c();
        }
        if (!this.f65064n.b(d.b("com/tplink/tpm5/component/more/sms/view/SmsOverviewFragment", "lambda$initView$2", new Object[]{view}))) {
            if (this.f65062l.f()) {
                e1(((rd) this.f21616j).getRoot());
            } else {
                y1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1() {
        Rect rect = new Rect();
        ((rd) this.f21616j).f85017f.getStartIcon().getDrawingRect(rect);
        this.f65063m.setBounds(rect);
        this.f65063m.n0(((rd) this.f21616j).f85017f.getStartIcon(), (FrameLayout) null);
        ((rd) this.f21616j).f85017f.getStartIcon().getOverlay().add(this.f65063m);
        this.f65063m.i0(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String E1() {
        if (!this.f65063m.isVisible()) {
            return getString(R.string.sms_inbox_title);
        }
        return g.s(getString(R.string.sms_inbox_title), String.valueOf(this.f65063m.u()), getString(R.string.common_new));
    }

    private void F1() {
        this.f65062l.c().j(getViewLifecycleOwner(), new s(this));
    }

    /* access modifiers changed from: private */
    public void G1(k<SmsOverviewResult> kVar) {
        if (!(kVar == null || kVar.c() == null)) {
            SmsOverviewResult c10 = kVar.c();
            if (c10.getUnreadMessages() > 0) {
                this.f65063m.i0(true);
                this.f65063m.d0(c10.getUnreadMessages());
                return;
            }
        }
        this.f65063m.i0(false);
    }

    private void y1() {
        v1().show(getChildFragmentManager(), SmsEditFragment.class.getName());
    }

    private void z1() {
        if (this.f65062l.f()) {
            ((rd) this.f21616j).f85013b.getRoot().setVisibility(0);
        }
        ((rd) this.f21616j).f85017f.setOnClickListener(new n(this));
        ((rd) this.f21616j).f85018g.setOnClickListener(new o(this));
        ((rd) this.f21616j).f85015d.setOnClickListener(new p(this));
        BadgeDrawable d10 = BadgeDrawable.d(requireContext());
        this.f65063m = d10;
        d10.P(8388661);
        this.f65063m.Z(10);
        this.f65063m.f0(10);
        this.f65063m.O(ContextCompat.getColor(requireContext(), B0(R.attr.highContrastBackgroundColorYellow)));
        ((rd) this.f21616j).f85017f.getStartIcon().post(new q(this));
        g.g(((rd) this.f21616j).f85017f).r(new r(this));
        ((rd) this.f21616j).f85017f.getStartIcon().setImportantForAccessibility(2);
        ((rd) this.f21616j).f85018g.getStartIcon().setImportantForAccessibility(2);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f65062l = (z) new w0((a1) this, (w0.b) new i((Fragment) this)).a(x1());
        z1();
        F1();
        this.f65062l.d();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(R.menu.menu_sms, menu);
        menu.findItem(R.id.menu_new_message).setVisible(true);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_new_message) {
            if (this.f65062l.f()) {
                e1(((rd) this.f21616j).getRoot());
            } else {
                y1();
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: u1 */
    public rd q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return rd.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public SmsEditFragment v1() {
        return SmsEditFragment.M3();
    }

    /* access modifiers changed from: protected */
    public Class<? extends SmsListActivity> w1() {
        return SmsListActivity.class;
    }

    /* access modifiers changed from: protected */
    public Class<? extends z> x1() {
        return z.class;
    }
}
