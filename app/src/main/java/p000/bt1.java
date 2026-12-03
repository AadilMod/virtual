package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bt1 extends eh2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1441a;

    /* JADX INFO: renamed from: b */
    public final Object f1442b;

    /* JADX INFO: renamed from: c */
    public final Object f1443c;

    public /* synthetic */ bt1(int i, Object obj, Object obj2) {
        this.f1441a = i;
        this.f1442b = obj;
        this.f1443c = obj2;
    }

    @Override // p000.eh2
    /* JADX INFO: renamed from: b */
    public final void mo1196b(gh2 gh2Var) {
        int i = this.f1441a;
        Object obj = this.f1443c;
        Object obj2 = this.f1442b;
        switch (i) {
            case 0:
                ((dt1) obj2).m5182K(new at1(gh2Var, (mg3) obj));
                break;
            case 1:
                ((bt1) obj2).m2727a(new ev1(20, this, gh2Var, false));
                break;
            case 2:
                ((eh2) obj2).m2727a(new ev1(21, this, gh2Var, false));
                break;
            default:
                ((eh2) obj2).m2727a(new C0435ht(5, gh2Var, (w90) obj));
                break;
        }
    }
}
