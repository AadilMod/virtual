package p000;

import android.util.Base64;
import com.aadil.virtual.helper.NativeBridge;
import java.io.File;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$3;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.RealCall;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c90 {
    public static final c90 INSTANCE = new c90();
    private static final OkHttpClient client;

    /* JADX INFO: renamed from: sa */
    private static volatile JSONObject f1618sa;
    private static volatile String token;
    private static volatile long tokenExpiry;

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        timeUnit.getClass();
        builder.f9290s = _UtilJvmKt.m6003b(15L);
        timeUnit.getClass();
        builder.f9291t = _UtilJvmKt.m6003b(30L);
        client = new OkHttpClient(builder);
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m1353a(String str) {
        String strOptString;
        String string;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray2;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject2 = new JSONObject(str).optJSONObject("queryResult");
        ArrayList arrayList = new ArrayList();
        if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("fulfillmentMessages")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                String string2 = (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("text")) == null || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("text")) == null || (strOptString2 = jSONArrayOptJSONArray2.optString(0)) == null) ? null : al2.m275d0(strOptString2).toString();
                if (string2 == null) {
                    string2 = "";
                }
                if (string2.length() > 0) {
                    arrayList.add(string2);
                }
            }
        }
        if (arrayList.isEmpty() && jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString("fulfillmentText")) != null && (string = al2.m275d0(strOptString).toString()) != null) {
            String str2 = string.length() > 0 ? string : null;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m1354b(String str, String str2) {
        Object e92Var;
        String strOptString;
        str2.getClass();
        String str3 = "";
        JSONObject jSONObject = f1618sa;
        if (jSONObject == null) {
            try {
                NativeBridge nativeBridge = NativeBridge.INSTANCE;
                String kotlinString = nativeBridge.getKotlinString(12);
                if (kotlinString == null) {
                    kotlinString = "";
                }
                String kotlinString2 = nativeBridge.getKotlinString(13);
                if (kotlinString2 == null) {
                    kotlinString2 = "";
                }
                String kotlinString3 = nativeBridge.getKotlinString(14);
                if (kotlinString3 != null) {
                    str3 = kotlinString3;
                }
                e92Var = (kotlinString.length() == 0 || kotlinString2.length() == 0 || str3.length() == 0) ? null : new JSONObject().put("client_email", kotlinString).put("private_key", il2.m4151E(kotlinString2, false, "\\n", "\n")).put("project_id", str3);
            } catch (Throwable th) {
                e92Var = new e92(th);
            }
            Throwable thM3010a = f92.m3010a(e92Var);
            if (thM3010a != null) {
                File file = C0661nz.f8742a;
                String strM3742g = hl0.m3742g("Chatbot credentials could not be loaded (", thM3010a.getClass().getSimpleName(), ")");
                File file2 = C0661nz.f8742a;
                if (file2 != null) {
                    C0661nz.m5721S(file2, "SERVER", strM3742g, null);
                }
            }
            if (e92Var instanceof e92) {
                e92Var = null;
            }
            JSONObject jSONObject2 = (JSONObject) e92Var;
            if (jSONObject2 != null) {
                f1618sa = jSONObject2;
                jSONObject = jSONObject2;
            } else {
                jSONObject = null;
            }
        }
        if (jSONObject == null) {
            return null;
        }
        int i = RequestBody.f9314a;
        String string = new JSONObject().put("queryInput", new JSONObject().put("text", new JSONObject().put("text", al2.m273b0(256, str2)).put("languageCode", "en-US"))).toString();
        string.getClass();
        b62 b62Var = MediaType.f9239c;
        RequestBody$Companion$toRequestBody$3 requestBody$Companion$toRequestBody$3M5974a = RequestBody.Companion.m5974a(string, MediaType.Companion.m5967a("application/json; charset=utf-8"));
        String strM5069j = li2.m5069j("https://dialogflow.googleapis.com/v2/projects/", jSONObject.getString("project_id"), "/agent/sessions/", str, ":detectIntent");
        Request.Builder builder = new Request.Builder();
        builder.m5973c(strM5069j);
        synchronized (this) {
            strOptString = token;
            if (strOptString == null || System.currentTimeMillis() >= tokenExpiry - 60000) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                Charset charset = AbstractC0077bo.f1357a;
                byte[] bytes = "{\"alg\":\"RS256\",\"typ\":\"JWT\"}".getBytes(charset);
                bytes.getClass();
                String strEncodeToString = Base64.encodeToString(bytes, 11);
                String string2 = new JSONObject().put("iss", jSONObject.getString("client_email")).put("scope", "https://www.googleapis.com/auth/dialogflow").put("aud", "https://oauth2.googleapis.com/token").put("iat", jCurrentTimeMillis).put("exp", jCurrentTimeMillis + 3600).toString();
                string2.getClass();
                byte[] bytes2 = string2.getBytes(charset);
                bytes2.getClass();
                String str4 = strEncodeToString + "." + Base64.encodeToString(bytes2, 11);
                String string3 = jSONObject.getString("private_key");
                string3.getClass();
                Pattern patternCompile = Pattern.compile("-----[A-Z ]+-----");
                patternCompile.getClass();
                String strReplaceAll = patternCompile.matcher(string3).replaceAll("");
                strReplaceAll.getClass();
                Pattern patternCompile2 = Pattern.compile("\\s");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("");
                strReplaceAll2.getClass();
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(strReplaceAll2, 0)));
                Signature signature = Signature.getInstance("SHA256withRSA");
                signature.initSign(privateKeyGeneratePrivate);
                byte[] bytes3 = str4.getBytes(charset);
                bytes3.getClass();
                signature.update(bytes3);
                byte[] bArrSign = signature.sign();
                FormBody.Builder builder2 = new FormBody.Builder();
                builder2.m5945a("grant_type", "urn:ietf:params:oauth:grant-type:jwt-bearer");
                bArrSign.getClass();
                builder2.m5945a("assertion", str4 + "." + Base64.encodeToString(bArrSign, 11));
                FormBody formBody = new FormBody(builder2.f9214a, builder2.f9215b);
                OkHttpClient okHttpClient = client;
                Request.Builder builder3 = new Request.Builder();
                builder3.m5973c("https://oauth2.googleapis.com/token");
                builder3.m5972b("POST", formBody);
                Request request = new Request(builder3);
                okHttpClient.getClass();
                Response responseM6059c = new RealCall(okHttpClient, request).m6059c();
                try {
                    ResponseBody responseBody = responseM6059c.f9324m;
                    String strM5978x = responseBody != null ? responseBody.m5978x() : null;
                    if (strM5978x == null) {
                        strM5978x = "";
                    }
                    JSONObject jSONObject3 = new JSONObject(strM5978x);
                    strOptString = jSONObject3.optString("access_token");
                    strOptString.getClass();
                    if (strOptString.length() == 0) {
                        throw new IllegalStateException("Could not sign in to Dialogflow");
                    }
                    token = strOptString;
                    tokenExpiry = (jSONObject3.optLong("expires_in", 3600L) * 1000) + System.currentTimeMillis();
                    responseM6059c.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        ho3.m3799c(responseM6059c, th2);
                        throw th3;
                    }
                }
            }
        }
        builder.m5971a("Authorization", "Bearer ".concat(strOptString));
        builder.m5972b("POST", requestBody$Companion$toRequestBody$3M5974a);
        Request request2 = new Request(builder);
        OkHttpClient okHttpClient2 = client;
        okHttpClient2.getClass();
        Response responseM6059c2 = new RealCall(okHttpClient2, request2).m6059c();
        try {
            ResponseBody responseBody2 = responseM6059c2.f9324m;
            String strM5978x2 = responseBody2 != null ? responseBody2.m5978x() : null;
            if (strM5978x2 == null) {
                strM5978x2 = "";
            }
            if (responseM6059c2.f9333v) {
                INSTANCE.getClass();
                ArrayList arrayListM1353a = m1353a(strM5978x2);
                responseM6059c2.close();
                return arrayListM1353a;
            }
            throw new IllegalStateException("Dialogflow error " + responseM6059c2.f9321d);
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                ho3.m3799c(responseM6059c2, th4);
                throw th5;
            }
        }
    }
}
