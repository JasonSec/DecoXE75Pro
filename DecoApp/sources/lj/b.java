package lj;

import androidx.annotation.NonNull;
import com.tplink.apps.network.manager.model.GenericDevice;

public class b implements Comparable<b> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f87155a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f87156b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f87157c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f87158d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f87159e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f87160f;

    /* renamed from: g  reason: collision with root package name */
    private Boolean f87161g;

    /* renamed from: h  reason: collision with root package name */
    private String f87162h;

    /* renamed from: i  reason: collision with root package name */
    private String f87163i;

    /* renamed from: j  reason: collision with root package name */
    private String f87164j;

    /* renamed from: k  reason: collision with root package name */
    private String f87165k;

    /* renamed from: l  reason: collision with root package name */
    private String f87166l;

    public b() {
    }

    public b(GenericDevice genericDevice) {
        this.f87164j = genericDevice.getDeviceId();
        this.f87163i = genericDevice.getDeviceMac();
        this.f87165k = genericDevice.getDeviceModel();
        this.f87166l = ld.b.d(genericDevice);
        this.f87162h = genericDevice.getDeviceNickname();
        this.f87155a = genericDevice.isMasterDevice();
        this.f87156b = ld.b.H0(genericDevice);
        this.f87157c = ld.b.s0(genericDevice);
        this.f87158d = ld.b.q0(genericDevice);
        this.f87160f = ld.b.F0(genericDevice);
    }

    public void A(boolean z10) {
        this.f87158d = z10;
    }

    public void B(boolean z10) {
        this.f87157c = z10;
    }

    public void C(boolean z10) {
        this.f87159e = z10;
    }

    public void D(boolean z10) {
        this.f87160f = z10;
    }

    public void E(boolean z10) {
        this.f87156b = z10;
    }

    /* renamed from: a */
    public int compareTo(@NonNull b bVar) {
        if (this.f87155a) {
            return -1;
        }
        if (!bVar.l() && bVar.j() != null) {
            return bVar.j().compareToIgnoreCase(j());
        }
        return 1;
    }

    public String c() {
        return this.f87166l;
    }

    public String e() {
        return this.f87164j;
    }

    public String g() {
        return this.f87163i;
    }

    public String h() {
        return this.f87165k;
    }

    public String j() {
        return this.f87162h;
    }

    public Boolean k() {
        return this.f87161g;
    }

    public boolean l() {
        return this.f87155a;
    }

    public boolean m() {
        return this.f87158d;
    }

    public boolean p() {
        return this.f87157c;
    }

    public boolean q() {
        return this.f87159e;
    }

    public boolean r() {
        return this.f87160f;
    }

    public boolean s() {
        return this.f87156b;
    }

    public void t(String str) {
        this.f87166l = str;
    }

    public void u(String str) {
        this.f87164j = str;
    }

    public void v(String str) {
        this.f87163i = str;
    }

    public void w(String str) {
        this.f87165k = str;
    }

    public void x(String str) {
        this.f87162h = str;
    }

    public void y(Boolean bool) {
        this.f87161g = bool;
    }

    public void z(boolean z10) {
        this.f87155a = z10;
    }
}
