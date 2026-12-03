package p000;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: loaded from: classes.dex */
public abstract class dz0 {

    /* JADX INFO: renamed from: a */
    public static final List f3262a = AbstractC0654ns.m5682E(new ht2("gsf", "com.google.android.gsf", "Google Services Framework"), new ht2("gms", "com.google.android.gms", "Google Play services"), new ht2("store", "com.android.vending", "Play Store"));

    /* JADX INFO: renamed from: b */
    public static final io2 f3263b = new io2(new C0294e(15));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX INFO: renamed from: a */
    public static ArrayList m2479a(Context context, vt0 vt0Var) throws NoSuchAlgorithmException, IOException {
        ArrayList arrayListM2480b;
        cz0 cz0Var;
        Context context2;
        Response response;
        Throwable th;
        Response response2;
        InputStream inputStream;
        Throwable th2;
        int i;
        Object obj;
        String str = "SERVER";
        Context applicationContext = context.getApplicationContext();
        vt0Var.invoke("Checking Google services files...");
        ?? r4 = 0;
        try {
            arrayListM2480b = m2480b();
        } catch (Throwable th3) {
            File file = C0661nz.f8742a;
            applicationContext.getClass();
            C0661nz.m5742s(applicationContext, "SERVER", "Could not read the Google services download info", th3);
            arrayListM2480b = null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f3262a.iterator();
        while (it.hasNext()) {
            ht2 ht2Var = (ht2) it.next();
            String str2 = ht2Var.f5222a;
            String str3 = ht2Var.f5223b;
            String str4 = ht2Var.f5224c;
            applicationContext.getClass();
            File file2 = new File(applicationContext.getApplicationContext().getFilesDir(), "gservices");
            file2.mkdirs();
            File file3 = new File(file2, str2.concat(".apk"));
            if (arrayListM2480b != null) {
                int size = arrayListM2480b.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        obj = r4;
                        break;
                    }
                    obj = arrayListM2480b.get(i2);
                    i2++;
                } while (!((cz0) obj).f2793a.equals(str2));
                cz0Var = (cz0) obj;
            } else {
                cz0Var = r4;
            }
            if (cz0Var == 0) {
                String string = applicationContext.getApplicationContext().getSharedPreferences("gfiles", 0).getString("sha_".concat(str2), r4);
                if (string == null || !file3.exists() || file3.length() != applicationContext.getApplicationContext().getSharedPreferences("gfiles", 0).getLong("len_".concat(str2), -1L)) {
                    qm0.m6795e("Could not read the download links. Check your connection and try again.");
                    return r4;
                }
                arrayList.add(new wv1(new cz0(str2, str3, str4, "", string), file3));
            } else {
                String str5 = cz0Var.f2796d;
                if (al2.m260O(str5)) {
                    qm0.m6795e(str4.concat(" is not set up on the server yet"));
                    return null;
                }
                ArrayList arrayList2 = arrayListM2480b;
                Iterator it2 = it;
                if (!mb1.m5298b(applicationContext.getApplicationContext().getSharedPreferences("gfiles", 0).getString("sha_".concat(str2), null), str5) || !file3.exists() || file3.length() != applicationContext.getApplicationContext().getSharedPreferences("gfiles", 0).getLong("len_".concat(str2), -1L)) {
                    try {
                        String str6 = cz0Var.f2793a;
                        String str7 = cz0Var.f2794b;
                        String str8 = cz0Var.f2795c;
                        b40 b40Var = b40.INSTANCE;
                        c40.INSTANCE.getClass();
                        y30 y30VarM1291b = c40.m1291b(8, new String[0]);
                        if (y30VarM1291b != null) {
                            String strM903k = b40.m903k(b40Var, y30VarM1291b.m8723b(str6).m8723b("url"));
                            cz0 cz0Var2 = new cz0(str6, str7, str8, strM903k, str5);
                            if (al2.m260O(strM903k)) {
                                qm0.m6795e(str4.concat(" is not set up on the server yet"));
                                return null;
                            }
                            File file4 = new File(file3.getParentFile(), file3.getName() + ".part");
                            file4.delete();
                            vt0Var.invoke("Downloading " + str8 + "...");
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                            try {
                                OkHttpClient okHttpClientM2481c = m2481c();
                                String str9 = str;
                                Request.Builder builder = new Request.Builder();
                                builder.m5973c(strM903k);
                                Request request = new Request(builder);
                                okHttpClientM2481c.getClass();
                                Response responseM6059c = new RealCall(okHttpClientM2481c, request).m6059c();
                                try {
                                    if (responseM6059c.f9333v) {
                                        try {
                                            ResponseBody responseBody = responseM6059c.f9324m;
                                            if (responseBody == null) {
                                                throw new IOException(str8 + ": empty response");
                                            }
                                            long jMo5887f = responseBody.mo5887f();
                                            InputStream inputStreamMo5229v = responseBody.mo5889w().mo5229v();
                                            try {
                                                FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                                context2 = applicationContext;
                                                try {
                                                    byte[] bArr = new byte[65536];
                                                    response2 = responseM6059c;
                                                    long j = 0;
                                                    int i3 = -1;
                                                    ArrayList arrayList3 = arrayList;
                                                    while (true) {
                                                        try {
                                                            int i4 = inputStreamMo5229v.read(bArr);
                                                            if (i4 < 0) {
                                                                break;
                                                            }
                                                            inputStream = inputStreamMo5229v;
                                                            try {
                                                                fileOutputStream.write(bArr, 0, i4);
                                                                messageDigest.update(bArr, 0, i4);
                                                                MessageDigest messageDigest2 = messageDigest;
                                                                j += (long) i4;
                                                                if (jMo5887f > 0 && (i = (int) ((100 * j) / jMo5887f)) != i3) {
                                                                    vt0Var.invoke("Downloading " + str8 + "... " + i + "%");
                                                                    i3 = i;
                                                                }
                                                                inputStreamMo5229v = inputStream;
                                                                messageDigest = messageDigest2;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                th2 = th;
                                                                try {
                                                                    throw th2;
                                                                } catch (Throwable th5) {
                                                                    ho3.m3799c(fileOutputStream, th2);
                                                                    throw th5;
                                                                }
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            inputStream = inputStreamMo5229v;
                                                            th2 = th;
                                                            throw th2;
                                                        }
                                                    }
                                                    inputStream = inputStreamMo5229v;
                                                    MessageDigest messageDigest3 = messageDigest;
                                                    try {
                                                        fileOutputStream.close();
                                                        try {
                                                            inputStream.close();
                                                            try {
                                                                response2.close();
                                                                byte[] bArrDigest = messageDigest3.digest();
                                                                bArrDigest.getClass();
                                                                String strM3318b0 = AbstractC0380gb.m3318b0(bArrDigest, "", new C0488ja(19), 30);
                                                                String lowerCase = cz0Var2.f2796d.toLowerCase(Locale.ROOT);
                                                                lowerCase.getClass();
                                                                if (!strM3318b0.equals(lowerCase)) {
                                                                    throw new IOException(str8 + ": file is corrupted (sha256 mismatch). Try again.");
                                                                }
                                                                file3.delete();
                                                                if (!file4.renameTo(file3)) {
                                                                    throw new IOException(str8 + ": could not save the file");
                                                                }
                                                                context2.getApplicationContext().getSharedPreferences("gfiles", 0).edit().putString("sha_" + str6, strM3318b0).putLong("len_" + str6, file3.length()).apply();
                                                                arrayList3.add(new wv1(cz0Var2, file3));
                                                                arrayList = arrayList3;
                                                                str = str9;
                                                                applicationContext = context2;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                file4.delete();
                                                                File file5 = C0661nz.f8742a;
                                                                C0661nz.m5742s(context2, "DOWNLOAD", str8.concat(" download failed"), th);
                                                                if (th instanceof IOException) {
                                                                    qm0.m6795e(C0661nz.m5712J(th.getMessage()));
                                                                    return null;
                                                                }
                                                                throw new IOException(str8 + ": " + th.getClass().getSimpleName() + " " + C0661nz.m5712J(th.getMessage()));
                                                            }
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            th = th;
                                                            response = response2;
                                                            throw th;
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        Throwable th10 = th;
                                                        try {
                                                            throw th10;
                                                        } catch (Throwable th11) {
                                                            ho3.m3799c(inputStream, th10);
                                                            throw th11;
                                                        }
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    response2 = responseM6059c;
                                                }
                                            } catch (Throwable th13) {
                                                th = th13;
                                                response2 = responseM6059c;
                                                context2 = applicationContext;
                                                inputStream = inputStreamMo5229v;
                                            }
                                        } catch (Throwable th14) {
                                            th = th14;
                                            response2 = responseM6059c;
                                            context2 = applicationContext;
                                        }
                                        th = th;
                                        response = response2;
                                        try {
                                            throw th;
                                        } catch (Throwable th15) {
                                            ho3.m3799c(response, th);
                                            throw th15;
                                        }
                                    }
                                    context2 = applicationContext;
                                    try {
                                        response = responseM6059c;
                                        try {
                                            throw new IOException(str8 + ": server answered " + response.f9321d);
                                        } catch (Throwable th16) {
                                            th = th16;
                                            th = th;
                                            throw th;
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        response = responseM6059c;
                                    }
                                } catch (Throwable th18) {
                                    th = th18;
                                    response = responseM6059c;
                                    context2 = applicationContext;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                context2 = applicationContext;
                            }
                        } else {
                            try {
                                throw new IOException("Server path not available (native library did not answer)");
                            } catch (Throwable th20) {
                                th = th20;
                            }
                        }
                    } catch (Throwable th21) {
                        th = th21;
                    }
                    File file6 = C0661nz.f8742a;
                    C0661nz.m5742s(applicationContext, str, hl0.m3742g("Could not read the ", str4, " download link"), th);
                    qm0.m6795e("Could not read the download links. Check your connection and try again.");
                    return null;
                }
                arrayList.add(new wv1(cz0Var, file3));
                arrayListM2480b = arrayList2;
                it = it2;
                r4 = 0;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m2480b() throws IOException {
        List<ht2> list = f3262a;
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(list, 10));
        for (ht2 ht2Var : list) {
            String str = ht2Var.f5222a;
            String str2 = ht2Var.f5223b;
            String str3 = ht2Var.f5224c;
            b40 b40Var = b40.INSTANCE;
            c40.INSTANCE.getClass();
            y30 y30VarM1291b = c40.m1291b(8, new String[0]);
            if (y30VarM1291b == null) {
                qm0.m6795e("Server path not available (native library did not answer)");
                return null;
            }
            String lowerCase = b40.m903k(b40Var, y30VarM1291b.m8723b(str).m8723b("sha256")).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(new cz0(str, str2, str3, "", lowerCase));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static OkHttpClient m2481c() {
        return (OkHttpClient) f3263b.m4182a();
    }

    /* JADX INFO: renamed from: d */
    public static void m2482d(Context context, String str, String str2) {
        context.getApplicationContext().getSharedPreferences("gfiles", 0).edit().putString("installed_".concat(str), str2).apply();
    }
}
