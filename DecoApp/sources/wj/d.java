package wj;

import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.util.regex.Pattern;

public class d extends b {

    /* renamed from: i  reason: collision with root package name */
    public static final String f87497i = "^(Deco)[\\s-_.][a-fA-F\\d]{4}$";

    /* renamed from: j  reason: collision with root package name */
    private static final float f87498j = 0.82f;

    /* renamed from: k  reason: collision with root package name */
    public static final String f87499k = "SSID:";

    /* renamed from: h  reason: collision with root package name */
    private final e f87500h = new e(4, 0.7f);

    private String f(String str) {
        String e10 = this.f87500h.e(str);
        return TextUtils.isEmpty(e10) ? "" : e10;
    }

    public Boolean b(String str) {
        return Boolean.valueOf(str.contains(f87499k) && str.length() > 5 && str.substring(5).replace("Č", "C").replace("O", "0").replace("I", TerminalMeta.ANDROID).replace(c.f87493e, "Deco_").replace("Deco.", "Deco_").replace("Deco-", "Deco_").replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "").matches(Pattern.compile(f87497i).toString()));
    }

    public String c(String str, Float f10) {
        String trim = str.substring(str.indexOf(f87499k) + 5).replace("Č", "C").replace("O", "0").replace("I", TerminalMeta.ANDROID).replace(c.f87493e, "Deco_").replace("Deco.", "Deco_").replace("Deco-", "Deco_").replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "").trim();
        return TextUtils.isEmpty(trim) ? "" : f10.floatValue() > f87498j ? trim : f(trim);
    }
}
