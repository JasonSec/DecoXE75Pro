package com.amazon.identity.auth.device;

public class CodePairError extends Exception {
    public static final String CODE_PAIR_ERROR_EXECEPTION = "CODE_PAIR_ERROR_EXECEPTION";
    public static final int RESULT_CODE_PAIR_ERROR = 1;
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
        ERROR_INVALID_REQUEST(r1, 1),
        ERROR_INVALID_GRANT(r1, 2),
        ERROR_INVALID_CLIENT(r1, 3),
        ERROR_INVALID_SCOPE(r1, 4),
        ERROR_UNAUTHORIZED_CLIENT(r1, 5),
        ERROR_WEBVIEW_SSL(r1, 6),
        ERROR_ACCESS_DENIED(r1, 7),
        ERROR_COM(r14, 8),
        ERROR_IO(r14, 9),
        ERROR_BAD_PARAM(r14, 10),
        ERROR_JSON(r14, 11),
        ERROR_PARSE(r14, 12),
        ERROR_SERVER_REPSONSE(r14, 13),
        ERROR_DATA_STORAGE(r14, 14),
        ERROR_BAD_API_PARAM(r14, 15),
        ERROR_INIT(r14, 16),
        ERROR_RESOURCES(r14, 17),
        ERROR_INVALID_API(r14, 18),
        ERROR_SECURITY(r14, 19),
        ERROR_UNKNOWN(ERROR_CATEGORY.UNKNOWN, 20),
        ERROR_REGISTRATION(r1, 21);
        
        private final ERROR_CATEGORY _category;
        private final int _value;

        private ERROR_TYPE(ERROR_CATEGORY error_category, int i10) {
            this._category = error_category;
            this._value = i10;
        }

        public ERROR_CATEGORY getCategory() {
            return this._category;
        }

        public int getValue() {
            return this._value;
        }
    }

    public CodePairError(String str, ERROR_TYPE error_type) {
        super(str);
        this._type = error_type;
    }

    public CodePairError(String str, Throwable th2, ERROR_TYPE error_type) {
        super(str, th2);
        this._type = error_type;
    }

    public static <T> CodePairError getCodePairError(Throwable th2, Class<T> cls) {
        return getCodePairError(th2, cls, ERROR_TYPE.ERROR_UNKNOWN);
    }

    public static <T> CodePairError getCodePairError(Throwable th2, Class<T> cls, ERROR_TYPE error_type) {
        return new CodePairError("Unexpected error in " + cls.getName(), th2, error_type);
    }

    public ERROR_CATEGORY getCategory() {
        return this._type.getCategory();
    }

    public ERROR_TYPE getType() {
        return this._type;
    }

    public String toString() {
        return "CodePairError cat= " + this._type.getCategory() + " type=" + this._type + " - " + super.toString();
    }
}
