package p000;

import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class l11 {

    /* JADX INFO: renamed from: e */
    public static final boolean f7015e;

    /* JADX INFO: renamed from: f */
    public static final boolean f7016f;

    /* JADX INFO: renamed from: g */
    public static final File f7017g;

    /* JADX INFO: renamed from: h */
    public static volatile l11 f7018h;

    /* JADX INFO: renamed from: b */
    public int f7020b;

    /* JADX INFO: renamed from: c */
    public boolean f7021c = true;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f7022d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public final int f7019a = 20000;

    static {
        int i = Build.VERSION.SDK_INT;
        f7015e = i < 29;
        f7016f = i >= 28;
        f7017g = new File("/proc/self/fd");
    }

    /* JADX INFO: renamed from: a */
    public static l11 m4913a() {
        if (f7018h == null) {
            synchronized (l11.class) {
                try {
                    if (f7018h == null) {
                        f7018h = new l11();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f7018h;
    }

    /* JADX INFO: renamed from: b */
    public final int m4914b() {
        if (Build.VERSION.SDK_INT == 28) {
            Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
            while (it.hasNext()) {
                if (Build.MODEL.startsWith((String) it.next())) {
                    return 500;
                }
            }
        }
        return this.f7019a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4915c(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        if (!z) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (!f7016f) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (f7015e && !this.f7022d.get()) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (z2) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (i < 0 || i2 < 0) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        synchronized (this) {
            try {
                int i3 = this.f7020b + 1;
                this.f7020b = i3;
                if (i3 >= 50) {
                    this.f7020b = 0;
                    int length = f7017g.list().length;
                    long jM4914b = m4914b();
                    boolean z4 = ((long) length) < jM4914b;
                    this.f7021c = z4;
                    if (!z4 && Log.isLoggable("Downsampler", 5)) {
                        Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jM4914b);
                    }
                }
                z3 = this.f7021c;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            return true;
        }
        Log.isLoggable("HardwareConfig", 2);
        return false;
    }
}
