package com.google.android.material.color;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.android.material.color.utilities.a0;
import com.google.android.material.color.utilities.a6;
import com.google.android.material.color.utilities.z;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<Integer, z> f23389a;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_primary), a6.f23458u);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_primary), a6.f23460w);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_primary_inverse), a6.f23459v);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_primary_container), a6.f23456s);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_primary_container), a6.f23457t);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_secondary), a6.f23463z);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_secondary), a6.A);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_secondary_container), a6.f23461x);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_secondary_container), a6.f23462y);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_tertiary), a6.D);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_tertiary), a6.E);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_tertiary_container), a6.B);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_tertiary_container), a6.C);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_background), a6.f23437b);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_background), a6.f23439c);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_surface), a6.f23441d);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_surface), a6.f23450m);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_surface_variant), a6.f23452o);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_surface_variant), a6.f23453p);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_surface_inverse), a6.f23442e);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_surface_inverse), a6.f23451n);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_surface_bright), a6.f23443f);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_surface_dim), a6.f23444g);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_surface_container), a6.f23447j);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_surface_container_low), a6.f23446i);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_surface_container_high), a6.f23448k);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_surface_container_lowest), a6.f23445h);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_surface_container_highest), a6.f23449l);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_outline), a6.f23454q);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_outline_variant), a6.f23455r);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_error), a6.H);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_error), a6.I);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_error_container), a6.F);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_on_error_container), a6.G);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_control_activated), a6.V);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_control_normal), a6.W);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_control_highlight), a6.X);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_text_primary_inverse), a6.Y);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_text_secondary_and_tertiary_inverse), a6.Z);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_text_secondary_and_tertiary_inverse_disabled), a6.f23438b0);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_text_primary_inverse_disable_only), a6.f23436a0);
        hashMap.put(Integer.valueOf(a.e.material_personalized_color_text_hint_foreground_inverse), a6.f23440c0);
        f23389a = Collections.unmodifiableMap(hashMap);
    }

    private m() {
    }

    @NonNull
    public static Map<Integer, Integer> a(@NonNull a0 a0Var) {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : f23389a.entrySet()) {
            hashMap.put((Integer) next.getKey(), Integer.valueOf(((z) next.getValue()).E(a0Var)));
        }
        return Collections.unmodifiableMap(hashMap);
    }
}
