package p000;

/* JADX INFO: renamed from: st */
/* JADX INFO: loaded from: classes.dex */
public final class C0849st {

    /* JADX INFO: renamed from: a */
    public final Object f12105a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0317em f12106b;

    /* JADX INFO: renamed from: c */
    public final lu0 f12107c;

    /* JADX INFO: renamed from: d */
    public final Object f12108d;

    /* JADX INFO: renamed from: e */
    public final Throwable f12109e;

    public /* synthetic */ C0849st(Object obj, InterfaceC0317em interfaceC0317em, lu0 lu0Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : interfaceC0317em, (i & 4) != 0 ? null : lu0Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    /* JADX INFO: renamed from: a */
    public static C0849st m7353a(C0849st c0849st, InterfaceC0317em interfaceC0317em, Throwable th, int i) {
        Object obj = c0849st.f12105a;
        if ((i & 2) != 0) {
            interfaceC0317em = c0849st.f12106b;
        }
        InterfaceC0317em interfaceC0317em2 = interfaceC0317em;
        lu0 lu0Var = c0849st.f12107c;
        Object obj2 = c0849st.f12108d;
        if ((i & 16) != 0) {
            th = c0849st.f12109e;
        }
        return new C0849st(obj, interfaceC0317em2, lu0Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0849st)) {
            return false;
        }
        C0849st c0849st = (C0849st) obj;
        return mb1.m5298b(this.f12105a, c0849st.f12105a) && mb1.m5298b(this.f12106b, c0849st.f12106b) && mb1.m5298b(this.f12107c, c0849st.f12107c) && mb1.m5298b(this.f12108d, c0849st.f12108d) && mb1.m5298b(this.f12109e, c0849st.f12109e);
    }

    public final int hashCode() {
        Object obj = this.f12105a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC0317em interfaceC0317em = this.f12106b;
        int iHashCode2 = (iHashCode + (interfaceC0317em == null ? 0 : interfaceC0317em.hashCode())) * 31;
        lu0 lu0Var = this.f12107c;
        int iHashCode3 = (iHashCode2 + (lu0Var == null ? 0 : lu0Var.hashCode())) * 31;
        Object obj2 = this.f12108d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f12109e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f12105a + ", cancelHandler=" + this.f12106b + ", onCancellation=" + this.f12107c + ", idempotentResume=" + this.f12108d + ", cancelCause=" + this.f12109e + ')';
    }

    public C0849st(Object obj, InterfaceC0317em interfaceC0317em, lu0 lu0Var, Object obj2, Throwable th) {
        this.f12105a = obj;
        this.f12106b = interfaceC0317em;
        this.f12107c = lu0Var;
        this.f12108d = obj2;
        this.f12109e = th;
    }
}
