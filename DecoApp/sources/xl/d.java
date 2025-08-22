package xl;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import jcifs.CIFSException;
import wl.a;

public final class d {
    private d() {
    }

    public static boolean a(List<c> list, int i10) {
        if (list == null) {
            return false;
        }
        for (c b10 : list) {
            if (b10.b() == i10) {
                return true;
            }
        }
        return false;
    }

    public static List<c> b(byte[] bArr) throws CIFSException {
        LinkedList linkedList = new LinkedList();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            int i11 = i10 + 4;
            if (i11 > bArr.length) {
                break;
            }
            int a10 = a.a(bArr, i10);
            int a11 = a.a(bArr, i10 + 2);
            if (a10 != 0) {
                byte[] bArr2 = new byte[a11];
                System.arraycopy(bArr, i11, bArr2, 0, a11);
                linkedList.add(e(a10, bArr2));
                i10 = a11 + i11;
            } else if (a11 == 0) {
                z10 = true;
            } else {
                throw new CIFSException("Invalid avLen for AvEOL");
            }
        }
        if (z10) {
            return linkedList;
        }
        throw new CIFSException("Missing AvEOL");
    }

    public static byte[] c(List<c> list) {
        int i10 = 0;
        for (c a10 : list) {
            i10 += a10.a().length + 4;
        }
        byte[] bArr = new byte[(i10 + 4)];
        int i11 = 0;
        for (c next : list) {
            byte[] a11 = next.a();
            a.f((long) next.b(), bArr, i11);
            a.f((long) a11.length, bArr, i11 + 2);
            System.arraycopy(a11, 0, bArr, i11 + 4, a11.length);
            i11 += a11.length + 4;
        }
        a.f(0, bArr, i11);
        a.f(0, bArr, i11 + 2);
        return bArr;
    }

    public static c d(List<c> list, int i10) {
        for (c next : list) {
            if (next.b() == i10) {
                return next;
            }
        }
        return null;
    }

    private static c e(int i10, byte[] bArr) {
        switch (i10) {
            case 6:
                return new b(bArr);
            case 7:
                return new g(bArr);
            case 8:
                return new e(bArr);
            case 9:
                return new f(bArr);
            case 10:
                return new a(bArr);
            default:
                return new c(i10, bArr);
        }
    }

    public static void f(List<c> list, int i10) {
        Iterator<c> it2 = list.iterator();
        while (it2.hasNext()) {
            if (it2.next().b() == i10) {
                it2.remove();
            }
        }
    }

    public static void g(List<c> list, c cVar) {
        f(list, cVar.b());
        list.add(cVar);
    }
}
