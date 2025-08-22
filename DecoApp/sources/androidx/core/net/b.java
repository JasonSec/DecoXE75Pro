package androidx.core.net;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.r;
import com.tplink.tpm5.component.account.cooperation.view.l;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.text.y;

public final class b {

    /* renamed from: b  reason: collision with root package name */
    public static final String f9145b = "mailto:";

    /* renamed from: c  reason: collision with root package name */
    private static final String f9146c = "mailto";

    /* renamed from: d  reason: collision with root package name */
    private static final String f9147d = "to";

    /* renamed from: e  reason: collision with root package name */
    private static final String f9148e = "body";

    /* renamed from: f  reason: collision with root package name */
    private static final String f9149f = "cc";

    /* renamed from: g  reason: collision with root package name */
    private static final String f9150g = "bcc";

    /* renamed from: h  reason: collision with root package name */
    private static final String f9151h = "subject";

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, String> f9152a = new HashMap<>();

    private b() {
    }

    public static boolean g(@Nullable Uri uri) {
        return uri != null && f9146c.equals(uri.getScheme());
    }

    public static boolean h(@Nullable String str) {
        return str != null && str.startsWith(f9145b);
    }

    @NonNull
    public static b i(@NonNull Uri uri) throws ParseException {
        return j(uri.toString());
    }

    @NonNull
    public static b j(@NonNull String str) throws ParseException {
        String str2;
        String str3;
        r.l(str);
        if (h(str)) {
            int indexOf = str.indexOf(35);
            if (indexOf != -1) {
                str = str.substring(0, indexOf);
            }
            int indexOf2 = str.indexOf(63);
            if (indexOf2 == -1) {
                str3 = Uri.decode(str.substring(7));
                str2 = null;
            } else {
                str3 = Uri.decode(str.substring(7, indexOf2));
                str2 = str.substring(indexOf2 + 1);
            }
            b bVar = new b();
            if (str2 != null) {
                for (String split : str2.split(l.f58374u)) {
                    String[] split2 = split.split("=", 2);
                    if (split2.length != 0) {
                        bVar.f9152a.put(Uri.decode(split2[0]).toLowerCase(Locale.ROOT), split2.length > 1 ? Uri.decode(split2[1]) : null);
                    }
                }
            }
            String f10 = bVar.f();
            if (f10 != null) {
                str3 = str3 + ", " + f10;
            }
            bVar.f9152a.put("to", str3);
            return bVar;
        }
        throw new ParseException("Not a mailto scheme");
    }

    @Nullable
    public String a() {
        return this.f9152a.get(f9150g);
    }

    @Nullable
    public String b() {
        return this.f9152a.get(f9148e);
    }

    @Nullable
    public String c() {
        return this.f9152a.get(f9149f);
    }

    @Nullable
    public Map<String, String> d() {
        return this.f9152a;
    }

    @Nullable
    public String e() {
        return this.f9152a.get(f9151h);
    }

    @Nullable
    public String f() {
        return this.f9152a.get("to");
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(f9145b);
        sb2.append('?');
        for (Map.Entry next : this.f9152a.entrySet()) {
            sb2.append(Uri.encode((String) next.getKey()));
            sb2.append('=');
            sb2.append(Uri.encode((String) next.getValue()));
            sb2.append(y.f92897d);
        }
        return sb2.toString();
    }
}
