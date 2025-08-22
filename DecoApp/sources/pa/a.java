package pa;

import android.text.TextUtils;
import android.util.Base64;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;

public class a {

    /* renamed from: d  reason: collision with root package name */
    private static final String f51593d = "UTF-8";

    /* renamed from: e  reason: collision with root package name */
    private static final String f51594e = "AES";

    /* renamed from: f  reason: collision with root package name */
    private static final String f51595f = "RSA";

    /* renamed from: a  reason: collision with root package name */
    private String f51596a;

    /* renamed from: b  reason: collision with root package name */
    private Map<Integer, String> f51597b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private com.tplink.libtputility.security.a f51598c;

    public String a(String str) {
        try {
            com.tplink.libtputility.security.a aVar = this.f51598c;
            if (aVar != null) {
                String b10 = aVar.b(str);
                td.a.r("IOT_HTTP", b10);
                return b10;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return str;
    }

    public void b(String str) throws Exception {
        byte[] decode = Base64.decode(str.getBytes("UTF-8"), 0);
        byte[] decode2 = Base64.decode(this.f51597b.get(1), 0);
        Cipher instance = Cipher.getInstance("RSA/NONE/PKCS1Padding");
        instance.init(2, (RSAPrivateKey) KeyFactory.getInstance(f51595f).generatePrivate(new PKCS8EncodedKeySpec(decode2)));
        byte[] doFinal = instance.doFinal(decode);
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[16];
        System.arraycopy(doFinal, 0, bArr, 0, 16);
        System.arraycopy(doFinal, 16, bArr2, 0, 16);
        String encodeToString = Base64.encodeToString(bArr, 0);
        String encodeToString2 = Base64.encodeToString(bArr2, 0);
        this.f51598c = new com.tplink.libtputility.security.a(bArr, bArr2);
        h(encodeToString, encodeToString2);
        td.a.f("realKey-->" + encodeToString);
    }

    public String c(String str) {
        try {
            if (this.f51598c != null) {
                td.a.r("IOT_HTTP", str);
                return this.f51598c.e(str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return str;
    }

    public void d() {
        KeyPairGenerator keyPairGenerator;
        try {
            keyPairGenerator = KeyPairGenerator.getInstance(f51595f);
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
            keyPairGenerator = null;
        }
        keyPairGenerator.initialize(1024, new SecureRandom());
        KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
        String str = new String(Base64.encode(((RSAPublicKey) generateKeyPair.getPublic()).getEncoded(), 0));
        String str2 = new String(Base64.encode(((RSAPrivateKey) generateKeyPair.getPrivate()).getEncoded(), 0));
        this.f51597b.put(0, str);
        this.f51597b.put(1, str2);
    }

    public String e() {
        if (TextUtils.isEmpty(this.f51597b.get(0))) {
            d();
        }
        return "-----BEGIN PUBLIC KEY-----\n" + this.f51597b.get(0) + "-----END PUBLIC KEY-----\n";
    }

    public boolean f() {
        return !TextUtils.isEmpty(this.f51596a);
    }

    public void g() {
        this.f51596a = "";
        this.f51598c = null;
    }

    public void h(String str, String str2) {
        this.f51596a = str;
    }
}
