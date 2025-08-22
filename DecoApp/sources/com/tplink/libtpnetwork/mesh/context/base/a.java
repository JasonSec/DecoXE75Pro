package com.tplink.libtpnetwork.mesh.context.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.network.tmp.y;
import com.tplink.libtpnetwork.mesh.global.r;
import java.util.Map;

public class a implements y {

    /* renamed from: a  reason: collision with root package name */
    private final short f56166a;

    public a(short s10) {
        this.f56166a = s10;
    }

    @NonNull
    public String a() {
        String str = r.f56298ga.get(Short.valueOf(this.f56166a));
        return str != null ? str : super.a();
    }

    public int b() {
        Integer num = r.f56334ja.get(Short.valueOf(this.f56166a));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Nullable
    public Boolean c(short s10) {
        if (r.f56310ha.containsKey(Short.valueOf(this.f56166a))) {
            Map<String, Short> map = r.f56322ia;
            if (map.containsKey(this.f56166a + "" + s10)) {
                return Boolean.TRUE;
            }
        } else {
            Map<String, Short> map2 = r.f56322ia;
            if (map2.containsKey(s10 + "" + this.f56166a)) {
                return null;
            }
        }
        return super.c(s10);
    }

    public long d() {
        return 2;
    }

    public short l() {
        return this.f56166a;
    }
}
