package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.x;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.jcajce.provider.asymmetric.util.l;
import org.bouncycastle.jcajce.provider.asymmetric.util.m;
import org.bouncycastle.util.Strings;
import to.g;

public class BCRSAPrivateKey implements RSAPrivateKey, g {
    private static BigInteger ZERO = BigInteger.valueOf(0);
    static final long serialVersionUID = 5110188922551353628L;
    protected transient b algorithmIdentifier;
    private byte[] algorithmIdentifierEnc;
    protected transient m attrCarrier = new m();
    protected BigInteger modulus;
    protected BigInteger privateExponent;
    protected transient e2 rsaPrivateKey;

    BCRSAPrivateKey(RSAPrivateKey rSAPrivateKey) {
        b bVar = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(bVar);
        this.algorithmIdentifier = bVar;
        this.modulus = rSAPrivateKey.getModulus();
        this.privateExponent = rSAPrivateKey.getPrivateExponent();
        this.rsaPrivateKey = new e2(true, this.modulus, this.privateExponent);
    }

    BCRSAPrivateKey(RSAPrivateKeySpec rSAPrivateKeySpec) {
        b bVar = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(bVar);
        this.algorithmIdentifier = bVar;
        this.modulus = rSAPrivateKeySpec.getModulus();
        this.privateExponent = rSAPrivateKeySpec.getPrivateExponent();
        this.rsaPrivateKey = new e2(true, this.modulus, this.privateExponent);
    }

    BCRSAPrivateKey(b bVar, x xVar) {
        b bVar2 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(bVar2);
        this.algorithmIdentifier = bVar2;
        this.algorithmIdentifier = bVar;
        this.algorithmIdentifierEnc = getEncoding(bVar);
        this.modulus = xVar.T();
        this.privateExponent = xVar.X();
        this.rsaPrivateKey = new e2(true, this.modulus, this.privateExponent);
    }

    BCRSAPrivateKey(b bVar, e2 e2Var) {
        b bVar2 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(bVar2);
        this.algorithmIdentifier = bVar2;
        this.algorithmIdentifier = bVar;
        this.algorithmIdentifierEnc = getEncoding(bVar);
        this.modulus = e2Var.g();
        this.privateExponent = e2Var.f();
        this.rsaPrivateKey = e2Var;
    }

    BCRSAPrivateKey(e2 e2Var) {
        b bVar = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(bVar);
        this.algorithmIdentifier = bVar;
        this.modulus = e2Var.g();
        this.privateExponent = e2Var.f();
        this.rsaPrivateKey = e2Var;
    }

    private static byte[] getEncoding(b bVar) {
        try {
            return bVar.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        if (this.algorithmIdentifierEnc == null) {
            this.algorithmIdentifierEnc = getEncoding(BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER);
        }
        this.algorithmIdentifier = b.K(this.algorithmIdentifierEnc);
        this.attrCarrier = new m();
        this.rsaPrivateKey = new e2(true, this.modulus, this.privateExponent);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    /* access modifiers changed from: package-private */
    public e2 engineGetKeyParameters() {
        return this.rsaPrivateKey;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RSAPrivateKey)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) obj;
        return getModulus().equals(rSAPrivateKey.getModulus()) && getPrivateExponent().equals(rSAPrivateKey.getPrivateExponent());
    }

    public String getAlgorithm() {
        return this.algorithmIdentifier.J().T(s.f96816i5) ? "RSASSA-PSS" : "RSA";
    }

    public h getBagAttribute(y yVar) {
        return this.attrCarrier.getBagAttribute(yVar);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        b bVar = this.algorithmIdentifier;
        BigInteger modulus2 = getModulus();
        BigInteger bigInteger = ZERO;
        BigInteger privateExponent2 = getPrivateExponent();
        BigInteger bigInteger2 = ZERO;
        return l.b(bVar, new x(modulus2, bigInteger, privateExponent2, bigInteger2, bigInteger2, bigInteger2, bigInteger2, bigInteger2));
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public BigInteger getModulus() {
        return this.modulus;
    }

    public BigInteger getPrivateExponent() {
        return this.privateExponent;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPrivateExponent().hashCode();
    }

    public void setBagAttribute(y yVar, h hVar) {
        this.attrCarrier.setBagAttribute(yVar, hVar);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append("RSA Private Key [");
        stringBuffer.append(h.b(getModulus()));
        stringBuffer.append("],[]");
        stringBuffer.append(e10);
        stringBuffer.append("            modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }
}
