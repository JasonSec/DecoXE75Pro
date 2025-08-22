package com.tplink.tpm5.component.parentalcontrol.tm.bean;

import android.content.Context;
import android.text.TextUtils;
import com.tplink.tpm5.R;
import java.util.HashMap;
import java.util.Map;

public enum CategoryEnum {
    ADULT_CONTENT(0, "adult_content"),
    SEX_EDUCATION(1, "sex_education"),
    ONLINE_COMMUNICATIONS(3, "online_communications"),
    GAMBLING(4, "gambling"),
    SOCIAL_NETWORK(5, "social_network"),
    PAY_TO_SURF(6, "pay_to_surf"),
    MEDIA(7, "media"),
    DOWNLOAD(8, "download"),
    GAMES(9, "games");
    
    private static Map<String, CategoryEnum> stringToEnum;
    private String name;
    private int value;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f75764a = null;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|(3:17|18|20)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum[] r0 = com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f75764a = r0
                com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum r1 = com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.ADULT_CONTENT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f75764a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum r1 = com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.SEX_EDUCATION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f75764a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum r1 = com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.ONLINE_COMMUNICATIONS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f75764a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum r1 = com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.GAMBLING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f75764a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum r1 = com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.SOCIAL_NETWORK     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f75764a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum r1 = com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.PAY_TO_SURF     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f75764a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum r1 = com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.MEDIA     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f75764a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum r1 = com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.DOWNLOAD     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f75764a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum r1 = com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.GAMES     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum.a.<clinit>():void");
        }
    }

    static {
        int i10;
        stringToEnum = new HashMap();
        for (CategoryEnum categoryEnum : values()) {
            stringToEnum.put(categoryEnum.getName(), categoryEnum);
        }
    }

    private CategoryEnum(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static CategoryEnum fromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return stringToEnum.get(str);
    }

    public static String getDisplayName(Context context, CategoryEnum categoryEnum) {
        int i10;
        if (categoryEnum == null) {
            return "";
        }
        switch (a.f75764a[categoryEnum.ordinal()]) {
            case 1:
                i10 = R.string.parent_control_adult_content;
                break;
            case 2:
                i10 = R.string.parent_control_sex_education;
                break;
            case 3:
                i10 = R.string.parent_control_online_communications;
                break;
            case 4:
                i10 = R.string.parent_control_gambling;
                break;
            case 5:
                i10 = R.string.parent_control_social_networking;
                break;
            case 6:
                i10 = R.string.parent_control_pay_to_surf;
                break;
            case 7:
                i10 = R.string.parent_control_media;
                break;
            case 8:
                i10 = R.string.common_download;
                break;
            case 9:
                i10 = R.string.parent_control_games;
                break;
            default:
                return "";
        }
        return context.getString(i10);
    }

    public static String getExplanation(Context context, CategoryEnum categoryEnum) {
        int i10;
        if (categoryEnum == null) {
            return "";
        }
        switch (a.f75764a[categoryEnum.ordinal()]) {
            case 1:
                i10 = R.string.parent_control_adult_content_explanation;
                break;
            case 2:
                i10 = R.string.parent_control_sex_education_explanation;
                break;
            case 3:
                i10 = R.string.parent_control_online_communications_explanation;
                break;
            case 4:
                i10 = R.string.parent_control_gambling_explanation;
                break;
            case 5:
                i10 = R.string.parent_control_social_networking_explanation;
                break;
            case 6:
                i10 = R.string.parent_control_pay_to_surf_explanation;
                break;
            case 7:
                i10 = R.string.parent_control_media_explanation;
                break;
            case 8:
                i10 = R.string.parent_control_download_explanation;
                break;
            case 9:
                i10 = R.string.parent_control_games_explanation;
                break;
            default:
                return "";
        }
        return context.getString(i10);
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }
}
