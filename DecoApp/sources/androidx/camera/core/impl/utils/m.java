package androidx.camera.core.impl.utils;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.q1;
import androidx.camera.core.y1;
import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

@RequiresApi(21)
public final class m {

    /* renamed from: c  reason: collision with root package name */
    public static final long f4468c = -1;

    /* renamed from: d  reason: collision with root package name */
    private static final String f4469d = "m";

    /* renamed from: e  reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f4470e = new a();

    /* renamed from: f  reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f4471f = new b();

    /* renamed from: g  reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f4472g = new c();

    /* renamed from: h  reason: collision with root package name */
    private static final String f4473h = "K";

    /* renamed from: i  reason: collision with root package name */
    private static final String f4474i = "M";

    /* renamed from: j  reason: collision with root package name */
    private static final String f4475j = "N";

    /* renamed from: k  reason: collision with root package name */
    private static final List<String> f4476k = o();

    /* renamed from: l  reason: collision with root package name */
    private static final List<String> f4477l = Arrays.asList(new String[]{ExifInterface.TAG_IMAGE_WIDTH, ExifInterface.TAG_IMAGE_LENGTH, ExifInterface.TAG_PIXEL_X_DIMENSION, ExifInterface.TAG_PIXEL_Y_DIMENSION, ExifInterface.TAG_COMPRESSION, ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, ExifInterface.TAG_THUMBNAIL_IMAGE_LENGTH, ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH, ExifInterface.TAG_THUMBNAIL_ORIENTATION});

    /* renamed from: a  reason: collision with root package name */
    private final ExifInterface f4478a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4479b = false;

