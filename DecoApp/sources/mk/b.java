package mk;

import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;

public class b implements TextWatcher {

    /* renamed from: e  reason: collision with root package name */
    private static final String f87197e = "[A-Fa-f0-9]{0,2}";

    /* renamed from: f  reason: collision with root package name */
    private static final String f87198f = "([A-Fa-f0-9]{2}-)[A-Fa-f0-9]{0,2}";

    /* renamed from: g  reason: collision with root package name */
    private static final String f87199g = "([A-Fa-f0-9]{2}-){2}[A-Fa-f0-9]{0,2}";

    /* renamed from: h  reason: collision with root package name */
    private static final String f87200h = "([A-Fa-f0-9]{2}-){3}[A-Fa-f0-9]{0,2}";

    /* renamed from: i  reason: collision with root package name */
    private static final String f87201i = "([A-Fa-f0-9]{2}-){4}[A-Fa-f0-9]{0,2}";

    /* renamed from: j  reason: collision with root package name */
    private static final String f87202j = "([A-Fa-f0-9]{2}-){5}[A-Fa-f0-9]{0,2}";

    /* renamed from: k  reason: collision with root package name */
    private static final String f87203k = "^[0-9a-fA-F-]+$";

    /* renamed from: a  reason: collision with root package name */
    private final EditText f87204a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f87205b = false;

    /* renamed from: c  reason: collision with root package name */
    private String f87206c;

    /* renamed from: d  reason: collision with root package name */
    private int f87207d = 0;

    public b(EditText editText) {
        this.f87204a = editText;
        editText.setInputType(524288);
        editText.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilter.LengthFilter(17), new a()});
    }

    private boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return str.matches(str.length() < 3 ? f87197e : str.length() < 6 ? f87198f : str.length() < 9 ? f87199g : str.length() < 12 ? f87200h : str.length() < 15 ? f87201i : f87202j);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CharSequence c(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (i11 <= 0 || charSequence.toString().matches(f87203k)) {
            return null;
        }
        return "";
    }

    public void afterTextChanged(Editable editable) {
        String obj = editable.toString();
        if (!TextUtils.isEmpty(obj)) {
            if (!b(obj) && b(this.f87206c) && obj.matches(f87203k)) {
                String[] split = obj.replace("-", "").split("");
                StringBuilder sb2 = new StringBuilder();
                int i10 = "".equals(split[0]) ? 1 : 0;
                while (i10 < split.length - 1) {
                    sb2.append(split[i10]);
                    sb2.append(split[i10 + 1]);
                    sb2.append("-");
                    i10 += 2;
                }
                if (i10 == split.length - 1) {
                    sb2.append(split[i10]);
                }
                if (this.f87207d <= sb2.length()) {
                    i10 = this.f87207d;
                }
                if (!this.f87205b) {
                    if (this.f87207d > sb2.length()) {
                        i10 = sb2.length();
                    } else if (i10 < sb2.length() && sb2.substring(0, this.f87207d).endsWith("-")) {
                        i10++;
                    }
                }
                this.f87204a.setText(sb2.toString());
                this.f87204a.setSelection(i10);
            } else if (editable.length() % 3 != 2) {
            } else {
                if (this.f87205b) {
                    editable.delete(editable.length() - 1, editable.length());
                } else if (editable.length() < 15) {
                    editable.insert(editable.length(), "-");
                }
            }
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f87206c = charSequence.toString();
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        boolean z10 = i11 > i12;
        this.f87205b = z10;
        if (!z10) {
            i10 += i12;
        }
        this.f87207d = i10;
    }
}
