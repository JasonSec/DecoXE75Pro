package com.tplink.tpm5.component.more.wan.di.factory;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.assisted.AssistedFactory;

@AssistedFactory
public interface a extends z {
    @NonNull
    d a(@NonNull Fragment fragment);
}
