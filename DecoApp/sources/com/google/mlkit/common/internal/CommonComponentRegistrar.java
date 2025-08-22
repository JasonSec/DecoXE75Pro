package com.google.mlkit.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzar;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.model.e;
import com.google.mlkit.common.sdkinternal.b;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.k;
import com.google.mlkit.common.sdkinternal.model.d;
import com.google.mlkit.common.sdkinternal.o;
import j3.a;
import j3.b;
import j3.c;
import j3.f;
import j3.g;
import j3.h;
import java.util.List;

@KeepForSdk
public class CommonComponentRegistrar implements ComponentRegistrar {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f26300a = 0;

    @NonNull
    public final List getComponents() {
        Component<?> component = o.f26490c;
        Class<j> cls = j.class;
        Component<d> build = Component.builder(d.class).add(Dependency.required((Class<?>) cls)).factory(a.f33219a).build();
        Class<k> cls2 = k.class;
        Component<k> build2 = Component.builder(cls2).factory(b.f33220a).build();
        Class<e.a> cls3 = e.a.class;
        Component<e> build3 = Component.builder(e.class).add(Dependency.setOf((Class<?>) cls3)).factory(c.f33221a).build();
        Component<com.google.mlkit.common.sdkinternal.e> build4 = Component.builder(com.google.mlkit.common.sdkinternal.e.class).add(Dependency.requiredProvider((Class<?>) cls2)).factory(j3.d.f33222a).build();
        Class<com.google.mlkit.common.sdkinternal.a> cls4 = com.google.mlkit.common.sdkinternal.a.class;
        Component<com.google.mlkit.common.sdkinternal.a> build5 = Component.builder(cls4).factory(j3.e.f33223a).build();
        Component<b.a> build6 = Component.builder(b.a.class).add(Dependency.required((Class<?>) cls4)).factory(f.f33224a).build();
        Class<com.google.mlkit.common.internal.model.j> cls5 = com.google.mlkit.common.internal.model.j.class;
        return zzar.zzi(component, build, build2, build3, build4, build5, build6, Component.builder(cls5).add(Dependency.required((Class<?>) cls)).factory(g.f33225a).build(), Component.intoSetBuilder(cls3).add(Dependency.requiredProvider((Class<?>) cls5)).factory(h.f33226a).build());
    }
}
