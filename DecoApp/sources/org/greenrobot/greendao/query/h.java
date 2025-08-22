package org.greenrobot.greendao.query;

import org.greenrobot.greendao.a;

public class h<SRC, DST> {

    /* renamed from: a  reason: collision with root package name */
    final String f102743a;

    /* renamed from: b  reason: collision with root package name */
    final a<DST, ?> f102744b;

    /* renamed from: c  reason: collision with root package name */
    final org.greenrobot.greendao.h f102745c;

    /* renamed from: d  reason: collision with root package name */
    final org.greenrobot.greendao.h f102746d;

    /* renamed from: e  reason: collision with root package name */
    final String f102747e;

    /* renamed from: f  reason: collision with root package name */
    final l<DST> f102748f;

    public h(String str, org.greenrobot.greendao.h hVar, a<DST, ?> aVar, org.greenrobot.greendao.h hVar2, String str2) {
        this.f102743a = str;
        this.f102745c = hVar;
        this.f102744b = aVar;
        this.f102746d = hVar2;
        this.f102747e = str2;
        this.f102748f = new l<>(aVar, str2);
    }

    public m a(m mVar, m mVar2, m... mVarArr) {
        return this.f102748f.f(" AND ", mVar, mVar2, mVarArr);
    }

    public String b() {
        return this.f102747e;
    }

    public m c(m mVar, m mVar2, m... mVarArr) {
        return this.f102748f.f(" OR ", mVar, mVar2, mVarArr);
    }

    public h<SRC, DST> d(m mVar, m... mVarArr) {
        this.f102748f.a(mVar, mVarArr);
        return this;
    }

    public h<SRC, DST> e(m mVar, m mVar2, m... mVarArr) {
        this.f102748f.a(c(mVar, mVar2, mVarArr), new m[0]);
        return this;
    }
}
