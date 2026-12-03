package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class f92 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f3848a;

    public /* synthetic */ f92(Object obj) {
        this.f3848a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static final Throwable m3010a(Object obj) {
        if (obj instanceof e92) {
            return ((e92) obj).f3394a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f92) {
            return mb1.m5298b(this.f3848a, ((f92) obj).f3848a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f3848a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f3848a;
        if (obj instanceof e92) {
            return ((e92) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