    class a extends ThreadLocal<SimpleDateFormat> {
        a() {
        }

        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    class b extends ThreadLocal<SimpleDateFormat> {
        b() {
        }

        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    class c extends ThreadLocal<SimpleDateFormat> {
        c() {
        }

        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    private static final class d {

        static final class a {

            /* renamed from: a  reason: collision with root package name */
            final double f4480a;

            a(double d10) {
                this.f4480a = d10;
            }

            /* access modifiers changed from: package-private */
            public double a() {
                return this.f4480a / 2.23694d;
            }
        }

        private d() {
        }

        static a a(double d10) {
            return new a(d10 * 0.621371d);
        }

        static a b(double d10) {
            return new a(d10 * 1.15078d);
        }

        static a c(double d10) {
            return new a(d10);
        }
    }

    private m(ExifInterface exifInterface) {
        this.f4478a = exifInterface;
    }

    private long A(@Nullable String str) {
        if (str == null) {
            return -1;
        }
        try {
            return e(str).getTime();
        } catch (ParseException unused) {
            return -1;
        }
    }

    private long B(@Nullable String str, @Nullable String str2) {
        if (str == null && str2 == null) {
            return -1;
        }
        if (str2 == null) {
            try {
                return d(str).getTime();
            } catch (ParseException unused) {
                return -1;
            }
        } else if (str == null) {
            try {
                return f(str2).getTime();
            } catch (ParseException unused2) {
                return -1;
            }
        } else {
            return A(str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
        }
    }

    private void a() {
        long currentTimeMillis = System.currentTimeMillis();
        String g10 = g(currentTimeMillis);
        this.f4478a.setAttribute(ExifInterface.TAG_DATETIME, g10);
        try {
            this.f4478a.setAttribute(ExifInterface.TAG_SUBSEC_TIME, Long.toString(currentTimeMillis - e(g10).getTime()));
        } catch (ParseException unused) {
        }
    }

    private static Date d(String str) throws ParseException {
        return f4470e.get().parse(str);
    }

    private static Date e(String str) throws ParseException {
        return f4472g.get().parse(str);
    }

    private static Date f(String str) throws ParseException {
        return f4471f.get().parse(str);
    }

    private static String g(long j10) {
        return f4472g.get().format(new Date(j10));
    }

    @NonNull
    public static m i(@NonNull File file) throws IOException {
        return j(file.toString());
    }

    @NonNull
    public static m j(@NonNull String str) throws IOException {
        return new m(new ExifInterface(str));
    }

    @NonNull
    public static m k(@NonNull q1 q1Var) throws IOException {
        ByteBuffer f10 = q1Var.U1()[0].f();
        f10.rewind();
        byte[] bArr = new byte[f10.capacity()];
        f10.get(bArr);
        return l(new ByteArrayInputStream(bArr));
    }

    @NonNull
    public static m l(@NonNull InputStream inputStream) throws IOException {
        return new m(new ExifInterface(inputStream));
    }

    @NonNull
    public static List<String> o() {
        return Arrays.asList(new String[]{ExifInterface.TAG_IMAGE_WIDTH, ExifInterface.TAG_IMAGE_LENGTH, ExifInterface.TAG_BITS_PER_SAMPLE, ExifInterface.TAG_COMPRESSION, ExifInterface.TAG_PHOTOMETRIC_INTERPRETATION, ExifInterface.TAG_ORIENTATION, ExifInterface.TAG_SAMPLES_PER_PIXEL, ExifInterface.TAG_PLANAR_CONFIGURATION, ExifInterface.TAG_Y_CB_CR_SUB_SAMPLING, ExifInterface.TAG_Y_CB_CR_POSITIONING, ExifInterface.TAG_X_RESOLUTION, ExifInterface.TAG_Y_RESOLUTION, ExifInterface.TAG_RESOLUTION_UNIT, ExifInterface.TAG_STRIP_OFFSETS, ExifInterface.TAG_ROWS_PER_STRIP, ExifInterface.TAG_STRIP_BYTE_COUNTS, ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, ExifInterface.TAG_TRANSFER_FUNCTION, ExifInterface.TAG_WHITE_POINT, ExifInterface.TAG_PRIMARY_CHROMATICITIES, ExifInterface.TAG_Y_CB_CR_COEFFICIENTS, ExifInterface.TAG_REFERENCE_BLACK_WHITE, ExifInterface.TAG_DATETIME, ExifInterface.TAG_IMAGE_DESCRIPTION, ExifInterface.TAG_MAKE, ExifInterface.TAG_MODEL, ExifInterface.TAG_SOFTWARE, ExifInterface.TAG_ARTIST, ExifInterface.TAG_COPYRIGHT, ExifInterface.TAG_EXIF_VERSION, ExifInterface.TAG_FLASHPIX_VERSION, ExifInterface.TAG_COLOR_SPACE, ExifInterface.TAG_GAMMA, ExifInterface.TAG_PIXEL_X_DIMENSION, ExifInterface.TAG_PIXEL_Y_DIMENSION, ExifInterface.TAG_COMPONENTS_CONFIGURATION, ExifInterface.TAG_COMPRESSED_BITS_PER_PIXEL, ExifInterface.TAG_MAKER_NOTE, ExifInterface.TAG_USER_COMMENT, ExifInterface.TAG_RELATED_SOUND_FILE, ExifInterface.TAG_DATETIME_ORIGINAL, ExifInterface.TAG_DATETIME_DIGITIZED, ExifInterface.TAG_OFFSET_TIME, ExifInterface.TAG_OFFSET_TIME_ORIGINAL, ExifInterface.TAG_OFFSET_TIME_DIGITIZED, ExifInterface.TAG_SUBSEC_TIME, ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_F_NUMBER, ExifInterface.TAG_EXPOSURE_PROGRAM, ExifInterface.TAG_SPECTRAL_SENSITIVITY, ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, ExifInterface.TAG_OECF, ExifInterface.TAG_SENSITIVITY_TYPE, ExifInterface.TAG_STANDARD_OUTPUT_SENSITIVITY, ExifInterface.TAG_RECOMMENDED_EXPOSURE_INDEX, ExifInterface.TAG_ISO_SPEED, ExifInterface.TAG_ISO_SPEED_LATITUDE_YYY, ExifInterface.TAG_ISO_SPEED_LATITUDE_ZZZ, ExifInterface.TAG_SHUTTER_SPEED_VALUE, ExifInterface.TAG_APERTURE_VALUE, ExifInterface.TAG_BRIGHTNESS_VALUE, ExifInterface.TAG_EXPOSURE_BIAS_VALUE, ExifInterface.TAG_MAX_APERTURE_VALUE, ExifInterface.TAG_SUBJECT_DISTANCE, ExifInterface.TAG_METERING_MODE, ExifInterface.TAG_LIGHT_SOURCE, ExifInterface.TAG_FLASH, ExifInterface.TAG_SUBJECT_AREA, ExifInterface.TAG_FOCAL_LENGTH, ExifInterface.TAG_FLASH_ENERGY, ExifInterface.TAG_SPATIAL_FREQUENCY_RESPONSE, ExifInterface.TAG_FOCAL_PLANE_X_RESOLUTION, ExifInterface.TAG_FOCAL_PLANE_Y_RESOLUTION, ExifInterface.TAG_FOCAL_PLANE_RESOLUTION_UNIT, ExifInterface.TAG_SUBJECT_LOCATION, ExifInterface.TAG_EXPOSURE_INDEX, ExifInterface.TAG_SENSING_METHOD, ExifInterface.TAG_FILE_SOURCE, ExifInterface.TAG_SCENE_TYPE, ExifInterface.TAG_CFA_PATTERN, ExifInterface.TAG_CUSTOM_RENDERED, ExifInterface.TAG_EXPOSURE_MODE, ExifInterface.TAG_WHITE_BALANCE, ExifInterface.TAG_DIGITAL_ZOOM_RATIO, ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, ExifInterface.TAG_SCENE_CAPTURE_TYPE, ExifInterface.TAG_GAIN_CONTROL, ExifInterface.TAG_CONTRAST, ExifInterface.TAG_SATURATION, ExifInterface.TAG_SHARPNESS, ExifInterface.TAG_DEVICE_SETTING_DESCRIPTION, ExifInterface.TAG_SUBJECT_DISTANCE_RANGE, ExifInterface.TAG_IMAGE_UNIQUE_ID, "CameraOwnerName", ExifInterface.TAG_BODY_SERIAL_NUMBER, ExifInterface.TAG_LENS_SPECIFICATION, ExifInterface.TAG_LENS_MAKE, ExifInterface.TAG_LENS_MODEL, ExifInterface.TAG_LENS_SERIAL_NUMBER, ExifInterface.TAG_GPS_VERSION_ID, ExifInterface.TAG_GPS_LATITUDE_REF, ExifInterface.TAG_GPS_LATITUDE, ExifInterface.TAG_GPS_LONGITUDE_REF, ExifInterface.TAG_GPS_LONGITUDE, ExifInterface.TAG_GPS_ALTITUDE_REF, ExifInterface.TAG_GPS_ALTITUDE, ExifInterface.TAG_GPS_TIMESTAMP, ExifInterface.TAG_GPS_SATELLITES, ExifInterface.TAG_GPS_STATUS, ExifInterface.TAG_GPS_MEASURE_MODE, ExifInterface.TAG_GPS_DOP, ExifInterface.TAG_GPS_SPEED_REF, ExifInterface.TAG_GPS_SPEED, ExifInterface.TAG_GPS_TRACK_REF, ExifInterface.TAG_GPS_TRACK, ExifInterface.TAG_GPS_IMG_DIRECTION_REF, ExifInterface.TAG_GPS_IMG_DIRECTION, ExifInterface.TAG_GPS_MAP_DATUM, ExifInterface.TAG_GPS_DEST_LATITUDE_REF, ExifInterface.TAG_GPS_DEST_LATITUDE, ExifInterface.TAG_GPS_DEST_LONGITUDE_REF, ExifInterface.TAG_GPS_DEST_LONGITUDE, ExifInterface.TAG_GPS_DEST_BEARING_REF, ExifInterface.TAG_GPS_DEST_BEARING, ExifInterface.TAG_GPS_DEST_DISTANCE_REF, ExifInterface.TAG_GPS_DEST_DISTANCE, ExifInterface.TAG_GPS_PROCESSING_METHOD, ExifInterface.TAG_GPS_AREA_INFORMATION, ExifInterface.TAG_GPS_DATESTAMP, ExifInterface.TAG_GPS_DIFFERENTIAL, ExifInterface.TAG_GPS_H_POSITIONING_ERROR, ExifInterface.TAG_INTEROPERABILITY_INDEX, ExifInterface.TAG_THUMBNAIL_IMAGE_LENGTH, ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH, ExifInterface.TAG_THUMBNAIL_ORIENTATION, ExifInterface.TAG_DNG_VERSION, ExifInterface.TAG_DEFAULT_CROP_SIZE, ExifInterface.TAG_ORF_THUMBNAIL_IMAGE, ExifInterface.TAG_ORF_PREVIEW_IMAGE_START, ExifInterface.TAG_ORF_PREVIEW_IMAGE_LENGTH, ExifInterface.TAG_ORF_ASPECT_FRAME, ExifInterface.TAG_RW2_SENSOR_BOTTOM_BORDER, ExifInterface.TAG_RW2_SENSOR_LEFT_BORDER, ExifInterface.TAG_RW2_SENSOR_RIGHT_BORDER, ExifInterface.TAG_RW2_SENSOR_TOP_BORDER, ExifInterface.TAG_RW2_ISO, ExifInterface.TAG_RW2_JPG_FROM_RAW, ExifInterface.TAG_XMP, ExifInterface.TAG_NEW_SUBFILE_TYPE, ExifInterface.TAG_SUBFILE_TYPE});
    }

    public void C() {
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_PROCESSING_METHOD, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_LATITUDE, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_LATITUDE_REF, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_LONGITUDE, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_LONGITUDE_REF, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_ALTITUDE, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_ALTITUDE_REF, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_SPEED, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_SPEED_REF, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_DATESTAMP, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_GPS_TIMESTAMP, (String) null);
    }

    public void D() {
        this.f4478a.setAttribute(ExifInterface.TAG_DATETIME, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_DATETIME_ORIGINAL, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_DATETIME_DIGITIZED, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_SUBSEC_TIME, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, (String) null);
        this.f4478a.setAttribute(ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, (String) null);
        this.f4479b = true;
    }

    public void E(int i10) {
        ExifInterface exifInterface;
        String valueOf;
        int i11;
        if (i10 % 90 != 0) {
            y1.p(f4469d, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", new Object[]{Integer.valueOf(i10)}));
            exifInterface = this.f4478a;
            valueOf = String.valueOf(0);
        } else {
            int i12 = i10 % 360;
            int u10 = u();
            while (i12 < 0) {
                i12 += 90;
                switch (u10) {
                    case 2:
                        u10 = 5;
                        break;
                    case 3:
                    case 8:
                        u10 = 6;
                        break;
                    case 4:
                        u10 = 7;
                        break;
                    case 5:
                        u10 = 4;
                        break;
                    case 6:
                        u10 = 1;
                        break;
                    case 7:
                        u10 = 2;
                        break;
                    default:
                        u10 = 8;
                        break;
                }
            }
            while (i12 > 0) {
                i12 -= 90;
                switch (u10) {
                    case 2:
                        i11 = 7;
                        break;
                    case 3:
                        i11 = 8;
                        break;
                    case 4:
                        i11 = 5;
                        break;
                    case 5:
                        i11 = 2;
                        break;
                    case 6:
                        i11 = 3;
                        break;
                    case 7:
                        i11 = 4;
                        break;
                    case 8:
                        i11 = 1;
                        break;
                    default:
                        i11 = 6;
                        break;
                }
            }
            exifInterface = this.f4478a;
            valueOf = String.valueOf(u10);
        }
        exifInterface.setAttribute(ExifInterface.TAG_ORIENTATION, valueOf);
    }

    public void F() throws IOException {
        if (!this.f4479b) {
            a();
        }
        this.f4478a.saveAttributes();
    }

    public void G(@Nullable String str) {
        this.f4478a.setAttribute(ExifInterface.TAG_IMAGE_DESCRIPTION, str);
    }

    public void H(int i10) {
        this.f4478a.setAttribute(ExifInterface.TAG_ORIENTATION, String.valueOf(i10));
    }

    public void b(@NonNull Location location) {
        this.f4478a.setGpsInfo(location);
    }

    public void c() {
        long currentTimeMillis = System.currentTimeMillis();
        String g10 = g(currentTimeMillis);
        this.f4478a.setAttribute(ExifInterface.TAG_DATETIME_ORIGINAL, g10);
        this.f4478a.setAttribute(ExifInterface.TAG_DATETIME_DIGITIZED, g10);
        try {
            String l10 = Long.toString(currentTimeMillis - e(g10).getTime());
            this.f4478a.setAttribute(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, l10);
            this.f4478a.setAttribute(ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, l10);
        } catch (ParseException unused) {
        }
        this.f4479b = false;
    }

    public void h(@NonNull m mVar) {
        ArrayList<String> arrayList = new ArrayList<>(f4476k);
        arrayList.removeAll(f4477l);
        for (String str : arrayList) {
            String attribute = this.f4478a.getAttribute(str);
            String attribute2 = mVar.f4478a.getAttribute(str);
            if (attribute != null && !attribute.equals(attribute2)) {
                mVar.f4478a.setAttribute(str, attribute);
            }
        }
    }

    public void m() {
        int i10;
        switch (u()) {
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 3;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 5;
                break;
            case 7:
                i10 = 8;
                break;
            case 8:
                i10 = 7;
                break;
            default:
                i10 = 2;
                break;
        }
        this.f4478a.setAttribute(ExifInterface.TAG_ORIENTATION, String.valueOf(i10));
    }

    public void n() {
        int i10;
        switch (u()) {
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
                i10 = 1;
                break;
            case 5:
                i10 = 8;
                break;
            case 6:
                i10 = 7;
                break;
            case 7:
                i10 = 6;
                break;
            case 8:
                i10 = 5;
                break;
            default:
                i10 = 4;
                break;
        }
        this.f4478a.setAttribute(ExifInterface.TAG_ORIENTATION, String.valueOf(i10));
    }

    @Nullable
    public String p() {
        return this.f4478a.getAttribute(ExifInterface.TAG_IMAGE_DESCRIPTION);
    }

    @VisibleForTesting
    @NonNull
    public ExifInterface q() {
        return this.f4478a;
    }

    public int r() {
        return this.f4478a.getAttributeInt(ExifInterface.TAG_IMAGE_LENGTH, 0);
    }

    public long s() {
        long A = A(this.f4478a.getAttribute(ExifInterface.TAG_DATETIME));
        if (A == -1) {
            return -1;
        }
        String attribute = this.f4478a.getAttribute(ExifInterface.TAG_SUBSEC_TIME);
        if (attribute == null) {
            return A;
        }
        try {
            long parseLong = Long.parseLong(attribute);
            while (parseLong > 1000) {
                parseLong /= 10;
            }
            return A + parseLong;
        } catch (NumberFormatException unused) {
            return A;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a1  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.location.Location t() {
        /*
            r16 = this;
            r0 = r16
            androidx.exifinterface.media.ExifInterface r1 = r0.f4478a
            java.lang.String r2 = "GPSProcessingMethod"
            java.lang.String r1 = r1.getAttribute(r2)
            androidx.exifinterface.media.ExifInterface r2 = r0.f4478a
            double[] r2 = r2.getLatLong()
            androidx.exifinterface.media.ExifInterface r3 = r0.f4478a
            r4 = 0
            double r6 = r3.getAltitude(r4)
            androidx.exifinterface.media.ExifInterface r3 = r0.f4478a
            java.lang.String r8 = "GPSSpeed"
            double r8 = r3.getAttributeDouble(r8, r4)
            androidx.exifinterface.media.ExifInterface r3 = r0.f4478a
            java.lang.String r10 = "GPSSpeedRef"
            java.lang.String r3 = r3.getAttribute(r10)
            java.lang.String r10 = "K"
            if (r3 != 0) goto L_0x002d
            r3 = r10
        L_0x002d:
            androidx.exifinterface.media.ExifInterface r11 = r0.f4478a
            java.lang.String r12 = "GPSDateStamp"
            java.lang.String r11 = r11.getAttribute(r12)
            androidx.exifinterface.media.ExifInterface r12 = r0.f4478a
            java.lang.String r13 = "GPSTimeStamp"
            java.lang.String r12 = r12.getAttribute(r13)
            long r11 = r0.B(r11, r12)
            if (r2 != 0) goto L_0x0045
            r1 = 0
            return r1
        L_0x0045:
            if (r1 != 0) goto L_0x0049
            java.lang.String r1 = f4469d
        L_0x0049:
            android.location.Location r13 = new android.location.Location
            r13.<init>(r1)
            r1 = 0
            r14 = r2[r1]
            r13.setLatitude(r14)
            r14 = 1
            r1 = r2[r14]
            r13.setLongitude(r1)
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x0061
            r13.setAltitude(r6)
        L_0x0061:
            int r1 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x00ad
            int r1 = r3.hashCode()
            r2 = 75
            if (r1 == r2) goto L_0x008a
            r2 = 77
            if (r1 == r2) goto L_0x0080
            r2 = 78
            if (r1 == r2) goto L_0x0076
            goto L_0x0092
        L_0x0076:
            java.lang.String r1 = "N"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0092
            r1 = r14
            goto L_0x0093
        L_0x0080:
            java.lang.String r1 = "M"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0092
            r1 = 0
            goto L_0x0093
        L_0x008a:
            boolean r1 = r3.equals(r10)
            if (r1 == 0) goto L_0x0092
            r1 = 2
            goto L_0x0093
        L_0x0092:
            r1 = -1
        L_0x0093:
            if (r1 == 0) goto L_0x00a1
            if (r1 == r14) goto L_0x009c
            androidx.camera.core.impl.utils.m$d$a r1 = androidx.camera.core.impl.utils.m.d.a(r8)
            goto L_0x00a5
        L_0x009c:
            androidx.camera.core.impl.utils.m$d$a r1 = androidx.camera.core.impl.utils.m.d.b(r8)
            goto L_0x00a5
        L_0x00a1:
            androidx.camera.core.impl.utils.m$d$a r1 = androidx.camera.core.impl.utils.m.d.c(r8)
        L_0x00a5:
            double r1 = r1.a()
            float r1 = (float) r1
            r13.setSpeed(r1)
        L_0x00ad:
            r1 = -1
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x00b6
            r13.setTime(r11)
        L_0x00b6:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.m.t():android.location.Location");
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", new Object[]{Integer.valueOf(x()), Integer.valueOf(r()), Integer.valueOf(v()), Boolean.valueOf(z()), Boolean.valueOf(y()), t(), Long.valueOf(w()), p()});
    }

    public int u() {
        return this.f4478a.getAttributeInt(ExifInterface.TAG_ORIENTATION, 0);
    }

    public int v() {
        switch (u()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public long w() {
        long A = A(this.f4478a.getAttribute(ExifInterface.TAG_DATETIME_ORIGINAL));
        if (A == -1) {
            return -1;
        }
        String attribute = this.f4478a.getAttribute(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL);
        if (attribute == null) {
            return A;
        }
        try {
            long parseLong = Long.parseLong(attribute);
            while (parseLong > 1000) {
                parseLong /= 10;
            }
            return A + parseLong;
        } catch (NumberFormatException unused) {
            return A;
        }
    }

    public int x() {
        return this.f4478a.getAttributeInt(ExifInterface.TAG_IMAGE_WIDTH, 0);
    }

    public boolean y() {
        return u() == 2;
    }

    public boolean z() {
        int u10 = u();
        return u10 == 4 || u10 == 5 || u10 == 7;
    }
}
