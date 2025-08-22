package com.tplink.apps.network.tapo.transport.klap.cookie;

import com.tplink.apps.network.tapo.transport.http.cookie.CookieStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import okhttp3.m;
import okhttp3.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002J\u001c\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011H\u0016J\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0016J\u001c\u0010\n\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\tH\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/network/tapo/transport/klap/cookie/KLAPCookieStore;", "Lcom/tplink/apps/network/tapo/transport/http/cookie/CookieStore;", "", "hostKey", "Ljava/util/ArrayList;", "Lokhttp3/m;", "Lkotlin/collections/ArrayList;", "get", "cookie", "", "remove", "isCookieExpired", "getCookieName", "Lokhttp3/v;", "httpUrl", "Lkotlin/d1;", "add", "", "cookies", "", "getCookies", "removeCache", "shouldAddCookie", "removeAll", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "<init>", "()V", "tapo_release"}, k = 1, mv = {1, 7, 1})
public final class KLAPCookieStore implements CookieStore {
    @NotNull
    private final ConcurrentHashMap<String, m> cookies = new ConcurrentHashMap<>();

    private final ArrayList<m> get(String str) {
        m mVar;
        ArrayList<m> arrayList = new ArrayList<>();
        if (this.cookies.containsKey(str) && (mVar = this.cookies.get(str)) != null) {
            if (isCookieExpired(mVar)) {
                remove(mVar);
            } else {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }

    private final String getCookieName(m mVar) {
        if (mVar == null) {
            return "";
        }
        return mVar.h() + mVar.b();
    }

    private final boolean isCookieExpired(m mVar) {
        return mVar == null || mVar.d() < System.currentTimeMillis();
    }

    private final boolean remove(m mVar) {
        if (mVar == null) {
            return false;
        }
        String cookieName = getCookieName(mVar);
        if (!this.cookies.containsKey(cookieName)) {
            return false;
        }
        this.cookies.remove(cookieName);
        return true;
    }

    public void add(@Nullable v vVar, @Nullable List<m> list) {
        if (list != null) {
            for (m next : list) {
                if (!isCookieExpired(next)) {
                    add(vVar, next);
                }
            }
        }
    }

    public void add(@Nullable v vVar, @Nullable m mVar) {
        if (mVar != null) {
            this.cookies.put(getCookieName(mVar), mVar);
        }
    }

    @NotNull
    public List<m> get(@Nullable v vVar) {
        ArrayList arrayList = new ArrayList();
        Collection<m> values = this.cookies.values();
        f0.o(values, "cookies.values");
        for (m next : values) {
            if (isCookieExpired(next)) {
                remove(next);
            } else {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @NotNull
    public List<m> getCookies() {
        ArrayList arrayList = new ArrayList();
        for (String next : this.cookies.keySet()) {
            f0.o(next, "hostKey");
            arrayList.addAll(get(next));
        }
        return arrayList;
    }

    public boolean remove(@Nullable v vVar, @Nullable m mVar) {
        return remove(mVar);
    }

    public boolean removeAll() {
        this.cookies.clear();
        return true;
    }

    public void removeCache() {
        removeAll();
    }

    public boolean shouldAddCookie() {
        return true;
    }
}
