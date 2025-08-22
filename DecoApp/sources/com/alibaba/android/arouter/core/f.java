package com.alibaba.android.arouter.core;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class f {

    /* renamed from: a  reason: collision with root package name */
    static Map<String, Class<? extends IRouteGroup>> f17275a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    static Map<String, RouteMeta> f17276b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    static Map<Class, IProvider> f17277c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    static Map<String, RouteMeta> f17278d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    static Map<Integer, Class<? extends IInterceptor>> f17279e = new UniqueKeyTreeMap("More than one interceptors use same priority [%s]");

    /* renamed from: f  reason: collision with root package name */
    static List<IInterceptor> f17280f = new ArrayList();

    f() {
    }

    static void a() {
        f17276b.clear();
        f17275a.clear();
        f17277c.clear();
        f17278d.clear();
        f17280f.clear();
        f17279e.clear();
    }
}
