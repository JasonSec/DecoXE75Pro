package com.google.android.datatransport.runtime.backends;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
class k implements e {

    /* renamed from: d  reason: collision with root package name */
    private static final String f21109d = "BackendRegistry";

    /* renamed from: e  reason: collision with root package name */
    private static final String f21110e = "backend:";

    /* renamed from: a  reason: collision with root package name */
    private final a f21111a;

    /* renamed from: b  reason: collision with root package name */
    private final i f21112b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, m> f21113c;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Context f21114a;

        /* renamed from: b  reason: collision with root package name */
        private Map<String, String> f21115b = null;

        a(Context context) {
            this.f21114a = context;
        }

        private Map<String, String> a(Context context) {
            Bundle d10 = d(context);
            if (d10 == null) {
                Log.w(k.f21109d, "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.emptyMap();
            }
            HashMap hashMap = new HashMap();
            for (String next : d10.keySet()) {
                Object obj = d10.get(next);
                if ((obj instanceof String) && next.startsWith(k.f21110e)) {
                    for (String trim : ((String) obj).split(AppInfo.f17638o, -1)) {
                        String trim2 = trim.trim();
                        if (!trim2.isEmpty()) {
                            hashMap.put(trim2, next.substring(8));
                        }
                    }
                }
            }
            return hashMap;
        }

        private Map<String, String> c() {
            if (this.f21115b == null) {
                this.f21115b = a(this.f21114a);
            }
            return this.f21115b;
        }

        private static Bundle d(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w(k.f21109d, "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w(k.f21109d, "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w(k.f21109d, "Application info not found.");
                return null;
            }
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public d b(String str) {
            String str2;
            String str3;
            String str4 = c().get(str);
            if (str4 == null) {
                return null;
            }
            try {
                return (d) Class.forName(str4).asSubclass(d.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException e10) {
                e = e10;
                str2 = String.format("Class %s is not found.", new Object[]{str4});
                Log.w(k.f21109d, str2, e);
                return null;
            } catch (IllegalAccessException e11) {
                e = e11;
                str2 = String.format("Could not instantiate %s.", new Object[]{str4});
                Log.w(k.f21109d, str2, e);
                return null;
            } catch (InstantiationException e12) {
                e = e12;
                str2 = String.format("Could not instantiate %s.", new Object[]{str4});
                Log.w(k.f21109d, str2, e);
                return null;
            } catch (NoSuchMethodException e13) {
                e = e13;
                str3 = String.format("Could not instantiate %s", new Object[]{str4});
                Log.w(k.f21109d, str3, e);
                return null;
            } catch (InvocationTargetException e14) {
                e = e14;
                str3 = String.format("Could not instantiate %s", new Object[]{str4});
                Log.w(k.f21109d, str3, e);
                return null;
            }
        }
    }

    @Inject
    k(Context context, i iVar) {
        this(new a(context), iVar);
    }

    k(a aVar, i iVar) {
        this.f21113c = new HashMap();
        this.f21111a = aVar;
        this.f21112b = iVar;
    }

    @Nullable
    public synchronized m get(String str) {
        if (this.f21113c.containsKey(str)) {
            return this.f21113c.get(str);
        }
        d b10 = this.f21111a.b(str);
        if (b10 == null) {
            return null;
        }
        m create = b10.create(this.f21112b.a(str));
        this.f21113c.put(str, create);
        return create;
    }
}
