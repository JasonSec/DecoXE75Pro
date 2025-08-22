package com.tplink.tpm5.component.more.pair.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.pair.repository.bo.result.PairResult;
import com.tplink.tpm5.component.more.pair.viewmodel.i;
import gk.y4;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import kotlin.d1;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class PairActivity extends BaseActivity {
    boolean Q = false;
    private y4 S;
    private i W;
    private b X;
    private int Y;
    private c Z;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f64119a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus[] r0 = com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f64119a = r0
                com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus r1 = com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus.IDLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f64119a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus r1 = com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus.PAIRING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f64119a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus r1 = com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus.HAD_PAIRED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f64119a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus r1 = com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus.FAIL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.pair.view.PairActivity.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(Boolean bool) {
        if (bool == null) {
            this.S.f86579d.setLoading(true);
            this.S.f86579d.setVisibility(0);
            this.S.f86581f.setVisibility(8);
            return;
        }
        this.S.f86579d.setVisibility(8);
        this.S.f86581f.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(PairResult pairResult) {
        int i10;
        if (pairResult != null) {
            int i11 = a.f64119a[pairResult.getPairStatus().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    this.Y = pairResult.getRemainingTime();
                    if (pairResult.getRemainingTime() > 0) {
                        this.Q = true;
                        G2();
                        return;
                    }
                    this.Q = false;
                    I2();
                    i10 = R.string.pair_timeout_tip;
                } else if (i11 == 3) {
                    this.Q = false;
                    I2();
                    i10 = R.string.common_succeeded;
                } else if (i11 == 4) {
                    this.Q = false;
                    I2();
                    i10 = R.string.common_failed;
                } else {
                    return;
                }
                E2(getString(i10));
                return;
            }
            this.Q = false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String C2() {
        return g.s(this.S.f86584i.getText().toString(), this.S.f86582g.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String D2() {
        return g.s(this.S.f86585j.getText().toString(), this.S.f86583h.getText().toString());
    }

    private void E2(String str) {
        TPSnackBar.p(this.S.getRoot(), str, new d());
    }

    private void F2() {
        H2();
        long j10 = (long) 1000;
        this.X = z.interval(j10, j10, TimeUnit.MILLISECONDS).subscribeOn(io.reactivex.schedulers.b.d()).observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new a(this)).subscribe(new b(this));
    }

    private void G2() {
        F2();
        this.S.f86580e.setInProgress(true);
        this.S.f86580e.setProgressText((int) R.string.pair_pairing);
        this.S.f86580e.setClickable(true);
    }

    private void H2() {
        b bVar = this.X;
        if (bVar != null && !bVar.isDisposed()) {
            this.X.dispose();
        }
    }

    private void I2() {
        H2();
        this.S.f86580e.setInProgress(false);
        this.S.f86580e.setProgressText((int) R.string.pair_pairing);
        this.S.f86580e.setDefaultText((int) R.string.pair_action);
    }

    private void J2() {
        this.W.m().j(this, new e(this));
        this.W.l().j(this, new f(this));
    }

    private void v2() {
        l2(R.string.setting_pair);
        this.S.f86580e.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/pair/view/PairActivity", "lambda$initView$2", new Object[]{view}))) {
            this.S.f86580e.setClickable(true);
            if (this.Q) {
                this.Q = false;
                this.W.x();
                I2();
                return;
            }
            this.Q = true;
            this.W.w();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 x2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(-1);
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(Long l10) throws Exception {
        int i10 = this.Y - 1;
        this.Y = i10;
        if (i10 <= 0) {
            I2();
            this.Q = false;
            this.W.v(0);
            E2(getString(R.string.pair_timeout_tip));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(Long l10) throws Exception {
        TPIndeterminateProgressButton tPIndeterminateProgressButton = this.S.f86580e;
        tPIndeterminateProgressButton.setProgressText((CharSequence) getString(R.string.pair_pairing) + "(" + this.Y + "s)");
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.W = (i) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((FragmentActivity) this)).a(i.class);
        v2();
        J2();
        this.W.k();
        g.g(this.S.f86577b).r(new g(this));
        g.g(this.S.f86578c).r(new h(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        I2();
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        y4 c10 = y4.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
