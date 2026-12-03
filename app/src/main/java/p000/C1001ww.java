package p000;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: ww */
/* JADX INFO: loaded from: classes.dex */
public final class C1001ww extends C0964vw {

    /* JADX INFO: renamed from: A0 */
    public C0024an[] f14113A0;

    /* JADX INFO: renamed from: B0 */
    public C0024an[] f14114B0;

    /* JADX INFO: renamed from: C0 */
    public int f14115C0;

    /* JADX INFO: renamed from: D0 */
    public boolean f14116D0;

    /* JADX INFO: renamed from: E0 */
    public boolean f14117E0;

    /* JADX INFO: renamed from: F0 */
    public WeakReference f14118F0;

    /* JADX INFO: renamed from: G0 */
    public WeakReference f14119G0;

    /* JADX INFO: renamed from: H0 */
    public WeakReference f14120H0;

    /* JADX INFO: renamed from: I0 */
    public WeakReference f14121I0;

    /* JADX INFO: renamed from: J0 */
    public final HashSet f14122J0;

    /* JADX INFO: renamed from: K0 */
    public final C0643nh f14123K0;

    /* JADX INFO: renamed from: p0 */
    public ArrayList f14124p0 = new ArrayList();

    /* JADX INFO: renamed from: q0 */
    public final o51 f14125q0 = new o51(this);

    /* JADX INFO: renamed from: r0 */
    public final j70 f14126r0;

    /* JADX INFO: renamed from: s0 */
    public int f14127s0;

    /* JADX INFO: renamed from: t0 */
    public C0621mw f14128t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f14129u0;

    /* JADX INFO: renamed from: v0 */
    public final ed1 f14130v0;

    /* JADX INFO: renamed from: w0 */
    public int f14131w0;

    /* JADX INFO: renamed from: x0 */
    public int f14132x0;

    /* JADX INFO: renamed from: y0 */
    public int f14133y0;

    /* JADX INFO: renamed from: z0 */
    public int f14134z0;

    public C1001ww() {
        j70 j70Var = new j70();
        j70Var.f6043b = true;
        j70Var.f6044c = true;
        j70Var.f6046e = new ArrayList();
        new ArrayList();
        j70Var.f6047f = null;
        j70Var.f6048g = new C0643nh();
        j70Var.f6049h = new ArrayList();
        j70Var.f6042a = this;
        j70Var.f6045d = this;
        this.f14126r0 = j70Var;
        this.f14128t0 = null;
        this.f14129u0 = false;
        this.f14130v0 = new ed1();
        this.f14133y0 = 0;
        this.f14134z0 = 0;
        this.f14113A0 = new C0024an[4];
        this.f14114B0 = new C0024an[4];
        this.f14115C0 = 257;
        this.f14116D0 = false;
        this.f14117E0 = false;
        this.f14118F0 = null;
        this.f14119G0 = null;
        this.f14120H0 = null;
        this.f14121I0 = null;
        this.f14122J0 = new HashSet();
        this.f14123K0 = new C0643nh();
    }

