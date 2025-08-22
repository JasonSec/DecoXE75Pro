package kj;

import androidx.annotation.NonNull;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;

public class g implements Comparable<g> {

    /* renamed from: a  reason: collision with root package name */
    private OwnerBean f87080a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f87081b;

    public g(OwnerBean ownerBean, boolean z10) {
        this.f87081b = z10;
        this.f87080a = ownerBean;
    }

    /* renamed from: a */
    public int compareTo(@NonNull g gVar) {
        if (gVar.c() == null && c() == null) {
            return 0;
        }
        if (gVar.c() == null) {
            return 1;
        }
        if (c() == null) {
            return -1;
        }
        if (gVar.c().getName() == null && c().getName() == null) {
            return 0;
        }
        if (gVar.c().getName() == null) {
            return 1;
        }
        if (c().getName() == null) {
            return -1;
        }
        return c().getName().compareToIgnoreCase(gVar.c().getName());
    }

    public OwnerBean c() {
        return this.f87080a;
    }

    public boolean e() {
        return this.f87081b;
    }

    public void g(OwnerBean ownerBean) {
        this.f87080a = ownerBean;
    }

    public void h(boolean z10) {
        this.f87081b = z10;
    }
}
