package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;
import java.util.HashMap;

public class g {

    /* renamed from: a  reason: collision with root package name */
    HashMap<Object, HashMap<String, float[]>> f5945a = new HashMap<>();

    public float a(Object obj, String str, int i10) {
        HashMap hashMap;
        float[] fArr;
        if (this.f5945a.containsKey(obj) && (hashMap = this.f5945a.get(obj)) != null && hashMap.containsKey(str) && (fArr = (float[]) hashMap.get(str)) != null && fArr.length > i10) {
            return fArr[i10];
        }
        return Float.NaN;
    }

    public void b(Object obj, String str, int i10, float f10) {
        HashMap hashMap;
        if (!this.f5945a.containsKey(obj)) {
            hashMap = new HashMap();
            float[] fArr = new float[(i10 + 1)];
            fArr[i10] = f10;
            hashMap.put(str, fArr);
        } else {
            hashMap = this.f5945a.get(obj);
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            if (!hashMap.containsKey(str)) {
                float[] fArr2 = new float[(i10 + 1)];
                fArr2[i10] = f10;
                hashMap.put(str, fArr2);
            } else {
                float[] fArr3 = (float[]) hashMap.get(str);
                if (fArr3 == null) {
                    fArr3 = new float[0];
                }
                if (fArr3.length <= i10) {
                    fArr3 = Arrays.copyOf(fArr3, i10 + 1);
                }
                fArr3[i10] = f10;
                hashMap.put(str, fArr3);
                return;
            }
        }
        this.f5945a.put(obj, hashMap);
    }
}
