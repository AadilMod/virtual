package p000;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class rn1 implements eq3 {

    /* JADX INFO: renamed from: e */
    public static rn1 f11604e;

    /* JADX INFO: renamed from: a */
    public final Object f11605a;

    /* JADX INFO: renamed from: b */
    public int f11606b;

    /* JADX INFO: renamed from: c */
    public final Object f11607c;

    /* JADX INFO: renamed from: d */
    public Object f11608d;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public rn1(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        int i;
        qa3 qa3Var = new qa3(this);
        this.f11607c = qa3Var;
        if (!xk1.m8579O(2)) {
            xv2.m8669l("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        this.f11605a = str;
        this.f11608d = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str.hashCode()) {
            case -1823053428:
                if (str.equals("HMACSHA1")) {
                    i = 20;
                    this.f11606b = i;
                    qa3Var.get();
                    return;
                }
                break;
            case 392315023:
                if (str.equals("HMACSHA224")) {
                    i = 28;
                    this.f11606b = i;
                    qa3Var.get();
                    return;
                }
                break;
            case 392315118:
                if (str.equals("HMACSHA256")) {
                    i = 32;
                    this.f11606b = i;
                    qa3Var.get();
                    return;
                }
                break;
            case 392316170:
                if (str.equals("HMACSHA384")) {
                    i = 48;
                    this.f11606b = i;
                    qa3Var.get();
                    return;
                }
                break;
            case 392317873:
                if (str.equals("HMACSHA512")) {
                    i = 64;
                    this.f11606b = i;
                    qa3Var.get();
                    return;
                }
                break;
        }
        throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
    }

    /* JADX INFO: renamed from: c */
    public static synchronized rn1 m7062c() {
        try {
            if (f11604e == null) {
                f11604e = new rn1();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11604e;
    }

    /* JADX INFO: renamed from: a */
    public void m7063a(boolean z, cv1 cv1Var, C0802rj c0802rj, boolean z2) {
        wx0.m8388l(c0802rj, "source");
        int iMin = Math.min(cv1Var.f2720c, ((cv1) cv1Var.f2724g.f11608d).f2720c);
        C0802rj c0802rj2 = cv1Var.f2718a;
        boolean z3 = c0802rj2.f11564b > 0;
        int i = (int) c0802rj.f11564b;
        if (z3 || iMin < i) {
            if (!z3 && iMin > 0) {
                cv1Var.m2023b(iMin, c0802rj, false);
            }
            c0802rj2.mo142m((int) c0802rj.f11564b, c0802rj);
            cv1Var.f2723f = z | cv1Var.f2723f;
        } else {
            cv1Var.m2023b(i, c0802rj, z);
        }
        if (z2) {
            try {
                ((jh0) this.f11605a).flush();
            } catch (IOException e) {
                qm0.m6797h(e);
            }
        }
    }

    @Override // p000.eq3
    /* JADX INFO: renamed from: b */
    public byte[] mo1149b(byte[] bArr, int i) throws InvalidAlgorithmParameterException {
        if (i > this.f11606b) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        qa3 qa3Var = (qa3) this.f11607c;
        ((Mac) qa3Var.get()).update(bArr);
        return Arrays.copyOf(((Mac) qa3Var.get()).doFinal(), i);
    }

    /* JADX INFO: renamed from: d */
    public void m7064d(List list) {
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            g03 g03Var = (g03) it.next();
            fh0 fh0Var = (fh0) ((HashMap) this.f11608d).get(g03Var.f4315a);
            if (fh0Var != null) {
                ArrayList arrayList = fh0Var.f3949a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((l22) obj).m4950b(g03Var)) {
                        z = true;
                    }
                }
                fh0Var.f3950b = g03Var;
            }
        }
        if (z) {
            m7065e();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m7065e() {
        Iterator it = ((HashSet) this.f11605a).iterator();
        while (it.hasNext()) {
            ((yg0) it.next()).mo2572a(null, null);
        }
    }

    /* JADX INFO: renamed from: f */
    public dg1 m7066f(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        dg1 dg1Var;
        wx0.m8383g("missing metric name", !AbstractC0694on.m6247o(str));
        synchronized (this.f11607c) {
            try {
                if (((HashSet) this.f11605a).contains(str)) {
                    throw new IllegalStateException("Metric with name " + str + " already exists");
                }
                int i = this.f11606b;
                int i2 = i + 1;
                dg1[] dg1VarArr = (dg1[]) this.f11608d;
                if (i2 == dg1VarArr.length) {
                    this.f11608d = (dg1[]) Arrays.copyOf(dg1VarArr, dg1VarArr.length + 5);
                }
                dg1Var = new dg1(i, str, arrayList, arrayList2);
                ((dg1[]) this.f11608d)[i] = dg1Var;
                ((HashSet) this.f11605a).add(str);
                this.f11606b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dg1Var;
    }

    /* JADX INFO: renamed from: g */
    public void m7067g(cv1 cv1Var, int i) {
        if (cv1Var == null) {
            ((cv1) this.f11608d).m2022a(i);
            m7068h();
            return;
        }
        cv1Var.m2022a(i);
        dv1 dv1Var = new dv1();
        cv1Var.m2024c(Math.min(cv1Var.f2720c, ((cv1) cv1Var.f2724g.f11608d).f2720c), dv1Var);
        if (dv1Var.f3199b > 0) {
            try {
                ((jh0) this.f11605a).flush();
            } catch (IOException e) {
                qm0.m6797h(e);
            }
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h */
    public void m7068h() {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f11607c
            wt1 r0 = (p000.wt1) r0
            cv1[] r1 = r0.m8335j()
            java.util.List r2 = java.util.Arrays.asList(r1)
            java.util.Collections.shuffle(r2)
            java.lang.Object r2 = r13.f11608d
            cv1 r2 = (p000.cv1) r2
            int r2 = r2.f2720c
            int r3 = r1.length
        L16:
            r4 = 0
            if (r3 <= 0) goto L6a
            if (r2 <= 0) goto L6a
            float r5 = (float) r2
            float r6 = (float) r3
            float r5 = r5 / r6
            double r5 = (double) r5
            double r5 = java.lang.Math.ceil(r5)
            int r5 = (int) r5
            r6 = r4
            r7 = r6
        L26:
            if (r7 >= r3) goto L68
            if (r2 <= 0) goto L68
            r8 = r1[r7]
            int r9 = r8.f2720c
            rj r10 = r8.f2718a
            long r11 = r10.f11564b
            int r11 = (int) r11
            int r9 = java.lang.Math.min(r9, r11)
            int r9 = java.lang.Math.max(r4, r9)
            int r11 = r8.f2721d
            int r9 = r9 - r11
            int r9 = java.lang.Math.min(r9, r5)
            int r9 = java.lang.Math.min(r2, r9)
            if (r9 <= 0) goto L4e
            int r11 = r8.f2721d
            int r11 = r11 + r9
            r8.f2721d = r11
            int r2 = r2 - r9
        L4e:
            int r9 = r8.f2720c
            long r10 = r10.f11564b
            int r10 = (int) r10
            int r9 = java.lang.Math.min(r9, r10)
            int r9 = java.lang.Math.max(r4, r9)
            int r10 = r8.f2721d
            int r9 = r9 - r10
            if (r9 <= 0) goto L65
            int r9 = r6 + 1
            r1[r6] = r8
            r6 = r9
        L65:
            int r7 = r7 + 1
            goto L26
        L68:
            r3 = r6
            goto L16
        L6a:
            dv1 r1 = new dv1
            r1.<init>()
            cv1[] r0 = r0.m8335j()
            int r2 = r0.length
            r3 = r4
        L75:
            if (r3 >= r2) goto L83
            r5 = r0[r3]
            int r6 = r5.f2721d
            r5.m2024c(r6, r1)
            r5.f2721d = r4
            int r3 = r3 + 1
            goto L75
        L83:
            int r0 = r1.f3199b
            if (r0 <= 0) goto L93
            java.lang.Object r13 = r13.f11605a     // Catch: java.io.IOException -> L8f
            jh0 r13 = (p000.jh0) r13     // Catch: java.io.IOException -> L8f
            r13.flush()     // Catch: java.io.IOException -> L8f
            return
        L8f:
            r13 = move-exception
            p000.qm0.m6797h(r13)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.rn1.m7068h():void");
    }

    public rn1(wt1 wt1Var, jh0 jh0Var) {
        this.f11607c = wt1Var;
        this.f11605a = jh0Var;
        this.f11606b = 65535;
        this.f11608d = new cv1(this, 0, 65535, null);
    }

    public rn1() {
        this.f11607c = new Object();
        this.f11605a = new HashSet();
        this.f11608d = new dg1[5];
    }

    public rn1(pn2 pn2Var) {
        this.f11605a = new HashSet();
        this.f11606b = 1;
        this.f11607c = pn2Var;
        this.f11608d = new HashMap();
        pn2Var.f10411m = this;
    }
}
