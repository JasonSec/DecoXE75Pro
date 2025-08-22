package com.tplink.tpm5.component.more.scaffold.bean;

import androidx.annotation.NonNull;
import com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule;
import java.util.Map;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f64747a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<MoreFunctionComponent, SearchModule> f64748b;

    public a(boolean z10, @NonNull Map<MoreFunctionComponent, SearchModule> map) {
        this.f64747a = z10;
        this.f64748b = map;
    }

    @NonNull
    public Map<MoreFunctionComponent, SearchModule> a() {
        return this.f64748b;
    }

    public boolean b() {
        return this.f64747a;
    }
}
