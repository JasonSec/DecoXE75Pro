package androidx.core.telephony.mbms;

import android.content.Context;
import android.os.Build;
import android.telephony.mbms.ServiceInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;
import java.util.Set;

public final class c {

    @RequiresApi(28)
    static class a {
        private a() {
        }

        static CharSequence a(Context context, ServiceInfo serviceInfo) {
            Set a10 = serviceInfo.getNamedContentLocales();
            if (a10.isEmpty()) {
                return null;
            }
            String[] strArr = new String[a10.size()];
            int i10 = 0;
            for (Locale languageTag : serviceInfo.getNamedContentLocales()) {
                strArr[i10] = languageTag.toLanguageTag();
                i10++;
            }
            Locale firstMatch = context.getResources().getConfiguration().getLocales().getFirstMatch(strArr);
            if (firstMatch == null) {
                return null;
            }
            return serviceInfo.getNameForLocale(firstMatch);
        }
    }

    private c() {
    }

    @Nullable
    public static CharSequence a(@NonNull Context context, @NonNull ServiceInfo serviceInfo) {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.a(context, serviceInfo);
        }
        return null;
    }
}
