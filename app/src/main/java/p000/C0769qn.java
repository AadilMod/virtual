package p000;

/* JADX INFO: renamed from: qn */
/* JADX INFO: loaded from: classes.dex */
public final class C0769qn extends C0806rn {

    /* JADX INFO: renamed from: a */
    public final Throwable f11054a;

    public C0769qn(Throwable th) {
        this.f11054a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0769qn) {
            return mb1.m5298b(this.f11054a, ((C0769qn) obj).f11054a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f11054a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p000.C0806rn
    public final String toString() {
        return "Closed(" + this.f11054a + ')';
    }
}
