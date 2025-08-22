package org.greenrobot.greendao.test;

import org.greenrobot.greendao.a;

public abstract class e<D extends a<T, String>, T> extends d<D, T, String> {
    public e(Class<D> cls) {
        super(cls);
    }

    /* access modifiers changed from: protected */
    /* renamed from: J */
    public String m() {
        int nextInt = this.f102850a.nextInt(30) + 1;
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < nextInt; i10++) {
            sb2.append((char) (this.f102850a.nextInt(25) + 97));
        }
        return sb2.toString();
    }
}
