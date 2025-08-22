package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;

public abstract class j2<T> extends BaseSavedStateViewModel {
    public j2(@NonNull m0 m0Var) {
        super(m0Var);
    }

    public abstract void g(T t10, ProfileBasicInfoBean profileBasicInfoBean);

    public abstract void h(T t10, boolean z10);

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract boolean l();

    public abstract boolean m();

    public abstract void n(T t10);

    public abstract void o(T t10);

    public abstract void p(T t10);

    public abstract void q();

    public abstract void r(String str, int i10);
}
