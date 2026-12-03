package p000;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.util.Log;
import com.aadil.virtual.data.model.DeviceInfo;
import com.aadil.virtual.helper.EngineBoot;
import com.aadil.virtual.helper.NativeBridge;
import com.aadil.virtual.helper.RemoteLib;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: nz */
/* JADX INFO: loaded from: classes.dex */
public final class C0661nz {

    /* JADX INFO: renamed from: a */
    public static volatile File f8742a;

    /* JADX INFO: renamed from: d */
    public static FileObserverC0587lz f8745d;

    /* JADX INFO: renamed from: g */
    public static volatile Exception f8748g;

    /* JADX INFO: renamed from: h */
    public static volatile long f8749h;

    /* JADX INFO: renamed from: i */
    public static volatile int f8750i;

    /* JADX INFO: renamed from: o */
    public static volatile boolean f8756o;

    /* JADX INFO: renamed from: r */
    public static volatile int f8759r;

    /* JADX INFO: renamed from: s */
    public static Process f8760s;

    /* JADX INFO: renamed from: b */
    public static volatile JSONObject f8743b = new JSONObject();

    /* JADX INFO: renamed from: c */
    public static final Object f8744c = new Object();

    /* JADX INFO: renamed from: e */
    public static final b62 f8746e = new b62("^[0-9a-fA-F ]{8,}$");

    /* JADX INFO: renamed from: f */
    public static final ConcurrentHashMap.KeySetView f8747f = ConcurrentHashMap.newKeySet();

    /* JADX INFO: renamed from: j */
    public static final List f8751j = AbstractC0654ns.m5682E("errors", "warnings", "info", "debug", "verbose", "google");

    /* JADX INFO: renamed from: k */
    public static final Object f8752k = new Object();

    /* JADX INFO: renamed from: l */
    public static JSONObject f8753l = new JSONObject();

    /* JADX INFO: renamed from: m */
    public static long f8754m = -1;

    /* JADX INFO: renamed from: n */
    public static final Object f8755n = new Object();

    /* JADX INFO: renamed from: p */
    public static final b62 f8757p = new b62("google|gms|gsf|gcm|c2dm|vending|firebase|credential|sign.?in|accountmanager|add.?account|oauth|authenticat|play.?games|apiexception|connectionresult|developer_error|statuscode|checkin|securityexception|signature|licens|safetynet|integrity|attest|chimera|microg", 0);

    /* JADX INFO: renamed from: q */
    public static final Object f8758q = new Object();

    /* JADX INFO: renamed from: t */
    public static volatile String f8761t = "";

    /* JADX INFO: renamed from: u */
    public static final b62 f8762u = new b62("^\\S+\\s+\\S+\\s+\\d+\\s+\\d+\\s+([VDIWEFA])\\s");

    /* JADX INFO: renamed from: v */
    public static final b62 f8763v = new b62("^\\S+\\s+\\S+\\s+\\d+\\s+\\d+\\s+[VDIWEFA]\\s+(.*?)\\s*: ");

    /* JADX INFO: renamed from: w */
    public static final List f8764w = AbstractC0654ns.m5682E(new wv1(new b62("-----BEGIN [A-Z ]*PRIVATE KEY-----[\\s\\S]*?(-----END [A-Z ]*PRIVATE KEY-----|$)"), "[private key removed]"), new wv1(new b62("(?i)\\b(authorization[\"']?\\s*[:=]\\s*[\"']?)(bearer |basic )?[A-Za-z0-9._~+/=-]{8,}"), "$1[removed]"), new wv1(new b62("\\bya29\\.[A-Za-z0-9._-]+"), "[token removed]"), new wv1(new b62("\\beyJ[A-Za-z0-9_-]{8,}\\.[A-Za-z0-9_-]{8,}\\.[A-Za-z0-9_-]*"), "[token removed]"), new wv1(new b62("\\bAIza[0-9A-Za-z_-]{30,}"), "[key removed]"), new wv1(new b62("(?i)\\b(access_token|refresh_token|id_token|auth_?token|security_?token|api_?key|client_secret|private_key|password|passwd|secret|signature|token|key)([\"']?\\s*[:=]\\s*[\"']?)[^\\s\"'&,;}]{6,}"), "$1$2[removed]"), new wv1(new b62("(https?://[^\\s?#\"')]+)[?#][^\\s\"')]*"), "$1?[query removed]"), new wv1(new b62("(?i)(resolve host\\s*)\"?[^\"\\s:]+\"?"), "$1[host]"), new wv1(new b62("\\b\\d{1,3}(\\.\\d{1,3}){3}(:\\d+)?\\b"), "[ip]"), new wv1(new b62("(?i)\\b([A-Z0-9._%+-])[A-Z0-9._%+-]*@([A-Z0-9-]+(\\.[A-Z0-9-]+)+)\\b"), "$1***@$2"), new wv1(new b62("(?i)\\b([A-Z0-9._+-])[A-Z0-9._+-]*%40([A-Z0-9-]+(\\.[A-Z0-9-]+)+)\\b"), "$1***%40$2"));

    /* JADX INFO: renamed from: x */
    public static final HashMap f8765x = new HashMap();

    /* JADX INFO: renamed from: A */
    public static boolean m5703A(File file) {
        file.getClass();
        return m5716N(file).optBoolean("logging", false);
    }

