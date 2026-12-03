package p000;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ln0 implements mn0 {

    /* JADX INFO: renamed from: m */
    public static final Object f7350m = new Object();

    /* JADX INFO: renamed from: a */
    public final hm0 f7351a;

    /* JADX INFO: renamed from: b */
    public final jn0 f7352b;

    /* JADX INFO: renamed from: c */
    public final ev1 f7353c;

    /* JADX INFO: renamed from: d */
    public final ow2 f7354d;

    /* JADX INFO: renamed from: e */
    public final fb1 f7355e;

    /* JADX INFO: renamed from: f */
    public final q32 f7356f;

    /* JADX INFO: renamed from: g */
    public final Object f7357g;

    /* JADX INFO: renamed from: h */
    public final ExecutorService f7358h;

    /* JADX INFO: renamed from: i */
    public final ve2 f7359i;

    /* JADX INFO: renamed from: j */
    public String f7360j;

    /* JADX INFO: renamed from: k */
    public final HashSet f7361k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f7362l;

    static {
        new AtomicInteger(1);
    }

    public ln0(hm0 hm0Var, d12 d12Var, ExecutorService executorService, ve2 ve2Var) {
        hm0Var.m3763b();
        jn0 jn0Var = new jn0(hm0Var.f5066a, d12Var);
        int i = 2;
        ev1 ev1Var = new ev1(hm0Var, i);
        if (eh1.f3499b == null) {
            eh1.f3499b = new eh1(12);
        }
        eh1 eh1Var = eh1.f3499b;
        if (ow2.f10011c == null) {
            ow2.f10011c = new ow2(eh1Var);
        }
        ow2 ow2Var = ow2.f10011c;
        fb1 fb1Var = new fb1(new C0776qu(hm0Var, i));
        q32 q32Var = new q32();
        this.f7357g = new Object();
        this.f7361k = new HashSet();
        this.f7362l = new ArrayList();
        this.f7351a = hm0Var;
        this.f7352b = jn0Var;
        this.f7353c = ev1Var;
        this.f7354d = ow2Var;
        this.f7355e = fb1Var;
        this.f7356f = q32Var;
        this.f7358h = executorService;
        this.f7359i = ve2Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m5104a() {
        C0946ve c0946veM2824H;
        int i;
        synchronized (f7350m) {
            try {
                hm0 hm0Var = this.f7351a;
                hm0Var.m3763b();
                C0097c8 c0097c8M1319c = C0097c8.m1319c(hm0Var.f5066a);
                try {
                    c0946veM2824H = this.f7353c.m2824H();
                    int i2 = c0946veM2824H.f13329b;
                    i = 1;
                    if (i2 == 2 || i2 == 1) {
                        String strM5109f = m5109f(c0946veM2824H);
                        ev1 ev1Var = this.f7353c;
                        C0909ue c0909ueM7978a = c0946veM2824H.m7978a();
                        c0909ueM7978a.f12752a = strM5109f;
                        c0909ueM7978a.f12753b = 3;
                        c0946veM2824H = c0909ueM7978a.m7684a();
                        ev1Var.m2818B(c0946veM2824H);
                    }
                    if (c0097c8M1319c != null) {
                        c0097c8M1319c.m1348z();
                    }
                } catch (Throwable th) {
                    if (c0097c8M1319c != null) {
                        c0097c8M1319c.m1348z();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m5112i(c0946veM2824H);
        this.f7359i.execute(new kn0(this, i));
    }

    /* JADX INFO: renamed from: b */
    public final C0946ve m5105b(C0946ve c0946ve) throws nn0 {
        int i;
        C0068bf c0068bf;
        C0068bf c0068bfM4547f;
        jn0 jn0Var = this.f7352b;
        hm0 hm0Var = this.f7351a;
        hm0Var.m3763b();
        String str = hm0Var.f5068c.f13458a;
        String str2 = c0946ve.f13328a;
        hm0 hm0Var2 = this.f7351a;
        hm0Var2.m3763b();
        String str3 = hm0Var2.f5068c.f13465h;
        String str4 = c0946ve.f13331d;
        w72 w72Var = jn0Var.f6278c;
        if (!w72Var.m8153a()) {
            throw new nn0("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlM4543a = jn0.m4543a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i2 = 0;
        while (true) {
            if (i2 > 1) {
                throw new nn0("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM4551c = jn0Var.m4551c(urlM4543a, str);
            try {
                try {
                    httpURLConnectionM4551c.setRequestMethod("POST");
                    httpURLConnectionM4551c.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionM4551c.setDoOutput(true);
                    jn0.m4549h(httpURLConnectionM4551c);
                    int responseCode = httpURLConnectionM4551c.getResponseCode();
                    w72Var.m8154b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        c0068bfM4547f = jn0.m4547f(httpURLConnectionM4551c);
                        httpURLConnectionM4551c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    jn0.m4544b(httpURLConnectionM4551c, null, str, str3);
                    i = i2;
                    try {
                        if (responseCode == 401 || responseCode == 404) {
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            c0068bf = new C0068bf(null, 0L, 3);
                        } else {
                            if (responseCode == 429) {
                                throw new nn0("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                if (((byte) (0 | 1)) != 1) {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                                c0068bf = new C0068bf(null, 0L, 2);
                            }
                            httpURLConnectionM4551c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            i2 = i + 1;
                        }
                        httpURLConnectionM4551c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        c0068bfM4547f = c0068bf;
                        break;
                    } catch (IOException | AssertionError unused) {
                    }
                } catch (Throwable th) {
                    httpURLConnectionM4551c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused2) {
                i = i2;
            }
        }
        int iM5079t = li2.m5079t(c0068bfM4547f.f1260c);
        if (iM5079t == 0) {
            String str5 = c0068bfM4547f.f1258a;
            long j = c0068bfM4547f.f1259b;
            this.f7354d.f10012a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            C0909ue c0909ueM7978a = c0946ve.m7978a();
            c0909ueM7978a.f12754c = str5;
            c0909ueM7978a.f12756e = j;
            byte b = (byte) (c0909ueM7978a.f12759h | 1);
            c0909ueM7978a.f12757f = jCurrentTimeMillis;
            c0909ueM7978a.f12759h = (byte) (b | 2);
            return c0909ueM7978a.m7684a();
        }
        if (iM5079t == 1) {
            C0909ue c0909ueM7978a2 = c0946ve.m7978a();
            c0909ueM7978a2.f12758g = "BAD CONFIG";
            c0909ueM7978a2.f12753b = 5;
            return c0909ueM7978a2.m7684a();
        }
        if (iM5079t != 2) {
            throw new nn0("Firebase Installations Service is unavailable. Please try again later.");
        }
        synchronized (this) {
            this.f7360j = null;
        }
        C0909ue c0909ueM7978a3 = c0946ve.m7978a();
        c0909ueM7978a3.f12753b = 2;
        return c0909ueM7978a3.m7684a();
    }

    /* JADX INFO: renamed from: c */
    public final Task m5106c() {
        String str;
        m5108e();
        synchronized (this) {
            str = this.f7360j;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ax0 ax0Var = new ax0(taskCompletionSource);
        synchronized (this.f7357g) {
            this.f7362l.add(ax0Var);
        }
        Task task = taskCompletionSource.getTask();
        this.f7358h.execute(new kn0(this, 0));
        return task;
    }

    /* JADX INFO: renamed from: d */
    public final Task m5107d() {
        m5108e();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        pw0 pw0Var = new pw0(this.f7354d, taskCompletionSource);
        synchronized (this.f7357g) {
            this.f7362l.add(pw0Var);
        }
        Task task = taskCompletionSource.getTask();
        this.f7358h.execute(new kn0(this, 2));
        return task;
    }

    /* JADX INFO: renamed from: e */
    public final void m5108e() {
        hm0 hm0Var = this.f7351a;
        hm0Var.m3763b();
        do0.m2305h(hm0Var.f5068c.f13459b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        hm0Var.m3763b();
        do0.m2305h(hm0Var.f5068c.f13465h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        hm0Var.m3763b();
        do0.m2305h(hm0Var.f5068c.f13458a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        hm0Var.m3763b();
        String str = hm0Var.f5068c.f13459b;
        Pattern pattern = ow2.f10010b;
        do0.m2301d("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        hm0Var.m3763b();
        do0.m2301d("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", ow2.f10010b.matcher(hm0Var.f5068c.f13458a).matches());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX INFO: renamed from: f */
    public final String m5109f(C0946ve c0946ve) {
        y81 y81Var;
        String strEncodeToString;
        String str;
        String str2;
        PublicKey publicKeyGeneratePublic;
        hm0 hm0Var = this.f7351a;
        hm0Var.m3763b();
        String str3 = hm0Var.f5067b;
        boolean zEquals = str3.equals("CHIME_ANDROID_SDK");
        q32 q32Var = this.f7356f;
        if (!zEquals) {
            hm0Var.m3763b();
            if ("[DEFAULT]".equals(str3)) {
                if (c0946ve.f13329b == 1) {
                    y81Var = ((l31) this.f7355e.get()).f7049a;
                    strEncodeToString = null;
                    str = (String) y81Var.m8758b(l31.f7047d, null);
                    if (str != null) {
                        strEncodeToString = str;
                    } else {
                        str2 = (String) y81Var.m8758b(l31.f7046c, null);
                        if (str2 != null) {
                            try {
                                publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 8)));
                            } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
                                Log.w("ContentValues", "Invalid key stored " + e);
                                publicKeyGeneratePublic = null;
                            }
                            if (publicKeyGeneratePublic != null) {
                                try {
                                    byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                                    bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
                                    strEncodeToString = Base64.encodeToString(bArrDigest, 0, 8, 11);
                                } catch (NoSuchAlgorithmException unused) {
                                    Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                                }
                            }
                        }
                    }
                    if (TextUtils.isEmpty(strEncodeToString)) {
                        return strEncodeToString;
                    }
                    q32Var.getClass();
                    return q32.m6636a();
                }
            }
        } else if (c0946ve.f13329b == 1) {
            y81Var = ((l31) this.f7355e.get()).f7049a;
            strEncodeToString = null;
            str = (String) y81Var.m8758b(l31.f7047d, null);
            if (str != null) {
                strEncodeToString = str;
            } else {
                str2 = (String) y81Var.m8758b(l31.f7046c, null);
                if (str2 != null) {
                    publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 8)));
                    if (publicKeyGeneratePublic != null) {
                        byte[] bArrDigest2 = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                        bArrDigest2[0] = (byte) (((bArrDigest2[0] & 15) + 112) & 255);
                        strEncodeToString = Base64.encodeToString(bArrDigest2, 0, 8, 11);
                    }
                }
            }
            if (TextUtils.isEmpty(strEncodeToString)) {
                return strEncodeToString;
            }
            q32Var.getClass();
            return q32.m6636a();
        }
        q32Var.getClass();
        return q32.m6636a();
    }

    /* JADX INFO: renamed from: g */
    public final C0946ve m5110g(C0946ve c0946ve) throws nn0 {
        C0529ke c0529keM4546e;
        String str = c0946ve.f13328a;
        String string = null;
        if (str != null && str.length() == 11) {
            l31 l31Var = (l31) this.f7355e.get();
            l31Var.getClass();
            for (String str2 : l31.f7048e) {
                String str3 = (String) l31Var.f7049a.m8758b(new zy1(hl0.m3743h("|T|", l31Var.f7050b, "|", str2)), null);
                if (str3 != null && !str3.isEmpty()) {
                    if (!str3.startsWith("{")) {
                        string = str3;
                        break;
                    }
                    try {
                        string = new JSONObject(str3).getString("token");
                        break;
                    } catch (JSONException unused) {
                        break;
                    }
                }
            }
        }
        hm0 hm0Var = this.f7351a;
        hm0Var.m3763b();
        String str4 = hm0Var.f5068c.f13458a;
        hm0Var.m3763b();
        String str5 = hm0Var.f5068c.f13465h;
        hm0Var.m3763b();
        String str6 = hm0Var.f5068c.f13459b;
        jn0 jn0Var = this.f7352b;
        w72 w72Var = jn0Var.f6278c;
        if (!w72Var.m8153a()) {
            throw new nn0("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlM4543a = jn0.m4543a("projects/" + str5 + "/installations");
        int i = 0;
        while (true) {
            if (i > 1) {
                throw new nn0("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM4551c = jn0Var.m4551c(urlM4543a, str4);
            try {
                try {
                    httpURLConnectionM4551c.setRequestMethod("POST");
                    httpURLConnectionM4551c.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionM4551c.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    jn0.m4548g(httpURLConnectionM4551c, str, str6);
                    int responseCode = httpURLConnectionM4551c.getResponseCode();
                    w72Var.m8154b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        c0529keM4546e = jn0.m4546e(httpURLConnectionM4551c);
                        httpURLConnectionM4551c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    jn0.m4544b(httpURLConnectionM4551c, str6, str4, str5);
                    if (responseCode == 429) {
                        throw new nn0("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        C0529ke c0529ke = new C0529ke(null, null, null, null, 2);
                        httpURLConnectionM4551c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        c0529keM4546e = c0529ke;
                        break;
                    }
                    httpURLConnectionM4551c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i++;
                } catch (Throwable th) {
                    httpURLConnectionM4551c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused2) {
            }
        }
        int iM5079t = li2.m5079t(c0529keM4546e.f6750e);
        if (iM5079t != 0) {
            if (iM5079t != 1) {
                throw new nn0("Firebase Installations Service is unavailable. Please try again later.");
            }
            C0909ue c0909ueM7978a = c0946ve.m7978a();
            c0909ueM7978a.f12758g = "BAD CONFIG";
            c0909ueM7978a.f12753b = 5;
            return c0909ueM7978a.m7684a();
        }
        String str7 = c0529keM4546e.f6747b;
        String str8 = c0529keM4546e.f6748c;
        this.f7354d.f10012a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        C0068bf c0068bf = c0529keM4546e.f6749d;
        String str9 = c0068bf.f1258a;
        long j = c0068bf.f1259b;
        C0909ue c0909ueM7978a2 = c0946ve.m7978a();
        c0909ueM7978a2.f12752a = str7;
        c0909ueM7978a2.f12753b = 4;
        c0909ueM7978a2.f12754c = str9;
        c0909ueM7978a2.f12755d = str8;
        c0909ueM7978a2.f12756e = j;
        byte b = (byte) (c0909ueM7978a2.f12759h | 1);
        c0909ueM7978a2.f12757f = jCurrentTimeMillis;
        c0909ueM7978a2.f12759h = (byte) (b | 2);
        return c0909ueM7978a2.m7684a();
    }

    /* JADX INFO: renamed from: h */
    public final void m5111h(Exception exc) {
        synchronized (this.f7357g) {
            try {
                Iterator it = this.f7362l.iterator();
                while (it.hasNext()) {
                    if (((vj2) it.next()).mo743a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5112i(C0946ve c0946ve) {
        synchronized (this.f7357g) {
            try {
                Iterator it = this.f7362l.iterator();
                while (it.hasNext()) {
                    if (((vj2) it.next()).mo744b(c0946ve)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
