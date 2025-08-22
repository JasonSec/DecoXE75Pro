package com.tplink.tpm5.component.more.internetbackup.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.internetbackup.adapter.b;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.k0;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import gk.g3;
import ih.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import sb.c;
import sb.d;

public class InternetBackupClientAccessActivity extends BaseActivity<g3> {
    public static final String Z = "ACCESS_PERMISSION_INFO";
    private ClientAccessBean Q;
    private k0 S;
    private b W;
    private MenuItem X;
    private c Y;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupClientAccessActivity", "lambda$initView$1", new Object[]{view}))) {
            J2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupClientAccessActivity", "lambda$initView$2", new Object[]{view}))) {
            J2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupClientAccessActivity", "lambda$initView$3", new Object[]{view}))) {
            ((g3) this.J).f82011d.setActionChecked(true);
            I2(O1());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z10) {
            ((g3) this.J).f82013f.setActionChecked(false);
            ((g3) this.J).f82009b.setVisibility(8);
            ((g3) this.J).f82014g.setVisibility(8);
            ((g3) this.J).f82012e.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupClientAccessActivity", "lambda$initView$5", new Object[]{view}))) {
            ((g3) this.J).f82013f.setActionChecked(true);
            I2(O1());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z10) {
            int i10 = 0;
            ((g3) this.J).f82011d.setActionChecked(false);
            ((g3) this.J).f82009b.setVisibility(0);
            ((g3) this.J).f82014g.setVisibility(this.W.getItemCount() == 0 ? 8 : 0);
            TPBlankView tPBlankView = ((g3) this.J).f82012e;
            if (this.W.getItemCount() != 0) {
                i10 = 8;
            }
            tPBlankView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean G2(a aVar, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_delete) {
            return false;
        }
        this.W.j(aVar);
        this.S.Z0(aVar);
        M2(this.W.getItemCount());
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(List list) {
        this.W.l(list);
        M2(list.size());
    }

    private void I2(boolean z10) {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void J2() {
        new AccessClientSelectFragment().show(B0(), AccessClientSelectFragment.class.getSimpleName());
    }

    private void K2(View view, a aVar) {
        new TPPopupMenu(this, view, R.menu.mp_menu_delete).l(new b1(this, aVar)).o();
    }

    private void L2() {
        this.S.M().j(this, new c1(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0081, code lost:
        if (((gk.g3) r0).f82013f.I() != false) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0085, code lost:
        r0 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x005e, code lost:
        if (((gk.g3) r0).f82013f.I() != false) goto L_0x0083;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void M2(int r6) {
        /*
            r5 = this;
            r0 = 2131952388(0x7f130304, float:1.9541217E38)
            r1 = 1
            r2 = 8
            r3 = 0
            if (r6 != 0) goto L_0x0039
            T r4 = r5.J
            gk.g3 r4 = (gk.g3) r4
            com.tplink.design.list.TPListSectionView r4 = r4.f82009b
            android.widget.TextView r4 = r4.getTitle()
            java.lang.String r0 = r5.x2(r0, r3)
            r4.setText(r0)
            T r0 = r5.J
            gk.g3 r0 = (gk.g3) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f82014g
            r0.setVisibility(r2)
            T r0 = r5.J
            r4 = r0
            gk.g3 r4 = (gk.g3) r4
            com.tplink.design.blank.TPBlankView r4 = r4.f82012e
            gk.g3 r0 = (gk.g3) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82013f
            boolean r0 = r0.I()
            if (r0 == 0) goto L_0x0035
            r2 = r3
        L_0x0035:
            r4.setVisibility(r2)
            goto L_0x0092
        L_0x0039:
            if (r6 != r1) goto L_0x0061
            T r0 = r5.J
            gk.g3 r0 = (gk.g3) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f82009b
            android.widget.TextView r0 = r0.getTitle()
            r4 = 2131954714(0x7f130c1a, float:1.9545935E38)
            java.lang.String r4 = r5.x2(r4, r1)
            r0.setText(r4)
            T r0 = r5.J
            r4 = r0
            gk.g3 r4 = (gk.g3) r4
            androidx.recyclerview.widget.RecyclerView r4 = r4.f82014g
            gk.g3 r0 = (gk.g3) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82013f
            boolean r0 = r0.I()
            if (r0 == 0) goto L_0x0085
            goto L_0x0083
        L_0x0061:
            T r4 = r5.J
            gk.g3 r4 = (gk.g3) r4
            com.tplink.design.list.TPListSectionView r4 = r4.f82009b
            android.widget.TextView r4 = r4.getTitle()
            java.lang.String r0 = r5.x2(r0, r6)
            r4.setText(r0)
            T r0 = r5.J
            r4 = r0
            gk.g3 r4 = (gk.g3) r4
            androidx.recyclerview.widget.RecyclerView r4 = r4.f82014g
            gk.g3 r0 = (gk.g3) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82013f
            boolean r0 = r0.I()
            if (r0 == 0) goto L_0x0085
        L_0x0083:
            r0 = r3
            goto L_0x0086
        L_0x0085:
            r0 = r2
        L_0x0086:
            r4.setVisibility(r0)
            T r0 = r5.J
            gk.g3 r0 = (gk.g3) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f82012e
            r0.setVisibility(r2)
        L_0x0092:
            T r0 = r5.J
            gk.g3 r0 = (gk.g3) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f82009b
            android.widget.TextView r0 = r0.getTitle()
            if (r6 != r1) goto L_0x00ae
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r1[r3] = r6
            r6 = 2131958347(0x7f131a4b, float:1.9553304E38)
            java.lang.String r6 = r5.getString(r6, r1)
            goto L_0x00bd
        L_0x00ae:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r1[r3] = r6
            r6 = 2131958348(0x7f131a4c, float:1.9553306E38)
            java.lang.String r6 = r5.getString(r6, r1)
        L_0x00bd:
            r0.setContentDescription(r6)
            boolean r6 = r5.O1()
            r5.I2(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.internetbackup.view.InternetBackupClientAccessActivity.M2(int):void");
    }

    @NonNull
    private String x2(int i10, int i11) {
        return String.format(Locale.getDefault(), "%s (%d)", new Object[]{getString(i10), Integer.valueOf(i11)});
    }

    private void y2() {
        l2(R.string.vpn_client_access_permission);
        b bVar = new b();
        this.W = bVar;
        bVar.setHasStableIds(true);
        this.W.k(new d1(this));
        ((g3) this.J).f82014g.setAdapter(this.W);
        ((g3) this.J).f82014g.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((g3) this.J).f82012e.setBlankActionClickListener(new e1(this));
        ((g3) this.J).f82012e.setBlankActionText((CharSequence) com.tplink.tpm5.util.spannable.d.H().y(this, getString(R.string.vpn_client_add_clients), R.drawable.mp_svg_add, true));
        ((g3) this.J).f82012e.setBlankActionContentDescription(getString(R.string.vpn_client_add_clients));
        ((g3) this.J).f82009b.getAction().setOnClickListener(new f1(this));
        ((g3) this.J).f82011d.getContent().setSingleLine(false);
        ((g3) this.J).f82011d.getActionRadio().setClickable(false);
        ((g3) this.J).f82011d.setOnClickListener(new g1(this));
        ((g3) this.J).f82011d.setActionCheckedChangeListener(new h1(this));
        ((g3) this.J).f82013f.getContent().setSingleLine(false);
        ((g3) this.J).f82013f.getActionRadio().setClickable(false);
        ((g3) this.J).f82013f.setOnClickListener(new i1(this));
        ((g3) this.J).f82013f.setActionCheckedChangeListener(new j1(this));
        (this.Q.getType().equals("all") ? ((g3) this.J).f82011d : ((g3) this.J).f82013f).setActionChecked(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupClientAccessActivity", "lambda$initView$0", new Object[]{view}))) {
            K2(view, (a) view.getTag());
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        if (((g3) this.J).f82011d.I()) {
            return "list".equals(this.Q.getType());
        }
        if ("all".equals(this.Q.getType())) {
            return true;
        }
        return this.S.i0(this.Q.getClientList(), this.W.f());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        if (getIntent() != null) {
            this.Q = (ClientAccessBean) getIntent().getSerializableExtra(Z);
        }
        if (this.Q == null) {
            this.Q = new ClientAccessBean("all", (List<String>) null, (List<String>) null, (List<String>) null);
        }
        k0 k0Var = (k0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(k0.class);
        this.S = k0Var;
        k0Var.g0(this.Q.getClientList() == null ? new ArrayList() : this.Q.getClientList());
        y2();
        L2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        this.X = menu.findItem(R.id.common_save);
        I2(O1());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        ClientAccessBean clientAccessBean = new ClientAccessBean("all", (List<String>) null, (List<String>) null, (List<String>) null);
        if (((g3) this.J).f82013f.I()) {
            clientAccessBean.setType("list");
            clientAccessBean.setClientList(this.W.f());
        }
        this.S.f1(new InternetBackupBean(clientAccessBean));
        finish();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: w2 */
    public g3 t1(@Nullable Bundle bundle) {
        return g3.c(getLayoutInflater());
    }
}
