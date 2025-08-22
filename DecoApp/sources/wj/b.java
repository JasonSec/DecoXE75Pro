package wj;

import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.mlkit.vision.text.b;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f87485c = "^(MAC:)[A-Z\\d]{2}([-:.]?[A-Z\\d]{2})([-:.]?[A-Z\\d]{2})([-:.]?[A-Z\\d]{2})([-:.]?[A-Z\\d]{2})([-:.]?[A-Z\\d]{2})";

    /* renamed from: d  reason: collision with root package name */
    private static final float f87486d = 0.8f;

    /* renamed from: e  reason: collision with root package name */
    private static final String f87487e = "^[a-fA-F\\d]$";

    /* renamed from: f  reason: collision with root package name */
    private static final String f87488f = "MAC:";

    /* renamed from: g  reason: collision with root package name */
    public static final String f87489g = "^[a-fA-F\\d]{12}$";

    /* renamed from: b  reason: collision with root package name */
    private final e f87490b = new e(3, 0.74f);

    private String d(String str) {
        Matcher matcher = Pattern.compile(f87485c).matcher(str);
        while (matcher.find()) {
            str = matcher.group();
        }
        return str;
    }

    private String e(String str) {
        String f10 = this.f87490b.f(str, 4);
        return TextUtils.isEmpty(f10) ? "" : f10.replaceAll("(.{2})", "-$1").replaceFirst("-", "");
    }

    public Boolean a(b.C0278b bVar) {
        if (bVar.f() < 0.7f) {
            return Boolean.FALSE;
        }
        Iterator<b.a> it2 = bVar.g().iterator();
        if (!it2.hasNext()) {
            return Boolean.FALSE;
        }
        b.a next = it2.next();
        int i10 = 0;
        for (int size = next.g().size() - 1; size >= 0; size--) {
            b.c cVar = next.g().get(size);
            if (cVar.g().matches(Pattern.compile(f87487e).toString())) {
                i10++;
                if ((cVar.g().equals("8") || cVar.g().equals("6")) && ((double) cVar.f()) < 0.82d) {
                    return Boolean.FALSE;
                }
                if (!cVar.g().equals("O") && !cVar.g().equals("0") && !cVar.g().equals(TerminalMeta.ANDROID) && !cVar.g().equals("I") && ((double) cVar.f()) < 0.5d) {
                    return Boolean.FALSE;
                }
                if (i10 == 4) {
                    break;
                }
            }
        }
        return Boolean.TRUE;
    }

    public Boolean b(String str) {
        String d10 = d(str);
        if (TextUtils.isEmpty(d10)) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(d10.contains(f87488f) && d10.length() > 4 && d10.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "").replace("Č", "C").replace("O", "0").replace("I", TerminalMeta.ANDROID).matches(Pattern.compile(f87485c).toString()));
    }

    public String c(String str, Float f10) {
        String d10 = d(str);
        if (TextUtils.isEmpty(d10)) {
            return "";
        }
        String replace = d10.substring(d10.indexOf(f87488f) + 4).replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "").replace("-", "").replace(":", "").replace("\\.", "").replace("Č", "C").replace("O", "0").replace("I", TerminalMeta.ANDROID);
        return TextUtils.isEmpty(replace) ? "" : f10.floatValue() > 0.8f ? replace : e(replace);
    }
}
