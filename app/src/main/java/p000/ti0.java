package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class ti0 {

    /* JADX INFO: renamed from: a */
    public static final si0 f12398a = new si0();

    /* JADX INFO: renamed from: b */
    public static final si0 f12399b;

    static {
        v02 v02Var = v02.f13073c;
        si0 si0Var = null;
        try {
            si0Var = (si0) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f12399b = si0Var;
    }
}
