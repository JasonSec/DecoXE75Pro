package com.tplink.tpm5.component.more.ddns.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import gk.r1;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import ug.b;

public class DDNSV3SelectActivity extends BaseActivity {
    private r1 Q;
    private String S;
    private int W;
    private String X;
    private b Y;
    private List<String> Z;

    /* renamed from: b1  reason: collision with root package name */
    private c f62441b1;

    private void o2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString(DDNSV3Fragment.f62424x);
            this.X = string;
            if (DDNSV3Fragment.f62425y.equals(string)) {
                this.S = extras.getString(DDNSV3Fragment.f62422v);
            } else {
                this.W = extras.getInt(DDNSV3Fragment.f62423w);
            }
        }
    }

    private void p2() {
        l2(R.string.ddns_service_provider);
        this.Z = Arrays.asList(new String[]{getString(R.string.common_no_ip), getString(R.string.common_dyn_dns), getString(R.string.iot_tpra_device_brand_vendor)});
        if (!DDNSV3Fragment.f62425y.equals(this.X)) {
            this.Z = Arrays.asList(new String[]{getString(R.string.common_never), getString(R.string.home_care_days_unit, new Object[]{String.valueOf(3)}), getString(R.string.home_care_days_unit, new Object[]{String.valueOf(2)}), getString(R.string.home_care_day_unit, new Object[]{String.valueOf(1)}), getString(R.string.thermostat_fan_time_hours, new Object[]{12}), getString(R.string.thermostat_fan_time_hours, new Object[]{6}), getString(R.string.common_hour)});
            l2(R.string.update_interval);
            this.S = this.Z.get(this.W);
        }
        b bVar = new b(this.Z);
        this.Y = bVar;
        bVar.j(this.S);
        this.Q.f84905d.setAdapter(this.Y);
        this.Y.i(new o0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(View view) {
        if (this.f62441b1 == null) {
            this.f62441b1 = new c();
        }
        if (!this.f62441b1.b(d.b("com/tplink/tpm5/component/more/ddns/view/DDNSV3SelectActivity", "lambda$initView$0", new Object[]{view}))) {
            this.S = (String) view.getTag();
        }
    }

    private void r2() {
        Intent intent = new Intent();
        intent.putExtra(DDNSV3Fragment.f62424x, this.X);
        if (DDNSV3Fragment.f62425y.equals(this.X)) {
            intent.putExtra(DDNSV3Fragment.f62422v, this.S);
        } else {
            intent.putExtra(DDNSV3Fragment.f62423w, Math.max(this.Z.indexOf(this.S), 0));
        }
        setResult(-1, intent);
        finish();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
    }

    public void onBackPressed() {
        r2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        r2();
        return false;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        r1 c10 = r1.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        o2();
        p2();
    }
}
