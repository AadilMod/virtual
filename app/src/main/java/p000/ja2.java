package p000;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import android.provider.MediaStore;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import com.aadil.virtual.R;
import com.aadil.virtual.helper.NativeBridge;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.google.android.gms.auth.blockstore.restorecredential.internal.C0124c;
import com.google.android.gms.auth.blockstore.restorecredential.internal.IClearRestoreCredentialCallback;
import com.google.android.gms.auth.blockstore.restorecredential.internal.IRestoreCredentialService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.e20;

/* JADX INFO: loaded from: classes.dex */
public final class ja2 implements tq2, rl1, fo1, InterfaceC0489jb, p20, InterfaceC0700ot, InterfaceC0328ex, kt1, InterfaceC0057b4, w62, ku0, cl1, InterfaceC1074yv {

    /* JADX INFO: renamed from: c */
    public static ja2 f6086c;

    /* JADX INFO: renamed from: d */
    public static final ka2 f6087d = new ka2(0, false, false, 0, 0);

    /* JADX INFO: renamed from: e */
    public static final int[] f6088e = {0, 9, 11, 1114111};

    /* JADX INFO: renamed from: f */
    public static final int[] f6089f = {0, 1114111};

    /* JADX INFO: renamed from: m */
    public static final String[] f6090m = {"_data"};

    /* JADX INFO: renamed from: n */
    public static final ja2 f6091n = new ja2(new eh1(18), 3);

    /* JADX INFO: renamed from: o */
    public static final ja2 f6092o = new ja2(new eh1(19), 3);

    /* JADX INFO: renamed from: p */
    public static final ja2 f6093p = new ja2(new vh1(18), 3);

    /* JADX INFO: renamed from: q */
    public static final ja2 f6094q = new ja2(new sg1(19), 3);

    /* JADX INFO: renamed from: r */
    public static final ja2 f6095r = new ja2(new di1(18), 3);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6096a;

    /* JADX INFO: renamed from: b */
    public Object f6097b;

    public ja2(int i) {
        this.f6096a = i;
        switch (i) {
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                this.f6097b = new ae0(15);
                break;
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                this.f6097b = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                C0250cs c0250cs = new C0250cs(4);
                c0250cs.f2552e = new d61[10];
                c0250cs.f2549b = 0;
                c0250cs.f2551d = 2;
                this.f6097b = c0250cs;
                m4434z(5);
                break;
        }
    }

