package p000;

/* JADX INFO: loaded from: classes.dex */
public final class sw0 extends tw0 {

    /* JADX INFO: renamed from: c */
    public final String f12132c;

    public sw0(CharSequence charSequence, String str) {
        super(charSequence, str);
        this.f12132c = str;
        if (str.length() > 0) {
            return;
        }
        pt1.m6581o("type must not be empty");
        throw null;
    }

    @Override // p000.tw0
    /* JADX INFO: renamed from: a */
    public final String mo1225a() {
        return this.f12132c;
    }
}
