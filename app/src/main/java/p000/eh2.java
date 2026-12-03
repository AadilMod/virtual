package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class eh2 {
    /* JADX INFO: renamed from: a */
    public final void m2727a(gh2 gh2Var) {
        try {
            mo1196b(gh2Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            lt2.m5156N(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1196b(gh2 gh2Var);
}
