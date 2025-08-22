package ha;

import com.android.billingclient.api.ProductDetails;
import com.tplink.nbu.bean.billing.ProductBean;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 \u00182\u00020\u0001:\u0001\tBÓ\u0001\b\u0007\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010#\u001a\u00020\f\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bb\u0010cB\u0019\b\u0016\u0012\u0006\u0010e\u001a\u00020d\u0012\u0006\u0010g\u001a\u00020f¢\u0006\u0004\bb\u0010hB!\b\u0016\u0012\u0006\u0010e\u001a\u00020d\u0012\u0006\u0010g\u001a\u00020f\u0012\u0006\u0010j\u001a\u00020i¢\u0006\u0004\bb\u0010kJ\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J$\u0010\t\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u000f\u001a\u00020\fHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b \u0010\u0015J\u000b\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003JÚ\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010#\u001a\u00020\f2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b0\u00101J\t\u00102\u001a\u00020\u0002HÖ\u0001J\t\u00103\u001a\u00020\fHÖ\u0001J\u0013\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010#\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010<\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u00107\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R$\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u00107\u001a\u0004\bB\u00109\"\u0004\bC\u0010;R$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u00107\u001a\u0004\bD\u00109\"\u0004\bE\u0010;R$\u0010\u0007\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010F\u001a\u0004\bG\u0010\u0015\"\u0004\bH\u0010IR$\u0010'\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u00107\u001a\u0004\bJ\u00109\"\u0004\bK\u0010;R$\u0010(\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u00107\u001a\u0004\bL\u00109\"\u0004\bM\u0010;R$\u0010)\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u00107\u001a\u0004\bN\u00109\"\u0004\bO\u0010;R$\u0010*\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u00107\u001a\u0004\bP\u00109\"\u0004\bQ\u0010;R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u00107\u001a\u0004\bR\u00109\"\u0004\bS\u0010;R$\u0010+\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u00107\u001a\u0004\bT\u00109\"\u0004\bU\u0010;R$\u0010,\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u00107\u001a\u0004\bV\u00109\"\u0004\bW\u0010;R$\u0010-\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u00107\u001a\u0004\bX\u00109\"\u0004\bY\u0010;R$\u0010.\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010Z\u001a\u0004\b[\u0010\u001f\"\u0004\b\\\u0010]R$\u0010/\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010F\u001a\u0004\b^\u0010\u0015\"\u0004\b_\u0010IR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u00107\u001a\u0004\b`\u00109\"\u0004\ba\u0010;¨\u0006l"}, d2 = {"Lha/a;", "", "", "string", "B", "subscriptionPeriod", "", "priceAmountMicros", "priceCurrencyCode", "a", "", "text", "", "M", "b", "k", "l", "m", "n", "", "o", "()Ljava/lang/Long;", "p", "q", "r", "c", "d", "e", "f", "g", "h", "()Ljava/lang/Integer;", "i", "j", "productID", "productType", "productGroup", "combinedProduct", "price", "originalPrice", "unitPrice", "title", "description", "freeTrialPeriod", "introductoryPrice", "introductoryPricePeriod", "introductoryPriceCycles", "introPriceAmountMicros", "s", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)Lha/a;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "H", "()Ljava/lang/String;", "Z", "(Ljava/lang/String;)V", "I", "()I", "a0", "(I)V", "G", "Y", "u", "N", "D", "V", "Ljava/lang/Long;", "E", "W", "(Ljava/lang/Long;)V", "C", "U", "L", "d0", "K", "c0", "v", "O", "J", "b0", "w", "P", "y", "R", "A", "T", "Ljava/lang/Integer;", "z", "S", "(Ljava/lang/Integer;)V", "x", "Q", "F", "X", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)V", "Lcom/tplink/nbu/bean/billing/ProductBean;", "productBean", "Lcom/android/billingclient/api/ProductDetails;", "productDetails", "(Lcom/tplink/nbu/bean/billing/ProductBean;Lcom/android/billingclient/api/ProductDetails;)V", "Lcom/android/billingclient/api/ProductDetails$d;", "offerDetails", "(Lcom/tplink/nbu/bean/billing/ProductBean;Lcom/android/billingclient/api/ProductDetails;Lcom/android/billingclient/api/ProductDetails$d;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final C0412a f47929r = new C0412a((u) null);

    /* renamed from: s  reason: collision with root package name */
    private static final Pattern f47930s = Pattern.compile("P(?:([0-9]+)Y)?(?:([0-9]+)M)?(?:([0-9]+)W)?(?:([0-9]+)D)?", 2);
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private static final DecimalFormat f47931t = new DecimalFormat("0.00");
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f47932a;

    /* renamed from: b  reason: collision with root package name */
    private int f47933b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f47934c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f47935d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f47936e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Long f47937f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f47938g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f47939h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f47940i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f47941j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private String f47942k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private String f47943l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f47944m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private String f47945n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Integer f47946o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private Long f47947p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private String f47948q;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002R\u001c\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lha/a$a;", "", "", "parsed", "", "multiplier", "c", "x", "y", "b", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "PATTERN", "Ljava/util/regex/Pattern;", "Ljava/text/DecimalFormat;", "PRIZE_FORMAT", "Ljava/text/DecimalFormat;", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: ha.a$a  reason: collision with other inner class name */
    public static final class C0412a {
        private C0412a() {
        }

        public /* synthetic */ C0412a(u uVar) {
            this();
        }

        private final int b(int i10, int i11) {
            int i12 = i10 * i11;
            if (((Math.abs(i10) | Math.abs(i11)) >>> 31) == 0 || ((i11 == 0 || i12 / i11 == i10) && (i10 != Integer.MIN_VALUE || i11 != -1))) {
                return i12;
            }
            throw new ArithmeticException("int overflow");
        }

        /* access modifiers changed from: private */
        public final int c(String str, int i10) {
            if (str == null) {
                return 0;
            }
            try {
                return b(Integer.parseInt(str), i10);
            } catch (ArithmeticException | NumberFormatException unused) {
                return 0;
            }
        }
    }

    @JvmOverloads
    public a() {
        this((String) null, 0, (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 131071, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public a(@NotNull ProductBean productBean, @NotNull ProductDetails productDetails) {
        this((String) null, 0, (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 131071, (u) null);
        ProductDetails.c e10;
        f0.p(productBean, "productBean");
        f0.p(productDetails, "productDetails");
        this.f47932a = productDetails.d();
        this.f47934c = productBean.getProductGroup();
        this.f47935d = productBean.getCombinedProduct();
        List f10 = productDetails.f();
        String str = null;
        ProductDetails.d dVar = null;
        for (ProductDetails.d dVar2 : f10 == null ? new ArrayList() : f10) {
            if (dVar == null || dVar2.b() != null) {
                dVar = dVar2;
            }
        }
        List a10 = (dVar == null || (e10 = dVar.e()) == null) ? null : e10.a();
        ProductDetails.b bVar = null;
        ProductDetails.b bVar2 = null;
        for (ProductDetails.b bVar3 : a10 == null ? new ArrayList() : a10) {
            if (bVar != null) {
                if (bVar3.d() > bVar.d()) {
                    if (bVar2 == null) {
                        bVar2 = bVar;
                    }
                } else if (bVar2 == null || bVar2.d() > bVar3.d()) {
                    bVar2 = bVar3;
                }
            }
            bVar = bVar3;
        }
        if (bVar != null) {
            this.f47936e = bVar.c();
            this.f47938g = bVar.c();
            this.f47939h = a(bVar.b(), (double) bVar.d(), bVar.e());
            this.f47937f = Long.valueOf(bVar.d());
            this.f47948q = bVar.e();
            this.f47942k = B(bVar.b());
        }
        this.f47940i = productDetails.g();
        this.f47941j = productDetails.a();
        if (f0.g("subs", productDetails.e())) {
            this.f47933b = 4;
            if (bVar2 == null) {
                return;
            }
            if (bVar2.d() == 0) {
                String B = B(bVar2.b());
                if (B != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('P');
                    sb2.append(M(B));
                    sb2.append('D');
                    str = sb2.toString();
                }
                this.f47943l = str;
                return;
            }
            this.f47944m = B(bVar2.c());
            this.f47945n = B(bVar2.b());
            this.f47946o = Integer.valueOf(bVar2.a());
            this.f47947p = Long.valueOf(bVar2.d());
            return;
        }
        this.f47933b = 1;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public a(@NotNull ProductBean productBean, @NotNull ProductDetails productDetails, @NotNull ProductDetails.d dVar) {
        this((String) null, 0, (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 131071, (u) null);
        f0.p(productBean, "productBean");
        f0.p(productDetails, "productDetails");
        f0.p(dVar, "offerDetails");
        this.f47932a = dVar.a();
        this.f47934c = productBean.getProductGroup();
        this.f47935d = productBean.getCombinedProduct();
        List<ProductDetails.b> a10 = dVar.e().a();
        f0.o(a10, "offerDetails.pricingPhases.pricingPhaseList");
        String str = null;
        ProductDetails.b bVar = null;
        ProductDetails.b bVar2 = null;
        for (ProductDetails.b next : a10) {
            if (bVar != null) {
                if (next.d() > bVar.d()) {
                    if (bVar2 == null) {
                        bVar2 = bVar;
                    }
                } else if (bVar2 == null || bVar2.d() > next.d()) {
                    bVar2 = next;
                }
            }
            bVar = next;
        }
        if (bVar != null) {
            this.f47936e = bVar.c();
            this.f47938g = bVar.c();
            this.f47939h = a(bVar.b(), (double) bVar.d(), bVar.e());
            this.f47937f = Long.valueOf(bVar.d());
            this.f47948q = bVar.e();
            this.f47942k = B(bVar.b());
        }
        this.f47940i = productDetails.g();
        this.f47941j = productDetails.a();
        if (f0.g("subs", productDetails.e())) {
            this.f47933b = 4;
            if (bVar2 == null) {
                return;
            }
            if (bVar2.d() == 0) {
                String B = B(bVar2.b());
                if (B != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('P');
                    sb2.append(M(B));
                    sb2.append('D');
                    str = sb2.toString();
                }
                this.f47943l = str;
                return;
            }
            this.f47944m = B(bVar2.c());
            this.f47945n = B(bVar2.b());
            this.f47946o = Integer.valueOf(bVar2.a());
            this.f47947p = Long.valueOf(bVar2.d());
            return;
        }
        this.f47933b = 1;
    }

    @JvmOverloads
    public a(@Nullable String str) {
        this(str, 0, (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 131070, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10) {
        this(str, i10, (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 131068, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2) {
        this(str, i10, str2, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 131064, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3) {
        this(str, i10, str2, str3, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 131056, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this(str, i10, str2, str3, str4, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 131040, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10) {
        this(str, i10, str2, str3, str4, l10, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 131008, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5) {
        this(str, i10, str2, str3, str4, l10, str5, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 130944, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6) {
        this(str, i10, str2, str3, str4, l10, str5, str6, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 130816, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this(str, i10, str2, str3, str4, l10, str5, str6, str7, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 130560, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, i10, str2, str3, str4, l10, str5, str6, str7, str8, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 130048, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this(str, i10, str2, str3, str4, l10, str5, str6, str7, str8, str9, (String) null, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 129024, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this(str, i10, str2, str3, str4, l10, str5, str6, str7, str8, str9, str10, (String) null, (String) null, (Integer) null, (Long) null, (String) null, 126976, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11) {
        this(str, i10, str2, str3, str4, l10, str5, str6, str7, str8, str9, str10, str11, (String) null, (Integer) null, (Long) null, (String) null, 122880, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
        this(str, i10, str2, str3, str4, l10, str5, str6, str7, str8, str9, str10, str11, str12, (Integer) null, (Long) null, (String) null, 114688, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable Integer num) {
        this(str, i10, str2, str3, str4, l10, str5, str6, str7, str8, str9, str10, str11, str12, num, (Long) null, (String) null, 98304, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable Integer num, @Nullable Long l11) {
        this(str, i10, str2, str3, str4, l10, str5, str6, str7, str8, str9, str10, str11, str12, num, l11, (String) null, 65536, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable Integer num, @Nullable Long l11, @Nullable String str13) {
        this.f47932a = str;
        this.f47933b = i10;
        this.f47934c = str2;
        this.f47935d = str3;
        this.f47936e = str4;
        this.f47937f = l10;
        this.f47938g = str5;
        this.f47939h = str6;
        this.f47940i = str7;
        this.f47941j = str8;
        this.f47942k = str9;
        this.f47943l = str10;
        this.f47944m = str11;
        this.f47945n = str12;
        this.f47946o = num;
        this.f47947p = l11;
        this.f47948q = str13;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.String r19, int r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.Long r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.Integer r33, java.lang.Long r34, java.lang.String r35, int r36, kotlin.jvm.internal.u r37) {
        /*
            r18 = this;
            r0 = r36
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r19
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r20
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r21
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r22
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r23
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r24
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r25
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r26
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r27
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r28
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r29
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r30
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r31
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r32
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r33
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r34
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r0 = r0 & r17
            if (r0 == 0) goto L_0x008e
            r0 = 0
            goto L_0x0090
        L_0x008e:
            r0 = r35
        L_0x0090:
            r19 = r18
            r20 = r1
            r21 = r3
            r22 = r4
            r23 = r5
            r24 = r6
            r25 = r7
            r26 = r8
            r27 = r9
            r28 = r10
            r29 = r11
            r30 = r12
            r31 = r13
            r32 = r14
            r33 = r15
            r34 = r2
            r35 = r16
            r36 = r0
            r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.a.<init>(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Long, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    private final String B(String str) {
        if (str != null) {
            if (str.length() == 0) {
                return null;
            }
            return str;
        }
        return null;
    }

    private final int M(CharSequence charSequence) {
        Matcher matcher = f47930s.matcher(charSequence);
        if (!matcher.matches()) {
            return 0;
        }
        String group = matcher.group(1);
        String group2 = matcher.group(2);
        String group3 = matcher.group(3);
        String group4 = matcher.group(4);
        if (group == null && group2 == null && group3 == null && group4 == null) {
            return 0;
        }
        C0412a aVar = f47929r;
        int a10 = aVar.c(group, 365);
        int a11 = aVar.c(group2, 30);
        return a10 + a11 + aVar.c(group3, 7) + aVar.c(group4, 1);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003f, code lost:
        r4 = r4 / ((double) r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String a(java.lang.String r3, double r4, java.lang.String r6) {
        /*
            r2 = this;
            r0 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r4 = r4 / r0
            if (r3 == 0) goto L_0x0048
            if (r6 != 0) goto L_0x000b
            goto L_0x0048
        L_0x000b:
            int r0 = r3.hashCode()
            switch(r0) {
                case 78476: goto L_0x0042;
                case 78488: goto L_0x0034;
                case 78507: goto L_0x0029;
                case 78538: goto L_0x001e;
                case 78631: goto L_0x0013;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0048
        L_0x0013:
            java.lang.String r0 = "P6M"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x001c
            goto L_0x0048
        L_0x001c:
            r3 = 6
            goto L_0x003f
        L_0x001e:
            java.lang.String r0 = "P3M"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0027
            goto L_0x0048
        L_0x0027:
            r3 = 3
            goto L_0x003f
        L_0x0029:
            java.lang.String r0 = "P2M"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0032
            goto L_0x0048
        L_0x0032:
            r3 = 2
            goto L_0x003f
        L_0x0034:
            java.lang.String r0 = "P1Y"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x003d
            goto L_0x0048
        L_0x003d:
            r3 = 12
        L_0x003f:
            double r0 = (double) r3
            double r4 = r4 / r0
            goto L_0x0048
        L_0x0042:
            java.lang.String r0 = "P1M"
            boolean r3 = r3.equals(r0)
        L_0x0048:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r6)
            java.text.DecimalFormat r6 = f47931t
            java.lang.String r4 = r6.format(r4)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.a.a(java.lang.String, double, java.lang.String):java.lang.String");
    }

    public static /* synthetic */ a t(a aVar, String str, int i10, String str2, String str3, String str4, Long l10, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Integer num, Long l11, String str13, int i11, Object obj) {
        a aVar2 = aVar;
        int i12 = i11;
        return aVar.s((i12 & 1) != 0 ? aVar2.f47932a : str, (i12 & 2) != 0 ? aVar2.f47933b : i10, (i12 & 4) != 0 ? aVar2.f47934c : str2, (i12 & 8) != 0 ? aVar2.f47935d : str3, (i12 & 16) != 0 ? aVar2.f47936e : str4, (i12 & 32) != 0 ? aVar2.f47937f : l10, (i12 & 64) != 0 ? aVar2.f47938g : str5, (i12 & 128) != 0 ? aVar2.f47939h : str6, (i12 & 256) != 0 ? aVar2.f47940i : str7, (i12 & 512) != 0 ? aVar2.f47941j : str8, (i12 & 1024) != 0 ? aVar2.f47942k : str9, (i12 & 2048) != 0 ? aVar2.f47943l : str10, (i12 & 4096) != 0 ? aVar2.f47944m : str11, (i12 & 8192) != 0 ? aVar2.f47945n : str12, (i12 & 16384) != 0 ? aVar2.f47946o : num, (i12 & 32768) != 0 ? aVar2.f47947p : l11, (i12 & 65536) != 0 ? aVar2.f47948q : str13);
    }

    @Nullable
    public final String A() {
        return this.f47945n;
    }

    @Nullable
    public final String C() {
        return this.f47938g;
    }

    @Nullable
    public final String D() {
        return this.f47936e;
    }

    @Nullable
    public final Long E() {
        return this.f47937f;
    }

    @Nullable
    public final String F() {
        return this.f47948q;
    }

    @Nullable
    public final String G() {
        return this.f47934c;
    }

    @Nullable
    public final String H() {
        return this.f47932a;
    }

    public final int I() {
        return this.f47933b;
    }

    @Nullable
    public final String J() {
        return this.f47942k;
    }

    @Nullable
    public final String K() {
        return this.f47940i;
    }

    @Nullable
    public final String L() {
        return this.f47939h;
    }

    public final void N(@Nullable String str) {
        this.f47935d = str;
    }

    public final void O(@Nullable String str) {
        this.f47941j = str;
    }

    public final void P(@Nullable String str) {
        this.f47943l = str;
    }

    public final void Q(@Nullable Long l10) {
        this.f47947p = l10;
    }

    public final void R(@Nullable String str) {
        this.f47944m = str;
    }

    public final void S(@Nullable Integer num) {
        this.f47946o = num;
    }

    public final void T(@Nullable String str) {
        this.f47945n = str;
    }

    public final void U(@Nullable String str) {
        this.f47938g = str;
    }

    public final void V(@Nullable String str) {
        this.f47936e = str;
    }

    public final void W(@Nullable Long l10) {
        this.f47937f = l10;
    }

    public final void X(@Nullable String str) {
        this.f47948q = str;
    }

    public final void Y(@Nullable String str) {
        this.f47934c = str;
    }

    public final void Z(@Nullable String str) {
        this.f47932a = str;
    }

    public final void a0(int i10) {
        this.f47933b = i10;
    }

    @Nullable
    public final String b() {
        return this.f47932a;
    }

    public final void b0(@Nullable String str) {
        this.f47942k = str;
    }

    @Nullable
    public final String c() {
        return this.f47941j;
    }

    public final void c0(@Nullable String str) {
        this.f47940i = str;
    }

    @Nullable
    public final String d() {
        return this.f47942k;
    }

    public final void d0(@Nullable String str) {
        this.f47939h = str;
    }

    @Nullable
    public final String e() {
        return this.f47943l;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f47932a, aVar.f47932a) && this.f47933b == aVar.f47933b && f0.g(this.f47934c, aVar.f47934c) && f0.g(this.f47935d, aVar.f47935d) && f0.g(this.f47936e, aVar.f47936e) && f0.g(this.f47937f, aVar.f47937f) && f0.g(this.f47938g, aVar.f47938g) && f0.g(this.f47939h, aVar.f47939h) && f0.g(this.f47940i, aVar.f47940i) && f0.g(this.f47941j, aVar.f47941j) && f0.g(this.f47942k, aVar.f47942k) && f0.g(this.f47943l, aVar.f47943l) && f0.g(this.f47944m, aVar.f47944m) && f0.g(this.f47945n, aVar.f47945n) && f0.g(this.f47946o, aVar.f47946o) && f0.g(this.f47947p, aVar.f47947p) && f0.g(this.f47948q, aVar.f47948q);
    }

    @Nullable
    public final String f() {
        return this.f47944m;
    }

    @Nullable
    public final String g() {
        return this.f47945n;
    }

    @Nullable
    public final Integer h() {
        return this.f47946o;
    }

    public int hashCode() {
        String str = this.f47932a;
        int i10 = 0;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f47933b)) * 31;
        String str2 = this.f47934c;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f47935d;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f47936e;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l10 = this.f47937f;
        int hashCode5 = (hashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str5 = this.f47938g;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f47939h;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f47940i;
        int hashCode8 = (hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f47941j;
        int hashCode9 = (hashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f47942k;
        int hashCode10 = (hashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f47943l;
        int hashCode11 = (hashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f47944m;
        int hashCode12 = (hashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.f47945n;
        int hashCode13 = (hashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num = this.f47946o;
        int hashCode14 = (hashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        Long l11 = this.f47947p;
        int hashCode15 = (hashCode14 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str13 = this.f47948q;
        if (str13 != null) {
            i10 = str13.hashCode();
        }
        return hashCode15 + i10;
    }

    @Nullable
    public final Long i() {
        return this.f47947p;
    }

    @Nullable
    public final String j() {
        return this.f47948q;
    }

    public final int k() {
        return this.f47933b;
    }

    @Nullable
    public final String l() {
        return this.f47934c;
    }

    @Nullable
    public final String m() {
        return this.f47935d;
    }

    @Nullable
    public final String n() {
        return this.f47936e;
    }

    @Nullable
    public final Long o() {
        return this.f47937f;
    }

    @Nullable
    public final String p() {
        return this.f47938g;
    }

    @Nullable
    public final String q() {
        return this.f47939h;
    }

    @Nullable
    public final String r() {
        return this.f47940i;
    }

    @NotNull
    public final a s(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable Integer num, @Nullable Long l11, @Nullable String str13) {
        return new a(str, i10, str2, str3, str4, l10, str5, str6, str7, str8, str9, str10, str11, str12, num, l11, str13);
    }

    @NotNull
    public String toString() {
        return "NbuProductDetails(productID=" + this.f47932a + ", productType=" + this.f47933b + ", productGroup=" + this.f47934c + ", combinedProduct=" + this.f47935d + ", price=" + this.f47936e + ", priceAmountMicros=" + this.f47937f + ", originalPrice=" + this.f47938g + ", unitPrice=" + this.f47939h + ", title=" + this.f47940i + ", description=" + this.f47941j + ", subscriptionPeriod=" + this.f47942k + ", freeTrialPeriod=" + this.f47943l + ", introductoryPrice=" + this.f47944m + ", introductoryPricePeriod=" + this.f47945n + ", introductoryPriceCycles=" + this.f47946o + ", introPriceAmountMicros=" + this.f47947p + ", priceCurrencyCode=" + this.f47948q + ')';
    }

    @Nullable
    public final String u() {
        return this.f47935d;
    }

    @Nullable
    public final String v() {
        return this.f47941j;
    }

    @Nullable
    public final String w() {
        return this.f47943l;
    }

    @Nullable
    public final Long x() {
        return this.f47947p;
    }

    @Nullable
    public final String y() {
        return this.f47944m;
    }

    @Nullable
    public final Integer z() {
        return this.f47946o;
    }
}
