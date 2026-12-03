package p000;

/* JADX INFO: renamed from: h8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0414h8 extends vr0 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0634n8 f4859p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C0754q8 f4860q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0414h8(C0754q8 c0754q8, C0754q8 c0754q9, C0634n8 c0634n8) {
        super(c0754q9);
        this.f4860q = c0754q8;
        this.f4859p = c0634n8;
    }

    @Override // p000.vr0
    /* JADX INFO: renamed from: b */
    public final qg2 mo3641b() {
        return this.f4859p;
    }

    @Override // p000.vr0
    /* JADX INFO: renamed from: c */
    public final boolean mo3642c() {
        C0754q8 c0754q8 = this.f4860q;
        if (c0754q8.getInternalPopup().mo4399a()) {
            return true;
        }
        c0754q8.f10803f.mo4407m(c0754q8.getTextDirection(), c0754q8.getTextAlignment());
        return true;
    }
}
