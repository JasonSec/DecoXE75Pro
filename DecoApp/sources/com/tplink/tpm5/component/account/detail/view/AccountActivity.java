package com.tplink.tpm5.component.account.detail.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.tplink.apps.design.media.c;
import com.tplink.apps.design.media.l;
import com.tplink.apps.network.manager.exception.LoginErrResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.design.extentions.f;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.biometric.view.BiometricSettingActivity;
import com.tplink.tpm5.component.account.login.view.AccountPasswordResetActivity;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.account.security.view.LoginSecurityActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import ej.b;
import gk.e;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import mf.s;
import sb.c;
import sb.d;

public class AccountActivity extends BaseActivity<e> {
    private static final int Z = 0;

    /* renamed from: b1  reason: collision with root package name */
    private static final int f58377b1 = 1;
    private e Q;
    private s S = null;
    private DialogInterface W;
    /* access modifiers changed from: private */
    public TPTextField X;
    private c Y;

    class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String[] f58378a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f58379b;

        a(String[] strArr, androidx.appcompat.app.c cVar) {
            this.f58378a = strArr;
            this.f58379b = cVar;
        }

        public void afterTextChanged(Editable editable) {
            if (AccountActivity.this.w3(editable.toString()) && editable.toString().length() <= 64) {
                this.f58378a[0] = editable.toString();
                this.f58379b.l(-1).setEnabled(true);
            } else if (editable.toString().length() > 64) {
                this.f58379b.l(-1).setEnabled(false);
                AccountActivity.this.X.setError((CharSequence) AccountActivity.this.getString(R.string.account_nickname_length_64));
                return;
            } else {
                this.f58379b.l(-1).setEnabled(false);
            }
            AccountActivity.this.X.setError((CharSequence) null);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void N2() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59171n, a.c.f59363f2);
        K1(AccountPasswordResetActivity.class);
    }

    /* access modifiers changed from: private */
    public void O2(Boolean bool) {
        TPSingleLineItemView tPSingleLineItemView;
        int i10;
        if (bool == null || !bool.booleanValue()) {
            tPSingleLineItemView = this.Q.f81467f;
            i10 = 8;
        } else {
            tPSingleLineItemView = this.Q.f81467f;
            i10 = 0;
        }
        tPSingleLineItemView.setVisibility(i10);
    }

    private void P2() {
        TCAccountBean f10 = this.S.n().f();
        if (f10 != null) {
            String avatarUrl = f10.getAvatarUrl();
            ((k) ((k) ((k) (avatarUrl != null ? com.bumptech.glide.c.H(this).r(avatarUrl) : com.bumptech.glide.c.H(this).p(Integer.valueOf(R.drawable.svg_user_icon_default))).z0(com.tplink.libtputility.platform.a.b(this, 40.0f))).k()).C0(this.Q.f81464c.getEndIcon().getDrawable())).u1(this.Q.f81464c.getEndIcon());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/account/detail/view/AccountActivity", "lambda$bindView$0", new Object[]{view}))) {
            n3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/account/detail/view/AccountActivity", "lambda$bindView$1", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59109e0, a.c.f59423p2);
            o3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/account/detail/view/AccountActivity", "lambda$bindView$2", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59109e0, a.c.f59435r2);
            K1(AccountChangePasswordActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/account/detail/view/AccountActivity", "lambda$bindView$3", new Object[]{view}))) {
            K1(LoginSecurityActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/account/detail/view/AccountActivity", "lambda$bindView$4", new Object[]{view}))) {
            K1(BiometricSettingActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/account/detail/view/AccountActivity", "lambda$bindView$5", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59109e0, a.c.f59441s2);
            p3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(Uri uri) {
        this.S.I(uri, (Matrix) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(DialogInterface dialogInterface, int i10) {
        N2();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(androidx.appcompat.app.c cVar, int i10) {
        if (i10 == 0) {
            v3();
        } else if (i10 == 1) {
            i3();
        }
        cVar.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(List list, List list2, androidx.appcompat.app.c cVar) {
        RecyclerView recyclerView = (RecyclerView) cVar.findViewById(R.id.vpn_type_rv);
        if (recyclerView != null) {
            b bVar = new b(list, list2);
            bVar.i(new s(this, cVar));
            recyclerView.setAdapter(bVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(String[] strArr, DialogInterface dialogInterface, int i10) {
        this.X.setLoadingEnable(true);
        this.X.setLoading(true);
        this.S.m(strArr[0]);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(String[] strArr, androidx.appcompat.app.c cVar) {
        this.W = cVar;
        TPTextField tPTextField = (TPTextField) cVar.findViewById(R.id.password_et);
        this.X = tPTextField;
        if (tPTextField != null) {
            tPTextField.setFocusable(true);
            this.X.requestFocus();
            this.X.setText(this.Q.f81470i.getContent().getText().toString());
            EditText editText = this.X.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(this.X.getText().length());
            com.tplink.libtputility.platform.a.u(this, cVar);
            this.X.addTextChangedListener(new a(strArr, cVar));
            TextView textView = (TextView) cVar.findViewById(R.id.alertTitle);
            if (textView != null) {
                g.g(textView).t();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.S.G();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(File file) {
        this.S.J(file);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3() {
        this.S.setCameraPermissionApply();
    }

    private void i3() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59109e0, a.c.f59429q2);
        new c.a(this).f(new w(this)).a();
    }

    /* access modifiers changed from: private */
    public void j3(TCAccountBean tCAccountBean) {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        int lastIndexOf;
        if (tCAccountBean != null) {
            String nickName = tCAccountBean.getNickName();
            if (TextUtils.isEmpty(nickName)) {
                nickName = tCAccountBean.getUserName();
            }
            if (TextUtils.isEmpty(nickName)) {
                nickName = tCAccountBean.getCloudUserName();
            }
            if (!TextUtils.isEmpty(nickName) && TextUtils.isEmpty(tCAccountBean.getNickName()) && (lastIndexOf = nickName.lastIndexOf(64)) != -1) {
                nickName = nickName.substring(0, lastIndexOf);
            }
            this.Q.f81470i.setContentText(nickName);
            if (!TextUtils.isEmpty(tCAccountBean.getEmail())) {
                tPTwoLineItemView = this.Q.f81465d;
                str = tCAccountBean.getEmail();
            } else {
                tPTwoLineItemView = this.Q.f81465d;
                str = tCAccountBean.getCloudUserName();
            }
            tPTwoLineItemView.setContentText(str);
            String avatarUrl = tCAccountBean.getAvatarUrl();
            ((k) ((k) ((k) (avatarUrl != null ? com.bumptech.glide.c.H(this).r(avatarUrl) : com.bumptech.glide.c.H(this).p(Integer.valueOf(R.drawable.svg_user_icon_default))).z0(com.tplink.libtputility.platform.a.b(this, 40.0f))).k()).C0(this.Q.f81464c.getEndIcon().getDrawable())).u1(this.Q.f81464c.getEndIcon());
        }
    }

    private void k3(int i10) {
        new x2.b(this).n(getString(R.string.login_cloud_v2_account_lock_tip, new Object[]{Integer.valueOf(i10)})).B(R.string.login_forget_psw_notice, new n(this)).d(false).r(R.string.common_ok, new o()).O();
    }

    private void l3() {
        LoginErrResult p10 = this.S.p();
        if (p10.getRemainAttempts() == 0) {
            k3(p10.getLockedMinute());
        } else if (p10.getFailedAttempts() > 3) {
            t3(p10.getRemainAttempts(), p10.getFailedAttempts(), p10.getLockedMinute());
        } else {
            nk.b.D(getString(R.string.wireless_psw_invalid), this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public void m3(s.a aVar) {
        if (aVar == null) {
            com.tplink.design.dialog.b.d();
            nk.b.D(getString(R.string.account_upload_avatar_failed), this.Q.getRoot());
            return;
        }
        int a10 = aVar.a();
        if (a10 == -1) {
            ((k) ((k) ((k) com.bumptech.glide.c.H(this).l(aVar.b()).z0(com.tplink.libtputility.platform.a.b(this, 40.0f))).k()).C0(this.Q.f81464c.getEndIcon().getDrawable())).u1(this.Q.f81464c.getEndIcon());
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
        } else if (a10 != 0) {
            com.tplink.design.dialog.b.d();
            nk.b.D(getString(R.string.account_upload_avatar_failed), this.Q.getRoot());
            P2();
        } else {
            com.tplink.design.dialog.b.u(this, Integer.valueOf(R.string.account_change_pwd_successful), (CharSequence) null);
        }
    }

    private void n3() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(getString(R.string.device_take_photo));
        arrayList2.add(0);
        arrayList.add(getString(R.string.device_select_album));
        arrayList2.add(1);
        f.o(new x2.b(this).L(R.layout.layout_vpn_type_select), new p(this, arrayList, arrayList2));
    }

    private void o3() {
        String[] strArr = {""};
        x2.b bVar = new x2.b(this);
        bVar.J(R.string.common_name).L(R.layout.dialog_account_nickname_edit).B(R.string.common_ok, new a(this, strArr)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null);
        f.o(bVar, new l(this, strArr)).l(-1).setEnabled(false);
    }

    private void p3() {
        new x2.b(this).m(R.string.account_logout_notice).r(R.string.common_cancel, new q()).B(R.string.common_logout, new r(this)).O();
    }

    /* access modifiers changed from: private */
    public void q3(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.d();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(32768);
        startActivity(intent);
        p.t().o0(a.d.f59540j);
        finish();
    }

    /* access modifiers changed from: private */
    public void r3(Integer num) {
        int i10;
        if (num == null) {
            this.X.setLoading(false);
            i10 = R.string.account_update_nickname_cloud_failed;
        } else {
            int intValue = num.intValue();
            if (intValue == 0) {
                this.X.setLoading(false);
                this.W.dismiss();
                return;
            } else if (intValue == 1) {
                this.X.setLoading(false);
                i10 = R.string.account_update_nickname_modify_failed;
            } else {
                return;
            }
        }
        nk.b.D(getString(i10), this.Q.getRoot());
    }

    /* access modifiers changed from: private */
    public void s3(Integer num) {
        if (num == null) {
            com.tplink.libtputility.platform.a.m(this);
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.d();
        int intValue = num.intValue();
        if (intValue == -20661 || intValue == -20601) {
            if (this.S.p() != null) {
                l3();
            }
        } else if (intValue != 0) {
            nk.b.D(getString(R.string.wireless_psw_invalid), this.Q.getRoot());
        } else {
            K1(AccountChangePasswordActivity.class);
        }
    }

    private void t3(int i10, int i11, int i12) {
        x2.b bVar = new x2.b(this);
        bVar.n(getString(R.string.login_cloud_password_input_attempts_remaining_tip, new Object[]{Integer.valueOf(i10)}) + "\n" + getString(R.string.login_cloud_password_input_attempts_tip, new Object[]{Integer.valueOf(i11 + i10), Integer.valueOf(i12)})).d(false).B(R.string.common_ok, new t()).O();
    }

    private void u3() {
        this.S.n().j(this, new g(this));
        this.S.u().j(this, new h(this));
        this.S.o().j(this, new i(this));
        this.S.q().j(this, new j(this));
        this.S.t().j(this, new k(this));
        this.S.r().j(this, new m(this));
    }

    private void v3() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59109e0, a.c.f59429q2);
        new l.a(this).b(this.S.isFirstTimeApplyCameraPermission()).d(new u(this)).a(getString(R.string.account_upload_avatar_failed)).f(new v(this)).h();
    }

    /* access modifiers changed from: private */
    public boolean w3(CharSequence charSequence) {
        return !TextUtils.isEmpty(charSequence) && !charSequence.equals(this.Q.f81470i.getContent().getText().toString());
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59528h;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        s sVar = (s) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(s.class);
        this.S = sVar;
        sVar.H();
        this.S.s();
        u3();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        e c10 = e.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.common_account);
        this.Q.f81464c.setOnClickListener(new x(this));
        this.Q.f81464c.getEndIcon().setVisibility(0);
        this.Q.f81470i.setOnClickListener(new b(this));
        this.Q.f81465d.getContent().setTextDirection(2);
        this.Q.f81471j.setOnClickListener(new c(this));
        this.Q.f81467f.setOnClickListener(new d(this));
        this.Q.f81463b.setVisibility(0);
        this.Q.f81463b.setOnClickListener(new e(this));
        this.Q.f81469h.setOnClickListener(new f(this));
    }
}
