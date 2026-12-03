package p000;

import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class aa0 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final File f131a;

    /* JADX INFO: renamed from: b */
    public final File f132b;

    /* JADX INFO: renamed from: c */
    public final File f133c;

    /* JADX INFO: renamed from: d */
    public final File f134d;

    /* JADX INFO: renamed from: f */
    public final long f136f;

    /* JADX INFO: renamed from: n */
    public final boolean f138n;

    /* JADX INFO: renamed from: p */
    public BufferedWriter f140p;

    /* JADX INFO: renamed from: r */
    public int f142r;

    /* JADX INFO: renamed from: o */
    public long f139o = 0;

    /* JADX INFO: renamed from: q */
    public final LinkedHashMap f141q = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: s */
    public long f143s = 0;

    /* JADX INFO: renamed from: t */
    public final ThreadPoolExecutor f144t = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new x90());

    /* JADX INFO: renamed from: u */
    public final w90 f145u = new w90(this, 0);

    /* JADX INFO: renamed from: e */
    public final int f135e = 1;

    /* JADX INFO: renamed from: m */
    public final int f137m = 1;

    public aa0(File file, long j, boolean z) {
        this.f131a = file;
        this.f132b = new File(file, "journal");
        this.f133c = new File(file, "journal.tmp");
        this.f134d = new File(file, "journal.bkp");
        this.f136f = j;
        this.f138n = z;
    }

    /* JADX INFO: renamed from: G */
    public static void m118G(File file, File file2, boolean z) throws IOException {
        if (z) {
            m121w(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m119f(aa0 aa0Var, y90 y90Var, boolean z) {
        synchronized (aa0Var) {
            z90 z90Var = (z90) y90Var.f14796c;
            if (z90Var.f15318f != y90Var) {
                throw new IllegalStateException();
            }
            if (z && !z90Var.f15317e) {
                for (int i = 0; i < aa0Var.f137m; i++) {
                    if (!((boolean[]) y90Var.f14797d)[i]) {
                        y90Var.m8759c();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!z90Var.m9087b(i).exists()) {
                        y90Var.m8759c();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < aa0Var.f137m; i2++) {
                File fileM9087b = z90Var.m9087b(i2);
                if (!z) {
                    m121w(fileM9087b);
                } else if (fileM9087b.exists()) {
                    File fileM9086a = z90Var.m9086a(i2);
                    fileM9087b.renameTo(fileM9086a);
                    long j = z90Var.f15314b[i2];
                    long length = fileM9086a.length();
                    z90Var.f15314b[i2] = length;
                    aa0Var.f139o = (aa0Var.f139o - j) + length;
                }
            }
            aa0Var.f142r++;
            z90Var.f15318f = null;
            if (z90Var.f15317e || z) {
                z90Var.f15317e = true;
                aa0Var.f140p.append((CharSequence) "CLEAN");
                aa0Var.f140p.append(' ');
                aa0Var.f140p.append((CharSequence) z90Var.f15313a);
                aa0Var.f140p.append((CharSequence) z90Var.m9088c());
                aa0Var.f140p.append('\n');
                if (z) {
                    aa0Var.f143s++;
                }
            } else {
                aa0Var.f141q.remove(z90Var.f15313a);
                aa0Var.f140p.append((CharSequence) "REMOVE");
                aa0Var.f140p.append(' ');
                aa0Var.f140p.append((CharSequence) z90Var.f15313a);
                aa0Var.f140p.append('\n');
            }
            m123z(aa0Var.f140p);
            if (aa0Var.f139o > aa0Var.f136f || aa0Var.m125B()) {
                aa0Var.f144t.submit(aa0Var.f145u);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m120g(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m121w(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: y */
    public static aa0 m122y(File file, long j, boolean z) throws IOException {
        if (j <= 0) {
            pt1.m6581o("maxSize <= 0");
            return null;
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m118G(file2, file3, false);
            }
        }
        aa0 aa0Var = new aa0(file, j, z);
        if (aa0Var.f132b.exists()) {
            try {
                aa0Var.m127D();
                aa0Var.m126C();
                return aa0Var;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                aa0Var.close();
                lw2.m5199a(aa0Var.f131a);
            }
        }
        file.mkdirs();
        aa0 aa0Var2 = new aa0(file, j, z);
        aa0Var2.m129F();
        return aa0Var2;
    }

    /* JADX INFO: renamed from: z */
    public static void m123z(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: A */
    public final synchronized o51 m124A(String str) {
        Throwable th;
        try {
            try {
                if (this.f140p == null) {
                    try {
                        throw new IllegalStateException("cache is closed");
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        throw th;
                    }
                }
                try {
                    z90 z90Var = (z90) this.f141q.get(str);
                    if (z90Var == null) {
                        return null;
                    }
                    if (!z90Var.f15317e) {
                        return null;
                    }
                    for (int i = 0; i < this.f137m; i++) {
                        try {
                            if (!z90Var.m9086a(i).exists()) {
                                return null;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            this = this;
                        }
                    }
                    this.f142r++;
                    this.f140p.append((CharSequence) "READ");
                    this.f140p.append(' ');
                    this.f140p.append((CharSequence) str);
                    this.f140p.append('\n');
                    if (m125B()) {
                        this.f144t.submit(this.f145u);
                    }
                    return new o51(this, str, z90Var.f15315c, 19, false);
                } catch (Throwable th4) {
                    th = th4;
                    this = this;
                    th = th;
                }
                throw th;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX INFO: renamed from: B */
    public final boolean m125B() {
        int i = this.f142r;
        return i >= 2000 && i >= this.f141q.size();
    }

    /* JADX INFO: renamed from: C */
    public final void m126C() throws IOException {
        m121w(this.f133c);
        Iterator it = this.f141q.values().iterator();
        while (it.hasNext()) {
            z90 z90Var = (z90) it.next();
            y90 y90Var = z90Var.f15318f;
            int i = this.f137m;
            int i2 = 0;
            if (y90Var == null) {
                while (i2 < i) {
                    this.f139o += z90Var.f15314b[i2];
                    i2++;
                }
            } else {
                z90Var.f15318f = null;
                while (i2 < i) {
                    m121w(z90Var.m9086a(i2));
                    m121w(z90Var.m9087b(i2));
                    i2++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m127D() {
        File file = this.f132b;
        rk2 rk2Var = new rk2(new FileInputStream(file), lw2.f7547a);
        try {
            String strM7041f = rk2Var.m7041f();
            String strM7041f2 = rk2Var.m7041f();
            String strM7041f3 = rk2Var.m7041f();
            String strM7041f4 = rk2Var.m7041f();
            String strM7041f5 = rk2Var.m7041f();
            if (!"libcore.io.DiskLruCache".equals(strM7041f) || !"1".equals(strM7041f2) || !Integer.toString(this.f135e).equals(strM7041f3) || !Integer.toString(this.f137m).equals(strM7041f4) || !"".equals(strM7041f5)) {
                throw new IOException("unexpected journal header: [" + strM7041f + ", " + strM7041f2 + ", " + strM7041f4 + ", " + strM7041f5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m128E(rk2Var.m7041f());
                    i++;
                } catch (EOFException unused) {
                    this.f142r = i - this.f141q.size();
                    if (rk2Var.f11585e == -1) {
                        m129F();
                    } else {
                        this.f140p = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), lw2.f7547a));
                    }
                    try {
                        rk2Var.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                rk2Var.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m128E(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            qm0.m6795e("unexpected journal line: ".concat(str));
            return;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        LinkedHashMap linkedHashMap = this.f141q;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        z90 z90Var = (z90) linkedHashMap.get(strSubstring);
        if (z90Var == null) {
            z90Var = new z90(this, strSubstring);
            linkedHashMap.put(strSubstring, z90Var);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                z90Var.f15318f = new y90(this, z90Var);
                return;
            } else {
                if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                    return;
                }
                qm0.m6795e("unexpected journal line: ".concat(str));
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        z90Var.f15317e = true;
        z90Var.f15318f = null;
        if (strArrSplit.length != z90Var.f15319g.f137m) {
            qm0.m6799j(Arrays.toString(strArrSplit), "unexpected journal line: ");
            return;
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                z90Var.f15314b[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                qm0.m6799j(Arrays.toString(strArrSplit), "unexpected journal line: ");
                return;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final synchronized void m129F() {
        try {
            BufferedWriter bufferedWriter = this.f140p;
            if (bufferedWriter != null) {
                m120g(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f133c), lw2.f7547a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f135e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f137m));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (z90 z90Var : this.f141q.values()) {
                    if (z90Var.f15318f != null) {
                        bufferedWriter2.write("DIRTY " + z90Var.f15313a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + z90Var.f15313a + z90Var.m9088c() + '\n');
                    }
                }
                m120g(bufferedWriter2);
                if (this.f132b.exists()) {
                    m118G(this.f132b, this.f134d, true);
                }
                m118G(this.f133c, this.f132b, false);
                this.f134d.delete();
                this.f140p = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f132b, true), lw2.f7547a));
            } catch (Throwable th) {
                m120g(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m130H() {
        while (this.f139o > this.f136f) {
            String str = (String) ((Map.Entry) this.f141q.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f140p == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    z90 z90Var = (z90) this.f141q.get(str);
                    if (z90Var != null && z90Var.f15318f == null) {
                        for (int i = 0; i < this.f137m; i++) {
                            File fileM9086a = z90Var.m9086a(i);
                            if (fileM9086a.exists() && !fileM9086a.delete()) {
                                throw new IOException("failed to delete " + fileM9086a);
                            }
                            long j = this.f139o;
                            long[] jArr = z90Var.f15314b;
                            this.f139o = j - jArr[i];
                            jArr[i] = 0;
                        }
                        this.f142r++;
                        this.f140p.append((CharSequence) "REMOVE");
                        this.f140p.append(' ');
                        this.f140p.append((CharSequence) str);
                        this.f140p.append('\n');
                        this.f141q.remove(str);
                        if (m125B()) {
                            this.f144t.submit(this.f145u);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f140p == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f141q.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y90 y90Var = ((z90) obj).f15318f;
                if (y90Var != null) {
                    y90Var.m8759c();
                }
            }
            m130H();
            m120g(this.f140p);
            this.f140p = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: x */
    public final y90 m131x(String str) {
        synchronized (this) {
            try {
                if (this.f140p == null) {
                    throw new IllegalStateException("cache is closed");
                }
                z90 z90Var = (z90) this.f141q.get(str);
                if (z90Var == null) {
                    z90Var = new z90(this, str);
                    this.f141q.put(str, z90Var);
                } else if (z90Var.f15318f != null) {
                    return null;
                }
                y90 y90Var = new y90(this, z90Var);
                z90Var.f15318f = y90Var;
                this.f140p.append((CharSequence) "DIRTY");
                this.f140p.append(' ');
                this.f140p.append((CharSequence) str);
                this.f140p.append('\n');
                m123z(this.f140p);
                return y90Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
