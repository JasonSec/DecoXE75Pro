package com.google.mlkit.vision.text;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.tasks.Task;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.interfaces.Detector;

public interface d extends Detector<b>, OptionalModuleApi {
    @NonNull
    Task<b> K(@NonNull InputImage inputImage);

    @NonNull
    Task<b> L(@NonNull MlImage mlImage);

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void close();
}
