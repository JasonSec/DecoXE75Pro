package com.tplink.libtpnetwork.mesh.context.base;

import androidx.annotation.Nullable;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.repo.TmpNetworkBaseRepository;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtpnetwork.persistence.datastore.a;
import com.tplink.libtpnetwork.persistence.datastore.n;
import io.reactivex.q;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;

public abstract class d extends TmpNetworkBaseRepository<c> {
    private static final String TMP_LOCALE_DEFAULT = "EN_US";
    private static final String TMP_LOCALE_ES = "ES_ES";
    private static final String TMP_LOCALE_HE = "HE_IL";
    private static final String TMP_LOCALE_PT = "PT_PT";
    private static final List<String> TMP_SUPPORT_LOCALE = Arrays.asList(new String[]{"DA_DK", "DE_DE", TMP_LOCALE_DEFAULT, TMP_LOCALE_ES, "FI_FI", "FR_FR", "IT_IT", "JP_JP", "KO_KR", "NL_NL", "NO_NO", "PT_BR", TMP_LOCALE_PT, "RU_RU", "SV_SE", "ZH_TW", "BG_BG", "CS_CZ", "ES_MX", "EL_GR", TMP_LOCALE_HE, "HU_HU", "MS_MY", "PL_PL", "RO_RO", "SK_SK", "TH_TH", "TR_TR", "UK_UA", "VI_VN"});
    protected a mAccountDataStoreDAO;
    protected AppDataStoreDAO mAppDataStoreDAO = AppDataStoreDAO.A();
    protected n mNetworkDataStoreDAO;

    protected d(c cVar) {
        super(cVar, s.b(cVar));
        this.mAccountDataStoreDAO = new a(cVar.g().d().getAccountId());
        this.mNetworkDataStoreDAO = new n(cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object lambda$postRequestForGet$0(Object obj) throws Exception {
        return obj;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object lambda$postRequestForSet$1(Object obj) throws Exception {
        return obj;
    }

    public static String matchTMPLocale(Locale locale) {
        String str = TMP_LOCALE_DEFAULT;
        if (locale == null) {
            return str;
        }
        String str2 = locale.getLanguage() + "_" + locale.getCountry();
        String language = locale.getLanguage();
        td.a.c("matchCloudEmailLocale, formatLocale = " + str2);
        List<String> list = TMP_SUPPORT_LOCALE;
        int indexOf = list.indexOf(str2.toLowerCase());
        if (indexOf < 0 || indexOf >= list.size()) {
            String upperCase = language.toUpperCase();
            upperCase.hashCode();
            char c10 = 65535;
            switch (upperCase.hashCode()) {
                case 2222:
                    if (upperCase.equals("ES")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 2350:
                    if (upperCase.equals("IW")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 2564:
                    if (upperCase.equals("PT")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    str = TMP_LOCALE_ES;
                    break;
                case 1:
                    str = TMP_LOCALE_HE;
                    break;
                case 2:
                    str = TMP_LOCALE_PT;
                    break;
                default:
                    Iterator<String> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        } else {
                            String next = it2.next();
                            if (next.substring(0, 2).equals(upperCase)) {
                                str = next;
                                break;
                            }
                        }
                    }
            }
        } else {
            str = list.get(indexOf);
        }
        td.a.c("matchCloudEmailLocale, after match, targetLocale = " + str);
        return str;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String getNetworkCacheKey() {
        String q02 = ((c) this.networkContext).q0();
        if (q02 == null) {
            return null;
        }
        return xd.a.r(q02);
    }

    /* access modifiers changed from: protected */
    public final <P, R> q<R> postRequestForGet(short s10, P p10, Class<R> cls) {
        return postRequestForGet(s10, p10, cls, 30);
    }

    /* access modifiers changed from: protected */
    public final <P, R> q<R> postRequestForGet(short s10, P p10, Class<R> cls, long j10) {
        return postRequestForGet(s10, p10, cls, j10, (f0) null);
    }

    /* access modifiers changed from: protected */
    public final <P, R> q<R> postRequestForGet(short s10, P p10, Class<R> cls, long j10, f0<k<R>> f0Var) {
        return postRequestForGet(s10, p10, cls, cls, new c(), (g<Throwable>) null, j10, (String) null, f0Var);
    }

    /* access modifiers changed from: protected */
    public final <P, R> q<R> postRequestForGet(short s10, P p10, Class<R> cls, f0<k<R>> f0Var) {
        return postRequestForGet(s10, p10, cls, 30, f0Var);
    }

    /* access modifiers changed from: protected */
    public final <P, R, Q> q<Q> postRequestForGet(short s10, P p10, Class<R> cls, Class<Q> cls2, o<R, Q> oVar, g<Throwable> gVar, long j10, String str, f0<k<Q>> f0Var) {
        short s11 = s10;
        return postRequestForGet(new a(s10), p10, cls, cls2, oVar, gVar, j10, str, f0Var);
    }

    /* access modifiers changed from: protected */
    public final <P, R, Q> q<Q> postRequestForGet(short s10, P p10, Class<R> cls, Class<Q> cls2, o<R, Q> oVar, g<Throwable> gVar, String str, f0<k<Q>> f0Var) {
        return postRequestForGet(s10, p10, cls, cls2, oVar, gVar, 30, str, f0Var);
    }

    /* access modifiers changed from: protected */
    public final <P, R> q<R> postRequestForGet(short s10, P p10, Class<R> cls, o<R, R> oVar, g<Throwable> gVar, String str, f0<k<R>> f0Var) {
        return postRequestForGet(s10, p10, cls, cls, oVar, gVar, 30, str, f0Var);
    }

    /* access modifiers changed from: protected */
    public final <P, R> q<R> postRequestForSet(short s10, P p10, Class<R> cls) {
        return postRequestForSet(s10, p10, cls, 30);
    }

    /* access modifiers changed from: protected */
    public final <P, R> q<R> postRequestForSet(short s10, P p10, Class<R> cls, long j10) {
        return postRequestForSet(s10, p10, cls, cls, (Object) null, (Callable) null, new b(), (o) null, j10, (String) null, (f0) null);
    }

    /* access modifiers changed from: protected */
    public final <P, R, Q> q<R> postRequestForSet(short s10, P p10, Class<R> cls, Class<Q> cls2, R r10, Callable<Q> callable, o<R, Q> oVar, o<Throwable, Q> oVar2, long j10, String str, f0<k<Q>> f0Var) {
        short s11 = s10;
        return postRequestForSet(new a(s10), p10, cls, cls2, oVar, r10, callable, oVar2, j10, str, f0Var);
    }

    /* access modifiers changed from: protected */
    public final <P, R, Q> q<R> postRequestForSet(short s10, P p10, Class<R> cls, Class<Q> cls2, R r10, Callable<Q> callable, o<R, Q> oVar, o<Throwable, Q> oVar2, String str, f0<k<Q>> f0Var) {
        return postRequestForSet(s10, p10, cls, cls2, r10, callable, oVar, oVar2, 30, str, f0Var);
    }
}
