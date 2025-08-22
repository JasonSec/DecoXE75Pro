package lj;

import com.tplink.apps.network.manager.model.GenericDevice;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private GenericDevice f87152a;

    /* renamed from: b  reason: collision with root package name */
    private int f87153b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f87154c;

    public a(GenericDevice genericDevice) {
        this.f87154c = false;
        this.f87152a = genericDevice;
    }

    public a(GenericDevice genericDevice, int i10) {
        this.f87154c = false;
        this.f87152a = genericDevice;
        this.f87153b = i10;
    }

    public a(GenericDevice genericDevice, int i10, boolean z10) {
        this.f87152a = genericDevice;
        this.f87153b = i10;
        this.f87154c = z10;
    }

    public a(GenericDevice genericDevice, boolean z10) {
        this.f87152a = genericDevice;
        this.f87154c = z10;
    }

    public GenericDevice a() {
        return this.f87152a;
    }

    public int b() {
        return this.f87153b;
    }

    public boolean c() {
        return this.f87154c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f87153b != aVar.b() || this.f87154c != aVar.c()) {
            return false;
        }
        GenericDevice genericDevice = this.f87152a;
        GenericDevice a10 = aVar.a();
        return genericDevice != null ? genericDevice.equals(a10) : a10 == null;
    }

    public int hashCode() {
        int hashCode = ((Integer.valueOf(this.f87153b).hashCode() * 31) + Boolean.valueOf(this.f87154c).hashCode()) * 31;
        GenericDevice genericDevice = this.f87152a;
        return hashCode + (genericDevice != null ? genericDevice.hashCode() : 0);
    }
}
