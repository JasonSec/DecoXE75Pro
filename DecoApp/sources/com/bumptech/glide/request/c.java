package com.bumptech.glide.request;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.target.p;

@Deprecated
public abstract class c<ResourceT> implements g<ResourceT> {
    public void a(Object obj) {
    }

    public abstract boolean d(ResourceT resourcet, Object obj, p<ResourceT> pVar, DataSource dataSource, boolean z10, boolean z11);
}
