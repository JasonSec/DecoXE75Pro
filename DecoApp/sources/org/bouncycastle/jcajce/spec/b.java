package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class b implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f99444a;

    /* renamed from: b  reason: collision with root package name */
    private final List<AlgorithmParameterSpec> f99445b;

    public static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public List<String> f99446a = new ArrayList();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public List<AlgorithmParameterSpec> f99447b = new ArrayList();

        public a c(String str) {
            this.f99446a.add(str);
            this.f99447b.add((Object) null);
            return this;
        }

        public a d(String str, AlgorithmParameterSpec algorithmParameterSpec) {
            this.f99446a.add(str);
            this.f99447b.add(algorithmParameterSpec);
            return this;
        }

        public b e() {
            if (!this.f99446a.isEmpty()) {
                return new b(this);
            }
            throw new IllegalStateException("cannot call build with no algorithm names added");
        }
    }

    public b(a aVar) {
        this.f99444a = Collections.unmodifiableList(new ArrayList(aVar.f99446a));
        this.f99445b = Collections.unmodifiableList(new ArrayList(aVar.f99447b));
    }

    public List<String> a() {
        return this.f99444a;
    }

    public List<AlgorithmParameterSpec> b() {
        return this.f99445b;
    }
}
