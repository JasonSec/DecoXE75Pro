package com.tplink.tpm5.component.quicksetup.view.common;

import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import java.util.HashMap;
import java.util.Map;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final PageNavigationAction f77827a;

    /* renamed from: b  reason: collision with root package name */
    private final PageNavigationAction f77828b;

    /* renamed from: c  reason: collision with root package name */
    private final PageNavigationAction f77829c;

    /* renamed from: d  reason: collision with root package name */
    private final PageNavigationAction f77830d;

    /* renamed from: e  reason: collision with root package name */
    private final PageNavigationAction f77831e;

    /* renamed from: f  reason: collision with root package name */
    private final PageNavigationAction f77832f;

    public static final class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public PageNavigationAction f77833a = new PageNavigationAction(PageAction.NAVIGATE_BACKWARD);
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public PageNavigationAction f77834b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public PageNavigationAction f77835c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public PageNavigationAction f77836d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public PageNavigationAction f77837e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public PageNavigationAction f77838f;

        public b() {
            PageAction pageAction = PageAction.NAVIGATE_FORWARD;
            this.f77837e = new PageNavigationAction(pageAction);
            this.f77838f = new PageNavigationAction(pageAction);
        }

        public b(a aVar) {
            PageAction pageAction = PageAction.NAVIGATE_FORWARD;
            this.f77837e = new PageNavigationAction(pageAction);
            this.f77838f = new PageNavigationAction(pageAction);
            this.f77833a = aVar.a();
            this.f77834b = aVar.b();
            this.f77835c = aVar.c();
            this.f77836d = aVar.g();
            this.f77837e = aVar.f();
            this.f77838f = aVar.d();
        }

        public a g() {
            return new a(this);
        }

        public b h(PageNavigationAction pageNavigationAction) {
            this.f77833a = pageNavigationAction;
            return this;
        }

        public b i(PageNavigationAction pageNavigationAction) {
            this.f77834b = pageNavigationAction;
            return this;
        }

        public b j(PageNavigationAction pageNavigationAction) {
            this.f77835c = pageNavigationAction;
            return this;
        }

        public b k(PageNavigationAction pageNavigationAction) {
            this.f77838f = pageNavigationAction;
            return this;
        }

        public b l(PageNavigationAction pageNavigationAction) {
            this.f77837e = pageNavigationAction;
            return this;
        }

        public b m(PageNavigationAction pageNavigationAction) {
            this.f77836d = pageNavigationAction;
            return this;
        }
    }

    private a(b bVar) {
        this.f77827a = bVar.f77833a;
        this.f77828b = bVar.f77834b;
        this.f77829c = bVar.f77835c;
        this.f77830d = bVar.f77836d;
        this.f77831e = bVar.f77837e;
        this.f77832f = bVar.f77838f;
    }

    public PageNavigationAction a() {
        return this.f77827a;
    }

    public PageNavigationAction b() {
        return this.f77828b;
    }

    public PageNavigationAction c() {
        return this.f77829c;
    }

    public PageNavigationAction d() {
        return this.f77832f;
    }

    public Map<Integer, PageNavigationAction> e() {
        HashMap hashMap = new HashMap(16);
        if (this.f77827a != null) {
            hashMap.put(Integer.valueOf(R.id.navigate_back_image_view), this.f77827a);
        }
        if (this.f77828b != null) {
            hashMap.put(Integer.valueOf(R.id.navigate_end_image_view), this.f77828b);
        }
        if (this.f77829c != null) {
            hashMap.put(Integer.valueOf(R.id.link_text_button), this.f77829c);
        }
        if (this.f77830d != null) {
            hashMap.put(Integer.valueOf(R.id.single_line_text), this.f77830d);
        }
        if (this.f77831e != null) {
            hashMap.put(Integer.valueOf(R.id.primary_button), this.f77831e);
        }
        if (this.f77832f != null) {
            hashMap.put(Integer.valueOf(R.id.next_button), this.f77832f);
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return hashMap;
    }

    public PageNavigationAction f() {
        return this.f77831e;
    }

    public PageNavigationAction g() {
        return this.f77830d;
    }
}
