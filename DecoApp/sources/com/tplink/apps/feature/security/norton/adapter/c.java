package com.tplink.apps.feature.security.norton.adapter;

import android.view.View;
import com.tplink.apps.data.security.norton.model.NetworkEncryption;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NortonRiskEncryptionIndicatorAdapter f39672a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkEncryption f39673b;

    public /* synthetic */ c(NortonRiskEncryptionIndicatorAdapter nortonRiskEncryptionIndicatorAdapter, NetworkEncryption networkEncryption) {
        this.f39672a = nortonRiskEncryptionIndicatorAdapter;
        this.f39673b = networkEncryption;
    }

    public final void onClick(View view) {
        NortonRiskEncryptionIndicatorAdapter.i(this.f39672a, this.f39673b, view);
    }
}
