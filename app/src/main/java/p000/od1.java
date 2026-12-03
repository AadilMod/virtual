package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class od1 {

    /* JADX INFO: renamed from: a */
    public static final nd1 f8953a;

    /* JADX INFO: renamed from: b */
    public static final nd1 f8954b;

    static {
        v02 v02Var = v02.f13073c;
        nd1 nd1Var = null;
        try {
            nd1Var = (nd1) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f8953a = nd1Var;
        f8954b = new nd1();
    }
}
