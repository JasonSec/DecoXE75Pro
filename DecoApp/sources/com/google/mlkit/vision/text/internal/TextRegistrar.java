package com.google.mlkit.vision.text.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbn;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.sdkinternal.e;
import com.google.mlkit.common.sdkinternal.j;
import java.util.List;

@KeepForSdk
public class TextRegistrar implements ComponentRegistrar {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f26754a = 0;

    @NonNull
    public final List getComponents() {
        Class<r> cls = r.class;
        return zzbn.zzi(Component.builder(cls).add(Dependency.required((Class<?>) j.class)).factory(u.f26789a).build(), Component.builder(q.class).add(Dependency.required((Class<?>) cls)).add(Dependency.required((Class<?>) e.class)).factory(v.f26790a).build());
    }
}
