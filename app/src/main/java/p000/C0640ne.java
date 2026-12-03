package p000;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: ne */
/* JADX INFO: loaded from: classes.dex */
public final class C0640ne {

    /* JADX INFO: renamed from: a */
    public Object f8396a;

    /* JADX INFO: renamed from: b */
    public Object f8397b;

    /* JADX INFO: renamed from: c */
    public Object f8398c;

    /* JADX INFO: renamed from: d */
    public Object f8399d;

    /* JADX INFO: renamed from: e */
    public Object f8400e;

    /* JADX INFO: renamed from: f */
    public Object f8401f;

    /* JADX INFO: renamed from: g */
    public Object f8402g;

    /* JADX INFO: renamed from: h */
    public Object f8403h;

    /* JADX INFO: renamed from: i */
    public Object f8404i;

    /* JADX INFO: renamed from: a */
    public C1019xd m5607a() {
        C1019xd c1019xd = (C1019xd) this.f8396a;
        iw2.m4272w(c1019xd, "localStore not initialized yet", new Object[0]);
        return c1019xd;
    }

    /* JADX INFO: renamed from: b */
    public pn2 m5608b() {
        pn2 pn2Var = (pn2) this.f8400e;
        iw2.m4272w(pn2Var, "syncEngine not initialized yet", new Object[0]);
        return pn2Var;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x04a5 A[Catch: IOException -> 0x04d6, TryCatch #1 {IOException -> 0x04d6, blocks: (B:127:0x0491, B:128:0x049d, B:130:0x04a5, B:133:0x04c0, B:135:0x04c5, B:137:0x04cb, B:150:0x04ee, B:153:0x04f8, B:154:0x0503), top: B:197:0x0491 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:133:0x04c0 A[Catch: IOException -> 0x04d6, TryCatch #1 {IOException -> 0x04d6, blocks: (B:127:0x0491, B:128:0x049d, B:130:0x04a5, B:133:0x04c0, B:135:0x04c5, B:137:0x04cb, B:150:0x04ee, B:153:0x04f8, B:154:0x0503), top: B:197:0x0491 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x04cb A[Catch: IOException -> 0x04d6, TRY_LEAVE, TryCatch #1 {IOException -> 0x04d6, blocks: (B:127:0x0491, B:128:0x049d, B:130:0x04a5, B:133:0x04c0, B:135:0x04c5, B:137:0x04cb, B:150:0x04ee, B:153:0x04f8, B:154:0x0503), top: B:197:0x0491 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:145:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:234:0x04c5 A[EDGE_INSN: B:234:0x04c5->B:135:0x04c5 BREAK  A[LOOP:7: B:128:0x049d->B:236:?], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public void m5609c(final C0104cf c0104cf, int i) {
        s31 s31Var;
        fb2 fb2Var;
        long jMax;
        ys2 ys2Var;
        s31 s31Var2;
        fb2 fb2Var2;
        ArrayList arrayList;
        C0796rd c0796rd;
        String str;
        C0796rd c0796rd2;
        C0796rd c0796rd3;
        Class<?> cls;
        String str2;
        int i2;
        if2 if2Var;
        C1084z4 c1084z4;
        int i3;
        C0991wm c0991wmM9054c;
        URL url;
        int i4;
        String str3;
        Integer numValueOf;
        String str4;
        ArrayList arrayList2;
        C0640ne c0640ne;
        int i5;
        byte[] bArr = c0104cf.f1677b;
        s31 s31Var3 = (s31) this.f8396a;
        fb2 fb2Var3 = (fb2) this.f8401f;
        ys2 ys2VarM3791a = ((hn1) this.f8398c).m3791a(c0104cf.f1676a);
        while (true) {
            final int i6 = 0;
            final int i7 = 1;
            if (!((Boolean) fb2Var3.m3030z(new ho2(this) { // from class: mv2

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0640ne f8060b;

                {
                    this.f8060b = this;
                }

                @Override // p000.ho2
                /* JADX INFO: renamed from: c */
                public final Object mo919c() {
                    int i8 = i6;
                    C0104cf c0104cf2 = c0104cf;
                    C0640ne c0640ne2 = this.f8060b;
                    switch (i8) {
                        case 0:
                            fb2 fb2Var4 = (fb2) c0640ne2.f8399d;
                            fb2Var4.getClass();
                            Boolean bool = (Boolean) fb2Var4.m3027w(new cb2(fb2Var4, c0104cf2, 0));
                            bool.booleanValue();
                            return bool;
                        default:
                            fb2 fb2Var5 = (fb2) c0640ne2.f8399d;
                            fb2Var5.getClass();
                            return (Iterable) fb2Var5.m3027w(new cb2(fb2Var5, c0104cf2, 1));
                    }
                }
            })).booleanValue()) {
                s31Var = s31Var3;
                fb2Var = fb2Var3;
                jMax = 0;
                break;
            }
            Iterable iterable = (Iterable) fb2Var3.m3030z(new ho2(this) { // from class: mv2

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0640ne f8060b;

                {
                    this.f8060b = this;
                }

                @Override // p000.ho2
                /* JADX INFO: renamed from: c */
                public final Object mo919c() {
                    int i8 = i7;
                    C0104cf c0104cf2 = c0104cf;
                    C0640ne c0640ne2 = this.f8060b;
                    switch (i8) {
                        case 0:
                            fb2 fb2Var4 = (fb2) c0640ne2.f8399d;
                            fb2Var4.getClass();
                            Boolean bool = (Boolean) fb2Var4.m3027w(new cb2(fb2Var4, c0104cf2, 0));
                            bool.booleanValue();
                            return bool;
                        default:
                            fb2 fb2Var5 = (fb2) c0640ne2.f8399d;
                            fb2Var5.getClass();
                            return (Iterable) fb2Var5.m3027w(new cb2(fb2Var5, c0104cf2, 1));
                    }
                }
            });
            ArrayList arrayList3 = new ArrayList();
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (ys2VarM3791a == null) {
                ay0.m751h("Uploader", "Unknown backend for %s, deleting event batch for it...", c0104cf);
                c0796rd3 = new C0796rd(null, -1L, 3);
                bArr = bArr;
                s31Var2 = s31Var3;
                fb2Var2 = fb2Var3;
                ys2Var = ys2VarM3791a;
                arrayList = arrayList3;
            } else {
                ArrayList arrayList4 = new ArrayList();
                C1056yd c1056yd = ((C0872te) iterable.iterator().next()).f12357c;
                String str5 = c1056yd.f14880h;
                String str6 = c1056yd.f14884l;
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    C0872te c0872te = (C0872te) it.next();
                    C1056yd c1056yd2 = c0872te.f12357c;
                    String str7 = c1056yd2.f14880h;
                    Iterator it2 = it;
                    String str8 = c1056yd2.f14884l;
                    if (Objects.equals(str5, str7) && Objects.equals(str6, str8)) {
                        arrayList4.add(c1056yd2);
                        arrayList3.add(c0872te);
                    }
                    it = it2;
                }
                String str9 = "proto";
                if (bArr != null) {
                    fb2 fb2Var4 = (fb2) this.f8404i;
                    Objects.requireNonNull(fb2Var4);
                    C0322er c0322er = (C0322er) fb2Var3.m3030z(new kv2(fb2Var4, 0));
                    C1019xd c1019xd = new C1019xd();
                    c1019xd.f14348a = new HashMap();
                    c1019xd.f14355h = Long.valueOf(((vh1) this.f8402g).m7995k());
                    c1019xd.f14356i = Long.valueOf(((vh1) this.f8403h).m7995k());
                    c1019xd.f14349b = "GDT_CLIENT_METRICS";
                    c1019xd.f14350c = str5;
                    uf0 uf0Var = new uf0("proto");
                    c0322er.getClass();
                    s31 s31Var4 = l02.f7009a;
                    s31Var4.getClass();
                    ys2Var = ys2VarM3791a;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        s31Var4.m7207r(c0322er, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    c1019xd.f14354g = new of0(uf0Var, byteArrayOutputStream.toByteArray());
                    arrayList4.add(((C1028xm) ys2Var).m8616a(c1019xd.m8533c()));
                } else {
                    ys2Var = ys2VarM3791a;
                }
                C1028xm c1028xm = (C1028xm) ys2Var;
                HashMap map = new HashMap();
                int i8 = 0;
                for (int size = arrayList4.size(); i8 < size; size = size) {
                    Object obj = arrayList4.get(i8);
                    i8++;
                    C1056yd c1056yd3 = (C1056yd) obj;
                    String str10 = c1056yd3.f14873a;
                    if (map.containsKey(str10)) {
                        ((List) map.get(str10)).add(c1056yd3);
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(c1056yd3);
                        map.put(str10, arrayList5);
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it3 = map.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    Iterator it4 = it3;
                    C1056yd c1056yd4 = (C1056yd) ((List) entry.getValue()).get(0);
                    z12 z12Var = z12.f15214a;
                    long jM7995k = c1028xm.f14501f.m7995k();
                    long jM7995k2 = c1028xm.f14500e.m7995k();
                    C0871td c0871td = new C0871td(new C0759qd(Integer.valueOf(c1056yd4.m8809b("sdk-version")), c1056yd4.m8808a("model"), c1056yd4.m8808a("hardware"), c1056yd4.m8808a("device"), c1056yd4.m8808a("product"), c1056yd4.m8808a("os-uild"), c1056yd4.m8808a("manufacturer"), c1056yd4.m8808a("fingerprint"), c1056yd4.m8808a("locale"), c1056yd4.m8808a("country"), c1056yd4.m8808a("mcc_mnc"), c1056yd4.m8808a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str3 = null;
                    } catch (NumberFormatException unused2) {
                        str3 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it5 = ((List) entry.getValue()).iterator();
                    while (it5.hasNext()) {
                        Iterator it6 = it5;
                        C1056yd c1056yd5 = (C1056yd) it5.next();
                        C0871td c0871td2 = c0871td;
                        of0 of0Var = c1056yd5.f14875c;
                        List list = c1056yd5.f14883k;
                        byte[] bArr2 = c1056yd5.f14882j;
                        s31 s31Var5 = s31Var3;
                        uf0 uf0Var2 = of0Var.f8982a;
                        byte[] bArr3 = of0Var.f8983b;
                        fb2 fb2Var5 = fb2Var3;
                        if (uf0Var2.equals(new uf0(str9))) {
                            c0640ne = new C0640ne();
                            c0640ne.f8401f = bArr3;
                            str4 = str9;
                        } else {
                            str4 = str9;
                            if (uf0Var2.equals(new uf0("json"))) {
                                String str11 = new String(bArr3, Charset.forName("UTF-8"));
                                c0640ne = new C0640ne();
                                c0640ne.f8402g = str11;
                            } else {
                                arrayList2 = arrayList3;
                                String strM756n = ay0.m756n("CctTransportBackend");
                                if (Log.isLoggable(strM756n, 5)) {
                                    Log.w(strM756n, "Received event of unsupported encoding " + uf0Var2 + ". Skipping...");
                                }
                            }
                            c0871td = c0871td2;
                            it5 = it6;
                            s31Var3 = s31Var5;
                            fb2Var3 = fb2Var5;
                            str9 = str4;
                            arrayList3 = arrayList2;
                        }
                        ArrayList arrayList8 = arrayList3;
                        c0640ne.f8397b = Long.valueOf(c1056yd5.f14876d);
                        c0640ne.f8398c = Long.valueOf(c1056yd5.f14877e);
                        String str12 = (String) c1056yd5.f14878f.get("tz-offset");
                        c0640ne.f8399d = Long.valueOf(str12 == null ? 0L : Long.valueOf(str12).longValue());
                        c0640ne.f8403h = new C0797re((fr1) fr1.f4182a.get(c1056yd5.m8809b("net-type")), (er1) er1.f3636a.get(c1056yd5.m8809b("mobile-subtype")));
                        Integer num = c1056yd5.f14874b;
                        if (num != null) {
                            c0640ne.f8396a = num;
                        }
                        Integer num2 = c1056yd5.f14879g;
                        if (num2 != null) {
                            C0103ce c0103ce = new C0103ce(new C0067be(num2));
                            EnumC0998wt enumC0998wt = EnumC0998wt.f14037a;
                            c0640ne.f8400e = new C0908ud(c0103ce);
                        }
                        byte[] bArr4 = c1056yd5.f14881i;
                        if (bArr4 == null && bArr2 == null && list == null) {
                            arrayList2 = arrayList8;
                        } else {
                            if (bArr4 == null) {
                                bArr4 = null;
                            }
                            ArrayList arrayList9 = new ArrayList();
                            if (list != null) {
                                ArrayList arrayList10 = new ArrayList(list.size());
                                Iterator it7 = list.iterator();
                                while (it7.hasNext()) {
                                    arrayList10.add(Base64.encodeToString((byte[]) it7.next(), 2));
                                    it7 = it7;
                                    arrayList8 = arrayList8;
                                }
                                arrayList2 = arrayList8;
                                i5 = 2;
                                arrayList9.addAll(arrayList10);
                            } else {
                                arrayList2 = arrayList8;
                                i5 = 2;
                            }
                            if (bArr2 != null) {
                                arrayList9.add(Base64.encodeToString(bArr2, i5));
                            }
                            if (arrayList9.isEmpty()) {
                                arrayList9 = null;
                            }
                            c0640ne.f8404i = new C0015ae(bArr4, arrayList9);
                        }
                        String strConcat = ((Long) c0640ne.f8397b) == null ? " eventTimeMs" : "";
                        if (((Long) c0640ne.f8398c) == null) {
                            strConcat = strConcat.concat(" eventUptimeMs");
                        }
                        if (((Long) c0640ne.f8399d) == null) {
                            strConcat = strConcat.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat.isEmpty()) {
                            C0933v1.m7860g("Missing required properties:".concat(strConcat));
                            return;
                        }
                        arrayList7.add(new C0677oe(((Long) c0640ne.f8397b).longValue(), (Integer) c0640ne.f8396a, (C0908ud) c0640ne.f8400e, ((Long) c0640ne.f8398c).longValue(), (byte[]) c0640ne.f8401f, (String) c0640ne.f8402g, ((Long) c0640ne.f8399d).longValue(), (C0797re) c0640ne.f8403h, (C0015ae) c0640ne.f8404i));
                        c0871td = c0871td2;
                        it5 = it6;
                        s31Var3 = s31Var5;
                        fb2Var3 = fb2Var5;
                        str9 = str4;
                        arrayList3 = arrayList2;
                    }
                    arrayList6.add(new C0722pe(jM7995k, jM7995k2, c0871td, numValueOf, str3, arrayList7));
                    it3 = it4;
                    str9 = str9;
                }
                s31Var2 = s31Var3;
                fb2Var2 = fb2Var3;
                arrayList = arrayList3;
                C0833sd c0833sd = new C0833sd(arrayList6);
                URL urlM8615b = c1028xm.f14499d;
                if (bArr != 0) {
                    try {
                        C0280dl c0280dlM2276a = C0280dl.m2276a(bArr);
                        str = c0280dlM2276a.f3034b;
                        if (str == null) {
                            str = null;
                        }
                        urlM8615b = C1028xm.m8615b(c0280dlM2276a.f3033a);
                    } catch (IllegalArgumentException unused3) {
                        c0796rd = new C0796rd(null, -1L, 3);
                    }
                } else {
                    str = null;
                }
                Iterator it8 = arrayList4.iterator();
                try {
                    if (it8.hasNext()) {
                        str2 = ((C1056yd) it8.next()).f14880h;
                        int size2 = arrayList4.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size2) {
                                Object obj2 = arrayList4.get(i9);
                                i9++;
                                String str13 = ((C1056yd) obj2).f14880h;
                                if (!Objects.equals(str2, str13)) {
                                    String strM756n2 = ay0.m756n("CctTransportBackend");
                                    i2 = 5;
                                    if (Log.isLoggable(strM756n2, 5)) {
                                        Log.w(strM756n2, "Invalid pseudonymous id event found: " + str13);
                                    }
                                    str2 = null;
                                    break;
                                }
                            }
                        }
                        if2Var = new if2(urlM8615b, c0833sd, str, str2);
                        c1084z4 = new C1084z4(c1028xm, 3);
                        i3 = i2;
                        do {
                            c0991wmM9054c = c1084z4.m9054c(if2Var);
                            url = c0991wmM9054c.f13966b;
                            if (url != null) {
                                ay0.m751h("CctTransportBackend", "Following redirect to: %s", url);
                                if2Var = new if2(url, (C0833sd) if2Var.f5508d, (String) if2Var.f5509e, (String) if2Var.f5506b);
                            } else {
                                if2Var = null;
                            }
                            if (if2Var != null) {
                                break;
                            } else {
                                i3--;
                            }
                        } while (i3 >= 1);
                        i4 = c0991wmM9054c.f13965a;
                        if (i4 == 200) {
                            c0796rd2 = new C0796rd(c0991wmM9054c.f13968d, c0991wmM9054c.f13967c, 1);
                        } else {
                            if (i4 >= 500 && i4 != 404) {
                                if (i4 == 400) {
                                    try {
                                        c0796rd = new C0796rd(null, -1L, 4);
                                    } catch (IOException e) {
                                        e = e;
                                        ay0.m753k(e, "CctTransportBackend", "Could not make request to the backend");
                                        c0796rd = new C0796rd(null, -1L, 2);
                                    }
                                } else {
                                    c0796rd = new C0796rd(null, -1L, 3);
                                }
                            }
                            c0796rd2 = c0796rd;
                        }
                        if (str6 != null && c0796rd2.f11476c != null) {
                            try {
                                cls = Class.forName(str6);
                                if (o12.class.isAssignableFrom(cls) && cls.getConstructor(Context.class).newInstance((Context) this.f8397b) != null) {
                                    throw new ClassCastException();
                                }
                            } catch (Exception e2) {
                                ay0.m753k(e2, "Uploader", "Could not update pseudonymous id via ".concat(str6));
                            }
                        }
                        c0796rd3 = c0796rd2;
                    } else {
                        str2 = null;
                    }
                    if2Var = new if2(urlM8615b, c0833sd, str, str2);
                    c1084z4 = new C1084z4(c1028xm, 3);
                    i3 = i2;
                    do {
                        c0991wmM9054c = c1084z4.m9054c(if2Var);
                        url = c0991wmM9054c.f13966b;
                        if (url != null) {
                            ay0.m751h("CctTransportBackend", "Following redirect to: %s", url);
                            if2Var = new if2(url, (C0833sd) if2Var.f5508d, (String) if2Var.f5509e, (String) if2Var.f5506b);
                        } else {
                            if2Var = null;
                        }
                        if (if2Var != null) {
                            break;
                            break;
                        }
                        i3--;
                    } while (i3 >= 1);
                    i4 = c0991wmM9054c.f13965a;
                    if (i4 == 200) {
                        c0796rd2 = new C0796rd(c0991wmM9054c.f13968d, c0991wmM9054c.f13967c, 1);
                    } else {
                        c0796rd = i4 >= 500 ? new C0796rd(null, -1L, 2) : new C0796rd(null, -1L, 2);
                        c0796rd2 = c0796rd;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
                i2 = 5;
                if (str6 != null) {
                    cls = Class.forName(str6);
                    if (o12.class.isAssignableFrom(cls)) {
                        throw new ClassCastException();
                    }
                }
                c0796rd3 = c0796rd2;
            }
            int i10 = c0796rd3.f11474a;
            if (i10 == 2) {
                fb2Var2.m3030z(new v00(this, arrayList, c0104cf, 11));
                s31Var2.m7192T(c0104cf, i + 1, true);
                return;
            }
            s31Var = s31Var2;
            fb2Var = fb2Var2;
            ArrayList arrayList11 = arrayList;
            fb2Var.m3030z(new C0058b5(28, this, arrayList11));
            if (i10 == 1) {
                jMax = Math.max(0L, c0796rd3.f11475b);
                if (bArr == null) {
                    break;
                }
                fb2Var.m3030z(new ij1(this, 15));
                break;
            }
            if (i10 == 4) {
                HashMap map2 = new HashMap();
                int size3 = arrayList11.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj3 = arrayList11.get(i11);
                    i11++;
                    String str14 = ((C0872te) obj3).f12357c.f14873a;
                    if (map2.containsKey(str14)) {
                        map2.put(str14, Integer.valueOf(((Integer) map2.get(str14)).intValue() + 1));
                    } else {
                        map2.put(str14, 1);
                    }
                }
                fb2Var.m3030z(new C0058b5(29, this, map2));
            }
            fb2Var3 = fb2Var;
            s31Var3 = s31Var;
            bArr = bArr;
            ys2VarM3791a = ys2Var;
        }
        fb2Var.m3030z(new C0487j9(this, jMax, c0104cf));
        fb2 fb2Var6 = (fb2) this.f8399d;
        fb2Var6.getClass();
        if (((Boolean) fb2Var6.m3027w(new cb2(fb2Var6, c0104cf, 0))).booleanValue()) {
            s31Var.m7192T(c0104cf, i, true);
        }
    }
}
