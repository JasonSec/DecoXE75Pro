package com.google.mlkit.vision.barcode;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.tasks.Task;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.interfaces.Detector;
import java.util.List;

public interface a extends Detector<List<Barcode>>, OptionalModuleApi {
    @NonNull
    Task<List<Barcode>> K(@NonNull InputImage inputImage);

    @NonNull
    Task<List<Barcode>> L(@NonNull MlImage mlImage);

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void close();
}
