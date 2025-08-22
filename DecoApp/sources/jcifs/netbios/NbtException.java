package jcifs.netbios;

import jcifs.CIFSException;

public class NbtException extends CIFSException {
    public static final int ACT_ERR = 6;
    public static final int CALLED_NOT_PRESENT = 130;
    public static final int CFT_ERR = 7;
    public static final int CONNECTION_REFUSED = -1;
    public static final int ERR_NAM_SRVC = 1;
    public static final int ERR_SSN_SRVC = 2;
    public static final int FMT_ERR = 1;
    public static final int IMP_ERR = 4;
    public static final int NOT_LISTENING_CALLED = 128;
    public static final int NOT_LISTENING_CALLING = 129;
    public static final int NO_RESOURCES = 131;
    public static final int RFS_ERR = 5;
    public static final int SRV_ERR = 2;
    public static final int SUCCESS = 0;
    public static final int UNSPECIFIED = 143;
    private static final long serialVersionUID = 492638554095148960L;
    public int errorClass;
    public int errorCode;

    public NbtException(int i10, int i11) {
        super(getErrorString(i10, i11));
        this.errorClass = i10;
        this.errorCode = i11;
    }

    public static String getErrorString(int i10, int i11) {
        String str;
        StringBuilder sb2;
        StringBuilder sb3;
        String str2;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    sb3 = new StringBuilder();
                    sb3.append("");
                    sb3.append("unknown error class: ");
                    sb3.append(i10);
                } else {
                    str = "" + "ERR_SSN_SRVC/";
                    if (i11 == -1) {
                        sb3 = new StringBuilder();
                        sb3.append(str);
                        str2 = "Connection refused";
                    } else if (i11 != 143) {
                        switch (i11) {
                            case 128:
                                sb3 = new StringBuilder();
                                sb3.append(str);
                                str2 = "Not listening on called name";
                                break;
                            case 129:
                                sb3 = new StringBuilder();
                                sb3.append(str);
                                str2 = "Not listening for calling name";
                                break;
                            case 130:
                                sb3 = new StringBuilder();
                                sb3.append(str);
                                str2 = "Called name not present";
                                break;
                            case 131:
                                sb3 = new StringBuilder();
                                sb3.append(str);
                                str2 = "Called name present, but insufficient resources";
                                break;
                            default:
                                sb2 = new StringBuilder();
                                break;
                        }
                    } else {
                        sb3 = new StringBuilder();
                        sb3.append(str);
                        str2 = "Unspecified error";
                    }
                    sb3.append(str2);
                }
                return sb3.toString();
            }
            str = "" + "ERR_NAM_SRVC/";
            if (i11 == 1) {
                str = str + "FMT_ERR: Format Error";
            }
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("Unknown error code: ");
            sb2.append(i11);
            return sb2.toString();
        }
        return "" + "SUCCESS";
    }

    public String toString() {
        return new String("errorClass=" + this.errorClass + ",errorCode=" + this.errorCode + ",errorString=" + getErrorString(this.errorClass, this.errorCode));
    }
}
