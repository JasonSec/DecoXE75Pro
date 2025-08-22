package chip.devicecontroller;

public class ChipDeviceControllerException extends RuntimeException {
    private static final long serialVersionUID = 1;
    public int errorCode;

    public ChipDeviceControllerException() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ChipDeviceControllerException(int r3, java.lang.String r4) {
        /*
            r2 = this;
            if (r4 == 0) goto L_0x0003
            goto L_0x0013
        L_0x0003:
            r4 = 1
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r4[r0] = r1
            java.lang.String r0 = "Error Code %d"
            java.lang.String r4 = java.lang.String.format(r0, r4)
        L_0x0013:
            r2.<init>(r4)
            r2.errorCode = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: chip.devicecontroller.ChipDeviceControllerException.<init>(int, java.lang.String):void");
    }
}
