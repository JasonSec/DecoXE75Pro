package com.tplink.apps.feature.ecomode.general.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import s4.a;

@HiltViewModel
public class EcoModeGeneralCardViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private final a f31244c;

    @Inject
    public EcoModeGeneralCardViewModel(m0 m0Var, a aVar) {
        super(m0Var);
        this.f31244c = aVar;
    }

    public LiveData<String> g() {
        return this.f31244c.e();
    }

    public void h(boolean z10) {
        this.f31244c.h(z10);
    }
}
