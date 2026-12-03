package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class io2 implements eb1, Serializable {

    /* JADX INFO: renamed from: a */
    public tt0 f5687a;

    /* JADX INFO: renamed from: b */
    public volatile Object f5688b;

    /* JADX INFO: renamed from: c */
    public final Object f5689c;

    public io2(tt0 tt0Var) {
        tt0Var.getClass();
        this.f5687a = tt0Var;
        this.f5688b = ae0.f204e;
        this.f5689c = this;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4182a() {
        Object objInvoke;
        Object obj = this.f5688b;
        ae0 ae0Var = ae0.f204e;
        if (obj != ae0Var) {
            return obj;
        }
        synchronized (this.f5689c) {
            objInvoke = this.f5688b;
            if (objInvoke == ae0Var) {
                tt0 tt0Var = this.f5687a;
                tt0Var.getClass();
                objInvoke = tt0Var.invoke();
                this.f5688b = objInvoke;
                this.f5687a = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return this.f5688b != ae0.f204e ? String.valueOf(m4182a()) : "Lazy value not initialized yet.";
    }
}
