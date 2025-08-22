package com.tplink.tpm5.component.account.guide.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.guide.view.step.biometric.BiometricGuideFragment;
import com.tplink.tpm5.component.account.guide.view.step.security.LoginSecurityGuideFragment;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import gk.w4;
import java.util.ArrayList;
import java.util.List;

public class LoginGuideContainerActivity extends BaseMvvmActivity<w4> implements a {
    public static final String Q = "PAGE_BIOMETRIC_SWITCH_GUIDE";
    public static final String S = "PAGE_BIOMETRIC_GUIDE";
    public static final String W = "PAGE_MFA_GUIDE";
    private final List<String> M = new ArrayList();
    private String P;

    @Nullable
    private String h2() {
        int indexOf;
        int i10;
        String str = this.P;
        if (str == null || (indexOf = this.M.indexOf(str)) < 0 || (i10 = indexOf + 1) >= this.M.size()) {
            return null;
        }
        return this.M.get(i10);
    }

    @Nullable
    private String i2() {
        int indexOf;
        String str = this.P;
        if (str == null || (indexOf = this.M.indexOf(str)) <= 0) {
            return null;
        }
        return this.M.get(indexOf - 1);
    }

    private void j2() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(67108864);
        if (getIntent() != null) {
            if (getIntent().getExtras() != null) {
                intent.putExtras(getIntent().getExtras());
            }
            if (getIntent().getData() != null) {
                intent.setData(getIntent().getData());
            }
        }
        startActivity(intent);
        finish();
    }

    private void k2() {
        this.M.clear();
        if (getIntent() != null) {
            if (getIntent().getBooleanExtra(Q, false)) {
                getIntent().removeExtra(Q);
                this.M.add(Q);
            }
            if (getIntent().getBooleanExtra(S, false)) {
                getIntent().removeExtra(S);
                this.M.add(S);
            }
            if (getIntent().getBooleanExtra(W, false)) {
                getIntent().removeExtra(W);
                this.M.add(W);
            }
        }
    }

    private void l2(@NonNull String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -181394747:
                if (str.equals(S)) {
                    c10 = 0;
                    break;
                }
                break;
            case 612829173:
                if (str.equals(W)) {
                    c10 = 1;
                    break;
                }
                break;
            case 781988360:
                if (str.equals(Q)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                m2(true);
                return;
            case 1:
                n2(new LoginSecurityGuideFragment());
                return;
            case 2:
                m2(false);
                return;
            default:
                X();
                return;
        }
    }

    private void m2(boolean z10) {
        n2(BiometricGuideFragment.X1(z10));
    }

    private void n2(Fragment fragment) {
        f0 u10 = B0().u();
        u10.M(R.anim.slide_in, 0);
        u10.D(R.id.fragment_content_view, fragment, fragment.getClass().getSimpleName());
        u10.r();
    }

    private void o2() {
        String str = this.M.get(0);
        this.P = str;
        l2(str);
    }

    public String K() {
        return this.P;
    }

    public void X() {
        String h22 = h2();
        this.P = h22;
        if (h22 != null) {
            l2(h22);
        } else {
            j2();
        }
    }

    public List<String> b() {
        return this.M;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        k2();
        if (this.M.isEmpty()) {
            j2();
        } else {
            o2();
        }
    }

    public void g0() {
        String i22 = i2();
        this.P = i22;
        if (i22 != null) {
            l2(i22);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: g2 */
    public w4 t1(@Nullable Bundle bundle) {
        return w4.c(getLayoutInflater());
    }

    public void i(@NonNull TPModalBottomSheet tPModalBottomSheet, String str) {
        tPModalBottomSheet.show(B0(), str);
    }

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
    }
}
