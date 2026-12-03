package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class d91 extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final transient c91 f2895a;

    public d91(String str, Throwable th, c91 c91Var) {
        super(str);
        this.f2895a = c91Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d91)) {
            return false;
        }
        d91 d91Var = (d91) obj;
        if (!mb1.m5298b(d91Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = d91Var.f2895a;
        if (obj2 == null) {
            obj2 = vr1.f13530b;
        }
        Object obj3 = this.f2895a;
        if (obj3 == null) {
            obj3 = vr1.f13530b;
        }
        return mb1.m5298b(obj2, obj3) && mb1.m5298b(d91Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        Object obj = this.f2895a;
        if (obj == null) {
            obj = vr1.f13530b;
        }
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.f2895a;
        if (obj == null) {
            obj = vr1.f13530b;
        }
        sb.append(obj);
        return sb.toString();
    }
}
