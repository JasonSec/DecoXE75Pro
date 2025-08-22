package org.bouncycastle.cert.dane.fetcher;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import javax.naming.Binding;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import org.bouncycastle.cert.dane.DANEException;
import org.bouncycastle.cert.dane.b;
import org.bouncycastle.cert.dane.d;
import org.bouncycastle.cert.dane.e;

public class a implements e {

    /* renamed from: c  reason: collision with root package name */
    private static final String f97934c = "53";

    /* renamed from: a  reason: collision with root package name */
    private List f97935a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private boolean f97936b;

    /* renamed from: org.bouncycastle.cert.dane.fetcher.a$a  reason: collision with other inner class name */
    class C0615a implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Hashtable f97937a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f97938b;

        C0615a(Hashtable hashtable, String str) {
            this.f97937a = hashtable;
            this.f97938b = str;
        }

        public List a() throws DANEException {
            ArrayList arrayList = new ArrayList();
            try {
                InitialDirContext initialDirContext = new InitialDirContext(this.f97937a);
                if (this.f97938b.indexOf("_smimecert.") > 0) {
                    Attribute attribute = initialDirContext.getAttributes(this.f97938b, new String[]{a.f97934c}).get(a.f97934c);
                    if (attribute != null) {
                        a.this.c(arrayList, this.f97938b, attribute);
                    }
                } else {
                    NamingEnumeration listBindings = initialDirContext.listBindings("_smimecert." + this.f97938b);
                    while (listBindings.hasMore()) {
                        DirContext dirContext = (DirContext) ((Binding) listBindings.next()).getObject();
                        Attribute attribute2 = initialDirContext.getAttributes(dirContext.getNameInNamespace().substring(1, dirContext.getNameInNamespace().length() - 1), new String[]{a.f97934c}).get(a.f97934c);
                        if (attribute2 != null) {
                            String nameInNamespace = dirContext.getNameInNamespace();
                            a.this.c(arrayList, nameInNamespace.substring(1, nameInNamespace.length() - 1), attribute2);
                        }
                    }
                }
                return arrayList;
            } catch (NamingException e10) {
                throw new DANEException("Exception dealing with DNS: " + e10.getMessage(), e10);
            }
        }
    }

    /* access modifiers changed from: private */
    public void c(List list, String str, Attribute attribute) throws NamingException, DANEException {
        for (int i10 = 0; i10 != attribute.size(); i10++) {
            byte[] bArr = (byte[]) attribute.get(i10);
            if (b.e(bArr)) {
                try {
                    list.add(new b(str, bArr));
                } catch (IOException e10) {
                    throw new DANEException("Exception parsing entry: " + e10.getMessage(), e10);
                }
            }
        }
    }

    public d a(String str) {
        Hashtable hashtable = new Hashtable();
        hashtable.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
        hashtable.put("java.naming.authoritative", this.f97936b ? ok.a.f87262g : ok.a.f87261f);
        if (this.f97935a.size() > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            for (Object obj : this.f97935a) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                }
                stringBuffer.append("dns://" + obj);
            }
            hashtable.put("java.naming.provider.url", stringBuffer.toString());
        }
        return new C0615a(hashtable, str);
    }

    public a d(boolean z10) {
        this.f97936b = z10;
        return this;
    }

    public a e(String str) {
        this.f97935a.add(str);
        return this;
    }
}
