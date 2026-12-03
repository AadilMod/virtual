package p000;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: xu */
/* JADX INFO: loaded from: classes.dex */
public final class C1036xu extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final List f14586a;

    /* JADX INFO: renamed from: b */
    public final String f14587b;

    /* JADX INFO: renamed from: c */
    public C0961vt f14588c;

    public C1036xu(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Throwable th = (Throwable) it.next();
                if (th instanceof C1036xu) {
                    linkedHashSet.addAll(((C1036xu) th).f14586a);
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (linkedHashSet.isEmpty()) {
            pt1.m6581o("errors is empty");
            throw null;
        }
        arrayList.addAll(linkedHashSet);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.f14586a = listUnmodifiableList;
        this.f14587b = listUnmodifiableList.size() + " exceptions occurred. ";
    }

    /* JADX INFO: renamed from: a */
    public static void m8646a(StringBuilder sb, Throwable th, String str) {
        sb.append(str);
        sb.append(th);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append("\t\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        if (th.getCause() != null) {
            sb.append("\tCaused by: ");
            m8646a(sb, th.getCause(), "");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8647b(wx0 wx0Var) {
        StringBuilder sb = new StringBuilder(128);
        sb.append(this);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb.append("\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        int i = 1;
        for (Throwable th : this.f14586a) {
            sb.append("  ComposedException ");
            sb.append(i);
            sb.append(" :\n");
            m8646a(sb, th, "\t");
            i++;
        }
        wx0Var.mo8347H(sb.toString());
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        try {
            if (this.f14588c == null) {
                C0961vt c0961vt = new C0961vt(1);
                HashSet hashSet = new HashSet();
                C0961vt c0961vt2 = c0961vt;
                for (Throwable runtimeException : this.f14586a) {
                    if (!hashSet.contains(runtimeException)) {
                        hashSet.add(runtimeException);
                        ArrayList arrayList = new ArrayList();
                        Throwable cause = runtimeException.getCause();
                        if (cause != null && cause != runtimeException) {
                            while (true) {
                                arrayList.add(cause);
                                Throwable cause2 = cause.getCause();
                                if (cause2 == null || cause2 == cause) {
                                    break;
                                    break;
                                }
                                cause = cause2;
                            }
                        }
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            Throwable th = (Throwable) obj;
                            if (hashSet.contains(th)) {
                                runtimeException = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                            } else {
                                hashSet.add(th);
                            }
                        }
                        try {
                            c0961vt2.initCause(runtimeException);
                        } catch (Throwable unused) {
                        }
                        Throwable cause3 = c0961vt2.getCause();
                        if (cause3 != null && c0961vt2 != cause3) {
                            while (true) {
                                Throwable cause4 = cause3.getCause();
                                if (cause4 == null || cause4 == cause3) {
                                    break;
                                    break;
                                }
                                cause3 = cause4;
                            }
                            c0961vt2 = cause3;
                        }
                    }
                }
                this.f14588c = c0961vt;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f14588c;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f14587b;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        m8647b(new C0999wu(printStream, 0));
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        m8647b(new C0999wu(printWriter, 1));
    }

    public C1036xu(Throwable... thArr) {
        this(Arrays.asList(thArr));
    }
}
