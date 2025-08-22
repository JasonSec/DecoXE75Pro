package com.tplink.tpm5.component.more.wan.di.factory;

import androidx.fragment.app.Fragment;
import dagger.internal.DaggerGenerated;
import dagger.internal.f;
import sl.a;

@DaggerGenerated
public final class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private final e f70383a;

    b(e eVar) {
        this.f70383a = eVar;
    }

    public static a<a> b(e eVar) {
        return f.a(new b(eVar));
    }

    public d a(Fragment fragment) {
        return this.f70383a.b(fragment);
    }
}
