package com.tplink.tpm5.component.more.workingmode.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.bridgeport.view.BridgePortSwitchFragment;
import com.tplink.tpm5.component.more.workingmode.adapter.d;
import com.tplink.tpm5.component.more.workingmode.bean.WorkingModeItem;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import com.tplink.tpm5.component.more.workingmode.viewmodel.e0;
import gk.c8;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import x2.b;

public class WorkingModeActivity extends BaseActivity<c8> {
    private static final String V1 = "working_mode_reboot_time";

    /* renamed from: y1  reason: collision with root package name */
    private static final String f71985y1 = "is_working_mode_reboot";
    private final List<WorkingModeItem> Q = new ArrayList();
    private d S = null;
    private String W = null;
    private String X = null;
    private MenuItem Y = null;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f71986b1 = false;

    /* renamed from: i1  reason: collision with root package name */
    private c8 f71987i1;

    /* renamed from: v1  reason: collision with root package name */
    private e0 f71988v1 = null;

    /* renamed from: x1  reason: collision with root package name */
    private c f71989x1;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f71990a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.extensions.resource.ResourceStatus[] r0 = com.tplink.apps.extensions.resource.ResourceStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f71990a = r0
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f71990a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.ERROR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f71990a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.workingmode.view.WorkingModeActivity.a.<clinit>():void");
        }
    }

    private void A2(String str, String str2, String str3) {
        new b(this).C(str2, new g0(this, str3)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).n(str).O();
    }

    private void B2() {
        this.f71988v1.j().j(this, new h0(this));
        this.f71988v1.k().j(this, new i0(this));
    }

    private void C2(String str) {
        int i10;
        String str2;
        int i11;
        if (v2(this.W, str)) {
            boolean equals = EnumOperationMode.MODE_MOBILE_5G.getName().equals(str);
            i10 = R.string.common_ok;
            i11 = R.string.working_mode_switch_without_reboot;
            if (equals || EnumOperationMode.MODE_LTE.getName().equals(str)) {
                str2 = getString(R.string.common_placeholder_within_blank, new Object[]{getString(R.string.working_mode_disconnect_ethernet), getString(R.string.working_mode_switch_without_reboot)});
                A2(str2, getString(i10), str);
            }
        } else {
            boolean equals2 = EnumOperationMode.MODE_MOBILE_BRIDGE.getName().equals(this.W);
            i10 = R.string.common_reboot;
            i11 = R.string.working_mode_switch_port_tip;
            if (!equals2 && (EnumOperationMode.MODE_MOBILE_5G.getName().equals(str) || EnumOperationMode.MODE_LTE.getName().equals(str))) {
                str2 = getString(R.string.common_placeholder_within_blank, new Object[]{getString(R.string.working_mode_disconnect_ethernet), getString(R.string.working_mode_switch_port_tip)});
                A2(str2, getString(i10), str);
            }
        }
        str2 = getString(i11);
        A2(str2, getString(i10), str);
    }

    /* access modifiers changed from: private */
    public void D2(k<List<WorkingModeItem>> kVar) {
        if (!O1() || this.Z) {
            int i10 = a.f71990a[kVar.e().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    com.tplink.design.dialog.b.d();
                    nk.b.D(getString(R.string.common_failed), this.f71987i1.getRoot());
                } else if (i10 != 3) {
                    com.tplink.design.dialog.b.d();
                } else {
                    if (!this.f71986b1) {
                        com.tplink.design.dialog.b.d();
                    }
                    this.f71986b1 = false;
                }
            } else if (!kVar.i()) {
                com.tplink.design.dialog.b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            }
            List<WorkingModeItem> c10 = kVar.c();
            if (c10 != null) {
                this.Q.clear();
                for (WorkingModeItem workingModeItem : c10) {
                    this.Q.add(new WorkingModeItem(workingModeItem));
                    if (workingModeItem.m()) {
                        this.W = workingModeItem.d();
                    }
                }
            }
            this.S.notifyDataSetChanged();
        }
    }

    private void s2() {
        BridgePortSwitchFragment.K3(2).show(B0(), BridgePortSwitchFragment.class.getName());
    }

    private void t2() {
        l2(R.string.working_mode_operation_mode);
        d dVar = new d(this.Q, this.f71988v1.o());
        this.S = dVar;
        dVar.setHasStableIds(true);
        this.f71987i1.f80962d.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f71987i1.f80962d.setAdapter(this.S);
        this.S.l(new f0(this));
        if (this.f71988v1.o()) {
            this.f71987i1.f80960b.getRoot().setVisibility(0);
        }
    }

    private boolean u2(String str) {
        return EnumOperationMode.MODE_MOBILE_5G.getName().equals(str) || EnumOperationMode.MODE_LTE.getName().equals(str) || EnumOperationMode.MODE_DSL_MODEM.getName().equals(str);
    }

    private boolean v2(String str, String str2) {
        EnumOperationMode enumOperationMode = EnumOperationMode.MODE_ROUTER;
        return (enumOperationMode.getName().equals(str) && u2(str2)) || (u2(str) && enumOperationMode.getName().equals(str2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.f71989x1 == null) {
            this.f71989x1 = new c();
        }
        if (!this.f71989x1.b(sb.d.b("com/tplink/tpm5/component/more/workingmode/view/WorkingModeActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.f71988v1.o()) {
                onPageReadOnly(this.f71987i1.getRoot());
                return;
            }
            this.X = ((WorkingModeItem) view.getTag()).d();
            MenuItem menuItem = this.Y;
            if (menuItem != null) {
                menuItem.setEnabled(O1());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(String str, DialogInterface dialogInterface, int i10) {
        y2(str);
    }

    private void y2(String str) {
        sk.c k10;
        String str2;
        if (TextUtils.equals(str, "Router")) {
            k10 = sk.c.k();
            str2 = a.c.W2;
        } else {
            if (TextUtils.equals(str, "AP")) {
                k10 = sk.c.k();
                str2 = a.c.X2;
            }
            this.Z = true;
            this.f71988v1.v(str);
        }
        k10.v("CategoryButtonClicks", a.C0470a.f59256z0, str2);
        this.Z = true;
        this.f71988v1.v(str);
    }

    /* access modifiers changed from: private */
    public void z2(WorkingModeResult workingModeResult) {
        if (workingModeResult == null) {
            com.tplink.design.dialog.b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
        } else {
            com.tplink.design.dialog.b.d();
            int rebootTime = workingModeResult.getRebootTime();
            if (rebootTime == -1) {
                nk.b.D(getString(R.string.common_failed), this.f71987i1.getRoot());
            } else if (rebootTime != 0) {
                Intent intent = new Intent(this, MainActivity.class);
                intent.putExtra(f71985y1, true);
                intent.putExtra(V1, workingModeResult.getRebootTime());
                intent.putExtra("working_mode_reboot_set_wan", workingModeResult.isNeedSetWan());
                intent.addFlags(67108864);
                startActivity(intent);
            } else {
                this.f71986b1 = true;
                com.tplink.design.dialog.b.u(this, Integer.valueOf(R.string.common_succeeded), (CharSequence) null);
            }
        }
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.O;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        String str;
        String str2 = this.W;
        if (str2 == null || (str = this.X) == null) {
            return false;
        }
        return !str2.equals(str);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f71988v1 = (e0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(e0.class);
        t2();
        B2();
        this.f71988v1.i();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_apply, menu);
        MenuItem findItem = menu.findItem(R.id.common_apply);
        this.Y = findItem;
        findItem.setEnabled(O1());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_apply) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.libtputility.platform.a.m(this);
        if (this.f71988v1.o()) {
            onPageReadOnly(this.f71987i1.getRoot());
            return false;
        } else if (!this.f71988v1.m() || !EnumOperationMode.MODE_MOBILE_BRIDGE.getName().equals(this.X)) {
            C2(this.X);
            return false;
        } else {
            s2();
            return false;
        }
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: r2 */
    public c8 t1(@androidx.annotation.Nullable Bundle bundle) {
        c8 c10 = c8.c(getLayoutInflater());
        this.f71987i1 = c10;
        return c10;
    }
}
