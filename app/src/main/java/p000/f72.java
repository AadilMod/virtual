package p000;

/* JADX INFO: loaded from: classes.dex */
public enum f72 implements v61 {
    UNSPECIFIED_RENDER_ERROR(0),
    IMAGE_FETCH_ERROR(1),
    IMAGE_DISPLAY_ERROR(2),
    IMAGE_UNSUPPORTED_FORMAT(3);


    /* JADX INFO: renamed from: a */
    public final int f3819a;

    f72(int i) {
        this.f3819a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        return this.f3819a;
    }
}
