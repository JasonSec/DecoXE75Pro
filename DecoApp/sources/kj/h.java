package kj;

import androidx.annotation.NonNull;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import xd.a;

public class h implements Comparable<h> {

    /* renamed from: a  reason: collision with root package name */
    private OwnerBean f87082a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f87083b;

    public h(OwnerBean ownerBean, boolean z10) {
        this.f87083b = z10;
        this.f87082a = ownerBean;
    }

    /* renamed from: a */
    public int compareTo(@NonNull h hVar) {
        if (hVar.c() == null && c() == null) {
            return 0;
        }
        if (hVar.c() == null) {
            return 1;
        }
        if (c() == null) {
            return -1;
        }
        if (hVar.c().getName() == null && c().getName() == null) {
            return 0;
        }
        if (hVar.c().getName() == null) {
            return 1;
        }
        if (c().getName() == null) {
            return -1;
        }
        return a.a(c().getName()).compareToIgnoreCase(a.a(hVar.c().getName()));
    }

    public OwnerBean c() {
        return this.f87082a;
    }

    public boolean e() {
        return this.f87083b;
    }

    public void g(OwnerBean ownerBean) {
        this.f87082a = ownerBean;
    }

    public void h(boolean z10) {
        this.f87083b = z10;
    }
}
