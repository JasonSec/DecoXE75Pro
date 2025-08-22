package bf;

import com.tplink.tmp.transport.TransportLayerException;
import com.tplink.tmp.transport.a;
import com.tplink.tmp.transport.ata.g;
import com.tplink.tmp.transport.ble.e;
import com.tplink.tmp.transport.ble.f;
import com.tplink.tmp.transport.k;
import com.tplink.tmp.transport.l;
import com.tplink.tmp.transport.ssh2.h;
import com.tplink.tmp.transport.ssh2.i;
import io.reactivex.annotations.NonNull;

public final class b implements l {
    private b() {
    }

    public static b b() {
        return new b();
    }

    @NonNull
    public k a(a aVar) {
        if (aVar.e() != null) {
            String e10 = aVar.e();
            e10.hashCode();
            char c10 = 65535;
            switch (e10.hashCode()) {
                case 65134:
                    if (e10.equals(g.f57986n)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 65851:
                    if (e10.equals(e.f58000n)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 83163:
                    if (e10.equals("TLS")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 2554698:
                    if (e10.equals(h.f58044m)) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    return com.tplink.tmp.transport.ata.h.b().a(aVar);
                case 1:
                    return f.b().a(aVar);
                case 2:
                    return com.tplink.tmp.transport.tls.l.b().a(aVar);
                case 3:
                    return i.b().a(aVar);
                default:
                    throw new TransportLayerException(-1201, (Throwable) new UnsupportedOperationException(String.format("Transport Type %s is not supported yet.", new Object[]{aVar.e()})));
            }
        } else {
            throw new TransportLayerException(-1201, (Throwable) new UnsupportedOperationException(String.format("Transport Type %s is not supported yet.", new Object[]{aVar.e()})));
        }
    }
}
