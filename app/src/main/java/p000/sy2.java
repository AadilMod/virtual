package p000;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.cloudmessaging.IMessengerCompat;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.GenericIdpActivity;
import com.google.firebase.auth.internal.RecaptchaActivity;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class sy2 implements eu1, wy1, OnCompleteListener, eq3, rb3, Continuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12163a;

    /* JADX INFO: renamed from: b */
    public Object f12164b;

    /* JADX INFO: renamed from: c */
    public Object f12165c;

    public sy2(IBinder iBinder) throws RemoteException {
        this.f12163a = 26;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f12164b = new Messenger(iBinder);
            this.f12165c = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, IMessengerCompat.DESCRIPTOR)) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.f12165c = new ph3(iBinder);
            this.f12164b = null;
        }
    }

    /* JADX INFO: renamed from: A */
    public static sy2 m7370A(ma3 ma3Var) throws GeneralSecurityException {
        int iOrdinal = ma3Var.ordinal();
        boolean z = false;
        int i = 25;
        int i2 = 7;
        if (iOrdinal == 0) {
            return new sy2(i, new ii3("HmacSha256", i2), ma3.f7687a, z);
        }
        if (iOrdinal == 1) {
            return new sy2(i, new ii3("HmacSha384", i2), ma3.f7688b, z);
        }
        if (iOrdinal == 2) {
            return new sy2(i, new ii3("HmacSha512", i2), ma3.f7689c, z);
        }
        throw new GeneralSecurityException("invalid curve type: ".concat(ma3Var.toString()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public static final sy2 m7371E(h93 h93Var) throws GeneralSecurityException {
        ye3 fo3Var;
        boolean z;
        zg3 zg3Var = do0.f3087m;
        if (h93Var.m3653u() <= 0) {
            xv2.m8669l("empty keyset");
            return null;
        }
        vg3 vg3Var = vg3.f13368m;
        ArrayList arrayList = new ArrayList(h93Var.m3653u());
        Iterator it = h93Var.m3655z().iterator();
        while (true) {
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            if (!it.hasNext()) {
                List<mf3> listUnmodifiableList = Collections.unmodifiableList(arrayList);
                if ((vg3.class.equals(rg3.class) ? vg3.class.cast(zg3Var) : (!vg3.class.equals(vg3.class) || ((AtomicBoolean) hl3.f5060a.f1076a).get()) ? null : vg3.class.cast(new vg3((int) (objArr == true ? 1 : 0)))) == null) {
                    HashSet hashSet = new HashSet();
                    boolean z2 = false;
                    for (mf3 mf3Var : listUnmodifiableList) {
                        int i2 = mf3Var.f7759c;
                        if (hashSet.contains(Integer.valueOf(i2))) {
                            throw new GeneralSecurityException(li2.m5066g("KeyID ", i2, " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing."));
                        }
                        hashSet.add(Integer.valueOf(i2));
                        z2 |= mf3Var.f7760d;
                    }
                    if (!z2) {
                        xv2.m8669l("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                        return null;
                    }
                }
                return new sy2(20, (Object) listUnmodifiableList, (Object) new HashMap(), (boolean) (objArr2 == true ? 1 : 0));
            }
            g93 g93Var = (g93) it.next();
            int iM3299u = g93Var.m3299u();
            try {
                ry0 ry0VarM7373K = m7373K(g93Var);
                rg3 rg3Var = (rg3) (rg3.class.equals(rg3.class) ? rg3.class.cast(zg3Var) : (!rg3.class.equals(vg3.class) || ((AtomicBoolean) hl3.f5060a.f1076a).get()) ? null : rg3.class.cast(new vg3((int) (objArr4 == true ? 1 : 0))));
                if (rg3Var == null) {
                    throw new GeneralSecurityException("Passed in configuration cannot be used to serialize into proto keyset format.");
                }
                fo3Var = rg3Var.mo1790f(ry0VarM7373K);
                z = false;
            } catch (GeneralSecurityException e) {
                if ((vg3.class.equals(rg3.class) ? vg3.class.cast(zg3Var) : (!vg3.class.equals(vg3.class) || ((AtomicBoolean) hl3.f5060a.f1076a).get()) ? null : vg3.class.cast(new vg3((int) (objArr3 == true ? 1 : 0)))) == null) {
                    throw e;
                }
                fo3Var = new fo3(m7373K(g93Var), vg3Var);
                z = true;
            }
            ye3 ye3Var = fo3Var;
            if ((vg3.class.equals(rg3.class) ? vg3.class.cast(zg3Var) : (!vg3.class.equals(vg3.class) || ((AtomicBoolean) hl3.f5060a.f1076a).get()) ? null : vg3.class.cast(new vg3(i))) == null && !m7374L(g93Var.m3301z())) {
                xv2.m8669l("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
                return null;
            }
            arrayList.add(new mf3(ye3Var, g93Var.m3301z(), iM3299u, iM3299u == h93Var.m3654v(), z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: F */
    public static final sy2 m7372F(b02 b02Var) throws GeneralSecurityException {
        int i;
        hg3 hg3Var = (hg3) b02Var.f1076a;
        di1 di1Var = do0.f3088n;
        y90 y90Var = new y90(9);
        ArrayList arrayList = (ArrayList) y90Var.f14796c;
        y90Var.f14797d = di1Var;
        jf3 jf3Var = new jf3(hg3Var);
        po2 po2Var = po2.f10425n;
        jf3Var.f6174c = po2Var;
        jf3Var.f6172a = true;
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((jf3) obj).f6172a = false;
        }
        arrayList.add(jf3Var);
        sy2 sy2Var = null;
        if (y90Var.f14795b) {
            xv2.m8669l("KeysetHandle.Builder#build must only be called once");
            return null;
        }
        y90Var.f14795b = true;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i3 = 0;
        while (i3 < arrayList.size() - 1) {
            int i4 = i3 + 1;
            if (((jf3) arrayList.get(i3)).f6174c == po2Var && ((jf3) arrayList.get(i4)).f6174c != po2Var) {
                xv2.m8669l("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                return null;
            }
            i3 = i4;
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList.size();
        Integer num = null;
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            jf3 jf3Var2 = (jf3) obj2;
            jf3Var2.getClass();
            hg3 hg3Var2 = jf3Var2.f6173b;
            po2 po2Var2 = jf3Var2.f6174c;
            if (po2Var2 == null) {
                sy2 sy2Var2 = sy2Var;
                xv2.m8669l("No ID was set (with withFixedId or withRandomId)");
                return sy2Var2;
            }
            if (po2Var2 == po2Var) {
                int i6 = 0;
                while (true) {
                    if (i6 != 0 && !hashSet.contains(Integer.valueOf(i6))) {
                        break;
                    }
                    Charset charset = jp3.f6313a;
                    i6 = 0;
                    while (i6 == 0) {
                        byte[] bArrM3459a = gp3.m3459a(4);
                        i6 = (bArrM3459a[3] & 255) | ((bArrM3459a[2] & 255) << 8) | ((bArrM3459a[0] & 255) << 24) | ((bArrM3459a[1] & 255) << 16);
                        sy2Var = sy2Var;
                    }
                }
                i = i6;
            } else {
                i = 0;
            }
            sy2 sy2Var3 = sy2Var;
            Integer numValueOf = Integer.valueOf(i);
            if (hashSet.contains(numValueOf)) {
                throw new GeneralSecurityException(li2.m5066g("Id ", i, " is used twice in the keyset"));
            }
            hashSet.add(numValueOf);
            if (((di1) y90Var.f14797d) == null) {
                xv2.m8669l("Cannot build keyset: a target Configuration is required to generate a key from Parameters. Use Builder#setConfiguration.");
                return sy2Var3;
            }
            ye3 ye3VarM4843a = ko3.f6873b.m4843a(hg3Var2, true != hg3Var2.mo1412a() ? sy2Var3 : numValueOf);
            boolean z2 = jf3Var2.f6172a;
            mf3 mf3Var = new mf3(ye3VarM4843a, 3, i, z2, false);
            if (z2) {
                if (num != null) {
                    xv2.m8669l("Two primaries were set");
                    return sy2Var3;
                }
                num = numValueOf;
            }
            arrayList2.add(mf3Var);
            sy2Var = sy2Var3;
        }
        sy2 sy2Var4 = sy2Var;
        if (num == null) {
            xv2.m8669l("No primary was set");
            return sy2Var4;
        }
        sy2 sy2Var5 = new sy2(20, arrayList2, (HashMap) y90Var.f14798e, z);
        sy2Var5.m7397y();
        return sy2Var5;
    }

    /* JADX INFO: renamed from: K */
    public static ry0 m7373K(g93 g93Var) {
        return ry0.m7144j(g93Var.m3300v().m7950x(), g93Var.m3300v().m7949w(), f40.m2918Z(g93Var.m3300v().m7948A()), f40.m2924c0(g93Var.m3298A()), g93Var.m3298A() == 5 ? null : Integer.valueOf(g93Var.m3299u()));
    }

    /* JADX INFO: renamed from: L */
    public static boolean m7374L(int i) {
        int i2 = i - 2;
        return i2 == 1 || i2 == 2 || i2 == 3;
    }

    /* JADX INFO: renamed from: u */
    public static va3 m7375u(hm0 hm0Var, nc3 nc3Var) {
        do0.m2306i(hm0Var);
        do0.m2306i(nc3Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h83(nc3Var));
        List list = (List) nc3Var.f8371f.f15249a;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(new h83((rc3) list.get(i)));
            }
        }
        va3 va3Var = new va3(hm0Var, arrayList);
        va3Var.f13247o = new hb3(nc3Var.f8374i, nc3Var.f8373h);
        va3Var.f13248p = nc3Var.f8375j;
        va3Var.f13249q = nc3Var.f8376k;
        va3Var.m7966g(ho3.m3816t(nc3Var.f8377l));
        List arrayList2 = nc3Var.f8378m;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        va3Var.f13251s = arrayList2;
        return va3Var;
    }

    /* JADX INFO: renamed from: B */
    public mf3 m7376B(int i) {
        List list = (List) this.f12165c;
        if (i < 0 || i >= list.size()) {
            p41.m6406e(li2.m5065f("Invalid index ", i, list.size(), " for keyset of size "));
            return null;
        }
        mf3 mf3Var = (mf3) list.get(i);
        if (!m7374L(mf3Var.f7762f)) {
            C0933v1.m7860g(li2.m5066g("Keyset-Entry at position ", i, " has wrong status"));
            return null;
        }
        if (!mf3Var.f7761e) {
            return (mf3) list.get(i);
        }
        C0933v1.m7860g(li2.m5066g("Keyset-Entry at position ", i, " didn't parse correctly"));
        return null;
    }

    /* JADX INFO: renamed from: C */
    public void m7377C(h93 h93Var) throws IOException {
        if (((SharedPreferences.Editor) this.f12164b).putString((String) this.f12165c, f40.m2913T(h93Var.m1023e())).commit()) {
            return;
        }
        qm0.m6795e("Failed to write to SharedPreferences");
    }

    /* JADX INFO: renamed from: D */
    public mf3 m7378D() {
        for (mf3 mf3Var : (List) this.f12165c) {
            if (mf3Var != null && mf3Var.f7760d) {
                if (mf3Var.f7758b == gf3.f4473c) {
                    return mf3Var;
                }
                C0933v1.m7860g("Keyset has primary which isn't enabled");
                return null;
            }
        }
        C0933v1.m7860g("Keyset has no valid primary");
        return null;
    }

    /* JADX INFO: renamed from: G */
    public sy2 m7379G() throws GeneralSecurityException {
        ye3 fo3Var;
        List<mf3> list = (List) this.f12165c;
        ArrayList arrayList = new ArrayList(list.size());
        for (mf3 mf3Var : list) {
            ye3 ye3Var = mf3Var.f7757a;
            if (ye3Var instanceof qm3) {
                fo3Var = ((qm3) ye3Var).mo2784O();
            } else {
                if (!(ye3Var instanceof fo3)) {
                    throw new GeneralSecurityException("Cannot get Public Key for key of type ".concat(String.valueOf(mf3Var.f7757a.getClass())));
                }
                ry0 ry0Var = ((fo3) ye3Var).f4083i;
                String str = (String) ry0Var.f11742b;
                do3 do3VarM8620d = xn3.f14524d.m8620d(str);
                if (!(do3VarM8620d instanceof co3)) {
                    throw new GeneralSecurityException(hl0.m3742g("manager for key type ", str, " is not a PrivateKeyManager"));
                }
                co3 co3Var = (co3) do3VarM8620d;
                ry0 ry0VarM7144j = ry0.m7144j(co3Var.f3101a, (hd3) ry0Var.f11743c, f40.m2918Z(co3Var.f3103c), f40.m2924c0(5), null);
                oo3 oo3Var = oo3.f9890b;
                ye3 ye3VarMo1790f = ((ip3) oo3Var.f9891a.get()).mo1790f(ry0VarM7144j);
                if (!(ye3VarMo1790f instanceof qm3)) {
                    xv2.m8669l("Key not private key");
                    return null;
                }
                ry0 ry0VarMo1791g = ((ip3) oo3Var.f9891a.get()).mo1791g(((qm3) ye3VarMo1790f).mo2784O());
                u83 u83VarM7944u = v83.m7944u();
                String str2 = (String) ry0VarMo1791g.f11742b;
                u83VarM7944u.m5854c();
                v83.m7946y((v83) u83VarM7944u.f8956b, str2);
                hd3 hd3Var = (hd3) ry0VarMo1791g.f11743c;
                u83VarM7944u.m5854c();
                v83.m7947z((v83) u83VarM7944u.f8956b, hd3Var);
                int iM2930f0 = f40.m2930f0((mg3) ry0VarMo1791g.f11744d);
                u83VarM7944u.m5854c();
                ((v83) u83VarM7944u.f8956b).zzf = iM2930f0 - 2;
                v83 v83Var = (v83) u83VarM7944u.m5853b();
                fo3Var = new fo3(ry0.m7144j(v83Var.m7950x(), v83Var.m7949w(), f40.m2918Z(v83Var.m7948A()), (pg3) ry0Var.f11745e, (Integer) ry0Var.f11746f), null);
            }
            int i = mf3Var.f7762f;
            int i2 = mf3Var.f7759c;
            mf3 mf3Var2 = new mf3(fo3Var, i, i2, mf3Var.f7760d, false);
            Integer numMo1802K = fo3Var.mo1802K();
            if (numMo1802K != null && numMo1802K.intValue() != i2) {
                xv2.m8669l("Wrong ID set for key with ID requirement");
                return null;
            }
            arrayList.add(mf3Var2);
        }
        sy2 sy2Var = new sy2(20, (Object) arrayList, this.f12164b, false);
        sy2Var.m7397y();
        return sy2Var;
    }

    /* JADX INFO: renamed from: H */
    public h93 m7380H() {
        List<mf3> list = (List) this.f12165c;
        e93 e93VarM3650w = h93.m3650w();
        for (mf3 mf3Var : list) {
            ye3 ye3Var = mf3Var.f7757a;
            int i = mf3Var.f7759c;
            int i2 = mf3Var.f7762f;
            rg3 rg3Var = (rg3) (rg3.class.equals(rg3.class) ? rg3.class.cast(do0.f3087m) : (!rg3.class.equals(vg3.class) || ((AtomicBoolean) hl3.f5060a.f1076a).get()) ? null : rg3.class.cast(new vg3(0)));
            if (rg3Var == null) {
                xv2.m8669l("Passed in configuration cannot be used to parse and serialize proto keysets.");
                return null;
            }
            ry0 ry0VarMo1791g = rg3Var.mo1791g(ye3Var);
            Integer numMo1802K = ye3Var.mo1802K();
            if (numMo1802K != null && numMo1802K.intValue() != i) {
                xv2.m8669l("Wrong ID set for key with ID requirement");
                return null;
            }
            f93 f93VarM3295w = g93.m3295w();
            u83 u83VarM7944u = v83.m7944u();
            String str = (String) ry0VarMo1791g.f11742b;
            u83VarM7944u.m5854c();
            v83.m7946y((v83) u83VarM7944u.f8956b, str);
            hd3 hd3Var = (hd3) ry0VarMo1791g.f11743c;
            u83VarM7944u.m5854c();
            v83.m7947z((v83) u83VarM7944u.f8956b, hd3Var);
            int iM2930f0 = f40.m2930f0((mg3) ry0VarMo1791g.f11744d);
            u83VarM7944u.m5854c();
            ((v83) u83VarM7944u.f8956b).zzf = iM2930f0 - 2;
            f93VarM3295w.m5854c();
            g93.m3296x((g93) f93VarM3295w.f8956b, (v83) u83VarM7944u.m5853b());
            f93VarM3295w.m5854c();
            g93.m3294C((g93) f93VarM3295w.f8956b, i2);
            f93VarM3295w.m5854c();
            ((g93) f93VarM3295w.f8956b).zzg = i;
            int iM2932h0 = f40.m2932h0((pg3) ry0VarMo1791g.f11745e);
            f93VarM3295w.m5854c();
            ((g93) f93VarM3295w.f8956b).zzh = iM2932h0 - 2;
            g93 g93Var = (g93) f93VarM3295w.m5853b();
            e93VarM3650w.m5854c();
            h93.m3648A((h93) e93VarM3650w.f8956b, g93Var);
            if (mf3Var.f7760d) {
                e93VarM3650w.m5854c();
                ((h93) e93VarM3650w.f8956b).zzd = i;
            }
        }
        return (h93) e93VarM3650w.m5853b();
    }

    /* JADX INFO: renamed from: I */
    public Object m7381I(af3 af3Var, Class cls) throws GeneralSecurityException {
        String str;
        List list = (List) this.f12165c;
        for (int i = 0; i < list.size(); i++) {
            gf3 gf3Var = ((mf3) list.get(i)).f7758b;
            gf3 gf3Var2 = gf3.f4473c;
            if (gf3Var == gf3Var2) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((mf3) list.get(i2)).f7761e || !m7374L(((mf3) list.get(i2)).f7762f)) {
                        ye3 ye3Var = ((mf3) list.get(i2)).f7757a;
                        if (ye3Var instanceof fo3) {
                            ry0 ry0Var = ((fo3) ye3Var).f4083i;
                            if (((mg3) ry0Var.f11744d) != mg3.f7773d) {
                                mg3 mg3Var = mg3.f7774e;
                            }
                            str = (String) ry0Var.f11742b;
                        } else {
                            str = "(unknown)";
                        }
                        throw new GeneralSecurityException("Key parsing of key with index " + i2 + " and type_url " + str + " failed, unable to get primitive");
                    }
                }
                int i3 = ch3.f1705a;
                boolean z = false;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    mf3 mf3VarM7376B = m7376B(i4);
                    if (mf3VarM7376B.f7758b == gf3Var2 && mf3VarM7376B.f7760d) {
                        if (z) {
                            xv2.m8669l("keyset contains multiple primary keys");
                            return null;
                        }
                        z = true;
                    }
                }
                return af3Var.mo182h(this, cls);
            }
        }
        xv2.m8669l("keyset must contain at least one ENABLED key");
        return null;
    }

    /* JADX INFO: renamed from: J */
    public Task m7382J(hm0 hm0Var, va3 va3Var, AbstractC0527kc abstractC0527kc, String str, b02 b02Var) {
        do0.m2306i(hm0Var);
        do0.m2306i(abstractC0527kc);
        List list = va3Var.f13244f;
        if (list != null && list.contains(abstractC0527kc.mo1267c())) {
            return Tasks.forException(wb3.m8225a(new Status(17015, null, null, null)));
        }
        if (abstractC0527kc instanceof de0) {
            de0 de0Var = (de0) abstractC0527kc;
            if (TextUtils.isEmpty(de0Var.f2960c)) {
                nb3 nb3Var = new nb3(de0Var, str);
                nb3Var.f3415c = hm0Var;
                nb3Var.f3416d = va3Var;
                nb3Var.f3417e = b02Var;
                nb3Var.f3418f = b02Var;
                return m7394v(nb3Var);
            }
            jb3 jb3Var = new jb3(de0Var);
            jb3Var.f3415c = hm0Var;
            jb3Var.f3416d = va3Var;
            jb3Var.f3417e = b02Var;
            jb3Var.f3418f = b02Var;
            return m7394v(jb3Var);
        }
        if (!(abstractC0527kc instanceof gx1)) {
            kb3 kb3Var = new kb3(abstractC0527kc);
            kb3Var.f3415c = hm0Var;
            kb3Var.f3416d = va3Var;
            kb3Var.f3417e = b02Var;
            kb3Var.f3418f = b02Var;
            return m7394v(kb3Var);
        }
        gc3.f4442a.clear();
        jb3 jb3Var2 = new jb3((gx1) abstractC0527kc);
        jb3Var2.f3415c = hm0Var;
        jb3Var2.f3416d = va3Var;
        jb3Var2.f3417e = b02Var;
        jb3Var2.f3418f = b02Var;
        return m7394v(jb3Var2);
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: a */
    public void mo6938a(Status status, gx1 gx1Var) {
        try {
            ((rb3) this.f12164b).mo6938a(status, gx1Var);
        } catch (RemoteException e) {
            ((e31) this.f12165c).m2577a("RemoteException when sending failure result.", e, new Object[0]);
        }
    }

    @Override // p000.eq3
    /* JADX INFO: renamed from: b */
    public byte[] mo1149b(byte[] bArr, int i) {
        return bArr.length <= 64 ? ((fq3) this.f12164b).mo1149b(bArr, i) : ((bp3) this.f12165c).mo1149b(bArr, i);
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: c */
    public void mo6939c(sy2 sy2Var) {
        try {
            ((rb3) this.f12164b).mo6939c(sy2Var);
        } catch (RemoteException e) {
            ((e31) this.f12165c).m2577a("RemoteException when sending failure result for mfa", e, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m7383d(q52 q52Var, C0361ft c0361ft) {
        ah2 ah2Var = (ah2) this.f12164b;
        mz2 mz2VarM5509a = (mz2) ah2Var.get(q52Var);
        if (mz2VarM5509a == null) {
            mz2VarM5509a = mz2.m5509a();
            ah2Var.put(q52Var, mz2VarM5509a);
        }
        mz2VarM5509a.f8113c = c0361ft;
        mz2VarM5509a.f8111a |= 8;
    }

    /* JADX INFO: renamed from: e */
    public rr1 m7384e(C1067yo c1067yo, C0316el c0316el) {
        o51 o51Var = (o51) this.f12165c;
        iw1 iw1Var = (iw1) this.f12164b;
        o51Var.getClass();
        iw1 iw1VarM4221d = iw1Var.m4221d(c1067yo);
        rr1 rr1VarM3164v = ((C0363fv) o51Var.f8859b).m3164v(iw1VarM4221d);
        if (rr1VarM3164v != null) {
            return rr1VarM3164v;
        }
        if (c0316el.m2751a(c1067yo)) {
            return ((C0363fv) o51Var.f8859b).m3163t(iw1VarM4221d).m3162q(c0316el.f3541a.f5391a.mo1768e(c1067yo));
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public rr1 m7385f(rr1 rr1Var) {
        o51 o51Var = (o51) this.f12165c;
        iw1 iw1Var = (iw1) this.f12164b;
        o51Var.getClass();
        rr1 rr1VarMo1766b = jf0.f6169e;
        rr1<zp1> rr1VarM3164v = ((C0363fv) o51Var.f8859b).m3164v(iw1Var);
        if (rr1VarM3164v != null) {
            if (!rr1VarM3164v.mo1773j()) {
                for (zp1 zp1Var : rr1VarM3164v) {
                    rr1VarMo1766b = rr1VarMo1766b.mo1766b(zp1Var.f15691a, zp1Var.f15692b);
                }
            }
            return rr1VarMo1766b;
        }
        C0363fv c0363fvM3163t = ((C0363fv) o51Var.f8859b).m3163t(iw1Var);
        Iterator it = rr1Var.iterator();
        while (it.hasNext()) {
            zp1 zp1Var2 = (zp1) it.next();
            rr1VarMo1766b = rr1VarMo1766b.mo1766b(zp1Var2.f15691a, c0363fvM3163t.m3163t(new iw1(zp1Var2.f15691a)).m3162q(zp1Var2.f15692b));
        }
        ArrayList arrayList = new ArrayList();
        f41 f41Var = c0363fvM3163t.f4220a;
        Object obj = f41Var.f3778a;
        if (obj != null) {
            for (zp1 zp1Var3 : (rr1) obj) {
                arrayList.add(new zp1(zp1Var3.f15691a, zp1Var3.f15692b));
            }
        } else {
            for (Map.Entry entry : f41Var.f3779b) {
                f41 f41Var2 = (f41) entry.getValue();
                if (f41Var2.f3778a != null) {
                    arrayList.add(new zp1((C1067yo) entry.getKey(), (rr1) f41Var2.f3778a));
                }
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            zp1 zp1Var4 = (zp1) obj2;
            rr1VarMo1766b = rr1VarMo1766b.mo1766b(zp1Var4.f15691a, zp1Var4.f15692b);
        }
        return rr1VarMo1766b;
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: g */
    public void mo6940g(sy2 sy2Var) {
        try {
            ((rb3) this.f12164b).mo6940g(sy2Var);
        } catch (RemoteException e) {
            ((e31) this.f12165c).m2577a("RemoteException when sending failure result with credential", e, new Object[0]);
        }
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: h */
    public void mo6941h(pc3 pc3Var, nc3 nc3Var) {
        try {
            ((rb3) this.f12164b).mo6941h(pc3Var, nc3Var);
        } catch (RemoteException e) {
            ((e31) this.f12165c).m2577a("RemoteException when sending get token and account info user response", e, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: i */
    public rr1 m7386i(iw1 iw1Var, rr1 rr1Var, rr1 rr1Var2) {
        o51 o51Var = (o51) this.f12165c;
        iw1 iw1Var2 = (iw1) this.f12164b;
        o51Var.getClass();
        mb1.m5310r("Either existingEventSnap or existingServerSnap must exist", (rr1Var == null && rr1Var2 == null) ? false : true);
        iw1 iw1VarM4222q = iw1Var2.m4222q(iw1Var);
        if (((C0363fv) o51Var.f8859b).m3164v(iw1VarM4222q) != null) {
            return null;
        }
        C0363fv c0363fvM3163t = ((C0363fv) o51Var.f8859b).m3163t(iw1VarM4222q);
        return c0363fvM3163t.f4220a.isEmpty() ? rr1Var2.mo1771h(iw1Var) : c0363fvM3163t.m3162q(rr1Var2.mo1771h(iw1Var));
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: j */
    public void mo6942j(pc3 pc3Var) {
        try {
            ((rb3) this.f12164b).mo6942j(pc3Var);
        } catch (RemoteException e) {
            ((e31) this.f12165c).m2577a("RemoteException when sending token result.", e, new Object[0]);
        }
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: k */
    public void mo6943k(oc3 oc3Var) {
        try {
            ((rb3) this.f12164b).mo6943k(oc3Var);
        } catch (RemoteException e) {
            ((e31) this.f12165c).m2577a("RemoteException when sending get recaptcha config response.", e, new Object[0]);
        }
    }

    @Override // p000.wy1
    /* JADX INFO: renamed from: l */
    public boolean mo2725l(Object obj) {
        zv2 zv2Var = (zv2) obj;
        iw1 iw1Var = (iw1) this.f12164b;
        zv2Var.getClass();
        iw1 iw1Var2 = zv2Var.f15752b;
        if (((List) this.f12165c).contains(Long.valueOf(zv2Var.f15751a))) {
            return false;
        }
        return iw1Var2.m4224t(iw1Var) || iw1Var.m4224t(iw1Var2);
    }

    /* JADX INFO: renamed from: m */
    public void m7387m(k13 k13Var) {
        ((p13) this.f12165c).f10082i.execute(new io1(13, this, k13Var));
    }

    /* JADX INFO: renamed from: n */
    public C0361ft m7388n(q52 q52Var, int i) {
        mz2 mz2Var;
        C0361ft c0361ft;
        ah2 ah2Var = (ah2) this.f12164b;
        int iM211e = ah2Var.m211e(q52Var);
        if (iM211e >= 0 && (mz2Var = (mz2) ah2Var.m217k(iM211e)) != null) {
            int i2 = mz2Var.f8111a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                mz2Var.f8111a = i3;
                if (i == 4) {
                    c0361ft = mz2Var.f8112b;
                } else if (i == 8) {
                    c0361ft = mz2Var.f8113c;
                } else {
                    pt1.m6581o("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ah2Var.mo215i(iM211e);
                    mz2Var.f8111a = 0;
                    mz2Var.f8112b = null;
                    mz2Var.f8113c = null;
                    mz2.f8110d.mo5507c(mz2Var);
                }
                return c0361ft;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public void m7389o(q52 q52Var) {
        mz2 mz2Var = (mz2) ((ah2) this.f12164b).get(q52Var);
        if (mz2Var == null) {
            return;
        }
        mz2Var.f8111a &= -2;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f12163a) {
            case 7:
                y43 y43Var = (y43) this.f12164b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f12165c;
                synchronized (y43Var.f14721f) {
                    y43Var.f14720e.remove(taskCompletionSource);
                    break;
                }
                return;
            case 10:
                ((p53) this.f12165c).f10163b.remove((TaskCompletionSource) this.f12164b);
                return;
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                wg3 wg3Var = GenericIdpActivity.f2413H;
                Intent intent = new Intent("android.intent.action.VIEW");
                GenericIdpActivity genericIdpActivity = (GenericIdpActivity) this.f12164b;
                ResolveInfo resolveInfoResolveActivity = genericIdpActivity.getPackageManager().resolveActivity(intent, 0);
                String str = (String) this.f12165c;
                if (resolveInfoResolveActivity == null) {
                    Log.e("GenericIdpActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
                    genericIdpActivity.m1728p();
                    return;
                }
                List<ResolveInfo> listQueryIntentServices = genericIdpActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                    Intent intent2 = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                    intent2.putExtra("com.android.browser.application_id", str);
                    intent2.addFlags(1073741824);
                    intent2.addFlags(268435456);
                    genericIdpActivity.startActivity(intent2);
                    return;
                }
                Intent intent3 = new Intent("android.intent.action.VIEW");
                if (!intent3.hasExtra("android.support.customtabs.extra.SESSION")) {
                    Bundle bundle = new Bundle();
                    bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                    intent3.putExtras(bundle);
                }
                intent3.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                intent3.putExtras(new Bundle());
                intent3.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                intent3.setData((Uri) task.getResult());
                genericIdpActivity.startActivity(intent3, null);
                return;
            default:
                RecaptchaActivity recaptchaActivity = (RecaptchaActivity) this.f12164b;
                String str2 = (String) this.f12165c;
                wg3 wg3Var2 = RecaptchaActivity.f2416H;
                if (recaptchaActivity.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW"), 0) == null) {
                    Log.e("RecaptchaActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
                    recaptchaActivity.m1730p();
                    return;
                }
                List<ResolveInfo> listQueryIntentServices2 = recaptchaActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                if (listQueryIntentServices2 == null || listQueryIntentServices2.isEmpty()) {
                    Intent intent4 = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                    intent4.putExtra("com.android.browser.application_id", str2);
                    intent4.addFlags(1073741824);
                    intent4.addFlags(268435456);
                    recaptchaActivity.startActivity(intent4);
                    return;
                }
                Intent intent5 = new Intent("android.intent.action.VIEW");
                if (!intent5.hasExtra("android.support.customtabs.extra.SESSION")) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBinder("android.support.customtabs.extra.SESSION", null);
                    intent5.putExtras(bundle2);
                }
                intent5.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                intent5.putExtras(new Bundle());
                intent5.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                intent5.addFlags(1073741824);
                intent5.addFlags(268435456);
                intent5.setData((Uri) task.getResult());
                recaptchaActivity.startActivity(intent5, null);
                return;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m7390p(q52 q52Var) {
        ig1 ig1Var = (ig1) this.f12165c;
        for (int iM4092e = ig1Var.m4092e() - 1; iM4092e >= 0; iM4092e--) {
            if (q52Var == ig1Var.m4093f(iM4092e)) {
                Object[] objArr = ig1Var.f5523c;
                Object obj = objArr[iM4092e];
                Object obj2 = mb1.f7699d;
                if (obj == obj2) {
                    break;
                }
                objArr[iM4092e] = obj2;
                ig1Var.f5521a = true;
                break;
            }
        }
        mz2 mz2Var = (mz2) ((ah2) this.f12164b).remove(q52Var);
        if (mz2Var != null) {
            mz2Var.f8111a = 0;
            mz2Var.f8112b = null;
            mz2Var.f8113c = null;
            mz2.f8110d.mo5507c(mz2Var);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m7391q(String str) {
        j13 j13Var = (j13) this.f12164b;
        synchronized (j13Var) {
            j13Var.m4337e((byte) 1, str.getBytes(j13.f5936m));
        }
    }

    @Override // p000.eu1
    /* JADX INFO: renamed from: r */
    public y23 mo2816r(View view, y23 y23Var) {
        k03 k03Var = (k03) this.f12164b;
        jv1 jv1Var = (jv1) this.f12165c;
        jv1 jv1Var2 = new jv1();
        jv1Var2.f6417a = jv1Var.f6417a;
        jv1Var2.f6418b = jv1Var.f6418b;
        jv1Var2.f6419c = jv1Var.f6419c;
        jv1Var2.f6420d = jv1Var.f6420d;
        return k03Var.mo163b(view, y23Var, jv1Var2);
    }

    /* JADX INFO: renamed from: s */
    public rr1 m7392s(iw1 iw1Var) {
        o51 o51Var = (o51) this.f12165c;
        return ((C0363fv) o51Var.f8859b).m3164v(((iw1) this.f12164b).m4222q(iw1Var));
    }

    /* JADX INFO: renamed from: t */
    public int m7393t(Context context, InterfaceC0558l6 interfaceC0558l6) {
        int i;
        int iM8698c;
        do0.m2306i(context);
        do0.m2306i(interfaceC0558l6);
        int iMo1503b = interfaceC0558l6.mo1503b();
        SparseIntArray sparseIntArray = (SparseIntArray) this.f12164b;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(iMo1503b, -1);
        }
        if (i != -1) {
            return i;
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) this.f12164b;
        synchronized (sparseIntArray2) {
            iM8698c = 0;
            int i2 = 0;
            while (true) {
                try {
                    if (i2 >= sparseIntArray2.size()) {
                        iM8698c = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray2.keyAt(i2);
                    if (iKeyAt > iMo1503b && sparseIntArray2.get(iKeyAt) == 0) {
                        break;
                    }
                    i2++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iM8698c == -1) {
                iM8698c = ((wy0) this.f12165c).m8698c(context, iMo1503b);
            }
            sparseIntArray2.put(iMo1503b, iM8698c);
        }
        return iM8698c;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            do0.m2306i(exception);
            String message = exception.getMessage();
            do0.m2306i(message);
            return Tasks.forException(new qf3(message));
        }
        oc3 oc3Var = (oc3) task.getResult();
        String str = oc3Var.f8939a;
        if (str == null || str.isEmpty()) {
            return Tasks.forException(new qf3("No Recaptcha Enterprise siteKey configured for tenant/project ".concat(String.valueOf((String) this.f12164b))));
        }
        List listM9068w = new z42(new wz1(new vi3('/'), 19)).m9068w(str);
        String str2 = listM9068w.size() != 4 ? null : (String) listM9068w.get(3);
        if (TextUtils.isEmpty(str2)) {
            return Tasks.forException(new Exception("Invalid siteKey format ".concat(str)));
        }
        if (Log.isLoggable("RecaptchaHandler", 4)) {
            "Successfully obtained site key for tenant ".concat(String.valueOf((String) this.f12164b));
        }
        ry0 ry0Var = (ry0) this.f12165c;
        hm0 hm0Var = (hm0) ry0Var.f11743c;
        hm0Var.m3763b();
        Task<RecaptchaTasksClient> taskFetchTaskClient = Recaptcha.fetchTaskClient((Application) hm0Var.f5066a, str2);
        String str3 = (String) this.f12164b;
        synchronized (ry0Var.f11742b) {
            ry0Var.f11745e = oc3Var;
            ((HashMap) ry0Var.f11744d).put(str3, taskFetchTaskClient);
        }
        return taskFetchTaskClient;
    }

    public String toString() {
        switch (this.f12163a) {
            case 4:
                return "Bounds{lower=" + ((a61) this.f12164b) + " upper=" + ((a61) this.f12165c) + "}";
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                try {
                    return ch3.m1394a(m7380H()).toString();
                } catch (GeneralSecurityException e) {
                    throw new IllegalArgumentException("Cannot get keyset info: key cannot be serialized", e);
                }
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: v */
    public Task m7394v(ec3 ec3Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((Executor) this.f12165c).execute(new RunnableC0624mz(this, ec3Var, taskCompletionSource, 11));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: w */
    public void m7395w(Object obj, Status status) {
        tm0 jm0Var;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f12165c;
        do0.m2307j(taskCompletionSource, "completion source cannot be null");
        if (status == null) {
            taskCompletionSource.trySetResult(obj);
            return;
        }
        ec3 ec3Var = (ec3) this.f12164b;
        if (ec3Var.f3423k == null) {
            if (ec3Var.f3422j == null) {
                taskCompletionSource.trySetException(wb3.m8225a(status));
                return;
            }
            SparseArray sparseArray = wb3.f13815a;
            int i = status.f1894a;
            if (i == 17012 || i == 17007 || i == 17025) {
                Pair pair = (Pair) wb3.f13815a.get(i);
                jm0Var = new jm0(wb3.m8226b(i), wb3.m8227c(pair != null ? (String) pair.second : "An internal error has occurred.", status));
            } else {
                jm0Var = wb3.m8225a(status);
            }
            taskCompletionSource.trySetException(jm0Var);
            return;
        }
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(ec3Var.f3415c);
        sy2 sy2Var = ec3Var.f3423k;
        if (!"reauthenticateWithCredential".equals(ec3Var.mo2644a())) {
            "reauthenticateWithCredentialWithData".equals(ec3Var.mo2644a());
        }
        SparseArray sparseArray2 = wb3.f13815a;
        sy2Var.getClass();
        List list = (List) sy2Var.f12165c;
        Pair pair2 = (Pair) wb3.f13815a.get(17078);
        String str = (String) pair2.first;
        String str2 = (String) pair2.second;
        ArrayList arrayListM3816t = ho3.m3816t(list);
        ArrayList arrayList = new ArrayList();
        int size = arrayListM3816t.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayListM3816t.get(i3);
            i3++;
            cp1 cp1Var = (cp1) obj2;
            if (cp1Var instanceof hx1) {
                arrayList.add((hx1) cp1Var);
            }
        }
        ArrayList arrayListM3816t2 = ho3.m3816t(list);
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayListM3816t2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayListM3816t2.get(i4);
            i4++;
            cp1 cp1Var2 = (cp1) obj3;
            if (cp1Var2 instanceof bs2) {
                arrayList2.add((bs2) cp1Var2);
            }
        }
        ArrayList arrayListM3816t3 = ho3.m3816t(list);
        do0.m2304g((String) sy2Var.f12164b);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayListM3816t3.size();
        while (i2 < size3) {
            Object obj4 = arrayListM3816t3.get(i2);
            i2++;
            cp1 cp1Var3 = (cp1) obj4;
            if (cp1Var3 instanceof hx1) {
                arrayList3.add((hx1) cp1Var3);
            } else {
                if (!(cp1Var3 instanceof bs2)) {
                    pt1.m6581o("MultiFactorInfo must be either PhoneMultiFactorInfo or TotpMultiFactorInfo. The factorId of this MultiFactorInfo: ".concat(cp1Var3.mo1194c()));
                    return;
                }
                arrayList4.add((bs2) cp1Var3);
            }
        }
        hm0 hm0Var = firebaseAuth.f2392a;
        hm0Var.m3763b();
        do0.m2304g(hm0Var.f5067b);
        taskCompletionSource.trySetException(new jm0(str, str2));
    }

    /* JADX INFO: renamed from: x */
    public void m7396x(xo3 xo3Var) throws GeneralSecurityException {
        if (xo3Var == null) {
            C0933v1.m7865l("primitive constructor must be non-null");
            return;
        }
        zo3 zo3Var = new zo3(xo3Var.f14530a, xo3Var.f14531b);
        HashMap map = (HashMap) this.f12164b;
        if (!map.containsKey(zo3Var)) {
            map.put(zo3Var, xo3Var);
            return;
        }
        xo3 xo3Var2 = (xo3) map.get(zo3Var);
        if (!xo3Var2.equals(xo3Var) || xo3Var != xo3Var2) {
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(zo3Var.toString()));
        }
    }

    /* JADX INFO: renamed from: y */
    public void m7397y() {
        if (((Map) this.f12164b).get(ho3.class) == null) {
            return;
        }
        qm0.m6792b();
    }

    /* JADX INFO: renamed from: z */
    public byte[] m7398z() throws GeneralSecurityException {
        switch (this.f12163a) {
            case 25:
                int iOrdinal = ((ma3) this.f12164b).ordinal();
                if (iOrdinal == 0) {
                    return dn3.f3068c;
                }
                if (iOrdinal == 1) {
                    return dn3.f3069d;
                }
                if (iOrdinal == 2) {
                    return dn3.f3070e;
                }
                xv2.m8669l("Could not determine HPKE KEM ID");
                return null;
            default:
                if (Arrays.equals(((ii3) this.f12164b).m4108a(), dn3.f3071f)) {
                    return dn3.f3067b;
                }
                xv2.m8669l("Could not determine HPKE KEM ID");
                return null;
        }
    }

    @Override // p000.rb3
    public void zzh(Status status) {
        try {
            ((rb3) this.f12164b).zzh(status);
        } catch (RemoteException e) {
            ((e31) this.f12165c).m2577a("RemoteException when sending failure result.", e, new Object[0]);
        }
    }

    public /* synthetic */ sy2(int i, Object obj, Object obj2, boolean z) {
        this.f12163a = i;
        this.f12164b = obj2;
        this.f12165c = obj;
    }

    public /* synthetic */ sy2(int i, boolean z) {
        this.f12163a = i;
    }

    public sy2(Status status, wh3 wh3Var, String str, String str2) {
        this.f12163a = 13;
        this.f12164b = status;
        this.f12165c = wh3Var;
    }

    public sy2(String str, List list, wh3 wh3Var) {
        this.f12163a = 14;
        this.f12164b = str;
        this.f12165c = list;
    }

    public sy2(ry0 ry0Var, String str) {
        this.f12163a = 21;
        this.f12164b = str;
        Objects.requireNonNull(ry0Var);
        this.f12165c = ry0Var;
    }

    public sy2(Context context, String str, String str2) {
        this.f12163a = 28;
        if (str != null) {
            this.f12165c = str;
            Context applicationContext = context.getApplicationContext();
            if (str2 == null) {
                this.f12164b = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
                return;
            } else {
                this.f12164b = applicationContext.getSharedPreferences(str2, 0).edit();
                return;
            }
        }
        pt1.m6581o("keysetName cannot be null");
        throw null;
    }

    public /* synthetic */ sy2(int i, Object obj, Object obj2) {
        this.f12163a = i;
        this.f12164b = obj;
        this.f12165c = obj2;
    }

    public sy2(p53 p53Var, TaskCompletionSource taskCompletionSource) {
        this.f12163a = 10;
        this.f12164b = taskCompletionSource;
        Objects.requireNonNull(p53Var);
        this.f12165c = p53Var;
    }

    public sy2(rb3 rb3Var, e31 e31Var) {
        this.f12163a = 16;
        do0.m2306i(rb3Var);
        this.f12164b = rb3Var;
        do0.m2306i(e31Var);
        this.f12165c = e31Var;
    }

    public sy2(ii3 ii3Var) {
        Object sk3Var;
        this.f12163a = 27;
        this.f12164b = ii3Var;
        try {
            sk3Var = C0777qv.m6860J();
        } catch (GeneralSecurityException unused) {
            sk3Var = new sk3(13);
        }
        this.f12165c = sk3Var;
    }

    public /* synthetic */ sy2(ap3 ap3Var) {
        this.f12163a = 29;
        this.f12164b = new HashMap(ap3Var.f924a);
        this.f12165c = new HashMap(ap3Var.f925b);
    }

    public sy2(int i) {
        this.f12163a = i;
        switch (i) {
            case 9:
                wy0 wy0Var = wy0.f14149e;
                this.f12164b = new SparseIntArray();
                this.f12165c = wy0Var;
                break;
            case 29:
                this.f12164b = new HashMap();
                this.f12165c = new HashMap();
                break;
            default:
                this.f12164b = new ah2(0);
                this.f12165c = new ig1();
                break;
        }
    }

    public sy2(p13 p13Var, j13 j13Var) {
        this.f12163a = 3;
        this.f12165c = p13Var;
        this.f12164b = j13Var;
        j13Var.f5941c = this;
    }

    public sy2(WindowInsetsAnimation.Bounds bounds) {
        this.f12163a = 4;
        this.f12164b = a61.m97d(bounds.getLowerBound());
        this.f12165c = a61.m97d(bounds.getUpperBound());
    }

    public sy2(boolean z, List list, iw1 iw1Var) {
        this.f12163a = 5;
        this.f12165c = list;
        this.f12164b = iw1Var;
    }
}
