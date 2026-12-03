package p000;

/* JADX INFO: loaded from: classes.dex */
public final class z52 {
    /* JADX INFO: renamed from: a */
    public static String m9076a(uu0 uu0Var) {
        String string = uu0Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
