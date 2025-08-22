package jcifs.internal.smb1.net;

import java.util.Objects;
import jcifs.smb.j;

public class e implements j {

    /* renamed from: j0  reason: collision with root package name */
    protected String f91188j0;

    /* renamed from: k0  reason: collision with root package name */
    protected int f91189k0;

    /* renamed from: l0  reason: collision with root package name */
    protected String f91190l0;

    public e() {
    }

    public e(String str, int i10, String str2) {
        this.f91188j0 = str;
        this.f91189k0 = i10;
        this.f91190l0 = str2;
    }

    public long Q() {
        return 0;
    }

    public long S() {
        return 0;
    }

    public int T() {
        return 0;
    }

    public int d() {
        return 17;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return Objects.equals(this.f91188j0, ((e) obj).f91188j0);
        }
        return false;
    }

    public String getName() {
        return this.f91188j0;
    }

    public int getType() {
        int i10 = this.f91189k0 & 65535;
        if (i10 != 1) {
            return i10 != 3 ? 8 : 16;
        }
        return 32;
    }

    public int hashCode() {
        return Objects.hashCode(this.f91188j0);
    }

    public long length() {
        return 0;
    }

    public String toString() {
        return new String("SmbShareInfo[netName=" + this.f91188j0 + ",type=0x" + jcifs.util.e.c(this.f91189k0, 8) + ",remark=" + this.f91190l0 + "]");
    }

    public long v() {
        return 0;
    }
}
