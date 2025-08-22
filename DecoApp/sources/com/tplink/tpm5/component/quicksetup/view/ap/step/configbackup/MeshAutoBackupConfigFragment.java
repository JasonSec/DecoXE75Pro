package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.p0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.k0;
import gk.lb;
import sb.c;
import sb.d;

public class MeshAutoBackupConfigFragment extends MeshOnboardingBaseFragment<lb, k0> {

    /* renamed from: r  reason: collision with root package name */
    private c f76648r;

    private void E1(boolean z10) {
        if (this.f77877q != null) {
            ((k0) this.f77872l).s(z10);
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void F1() {
        T t10 = this.f21616j;
        g.x(((lb) t10).f83474g.f22378b, ((lb) t10).f83472e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f76648r == null) {
            this.f76648r = new c();
        }
        if (!this.f76648r.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshAutoBackupConfigFragment", "lambda$initView$0", new Object[]{view}))) {
            E1(true);
        }
    }

    @NonNull
    public static MeshAutoBackupConfigFragment H1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshAutoBackupConfigFragment meshAutoBackupConfigFragment = new MeshAutoBackupConfigFragment();
        meshAutoBackupConfigFragment.setArguments(bundle);
        return meshAutoBackupConfigFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public lb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return lb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((lb) this.f21616j).f83474g.f22378b);
        if (S0()) {
            F1();
        }
        super.g1();
    }

    public boolean m() {
        B1();
        return true;
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.menu_rescan, menu);
        MenuItem findItem = menu.findItem(R.id.rescan);
        findItem.setTitle(R.string.common_skip);
        p0.p(findItem, getString(R.string.common_skip));
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.rescan) {
            E1(false);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public Class<k0> r1() {
        return k0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((lb) this.f21616j).f83473f.setOnClickListener(new a(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
