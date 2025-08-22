package com.tplink.tpm5.component.parentalcontrol.tm.view.base;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.view.filter.ParentControlTMBlockListFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.filter.ParentControlTMFilterContentFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.timecontrol.ParentControlTMBedtimeFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.timecontrol.ParentControlTMTimeLimitFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.i0;
import g8.c;
import org.jetbrains.annotations.Nullable;

public class ParentControlTMContainerActivity extends ParentControlTMBaseActivity {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f75917b1 = "page_state";

    /* renamed from: i1  reason: collision with root package name */
    public static final int f75918i1 = 1;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f75919v1 = 2;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f75920x1 = 3;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f75921y1 = 4;
    private int X = 1;
    private c Y;
    private i0 Z;

    /* access modifiers changed from: protected */
    public void o2(View view) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            return false;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public int p2() {
        return -1;
    }

    /* access modifiers changed from: protected */
    public void q2() {
        Bundle extras;
        super.q2();
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.X = extras.getInt("page_state");
        }
    }

    /* access modifiers changed from: protected */
    public int r2() {
        return -1;
    }

    /* access modifiers changed from: protected */
    public void t2() {
        this.Z.e();
        this.Z.f();
        int i10 = this.X;
        Fragment T1 = i10 != 2 ? i10 != 3 ? i10 != 4 ? ParentControlTMFilterContentFragment.T1(this.W) : ParentControlTMTimeLimitFragment.Z1(this.W) : ParentControlTMBedtimeFragment.P1(this.W) : ParentControlTMBlockListFragment.P1(this.W);
        f0 u10 = B0().u();
        u10.C(R.id.parental_control_container, T1);
        u10.r();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        c c10 = c.c(getLayoutInflater());
        this.Y = c10;
        setContentView((View) c10.getRoot());
    }

    /* access modifiers changed from: protected */
    public void v2() {
        this.Z = (i0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(i0.class);
    }
}
