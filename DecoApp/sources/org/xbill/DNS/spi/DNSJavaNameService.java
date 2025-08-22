package org.xbill.DNS.spi;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.StringTokenizer;
import ok.a;
import org.xbill.DNS.AAAARecord;
import org.xbill.DNS.ARecord;
import org.xbill.DNS.ExtendedResolver;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.Name;
import org.xbill.DNS.PTRRecord;
import org.xbill.DNS.Record;
import org.xbill.DNS.ReverseMap;
import org.xbill.DNS.TextParseException;

public class DNSJavaNameService implements InvocationHandler {
    static /* synthetic */ Class array$$B = null;
    static /* synthetic */ Class array$Ljava$net$InetAddress = null;
    private static final String domainProperty = "sun.net.spi.nameservice.domain";
    private static final String nsProperty = "sun.net.spi.nameservice.nameservers";
    private static final String v6Property = "java.net.preferIPv6Addresses";
    private boolean preferV6 = false;

    protected DNSJavaNameService() {
        String property = System.getProperty(nsProperty);
        String property2 = System.getProperty(domainProperty);
        String property3 = System.getProperty(v6Property);
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, AppInfo.f17638o);
            String[] strArr = new String[stringTokenizer.countTokens()];
            int i10 = 0;
            while (stringTokenizer.hasMoreTokens()) {
                strArr[i10] = stringTokenizer.nextToken();
                i10++;
            }
            try {
                Lookup.setDefaultResolver(new ExtendedResolver(strArr));
            } catch (UnknownHostException unused) {
                System.err.println("DNSJavaNameService: invalid sun.net.spi.nameservice.nameservers");
            }
        }
        if (property2 != null) {
            try {
                Lookup.setDefaultSearchPath(new String[]{property2});
            } catch (TextParseException unused2) {
                System.err.println("DNSJavaNameService: invalid sun.net.spi.nameservice.domain");
            }
        }
        if (property3 != null && property3.equalsIgnoreCase(a.f87262g)) {
            this.preferV6 = true;
        }
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            throw new NoClassDefFoundError().initCause(e10);
        }
    }

    public String getHostByAddr(byte[] bArr) throws UnknownHostException {
        Record[] run = new Lookup(ReverseMap.fromAddress(InetAddress.getByAddress(bArr)), 12).run();
        if (run != null) {
            return ((PTRRecord) run[0]).getTarget().toString();
        }
        throw new UnknownHostException();
    }

    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
            if (method.getName().equals("getHostByAddr")) {
                return getHostByAddr(objArr[0]);
            }
            if (method.getName().equals("lookupAllHostAddr")) {
                InetAddress[] lookupAllHostAddr = lookupAllHostAddr(objArr[0]);
                Class<?> returnType = method.getReturnType();
                Class cls = array$Ljava$net$InetAddress;
                if (cls == null) {
                    cls = class$("[Ljava.net.InetAddress;");
                    array$Ljava$net$InetAddress = cls;
                }
                if (returnType.equals(cls)) {
                    return lookupAllHostAddr;
                }
                Class cls2 = array$$B;
                if (cls2 == null) {
                    cls2 = class$("[[B");
                    array$$B = cls2;
                }
                if (returnType.equals(cls2)) {
                    int length = lookupAllHostAddr.length;
                    byte[][] bArr = new byte[length][];
                    for (int i10 = 0; i10 < length; i10++) {
                        bArr[i10] = lookupAllHostAddr[i10].getAddress();
                    }
                    return bArr;
                }
            }
            throw new IllegalArgumentException("Unknown function name or arguments.");
        } catch (Throwable th2) {
            System.err.println("DNSJavaNameService: Unexpected error.");
            th2.printStackTrace();
            throw th2;
        }
    }

    public InetAddress[] lookupAllHostAddr(String str) throws UnknownHostException {
        try {
            Name name = new Name(str);
            Record[] run = this.preferV6 ? new Lookup(name, 28).run() : null;
            if (run == null) {
                run = new Lookup(name, 1).run();
            }
            if (run == null && !this.preferV6) {
                run = new Lookup(name, 28).run();
            }
            if (run != null) {
                InetAddress[] inetAddressArr = new InetAddress[run.length];
                for (int i10 = 0; i10 < run.length; i10++) {
                    Record record = run[i10];
                    if (record instanceof ARecord) {
                        inetAddressArr[i10] = ((ARecord) record).getAddress();
                    } else {
                        inetAddressArr[i10] = ((AAAARecord) record).getAddress();
                    }
                }
                return inetAddressArr;
            }
            throw new UnknownHostException(str);
        } catch (TextParseException unused) {
            throw new UnknownHostException(str);
        }
    }
}
