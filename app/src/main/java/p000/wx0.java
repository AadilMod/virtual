package p000;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.RoundedCorner;
import com.aadil.gamespace.GameSpaceCore;
import com.aadil.gamespace.core.env.BEnvironment;
import com.aadil.gamespace.entity.pm.InstallResult;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public abstract class wx0 implements rf0 {

    /* JADX INFO: renamed from: a */
    public static final C0097c8 f14140a = new C0097c8("Auth.GOOGLE_SIGN_IN_API", new g71(8), new vg3(8));

    /* JADX INFO: renamed from: b */
    public static final ck0 f14141b = new ck0(1);

    /* JADX INFO: renamed from: c */
    public static final s91 f14142c = new s91(2);

    /* JADX INFO: renamed from: d */
    public static final rj0 f14143d;

    /* JADX INFO: renamed from: e */
    public static final rj0 f14144e;

    /* JADX INFO: renamed from: f */
    public static final rj0[] f14145f;

    static {
        rj0 rj0Var = new rj0("GET_CREDENTIAL", 1L);
        f14143d = rj0Var;
        rj0 rj0Var2 = new rj0("CREDENTIAL_REGISTRY", 1L);
        rj0 rj0Var3 = new rj0("CLEAR_REGISTRY", 2L);
        rj0 rj0Var4 = new rj0("CLEAR_CREATION_OPTIONS", 1L);
        rj0 rj0Var5 = new rj0("CLEAR_CREDENTIAL_STATE", 1L);
        f14144e = rj0Var5;
        f14145f = new rj0[]{rj0Var, rj0Var2, rj0Var3, rj0Var4, rj0Var5, new rj0("CREATE_CREDENTIAL", 3L), new rj0("REGISTER_CREATION_OPTIONS", 1L), new rj0("REGISTER_EXPORT", 1L), new rj0("IMPORT_CREDENTIALS", 1L), new rj0("SIGNAL_CREDENTIAL_STATE", 1L), new rj0("CLEAR_EXPORT", 1L), new rj0("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new rj0("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new rj0("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }

    /* JADX INFO: renamed from: C */
    public static sa2 m8367C(Display display, int i) {
        RoundedCorner roundedCorner;
        int i2;
        if (Build.VERSION.SDK_INT < 31 || (roundedCorner = display.getRoundedCorner(i)) == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i2 = 1;
            if (position != 1) {
                i2 = 2;
                if (position != 2) {
                    i2 = 3;
                    if (position != 3) {
                        pt1.m6581o(hl0.m3740e(position, "Invalid position: "));
                        return null;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        return new sa2(i2, roundedCorner.getRadius(), roundedCorner.getCenter());
    }

    /* JADX INFO: renamed from: D */
    public static String m8368D(File file, String str, int i) {
        String strM3740e;
        file.getClass();
        str.getClass();
        if (!file.exists()) {
            return li2.m5067h("missing file ", file.getPath());
        }
        if (e20.m2564t(i)) {
            InstallResult installResultInstallPackageAsUser = e20.m2566v().installPackageAsUser(file, i);
            if (installResultInstallPackageAsUser.success) {
                strM3740e = null;
            } else {
                strM3740e = installResultInstallPackageAsUser.msg;
                if (strM3740e == null) {
                    strM3740e = "unknown error";
                }
            }
        } else {
            strM3740e = hl0.m3740e(i, "Could not create slot ");
        }
        if (strM3740e != null) {
            return "Install failed: ".concat(strM3740e);
        }
        try {
            List listM6243i = AbstractC0694on.m6243i(file);
            File appLibDir = BEnvironment.getAppLibDir(str);
            appLibDir.getClass();
            m8402z(listM6243i, appLibDir);
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public static int m8369E(int i) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i <= 0) {
            pt1.m6581o(li2.m5066g("x (", i, ") must be > 0"));
            return 0;
        }
        switch (q61.f10732a[roundingMode.ordinal()]) {
            case 1:
                if (!((i > 0) & (((i + (-1)) & i) == 0))) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0195  */
    /* JADX WARN: Code duplicated, block: B:110:0x019e  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:134:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00db A[PHI: r6
      0x00db: PHI (r6v22 java.lang.String) = (r6v21 java.lang.String), (r6v34 java.lang.String) binds: [B:46:0x00c3, B:50:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0101  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0121  */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:80:0x012e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0130  */
    /* JADX WARN: Code duplicated, block: B:84:0x0139  */
    /* JADX WARN: Code duplicated, block: B:85:0x013c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0146  */
    /* JADX WARN: Code duplicated, block: B:89:0x0149  */
    /* JADX WARN: Code duplicated, block: B:96:0x0164  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F */
    public static void m8370F(Intent intent) {
        int iIntValue;
        int i;
        String string;
        wm1 wm1Var;
        String string2;
        Object[] objArr;
        String string3;
        String str;
        String string4;
        String str2;
        String string5;
        String str3;
        String string6;
        String str4;
        String string7;
        String str5;
        long j;
        long j2;
        hm0 hm0VarM3758e;
        vn0 vn0Var;
        String str6;
        String str7;
        String[] strArrSplit;
        String str8;
        if (m8372K(intent)) {
            m8371G("_nr", intent.getExtras());
        }
        int i2 = 0;
        if ((intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) ? false : m8397u()) {
            at2 at2Var = (at2) FirebaseMessaging.f2457n.get();
            if (at2Var == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            ym1 ym1Var = null;
            str = null;
            String str9 = null;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                } else {
                    if (obj instanceof String) {
                        try {
                            iIntValue = Integer.parseInt((String) obj);
                        } catch (NumberFormatException unused) {
                            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                            i = 0;
                        }
                    }
                    i = 0;
                    string = extras.getString("google.to");
                    if (TextUtils.isEmpty(string)) {
                        try {
                            hm0 hm0VarM3758e2 = hm0.m3758e();
                            try {
                                Object obj2 = ln0.f7350m;
                                string = (String) Tasks.await(((ln0) hm0VarM3758e2.m3764c(mn0.class)).m5106c());
                            } catch (InterruptedException e) {
                                e = e;
                                qm0.m6797h(e);
                                return;
                            }
                        } catch (InterruptedException | ExecutionException e2) {
                            e = e2;
                        }
                    }
                    String str10 = string;
                    hm0 hm0VarM3758e3 = hm0.m3758e();
                    hm0VarM3758e3.m3763b();
                    String packageName = hm0VarM3758e3.f5066a.getPackageName();
                    if (my0.m5479G(extras)) {
                        wm1Var = wm1.DISPLAY_NOTIFICATION;
                    } else {
                        wm1Var = wm1.DATA_MESSAGE;
                    }
                    wm1 wm1Var2 = wm1Var;
                    string2 = extras.getString("google.delivered_priority");
                    if (string2 != null) {
                        if ("high".equals(string2)) {
                            objArr = 1;
                        } else if ("normal".equals(string2)) {
                            objArr = 2;
                        } else {
                            objArr = 0;
                        }
                    } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                        objArr = 2;
                    } else {
                        string2 = extras.getString("google.priority");
                        if ("high".equals(string2)) {
                            objArr = 1;
                        } else if ("normal".equals(string2)) {
                            objArr = 2;
                        } else {
                            objArr = 0;
                        }
                    }
                    if (objArr == 2) {
                        i2 = 5;
                    } else if (objArr == 1) {
                        i2 = 10;
                    }
                    int i3 = i2;
                    string3 = extras.getString("google.message_id");
                    if (string3 == null) {
                        string3 = extras.getString("message_id");
                    }
                    if (string3 != null) {
                        str = string3;
                    } else {
                        str = "";
                    }
                    string4 = extras.getString("from");
                    if (string4 != null && string4.startsWith("/topics/")) {
                        str9 = string4;
                    }
                    if (str9 != null) {
                        str2 = str9;
                    } else {
                        str2 = "";
                    }
                    string5 = extras.getString("collapse_key");
                    if (string5 != null) {
                        str3 = string5;
                    } else {
                        str3 = "";
                    }
                    string6 = extras.getString("google.c.a.m_l");
                    if (string6 != null) {
                        str4 = string6;
                    } else {
                        str4 = "";
                    }
                    string7 = extras.getString("google.c.a.c_l");
                    if (string7 != null) {
                        str5 = string7;
                    } else {
                        str5 = "";
                    }
                    if (extras.containsKey("google.c.sender.id")) {
                        try {
                            j = Long.parseLong(extras.getString("google.c.sender.id"));
                        } catch (NumberFormatException e3) {
                            Log.w("FirebaseMessaging", "error parsing project number", e3);
                            hm0VarM3758e = hm0.m3758e();
                            vn0Var = hm0VarM3758e.f5068c;
                            hm0VarM3758e.m3763b();
                            str6 = vn0Var.f13462e;
                            if (str6 != null) {
                                try {
                                    j = Long.parseLong(str6);
                                } catch (NumberFormatException e4) {
                                    Log.w("FirebaseMessaging", "error parsing sender ID", e4);
                                    hm0VarM3758e.m3763b();
                                    str7 = vn0Var.f13459b;
                                    if (str7.startsWith("1:")) {
                                        strArrSplit = str7.split(":");
                                        if (strArrSplit.length < 2) {
                                            j = 0;
                                        } else {
                                            str8 = strArrSplit[1];
                                            if (str8.isEmpty()) {
                                                j = 0;
                                            } else {
                                                try {
                                                    j = Long.parseLong(str8);
                                                } catch (NumberFormatException e5) {
                                                    Log.w("FirebaseMessaging", "error parsing app ID", e5);
                                                    j = 0;
                                                }
                                            }
                                        }
                                    } else {
                                        try {
                                            j = Long.parseLong(str7);
                                        } catch (NumberFormatException e6) {
                                            Log.w("FirebaseMessaging", "error parsing app ID", e6);
                                            j = 0;
                                        }
                                    }
                                }
                            } else {
                                hm0VarM3758e.m3763b();
                                str7 = vn0Var.f13459b;
                                if (str7.startsWith("1:")) {
                                    j = Long.parseLong(str7);
                                } else {
                                    strArrSplit = str7.split(":");
                                    if (strArrSplit.length < 2) {
                                        j = 0;
                                    } else {
                                        str8 = strArrSplit[1];
                                        if (str8.isEmpty()) {
                                            j = 0;
                                        } else {
                                            j = Long.parseLong(str8);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        hm0VarM3758e = hm0.m3758e();
                        vn0Var = hm0VarM3758e.f5068c;
                        hm0VarM3758e.m3763b();
                        str6 = vn0Var.f13462e;
                        if (str6 != null) {
                            j = Long.parseLong(str6);
                        } else {
                            hm0VarM3758e.m3763b();
                            str7 = vn0Var.f13459b;
                            if (str7.startsWith("1:")) {
                                j = Long.parseLong(str7);
                            } else {
                                strArrSplit = str7.split(":");
                                if (strArrSplit.length < 2) {
                                    j = 0;
                                } else {
                                    str8 = strArrSplit[1];
                                    if (str8.isEmpty()) {
                                        j = 0;
                                    } else {
                                        j = Long.parseLong(str8);
                                    }
                                }
                            }
                        }
                    }
                    if (j > 0) {
                        j2 = j;
                    } else {
                        j2 = 0;
                    }
                    ym1Var = new ym1(j2, str, str10, wm1Var2, packageName, str3, i3, i, str2, str4, str5);
                }
                i = iIntValue;
                string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                    hm0 hm0VarM3758e4 = hm0.m3758e();
                    Object obj3 = ln0.f7350m;
                    string = (String) Tasks.await(((ln0) hm0VarM3758e4.m3764c(mn0.class)).m5106c());
                }
                String str11 = string;
                hm0 hm0VarM3758e5 = hm0.m3758e();
                hm0VarM3758e5.m3763b();
                String packageName2 = hm0VarM3758e5.f5066a.getPackageName();
                if (my0.m5479G(extras)) {
                    wm1Var = wm1.DISPLAY_NOTIFICATION;
                } else {
                    wm1Var = wm1.DATA_MESSAGE;
                }
                wm1 wm1Var3 = wm1Var;
                string2 = extras.getString("google.delivered_priority");
                if (string2 != null) {
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                    objArr = 2;
                } else {
                    string2 = extras.getString("google.priority");
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                }
                if (objArr == 2) {
                    i2 = 5;
                } else if (objArr == 1) {
                    i2 = 10;
                }
                int i4 = i2;
                string3 = extras.getString("google.message_id");
                if (string3 == null) {
                    string3 = extras.getString("message_id");
                }
                if (string3 != null) {
                    str = string3;
                } else {
                    str = "";
                }
                string4 = extras.getString("from");
                if (string4 != null) {
                    str9 = string4;
                }
                if (str9 != null) {
                    str2 = str9;
                } else {
                    str2 = "";
                }
                string5 = extras.getString("collapse_key");
                if (string5 != null) {
                    str3 = string5;
                } else {
                    str3 = "";
                }
                string6 = extras.getString("google.c.a.m_l");
                if (string6 != null) {
                    str4 = string6;
                } else {
                    str4 = "";
                }
                string7 = extras.getString("google.c.a.c_l");
                if (string7 != null) {
                    str5 = string7;
                } else {
                    str5 = "";
                }
                if (extras.containsKey("google.c.sender.id")) {
                    j = Long.parseLong(extras.getString("google.c.sender.id"));
                } else {
                    hm0VarM3758e = hm0.m3758e();
                    vn0Var = hm0VarM3758e.f5068c;
                    hm0VarM3758e.m3763b();
                    str6 = vn0Var.f13462e;
                    if (str6 != null) {
                        j = Long.parseLong(str6);
                    } else {
                        hm0VarM3758e.m3763b();
                        str7 = vn0Var.f13459b;
                        if (str7.startsWith("1:")) {
                            j = Long.parseLong(str7);
                        } else {
                            strArrSplit = str7.split(":");
                            if (strArrSplit.length < 2) {
                                j = 0;
                            } else {
                                str8 = strArrSplit[1];
                                if (str8.isEmpty()) {
                                    j = 0;
                                } else {
                                    j = Long.parseLong(str8);
                                }
                            }
                        }
                    }
                }
                if (j > 0) {
                    j2 = j;
                } else {
                    j2 = 0;
                }
                ym1Var = new ym1(j2, str, str11, wm1Var3, packageName2, str3, i4, i, str2, str4, str5);
            }
            if (ym1Var == null) {
                return;
            }
            try {
                ((bt2) at2Var).m1197a("FCM_CLIENT_EVENT_LOGGING", new uf0("proto"), new p41(27)).m7147f(new C0982wd(new zm1(ym1Var), new C0983we(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
            } catch (RuntimeException e7) {
                Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e7);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m8371G(String str, Bundle bundle) {
        try {
            hm0.m3758e();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e2) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e2);
                }
            }
            String str2 = my0.m5479G(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                bundle2.toString();
            }
            j12 j12Var = (j12) hm0.m3758e().m3764c(j12.class);
            if (j12Var != null) {
                j12Var.m4330a();
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    /* JADX INFO: renamed from: K */
    public static boolean m8372K(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    /* JADX INFO: renamed from: L */
    public static String m8373L(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(m8375N(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(m8375N(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: M */
    public static void m8374M(sy2 sy2Var, sy2 sy2Var2, pn3 pn3Var, byte[] bArr) throws IOException {
        h93 h93VarM7380H = sy2Var.m7380H();
        byte[] bArrMo2780b = pn3Var.mo2780b(h93VarM7380H.m1023e(), bArr);
        int length = bArrMo2780b.length;
        is3 is3VarM4578u = js3.m4578u();
        gd3 gd3VarM3685y = hd3.m3685y(bArrMo2780b, 0, length);
        is3VarM4578u.m5854c();
        js3.m4580x((js3) is3VarM4578u.f8956b, gd3VarM3685y);
        l93 l93VarM1394a = ch3.m1394a(h93VarM7380H);
        is3VarM4578u.m5854c();
        js3.m4581y((js3) is3VarM4578u.f8956b, l93VarM1394a);
        if (((SharedPreferences.Editor) sy2Var2.f12164b).putString((String) sy2Var2.f12165c, f40.m2913T(((js3) is3VarM4578u.m5853b()).m1023e())).commit()) {
            return;
        }
        qm0.m6795e("Failed to write to SharedPreferences");
    }

    /* JADX INFO: renamed from: N */
    public static String m8375N(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
            sb.append(name);
            sb.append("@");
            sb.append(hexString);
            String string = sb.toString();
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(string), (Throwable) e);
            String name2 = e.getClass().getName();
            StringBuilder sb2 = new StringBuilder(string.length() + 8 + name2.length() + 1);
            sb2.append("<");
            sb2.append(string);
            sb2.append(" threw ");
            sb2.append(name2);
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m8376O(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i * 8)));
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m8377P(sy2 sy2Var, wz1 wz1Var) throws GeneralSecurityException, IOException {
        String str;
        h93 h93VarM7380H = sy2Var.m7380H();
        for (g93 g93Var : h93VarM7380H.m3655z()) {
            if (g93Var.m3300v().m7948A() == 2 || g93Var.m3300v().m7948A() == 3 || g93Var.m3300v().m7948A() == 4) {
                int iM7948A = g93Var.m3300v().m7948A();
                if (iM7948A == 2) {
                    str = "UNKNOWN_KEYMATERIAL";
                } else if (iM7948A == 3) {
                    str = "SYMMETRIC";
                } else if (iM7948A == 4) {
                    str = "ASYMMETRIC_PRIVATE";
                } else if (iM7948A != 5) {
                    str = iM7948A != 6 ? "UNRECOGNIZED" : "REMOTE";
                } else {
                    str = "ASYMMETRIC_PUBLIC";
                }
                throw new GeneralSecurityException(hl0.m3743h("keyset contains key material of type ", str, " for type url ", g93Var.m3300v().m7950x()));
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) wz1Var.f14159b;
        try {
            int iMo1021c = h93VarM7380H.mo1021c(null);
            if (iMo1021c > 4096) {
                iMo1021c = 4096;
            }
            ld3 ld3Var = new ld3(byteArrayOutputStream, iMo1021c);
            h93VarM7380H.mo1019a(ld3Var);
            if (ld3Var.f7198d > 0) {
                ld3Var.m5023j0();
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    /* JADX INFO: renamed from: Q */
    public static sy2 m8378Q(z42 z42Var, pn3 pn3Var, byte[] bArr) throws GeneralSecurityException, IOException {
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) z42Var.f15249a;
        try {
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            md3 md3Var2 = md3.f7734a;
            js3 js3VarM4579v = js3.m4579v(byteArrayInputStream, md3Var2);
            byteArrayInputStream.close();
            if (js3VarM4579v.m4582w().mo2674q() == 0) {
                xv2.m8669l("empty keyset");
                return null;
            }
            try {
                h93 h93VarM3652y = h93.m3652y(pn3Var.mo2779a(js3VarM4579v.m4582w().m3687B(), bArr), md3Var2);
                if (h93VarM3652y == null || h93VarM3652y.m3653u() <= 0) {
                    throw new GeneralSecurityException("empty keyset");
                }
                return sy2.m7371E(h93VarM3652y);
            } catch (vd3 unused) {
                xv2.m8669l("invalid keyset, corrupted key material");
                return null;
            }
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m8379a(sq2 sq2Var, d30 d30Var, Throwable th, AbstractC0704ox abstractC0704ox) {
        vo0 vo0Var;
        if (abstractC0704ox instanceof vo0) {
            vo0Var = (vo0) abstractC0704ox;
            int i = vo0Var.f13482c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vo0Var.f13482c = i - Integer.MIN_VALUE;
            } else {
                vo0Var = new vo0(abstractC0704ox);
            }
        } else {
            vo0Var = new vo0(abstractC0704ox);
        }
        Object obj = vo0Var.f13481b;
        int i2 = vo0Var.f13482c;
        try {
            if (i2 == 0) {
                iw2.m4236H(obj);
                vo0Var.f13480a = th;
                vo0Var.f13482c = 1;
                Object objMo2179a = d30Var.mo2179a(sq2Var, th, vo0Var);
                Object obj2 = EnumC0475iy.f5865a;
                if (objMo2179a == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = vo0Var.f13480a;
                iw2.m4236H(obj);
            }
            return fu2.f4218a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                r43.m6894b(th2, th);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m8380b(int i, int i2, String str) {
        if (i < 0) {
            return lt2.m5146B("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return lt2.m5146B("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        pt1.m6581o(hl0.m3740e(i2, "negative size: "));
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static void m8381e(int i, String str, boolean z) {
        if (z) {
            return;
        }
        pt1.m6581o(lt2.m5146B(str, Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: f */
    public static void m8382f(Object obj, String str, boolean z) {
        if (z) {
            return;
        }
        pt1.m6581o(lt2.m5146B(str, obj));
    }

    /* JADX INFO: renamed from: g */
    public static void m8383g(String str, boolean z) {
        if (z) {
            return;
        }
        pt1.m6581o(str);
    }

    /* JADX INFO: renamed from: h */
    public static void m8384h(boolean z) {
        if (z) {
            return;
        }
        pt1.m6578l();
    }

    /* JADX INFO: renamed from: i */
    public static void m8385i(boolean z, String str, long j) {
        if (z) {
            return;
        }
        pt1.m6581o(lt2.m5146B(str, Long.valueOf(j)));
    }

    /* JADX INFO: renamed from: j */
    public static void m8386j(boolean z, String str, Object obj, Serializable serializable) {
        if (z) {
            return;
        }
        pt1.m6581o(lt2.m5146B(str, obj, serializable));
    }

    /* JADX INFO: renamed from: k */
    public static void m8387k(int i, int i2) {
        String strM5146B;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strM5146B = lt2.m5146B("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    pt1.m6581o(hl0.m3740e(i2, "negative size: "));
                    return;
                }
                strM5146B = lt2.m5146B("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strM5146B);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m8388l(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0933v1.m7865l(str);
    }

    /* JADX INFO: renamed from: m */
    public static void m8389m(int i, int i2) {
        if (i < 0 || i > i2) {
            p41.m6406e(m8380b(i, i2, "index"));
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m8390n(int i, int i2, int i3) {
        String strM8380b;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM8380b = m8380b(i, i3, "start index");
            } else {
                strM8380b = (i2 < 0 || i2 > i3) ? m8380b(i2, i3, "end index") : lt2.m5146B("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM8380b);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m8391o(int i, String str, boolean z) {
        if (z) {
            return;
        }
        C0933v1.m7860g(lt2.m5146B(str, Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: p */
    public static void m8392p(Object obj, String str, boolean z) {
        if (z) {
            return;
        }
        C0933v1.m7860g(lt2.m5146B(str, obj));
    }

    /* JADX INFO: renamed from: q */
    public static void m8393q(String str, boolean z) {
        if (z) {
            return;
        }
        C0933v1.m7860g(str);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0075  */
    /* JADX INFO: renamed from: r */
    public static void m8394r(String str, List list) throws IOException {
        str.getClass();
        File appLibDir = BEnvironment.getAppLibDir(str);
        appLibDir.getClass();
        File file = new File(appLibDir.getParentFile(), "splits");
        file.mkdirs();
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new File((String) it.next()).getName());
        }
        Set setM5445e0 = AbstractC0617ms.m5445e0(arrayList);
        File[] fileArrListFiles = file.listFiles();
        int i = 0;
        if (fileArrListFiles != null) {
            ArrayList arrayList2 = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    arrayList2.add(file2);
                } else {
                    String name = file2.getName();
                    name.getClass();
                    if (!il2.m4148B(name, ".apk", false) || !setM5445e0.contains(file2.getName())) {
                        arrayList2.add(file2);
                    }
                }
            }
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                File file3 = (File) obj;
                file3.getClass();
                yl0.m8883X(file3);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC0699os.m6302H(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new File((String) it2.next()));
        }
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            File file4 = (File) obj2;
            File file5 = new File(file, file4.getName());
            if (!file5.exists() || file5.length() != file4.length()) {
                file5.delete();
                if (!file4.exists()) {
                    throw new yk0(file4, null, "The source file doesn't exist.");
                }
                if (file5.exists() && !file5.delete()) {
                    throw new yk0(file4, file5, "Tried to overwrite the destination, but failed to delete it.");
                }
                if (!file4.isDirectory()) {
                    File parentFile = file5.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileInputStream fileInputStream = new FileInputStream(file4);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file5);
                        try {
                            cy0.m2080i(fileInputStream, fileOutputStream);
                            fileOutputStream.close();
                            fileInputStream.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                ho3.m3799c(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            ho3.m3799c(fileInputStream, th3);
                            throw th4;
                        }
                    }
                } else if (!file5.mkdirs()) {
                    throw new C0323es(file4, file5, "Failed to create target directory.");
                }
                file5.setReadOnly();
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static jc2 m8395s(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            jc2 jc2Var = new jc2();
            new LinkedHashMap();
            jc2Var.f6130a = new ry0(if0.f5496a);
            return jc2Var;
        }
        ClassLoader classLoader = jc2.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        gi1 gi1Var = new gi1(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            gi1Var.put(str, bundle.get(str));
        }
        gi1Var.m3395c();
        gi1Var.f4540s = true;
        if (gi1Var.f4536o <= 0) {
            gi1Var = gi1.f4527t;
            gi1Var.getClass();
        }
        jc2 jc2Var2 = new jc2();
        new LinkedHashMap();
        jc2Var2.f6130a = new ry0(gi1Var);
        return jc2Var2;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m8396t(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = m8396t(file2) && z;
        }
        return z;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m8397u() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            hm0.m3758e();
            hm0 hm0VarM3758e = hm0.m3758e();
            hm0VarM3758e.m3763b();
            Context context = hm0VarM3758e.f5066a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
            }
            return false;
        } catch (PackageManager.NameNotFoundException | IllegalStateException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (r0 > 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r4 > 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (r4 < 0) goto L19;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m8398v(int i, int i2) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 != 0) {
            int i5 = ((i ^ i2) >> 31) | 1;
            switch (q61.f10732a[roundingMode.ordinal()]) {
                case 1:
                    if (i4 != 0) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                case 2:
                    return i3;
                case 3:
                    break;
                case 4:
                    return i3 + i5;
                case 5:
                    break;
                case 6:
                case 7:
                case 8:
                    int iAbs = Math.abs(i4);
                    int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                    if (iAbs2 == 0) {
                        RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                        RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    }
                    return i3;
                default:
                    throw new AssertionError();
            }
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX INFO: renamed from: w */
    public static String m8399w(Context context, String str, boolean z, boolean z2) throws IOException {
        String strM2508A;
        context.getClass();
        str.getClass();
        try {
            ApplicationInfo applicationInfo = context.getApplicationContext().getPackageManager().getApplicationInfo(str, 0);
            applicationInfo.getClass();
            String[] strArr = applicationInfo.splitSourceDirs;
            List listM3323g0 = strArr != null ? AbstractC0380gb.m3323g0(strArr) : null;
            if (listM3323g0 == null) {
                listM3323g0 = hf0.f4949a;
            }
            if (z) {
                GameSpaceCore gameSpaceCore = GameSpaceCore.get();
                gameSpaceCore.getClass();
                if (gameSpaceCore.isInstalled(str, 0)) {
                    GameSpaceCore gameSpaceCore2 = GameSpaceCore.get();
                    gameSpaceCore2.getClass();
                    gameSpaceCore2.uninstallPackageAsUser(str, 0);
                }
            }
            if (z2) {
                strM2508A = e20.m2508A(0, str);
                if (strM2508A != null) {
                    return "Install failed: ".concat(strM2508A);
                }
            } else {
                GameSpaceCore gameSpaceCore3 = GameSpaceCore.get();
                gameSpaceCore3.getClass();
                if (!gameSpaceCore3.isInstalled(str, 0)) {
                    strM2508A = e20.m2508A(0, str);
                    if (strM2508A != null) {
                        return "Install failed: ".concat(strM2508A);
                    }
                }
            }
            if (!listM3323g0.isEmpty()) {
                m8394r(str, listM3323g0);
                List listM6243i = AbstractC0694on.m6243i(new File(applicationInfo.sourceDir));
                ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM3323g0, 10));
                Iterator it = listM3323g0.iterator();
                while (it.hasNext()) {
                    arrayList.add(new File((String) it.next()));
                }
                ArrayList arrayListM5433S = AbstractC0617ms.m5433S(listM6243i, arrayList);
                File appLibDir = BEnvironment.getAppLibDir(str);
                appLibDir.getClass();
                m8402z(arrayListM5433S, appLibDir);
            }
            return null;
        } catch (Exception unused) {
            return str.concat(" is not installed on this device");
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m8400x(Context context, String str) {
        context.getClass();
        str.getClass();
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
            applicationInfo.getClass();
            String[] strArr = applicationInfo.splitSourceDirs;
            List listM3323g0 = strArr != null ? AbstractC0380gb.m3323g0(strArr) : null;
            if (listM3323g0 == null) {
                listM3323g0 = hf0.f4949a;
            }
            if (listM3323g0.isEmpty()) {
                return;
            }
            m8394r(str, listM3323g0);
            File appLibDir = BEnvironment.getAppLibDir(str);
            appLibDir.getClass();
            File[] fileArrListFiles = appLibDir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    name.getClass();
                    if (il2.m4148B(name, ".so", false)) {
                        return;
                    }
                }
            }
            List listM6243i = AbstractC0694on.m6243i(new File(applicationInfo.sourceDir));
            ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM3323g0, 10));
            Iterator it = listM3323g0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            m8402z(AbstractC0617ms.m5433S(listM6243i, arrayList), appLibDir);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: y */
    public static String m8401y(C0022al c0022al) {
        StringBuilder sb = new StringBuilder(c0022al.size());
        for (int i = 0; i < c0022al.size(); i++) {
            byte bMo245a = c0022al.mo245a(i);
            if (bMo245a == 34) {
                sb.append("\\\"");
            } else if (bMo245a == 39) {
                sb.append("\\'");
            } else if (bMo245a != 92) {
                switch (bMo245a) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo245a < 32 || bMo245a > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo245a >>> 6) & 3) + 48));
                            sb.append((char) (((bMo245a >>> 3) & 7) + 48));
                            sb.append((char) ((bMo245a & 7) + 48));
                        } else {
                            sb.append((char) bMo245a);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: z */
    public static void m8402z(List list, File file) throws IOException {
        Object next;
        file.mkdirs();
        String[] strArr = Build.SUPPORTED_ABIS;
        strArr.getClass();
        List listM3323g0 = AbstractC0380gb.m3323g0(strArr);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ZipFile zipFile = new ZipFile((File) it.next());
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                enumerationEntries.getClass();
                List<ZipEntry> listM7266Y = se2.m7266Y(new C0401gw(new C0417hb(new C0736ps(enumerationEntries), 4)));
                Iterator it2 = listM3323g0.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    String str = (String) next;
                    if (!listM7266Y.isEmpty()) {
                        for (ZipEntry zipEntry : listM7266Y) {
                            String name = zipEntry.getName();
                            name.getClass();
                            if (il2.m4153G(name, "lib/" + str + "/", false)) {
                                String name2 = zipEntry.getName();
                                name2.getClass();
                                if (il2.m4148B(name2, ".so", false)) {
                                    break;
                                }
                            }
                        }
                    }
                }
                String str2 = (String) next;
                if (str2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listM7266Y) {
                        ZipEntry zipEntry2 = (ZipEntry) obj;
                        if (!zipEntry2.isDirectory()) {
                            String name3 = zipEntry2.getName();
                            name3.getClass();
                            if (il2.m4153G(name3, "lib/" + str2 + "/", false)) {
                                String name4 = zipEntry2.getName();
                                name4.getClass();
                                if (il2.m4148B(name4, ".so", false)) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        ZipEntry zipEntry3 = (ZipEntry) obj2;
                        String name5 = zipEntry3.getName();
                        name5.getClass();
                        int iM261P = al2.m261P(name5, '/', 0, 6);
                        if (iM261P != -1) {
                            name5 = name5.substring(iM261P + 1, name5.length());
                        }
                        File file2 = new File(file, name5);
                        InputStream inputStream = zipFile.getInputStream(zipEntry3);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                inputStream.getClass();
                                cy0.m2080i(inputStream, fileOutputStream);
                                fileOutputStream.close();
                                inputStream.close();
                                file2.setReadable(true, false);
                                file2.setExecutable(true, false);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ho3.m3799c(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                ho3.m3799c(inputStream, th3);
                                throw th4;
                            }
                        }
                    }
                }
                zipFile.close();
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    ho3.m3799c(zipFile, th5);
                    throw th6;
                }
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract C0001a0 mo809A(C0995wq c0995wq);

    /* JADX INFO: renamed from: B */
    public abstract C0443i0 mo810B(C0995wq c0995wq);

    /* JADX INFO: renamed from: H */
    public abstract void mo8347H(String str);

    /* JADX INFO: renamed from: I */
    public abstract void mo811I(C0443i0 c0443i0, C0443i0 c0443i1);

    /* JADX INFO: renamed from: J */
    public abstract void mo812J(C0443i0 c0443i0, Thread thread);

    /* JADX INFO: renamed from: c */
    public abstract boolean mo813c(AbstractFutureC0478j0 abstractFutureC0478j0, Object obj, Object obj2);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo814d(AbstractFutureC0478j0 abstractFutureC0478j0, C0443i0 c0443i0, C0443i0 c0443i1);
}
