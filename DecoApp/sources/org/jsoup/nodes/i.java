package org.jsoup.nodes;

import com.tplink.lib.networktoolsbox.common.utils.h;
import com.tplink.tpm5.component.more.dslsetting.view.DSLSettingDialogFragment;
import com.tplink.tpm5.component.more.wan.repository.bo.result.CellularWanResult;
import ip.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jsoup.Connection;
import org.jsoup.helper.b;
import org.jsoup.helper.c;
import org.jsoup.parser.f;
import org.jsoup.select.Elements;

public class i extends Element {

    /* renamed from: k  reason: collision with root package name */
    private final Elements f103032k = new Elements();

    public i(f fVar, String str, b bVar) {
        super(fVar, str, bVar);
    }

    /* access modifiers changed from: protected */
    public void U(k kVar) {
        super.U(kVar);
        this.f103032k.remove(kVar);
    }

    public i k2(Element element) {
        this.f103032k.add(element);
        return this;
    }

    public Elements l2() {
        return this.f103032k;
    }

    public List<Connection.b> m2() {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.f103032k.iterator();
        while (it2.hasNext()) {
            Element element = (Element) it2.next();
            if (element.Y1().h() && !element.A(CellularWanResult.CellularWanStatus.DISABLED)) {
                String h10 = element.h("name");
                if (h10.length() != 0) {
                    String h11 = element.h("type");
                    if (DSLSettingDialogFragment.f62628y2.equals(element.Z1())) {
                        Iterator it3 = element.T1("option[selected]").iterator();
                        boolean z10 = false;
                        while (it3.hasNext()) {
                            arrayList.add(b.c.a(h10, ((Element) it3.next()).f2()));
                            z10 = true;
                        }
                        if (!z10) {
                            element = element.T1("option").first();
                            if (element == null) {
                            }
                        }
                    } else if ("checkbox".equalsIgnoreCase(h11) || "radio".equalsIgnoreCase(h11)) {
                        if (element.A("checked")) {
                            if (element.f2().length() <= 0) {
                                str = "on";
                                arrayList.add(b.c.a(h10, str));
                            }
                        }
                    }
                    str = element.f2();
                    arrayList.add(b.c.a(h10, str));
                }
            }
        }
        return arrayList;
    }

    public Connection n2() {
        String a10 = A(h.f54092e) ? a(h.f54092e) : k();
        c.i(a10, "Could not determine a form action URL for submit. Ensure you set a base URI when parsing.");
        return a.d(a10).e(m2()).n(h("method").toUpperCase().equals("POST") ? Connection.Method.POST : Connection.Method.GET);
    }
}
