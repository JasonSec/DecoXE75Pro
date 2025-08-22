package mb;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.core.repository.b;
import com.tplink.cloud.repository.e;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class d extends b.c {

    /* renamed from: b  reason: collision with root package name */
    private TCAccountBean f48881b;

    /* renamed from: c  reason: collision with root package name */
    private final c f48882c;

    /* renamed from: d  reason: collision with root package name */
    private final kb.b f48883d;

    /* renamed from: e  reason: collision with root package name */
    private final List<a> f48884e = new ArrayList();

    public interface a {
        void a();
    }

    public d(TCAccountBean tCAccountBean, c cVar) {
        super(new kb.b(new ob.b(cVar)));
        this.f48881b = tCAccountBean;
        this.f48882c = cVar;
        kb.b bVar = (kb.b) this.f45931a;
        this.f48883d = bVar;
        bVar.o(tCAccountBean.getToken());
        if (this.f48881b.getAppServerUrl() == null) {
            this.f48881b.setAppServerUrl(cVar.m());
        }
        this.f48881b.setAppServerMap(cVar.j());
    }

    @NonNull
    public <T extends com.tplink.cloud.core.repository.a> T a(@NonNull Class<T> cls) {
        if (!e.class.isAssignableFrom(cls)) {
            return super.a(cls);
        }
        try {
            return (com.tplink.cloud.core.repository.a) cls.getConstructor(new Class[]{d.class}).newInstance(new Object[]{this});
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        }
    }

    public void b(a aVar) {
        if (aVar != null) {
            this.f48884e.add(aVar);
        }
    }

    public void c() {
        Iterator it2 = new ArrayList(this.f48884e).iterator();
        while (it2.hasNext()) {
            ((a) it2.next()).a();
        }
        this.f48884e.clear();
        kb.b bVar = this.f48883d;
        if (bVar != null) {
            bVar.l();
        }
    }

    public TCAccountBean d() {
        return this.f48881b;
    }

    public Map<String, Pair<String, Long>> e() {
        TCAccountBean tCAccountBean = this.f48881b;
        return tCAccountBean == null ? Collections.emptyMap() : tCAccountBean.getAppServerMap().isEmpty() ? this.f48882c.j() : this.f48881b.getAppServerMap();
    }

    public boolean equals(Object obj) {
        if ((obj instanceof d) && this.f48881b != null) {
            d dVar = (d) obj;
            if (dVar.d() != null) {
                if (this == obj) {
                    return true;
                }
                if (!xd.b.i(this.f48881b.getCloudUserName()) && !xd.b.i(dVar.d().getCloudUserName())) {
                    return this.f48881b.getCloudUserName().equals(dVar.d().getCloudUserName());
                }
            }
        }
        return false;
    }

    public String f() {
        TCAccountBean tCAccountBean = this.f48881b;
        if (tCAccountBean == null) {
            return null;
        }
        return tCAccountBean.getAppServerUrl();
    }

    public String g() {
        TCAccountBean tCAccountBean = this.f48881b;
        return (tCAccountBean == null || tCAccountBean.getAppServerUrl() == null) ? this.f48882c.m() : this.f48881b.getAppServerUrl();
    }

    public kb.b h() {
        return this.f48883d;
    }

    public c i() {
        return this.f48882c;
    }

    public void j(a aVar) {
        if (aVar != null) {
            this.f48884e.remove(aVar);
        }
    }

    public void k(TCAccountBean tCAccountBean) {
        this.f48881b = tCAccountBean;
        if (tCAccountBean != null) {
            this.f48883d.o(tCAccountBean.getToken());
        }
    }

    public void l(Map<String, Pair<String, Long>> map) {
        TCAccountBean tCAccountBean = this.f48881b;
        if (tCAccountBean != null) {
            tCAccountBean.setAppServerMap(map);
        }
    }

    public void m(String str) {
        TCAccountBean tCAccountBean = this.f48881b;
        if (tCAccountBean != null) {
            tCAccountBean.setAppServerUrl(str);
        }
    }

    public void n(String str, Pair<String, Long> pair) {
        TCAccountBean tCAccountBean = this.f48881b;
        if (tCAccountBean != null) {
            tCAccountBean.updateAppServerMap(str, pair);
        }
    }
}
