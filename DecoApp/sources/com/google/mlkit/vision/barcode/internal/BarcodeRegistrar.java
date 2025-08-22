package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcd;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.sdkinternal.e;
import com.google.mlkit.common.sdkinternal.j;
import java.util.List;

@KeepForSdk
public class BarcodeRegistrar implements ComponentRegistrar {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f26623a = 0;

    @NonNull
    public final List getComponents() {
        Class<f> cls = f.class;
        return zzcd.zzh(Component.builder(cls).add(Dependency.required((Class<?>) j.class)).factory(c.f26631a).build(), Component.builder(e.class).add(Dependency.required((Class<?>) cls)).add(Dependency.required((Class<?>) e.class)).factory(d.f26632a).build());
    }
}
