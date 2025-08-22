package com.tplink.libtpnetwork.utils;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.List;

@Deprecated
public class b {
    private b() {
    }

    public static String a(String str, Object obj) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        if (obj != null) {
            sb2.append("\"");
            sb2.append(str);
            sb2.append("\"");
            sb2.append(":");
            if (obj instanceof String) {
                sb2.append("\"");
                sb2.append(obj);
                sb2.append("\"");
            } else {
                sb2.append(obj instanceof Integer ? String.valueOf(obj) : obj.toString());
            }
        }
        sb2.append("}");
        return sb2.toString();
    }

    public static <T> String b(String str, List<T> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        if (list != null && list.size() > 0) {
            sb2.append("\"");
            sb2.append(str);
            sb2.append("\"");
            sb2.append(":");
            sb2.append("[");
            for (int i10 = 0; i10 < list.size(); i10++) {
                T t10 = list.get(i10);
                if (t10 instanceof String) {
                    sb2.append("\"");
                    sb2.append(t10);
                    sb2.append("\"");
                } else {
                    sb2.append(t10 instanceof Integer ? String.valueOf(t10) : t10.toString());
                }
                sb2.append(AppInfo.f17638o);
            }
            int lastIndexOf = sb2.lastIndexOf(AppInfo.f17638o);
            if (lastIndexOf != -1) {
                sb2.deleteCharAt(lastIndexOf);
            }
            sb2.append("]");
        }
        sb2.append("}");
        return sb2.toString();
    }

    public static <T> String c(List<String> list, List<T> list2) {
        String valueOf;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        if (list != null && list.size() > 0 && list2 != null && list2.size() > 0) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                T t10 = list2.get(i10);
                if (!(i10 >= list2.size() || list.get(i10) == null || t10 == null)) {
                    sb2.append("\"");
                    sb2.append(list.get(i10));
                    sb2.append("\"");
                    sb2.append(":");
                    if (t10 instanceof List) {
                        sb2.append("[");
                        List list3 = (List) t10;
                        if (list3.size() > 0) {
                            for (int i11 = 0; i11 < list3.size(); i11++) {
                                Object obj = list3.get(i11);
                                if (obj instanceof String) {
                                    sb2.append("\"");
                                    sb2.append(obj);
                                    sb2.append("\"");
                                } else {
                                    sb2.append(obj instanceof Integer ? String.valueOf(obj) : obj.toString());
                                }
                                sb2.append(AppInfo.f17638o);
                            }
                            int lastIndexOf = sb2.lastIndexOf(AppInfo.f17638o);
                            if (lastIndexOf != -1) {
                                sb2.deleteCharAt(lastIndexOf);
                            }
                        }
                        valueOf = "]";
                    } else if (t10 instanceof String) {
                        sb2.append("\"");
                        sb2.append(t10);
                        sb2.append("\"");
                        sb2.append(AppInfo.f17638o);
                    } else {
                        valueOf = t10 instanceof Integer ? String.valueOf(t10) : t10.toString();
                    }
                    sb2.append(valueOf);
                    sb2.append(AppInfo.f17638o);
                }
            }
        }
        int lastIndexOf2 = sb2.lastIndexOf(AppInfo.f17638o);
        if (lastIndexOf2 != -1) {
            sb2.deleteCharAt(lastIndexOf2);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
