package p000;

import android.text.TextUtils;
import com.google.firebase.inappmessaging.model.MessageType;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q41 implements ku0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10688a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s41 f10689b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f10690c;

    public /* synthetic */ q41(s41 s41Var, String str, int i) {
        this.f10688a = i;
        this.f10689b = s41Var;
        this.f10690c = str;
    }

    /* JADX WARN: Code duplicated, block: B:185:0x03df  */
    @Override // p000.ku0
    public final Object apply(Object obj) {
        String strM1103u;
        String strM1104v;
        n31 n31Var;
        C1045y2 c1045y2;
        l41 c0311eg;
        l41 q02Var;
        n31 n31Var2;
        n31 n31Var3;
        C1045y2 c1045y3;
        n31 n31Var4;
        n31 n31Var5;
        int i = this.f10688a;
        String str = this.f10690c;
        s41 s41Var = this.f10689b;
        switch (i) {
            case 0:
                C0023am c0023am = (C0023am) obj;
                s41Var.getClass();
                if (!li2.m5061b(c0023am.m284x(), 1)) {
                    if (li2.m5061b(c0023am.m284x(), 2)) {
                        String strM8879u = c0023am.m282v().m8879u();
                        String strM8880v = c0023am.m282v().m8880v();
                        if (!c0023am.m283w()) {
                            C0896u1 c0896u1 = s41Var.f11822l;
                            c0896u1.f12601b.execute(new RunnableC0553l1(2, c0896u1, c0023am.m282v().m8882y()));
                        }
                        strM1103u = strM8879u;
                        strM1104v = strM8880v;
                    }
                    return dk1.f3026a;
                }
                strM1103u = c0023am.m279A().m1103u();
                strM1104v = c0023am.m279A().m1104v();
                rm1 rm1VarM280t = c0023am.m280t();
                boolean zM283w = c0023am.m283w();
                c0023am.m281u();
                wx0.m8388l(rm1VarM280t, "FirebaseInAppMessaging content cannot be null.");
                wx0.m8388l(strM1103u, "FirebaseInAppMessaging campaign id cannot be null.");
                wx0.m8388l(strM1104v, "FirebaseInAppMessaging campaign name cannot be null.");
                "Decoding message: ".concat(rm1VarM280t.toString());
                zx0.m9300q();
                C1027xl c1027xl = new C1027xl(0, strM1103u, strM1104v, zM283w);
                int iM5079t = li2.m5079t(rm1VarM280t.m7056x());
                if (iM5079t == 0) {
                    om1 om1VarM7053t = rm1VarM280t.m7053t();
                    String strM6227u = !TextUtils.isEmpty(om1VarM7053t.m6227u()) ? om1VarM7053t.m6227u() : null;
                    if (TextUtils.isEmpty(om1VarM7053t.m6229x())) {
                        n31Var = null;
                    } else {
                        String strM6229x = om1VarM7053t.m6229x();
                        if (TextUtils.isEmpty(strM6229x)) {
                            strM6229x = null;
                        }
                        if (TextUtils.isEmpty(strM6229x)) {
                            pt1.m6581o("ImageData model must have an imageUrl");
                            return null;
                        }
                        n31Var = new n31(strM6229x);
                    }
                    if (om1VarM7053t.m6231z()) {
                        C0097c8 c0097c8M2250p = di1.m2250p(om1VarM7053t.m6226t());
                        c1045y2 = new C1045y2((String) c0097c8M2250p.f1599b, (C0109ck) c0097c8M2250p.f1600c);
                    } else {
                        c1045y2 = null;
                    }
                    up2 up2VarM2251q = om1VarM7053t.m6224A() ? di1.m2251q(om1VarM7053t.m6228v()) : null;
                    up2 up2VarM2251q2 = om1VarM7053t.m6225B() ? di1.m2251q(om1VarM7053t.m6230y()) : null;
                    if (up2VarM2251q2 == null) {
                        pt1.m6581o("Banner model must have a title");
                        return null;
                    }
                    if (TextUtils.isEmpty(strM6227u)) {
                        pt1.m6581o("Banner model must have a background color");
                        return null;
                    }
                    c0311eg = new C0311eg(c1027xl, up2VarM2251q2, up2VarM2251q, n31Var, c1045y2, strM6227u);
                } else {
                    if (iM5079t != 1) {
                        if (iM5079t == 2) {
                            sm1 sm1VarM7055w = rm1VarM280t.m7055w();
                            if (TextUtils.isEmpty(sm1VarM7055w.m7319v())) {
                                n31Var3 = null;
                            } else {
                                String strM7319v = sm1VarM7055w.m7319v();
                                if (TextUtils.isEmpty(strM7319v)) {
                                    strM7319v = null;
                                }
                                if (TextUtils.isEmpty(strM7319v)) {
                                    pt1.m6581o("ImageData model must have an imageUrl");
                                    return null;
                                }
                                n31Var3 = new n31(strM7319v);
                            }
                            if (sm1VarM7055w.m7320w()) {
                                C0097c8 c0097c8M2250p2 = di1.m2250p(sm1VarM7055w.m7318t());
                                c1045y3 = new C1045y2((String) c0097c8M2250p2.f1599b, (C0109ck) c0097c8M2250p2.f1600c);
                            } else {
                                c1045y3 = null;
                            }
                            if (n31Var3 == null) {
                                pt1.m6581o("ImageOnly model must have image data");
                                return null;
                            }
                            r31 r31Var = new r31(c1027xl, MessageType.IMAGE_ONLY);
                            r31Var.f11353c = n31Var3;
                            r31Var.f11354d = c1045y3;
                            q02Var = r31Var;
                        } else if (iM5079t != 3) {
                            q02Var = new q02(new C1027xl(0, strM1103u, strM1104v, zM283w), MessageType.UNSUPPORTED);
                        } else {
                            qm1 qm1VarM7054u = rm1VarM280t.m7054u();
                            up2 up2VarM2251q3 = qm1VarM7054u.m6810I() ? di1.m2251q(qm1VarM7054u.m6804C()) : null;
                            up2 up2VarM2251q4 = qm1VarM7054u.m6805D() ? di1.m2251q(qm1VarM7054u.m6812u()) : null;
                            String strM6811t = !TextUtils.isEmpty(qm1VarM7054u.m6811t()) ? qm1VarM7054u.m6811t() : null;
                            C1045y2 c1045y2M2249o = (qm1VarM7054u.m6806E() || qm1VarM7054u.m6807F()) ? di1.m2249o(qm1VarM7054u.m6815y(), qm1VarM7054u.m6816z()) : null;
                            C1045y2 c1045y2M2249o2 = (qm1VarM7054u.m6808G() || qm1VarM7054u.m6809H()) ? di1.m2249o(qm1VarM7054u.m6802A(), qm1VarM7054u.m6803B()) : null;
                            if (TextUtils.isEmpty(qm1VarM7054u.m6814x())) {
                                n31Var4 = null;
                            } else {
                                String strM6814x = qm1VarM7054u.m6814x();
                                if (TextUtils.isEmpty(strM6814x)) {
                                    strM6814x = null;
                                }
                                if (TextUtils.isEmpty(strM6814x)) {
                                    pt1.m6581o("ImageData model must have an imageUrl");
                                    return null;
                                }
                                n31Var4 = new n31(strM6814x);
                            }
                            if (TextUtils.isEmpty(qm1VarM7054u.m6813w())) {
                                n31Var5 = null;
                            } else {
                                String strM6813w = qm1VarM7054u.m6813w();
                                if (TextUtils.isEmpty(strM6813w)) {
                                    strM6813w = null;
                                }
                                if (TextUtils.isEmpty(strM6813w)) {
                                    pt1.m6581o("ImageData model must have an imageUrl");
                                    return null;
                                }
                                n31Var5 = new n31(strM6813w);
                            }
                            if (c1045y2M2249o == null) {
                                pt1.m6581o("Card model must have a primary action");
                                return null;
                            }
                            if (c1045y2M2249o.f14687b == null) {
                                pt1.m6581o("Card model must have a primary action button");
                                return null;
                            }
                            if (c1045y2M2249o2 != null && c1045y2M2249o2.f14687b == null) {
                                pt1.m6581o("Card model secondary action must be null or have a button");
                                return null;
                            }
                            if (up2VarM2251q3 == null) {
                                pt1.m6581o("Card model must have a title");
                                return null;
                            }
                            if (n31Var4 == null && n31Var5 == null) {
                                pt1.m6581o("Card model must have at least one image");
                                return null;
                            }
                            if (TextUtils.isEmpty(strM6811t)) {
                                pt1.m6581o("Card model must have a background color");
                                return null;
                            }
                            c0311eg = new C0648nm(c1027xl, up2VarM2251q3, up2VarM2251q4, n31Var4, n31Var5, strM6811t, c1045y2M2249o, c1045y2M2249o2);
                        }
                        if (!q02Var.f7059a.equals(MessageType.UNSUPPORTED)) {
                            gt2 gt2Var = new gt2();
                            gt2Var.f4690a = q02Var;
                            gt2Var.f4691b = str;
                            return xj1.m8563a(gt2Var);
                        }
                        return dk1.f3026a;
                    }
                    tm1 tm1VarM7057y = rm1VarM280t.m7057y();
                    String strM7564v = !TextUtils.isEmpty(tm1VarM7057y.m7564v()) ? tm1VarM7057y.m7564v() : null;
                    if (TextUtils.isEmpty(tm1VarM7057y.m7566y())) {
                        n31Var2 = null;
                    } else {
                        String strM7566y = tm1VarM7057y.m7566y();
                        if (TextUtils.isEmpty(strM7566y)) {
                            strM7566y = null;
                        }
                        if (TextUtils.isEmpty(strM7566y)) {
                            pt1.m6581o("ImageData model must have an imageUrl");
                            return null;
                        }
                        n31Var2 = new n31(strM7566y);
                    }
                    C1045y2 c1045y2M2249o3 = tm1VarM7057y.m7559A() ? di1.m2249o(tm1VarM7057y.m7562t(), tm1VarM7057y.m7563u()) : null;
                    up2 up2VarM2251q5 = tm1VarM7057y.m7560B() ? di1.m2251q(tm1VarM7057y.m7565w()) : null;
                    up2 up2VarM2251q6 = tm1VarM7057y.m7561C() ? di1.m2251q(tm1VarM7057y.m7567z()) : null;
                    if (up2VarM2251q6 == null) {
                        pt1.m6581o("Modal model must have a title");
                        return null;
                    }
                    if (c1045y2M2249o3 != null && c1045y2M2249o3.f14687b == null) {
                        pt1.m6581o("Modal model action must be null or have a button");
                        return null;
                    }
                    if (TextUtils.isEmpty(strM7564v)) {
                        pt1.m6581o("Modal model must have a background color");
                        return null;
                    }
                    c0311eg = new ao1(c1027xl, up2VarM2251q6, up2VarM2251q5, n31Var2, c1045y2M2249o3, strM7564v);
                }
                q02Var = c0311eg;
                if (!q02Var.f7059a.equals(MessageType.UNSUPPORTED)) {
                    gt2 gt2Var2 = new gt2();
                    gt2Var2.f4690a = q02Var;
                    gt2Var2.f4691b = str;
                    return xj1.m8563a(gt2Var2);
                }
                return dk1.f3026a;
            default:
                C0023am c0023am2 = (C0023am) obj;
                s41Var.getClass();
                if (c0023am2.m283w() || !str.equals("ON_FOREGROUND")) {
                    return xj1.m8563a(c0023am2);
                }
                d42 d42Var = s41Var.f11818h;
                C1020xe c1020xe = s41Var.f11819i;
                return new ik1(new gk1(0, new bt1(3, new bt1(2, new mk1(new fk1(new ik1(new fk1(d42Var.m2186a(), xj1.m8563a(a42.m61u()), 2), new b42(d42Var, c1020xe, 2), 1), new b42(d42Var, c1020xe, 3), 0)), new qm0(26)), new w90(new fh2(), 1)), new qm0(27)), new n41(c0023am2), 1);
        }
    }
}
