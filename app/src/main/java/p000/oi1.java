package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class oi1 {

    /* JADX INFO: renamed from: a */
    public static final ni1 f9043a;

    /* JADX INFO: renamed from: b */
    public static final ni1 f9044b;

    static {
        v02 v02Var = v02.f13073c;
        ni1 ni1Var = null;
        try {
            ni1Var = (ni1) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f9043a = ni1Var;
        f9044b = new ni1();
    }
}
