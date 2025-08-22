package zl;

import java.util.ArrayList;
import javax.security.auth.Subject;
import javax.security.auth.kerberos.KerberosKey;
import javax.security.auth.login.LoginContext;
import javax.security.auth.login.LoginException;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private Subject f98608a;

    public d() throws LoginException {
        this(System.getProperty("jaaslounge.sso.jaas.config"));
    }

    public d(String str) throws LoginException {
        LoginContext loginContext = new LoginContext(str);
        loginContext.login();
        this.f98608a = loginContext.getSubject();
    }

    public KerberosKey a(int i10) {
        KerberosKey kerberosKey = null;
        for (Object next : this.f98608a.getPrivateCredentials()) {
            if (next instanceof KerberosKey) {
                KerberosKey kerberosKey2 = (KerberosKey) next;
                if (kerberosKey2.getKeyType() == i10) {
                    kerberosKey = kerberosKey2;
                }
            }
        }
        return kerberosKey;
    }

    public KerberosKey[] b() {
        ArrayList arrayList = new ArrayList();
        for (Object next : this.f98608a.getPrivateCredentials()) {
            if (next instanceof KerberosKey) {
                arrayList.add((KerberosKey) next);
            }
        }
        return (KerberosKey[]) arrayList.toArray(new KerberosKey[0]);
    }

    public Subject c() {
        return this.f98608a;
    }
}
