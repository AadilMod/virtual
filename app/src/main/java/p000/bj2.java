package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class bj2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f1314a = 0;

    static {
        Object e92Var;
        Object e92Var2;
        Exception exc = new Exception();
        String simpleName = r43.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            e92Var = AbstractC0422hg.class.getCanonicalName();
        } catch (Throwable th) {
            e92Var = new e92(th);
        }
        if (f92.m3010a(e92Var) != null) {
            e92Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            e92Var2 = bj2.class.getCanonicalName();
        } catch (Throwable th2) {
            e92Var2 = new e92(th2);
        }
        if (f92.m3010a(e92Var2) != null) {
            e92Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
