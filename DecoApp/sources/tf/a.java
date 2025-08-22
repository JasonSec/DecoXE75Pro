package tf;

import com.tplink.apps.feature.security.homeshield.bean.AttackType;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f68063a;

    /* renamed from: b  reason: collision with root package name */
    private String f68064b;

    /* renamed from: c  reason: collision with root package name */
    private String f68065c;

    /* renamed from: d  reason: collision with root package name */
    private String f68066d;

    /* renamed from: e  reason: collision with root package name */
    private String f68067e;

    /* renamed from: f  reason: collision with root package name */
    private String f68068f;

    /* renamed from: g  reason: collision with root package name */
    private String f68069g;

    /* renamed from: h  reason: collision with root package name */
    private long f68070h;

    /* renamed from: i  reason: collision with root package name */
    private String f68071i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f68072j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f68073k;

    private String b(String str) {
        return (AttackType.PORT_SCANNING.equals(str) || AttackType.NETWORK_PENETRATION_ATTACK.equals(str) || AttackType.NETWORK_PENETRATION.equals(str) || AttackType.INCOMING.equals(str) || AttackType.OUTGOING.equals(str) || AttackType.ANOMALY.equals(str) || AttackType.ANOMALOUS_BEHAVIOUR.equals(str)) ? AntivirusInfoType.INTRUSION_PREVENTION : (AttackType.ATTACK.equals(str) || AttackType.ATTACK_DDOS.equals(str) || AttackType.GRE_IP.equals(str) || AttackType.TCP_ACK_FLOOD.equals(str) || AttackType.TCP_HTTP_FLOOD.equals(str) || AttackType.TCP_SYN_FLOOD.equals(str) || AttackType.UDP_FLOOD.equals(str) || AttackType.UDP_PLAIN.equals(str)) ? AntivirusInfoType.DDOS_PREVENTION : AntivirusInfoType.UNKNOWN;
    }

    public String a() {
        return this.f68063a;
    }

    public String c() {
        return this.f68064b;
    }

    public String d() {
        return this.f68071i;
    }

    public long e() {
        return this.f68070h;
    }

    public String f() {
        return this.f68067e;
    }

    public String g() {
        return this.f68066d;
    }

    public String h() {
        return this.f68068f;
    }

    public String i() {
        return this.f68065c;
    }

    public String j() {
        return this.f68069g;
    }

    public boolean k() {
        return this.f68072j;
    }

    public boolean l() {
        return this.f68073k;
    }

    public void m(String str) {
        this.f68063a = str;
    }

    public void n(String str) {
        this.f68064b = str;
        this.f68063a = b(str);
    }

    public void o(String str) {
        this.f68071i = str;
    }

    public void p(long j10) {
        this.f68070h = j10;
    }

    public void q(String str) {
        this.f68067e = str;
    }

    public void r(String str) {
        this.f68066d = str;
    }

    public void s(String str) {
        this.f68068f = str;
    }

    public void t(boolean z10) {
        this.f68072j = z10;
    }

    public void u(String str) {
        this.f68065c = str;
    }

    public void v(String str) {
        this.f68069g = str;
    }

    public void w(boolean z10) {
        this.f68073k = z10;
    }
}
