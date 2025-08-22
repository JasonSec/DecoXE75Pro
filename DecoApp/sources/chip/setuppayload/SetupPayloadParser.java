package chip.setuppayload;

import java.util.logging.Level;
import java.util.logging.Logger;

public class SetupPayloadParser {
    private static final Logger LOGGER = Logger.getLogger(SetupPayloadParser.class.getSimpleName());

    public static class InvalidEntryCodeFormatException extends Exception {
        private static final long serialVersionUID = 1;

        public InvalidEntryCodeFormatException(String str) {
            super(String.format("Invalid format for entry code string: %s", new Object[]{str}), (Throwable) null);
        }
    }

    public static class SetupPayloadException extends Exception {
        private static final long serialVersionUID = 1;
        public int errorCode;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public SetupPayloadException(int r3, java.lang.String r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: chip.setuppayload.SetupPayloadParser.SetupPayloadException.<init>(int, java.lang.String):void");
        }
    }

    public static class UnrecognizedQrCodeException extends Exception {
        private static final long serialVersionUID = 1;

        public UnrecognizedQrCodeException(String str) {
            super(String.format("Invalid QR code string: %s", new Object[]{str}), (Throwable) null);
        }
    }

    static {
        try {
            System.loadLibrary("SetupPayloadParser");
        } catch (UnsatisfiedLinkError e10) {
            LOGGER.log(Level.SEVERE, "Cannot load library.", e10);
        }
    }

    private native SetupPayload fetchPayloadFromManualEntryCode(String str, boolean z10) throws InvalidEntryCodeFormatException, SetupPayloadException;

    private native SetupPayload fetchPayloadFromQrCode(String str, boolean z10) throws UnrecognizedQrCodeException, SetupPayloadException;

    public native String getManualEntryCodeFromPayload(SetupPayload setupPayload) throws SetupPayloadException;

    public native String getQrCodeFromPayload(SetupPayload setupPayload) throws SetupPayloadException;

    public SetupPayload parseManualEntryCode(String str) throws InvalidEntryCodeFormatException, SetupPayloadException {
        return fetchPayloadFromManualEntryCode(str, false);
    }

    public SetupPayload parseManualEntryCode(String str, boolean z10) throws InvalidEntryCodeFormatException, SetupPayloadException {
        return fetchPayloadFromManualEntryCode(str, z10);
    }

    public SetupPayload parseQrCode(String str) throws UnrecognizedQrCodeException, SetupPayloadException {
        return fetchPayloadFromQrCode(str, false);
    }

    public SetupPayload parseQrCode(String str, boolean z10) throws UnrecognizedQrCodeException, SetupPayloadException {
        return fetchPayloadFromQrCode(str, z10);
    }
}
