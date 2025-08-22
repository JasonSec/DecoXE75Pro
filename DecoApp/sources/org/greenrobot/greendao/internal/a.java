package org.greenrobot.greendao.internal;

import hp.b;
import hp.c;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.h;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

public final class a implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final org.greenrobot.greendao.database.a f102693a;

    /* renamed from: b  reason: collision with root package name */
    public final String f102694b;

    /* renamed from: c  reason: collision with root package name */
    public final h[] f102695c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f102696d;

    /* renamed from: e  reason: collision with root package name */
    public final String[] f102697e;

    /* renamed from: f  reason: collision with root package name */
    public final String[] f102698f;

    /* renamed from: g  reason: collision with root package name */
    public final h f102699g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f102700h;

    /* renamed from: i  reason: collision with root package name */
    public final e f102701i;

    /* renamed from: j  reason: collision with root package name */
    private hp.a<?, ?> f102702j;

    public a(org.greenrobot.greendao.database.a aVar, Class<? extends org.greenrobot.greendao.a<?, ?>> cls) {
        this.f102693a = aVar;
        try {
            h hVar = null;
            this.f102694b = (String) cls.getField("TABLENAME").get((Object) null);
            h[] f10 = f(cls);
            this.f102695c = f10;
            this.f102696d = new String[f10.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean z10 = false;
            h hVar2 = null;
            for (int i10 = 0; i10 < f10.length; i10++) {
                h hVar3 = f10[i10];
                String str = hVar3.f102692e;
                this.f102696d[i10] = str;
                if (hVar3.f102691d) {
                    arrayList.add(str);
                    hVar2 = hVar3;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f102698f = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            this.f102697e = strArr;
            hVar = strArr.length == 1 ? hVar2 : hVar;
            this.f102699g = hVar;
            this.f102701i = new e(aVar, this.f102694b, this.f102696d, strArr);
            if (hVar != null) {
                Class<?> cls2 = hVar.f102689b;
                if (cls2.equals(Long.TYPE) || cls2.equals(Long.class) || cls2.equals(Integer.TYPE) || cls2.equals(Integer.class) || cls2.equals(Short.TYPE) || cls2.equals(Short.class) || cls2.equals(Byte.TYPE) || cls2.equals(Byte.class)) {
                    z10 = true;
                }
            }
            this.f102700h = z10;
        } catch (Exception e10) {
            throw new DaoException("Could not init DAOConfig", e10);
        }
    }

    public a(a aVar) {
        this.f102693a = aVar.f102693a;
        this.f102694b = aVar.f102694b;
        this.f102695c = aVar.f102695c;
        this.f102696d = aVar.f102696d;
        this.f102697e = aVar.f102697e;
        this.f102698f = aVar.f102698f;
        this.f102699g = aVar.f102699g;
        this.f102701i = aVar.f102701i;
        this.f102700h = aVar.f102700h;
    }

    private static h[] f(Class<? extends org.greenrobot.greendao.a<?, ?>> cls) throws ClassNotFoundException, IllegalArgumentException, IllegalAccessException {
        Field[] declaredFields = Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get((Object) null);
                if (obj instanceof h) {
                    arrayList.add((h) obj);
                }
            }
        }
        h[] hVarArr = new h[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            h hVar = (h) it2.next();
            int i10 = hVar.f102688a;
            if (hVarArr[i10] == null) {
                hVarArr[i10] = hVar;
            } else {
                throw new DaoException("Duplicate property ordinals");
            }
        }
        return hVarArr;
    }

    public void a() {
        hp.a<?, ?> aVar = this.f102702j;
        if (aVar != null) {
            aVar.clear();
        }
    }

    /* renamed from: b */
    public a clone() {
        return new a(this);
    }

    public hp.a<?, ?> d() {
        return this.f102702j;
    }

    public void e(IdentityScopeType identityScopeType) {
        hp.a<?, ?> bVar;
        if (identityScopeType == IdentityScopeType.None) {
            bVar = null;
        } else if (identityScopeType == IdentityScopeType.Session) {
            bVar = this.f102700h ? new b<>() : new c<>();
        } else {
            throw new IllegalArgumentException("Unsupported type: " + identityScopeType);
        }
        this.f102702j = bVar;
    }

    public void g(hp.a<?, ?> aVar) {
        this.f102702j = aVar;
    }
}
