package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.v;
import com.google.firebase.messaging.Constants;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.dslsetting.view.DSLSettingDialogFragment;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import com.tplink.tpm5.component.network.client.viewmodel.h0;
import com.tplink.tpm5.component.quicksetup.view.common.c;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.HashMap;
import java.util.Map;
import org.jsoup.internal.b;

public class f {

    /* renamed from: k  reason: collision with root package name */
    private static final Map<String, f> f103130k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    private static final String[] f103131l;

    /* renamed from: m  reason: collision with root package name */
    private static final String[] f103132m = {"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", DeviceTopologyBean.PlcSignal.STRONG, "dfn", e.f17505f, "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "a", "img", "br", "wbr", a.c.f59462w, "q", "sub", "sup", "bdo", "iframe", "embed", "span", VoiceSettingInputFragment.f69184y2, DSLSettingDialogFragment.f62628y2, "textarea", "label", a0.B, "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", Constants.ScionAnalytics.PARAM_SOURCE, "track", org.bouncycastle.i18n.a.f16330k, "command", c.N, "area", "basefont", "bgsound", "menuitem", "param", Constants.ScionAnalytics.PARAM_SOURCE, "track", "data", "bdi", "s"};

    /* renamed from: n  reason: collision with root package name */
    private static final String[] f103133n = {"meta", "link", "base", v.a.L, "img", "br", "wbr", "embed", "hr", VoiceSettingInputFragment.f69184y2, "keygen", "col", "command", c.N, "area", "basefont", "bgsound", "menuitem", "param", Constants.ScionAnalytics.PARAM_SOURCE, "track"};

    /* renamed from: o  reason: collision with root package name */
    private static final String[] f103134o = {"title", "a", "p", "h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s"};

    /* renamed from: p  reason: collision with root package name */
    private static final String[] f103135p = {"pre", "plaintext", "title", "textarea"};

    /* renamed from: q  reason: collision with root package name */
    private static final String[] f103136q = {a0.B, "fieldset", VoiceSettingInputFragment.f69184y2, "keygen", "object", "output", DSLSettingDialogFragment.f62628y2, "textarea"};

    /* renamed from: r  reason: collision with root package name */
    private static final String[] f103137r = {VoiceSettingInputFragment.f69184y2, "keygen", "object", DSLSettingDialogFragment.f62628y2, "textarea"};

    /* renamed from: a  reason: collision with root package name */
    private String f103138a;

    /* renamed from: b  reason: collision with root package name */
    private String f103139b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f103140c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f103141d = true;

    /* renamed from: e  reason: collision with root package name */
    private boolean f103142e = true;

    /* renamed from: f  reason: collision with root package name */
    private boolean f103143f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f103144g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f103145h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f103146i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f103147j = false;

    static {
        String[] strArr = {"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", "title", v.a.L, "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", org.bouncycastle.i18n.a.f16331l, "menu", "plaintext", "template", "article", h0.f73000b, "svg", "math", "center"};
        f103131l = strArr;
        for (String fVar : strArr) {
            o(new f(fVar));
        }
        for (String fVar2 : f103132m) {
            f fVar3 = new f(fVar2);
            fVar3.f103140c = false;
            fVar3.f103141d = false;
            o(fVar3);
        }
        for (String str : f103133n) {
            f fVar4 = f103130k.get(str);
            org.jsoup.helper.c.j(fVar4);
            fVar4.f103142e = false;
            fVar4.f103143f = true;
        }
        for (String str2 : f103134o) {
            f fVar5 = f103130k.get(str2);
            org.jsoup.helper.c.j(fVar5);
            fVar5.f103141d = false;
        }
        for (String str3 : f103135p) {
            f fVar6 = f103130k.get(str3);
            org.jsoup.helper.c.j(fVar6);
            fVar6.f103145h = true;
        }
        for (String str4 : f103136q) {
            f fVar7 = f103130k.get(str4);
            org.jsoup.helper.c.j(fVar7);
            fVar7.f103146i = true;
        }
        for (String str5 : f103137r) {
            f fVar8 = f103130k.get(str5);
            org.jsoup.helper.c.j(fVar8);
            fVar8.f103147j = true;
        }
    }

    private f(String str) {
        this.f103138a = str;
        this.f103139b = b.a(str);
    }

    public static boolean k(String str) {
        return f103130k.containsKey(str);
    }

    private static void o(f fVar) {
        f103130k.put(fVar.f103138a, fVar);
    }

    public static f q(String str) {
        return r(str, d.f103124d);
    }

    public static f r(String str, d dVar) {
        org.jsoup.helper.c.j(str);
        Map<String, f> map = f103130k;
        f fVar = map.get(str);
        if (fVar != null) {
            return fVar;
        }
        String c10 = dVar.c(str);
        org.jsoup.helper.c.h(c10);
        f fVar2 = map.get(c10);
        if (fVar2 != null) {
            return fVar2;
        }
        f fVar3 = new f(c10);
        fVar3.f103140c = false;
        return fVar3;
    }

    public boolean a() {
        return this.f103140c;
    }

    public boolean b() {
        return this.f103141d;
    }

    public String c() {
        return this.f103138a;
    }

    public boolean d() {
        return this.f103140c;
    }

    public boolean e() {
        return !this.f103142e && !f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f103138a.equals(fVar.f103138a) && this.f103142e == fVar.f103142e && this.f103143f == fVar.f103143f && this.f103141d == fVar.f103141d && this.f103140c == fVar.f103140c && this.f103145h == fVar.f103145h && this.f103144g == fVar.f103144g && this.f103146i == fVar.f103146i) {
            return this.f103147j == fVar.f103147j;
        }
        return false;
    }

    public boolean f() {
        return this.f103143f;
    }

    public boolean g() {
        return this.f103146i;
    }

    public boolean h() {
        return this.f103147j;
    }

    public int hashCode() {
        return (((((((((((((((this.f103138a.hashCode() * 31) + (this.f103140c ? 1 : 0)) * 31) + (this.f103141d ? 1 : 0)) * 31) + (this.f103142e ? 1 : 0)) * 31) + (this.f103143f ? 1 : 0)) * 31) + (this.f103144g ? 1 : 0)) * 31) + (this.f103145h ? 1 : 0)) * 31) + (this.f103146i ? 1 : 0)) * 31) + (this.f103147j ? 1 : 0);
    }

    public boolean i() {
        return !this.f103140c;
    }

    public boolean j() {
        return f103130k.containsKey(this.f103138a);
    }

    public boolean l() {
        return this.f103143f || this.f103144g;
    }

    public String m() {
        return this.f103139b;
    }

    public boolean n() {
        return this.f103145h;
    }

    /* access modifiers changed from: package-private */
    public f p() {
        this.f103144g = true;
        return this;
    }

    public String toString() {
        return this.f103138a;
    }
}
