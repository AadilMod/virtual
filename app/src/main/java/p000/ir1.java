package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class ir1 {

    /* JADX INFO: renamed from: a */
    public static final hr1 f5741a;

    /* JADX INFO: renamed from: b */
    public static final hr1 f5742b;

    static {
        v02 v02Var = v02.f13073c;
        hr1 hr1Var = null;
        try {
            hr1Var = (hr1) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f5741a = hr1Var;
        f5742b = new hr1();
    }
}
