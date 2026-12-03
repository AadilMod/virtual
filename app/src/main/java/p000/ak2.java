package p000;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class ak2 {

    /* JADX INFO: renamed from: d */
    public static final List f299d;

    /* JADX INFO: renamed from: e */
    public static final ak2 f300e;

    /* JADX INFO: renamed from: f */
    public static final ak2 f301f;

    /* JADX INFO: renamed from: g */
    public static final ak2 f302g;

    /* JADX INFO: renamed from: h */
    public static final ak2 f303h;

    /* JADX INFO: renamed from: i */
    public static final ak2 f304i;

    /* JADX INFO: renamed from: j */
    public static final ak2 f305j;

    /* JADX INFO: renamed from: k */
    public static final ak2 f306k;

    /* JADX INFO: renamed from: l */
    public static final ak2 f307l;

    /* JADX INFO: renamed from: m */
    public static final ak2 f308m;

    /* JADX INFO: renamed from: n */
    public static final ak2 f309n;

    /* JADX INFO: renamed from: o */
    public static final dn1 f310o;

    /* JADX INFO: renamed from: p */
    public static final dn1 f311p;

    /* JADX INFO: renamed from: a */
    public final zj2 f312a;

    /* JADX INFO: renamed from: b */
    public final String f313b;

    /* JADX INFO: renamed from: c */
    public final Throwable f314c;

    static {
        TreeMap treeMap = new TreeMap();
        for (zj2 zj2Var : zj2.values()) {
            ak2 ak2Var = (ak2) treeMap.put(Integer.valueOf(zj2Var.f15587a), new ak2(zj2Var, null, null));
            if (ak2Var != null) {
                pt1.m6576j("Code value duplication between ", ak2Var.f312a.name(), " & ", zj2Var.name());
                return;
            }
        }
        f299d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        f300e = zj2.OK.m9216a();
        f301f = zj2.CANCELLED.m9216a();
        f302g = zj2.UNKNOWN.m9216a();
        zj2.INVALID_ARGUMENT.m9216a();
        f303h = zj2.DEADLINE_EXCEEDED.m9216a();
        zj2.NOT_FOUND.m9216a();
        zj2.ALREADY_EXISTS.m9216a();
        f304i = zj2.PERMISSION_DENIED.m9216a();
        f305j = zj2.UNAUTHENTICATED.m9216a();
        f306k = zj2.RESOURCE_EXHAUSTED.m9216a();
        f307l = zj2.FAILED_PRECONDITION.m9216a();
        zj2.ABORTED.m9216a();
        zj2.OUT_OF_RANGE.m9216a();
        zj2.UNIMPLEMENTED.m9216a();
        f308m = zj2.INTERNAL.m9216a();
        f309n = zj2.UNAVAILABLE.m9216a();
        zj2.DATA_LOSS.m9216a();
        f310o = new dn1("grpc-status", false, new di1(10));
        f311p = new dn1("grpc-message", false, new w11(5));
    }

    public ak2(zj2 zj2Var, String str, Throwable th) {
        wx0.m8388l(zj2Var, "code");
        this.f312a = zj2Var;
        this.f313b = str;
        this.f314c = th;
    }

    /* JADX INFO: renamed from: c */
    public static String m235c(ak2 ak2Var) {
        String str = ak2Var.f313b;
        zj2 zj2Var = ak2Var.f312a;
        if (str == null) {
            return zj2Var.toString();
        }
        return zj2Var + ": " + ak2Var.f313b;
    }

    /* JADX INFO: renamed from: d */
    public static ak2 m236d(int i) {
        if (i >= 0) {
            List list = f299d;
            if (i < list.size()) {
                return (ak2) list.get(i);
            }
        }
        return f302g.m242h("Unknown code " + i);
    }

    /* JADX INFO: renamed from: e */
    public static ak2 m237e(Throwable th) {
        wx0.m8388l(th, "t");
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof ck2) {
                return ((ck2) cause).f1728a;
            }
            if (cause instanceof fk2) {
                return ((fk2) cause).f4016a;
            }
        }
        return f302g.m241g(th);
    }

    /* JADX INFO: renamed from: a */
    public final fk2 m238a() {
        return new fk2(this, null);
    }

    /* JADX INFO: renamed from: b */
    public final ak2 m239b(String str) {
        Throwable th = this.f314c;
        String str2 = this.f313b;
        zj2 zj2Var = this.f312a;
        return str2 == null ? new ak2(zj2Var, str, th) : new ak2(zj2Var, li2.m5068i(str2, "\n", str), th);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m240f() {
        return zj2.OK == this.f312a;
    }

    /* JADX INFO: renamed from: g */
    public final ak2 m241g(Throwable th) {
        return Objects.equals(this.f314c, th) ? this : new ak2(this.f312a, this.f313b, th);
    }

    /* JADX INFO: renamed from: h */
    public final ak2 m242h(String str) {
        return Objects.equals(this.f313b, str) ? this : new ak2(this.f312a, str, this.f314c);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f312a.name(), "code");
        y90VarM8980u.m8760d(this.f313b, "description");
        Throwable th = this.f314c;
        Object string = th;
        if (th != null) {
            Object obj = rq2.f11645a;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        }
        y90VarM8980u.m8760d(string, "cause");
        return y90VarM8980u.toString();
    }
}
