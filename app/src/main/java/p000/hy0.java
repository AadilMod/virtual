package p000;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class hy0 extends Exception {

    /* JADX INFO: renamed from: f */
    public static final StackTraceElement[] f5272f = new StackTraceElement[0];

    /* JADX INFO: renamed from: a */
    public final List f5273a;

    /* JADX INFO: renamed from: b */
    public na1 f5274b;

    /* JADX INFO: renamed from: c */
    public int f5275c;

    /* JADX INFO: renamed from: d */
    public Class f5276d;

    /* JADX INFO: renamed from: e */
    public final String f5277e;

    public hy0(String str, List list) {
        this.f5277e = str;
        setStackTrace(f5272f);
        this.f5273a = list;
    }

    /* JADX INFO: renamed from: a */
    public static void m3908a(Throwable th, ArrayList arrayList) {
        if (th instanceof hy0) {
            Iterator it = ((hy0) th).f5273a.iterator();
            while (it.hasNext()) {
                m3908a((Throwable) it.next(), arrayList);
            }
        } else if (th != null) {
            arrayList.add(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3909b(List list, gy0 gy0Var) throws IOException {
        int size = list.size();
        int i = 0;
        while (i < size) {
            gy0Var.append("Cause (");
            int i2 = i + 1;
            gy0Var.append(String.valueOf(i2));
            gy0Var.append(" of ");
            gy0Var.append(String.valueOf(size));
            gy0Var.append("): ");
            Throwable th = (Throwable) list.get(i);
            if (th instanceof hy0) {
                ((hy0) th).m3911d(gy0Var);
            } else {
                m3910c(th, gy0Var);
            }
            i = i2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3910c(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            qm0.m6797h(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3911d(Appendable appendable) {
        m3910c(this, appendable);
        try {
            m3909b(this.f5273a, new gy0(appendable));
        } catch (IOException e) {
            qm0.m6797h(e);
        }
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str;
        String strConcat;
        String str2;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f5277e);
        String str3 = "";
        if (this.f5276d != null) {
            str = ", " + this.f5276d;
        } else {
            str = "";
        }
        sb.append(str);
        int i = this.f5275c;
        if (i != 0) {
            if (i == 1) {
                str2 = "LOCAL";
            } else if (i == 2) {
                str2 = "REMOTE";
            } else if (i == 3) {
                str2 = "DATA_DISK_CACHE";
            } else if (i != 4) {
                str2 = i != 5 ? "null" : "MEMORY_CACHE";
            } else {
                str2 = "RESOURCE_DISK_CACHE";
            }
            strConcat = ", ".concat(str2);
        } else {
            strConcat = "";
        }
        sb.append(strConcat);
        if (this.f5274b != null) {
            str3 = ", " + this.f5274b;
        }
        sb.append(str3);
        ArrayList arrayList = new ArrayList();
        m3908a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            sb.append(" root causes:");
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Throwable th = (Throwable) obj;
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        m3911d(System.err);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        m3911d(printStream);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        m3911d(printWriter);
    }

    public hy0(String str) {
        this(str, Collections.EMPTY_LIST);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
