package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class zz1 {

    /* JADX INFO: renamed from: a */
    public static final i82 f15787a = new i82();

    /* JADX INFO: renamed from: b */
    public static final Object f15788b = new Object();

    /* JADX INFO: renamed from: c */
    public static vh1 f15789c = null;

    /* JADX INFO: renamed from: a */
    public static long m9310a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? AbstractC0371g2.m3252b(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: b */
    public static vh1 m9311b() {
        vh1 vh1Var = new vh1(5);
        f15789c = vh1Var;
        i82 i82Var = f15787a;
        i82Var.getClass();
        if (AbstractFutureC0296e1.f3271f.mo832c(i82Var, null, vh1Var)) {
            AbstractFutureC0296e1.m2493d(i82Var);
        }
        return f15789c;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x002e  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX INFO: renamed from: c */
    public static void m9312c(Context context, boolean z) {
        int i;
        boolean z2;
        int i2;
        File file;
        boolean z3;
        File file2;
        long length;
        boolean z4;
        File file3;
        yz1 yz1VarM8987a;
        yz1 yz1Var;
        int i3;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        if (z || f15789c == null) {
            synchronized (f15788b) {
                if (z) {
                    i = 0;
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 28) {
                        file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                        long length2 = file.length();
                        if (file.exists()) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                        length = file2.length();
                        if (file2.exists()) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        long jM9310a = m9310a(context);
                        file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            yz1VarM8987a = yz1.m8987a(file3);
                        } else {
                            yz1VarM8987a = null;
                        }
                        if (yz1VarM8987a == null) {
                            if (!z2) {
                                i = 327680;
                            } else if (z3) {
                                i = 1;
                            } else if (z4) {
                                i = 2;
                            }
                        } else if (!z2) {
                            i = 327680;
                        } else if (z3) {
                            i = 1;
                        } else if (z4) {
                            i = 2;
                        }
                        if (z) {
                            i = 2;
                        }
                        if (yz1VarM8987a != null) {
                            i = 3;
                        }
                        yz1Var = new yz1(1, i, jM9310a, length);
                        if (yz1VarM8987a != null) {
                            yz1Var.m8988b(file3);
                        } else {
                            yz1Var.m8988b(file3);
                        }
                        m9311b();
                        return;
                    }
                    m9311b();
                    return;
                }
                if (f15789c != null) {
                    return;
                }
                i = 0;
                try {
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        if (assetFileDescriptorOpenFd.getLength() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        assetFileDescriptorOpenFd.close();
                    } catch (Throwable th) {
                        if (assetFileDescriptorOpenFd == null) {
                            throw th;
                        }
                        try {
                            assetFileDescriptorOpenFd.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException unused) {
                    z2 = false;
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28 && i2 != 30) {
                    file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length3 = file.length();
                    if (file.exists() || length3 <= 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists() || length <= 0) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    try {
                        long jM9310a2 = m9310a(context);
                        file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                yz1VarM8987a = yz1.m8987a(file3);
                            } catch (IOException unused2) {
                                m9311b();
                                return;
                            }
                        } else {
                            yz1VarM8987a = null;
                        }
                        if (yz1VarM8987a == null && yz1VarM8987a.f15182c == jM9310a2 && (i3 = yz1VarM8987a.f15181b) != 2) {
                            i = i3;
                        } else if (!z2) {
                            i = 327680;
                        } else if (z3) {
                            i = 1;
                        } else if (z4) {
                            i = 2;
                        }
                        if (z && z4 && i != 1) {
                            i = 2;
                        }
                        if (yz1VarM8987a != null && yz1VarM8987a.f15181b == 2 && i == 1 && length3 < yz1VarM8987a.f15183d) {
                            i = 3;
                        }
                        yz1Var = new yz1(1, i, jM9310a2, length);
                        if (yz1VarM8987a != null || !yz1VarM8987a.equals(yz1Var)) {
                            try {
                                yz1Var.m8988b(file3);
                            } catch (IOException unused3) {
                            }
                        }
                        m9311b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused4) {
                        m9311b();
                        return;
                    }
                }
                m9311b();
                return;
                throw th;
            }
        }
    }
}
