package com.tplink.tpm5.component.parentalcontrol.tm.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.b1;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.a1;
import dagger.hilt.android.AndroidEntryPoint;
import gk.l1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

@AndroidEntryPoint
public class ClientOwnerActivity extends f {
    private l1 X;
    private b1 Y;
    private MenuItem Z;

    /* renamed from: b1  reason: collision with root package name */
    private ClientBean f75887b1;

    /* renamed from: i1  reason: collision with root package name */
    private String f75888i1 = null;

    /* renamed from: v1  reason: collision with root package name */
    private a1 f75889v1;

    /* renamed from: x1  reason: collision with root package name */
    private c f75890x1;

    private void A2() {
        l2(R.string.common_family_member);
        b1 b1Var = new b1();
        this.Y = b1Var;
        b1Var.setHasStableIds(true);
        this.X.f83343e.setAdapter(this.Y);
        this.Y.k(new a(this));
        this.X.f83342d.setOnClickListener(new b(this));
        List<OwnerBean> v10 = this.f75889v1.v();
        if (v10 == null || v10.size() <= 0) {
            this.f75889v1.t();
            this.f75889v1.y();
            return;
        }
        z2(v10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.f75890x1 == null) {
            this.f75890x1 = new c();
        }
        if (!this.f75890x1.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ClientOwnerActivity", "lambda$handleData$2", new Object[]{view}))) {
            y2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f75890x1 == null) {
            this.f75890x1 = new c();
        }
        if (!this.f75890x1.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ClientOwnerActivity", "lambda$initView$0", new Object[]{view}))) {
            String str = (String) view.getTag();
            MenuItem menuItem = this.Z;
            if (menuItem != null) {
                menuItem.setEnabled(!Objects.equals(this.f75887b1.getOwnerId(), str));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f75890x1 == null) {
            this.f75890x1 = new c();
        }
        if (!this.f75890x1.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ClientOwnerActivity", "lambda$initView$1", new Object[]{view}))) {
            y2();
        }
    }

    private void E2() {
        this.f75887b1.setUserSetNameType(false);
        ClientBean clientBean = new ClientBean();
        clientBean.setEnablePriority(this.f75887b1.isEnablePriority());
        clientBean.setUserSetNameType(false);
        clientBean.setOwnerId(this.f75887b1.getOwnerId());
        clientBean.setRemainTime(this.f75887b1.getRemainTime());
        clientBean.setMac(this.f75887b1.getMac());
        clientBean.setSpaceId(this.f75887b1.getSpaceId());
        if (this.f75888i1 != null) {
            this.f75889v1.Y(Collections.singletonList(clientBean));
        }
        v2(2, clientBean);
    }

    private void F2() {
        String f10 = this.Y.f();
        String ownerId = this.f75887b1.getOwnerId();
        if ((TextUtils.isEmpty(f10) && TextUtils.isEmpty(ownerId)) || TextUtils.equals(f10, ownerId)) {
            finish();
        } else if (TextUtils.isEmpty(f10)) {
            v2(1, this.f75887b1);
        } else if (!f10.equals(ownerId)) {
            int i10 = 0;
            for (ClientBean ownerId2 : this.f75889v1.q()) {
                if (f10.equals(ownerId2.getOwnerId())) {
                    i10++;
                }
            }
            if (i10 >= this.f75889v1.x()) {
                com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.parent_control_add_client_range_out), this.X.getRoot());
                return;
            }
            this.f75887b1.setOwnerId(f10);
            E2();
        }
    }

    private void H2() {
        new b(this).m(R.string.parent_control_add_client_range_out).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void v2(int i10, ClientBean clientBean) {
        Intent intent = getIntent();
        intent.putExtra("client", clientBean);
        setResult(i10, intent);
        finish();
    }

    private void w2(g.a aVar) {
        String s10;
        String p10 = this.f75889v1.p(aVar.d());
        if (p10 != null) {
            aVar.f(p10);
            if (("custom".equals(p10) || "default".equals(p10)) && (s10 = this.f75889v1.s(aVar.d())) != null) {
                aVar.h(s10);
            }
        }
    }

    private void y2() {
        if (this.Y.getItemCount() < this.f75889v1.D()) {
            ParentControlTMProfileSettingFragment.z4(new OwnerBean(), this.f75887b1.getMac()).show(B0(), ParentControlTMProfileSettingFragment.class.getName());
        } else {
            H2();
        }
    }

    /* access modifiers changed from: private */
    public void z2(List<OwnerBean> list) {
        if (this.f75887b1 != null) {
            ArrayList arrayList = new ArrayList();
            if (list == null || list.size() == 0) {
                this.X.f83341c.setVisibility(8);
                this.X.f83342d.setVisibility(8);
                this.X.f83340b.setVisibility(0);
                this.X.f83340b.setBlankActionText((int) R.string.parental_control_create_profile);
                this.X.f83340b.setBlankActionClickListener(new d(this));
                return;
            }
            Collections.sort(list);
            String str = "";
            for (int i10 = 0; i10 < list.size(); i10++) {
                OwnerBean ownerBean = list.get(i10);
                if (ownerBean != null) {
                    g.a aVar = new g.a(ownerBean.getOwnerId(), ownerBean.getName());
                    w2(aVar);
                    String str2 = this.f75888i1;
                    if (str2 == null || this.f75889v1.K(ownerBean, str2)) {
                        arrayList.add(aVar);
                    }
                    if (str.isEmpty()) {
                        if (!(ownerBean.getOwnerId() == null || this.f75887b1.getOwnerId() == null || !ownerBean.getOwnerId().equals(this.f75887b1.getOwnerId()))) {
                            str = ownerBean.getOwnerId();
                        }
                        if (ownerBean.getClientBean() != null) {
                            Iterator<OwnerClientBean> it2 = ownerBean.getClientBean().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (this.f75887b1.getMac().equals(it2.next().getMacAddress())) {
                                        str = ownerBean.getOwnerId();
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            this.Y.m(arrayList);
            if (this.f75888i1 != null && TextUtils.isEmpty(str) && arrayList.size() > 0) {
                str = ((g.a) arrayList.get(0)).d();
            }
            this.Y.l(str);
            this.X.f83341c.setVisibility(0);
            this.X.f83342d.setVisibility(0);
            this.X.f83340b.setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.T;
    }

    public void G2() {
        a1 a1Var = (a1) new w0((androidx.lifecycle.a1) this, (w0.b) new i((FragmentActivity) this)).a(a1.class);
        this.f75889v1 = a1Var;
        a1Var.z().j(this, new c(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        x2();
        G2();
        A2();
    }

    public void onBackPressed() {
        F2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        if (this.f75888i1 != null) {
            getMenuInflater().inflate(R.menu.mp_menu_save, menu);
            MenuItem findItem = menu.findItem(R.id.common_save);
            this.Z = findItem;
            findItem.setEnabled(this.f75887b1.getOwnerId() == null);
        } else {
            getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        }
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332 || itemId == R.id.common_save) {
            F2();
            return true;
        } else if (itemId != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            y2();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        l1 c10 = l1.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
    }

    public void x2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.f75887b1 = (ClientBean) extras.getSerializable("client");
            if (extras.containsKey("samename")) {
                this.f75888i1 = extras.getString("samename", (String) null);
                this.f75887b1.setOwnerId("");
            }
        }
    }
}
