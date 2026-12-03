package p000;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: up */
/* JADX INFO: loaded from: classes.dex */
public final class C0920up {

    /* JADX INFO: renamed from: a */
    public final int f12907a;

    /* JADX INFO: renamed from: b */
    public final Method f12908b;

    public C0920up(int i, Method method) {
        this.f12907a = i;
        this.f12908b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0920up)) {
            return false;
        }
        C0920up c0920up = (C0920up) obj;
        return this.f12907a == c0920up.f12907a && this.f12908b.getName().equals(c0920up.f12908b.getName());
    }

    public final int hashCode() {
        return this.f12908b.getName().hashCode() + (this.f12907a * 31);
    }
}
