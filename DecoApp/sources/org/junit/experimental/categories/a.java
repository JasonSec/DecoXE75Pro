package org.junit.experimental.categories;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;
import java.util.List;
import org.junit.runner.FilterFactory;
import org.junit.runner.d;

abstract class a implements FilterFactory {
    a() {
    }

    private List<Class<?>> c(String str) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        for (String a10 : str.split(AppInfo.f17638o)) {
            arrayList.add(org.junit.internal.a.a(a10));
        }
        return arrayList;
    }

    public org.junit.runner.manipulation.a a(d dVar) throws FilterFactory.FilterNotCreatedException {
        try {
            return b(c(dVar.a()));
        } catch (ClassNotFoundException e10) {
            throw new FilterFactory.FilterNotCreatedException(e10);
        }
    }

    /* access modifiers changed from: protected */
    public abstract org.junit.runner.manipulation.a b(List<Class<?>> list);
}
