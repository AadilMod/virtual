package p000;

/* JADX INFO: loaded from: classes.dex */
public enum a12 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");


    /* JADX INFO: renamed from: a */
    public final String f14a;

    a12(String str) {
        this.f14a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f14a;
    }
}
