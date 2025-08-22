package org.bouncycastle.voms;

import com.tplink.tpm5.component.more.wan.b;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.x509.e;
import org.bouncycastle.asn1.x509.g0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.X509AttributeCertificateHolder;

public class a {

    /* renamed from: f  reason: collision with root package name */
    public static final String f102451f = "1.3.6.1.4.1.8005.100.100.4";

    /* renamed from: a  reason: collision with root package name */
    private X509AttributeCertificateHolder f102452a;

    /* renamed from: b  reason: collision with root package name */
    private String f102453b;

    /* renamed from: c  reason: collision with root package name */
    private String f102454c;

    /* renamed from: d  reason: collision with root package name */
    private List f102455d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private List f102456e = new ArrayList();

    /* renamed from: org.bouncycastle.voms.a$a  reason: collision with other inner class name */
    public class C0694a {

        /* renamed from: a  reason: collision with root package name */
        String f102457a;

        /* renamed from: b  reason: collision with root package name */
        String f102458b;

        /* renamed from: c  reason: collision with root package name */
        String f102459c;

        /* renamed from: d  reason: collision with root package name */
        String f102460d;

        public C0694a(String str) {
            this.f102457a = str;
        }

        public C0694a(String str, String str2, String str3) {
            this.f102458b = str;
            this.f102459c = str2;
            this.f102460d = str3;
        }

        public String a() {
            if (this.f102458b == null && this.f102457a != null) {
                e();
            }
            return this.f102460d;
        }

        public String b() {
            String str = this.f102457a;
            if (str != null) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f102458b);
            sb2.append("/Role=");
            String str2 = this.f102459c;
            String str3 = "";
            if (str2 == null) {
                str2 = str3;
            }
            sb2.append(str2);
            if (this.f102460d != null) {
                str3 = "/Capability=" + this.f102460d;
            }
            sb2.append(str3);
            String sb3 = sb2.toString();
            this.f102457a = sb3;
            return sb3;
        }

        public String c() {
            if (this.f102458b == null && this.f102457a != null) {
                e();
            }
            return this.f102458b;
        }

        public String d() {
            if (this.f102458b == null && this.f102457a != null) {
                e();
            }
            return this.f102459c;
        }

        /* access modifiers changed from: protected */
        public void e() {
            this.f102457a.length();
            int indexOf = this.f102457a.indexOf("/Role=");
            if (indexOf >= 0) {
                this.f102458b = this.f102457a.substring(0, indexOf);
                int i10 = indexOf + 6;
                int indexOf2 = this.f102457a.indexOf("/Capability=", i10);
                String str = this.f102457a;
                String substring = indexOf2 < 0 ? str.substring(i10) : str.substring(i10, indexOf2);
                String str2 = null;
                if (substring.length() == 0) {
                    substring = null;
                }
                this.f102459c = substring;
                String substring2 = indexOf2 < 0 ? null : this.f102457a.substring(indexOf2 + 12);
                if (!(substring2 == null || substring2.length() == 0)) {
                    str2 = substring2;
                }
                this.f102460d = str2;
            }
        }

        public String toString() {
            return b();
        }
    }

    public a(X509AttributeCertificateHolder x509AttributeCertificateHolder) {
        if (x509AttributeCertificateHolder != null) {
            this.f102452a = x509AttributeCertificateHolder;
            e[] attributes = x509AttributeCertificateHolder.getAttributes(new y(f102451f));
            if (attributes != null) {
                int i10 = 0;
                while (i10 != attributes.length) {
                    try {
                        g0 J = g0.J(attributes[i10].L()[0]);
                        String string = ((r) J.K().S()[0].Q()).getString();
                        int indexOf = string.indexOf("://");
                        if (indexOf < 0 || indexOf == string.length() - 1) {
                            throw new IllegalArgumentException("Bad encoding of VOMS policyAuthority : [" + string + "]");
                        }
                        this.f102454c = string.substring(0, indexOf);
                        this.f102453b = string.substring(indexOf + 3);
                        if (J.L() == 1) {
                            z[] zVarArr = (z[]) J.Q();
                            for (int i11 = 0; i11 != zVarArr.length; i11++) {
                                String str = new String(zVarArr[i11].b0());
                                C0694a aVar = new C0694a(str);
                                if (!this.f102455d.contains(str)) {
                                    if (str.startsWith(b.K + this.f102454c + b.K)) {
                                        this.f102455d.add(str);
                                        this.f102456e.add(aVar);
                                    }
                                }
                            }
                            i10++;
                        } else {
                            throw new IllegalArgumentException("VOMS attribute values are not encoded as octet strings, policyAuthority = " + string);
                        }
                    } catch (IllegalArgumentException e10) {
                        throw e10;
                    } catch (Exception unused) {
                        throw new IllegalArgumentException("Badly encoded VOMS extension in AC issued by " + x509AttributeCertificateHolder.getIssuer());
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("VOMSAttribute: AttributeCertificate is NULL");
    }

    public X509AttributeCertificateHolder a() {
        return this.f102452a;
    }

    public List b() {
        return this.f102455d;
    }

    public String c() {
        return this.f102453b;
    }

    public List d() {
        return this.f102456e;
    }

    public String e() {
        return this.f102454c;
    }

    public String toString() {
        return "VO      :" + this.f102454c + "\nHostPort:" + this.f102453b + "\nFQANs   :" + this.f102456e;
    }
}
