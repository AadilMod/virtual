package p000;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.regex.Pattern;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: loaded from: classes.dex */
public abstract class yn1 {
    /* JADX INFO: renamed from: a */
    public static File m8896a(Context context, String str) {
        File file = new File(context.getApplicationContext().getFilesDir(), "mods");
        Pattern patternCompile = Pattern.compile("[^A-Za-z0-9._-]");
        patternCompile.getClass();
        str.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll("_");
        strReplaceAll.getClass();
        return new File(file, strReplaceAll);
    }

    /* JADX INFO: renamed from: b */
    public static void m8897b(Context context, String str, String str2, String str3, vt0 vt0Var) throws NoSuchAlgorithmException, IOException {
        int i;
        File fileM8896a = m8896a(context, str);
        fileM8896a.mkdirs();
        File file = new File(fileM8896a, "lib.part");
        file.delete();
        OkHttpClient okHttpClientM2481c = dz0.m2481c();
        Request.Builder builder = new Request.Builder();
        builder.m5973c(str2);
        Request request = new Request(builder);
        okHttpClientM2481c.getClass();
        Response responseM6059c = new RealCall(okHttpClientM2481c, request).m6059c();
        try {
            if (!responseM6059c.f9333v) {
                throw new IOException("Server answered " + responseM6059c.f9321d);
            }
            ResponseBody responseBody = responseM6059c.f9324m;
            if (responseBody == null) {
                throw new IOException("Empty response");
            }
            long jMo5887f = responseBody.mo5887f();
            InputStream inputStreamMo5229v = responseBody.mo5889w().mo5229v();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[65536];
                    int i2 = -1;
                    long j = 0;
                    while (true) {
                        int i3 = inputStreamMo5229v.read(bArr);
                        if (i3 < 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i3);
                        j += (long) i3;
                        if (jMo5887f > 0 && (i = (int) ((100 * j) / jMo5887f)) != i2) {
                            vt0Var.invoke("Updating mod... " + i + "%");
                            i2 = i;
                        }
                        try {
                            throw th;
                        } catch (Throwable th) {
                            ho3.m3799c(inputStreamMo5229v, th);
                            throw th;
                        }
                    }
                    fileOutputStream.close();
                    inputStreamMo5229v.close();
                    responseM6059c.close();
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr2 = new byte[65536];
                        while (true) {
                            int i4 = fileInputStream.read(bArr2);
                            if (i4 < 0) {
                                break;
                            } else {
                                messageDigest.update(bArr2, 0, i4);
                            }
                        }
                        fileInputStream.close();
                        byte[] bArrDigest = messageDigest.digest();
                        bArrDigest.getClass();
                        if (!AbstractC0380gb.m3318b0(bArrDigest, "", new lw1(5), 30).equals(str3)) {
                            file.delete();
                            qm0.m6795e("Downloaded file is corrupted. Please try again.");
                            return;
                        }
                        File file2 = new File(fileM8896a, "lib.so");
                        if (file2.exists()) {
                            file2.setWritable(true);
                            file2.delete();
                        }
                        if (!file.renameTo(file2)) {
                            qm0.m6795e("Could not save the file");
                            return;
                        }
                        file2.setReadable(true, false);
                        file2.setExecutable(true, false);
                        file2.setReadOnly();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            ho3.m3799c(fileInputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        ho3.m3799c(fileOutputStream, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                ho3.m3799c(responseM6059c, th7);
                throw th8;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3 A[Catch: all -> 0x00ad, TryCatch #4 {all -> 0x00ad, blocks: (B:4:0x0031, B:24:0x0097, B:27:0x009d, B:29:0x00a3, B:23:0x0091, B:33:0x00b0, B:35:0x00b6, B:56:0x0139, B:57:0x0140, B:7:0x0058, B:16:0x0073, B:20:0x008c, B:21:0x008f, B:9:0x0065, B:10:0x0067, B:12:0x006d, B:18:0x008a), top: B:70:0x002f, inners: #0 }] */
    /* JADX INFO: renamed from: c */
    public static y90 m8898c(Context context, String str, vt0 vt0Var) {
        Object e92Var;
        context.getClass();
        str.getClass();
        File file = new File(m8896a(context, str), "lib.so");
        boolean zIsFile = file.isFile();
        vt0Var.invoke("Checking server...");
        c40.INSTANCE.getClass();
        y30 y30VarM1291b = c40.m1291b(9, str);
        try {
            if (y30VarM1291b == null) {
                throw new IllegalStateException("Server path not available (native library did not answer)");
            }
            b40 b40Var = b40.INSTANCE;
            String lowerCase = b40.m903k(b40Var, y30VarM1291b.m8723b("sha256")).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String strM903k = b40.m903k(b40Var, y30VarM1291b.m8723b("activity"));
            if (!al2.m260O(lowerCase) && zIsFile) {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[65536];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i < 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i);
                            e92Var = new e92(th);
                            if (e92Var instanceof e92) {
                                e92Var = null;
                            }
                            if (mb1.m5298b(e92Var, lowerCase)) {
                                return new y90(file.getAbsolutePath(), false, strM903k, (String) null);
                            }
                        }
                        fileInputStream.close();
                        byte[] bArrDigest = messageDigest.digest();
                        bArrDigest.getClass();
                        e92Var = AbstractC0380gb.m3318b0(bArrDigest, "", new lw1(5), 30);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ho3.m3799c(fileInputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    e92Var = new e92(th3);
                }
                if (e92Var instanceof e92) {
                    e92Var = null;
                }
                if (mb1.m5298b(e92Var, lowerCase)) {
                    return new y90(file.getAbsolutePath(), false, strM903k, (String) null);
                }
            }
            String strM903k2 = al2.m260O(lowerCase) ? "" : b40.m903k(b40.INSTANCE, y30VarM1291b.m8723b("url"));
            if (al2.m260O(strM903k2) || al2.m260O(lowerCase)) {
                return zIsFile ? new y90(file.getAbsolutePath(), false, strM903k, (String) null) : new y90((String) null, false, strM903k, (String) null);
            }
            try {
                vt0Var.invoke("Updating mod...");
                m8897b(context, str, strM903k2, lowerCase, vt0Var);
                return new y90(file.getAbsolutePath(), true, strM903k, (String) null);
            } catch (Throwable th4) {
                File file2 = C0661nz.f8742a;
                C0661nz.m5742s(context, "DOWNLOAD", "Mod download failed for " + str + " (old copy available: " + zIsFile + ")", th4);
                if (zIsFile) {
                    return new y90(file.getAbsolutePath(), false, strM903k, (String) null);
                }
                String strM5712J = C0661nz.m5712J(th4.getMessage());
                if (al2.m260O(strM5712J)) {
                    strM5712J = "Download failed";
                }
                return new y90((String) null, false, strM903k, strM5712J);
            }
        } catch (Throwable th5) {
            File file3 = C0661nz.f8742a;
            C0661nz.m5742s(context, "SERVER", "Could not read the mod info for " + str + " (local copy available: " + zIsFile + ")", th5);
            return zIsFile ? new y90(file.getAbsolutePath(), false, "", (String) null) : new y90((String) null, false, "", "Could not reach the server. Check your connection and try again.");
        }
    }
}
