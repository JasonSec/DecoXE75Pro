package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbue;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class zbuk<MessageType extends zbuk<MessageType, BuilderType>, BuilderType extends zbue<MessageType, BuilderType>> extends zbsm<MessageType, BuilderType> {
    private static final Map zbb = new ConcurrentHashMap();
    protected zbxb zbc = zbxb.zbc();
    private int zbd = -1;

    protected static Object zbA(zbvx zbvx, String str, Object[] objArr) {
        return new zbwi(zbvx, str, objArr);
    }

    protected static void zbD(Class cls, zbuk zbuk) {
        zbuk.zbC();
        zbb.put(cls, zbuk);
    }

    protected static final boolean zbF(zbuk zbuk, boolean z10) {
        byte byteValue = ((Byte) zbuk.zbb(1, (Object) null, (Object) null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zbk = zbwg.zba().zbb(zbuk.getClass()).zbk(zbuk);
        if (z10) {
            zbuk.zbb(2, true != zbk ? null : zbuk, (Object) null);
        }
        return zbk;
    }

    private final int zbc(zbwj zbwj) {
        if (zbwj != null) {
            return zbwj.zba(this);
        }
        return zbwg.zba().zbb(getClass()).zba(this);
    }

    private static zbuk zbe(zbuk zbuk, byte[] bArr, int i10, int i11, zbtu zbtu) throws zbuw {
        zbuk zbt = zbuk.zbt();
        try {
            zbwj zbb2 = zbwg.zba().zbb(zbt.getClass());
            zbb2.zbh(zbt, bArr, 0, i11, new zbst(zbtu));
            zbb2.zbf(zbt);
            return zbt;
        } catch (zbuw e10) {
            e10.zbf(zbt);
            throw e10;
        } catch (zbwz e11) {
            zbuw zba = e11.zba();
            zba.zbf(zbt);
            throw zba;
        } catch (IOException e12) {
            if (e12.getCause() instanceof zbuw) {
                throw ((zbuw) e12.getCause());
            }
            zbuw zbuw = new zbuw(e12);
            zbuw.zbf(zbt);
            throw zbuw;
        } catch (IndexOutOfBoundsException unused) {
            zbuw zbg = zbuw.zbg();
            zbg.zbf(zbt);
            throw zbg;
        }
    }

    public static zbui zbr(zbvx zbvx, Object obj, zbvx zbvx2, zbun zbun, int i10, zbxq zbxq, Class cls) {
        return new zbui(zbvx, obj, zbvx2, new zbuh((zbun) null, 32149011, zbxq, false, false), cls);
    }

    static zbuk zbs(Class cls) {
        Map map = zbb;
        zbuk zbuk = (zbuk) map.get(cls);
        if (zbuk == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zbuk = (zbuk) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (zbuk == null) {
            zbuk = (zbuk) ((zbuk) zbxk.zbe(cls)).zbb(6, (Object) null, (Object) null);
            if (zbuk != null) {
                map.put(cls, zbuk);
            } else {
                throw new IllegalStateException();
            }
        }
        return zbuk;
    }

    protected static zbuk zbu(zbuk zbuk, byte[] bArr, zbtu zbtu) throws zbuw {
        zbuk zbe = zbe(zbuk, bArr, 0, bArr.length, zbtu);
        if (zbe == null || zbe.zbp()) {
            return zbe;
        }
        zbuw zba = new zbwz(zbe).zba();
        zba.zbf(zbe);
        throw zba;
    }

    protected static zbup zbv() {
        return zbub.zbe();
    }

    protected static zbuq zbw() {
        return zbul.zbf();
    }

    protected static zbus zbx() {
        return zbvl.zbf();
    }

    protected static zbut zby() {
        return zbwh.zbe();
    }

    static Object zbz(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zbwg.zba().zbb(getClass()).zbj(this, (zbuk) obj);
    }

    public final int hashCode() {
        if (zbG()) {
            return zbn();
        }
        int i10 = this.zba;
        if (i10 != 0) {
            return i10;
        }
        int zbn = zbn();
        this.zba = zbn;
        return zbn;
    }

    public final String toString() {
        return zbvz.zba(this, super.toString());
    }

    /* access modifiers changed from: protected */
    public final void zbB() {
        zbwg.zba().zbb(getClass()).zbf(this);
        zbC();
    }

    /* access modifiers changed from: package-private */
    public final void zbC() {
        this.zbd &= Integer.MAX_VALUE;
    }

    /* access modifiers changed from: package-private */
    public final void zbE(int i10) {
        this.zbd = (this.zbd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    /* access modifiers changed from: package-private */
    public final boolean zbG() {
        return (this.zbd & Integer.MIN_VALUE) != 0;
    }

    public final /* synthetic */ zbvw zbJ() {
        return (zbue) zbb(5, (Object) null, (Object) null);
    }

    public final /* synthetic */ zbvw zbK() {
        zbue zbue = (zbue) zbb(5, (Object) null, (Object) null);
        zbue.zbh(this);
        return zbue;
    }

    public final void zbL(zbtp zbtp) throws IOException {
        zbwg.zba().zbb(getClass()).zbi(this, zbtq.zba(zbtp));
    }

    /* access modifiers changed from: protected */
    public abstract Object zbb(int i10, Object obj, Object obj2);

    /* access modifiers changed from: package-private */
    public final int zbj(zbwj zbwj) {
        if (zbG()) {
            int zbc2 = zbc(zbwj);
            if (zbc2 >= 0) {
                return zbc2;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + zbc2);
        }
        int i10 = this.zbd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int zbc3 = zbc(zbwj);
        if (zbc3 >= 0) {
            this.zbd = (this.zbd & Integer.MIN_VALUE) | zbc3;
            return zbc3;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + zbc3);
    }

    public final /* synthetic */ zbvx zbm() {
        return (zbuk) zbb(6, (Object) null, (Object) null);
    }

    /* access modifiers changed from: package-private */
    public final int zbn() {
        return zbwg.zba().zbb(getClass()).zbb(this);
    }

    public final int zbo() {
        int i10;
        if (zbG()) {
            i10 = zbc((zbwj) null);
            if (i10 < 0) {
                throw new IllegalStateException("serialized size must be non-negative, was " + i10);
            }
        } else {
            i10 = this.zbd & Integer.MAX_VALUE;
            if (i10 == Integer.MAX_VALUE) {
                i10 = zbc((zbwj) null);
                if (i10 >= 0) {
                    this.zbd = (this.zbd & Integer.MIN_VALUE) | i10;
                } else {
                    throw new IllegalStateException("serialized size must be non-negative, was " + i10);
                }
            }
        }
        return i10;
    }

    public final boolean zbp() {
        return zbF(this, true);
    }

    /* access modifiers changed from: protected */
    public final zbue zbq() {
        return (zbue) zbb(5, (Object) null, (Object) null);
    }

    /* access modifiers changed from: package-private */
    public final zbuk zbt() {
        return (zbuk) zbb(4, (Object) null, (Object) null);
    }
}
