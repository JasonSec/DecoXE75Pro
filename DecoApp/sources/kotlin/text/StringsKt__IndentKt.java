package kotlin.text;

import com.amazon.identity.auth.device.datastore.a;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u001a\u0016\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007\u001a\u001e\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000\u001a\f\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0007\u001a\u0014\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000\u001a\u0014\u0010\b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0000\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\f2\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001aL\u0010\u0013\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00000\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\fH\b¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"", "marginPrefix", "q", "newIndent", "n", "p", "l", "indent", "i", "", "h", "(Ljava/lang/String;)I", "Lkotlin/Function1;", "g", "(Ljava/lang/String;)Lgm/l;", "", "resultSizeEstimate", "indentAddFunction", "indentCutFunction", "k", "(Ljava/util/List;ILgm/l;Lgm/l;)Ljava/lang/String;", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/text/StringsKt")
class StringsKt__IndentKt extends n {
    private static final l<String, String> g(String str) {
        return str.length() == 0 ? StringsKt__IndentKt$getIndentFunction$1.f92857a : new StringsKt__IndentKt$getIndentFunction$2(str);
    }

    private static final int h(String str) {
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            } else if (!b.r(str.charAt(i10))) {
                break;
            } else {
                i10++;
            }
        }
        return i10 == -1 ? str.length() : i10;
    }

    @NotNull
    public static final String i(@NotNull String str, @NotNull String str2) {
        f0.p(str, "<this>");
        f0.p(str2, "indent");
        return SequencesKt___SequencesKt.e1(SequencesKt___SequencesKt.k1(StringsKt__StringsKt.K3(str), new StringsKt__IndentKt$prependIndent$1(str2)), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 62, (Object) null);
    }

    public static /* synthetic */ String j(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "    ";
        }
        return i(str, str2);
    }

    private static final String k(List<String> list, int i10, l<? super String, String> lVar, l<? super String, String> lVar2) {
        String invoke;
        int H = CollectionsKt__CollectionsKt.H(list);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt__CollectionsKt.X();
            }
            String str = (String) next;
            if ((i11 == 0 || i11 == H) && u.U1(str)) {
                str = null;
            } else {
                String invoke2 = lVar2.invoke(str);
                if (!(invoke2 == null || (invoke = lVar.invoke(invoke2)) == null)) {
                    str = invoke;
                }
            }
            if (str != null) {
                arrayList.add(str);
            }
            i11 = i12;
        }
        String sb2 = ((StringBuilder) CollectionsKt___CollectionsKt.f3(arrayList, new StringBuilder(i10), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 124, (Object) null)).toString();
        f0.o(sb2, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb2;
    }

    @NotNull
    public static final String l(@NotNull String str, @NotNull String str2) {
        String invoke;
        f0.p(str, "<this>");
        f0.p(str2, "newIndent");
        List<String> L3 = StringsKt__StringsKt.L3(str);
        ArrayList<String> arrayList = new ArrayList<>();
        for (Object next : L3) {
            if (!u.U1((String) next)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (String h10 : arrayList) {
            arrayList2.add(Integer.valueOf(h(h10)));
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.c4(arrayList2);
        int i10 = 0;
        int intValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * L3.size());
        l<String, String> g10 = g(str2);
        int H = CollectionsKt__CollectionsKt.H(L3);
        ArrayList arrayList3 = new ArrayList();
        for (Object next2 : L3) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt__CollectionsKt.X();
            }
            String str3 = (String) next2;
            if ((i10 == 0 || i10 == H) && u.U1(str3)) {
                str3 = null;
            } else {
                String A6 = StringsKt___StringsKt.A6(str3, intValue);
                if (!(A6 == null || (invoke = g10.invoke(A6)) == null)) {
                    str3 = invoke;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i10 = i11;
        }
        String sb2 = ((StringBuilder) CollectionsKt___CollectionsKt.f3(arrayList3, new StringBuilder(length), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 124, (Object) null)).toString();
        f0.o(sb2, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb2;
    }

    public static /* synthetic */ String m(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "";
        }
        return l(str, str2);
    }

    @NotNull
    public static final String n(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        int i10;
        String invoke;
        f0.p(str, "<this>");
        f0.p(str2, "newIndent");
        f0.p(str3, "marginPrefix");
        if (!u.U1(str3)) {
            List<String> L3 = StringsKt__StringsKt.L3(str);
            int length = str.length() + (str2.length() * L3.size());
            l<String, String> g10 = g(str2);
            int H = CollectionsKt__CollectionsKt.H(L3);
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            for (Object next : L3) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt__CollectionsKt.X();
                }
                String str4 = (String) next;
                String str5 = null;
                if ((i11 == 0 || i11 == H) && u.U1(str4)) {
                    str4 = null;
                } else {
                    int length2 = str4.length();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length2) {
                            i10 = -1;
                            break;
                        } else if (!b.r(str4.charAt(i13))) {
                            i10 = i13;
                            break;
                        } else {
                            i13++;
                        }
                    }
                    if (i10 != -1) {
                        int i14 = i10;
                        if (u.t2(str4, str3, i10, false, 4, (Object) null)) {
                            f0.n(str4, "null cannot be cast to non-null type java.lang.String");
                            str5 = str4.substring(i14 + str3.length());
                            f0.o(str5, "this as java.lang.String).substring(startIndex)");
                        }
                    }
                    if (!(str5 == null || (invoke = g10.invoke(str5)) == null)) {
                        str4 = invoke;
                    }
                }
                if (str4 != null) {
                    arrayList.add(str4);
                }
                i11 = i12;
            }
            String sb2 = ((StringBuilder) CollectionsKt___CollectionsKt.f3(arrayList, new StringBuilder(length), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 124, (Object) null)).toString();
            f0.o(sb2, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
            return sb2;
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }

    public static /* synthetic */ String o(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "";
        }
        if ((i10 & 2) != 0) {
            str3 = a.f17691i;
        }
        return n(str, str2, str3);
    }

    @NotNull
    @IntrinsicConstEvaluation
    public static String p(@NotNull String str) {
        f0.p(str, "<this>");
        return l(str, "");
    }

    @NotNull
    @IntrinsicConstEvaluation
    public static final String q(@NotNull String str, @NotNull String str2) {
        f0.p(str, "<this>");
        f0.p(str2, "marginPrefix");
        return n(str, "", str2);
    }

    public static /* synthetic */ String r(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = a.f17691i;
        }
        return q(str, str2);
    }
}
