package jcifs.smb;

import androidx.exifinterface.media.ExifInterface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import jcifs.CIFSException;
import jcifs.util.e;

public class SmbException extends CIFSException implements q, h, e1 {
    private static final Map<Integer, Integer> dosErrorCodeStatuses;
    private static final Map<Integer, String> errorCodeMessages;
    private static final long serialVersionUID = 484863569441792249L;
    private static final Map<Integer, String> winErrorCodeMessages;
    private int status;

    static {
        HashMap hashMap = new HashMap();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = q.Q2;
            if (i11 >= iArr.length) {
                break;
            }
            hashMap.put(Integer.valueOf(iArr[i11]), q.R2[i11]);
            i11++;
        }
        HashMap hashMap2 = new HashMap();
        int i12 = 0;
        while (true) {
            int[][] iArr2 = h.f91872k1;
            if (i12 >= iArr2.length) {
                break;
            }
            hashMap2.put(Integer.valueOf(iArr2[i12][0]), Integer.valueOf(iArr2[i12][1]));
            String str = (String) hashMap.get(Integer.valueOf(iArr2[i12][1]));
            if (str != null) {
                hashMap.put(Integer.valueOf(iArr2[i12][0]), str);
            }
            i12++;
        }
        hashMap.put(0, "NT_STATUS_SUCCESS");
        errorCodeMessages = Collections.unmodifiableMap(hashMap);
        dosErrorCodeStatuses = Collections.unmodifiableMap(hashMap2);
        HashMap hashMap3 = new HashMap();
        while (true) {
            int[] iArr3 = e1.f91824d3;
            if (i10 < iArr3.length) {
                hashMap3.put(Integer.valueOf(iArr3[i10]), e1.f91825e3[i10]);
                i10++;
            } else {
                winErrorCodeMessages = Collections.unmodifiableMap(hashMap3);
                return;
            }
        }
    }

    public SmbException() {
    }

    public SmbException(int i10, Throwable th2) {
        super(getMessageByCode(i10), th2);
        this.status = getStatusByCode(i10);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SmbException(int i10, boolean z10) {
        super(z10 ? getMessageByWinerrCode(i10) : getMessageByCode(i10));
        this.status = !z10 ? getStatusByCode(i10) : i10;
    }

    public SmbException(String str) {
        super(str);
        this.status = q.f91974q1;
    }

    public SmbException(String str, Throwable th2) {
        super(str, th2);
        this.status = q.f91974q1;
    }

    public static String getMessageByCode(int i10) {
        String str = errorCodeMessages.get(Integer.valueOf(i10));
        if (str != null) {
            return str;
        }
        return "0x" + e.c(i10, 8);
    }

    static String getMessageByWinerrCode(int i10) {
        String str = winErrorCodeMessages.get(Integer.valueOf(i10));
        if (str != null) {
            return str;
        }
        return ExifInterface.LONGITUDE_WEST + e.c(i10, 8);
    }

    static int getStatusByCode(int i10) {
        if ((-1073741824 & i10) != 0) {
            return i10;
        }
        Map<Integer, Integer> map = dosErrorCodeStatuses;
        return map.containsKey(Integer.valueOf(i10)) ? map.get(Integer.valueOf(i10)).intValue() : q.f91974q1;
    }

    static SmbException wrap(CIFSException cIFSException) {
        return cIFSException instanceof SmbException ? (SmbException) cIFSException : new SmbException(cIFSException.getMessage(), (Throwable) cIFSException);
    }

    public int getNtStatus() {
        return this.status;
    }

    @Deprecated
    public Throwable getRootCause() {
        return getCause();
    }
}
