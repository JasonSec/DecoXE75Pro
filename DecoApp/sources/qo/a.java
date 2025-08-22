package qo;

import java.util.Map;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.util.c;

public interface a {
    public static final String Ba = "threadLocalEcImplicitlyCa";
    public static final String Ca = "ecImplicitlyCa";
    public static final String Da = "threadLocalDhDefaultParams";
    public static final String Ea = "DhDefaultParams";
    public static final String Fa = "acceptableEcCurves";
    public static final String Ga = "additionalEcParameters";

    void addAlgorithm(String str, String str2);

    void addAlgorithm(String str, y yVar, String str2);

    void addAttributes(String str, Map<String, String> map);

    void addKeyInfoConverter(y yVar, c cVar);

    c getKeyInfoConverter(y yVar);

    boolean hasAlgorithm(String str, String str2);

    void setParameter(String str, Object obj);
}
