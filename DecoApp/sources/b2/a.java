package b2;

import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;

public final class a {
    private a() throws Exception {
        throw new Exception("This class is not instantiable!");
    }

    public static Bundle a(int i10, String[] strArr) {
        Bundle bundle = new Bundle();
        bundle.putInt(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val, i10);
        if (i10 == 1 && strArr != null) {
            bundle.putStringArray(AuthzConstants.BUNDLE_KEY.REJECTED_SCOPE_LIST.val, strArr);
        }
        return bundle;
    }

    public static Bundle b(AuthError authError) {
        return AuthError.getErrorBundle(authError);
    }

    public static Bundle c(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }
}
