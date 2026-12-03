package p000;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import android.widget.Toast;
import com.aadil.virtual.ui.fragments.mods.AppData;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.components.ComponentRegistrar;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class po2 implements InterfaceC0959vr, InterfaceC0813ru, va1, w82, fo1, InterfaceC0047av, jx2, b82, zi0, el0, ku0, p82, ng2, bn1 {

    /* JADX INFO: renamed from: b */
    public static final po2 f10419b = new po2(1);

    /* JADX INFO: renamed from: c */
    public static final po2 f10420c = new po2(2);

    /* JADX INFO: renamed from: d */
    public static final po2 f10421d = new po2(3);

    /* JADX INFO: renamed from: e */
    public static final po2 f10422e = new po2(4);

    /* JADX INFO: renamed from: f */
    public static final po2 f10423f = new po2(5);

    /* JADX INFO: renamed from: m */
    public static final po2 f10424m = new po2(6);

    /* JADX INFO: renamed from: n */
    public static final po2 f10425n = new po2(7);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10426a;

    public po2(n42 n42Var) {
        this.f10426a = 19;
    }

    /* JADX INFO: renamed from: A */
    public static final void m6530A(C0344fc c0344fc) {
        ug1 ug1Var = C0344fc.f3871h;
        if (C0344fc.f3872i == null) {
            C0344fc.f3872i = new C0344fc();
            C0101cc c0101cc = new C0101cc("Okio Watchdog");
            c0101cc.setDaemon(true);
            c0101cc.start();
        }
        long jNanoTime = System.nanoTime();
        long j = c0344fc.f15090c;
        boolean z = c0344fc.f15088a;
        if (j != 0 && z) {
            c0344fc.f3879g = Math.min(j, c0344fc.mo650c() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            c0344fc.f3879g = jNanoTime + j;
        } else {
            if (!z) {
                throw new AssertionError();
            }
            c0344fc.f3879g = c0344fc.mo650c();
        }
        ug1 ug1Var2 = C0344fc.f3871h;
        int i = ug1Var2.f12785b + 1;
        ug1Var2.f12785b = i;
        C0344fc[] c0344fcArr = (C0344fc[]) ug1Var2.f12786c;
        if (i == c0344fcArr.length) {
            C0344fc[] c0344fcArr2 = new C0344fc[i * 2];
            AbstractC0380gb.m3311U(0, 0, 14, c0344fcArr, c0344fcArr2);
            ug1Var2.f12786c = c0344fcArr2;
        }
        ug1Var2.m7696h(i, c0344fc);
        if (c0344fc.f3878f == 1) {
            C0344fc.f3874k.signal();
        }
    }

    /* JADX INFO: renamed from: B */
    public static C0344fc m6531B() throws InterruptedException {
        ug1 ug1Var = C0344fc.f3871h;
        C0344fc c0344fc = ((C0344fc[]) ug1Var.f12786c)[1];
        if (c0344fc == null) {
            long jNanoTime = System.nanoTime();
            C0344fc.f3874k.await(C0344fc.f3875l, TimeUnit.MILLISECONDS);
            if (((C0344fc[]) ug1Var.f12786c)[1] != null || System.nanoTime() - jNanoTime < C0344fc.f3876m) {
                return null;
            }
            return C0344fc.f3872i;
        }
        long jNanoTime2 = c0344fc.f3879g - System.nanoTime();
        if (jNanoTime2 > 0) {
            C0344fc.f3874k.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        ug1Var.m7703p(c0344fc);
        c0344fc.f3877e = 2;
        return c0344fc;
    }

    /* JADX INFO: renamed from: C */
    public static C0110cl m6532C(String str) {
        if (str.length() % 2 != 0) {
            C0933v1.m7864k("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (e20.m2533a(str.charAt(i2 + 1)) + (e20.m2533a(str.charAt(i2)) << 4));
        }
        return new C0110cl(bArr);
    }

    /* JADX INFO: renamed from: D */
    public static C0110cl m6533D(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(AbstractC0077bo.f1357a);
        bytes.getClass();
        C0110cl c0110cl = new C0110cl(bytes);
        c0110cl.f1733c = str;
        return c0110cl;
    }

    /* JADX INFO: renamed from: F */
    public static void m6534F(po2 po2Var, ks0 ks0Var, AppData appData, boolean z, int i) {
        String str = (i & 8) != 0 ? "is ready" : "reinstalled";
        boolean z2 = (i & 16) == 0;
        appData.getClass();
        String packageName = appData.getPackageName();
        packageName.getClass();
        if (ye3.m8846o(ks0Var, packageName) == null) {
            ae0.m158j(ks0Var, "error_outline", "App not found in device", appData.getName() + " isn't installed on this device. Install the original app first, then come back and install it here.", li2.m5069j("Game: ", appData.getName(), "\nPackage: ", appData.getPackageName(), "\n\nThe virtual copy is made from the app on your device, so the original must be installed first."), new C0829s9("Install original", new iv0(ks0Var, appData, 3)), null, "Close", null, null, null, 16192);
            return;
        }
        String str2 = z2 ? "Update anyway" : "Install anyway";
        jv0 jv0Var = new jv0(ks0Var, appData, str2, z, z2, str);
        if (mb1.m5298b(ye3.m8823A(ks0Var, appData.getPackageName(), appData.getSignature()), Boolean.FALSE)) {
            m6535G(ks0Var, appData, str2, new C0331f(jv0Var, 6));
        } else {
            jv0Var.invoke();
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m6535G(ks0 ks0Var, AppData appData, String str, tt0 tt0Var) {
        ae0.m158j(ks0Var, "report_problem", "This app isn't original", hl0.m3742g("The ", appData.getName(), " on your device isn't the original version, so some parts of the game might be broken."), "What may not work:\n• Google sign-in\n• In-app purchases and online features\n• Cloud saves and game progress sync\n\nFor the best experience, install the original app.", new C0829s9("Install original", new iv0(ks0Var, appData, 1)), new C0829s9(str, tt0Var), "Close", null, null, null, 16128);
    }

    /* JADX INFO: renamed from: H */
    public static C0110cl m6536H(byte... bArr) {
        bArr.getClass();
        return new C0110cl(Arrays.copyOf(bArr, bArr.length));
    }

    /* JADX INFO: renamed from: I */
    public static C0110cl m6537I(byte[] bArr) {
        C0110cl c0110cl = C0110cl.f1730d;
        int length = bArr.length;
        do0.m2308k(bArr.length, 0L, length);
        return new C0110cl(AbstractC0380gb.m3312V(bArr, 0, length));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX INFO: renamed from: L */
    public static void m6538L(ks0 ks0Var, AppData appData, Long l, String str, String str2, tt0 tt0Var) {
        String str3;
        if (appData.getVersionCode() != 0 && l != null) {
            if (l.longValue() != appData.getVersionCode()) {
                String strM3742g = hl0.m3742g("The version of ", appData.getName(), " doesn't match the target version, so some features might not work properly or can cause the game to crash.");
                if (str2 == null) {
                    str3 = "-";
                } else {
                    str3 = al2.m260O(str2) ? null : str2;
                    if (str3 == null) {
                        str3 = "-";
                    }
                }
                String version = appData.getVersion();
                String str4 = al2.m260O(version) ? "-" : version;
                ae0.m158j(ks0Var, "report_problem", "Version doesn't match", strM3742g, "Installed version: " + str3 + " (" + l + ")\nTarget version: " + ((Object) str4) + " (" + appData.getVersionCode() + ")", new C0829s9(str, tt0Var), null, "Close", null, null, null, 16192);
                return;
            }
        }
        tt0Var.invoke();
    }

    /* JADX INFO: renamed from: E */
    public Signature[] mo6539E(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    /* JADX INFO: renamed from: J */
    public void m6540J(ks0 ks0Var, AppData appData) {
        appData.getClass();
        int i = 0;
        if (FirebaseAuth.getInstance().m1721e() == null) {
            Toast.makeText(ks0Var, "Sign in required", 0).show();
            return;
        }
        int i2 = 5;
        if (!appData.isFree()) {
            x03.INSTANCE.getClass();
            if (x03.m8442j(ks0Var) != w03.ACTIVE) {
                ae0.m158j(ks0Var, "workspace_premium", "VIP only", appData.getName() + " can only be accessed by VIP users. Please upgrade to VIP to install and play it.", "With VIP you get:\n• Access to all VIP games\n• Updates as soon as they are released\n• Priority support", new C0829s9("Upgrade", new C0288du(ks0Var, i2)), null, "Close", null, null, null, 16192);
                return;
            }
        }
        h61.INSTANCE.getClass();
        int i3 = mv0.f8057a[h61.m3639m(appData).ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                iv0 iv0Var = new iv0(ks0Var, appData, i);
                if (h61.m3632f(appData.getPackageName())) {
                    m6535G(ks0Var, appData, "Launch anyway", new C0331f(iv0Var, i2));
                    return;
                } else {
                    iv0Var.invoke();
                    return;
                }
            }
            if (i3 == 3) {
                m6534F(this, ks0Var, appData, false, 8);
            } else if (i3 == 4) {
                m6534F(this, ks0Var, appData, false, 24);
            } else {
                p41.m6402a();
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public List m6541K(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (C0083bu c0083bu : componentRegistrar.getComponents()) {
            String str = c0083bu.f1447a;
            if (str != null) {
                c0083bu = new C0083bu(str, c0083bu.f1448b, c0083bu.f1449c, c0083bu.f1450d, c0083bu.f1451e, new C0058b5(2, str, c0083bu), c0083bu.f1453g);
            }
            arrayList.add(c0083bu);
        }
        return arrayList;
    }

    @Override // p000.el0
    /* JADX INFO: renamed from: a */
    public Class mo2753a() {
        return InputStream.class;
    }

    @Override // p000.el0, p000.ng2
    /* JADX INFO: renamed from: b */
    public void mo2754b(Object obj) throws IOException {
        switch (this.f10426a) {
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                ((InputStream) obj).close();
                break;
            default:
                ((ExecutorService) ((Executor) obj)).shutdown();
                break;
        }
    }

    @Override // p000.bn1
    /* JADX INFO: renamed from: d */
    public String mo1116d(Object obj) {
        long jMax = Math.max(1L, ((Long) obj).longValue());
        if (jMax < 100000000) {
            return jMax + "n";
        }
        if (jMax < 100000000000L) {
            return hl0.m3744i(new StringBuilder(), jMax / 1000, "u");
        }
        if (jMax < 100000000000000L) {
            return hl0.m3744i(new StringBuilder(), jMax / 1000000, "m");
        }
        if (jMax < 100000000000000000L) {
            return hl0.m3744i(new StringBuilder(), jMax / 1000000000, "S");
        }
        return jMax < 6000000000000000000L ? hl0.m3744i(new StringBuilder(), jMax / 60000000000L, "M") : hl0.m3744i(new StringBuilder(), jMax / 3600000000000L, "H");
    }

    @Override // p000.zi0
    /* JADX INFO: renamed from: e */
    public Object mo2722e() {
        switch (this.f10426a) {
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                return new ArrayList();
            case 25:
                return Executors.newCachedThreadPool(x01.m8425d("grpc-default-executor-%d"));
            default:
                return new lf1();
        }
    }

    @Override // p000.qf0
    /* JADX INFO: renamed from: g */
    public boolean mo1331g(Object obj, File file, xu1 xu1Var) throws Throwable {
        try {
            AbstractC0646nk.m5640e(((px0) ((jx0) ((j82) obj).get()).f6438a.f15251b).f10541a.f7292d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }

    @Override // p000.va1
    public Object getKey() {
        return null;
    }

    @Override // p000.va1
    public Object getValue() {
        return null;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: h */
    public va1 mo6544h(Object obj, Object obj2, Comparator comparator) {
        po2 po2Var = f10422e;
        return new wa1(obj, obj2, po2Var, po2Var);
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: i */
    public boolean mo6545i() {
        return false;
    }

    @Override // p000.va1
    public boolean isEmpty() {
        return true;
    }

    @Override // p000.p82
    /* JADX INFO: renamed from: j */
    public int mo1333j(xu1 xu1Var) {
        return 1;
    }

    @Override // p000.InterfaceC0959vr
    /* JADX INFO: renamed from: o */
    public String mo6549o() {
        return "identity";
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public Object mo167q(C0865t7 c0865t7) {
        Object objMo5693g = c0865t7.mo5693g(new d22(InterfaceC0761qf.class, Executor.class));
        objMo5693g.getClass();
        return ye3.m8841i((Executor) objMo5693g);
    }

    @Override // p000.InterfaceC0047av
    /* JADX INFO: renamed from: r */
    public int mo168r(AbstractC0969w0 abstractC0969w0, int i, Object obj, int i2) {
        abstractC0969w0.mo733y((OutputStream) obj, i);
        return 0;
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        switch (this.f10426a) {
            case 10:
                return new C0352fk(new w11(10), 0);
            default:
                return new gu2(1);
        }
    }

    @Override // p000.va1
    public int size() {
        return 0;
    }

    @Override // p000.el0
    /* JADX INFO: renamed from: t */
    public Object mo2755t(File file) {
        return new FileInputStream(file);
    }

    public String toString() {
        switch (this.f10426a) {
            case 23:
                return "IdentityFunction";
            case 24:
            default:
                return super.toString();
            case 25:
                return "grpc-default-executor";
        }
    }

    @Override // p000.jx2
    /* JADX INFO: renamed from: u */
    public void mo4612u(u30 u30Var) {
        u30Var.getClass();
    }

    @Override // p000.jx2
    /* JADX INFO: renamed from: w */
    public void mo4613w(t20 t20Var) {
        Long l = (Long) t20Var.m7409c(Long.TYPE);
        if (l != null) {
            b40.serverOffset = l.longValue();
            b40.offsetKnown = true;
        }
    }

    @Override // p000.bn1
    /* JADX INFO: renamed from: y */
    public Object mo1117y(String str) {
        wx0.m8383g("empty timeout", str.length() > 0);
        wx0.m8383g("bad timeout format", str.length() <= 9);
        long j = Long.parseLong(str.substring(0, str.length() - 1));
        char cCharAt = str.charAt(str.length() - 1);
        if (cCharAt == 'H') {
            return Long.valueOf(TimeUnit.HOURS.toNanos(j));
        }
        if (cCharAt == 'M') {
            return Long.valueOf(TimeUnit.MINUTES.toNanos(j));
        }
        if (cCharAt == 'S') {
            return Long.valueOf(TimeUnit.SECONDS.toNanos(j));
        }
        if (cCharAt == 'u') {
            return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j));
        }
        if (cCharAt == 'm') {
            return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j));
        }
        if (cCharAt == 'n') {
            return Long.valueOf(j);
        }
        throw new IllegalArgumentException("Invalid timeout unit: " + cCharAt);
    }

    public /* synthetic */ po2(int i) {
        this.f10426a = i;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: f */
    public va1 mo6543f() {
        return this;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: l */
    public va1 mo6547l() {
        return this;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: v */
    public va1 mo6551v() {
        return this;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: z */
    public va1 mo6553z() {
        return this;
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        return obj;
    }

    @Override // p000.InterfaceC0959vr
    /* JADX INFO: renamed from: k */
    public OutputStream mo6546k(dm1 dm1Var) {
        return dm1Var;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: n */
    public void mo6548n(xk1 xk1Var) {
    }

    @Override // p000.InterfaceC0959vr
    /* JADX INFO: renamed from: x */
    public InputStream mo6552x(h42 h42Var) {
        return h42Var;
    }

    @Override // p000.w82
    /* JADX INFO: renamed from: m */
    public j82 mo3393m(j82 j82Var, xu1 xu1Var) {
        return j82Var;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: p */
    public va1 mo6550p(Object obj, Comparator comparator) {
        return this;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: c */
    public va1 mo6542c(int i, xa1 xa1Var, xa1 xa1Var2) {
        return this;
    }
}
