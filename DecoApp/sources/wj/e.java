package wj;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class e {

    /* renamed from: g  reason: collision with root package name */
    public static final int f87501g = 3;

    /* renamed from: h  reason: collision with root package name */
    public static final float f87502h = 0.74f;

    /* renamed from: i  reason: collision with root package name */
    public static final float f87503i = 0.4f;

    /* renamed from: j  reason: collision with root package name */
    public static final float f87504j = 0.7f;

    /* renamed from: a  reason: collision with root package name */
    private int f87505a = 3;

    /* renamed from: b  reason: collision with root package name */
    private int f87506b = 0;

    /* renamed from: c  reason: collision with root package name */
    private float f87507c = 0.74f;

    /* renamed from: d  reason: collision with root package name */
    private String f87508d;

    /* renamed from: e  reason: collision with root package name */
    private List<Map<Character, Integer>> f87509e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private String f87510f;

    public e() {
    }

    public e(int i10, float f10) {
        this.f87505a = i10;
        this.f87507c = f10;
    }

    private void a(String str) {
        this.f87508d = str;
        this.f87506b++;
        if (this.f87509e.isEmpty()) {
            this.f87509e = new ArrayList(str.length());
            for (int i10 = 0; i10 < str.length(); i10++) {
                this.f87509e.add(new HashMap());
            }
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char charAt = str.charAt(i11);
            Map map = this.f87509e.get(i11);
            Integer num = (Integer) map.get(Character.valueOf(charAt));
            if (num == null) {
                num = 0;
            }
            map.put(Character.valueOf(charAt), Integer.valueOf(num.intValue() + 1));
            Map.Entry entry = null;
            for (Map.Entry entry2 : map.entrySet()) {
                if (entry2.getValue() != null && (entry == null || ((Integer) entry2.getValue()).intValue() > ((Integer) entry.getValue()).intValue())) {
                    entry = entry2;
                }
            }
            if (entry != null) {
                sb2.append(entry.getKey());
            }
        }
        this.f87510f = sb2.toString();
    }

    private String b() {
        if (this.f87506b < this.f87505a) {
            return null;
        }
        return this.f87510f;
    }

    private boolean c() {
        return this.f87506b == 0;
    }

    private void g() {
        this.f87508d = null;
        this.f87506b = 0;
        this.f87509e.clear();
    }

    private float h(String str, String str2) {
        if (str == null || str2 == null || str.length() != str2.length()) {
            return 0.0f;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) == str2.charAt(i11)) {
                i10++;
            }
        }
        return ((float) i10) / ((float) str.length());
    }

    @Nullable
    public String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!c() && str.length() != this.f87508d.length()) {
            g();
        }
        a(str);
        return b();
    }

    @Nullable
    public String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!c() && h(str, this.f87508d) <= this.f87507c) {
            g();
        }
        a(str);
        return b();
    }

    @Nullable
    public String f(String str, int i10) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.length() < i10 || i10 < 1) {
            return "";
        }
        if (!c()) {
            String substring = str.substring(str.length() - i10);
            String str2 = this.f87508d;
            if (h(substring, str2.substring(str2.length() - i10)) <= this.f87507c) {
                g();
            }
        }
        a(str);
        return b();
    }
}
