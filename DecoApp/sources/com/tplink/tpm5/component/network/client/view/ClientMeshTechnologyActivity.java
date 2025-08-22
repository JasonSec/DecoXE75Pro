package com.tplink.tpm5.component.network.client.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.viewmodel.i1;
import gk.j1;
import java.util.ArrayList;

public class ClientMeshTechnologyActivity extends BaseActivity {
    private j1 Q;
    private i1 S;
    private ClientBean W;

    private void o2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = (ClientBean) extras.getSerializable("client");
        }
    }

    private void p2(boolean z10) {
        if (this.W != null) {
            ArrayList arrayList = new ArrayList();
            ClientBean clientBean = new ClientBean();
            clientBean.setClientMesh(Boolean.valueOf(z10));
            clientBean.setUserSetNameType(false);
            clientBean.setEnablePriority(this.W.isEnablePriority());
            clientBean.setMac(this.W.getMac());
            clientBean.setClientType(this.W.getClientType());
            clientBean.setOwnerId(this.W.getOwnerId());
            clientBean.setSpaceId(this.W.getSpaceId());
            clientBean.setName(this.W.getName());
            clientBean.setRemainTime(this.W.getRemainTime());
            arrayList.add(clientBean);
            this.W.setClientMesh(Boolean.valueOf(z10));
            this.W.setUserSetNameType(false);
            this.S.l1(arrayList, this.W.getInterfaceType(), true);
            Intent intent = new Intent();
            intent.putExtra("client", this.Q.f82780c.I());
            setResult(-1, intent);
        }
    }

    private void q2() {
        l2(R.string.client_mesh_item_title);
        ClientBean clientBean = this.W;
        if (clientBean != null) {
            this.Q.f82780c.setActionChecked(clientBean.getClientMesh().booleanValue());
            this.Q.f82779b.setVisibility(0);
            this.Q.f82781d.setVisibility(Boolean.TRUE.equals(this.W.getClientMesh()) ? 0 : 8);
            if (!this.S.t0() && !this.S.p0()) {
                this.Q.f82780c.setActionCheckedChangeListener(new a6(this));
                return;
            }
        }
        this.Q.f82780c.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            p2(z10);
        }
        this.Q.f82781d.setVisibility(z10 ? 0 : 8);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (i1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(i1.class);
        q2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        j1 c10 = j1.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        o2();
    }
}