    /* JADX INFO: renamed from: w */
    public static synchronized ja2 m4419w() {
        try {
            if (f6086c == null) {
                f6086c = new ja2(0, false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6086c;
    }

    /* JADX INFO: renamed from: A */
    public InputStream m4420A() {
        InputStream inputStream = (InputStream) this.f6097b;
        this.f6097b = null;
        return inputStream;
    }

    /* JADX INFO: renamed from: B */
    public C0361ft m4421B() {
        C0361ft c0361ftM4434z = m4434z(7);
        c0361ftM4434z.f4205b = c0361ftM4434z.f4204a << 1;
        return c0361ftM4434z;
    }

    /* JADX INFO: renamed from: C */
    public C0361ft m4422C(int[] iArr, int i) {
        C0361ft c0361ftM4434z = m4434z(8);
        C0250cs c0250cs = (C0250cs) this.f6097b;
        int i2 = c0361ftM4434z.f4204a;
        d61 d61Var = ((d61[]) c0250cs.f2552e)[i2];
        d61Var.f2870d = iArr;
        int i3 = i & 1;
        if (iArr.length != 1 || ho3.m3811o(iArr[0]) == iArr[0]) {
            i3 = 0;
        }
        d61Var.f2869c = i3;
        c0361ftM4434z.f4205b = i2 << 1;
        if (((i3 & 1) == 0 && iArr.length == 1) || (iArr.length == 2 && iArr[0] == iArr[1])) {
            d61Var.f2867a = 9;
            return c0361ftM4434z;
        }
        if (iArr.length == 2 && iArr[0] == 0 && iArr[1] == 1114111) {
            d61Var.f2867a = 10;
            return c0361ftM4434z;
        }
        if (iArr.length == 4 && iArr[0] == 0 && iArr[1] == 9 && iArr[2] == 11 && iArr[3] == 1114111) {
            d61Var.f2867a = 11;
        }
        return c0361ftM4434z;
    }

    /* JADX INFO: renamed from: D */
    public C0361ft m4423D(C0361ft c0361ft, boolean z) {
        C0361ft c0361ftM4434z = m4434z(1);
        C0250cs c0250cs = (C0250cs) this.f6097b;
        int i = c0361ftM4434z.f4204a;
        d61 d61Var = ((d61[]) c0250cs.f2552e)[i];
        if (z) {
            d61Var.f2869c = c0361ft.f4204a;
            c0361ftM4434z.f4205b = i << 1;
        } else {
            d61Var.f2868b = c0361ft.f4204a;
            c0361ftM4434z.f4205b = (i << 1) | 1;
        }
        c0250cs.m1848j(c0361ft.f4205b, i);
        return c0361ftM4434z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX INFO: renamed from: E */
    public Object m4424E(String str) throws GeneralSecurityException {
        ArrayList arrayList;
        Iterator it;
        GeneralSecurityException generalSecurityException;
        List list = Collections.EMPTY_LIST;
        pa3 pa3Var = (pa3) this.f6097b;
        int i = 0;
        if (!il3.m4154a()) {
            if ("The Android Project".equals(System.getProperty("java.vendor"))) {
                String[] strArr = {"AndroidOpenSSL", "GmsCore_OpenSSL"};
                arrayList = new ArrayList();
                while (i < 2) {
                    Provider provider = Security.getProvider(strArr[i]);
                    if (provider != null) {
                        arrayList.add(provider);
                    }
                    i++;
                }
            }
            it = list.iterator();
            generalSecurityException = null;
            while (it.hasNext()) {
                try {
                    return pa3Var.mo2257g(str, (Provider) it.next());
                } catch (GeneralSecurityException e) {
                    if (generalSecurityException == null) {
                        generalSecurityException = e;
                    }
                }
            }
            if (il3.m4154a()) {
                throw new GeneralSecurityException("No good Provider found.", generalSecurityException);
            }
            return pa3Var.mo2257g(str, null);
        }
        String[] strArr2 = {"AndroidOpenSSL", "GmsCore_OpenSSL", "Conscrypt"};
        arrayList = new ArrayList();
        while (i < 3) {
            Provider provider2 = Security.getProvider(strArr2[i]);
            if (provider2 != null) {
                arrayList.add(provider2);
            }
            i++;
        }
        list = arrayList;
        it = list.iterator();
        generalSecurityException = null;
        while (it.hasNext()) {
            return pa3Var.mo2257g(str, (Provider) it.next());
        }
        if (il3.m4154a()) {
            return pa3Var.mo2257g(str, null);
        }
        throw new GeneralSecurityException("No good Provider found.", generalSecurityException);
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: a */
    public void mo1327a() {
        ((InterfaceC0700ot) this.f6097b).mo1327a();
    }

    @Override // p000.w62
    public void accept(Object obj, Object obj2) throws RemoteException {
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        ((IRestoreCredentialService) ((C0124c) obj).m5869i()).clearRestoreCredential((C0432hq) this.f6097b, new IClearRestoreCredentialCallback.Stub() { // from class: com.google.android.gms.auth.blockstore.restorecredential.internal.InternalRestoreCredentialClient$clearRestoreCredential$1$callback$1
            @Override // com.google.android.gms.auth.blockstore.restorecredential.internal.IClearRestoreCredentialCallback
            public void onClearRestoreCredential(Status status, boolean z) {
                status.getClass();
                e20.m2526S(status, Boolean.valueOf(z), taskCompletionSource);
            }
        });
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        return ((vg3) ((gk1) this.f6097b).f4556c).apply(new Object[]{obj});
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: b */
    public void mo1328b(ra0 ra0Var) {
        ((InterfaceC0700ot) this.f6097b).mo1328b(ra0Var);
    }

    @Override // p000.InterfaceC0328ex
    /* JADX INFO: renamed from: c */
    public int mo2410c() {
        return ((ContentInfo) this.f6097b).getSource();
    }

    @Override // p000.p20
    /* JADX INFO: renamed from: d */
    public void mo1494d() {
        switch (this.f6096a) {
            case 11:
                break;
            default:
                ((p42) this.f6097b).m6416g();
                break;
        }
    }

    @Override // p000.InterfaceC0328ex
    /* JADX INFO: renamed from: e */
    public ClipData mo2411e() {
        return ((ContentInfo) this.f6097b).getClip();
    }

    @Override // p000.rl1
    /* JADX INFO: renamed from: f */
    public void mo3093f(el1 el1Var, boolean z) {
        C0715p7 c0715p7;
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) this.f6097b;
        el1 el1VarMo2766k = el1Var.mo2766k();
        int i = 0;
        boolean z2 = el1VarMo2766k != el1Var;
        if (z2) {
            el1Var = el1VarMo2766k;
        }
        C0715p7[] c0715p7Arr = layoutInflaterFactory2C0752q7.f10756Q;
        int length = c0715p7Arr != null ? c0715p7Arr.length : 0;
        while (true) {
            if (i < length) {
                c0715p7 = c0715p7Arr[i];
                if (c0715p7 != null && c0715p7.f10187h == el1Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                c0715p7 = null;
                break;
            }
        }
        if (c0715p7 != null) {
            if (!z2) {
                layoutInflaterFactory2C0752q7.m6673q(c0715p7, z);
            } else {
                layoutInflaterFactory2C0752q7.m6671o(c0715p7.f10180a, c0715p7, el1VarMo2766k);
                layoutInflaterFactory2C0752q7.m6673q(c0715p7, true);
            }
        }
    }

    @Override // p000.InterfaceC0057b4
    /* JADX INFO: renamed from: g */
    public void mo892g(Object obj) {
        C0005a4 c0005a4 = (C0005a4) obj;
        at0 at0Var = (at0) this.f6097b;
        xs0 xs0Var = (xs0) at0Var.f968C.pollLast();
        if (xs0Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = xs0Var.f14581a;
        int i = xs0Var.f14582b;
        hs0 hs0VarM4086z = at0Var.f981c.m4086z(str);
        if (hs0VarM4086z != null) {
            hs0VarM4086z.mo3837A(i, c0005a4.f51a, c0005a4.f52b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // p000.InterfaceC0328ex
    public int getFlags() {
        return ((ContentInfo) this.f6097b).getFlags();
    }

    @Override // p000.cl1
    /* JADX INFO: renamed from: h */
    public boolean mo1444h(el1 el1Var, MenuItem menuItem) {
        hs0 pf2Var;
        BottomNavigationView bottomNavigationView = (BottomNavigationView) this.f6097b;
        if (bottomNavigationView.f11107f != null && menuItem.getItemId() == bottomNavigationView.getSelectedItemId()) {
            ((p41) bottomNavigationView.f11107f).getClass();
            int i = MainActivity.f1823M;
            return true;
        }
        oq1 oq1Var = bottomNavigationView.f11106e;
        if (oq1Var != null) {
            MainActivity mainActivity = (MainActivity) ((C1084z4) oq1Var).f15247b;
            int i2 = MainActivity.f1823M;
            menuItem.getClass();
            int itemId = menuItem.getItemId();
            at0 at0VarM4864n = mainActivity.m4864n();
            at0VarM4864n.getClass();
            C0641nf c0641nf = new C0641nf(at0VarM4864n);
            c0641nf.f8428p = true;
            List listM4039L = at0VarM4864n.f981c.m4039L();
            listM4039L.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM4039L) {
                String str = ((hs0) obj).f5159E;
                if (str != null && il2.m4153G(str, "tab_", false)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                at0 at0Var = c0641nf.f8429q;
                if (i3 >= size) {
                    String strM3740e = hl0.m3740e(itemId, "tab_");
                    hs0 hs0VarM673B = at0VarM4864n.m673B(strM3740e);
                    if (hs0VarM673B == null) {
                        if (itemId == R.id.nav_installed) {
                            pf2Var = new j61();
                        } else if (itemId == R.id.nav_developer) {
                            pf2Var = new s80();
                        } else {
                            pf2Var = itemId == R.id.nav_settings ? new pf2() : new mo1();
                        }
                        c0641nf.m5617e(R.id.fragmentContainer, pf2Var, strM3740e);
                    } else {
                        at0 at0Var2 = hs0VarM673B.f5202y;
                        if (at0Var2 != null && at0Var2 != at0Var) {
                            C0933v1.m7856c(hs0VarM673B, "Cannot show Fragment attached to a different FragmentManager. Fragment ");
                            return false;
                        }
                        c0641nf.m5614b(new lt0(5, hs0VarM673B));
                    }
                    c0641nf.m5616d(true);
                    break;
                }
                Object obj2 = arrayList.get(i3);
                i3++;
                hs0 hs0Var = (hs0) obj2;
                at0 at0Var3 = hs0Var.f5202y;
                if (at0Var3 != null && at0Var3 != at0Var) {
                    C0933v1.m7856c(hs0Var, "Cannot hide Fragment attached to a different FragmentManager. Fragment ");
                    return false;
                }
                c0641nf.m5614b(new lt0(4, hs0Var));
            }
        }
        return false;
    }

    @Override // p000.p20
    /* JADX INFO: renamed from: i */
    public Object mo1495i() {
        switch (this.f6096a) {
            case 11:
                ByteBuffer byteBuffer = (ByteBuffer) this.f6097b;
                byteBuffer.position(0);
                return byteBuffer;
            default:
                p42 p42Var = (p42) this.f6097b;
                p42Var.reset();
                return p42Var;
        }
    }

    @Override // p000.InterfaceC0328ex
    /* JADX INFO: renamed from: j */
    public ContentInfo mo2416j() {
        return (ContentInfo) this.f6097b;
    }

    @Override // p000.kt1
    /* JADX INFO: renamed from: l */
    public void mo3089l(Object obj) {
        hc1 hc1Var = (hc1) obj;
        b90 b90Var = (b90) this.f6097b;
        if (hc1Var == null || !b90Var.f1202j0) {
            return;
        }
        View viewM3842S = b90Var.m3842S();
        if (viewM3842S.getParent() != null) {
            C0933v1.m7860g("DialogFragment can not be attached to a container view");
        } else if (b90Var.f1206n0 != null) {
            if (at0.m668F(3)) {
                Objects.toString(b90Var.f1206n0);
            }
            b90Var.f1206n0.setContentView(viewM3842S);
        }
    }

    /* JADX INFO: renamed from: m */
    public C0361ft m4425m(int i) {
        C0361ft c0361ftM4434z = m4434z(3);
        int i2 = c0361ftM4434z.f4204a;
        c0361ftM4434z.f4205b = i2 << 1;
        C0250cs c0250cs = (C0250cs) this.f6097b;
        ((d61[]) c0250cs.f2552e)[i2].f2869c = i;
        int i3 = i + 1;
        if (c0250cs.f2551d < i3) {
            c0250cs.f2551d = i3;
        }
        return c0361ftM4434z;
    }

    @Override // p000.InterfaceC0489jb
    /* JADX INFO: renamed from: n */
    public h20 mo4426n(AssetManager assetManager, String str) {
        return new al0(assetManager, str, 0);
    }

    @Override // p000.InterfaceC1074yv
    /* JADX INFO: renamed from: o */
    public void mo4427o(String str) {
        ((TaskCompletionSource) this.f6097b).setResult(str);
    }

    @Override // p000.InterfaceC0700ot
    public void onError(Throwable th) {
        ((InterfaceC0700ot) this.f6097b).mo1327a();
    }

    @Override // p000.tq2
    /* JADX INFO: renamed from: p */
    public Cursor mo4428p(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.f6097b).query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f6090m, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
    }

    /* JADX INFO: renamed from: q */
    public C0361ft m4429q(C0361ft c0361ft, C0361ft c0361ft2) {
        int i;
        int i2 = c0361ft.f4204a;
        if (i2 == 0 || (i = c0361ft2.f4204a) == 0) {
            int i3 = 0;
            return new C0361ft(i3, i3);
        }
        ((C0250cs) this.f6097b).m1848j(c0361ft.f4205b, i);
        return new C0361ft(i2, c0361ft2.f4205b);
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        switch (this.f6096a) {
            case 7:
                return new C0526kb(0, (AssetManager) this.f6097b, this);
            default:
                return new C0352fk((ae0) this.f6097b, 1);
        }
    }

    /* JADX INFO: renamed from: t */
    public C0361ft m4430t(e62 e62Var) {
        int i;
        C0250cs c0250cs = (C0250cs) this.f6097b;
        C0361ft c0361ftM4429q = null;
        int i2 = 0;
        switch (li2.m5079t(e62Var.f3347a)) {
            case 0:
                return new C0361ft(i2, i2);
            case 1:
                return m4421B();
            case 2:
                int[] iArr = e62Var.f3350d;
                if (iArr.length == 0) {
                    return m4421B();
                }
                int length = iArr.length;
                while (i2 < length) {
                    C0361ft c0361ftM4422C = m4422C(new int[]{iArr[i2]}, e62Var.f3348b);
                    c0361ftM4429q = c0361ftM4429q == null ? c0361ftM4422C : m4429q(c0361ftM4429q, c0361ftM4422C);
                    i2++;
                }
                return c0361ftM4429q;
            case 3:
                return m4422C(e62Var.f3350d, e62Var.f3348b);
            case 4:
                return m4422C(f6088e, 0);
            case 5:
                return m4422C(f6089f, 0);
            case 6:
                return m4431u(1);
            case 7:
                return m4431u(2);
            case 8:
                return m4431u(4);
            case 9:
                return m4431u(8);
            case 10:
                return m4431u(16);
            case 11:
                return m4431u(32);
            case 12:
                return m4429q(m4429q(m4425m(e62Var.f3353g << 1), m4430t(e62Var.f3349c[0])), m4425m((e62Var.f3353g << 1) | 1));
            case 13:
                return m4423D(m4430t(e62Var.f3349c[0]), (e62Var.f3348b & 32) != 0);
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                C0361ft c0361ftM4430t = m4430t(e62Var.f3349c[0]);
                return new C0361ft(c0361ftM4430t.f4204a, m4423D(c0361ftM4430t, (e62Var.f3348b & 32) != 0).f4205b);
            case 15:
                C0361ft c0361ftM4430t2 = m4430t(e62Var.f3349c[0]);
                i2 = (e62Var.f3348b & 32) != 0 ? 1 : 0;
                C0361ft c0361ftM4434z = m4434z(1);
                int i3 = c0361ftM4434z.f4204a;
                d61 d61Var = ((d61[]) c0250cs.f2552e)[i3];
                if (i2 != 0) {
                    d61Var.f2869c = c0361ftM4430t2.f4204a;
                    c0361ftM4434z.f4205b = i3 << 1;
                } else {
                    d61Var.f2868b = c0361ftM4430t2.f4204a;
                    c0361ftM4434z.f4205b = (i3 << 1) | 1;
                }
                c0361ftM4434z.f4205b = c0250cs.m1834c(c0361ftM4434z.f4205b, c0361ftM4430t2.f4205b);
                return c0361ftM4434z;
            case 16:
            default:
                C0933v1.m7860g("regexp: unhandled case in compile");
                return null;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                e62[] e62VarArr = e62Var.f3349c;
                if (e62VarArr.length == 0) {
                    return m4421B();
                }
                int length2 = e62VarArr.length;
                while (i2 < length2) {
                    C0361ft c0361ftM4430t3 = m4430t(e62VarArr[i2]);
                    if (c0361ftM4429q != null) {
                        c0361ftM4430t3 = m4429q(c0361ftM4429q, c0361ftM4430t3);
                    }
                    c0361ftM4429q = c0361ftM4430t3;
                    i2++;
                }
                return c0361ftM4429q;
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                e62[] e62VarArr2 = e62Var.f3349c;
                if (e62VarArr2.length == 0) {
                    return m4421B();
                }
                int length3 = e62VarArr2.length;
                while (i2 < length3) {
                    C0361ft c0361ftM4430t4 = m4430t(e62VarArr2[i2]);
                    if (c0361ftM4429q == null || (i = c0361ftM4429q.f4204a) == 0) {
                        c0361ftM4429q = c0361ftM4430t4;
                    } else if (c0361ftM4430t4.f4204a != 0) {
                        C0361ft c0361ftM4434z2 = m4434z(1);
                        d61 d61Var2 = ((d61[]) c0250cs.f2552e)[c0361ftM4434z2.f4204a];
                        d61Var2.f2868b = i;
                        d61Var2.f2869c = c0361ftM4430t4.f4204a;
                        c0361ftM4434z2.f4205b = c0250cs.m1834c(c0361ftM4429q.f4205b, c0361ftM4430t4.f4205b);
                        c0361ftM4429q = c0361ftM4434z2;
                    }
                    i2++;
                }
                return c0361ftM4429q;
        }
    }

    public String toString() {
        switch (this.f6096a) {
            case 13:
                return "ContentInfoCompat{" + ((ContentInfo) this.f6097b) + "}";
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                StringBuilder sb = new StringBuilder();
                String[] strArr = (String[]) this.f6097b;
                int length = strArr.length / 2;
                for (int i = 0; i < length; i++) {
                    int i2 = i * 2;
                    String str = null;
                    sb.append((i2 < 0 || i2 >= strArr.length) ? null : strArr[i2]);
                    sb.append(": ");
                    int i3 = i2 + 1;
                    if (i3 >= 0 && i3 < strArr.length) {
                        str = strArr[i3];
                    }
                    sb.append(str);
                    sb.append("\n");
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public C0361ft m4431u(int i) {
        C0361ft c0361ftM4434z = m4434z(4);
        C0250cs c0250cs = (C0250cs) this.f6097b;
        int i2 = c0361ftM4434z.f4204a;
        ((d61[]) c0250cs.f2552e)[i2].f2869c = i;
        c0361ftM4434z.f4205b = i2 << 1;
        return c0361ftM4434z;
    }

    @Override // p000.rl1
    /* JADX INFO: renamed from: v */
    public boolean mo3094v(el1 el1Var) {
        Window.Callback callback;
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) this.f6097b;
        if (el1Var != el1Var.mo2766k() || !layoutInflaterFactory2C0752q7.f10750K || (callback = layoutInflaterFactory2C0752q7.f10780r.getCallback()) == null || layoutInflaterFactory2C0752q7.f10761V) {
            return true;
        }
        callback.onMenuOpened(108, el1Var);
        return true;
    }

    @Override // p000.InterfaceC1074yv
    /* JADX INFO: renamed from: x */
    public void mo4432x(String str) {
        ((TaskCompletionSource) this.f6097b).setException(new Exception(str));
    }

    /* JADX INFO: renamed from: y */
    public d41 m4433y(int i) {
        pn2 pn2VarM5608b = ((C0640ne) this.f6097b).m5608b();
        HashMap map = pn2VarM5608b.f10401c;
        HashMap map2 = pn2VarM5608b.f10402d;
        on2 on2Var = (on2) pn2VarM5608b.f10405g.get(Integer.valueOf(i));
        if (on2Var != null && on2Var.f9882b) {
            return jb0.f6105c.m2183a(on2Var.f9881a);
        }
        d41 d41Var = jb0.f6105c;
        if (!map2.containsKey(Integer.valueOf(i))) {
            return d41Var;
        }
        for (o22 o22Var : (List) map2.get(Integer.valueOf(i))) {
            if (map.containsKey(o22Var)) {
                d41 d41VarM2183a = ((u22) map.get(o22Var)).f12623c.f10027e;
                if (d41Var.f2849a.size() >= d41VarM2183a.f2849a.size()) {
                    d41VarM2183a = d41Var;
                    d41Var = d41VarM2183a;
                }
                Iterator it = d41Var.iterator();
                while (true) {
                    C0078bp c0078bp = (C0078bp) it;
                    if (!((Iterator) c0078bp.f1368b).hasNext()) {
                        break;
                    }
                    d41VarM2183a = d41VarM2183a.m2183a(c0078bp.next());
                }
                d41Var = d41VarM2183a;
            }
        }
        return d41Var;
    }

    /* JADX INFO: renamed from: z */
    public C0361ft m4434z(int i) {
        C0250cs c0250cs = (C0250cs) this.f6097b;
        int i2 = c0250cs.f2549b;
        d61[] d61VarArr = (d61[]) c0250cs.f2552e;
        if (i2 >= d61VarArr.length) {
            c0250cs.f2552e = (d61[]) Arrays.copyOf(d61VarArr, d61VarArr.length * 2);
        }
        d61[] d61VarArr2 = (d61[]) c0250cs.f2552e;
        int i3 = c0250cs.f2549b;
        d61 d61Var = new d61();
        d61Var.f2867a = i;
        d61VarArr2[i3] = d61Var;
        c0250cs.f2549b = i3 + 1;
        return new C0361ft(i3, 0);
    }

    /* JADX INFO: renamed from: r */
    private final void m4418r() {
    }

    @Override // p000.cl1
    /* JADX INFO: renamed from: k */
    public void mo1445k(el1 el1Var) {
    }

    public /* synthetic */ ja2(Object obj, int i) {
        this.f6096a = i;
        this.f6097b = obj;
    }

    public ja2(InputStream inputStream, cw1 cw1Var) {
        this.f6096a = 19;
        p42 p42Var = new p42(inputStream, cw1Var);
        this.f6097b = p42Var;
        p42Var.mark(5242880);
    }

    public ja2(boolean z) {
        this.f6096a = 8;
        this.f6097b = new AtomicBoolean(z);
    }

    public ja2(p11 p11Var) {
        this.f6096a = 18;
        ArrayList arrayList = p11Var.f10064a;
        this.f6097b = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public ja2(C0655nt c0655nt, InterfaceC0700ot interfaceC0700ot) {
        this.f6096a = 12;
        this.f6097b = interfaceC0700ot;
    }

    public /* synthetic */ ja2(int i, boolean z) {
        this.f6096a = i;
    }

    public ja2(ContentInfo contentInfo) {
        this.f6096a = 13;
        contentInfo.getClass();
        this.f6097b = AbstractC0977w8.m8183n(contentInfo);
    }
}
