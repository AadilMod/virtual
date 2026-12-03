package p000;

/* JADX INFO: renamed from: fg */
/* JADX INFO: loaded from: classes.dex */
public final class C0348fg extends AbstractC0510jw {

    /* JADX INFO: renamed from: n */
    public int f3915n;

    /* JADX INFO: renamed from: o */
    public int f3916o;

    /* JADX INFO: renamed from: p */
    public C0385gg f3917p;

    public boolean getAllowsGoneWidget() {
        return this.f3917p.f4489s0;
    }

    public int getMargin() {
        return this.f3917p.f4490t0;
    }

    public int getType() {
        return this.f3915n;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f3917p.f4489s0 = z;
    }

    public void setDpMargin(int i) {
        this.f3917p.f4490t0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.f3917p.f4490t0 = i;
    }

    public void setType(int i) {
        this.f3915n = i;
    }
}
