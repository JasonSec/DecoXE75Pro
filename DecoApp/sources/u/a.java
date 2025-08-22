package u;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f16433a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final int f16434b = 2;

    /* renamed from: c  reason: collision with root package name */
    public static final int f16435c = 4;

    /* renamed from: d  reason: collision with root package name */
    public static final int f16436d = 8;

    /* renamed from: e  reason: collision with root package name */
    public static final int f16437e = 32;

    /* renamed from: f  reason: collision with root package name */
    public static final int f16438f = -1;

    /* renamed from: g  reason: collision with root package name */
    public static final int f16439g = 2;

    /* renamed from: h  reason: collision with root package name */
    public static final int f16440h = 4;

    /* renamed from: i  reason: collision with root package name */
    public static final int f16441i = 8;

    /* renamed from: j  reason: collision with root package name */
    public static final int f16442j = 16;

    /* renamed from: k  reason: collision with root package name */
    public static final int f16443k = 32;

    private a() {
    }

    @NonNull
    public static String a(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 8 ? AntivirusInfoType.UNKNOWN : "CAPABILITY_CAN_FILTER_KEY_EVENTS" : "CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY" : "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION" : "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT";
    }

    @NonNull
    public static String b(int i10) {
        StringBuilder sb2 = new StringBuilder();
        String str = "[";
        while (true) {
            sb2.append(str);
            while (i10 > 0) {
                int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(i10);
                i10 &= ~numberOfTrailingZeros;
                if (sb2.length() > 1) {
                    sb2.append(", ");
                }
                if (numberOfTrailingZeros == 1) {
                    str = "FEEDBACK_SPOKEN";
                } else if (numberOfTrailingZeros == 2) {
                    str = "FEEDBACK_HAPTIC";
                } else if (numberOfTrailingZeros == 4) {
                    str = "FEEDBACK_AUDIBLE";
                } else if (numberOfTrailingZeros == 8) {
                    str = "FEEDBACK_VISUAL";
                } else if (numberOfTrailingZeros == 16) {
                    str = "FEEDBACK_GENERIC";
                }
            }
            sb2.append("]");
            return sb2.toString();
        }
    }

    @Nullable
    public static String c(int i10) {
        if (i10 == 1) {
            return "DEFAULT";
        }
        if (i10 == 2) {
            return "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS";
        }
        if (i10 == 4) {
            return "FLAG_REQUEST_TOUCH_EXPLORATION_MODE";
        }
        if (i10 == 8) {
            return "FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
        }
        if (i10 == 16) {
            return "FLAG_REPORT_VIEW_IDS";
        }
        if (i10 != 32) {
            return null;
        }
        return "FLAG_REQUEST_FILTER_KEY_EVENTS";
    }

    public static int d(@NonNull AccessibilityServiceInfo accessibilityServiceInfo) {
        return accessibilityServiceInfo.getCapabilities();
    }

    @Nullable
    public static String e(@NonNull AccessibilityServiceInfo accessibilityServiceInfo, @NonNull PackageManager packageManager) {
        return accessibilityServiceInfo.loadDescription(packageManager);
    }
}
