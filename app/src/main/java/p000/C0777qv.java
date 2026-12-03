package p000;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.Method;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.KeyAgreement;

/* JADX INFO: renamed from: qv */
/* JADX INFO: loaded from: classes.dex */
public class C0777qv implements tq2, hn3, zd1, eu1, InterfaceC1088z8, fo1, InterfaceC0489jb, InterfaceC0642ng, e41, zi0, InterfaceC0057b4, tr1, sn1, InterfaceC1074yv {

    /* JADX INFO: renamed from: c */
    public static C0777qv f11173c;

    /* JADX INFO: renamed from: e */
    public static volatile C0777qv f11175e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11179a;

    /* JADX INFO: renamed from: b */
    public Object f11180b;

    /* JADX INFO: renamed from: d */
    public static final Object f11174d = new Object();

    /* JADX INFO: renamed from: f */
    public static final String[] f11176f = {"_data"};

    /* JADX INFO: renamed from: m */
    public static final byte[] f11177m = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 110, 4, 34, 4, 32};

    /* JADX INFO: renamed from: n */
    public static final byte[] f11178n = {48, 42, 48, 5, 6, 3, 43, 101, 110, 3, 33, 0};

    public C0777qv(int i) {
        this.f11179a = i;
        switch (i) {
            case 1:
                this.f11180b = new ConcurrentHashMap();
                break;
            case 9:
                this.f11180b = new AtomicInteger(0);
                break;
        }
    }

    /* JADX INFO: renamed from: A */
    public static ArrayList m6857A(d51 d51Var) {
        ArrayList arrayList = new ArrayList();
        for (c51 c51Var : d51Var.m2189t()) {
            nk0 nk0VarM5641y = nk0.m5641y(c51Var.m1308t());
            int i = 2;
            if (li2.m5061b(c51Var.m1310v(), 2)) {
                i = 3;
            } else if (c51Var.m1309u().equals(b51.ASCENDING)) {
                i = 1;
            }
            arrayList.add(new C0383ge(i, nk0VarM5641y));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: E */
    public static synchronized C0777qv m6858E() {
        try {
            if (f11173c == null) {
                C0777qv c0777qv = new C0777qv(0);
                c0777qv.f11180b = Collections.EMPTY_LIST;
                f11173c = c0777qv;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11173c;
    }

    /* JADX INFO: renamed from: F */
    public static C0777qv m6859F() {
        if (f11175e == null) {
            synchronized (f11174d) {
                try {
                    if (f11175e == null) {
                        f11175e = new C0777qv(1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0777qv c0777qv = f11175e;
        do0.m2306i(c0777qv);
        return c0777qv;
    }

    /* JADX INFO: renamed from: J */
    public static C0777qv m6860J() {
        Provider providerM8829H = ye3.m8829H();
        if (providerM8829H == null) {
            xv2.m8669l("Conscrypt is not available.");
            return null;
        }
        KeyFactory.getInstance("XDH", providerM8829H);
        KeyAgreement.getInstance("XDH", providerM8829H);
        C0777qv c0777qv = new C0777qv(providerM8829H, 3);
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("XDH", providerM8829H);
        keyPairGenerator.initialize(255);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        byte[] encoded = keyPairGenerateKeyPair.getPrivate().getEncoded();
        if (encoded.length != 48) {
            xv2.m8669l("Invalid encoded private key length");
            return null;
        }
        if (!jp3.m4563b(f11177m, encoded)) {
            xv2.m8669l("Invalid encoded private key prefix");
            return null;
        }
        Arrays.copyOfRange(encoded, 16, 48);
        byte[] encoded2 = keyPairGenerateKeyPair.getPublic().getEncoded();
        if (encoded2.length != 44) {
            xv2.m8669l("Invalid encoded public key length");
            return null;
        }
        if (jp3.m4563b(f11178n, encoded2)) {
            Arrays.copyOfRange(encoded2, 12, 44);
            return c0777qv;
        }
        xv2.m8669l("Invalid encoded public key prefix");
        return null;
    }

    /* JADX INFO: renamed from: B */
    public kp1 m6861B(ck1 ck1Var) {
        x30 x30Var = (x30) this.f11180b;
        int iM5079t = li2.m5079t(ck1Var.m1422y());
        if (iM5079t == 0) {
            or1 or1VarM1419A = ck1Var.m1419A();
            boolean zM1423z = ck1Var.m1423z();
            kp1 kp1VarM4847g = kp1.m4847g(x30Var.m8457c(or1VarM1419A.m6295w()), x30.m8450f(or1VarM1419A.m6296x()));
            if (zM1423z) {
                kp1VarM4847g.f6895f = 2;
            }
            return kp1VarM4847g;
        }
        if (iM5079t == 1) {
            db0 db0VarM1421x = ck1Var.m1421x();
            boolean zM1423z2 = ck1Var.m1423z();
            jb0 jb0VarM8457c = x30Var.m8457c(db0VarM1421x.m2213y());
            gi2 gi2VarM8450f = x30.m8450f(db0VarM1421x.m2214z());
            zs1 zs1Var = new zs1(rx2.m7130p(db0VarM1421x.m2212x()));
            kp1 kp1Var = new kp1(jb0VarM8457c);
            kp1Var.m4848a(gi2VarM8450f, zs1Var);
            if (zM1423z2) {
                kp1Var.f6895f = 2;
            }
            return kp1Var;
        }
        if (iM5079t != 2) {
            iw2.m4262l("Unknown MaybeDocument %s", ck1Var);
            throw null;
        }
        ju2 ju2VarM1420B = ck1Var.m1420B();
        jb0 jb0VarM8457c2 = x30Var.m8457c(ju2VarM1420B.m4591w());
        gi2 gi2VarM8450f2 = x30.m8450f(ju2VarM1420B.m4592x());
        kp1 kp1Var2 = new kp1(jb0VarM8457c2);
        kp1Var2.f6892c = gi2VarM8450f2;
        kp1Var2.f6891b = 4;
        kp1Var2.f6894e = new zs1();
        kp1Var2.f6895f = 2;
        return kp1Var2;
    }

    /* JADX INFO: renamed from: C */
    public op1 m6862C(c43 c43Var) {
        int iM1304z = c43Var.m1304z();
        x30 x30Var = (x30) this.f11180b;
        er2 er2VarM1299A = c43Var.m1299A();
        fr2 fr2Var = new fr2(er2VarM1299A.m2797w(), er2VarM1299A.m2798x());
        int iM1303y = c43Var.m1303y();
        ArrayList arrayList = new ArrayList(iM1303y);
        for (int i = 0; i < iM1303y; i++) {
            arrayList.add(x30Var.m8458d(c43Var.m1302x(i)));
        }
        ArrayList arrayList2 = new ArrayList(c43Var.m1301C());
        int i2 = 0;
        while (i2 < c43Var.m1301C()) {
            a43 a43VarM1300B = c43Var.m1300B(i2);
            int i3 = i2 + 1;
            if (i3 >= c43Var.m1301C() || !c43Var.m1300B(i3).m82I()) {
                arrayList2.add(x30Var.m8458d(a43VarM1300B));
            } else {
                iw2.m4271v(c43Var.m1300B(i2).m83J(), "TransformMutation should be preceded by a patch or set mutation", new Object[0]);
                y33 y33VarM66M = a43.m66M(a43VarM1300B);
                for (tb0 tb0Var : c43Var.m1300B(i3).m76C().m7675u()) {
                    y33VarM66M.m3527d();
                    a43.m69u((a43) y33VarM66M.f4710b, tb0Var);
                }
                arrayList2.add(x30Var.m8458d((a43) y33VarM66M.m3525b()));
                i2 = i3;
            }
            i2++;
        }
        return new op1(iM1304z, fr2Var, arrayList, arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:165:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:167:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:169:0x040b  */
    /* JADX WARN: Code duplicated, block: B:174:0x041e A[EDGE_INSN: B:174:0x041e->B:176:0x0427 BREAK  A[LOOP:4: B:168:0x0409->B:230:?]] */
    /* JADX WARN: Code duplicated, block: B:175:0x0423 A[EDGE_INSN: B:175:0x0423->B:176:0x0427 BREAK  A[LOOP:4: B:168:0x0409->B:230:?]] */
    /* JADX WARN: Code duplicated, block: B:177:0x042a  */
    /* JADX WARN: Code duplicated, block: B:180:0x0433  */
    /* JADX WARN: Code duplicated, block: B:182:0x043b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0456  */
    /* JADX WARN: Code duplicated, block: B:186:0x0459  */
    /* JADX WARN: Code duplicated, block: B:190:0x046d  */
    /* JADX WARN: Code duplicated, block: B:194:0x0480  */
    /* JADX WARN: Code duplicated, block: B:197:0x048b  */
    /* JADX WARN: Code duplicated, block: B:199:0x0497  */
    /* JADX WARN: Code duplicated, block: B:202:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:203:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:206:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:207:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:228:0x0418 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0423 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:? A[LOOP:4: B:168:0x0409->B:230:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x045d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [zu1] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v72, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r4v17, types: [ni0] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX INFO: renamed from: D */
    public ip2 m6863D(bp2 bp2Var) {
        int i;
        long j;
        iw2 kp2Var;
        int i2;
        v82 v82Var;
        String strM6221w;
        List listSingletonList;
        int iM3783F;
        C0645nj c0645nj;
        List list;
        long jM5258v;
        C0645nj c0645nj2;
        C0645nj c0645nj3;
        ArrayList arrayList;
        int i3;
        cm2 cm2VarM3782E;
        int iOrdinal;
        int i4;
        zl0 zl0VarM8448b;
        C1073yu c1073yu;
        ArrayList arrayList2;
        int size;
        int i5;
        Object obj;
        ip2 ip2Var;
        int i6;
        long j2;
        cj2 c0580ls;
        Iterator it;
        zu1 zu1Var;
        int iM1146J = bp2Var.m1146J();
        x30 x30Var = (x30) this.f11180b;
        gi2 gi2VarM8450f = x30.m8450f(bp2Var.m1145I());
        gi2 gi2VarM8450f2 = x30.m8450f(bp2Var.m1140D());
        AbstractC0074bl abstractC0074blM1144H = bp2Var.m1144H();
        long jM1141E = bp2Var.m1141E();
        int iOrdinal2 = bp2Var.m1147K().ordinal();
        int i7 = 0;
        int i8 = 1;
        if (iOrdinal2 == 0) {
            i = iM1146J;
            j = jM1141E;
            yo2 yo2VarM1143G = bp2Var.m1143G();
            String strM8905w = yo2VarM1143G.m8905w();
            hm2 hm2VarM8906x = yo2VarM1143G.m8906x();
            v82 v82VarM8449e = x30.m8449e(strM8905w);
            v82 v82VarM8456o = v82VarM8449e.f11958a.size() == 4 ? v82.f13205b : x30.m8456o(v82VarM8449e);
            int iM3780C = hm2VarM8906x.m3780C();
            if (iM3780C > 0) {
                i2 = 0;
                iw2.m4271v(iM3780C == 1, "StructuredQuery.from with more than one collection is not supported.", new Object[0]);
                ol2 ol2VarM3779B = hm2VarM8906x.m3779B();
                if (ol2VarM3779B.m6220v()) {
                    v82Var = v82VarM8456o;
                    strM6221w = ol2VarM3779B.m6221w();
                } else {
                    v82VarM8456o = (v82) v82VarM8456o.m7279d(ol2VarM3779B.m6221w());
                }
                if (hm2VarM8906x.m3789L()) {
                    zl0VarM8448b = x30.m8448b(hm2VarM8906x.m3785H());
                    if (zl0VarM8448b instanceof C1073yu) {
                        listSingletonList = Collections.singletonList(zl0VarM8448b);
                        break;
                    }
                    c1073yu = (C1073yu) zl0VarM8448b;
                    arrayList2 = c1073yu.f15127a;
                    size = arrayList2.size();
                    i5 = i2;
                    while (true) {
                        if (i5 < size) {
                            if (c1073yu.m8944e()) {
                                listSingletonList = Collections.unmodifiableList(arrayList2);
                                break;
                            }
                        } else {
                            obj = arrayList2.get(i5);
                            i5++;
                            if (((zl0) obj) instanceof C1073yu) {
                            }
                        }
                        listSingletonList = Collections.singletonList(zl0VarM8448b);
                        break;
                    }
                } else {
                    listSingletonList = Collections.EMPTY_LIST;
                }
                List list2 = listSingletonList;
                iM3783F = hm2VarM8906x.m3783F();
                if (iM3783F > 0) {
                    arrayList = new ArrayList(iM3783F);
                    for (i3 = i2; i3 < iM3783F; i3++) {
                        cm2VarM3782E = hm2VarM8906x.m3782E(i3);
                        nk0 nk0VarM5641y = nk0.m5641y(cm2VarM3782E.m1455w().m8614v());
                        iOrdinal = cm2VarM3782E.m1454v().ordinal();
                        if (iOrdinal != 1) {
                            i4 = 1;
                        } else {
                            if (iOrdinal == 2) {
                                iw2.m4262l("Unrecognized direction %d", cm2VarM3782E.m1454v());
                                throw null;
                            }
                            i4 = 2;
                        }
                        arrayList.add(new yu1(i4, nk0VarM5641y));
                    }
                    c0645nj = null;
                    list = arrayList;
                } else {
                    c0645nj = null;
                    list = Collections.EMPTY_LIST;
                }
                List list3 = list;
                if (hm2VarM8906x.m3787J()) {
                    jM5258v = hm2VarM8906x.m3781D().m5258v();
                } else {
                    jM5258v = -1;
                }
                long j3 = jM5258v;
                if (hm2VarM8906x.m3788K()) {
                    c0645nj2 = new C0645nj(hm2VarM8906x.m3784G().m4a(), hm2VarM8906x.m3784G().m6v());
                } else {
                    c0645nj2 = c0645nj;
                }
                if (hm2VarM8906x.m3786I()) {
                    c0645nj3 = new C0645nj(hm2VarM8906x.m3778A().m4a(), !hm2VarM8906x.m3778A().m6v());
                } else {
                    c0645nj3 = c0645nj;
                }
                kp2Var = new kp2(new ap2(v82Var, strM6221w, list2, list3, j3, c0645nj2, c0645nj3));
            } else {
                i2 = 0;
            }
            v82Var = v82VarM8456o;
            strM6221w = null;
            if (hm2VarM8906x.m3789L()) {
                zl0VarM8448b = x30.m8448b(hm2VarM8906x.m3785H());
                if (zl0VarM8448b instanceof C1073yu) {
                    listSingletonList = Collections.singletonList(zl0VarM8448b);
                    break;
                }
                c1073yu = (C1073yu) zl0VarM8448b;
                arrayList2 = c1073yu.f15127a;
                size = arrayList2.size();
                i5 = i2;
                while (true) {
                    if (i5 < size) {
                        if (c1073yu.m8944e()) {
                            listSingletonList = Collections.unmodifiableList(arrayList2);
                            break;
                        }
                    } else {
                        obj = arrayList2.get(i5);
                        i5++;
                        if (((zl0) obj) instanceof C1073yu) {
                        }
                    }
                    listSingletonList = Collections.singletonList(zl0VarM8448b);
                    break;
                }
            } else {
                listSingletonList = Collections.EMPTY_LIST;
            }
            List list4 = listSingletonList;
            iM3783F = hm2VarM8906x.m3783F();
            if (iM3783F > 0) {
                arrayList = new ArrayList(iM3783F);
                while (i3 < iM3783F) {
                    cm2VarM3782E = hm2VarM8906x.m3782E(i3);
                    nk0 nk0VarM5641y2 = nk0.m5641y(cm2VarM3782E.m1455w().m8614v());
                    iOrdinal = cm2VarM3782E.m1454v().ordinal();
                    if (iOrdinal != 1) {
                        i4 = 1;
                    } else {
                        if (iOrdinal == 2) {
                            iw2.m4262l("Unrecognized direction %d", cm2VarM3782E.m1454v());
                            throw null;
                        }
                        i4 = 2;
                    }
                    arrayList.add(new yu1(i4, nk0VarM5641y2));
                }
                c0645nj = null;
                list = arrayList;
            } else {
                c0645nj = null;
                list = Collections.EMPTY_LIST;
            }
            List list5 = list;
            if (hm2VarM8906x.m3787J()) {
                jM5258v = hm2VarM8906x.m3781D().m5258v();
            } else {
                jM5258v = -1;
            }
            long j4 = jM5258v;
            if (hm2VarM8906x.m3788K()) {
                c0645nj2 = new C0645nj(hm2VarM8906x.m3784G().m4a(), hm2VarM8906x.m3784G().m6v());
            } else {
                c0645nj2 = c0645nj;
            }
            if (hm2VarM8906x.m3786I()) {
                c0645nj3 = new C0645nj(hm2VarM8906x.m3778A().m4a(), !hm2VarM8906x.m3778A().m6v());
            } else {
                c0645nj3 = c0645nj;
            }
            kp2Var = new kp2(new ap2(v82Var, strM6221w, list4, list5, j4, c0645nj2, c0645nj3));
        } else if (iOrdinal2 == 1) {
            i = iM1146J;
            j = jM1141E;
            uo2 uo2VarM1139C = bp2Var.m1139C();
            int iM7785w = uo2VarM1139C.m7785w();
            iw2.m4271v(iM7785w == 1, "DocumentsTarget contained other than 1 document %d", Integer.valueOf(iM7785w));
            v82 v82VarM8449e2 = x30.m8449e(uo2VarM1139C.m7784v());
            kp2Var = new kp2(new i22(v82VarM8449e2.f11958a.size() == 4 ? v82.f13205b : x30.m8456o(v82VarM8449e2), Collections.EMPTY_LIST).m3961f());
        } else {
            if (iOrdinal2 != 2) {
                iw2.m4262l("Unknown targetType %d", bp2Var.m1147K());
                throw null;
            }
            wo2 wo2VarM1142F = bp2Var.m1142F();
            boolean z = wo2VarM1142F.m8299v() == 1;
            int iM8299v = wo2VarM1142F.m8299v();
            iw2.m4271v(z, "Unknown pipeline_type in PipelineQueryTarget: ".concat(iM8299v != 1 ? iM8299v != 2 ? "null" : "PIPELINETYPE_NOT_SET" : "STRUCTURED_PIPELINE"), new Object[0]);
            by1 by1VarM5101v = wo2VarM1142F.m8300w().m5101v();
            ArrayList arrayList3 = new ArrayList();
            for (ay1 ay1Var : by1VarM5101v.m1265v()) {
                String strM792x = ay1Var.m792x();
                x61<gx2> x61VarM791w = ay1Var.m791w();
                strM792x.getClass();
                int i9 = -1;
                switch (strM792x.hashCode()) {
                    case -1741312354:
                        ip2Var = null;
                        if (strM792x.equals("collection")) {
                            i9 = i7;
                        }
                        break;
                    case -1496245858:
                        ip2Var = null;
                        if (strM792x.equals("collection_group")) {
                            i9 = i8;
                        }
                        break;
                    case 3536286:
                        ip2Var = null;
                        if (strM792x.equals("sort")) {
                            i9 = 2;
                        }
                        break;
                    case 102976443:
                        ip2Var = null;
                        if (strM792x.equals("limit")) {
                            i9 = 3;
                        }
                        break;
                    case 113097959:
                        ip2Var = null;
                        if (strM792x.equals("where")) {
                            i9 = 4;
                        }
                        break;
                    case 943542968:
                        ip2Var = null;
                        if (strM792x.equals("documents")) {
                            i9 = 5;
                        }
                        break;
                    default:
                        ip2Var = null;
                        break;
                }
                m71 m71Var = m71.f7649a;
                int i10 = 8;
                switch (i9) {
                    case 0:
                        i6 = iM1146J;
                        j2 = jM1141E;
                        int i11 = i7;
                        iw2.m4271v((x61VarM791w.size() < 1 || ((gx2) x61VarM791w.get(i11)).m3559T() != 8) ? i11 : 1, "Invalid 'collection' stage: missing or invalid arguments", new Object[i11]);
                        c0580ls = new C0580ls(v82.m7942z(((gx2) x61VarM791w.get(i11)).m3556Q()), x30Var, m71Var);
                        continue;
                        arrayList3.add(c0580ls);
                        iM1146J = i6;
                        jM1141E = j2;
                        i7 = 0;
                        i8 = 1;
                        break;
                    case 1:
                        i6 = iM1146J;
                        j2 = jM1141E;
                        int i12 = i7;
                        iw2.m4271v((x61VarM791w.size() < 1 || ((gx2) x61VarM791w.get(i12)).m3559T() != 6) ? i12 : 1, "Invalid 'collection_group' stage: missing or invalid arguments", new Object[i12]);
                        c0580ls = new C0506js(((gx2) x61VarM791w.get(i12)).m3557R(), m71Var);
                        continue;
                        arrayList3.add(c0580ls);
                        iM1146J = i6;
                        jM1141E = j2;
                        i7 = 0;
                        i8 = 1;
                        break;
                    case 2:
                        i6 = iM1146J;
                        iw2.m4271v(x61VarM791w.size() > 0 ? 1 : i7, "Invalid 'sort' stage: missing arguments", new Object[i7]);
                        ArrayList arrayList4 = new ArrayList();
                        for (gx2 gx2Var : x61VarM791w) {
                            long j5 = jM1141E;
                            iw2.m4271v(gx2Var.m3559T() == 11 ? 1 : i7, "Invalid proto_value type for Ordering, expected map_value.", new Object[i7]);
                            Iterator it2 = gx2Var.m3555P().m7004w().entrySet().iterator();
                            ip2 ip2Var2 = ip2Var;
                            ?? r12 = ip2Var2;
                            ?? M8447a = ip2Var2;
                            while (it2.hasNext()) {
                                Map.Entry entry = (Map.Entry) it2.next();
                                String str = (String) entry.getKey();
                                gx2 gx2Var2 = (gx2) entry.getValue();
                                if (str.equals("expression")) {
                                    it = it2;
                                    iw2.m4271v(M8447a == 0, "Duplicate 'expression' field in Ordering proto.", new Object[0]);
                                    M8447a = x30.m8447a(gx2Var2);
                                } else {
                                    it = it2;
                                    if (str.equals("direction")) {
                                        iw2.m4271v(r12 == 0, "Duplicate 'direction' field in Ordering proto.", new Object[0]);
                                        iw2.m4271v(gx2Var2.m3559T() == 6, "Invalid type for 'direction' field in Ordering proto, expected string_value.", new Object[0]);
                                        String strM3557R = gx2Var2.m3557R();
                                        if (strM3557R.equals("ascending")) {
                                            zu1Var = zu1.f15737b;
                                        } else {
                                            if (!strM3557R.equals("descending")) {
                                                pt1.m6581o(hl0.m3742g("Invalid string value '", strM3557R, "' for 'direction' field in Ordering proto."));
                                                return ip2Var;
                                            }
                                            zu1Var = zu1.f15738c;
                                        }
                                        r12 = zu1Var;
                                    } else {
                                        continue;
                                    }
                                }
                                it2 = it;
                                M8447a = M8447a;
                                r12 = r12;
                            }
                            iw2.m4271v(M8447a != 0, "Missing 'expression' field in Ordering proto.", new Object[0]);
                            iw2.m4271v(r12 != 0, "Missing 'direction' field in Ordering proto.", new Object[0]);
                            arrayList4.add(new av1(M8447a, r12));
                            i7 = 0;
                            jM1141E = j5;
                        }
                        j2 = jM1141E;
                        c0580ls = new ni2((av1[]) arrayList4.toArray(new av1[i7]), m71Var);
                        continue;
                        arrayList3.add(c0580ls);
                        iM1146J = i6;
                        jM1141E = j2;
                        i7 = 0;
                        i8 = 1;
                        break;
                    case 3:
                        i6 = iM1146J;
                        iw2.m4271v((x61VarM791w.size() < 1 || ((gx2) x61VarM791w.get(i7)).m3559T() != 3) ? i7 : 1, "Invalid 'limit' stage: missing or invalid arguments", new Object[i7]);
                        c0580ls = new qc1((int) ((gx2) x61VarM791w.get(i7)).m3554O(), m71Var);
                        break;
                    case 4:
                        i6 = iM1146J;
                        iw2.m4271v(x61VarM791w.size() >= 1 ? 1 : i7, "Invalid 'where' stage: missing or invalid arguments", new Object[i7]);
                        c0580ls = new q13(x30.m8447a((gx2) x61VarM791w.get(i7)), m71Var);
                        break;
                    case 5:
                        ArrayList arrayList5 = new ArrayList();
                        for (gx2 gx2Var3 : x61VarM791w) {
                            iw2.m4271v(gx2Var3.m3559T() == i10 ? 1 : i7, "Invalid argument type for 'documents' stage: expected reference_value", new Object[i7]);
                            arrayList5.add(v82.m7942z(gx2Var3.m3556Q()));
                            iM1146J = iM1146J;
                            i10 = 8;
                        }
                        i6 = iM1146J;
                        c0580ls = new yb0((v82[]) arrayList5.toArray(new v82[i7]), m71Var);
                        break;
                    default:
                        pt1.m6581o("Unsupported stage type: ".concat(strM792x));
                        return ip2Var;
                }
                j2 = jM1141E;
                arrayList3.add(c0580ls);
                iM1146J = i6;
                jM1141E = j2;
                i7 = 0;
                i8 = 1;
            }
            i = iM1146J;
            j = jM1141E;
            kp2Var = new jp2(new n42(x30Var, new z42(x30Var.f14219b), arrayList3, null));
        }
        return new ip2(kp2Var, i, j, q22.f10639a, gi2VarM8450f, gi2VarM8450f2, abstractC0074blM1144H, null);
    }

    /* JADX INFO: renamed from: G */
    public void m6864G(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f11180b;
        if ((serviceConnection instanceof nm3) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public void m6865H(fn1 fn1Var, byte[] bArr) {
        pw1.m6598c();
        try {
            String str = "/" + ((String) ((rt1) this.f11180b).f11670i.f10395d);
            if (bArr != null) {
                ((rt1) this.f11180b).f11677p = true;
                str = str + "?" + C0605mg.f7763d.m5334c(bArr);
            }
            synchronized (((rt1) this.f11180b).f11674m.f11164w) {
                qt1.m6840a(((rt1) this.f11180b).f11674m, fn1Var, str);
            }
            pw1.f10539a.getClass();
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: I */
    public void m6866I(int i, Object obj, nd2 nd2Var) {
        AbstractC0783r0 abstractC0783r0 = (AbstractC0783r0) obj;
        oe3 oe3Var = (oe3) this.f11180b;
        oe3Var.mo2371I(i, 2);
        oe3Var.mo2373K(abstractC0783r0.mo4884c(nd2Var));
        nd2Var.mo4528i(abstractC0783r0, this);
    }

    /* JADX INFO: renamed from: K */
    public boolean m6867K(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, Executor executor) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f11180b;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((w33.m8130a(context).f8298b.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof nm3) {
            if (executor == null) {
                executor = null;
            }
            return (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i) : context.bindService(intent, i, executor, serviceConnection);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        if (executor == null) {
            executor = null;
        }
        try {
            boolean zBindService = (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i) : context.bindService(intent, i, executor, serviceConnection);
            if (zBindService) {
                return zBindService;
            }
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th) {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            throw th;
        }
    }

    @Override // p000.hn3
    /* JADX INFO: renamed from: a */
    public byte[] mo3796a(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        int length = bArr.length;
        Provider provider = (Provider) this.f11180b;
        KeyFactory keyFactory = KeyFactory.getInstance("XDH", provider);
        if (length != 32) {
            throw new InvalidKeyException("Invalid X25519 private key");
        }
        PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(AbstractC0694on.m6255w(f11177m, bArr)));
        if (bArr2.length != 32) {
            throw new InvalidKeyException("Invalid X25519 public key");
        }
        PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(AbstractC0694on.m6255w(f11178n, bArr2)));
        KeyAgreement keyAgreement = KeyAgreement.getInstance("XDH", provider);
        keyAgreement.init(privateKeyGeneratePrivate);
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        return keyAgreement.generateSecret();
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: b */
    public i51 mo4052b(i51 i51Var, rr1 rr1Var) {
        return i51Var.f5391a.isEmpty() ? i51Var : new i51(i51Var.f5391a.mo1770g(rr1Var), i51Var.f5393c, i51Var.f5392b);
    }

    @Override // p000.zd1
    /* JADX INFO: renamed from: c */
    public void mo6760c(int i, int i2) {
        ((so1) this.f11180b).f11826a.m7421e(i, i2);
    }

    @Override // p000.sn1
    /* JADX INFO: renamed from: d */
    public void mo6868d(dg1 dg1Var, List list, List list2) {
        super.mo6868d(dg1Var, list, list2);
        Iterator it = ((y31) this.f11180b).iterator();
        if (it.hasNext()) {
            throw hl0.m3739d(it);
        }
    }

    @Override // p000.zi0
    /* JADX INFO: renamed from: e */
    public Object mo2722e() {
        d10 d10Var = (d10) this.f11180b;
        return new k40((i12) d10Var.f2810c, (o51) d10Var.f2811d);
    }

    @Override // p000.zd1
    /* JADX INFO: renamed from: f */
    public void mo6761f(int i, int i2) {
        ((so1) this.f11180b).f11826a.m7418b(i, i2);
    }

    @Override // p000.InterfaceC0057b4
    /* JADX INFO: renamed from: g */
    public void mo892g(Object obj) {
        C0005a4 c0005a4 = (C0005a4) obj;
        at0 at0Var = (at0) this.f11180b;
        xs0 xs0Var = (xs0) at0Var.f968C.pollFirst();
        if (xs0Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = xs0Var.f14581a;
        int i = xs0Var.f14582b;
        hs0 hs0VarM4086z = at0Var.f981c.m4086z(str);
        if (hs0VarM4086z != null) {
            hs0VarM4086z.mo3837A(i, c0005a4.f51a, c0005a4.f52b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // p000.tr1
    public e51 getIndex() {
        return (e51) this.f11180b;
    }

    @Override // p000.sn1
    /* JADX INFO: renamed from: j */
    public void mo6869j(dg1 dg1Var, long j, List list, List list2) {
        super.mo6869j(dg1Var, j, list, list2);
        Iterator it = ((y31) this.f11180b).iterator();
        if (it.hasNext()) {
            throw hl0.m3739d(it);
        }
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: k */
    public i51 mo4068k(i51 i51Var, i51 i51Var2, C0844so c0844so) {
        boolean z = i51Var2.f5393c == ((e51) this.f11180b);
        rr1<zp1> rr1Var = i51Var2.f5391a;
        mb1.m5310r("Can't use IndexedNode that doesn't have filter's index", z);
        if (c0844so != null) {
            rr1<zp1> rr1Var2 = i51Var.f5391a;
            for (zp1 zp1Var : rr1Var2) {
                if (!rr1Var.mo1775l(zp1Var.f15691a)) {
                    c0844so.m7336a(new C0112cn(1, i51.m3971d(zp1Var.f15692b), zp1Var.f15691a, null));
                }
            }
            if (!rr1Var.mo1773j()) {
                for (zp1 zp1Var2 : rr1Var) {
                    C1067yo c1067yo = zp1Var2.f15691a;
                    rr1 rr1Var3 = zp1Var2.f15692b;
                    if (rr1Var2.mo1775l(c1067yo)) {
                        rr1 rr1VarMo1768e = rr1Var2.mo1768e(c1067yo);
                        if (!rr1VarMo1768e.equals(rr1Var3)) {
                            c0844so.m7336a(new C0112cn(4, i51.m3971d(rr1Var3), c1067yo, i51.m3971d(rr1VarMo1768e)));
                        }
                    } else {
                        c0844so.m7336a(new C0112cn(2, i51.m3971d(rr1Var3), c1067yo, null));
                    }
                }
            }
        }
        return i51Var2;
    }

    @Override // p000.InterfaceC0642ng
    /* JADX INFO: renamed from: l */
    public void mo5621l(C0926uv c0926uv) {
        boolean z = c0926uv.f13008b == 0;
        AbstractC0679og abstractC0679og = (AbstractC0679og) this.f11180b;
        if (z) {
            abstractC0679og.m5868h(null, ((py0) abstractC0679og).f10588y);
            return;
        }
        z42 z42Var = abstractC0679og.f9006o;
        if (z42Var != null) {
            ((zy0) z42Var.f15249a).onConnectionFailed(c0926uv);
        }
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: m */
    public boolean mo4072m() {
        return false;
    }

    @Override // p000.InterfaceC0489jb
    /* JADX INFO: renamed from: n */
    public h20 mo4426n(AssetManager assetManager, String str) {
        return new al0(assetManager, str, 1);
    }

    @Override // p000.InterfaceC1074yv
    /* JADX INFO: renamed from: o */
    public void mo4427o(String str) {
        ((TaskCompletionSource) this.f11180b).setResult(str);
    }

    @Override // p000.tq2
    /* JADX INFO: renamed from: p */
    public Cursor mo4428p(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.f11180b).query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f11176f, "kind = 1 AND video_id = ?", new String[]{lastPathSegment}, null);
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: q */
    public i51 mo4078q(i51 i51Var, C1067yo c1067yo, rr1 rr1Var, iw1 iw1Var, sr1 sr1Var, C0844so c0844so) {
        mb1.m5310r("The index must match the filter", i51Var.f5393c == ((e51) this.f11180b));
        rr1 rr1Var2 = i51Var.f5391a;
        rr1 rr1VarMo1768e = rr1Var2.mo1768e(c1067yo);
        if (!rr1VarMo1768e.mo1771h(iw1Var).equals(rr1Var.mo1771h(iw1Var)) || rr1VarMo1768e.isEmpty() != rr1Var.isEmpty()) {
            if (c0844so != null) {
                if (rr1Var.isEmpty()) {
                    if (rr1Var2.mo1775l(c1067yo)) {
                        c0844so.m7336a(new C0112cn(1, i51.m3971d(rr1VarMo1768e), c1067yo, null));
                    } else {
                        mb1.m5310r("A child remove without an old child only makes sense on a leaf node", rr1Var2.mo1773j());
                    }
                } else if (rr1VarMo1768e.isEmpty()) {
                    c0844so.m7336a(new C0112cn(2, i51.m3971d(rr1Var), c1067yo, null));
                } else {
                    c0844so.m7336a(new C0112cn(4, i51.m3971d(rr1Var), c1067yo, i51.m3971d(rr1VarMo1768e)));
                }
            }
            if (!rr1Var2.mo1773j() || !rr1Var.isEmpty()) {
                return i51Var.m3973q(c1067yo, rr1Var);
            }
        }
        return i51Var;
    }

    @Override // p000.eu1
    /* JADX INFO: renamed from: r */
    public y23 mo2816r(View view, y23 y23Var) {
        y23 y23VarMo2574b;
        m23 g23Var;
        boolean z = true;
        boolean z2 = false;
        switch (this.f11179a) {
            case 6:
                int iM8720d = y23Var.m8720d();
                LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) this.f11180b;
                int iM8720d2 = y23Var.m8720d();
                ActionBarContextView actionBarContextView = layoutInflaterFactory2C0752q7.f10740A;
                if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C0752q7.f10740A.getLayoutParams();
                    if (layoutInflaterFactory2C0752q7.f10740A.isShown()) {
                        if (layoutInflaterFactory2C0752q7.f10773h0 == null) {
                            layoutInflaterFactory2C0752q7.f10773h0 = new Rect();
                            layoutInflaterFactory2C0752q7.f10774i0 = new Rect();
                        }
                        Rect rect = layoutInflaterFactory2C0752q7.f10773h0;
                        Rect rect2 = layoutInflaterFactory2C0752q7.f10774i0;
                        rect.set(y23Var.m8718b(), y23Var.m8720d(), y23Var.m8719c(), y23Var.m8717a());
                        a61 a61VarMo5527h = y23Var.f14701a.mo5527h(2);
                        ViewGroup viewGroup = layoutInflaterFactory2C0752q7.f10746G;
                        if (Build.VERSION.SDK_INT >= 29) {
                            boolean z3 = m03.f7574a;
                            AbstractC0978w9.m8197a(viewGroup, rect, rect2);
                        } else {
                            if (!m03.f7574a) {
                                m03.f7574a = true;
                                try {
                                    Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                                    m03.f7575b = declaredMethod;
                                    if (!declaredMethod.isAccessible()) {
                                        m03.f7575b.setAccessible(true);
                                    }
                                    break;
                                } catch (NoSuchMethodException unused) {
                                }
                            }
                            Method method = m03.f7575b;
                            if (method != null) {
                                try {
                                    method.invoke(viewGroup, rect, rect2);
                                    break;
                                } catch (Exception unused2) {
                                }
                            }
                        }
                        a61 a61VarM96c = a61.m96c(Math.max(0, a61VarMo5527h.f76a - rect2.left), Math.max(0, a61VarMo5527h.f77b - rect2.top), Math.max(0, a61VarMo5527h.f78c - rect2.right), Math.max(0, a61VarMo5527h.f79d - rect2.bottom));
                        int i = a61VarM96c.f78c;
                        int i2 = marginLayoutParams.leftMargin;
                        int i3 = a61VarM96c.f76a;
                        if (i2 == i3 && marginLayoutParams.rightMargin == i) {
                            z = false;
                        } else {
                            marginLayoutParams.leftMargin = i3;
                            marginLayoutParams.rightMargin = i;
                        }
                        ActionBarContextView actionBarContextView2 = layoutInflaterFactory2C0752q7.f10740A;
                        int i4 = rect.left - i3;
                        int i5 = rect.top;
                        int i6 = rect.right - i;
                        actionBarContextView2.f460A = i4;
                        actionBarContextView2.f461B = i5;
                        actionBarContextView2.f462C = i6;
                        actionBarContextView2.m321k();
                        if (!layoutInflaterFactory2C0752q7.f10752M && rect.top > 0) {
                            iM8720d2 = 0;
                        }
                        z2 = z;
                    }
                    if (z2) {
                        layoutInflaterFactory2C0752q7.f10740A.setLayoutParams(marginLayoutParams);
                    }
                }
                if (iM8720d != iM8720d2) {
                    int iM8718b = y23Var.m8718b();
                    int iM8719c = y23Var.m8719c();
                    int iM8717a = y23Var.m8717a();
                    int i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 36) {
                        g23Var = new l23(y23Var);
                    } else if (i7 >= 35) {
                        g23Var = new k23(y23Var);
                    } else if (i7 >= 34) {
                        g23Var = new j23(y23Var);
                    } else if (i7 >= 31) {
                        g23Var = new i23(y23Var);
                    } else if (i7 >= 30) {
                        g23Var = new h23(y23Var);
                    } else {
                        g23Var = i7 >= 29 ? new g23(y23Var) : new e23(y23Var);
                    }
                    g23Var.mo2576h(a61.m96c(iM8718b, iM8720d2, iM8719c, iM8717a));
                    y23VarMo2574b = g23Var.mo2574b();
                } else {
                    y23VarMo2574b = y23Var;
                }
                WeakHashMap weakHashMap = fz2.f4305a;
                WindowInsets windowInsetsM8721f = y23VarMo2574b.m8721f();
                if (windowInsetsM8721f == null) {
                    return y23VarMo2574b;
                }
                WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsM8721f);
                return !windowInsetsOnApplyWindowInsets.equals(windowInsetsM8721f) ? y23.m8716g(windowInsetsOnApplyWindowInsets, view) : y23VarMo2574b;
            default:
                v23 v23Var = y23Var.f14701a;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f11180b;
                if (!Objects.equals(coordinatorLayout.f627t, y23Var)) {
                    coordinatorLayout.f627t = y23Var;
                    boolean z4 = y23Var.m8720d() > 0;
                    coordinatorLayout.f628u = z4;
                    coordinatorLayout.setWillNotDraw(!z4 && coordinatorLayout.getBackground() == null);
                    if (!v23Var.mo5764r()) {
                        int childCount = coordinatorLayout.getChildCount();
                        for (int i8 = 0; i8 < childCount; i8++) {
                            View childAt = coordinatorLayout.getChildAt(i8);
                            WeakHashMap weakHashMap2 = fz2.f4305a;
                            if (!childAt.getFitsSystemWindows() || ((C0853sx) childAt.getLayoutParams()).f12136a == null || !v23Var.mo5764r()) {
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                }
                return y23Var;
        }
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new C0526kb(0, (AssetManager) this.f11180b, this);
    }

    @Override // p000.zd1
    /* JADX INFO: renamed from: t */
    public void mo6762t(int i, int i2) {
        ((so1) this.f11180b).f11826a.m7419c(i, null, i2);
    }

    @Override // p000.zd1
    /* JADX INFO: renamed from: u */
    public void mo6763u(int i, int i2) {
        ((so1) this.f11180b).f11826a.m7420d(i, i2);
    }

    @Override // p000.e41
    /* JADX INFO: renamed from: w */
    public Object mo823w(iw1 iw1Var, Object obj, Object obj2) {
        return ((C0363fv) obj2).m3160a(((iw1) this.f11180b).m4222q(iw1Var), (rr1) obj);
    }

    @Override // p000.InterfaceC1074yv
    /* JADX INFO: renamed from: x */
    public void mo4432x(String str) {
        ((TaskCompletionSource) this.f11180b).setException(new Exception(str));
    }

    /* JADX INFO: renamed from: z */
    public InterfaceC1002wx m6870z(InterfaceC1002wx interfaceC1002wx) {
        return interfaceC1002wx instanceof v62 ? interfaceC1002wx : new C0519k4(-((sj1) this.f11180b).m7300g(), interfaceC1002wx);
    }

    public C0777qv(AbstractC0679og abstractC0679og) {
        this.f11179a = 10;
        Objects.requireNonNull(abstractC0679og);
        this.f11180b = abstractC0679og;
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: i */
    public C0777qv mo4065i() {
        return this;
    }

    public C0777qv(C0844so c0844so) {
        this.f11179a = 21;
        this.f11180b = Collections.unmodifiableMap(new HashMap(c0844so.f12075a));
    }

    public C0777qv(LinearLayout linearLayout, CheckBox checkBox) {
        this.f11179a = 15;
        this.f11180b = checkBox;
    }

    public C0777qv(oe3 oe3Var) {
        this.f11179a = 12;
        byte[] bArr = z61.f15270a;
        if (oe3Var != null) {
            this.f11180b = oe3Var;
            oe3Var.f8967a = this;
        } else {
            C0933v1.m7865l("output");
            throw null;
        }
    }

    /* JADX INFO: renamed from: h */
    public void mo112h(int i) {
    }

    /* JADX INFO: renamed from: v */
    public void mo113v(int i) {
    }

    public /* synthetic */ C0777qv(Object obj, int i) {
        this.f11179a = i;
        this.f11180b = obj;
    }

    public C0777qv(ArrayList arrayList, rn1 rn1Var) {
        this.f11179a = 26;
        this.f11180b = y31.m8731y(arrayList);
    }

    public C0777qv(EditText editText) {
        this.f11179a = 16;
        this.f11180b = new C0097c8(editText, 29);
    }

    /* JADX INFO: renamed from: y */
    public void mo983y(int i, float f) {
    }
}
