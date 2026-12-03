package p000;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.data.C0116a;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.zip.Adler32;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public class s31 implements t31, w51, sr1, OnCompleteListener, fc3 {

    /* JADX INFO: renamed from: e */
    public static s31 f11799e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11800a;

    /* JADX INFO: renamed from: b */
    public Object f11801b;

    /* JADX INFO: renamed from: c */
    public Object f11802c;

    /* JADX INFO: renamed from: d */
    public Object f11803d;

    public s31(dj1 dj1Var, View view) {
        this.f11800a = 10;
        int i = Build.VERSION.SDK_INT;
        this.f11801b = i >= 34 ? new gj1() : i >= 33 ? new ej1() : null;
        this.f11802c = dj1Var;
        this.f11803d = view;
    }

    /* JADX INFO: renamed from: F */
    public static Method m7170F(Class cls, String str, Class[] clsArr) {
        if (cls != null) {
            try {
                if ((cls.getModifiers() & 1) == 0) {
                    return m7170F(cls.getSuperclass(), str, clsArr);
                }
                Method method = cls.getMethod(str, clsArr);
                try {
                    if ((method.getModifiers() & 1) != 0) {
                        return method;
                    }
                } catch (NoSuchMethodException unused) {
                    return method;
                }
            } catch (NoSuchMethodException unused2) {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public static s31 m7171L(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new s31(21, context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    /* JADX INFO: renamed from: Y */
    public static void m7172Y(HashMap map) {
        if (!"websocket".equals(map.get("upgrade"))) {
            throw new k13("connection failed: missing header field in server handshake: Upgrade");
        }
        if (!"upgrade".equals(map.get("connection"))) {
            throw new k13("connection failed: missing header field in server handshake: Connection");
        }
    }

    /* JADX INFO: renamed from: Z */
    public static void m7173Z(String str) {
        int i = Integer.parseInt(str.substring(9, 12));
        if (i == 407) {
            throw new k13("connection failed: proxy authentication not supported");
        }
        if (i == 404) {
            throw new k13("connection failed: 404 not found");
        }
        if (i != 101) {
            throw new k13(hl0.m3740e(i, "connection failed: unknown status code "));
        }
    }

    /* JADX INFO: renamed from: k */
    public static Object m7174k(Task task) throws IOException {
        try {
            return Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e2);
        }
    }

    /* JADX INFO: renamed from: A */
    public Method m7175A(Class cls) {
        Class cls2;
        Method methodM7170F = m7170F(cls, (String) this.f11802c, (Class[]) this.f11803d);
        if (methodM7170F == null || (cls2 = (Class) this.f11801b) == null || cls2.isAssignableFrom(methodM7170F.getReturnType())) {
            return methodM7170F;
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public Object m7176B(te0 te0Var) {
        int i = 0;
        while (true) {
            Object[][] objArr = (Object[][]) this.f11803d;
            if (i >= objArr.length) {
                return te0Var.f12360c;
            }
            Object[] objArr2 = objArr[i];
            if (te0Var == objArr2[0]) {
                return objArr2[1];
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: C */
    public HashMap m7177C(v82 v82Var, int i) {
        HashMap map = new HashMap();
        C1021xf c1021xf = new C1021xf();
        s31 s31VarM5840g = ((ob2) this.f11801b).m5840g("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND largest_batch_id > ?");
        s31VarM5840g.m7203m((String) this.f11803d, mb1.m5304h(v82Var), Integer.valueOf(i));
        Cursor cursorM7194V = s31VarM5840g.m7194V();
        while (cursorM7194V.moveToNext()) {
            try {
                m7187O(c1021xf, map, cursorM7194V);
            } catch (Throwable th) {
                if (cursorM7194V != null) {
                    try {
                        cursorM7194V.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        cursorM7194V.close();
        c1021xf.m8540a();
        return map;
    }

    /* JADX INFO: renamed from: D */
    public HashMap m7178D(TreeSet treeSet) {
        iw2.m4271v(treeSet.comparator() == null, "getOverlays() requires natural order", new Object[0]);
        HashMap map = new HashMap();
        C1021xf c1021xf = new C1021xf();
        v82 v82VarM4440s = v82.f13205b;
        ArrayList arrayList = new ArrayList();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jb0 jb0Var = (jb0) it.next();
            if (!v82VarM4440s.equals(jb0Var.m4440s())) {
                m7188P(map, c1021xf, v82VarM4440s, arrayList);
                v82VarM4440s = jb0Var.m4440s();
                arrayList.clear();
            }
            arrayList.add(jb0Var.f6106a.m7281u());
        }
        m7188P(map, c1021xf, v82VarM4440s, arrayList);
        c1021xf.m8540a();
        return map;
    }

    /* JADX INFO: renamed from: E */
    public iw1 m7179E() {
        s31 s31Var = (s31) this.f11802c;
        C1067yo c1067yo = (C1067yo) this.f11801b;
        if (s31Var == null) {
            return c1067yo != null ? new iw1(c1067yo) : iw1.f5843d;
        }
        mb1.m5311s(c1067yo != null);
        return s31Var.m7179E().m4221d(c1067yo);
    }

    /* JADX INFO: renamed from: G */
    public void m7180G() {
        ((ks0) this.f11801b).runOnUiThread(new ez0(this, 1));
    }

    /* JADX INFO: renamed from: H */
    public Object m7181H(SSLSocket sSLSocket, Object... objArr) {
        Method methodM7175A = m7175A(sSLSocket.getClass());
        if (methodM7175A == null) {
            throw new AssertionError("Method " + ((String) this.f11802c) + " not supported for object " + sSLSocket);
        }
        try {
            return methodM7175A.invoke(sSLSocket, objArr);
        } catch (IllegalAccessException e) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodM7175A);
            assertionError.initCause(e);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: I */
    public void m7182I(SSLSocket sSLSocket, Object... objArr) {
        try {
            Method methodM7175A = m7175A(sSLSocket.getClass());
            if (methodM7175A == null) {
                return;
            }
            try {
                methodM7175A.invoke(sSLSocket, objArr);
            } catch (IllegalAccessException unused) {
            }
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: J */
    public Object m7183J(SSLSocket sSLSocket, Object... objArr) {
        try {
            return m7181H(sSLSocket, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: K */
    public boolean m7184K() {
        return li2.m5079t(((ug1) this.f11801b).f12785b) <= 0;
    }

    /* JADX INFO: renamed from: M */
    public List m7185M(u30 u30Var) {
        do2 do2Var = (do2) this.f11803d;
        yr1 yr1Var = do2Var.f3098g;
        py2 py2Var = (py2) this.f11801b;
        if (u30Var == null) {
            t22 t22Var = py2Var.f10589a;
            qo2 qo2Var = (qo2) this.f11802c;
            return qo2Var != null ? (List) yr1Var.m8922a(new un2(do2Var, qo2Var, 2)) : (List) yr1Var.m8922a(new un2(do2Var, t22Var.f12212a, 1));
        }
        do2Var.f3099h.m7197a0("Listen at " + py2Var.f10589a.f12212a + " failed: " + u30Var.toString());
        return do2Var.m2337j(py2Var.f10589a, null, u30Var, false);
    }

    /* JADX INFO: renamed from: N */
    public void m7186N(String str, String str2, String str3, String str4) throws IOException {
        hm0 hm0Var = (hm0) this.f11802c;
        if (str2 == null || str3 == null) {
            qm0.m6795e("FIS auth token or FIS ID is empty");
            return;
        }
        hm0Var.m3763b();
        vn0 vn0Var = hm0Var.f5068c;
        String str5 = vn0Var.f13465h;
        hm0Var.m3763b();
        String str6 = vn0Var.f13458a;
        if (str5 == null) {
            qm0.m6795e("Project ID or API Key is missing");
            return;
        }
        StringBuilder sbM5074o = li2.m5074o("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/");
        sbM5074o.append(Uri.encode(str));
        sbM5074o.append(":");
        sbM5074o.append(str4);
        URL url = new URL(sbM5074o.toString());
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            url.toString();
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("x-goog-api-key", str6);
        httpURLConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
        httpURLConnection.setDoOutput(false);
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException unused) {
                }
                try {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                } catch (IOException unused2) {
                }
                httpURLConnection.disconnect();
                if (responseCode >= 200 && responseCode < 300) {
                    Log.isLoggable("FirebaseMessaging", 3);
                    return;
                }
                if (responseCode == 404 || responseCode == 403) {
                    Log.isLoggable("FirebaseMessaging", 3);
                    qm0.m6795e(hl0.m3743h("Topic ", str4, " failed: ", responseMessage));
                } else {
                    if (responseCode >= 500) {
                        qm0.m6795e("INTERNAL_SERVER_ERROR");
                        return;
                    }
                    throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                }
            } catch (Throwable th) {
                try {
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                } catch (IOException unused3) {
                }
                try {
                    InputStream errorStream2 = httpURLConnection.getErrorStream();
                    if (errorStream2 != null) {
                        errorStream2.close();
                    }
                } catch (IOException unused4) {
                }
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (IOException e) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m7187O(C1021xf c1021xf, Map map, Cursor cursor) {
        bb2 bb2Var = new bb2(this, cursor.getBlob(0), cursor.getInt(1), map, 0);
        if (cursor.isFirst() && cursor.isLast()) {
            bb2Var.run();
        } else {
            c1021xf.m8541b(bb2Var);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m7188P(HashMap map, C1021xf c1021xf, v82 v82Var, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        C0482j4 c0482j4 = new C0482j4((ob2) this.f11801b, "SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id IN (", Arrays.asList((String) this.f11803d, mb1.m5304h(v82Var)), arrayList, ")");
        while (((Iterator) c0482j4.f5992f).hasNext()) {
            Cursor cursorM7194V = c0482j4.m4360r().m7194V();
            while (cursorM7194V.moveToNext()) {
                try {
                    m7187O(c1021xf, map, cursorM7194V);
                } catch (Throwable th) {
                    if (cursorM7194V == null) {
                        throw th;
                    }
                    try {
                        cursorM7194V.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            cursorM7194V.close();
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m7189Q() {
        ((TypedArray) this.f11802c).recycle();
    }

    /* JADX INFO: renamed from: R */
    public void m7190R(int i) {
        ((ob2) this.f11801b).m5835b("DELETE FROM document_overlays WHERE uid = ? AND largest_batch_id = ?", (String) this.f11803d, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: S */
    public void m7191S(int i, HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            jb0 jb0Var = (jb0) entry.getKey();
            np1 np1Var = (np1) entry.getValue();
            if (np1Var == null) {
                Locale locale = Locale.US;
                throw new NullPointerException("null value for key: " + jb0Var);
            }
            String strM4439q = jb0Var.m4439q();
            v82 v82Var = jb0Var.f6106a;
            ((ob2) this.f11801b).m5835b("INSERT OR REPLACE INTO document_overlays (uid, collection_group, collection_path, document_id, largest_batch_id, overlay_mutation) VALUES (?, ?, ?, ?, ?, ?)", (String) this.f11803d, strM4439q, mb1.m5304h((v82) v82Var.m7284x()), v82Var.m7281u(), Integer.valueOf(i), ((x30) ((C0777qv) this.f11802c).f11180b).m8460i(np1Var).m6880d());
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0110  */
    /* JADX WARN: Code duplicated, block: B:30:0x0116  */
    /* JADX WARN: Code duplicated, block: B:33:0x0122  */
    /* JADX WARN: Code duplicated, block: B:36:0x012d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0148  */
    /* JADX WARN: Code duplicated, block: B:42:0x017b  */
    /* JADX INFO: renamed from: T */
    public void m7192T(C0104cf c0104cf, int i, boolean z) {
        long j;
        JobInfo.Builder builder;
        Set set;
        boolean z2;
        PersistableBundle persistableBundle;
        Object[] objArr;
        fb2 fb2Var = (fb2) this.f11802c;
        Context context = (Context) this.f11801b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = c0104cf.f1676a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        nz1 nz1Var = c0104cf.f1678c;
        adler32.update(byteBufferAllocate.putInt(rz1.m7151a(nz1Var)).array());
        byte[] bArr = c0104cf.f1677b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i2 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i2 < i) {
                        break;
                    }
                    ay0.m751h("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", c0104cf);
                    return;
                }
            }
        }
        Cursor cursorRawQuery = fb2Var.m3026f().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(rz1.m7151a(nz1Var))});
        try {
            long jValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            Long l = jValueOf;
            long jLongValue = l.longValue();
            if (z) {
                j = jLongValue;
                boolean z3 = ((Boolean) fb2Var.m3027w(new cb2(fb2Var, c0104cf, 0))).booleanValue();
                C1057ye c1057ye = (C1057ye) this.f11803d;
                builder = new JobInfo.Builder(value, componentName);
                nz1 nz1Var2 = c0104cf.f1678c;
                boolean z4 = z3;
                long j2 = j;
                builder.setMinimumLatency(c1057ye.m8821a(nz1Var2, j2, i, z4));
                set = ((C1094ze) c1057ye.f14916b.get(nz1Var2)).f15414c;
                if (set.contains(dd2.f2948a)) {
                    builder.setRequiredNetworkType(2);
                    z2 = true;
                } else {
                    z2 = true;
                    builder.setRequiredNetworkType(1);
                }
                if (set.contains(dd2.f2950c)) {
                    builder.setRequiresCharging(z2);
                }
                if (set.contains(dd2.f2949b)) {
                    builder.setRequiresDeviceIdle(z2);
                }
                persistableBundle = new PersistableBundle();
                persistableBundle.putInt("attemptNumber", i);
                persistableBundle.putString("backendName", str);
                persistableBundle.putInt("priority", rz1.m7151a(nz1Var));
                if (bArr != null) {
                    persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
                }
                builder.setExtras(persistableBundle);
                objArr = new Object[]{c0104cf, Integer.valueOf(value), Long.valueOf(((C1057ye) this.f11803d).m8821a(c0104cf.f1678c, j2, i, z4)), l, Integer.valueOf(i)};
                if (Log.isLoggable(ay0.m756n("JobInfoScheduler"), 3)) {
                    String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr);
                }
                jobScheduler.schedule(builder.build());
            }
            j = jLongValue;
            C1057ye c1057ye2 = (C1057ye) this.f11803d;
            builder = new JobInfo.Builder(value, componentName);
            nz1 nz1Var3 = c0104cf.f1678c;
            boolean z5 = z3;
            long j3 = j;
            builder.setMinimumLatency(c1057ye2.m8821a(nz1Var3, j3, i, z5));
            set = ((C1094ze) c1057ye2.f14916b.get(nz1Var3)).f15414c;
            if (set.contains(dd2.f2948a)) {
                builder.setRequiredNetworkType(2);
                z2 = true;
            } else {
                z2 = true;
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(dd2.f2950c)) {
                builder.setRequiresCharging(z2);
            }
            if (set.contains(dd2.f2949b)) {
                builder.setRequiresDeviceIdle(z2);
            }
            persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", rz1.m7151a(nz1Var));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            objArr = new Object[]{c0104cf, Integer.valueOf(value), Long.valueOf(((C1057ye) this.f11803d).m8821a(c0104cf.f1678c, j3, i, z5)), l, Integer.valueOf(i)};
            if (Log.isLoggable(ay0.m756n("JobInfoScheduler"), 3)) {
                String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr);
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: U */
    public void m7193U(String str, String str2, String str3) {
        ((ks0) this.f11801b).runOnUiThread(new f01(this, str3, str, str2));
    }

    /* JADX INFO: renamed from: V */
    public Cursor m7194V() {
        String str = (String) this.f11802c;
        nb2 nb2Var = (nb2) this.f11803d;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f11801b;
        return nb2Var != null ? sQLiteDatabase.rawQueryWithFactory(nb2Var, str, null, null) : sQLiteDatabase.rawQuery(str, null);
    }

    /* JADX INFO: renamed from: W */
    public s31 m7195W(iw1 iw1Var) {
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        while (true) {
            ft2 ft2Var = (ft2) this.f11803d;
            if (c1067yoM4226v == null) {
                return this;
            }
            s31 s31Var = new s31(c1067yoM4226v, this, ft2Var.f4211a.containsKey(c1067yoM4226v) ? (ft2) ft2Var.f4211a.get(c1067yoM4226v) : new ft2(), 23);
            iw1Var = iw1Var.m4228y();
            c1067yoM4226v = iw1Var.m4226v();
            this = s31Var;
        }
    }

    /* JADX INFO: renamed from: X */
    public String m7196X(String str, Object... objArr) {
        String str2 = (String) this.f11803d;
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        return str2 == null ? str : li2.m5068i(str2, " - ", str);
    }

    @Override // p000.t31
    /* JADX INFO: renamed from: a */
    public Bitmap mo5786a(BitmapFactory.Options options) throws Throwable {
        boolean zMo5787b;
        FileDescriptor fileDescriptor = ((C0116a) this.f11803d).m1493a().getFileDescriptor();
        Bitmap bitmap = null;
        if (Build.VERSION.SDK_INT == 34 && yx0.m8960a(options)) {
            try {
                zMo5787b = mo5787b();
                Log.isLoggable("GlideBitmapFactory", 2);
            } catch (IOException unused) {
                Log.isLoggable("GlideBitmapFactory", 2);
                zMo5787b = false;
            }
            if (zMo5787b) {
                f40.m2925d("", options.inPreferredConfig == Bitmap.Config.HARDWARE);
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                try {
                    Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    if (bitmapDecodeFileDescriptor == null) {
                        if (bitmapDecodeFileDescriptor != null) {
                            bitmapDecodeFileDescriptor.recycle();
                        }
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        return null;
                    }
                    try {
                        Bitmap bitmapM4682r = k61.m4682r(bitmapDecodeFileDescriptor);
                        bitmapDecodeFileDescriptor.recycle();
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        return bitmapM4682r;
                    } catch (Throwable th) {
                        th = th;
                        bitmap = bitmapDecodeFileDescriptor;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
    }

    /* JADX INFO: renamed from: a0 */
    public void m7197a0(String str) {
        String strM7196X = m7196X(str, new Object[0]);
        ug1 ug1Var = (ug1) this.f11801b;
        String str2 = (String) this.f11802c;
        System.currentTimeMillis();
        ug1Var.m7700l(str2, 3, strM7196X);
    }

    @Override // p000.t31
    /* JADX INFO: renamed from: b */
    public boolean mo5787b() throws Throwable {
        List list = (List) this.f11802c;
        C0116a c0116a = (C0116a) this.f11803d;
        cw1 cw1Var = (cw1) this.f11801b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            q31 q31Var = (q31) list.get(i);
            p42 p42Var = null;
            try {
                p42 p42Var2 = new p42(new FileInputStream(c0116a.m1493a().getFileDescriptor()), cw1Var);
                try {
                    boolean zMo224b = q31Var.mo224b(p42Var2, cw1Var);
                    p42Var2.m6416g();
                    c0116a.m1493a();
                    if (zMo224b) {
                        return true;
                    }
                } catch (Throwable th) {
                    th = th;
                    p42Var = p42Var2;
                    if (p42Var != null) {
                        p42Var.m6416g();
                    }
                    c0116a.m1493a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return false;
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: c */
    public ClipDescription mo7198c() {
        return (ClipDescription) this.f11802c;
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: d */
    public Object mo7199d() {
        return null;
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: e */
    public Uri mo7200e() {
        return (Uri) this.f11801b;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0037 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0037 A[SYNTHETIC] */
    @Override // p000.sr1
    /* JADX INFO: renamed from: f */
    public zp1 mo2723f(e51 e51Var, zp1 zp1Var, boolean z) {
        int iCompare;
        int iCompare2;
        rr1 rr1VarM2845r = (rr1) this.f11803d;
        if (rr1VarM2845r == null) {
            rr1VarM2845r = ((ev1) this.f11802c).m2845r();
        }
        sy2 sy2Var = (sy2) this.f11801b;
        o51 o51Var = (o51) sy2Var.f12165c;
        C0363fv c0363fvM3163t = ((C0363fv) o51Var.f8859b).m3163t((iw1) sy2Var.f12164b);
        rr1<zp1> rr1VarM3164v = c0363fvM3163t.m3164v(iw1.f5843d);
        zp1 zp1Var2 = null;
        if (rr1VarM3164v != null) {
            for (zp1 zp1Var3 : rr1VarM3164v) {
                if (z) {
                    iCompare = e51Var.compare(zp1Var, zp1Var3);
                } else {
                    iCompare = e51Var.compare(zp1Var3, zp1Var);
                }
                if (iCompare <= 0) {
                    if (zp1Var2 == null) {
                        if (z) {
                            iCompare2 = e51Var.compare(zp1Var2, zp1Var3);
                        } else {
                            iCompare2 = e51Var.compare(zp1Var3, zp1Var2);
                        }
                        if (iCompare2 < 0) {
                        }
                    }
                    zp1Var2 = zp1Var3;
                }
            }
        } else if (rr1VarM2845r != null) {
            rr1VarM3164v = c0363fvM3163t.m3162q(rr1VarM2845r);
            while (r3.hasNext()) {
                if (z) {
                    iCompare = e51Var.compare(zp1Var, zp1Var3);
                } else {
                    iCompare = e51Var.compare(zp1Var3, zp1Var);
                }
                if (iCompare <= 0) {
                    if (zp1Var2 == null) {
                        if (z) {
                            iCompare2 = e51Var.compare(zp1Var2, zp1Var3);
                        } else {
                            iCompare2 = e51Var.compare(zp1Var3, zp1Var2);
                        }
                        if (iCompare2 < 0) {
                        }
                    }
                    zp1Var2 = zp1Var3;
                }
            }
        }
        return zp1Var2;
    }

    @Override // p000.t31
    /* JADX INFO: renamed from: h */
    public int mo5789h() throws Throwable {
        List list = (List) this.f11802c;
        C0116a c0116a = (C0116a) this.f11803d;
        cw1 cw1Var = (cw1) this.f11801b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            q31 q31Var = (q31) list.get(i);
            p42 p42Var = null;
            try {
                p42 p42Var2 = new p42(new FileInputStream(c0116a.m1493a().getFileDescriptor()), cw1Var);
                try {
                    int iMo227e = q31Var.mo227e(p42Var2, cw1Var);
                    p42Var2.m6416g();
                    c0116a.m1493a();
                    if (iMo227e != -1) {
                        return iMo227e;
                    }
                } catch (Throwable th) {
                    th = th;
                    p42Var = p42Var2;
                    if (p42Var != null) {
                        p42Var.m6416g();
                    }
                    c0116a.m1493a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return -1;
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: j */
    public Uri mo7202j() {
        return (Uri) this.f11803d;
    }

    @Override // p000.fc3
    /* JADX INFO: renamed from: l */
    public void mo821l(cc3 cc3Var) {
        tc3 tc3Var = (tc3) cc3Var;
        pc3 pc3Var = new pc3(tc3Var.f12344b, tc3Var.f12343a, Long.valueOf(tc3Var.f12345c));
        sy2 sy2Var = (sy2) this.f11801b;
        ((z42) this.f11803d).m9067r(pc3Var, null, "password", Boolean.FALSE, null, sy2Var, this);
    }

    /* JADX INFO: renamed from: m */
    public void m7203m(Object... objArr) {
        this.f11803d = new nb2(objArr);
    }

    @Override // p000.t31
    /* JADX INFO: renamed from: n */
    public ImageHeaderParser$ImageType mo5792n() throws Throwable {
        List list = (List) this.f11802c;
        C0116a c0116a = (C0116a) this.f11803d;
        cw1 cw1Var = (cw1) this.f11801b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            q31 q31Var = (q31) list.get(i);
            p42 p42Var = null;
            try {
                p42 p42Var2 = new p42(new FileInputStream(c0116a.m1493a().getFileDescriptor()), cw1Var);
                try {
                    ImageHeaderParser$ImageType imageHeaderParser$ImageTypeMo225c = q31Var.mo225c(p42Var2);
                    p42Var2.m6416g();
                    c0116a.m1493a();
                    if (imageHeaderParser$ImageTypeMo225c != ImageHeaderParser$ImageType.UNKNOWN) {
                        return imageHeaderParser$ImageTypeMo225c;
                    }
                } catch (Throwable th) {
                    th = th;
                    p42Var = p42Var2;
                    if (p42Var != null) {
                        p42Var.m6416g();
                    }
                    c0116a.m1493a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    /* JADX INFO: renamed from: o */
    public re1 m7204o() {
        return new re1((List) this.f11802c, (C0490jc) this.f11801b, this.f11803d);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public /* synthetic */ void onComplete(Task task) {
        va2 va2Var = (va2) this.f11801b;
        String str = (String) this.f11802c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f11803d;
        ah2 ah2Var = va2Var.f13232a;
        synchronized (ah2Var) {
            ah2Var.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    /* JADX INFO: renamed from: p */
    public void m7205p(String str, Throwable th, Object... objArr) {
        if (m7184K()) {
            String strM7196X = m7196X(str, objArr);
            if (th != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(strM7196X);
                sb.append("\n");
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                sb.append(stringWriter.toString());
                strM7196X = sb.toString();
            }
            ug1 ug1Var = (ug1) this.f11801b;
            String str2 = (String) this.f11802c;
            System.currentTimeMillis();
            ug1Var.m7700l(str2, 1, strM7196X);
        }
    }

    /* JADX INFO: renamed from: q */
    public C0834se m7206q(byte[] bArr, int i) {
        try {
            return new C0834se(i, ((x30) ((C0777qv) this.f11802c).f11180b).m8458d(a43.m67N(bArr)));
        } catch (f81 e) {
            iw2.m4262l("Overlay failed to parse: %s", e);
            throw null;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m7207r(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.f11801b;
        y02 y02Var = new y02(byteArrayOutputStream, map, (HashMap) this.f11802c, (vs1) this.f11803d);
        if (obj == null) {
            return;
        }
        vs1 vs1Var = (vs1) map.get(obj.getClass());
        if (vs1Var != null) {
            vs1Var.mo144a(obj, y02Var);
            return;
        }
        throw new vf0("No encoder for " + obj.getClass());
    }

    /* JADX INFO: renamed from: s */
    public void m7208s(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(m7196X(str, new Object[0]));
        sb.append("\n");
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        sb.append(stringWriter.toString());
        String string = sb.toString();
        ug1 ug1Var = (ug1) this.f11801b;
        String str2 = (String) this.f11802c;
        System.currentTimeMillis();
        ug1Var.m7700l(str2, 4, string);
    }

    /* JADX INFO: renamed from: t */
    public int m7209t(InterfaceC1075yw interfaceC1075yw) {
        Cursor cursorM7194V = m7194V();
        int i = 0;
        while (cursorM7194V.moveToNext()) {
            try {
                i++;
                interfaceC1075yw.accept(cursorM7194V);
            } catch (Throwable th) {
                if (cursorM7194V != null) {
                    try {
                        cursorM7194V.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        cursorM7194V.close();
        return i;
    }

    public String toString() {
        switch (this.f11800a) {
            case 5:
                y90 y90VarM8980u = yx0.m8980u(this);
                y90VarM8980u.m8760d((List) this.f11802c, "addrs");
                y90VarM8980u.m8760d((C0490jc) this.f11801b, "attrs");
                y90VarM8980u.m8760d(Arrays.deepToString((Object[][]) this.f11803d), "customOptions");
                return y90VarM8980u.toString();
            case 23:
                C1067yo c1067yo = (C1067yo) this.f11801b;
                StringBuilder sbM5073n = li2.m5073n("", c1067yo == null ? "<anon>" : c1067yo.f15063a, "\n");
                sbM5073n.append(((ft2) this.f11803d).m3149a("\t"));
                return sbM5073n.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m7210u(k72 k72Var, boolean z) {
        if (z) {
            k72Var.f6657a.m4989b(this);
        }
        for (Object obj : ((ft2) this.f11803d).f4211a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            new s31((C1067yo) entry.getKey(), this, (ft2) entry.getValue(), 23).m7210u(k72Var, true);
        }
    }

    /* JADX INFO: renamed from: v */
    public ColorStateList m7211v(int i) {
        int resourceId;
        ColorStateList colorStateListM1248m;
        TypedArray typedArray = (TypedArray) this.f11802c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListM1248m = by0.m1248m((Context) this.f11801b, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListM1248m;
    }

    /* JADX INFO: renamed from: w */
    public Drawable m7212w(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f11802c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : xk1.m8590h((Context) this.f11801b, resourceId);
    }

    /* JADX INFO: renamed from: x */
    public Drawable m7213x(int i) {
        int resourceId;
        Drawable drawableM7662e;
        if (!((TypedArray) this.f11802c).hasValue(i) || (resourceId = ((TypedArray) this.f11802c).getResourceId(i, 0)) == 0) {
            return null;
        }
        C0902u7 c0902u7M7646a = C0902u7.m7646a();
        Context context = (Context) this.f11801b;
        synchronized (c0902u7M7646a) {
            drawableM7662e = c0902u7M7646a.f12683a.m7662e(context, resourceId, true);
        }
        return drawableM7662e;
    }

    /* JADX INFO: renamed from: y */
    public Typeface m7214y(int i, int i2, C0791r8 c0791r8) {
        int resourceId = ((TypedArray) this.f11802c).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f11803d) == null) {
            this.f11803d = new TypedValue();
        }
        Context context = (Context) this.f11801b;
        TypedValue typedValue = (TypedValue) this.f11803d;
        ThreadLocal threadLocal = z82.f15309a;
        if (context.isRestricted()) {
            return null;
        }
        return z82.m9085a(context, resourceId, typedValue, i2, c0791r8, true, false);
    }

    /* JADX INFO: renamed from: z */
    public byte[] m7215z() {
        HashMap map = (HashMap) this.f11803d;
        URI uri = (URI) this.f11801b;
        String path = uri.getPath();
        String query = uri.getQuery();
        StringBuilder sb = new StringBuilder();
        sb.append(path);
        sb.append(query == null ? "" : "?".concat(query));
        String string = sb.toString();
        String host = uri.getHost();
        if (uri.getPort() != -1) {
            host = host + ":" + uri.getPort();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Host", host);
        linkedHashMap.put("Upgrade", "websocket");
        linkedHashMap.put("Connection", "Upgrade");
        linkedHashMap.put("Sec-WebSocket-Version", "13");
        linkedHashMap.put("Sec-WebSocket-Key", (String) this.f11802c);
        for (String str : map.keySet()) {
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, (String) map.get(str));
            }
        }
        String strM3742g = hl0.m3742g("GET ", string, " HTTP/1.1\r\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM3742g);
        String str2 = new String();
        for (String str3 : linkedHashMap.keySet()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str2);
            sb3.append(str3);
            sb3.append(": ");
            str2 = li2.m5071l(sb3, (String) linkedHashMap.get(str3), "\r\n");
        }
        sb2.append(str2);
        byte[] bytes = sb2.toString().concat("\r\n").getBytes(Charset.defaultCharset());
        byte[] bArr = new byte[bytes.length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        return bArr;
    }

    @Override // p000.fc3
    public void zza(String str) {
        ((C0865t7) this.f11802c).zza(str);
    }

    @Override // p000.t31
    /* JADX INFO: renamed from: g */
    public void mo5788g() {
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: i */
    public void mo7201i() {
    }

    public /* synthetic */ s31(int i, Object obj, Object obj2) {
        this.f11800a = i;
        this.f11801b = obj;
        this.f11802c = obj2;
    }

    public /* synthetic */ s31(Object obj, Object obj2, Object obj3, int i) {
        this.f11800a = i;
        this.f11801b = obj;
        this.f11802c = obj2;
        this.f11803d = obj3;
    }

    public s31(z42 z42Var, sy2 sy2Var, C0865t7 c0865t7) {
        this.f11800a = 29;
        this.f11801b = sy2Var;
        this.f11802c = c0865t7;
        Objects.requireNonNull(z42Var);
        this.f11803d = z42Var;
    }

    public s31(ks0 ks0Var, String str) {
        this.f11800a = 4;
        str.getClass();
        this.f11801b = ks0Var;
        this.f11802c = str;
    }

    public s31(ob2 ob2Var, C0777qv c0777qv, vv2 vv2Var) {
        this.f11800a = 18;
        this.f11801b = ob2Var;
        this.f11802c = c0777qv;
        String str = vv2Var.f13561a;
        this.f11803d = str == null ? "" : str;
    }

    public /* synthetic */ s31(int i) {
        this.f11800a = i;
    }

    public s31(Runnable runnable) {
        this.f11800a = 11;
        this.f11802c = new CopyOnWriteArrayList();
        this.f11803d = new HashMap();
        this.f11801b = runnable;
    }

    public s31(Context context, LocationManager locationManager) {
        this.f11800a = 24;
        this.f11803d = new t92();
        this.f11801b = context;
        this.f11802c = locationManager;
    }

    public s31(hm0 hm0Var, FirebaseMessaging firebaseMessaging, mn0 mn0Var) {
        this.f11800a = 22;
        this.f11801b = mn0Var;
        this.f11802c = hm0Var;
        this.f11803d = firebaseMessaging;
    }

    public s31(do2 do2Var, py2 py2Var) {
        this.f11800a = 20;
        this.f11803d = do2Var;
        this.f11801b = py2Var;
        this.f11802c = do2Var.m2338k(py2Var.f10589a);
    }

    public s31(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, cw1 cw1Var) {
        this.f11800a = 0;
        f40.m2929f(cw1Var, "Argument must not be null");
        this.f11801b = cw1Var;
        f40.m2929f(arrayList, "Argument must not be null");
        this.f11802c = arrayList;
        this.f11803d = new C0116a(parcelFileDescriptor);
    }

    public s31(zs1 zs1Var, mk0 mk0Var, List list) {
        this.f11800a = 25;
        this.f11801b = zs1Var;
        this.f11803d = mk0Var;
        this.f11802c = list;
    }

    public s31(List list, C0490jc c0490jc, Object[][] objArr) {
        this.f11800a = 5;
        wx0.m8388l(list, "addresses are not set");
        this.f11802c = list;
        wx0.m8388l(c0490jc, "attrs");
        this.f11801b = c0490jc;
        wx0.m8388l(objArr, "customOptions");
        this.f11803d = objArr;
    }
}
