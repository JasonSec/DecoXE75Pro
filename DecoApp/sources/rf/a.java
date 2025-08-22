package rf;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.util.n;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;

public class a {
    private a() {
    }

    public static n<String, Bundle> a(String str, String str2, String str3) {
        return b(str, str2, str3, -1);
    }

    public static n<String, Bundle> b(String str, String str2, String str3, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, str);
        bundle.putString("label", str2);
        bundle.putString("module", str3);
        if (i10 >= 0) {
            bundle.putInt("extra_idx", i10);
        }
        return n.a("tplink://modular.platform/feature/account/subscription/billing", bundle);
    }

    public static n<String, Bundle> c(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, str);
        bundle.putString("label", str2);
        bundle.putString("module", str3);
        if (!TextUtils.isEmpty(str4)) {
            bundle.putString("appEntry", str4);
        }
        return n.a("tplink://modular.platform/feature/account/subscription/billing", bundle);
    }
}
