package com.aadil.virtual.helper;

import android.content.Context;
import android.os.Build;
import com.google.firebase.auth.FirebaseAuth;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import p000.AbstractC0380gb;
import p000.C0401gw;
import p000.C0417hb;
import p000.C0661nz;
import p000.C0736ps;
import p000.C0933v1;
import p000.al2;
import p000.b40;
import p000.c40;
import p000.cy0;
import p000.dz0;
import p000.fu2;
import p000.ho3;
import p000.il2;
import p000.li2;
import p000.lw1;
import p000.mb1;
import p000.qm0;
import p000.se2;
import p000.vt0;
import p000.x62;
import p000.y62;
import p000.yl0;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteLib {
    private static final String REBIRTH_MARK = "engine_rebirth";
    public static final boolean SHOULD_LOAD_FROM_APK = false;
    public static final boolean USE_DEBUG_ENGINE = false;
    private static volatile boolean dexAdded;
    private static volatile boolean justUpdated;
    private static volatile boolean loadedAtStart;
    private static volatile boolean needsSignIn;
    public static final RemoteLib INSTANCE = new RemoteLib();
    private static volatile String installError = "";
    private static volatile String lastDetail = "";

    private RemoteLib() {
    }

    private final boolean addDexPath(Object obj, File file) throws IllegalAccessException, InvocationTargetException {
        Class<?> cls = obj.getClass();
        try {
            try {
                Method declaredMethod = cls.getDeclaredMethod("addDexPath", String.class, File.class, Boolean.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(obj, file.getAbsolutePath(), null, Boolean.FALSE);
                return true;
            } catch (NoSuchMethodException unused) {
                return false;
            }
        } catch (NoSuchMethodException unused2) {
            Method declaredMethod2 = cls.getDeclaredMethod("addDexPath", String.class, File.class);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(obj, file.getAbsolutePath(), null);
            return true;
        }
    }

    private final Object concat(Object obj, Object obj2) {
        int length = Array.getLength(obj);
        int length2 = Array.getLength(obj2);
        Class<?> componentType = obj.getClass().getComponentType();
        componentType.getClass();
        Object objNewInstance = Array.newInstance(componentType, length + length2);
        System.arraycopy(obj, 0, objNewInstance, 0, length);
        System.arraycopy(obj2, 0, objNewInstance, length, length2);
        objNewInstance.getClass();
        return objNewInstance;
    }

    private final String current(Context context) {
        try {
            String string = al2.m275d0(yl0.m8885Z(new File(root(context), "current"))).toString();
            if (al2.m260O(string)) {
                return null;
            }
            return string;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final void download(Context context, y62 y62Var, vt0 vt0Var) throws NoSuchAlgorithmException, IOException {
        int i;
        int i2;
        File fileRoot = root(context);
        fileRoot.mkdirs();
        String str = y62Var.f14754b;
        File file = new File(fileRoot, str + ".part");
        file.delete();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        vt0Var.invoke("Downloading app files...");
        OkHttpClient okHttpClientM2481c = dz0.m2481c();
        Request.Builder builder = new Request.Builder();
        builder.m5973c(y62Var.f14753a);
        Request request = new Request(builder);
        okHttpClientM2481c.getClass();
        Response responseM6059c = new RealCall(okHttpClientM2481c, request).m6059c();
        try {
            if (!responseM6059c.f9333v) {
                throw new x62("Update files are not available right now. Please try again later.");
            }
            ResponseBody responseBody = responseM6059c.f9324m;
            if (responseBody == null) {
                throw new x62("Update files are not available right now. Please try again later.");
            }
            long jMo5887f = responseBody.mo5887f();
            InputStream inputStreamMo5229v = responseBody.mo5889w().mo5229v();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[65536];
                    int i3 = -1;
                    long j = 0;
                    while (true) {
                        int i4 = inputStreamMo5229v.read(bArr);
                        i = 0;
                        if (i4 < 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i4);
                        messageDigest.update(bArr, 0, i4);
                        j += (long) i4;
                        if (jMo5887f > 0 && (i2 = (int) ((100 * j) / jMo5887f)) != i3) {
                            vt0Var.invoke("Downloading app files... " + i2 + "%");
                            i3 = i2;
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
                    byte[] bArrDigest = messageDigest.digest();
                    bArrDigest.getClass();
                    if (!AbstractC0380gb.m3318b0(bArrDigest, "", new lw1(3), 30).equals(str)) {
                        file.delete();
                        throw new x62("File version mismatch. Please try again later or update the app.");
                    }
                    vt0Var.invoke("Preparing...");
                    File file2 = new File(fileRoot, str);
                    yl0.m8883X(file2);
                    file2.mkdirs();
                    File file3 = new File(file2, "engine.jar");
                    if (!file.renameTo(file3)) {
                        qm0.m6795e("Could not save the file");
                        return;
                    }
                    extractLibs(file3, new File(file2, "lib"));
                    file3.setReadOnly();
                    yl0.m8886a0(new File(file2, "ok"), "1");
                    yl0.m8886a0(new File(fileRoot, "current"), str);
                    File[] fileArrListFiles = fileRoot.listFiles();
                    if (fileArrListFiles != null) {
                        ArrayList arrayList = new ArrayList();
                        for (File file4 : fileArrListFiles) {
                            if (file4.isDirectory() && !mb1.m5298b(file4.getName(), str)) {
                                arrayList.add(file4);
                            }
                        }
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            File file5 = (File) obj;
                            file5.getClass();
                            yl0.m8883X(file5);
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        ho3.m3799c(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                ho3.m3799c(responseM6059c, th5);
                throw th6;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence download$lambda$3(byte b) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
    }

    private final String enginePath() {
        c40.INSTANCE.getClass();
        String strM1290a = c40.m1290a(7);
        if (strM1290a != null) {
            return strM1290a;
        }
        C0933v1.m7860g("Server path not available (native library did not answer)");
        return null;
    }

    private final void extractLibs(File file, File file2) throws IOException {
        String str;
        file2.mkdirs();
        ZipFile zipFile = new ZipFile(file);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            enumerationEntries.getClass();
            List<ZipEntry> listM7266Y = se2.m7266Y(new C0401gw(new C0417hb(new C0736ps(enumerationEntries), 4)));
            String[] strArr = Build.SUPPORTED_ABIS;
            strArr.getClass();
            int length = strArr.length;
            int i = 0;
            loop0: while (true) {
                if (i >= length) {
                    str = null;
                    break;
                }
                str = strArr[i];
                if (!listM7266Y.isEmpty()) {
                    for (ZipEntry zipEntry : listM7266Y) {
                        String name = zipEntry.getName();
                        name.getClass();
                        if (il2.m4153G(name, "lib/" + str + "/", false)) {
                            String name2 = zipEntry.getName();
                            name2.getClass();
                            if (il2.m4148B(name2, ".so", false)) {
                                break loop0;
                            }
                        }
                    }
                }
                i++;
            }
            if (str == null) {
                zipFile.close();
                return;
            }
            for (ZipEntry zipEntry2 : listM7266Y) {
                if (!zipEntry2.isDirectory()) {
                    String name3 = zipEntry2.getName();
                    name3.getClass();
                    if (il2.m4153G(name3, "lib/" + str + "/", false)) {
                        String name4 = zipEntry2.getName();
                        name4.getClass();
                        if (il2.m4148B(name4, ".so", false)) {
                            String name5 = zipEntry2.getName();
                            name5.getClass();
                            int iM261P = al2.m261P(name5, '/', 0, 6);
                            if (iM261P != -1) {
                                name5 = name5.substring(iM261P + 1, name5.length());
                            }
                            File file3 = new File(file2, name5);
                            InputStream inputStream = zipFile.getInputStream(zipEntry2);
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                try {
                                    inputStream.getClass();
                                    cy0.m2080i(inputStream, fileOutputStream);
                                    fileOutputStream.close();
                                    inputStream.close();
                                    file3.setReadable(true, false);
                                    file3.setExecutable(true, false);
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
                    } else {
                        continue;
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

    private final String fetchSha() {
        b40 b40Var = b40.INSTANCE;
        b40Var.getClass();
        String lowerCase = b40.m903k(b40Var, b40.m900h().m7050b(enginePath()).m8723b("sha256")).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    private final String fetchUrl() {
        b40 b40Var = b40.INSTANCE;
        b40Var.getClass();
        return b40.m903k(b40Var, b40.m900h().m7050b(enginePath()).m8723b("url"));
    }

    private final Field field(Class<?> cls, String str) throws NoSuchFieldException {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField;
    }

    private final void inject(File file, File file2) throws IllegalAccessException, NoSuchFieldException {
        dexAdded = false;
        try {
            injectWithAppLoader(file, file2);
        } catch (Throwable th) {
            if (dexAdded) {
                throw th;
            }
            injectLegacy(file, file2);
        }
    }

    private final void injectLegacy(File file, File file2) throws IllegalAccessException, NoSuchFieldException {
        ClassLoader classLoader = RemoteLib.class.getClassLoader();
        classLoader.getClass();
        BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) classLoader;
        DexClassLoader dexClassLoader = new DexClassLoader(file.getAbsolutePath(), null, file2.getAbsolutePath(), baseDexClassLoader.getParent());
        Field field = field(BaseDexClassLoader.class, "pathList");
        Object obj = field.get(baseDexClassLoader);
        obj.getClass();
        Object obj2 = field.get(dexClassLoader);
        obj2.getClass();
        Field field2 = field(obj.getClass(), "dexElements");
        Object obj3 = field2.get(obj2);
        obj3.getClass();
        Object obj4 = field2.get(obj);
        obj4.getClass();
        field2.set(obj, concat(obj3, obj4));
        Field field3 = field(obj.getClass(), "nativeLibraryDirectories");
        ArrayList arrayList = new ArrayList();
        arrayList.add(file2);
        Object obj5 = field3.get(obj);
        obj5.getClass();
        arrayList.addAll((Collection) obj5);
        field3.set(obj, arrayList);
        Field field4 = field(obj.getClass(), "nativeLibraryPathElements");
        Object obj6 = field4.get(obj2);
        obj6.getClass();
        Object obj7 = field4.get(obj);
        obj7.getClass();
        field4.set(obj, concat(obj6, obj7));
    }

    private final void injectWithAppLoader(File file, File file2) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException {
        ClassLoader classLoader = RemoteLib.class.getClassLoader();
        classLoader.getClass();
        BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) classLoader;
        Field field = field(BaseDexClassLoader.class, "pathList");
        Object obj = field.get(baseDexClassLoader);
        obj.getClass();
        Field field2 = field(obj.getClass(), "dexElements");
        Object obj2 = field2.get(obj);
        obj2.getClass();
        int length = Array.getLength(obj2);
        if (!addDexPath(obj, file)) {
            throw new NoSuchMethodException("DexPathList.addDexPath");
        }
        dexAdded = true;
        Object obj3 = field2.get(obj);
        obj3.getClass();
        int length2 = Array.getLength(obj3);
        if (length2 <= length) {
            C0933v1.m7860g("engine dex was not added");
            return;
        }
        field2.set(obj, concat(slice(obj3, length, length2), slice(obj3, 0, length)));
        Object obj4 = field.get(new DexClassLoader("", null, file2.getAbsolutePath(), baseDexClassLoader.getParent()));
        obj4.getClass();
        Field field3 = field(obj.getClass(), "nativeLibraryDirectories");
        ArrayList arrayList = new ArrayList();
        arrayList.add(file2);
        Object obj5 = field3.get(obj);
        obj5.getClass();
        arrayList.addAll((Collection) obj5);
        field3.set(obj, arrayList);
        Field field4 = field(obj.getClass(), "nativeLibraryPathElements");
        Object obj6 = field4.get(obj4);
        obj6.getClass();
        Object obj7 = field4.get(obj);
        obj7.getClass();
        field4.set(obj, concat(obj6, obj7));
    }

    private final boolean ready(Context context, String str) {
        if (!new File(root(context), str + "/ok").exists()) {
            return false;
        }
        File fileRoot = root(context);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("/engine.jar");
        return new File(fileRoot, sb.toString()).exists();
    }

    private final File root(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new File(context.getFilesDir(), "engine");
    }

    private final Object slice(Object obj, int i, int i2) {
        Class<?> componentType = obj.getClass().getComponentType();
        componentType.getClass();
        int i3 = i2 - i;
        Object objNewInstance = Array.newInstance(componentType, i3);
        System.arraycopy(obj, i, objNewInstance, 0, i3);
        objNewInstance.getClass();
        return objNewInstance;
    }

    public static /* synthetic */ String sync$default(RemoteLib remoteLib, Context context, vt0 vt0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            vt0Var = new lw1(2);
        }
        return remoteLib.sync(context, vt0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fu2 sync$lambda$0(String str) {
        str.getClass();
        return fu2.f4218a;
    }

    public final String getInstallError() {
        return installError;
    }

    public final boolean getJustUpdated() {
        return justUpdated;
    }

    public final String getLastDetail() {
        return lastDetail;
    }

    public final boolean getLoadedAtStart() {
        return loadedAtStart;
    }

    public final boolean getNeedsSignIn() {
        return needsSignIn;
    }

    public final boolean install(Context context) {
        context.getClass();
        File file = C0661nz.f8742a;
        C0661nz.m5728e(context);
        try {
            String strCurrent = current(context);
            if (strCurrent == null) {
                installError = "no engine downloaded yet";
                return false;
            }
            if (!ready(context, strCurrent)) {
                installError = "engine files incomplete (ok marker or engine.jar missing)";
                C0661nz.m5742s(context, "ENGINE", "Downloaded engine is incomplete, it will be downloaded again", null);
                return false;
            }
            File file2 = new File(root(context), strCurrent);
            inject(new File(file2, "engine.jar"), new File(file2, "lib"));
            try {
                context.getApplicationInfo().nativeLibraryDir = new File(file2, "lib").getAbsolutePath();
            } catch (Throwable unused) {
            }
            loadedAtStart = true;
            installError = "";
            new File(context.getFilesDir(), REBIRTH_MARK).delete();
            return true;
        } catch (Throwable th) {
            String simpleName = th.getClass().getSimpleName();
            File file3 = C0661nz.f8742a;
            installError = li2.m5068i(simpleName, ": ", C0661nz.m5712J(th.getMessage()));
            C0661nz.m5742s(context, "ENGINE", li2.m5066g("Engine files could not be added to the app (Android ", Build.VERSION.SDK_INT, ")"), th);
            return false;
        }
    }

    public final void markRebirth(Context context) {
        context.getClass();
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            yl0.m8886a0(new File(context.getFilesDir(), REBIRTH_MARK), String.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
        }
    }

    public final boolean restartLoopDetected(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        File file = new File(applicationContext.getFilesDir(), REBIRTH_MARK);
        if (!file.exists()) {
            return false;
        }
        file.delete();
        yl0.m8883X(root(applicationContext));
        return true;
    }

    public final String sync(Context context, vt0 vt0Var) {
        Throwable cause;
        String string;
        context.getClass();
        vt0Var.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        String strCurrent = current(applicationContext);
        boolean z = false;
        boolean z2 = strCurrent != null && ready(applicationContext, strCurrent);
        vt0Var.invoke("Checking for updates...");
        try {
            String strFetchSha = fetchSha();
            if (!al2.m260O(strFetchSha) && mb1.m5298b(strCurrent, strFetchSha) && z2) {
                needsSignIn = false;
                return null;
            }
            String strM5068i = "";
            String strFetchUrl = al2.m260O(strFetchSha) ? "" : fetchUrl();
            y62 y62Var = new y62(strFetchUrl, strFetchSha);
            needsSignIn = false;
            if (al2.m260O(strFetchUrl) || al2.m260O(strFetchSha)) {
                lastDetail = "Engine not published";
            }
            if (mb1.m5298b(strCurrent, strFetchSha) && z2) {
                return null;
            }
            try {
                download(applicationContext, y62Var, vt0Var);
                justUpdated = true;
                return null;
            } catch (Throwable th) {
                boolean z3 = th instanceof x62;
                if (!z3) {
                    String simpleName = th.getClass().getSimpleName();
                    File file = C0661nz.f8742a;
                    strM5068i = li2.m5068i(simpleName, ": ", C0661nz.m5712J(th.getMessage()));
                }
                lastDetail = strM5068i;
                File file2 = C0661nz.f8742a;
                C0661nz.m5742s(applicationContext, "DOWNLOAD", "Engine download failed (engine already installed: " + z2 + ")", th);
                if (z3) {
                    return th.getMessage();
                }
                if (z2) {
                    return null;
                }
                String message = th.getMessage();
                return message == null ? "Download failed" : message;
            }
        } catch (Throwable th2) {
            boolean z4 = al2.m253H(th2.toString(), "ermission", true) || !((cause = th2.getCause()) == null || (string = cause.toString()) == null || !al2.m253H(string, "ermission", true));
            if (z4 && FirebaseAuth.getInstance().m1721e() == null) {
                z = true;
            }
            needsSignIn = z;
            String simpleName2 = th2.getClass().getSimpleName();
            File file3 = C0661nz.f8742a;
            lastDetail = li2.m5068i(simpleName2, ": ", C0661nz.m5712J(th2.getMessage()));
            C0661nz.m5742s(applicationContext, "SERVER", "Could not read the engine info from the server (permission denied: " + z4 + ", sign-in needed: " + needsSignIn + ")", th2);
            if (z2) {
                return null;
            }
            if (needsSignIn) {
                return "Please sign in once to download the app files.";
            }
            return z4 ? "The server refused access to the app files (permission denied)." : "Could not reach the server. Check your connection and try again.";
        }
    }
}
