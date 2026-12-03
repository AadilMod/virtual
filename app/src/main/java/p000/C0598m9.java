package p000;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.aadil.virtual.data.model.AppLinks;
import com.aadil.virtual.data.model.BasicInfo;
import com.aadil.virtual.data.model.Payments;
import com.aadil.virtual.data.model.UpdateInfo;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: renamed from: m9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0598m9 {
    public static final C0598m9 INSTANCE = new C0598m9();
    private static volatile BasicInfo basic = new BasicInfo(0, null, null, null, null, null, 63, null);
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static volatile UpdateInfo update;

    /* JADX INFO: renamed from: a */
    public static void m5269a(String str, C0782r c0782r) {
        Payments payments = null;
        try {
            OkHttpClient okHttpClientM2481c = dz0.m2481c();
            Request.Builder builder = new Request.Builder();
            builder.m5973c(str);
            builder.m5971a("Cache-Control", "no-cache");
            Request request = new Request(builder);
            okHttpClientM2481c.getClass();
            Response responseM6059c = new RealCall(okHttpClientM2481c, request).m6059c();
            try {
                if (!responseM6059c.f9333v) {
                    throw new IOException("server answered " + responseM6059c.f9321d);
                }
                Payments.Companion companion = Payments.Companion;
                ResponseBody responseBody = responseM6059c.f9324m;
                String strM5978x = responseBody != null ? responseBody.m5978x() : null;
                if (strM5978x == null) {
                    strM5978x = "";
                }
                Payments paymentsFromJson = companion.fromJson(strM5978x);
                responseM6059c.close();
                payments = paymentsFromJson;
                main.post(new RunnableC0553l1(5, payments, c0782r));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ho3.m3799c(responseM6059c, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            File file = C0661nz.f8742a;
            File file2 = C0661nz.f8742a;
            if (file2 != null) {
                C0661nz.m5721S(file2, "SERVER", "VIP plans could not be downloaded", th3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5270b(vt0 vt0Var, Task task) {
        task.getClass();
        UpdateInfo updateInfo = task.isSuccessful() ? (UpdateInfo) ((t20) task.getResult()).m7409c(UpdateInfo.class) : null;
        if (updateInfo == null) {
            updateInfo = new UpdateInfo(null, false, null, null, 15, null);
        }
        update = updateInfo;
        vt0Var.invoke(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: c */
    public static void m5271c(Payments payments, C0782r c0782r) {
        if (payments != null && payments.ready()) {
            basic.setPayments(payments);
        }
        c0782r.invoke(Boolean.valueOf(basic.getPayments().ready()));
    }

    /* JADX INFO: renamed from: d */
    public static void m5272d(C0331f c0331f, C0782r c0782r, boolean z) {
        if (z) {
            c0331f.invoke();
        } else {
            c0782r.invoke(Boolean.valueOf(basic.getPayments().ready()));
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m5273e(C0782r c0782r) {
        INSTANCE.getClass();
        String strResolve = basic.getLinks().resolve("payments.json");
        if (!al2.m260O(strResolve)) {
            return by0.m1226A("payments", new C0561l9(0, strResolve, c0782r), 23);
        }
        c0782r.invoke(Boolean.FALSE);
        return fu2.f4218a;
    }

    /* JADX INFO: renamed from: f */
    public static void m5274f(vt0 vt0Var, long j, y30 y30Var, Task task) {
        boolean zBooleanValue;
        task.getClass();
        if (!task.isSuccessful()) {
            File file = C0661nz.f8742a;
            Exception exception = task.getException();
            File file2 = C0661nz.f8742a;
            if (file2 != null) {
                C0661nz.m5721S(file2, "SERVER", "App settings could not be read from the server", exception);
            }
            vt0Var.invoke(Boolean.FALSE);
            return;
        }
        BasicInfo basicInfo = (BasicInfo) ((t20) task.getResult()).m7409c(BasicInfo.class);
        if (basicInfo == null) {
            basicInfo = new BasicInfo(0, null, null, null, null, null, 63, null);
        }
        basicInfo.setPayments(basic.getPayments());
        basic = basicInfo;
        Boolean boolUpdateRequired = NativeBridge.INSTANCE.updateRequired(basic.getVersion());
        int i = 0;
        if (boolUpdateRequired != null) {
            zBooleanValue = boolUpdateRequired.booleanValue();
        } else {
            zBooleanValue = ((long) basic.getVersion()) > j;
        }
        if (zBooleanValue) {
            y30Var.m8724c().addOnCompleteListener(new C0524k9(vt0Var, i));
        } else {
            update = null;
            vt0Var.invoke(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: g */
    public static BasicInfo m5275g() {
        return basic;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5276h() {
        return !al2.m260O(basic.getLinks().getUrl());
    }

    /* JADX INFO: renamed from: i */
    public static AppLinks m5277i() {
        return basic.getLinks();
    }

    /* JADX INFO: renamed from: j */
    public static UpdateInfo m5278j() {
        return update;
    }

    /* JADX INFO: renamed from: k */
    public static void m5279k(Context context, vt0 vt0Var) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        long jM2295I = do0.m2295I(applicationContext);
        c40.INSTANCE.getClass();
        y30 y30VarM1291b = c40.m1291b(0, new String[0]);
        y30 y30VarM1291b2 = c40.m1291b(2, new String[0]);
        if (y30VarM1291b != null && y30VarM1291b2 != null) {
            y30VarM1291b.m8724c().addOnCompleteListener(new C0487j9(vt0Var, jM2295I, y30VarM1291b2));
            return;
        }
        File file = C0661nz.f8742a;
        File file2 = C0661nz.f8742a;
        if (file2 != null) {
            C0661nz.m5721S(file2, "SERVER", "App settings not loaded: a server path is not available (native library did not answer)", null);
        }
        vt0Var.invoke(Boolean.FALSE);
    }
}
