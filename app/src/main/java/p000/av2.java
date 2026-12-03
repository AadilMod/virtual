package p000;

/* JADX INFO: loaded from: classes.dex */
public final class av2 extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a */
    public final rj0 f1020a;

    public av2(rj0 rj0Var) {
        this.f1020a = rj0Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f1020a));
    }
}