    /* JADX INFO: renamed from: B */
    public static void m5704B(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        context.getClass();
        str.getClass();
        str2.getClass();
        try {
            m5728e(context);
            if (m5729f(context)) {
                va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
                JSONObject jSONObject = new JSONObject();
                String str7 = "";
                if (va3VarM1721e == null || (str4 = va3VarM1721e.f13240b.f4863a) == null) {
                    str4 = "";
                }
                JSONObject jSONObjectPut = jSONObject.put("uid", str4);
                if (va3VarM1721e == null || (str5 = va3VarM1721e.f13240b.f4865c) == null) {
                    str5 = "";
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("name", str5);
                if (va3VarM1721e != null && (str6 = va3VarM1721e.f13240b.f4868f) != null) {
                    str7 = str6;
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("email", str7).put("gameName", str2).put("packageName", str).put("launchMode", str3);
                File filesDir = context.getFilesDir();
                filesDir.getClass();
                File file = new File(m5734k(filesDir, "launch"), str.concat(".json"));
                String string = jSONObjectPut3.toString();
                string.getClass();
                yl0.m8886a0(file, string);
                File filesDir2 = context.getFilesDir();
                filesDir2.getClass();
                File file2 = new File(m5734k(filesDir2, "launch"), "_last.json");
                String string2 = jSONObjectPut3.toString();
                string2.getClass();
                yl0.m8886a0(file2, string2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: C */
    public static String m5705C(String str) {
        String string = str != null ? al2.m275d0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        int iM257L = al2.m257L(string, '@', 0, 6);
        if (string.length() == 0) {
            return "-";
        }
        return iM257L <= 0 ? "***" : li2.m5068i(string.substring(0, 1), "***", string.substring(iM257L));
    }

    /* JADX INFO: renamed from: D */
    public static Set m5706D(String str) {
        int i = 0;
        List listM269X = al2.m269X(str, new char[]{','});
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM269X, 10));
        Iterator it = listM269X.iterator();
        while (it.hasNext()) {
            arrayList.add(al2.m275d0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC0699os.m6302H(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList3.add(lowerCase);
        }
        return AbstractC0617ms.m5445e0(arrayList3);
    }

    /* JADX INFO: renamed from: E */
    public static void m5707E(File file) {
        if (f8742a == null) {
            f8742a = file;
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m5708F(File file, String str, String str2, Throwable th) {
        File file2;
        String str3;
        try {
            m5707E(file);
            JSONObject jSONObjectPut = new JSONObject().put("gameName", "Aadil Virtual (app)").put("packageName", str).put("launchMode", "app");
            try {
                va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
                if (va3VarM1721e != null) {
                    JSONObject jSONObjectPut2 = jSONObjectPut.put("uid", va3VarM1721e.f13240b.f4863a);
                    String str4 = va3VarM1721e.f13240b.f4865c;
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    JSONObject jSONObjectPut3 = jSONObjectPut2.put("name", str4);
                    String str6 = va3VarM1721e.f13240b.f4868f;
                    if (str6 != null) {
                        str5 = str6;
                    }
                    jSONObjectPut3.put("email", str5);
                }
            } catch (Throwable unused) {
            }
            String str7 = "Process: main\n" + m5733j(Thread.currentThread(), th, null) + "---- stack trace ----\n" + Log.getStackTraceString(th) + "\n---- logcat ----\n" + m5748y();
            if (m5730g(file)) {
                jSONObjectPut.getClass();
                file2 = file;
                str3 = str2;
                m5722T(file2, jSONObjectPut, str3, str7, System.currentTimeMillis(), Process.myPid());
            } else {
                file2 = file;
                str3 = str2;
            }
            m5725b(file2, "=== CRASH (" + str3 + ", app) " + new Date() + " ===\n" + Log.getStackTraceString(th) + "\n");
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: G */
    public static File m5709G(File file) {
        return new File(file, "crash");
    }

    /* JADX INFO: renamed from: H */
    public static void m5710H(Context context) {
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        File[] fileArrListFiles = m5734k(filesDir, "pending").listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file : fileArrListFiles) {
            try {
                file.getClass();
                JSONObject jSONObject = new JSONObject(yl0.m8885Z(file));
                if (!jSONObject.optBoolean("localSaved")) {
                    String str = "Game: " + jSONObject.optString("gameName") + "\nPackage: " + jSONObject.optString("packageName") + "\nLaunch mode: " + jSONObject.optString("launchMode") + "\nCrash type: " + jSONObject.optString("crashType") + "\nTime: " + new Date(jSONObject.optLong("crashTimeMillis")) + "\nUser: " + m5705C(jSONObject.optString("email")) + " (" + jSONObject.optString("uid") + ")\n\n" + jSONObject.optString("crashLog");
                    String strOptString = jSONObject.optString("packageName");
                    if (al2.m260O(strOptString)) {
                        strOptString = "unknown";
                    }
                    String name = file.getName();
                    name.getClass();
                    int iM262Q = al2.m262Q(name, 6, ".");
                    if (iM262Q != -1) {
                        name = name.substring(0, iM262Q);
                    }
                    if (m5723U(context, "crash-" + ((Object) strOptString) + "-" + name + ".txt", str, "Documents") != null) {
                        jSONObject.put("localSaved", true);
                        String string = jSONObject.toString();
                        string.getClass();
                        yl0.m8886a0(file, string);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m5711I(File file, String str, Object obj) {
        try {
            synchronized (f8752k) {
                try {
                    JSONObject jSONObjectPut = new JSONObject(m5716N(file).toString()).put(str, obj);
                    m5709G(file).mkdirs();
                    File file2 = new File(m5709G(file), "settings.json");
                    File file3 = new File(file2.getParentFile(), "settings.json.tmp");
                    String string = jSONObjectPut.toString();
                    string.getClass();
                    yl0.m8886a0(file3, string);
                    if (!file3.renameTo(file2)) {
                        String string2 = jSONObjectPut.toString();
                        string2.getClass();
                        yl0.m8886a0(file2, string2);
                    }
                    f8754m = -1L;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: J */
    public static String m5712J(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            for (wv1 wv1Var : f8764w) {
                b62 b62Var = (b62) wv1Var.f14111a;
                String str2 = (String) wv1Var.f14112b;
                b62Var.getClass();
                str2.getClass();
                str = b62Var.f1179a.matcher(str).replaceAll(str2);
                str.getClass();
            }
            return str;
        } catch (Throwable unused) {
            return "[unreadable text removed]";
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m5713K(Context context, va3 va3Var, JSONObject jSONObject, int i, String str, boolean z, vt0 vt0Var) {
        DeviceInfo deviceInfo;
        Object obj;
        Object obj2;
        JSONObject jSONObject2;
        String str2 = va3Var.f13240b.f4863a;
        str2.getClass();
        DeviceInfo deviceInfoCurrent = DeviceInfo.Companion.current(context);
        String strOptString = jSONObject.optString("crashLog");
        String strOptString2 = jSONObject.optString("crashType");
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        String str3 = null;
        try {
            File file = new File(m5709G(filesDir), "paste-stamp.json");
            if (System.currentTimeMillis() - (file.isFile() ? new JSONObject(yl0.m8885Z(file)) : new JSONObject()).optLong(str2) >= 21600000) {
                String str4 = jSONObject.optString("gameName") + " " + strOptString2 + " uid=" + str2;
                String strOptString3 = jSONObject.optString("packageName");
                deviceInfo = deviceInfoCurrent;
                String strOptString4 = jSONObject.optString("launchMode");
                obj = "crashLog";
                obj2 = "crashType";
                StringBuilder sbM5074o = li2.m5074o("uid=", str2, "\npackage=", strOptString3, "\nmode=");
                sbM5074o.append(strOptString4);
                sbM5074o.append("\ncount=");
                sbM5074o.append(i);
                sbM5074o.append("\n\n");
                sbM5074o.append(strOptString);
                String string = sbM5074o.toString();
                try {
                    String kotlinString = NativeBridge.INSTANCE.getKotlinString(11);
                    if (kotlinString != null) {
                        String strM5431Q = AbstractC0617ms.m5431Q(AbstractC0654ns.m5682E(new wv1("api_dev_key", kotlinString), new wv1("api_option", "paste"), new wv1("api_paste_code", string), new wv1("api_paste_name", al2.m273b0(100, str4)), new wv1("api_paste_private", "1"), new wv1("api_paste_expire_date", "1M")), "&", null, null, new C0488ja(14), 30);
                        URLConnection uRLConnectionOpenConnection = new URL("https://pastebin.com/api/api_post.php").openConnection();
                        uRLConnectionOpenConnection.getClass();
                        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(15000);
                        try {
                            httpURLConnection.setDoOutput(true);
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            try {
                                Charset charset = AbstractC0077bo.f1357a;
                                byte[] bytes = strM5431Q.getBytes(charset);
                                bytes.getClass();
                                outputStream.write(bytes);
                                outputStream.close();
                                int responseCode = httpURLConnection.getResponseCode();
                                InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                                errorStream.getClass();
                                String string2 = al2.m275d0(xx0.m8686p(new BufferedReader(new InputStreamReader(errorStream, charset), 8192))).toString();
                                httpURLConnection.disconnect();
                                if (il2.m4153G(string2, "https://pastebin.com/", false)) {
                                    str3 = string2;
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ho3.m3799c(outputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable unused2) {
                }
                if (str3 != null) {
                    File filesDir2 = context.getFilesDir();
                    filesDir2.getClass();
                    try {
                        File file2 = new File(m5709G(filesDir2), "paste-stamp.json");
                        try {
                            jSONObject2 = file2.isFile() ? new JSONObject(yl0.m8885Z(file2)) : new JSONObject();
                        } catch (Throwable unused3) {
                            jSONObject2 = new JSONObject();
                        }
                        File parentFile = file2.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        String string3 = jSONObject2.put(str2, System.currentTimeMillis()).toString();
                        string3.getClass();
                        yl0.m8886a0(file2, string3);
                    } catch (Throwable unused4) {
                    }
                }
            } else {
                deviceInfo = deviceInfoCurrent;
                obj = "crashLog";
                obj2 = "crashType";
            }
        } catch (Throwable unused5) {
        }
        String str5 = str3;
        wv1 wv1Var = new wv1("uid", str2);
        String strOptString5 = jSONObject.optString("name");
        if (al2.m260O(strOptString5) && (strOptString5 = va3Var.f13240b.f4865c) == null) {
            strOptString5 = "";
        }
        wv1 wv1Var2 = new wv1("name", strOptString5);
        String strOptString6 = jSONObject.optString("email");
        if (al2.m260O(strOptString6)) {
            String str6 = va3Var.f13240b.f4868f;
            strOptString6 = str6 != null ? str6 : "";
        }
        wv1 wv1Var3 = new wv1("email", strOptString6);
        wv1 wv1Var4 = new wv1("gameName", jSONObject.optString("gameName"));
        wv1 wv1Var5 = new wv1("packageName", jSONObject.optString("packageName"));
        String strOptString7 = jSONObject.optString("launchMode");
        if (al2.m260O(strOptString7)) {
            strOptString7 = "normal";
        }
        wv1 wv1Var6 = new wv1("launchMode", strOptString7);
        wv1 wv1Var7 = new wv1(obj2, strOptString2);
        strOptString.getClass();
        wv1 wv1Var8 = new wv1(obj, z ? al2.m274c0(100000, strOptString) : al2.m273b0(100000, strOptString));
        wv1 wv1Var9 = new wv1("crashTimeMillis", Long.valueOf(jSONObject.optLong("crashTimeMillis")));
        wk0 wk0Var = xk0.f14464a;
        HashMap mapM7720Q = ui1.m7720Q(wv1Var, wv1Var2, wv1Var3, wv1Var4, wv1Var5, wv1Var6, wv1Var7, wv1Var8, wv1Var9, new wv1("timestamp", wk0Var), new wv1("deviceModel", deviceInfo.getModel()), new wv1("androidVersion", deviceInfo.androidText()), new wv1("deviceId", deviceInfo.getUniqueDeviceId()), new wv1("appVersion", m5724a(context)), new wv1(str, new vk0(Long.valueOf(i))));
        dx2 dx2Var = dx2.f3223a;
        String str7 = dx2.f3224b;
        if (!str7.equals("no callback yet")) {
            mapM7720Q.put("lastAddAccountEvent", al2.m273b0(500, m5712J(str7)));
        }
        EngineBoot engineBoot = EngineBoot.INSTANCE;
        if (!al2.m260O(engineBoot.getError())) {
            mapM7720Q.put("engineError", al2.m273b0(500, m5712J(engineBoot.getError())));
        }
        C0550kz c0550kzM5714L = m5714L(context);
        if (c0550kzM5714L != null) {
            mapM7720Q.put("normalSlots", Integer.valueOf(c0550kzM5714L.f6999a));
            mapM7720Q.put("devSlots", Integer.valueOf(c0550kzM5714L.f7000b));
            mapM7720Q.put("googleServicesAdded", Boolean.valueOf(c0550kzM5714L.f7001c > 0));
            mapM7720Q.put("accountAdded", Boolean.valueOf(c0550kzM5714L.f7002d > 0));
            mapM7720Q.put("googleSlots", Integer.valueOf(c0550kzM5714L.f7001c));
            mapM7720Q.put("accountSlots", Integer.valueOf(c0550kzM5714L.f7002d));
            mapM7720Q.put("slotsInfo", c0550kzM5714L.f7003e);
        }
        if (str5 != null) {
            mapM7720Q.put("crashLogUrl", str5);
            mapM7720Q.put("crashLogUrlTime", wk0Var);
        }
        FirebaseFirestore.m1736b().m1738a("crashReport").m4862c(str2).m5602a(mapM7720Q, kf2.f6769c).addOnSuccessListener(new C1084z4(new C0330ez(vt0Var, 0), 4)).addOnFailureListener(new C0524k9(vt0Var, 3));
    }

    /* JADX INFO: renamed from: L */
    public static C0550kz m5714L(Context context) {
        try {
            dx2 dx2Var = dx2.f3223a;
            List<cx2> listM2432q = dx2.m2432q();
            HashMap mapM2438w = dx2.m2438w(context, listM2432q);
            StringBuilder sb = new StringBuilder();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            for (cx2 cx2Var : listM2432q) {
                dx2 dx2Var2 = dx2.f3223a;
                int i5 = cx2Var.f2749a;
                bx2 bx2VarM2437v = dx2.m2437v(context, i5);
                bx2 bx2Var = bx2.f1481b;
                if (bx2VarM2437v == bx2Var) {
                    i2++;
                } else {
                    i++;
                }
                ArrayList arrayListM2433r = dx2.m2433r(i5);
                int size = arrayListM2433r.isEmpty() ? dx2.m2424i(i5).size() : 0;
                if (arrayListM2433r.isEmpty()) {
                    i3++;
                }
                if (size > 0) {
                    i4++;
                }
                sb.append("  ");
                String str = (String) mapM2438w.get(Integer.valueOf(i5));
                if (str == null) {
                    str = cx2Var.f2750b;
                }
                sb.append(str);
                sb.append(" (slot ");
                sb.append(i5);
                sb.append(", ");
                sb.append(bx2VarM2437v == bx2Var ? "developer" : "normal");
                sb.append("): Google services ");
                String str2 = "NOT added";
                sb.append(arrayListM2433r.isEmpty() ? "added" : "NOT added");
                sb.append(", account ");
                if (size > 0) {
                    str2 = "added (" + size + ")";
                }
                sb.append(str2);
                sb.append('\n');
            }
            return new C0550kz(i, i2, i3, i4, sb.toString());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m5715M(File file, boolean z) {
        file.getClass();
        if (!z) {
            m5725b(file, "\n===== Logging turned OFF " + new Date() + " =====\n");
        }
        m5711I(file, "logging", Boolean.valueOf(z));
        if (z) {
            m5725b(file, "\n===== Logging turned ON (" + m5741r(m5744u(file)) + ") " + new Date() + " =====\n");
        }
        m5727d(file);
    }

    /* JADX INFO: renamed from: N */
    public static JSONObject m5716N(File file) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        synchronized (f8752k) {
            try {
                File file2 = new File(m5709G(file), "settings.json");
                long jLastModified = file2.isFile() ? file2.lastModified() ^ (file2.length() << 40) : 0L;
                if (jLastModified != f8754m) {
                    try {
                        jSONObject = file2.isFile() ? new JSONObject(yl0.m8885Z(file2)) : new JSONObject();
                    } catch (Throwable unused) {
                        jSONObject = new JSONObject();
                    }
                    f8753l = jSONObject;
                    f8754m = jLastModified;
                }
                jSONObject2 = f8753l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: O */
    public static void m5717O(Context context) {
        String str = "-";
        if (f8756o) {
            return;
        }
        f8756o = true;
        File filesDir = context.getFilesDir();
        try {
            String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str2 != null) {
                str = str2;
            }
        } catch (Throwable unused) {
        }
        filesDir.getClass();
        m5725b(filesDir, "\n===== App opened " + new Date() + " (v" + str + ", Android " + Build.VERSION.RELEASE + ", " + Build.MANUFACTURER + " " + Build.MODEL + ", levels: " + m5741r(m5744u(filesDir)) + ") =====\n");
        m5726c(context);
    }

    /* JADX INFO: renamed from: P */
    public static void m5718P(final File file, final int i, Set set, final Set set2, final boolean z) {
        String str;
        final boolean zContains = set.contains("google");
        final HashSet hashSet = new HashSet();
        if (set.contains("errors")) {
            hashSet.add('E');
            hashSet.add('F');
            hashSet.add('A');
        }
        if (set.contains("warnings")) {
            hashSet.add('W');
        }
        if (set.contains("info")) {
            hashSet.add('I');
        }
        if (set.contains("debug")) {
            hashSet.add('D');
        }
        if (set.contains("verbose")) {
            hashSet.add('V');
        }
        if (zContains || hashSet.contains('V')) {
            str = "*:V";
        } else if (hashSet.contains('D')) {
            str = "*:D";
        } else if (hashSet.contains('I')) {
            str = "*:I";
        } else {
            str = hashSet.contains('W') ? "*:W" : "*:E";
        }
        final String str2 = str;
        Thread thread = new Thread(new Runnable() { // from class: dz
            /* JADX WARN: Code duplicated, block: B:124:0x0250  */
            /* JADX WARN: Code duplicated, block: B:158:0x025f A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:62:0x0111  */
            @Override // java.lang.Runnable
            public final void run() {
                Process process;
                String strM273b0;
                String str3;
                String strM6875b;
                boolean zContains2;
                String str4;
                String string;
                String str5;
                int i2 = i;
                String str6 = str2;
                File file2 = file;
                HashSet hashSet2 = hashSet;
                boolean z2 = zContains;
                Set set3 = set2;
                boolean z3 = z;
                int i3 = 0;
                while (i3 < 5 && i2 == C0661nz.f8759r) {
                    AtomicLong atomicLong = new AtomicLong(0L);
                    try {
                        Process processExec = Runtime.getRuntime().exec(new String[]{"logcat", "-v", "threadtime", "-T", "1", str6});
                        try {
                            synchronized (C0661nz.f8758q) {
                                if (i2 != C0661nz.f8759r) {
                                    processExec.destroy();
                                    processExec.destroy();
                                    return;
                                }
                                C0661nz.f8760s = processExec;
                                Thread thread2 = new Thread(new RunnableC0516k1(i2, atomicLong, file2), "error-log-watch");
                                int i4 = 1;
                                thread2.setDaemon(true);
                                thread2.start();
                                InputStream inputStream = processExec.getInputStream();
                                inputStream.getClass();
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AbstractC0077bo.f1357a), 8192);
                                StringBuilder sb = new StringBuilder();
                                boolean z4 = false;
                                while (i2 == C0661nz.f8759r) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        atomicLong.incrementAndGet();
                                        if2 if2VarM974b = b62.m974b(C0661nz.f8762u, line);
                                        Character chValueOf = (if2VarM974b == null || (str5 = (String) ((yi1) if2VarM974b.m4040M()).get(i4)) == null) ? null : Character.valueOf(str5.charAt(0));
                                        if (chValueOf != null) {
                                            if (hashSet2.contains(chValueOf) || (z2 && C0661nz.f8757p.m975a(line))) {
                                                try {
                                                    if (!set3.isEmpty()) {
                                                        if2 if2VarM974b2 = b62.m974b(C0661nz.f8763v, line);
                                                        if (if2VarM974b2 == null || (str4 = (String) ((yi1) if2VarM974b2.m4040M()).get(1)) == null || (string = al2.m275d0(str4).toString()) == null) {
                                                            zContains2 = !z3;
                                                        } else {
                                                            String lowerCase = string.toLowerCase(Locale.ROOT);
                                                            lowerCase.getClass();
                                                            if (z3) {
                                                                zContains2 = !set3.contains(lowerCase);
                                                            } else {
                                                                zContains2 = set3.contains(lowerCase);
                                                            }
                                                        }
                                                    }
                                                    if (zContains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    process = processExec;
                                                    try {
                                                        File file3 = C0661nz.f8742a;
                                                        if (!C0661nz.m5739p("logcat-fail")) {
                                                            C0661nz.m5725b(file2, new Date() + " [LOG] System log reader could not start: " + th + "\n");
                                                        }
                                                        if (process != null) {
                                                            try {
                                                                process.destroy();
                                                            } catch (Throwable unused) {
                                                            }
                                                        }
                                                        if (i2 != C0661nz.f8759r) {
                                                            return;
                                                        }
                                                        i3++;
                                                        try {
                                                            Thread.sleep(30000L);
                                                        } catch (InterruptedException unused2) {
                                                            return;
                                                        }
                                                    } catch (Throwable th2) {
                                                        if (process != null) {
                                                            try {
                                                                process.destroy();
                                                            } catch (Throwable unused3) {
                                                            }
                                                        }
                                                        throw th2;
                                                    }
                                                }
                                            } else {
                                                z4 = false;
                                            }
                                        }
                                        if (z4) {
                                            sb.append(line);
                                            sb.append('\n');
                                        }
                                        if (z4 && chValueOf != null) {
                                            try {
                                                strM6875b = qz0.m6875b(line);
                                            } catch (Throwable unused4) {
                                                strM6875b = null;
                                            }
                                            if (strM6875b != null) {
                                                File file4 = C0661nz.f8742a;
                                                if (!C0661nz.m5739p("doctor|" + strM6875b)) {
                                                    sb.append("  >> ");
                                                    sb.append(strM6875b);
                                                    sb.append('\n');
                                                }
                                            }
                                        }
                                        if (sb.length() > 0 && (!bufferedReader.ready() || sb.length() > 8192)) {
                                            File file5 = C0661nz.f8742a;
                                            C0661nz.m5725b(file2, sb.toString());
                                            sb.setLength(0);
                                        }
                                        i4 = 1;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                                if (sb.length() > 0) {
                                    File file6 = C0661nz.f8742a;
                                    C0661nz.m5725b(file2, sb.toString());
                                }
                                if (i2 == C0661nz.f8759r) {
                                    File file7 = C0661nz.f8742a;
                                    if (!C0661nz.m5739p("logcat-exit")) {
                                        try {
                                            InputStream errorStream = processExec.getErrorStream();
                                            errorStream.getClass();
                                            strM273b0 = al2.m273b0(300, al2.m275d0(xx0.m8686p(new BufferedReader(new InputStreamReader(errorStream, AbstractC0077bo.f1357a), 8192))).toString());
                                        } catch (Throwable unused5) {
                                            strM273b0 = "";
                                        }
                                        File file8 = C0661nz.f8742a;
                                        Date date = new Date();
                                        long j = atomicLong.get();
                                        if (strM273b0.length() > 0) {
                                            str3 = ": " + strM273b0;
                                        } else {
                                            str3 = "";
                                        }
                                        C0661nz.m5725b(file2, date + " [LOG] System log reader stopped after " + j + " lines" + str3 + "\n");
                                    }
                                }
                                processExec.destroy();
                                if (i2 != C0661nz.f8759r) {
                                    return;
                                }
                                i3++;
                                Thread.sleep(30000L);
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        process = null;
                    }
                }
            }
        }, "error-log");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: renamed from: Q */
    public static String m5719Q(File file) {
        file.getClass();
        String strOptString = m5716N(file).optString("tagFilter", "");
        strOptString.getClass();
        return strOptString;
    }

    /* JADX INFO: renamed from: R */
    public static void m5720R(Context context) {
        Object obj;
        va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
        if (va3VarM1721e == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        Object[] objArrListFiles = m5734k(filesDir, "pending").listFiles();
        int i = 0;
        if (objArrListFiles == null) {
            objArrListFiles = new File[0];
        }
        kj2 kj2Var = new kj2(6);
        if (objArrListFiles.length != 0) {
            objArrListFiles = Arrays.copyOf(objArrListFiles, objArrListFiles.length);
            if (objArrListFiles.length > 1) {
                Arrays.sort(objArrListFiles, kj2Var);
            }
        }
        List<File> listAsList = Arrays.asList(objArrListFiles);
        listAsList.getClass();
        for (File file : listAsList) {
            try {
                file.getClass();
                JSONObject jSONObject = new JSONObject(yl0.m8885Z(file));
                String strOptString = jSONObject.optString("uid");
                if (al2.m260O(strOptString)) {
                    strOptString = va3VarM1721e.f13240b.f4863a;
                }
                if (mb1.m5298b(strOptString, va3VarM1721e.f13240b.f4863a)) {
                    arrayList.add(new wv1(file, jSONObject));
                }
            } catch (Throwable unused) {
                file.delete();
            }
        }
        if (!arrayList.isEmpty() && SystemClock.elapsedRealtime() >= f8749h) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                if (f8747f.add(((File) ((wv1) obj2).f14111a).getName())) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    long jOptLong = ((JSONObject) ((wv1) next).f14112b).optLong("crashTimeMillis");
                    do {
                        Object next2 = it.next();
                        long jOptLong2 = ((JSONObject) ((wv1) next2).f14112b).optLong("crashTimeMillis");
                        if (jOptLong < jOptLong2) {
                            next = next2;
                            jOptLong = jOptLong2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            wv1 wv1Var = (wv1) obj;
            if (wv1Var == null) {
                wv1Var = (wv1) AbstractC0617ms.m5432R(arrayList2);
            }
            m5713K(context, va3VarM1721e, (JSONObject) wv1Var.f14112b, arrayList2.size(), "crashCount", false, new f11(3, arrayList2, context));
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m5721S(File file, String str, String str2, Throwable th) {
        String str3;
        try {
            if (m5703A(file)) {
                String str4 = "";
                if (th == null) {
                    str3 = "";
                } else {
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    str3 = simpleName + ":" + message;
                }
                if (m5739p(str + "|" + str2 + "|" + str3)) {
                    return;
                }
                Date date = new Date();
                if (th != null) {
                    str4 = "\n" + Log.getStackTraceString(th);
                }
                m5725b(file, date + " [" + str + "] " + str2 + str4 + "\n");
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: T */
    public static void m5722T(File file, JSONObject jSONObject, String str, String str2, long j, int i) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject(jSONObject.toString()).put("crashType", str).put("crashLog", al2.m273b0(400000, m5712J(str2))).put("crashTimeMillis", j);
        File fileM5734k = m5734k(file, "pending");
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append("-");
        sb.append(i);
        sb.append("-");
        File file2 = new File(fileM5734k, li2.m5071l(sb, str, ".json"));
        String string = jSONObjectPut.toString();
        string.getClass();
        yl0.m8886a0(file2, string);
    }

    /* JADX INFO: renamed from: U */
    public static C0097c8 m5723U(Context context, String str, String str2, String str3) {
        OutputStream outputStreamOpenOutputStream;
        Object obj = null;
        try {
            int i = 23;
            if (Build.VERSION.SDK_INT >= 29) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", "text/plain");
                contentValues.put("relative_path", str3.concat("/AadilVirtual"));
                Uri uriInsert = context.getContentResolver().insert(str3.equals("Download") ? MediaStore.Downloads.EXTERNAL_CONTENT_URI : MediaStore.Files.getContentUri("external"), contentValues);
                if (uriInsert != null && (outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert)) != null) {
                    try {
                        byte[] bytes = str2.getBytes(AbstractC0077bo.f1357a);
                        bytes.getClass();
                        outputStreamOpenOutputStream.write(bytes);
                        outputStreamOpenOutputStream.close();
                        return new C0097c8(i, str3 + "/AadilVirtual/" + str, uriInsert);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ho3.m3799c(outputStreamOpenOutputStream, th);
                            throw th2;
                        }
                    }
                }
            } else {
                if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                    try {
                        File file = new File(Environment.getExternalStoragePublicDirectory(str3.equals("Download") ? Environment.DIRECTORY_DOWNLOADS : Environment.DIRECTORY_DOCUMENTS), "AadilVirtual");
                        if (file.isDirectory() || file.mkdirs()) {
                            File file2 = new File(file, str);
                            yl0.m8886a0(file2, str2);
                            String absolutePath = file2.getAbsolutePath();
                            absolutePath.getClass();
                            return new C0097c8(i, absolutePath, obj);
                        }
                    } catch (Throwable unused) {
                    }
                }
                File externalFilesDir = context.getExternalFilesDir(null);
                if (externalFilesDir != null) {
                    File file3 = new File(externalFilesDir, "AadilVirtual");
                    file3.mkdirs();
                    File file4 = new File(file3, str);
                    yl0.m8886a0(file4, str2);
                    String absolutePath2 = file4.getAbsolutePath();
                    absolutePath2.getClass();
                    return new C0097c8(i, absolutePath2, obj);
                }
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m5724a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
            String str = packageInfo.versionName;
            if (str == null) {
                str = "-";
            }
            return str + " (" + longVersionCode + ")";
        } catch (Throwable unused) {
            return "-";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5725b(File file, String str) {
        long j;
        try {
            if (m5703A(file)) {
                Set setM5744u = m5744u(file);
                if (setM5744u.contains("verbose") || setM5744u.contains("debug")) {
                    j = 2000000;
                } else {
                    j = (setM5744u.contains("warnings") || setM5744u.contains("info")) ? 1000000L : 400000L;
                }
                synchronized (f8755n) {
                    try {
                        File file2 = new File(m5709G(file), "errors.log");
                        File parentFile = file2.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        if (file2.length() > j) {
                            File file3 = new File(file2.getParentFile(), "errors.old.log");
                            file3.delete();
                            file2.renameTo(file3);
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file2, true);
                        try {
                            byte[] bytes = m5712J(str).getBytes(AbstractC0077bo.f1357a);
                            bytes.getClass();
                            fileOutputStream.write(bytes);
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                ho3.m3799c(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m5726c(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        m5727d(filesDir);
    }

    /* JADX INFO: renamed from: d */
    public static void m5727d(File file) {
        file.getClass();
        if (f8756o) {
            synchronized (f8758q) {
                f8761t = m5745v(file);
                f8759r++;
                try {
                    Process process = f8760s;
                    if (process != null) {
                        process.destroy();
                    }
                } catch (Throwable unused) {
                }
                f8760s = null;
                if (m5703A(file)) {
                    m5718P(file, f8759r, m5744u(file), m5706D(m5719Q(file)), m5716N(file).optBoolean("tagExclude", false));
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m5728e(Context context) {
        context.getClass();
        try {
            if (f8742a == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                f8742a = context.getFilesDir();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5729f(Context context) {
        context.getClass();
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        return m5730g(filesDir);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5730g(File file) {
        file.getClass();
        return m5716N(file).optBoolean("autoUpload", true);
    }

    /* JADX INFO: renamed from: h */
    public static void m5731h(File file) {
        file.getClass();
        synchronized (f8755n) {
            Iterator it = m5743t(file).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
        m5725b(file, "\n===== Log cleared by user " + new Date() + " =====\n");
    }

    /* JADX INFO: renamed from: i */
    public static void m5732i(Context context) throws JSONException {
        int i;
        String str;
        File file;
        Throwable th;
        List listM3321e0;
        b62 b62Var;
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        File[] fileArrListFiles = m5734k(filesDir, "active").listFiles();
        int i2 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        File[] fileArr = fileArrListFiles;
        if (fileArr.length == 0) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Object systemService = context.getSystemService("activity");
            systemService.getClass();
            List historicalProcessExitReasons = ((ActivityManager) systemService).getHistoricalProcessExitReasons(context.getPackageName(), 0, 30);
            historicalProcessExitReasons.getClass();
            int iM7721R = ui1.m7721R(fileArr.length);
            if (iM7721R < 16) {
                iM7721R = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM7721R);
            int length = fileArr.length;
            int i3 = 0;
            while (true) {
                i = 6;
                if (i3 >= length) {
                    break;
                }
                File file2 = fileArr[i3];
                file2.getClass();
                String name = file2.getName();
                name.getClass();
                int iM262Q = al2.m262Q(name, 6, ".");
                int iIntValue = -1;
                if (iM262Q != -1) {
                    name = name.substring(0, iM262Q);
                }
                Integer numM3756z = hl2.m3756z(name);
                if (numM3756z != null) {
                    iIntValue = numM3756z.intValue();
                }
                linkedHashMap.put(Integer.valueOf(iIntValue), file2);
                i3++;
            }
            Iterator it = historicalProcessExitReasons.iterator();
            while (it.hasNext()) {
                ApplicationExitInfo applicationExitInfoM853d = AbstractC0055b2.m853d(it.next());
                File file3 = (File) linkedHashMap.get(Integer.valueOf(applicationExitInfoM853d.getPid()));
                if (file3 != null && file3.exists()) {
                    try {
                        JSONObject jSONObject = new JSONObject(yl0.m8885Z(file3));
                        if (applicationExitInfoM853d.getTimestamp() < jSONObject.optLong("startedAt")) {
                            continue;
                        } else {
                            int reason = applicationExitInfoM853d.getReason();
                            if (reason == 3) {
                                str = "lowmemory";
                            } else if (reason == 4) {
                                str = "java";
                            } else if (reason == 5) {
                                str = "native";
                            } else if (reason == i) {
                                str = "anr";
                            } else if (reason != 7) {
                                str = reason != 9 ? null : "resource";
                            } else {
                                str = "initfail";
                            }
                            if (str != null) {
                                StringBuilder sb = new StringBuilder("Reason: ");
                                sb.append(applicationExitInfoM853d.getReason());
                                sb.append(" (");
                                sb.append(str);
                                sb.append(")\nStatus: ");
                                sb.append(applicationExitInfoM853d.getStatus());
                                sb.append("\nDescription: ");
                                sb.append(applicationExitInfoM853d.getDescription());
                                sb.append("\nProcess: ");
                                sb.append(applicationExitInfoM853d.getProcessName());
                                sb.append("\nMemory at exit: rss ");
                                sb.append(applicationExitInfoM853d.getRss() / 1024);
                                sb.append(" MB, pss ");
                                sb.append(applicationExitInfoM853d.getPss() / 1024);
                                sb.append(" MB, importance ");
                                sb.append(applicationExitInfoM853d.getImportance());
                                sb.append("\nRan for: ");
                                sb.append((applicationExitInfoM853d.getTimestamp() - jSONObject.optLong("startedAt")) / 1000);
                                sb.append(" s\n");
                                try {
                                    InputStream traceInputStream = applicationExitInfoM853d.getTraceInputStream();
                                    if (traceInputStream != null) {
                                        try {
                                            byte[] bArrM2063E = cy0.m2063E(traceInputStream);
                                            if (200000 >= bArrM2063E.length) {
                                                listM3321e0 = AbstractC0380gb.m3321e0(bArrM2063E);
                                            } else {
                                                ArrayList arrayList = new ArrayList(200000);
                                                try {
                                                    int length2 = bArrM2063E.length;
                                                    int i4 = 0;
                                                    int i5 = 0;
                                                    while (i4 < length2) {
                                                        arrayList.add(Byte.valueOf(bArrM2063E[i4]));
                                                        int i6 = i5 + 1;
                                                        if (i6 == 200000) {
                                                            break;
                                                        }
                                                        i4++;
                                                        i5 = i6;
                                                    }
                                                    listM3321e0 = arrayList;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    file = filesDir;
                                                    i2 = 0;
                                                    th = th;
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th3) {
                                                        ho3.m3799c(traceInputStream, th);
                                                        throw th3;
                                                    }
                                                }
                                            }
                                            try {
                                                byte[] bArrM5439Y = AbstractC0617ms.m5439Y(listM3321e0);
                                                sb.append("---- trace ----\n");
                                                try {
                                                    StringBuilder sb2 = new StringBuilder();
                                                    StringBuilder sb3 = new StringBuilder();
                                                    int length3 = bArrM5439Y.length;
                                                    int i7 = 0;
                                                    while (true) {
                                                        b62Var = f8746e;
                                                        if (i7 >= length3) {
                                                            break;
                                                        }
                                                        byte[] bArr = bArrM5439Y;
                                                        int i8 = bArr[i7] & 255;
                                                        file = filesDir;
                                                        if ((32 > i8 || i8 >= 127) && i8 != 9) {
                                                            if (sb3.length() >= 4 && !b62Var.m977d(sb3)) {
                                                                sb2.append((CharSequence) sb3);
                                                                sb2.append('\n');
                                                            }
                                                            sb3.setLength(0);
                                                        } else {
                                                            try {
                                                                sb3.append((char) i8);
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                            }
                                                        }
                                                        i7++;
                                                        bArrM5439Y = bArr;
                                                        filesDir = file;
                                                        i2 = 0;
                                                        th = th;
                                                        throw th;
                                                    }
                                                    file = filesDir;
                                                    if (sb3.length() >= 4 && !b62Var.m977d(sb3)) {
                                                        sb2.append((CharSequence) sb3);
                                                        sb2.append('\n');
                                                    }
                                                    i2 = 0;
                                                    try {
                                                        sb3.setLength(0);
                                                        sb.append(sb2.toString());
                                                        try {
                                                            traceInputStream.close();
                                                        } catch (Throwable unused) {
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        th = th;
                                                        throw th;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    file = filesDir;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                file = filesDir;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            file = filesDir;
                                        }
                                    } else {
                                        file = filesDir;
                                    }
                                } catch (Throwable unused2) {
                                }
                                filesDir = file;
                                m5722T(filesDir, jSONObject, str, sb.toString(), applicationExitInfoM853d.getTimestamp(), applicationExitInfoM853d.getPid());
                            }
                            file3.delete();
                            i = 6;
                        }
                    } catch (Throwable unused3) {
                        file3.delete();
                    }
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
        int length4 = fileArr.length;
        while (i2 < length4) {
            File file4 = fileArr[i2];
            if (file4.exists() && file4.lastModified() < jCurrentTimeMillis) {
                file4.delete();
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m5733j(Thread thread, Throwable th, JSONObject jSONObject) {
        Runtime runtime = Runtime.getRuntime();
        Throwable th2 = (Throwable) se2.m7265X(se2.m7264W(new C0488ja(13), th));
        StringBuilder sb = new StringBuilder("Exception: ");
        sb.append(th.getClass().getName());
        sb.append(": ");
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        sb.append(message);
        sb.append('\n');
        if (th2 != th) {
            sb.append("Root cause: ");
            sb.append(th2.getClass().getName());
            sb.append(": ");
            String message2 = th2.getMessage();
            sb.append(message2 != null ? message2 : "");
            sb.append('\n');
        }
        if (thread != null) {
            sb.append("Thread: ");
            sb.append(thread.getName());
            sb.append('\n');
        }
        long jOptLong = jSONObject != null ? jSONObject.optLong("startedAt") : 0L;
        if (jOptLong > 0) {
            sb.append("Ran for: ");
            sb.append((System.currentTimeMillis() - jOptLong) / 1000);
            sb.append(" s before the crash\n");
        }
        sb.append("Device: ");
        sb.append(Build.MANUFACTURER);
        sb.append(' ');
        sb.append(Build.MODEL);
        sb.append(", Android ");
        sb.append(Build.VERSION.RELEASE);
        sb.append(" (SDK ");
        sb.append(Build.VERSION.SDK_INT);
        sb.append("), ABI ");
        String[] strArr = Build.SUPPORTED_ABIS;
        strArr.getClass();
        String str = strArr.length == 0 ? null : strArr[0];
        if (str == null) {
            str = "?";
        }
        sb.append(str);
        sb.append("\nMemory: heap ");
        sb.append((runtime.totalMemory() - runtime.freeMemory()) >> 20);
        sb.append(" / ");
        sb.append(runtime.maxMemory() >> 20);
        sb.append(" MB, threads ");
        sb.append(Thread.activeCount());
        sb.append('\n');
        return sb.toString();
    }

    /* JADX INFO: renamed from: k */
    public static File m5734k(File file, String str) {
        File file2 = new File(m5709G(file), str);
        file2.mkdirs();
        return file2;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m5735l(File file) {
        file.getClass();
        return m5716N(file).optBoolean("floatingIcon", false);
    }

    /* JADX INFO: renamed from: m */
    public static void m5736m(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (m5729f(context)) {
            new Thread(new RunnableC0339f7(context, 1)).start();
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m5737n(File file, String str) {
        JSONObject jSONObject;
        file.getClass();
        try {
            m5707E(file);
            if (m5730g(file)) {
                int iMyPid = Process.myPid();
                File file2 = new File(m5734k(file, "launch"), str != null ? str.concat(".json") : "_last.json");
                try {
                    jSONObject = file2.isFile() ? new JSONObject(yl0.m8885Z(file2)) : new JSONObject();
                } catch (Throwable unused) {
                    jSONObject = new JSONObject();
                }
                if (str != null) {
                    jSONObject.put("packageName", str);
                }
                jSONObject.put("pid", iMyPid).put("startedAt", System.currentTimeMillis());
                File file3 = new File(m5734k(file, "active"), iMyPid + ".json");
                String string = jSONObject.toString();
                string.getClass();
                yl0.m8886a0(file3, string);
                f8743b = jSONObject;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (defaultUncaughtExceptionHandler instanceof C0404gz) {
                    return;
                }
                Thread.setDefaultUncaughtExceptionHandler(new C0404gz(file, defaultUncaughtExceptionHandler));
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m5738o(Context context) {
        String string;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                string = Application.getProcessName();
            } else {
                String strM8885Z = yl0.m8885Z(new File("/proc/self/cmdline"));
                int length = strM8885Z.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = strM8885Z.charAt(!z ? i : length) == 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                string = strM8885Z.subSequence(i, length + 1).toString();
            }
            return mb1.m5298b(string, context.getPackageName());
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m5739p(String str) {
        HashMap map = f8765x;
        synchronized (map) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = (Long) map.get(str);
            if (l != null && jCurrentTimeMillis - l.longValue() < 30000) {
                return true;
            }
            if (map.size() > 200) {
                map.clear();
            }
            map.put(str, Long.valueOf(jCurrentTimeMillis));
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    public static String m5740q(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1240244679:
                return !str.equals("google") ? "Errors" : "Google related (sign-in, accounts, launch)";
            case 3237038:
                return !str.equals("info") ? "Errors" : "Info";
            case 95458899:
                return !str.equals("debug") ? "Errors" : "Debug";
            case 351107458:
                return !str.equals("verbose") ? "Errors" : "Verbose (everything else)";
            case 498091095:
                return !str.equals("warnings") ? "Errors" : "Warnings";
            default:
                return "Errors";
        }
    }

    /* JADX INFO: renamed from: r */
    public static String m5741r(Set set) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : f8751j) {
            if (set.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strM5431Q = AbstractC0617ms.m5431Q(arrayList, " + ", null, null, new C0488ja(12), 30);
        return strM5431Q.length() == 0 ? "Errors" : strM5431Q;
    }

    /* JADX INFO: renamed from: s */
    public static void m5742s(Context context, String str, String str2, Throwable th) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        m5707E(filesDir);
        m5721S(filesDir, str, str2, th);
    }

    /* JADX INFO: renamed from: t */
    public static List m5743t(File file) {
        return AbstractC0654ns.m5682E(new File(m5709G(file), "errors.old.log"), new File(m5709G(file), "errors.log"));
    }

    /* JADX INFO: renamed from: u */
    public static Set m5744u(File file) {
        file.getClass();
        JSONObject jSONObjectM5716N = m5716N(file);
        List list = f8751j;
        String strOptString = jSONObjectM5716N.optString("logLevels", AbstractC0617ms.m5431Q(list, ",", null, null, null, 62));
        strOptString.getClass();
        int i = 0;
        List listM269X = al2.m269X(strOptString, new char[]{','});
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM269X, 10));
        Iterator it = listM269X.iterator();
        while (it.hasNext()) {
            arrayList.add(al2.m275d0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (list.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        Set setM5445e0 = AbstractC0617ms.m5445e0(arrayList2);
        return setM5445e0.isEmpty() ? AbstractC0617ms.m5445e0(list) : setM5445e0;
    }

    /* JADX INFO: renamed from: v */
    public static String m5745v(File file) {
        return m5703A(file) + "|" + AbstractC0617ms.m5431Q(m5744u(file), ",", null, null, null, 62) + "|" + m5719Q(file) + "|" + m5716N(file).optBoolean("tagExclude", false);
    }

    /* JADX INFO: renamed from: w */
    public static C0441hz m5746w(Context context) {
        Long l;
        int i;
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        List listM5743t = m5743t(filesDir);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM5743t) {
            if (((File) obj).isFile()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream((File) obj2), AbstractC0077bo.f1357a), 8192);
                try {
                    i = 0;
                    for (String str : new C0401gw(new C0417hb(bufferedReader, 2))) {
                        if (il2.m4153G(str, "=== CRASH", false) || al2.m253H(str, "FATAL EXCEPTION", false)) {
                            i++;
                            if (i < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                            i = 0;
                            i3 += i;
                        }
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ho3.m3799c(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable unused) {
                i = 0;
            }
            i3 += i;
        }
        int size2 = arrayList.size();
        long length = 0;
        while (i2 < size2) {
            Object obj3 = arrayList.get(i2);
            i2++;
            length += ((File) obj3).length();
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Long lValueOf = Long.valueOf(((File) it.next()).lastModified());
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((File) it.next()).lastModified());
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        long jLongValue = l != null ? l.longValue() : 0L;
        C0441hz c0441hz = new C0441hz();
        c0441hz.f5291a = length;
        c0441hz.f5292b = jLongValue;
        c0441hz.f5293c = i3;
        return c0441hz;
    }

    /* JADX INFO: renamed from: x */
    public static String m5747x(Context context) {
        va3 va3VarM1721e;
        String str;
        String strM5431Q;
        String strM6877d;
        File filesDir = context.getFilesDir();
        try {
            va3VarM1721e = FirebaseAuth.getInstance().m1721e();
        } catch (Throwable unused) {
            va3VarM1721e = null;
        }
        StringBuilder sb = new StringBuilder("Aadil Virtual log\nCreated: ");
        sb.append(new Date());
        sb.append("\nLog level: ");
        filesDir.getClass();
        sb.append(m5741r(m5744u(filesDir)));
        sb.append(m5703A(filesDir) ? "" : " (logging is OFF)");
        sb.append("\nAuto crash reports: ");
        sb.append(m5730g(filesDir) ? "on" : "off");
        sb.append("\nApp: ");
        sb.append(m5724a(context));
        sb.append("\nUser: ");
        sb.append(va3VarM1721e == null ? "(not signed in)" : m5705C(va3VarM1721e.f13240b.f4868f));
        sb.append(" (");
        if (va3VarM1721e == null || (str = va3VarM1721e.f13240b.f4863a) == null) {
            str = "-";
        }
        sb.append(str);
        sb.append(")\nDevice: ");
        sb.append(Build.MANUFACTURER);
        sb.append(' ');
        sb.append(Build.MODEL);
        sb.append(", Android ");
        sb.append(Build.VERSION.RELEASE);
        sb.append(" (");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(")\n");
        C0550kz c0550kzM5714L = m5714L(context);
        if (c0550kzM5714L != null) {
            sb.append("Slots: ");
            sb.append(c0550kzM5714L.f6999a);
            sb.append(" normal, ");
            sb.append(c0550kzM5714L.f7000b);
            sb.append(" developer\nGoogle services added in ");
            sb.append(c0550kzM5714L.f7001c);
            sb.append(" slot(s), account added in ");
            sb.append(c0550kzM5714L.f7002d);
            sb.append(" slot(s)\n");
            sb.append(c0550kzM5714L.f7003e);
        }
        try {
            dx2 dx2Var = dx2.f3223a;
            sb.append(dx2.m2422f(context));
        } catch (Throwable unused2) {
        }
        EngineBoot engineBoot = EngineBoot.INSTANCE;
        if (!al2.m260O(engineBoot.getError())) {
            sb.append("Engine start error: ");
            sb.append(m5712J(engineBoot.getError()));
            sb.append('\n');
        }
        RemoteLib remoteLib = RemoteLib.INSTANCE;
        if (!al2.m260O(remoteLib.getInstallError())) {
            sb.append("Engine files error: ");
            sb.append(m5712J(remoteLib.getInstallError()));
            sb.append('\n');
        }
        sb.append('\n');
        String string = sb.toString();
        synchronized (f8755n) {
            strM5431Q = AbstractC0617ms.m5431Q(m5743t(filesDir), "", null, null, new C0488ja(15), 30);
        }
        try {
            strM6877d = qz0.m6877d(strM5431Q);
        } catch (Throwable unused3) {
            strM6877d = "";
        }
        String strConcat = strM6877d.length() > 0 ? strM6877d.concat("\n") : "";
        if (al2.m260O(strM5431Q)) {
            strM5431Q = "(nothing recorded yet)\n";
        }
        return string + strConcat + ((Object) strM5431Q);
    }

    /* JADX INFO: renamed from: y */
    public static String m5748y() {
        try {
            Process processExec = Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-t", "150", "--pid=" + Process.myPid()});
            InputStream inputStream = processExec.getInputStream();
            inputStream.getClass();
            String strM8686p = xx0.m8686p(new BufferedReader(new InputStreamReader(inputStream, AbstractC0077bo.f1357a), 8192));
            processExec.destroy();
            return al2.m274c0(30000, strM8686p);
        } catch (Throwable unused) {
            return "(logcat not available)";
        }
    }

    /* JADX INFO: renamed from: z */
    public static boolean m5749z(Context context) {
        context.getClass();
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        return m5703A(filesDir);
    }
}
