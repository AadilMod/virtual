package com.aadil.virtual.data.model;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.aadil.virtual.helper.NativeBridge;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import p000.AbstractC0077bo;
import p000.AbstractC0380gb;
import p000.AbstractC0617ms;
import p000.AbstractC0654ns;
import p000.C0488ja;
import p000.al2;
import p000.hl0;
import p000.li2;
import p000.mb1;
import p000.q40;
import p000.ui1;
import p000.wv1;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceInfo {
    private static final int NATIVE_INDEX = 2;
    private static volatile String cached;
    private int apiLevel;
    private String buildName;
    private String fingerprint;
    private long lastLogin;
    private String model;
    private String release;
    private String uniqueDeviceId;
    public static final Companion Companion = new Companion(null);
    private static final Map<Integer, String> API_NAMES = ui1.m7722S(new wv1(21, "5.0"), new wv1(22, "5.1"), new wv1(23, "6"), new wv1(24, "7.0"), new wv1(25, "7.1"), new wv1(26, "8.0"), new wv1(27, "8.1"), new wv1(28, "9"), new wv1(29, "10"), new wv1(30, "11"), new wv1(31, "12"), new wv1(32, "12L"), new wv1(33, "13"), new wv1(34, "14"), new wv1(35, "15"), new wv1(36, "16"), new wv1(37, "17"));

    public /* synthetic */ DeviceInfo(String str, String str2, int i, String str3, String str4, String str5, long j, int i2, q40 q40Var) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? 0L : j);
    }

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, String str, String str2, int i, String str3, String str4, String str5, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deviceInfo.model;
        }
        if ((i2 & 2) != 0) {
            str2 = deviceInfo.buildName;
        }
        if ((i2 & 4) != 0) {
            i = deviceInfo.apiLevel;
        }
        if ((i2 & 8) != 0) {
            str3 = deviceInfo.release;
        }
        if ((i2 & 16) != 0) {
            str4 = deviceInfo.fingerprint;
        }
        if ((i2 & 32) != 0) {
            str5 = deviceInfo.uniqueDeviceId;
        }
        if ((i2 & 64) != 0) {
            j = deviceInfo.lastLogin;
        }
        long j2 = j;
        String str6 = str4;
        String str7 = str5;
        return deviceInfo.copy(str, str2, i, str3, str6, str7, j2);
    }

    public final String androidText() {
        String str = this.release;
        if (al2.m260O(str) && (str = API_NAMES.get(Integer.valueOf(this.apiLevel))) == null) {
            str = "";
        }
        boolean zM260O = al2.m260O(str);
        int i = this.apiLevel;
        if (zM260O) {
            return i > 0 ? hl0.m3740e(i, "Android API ") : "Android version unknown";
        }
        return "Android " + str + " (" + i + ")";
    }

    public final String component1() {
        return this.model;
    }

    public final String component2() {
        return this.buildName;
    }

    public final int component3() {
        return this.apiLevel;
    }

    public final String component4() {
        return this.release;
    }

    public final String component5() {
        return this.fingerprint;
    }

    public final String component6() {
        return this.uniqueDeviceId;
    }

    public final long component7() {
        return this.lastLogin;
    }

    public final DeviceInfo copy(String str, String str2, int i, String str3, String str4, String str5, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new DeviceInfo(str, str2, i, str3, str4, str5, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        return mb1.m5298b(this.model, deviceInfo.model) && mb1.m5298b(this.buildName, deviceInfo.buildName) && this.apiLevel == deviceInfo.apiLevel && mb1.m5298b(this.release, deviceInfo.release) && mb1.m5298b(this.fingerprint, deviceInfo.fingerprint) && mb1.m5298b(this.uniqueDeviceId, deviceInfo.uniqueDeviceId) && this.lastLogin == deviceInfo.lastLogin;
    }

    public final int getApiLevel() {
        return this.apiLevel;
    }

    public final String getBuildName() {
        return this.buildName;
    }

    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final long getLastLogin() {
        return this.lastLogin;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getRelease() {
        return this.release;
    }

    public final String getUniqueDeviceId() {
        return this.uniqueDeviceId;
    }

    public int hashCode() {
        return Long.hashCode(this.lastLogin) + li2.m5063d(li2.m5063d(li2.m5063d((Integer.hashCode(this.apiLevel) + li2.m5063d(this.model.hashCode() * 31, 31, this.buildName)) * 31, 31, this.release), 31, this.fingerprint), 31, this.uniqueDeviceId);
    }

    public final void setApiLevel(int i) {
        this.apiLevel = i;
    }

    public final void setBuildName(String str) {
        str.getClass();
        this.buildName = str;
    }

    public final void setFingerprint(String str) {
        str.getClass();
        this.fingerprint = str;
    }

    public final void setLastLogin(long j) {
        this.lastLogin = j;
    }

    public final void setModel(String str) {
        str.getClass();
        this.model = str;
    }

    public final void setRelease(String str) {
        str.getClass();
        this.release = str;
    }

    public final void setUniqueDeviceId(String str) {
        str.getClass();
        this.uniqueDeviceId = str;
    }

    public String toString() {
        String str = this.model;
        String str2 = this.buildName;
        int i = this.apiLevel;
        String str3 = this.release;
        String str4 = this.fingerprint;
        String str5 = this.uniqueDeviceId;
        long j = this.lastLogin;
        StringBuilder sbM5074o = li2.m5074o("DeviceInfo(model=", str, ", buildName=", str2, ", apiLevel=");
        sbM5074o.append(i);
        sbM5074o.append(", release=");
        sbM5074o.append(str3);
        sbM5074o.append(", fingerprint=");
        sbM5074o.append(str4);
        sbM5074o.append(", uniqueDeviceId=");
        sbM5074o.append(str5);
        sbM5074o.append(", lastLogin=");
        return hl0.m3744i(sbM5074o, j, ")");
    }

    public static final class Companion {
        public /* synthetic */ Companion(q40 q40Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence uniqueId$lambda$1(byte b) {
            return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        }

        public final String androidId(Context context) {
            context.getClass();
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            return string == null ? "unknown" : string;
        }

        public final DeviceInfo current(Context context) {
            context.getClass();
            String string = al2.m275d0(Build.MANUFACTURER + " " + Build.MODEL).toString();
            String str = Build.DISPLAY;
            str.getClass();
            int i = Build.VERSION.SDK_INT;
            String str2 = Build.VERSION.RELEASE;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = Build.FINGERPRINT;
            str3.getClass();
            return new DeviceInfo(string, str, i, str2, str3, uniqueId(context), 0L, 64, null);
        }

        public final String uniqueId(Context context) throws NoSuchAlgorithmException {
            context.getClass();
            String str = DeviceInfo.cached;
            if (str != null) {
                return str;
            }
            context.getApplicationContext().getSharedPreferences("device_id", 0).edit().clear().apply();
            String strM5431Q = AbstractC0617ms.m5431Q(AbstractC0654ns.m5682E(androidId(context), Build.MANUFACTURER, Build.BRAND, Build.MODEL, Build.DEVICE, Build.BOARD, Build.HARDWARE), "|", null, null, null, 62);
            String kotlinData$default = NativeBridge.getKotlinData$default(NativeBridge.INSTANCE, 2, strM5431Q, null, null, null, 24, null);
            if (kotlinData$default == null) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bytes = strM5431Q.getBytes(AbstractC0077bo.f1357a);
                bytes.getClass();
                byte[] bArrDigest = messageDigest.digest(bytes);
                bArrDigest.getClass();
                return al2.m273b0(32, AbstractC0380gb.m3318b0(bArrDigest, "", new C0488ja(16), 30));
            }
            ArrayList arrayList = new ArrayList(kotlinData$default.length());
            for (int i = 0; i < kotlinData$default.length(); i++) {
                char cCharAt = kotlinData$default.charAt(i);
                if ((!Character.isLetterOrDigit(cCharAt) || cCharAt >= 128) && cCharAt != '-' && cCharAt != '_') {
                    cCharAt = '_';
                }
                arrayList.add(Character.valueOf(cCharAt));
            }
            String strM5431Q2 = AbstractC0617ms.m5431Q(arrayList, "", null, null, null, 62);
            DeviceInfo.cached = strM5431Q2;
            return strM5431Q2;
        }

        private Companion() {
        }
    }

    public DeviceInfo(String str, String str2, int i, String str3, String str4, String str5, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.model = str;
        this.buildName = str2;
        this.apiLevel = i;
        this.release = str3;
        this.fingerprint = str4;
        this.uniqueDeviceId = str5;
        this.lastLogin = j;
    }

    public DeviceInfo() {
        this(null, null, 0, null, null, null, 0L, 127, null);
    }
}
