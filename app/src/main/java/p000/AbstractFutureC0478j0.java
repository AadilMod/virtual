package p000;

import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: j0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFutureC0478j0 implements Future {

    /* JADX INFO: renamed from: d */
    public static final Object f5905d = new Object();

    /* JADX INFO: renamed from: e */
    public static final jb1 f5906e = new jb1();

    /* JADX INFO: renamed from: f */
    public static final boolean f5907f;

    /* JADX INFO: renamed from: m */
    public static final wx0 f5908m;

    /* JADX INFO: renamed from: a */
    public volatile Object f5909a;

    /* JADX INFO: renamed from: b */
    public volatile C0001a0 f5910b;

    /* JADX INFO: renamed from: c */
    public volatile C0443i0 f5911c;

    static {
        boolean z;
        wx0 c0089c0;
        Throwable th;
        wx0 c0406h0;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f5907f = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable e = null;
        if (property == null || property.contains("Android")) {
            try {
                c0406h0 = new C0406h0();
            } catch (Error | Exception e2) {
                try {
                    c0089c0 = new C0053b0();
                } catch (Error | Exception e3) {
                    e = e3;
                    c0089c0 = new C0089c0();
                }
                wx0 wx0Var = c0089c0;
                th = e2;
                c0406h0 = wx0Var;
            }
        } else {
            try {
                c0406h0 = new C0053b0();
            } catch (NoClassDefFoundError unused2) {
                c0406h0 = new C0089c0();
            }
        }
        th = null;
        f5908m = c0406h0;
        if (e != null) {
            jb1 jb1Var = f5906e;
            Logger loggerM4441a = jb1Var.m4441a();
            Level level = Level.SEVERE;
            loggerM4441a.log(level, "UnsafeAtomicHelper is broken!", th);
            jb1Var.m4441a().log(level, "AtomicReferenceFieldUpdaterAtomicHelper is broken!", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4324a(C0443i0 c0443i0) {
        c0443i0.f5301a = null;
        while (true) {
            C0443i0 c0443i1 = this.f5911c;
            if (c0443i1 == C0443i0.f5300c) {
                return;
            }
            C0443i0 c0443i2 = null;
            while (c0443i1 != null) {
                C0443i0 c0443i3 = c0443i1.f5302b;
                if (c0443i1.f5301a != null) {
                    c0443i2 = c0443i1;
                } else if (c0443i2 != null) {
                    c0443i2.f5302b = c0443i3;
                    if (c0443i2.f5301a == null) {
                    }
                } else if (!f5908m.mo814d(this, c0443i1, c0443i3)) {
                }
                c0443i1 = c0443i3;
            }
            return;
        }
    }
}
