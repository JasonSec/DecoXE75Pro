package bj;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.TelephonyDeviceBean;
import java.util.Comparator;

public final /* synthetic */ class g implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((TelephonyDeviceBean) obj).getName().compareTo(((TelephonyDeviceBean) obj2).getName());
    }
}
