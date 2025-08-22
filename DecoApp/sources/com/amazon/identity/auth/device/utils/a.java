package com.amazon.identity.auth.device.utils;

import com.amazon.identity.auth.device.api.authorization.Region;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17959a = "com.amazon.identity.auth.device.utils.a";

    /* renamed from: b  reason: collision with root package name */
    private static Region f17960b = Region.AUTO;

    public static synchronized Region a() {
        Region region;
        synchronized (a.class) {
            region = f17960b;
        }
        return region;
    }

    public static synchronized void b(Region region) {
        synchronized (a.class) {
            f17960b = region;
            String str = f17959a;
            com.amazon.identity.auth.map.device.utils.a.g(str, "App Region overwritten : " + f17960b.toString());
        }
    }
}
