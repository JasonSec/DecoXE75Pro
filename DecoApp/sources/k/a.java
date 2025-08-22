package k;

import android.os.Bundle;
import android.os.Parcel;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    private a() {
    }

    private static boolean a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (!(obj == null || obj2 == null)) {
            if (obj.equals(obj2)) {
                return true;
            }
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle)) {
                return c((Bundle) obj, (Bundle) obj2);
            }
            if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                return Arrays.equals((int[]) obj, (int[]) obj2);
            }
            if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                return Arrays.equals((byte[]) obj, (byte[]) obj2);
            }
            if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                return Arrays.equals((char[]) obj, (char[]) obj2);
            }
            if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                return Arrays.equals((long[]) obj, (long[]) obj2);
            }
            if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                return Arrays.equals((float[]) obj, (float[]) obj2);
            }
            if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                return Arrays.equals((short[]) obj, (short[]) obj2);
            }
            if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                return Arrays.equals((double[]) obj, (double[]) obj2);
            }
            if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                return Arrays.equals((boolean[]) obj, (boolean[]) obj2);
            }
            if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) obj2;
                if (objArr.length != objArr2.length) {
                    return false;
                }
                if (Arrays.equals(objArr, objArr2)) {
                    return true;
                }
                for (int i10 = 0; i10 < objArr.length; i10++) {
                    if (!a(objArr[i10], objArr2[i10])) {
                        return false;
                    }
                }
                return true;
            } else if ((obj instanceof ArrayList) && (obj2 instanceof ArrayList)) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (arrayList.size() != arrayList2.size()) {
                    return false;
                }
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    if (!a(arrayList.get(i11), arrayList2.get(i11))) {
                        return false;
                    }
                }
                return true;
            } else if ((obj instanceof SparseArray) && (obj2 instanceof SparseArray)) {
                SparseArray sparseArray = (SparseArray) obj;
                SparseArray sparseArray2 = (SparseArray) obj2;
                if (sparseArray.size() != sparseArray2.size()) {
                    return false;
                }
                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                    if (sparseArray.keyAt(i12) != sparseArray2.keyAt(i12) || !a(sparseArray.valueAt(i12), sparseArray2.valueAt(i12))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @NonNull
    public static Bundle b(@NonNull Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeBundle(bundle);
            byte[] marshall = obtain.marshall();
            obtain.unmarshall(marshall, 0, marshall.length);
            obtain.setDataPosition(0);
            return obtain.readBundle();
        } finally {
            obtain.recycle();
        }
    }

    public static boolean c(@Nullable Bundle bundle, @Nullable Bundle bundle2) {
        if (bundle == null && bundle2 == null) {
            return true;
        }
        if (bundle == null || bundle2 == null || bundle.size() != bundle2.size() || !bundle.keySet().equals(bundle2.keySet())) {
            return false;
        }
        for (String next : bundle.keySet()) {
            if (!a(bundle.get(next), bundle2.get(next))) {
                return false;
            }
        }
        return true;
    }

    public static int d(@Nullable Bundle bundle) {
        int i10;
        int i11;
        if (bundle == null) {
            return 0;
        }
        int i12 = 1;
        int[] iArr = new int[(bundle.size() + 1)];
        String[] strArr = (String[]) bundle.keySet().toArray(new String[0]);
        Arrays.sort(strArr);
        iArr[0] = Arrays.hashCode(strArr);
        for (String str : strArr) {
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                i10 = i12 + 1;
                iArr[i12] = d((Bundle) obj);
            } else if (obj instanceof int[]) {
                i10 = i12 + 1;
                iArr[i12] = Arrays.hashCode((int[]) obj);
            } else if (obj instanceof byte[]) {
                i10 = i12 + 1;
                iArr[i12] = Arrays.hashCode((byte[]) obj);
            } else if (obj instanceof char[]) {
                i10 = i12 + 1;
                iArr[i12] = Arrays.hashCode((char[]) obj);
            } else if (obj instanceof long[]) {
                i10 = i12 + 1;
                iArr[i12] = Arrays.hashCode((long[]) obj);
            } else if (obj instanceof float[]) {
                i10 = i12 + 1;
                iArr[i12] = Arrays.hashCode((float[]) obj);
            } else if (obj instanceof short[]) {
                i10 = i12 + 1;
                iArr[i12] = Arrays.hashCode((short[]) obj);
            } else if (obj instanceof double[]) {
                i10 = i12 + 1;
                iArr[i12] = Arrays.hashCode((double[]) obj);
            } else if (obj instanceof boolean[]) {
                i10 = i12 + 1;
                iArr[i12] = Arrays.hashCode((boolean[]) obj);
            } else if (obj instanceof String[]) {
                i10 = i12 + 1;
                iArr[i12] = Arrays.hashCode((String[]) obj);
            } else {
                if (obj instanceof Object[]) {
                    Object[] objArr = (Object[]) obj;
                    int[] iArr2 = new int[objArr.length];
                    for (int i13 = 0; i13 < objArr.length; i13++) {
                        Object obj2 = objArr[i13];
                        if (obj2 instanceof Bundle) {
                            iArr2[i13] = d((Bundle) obj2);
                        } else if (obj2 != null) {
                            iArr2[i13] = obj2.hashCode();
                        }
                    }
                    i11 = i12 + 1;
                    iArr[i12] = Arrays.hashCode(iArr2);
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    int[] iArr3 = new int[size];
                    for (int i14 = 0; i14 < size; i14++) {
                        Object obj3 = arrayList.get(i14);
                        if (obj3 instanceof Bundle) {
                            iArr3[i14] = d((Bundle) obj3);
                        } else if (obj3 != null) {
                            iArr3[i14] = obj3.hashCode();
                        }
                    }
                    i11 = i12 + 1;
                    iArr[i12] = Arrays.hashCode(iArr3);
                } else if (obj instanceof SparseArray) {
                    SparseArray sparseArray = (SparseArray) obj;
                    int[] iArr4 = new int[(sparseArray.size() * 2)];
                    for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                        int i16 = i15 * 2;
                        iArr4[i16] = sparseArray.keyAt(i15);
                        Object valueAt = sparseArray.valueAt(i15);
                        if (valueAt instanceof Bundle) {
                            iArr4[i16 + 1] = d((Bundle) valueAt);
                        } else if (valueAt != null) {
                            iArr4[i16 + 1] = valueAt.hashCode();
                        }
                    }
                    i11 = i12 + 1;
                    iArr[i12] = Arrays.hashCode(iArr4);
                } else {
                    i10 = i12 + 1;
                    iArr[i12] = obj.hashCode();
                }
                i12 = i11;
            }
            i12 = i10;
        }
        return Arrays.hashCode(iArr);
    }
}
