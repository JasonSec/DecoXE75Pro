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
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.k0;
import com.tplink.tpm5.component.network.client.adapter.l1;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import com.tplink.tpm5.component.network.client.view.ClientSpeedLimitCustomFragment;
import gk.m1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sb.c;
import sb.d;
import x2.b;

public class InternetBackupSpeedLimitActivity extends BaseActivity<m1> {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f63250b1 = "SPEED_LIMIT_INFO";
    private MenuItem Q;
    private SpeedLimitInfoBean S;
    private k0 W;
    private l1 X;
    private l1 Y;
    private c Z;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(CompoundButton compoundButton, boolean z10, boolean z11) {
        ((m1) this.J).f83625d.setVisibility(z10 ? 0 : 8);
        D2(O1());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(boolean z10, int i10) {
        (z10 ? this.X : this.Y).s(i10);
        D2(O1());
    }

    private void D2(boolean z10) {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void E2(boolean z10) {
        ClientSpeedLimitCustomFragment S3 = ClientSpeedLimitCustomFragment.S3(z10, (z10 ? this.X : this.Y).f());
        S3.V3(new o2(this, z10));
        S3.show(B0(), ClientSpeedLimitCustomFragment.class.getName());
    }

    private void F2() {
        new b(this).m(R.string.client_speed_limit_no_limit_alert).B(R.string.common_got_it_lowercase, new p2()).O();
    }

    private void v2() {
        l2(R.string.client_speed_limit);
        ((m1) this.J).f83626e.setText(R.string.internet_backup_speed_limit_note);
        List asList = Arrays.asList(new Integer[]{-1, 1000, 10000, Integer.MIN_VALUE});
        HashMap hashMap = new HashMap();
        hashMap.put(1000, Integer.valueOf(R.string.client_speed_limit_download_1_mbps_content_new));
        hashMap.put(10000, Integer.valueOf(R.string.client_speed_limit_download_10_mbps_content));
        l1 l1Var = new l1(asList, hashMap);
        this.X = l1Var;
        l1Var.p(new j2(this));
        this.X.o(new k2(this));
        ((m1) this.J).f83624c.setAdapter(this.X);
        int indexOf = asList.indexOf(Integer.valueOf(this.S.getDownload().getSpeed()));
        if (this.S.getDownload().isCustom() || indexOf == -1) {
            indexOf = asList.size() - 1;
            asList.set(indexOf, Integer.valueOf(this.S.getDownload().getSpeed()));
        }
        this.X.r(Integer.valueOf(indexOf));
        List asList2 = Arrays.asList(new Integer[]{-1, 200, 2000, Integer.MIN_VALUE});
        l1 l1Var2 = new l1(asList2, (Map<Integer, Integer>) null);
        this.Y = l1Var2;
        l1Var2.p(new l2(this));
        this.Y.o(new m2(this));
        ((m1) this.J).f83630i.setAdapter(this.Y);
        int indexOf2 = asList2.indexOf(Integer.valueOf(this.S.getUpload().getSpeed()));
        if (this.S.getUpload().isCustom() || indexOf2 == -1) {
            indexOf2 = asList2.size() - 1;
            asList2.set(indexOf2, Integer.valueOf(this.S.getUpload().getSpeed()));
        }
        this.Y.r(Integer.valueOf(indexOf2));
        ((m1) this.J).f83627f.setActionCheckedChangeListener(new n2(this));
        ((m1) this.J).f83627f.setActionChecked(this.S.isEnable());
        g.g(((m1) this.J).f83623b).t();
        g.g(((m1) this.J).f83629h).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupSpeedLimitActivity", "lambda$initView$0", new Object[]{view}))) {
            E2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupSpeedLimitActivity", "lambda$initView$1", new Object[]{view}))) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (intValue == 0 && this.Y.h() == -1) {
                F2();
                return;
            }
            this.X.r(Integer.valueOf(intValue));
            D2(O1());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupSpeedLimitActivity", "lambda$initView$2", new Object[]{view}))) {
            E2(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupSpeedLimitActivity", "lambda$initView$3", new Object[]{view}))) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (intValue == 0 && this.X.h() == -1) {
                F2();
                return;
            }
            this.Y.r(Integer.valueOf(intValue));
            D2(O1());
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return (((m1) this.J).f83627f.I() == this.S.isEnable() && this.X.h() == this.S.getDownload().getSpeed() && this.X.k() == this.S.getDownload().isCustom() && this.Y.h() == this.S.getUpload().getSpeed() && this.Y.k() == this.S.getUpload().isCustom()) ? false : true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.W = (k0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(k0.class);
        if (getIntent() != null) {
            this.S = (SpeedLimitInfoBean) getIntent().getSerializableExtra("SPEED_LIMIT_INFO");
        }
        if (this.S == null) {
            this.S = new SpeedLimitInfoBean(false);
        }
        if (this.S.getDownload() == null || this.S.getDownload().getSpeed() == 0) {
            this.S.setDownload(new SpeedLimitBean(1000, false));
        }
        if (this.S.getUpload() == null || this.S.getUpload().getSpeed() == 0) {
            this.S.setUpload(new SpeedLimitBean(200, false));
        }
        v2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        this.Q = menu.findItem(R.id.common_save);
        D2(O1());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        SpeedLimitInfoBean speedLimitInfoBean = new SpeedLimitInfoBean(((m1) this.J).f83627f.I(), this.S.getUpload(), this.S.getDownload());
        if (speedLimitInfoBean.isEnable()) {
            boolean z10 = false;
            speedLimitInfoBean.setDownload(new SpeedLimitBean(this.X.h(), this.X.g() == this.X.getItemCount() - 1));
            int h10 = this.Y.h();
            if (this.Y.g() == this.Y.getItemCount() - 1) {
                z10 = true;
            }
            speedLimitInfoBean.setUpload(new SpeedLimitBean(h10, z10));
        }
        this.W.f1(new InternetBackupBean(speedLimitInfoBean));
        finish();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: u2 */
    public m1 t1(@Nullable Bundle bundle) {
        return m1.c(getLayoutInflater());
    }
}
