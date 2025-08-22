package com.tplink.tpm5.component.network.scaffold.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.base.BaseFragment;
import gk.p8;
import t1.c;

public abstract class CardViewFragment<T extends c> extends BaseFragment<p8> {

    /* renamed from: l  reason: collision with root package name */
    protected T f74768l;

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        q1();
    }

    /* access modifiers changed from: protected */
    public abstract T o1(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public p8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        p8 d10 = p8.d(layoutInflater, viewGroup, false);
        this.f74768l = o1(layoutInflater, d10.getRoot(), bundle);
        return d10;
    }

    /* access modifiers changed from: protected */
    public abstract void q1();
}
