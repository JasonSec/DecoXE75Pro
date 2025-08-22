package org.junit.validator;

import java.util.Collections;
import java.util.List;
import org.junit.runners.model.i;

public class d implements e {

    /* renamed from: a  reason: collision with root package name */
    private static final List<Exception> f103474a = Collections.emptyList();

    public List<Exception> a(i iVar) {
        if (iVar.p()) {
            return f103474a;
        }
        return Collections.singletonList(new Exception("The class " + iVar.k() + " is not public."));
    }
}
