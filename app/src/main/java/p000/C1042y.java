package p000;

/* JADX INFO: renamed from: y */
/* JADX INFO: loaded from: classes.dex */
public final class C1042y extends Throwable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14638a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1042y(String str, int i) {
        super(str);
        this.f14638a = i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        int i = this.f14638a;
        return this;
    }
}
