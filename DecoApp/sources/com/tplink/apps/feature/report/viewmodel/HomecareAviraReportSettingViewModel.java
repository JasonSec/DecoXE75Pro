package com.tplink.apps.feature.report.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.report.repository.k;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;

@HiltViewModel
public class HomecareAviraReportSettingViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private final k f38994c;

    @Inject
    public HomecareAviraReportSettingViewModel(@NonNull m0 m0Var, k kVar) {
        super(m0Var);
        this.f38994c = kVar;
    }

    public void g() {
        this.f38994c.E().J0();
    }

    public LiveData<Boolean> h() {
        return this.f38994c.H();
    }

    public void i(boolean z10) {
        this.f38994c.s(z10).J0();
    }
}
