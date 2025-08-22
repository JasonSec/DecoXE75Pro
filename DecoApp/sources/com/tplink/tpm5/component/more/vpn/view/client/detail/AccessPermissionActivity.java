package com.tplink.tpm5.component.more.vpn.view.client.detail;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.adapter.client.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import gk.d;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0005\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010\b\u001a\u00020\u0006H\u0016R\u001b\u0010\u000e\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/detail/AccessPermissionActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lgk/d;", "Landroid/os/Bundle;", "savedInstanceState", "h2", "Lkotlin/d1;", "e2", "finish", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "M", "Lkotlin/p;", "i2", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "mViewModel", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/a;", "P", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/a;", "permissionAdapter", "", "Q", "Ljava/lang/String;", "currentPermission", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class AccessPermissionActivity extends BaseMvvmActivity<d> {
    private static c S;
    @NotNull
    private final p M = r.a(new AccessPermissionActivity$mViewModel$2(this));
    private a P;
    @NotNull
    private String Q = "list";

    private final VPNClientViewModel i2() {
        return (VPNClientViewModel) this.M.getValue();
    }

    /* access modifiers changed from: private */
    public static final void j2(AccessPermissionActivity accessPermissionActivity, View view) {
        if (S == null) {
            S = new c();
        }
        if (!S.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/detail/AccessPermissionActivity", "subscribeViewModel$lambda$0", new Object[]{view}))) {
            f0.p(accessPermissionActivity, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type kotlin.String");
            accessPermissionActivity.Q = (String) tag;
            a aVar = accessPermissionActivity.P;
            if (aVar == null) {
                f0.S("permissionAdapter");
                aVar = null;
            }
            aVar.g(accessPermissionActivity.Q);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        String str;
        ClientAccessBean clientAccess;
        setTitle(R.string.vpn_client_access_permission);
        VPNClientInfoBean f10 = i2().k0().f();
        if (f10 == null || (clientAccess = f10.getClientAccess()) == null || (str = clientAccess.getType()) == null) {
            str = this.Q;
        }
        this.Q = str;
        a aVar = new a(str);
        this.P = aVar;
        aVar.h(new a(this));
        a aVar2 = this.P;
        a aVar3 = null;
        if (aVar2 == null) {
            f0.S("permissionAdapter");
            aVar2 = null;
        }
        aVar2.setHasStableIds(true);
        ((d) J1()).f81163b.setItemAnimator((RecyclerView.ItemAnimator) null);
        RecyclerView recyclerView = ((d) J1()).f81163b;
        a aVar4 = this.P;
        if (aVar4 == null) {
            f0.S("permissionAdapter");
        } else {
            aVar3 = aVar4;
        }
        recyclerView.setAdapter(aVar3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r0 = r0.getClientAccess();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void finish() {
        /*
            r3 = this;
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r0 = r3.i2()
            androidx.lifecycle.LiveData r0 = r0.k0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean) r0
            if (r0 == 0) goto L_0x001b
            com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean r0 = r0.getClientAccess()
            if (r0 == 0) goto L_0x001b
            java.lang.String r0 = r0.getType()
            goto L_0x001c
        L_0x001b:
            r0 = 0
        L_0x001c:
            java.lang.String r1 = r3.Q
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 != 0) goto L_0x0034
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "ACCESS PERMISSION"
            java.lang.String r2 = r3.Q
            r0.putExtra(r1, r2)
            r1 = -1
            r3.setResult(r1, r0)
        L_0x0034:
            super.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.detail.AccessPermissionActivity.finish():void");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: h2 */
    public d t1(@Nullable Bundle bundle) {
        d c10 = d.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
