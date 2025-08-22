package io.netty.handler.codec.http.cookie;

import com.amazon.identity.auth.map.device.AccountManagerConstants;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;

public final class ClientCookieEncoder extends CookieEncoder {
    static final Comparator<Cookie> COOKIE_COMPARATOR = new Comparator<Cookie>() {
        public int compare(Cookie cookie, Cookie cookie2) {
            String path = cookie.path();
            String path2 = cookie2.path();
            int i10 = Integer.MAX_VALUE;
            int length = path == null ? Integer.MAX_VALUE : path.length();
            if (path2 != null) {
                i10 = path2.length();
            }
            return i10 - length;
        }
    };
    public static final ClientCookieEncoder LAX = new ClientCookieEncoder(false);
    public static final ClientCookieEncoder STRICT = new ClientCookieEncoder(true);

    private ClientCookieEncoder(boolean z10) {
        super(z10);
    }

    private void encode(StringBuilder sb2, Cookie cookie) {
        String name = cookie.name();
        String value = cookie.value() != null ? cookie.value() : "";
        validateCookie(name, value);
        if (cookie.wrap()) {
            CookieUtil.addQuoted(sb2, name, value);
        } else {
            CookieUtil.add(sb2, name, value);
        }
    }

    public String encode(Cookie cookie) {
        StringBuilder stringBuilder = CookieUtil.stringBuilder();
        encode(stringBuilder, (Cookie) ObjectUtil.checkNotNull(cookie, "cookie"));
        return CookieUtil.stripTrailingSeparator(stringBuilder);
    }

    public String encode(Iterable<? extends Cookie> iterable) {
        Iterator it2 = ((Iterable) ObjectUtil.checkNotNull(iterable, AccountManagerConstants.GetCookiesParams.f18060i)).iterator();
        if (!it2.hasNext()) {
            return null;
        }
        StringBuilder stringBuilder = CookieUtil.stringBuilder();
        if (this.strict) {
            Cookie cookie = (Cookie) it2.next();
            if (!it2.hasNext()) {
                encode(stringBuilder, cookie);
            } else {
                ArrayList arrayList = InternalThreadLocalMap.get().arrayList();
                Object obj = cookie;
                while (true) {
                    arrayList.add(obj);
                    if (!it2.hasNext()) {
                        break;
                    }
                    obj = it2.next();
                }
                Cookie[] cookieArr = (Cookie[]) arrayList.toArray(new Cookie[0]);
                Arrays.sort(cookieArr, COOKIE_COMPARATOR);
                for (Cookie encode : cookieArr) {
                    encode(stringBuilder, encode);
                }
            }
        } else {
            while (it2.hasNext()) {
                encode(stringBuilder, (Cookie) it2.next());
            }
        }
        return CookieUtil.stripTrailingSeparatorOrNull(stringBuilder);
    }

    public String encode(String str, String str2) {
        return encode((Cookie) new DefaultCookie(str, str2));
    }

    public String encode(Collection<? extends Cookie> collection) {
        if (((Collection) ObjectUtil.checkNotNull(collection, AccountManagerConstants.GetCookiesParams.f18060i)).isEmpty()) {
            return null;
        }
        StringBuilder stringBuilder = CookieUtil.stringBuilder();
        if (!this.strict) {
            for (Cookie encode : collection) {
                encode(stringBuilder, encode);
            }
        } else if (collection.size() == 1) {
            encode(stringBuilder, (Cookie) collection.iterator().next());
        } else {
            Cookie[] cookieArr = (Cookie[]) collection.toArray(new Cookie[0]);
            Arrays.sort(cookieArr, COOKIE_COMPARATOR);
            for (Cookie encode2 : cookieArr) {
                encode(stringBuilder, encode2);
            }
        }
        return CookieUtil.stripTrailingSeparatorOrNull(stringBuilder);
    }

    public String encode(Cookie... cookieArr) {
        if (((Cookie[]) ObjectUtil.checkNotNull(cookieArr, AccountManagerConstants.GetCookiesParams.f18060i)).length == 0) {
            return null;
        }
        StringBuilder stringBuilder = CookieUtil.stringBuilder();
        int i10 = 0;
        if (!this.strict) {
            int length = cookieArr.length;
            while (i10 < length) {
                encode(stringBuilder, cookieArr[i10]);
                i10++;
            }
        } else if (cookieArr.length == 1) {
            encode(stringBuilder, cookieArr[0]);
        } else {
            Cookie[] cookieArr2 = (Cookie[]) Arrays.copyOf(cookieArr, cookieArr.length);
            Arrays.sort(cookieArr2, COOKIE_COMPARATOR);
            int length2 = cookieArr2.length;
            while (i10 < length2) {
                encode(stringBuilder, cookieArr2[i10]);
                i10++;
            }
        }
        return CookieUtil.stripTrailingSeparatorOrNull(stringBuilder);
    }
}
