package yi;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import java.util.Comparator;

public final /* synthetic */ class a implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((ContactBean) obj).getContactName().compareToIgnoreCase(((ContactBean) obj2).getContactName());
    }
}
