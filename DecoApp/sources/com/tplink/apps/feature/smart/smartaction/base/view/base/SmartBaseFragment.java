package com.tplink.apps.feature.smart.smartaction.base.view.base;

import com.tplink.apps.architecture.BaseMvvmFragment;
import t1.c;

public abstract class SmartBaseFragment<T extends c> extends BaseMvvmFragment<T> {
    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (!S0()) {
            o1();
        }
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        o1();
    }

    /* access modifiers changed from: protected */
    public abstract void o1();
}
