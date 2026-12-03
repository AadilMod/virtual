package p000;

import com.aadil.virtual.helper.AadilGuest;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0331f implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3729a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3730b;

    public /* synthetic */ C0331f(Object obj, int i) {
        this.f3729a = i;
        this.f3730b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0296 A[Catch: all -> 0x0232, TRY_LEAVE, TryCatch #10 {all -> 0x0232, blocks: (B:26:0x00e6, B:28:0x00f4, B:29:0x0100, B:39:0x0160, B:41:0x016a, B:89:0x0231, B:85:0x0228, B:92:0x0236, B:121:0x0296, B:127:0x02b4, B:118:0x0290, B:133:0x02bf, B:136:0x02ce, B:137:0x02d5, B:138:0x02d6, B:139:0x02d9, B:140:0x02da, B:141:0x02ef, B:82:0x0223, B:115:0x028b, B:42:0x0173, B:44:0x017c, B:47:0x018d, B:73:0x0212, B:69:0x020b, B:76:0x0216, B:77:0x021b, B:30:0x0109, B:32:0x0112, B:38:0x013e, B:130:0x02b7, B:131:0x02bc), top: B:233:0x00e6, inners: #3, #8, #11, #12 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:237:0x02f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.tt0
    public final Object invoke() {
        int iM262Q;
        ol0 ol0Var;
        m42 m42Var;
        Throwable th;
        wv1 wv1Var;
        Throwable th2;
        Throwable th3;
        wv1 wv1Var2;
        int i = this.f3729a;
        int i2 = -1;
        int i3 = 0;
        boolean z = false;
        fu2 fu2Var = fu2.f4218a;
        Object obj = this.f3730b;
        switch (i) {
            case 0:
                Set set = AadilGuest.f1805a;
                System.load((String) obj);
                return fu2Var;
            case 1:
                return C0598m9.m5273e((C0782r) obj);
            case 2:
                ((C0257cz) obj).m2102W(true);
                return fu2Var;
            case 3:
                v82[] v82VarArr = ((yb0) obj).f14822c;
                ArrayList arrayList = new ArrayList(v82VarArr.length);
                int length = v82VarArr.length;
                while (i3 < length) {
                    arrayList.add(v82VarArr[i3].mo5642q());
                    i3++;
                }
                HashSet hashSet = new HashSet(ui1.m7721R(AbstractC0699os.m6302H(arrayList, 12)));
                AbstractC0617ms.m5440Z(arrayList, hashSet);
                return hashSet;
            case 4:
                gv0 gv0Var = (gv0) obj;
                gv0Var.f4704f = true;
                gv0Var.m3520a();
                ks0 ks0Var = gv0Var.f4699a;
                MainActivity mainActivity = ks0Var instanceof MainActivity ? (MainActivity) ks0Var : null;
                if (mainActivity != null) {
                    mainActivity.m1486s(new jv2(), "upgrade");
                }
                return fu2Var;
            case 5:
                ((iv0) obj).invoke();
                return fu2Var;
            case 6:
                ((jv0) obj).invoke();
                return fu2Var;
            case 7:
                return (List) obj;
            case 8:
                Http2Connection http2Connection = (Http2Connection) obj;
                Settings settings = Http2Connection.f9676F;
                http2Connection.getClass();
                try {
                    http2Connection.f9679C.m6162z(2, 0, false);
                    break;
                } catch (IOException e) {
                    ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                    http2Connection.m6129f(errorCode, errorCode, e);
                }
                return fu2Var;
            case 9:
                return new ku1((mu1) obj);
            case 10:
                ld1 ld1Var = new ld1(10);
                ArrayList arrayList2 = ((n42) obj).f8207c;
                int size = arrayList2.size();
                boolean z2 = false;
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    Object obj3 = (cj2) obj2;
                    if (obj3 instanceof qc1) {
                        if (!z2) {
                            ld1Var.add(ni2.f8487d);
                            z2 = true;
                        }
                        ld1Var.add(obj3);
                    } else if (obj3 instanceof ni2) {
                        ni2 ni2Var = (ni2) obj3;
                        av1[] av1VarArr = ni2Var.f8488c;
                        int length2 = av1VarArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 < length2) {
                                ni0 ni0Var = av1VarArr[i5].f1018a;
                                ik0 ik0Var = ni0Var instanceof ik0 ? (ik0) ni0Var : null;
                                if (!mb1.m5298b(ik0Var != null ? ik0Var.f5632b : null, "__name__")) {
                                    i5++;
                                }
                            } else {
                                i5 = -1;
                            }
                        }
                        if (i5 < 0) {
                            List listAsList = Arrays.asList(av1VarArr);
                            listAsList.getClass();
                            ik0 ik0Var2 = ik0.f5630c;
                            ik0Var2.getClass();
                            ni2Var = new ni2((av1[]) AbstractC0617ms.m5434T(listAsList, new av1(ik0Var2, zu1.f15737b)).toArray(new av1[0]), ni2Var.f1722b);
                        }
                        ld1Var.add(ni2Var);
                        z2 = true;
                    } else {
                        ld1Var.add(obj3);
                    }
                }
                if (!z2) {
                    ld1Var.add(ni2.f8487d);
                }
                return AbstractC0694on.m6236b(ld1Var);
            case 11:
                r82 r82Var = (r82) obj;
                ClassLoader classLoader = r82Var.f11406b;
                ol0 ol0Var2 = r82Var.f11407c;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList3 = new ArrayList();
                int size2 = list.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj4 = list.get(i6);
                    i6++;
                    URL url = (URL) obj4;
                    url.getClass();
                    if (mb1.m5298b(url.getProtocol(), "file")) {
                        String str = hw1.f5262b;
                        String string = new File(url.toURI()).toString();
                        string.getClass();
                        wv1Var2 = new wv1(ol0Var2, di1.m2252r(string));
                    } else {
                        wv1Var2 = null;
                    }
                    if (wv1Var2 != null) {
                        arrayList3.add(wv1Var2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList list2 = Collections.list(resources2);
                list2.getClass();
                ArrayList arrayList4 = new ArrayList();
                int size3 = list2.size();
                int i7 = 0;
                while (i7 < size3) {
                    int i8 = i7 + 1;
                    URL url2 = (URL) list2.get(i7);
                    url2.getClass();
                    String string2 = url2.toString();
                    string2.getClass();
                    if (il2.m4153G(string2, "jar:file:", z) && (iM262Q = al2.m262Q(string2, 6, "!")) != i2) {
                        String str2 = hw1.f5262b;
                        String string3 = new File(URI.create(string2.substring(4, iM262Q))).toString();
                        string3.getClass();
                        aa1 aa1VarMo1003f = ol0Var2.mo1003f(di1.m2252r(string3));
                        try {
                            long size4 = aa1VarMo1003f.size();
                            long j = size4 - 22;
                            if (j < 0) {
                                throw new IOException("not a zip: size=" + aa1VarMo1003f.size());
                            }
                            long jMax = Math.max(size4 - 65558, 0L);
                            long j2 = 0;
                            long j3 = j;
                            while (true) {
                                m42 m42Var2 = new m42(aa1VarMo1003f.m132f(j3));
                                try {
                                    if (m42Var2.m5219g() == 101010256) {
                                        boolean zM5231x = m42Var2.m5231x() & 65535;
                                        boolean zM5231x2 = m42Var2.m5231x() & 65535;
                                        long jM5231x = m42Var2.m5231x() & 65535;
                                        ol0Var = ol0Var2;
                                        if (jM5231x != (m42Var2.m5231x() & 65535) || zM5231x != 0 || zM5231x2 != 0) {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                        m42Var2.skip(4L);
                                        long jM5219g = ((long) m42Var2.m5219g()) & 4294967295L;
                                        int iM5231x = m42Var2.m5231x() & 65535;
                                        kg0 kg0Var = new kg0(iM5231x, jM5231x, jM5219g);
                                        m42Var2.m5232y(iM5231x);
                                        m42Var2.close();
                                        long j4 = j3 - 20;
                                        if (j4 > 0) {
                                            m42 m42Var3 = new m42(aa1VarMo1003f.m132f(j4));
                                            try {
                                                if (m42Var3.m5219g() == 117853008) {
                                                    int iM5219g = m42Var3.m5219g();
                                                    long jM5230w = m42Var3.m5230w();
                                                    if (m42Var3.m5219g() != 1 || iM5219g != 0) {
                                                        throw new IOException("unsupported zip: spanned");
                                                    }
                                                    m42 m42Var4 = new m42(aa1VarMo1003f.m132f(jM5230w));
                                                    try {
                                                        int iM5219g2 = m42Var4.m5219g();
                                                        if (iM5219g2 != 101075792) {
                                                            throw new IOException("bad zip: expected " + lt2.m5179x(101075792) + " but was " + lt2.m5179x(iM5219g2));
                                                        }
                                                        m42Var4.skip(12L);
                                                        int iM5219g3 = m42Var4.m5219g();
                                                        int iM5219g4 = m42Var4.m5219g();
                                                        long jM5230w2 = m42Var4.m5230w();
                                                        if (jM5230w2 != m42Var4.m5230w() || iM5219g3 != 0 || iM5219g4 != 0) {
                                                            throw new IOException("unsupported zip: spanned");
                                                        }
                                                        m42Var4.skip(8L);
                                                        kg0 kg0Var2 = new kg0(iM5231x, jM5230w2, m42Var4.m5230w());
                                                        try {
                                                            m42Var4.close();
                                                            th3 = null;
                                                        } catch (Throwable th4) {
                                                            th3 = th4;
                                                        }
                                                        kg0Var = kg0Var2;
                                                        if (th3 != null) {
                                                            throw th3;
                                                        }
                                                    } catch (Throwable th5) {
                                                        try {
                                                            m42Var4.close();
                                                        } catch (Throwable th6) {
                                                            r43.m6894b(th5, th6);
                                                        }
                                                        th3 = th5;
                                                    }
                                                }
                                                try {
                                                    m42Var3.close();
                                                    th2 = null;
                                                } catch (Throwable th7) {
                                                    th2 = th7;
                                                }
                                            } catch (Throwable th8) {
                                                try {
                                                    m42Var3.close();
                                                } catch (Throwable th9) {
                                                    r43.m6894b(th8, th9);
                                                }
                                                th2 = th8;
                                            }
                                            if (th2 != null) {
                                                throw th2;
                                            }
                                        }
                                        kg0 kg0Var3 = kg0Var;
                                        ArrayList arrayList5 = new ArrayList();
                                        m42 m42Var5 = new m42(aa1VarMo1003f.m132f(kg0Var3.f6774b));
                                        try {
                                            long j5 = kg0Var3.f6773a;
                                            while (j2 < j5) {
                                                j43 j43VarM5151G = lt2.m5151G(m42Var5);
                                                m42Var = m42Var5;
                                                long j6 = j5;
                                                try {
                                                    if (j43VarM5151G.f6001b >= kg0Var3.f6774b) {
                                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                                    }
                                                    hw1 hw1Var = r82.f11405e;
                                                    if (di1.m2247i(j43VarM5151G.f6000a)) {
                                                        arrayList5.add(j43VarM5151G);
                                                    }
                                                    j2++;
                                                    m42Var5 = m42Var;
                                                    j5 = j6;
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    Throwable th11 = th;
                                                    try {
                                                        m42Var.close();
                                                    } catch (Throwable th12) {
                                                        r43.m6894b(th11, th12);
                                                    }
                                                    th = th11;
                                                    if (th == null) {
                                                        throw th;
                                                    }
                                                    lt2.m5163h(arrayList5);
                                                    k43 k43Var = new k43();
                                                    try {
                                                        aa1VarMo1003f.close();
                                                        break;
                                                    } catch (Throwable unused) {
                                                    }
                                                    wv1Var = new wv1(k43Var, r82.f11405e);
                                                    if (wv1Var != null) {
                                                        arrayList4.add(wv1Var);
                                                    }
                                                    i7 = i8;
                                                    ol0Var2 = ol0Var;
                                                    i2 = -1;
                                                    z = false;
                                                }
                                                break;
                                            }
                                            try {
                                                m42Var5.close();
                                                th = null;
                                            } catch (Throwable th13) {
                                                th = th13;
                                            }
                                        } catch (Throwable th14) {
                                            th = th14;
                                            m42Var = m42Var5;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        lt2.m5163h(arrayList5);
                                        k43 k43Var2 = new k43();
                                        aa1VarMo1003f.close();
                                        wv1Var = new wv1(k43Var2, r82.f11405e);
                                        break;
                                        if (aa1VarMo1003f != null) {
                                            throw th;
                                        }
                                        try {
                                            aa1VarMo1003f.close();
                                            throw th;
                                        } catch (Throwable th15) {
                                            r43.m6894b(th, th15);
                                            throw th;
                                        }
                                    }
                                    ol0 ol0Var3 = ol0Var2;
                                    m42Var2.close();
                                    j3--;
                                    if (j3 < jMax) {
                                        throw new IOException("not a zip: end of central directory signature not found");
                                    }
                                    ol0Var2 = ol0Var3;
                                } catch (Throwable th16) {
                                    m42Var2.close();
                                    throw th16;
                                }
                            }
                        } catch (Throwable th17) {
                            if (aa1VarMo1003f != null) {
                                throw th17;
                            }
                            aa1VarMo1003f.close();
                            throw th17;
                        }
                    } else {
                        ol0Var = ol0Var2;
                        wv1Var = null;
                    }
                    if (wv1Var != null) {
                        arrayList4.add(wv1Var);
                    }
                    i7 = i8;
                    ol0Var2 = ol0Var;
                    i2 = -1;
                    z = false;
                }
                return AbstractC0617ms.m5433S(arrayList3, arrayList4);
            case 12:
                return yx0.m8970k((tz2) obj);
            case 13:
                rc2 rc2Var = (rc2) obj;
                rc2Var.mo3682i().m4445a(new o42(rc2Var, i3));
                return fu2Var;
            default:
                return obj;
        }
    }
}
