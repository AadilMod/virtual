package p000;

import java.io.Serializable;

/* JADX INFO: renamed from: vv */
/* JADX INFO: loaded from: classes.dex */
public final class C0963vv {

    /* JADX INFO: renamed from: a */
    public boolean f13553a;

    /* JADX INFO: renamed from: b */
    public boolean f13554b;

    /* JADX INFO: renamed from: c */
    public Object f13555c;

    /* JADX INFO: renamed from: d */
    public Serializable f13556d;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.String[]] */
    public C0963vv(C1000wv c1000wv) {
        this.f13553a = c1000wv.f14101a;
        this.f13555c = c1000wv.f14102b;
        this.f13556d = c1000wv.f14103c;
        this.f13554b = c1000wv.f14104d;
    }

    /* JADX INFO: renamed from: a */
    public C1000wv m8045a() {
        return new C1000wv(this);
    }

    /* JADX INFO: renamed from: b */
    public void m8046b(EnumC0283dp... enumC0283dpArr) {
        if (!this.f13553a) {
            C0933v1.m7860g("no cipher suites for cleartext connections");
            return;
        }
        String[] strArr = new String[enumC0283dpArr.length];
        for (int i = 0; i < enumC0283dpArr.length; i++) {
            strArr[i] = enumC0283dpArr[i].f3121a;
        }
        this.f13555c = strArr;
    }

    /* JADX INFO: renamed from: c */
    public void m8047c() {
        if (this.f13553a) {
            this.f13554b = true;
        } else {
            C0933v1.m7860g("no TLS extensions for cleartext connections");
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX INFO: renamed from: d */
    public void m8048d(jr2... jr2VarArr) {
        if (!this.f13553a) {
            C0933v1.m7860g("no TLS versions for cleartext connections");
            return;
        }
        if (jr2VarArr.length == 0) {
            pt1.m6581o("At least one TlsVersion is required");
            return;
        }
        ?? r0 = new String[jr2VarArr.length];
        for (int i = 0; i < jr2VarArr.length; i++) {
            r0[i] = jr2VarArr[i].f6387a;
        }
        this.f13556d = r0;
    }

    public C0963vv(boolean z) {
        this.f13553a = z;
    }
}
