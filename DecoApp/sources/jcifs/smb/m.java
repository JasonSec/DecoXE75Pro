package jcifs.smb;

import com.tplink.tpm5.component.more.wan.b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Key;
import javax.security.auth.Subject;
import javax.security.auth.kerberos.KerberosTicket;
import jcifs.CIFSException;
import org.bouncycastle.asn1.y;
import org.ietf.jgss.GSSContext;
import org.ietf.jgss.GSSCredential;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.GSSManager;
import org.ietf.jgss.GSSName;
import org.ietf.jgss.MessageProp;
import org.ietf.jgss.Oid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class m implements w {

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f91899d = LoggerFactory.getLogger((Class<?>) m.class);

    /* renamed from: e  reason: collision with root package name */
    private static final y f91900e;

    /* renamed from: f  reason: collision with root package name */
    private static final y f91901f;

    /* renamed from: g  reason: collision with root package name */
    static final y[] f91902g;

    /* renamed from: h  reason: collision with root package name */
    private static final Oid f91903h;

    /* renamed from: i  reason: collision with root package name */
    private static final Oid f91904i;

    /* renamed from: j  reason: collision with root package name */
    private static final String f91905j = "com.sun.security.jgss.InquireType";

    /* renamed from: k  reason: collision with root package name */
    private static final String f91906k = "com.sun.security.jgss.ExtendedGSSContext";

    /* renamed from: l  reason: collision with root package name */
    private static final String f91907l = "com.ibm.security.jgss.InquireType";

    /* renamed from: m  reason: collision with root package name */
    private static final String f91908m = "com.ibm.security.jgss.ExtendedGSSContext";

    /* renamed from: n  reason: collision with root package name */
    private static final Class<?> f91909n;

    /* renamed from: o  reason: collision with root package name */
    private static final Method f91910o;

    /* renamed from: p  reason: collision with root package name */
    private static final Object f91911p;

    /* renamed from: a  reason: collision with root package name */
    private final GSSContext f91912a;

    /* renamed from: b  reason: collision with root package name */
    private final GSSName f91913b;

    /* renamed from: c  reason: collision with root package name */
    private final GSSName f91914c;

    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    static {
        /*
            java.lang.String r0 = "inquireSecContext"
            java.lang.Class<jcifs.smb.m> r1 = jcifs.smb.m.class
            org.slf4j.Logger r1 = org.slf4j.LoggerFactory.getLogger((java.lang.Class<?>) r1)
            f91899d = r1
            org.bouncycastle.asn1.y r1 = new org.bouncycastle.asn1.y
            java.lang.String r2 = "1.2.840.113554.1.2.2"
            r1.<init>(r2)
            f91900e = r1
            org.bouncycastle.asn1.y r3 = new org.bouncycastle.asn1.y
            java.lang.String r4 = "1.2.840.48018.1.2.2"
            r3.<init>(r4)
            f91901f = r3
            r4 = 2
            org.bouncycastle.asn1.y[] r4 = new org.bouncycastle.asn1.y[r4]
            r5 = 0
            r4[r5] = r1
            r1 = 1
            r4[r1] = r3
            f91902g = r4
            r3 = 0
            org.ietf.jgss.Oid r4 = new org.ietf.jgss.Oid     // Catch:{ Exception -> 0x0037 }
            java.lang.String r6 = "1.2.840.113554.1.2.2.1"
            r4.<init>(r6)     // Catch:{ Exception -> 0x0037 }
            org.ietf.jgss.Oid r6 = new org.ietf.jgss.Oid     // Catch:{ Exception -> 0x0035 }
            r6.<init>(r2)     // Catch:{ Exception -> 0x0035 }
            goto L_0x0041
        L_0x0035:
            r2 = move-exception
            goto L_0x0039
        L_0x0037:
            r2 = move-exception
            r4 = r3
        L_0x0039:
            org.slf4j.Logger r6 = f91899d
            java.lang.String r7 = "Failed to initialize kerberos OIDs"
            r6.error((java.lang.String) r7, (java.lang.Throwable) r2)
            r6 = r3
        L_0x0041:
            f91903h = r4
            f91904i = r6
            java.lang.String r2 = "com.sun.security.jgss.ExtendedGSSContext"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x006f, NoSuchMethodException -> 0x006d, RuntimeException -> 0x006b }
            java.lang.String r4 = "com.sun.security.jgss.InquireType"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ ClassNotFoundException -> 0x0068, NoSuchMethodException -> 0x0066, RuntimeException -> 0x0064 }
            java.lang.Object r6 = k(r4)     // Catch:{ ClassNotFoundException -> 0x0068, NoSuchMethodException -> 0x0066, RuntimeException -> 0x0064 }
            java.lang.Class[] r7 = new java.lang.Class[r1]     // Catch:{ ClassNotFoundException -> 0x0062, NoSuchMethodException -> 0x0060, RuntimeException -> 0x005e }
            r7[r5] = r4     // Catch:{ ClassNotFoundException -> 0x0062, NoSuchMethodException -> 0x0060, RuntimeException -> 0x005e }
            java.lang.reflect.Method r3 = r2.getMethod(r0, r7)     // Catch:{ ClassNotFoundException -> 0x0062, NoSuchMethodException -> 0x0060, RuntimeException -> 0x005e }
            goto L_0x007f
        L_0x005e:
            r4 = move-exception
            goto L_0x0072
        L_0x0060:
            r4 = move-exception
            goto L_0x0072
        L_0x0062:
            r4 = move-exception
            goto L_0x0072
        L_0x0064:
            r4 = move-exception
            goto L_0x0069
        L_0x0066:
            r4 = move-exception
            goto L_0x0069
        L_0x0068:
            r4 = move-exception
        L_0x0069:
            r6 = r3
            goto L_0x0072
        L_0x006b:
            r4 = move-exception
            goto L_0x0070
        L_0x006d:
            r4 = move-exception
            goto L_0x0070
        L_0x006f:
            r4 = move-exception
        L_0x0070:
            r2 = r3
            r6 = r2
        L_0x0072:
            org.slf4j.Logger r7 = f91899d
            boolean r8 = r7.isDebugEnabled()
            if (r8 == 0) goto L_0x007f
            java.lang.String r8 = "Failed to initalize ExtendedGSSContext initializdation for OracleJDK / OpenJDK"
            r7.debug((java.lang.String) r8, (java.lang.Throwable) r4)
        L_0x007f:
            if (r2 == 0) goto L_0x0085
            if (r3 == 0) goto L_0x0085
            if (r6 != 0) goto L_0x00b0
        L_0x0085:
            java.lang.String r4 = "com.ibm.security.jgss.ExtendedGSSContext"
            java.lang.Class r2 = java.lang.Class.forName(r4)     // Catch:{ ClassNotFoundException -> 0x00a2, NoSuchMethodException -> 0x00a0, RuntimeException -> 0x009e }
            java.lang.String r4 = "com.ibm.security.jgss.InquireType"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ ClassNotFoundException -> 0x00a2, NoSuchMethodException -> 0x00a0, RuntimeException -> 0x009e }
            java.lang.Object r6 = k(r4)     // Catch:{ ClassNotFoundException -> 0x00a2, NoSuchMethodException -> 0x00a0, RuntimeException -> 0x009e }
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch:{ ClassNotFoundException -> 0x00a2, NoSuchMethodException -> 0x00a0, RuntimeException -> 0x009e }
            r1[r5] = r4     // Catch:{ ClassNotFoundException -> 0x00a2, NoSuchMethodException -> 0x00a0, RuntimeException -> 0x009e }
            java.lang.reflect.Method r3 = r2.getMethod(r0, r1)     // Catch:{ ClassNotFoundException -> 0x00a2, NoSuchMethodException -> 0x00a0, RuntimeException -> 0x009e }
            goto L_0x00b0
        L_0x009e:
            r0 = move-exception
            goto L_0x00a3
        L_0x00a0:
            r0 = move-exception
            goto L_0x00a3
        L_0x00a2:
            r0 = move-exception
        L_0x00a3:
            org.slf4j.Logger r1 = f91899d
            boolean r4 = r1.isDebugEnabled()
            if (r4 == 0) goto L_0x00b0
            java.lang.String r4 = "Failed to initalize ExtendedGSSContext initializdation for IBM JDK"
            r1.debug((java.lang.String) r4, (java.lang.Throwable) r0)
        L_0x00b0:
            f91909n = r2
            f91910o = r3
            f91911p = r6
            if (r2 == 0) goto L_0x00dc
            if (r3 == 0) goto L_0x00dc
            if (r6 == 0) goto L_0x00dc
            org.slf4j.Logger r0 = f91899d
            boolean r1 = r0.isDebugEnabled()
            if (r1 == 0) goto L_0x00dc
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Found ExtendedGSSContext implementation: "
            r1.append(r3)
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
        L_0x00dc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.m.<clinit>():void");
    }

    m(String str, String str2, String str3, int i10, int i11, String str4) throws GSSException {
        Oid oid;
        String str5;
        GSSCredential gSSCredential;
        GSSManager instance = GSSManager.getInstance();
        Oid oid2 = f91904i;
        if (str4 != null) {
            str5 = str2 + b.K + str + "@" + str4;
            oid = f91903h;
        } else {
            str5 = str2 + "@" + str;
            oid = GSSName.NT_HOSTBASED_SERVICE;
        }
        this.f91914c = instance.createName(str5, oid, oid2);
        Logger logger = f91899d;
        if (logger.isDebugEnabled()) {
            logger.debug("Service name is " + this.f91914c);
        }
        if (str3 != null) {
            GSSName createName = instance.createName(str3, GSSName.NT_USER_NAME, oid2);
            this.f91913b = createName;
            gSSCredential = instance.createCredential(createName, i10, oid2, 1);
        } else {
            gSSCredential = null;
            this.f91913b = null;
        }
        GSSContext createContext = instance.createContext(this.f91914c, oid2, gSSCredential, i11);
        this.f91912a = createContext;
        createContext.requestAnonymity(false);
        createContext.requestSequenceDet(false);
        createContext.requestConf(false);
        createContext.requestInteg(false);
        createContext.requestReplayDet(false);
        createContext.requestMutualAuth(true);
        createContext.requestCredDeleg(true);
    }

    private static <T extends Enum<T>> Object k(Class<?> cls) {
        return Enum.valueOf(cls, "KRB5_GET_SESSION_KEY");
    }

    public boolean a() {
        return this.f91912a.getIntegState();
    }

    public boolean b(y yVar) {
        return f91900e.equals(yVar) || f91901f.equals(yVar);
    }

    public void c(byte[] bArr, byte[] bArr2) throws CIFSException {
        try {
            this.f91912a.verifyMIC(bArr2, 0, bArr2.length, bArr, 0, bArr.length, new MessageProp(false));
        } catch (GSSException e10) {
            throw new CIFSException("Failed to verify MIC", e10);
        }
    }

    public boolean d() {
        return true;
    }

    public void dispose() throws SmbException {
        GSSContext gSSContext = this.f91912a;
        if (gSSContext != null) {
            try {
                gSSContext.dispose();
            } catch (GSSException e10) {
                throw new SmbException("Context disposal failed", (Throwable) e10);
            }
        }
    }

    public y[] e() {
        return f91902g;
    }

    public boolean f(y yVar) {
        return b(yVar);
    }

    public String g() {
        return null;
    }

    public int getFlags() {
        int i10 = this.f91912a.getCredDelegState() ? 128 : 0;
        if (this.f91912a.getMutualAuthState()) {
            i10 |= 64;
        }
        if (this.f91912a.getReplayDetState()) {
            i10 |= 32;
        }
        if (this.f91912a.getSequenceDetState()) {
            i10 |= 16;
        }
        if (this.f91912a.getAnonymityState()) {
            i10 |= 8;
        }
        if (this.f91912a.getConfState()) {
            i10 |= 4;
        }
        return this.f91912a.getIntegState() ? i10 | 2 : i10;
    }

    public byte[] h() throws SmbException {
        Method method;
        Object obj;
        Class<?> cls = f91909n;
        if (cls == null || (method = f91910o) == null || (obj = f91911p) == null) {
            throw new SmbException("ExtendedGSSContext support not available from JRE");
        } else if (cls.isAssignableFrom(this.f91912a.getClass())) {
            try {
                return ((Key) method.invoke(this.f91912a, new Object[]{obj})).getEncoded();
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
                throw new SmbException("Failed to query Kerberos session key from ExtendedGSSContext", e10);
            }
        } else {
            throw new SmbException("ExtendedGSSContext is not implemented by GSSContext");
        }
    }

    public byte[] i(byte[] bArr) throws CIFSException {
        try {
            return this.f91912a.getMIC(bArr, 0, bArr.length, new MessageProp(false));
        } catch (GSSException e10) {
            throw new CIFSException("Failed to calculate MIC", e10);
        }
    }

    public boolean isEstablished() {
        GSSContext gSSContext = this.f91912a;
        return gSSContext != null && gSSContext.isEstablished();
    }

    public byte[] j(byte[] bArr, int i10, int i11) throws SmbException {
        try {
            return this.f91912a.initSecContext(bArr, i10, i11);
        } catch (GSSException e10) {
            throw new SmbAuthException("GSSAPI mechanism failed", e10);
        }
    }

    /* access modifiers changed from: package-private */
    public Key l(Subject subject) throws GSSException {
        n nVar = new n(this.f91912a.getSrcName().export());
        n nVar2 = new n(this.f91912a.getTargName().export());
        y e02 = y.e0(this.f91912a.getMech().getDER());
        for (KerberosTicket next : subject.getPrivateCredentials(KerberosTicket.class)) {
            n nVar3 = new n(e02, next.getClient().getName());
            n nVar4 = new n(e02, next.getServer().getName());
            if (nVar.equals(nVar3) && nVar2.equals(nVar4)) {
                return next.getSessionKey();
            }
        }
        return null;
    }

    public String toString() {
        GSSContext gSSContext = this.f91912a;
        if (gSSContext == null || !gSSContext.isEstablished()) {
            return String.format("KERB5[src=%s,targ=%s]", new Object[]{this.f91913b, this.f91914c});
        }
        try {
            return String.format("KERB5[src=%s,targ=%s,mech=%s]", new Object[]{this.f91912a.getSrcName(), this.f91912a.getTargName(), this.f91912a.getMech()});
        } catch (GSSException e10) {
            f91899d.debug("Failed to get info", (Throwable) e10);
            return super.toString();
        }
    }
}
