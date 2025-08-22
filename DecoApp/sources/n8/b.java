package n8;

import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;

public class b implements Comparable<b> {

    /* renamed from: e  reason: collision with root package name */
    private static final a.d f48900e = a.d();

    /* renamed from: a  reason: collision with root package name */
    private final AntivirusWhitelistClient f48901a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f48902b;

    /* renamed from: c  reason: collision with root package name */
    private final String f48903c;

    /* renamed from: d  reason: collision with root package name */
    private final ClientSampleModel f48904d;

    public b(AntivirusWhitelistClient antivirusWhitelistClient, boolean z10, ClientSampleModel clientSampleModel) {
        this.f48901a = antivirusWhitelistClient;
        this.f48902b = z10;
        this.f48903c = clientSampleModel == null ? null : clientSampleModel.K();
        this.f48904d = clientSampleModel;
    }

    /* renamed from: a */
    public int compareTo(b bVar) {
        String name = getName();
        String name2 = bVar.getName();
        boolean m10 = m();
        boolean m11 = bVar.m();
        String k10 = k();
        String k11 = bVar.k();
        if (name == null && name2 == null) {
            if (k10 == null && k11 == null) {
                return 0;
            }
            if (k10 == null) {
                return 1;
            }
            if (k11 == null) {
                return -1;
            }
            return k10.compareToIgnoreCase(k11);
        } else if (name == null) {
            return 1;
        } else {
            if (name2 == null) {
                return -1;
            }
            return m10 == m11 ? name.compareToIgnoreCase(name2) : m11 ? 1 : -1;
        }
    }

    public AntivirusWhitelistClient c() {
        return this.f48901a;
    }

    public ClientSampleModel e() {
        return this.f48904d;
    }

    public Integer g() {
        ClientSampleModel clientSampleModel = this.f48904d;
        if (clientSampleModel == null) {
            return null;
        }
        return clientSampleModel.J();
    }

    public String getName() {
        AntivirusWhitelistClient antivirusWhitelistClient = this.f48901a;
        if (antivirusWhitelistClient == null) {
            return null;
        }
        return antivirusWhitelistClient.getName();
    }

    public Integer h() {
        ClientSampleModel clientSampleModel = this.f48904d;
        if (clientSampleModel == null) {
            return null;
        }
        return clientSampleModel.L();
    }

    public Integer j() {
        ClientSampleModel clientSampleModel = this.f48904d;
        if (clientSampleModel == null) {
            return null;
        }
        return clientSampleModel.Q();
    }

    public String k() {
        AntivirusWhitelistClient antivirusWhitelistClient = this.f48901a;
        if (antivirusWhitelistClient == null) {
            return null;
        }
        return antivirusWhitelistClient.getMac();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = f48900e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean l() {
        /*
            r3 = this;
            com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient r0 = r3.f48901a
            boolean r0 = r0.getIot()
            if (r0 != 0) goto L_0x001c
            com.tplink.apps.architecture.lifecycle.a$d r0 = f48900e
            if (r0 == 0) goto L_0x001c
            com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient r1 = r3.f48901a
            java.lang.String r1 = r1.getMac()
            java.lang.String r2 = r3.f48903c
            boolean r0 = r0.i(r1, r2)
            if (r0 == 0) goto L_0x001c
            r0 = 1
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.b.l():boolean");
    }

    public boolean m() {
        return this.f48902b;
    }
}
