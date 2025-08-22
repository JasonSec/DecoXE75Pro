package com.bumptech.glide.load.model;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import com.bumptech.glide.util.m;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

public class h implements c {

    /* renamed from: j  reason: collision with root package name */
    private static final String f19143j = "@#&=*+-_.,:!?()/~'%;$";

    /* renamed from: c  reason: collision with root package name */
    private final i f19144c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final URL f19145d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final String f19146e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f19147f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private URL f19148g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private volatile byte[] f19149h;

    /* renamed from: i  reason: collision with root package name */
    private int f19150i;

    public h(String str) {
        this(str, i.f19152b);
    }

    public h(String str, i iVar) {
        this.f19145d = null;
        this.f19146e = m.b(str);
        this.f19144c = (i) m.d(iVar);
    }

    public h(URL url) {
        this(url, i.f19152b);
    }

    public h(URL url, i iVar) {
        this.f19145d = (URL) m.d(url);
        this.f19146e = null;
        this.f19144c = (i) m.d(iVar);
    }

    private byte[] d() {
        if (this.f19149h == null) {
            this.f19149h = c().getBytes(c.f18634b);
        }
        return this.f19149h;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f19147f)) {
            String str = this.f19146e;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) m.d(this.f19145d)).toString();
            }
            this.f19147f = Uri.encode(str, f19143j);
        }
        return this.f19147f;
    }

    private URL g() throws MalformedURLException {
        if (this.f19148g == null) {
            this.f19148g = new URL(f());
        }
        return this.f19148g;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f19146e;
        return str != null ? str : ((URL) m.d(this.f19145d)).toString();
    }

    public Map<String, String> e() {
        return this.f19144c.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return c().equals(hVar.c()) && this.f19144c.equals(hVar.f19144c);
    }

    public String h() {
        return f();
    }

    public int hashCode() {
        if (this.f19150i == 0) {
            int hashCode = c().hashCode();
            this.f19150i = hashCode;
            this.f19150i = (hashCode * 31) + this.f19144c.hashCode();
        }
        return this.f19150i;
    }

    public URL i() throws MalformedURLException {
        return g();
    }

    public String toString() {
        return c();
    }
}
