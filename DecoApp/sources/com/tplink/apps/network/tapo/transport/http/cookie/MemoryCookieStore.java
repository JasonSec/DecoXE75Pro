package com.tplink.apps.network.tapo.transport.http.cookie;

import android.text.TextUtils;
import com.tplink.apps.network.tapo.transport.http.EncryptManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.m;
import okhttp3.v;

public class MemoryCookieStore implements CookieStore {
    private String HOST_NAME_PREFIX;
    private final HashMap<String, ConcurrentHashMap<String, m>> cookies = new HashMap<>();
    private EncryptManager encryptManager;
    private String token;

    public MemoryCookieStore(EncryptManager encryptManager2, String str) {
        this.encryptManager = encryptManager2;
        this.HOST_NAME_PREFIX = str;
    }

    private void checkIfNeedClearAes(m mVar) {
        if (TextUtils.equals(mVar.h(), "TP_SESSIONID") || (TextUtils.isEmpty(mVar.h()) && mVar.h().contains("SESSIONID"))) {
            this.encryptManager.removeAES();
            removeToken();
        }
    }

    private String cookieKey() {
        return this.HOST_NAME_PREFIX;
    }

    private String cookieName(m mVar) {
        if (mVar == null) {
            return null;
        }
        return mVar.h() + mVar.b();
    }

    private List<m> get(String str) {
        ArrayList arrayList = new ArrayList();
        if (this.cookies.containsKey(str)) {
            for (m mVar : this.cookies.get(str).values()) {
                if (isCookieExpired(mVar)) {
                    remove(str, mVar);
                } else {
                    arrayList.add(mVar);
                }
            }
        }
        return arrayList;
    }

    private boolean isCookieExpired(m mVar) {
        return mVar.d() < System.currentTimeMillis();
    }

    private boolean remove(String str, m mVar) {
        String cookieName = cookieName(mVar);
        if (!this.cookies.containsKey(str) || !this.cookies.get(str).containsKey(cookieName)) {
            return false;
        }
        this.cookies.get(str).remove(cookieName);
        checkIfNeedClearAes(mVar);
        return true;
    }

    public void add(v vVar, List<m> list) {
        for (m next : list) {
            if (!isCookieExpired(next)) {
                add(vVar, next);
            }
        }
    }

    public void add(v vVar, m mVar) {
        String cookieName = cookieName(mVar);
        String cookieKey = cookieKey();
        if (!this.cookies.containsKey(cookieKey)) {
            this.cookies.put(cookieKey, new ConcurrentHashMap());
        }
        this.cookies.get(cookieKey).put(cookieName, mVar);
    }

    public List<m> get(v vVar) {
        return get(cookieKey());
    }

    public List<m> getCookies() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.cookies.keySet()) {
            arrayList.addAll(get(str));
        }
        return arrayList;
    }

    public String getToken() {
        return this.token;
    }

    public boolean remove(v vVar, m mVar) {
        return remove(cookieKey(), mVar);
    }

    public boolean removeAll() {
        this.cookies.clear();
        return true;
    }

    public void removeCache() {
        this.encryptManager.removeAES();
        removeAll();
    }

    public void removeToken() {
        this.token = null;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public boolean shouldAddCookie() {
        return this.encryptManager.isAESAvailable();
    }
}
