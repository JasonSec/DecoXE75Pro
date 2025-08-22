package com.google.mlkit.vision.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_common.zzp;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.vision.common.internal.f;
import java.util.List;

@KeepForSdk
public class VisionCommonRegistrar implements ComponentRegistrar {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f26690a = 0;

    @NonNull
    public final List getComponents() {
        return zzp.zzi(Component.builder(f.class).add(Dependency.setOf((Class<?>) f.d.class)).factory(l.f26713a).build());
    }
}
