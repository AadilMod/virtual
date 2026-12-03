package p000;

import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$3;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.RealCall;
import org.json.JSONObject;

/* JADX INFO: renamed from: jo */
/* JADX INFO: loaded from: classes.dex */
public final class C0502jo {
    private static final OkHttpClient client;
    public static final C0502jo INSTANCE = new C0502jo();
    private static final Handler main = new Handler(Looper.getMainLooper());

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        timeUnit.getClass();
        builder.f9290s = _UtilJvmKt.m6003b(15L);
        timeUnit.getClass();
        builder.f9291t = _UtilJvmKt.m6003b(120L);
        client = new OkHttpClient(builder);
    }

    /* JADX INFO: renamed from: a */
    public static void m4554a(String str, String str2, C0613mo c0613mo) {
        Object e92Var;
        C0502jo c0502jo = INSTANCE;
        try {
            e92Var = c90.INSTANCE.m1354b(str, str2);
            if (e92Var == null) {
                C0598m9.INSTANCE.getClass();
                String string = al2.m275d0(C0598m9.m5275g().getChatbotUrl()).toString();
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    c0502jo.getClass();
                    e92Var = m4555b(string, str, str2);
                } else {
                    e92Var = null;
                }
                if (e92Var == null) {
                    throw new C0466io("The chatbot is not available right now.");
                }
            }
        } catch (Throwable th) {
            e92Var = new e92(th);
        }
        Throwable thM3010a = f92.m3010a(e92Var);
        if (thM3010a != null && !(thM3010a instanceof C0466io)) {
            File file = C0661nz.f8742a;
            String strM5069j = li2.m5069j("Chatbot request failed (", thM3010a.getClass().getSimpleName(), ": ", C0661nz.m5712J(thM3010a.getMessage()), ")");
            File file2 = C0661nz.f8742a;
            if (file2 != null) {
                C0661nz.m5721S(file2, "SERVER", strM5069j, null);
            }
        }
        main.post(new RunnableC0553l1(9, c0613mo, e92Var));
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m4555b(String str, String str2, String str3) {
        int i = RequestBody.f9314a;
        String string = new JSONObject().put("sessionId", str2).put("message", str3).toString();
        string.getClass();
        b62 b62Var = MediaType.f9239c;
        RequestBody$Companion$toRequestBody$3 requestBody$Companion$toRequestBody$3M5974a = RequestBody.Companion.m5974a(string, MediaType.Companion.m5967a("application/json; charset=utf-8"));
        Request.Builder builder = new Request.Builder();
        builder.m5973c(str);
        builder.m5972b("POST", requestBody$Companion$toRequestBody$3M5974a);
        Request request = new Request(builder);
        OkHttpClient okHttpClient = client;
        okHttpClient.getClass();
        Response responseM6059c = new RealCall(okHttpClient, request).m6059c();
        try {
            ResponseBody responseBody = responseM6059c.f9324m;
            String strM5978x = responseBody != null ? responseBody.m5978x() : null;
            if (strM5978x == null) {
                strM5978x = "";
            }
            if (responseM6059c.f9333v) {
                c90.INSTANCE.getClass();
                ArrayList arrayListM1353a = c90.m1353a(strM5978x);
                responseM6059c.close();
                return arrayListM1353a;
            }
            throw new IllegalStateException("Server error " + responseM6059c.f9321d);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ho3.m3799c(responseM6059c, th);
                throw th2;
            }
        }
    }
}
