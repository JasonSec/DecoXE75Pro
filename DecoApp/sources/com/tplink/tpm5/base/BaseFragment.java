package com.tplink.tpm5.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import g7.b;
import t1.c;

public abstract class BaseFragment<T extends c> extends BaseMvvmFragment<T> {

    /* renamed from: j  reason: collision with root package name */
    protected T f21616j;

    /* renamed from: k  reason: collision with root package name */
    protected b f21617k;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f21617k = J0();
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f21616j = this.f28066b;
        return onCreateView;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f21616j = null;
        b bVar = this.f21617k;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages((Object) null);
        }
    }
}
