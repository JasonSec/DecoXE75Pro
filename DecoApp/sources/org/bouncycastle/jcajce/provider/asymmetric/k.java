package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.util.b;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private static final String f99015a = "org.bouncycastle.jcajce.provider.asymmetric.ies.";

    public static class a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("AlgorithmParameters.IES", "org.bouncycastle.jcajce.provider.asymmetric.ies.AlgorithmParametersSpi");
            aVar.addAlgorithm("AlgorithmParameters.ECIES", "org.bouncycastle.jcajce.provider.asymmetric.ies.AlgorithmParametersSpi");
        }
    }
}
