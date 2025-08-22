package com.jcraft.jsch.jgss;

import com.jcraft.jsch.GSSContext;
import com.jcraft.jsch.JSchException;
import ok.a;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.MessageProp;

public class GSSContextKrb5 implements GSSContext {
    private static final String pUseSubjectCredsOnly = "javax.security.auth.useSubjectCredsOnly";
    private static String useSubjectCredsOnly = getSystemProperty(pUseSubjectCredsOnly);
    private org.ietf.jgss.GSSContext context = null;

    private static String getSystemProperty(String str) {
        try {
            return System.getProperty(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void setSystemProperty(String str, String str2) {
        try {
            System.setProperty(str, str2);
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x001a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void create(java.lang.String r5, java.lang.String r6) throws com.jcraft.jsch.JSchException {
        /*
            r4 = this;
            org.ietf.jgss.Oid r5 = new org.ietf.jgss.Oid     // Catch:{ GSSException -> 0x0050 }
            java.lang.String r0 = "1.2.840.113554.1.2.2"
            r5.<init>(r0)     // Catch:{ GSSException -> 0x0050 }
            org.ietf.jgss.Oid r0 = new org.ietf.jgss.Oid     // Catch:{ GSSException -> 0x0050 }
            java.lang.String r1 = "1.2.840.113554.1.2.2.1"
            r0.<init>(r1)     // Catch:{ GSSException -> 0x0050 }
            org.ietf.jgss.GSSManager r1 = org.ietf.jgss.GSSManager.getInstance()     // Catch:{ GSSException -> 0x0050 }
            java.net.InetAddress r2 = java.net.InetAddress.getByName(r6)     // Catch:{ UnknownHostException -> 0x001a }
            java.lang.String r6 = r2.getCanonicalHostName()     // Catch:{ UnknownHostException -> 0x001a }
        L_0x001a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ GSSException -> 0x0050 }
            r2.<init>()     // Catch:{ GSSException -> 0x0050 }
            java.lang.String r3 = "host/"
            r2.append(r3)     // Catch:{ GSSException -> 0x0050 }
            r2.append(r6)     // Catch:{ GSSException -> 0x0050 }
            java.lang.String r6 = r2.toString()     // Catch:{ GSSException -> 0x0050 }
            org.ietf.jgss.GSSName r6 = r1.createName(r6, r0)     // Catch:{ GSSException -> 0x0050 }
            r0 = 0
            r2 = 0
            org.ietf.jgss.GSSContext r5 = r1.createContext(r6, r5, r2, r0)     // Catch:{ GSSException -> 0x0050 }
            r4.context = r5     // Catch:{ GSSException -> 0x0050 }
            r6 = 1
            r5.requestMutualAuth(r6)     // Catch:{ GSSException -> 0x0050 }
            org.ietf.jgss.GSSContext r5 = r4.context     // Catch:{ GSSException -> 0x0050 }
            r5.requestConf(r6)     // Catch:{ GSSException -> 0x0050 }
            org.ietf.jgss.GSSContext r5 = r4.context     // Catch:{ GSSException -> 0x0050 }
            r5.requestInteg(r6)     // Catch:{ GSSException -> 0x0050 }
            org.ietf.jgss.GSSContext r5 = r4.context     // Catch:{ GSSException -> 0x0050 }
            r5.requestCredDeleg(r6)     // Catch:{ GSSException -> 0x0050 }
            org.ietf.jgss.GSSContext r5 = r4.context     // Catch:{ GSSException -> 0x0050 }
            r5.requestAnonymity(r0)     // Catch:{ GSSException -> 0x0050 }
            return
        L_0x0050:
            r5 = move-exception
            com.jcraft.jsch.JSchException r6 = new com.jcraft.jsch.JSchException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.jgss.GSSContextKrb5.create(java.lang.String, java.lang.String):void");
    }

    public void dispose() {
        try {
            this.context.dispose();
        } catch (GSSException unused) {
        }
    }

    public byte[] getMIC(byte[] bArr, int i10, int i11) {
        try {
            return this.context.getMIC(bArr, i10, i11, new MessageProp(0, true));
        } catch (GSSException unused) {
            return null;
        }
    }

    public byte[] init(byte[] bArr, int i10, int i11) throws JSchException {
        try {
            if (useSubjectCredsOnly == null) {
                setSystemProperty(pUseSubjectCredsOnly, a.f87261f);
            }
            byte[] initSecContext = this.context.initSecContext(bArr, 0, i11);
            if (useSubjectCredsOnly == null) {
                setSystemProperty(pUseSubjectCredsOnly, a.f87262g);
            }
            return initSecContext;
        } catch (GSSException e10) {
            throw new JSchException(e10.toString());
        } catch (SecurityException e11) {
            throw new JSchException(e11.toString());
        } catch (Throwable th2) {
            if (useSubjectCredsOnly == null) {
                setSystemProperty(pUseSubjectCredsOnly, a.f87262g);
            }
            throw th2;
        }
    }

    public boolean isEstablished() {
        return this.context.isEstablished();
    }
}
