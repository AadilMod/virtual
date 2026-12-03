package p000;

/* JADX INFO: renamed from: jt */
/* JADX INFO: loaded from: classes.dex */
public final class C0507jt extends AbstractC0398gt {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6401a;

    /* JADX INFO: renamed from: b */
    public final Object f6402b;

    /* JADX INFO: renamed from: c */
    public final Object f6403c;

    public /* synthetic */ C0507jt(int i, Object obj, Object obj2) {
        this.f6401a = i;
        this.f6402b = obj;
        this.f6403c = obj2;
    }

    @Override // p000.AbstractC0398gt
    /* JADX INFO: renamed from: d */
    public final void mo3517d(InterfaceC0700ot interfaceC0700ot) {
        int i = this.f6401a;
        Object obj = this.f6403c;
        Object obj2 = this.f6402b;
        switch (i) {
            case 0:
                ((AbstractC0398gt) obj2).m3516c(new C0435ht(0, interfaceC0700ot, (AbstractC0398gt) obj));
                break;
            case 1:
                C0812rt c0812rt = new C0812rt(interfaceC0700ot, (p41) obj);
                interfaceC0700ot.mo1328b(c0812rt);
                ((C0775qt) obj2).m3516c(c0812rt);
                break;
            case 2:
                C0435ht c0435ht = new C0435ht(1, interfaceC0700ot, (ku0) obj);
                interfaceC0700ot.mo1328b(c0435ht);
                ((xj1) obj2).m8564b(c0435ht);
                break;
            default:
                ((dt1) obj2).m5182K(new et1(interfaceC0700ot, (c42) obj));
                break;
        }
    }
}
