package na;

import com.tplink.apps.network.kasa.base.exceptions.IOTException;
import com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException;
import com.tplink.apps.network.kasa.base.exceptions.MandatoryParameterMissingException;
import java.util.List;

public class c {
    private c() {
    }

    public static <T> void a(T t10, String str) {
        if (t10 == null) {
            throw new MandatoryParameterMissingException(str);
        } else if (t10 instanceof String) {
            if (e((String) t10)) {
                throw new MandatoryParameterMissingException(str);
            }
        } else if ((t10 instanceof List) && ((List) t10).size() == 0) {
            throw new MandatoryParameterMissingException(str);
        }
    }

    public static int b(IOTException iOTException) {
        return iOTException.getErrorCode().intValue();
    }

    public static int c(IOTRuntimeException iOTRuntimeException) {
        return iOTRuntimeException.getErrorCode().intValue();
    }

    public static int d(Throwable th2, int i10) {
        return th2 instanceof IOTRuntimeException ? c((IOTRuntimeException) th2) : th2 instanceof IOTException ? b((IOTException) th2) : i10;
    }

    private static boolean e(String str) {
        return str == null || str.trim().length() == 0;
    }
}
