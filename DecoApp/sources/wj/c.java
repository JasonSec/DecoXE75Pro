package wj;

import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.mlkit.vision.text.b;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.util.regex.Pattern;

public class c extends a {

    /* renamed from: c  reason: collision with root package name */
    public static final String f87491c = "^[a-zA-Z\\d-().:]+$";

    /* renamed from: d  reason: collision with root package name */
    private static final String f87492d = "VIN";

    /* renamed from: e  reason: collision with root package name */
    public static final String f87493e = "Deco ";

    /* renamed from: f  reason: collision with root package name */
    public static final float f87494f = 0.8f;

    /* renamed from: g  reason: collision with root package name */
    public static final float f87495g = 0.6f;

    /* renamed from: b  reason: collision with root package name */
    private final e f87496b = new e(3, 0.4f);

    private Boolean d(String str) {
        return Boolean.valueOf(!str.contains(d.f87499k) && str.contains(f87493e) && !str.contains(f87492d));
    }

    private String e(String str) {
        OnboardingDeviceModel fromModelForOcr = OnboardingDeviceModel.fromModelForOcr(str);
        String model = fromModelForOcr != null ? fromModelForOcr.getModel() : "";
        if (TextUtils.isEmpty(str) || !TextUtils.isEmpty(model)) {
            return model;
        }
        String str2 = str.replace(f87493e, "").split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)[0];
        int indexOf = str2.indexOf(40);
        return indexOf != -1 ? str2.substring(0, indexOf) : str2;
    }

    private String f(String str) {
        String e10 = this.f87496b.e(str);
        if (TextUtils.isEmpty(e10)) {
            return "";
        }
        OnboardingDeviceModel fromModelForOcr = OnboardingDeviceModel.fromModelForOcr(e10);
        if (fromModelForOcr != null) {
            return fromModelForOcr.getModel();
        }
        OnboardingDeviceModel fromModel = OnboardingDeviceModel.fromModel(e10);
        return fromModel != null ? fromModel.getModel() : "";
    }

    public Boolean a(b.C0278b bVar) {
        if (!b(bVar.h()).booleanValue()) {
            return Boolean.FALSE;
        }
        if (bVar.f() < 0.6f) {
            return Boolean.FALSE;
        }
        for (b.a next : bVar.g()) {
            int size = next.g().size() - 1;
            while (true) {
                if (size >= 0) {
                    b.c cVar = next.g().get(size);
                    if ((cVar.g().equals("8") || cVar.g().equals("6")) && ((double) cVar.f()) < 0.75d) {
                        return Boolean.FALSE;
                    }
                    size--;
                }
            }
        }
        return Boolean.TRUE;
    }

    public Boolean b(String str) {
        return Boolean.valueOf(d(str).booleanValue() && str.substring(str.indexOf(f87493e)).replace(f87493e, "").replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "").matches(Pattern.compile(f87491c).toString()));
    }

    public String c(String str, Float f10) {
        String e10 = e(str.substring(str.indexOf(f87493e)).replace("I", TerminalMeta.ANDROID).replace("Deco", "").replace("-", "").trim());
        if (TextUtils.isEmpty(e10)) {
            return "";
        }
        if (f10.floatValue() > 0.8f) {
            OnboardingDeviceModel fromModelForOcr = OnboardingDeviceModel.fromModelForOcr(e10);
            if (fromModelForOcr != null) {
                return fromModelForOcr.getModel();
            }
            OnboardingDeviceModel fromModel = OnboardingDeviceModel.fromModel(e10);
            if (fromModel != null) {
                return fromModel.getModel();
            }
        }
        return f(e10);
    }
}