    /* JADX INFO: renamed from: R */
    public static void m8361R(C0964vw c0964vw, C0621mw c0621mw, C0643nh c0643nh) {
        int i;
        int i2;
        if (c0621mw == null) {
            return;
        }
        int i3 = c0964vw.f13599f0;
        int[] iArr = c0964vw.f13622t;
        if (i3 == 8 || (c0964vw instanceof z01) || (c0964vw instanceof C0385gg)) {
            c0643nh.f8471e = 0;
            c0643nh.f8472f = 0;
            return;
        }
        int[] iArr2 = c0964vw.f13617o0;
        c0643nh.f8467a = iArr2[0];
        c0643nh.f8468b = iArr2[1];
        c0643nh.f8469c = c0964vw.m8074o();
        c0643nh.f8470d = c0964vw.m8070i();
        c0643nh.f8475i = false;
        c0643nh.f8476j = 0;
        boolean z = c0643nh.f8467a == 3;
        boolean z2 = c0643nh.f8468b == 3;
        boolean z3 = z && c0964vw.f13583V > 0.0f;
        boolean z4 = z2 && c0964vw.f13583V > 0.0f;
        if (z && c0964vw.m8077r(0) && c0964vw.f13620r == 0 && !z3) {
            c0643nh.f8467a = 2;
            if (z2 && c0964vw.f13621s == 0) {
                c0643nh.f8467a = 1;
            }
            z = false;
        }
        if (z2 && c0964vw.m8077r(1) && c0964vw.f13621s == 0 && !z4) {
            c0643nh.f8468b = 2;
            if (z && c0964vw.f13620r == 0) {
                c0643nh.f8468b = 1;
            }
            z2 = false;
        }
        if (c0964vw.mo3382y()) {
            c0643nh.f8467a = 1;
            z = false;
        }
        if (c0964vw.mo3383z()) {
            c0643nh.f8468b = 1;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                c0643nh.f8467a = 1;
            } else if (!z2) {
                if (c0643nh.f8468b == 1) {
                    i2 = c0643nh.f8470d;
                } else {
                    c0643nh.f8467a = 2;
                    c0621mw.m5474b(c0964vw, c0643nh);
                    i2 = c0643nh.f8472f;
                }
                c0643nh.f8467a = 1;
                c0643nh.f8469c = (int) (c0964vw.f13583V * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                c0643nh.f8468b = 1;
            } else if (!z) {
                if (c0643nh.f8467a == 1) {
                    i = c0643nh.f8469c;
                } else {
                    c0643nh.f8468b = 2;
                    c0621mw.m5474b(c0964vw, c0643nh);
                    i = c0643nh.f8471e;
                }
                c0643nh.f8468b = 1;
                int i4 = c0964vw.f13584W;
                float f = c0964vw.f13583V;
                if (i4 == -1) {
                    c0643nh.f8470d = (int) (i / f);
                } else {
                    c0643nh.f8470d = (int) (f * i);
                }
            }
        }
        c0621mw.m5474b(c0964vw, c0643nh);
        c0964vw.m8061K(c0643nh.f8471e);
        c0964vw.m8058H(c0643nh.f8472f);
        c0964vw.f13566E = c0643nh.f8474h;
        int i5 = c0643nh.f8473g;
        c0964vw.f13587Z = i5;
        c0964vw.f13566E = i5 > 0;
        c0643nh.f8476j = 0;
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: A */
    public final void mo8053A() {
        this.f14130v0.m2671t();
        this.f14131w0 = 0;
        this.f14132x0 = 0;
        this.f14124p0.clear();
        super.mo8053A();
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: C */
    public final void mo8055C(o51 o51Var) {
        super.mo8055C(o51Var);
        int size = this.f14124p0.size();
        for (int i = 0; i < size; i++) {
            ((C0964vw) this.f14124p0.get(i)).mo8055C(o51Var);
        }
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: L */
    public final void mo8062L(boolean z, boolean z2) {
        super.mo8062L(z, z2);
        int size = this.f14124p0.size();
        for (int i = 0; i < size; i++) {
            ((C0964vw) this.f14124p0.get(i)).mo8062L(z, z2);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m8362N(C0964vw c0964vw, int i) {
        if (i == 0) {
            int i2 = this.f14133y0 + 1;
            C0024an[] c0024anArr = this.f14114B0;
            if (i2 >= c0024anArr.length) {
                this.f14114B0 = (C0024an[]) Arrays.copyOf(c0024anArr, c0024anArr.length * 2);
            }
            C0024an[] c0024anArr2 = this.f14114B0;
            int i3 = this.f14133y0;
            c0024anArr2[i3] = new C0024an(c0964vw, 0, this.f14129u0);
            this.f14133y0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.f14134z0 + 1;
            C0024an[] c0024anArr3 = this.f14113A0;
            if (i4 >= c0024anArr3.length) {
                this.f14113A0 = (C0024an[]) Arrays.copyOf(c0024anArr3, c0024anArr3.length * 2);
            }
            C0024an[] c0024anArr4 = this.f14113A0;
            int i5 = this.f14134z0;
            c0024anArr4[i5] = new C0024an(c0964vw, 1, this.f14129u0);
            this.f14134z0 = i5 + 1;
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m8363O(ed1 ed1Var) {
        C1001ww c1001ww;
        ed1 ed1Var2;
        boolean zM8366S = m8366S(64);
        mo3380b(ed1Var, zM8366S);
        int size = this.f14124p0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C0964vw c0964vw = (C0964vw) this.f14124p0.get(i);
            boolean[] zArr = c0964vw.f13579R;
            zArr[0] = false;
            zArr[1] = false;
            if (c0964vw instanceof C0385gg) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                C0964vw c0964vw2 = (C0964vw) this.f14124p0.get(i2);
                if (c0964vw2 instanceof C0385gg) {
                    C0385gg c0385gg = (C0385gg) c0964vw2;
                    for (int i3 = 0; i3 < c0385gg.f4487q0; i3++) {
                        C0964vw c0964vw3 = c0385gg.f4486p0[i3];
                        if (c0385gg.f4489s0 || c0964vw3.mo3381c()) {
                            int i4 = c0385gg.f4488r0;
                            if (i4 == 0 || i4 == 1) {
                                c0964vw3.f13579R[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                c0964vw3.f13579R[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f14122J0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            C0964vw c0964vw4 = (C0964vw) this.f14124p0.get(i5);
            c0964vw4.getClass();
            if (c0964vw4 instanceof z01) {
                c0964vw4.mo3380b(ed1Var, zM8366S);
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            if (it.hasNext()) {
                ((C0964vw) it.next()).getClass();
                qm0.m6792b();
                return;
            } else if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C0964vw) it2.next()).mo3380b(ed1Var, zM8366S);
                }
                hashSet.clear();
            }
        }
        if (ed1.f3442q) {
            HashSet<C0964vw> hashSet2 = new HashSet();
            for (int i6 = 0; i6 < size; i6++) {
                C0964vw c0964vw5 = (C0964vw) this.f14124p0.get(i6);
                c0964vw5.getClass();
                if (!(c0964vw5 instanceof z01)) {
                    hashSet2.add(c0964vw5);
                }
            }
            c1001ww = this;
            ed1Var2 = ed1Var;
            c1001ww.m8064a(this, ed1Var2, hashSet2, this.f13617o0[0] == 2 ? 0 : 1, false);
            for (C0964vw c0964vw6 : hashSet2) {
                iw2.m4256f(c1001ww, ed1Var2, c0964vw6);
                c0964vw6.mo3380b(ed1Var2, zM8366S);
            }
        } else {
            c1001ww = this;
            ed1Var2 = ed1Var;
            for (int i7 = 0; i7 < size; i7++) {
                C0964vw c0964vw7 = (C0964vw) c1001ww.f14124p0.get(i7);
                if (c0964vw7 instanceof C1001ww) {
                    int[] iArr = c0964vw7.f13617o0;
                    int i8 = iArr[0];
                    int i9 = iArr[1];
                    if (i8 == 2) {
                        c0964vw7.m8059I(1);
                    }
                    if (i9 == 2) {
                        c0964vw7.m8060J(1);
                    }
                    c0964vw7.mo3380b(ed1Var2, zM8366S);
                    if (i8 == 2) {
                        c0964vw7.m8059I(i8);
                    }
                    if (i9 == 2) {
                        c0964vw7.m8060J(i9);
                    }
                } else {
                    iw2.m4256f(c1001ww, ed1Var2, c0964vw7);
                    if (!(c0964vw7 instanceof z01)) {
                        c0964vw7.mo3380b(ed1Var2, zM8366S);
                    }
                }
            }
        }
        if (c1001ww.f14133y0 > 0) {
            k61.m4668b(c1001ww, ed1Var2, null, 0);
        }
        if (c1001ww.f14134z0 > 0) {
            k61.m4668b(c1001ww, ed1Var2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX INFO: renamed from: P */
    public final boolean m8364P(int i, boolean z) {
        boolean z2;
        j70 j70Var = this.f14126r0;
        ArrayList arrayList = j70Var.f6046e;
        C1001ww c1001ww = j70Var.f6042a;
        boolean z3 = false;
        int iM8069h = c1001ww.m8069h(0);
        int iM8069h2 = c1001ww.m8069h(1);
        int iM8075p = c1001ww.m8075p();
        int iM8076q = c1001ww.m8076q();
        if (z && (iM8069h == 2 || iM8069h2 == 2)) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                s13 s13Var = (s13) obj;
                if (s13Var.f11770f == i && !s13Var.mo11k()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && iM8069h == 2) {
                    c1001ww.m8059I(1);
                    c1001ww.m8061K(j70Var.m4394d(c1001ww, 0));
                    c1001ww.f13594d.f11769e.mo4699d(c1001ww.m8074o());
                }
            } else if (z && iM8069h2 == 2) {
                c1001ww.m8060J(1);
                c1001ww.m8058H(j70Var.m4394d(c1001ww, 1));
                c1001ww.f13596e.f11769e.mo4699d(c1001ww.m8070i());
            }
        }
        int[] iArr = c1001ww.f13617o0;
        if (i == 0) {
            int i3 = iArr[0];
            if (i3 == 1 || i3 == 4) {
                int iM8074o = c1001ww.m8074o() + iM8075p;
                c1001ww.f13594d.f11773i.mo4699d(iM8074o);
                c1001ww.f13594d.f11769e.mo4699d(iM8074o - iM8075p);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            int i4 = iArr[1];
            if (i4 == 1 || i4 == 4) {
                int iM8070i = c1001ww.m8070i() + iM8076q;
                c1001ww.f13596e.f11773i.mo4699d(iM8070i);
                c1001ww.f13596e.f11769e.mo4699d(iM8070i - iM8076q);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        j70Var.m4397g();
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            s13 s13Var2 = (s13) obj2;
            if (s13Var2.f11770f == i && (s13Var2.f11766b != c1001ww || s13Var2.f11771g)) {
                s13Var2.mo9e();
            }
        }
        int size3 = arrayList.size();
        int i6 = 0;
        while (i6 < size3) {
            Object obj3 = arrayList.get(i6);
            i6++;
            s13 s13Var3 = (s13) obj3;
            if (s13Var3.f11770f == i && (z2 || s13Var3.f11766b != c1001ww)) {
                if (!s13Var3.f11772h.f6654j || !s13Var3.f11773i.f6654j || (!(s13Var3 instanceof C0076bn) && !s13Var3.f11769e.f6654j)) {
                    c1001ww.m8059I(iM8069h);
                    c1001ww.m8060J(iM8069h2);
                    return z3;
                }
            }
        }
        z3 = true;
        c1001ww.m8059I(iM8069h);
        c1001ww.m8060J(iM8069h2);
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:332:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:334:0x05da  */
    /* JADX WARN: Code duplicated, block: B:342:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:343:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:349:0x060f  */
    /* JADX WARN: Code duplicated, block: B:355:0x0628  */
    /* JADX WARN: Code duplicated, block: B:358:0x062e  */
    /* JADX WARN: Code duplicated, block: B:360:0x0636 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:362:0x063f  */
    /* JADX WARN: Code duplicated, block: B:363:0x0644  */
    /* JADX WARN: Code duplicated, block: B:368:0x0652  */
    /* JADX WARN: Code duplicated, block: B:372:0x065d  */
    /* JADX WARN: Code duplicated, block: B:375:0x0668 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:377:0x066e  */
    /* JADX WARN: Code duplicated, block: B:380:0x0676  */
    /* JADX WARN: Code duplicated, block: B:384:0x067d  */
    /* JADX WARN: Code duplicated, block: B:387:0x0687  */
    /* JADX WARN: Code duplicated, block: B:389:0x0693  */
    /* JADX WARN: Code duplicated, block: B:393:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:396:0x06b6 A[Catch: Exception -> 0x06c4, LOOP:12: B:395:0x06b4->B:396:0x06b6, LOOP_END, TryCatch #6 {Exception -> 0x06c4, blocks: (B:394:0x06a8, B:396:0x06b6, B:399:0x06cd), top: B:533:0x06a8 }] */
    /* JADX WARN: Code duplicated, block: B:404:0x06da A[Catch: Exception -> 0x0703, TRY_LEAVE, TryCatch #7 {Exception -> 0x0703, blocks: (B:402:0x06d4, B:404:0x06da), top: B:535:0x06d4 }] */
    /* JADX WARN: Code duplicated, block: B:420:0x0707  */
    /* JADX WARN: Code duplicated, block: B:423:0x070f A[Catch: Exception -> 0x06f7, TryCatch #3 {Exception -> 0x06f7, blocks: (B:409:0x06f0, B:421:0x070b, B:423:0x070f, B:425:0x0715, B:426:0x072f, B:428:0x0733, B:430:0x0739, B:434:0x074f, B:437:0x075a, B:439:0x075e, B:441:0x0764), top: B:527:0x06f0 }] */
    /* JADX WARN: Code duplicated, block: B:428:0x0733 A[Catch: Exception -> 0x06f7, TryCatch #3 {Exception -> 0x06f7, blocks: (B:409:0x06f0, B:421:0x070b, B:423:0x070f, B:425:0x0715, B:426:0x072f, B:428:0x0733, B:430:0x0739, B:434:0x074f, B:437:0x075a, B:439:0x075e, B:441:0x0764), top: B:527:0x06f0 }] */
    /* JADX WARN: Code duplicated, block: B:439:0x075e A[Catch: Exception -> 0x06f7, TryCatch #3 {Exception -> 0x06f7, blocks: (B:409:0x06f0, B:421:0x070b, B:423:0x070f, B:425:0x0715, B:426:0x072f, B:428:0x0733, B:430:0x0739, B:434:0x074f, B:437:0x075a, B:439:0x075e, B:441:0x0764), top: B:527:0x06f0 }] */
    /* JADX WARN: Code duplicated, block: B:453:0x0789  */
    /* JADX WARN: Code duplicated, block: B:460:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:462:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:464:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:466:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:469:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:471:0x07f8 A[LOOP:15: B:470:0x07f6->B:471:0x07f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:475:0x080b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:480:0x0818 A[LOOP:14: B:479:0x0816->B:480:0x0818, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:483:0x084d  */
    /* JADX WARN: Code duplicated, block: B:485:0x0853  */
    /* JADX WARN: Code duplicated, block: B:487:0x085f  */
    /* JADX WARN: Code duplicated, block: B:492:0x087f  */
    /* JADX WARN: Code duplicated, block: B:493:0x088b  */
    /* JADX WARN: Code duplicated, block: B:496:0x089e  */
    /* JADX WARN: Code duplicated, block: B:497:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:499:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:501:0x08b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:504:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:507:0x08c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:512:0x08de  */
    /* JADX WARN: Code duplicated, block: B:514:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:518:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:535:0x06d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x0698 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x08e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x012c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r32v0, types: [vw, ww] */
    /* JADX WARN: Type inference failed for: r3v67, types: [int] */
    /* JADX WARN: Type inference failed for: r5v53, types: [int] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v74, types: [int] */
    /* JADX WARN: Type inference failed for: r8v22, types: [int] */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: Q */
    public final void m8365Q() {
        ?? r21;
        int i;
        int i2;
        int i3;
        int i4;
        C0438hw c0438hw;
        C0438hw c0438hw2;
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        int i5;
        int i6;
        boolean zM8366S;
        ?? r12;
        int i7;
        boolean z4;
        boolean z5;
        int i8;
        C0438hw c0438hw3;
        boolean z6;
        boolean z7;
        int i9;
        boolean z8;
        int iMax;
        ?? r9;
        ?? r17;
        boolean z9;
        int iMax2;
        ?? r0;
        boolean z10;
        boolean z11;
        ?? r1;
        int i10;
        boolean z12;
        ?? r2;
        boolean z13;
        ?? r3;
        int i11;
        int iMax3;
        int iMax4;
        int iMax5;
        int iMax6;
        boolean zM8366S2;
        int size;
        int i12;
        boolean z14;
        C0964vw c0964vw;
        boolean z15;
        int i13;
        WeakReference weakReference;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        C0438hw c0438hw4;
        C0964vw c0964vw2;
        int i14;
        int i15;
        int i16;
        int i17;
        char c2;
        r13 r13Var;
        r13 r13Var2;
        int i18;
        int iM8074o;
        int size2;
        int i19;
        int i20;
        r13 r13Var3;
        int iM6886b;
        int iM6886b2;
        r13 r13Var4;
        r13 r13Var5;
        int i21;
        boolean z16;
        boolean[] zArr = iw2.f5852f;
        this.f13585X = 0;
        this.f13586Y = 0;
        this.f14116D0 = false;
        this.f14117E0 = false;
        int size3 = this.f14124p0.size();
        int iMax7 = Math.max(0, m8074o());
        int iMax8 = Math.max(0, m8070i());
        int[] iArr = this.f13617o0;
        int i22 = iArr[1];
        int i23 = iArr[0];
        int i24 = this.f14127s0;
        C0438hw c0438hw5 = this.f13570I;
        C0438hw c0438hw6 = this.f13569H;
        if (i24 == 0 && iw2.m4261k(this.f14115C0, 1)) {
            C0621mw c0621mw = this.f14128t0;
            int i25 = iArr[0];
            int i26 = iArr[1];
            m8054B();
            ArrayList arrayList = this.f14124p0;
            int size4 = arrayList.size();
            for (int i27 = 0; i27 < size4; i27++) {
                ((C0964vw) arrayList.get(i27)).m8054B();
            }
            boolean z17 = this.f14129u0;
            if (i25 == 1) {
                m8056F(0, m8074o());
            } else {
                c0438hw6.m3900i(0);
                this.f13585X = 0;
            }
            int i28 = 0;
            boolean z18 = false;
            boolean z19 = false;
            while (i28 < size4) {
                int i29 = i28;
                C0964vw c0964vw3 = (C0964vw) arrayList.get(i28);
                int[] iArr2 = iArr;
                if (c0964vw3 instanceof z01) {
                    z01 z01Var = (z01) c0964vw3;
                    z16 = z18;
                    if (z01Var.f15191t0 == 1) {
                        int i30 = z01Var.f15188q0;
                        if (i30 != -1) {
                            z01Var.m8989N(i30);
                        } else if (z01Var.f15189r0 != -1 && mo3382y()) {
                            z01Var.m8989N(m8074o() - z01Var.f15189r0);
                        } else if (mo3382y()) {
                            z01Var.m8989N((int) ((z01Var.f15187p0 * m8074o()) + 0.5f));
                        }
                        z16 = true;
                    }
                } else {
                    z16 = z18;
                    if ((c0964vw3 instanceof C0385gg) && ((C0385gg) c0964vw3).m3379P() == 0) {
                        z18 = z16;
                        z19 = true;
                    }
                    i28 = i29 + 1;
                    iArr = iArr2;
                }
                z18 = z16;
                i28 = i29 + 1;
                iArr = iArr2;
            }
            r21 = iArr;
            if (z18) {
                for (int i31 = 0; i31 < size4; i31 = i21 + 1) {
                    C0964vw c0964vw4 = (C0964vw) arrayList.get(i31);
                    if (c0964vw4 instanceof z01) {
                        z01 z01Var2 = (z01) c0964vw4;
                        i21 = i31;
                        if (z01Var2.f15191t0 == 1) {
                            xk1.m8593k(0, c0621mw, z01Var2, z17);
                        }
                    } else {
                        i21 = i31;
                    }
                }
            }
            xk1.m8593k(0, c0621mw, this, z17);
            if (z19) {
                for (int i32 = 0; i32 < size4; i32++) {
                    C0964vw c0964vw5 = (C0964vw) arrayList.get(i32);
                    if (c0964vw5 instanceof C0385gg) {
                        C0385gg c0385gg = (C0385gg) c0964vw5;
                        if (c0385gg.m3379P() == 0 && c0385gg.m3378O()) {
                            xk1.m8593k(1, c0621mw, c0385gg, z17);
                        }
                    }
                }
            }
            if (i26 == 1) {
                m8057G(0, m8070i());
            } else {
                c0438hw5.m3900i(0);
                this.f13586Y = 0;
            }
            int i33 = 0;
            boolean z20 = false;
            boolean z21 = false;
            while (i33 < size4) {
                C0964vw c0964vw6 = (C0964vw) arrayList.get(i33);
                int i34 = i33;
                if (c0964vw6 instanceof z01) {
                    z01 z01Var3 = (z01) c0964vw6;
                    if (z01Var3.f15191t0 == 0) {
                        int i35 = z01Var3.f15188q0;
                        if (i35 != -1) {
                            z01Var3.m8989N(i35);
                        } else if (z01Var3.f15189r0 != -1 && mo3383z()) {
                            z01Var3.m8989N(m8070i() - z01Var3.f15189r0);
                        } else if (mo3383z()) {
                            z01Var3.m8989N((int) ((z01Var3.f15187p0 * m8070i()) + 0.5f));
                        }
                        z20 = true;
                    }
                } else if ((c0964vw6 instanceof C0385gg) && ((C0385gg) c0964vw6).m3379P() == 1) {
                    z21 = true;
                }
                i33 = i34 + 1;
            }
            if (z20) {
                for (int i36 = 0; i36 < size4; i36++) {
                    C0964vw c0964vw7 = (C0964vw) arrayList.get(i36);
                    if (c0964vw7 instanceof z01) {
                        z01 z01Var4 = (z01) c0964vw7;
                        if (z01Var4.f15191t0 == 0) {
                            xk1.m8573H(1, c0621mw, z01Var4);
                        }
                    }
                }
            }
            xk1.m8573H(0, c0621mw, this);
            if (z21) {
                for (int i37 = 0; i37 < size4; i37++) {
                    C0964vw c0964vw8 = (C0964vw) arrayList.get(i37);
                    if (c0964vw8 instanceof C0385gg) {
                        C0385gg c0385gg2 = (C0385gg) c0964vw8;
                        if (c0385gg2.m3379P() == 1 && c0385gg2.m3378O()) {
                            xk1.m8573H(1, c0621mw, c0385gg2);
                        }
                    }
                }
            }
            for (int i38 = 0; i38 < size4; i38++) {
                C0964vw c0964vw9 = (C0964vw) arrayList.get(i38);
                if (c0964vw9.m8083x() && xk1.m8584b(c0964vw9)) {
                    m8361R(c0964vw9, c0621mw, xk1.f14465a);
                    if (!(c0964vw9 instanceof z01)) {
                        xk1.m8593k(0, c0621mw, c0964vw9, z17);
                        xk1.m8573H(0, c0621mw, c0964vw9);
                    } else if (((z01) c0964vw9).f15191t0 == 0) {
                        xk1.m8573H(0, c0621mw, c0964vw9);
                    } else {
                        xk1.m8593k(0, c0621mw, c0964vw9, z17);
                    }
                }
            }
            for (int i39 = 0; i39 < size3; i39++) {
                C0964vw c0964vw10 = (C0964vw) this.f14124p0.get(i39);
                if (c0964vw10.m8083x() && !(c0964vw10 instanceof z01) && !(c0964vw10 instanceof C0385gg)) {
                    int iM8069h = c0964vw10.m8069h(0);
                    int iM8069h2 = c0964vw10.m8069h(1);
                    if (iM8069h != 3 || c0964vw10.f13620r == 1 || iM8069h2 != 3 || c0964vw10.f13621s == 1) {
                        m8361R(c0964vw10, this.f14128t0, new C0643nh());
                    }
                }
            }
        } else {
            r21 = iArr;
        }
        ed1 ed1Var = this.f14130v0;
        if (size3 <= 2 || !((i23 == 2 || i22 == 2) && iw2.m4261k(this.f14115C0, 1024))) {
            i = iMax7;
            i2 = size3;
            i3 = i22;
            i4 = i23;
            c0438hw = c0438hw5;
            c0438hw2 = c0438hw6;
        } else {
            C0621mw c0621mw2 = this.f14128t0;
            ArrayList arrayList2 = this.f14124p0;
            int size5 = arrayList2.size();
            int i40 = 0;
            while (true) {
                if (i40 < size5) {
                    C0964vw c0964vw11 = (C0964vw) arrayList2.get(i40);
                    ?? r4 = r21[0];
                    ?? r6 = r21[1];
                    int[] iArr3 = c0964vw11.f13617o0;
                    int i41 = i40;
                    if (xk1.m8571F(r4, r6, iArr3[0], iArr3[1])) {
                        i40 = i41 + 1;
                    } else {
                        i14 = iMax7;
                        i2 = size3;
                        i15 = iMax8;
                        i16 = i22;
                        i17 = i23;
                        c0438hw = c0438hw5;
                        c0438hw2 = c0438hw6;
                    }
                } else {
                    i2 = size3;
                    c0438hw = c0438hw5;
                    c0438hw2 = c0438hw6;
                    int i42 = 0;
                    ArrayList arrayList3 = null;
                    ArrayList arrayList4 = null;
                    ArrayList arrayList5 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    while (i42 < size5) {
                        int i43 = i42;
                        C0964vw c0964vw12 = (C0964vw) arrayList2.get(i42);
                        int i44 = iMax8;
                        ?? r5 = r21[0];
                        int i45 = i22;
                        ?? r8 = r21[1];
                        int i46 = iMax7;
                        int[] iArr4 = c0964vw12.f13617o0;
                        int i47 = i23;
                        if (!xk1.m8571F(r5, r8, iArr4[0], iArr4[1])) {
                            m8361R(c0964vw12, c0621mw2, this.f14123K0);
                        }
                        boolean z22 = c0964vw12 instanceof z01;
                        if (z22) {
                            z01 z01Var5 = (z01) c0964vw12;
                            if (z01Var5.f15191t0 == 0) {
                                if (arrayList8 == null) {
                                    arrayList8 = new ArrayList();
                                }
                                arrayList8.add(z01Var5);
                            }
                            if (z01Var5.f15191t0 == 1) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(z01Var5);
                            }
                        }
                        if (c0964vw12 instanceof C0385gg) {
                            if (c0964vw12 instanceof C0385gg) {
                                C0385gg c0385gg3 = (C0385gg) c0964vw12;
                                if (c0385gg3.m3379P() == 0) {
                                    if (arrayList5 == null) {
                                        arrayList5 = new ArrayList();
                                    }
                                    arrayList5.add(c0385gg3);
                                }
                                if (c0385gg3.m3379P() == 1) {
                                    if (arrayList7 == null) {
                                        arrayList7 = new ArrayList();
                                    }
                                    arrayList7.add(c0385gg3);
                                }
                            } else {
                                C0385gg c0385gg4 = (C0385gg) c0964vw12;
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(c0385gg4);
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                }
                                arrayList7.add(c0385gg4);
                            }
                        }
                        if (c0964vw12.f13569H.f5256f == null && c0964vw12.f13571J.f5256f == null && !z22 && !(c0964vw12 instanceof C0385gg)) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(c0964vw12);
                        }
                        if (c0964vw12.f13570I.f5256f == null && c0964vw12.f13572K.f5256f == null && c0964vw12.f13573L.f5256f == null && !z22 && !(c0964vw12 instanceof C0385gg)) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList4.add(c0964vw12);
                        }
                        i42 = i43 + 1;
                        iMax8 = i44;
                        i22 = i45;
                        iMax7 = i46;
                        i23 = i47;
                    }
                    i14 = iMax7;
                    i15 = iMax8;
                    i16 = i22;
                    i17 = i23;
                    ArrayList arrayList9 = new ArrayList();
                    if (arrayList3 != null) {
                        int size6 = arrayList3.size();
                        int i48 = 0;
                        while (i48 < size6) {
                            Object obj = arrayList3.get(i48);
                            i48++;
                            xk1.m8589g((z01) obj, 0, arrayList9, null);
                        }
                    }
                    if (arrayList5 != null) {
                        int size7 = arrayList5.size();
                        int i49 = 0;
                        while (i49 < size7) {
                            Object obj2 = arrayList5.get(i49);
                            i49++;
                            C0385gg c0385gg5 = (C0385gg) obj2;
                            r13 r13VarM8589g = xk1.m8589g(c0385gg5, 0, arrayList9, null);
                            c0385gg5.m3377N(0, r13VarM8589g, arrayList9);
                            r13VarM8589g.m6885a(arrayList9);
                        }
                    }
                    HashSet hashSet = mo8068g(2).f5251a;
                    if (hashSet != null) {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            xk1.m8589g(((C0438hw) it.next()).f5254d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet2 = mo8068g(4).f5251a;
                    if (hashSet2 != null) {
                        Iterator it2 = hashSet2.iterator();
                        while (it2.hasNext()) {
                            xk1.m8589g(((C0438hw) it2.next()).f5254d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet3 = mo8068g(7).f5251a;
                    if (hashSet3 != null) {
                        Iterator it3 = hashSet3.iterator();
                        while (it3.hasNext()) {
                            xk1.m8589g(((C0438hw) it3.next()).f5254d, 0, arrayList9, null);
                        }
                    }
                    if (arrayList6 != null) {
                        int size8 = arrayList6.size();
                        int i50 = 0;
                        while (i50 < size8) {
                            Object obj3 = arrayList6.get(i50);
                            i50++;
                            xk1.m8589g((C0964vw) obj3, 0, arrayList9, null);
                        }
                    }
                    if (arrayList8 != null) {
                        int size9 = arrayList8.size();
                        int i51 = 0;
                        while (i51 < size9) {
                            Object obj4 = arrayList8.get(i51);
                            i51++;
                            xk1.m8589g((z01) obj4, 1, arrayList9, null);
                        }
                    }
                    if (arrayList7 != null) {
                        int size10 = arrayList7.size();
                        int i52 = 0;
                        while (i52 < size10) {
                            Object obj5 = arrayList7.get(i52);
                            i52++;
                            C0385gg c0385gg6 = (C0385gg) obj5;
                            r13 r13VarM8589g2 = xk1.m8589g(c0385gg6, 1, arrayList9, null);
                            c0385gg6.m3377N(1, r13VarM8589g2, arrayList9);
                            r13VarM8589g2.m6885a(arrayList9);
                        }
                    }
                    HashSet hashSet4 = mo8068g(3).f5251a;
                    if (hashSet4 != null) {
                        Iterator it4 = hashSet4.iterator();
                        while (it4.hasNext()) {
                            xk1.m8589g(((C0438hw) it4.next()).f5254d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet5 = mo8068g(6).f5251a;
                    if (hashSet5 != null) {
                        Iterator it5 = hashSet5.iterator();
                        while (it5.hasNext()) {
                            xk1.m8589g(((C0438hw) it5.next()).f5254d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet6 = mo8068g(5).f5251a;
                    if (hashSet6 != null) {
                        Iterator it6 = hashSet6.iterator();
                        while (it6.hasNext()) {
                            xk1.m8589g(((C0438hw) it6.next()).f5254d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet7 = mo8068g(7).f5251a;
                    if (hashSet7 != null) {
                        Iterator it7 = hashSet7.iterator();
                        while (it7.hasNext()) {
                            xk1.m8589g(((C0438hw) it7.next()).f5254d, 1, arrayList9, null);
                        }
                    }
                    if (arrayList4 != null) {
                        int size11 = arrayList4.size();
                        int i53 = 0;
                        while (i53 < size11) {
                            Object obj6 = arrayList4.get(i53);
                            i53++;
                            xk1.m8589g((C0964vw) obj6, 1, arrayList9, null);
                        }
                    }
                    char c3 = 1;
                    int i54 = 0;
                    while (i54 < size5) {
                        C0964vw c0964vw13 = (C0964vw) arrayList2.get(i54);
                        int[] iArr5 = c0964vw13.f13617o0;
                        if (iArr5[0] == 3 && iArr5[c3] == 3) {
                            int i55 = c0964vw13.f13613m0;
                            int size12 = arrayList9.size();
                            int i56 = 0;
                            while (true) {
                                if (i56 >= size12) {
                                    r13Var4 = null;
                                    break;
                                }
                                r13Var4 = (r13) arrayList9.get(i56);
                                if (i55 == r13Var4.f11327b) {
                                    break;
                                } else {
                                    i56++;
                                }
                            }
                            int i57 = c0964vw13.f13615n0;
                            int size13 = arrayList9.size();
                            int i58 = 0;
                            while (true) {
                                if (i58 >= size13) {
                                    r13Var5 = null;
                                    break;
                                }
                                r13Var5 = (r13) arrayList9.get(i58);
                                if (i57 == r13Var5.f11327b) {
                                    break;
                                } else {
                                    i58++;
                                }
                            }
                            if (r13Var4 != null && r13Var5 != null) {
                                r13Var4.m6887c(0, r13Var5);
                                r13Var5.f11328c = 2;
                                arrayList9.remove(r13Var4);
                            }
                        }
                        i54++;
                        c3 = 1;
                    }
                    if (arrayList9.size() > 1) {
                        if (r21[0] == 2) {
                            int size14 = arrayList9.size();
                            int i59 = 0;
                            int i60 = 0;
                            r13Var = null;
                            while (i60 < size14) {
                                Object obj7 = arrayList9.get(i60);
                                i60++;
                                r13 r13Var6 = (r13) obj7;
                                if (r13Var6.f11328c != 1 && (iM6886b2 = r13Var6.m6886b(ed1Var, 0)) > i59) {
                                    r13Var = r13Var6;
                                    i59 = iM6886b2;
                                }
                            }
                            c2 = 1;
                            if (r13Var != null) {
                                m8059I(1);
                                m8061K(i59);
                            }
                            if (r21[c2] == 2) {
                                size2 = arrayList9.size();
                                i19 = 0;
                                i20 = 0;
                                r13Var2 = null;
                                while (i20 < size2) {
                                    Object obj8 = arrayList9.get(i20);
                                    i20++;
                                    r13Var3 = (r13) obj8;
                                    if (r13Var3.f11328c != 0 && (iM6886b = r13Var3.m6886b(ed1Var, 1)) > i19) {
                                        r13Var2 = r13Var3;
                                        i19 = iM6886b;
                                    }
                                }
                                if (r13Var2 != null) {
                                    m8060J(1);
                                    m8058H(i19);
                                } else {
                                    r13Var2 = null;
                                }
                            } else {
                                r13Var2 = null;
                            }
                            if (r13Var == null || r13Var2 != null) {
                                i4 = i17;
                                if (i4 == 2) {
                                    i18 = i14;
                                    if (i18 < m8074o() || i18 <= 0) {
                                        iM8074o = m8074o();
                                    } else {
                                        m8061K(i18);
                                        this.f14116D0 = true;
                                    }
                                    i3 = i16;
                                    if (i3 == 2) {
                                        iMax8 = i15;
                                        if (iMax8 < m8070i() || iMax8 <= 0) {
                                            iMax8 = m8070i();
                                        } else {
                                            m8058H(iMax8);
                                            this.f14117E0 = true;
                                        }
                                    } else {
                                        iMax8 = i15;
                                    }
                                    i = iM8074o;
                                    z = true;
                                } else {
                                    i18 = i14;
                                }
                                iM8074o = i18;
                                i3 = i16;
                                if (i3 == 2) {
                                    iMax8 = i15;
                                    if (iMax8 < m8070i()) {
                                        iMax8 = m8070i();
                                    } else {
                                        iMax8 = m8070i();
                                    }
                                } else {
                                    iMax8 = i15;
                                }
                                i = iM8074o;
                                z = true;
                            }
                            if (!m8366S(64) || m8366S(128)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ed1Var.getClass();
                            ed1Var.f3450h = false;
                            if (this.f14115C0 == 0 && z2) {
                                c = 1;
                                ed1Var.f3450h = true;
                            } else {
                                c = 1;
                            }
                            ArrayList arrayList10 = this.f14124p0;
                            if (r21[0] != 2 || r21[c] == 2) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            this.f14133y0 = 0;
                            this.f14134z0 = 0;
                            i5 = i2;
                            for (i6 = 0; i6 < i5; i6++) {
                                c0964vw2 = (C0964vw) this.f14124p0.get(i6);
                                if (c0964vw2 instanceof C1001ww) {
                                    ((C1001ww) c0964vw2).m8365Q();
                                }
                            }
                            zM8366S = m8366S(64);
                            r12 = z;
                            i7 = 0;
                            z4 = true;
                            while (z4) {
                                i8 = i7 + 1;
                                try {
                                    ed1Var.m2671t();
                                    this.f14133y0 = 0;
                                    this.f14134z0 = 0;
                                    m8066e(ed1Var);
                                    for (i13 = 0; i13 < i5; i13++) {
                                        ((C0964vw) this.f14124p0.get(i13)).m8066e(ed1Var);
                                    }
                                    m8363O(ed1Var);
                                    try {
                                        weakReference = this.f14118F0;
                                        if (weakReference != null) {
                                            try {
                                                if (weakReference.get() != null) {
                                                    c0438hw3 = c0438hw;
                                                    try {
                                                        try {
                                                            z6 = z3;
                                                            try {
                                                                ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14118F0.get()), ed1Var.m2663k(c0438hw3), 0, 5);
                                                                this.f14118F0 = null;
                                                            } catch (Exception e) {
                                                                e = e;
                                                                z15 = true;
                                                                e.printStackTrace();
                                                                System.out.println("EXCEPTION : " + e);
                                                                z7 = z15;
                                                                if (z7) {
                                                                    zArr[2] = false;
                                                                    zM8366S2 = m8366S(64);
                                                                    mo8063M(ed1Var, zM8366S2);
                                                                    size = this.f14124p0.size();
                                                                    i12 = 0;
                                                                    z14 = false;
                                                                    while (i12 < size) {
                                                                        c0964vw = (C0964vw) this.f14124p0.get(i12);
                                                                        c0964vw.mo8063M(ed1Var, zM8366S2);
                                                                        boolean z23 = zM8366S2;
                                                                        int i61 = size;
                                                                        if (c0964vw.f13602h == -1) {
                                                                            z14 = true;
                                                                        } else {
                                                                            z14 = true;
                                                                        }
                                                                        i12++;
                                                                        zM8366S2 = z23;
                                                                        size = i61;
                                                                        z14 = z14;
                                                                    }
                                                                    z8 = z14;
                                                                } else {
                                                                    mo8063M(ed1Var, zM8366S);
                                                                    for (i9 = 0; i9 < i5; i9++) {
                                                                        ((C0964vw) this.f14124p0.get(i9)).mo8063M(ed1Var, zM8366S);
                                                                    }
                                                                    z8 = false;
                                                                }
                                                                if (z6) {
                                                                    iMax3 = 0;
                                                                    iMax4 = 0;
                                                                    for (i11 = 0; i11 < i5; i11++) {
                                                                        C0964vw c0964vw14 = (C0964vw) this.f14124p0.get(i11);
                                                                        iMax4 = Math.max(iMax4, c0964vw14.m8074o() + c0964vw14.f13585X);
                                                                        iMax3 = Math.max(iMax3, c0964vw14.m8070i() + c0964vw14.f13586Y);
                                                                    }
                                                                    iMax5 = Math.max(this.f13589a0, iMax4);
                                                                    iMax6 = Math.max(this.f13591b0, iMax3);
                                                                    z8 = z8;
                                                                    r12 = r12;
                                                                    if (i4 == 2) {
                                                                        z8 = z8;
                                                                        r12 = r12;
                                                                        if (m8074o() < iMax5) {
                                                                            m8061K(iMax5);
                                                                            r21[0] = 2;
                                                                            z8 = true;
                                                                            r12 = 1;
                                                                        }
                                                                    }
                                                                    if (i3 == 2) {
                                                                        m8058H(iMax6);
                                                                        r21[1] = 2;
                                                                        z8 = true;
                                                                        r12 = 1;
                                                                    }
                                                                }
                                                                iMax = Math.max(this.f13589a0, m8074o());
                                                                if (iMax > m8074o()) {
                                                                    m8061K(iMax);
                                                                    r9 = 1;
                                                                    r21[0] = 1;
                                                                    z9 = true;
                                                                    r17 = 1;
                                                                } else {
                                                                    r9 = 1;
                                                                    r17 = r12;
                                                                    z9 = z8;
                                                                }
                                                                iMax2 = Math.max(this.f13591b0, m8070i());
                                                                if (iMax2 > m8070i()) {
                                                                    m8058H(iMax2);
                                                                    r21[r9] = r9;
                                                                    ?? r7 = r9;
                                                                    z10 = r7 == true ? 1 : 0;
                                                                    r0 = r7;
                                                                } else {
                                                                    r0 = r17;
                                                                    z10 = z9;
                                                                }
                                                                if (r0 == 0) {
                                                                    r3 = r0;
                                                                    r3 = r0;
                                                                    z13 = z10;
                                                                    z13 = z10;
                                                                    if (r21[0] == 2) {
                                                                        r3 = r0;
                                                                        z13 = z10;
                                                                        if (m8074o() > i) {
                                                                            this.f14116D0 = r9;
                                                                            r21[0] = r9;
                                                                            m8061K(i);
                                                                            ?? r10 = r9;
                                                                            z13 = r10 == true ? 1 : 0;
                                                                            r3 = r10;
                                                                        }
                                                                    }
                                                                    r1 = r3;
                                                                    r1 = r3;
                                                                    z11 = z13;
                                                                    z11 = z13;
                                                                    if (r21[r9] != 2) {
                                                                    }
                                                                    if (i8 > i10) {
                                                                        z12 = false;
                                                                    }
                                                                    r12 = r2;
                                                                    i7 = i8;
                                                                    z3 = z6;
                                                                    c0438hw = c0438hw3;
                                                                    z4 = z12;
                                                                } else {
                                                                    r1 = r0;
                                                                    z11 = z10;
                                                                }
                                                                i10 = 8;
                                                                r2 = r1;
                                                                z12 = z11;
                                                                if (i8 > i10) {
                                                                    z12 = false;
                                                                }
                                                                r12 = r2;
                                                                i7 = i8;
                                                                z3 = z6;
                                                                c0438hw = c0438hw3;
                                                                z4 = z12;
                                                            }
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            z6 = z3;
                                                            z15 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            z7 = z15;
                                                            if (z7) {
                                                                zArr[2] = false;
                                                                zM8366S2 = m8366S(64);
                                                                mo8063M(ed1Var, zM8366S2);
                                                                size = this.f14124p0.size();
                                                                i12 = 0;
                                                                z14 = false;
                                                                while (i12 < size) {
                                                                    c0964vw = (C0964vw) this.f14124p0.get(i12);
                                                                    c0964vw.mo8063M(ed1Var, zM8366S2);
                                                                    boolean z24 = zM8366S2;
                                                                    int i62 = size;
                                                                    if (c0964vw.f13602h == -1) {
                                                                        z14 = true;
                                                                    } else {
                                                                        z14 = true;
                                                                    }
                                                                    i12++;
                                                                    zM8366S2 = z24;
                                                                    size = i62;
                                                                    z14 = z14;
                                                                }
                                                                z8 = z14;
                                                            } else {
                                                                mo8063M(ed1Var, zM8366S);
                                                                while (i9 < i5) {
                                                                    ((C0964vw) this.f14124p0.get(i9)).mo8063M(ed1Var, zM8366S);
                                                                }
                                                                z8 = false;
                                                            }
                                                            if (z6) {
                                                                iMax3 = 0;
                                                                iMax4 = 0;
                                                                while (i11 < i5) {
                                                                    C0964vw c0964vw15 = (C0964vw) this.f14124p0.get(i11);
                                                                    iMax4 = Math.max(iMax4, c0964vw15.m8074o() + c0964vw15.f13585X);
                                                                    iMax3 = Math.max(iMax3, c0964vw15.m8070i() + c0964vw15.f13586Y);
                                                                }
                                                                iMax5 = Math.max(this.f13589a0, iMax4);
                                                                iMax6 = Math.max(this.f13591b0, iMax3);
                                                                z8 = z8;
                                                                r12 = r12;
                                                                if (i4 == 2) {
                                                                    z8 = z8;
                                                                    r12 = r12;
                                                                    if (m8074o() < iMax5) {
                                                                        m8061K(iMax5);
                                                                        r21[0] = 2;
                                                                        z8 = true;
                                                                        r12 = 1;
                                                                    }
                                                                }
                                                                if (i3 == 2) {
                                                                    m8058H(iMax6);
                                                                    r21[1] = 2;
                                                                    z8 = true;
                                                                    r12 = 1;
                                                                }
                                                            }
                                                            iMax = Math.max(this.f13589a0, m8074o());
                                                            if (iMax > m8074o()) {
                                                                m8061K(iMax);
                                                                r9 = 1;
                                                                r21[0] = 1;
                                                                z9 = true;
                                                                r17 = 1;
                                                            } else {
                                                                r9 = 1;
                                                                r17 = r12;
                                                                z9 = z8;
                                                            }
                                                            iMax2 = Math.max(this.f13591b0, m8070i());
                                                            if (iMax2 > m8070i()) {
                                                                m8058H(iMax2);
                                                                r21[r9] = r9;
                                                                ?? r11 = r9;
                                                                z10 = r11 == true ? 1 : 0;
                                                                r0 = r11;
                                                            } else {
                                                                r0 = r17;
                                                                z10 = z9;
                                                            }
                                                            if (r0 == 0) {
                                                                r3 = r0;
                                                                r3 = r0;
                                                                z13 = z10;
                                                                z13 = z10;
                                                                if (r21[0] == 2) {
                                                                    r3 = r0;
                                                                    z13 = z10;
                                                                    if (m8074o() > i) {
                                                                        this.f14116D0 = r9;
                                                                        r21[0] = r9;
                                                                        m8061K(i);
                                                                        ?? r13 = r9;
                                                                        z13 = r13 == true ? 1 : 0;
                                                                        r3 = r13;
                                                                    }
                                                                }
                                                                r1 = r3;
                                                                r1 = r3;
                                                                z11 = z13;
                                                                z11 = z13;
                                                                if (r21[r9] != 2) {
                                                                }
                                                                if (i8 > i10) {
                                                                    z12 = false;
                                                                }
                                                                r12 = r2;
                                                                i7 = i8;
                                                                z3 = z6;
                                                                c0438hw = c0438hw3;
                                                                z4 = z12;
                                                            } else {
                                                                r1 = r0;
                                                                z11 = z10;
                                                            }
                                                            i10 = 8;
                                                            r2 = r1;
                                                            z12 = z11;
                                                            if (i8 > i10) {
                                                                z12 = false;
                                                            }
                                                            r12 = r2;
                                                            i7 = i8;
                                                            z3 = z6;
                                                            c0438hw = c0438hw3;
                                                            z4 = z12;
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                    }
                                                } else {
                                                    c0438hw3 = c0438hw;
                                                    z6 = z3;
                                                }
                                                weakReference2 = this.f14120H0;
                                                if (weakReference2 != null && weakReference2.get() != null) {
                                                    ed1Var.m2658f(ed1Var.m2663k(this.f13572K), ed1Var.m2663k((C0438hw) this.f14120H0.get()), 0, 5);
                                                    this.f14120H0 = null;
                                                }
                                                weakReference3 = this.f14119G0;
                                                if (weakReference3 != null && weakReference3.get() != null) {
                                                    c0438hw4 = c0438hw2;
                                                    try {
                                                        c0438hw2 = c0438hw4;
                                                        ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14119G0.get()), ed1Var.m2663k(c0438hw4), 0, 5);
                                                        this.f14119G0 = null;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        c0438hw2 = c0438hw4;
                                                        z15 = true;
                                                        e.printStackTrace();
                                                        System.out.println("EXCEPTION : " + e);
                                                        z7 = z15;
                                                        if (z7) {
                                                            zArr[2] = false;
                                                            zM8366S2 = m8366S(64);
                                                            mo8063M(ed1Var, zM8366S2);
                                                            size = this.f14124p0.size();
                                                            i12 = 0;
                                                            z14 = false;
                                                            while (i12 < size) {
                                                                c0964vw = (C0964vw) this.f14124p0.get(i12);
                                                                c0964vw.mo8063M(ed1Var, zM8366S2);
                                                                boolean z25 = zM8366S2;
                                                                int i63 = size;
                                                                if (c0964vw.f13602h == -1) {
                                                                    z14 = true;
                                                                } else {
                                                                    z14 = true;
                                                                }
                                                                i12++;
                                                                zM8366S2 = z25;
                                                                size = i63;
                                                                z14 = z14;
                                                            }
                                                            z8 = z14;
                                                        } else {
                                                            mo8063M(ed1Var, zM8366S);
                                                            while (i9 < i5) {
                                                                ((C0964vw) this.f14124p0.get(i9)).mo8063M(ed1Var, zM8366S);
                                                            }
                                                            z8 = false;
                                                        }
                                                        if (z6) {
                                                            iMax3 = 0;
                                                            iMax4 = 0;
                                                            while (i11 < i5) {
                                                                C0964vw c0964vw16 = (C0964vw) this.f14124p0.get(i11);
                                                                iMax4 = Math.max(iMax4, c0964vw16.m8074o() + c0964vw16.f13585X);
                                                                iMax3 = Math.max(iMax3, c0964vw16.m8070i() + c0964vw16.f13586Y);
                                                            }
                                                            iMax5 = Math.max(this.f13589a0, iMax4);
                                                            iMax6 = Math.max(this.f13591b0, iMax3);
                                                            z8 = z8;
                                                            r12 = r12;
                                                            if (i4 == 2) {
                                                                z8 = z8;
                                                                r12 = r12;
                                                                if (m8074o() < iMax5) {
                                                                    m8061K(iMax5);
                                                                    r21[0] = 2;
                                                                    z8 = true;
                                                                    r12 = 1;
                                                                }
                                                            }
                                                            if (i3 == 2) {
                                                                m8058H(iMax6);
                                                                r21[1] = 2;
                                                                z8 = true;
                                                                r12 = 1;
                                                            }
                                                        }
                                                        iMax = Math.max(this.f13589a0, m8074o());
                                                        if (iMax > m8074o()) {
                                                            m8061K(iMax);
                                                            r9 = 1;
                                                            r21[0] = 1;
                                                            z9 = true;
                                                            r17 = 1;
                                                        } else {
                                                            r9 = 1;
                                                            r17 = r12;
                                                            z9 = z8;
                                                        }
                                                        iMax2 = Math.max(this.f13591b0, m8070i());
                                                        if (iMax2 > m8070i()) {
                                                            m8058H(iMax2);
                                                            r21[r9] = r9;
                                                            ?? r14 = r9;
                                                            z10 = r14 == true ? 1 : 0;
                                                            r0 = r14;
                                                        } else {
                                                            r0 = r17;
                                                            z10 = z9;
                                                        }
                                                        if (r0 == 0) {
                                                            r3 = r0;
                                                            r3 = r0;
                                                            z13 = z10;
                                                            z13 = z10;
                                                            if (r21[0] == 2) {
                                                                r3 = r0;
                                                                z13 = z10;
                                                                if (m8074o() > i) {
                                                                    this.f14116D0 = r9;
                                                                    r21[0] = r9;
                                                                    m8061K(i);
                                                                    ?? r15 = r9;
                                                                    z13 = r15 == true ? 1 : 0;
                                                                    r3 = r15;
                                                                }
                                                            }
                                                            r1 = r3;
                                                            r1 = r3;
                                                            z11 = z13;
                                                            z11 = z13;
                                                            if (r21[r9] != 2) {
                                                            }
                                                            if (i8 > i10) {
                                                                z12 = false;
                                                            }
                                                            r12 = r2;
                                                            i7 = i8;
                                                            z3 = z6;
                                                            c0438hw = c0438hw3;
                                                            z4 = z12;
                                                        } else {
                                                            r1 = r0;
                                                            z11 = z10;
                                                        }
                                                        i10 = 8;
                                                        r2 = r1;
                                                        z12 = z11;
                                                        if (i8 > i10) {
                                                            z12 = false;
                                                        }
                                                        r12 = r2;
                                                        i7 = i8;
                                                        z3 = z6;
                                                        c0438hw = c0438hw3;
                                                        z4 = z12;
                                                    }
                                                }
                                                weakReference4 = this.f14121I0;
                                                if (weakReference4 == null && weakReference4.get() != null) {
                                                    try {
                                                        try {
                                                            ed1Var.m2658f(ed1Var.m2663k(this.f13571J), ed1Var.m2663k((C0438hw) this.f14121I0.get()), 0, 5);
                                                            try {
                                                                this.f14121I0 = null;
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                                z15 = true;
                                                                e.printStackTrace();
                                                                System.out.println("EXCEPTION : " + e);
                                                                z7 = z15;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            z15 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            z7 = z15;
                                                            if (z7) {
                                                                zArr[2] = false;
                                                                zM8366S2 = m8366S(64);
                                                                mo8063M(ed1Var, zM8366S2);
                                                                size = this.f14124p0.size();
                                                                i12 = 0;
                                                                z14 = false;
                                                                while (i12 < size) {
                                                                    c0964vw = (C0964vw) this.f14124p0.get(i12);
                                                                    c0964vw.mo8063M(ed1Var, zM8366S2);
                                                                    boolean z26 = zM8366S2;
                                                                    int i64 = size;
                                                                    if (c0964vw.f13602h == -1) {
                                                                        z14 = true;
                                                                    } else {
                                                                        z14 = true;
                                                                    }
                                                                    i12++;
                                                                    zM8366S2 = z26;
                                                                    size = i64;
                                                                    z14 = z14;
                                                                }
                                                                z8 = z14;
                                                            } else {
                                                                mo8063M(ed1Var, zM8366S);
                                                                while (i9 < i5) {
                                                                    ((C0964vw) this.f14124p0.get(i9)).mo8063M(ed1Var, zM8366S);
                                                                }
                                                                z8 = false;
                                                            }
                                                            if (z6) {
                                                                iMax3 = 0;
                                                                iMax4 = 0;
                                                                while (i11 < i5) {
                                                                    C0964vw c0964vw17 = (C0964vw) this.f14124p0.get(i11);
                                                                    iMax4 = Math.max(iMax4, c0964vw17.m8074o() + c0964vw17.f13585X);
                                                                    iMax3 = Math.max(iMax3, c0964vw17.m8070i() + c0964vw17.f13586Y);
                                                                }
                                                                iMax5 = Math.max(this.f13589a0, iMax4);
                                                                iMax6 = Math.max(this.f13591b0, iMax3);
                                                                z8 = z8;
                                                                r12 = r12;
                                                                if (i4 == 2) {
                                                                    z8 = z8;
                                                                    r12 = r12;
                                                                    if (m8074o() < iMax5) {
                                                                        m8061K(iMax5);
                                                                        r21[0] = 2;
                                                                        z8 = true;
                                                                        r12 = 1;
                                                                    }
                                                                }
                                                                if (i3 == 2) {
                                                                    m8058H(iMax6);
                                                                    r21[1] = 2;
                                                                    z8 = true;
                                                                    r12 = 1;
                                                                }
                                                            }
                                                            iMax = Math.max(this.f13589a0, m8074o());
                                                            if (iMax > m8074o()) {
                                                                m8061K(iMax);
                                                                r9 = 1;
                                                                r21[0] = 1;
                                                                z9 = true;
                                                                r17 = 1;
                                                            } else {
                                                                r9 = 1;
                                                                r17 = r12;
                                                                z9 = z8;
                                                            }
                                                            iMax2 = Math.max(this.f13591b0, m8070i());
                                                            if (iMax2 > m8070i()) {
                                                                m8058H(iMax2);
                                                                r21[r9] = r9;
                                                                ?? r16 = r9;
                                                                z10 = r16 == true ? 1 : 0;
                                                                r0 = r16;
                                                            } else {
                                                                r0 = r17;
                                                                z10 = z9;
                                                            }
                                                            if (r0 == 0) {
                                                                r3 = r0;
                                                                r3 = r0;
                                                                z13 = z10;
                                                                z13 = z10;
                                                                if (r21[0] == 2) {
                                                                    r3 = r0;
                                                                    z13 = z10;
                                                                    if (m8074o() > i) {
                                                                        this.f14116D0 = r9;
                                                                        r21[0] = r9;
                                                                        m8061K(i);
                                                                        ?? r18 = r9;
                                                                        z13 = r18 == true ? 1 : 0;
                                                                        r3 = r18;
                                                                    }
                                                                }
                                                                r1 = r3;
                                                                r1 = r3;
                                                                z11 = z13;
                                                                z11 = z13;
                                                                if (r21[r9] != 2) {
                                                                }
                                                                if (i8 > i10) {
                                                                    z12 = false;
                                                                }
                                                                r12 = r2;
                                                                i7 = i8;
                                                                z3 = z6;
                                                                c0438hw = c0438hw3;
                                                                z4 = z12;
                                                            } else {
                                                                r1 = r0;
                                                                z11 = z10;
                                                            }
                                                            i10 = 8;
                                                            r2 = r1;
                                                            z12 = z11;
                                                            if (i8 > i10) {
                                                                z12 = false;
                                                            }
                                                            r12 = r2;
                                                            i7 = i8;
                                                            z3 = z6;
                                                            c0438hw = c0438hw3;
                                                            z4 = z12;
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                    }
                                                }
                                                ed1Var.m2667p();
                                                z7 = true;
                                            } catch (Exception e8) {
                                                e = e8;
                                                c0438hw3 = c0438hw;
                                            }
                                        } else {
                                            c0438hw3 = c0438hw;
                                            z6 = z3;
                                            weakReference2 = this.f14120H0;
                                            if (weakReference2 != null) {
                                                ed1Var.m2658f(ed1Var.m2663k(this.f13572K), ed1Var.m2663k((C0438hw) this.f14120H0.get()), 0, 5);
                                                this.f14120H0 = null;
                                            }
                                            weakReference3 = this.f14119G0;
                                            if (weakReference3 != null) {
                                                c0438hw4 = c0438hw2;
                                                c0438hw2 = c0438hw4;
                                                ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14119G0.get()), ed1Var.m2663k(c0438hw4), 0, 5);
                                                this.f14119G0 = null;
                                            }
                                            weakReference4 = this.f14121I0;
                                            if (weakReference4 == null) {
                                            }
                                            ed1Var.m2667p();
                                            z7 = true;
                                        }
                                    } catch (Exception e9) {
                                        e = e9;
                                        c0438hw3 = c0438hw;
                                        z6 = z3;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    c0438hw3 = c0438hw;
                                    z6 = z3;
                                    z15 = z4;
                                }
                                if (z7) {
                                    zArr[2] = false;
                                    zM8366S2 = m8366S(64);
                                    mo8063M(ed1Var, zM8366S2);
                                    size = this.f14124p0.size();
                                    i12 = 0;
                                    z14 = false;
                                    while (i12 < size) {
                                        c0964vw = (C0964vw) this.f14124p0.get(i12);
                                        c0964vw.mo8063M(ed1Var, zM8366S2);
                                        boolean z27 = zM8366S2;
                                        int i65 = size;
                                        if (c0964vw.f13602h == -1 || c0964vw.f13604i != -1) {
                                            z14 = true;
                                        }
                                        i12++;
                                        zM8366S2 = z27;
                                        size = i65;
                                        z14 = z14;
                                    }
                                    z8 = z14;
                                } else {
                                    mo8063M(ed1Var, zM8366S);
                                    while (i9 < i5) {
                                        ((C0964vw) this.f14124p0.get(i9)).mo8063M(ed1Var, zM8366S);
                                    }
                                    z8 = false;
                                }
                                if (z6 && i8 < 8 && zArr[2]) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i11 < i5) {
                                        C0964vw c0964vw18 = (C0964vw) this.f14124p0.get(i11);
                                        iMax4 = Math.max(iMax4, c0964vw18.m8074o() + c0964vw18.f13585X);
                                        iMax3 = Math.max(iMax3, c0964vw18.m8070i() + c0964vw18.f13586Y);
                                    }
                                    iMax5 = Math.max(this.f13589a0, iMax4);
                                    iMax6 = Math.max(this.f13591b0, iMax3);
                                    z8 = z8;
                                    r12 = r12;
                                    if (i4 == 2) {
                                        z8 = z8;
                                        r12 = r12;
                                        if (m8074o() < iMax5) {
                                            m8061K(iMax5);
                                            r21[0] = 2;
                                            z8 = true;
                                            r12 = 1;
                                        }
                                    }
                                    if (i3 == 2 && m8070i() < iMax6) {
                                        m8058H(iMax6);
                                        r21[1] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                }
                                iMax = Math.max(this.f13589a0, m8074o());
                                if (iMax > m8074o()) {
                                    m8061K(iMax);
                                    r9 = 1;
                                    r21[0] = 1;
                                    z9 = true;
                                    r17 = 1;
                                } else {
                                    r9 = 1;
                                    r17 = r12;
                                    z9 = z8;
                                }
                                iMax2 = Math.max(this.f13591b0, m8070i());
                                if (iMax2 > m8070i()) {
                                    m8058H(iMax2);
                                    r21[r9] = r9;
                                    ?? r19 = r9;
                                    z10 = r19 == true ? 1 : 0;
                                    r0 = r19;
                                } else {
                                    r0 = r17;
                                    z10 = z9;
                                }
                                if (r0 == 0) {
                                    r3 = r0;
                                    r3 = r0;
                                    z13 = z10;
                                    z13 = z10;
                                    if (r21[0] == 2 && i > 0) {
                                        r3 = r0;
                                        z13 = z10;
                                        if (m8074o() > i) {
                                            this.f14116D0 = r9;
                                            r21[0] = r9;
                                            m8061K(i);
                                            ?? r110 = r9;
                                            z13 = r110 == true ? 1 : 0;
                                            r3 = r110;
                                        }
                                    }
                                    r1 = r3;
                                    r1 = r3;
                                    z11 = z13;
                                    z11 = z13;
                                    if (r21[r9] != 2 && iMax8 > 0) {
                                        r1 = r3;
                                        z11 = z13;
                                        if (m8070i() > iMax8) {
                                            this.f14117E0 = r9;
                                            r21[r9] = r9;
                                            m8058H(iMax8);
                                            r2 = 1;
                                            i10 = 8;
                                            z12 = true;
                                        }
                                    }
                                    if (i8 > i10) {
                                        z12 = false;
                                    }
                                    r12 = r2;
                                    i7 = i8;
                                    z3 = z6;
                                    c0438hw = c0438hw3;
                                    z4 = z12;
                                } else {
                                    r1 = r0;
                                    z11 = z10;
                                }
                                i10 = 8;
                                r2 = r1;
                                z12 = z11;
                                if (i8 > i10) {
                                    z12 = false;
                                }
                                r12 = r2;
                                i7 = i8;
                                z3 = z6;
                                c0438hw = c0438hw3;
                                z4 = z12;
                            }
                            z5 = r12 == true ? 1 : 0;
                            this.f14124p0 = arrayList10;
                            if (z5) {
                                r21[0] = i4;
                                r21[1] = i3;
                            }
                            mo8055C(ed1Var.f3455m);
                        }
                        c2 = 1;
                        r13Var = null;
                        if (r21[c2] == 2) {
                            size2 = arrayList9.size();
                            i19 = 0;
                            i20 = 0;
                            r13Var2 = null;
                            while (i20 < size2) {
                                Object obj9 = arrayList9.get(i20);
                                i20++;
                                r13Var3 = (r13) obj9;
                                if (r13Var3.f11328c != 0) {
                                    r13Var2 = r13Var3;
                                    i19 = iM6886b;
                                }
                            }
                            if (r13Var2 != null) {
                                m8060J(1);
                                m8058H(i19);
                            } else {
                                r13Var2 = null;
                            }
                        } else {
                            r13Var2 = null;
                        }
                        if (r13Var == null) {
                        }
                        i4 = i17;
                        if (i4 == 2) {
                            i18 = i14;
                            if (i18 < m8074o()) {
                            }
                            iM8074o = m8074o();
                            i3 = i16;
                            if (i3 == 2) {
                                iMax8 = i15;
                                if (iMax8 < m8070i()) {
                                    iMax8 = m8070i();
                                } else {
                                    iMax8 = m8070i();
                                }
                            } else {
                                iMax8 = i15;
                            }
                            i = iM8074o;
                            z = true;
                            if (m8366S(64)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            ed1Var.getClass();
                            ed1Var.f3450h = false;
                            if (this.f14115C0 == 0) {
                                c = 1;
                            } else {
                                c = 1;
                            }
                            ArrayList arrayList11 = this.f14124p0;
                            if (r21[0] != 2) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            this.f14133y0 = 0;
                            this.f14134z0 = 0;
                            i5 = i2;
                            while (i6 < i5) {
                                c0964vw2 = (C0964vw) this.f14124p0.get(i6);
                                if (c0964vw2 instanceof C1001ww) {
                                    ((C1001ww) c0964vw2).m8365Q();
                                }
                            }
                            zM8366S = m8366S(64);
                            r12 = z;
                            i7 = 0;
                            z4 = true;
                            while (z4) {
                                i8 = i7 + 1;
                                ed1Var.m2671t();
                                this.f14133y0 = 0;
                                this.f14134z0 = 0;
                                m8066e(ed1Var);
                                while (i13 < i5) {
                                    ((C0964vw) this.f14124p0.get(i13)).m8066e(ed1Var);
                                }
                                m8363O(ed1Var);
                                weakReference = this.f14118F0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        c0438hw3 = c0438hw;
                                        z6 = z3;
                                        ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14118F0.get()), ed1Var.m2663k(c0438hw3), 0, 5);
                                        this.f14118F0 = null;
                                    } else {
                                        c0438hw3 = c0438hw;
                                        z6 = z3;
                                    }
                                    weakReference2 = this.f14120H0;
                                    if (weakReference2 != null) {
                                        ed1Var.m2658f(ed1Var.m2663k(this.f13572K), ed1Var.m2663k((C0438hw) this.f14120H0.get()), 0, 5);
                                        this.f14120H0 = null;
                                    }
                                    weakReference3 = this.f14119G0;
                                    if (weakReference3 != null) {
                                        c0438hw4 = c0438hw2;
                                        c0438hw2 = c0438hw4;
                                        ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14119G0.get()), ed1Var.m2663k(c0438hw4), 0, 5);
                                        this.f14119G0 = null;
                                    }
                                    weakReference4 = this.f14121I0;
                                    if (weakReference4 == null) {
                                    }
                                    ed1Var.m2667p();
                                    z7 = true;
                                } else {
                                    c0438hw3 = c0438hw;
                                    z6 = z3;
                                    weakReference2 = this.f14120H0;
                                    if (weakReference2 != null) {
                                        ed1Var.m2658f(ed1Var.m2663k(this.f13572K), ed1Var.m2663k((C0438hw) this.f14120H0.get()), 0, 5);
                                        this.f14120H0 = null;
                                    }
                                    weakReference3 = this.f14119G0;
                                    if (weakReference3 != null) {
                                        c0438hw4 = c0438hw2;
                                        c0438hw2 = c0438hw4;
                                        ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14119G0.get()), ed1Var.m2663k(c0438hw4), 0, 5);
                                        this.f14119G0 = null;
                                    }
                                    weakReference4 = this.f14121I0;
                                    if (weakReference4 == null) {
                                    }
                                    ed1Var.m2667p();
                                    z7 = true;
                                }
                                if (z7) {
                                    zArr[2] = false;
                                    zM8366S2 = m8366S(64);
                                    mo8063M(ed1Var, zM8366S2);
                                    size = this.f14124p0.size();
                                    i12 = 0;
                                    z14 = false;
                                    while (i12 < size) {
                                        c0964vw = (C0964vw) this.f14124p0.get(i12);
                                        c0964vw.mo8063M(ed1Var, zM8366S2);
                                        boolean z28 = zM8366S2;
                                        int i66 = size;
                                        if (c0964vw.f13602h == -1) {
                                            z14 = true;
                                        } else {
                                            z14 = true;
                                        }
                                        i12++;
                                        zM8366S2 = z28;
                                        size = i66;
                                        z14 = z14;
                                    }
                                    z8 = z14;
                                } else {
                                    mo8063M(ed1Var, zM8366S);
                                    while (i9 < i5) {
                                        ((C0964vw) this.f14124p0.get(i9)).mo8063M(ed1Var, zM8366S);
                                    }
                                    z8 = false;
                                }
                                if (z6) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i11 < i5) {
                                        C0964vw c0964vw19 = (C0964vw) this.f14124p0.get(i11);
                                        iMax4 = Math.max(iMax4, c0964vw19.m8074o() + c0964vw19.f13585X);
                                        iMax3 = Math.max(iMax3, c0964vw19.m8070i() + c0964vw19.f13586Y);
                                    }
                                    iMax5 = Math.max(this.f13589a0, iMax4);
                                    iMax6 = Math.max(this.f13591b0, iMax3);
                                    z8 = z8;
                                    r12 = r12;
                                    if (i4 == 2) {
                                        z8 = z8;
                                        r12 = r12;
                                        if (m8074o() < iMax5) {
                                            m8061K(iMax5);
                                            r21[0] = 2;
                                            z8 = true;
                                            r12 = 1;
                                        }
                                    }
                                    if (i3 == 2) {
                                        m8058H(iMax6);
                                        r21[1] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                }
                                iMax = Math.max(this.f13589a0, m8074o());
                                if (iMax > m8074o()) {
                                    m8061K(iMax);
                                    r9 = 1;
                                    r21[0] = 1;
                                    z9 = true;
                                    r17 = 1;
                                } else {
                                    r9 = 1;
                                    r17 = r12;
                                    z9 = z8;
                                }
                                iMax2 = Math.max(this.f13591b0, m8070i());
                                if (iMax2 > m8070i()) {
                                    m8058H(iMax2);
                                    r21[r9] = r9;
                                    ?? r111 = r9;
                                    z10 = r111 == true ? 1 : 0;
                                    r0 = r111;
                                } else {
                                    r0 = r17;
                                    z10 = z9;
                                }
                                if (r0 == 0) {
                                    r3 = r0;
                                    r3 = r0;
                                    z13 = z10;
                                    z13 = z10;
                                    if (r21[0] == 2) {
                                        r3 = r0;
                                        z13 = z10;
                                        if (m8074o() > i) {
                                            this.f14116D0 = r9;
                                            r21[0] = r9;
                                            m8061K(i);
                                            ?? r112 = r9;
                                            z13 = r112 == true ? 1 : 0;
                                            r3 = r112;
                                        }
                                    }
                                    r1 = r3;
                                    r1 = r3;
                                    z11 = z13;
                                    z11 = z13;
                                    if (r21[r9] != 2) {
                                    }
                                    if (i8 > i10) {
                                        z12 = false;
                                    }
                                    r12 = r2;
                                    i7 = i8;
                                    z3 = z6;
                                    c0438hw = c0438hw3;
                                    z4 = z12;
                                } else {
                                    r1 = r0;
                                    z11 = z10;
                                }
                                i10 = 8;
                                r2 = r1;
                                z12 = z11;
                                if (i8 > i10) {
                                    z12 = false;
                                }
                                r12 = r2;
                                i7 = i8;
                                z3 = z6;
                                c0438hw = c0438hw3;
                                z4 = z12;
                            }
                            z5 = r12 == true ? 1 : 0;
                            this.f14124p0 = arrayList11;
                            if (z5) {
                                r21[0] = i4;
                                r21[1] = i3;
                            }
                            mo8055C(ed1Var.f3455m);
                        }
                        i18 = i14;
                        iM8074o = i18;
                        i3 = i16;
                        if (i3 == 2) {
                            iMax8 = i15;
                            if (iMax8 < m8070i()) {
                                iMax8 = m8070i();
                            } else {
                                iMax8 = m8070i();
                            }
                        } else {
                            iMax8 = i15;
                        }
                        i = iM8074o;
                        z = true;
                        if (m8366S(64)) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        ed1Var.getClass();
                        ed1Var.f3450h = false;
                        if (this.f14115C0 == 0) {
                            c = 1;
                        } else {
                            c = 1;
                        }
                        ArrayList arrayList12 = this.f14124p0;
                        if (r21[0] != 2) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        this.f14133y0 = 0;
                        this.f14134z0 = 0;
                        i5 = i2;
                        while (i6 < i5) {
                            c0964vw2 = (C0964vw) this.f14124p0.get(i6);
                            if (c0964vw2 instanceof C1001ww) {
                                ((C1001ww) c0964vw2).m8365Q();
                            }
                        }
                        zM8366S = m8366S(64);
                        r12 = z;
                        i7 = 0;
                        z4 = true;
                        while (z4) {
                            i8 = i7 + 1;
                            ed1Var.m2671t();
                            this.f14133y0 = 0;
                            this.f14134z0 = 0;
                            m8066e(ed1Var);
                            while (i13 < i5) {
                                ((C0964vw) this.f14124p0.get(i13)).m8066e(ed1Var);
                            }
                            m8363O(ed1Var);
                            weakReference = this.f14118F0;
                            if (weakReference != null) {
                                if (weakReference.get() != null) {
                                    c0438hw3 = c0438hw;
                                    z6 = z3;
                                    ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14118F0.get()), ed1Var.m2663k(c0438hw3), 0, 5);
                                    this.f14118F0 = null;
                                } else {
                                    c0438hw3 = c0438hw;
                                    z6 = z3;
                                }
                                weakReference2 = this.f14120H0;
                                if (weakReference2 != null) {
                                    ed1Var.m2658f(ed1Var.m2663k(this.f13572K), ed1Var.m2663k((C0438hw) this.f14120H0.get()), 0, 5);
                                    this.f14120H0 = null;
                                }
                                weakReference3 = this.f14119G0;
                                if (weakReference3 != null) {
                                    c0438hw4 = c0438hw2;
                                    c0438hw2 = c0438hw4;
                                    ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14119G0.get()), ed1Var.m2663k(c0438hw4), 0, 5);
                                    this.f14119G0 = null;
                                }
                                weakReference4 = this.f14121I0;
                                if (weakReference4 == null) {
                                }
                                ed1Var.m2667p();
                                z7 = true;
                            } else {
                                c0438hw3 = c0438hw;
                                z6 = z3;
                                weakReference2 = this.f14120H0;
                                if (weakReference2 != null) {
                                    ed1Var.m2658f(ed1Var.m2663k(this.f13572K), ed1Var.m2663k((C0438hw) this.f14120H0.get()), 0, 5);
                                    this.f14120H0 = null;
                                }
                                weakReference3 = this.f14119G0;
                                if (weakReference3 != null) {
                                    c0438hw4 = c0438hw2;
                                    c0438hw2 = c0438hw4;
                                    ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14119G0.get()), ed1Var.m2663k(c0438hw4), 0, 5);
                                    this.f14119G0 = null;
                                }
                                weakReference4 = this.f14121I0;
                                if (weakReference4 == null) {
                                }
                                ed1Var.m2667p();
                                z7 = true;
                            }
                            if (z7) {
                                zArr[2] = false;
                                zM8366S2 = m8366S(64);
                                mo8063M(ed1Var, zM8366S2);
                                size = this.f14124p0.size();
                                i12 = 0;
                                z14 = false;
                                while (i12 < size) {
                                    c0964vw = (C0964vw) this.f14124p0.get(i12);
                                    c0964vw.mo8063M(ed1Var, zM8366S2);
                                    boolean z29 = zM8366S2;
                                    int i67 = size;
                                    if (c0964vw.f13602h == -1) {
                                        z14 = true;
                                    } else {
                                        z14 = true;
                                    }
                                    i12++;
                                    zM8366S2 = z29;
                                    size = i67;
                                    z14 = z14;
                                }
                                z8 = z14;
                            } else {
                                mo8063M(ed1Var, zM8366S);
                                while (i9 < i5) {
                                    ((C0964vw) this.f14124p0.get(i9)).mo8063M(ed1Var, zM8366S);
                                }
                                z8 = false;
                            }
                            if (z6) {
                                iMax3 = 0;
                                iMax4 = 0;
                                while (i11 < i5) {
                                    C0964vw c0964vw110 = (C0964vw) this.f14124p0.get(i11);
                                    iMax4 = Math.max(iMax4, c0964vw110.m8074o() + c0964vw110.f13585X);
                                    iMax3 = Math.max(iMax3, c0964vw110.m8070i() + c0964vw110.f13586Y);
                                }
                                iMax5 = Math.max(this.f13589a0, iMax4);
                                iMax6 = Math.max(this.f13591b0, iMax3);
                                z8 = z8;
                                r12 = r12;
                                if (i4 == 2) {
                                    z8 = z8;
                                    r12 = r12;
                                    if (m8074o() < iMax5) {
                                        m8061K(iMax5);
                                        r21[0] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                }
                                if (i3 == 2) {
                                    m8058H(iMax6);
                                    r21[1] = 2;
                                    z8 = true;
                                    r12 = 1;
                                }
                            }
                            iMax = Math.max(this.f13589a0, m8074o());
                            if (iMax > m8074o()) {
                                m8061K(iMax);
                                r9 = 1;
                                r21[0] = 1;
                                z9 = true;
                                r17 = 1;
                            } else {
                                r9 = 1;
                                r17 = r12;
                                z9 = z8;
                            }
                            iMax2 = Math.max(this.f13591b0, m8070i());
                            if (iMax2 > m8070i()) {
                                m8058H(iMax2);
                                r21[r9] = r9;
                                ?? r113 = r9;
                                z10 = r113 == true ? 1 : 0;
                                r0 = r113;
                            } else {
                                r0 = r17;
                                z10 = z9;
                            }
                            if (r0 == 0) {
                                r3 = r0;
                                r3 = r0;
                                z13 = z10;
                                z13 = z10;
                                if (r21[0] == 2) {
                                    r3 = r0;
                                    z13 = z10;
                                    if (m8074o() > i) {
                                        this.f14116D0 = r9;
                                        r21[0] = r9;
                                        m8061K(i);
                                        ?? r114 = r9;
                                        z13 = r114 == true ? 1 : 0;
                                        r3 = r114;
                                    }
                                }
                                r1 = r3;
                                r1 = r3;
                                z11 = z13;
                                z11 = z13;
                                if (r21[r9] != 2) {
                                }
                                if (i8 > i10) {
                                    z12 = false;
                                }
                                r12 = r2;
                                i7 = i8;
                                z3 = z6;
                                c0438hw = c0438hw3;
                                z4 = z12;
                            } else {
                                r1 = r0;
                                z11 = z10;
                            }
                            i10 = 8;
                            r2 = r1;
                            z12 = z11;
                            if (i8 > i10) {
                                z12 = false;
                            }
                            r12 = r2;
                            i7 = i8;
                            z3 = z6;
                            c0438hw = c0438hw3;
                            z4 = z12;
                        }
                        z5 = r12 == true ? 1 : 0;
                        this.f14124p0 = arrayList12;
                        if (z5) {
                            r21[0] = i4;
                            r21[1] = i3;
                        }
                        mo8055C(ed1Var.f3455m);
                    }
                }
                iMax8 = i15;
                i3 = i16;
                i = i14;
                i4 = i17;
            }
        }
        z = false;
        if (m8366S(64)) {
            z2 = true;
        } else {
            z2 = true;
        }
        ed1Var.getClass();
        ed1Var.f3450h = false;
        if (this.f14115C0 == 0) {
            c = 1;
        } else {
            c = 1;
        }
        ArrayList arrayList13 = this.f14124p0;
        if (r21[0] != 2) {
            z3 = true;
        } else {
            z3 = true;
        }
        this.f14133y0 = 0;
        this.f14134z0 = 0;
        i5 = i2;
        while (i6 < i5) {
            c0964vw2 = (C0964vw) this.f14124p0.get(i6);
            if (c0964vw2 instanceof C1001ww) {
                ((C1001ww) c0964vw2).m8365Q();
            }
        }
        zM8366S = m8366S(64);
        r12 = z;
        i7 = 0;
        z4 = true;
        while (z4) {
            i8 = i7 + 1;
            ed1Var.m2671t();
            this.f14133y0 = 0;
            this.f14134z0 = 0;
            m8066e(ed1Var);
            while (i13 < i5) {
                ((C0964vw) this.f14124p0.get(i13)).m8066e(ed1Var);
            }
            m8363O(ed1Var);
            weakReference = this.f14118F0;
            if (weakReference != null) {
                if (weakReference.get() != null) {
                    c0438hw3 = c0438hw;
                    z6 = z3;
                    ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14118F0.get()), ed1Var.m2663k(c0438hw3), 0, 5);
                    this.f14118F0 = null;
                } else {
                    c0438hw3 = c0438hw;
                    z6 = z3;
                }
                weakReference2 = this.f14120H0;
                if (weakReference2 != null) {
                    ed1Var.m2658f(ed1Var.m2663k(this.f13572K), ed1Var.m2663k((C0438hw) this.f14120H0.get()), 0, 5);
                    this.f14120H0 = null;
                }
                weakReference3 = this.f14119G0;
                if (weakReference3 != null) {
                    c0438hw4 = c0438hw2;
                    c0438hw2 = c0438hw4;
                    ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14119G0.get()), ed1Var.m2663k(c0438hw4), 0, 5);
                    this.f14119G0 = null;
                }
                weakReference4 = this.f14121I0;
                if (weakReference4 == null) {
                }
                ed1Var.m2667p();
                z7 = true;
            } else {
                c0438hw3 = c0438hw;
                z6 = z3;
                weakReference2 = this.f14120H0;
                if (weakReference2 != null) {
                    ed1Var.m2658f(ed1Var.m2663k(this.f13572K), ed1Var.m2663k((C0438hw) this.f14120H0.get()), 0, 5);
                    this.f14120H0 = null;
                }
                weakReference3 = this.f14119G0;
                if (weakReference3 != null) {
                    c0438hw4 = c0438hw2;
                    c0438hw2 = c0438hw4;
                    ed1Var.m2658f(ed1Var.m2663k((C0438hw) this.f14119G0.get()), ed1Var.m2663k(c0438hw4), 0, 5);
                    this.f14119G0 = null;
                }
                weakReference4 = this.f14121I0;
                if (weakReference4 == null) {
                }
                ed1Var.m2667p();
                z7 = true;
            }
            if (z7) {
                zArr[2] = false;
                zM8366S2 = m8366S(64);
                mo8063M(ed1Var, zM8366S2);
                size = this.f14124p0.size();
                i12 = 0;
                z14 = false;
                while (i12 < size) {
                    c0964vw = (C0964vw) this.f14124p0.get(i12);
                    c0964vw.mo8063M(ed1Var, zM8366S2);
                    boolean z210 = zM8366S2;
                    int i68 = size;
                    if (c0964vw.f13602h == -1) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    i12++;
                    zM8366S2 = z210;
                    size = i68;
                    z14 = z14;
                }
                z8 = z14;
            } else {
                mo8063M(ed1Var, zM8366S);
                while (i9 < i5) {
                    ((C0964vw) this.f14124p0.get(i9)).mo8063M(ed1Var, zM8366S);
                }
                z8 = false;
            }
            if (z6) {
                iMax3 = 0;
                iMax4 = 0;
                while (i11 < i5) {
                    C0964vw c0964vw111 = (C0964vw) this.f14124p0.get(i11);
                    iMax4 = Math.max(iMax4, c0964vw111.m8074o() + c0964vw111.f13585X);
                    iMax3 = Math.max(iMax3, c0964vw111.m8070i() + c0964vw111.f13586Y);
                }
                iMax5 = Math.max(this.f13589a0, iMax4);
                iMax6 = Math.max(this.f13591b0, iMax3);
                z8 = z8;
                r12 = r12;
                if (i4 == 2) {
                    z8 = z8;
                    r12 = r12;
                    if (m8074o() < iMax5) {
                        m8061K(iMax5);
                        r21[0] = 2;
                        z8 = true;
                        r12 = 1;
                    }
                }
                if (i3 == 2) {
                    m8058H(iMax6);
                    r21[1] = 2;
                    z8 = true;
                    r12 = 1;
                }
            }
            iMax = Math.max(this.f13589a0, m8074o());
            if (iMax > m8074o()) {
                m8061K(iMax);
                r9 = 1;
                r21[0] = 1;
                z9 = true;
                r17 = 1;
            } else {
                r9 = 1;
                r17 = r12;
                z9 = z8;
            }
            iMax2 = Math.max(this.f13591b0, m8070i());
            if (iMax2 > m8070i()) {
                m8058H(iMax2);
                r21[r9] = r9;
                ?? r115 = r9;
                z10 = r115 == true ? 1 : 0;
                r0 = r115;
            } else {
                r0 = r17;
                z10 = z9;
            }
            if (r0 == 0) {
                r3 = r0;
                r3 = r0;
                z13 = z10;
                z13 = z10;
                if (r21[0] == 2) {
                    r3 = r0;
                    z13 = z10;
                    if (m8074o() > i) {
                        this.f14116D0 = r9;
                        r21[0] = r9;
                        m8061K(i);
                        ?? r116 = r9;
                        z13 = r116 == true ? 1 : 0;
                        r3 = r116;
                    }
                }
                r1 = r3;
                r1 = r3;
                z11 = z13;
                z11 = z13;
                if (r21[r9] != 2) {
                }
                if (i8 > i10) {
                    z12 = false;
                }
                r12 = r2;
                i7 = i8;
                z3 = z6;
                c0438hw = c0438hw3;
                z4 = z12;
            } else {
                r1 = r0;
                z11 = z10;
            }
            i10 = 8;
            r2 = r1;
            z12 = z11;
            if (i8 > i10) {
                z12 = false;
            }
            r12 = r2;
            i7 = i8;
            z3 = z6;
            c0438hw = c0438hw3;
            z4 = z12;
        }
        z5 = r12 == true ? 1 : 0;
        this.f14124p0 = arrayList13;
        if (z5) {
            r21[0] = i4;
            r21[1] = i3;
        }
        mo8055C(ed1Var.f3455m);
    }

    /* JADX INFO: renamed from: S */
    public final boolean m8366S(int i) {
        return (this.f14115C0 & i) == i;
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: l */
    public final void mo8073l(StringBuilder sb) {
        sb.append(this.f13606j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f13581T);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.f13582U);
        sb.append("\n");
        ArrayList arrayList = this.f14124p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((C0964vw) obj).mo8073l(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
