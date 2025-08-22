package com.tplink.tpm5.component.more.avs.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.avs.viewmodel.h;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import eg.b;
import gk.c0;
import java.util.List;
import sb.c;
import sb.d;

public class AvsLangActivity extends BaseActivity {
    private c0 Q;
    private h S;
    private com.tplink.tpm5.component.more.avs.adapter.h W;
    private b X;
    private String Y;
    private boolean Z;

    /* renamed from: b1  reason: collision with root package name */
    private MenuItem f61244b1;

    /* renamed from: i1  reason: collision with root package name */
    private String f61245i1;

    /* renamed from: v1  reason: collision with root package name */
    private String f61246v1;

    /* renamed from: x1  reason: collision with root package name */
    private c f61247x1;

    private void A2(String str) {
        new x2.b(this).n(str).r(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void B2() {
        new x2.b(this).J(R.string.device_isp_status_bind_failed_title).m(R.string.avs_failed_tips).r(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void C2() {
        new x2.b(this).m(R.string.avs_language_dialog_content).r(R.string.avs_all_decos, new y(this)).B(R.string.avs_just_this_deco, new z(this)).d(true).O();
    }

    private void D2() {
        this.S.n0().j(this, new w(this));
        this.S.m0().j(this, new x(this));
    }

    private void E2() {
        MenuItem menuItem = this.f61244b1;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    private void F2(List<String> list) {
        TextView textView;
        String string;
        if (list == null || list.isEmpty()) {
            this.Z = true;
            this.Q.f80871d.setVisibility(8);
            return;
        }
        this.Z = false;
        this.Q.f80871d.setVisibility(0);
        if (list.size() == 1) {
            textView = this.Q.f80871d;
            string = getString(R.string.avs_language_not_support_single_tip, new Object[]{list.get(0)});
        } else if (list.size() == 2) {
            textView = this.Q.f80871d;
            string = getString(R.string.avs_language_not_support_two_tip, new Object[]{list.get(0), list.get(1)});
        } else {
            textView = this.Q.f80871d;
            string = getString(R.string.avs_language_not_support_multi_tip, new Object[]{Integer.valueOf(list.size())});
        }
        textView.setText(string);
    }

    /* access modifiers changed from: private */
    public void s2(k<String> kVar) {
        if (kVar == null || kVar.e() == ResourceStatus.LOADING) {
            ExtensionsKt.a0(this.f61244b1, true);
        } else if (kVar.e() == ResourceStatus.SUCCESS) {
            ExtensionsKt.a0(this.f61244b1, false);
            this.f61246v1 = this.Y;
            E2();
            finish();
        } else {
            ExtensionsKt.a0(this.f61244b1, false);
            String c10 = kVar.c();
            if (TextUtils.isEmpty(c10)) {
                B2();
                return;
            }
            A2(getString(R.string.avs_language_failed_tip, new Object[]{c10}));
        }
    }

    private void t2() {
        if (getIntent().getStringExtra(AvsDeviceActivity.f61240v1) != null) {
            String stringExtra = getIntent().getStringExtra(AvsDeviceActivity.f61240v1);
            this.Y = stringExtra;
            this.f61246v1 = stringExtra;
        }
        if (getIntent().getStringExtra("device_id") != null) {
            this.f61245i1 = getIntent().getStringExtra("device_id");
        }
    }

    private void u2() {
        l2(R.string.avs_language);
        com.tplink.tpm5.component.more.avs.adapter.h hVar = new com.tplink.tpm5.component.more.avs.adapter.h();
        this.W = hVar;
        hVar.h(new a0(this));
        this.Q.f80869b.setAdapter(this.W);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.f61247x1 == null) {
            this.f61247x1 = new c();
        }
        if (!this.f61247x1.b(d.b("com/tplink/tpm5/component/more/avs/view/AvsLangActivity", "lambda$initView$0", new Object[]{view}))) {
            b bVar = (b) view.getTag();
            this.X = bVar;
            this.Y = bVar.a();
            F2(this.X.b());
            this.W.i(this.Y);
            E2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(DialogInterface dialogInterface, int i10) {
        z2(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(DialogInterface dialogInterface, int i10) {
        z2(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(List list) {
        this.W.g(list);
        this.W.i(this.Y);
    }

    private void z2(boolean z10) {
        this.S.D0(this.f61245i1, this.Y, z10);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        String str = this.Y;
        return str == null || !str.equals(this.f61246v1);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (h) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(h.class);
        D2();
    }

    public void finish() {
        Intent intent = new Intent();
        intent.putExtra(AvsDeviceActivity.f61240v1, this.f61246v1);
        setResult(-1, intent);
        super.finish();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f61244b1 = findItem;
        if (findItem != null) {
            findItem.setEnabled(false);
        }
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem == this.f61244b1) {
            if (this.Z) {
                C2();
            } else {
                z2(false);
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        c0 c10 = c0.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        t2();
        u2();
    }
}
