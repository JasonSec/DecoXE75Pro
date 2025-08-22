package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.i0;
import kotlin.d1;
import x2.b;

public class BlockScheduleActivity extends BaseActivity {
    private i0 Q;
    private y S;
    private MenuItem W;

    private void r2() {
        l2(R.string.camera_security_block_schedule);
        String name = BlockScheduleFragment.class.getName();
        BlockScheduleFragment r22 = BlockScheduleFragment.r2(false);
        f0 u10 = B0().u();
        BlockScheduleFragment blockScheduleFragment = (BlockScheduleFragment) B0().s0(name);
        if (blockScheduleFragment == null || !blockScheduleFragment.isAdded()) {
            u10.g(R.id.block_schedule_fcv, r22, name);
        } else {
            u10.T(blockScheduleFragment);
        }
        u10.r();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(DialogInterface dialogInterface, int i10) {
        this.S.D0();
        finish();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 t2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(-1);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            finish();
            return;
        }
        TPSnackBar.p(this.Q.getRoot(), getString(R.string.advanced_setting_failed), new d());
        ExtensionsKt.a0(this.W, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(Boolean bool) {
        MenuItem menuItem;
        if (bool != null && (menuItem = this.W) != null) {
            menuItem.setEnabled(bool.booleanValue());
        }
    }

    private void w2() {
        new b(this, 2132017852).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new c(this)).m(R.string.parent_control_discard_change_message).O();
    }

    private void x2() {
        this.S.I().j(this, new a(this));
        this.S.S().j(this, new b(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (y) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(y.class);
        r2();
        x2();
    }

    public void onBackPressed() {
        if (this.S.b0()) {
            w2();
        } else {
            finish();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.W = findItem;
        findItem.setEnabled(this.S.b0());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            this.S.x0();
            ExtensionsKt.a0(this.W, true);
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        i0 c10 = i0.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
