package com.amazon.identity.auth.device;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

public class AuthError extends Exception implements Parcelable, e {
    public static final String AUTH_ERROR_EXECEPTION = "AUTH_ERROR_EXECEPTION";
    public static final Parcelable.Creator<AuthError> CREATOR = new a();
    private static final String LOG_TAG = "com.amazon.identity.auth.device.AuthError";
    public static final int RESULT_AUTH_ERROR = 1;
    private static final long serialVersionUID = 1;
    private final ERROR_TYPE _type;

    public enum ERROR_CATEGORY {
        ACTION,
        BAD_REQUEST,
        NETWORK,
        INTERNAL,
        UNKNOWN
    }

    public enum ERROR_TYPE {
        ERROR_INVALID_TOKEN(r1, 1),
        ERROR_INVALID_GRANT(r1, 2),
        ERROR_INVALID_CLIENT(r1, 3),
        ERROR_INVALID_SCOPE(r1, 4),
        ERROR_UNAUTHORIZED_CLIENT(r1, 5),
        ERROR_WEBVIEW_SSL(r1, 6),
        ERROR_ACCESS_DENIED(r1, 7),
        ERROR_COM(r13, 8),
        ERROR_IO(r13, 9),
        ERROR_BAD_PARAM(r15, 10),
        ERROR_JSON(r15, 11),
        ERROR_PARSE(r15, 12),
        ERROR_SERVER_REPSONSE(r15, 13),
        ERROR_DATA_STORAGE(r15, 14),
        ERROR_THREAD(r15, 15),
        ERROR_DCP_DMS(r1, 16),
        ERROR_FORCE_UPDATE(r1, 17),
        ERROR_REVOKE_AUTH(r15, 18),
        ERROR_AUTH_DIALOG(r15, 19),
        ERROR_BAD_API_PARAM(r15, 20),
        ERROR_INIT(r15, 21),
        ERROR_RESOURCES(r15, 22),
        ERROR_DIRECTED_ID_NOT_FOUND(r15, 23),
        ERROR_INVALID_API(r15, 24),
        ERROR_SECURITY(r15, 25),
        ERROR_UNKNOWN(ERROR_CATEGORY.UNKNOWN, 26),
        ERROR_REGISTRATION(r1, 27),
        ERROR_MISSING_CODE_CHALLENGE(r15, 28),
        ERROR_MISSING_TOKEN_FOR_REQUIRED_SCOPES(r15, 29);
        
        /* access modifiers changed from: private */
        public static int ERROR_CODE_V2;
        private final ERROR_CATEGORY _category;
        private final int _value;

        static {
            ERROR_CODE_V2 = 27;
        }

        private ERROR_TYPE(ERROR_CATEGORY error_category, int i10) {
            this._category = error_category;
            this._value = i10;
        }

        public static ERROR_TYPE fromValue(int i10) {
            for (ERROR_TYPE error_type : values()) {
                if (error_type.value() == i10) {
                    return error_type;
                }
            }
            return ERROR_UNKNOWN;
        }

        public ERROR_CATEGORY getCategory() {
            return this._category;
        }

        public int value() {
            return this._value;
        }
    }

    static class a implements Parcelable.Creator<AuthError> {
        a() {
        }

        /* renamed from: a */
        public AuthError createFromParcel(Parcel parcel) {
            String readString = parcel.readString();
            Throwable th2 = (Throwable) parcel.readValue(Throwable.class.getClassLoader());
            ERROR_TYPE error_type = (ERROR_TYPE) parcel.readSerializable();
            if (error_type == ERROR_TYPE.ERROR_UNKNOWN) {
                error_type = ERROR_TYPE.fromValue(parcel.readInt());
            }
            return new AuthError(readString, th2, error_type);
        }

        /* renamed from: b */
        public AuthError[] newArray(int i10) {
            return new AuthError[i10];
        }
    }

    public AuthError(Parcel parcel) {
        this(parcel.readString(), (Throwable) parcel.readValue(Throwable.class.getClassLoader()), (ERROR_TYPE) parcel.readSerializable());
    }

    public AuthError(String str, ERROR_TYPE error_type) {
        super(str);
        this._type = error_type;
    }

    public AuthError(String str, Throwable th2, ERROR_TYPE error_type) {
        super(str, th2);
        this._type = error_type;
    }

    public static AuthError extractError(Intent intent) {
        try {
            return (AuthError) intent.getParcelableExtra(AUTH_ERROR_EXECEPTION);
        } catch (Exception unused) {
            com.amazon.identity.auth.map.device.utils.a.c(LOG_TAG, "Error Extracting AuthError");
            return null;
        }
    }

    public static AuthError extractError(Bundle bundle) {
        try {
            return (AuthError) bundle.getParcelable(AUTH_ERROR_EXECEPTION);
        } catch (Exception unused) {
            com.amazon.identity.auth.map.device.utils.a.c(LOG_TAG, "Error Extracting AuthError");
            return null;
        }
    }

    public static <T> AuthError getAuthError(Throwable th2, Class<T> cls) {
        return getAuthError(th2, cls, ERROR_TYPE.ERROR_UNKNOWN);
    }

    public static <T> AuthError getAuthError(Throwable th2, Class<T> cls, ERROR_TYPE error_type) {
        return new AuthError("Unexpected error in " + cls.getName(), th2, error_type);
    }

    public static Bundle getErrorBundle(Intent intent) {
        return getErrorBundle(extractError(intent));
    }

    public static Bundle getErrorBundle(AuthError authError) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(AUTH_ERROR_EXECEPTION, authError);
        return bundle;
    }

    public static <T> Bundle getErrorBundle(Throwable th2, Class<T> cls, ERROR_TYPE error_type) {
        return getErrorBundle(getAuthError(th2, cls, error_type));
    }

    public IBinder asBinder() {
        return null;
    }

    public int describeContents() {
        return 0;
    }

    public ERROR_CATEGORY getCategory() {
        return this._type.getCategory();
    }

    public ERROR_TYPE getType() {
        return this._type;
    }

    public String toString() {
        return "AuthError cat= " + this._type.getCategory() + " type=" + this._type + " - " + super.toString();
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(getMessage());
        parcel.writeValue(getCause() != null ? getCause() : null);
        parcel.writeSerializable(this._type.value() < ERROR_TYPE.ERROR_CODE_V2 ? this._type : ERROR_TYPE.ERROR_UNKNOWN);
        parcel.writeInt(this._type.value());
    }
}
