package com.tplink.apps.feature.parentalcontrols.onthego.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import b7.b;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.athome.repository.f0;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.data.parentalcontrols.onthego.repository.v0;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.l1;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.z;
import java.util.Date;
import java.util.Objects;
import javax.inject.Inject;
import q4.d;

@HiltViewModel
public class OnTheGoProfileInsightsViewModel extends AtHomeProfileInsightsViewModel {
    private final v0 Y;
    private ProfileSummaryBean Z;

    @Inject
    public OnTheGoProfileInsightsViewModel(@NonNull m0 m0Var, f0 f0Var, d dVar, v0 v0Var) {
        super(m0Var, f0Var, dVar);
        this.Y = v0Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J5(Throwable th2) throws Exception {
        this.I.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K5(Throwable th2) throws Exception {
        this.K.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L5(Throwable th2) throws Exception {
        this.J.n(null);
    }

    public boolean C0() {
        return false;
    }

    public boolean D0() {
        return false;
    }

    public void F4(String str, Date date, boolean z10) {
        if (this.Z == null) {
            this.I.n(null);
            return;
        }
        date.setTime(b.t0(date.getTime()));
        z<ProfileInsights> q10 = this.Y.q(str, this.Z.getTerminalId(), date);
        androidx.lifecycle.f0<ProfileInsights> f0Var = this.I;
        Objects.requireNonNull(f0Var);
        q10.subscribe(new l1(f0Var), new b0(this));
    }

    public boolean H0() {
        return false;
    }

    public ProfileSummaryBean I5() {
        return this.Z;
    }

    public boolean J0() {
        return false;
    }

    public void M5(ProfileSummaryBean profileSummaryBean) {
        this.Z = profileSummaryBean;
    }

    public void N4(String str) {
    }

    public void O4(String str, Date date, Date date2) {
        ProfileSummaryBean profileSummaryBean = this.Z;
        if (profileSummaryBean == null) {
            this.K.n(null);
            return;
        }
        z<ProfileInsights> y10 = this.Y.y(str, profileSummaryBean.getTerminalId(), date, date2);
        androidx.lifecycle.f0<ProfileInsights> f0Var = this.K;
        Objects.requireNonNull(f0Var);
        y10.subscribe(new l1(f0Var), new a0(this));
    }

    public void W4(String str, Date date, Date date2) {
        if (this.Z == null) {
            this.J.n(null);
            return;
        }
        date.setTime(b.t0(date.getTime()));
        date2.setTime(b.t0(date2.getTime()));
        z<ProfileInsights> v10 = this.Y.v(str, this.Z.getTerminalId(), date, date2);
        androidx.lifecycle.f0<ProfileInsights> f0Var = this.J;
        Objects.requireNonNull(f0Var);
        v10.subscribe(new l1(f0Var), new c0(this));
    }

    public boolean d5() {
        return true;
    }

    public boolean g5(Long l10, int i10) {
        return false;
    }

    public boolean h5() {
        return false;
    }

    public boolean m() {
        return true;
    }

    public boolean u0() {
        return false;
    }

    public boolean x0() {
        return false;
    }
}
