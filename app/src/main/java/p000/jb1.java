package p000;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class jb1 {

    /* JADX INFO: renamed from: a */
    public final String f6107a;

    /* JADX INFO: renamed from: b */
    public final Object f6108b;

    /* JADX INFO: renamed from: c */
    public volatile Object f6109c;

    public jb1() {
        this.f6108b = new Object();
        this.f6107a = C0995wq.class.getName();
    }

    /* JADX INFO: renamed from: a */
    public Logger m4441a() {
        Logger logger = (Logger) this.f6109c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f6108b) {
            try {
                Logger logger2 = (Logger) this.f6109c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f6107a);
                this.f6109c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public jb1(String str, b02 b02Var, vt0 vt0Var, InterfaceC0440hy interfaceC0440hy) {
        this.f6107a = str;
        this.f6108b = new Object();
    }
}
