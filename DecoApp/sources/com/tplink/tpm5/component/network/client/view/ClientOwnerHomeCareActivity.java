package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileSettingFragment;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.b1;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.viewmodel.m4;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import dagger.hilt.android.AndroidEntryPoint;
import gk.l1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class ClientOwnerHomeCareActivity extends t8 {
    private l1 X;
    private b1 Y;
    private MenuItem Z;

    /* renamed from: b1  reason: collision with root package name */
    private ClientBean f72615b1;

    /* renamed from: i1  reason: collision with root package name */
    private String f72616i1 = null;

    /* renamed from: v1  reason: collision with root package name */
    private m4 f72617v1;

    /* renamed from: x1  reason: collision with root package name */
    private c f72618x1;

    private void A2() {
        l2(R.string.common_family_member);
        b1 b1Var = new b1();
        this.Y = b1Var;
        b1Var.setHasStableIds(true);
        this.Y.k(new h6(this));
        this.X.f83342d.setOnClickListener(new i6(this));
        this.X.f83343e.setAdapter(this.Y);
        this.f72617v1.l();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.f72618x1 == null) {
            this.f72618x1 = new c();
        }
        if (!this.f72618x1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientOwnerHomeCareActivity", "lambda$handleData$2", new Object[]{view}))) {
            y2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f72618x1 == null) {
            this.f72618x1 = new c();
        }
        if (!this.f72618x1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientOwnerHomeCareActivity", "lambda$initView$0", new Object[]{view}))) {
            String str = (String) view.getTag();
            if (this.Z == null) {
                return;
            }
            if (!Objects.equals(this.f72615b1.getOwnerId(), str)) {
                this.Z.setEnabled(true);
            } else {
                this.Z.setEnabled(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f72618x1 == null) {
            this.f72618x1 = new c();
        }
        if (!this.f72618x1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientOwnerHomeCareActivity", "lambda$initView$1", new Object[]{view}))) {
            y2();
        }
    }

    private void E2() {
        this.f72615b1.setUserSetNameType(false);
        if (this.f72616i1 != null) {
            this.f72617v1.v(Collections.singletonList(this.f72615b1));
        }
        v2(2, this.f72615b1);
    }

    private void F2() {
        String f10 = this.Y.f();
        String ownerId = this.f72615b1.getOwnerId();
        if ((TextUtils.isEmpty(f10) && TextUtils.isEmpty(ownerId)) || TextUtils.equals(f10, ownerId)) {
            finish();
        } else if (TextUtils.isEmpty(f10)) {
            v2(1, this.f72615b1);
        } else if (!f10.equals(ownerId)) {
            int i10 = 0;
            for (ClientBean ownerId2 : this.f72617v1.h()) {
                if (f10.equals(ownerId2.getOwnerId())) {
                    i10++;
                }
            }
            if (i10 >= this.f72617v1.j()) {
                b.k(this, (Integer) null, getString(R.string.parent_control_add_client_range_out));
                return;
            }
            this.f72615b1.setOwnerId(f10);
            E2();
        }
    }

    private void G2() {
        m4 m4Var = (m4) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(m4.class);
        this.f72617v1 = m4Var;
        m4Var.m().j(this, new j6(this));
    }

    private void H2() {
        new x2.b(this).n(getString(R.string.parent_control_add_client_range_out)).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void v2(int i10, ClientBean clientBean) {
        Intent intent = getIntent();
        intent.putExtra("client", clientBean);
        setResult(i10, intent);
        finish();
    }

    private void w2(g.a aVar) {
        String k10;
        String g10 = this.f72617v1.g(aVar.d());
        if (g10 != null) {
            aVar.f(g10);
            if (("custom".equals(g10) || "default".equals(g10)) && (k10 = this.f72617v1.k(aVar.d())) != null) {
                aVar.h(k10);
            }
        }
    }

    private void x2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.f72615b1 = (ClientBean) extras.getSerializable("client");
            if (extras.containsKey("samename")) {
                this.f72616i1 = extras.getString("samename", (String) null);
                this.f72615b1.setOwnerId("");
            }
        }
    }

    private void y2() {
        if (this.Y.getItemCount() >= this.f72617v1.n()) {
            H2();
        } else {
            AtHomeProfileSettingFragment.B4((String) null, this.f72615b1.getMac()).show(B0(), AtHomeProfileSettingFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public void z2(List<HomeCareOwnerBean> list) {
        if (this.f72615b1 != null) {
            ArrayList arrayList = new ArrayList();
            if (list == null || list.size() == 0) {
                this.X.f83341c.setVisibility(8);
                this.X.f83342d.setVisibility(8);
                this.X.f83340b.setVisibility(0);
                this.X.f83340b.setBlankActionText((int) R.string.parental_control_create_profile);
                this.X.f83340b.setBlankActionClickListener(new k6(this));
                return;
            }
            Collections.sort(list);
            String str = "";
            for (int i10 = 0; i10 < list.size(); i10++) {
                HomeCareOwnerBean homeCareOwnerBean = list.get(i10);
                if (homeCareOwnerBean != null) {
                    g.a aVar = new g.a(homeCareOwnerBean.getOwnerId(), homeCareOwnerBean.getName());
                    w2(aVar);
                    String str2 = this.f72616i1;
                    if (str2 == null || this.f72617v1.p(homeCareOwnerBean, str2)) {
                        arrayList.add(aVar);
                    }
                    if (str.isEmpty()) {
                        if (!(homeCareOwnerBean.getOwnerId() == null || this.f72615b1.getOwnerId() == null || !homeCareOwnerBean.getOwnerId().equals(this.f72615b1.getOwnerId()))) {
                            str = homeCareOwnerBean.getOwnerId();
                        }
                        if (homeCareOwnerBean.getClientList() != null && homeCareOwnerBean.getClientList().contains(this.f72615b1.getMac())) {
                            str = homeCareOwnerBean.getOwnerId();
                        }
                    }
                }
            }
            this.Y.m(arrayList);
            if (this.f72616i1 != null && TextUtils.isEmpty(str) && arrayList.size() > 0) {
                str = ((g.a) arrayList.get(0)).d();
            }
            this.Y.l(str);
            this.X.f83341c.setVisibility(0);
            this.X.f83342d.setVisibility(0);
            this.X.f83340b.setVisibility(8);
        }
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
        if (this.f72616i1 != null) {
            getMenuInflater().inflate(R.menu.mp_menu_save, menu);
            MenuItem findItem = menu.findItem(R.id.common_save);
            this.Z = findItem;
            findItem.setEnabled(this.f72615b1.getOwnerId() == null);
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
}
