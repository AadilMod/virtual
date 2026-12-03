package p000;

/* JADX INFO: loaded from: classes.dex */
public final class vm0 extends tm0 {

    /* JADX INFO: renamed from: a */
    public final um0 f13444a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm0(String str, um0 um0Var, Exception exc) {
        super(str, exc);
        do0.m2305h(str, "Detail message must not be empty");
        yx0.m8961b(str, "Provided message must not be null.");
        iw2.m4271v(um0Var != um0.OK, "A FirebaseFirestoreException should never be thrown for OK", new Object[0]);
        yx0.m8961b(um0Var, "Provided code must not be null.");
        this.f13444a = um0Var;
    }

    public vm0(String str, um0 um0Var) {
        super(str);
        iw2.m4271v(um0Var != um0.OK, "A FirebaseFirestoreException should never be thrown for OK", new Object[0]);
        this.f13444a = um0Var;
    }
}
