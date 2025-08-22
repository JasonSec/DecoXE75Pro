package jcifs.smb;

import java.io.IOException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.Principal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import javax.security.auth.Subject;
import jcifs.CIFSException;
import jcifs.RuntimeCIFSException;
import jcifs.spnego.a;
import jcifs.util.b;
import jcifs.util.f;
import org.bouncycastle.asn1.y;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import tl.h;

public class NtlmPasswordAuthenticator implements Principal, b, Serializable {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) NtlmPasswordAuthenticator.class);
    private static final long serialVersionUID = -4090263879887877186L;
    private byte[] clientChallenge;
    private String domain;
    private String password;
    private String username;

    public NtlmPasswordAuthenticator() {
        this.clientChallenge = null;
        this.domain = "";
        this.username = "";
        this.password = "";
    }

    public NtlmPasswordAuthenticator(String str, String str2) {
        this((String) null, str, str2);
    }

    public NtlmPasswordAuthenticator(String str, String str2, String str3) {
        this.clientChallenge = null;
        if (str2 != null) {
            int indexOf = str2.indexOf(64);
            if (indexOf > 0) {
                str = str2.substring(indexOf + 1);
                str2 = str2.substring(0, indexOf);
            } else {
                int indexOf2 = str2.indexOf(92);
                if (indexOf2 > 0) {
                    str = str2.substring(0, indexOf2);
                    str2 = str2.substring(indexOf2 + 1);
                }
            }
        }
        this.domain = str == null ? "" : str;
        this.username = str2 == null ? "" : str2;
        this.password = str3 == null ? "" : str3;
    }

    protected NtlmPasswordAuthenticator(String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        String str7 = null;
        this.clientChallenge = null;
        if (str != null) {
            try {
                String unescape = unescape(str);
                int length = unescape.length();
                String str8 = null;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    char charAt = unescape.charAt(i10);
                    if (charAt == ';') {
                        str8 = unescape.substring(0, i10);
                        i11 = i10 + 1;
                    } else if (charAt == ':') {
                        str7 = unescape.substring(i10 + 1);
                        break;
                    }
                    i10++;
                }
                str5 = unescape.substring(i11, i10);
                str6 = str7;
                str7 = str8;
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeCIFSException((Throwable) e10);
            }
        } else {
            str5 = null;
            str6 = null;
        }
        if (str7 != null) {
            str2 = str7;
        } else if (str2 == null) {
            str2 = "";
        }
        this.domain = str2;
        if (str5 != null) {
            str3 = str5;
        } else if (str3 == null) {
            str3 = "";
        }
        this.username = str3;
        if (str6 != null) {
            str4 = str6;
        } else if (str4 == null) {
            str4 = "";
        }
        this.password = str4;
    }

    protected static void cloneInternal(NtlmPasswordAuthenticator ntlmPasswordAuthenticator, NtlmPasswordAuthenticator ntlmPasswordAuthenticator2) {
        ntlmPasswordAuthenticator.domain = ntlmPasswordAuthenticator2.domain;
        ntlmPasswordAuthenticator.username = ntlmPasswordAuthenticator2.username;
        ntlmPasswordAuthenticator.password = ntlmPasswordAuthenticator2.password;
    }

    static String unescape(String str) throws NumberFormatException, UnsupportedEncodingException {
        byte[] bArr = new byte[1];
        if (str == null) {
            return null;
        }
        int length = str.length();
        char[] cArr = new char[length];
        int i10 = 0;
        int i11 = 0;
        boolean z10 = false;
        while (i10 < length) {
            if (!z10) {
                char charAt = str.charAt(i10);
                if (charAt == '%') {
                    z10 = true;
                } else {
                    cArr[i11] = charAt;
                    i11++;
                }
            } else if (z10) {
                bArr[0] = (byte) (Integer.parseInt(str.substring(i10, i10 + 2), 16) & 255);
                cArr[i11] = new String(bArr, 0, 1, "ASCII").charAt(0);
                i10++;
                i11++;
                z10 = false;
            }
            i10++;
        }
        return new String(cArr, 0, i11);
    }

    public NtlmPasswordAuthenticator clone() {
        NtlmPasswordAuthenticator ntlmPasswordAuthenticator = new NtlmPasswordAuthenticator();
        cloneInternal(ntlmPasswordAuthenticator, this);
        return ntlmPasswordAuthenticator;
    }

    public w createContext(d dVar, String str, String str2, byte[] bArr, boolean z10) throws SmbException {
        if (dVar.b().x()) {
            return new s(dVar, this, z10);
        }
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    a aVar = new a(bArr);
                    Logger logger = log;
                    if (logger.isDebugEnabled()) {
                        logger.debug("Have initial token " + aVar);
                    }
                    if (aVar.i() != null) {
                        if (!new HashSet(Arrays.asList(aVar.i())).contains(s.f92028z)) {
                            throw new SmbUnsupportedOperationException("Server does not support NTLM authentication");
                        }
                    }
                }
            } catch (SmbException e10) {
                throw e10;
            } catch (IOException e11) {
                log.debug("Ignoring invalid initial token", (Throwable) e11);
            }
        }
        return new d1(dVar.b(), new s(dVar, this, z10));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NtlmPasswordAuthenticator)) {
            return false;
        }
        NtlmPasswordAuthenticator ntlmPasswordAuthenticator = (NtlmPasswordAuthenticator) obj;
        String str = null;
        String upperCase = ntlmPasswordAuthenticator.getUserDomain() != null ? ntlmPasswordAuthenticator.getUserDomain().toUpperCase() : null;
        if (getUserDomain() != null) {
            str = getUserDomain().toUpperCase();
        }
        return Objects.equals(upperCase, str) && ntlmPasswordAuthenticator.getUsername().equalsIgnoreCase(getUsername()) && Objects.equals(getPassword(), ntlmPasswordAuthenticator.getPassword());
    }

    public byte[] getAnsiHash(d dVar, byte[] bArr) throws GeneralSecurityException {
        int u02 = dVar.b().u0();
        if (u02 == 0 || u02 == 1) {
            return t.h(dVar, this.password, bArr);
        }
        if (u02 == 2) {
            return t.f(this.password, bArr);
        }
        if (u02 != 3 && u02 != 4 && u02 != 5) {
            return t.h(dVar, this.password, bArr);
        }
        if (this.clientChallenge == null) {
            this.clientChallenge = new byte[8];
            dVar.b().t0().nextBytes(this.clientChallenge);
        }
        return t.c(this.domain, this.username, this.password, bArr, this.clientChallenge);
    }

    public String getName() {
        String str = this.domain;
        if (!(str != null && str.length() > 0)) {
            return this.username;
        }
        return this.domain + "\\" + this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public byte[] getSigningKey(d dVar, byte[] bArr) throws SmbException, GeneralSecurityException {
        int u02 = dVar.b().u0();
        if (u02 == 0 || u02 == 1 || u02 == 2) {
            byte[] bArr2 = new byte[40];
            getUserSessionKey(dVar, bArr, bArr2, 0);
            System.arraycopy(getUnicodeHash(dVar, bArr), 0, bArr2, 16, 24);
            return bArr2;
        } else if (u02 != 3 && u02 != 4 && u02 != 5) {
            return null;
        } else {
            throw new SmbException("NTLMv2 requires extended security (jcifs.smb.client.useExtendedSecurity must be true if jcifs.smb.lmCompatibility >= 3)");
        }
    }

    public String getSpecifiedUserDomain() {
        return this.domain;
    }

    public Subject getSubject() {
        return null;
    }

    public byte[] getUnicodeHash(d dVar, byte[] bArr) throws GeneralSecurityException {
        int u02 = dVar.b().u0();
        return (u02 == 0 || u02 == 1 || u02 == 2) ? t.f(this.password, bArr) : (u02 == 3 || u02 == 4 || u02 == 5) ? new byte[0] : t.f(this.password, bArr);
    }

    public String getUserDomain() {
        return this.domain;
    }

    public void getUserSessionKey(d dVar, byte[] bArr, byte[] bArr2, int i10) throws SmbException {
        try {
            MessageDigest e10 = b.e();
            e10.update(f.h(this.password));
            int u02 = dVar.b().u0();
            if (u02 == 0 || u02 == 1 || u02 == 2) {
                e10.update(e10.digest());
            } else if (u02 == 3 || u02 == 4 || u02 == 5) {
                synchronized (this) {
                    if (this.clientChallenge == null) {
                        this.clientChallenge = new byte[8];
                        dVar.b().t0().nextBytes(this.clientChallenge);
                    }
                }
                MessageDigest d10 = b.d(e10.digest());
                d10.update(f.h(this.username.toUpperCase()));
                d10.update(f.h(this.domain.toUpperCase()));
                byte[] digest = d10.digest();
                MessageDigest d11 = b.d(digest);
                d11.update(bArr);
                d11.update(this.clientChallenge);
                MessageDigest d12 = b.d(digest);
                d12.update(d11.digest());
                d12.digest(bArr2, i10, 16);
                return;
            } else {
                e10.update(e10.digest());
            }
            e10.digest(bArr2, i10, 16);
        } catch (Exception e11) {
            throw new SmbException("", (Throwable) e11);
        }
    }

    public byte[] getUserSessionKey(d dVar, byte[] bArr) {
        byte[] bArr2 = new byte[16];
        try {
            getUserSessionKey(dVar, bArr, bArr2, 0);
        } catch (Exception e10) {
            log.error("Failed to get session key", (Throwable) e10);
        }
        return bArr2;
    }

    public String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return getName().toUpperCase().hashCode();
    }

    public boolean isAnonymous() {
        return (getUserDomain() == null || getUserDomain().isEmpty()) && (getUsername().isEmpty() || isGuest()) && getPassword().isEmpty();
    }

    public boolean isGuest() {
        return "GUEST".equalsIgnoreCase(getUsername());
    }

    public boolean isPreferredMech(y yVar) {
        return s.f92028z.equals(yVar);
    }

    public void refresh() throws CIFSException {
    }

    public String toString() {
        return getName();
    }

    public <T extends h> T unwrap(Class<T> cls) {
        if (cls.isAssignableFrom(getClass())) {
            return this;
        }
        return null;
    }
}
