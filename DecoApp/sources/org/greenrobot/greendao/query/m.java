package org.greenrobot.greendao.query;

import java.util.Date;
import java.util.List;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.h;
import org.greenrobot.greendao.internal.d;

public interface m {

    public static abstract class a implements m {

        /* renamed from: a  reason: collision with root package name */
        protected final boolean f102778a;

        /* renamed from: b  reason: collision with root package name */
        protected final Object f102779b;

        /* renamed from: c  reason: collision with root package name */
        protected final Object[] f102780c;

        public a() {
            this.f102778a = false;
            this.f102779b = null;
            this.f102780c = null;
        }

        public a(Object obj) {
            this.f102779b = obj;
            this.f102778a = true;
            this.f102780c = null;
        }

        public a(Object[] objArr) {
            this.f102779b = null;
            this.f102778a = false;
            this.f102780c = objArr;
        }

        public void a(List<Object> list) {
            if (this.f102778a) {
                list.add(this.f102779b);
                return;
            }
            Object[] objArr = this.f102780c;
            if (objArr != null) {
                for (Object add : objArr) {
                    list.add(add);
                }
            }
        }
    }

    public static class b extends a {

        /* renamed from: d  reason: collision with root package name */
        public final h f102781d;

        /* renamed from: e  reason: collision with root package name */
        public final String f102782e;

        public b(h hVar, String str) {
            this.f102781d = hVar;
            this.f102782e = str;
        }

        public b(h hVar, String str, Object obj) {
            super(c(hVar, obj));
            this.f102781d = hVar;
            this.f102782e = str;
        }

        public b(h hVar, String str, Object[] objArr) {
            super(d(hVar, objArr));
            this.f102781d = hVar;
            this.f102782e = str;
        }

        private static Object c(h hVar, Object obj) {
            if (obj == null || !obj.getClass().isArray()) {
                Class<?> cls = hVar.f102689b;
                if (cls != Date.class) {
                    if (cls == Boolean.TYPE || cls == Boolean.class) {
                        if (obj instanceof Boolean) {
                            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                        }
                        if (obj instanceof Number) {
                            int intValue = ((Number) obj).intValue();
                            if (!(intValue == 0 || intValue == 1)) {
                                throw new DaoException("Illegal boolean value: numbers must be 0 or 1, but was " + obj);
                            }
                        } else if (obj instanceof String) {
                            String str = (String) obj;
                            if ("TRUE".equalsIgnoreCase(str)) {
                                return 1;
                            }
                            if ("FALSE".equalsIgnoreCase(str)) {
                                return 0;
                            }
                            throw new DaoException("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + obj);
                        }
                    }
                    return obj;
                } else if (obj instanceof Date) {
                    return Long.valueOf(((Date) obj).getTime());
                } else {
                    if (obj instanceof Long) {
                        return obj;
                    }
                    throw new DaoException("Illegal date value: expected java.util.Date or Long for value " + obj);
                }
            } else {
                throw new DaoException("Illegal value: found array, but simple object required");
            }
        }

        private static Object[] d(h hVar, Object[] objArr) {
            for (int i10 = 0; i10 < objArr.length; i10++) {
                objArr[i10] = c(hVar, objArr[i10]);
            }
            return objArr;
        }

        public void b(StringBuilder sb2, String str) {
            d.h(sb2, str, this.f102781d).append(this.f102782e);
        }
    }

    public static class c extends a {

        /* renamed from: d  reason: collision with root package name */
        protected final String f102783d;

        public c(String str) {
            this.f102783d = str;
        }

        public c(String str, Object obj) {
            super(obj);
            this.f102783d = str;
        }

        public c(String str, Object... objArr) {
            super(objArr);
            this.f102783d = str;
        }

        public void b(StringBuilder sb2, String str) {
            sb2.append(this.f102783d);
        }
    }

    void a(List<Object> list);

    void b(StringBuilder sb2, String str);
}
