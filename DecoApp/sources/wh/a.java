package wh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.portforwarding.bean.PortDevice;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.viewmodel.h0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class a extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f68283e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final q4.a f68284f = ClientModule.f72455a.a(this.f60585c);

    /* renamed from: g  reason: collision with root package name */
    private final f0<List<PortDevice>> f68285g = new f0<>();

    public a(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d();
    }

    private void d() {
        ArrayList arrayList = new ArrayList();
        for (ClientBean clientBean : new ArrayList(this.f68283e.u0())) {
            if (!clientBean.isOnlyIPV6Client() && (this.f60585c.x9(3) || h0.f73000b.equals(clientBean.getInterfaceType()) || h0.f73003e.equals(clientBean.getInterfaceType()))) {
                PortDevice portDevice = new PortDevice(clientBean);
                portDevice.setClientModel(this.f68284f.m(clientBean.getMac()));
                arrayList.add(portDevice);
            }
        }
        Collections.sort(arrayList);
        this.f68285g.q(arrayList);
    }

    public LiveData<List<PortDevice>> c() {
        return this.f68285g;
    }
}
