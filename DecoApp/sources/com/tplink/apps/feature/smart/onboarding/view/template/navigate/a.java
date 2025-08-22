package com.tplink.apps.feature.smart.onboarding.view.template.navigate;

import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.feature.smart.onboarding.c;
import java.util.HashMap;
import java.util.Map;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final PageNavigationAction f41823a;

    /* renamed from: b  reason: collision with root package name */
    private final PageNavigationAction f41824b;

    /* renamed from: c  reason: collision with root package name */
    private final PageNavigationAction f41825c;

    /* renamed from: d  reason: collision with root package name */
    private final PageNavigationAction f41826d;

    /* renamed from: e  reason: collision with root package name */
    private final PageNavigationAction f41827e;

    public static final class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public PageNavigationAction f41828a = new PageNavigationAction(PageAction.NAVIGATE_FORWARD);
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public PageNavigationAction f41829b = new PageNavigationAction(PageAction.FINISH);
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public PageNavigationAction f41830c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public PageNavigationAction f41831d = new PageNavigationAction(PageAction.NAVIGATE_BACKWARD);
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public PageNavigationAction f41832e;

        public b() {
        }

        public b(a aVar) {
            this.f41828a = aVar.d();
            this.f41829b = aVar.e();
            this.f41830c = aVar.f();
            this.f41831d = aVar.a();
            this.f41832e = aVar.b();
        }

        public a f() {
            return new a(this);
        }

        public b g(PageNavigationAction pageNavigationAction) {
            this.f41831d = pageNavigationAction;
            return this;
        }

        public b h(PageNavigationAction pageNavigationAction) {
            this.f41832e = pageNavigationAction;
            return this;
        }

        public b i(PageNavigationAction pageNavigationAction) {
            this.f41828a = pageNavigationAction;
            return this;
        }

        public b j(PageNavigationAction pageNavigationAction) {
            this.f41829b = pageNavigationAction;
            return this;
        }

        public b k(PageNavigationAction pageNavigationAction) {
            this.f41830c = pageNavigationAction;
            return this;
        }
    }

    private a(b bVar) {
        this.f41823a = bVar.f41828a;
        this.f41824b = bVar.f41829b;
        this.f41825c = bVar.f41830c;
        this.f41826d = bVar.f41831d;
        this.f41827e = bVar.f41832e;
    }

    public PageNavigationAction a() {
        return this.f41826d;
    }

    public PageNavigationAction b() {
        return this.f41827e;
    }

    public Map<Integer, PageNavigationAction> c() {
        HashMap hashMap = new HashMap(16);
        if (this.f41823a != null) {
            hashMap.put(Integer.valueOf(c.d.primary_button), this.f41823a);
        }
        if (this.f41824b != null) {
            hashMap.put(Integer.valueOf(c.d.refresh_button), this.f41824b);
        }
        if (this.f41825c != null) {
            hashMap.put(Integer.valueOf(c.d.second_button), this.f41825c);
        }
        if (this.f41826d != null) {
            hashMap.put(Integer.valueOf(c.d.navigate_back_image_view), this.f41826d);
        }
        if (this.f41827e != null) {
            hashMap.put(Integer.valueOf(c.d.link_text_button), this.f41827e);
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return hashMap;
    }

    public PageNavigationAction d() {
        return this.f41823a;
    }

    public PageNavigationAction e() {
        return this.f41824b;
    }

    public PageNavigationAction f() {
        return this.f41825c;
    }
}
