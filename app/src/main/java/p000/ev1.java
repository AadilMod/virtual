package p000;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.aadil.virtual.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ev1 implements d82, gh2, InterfaceC0542kr, g20, hc0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3681a;

    /* JADX INFO: renamed from: b */
    public Object f3682b;

    /* JADX INFO: renamed from: c */
    public Object f3683c;

    public ev1(int i) {
        this.f3681a = i;
        switch (i) {
            case 6:
                List list = Collections.EMPTY_LIST;
                this.f3682b = new d41(list, mb0.f7694c);
                this.f3683c = new d41(list, mb0.f7695d);
                break;
            case 12:
                this.f3682b = new ArrayList();
                this.f3683c = new HashMap();
                break;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                this.f3682b = new pg1(1000L);
                this.f3683c = f40.m2954w(10, new eh1(8));
                break;
            default:
                this.f3682b = new AtomicLong();
                this.f3683c = new AtomicLong();
                break;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m2817A(String[] strArr, Runnable runnable) {
        String strM5071l = li2.m5071l(new StringBuilder("["), TextUtils.join(", ", strArr), "]");
        boolean z = false;
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            boolean zM2830N = m2830N(str);
            if (i == 0) {
                z = zM2830N;
            } else if (zM2830N != z) {
                String strM3742g = hl0.m3742g("Expected all of ", strM5071l, " to either exist or not, but ");
                C0933v1.m7860g(z ? strM3742g + strArr[0] + " exists and " + str + " does not" : strM3742g + strArr[0] + " does not exist and " + str + " does");
                return;
            }
        }
        if (z) {
            xx0.m8677e(1, "SQLiteSchema", hl0.m3742g("Skipping migration because all of ", strM5071l, " already exist"), new Object[0]);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: B */
    public void m2818B(C0946ve c0946ve) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", c0946ve.f13328a);
            jSONObject.put("Status", li2.m5079t(c0946ve.f13329b));
            jSONObject.put("AuthToken", c0946ve.f13330c);
            jSONObject.put("RefreshToken", c0946ve.f13331d);
            jSONObject.put("TokenCreationEpochInSecs", c0946ve.f13333f);
            jSONObject.put("ExpiresInSecs", c0946ve.f13332e);
            jSONObject.put("FisError", c0946ve.f13334g);
            hm0 hm0Var = (hm0) this.f3683c;
            hm0Var.m3763b();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", hm0Var.f5066a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(m2846s())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: C */
    public boolean m2819C(View view) {
        qy2 qy2Var = (qy2) this.f3683c;
        ry2 ry2Var = (ry2) this.f3682b;
        int iMo5499o = ry2Var.mo5499o();
        int iMo5494a = ry2Var.mo5494a();
        int iMo5496j = ry2Var.mo5496j(view);
        int iMo5500p = ry2Var.mo5500p(view);
        qy2Var.f11281b = iMo5499o;
        qy2Var.f11282c = iMo5494a;
        qy2Var.f11283d = iMo5496j;
        qy2Var.f11284e = iMo5500p;
        qy2Var.f11280a = 24579;
        return qy2Var.m6873a();
    }

    /* JADX INFO: renamed from: D */
    public void m2820D(int i, int i2) {
        int[] iArr = (int[]) this.f3682b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        m2842o(i3);
        int[] iArr2 = (int[]) this.f3682b;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.f3682b, i, i3, -1);
        ArrayList arrayList = (ArrayList) this.f3683c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gj2 gj2Var = (gj2) ((ArrayList) this.f3683c).get(size);
            int i4 = gj2Var.f4546a;
            if (i4 >= i) {
                gj2Var.f4546a = i4 + i2;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public void m2821E(int i, int i2) {
        int[] iArr = (int[]) this.f3682b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        m2842o(i3);
        int[] iArr2 = (int[]) this.f3682b;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.f3682b;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f3683c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gj2 gj2Var = (gj2) ((ArrayList) this.f3683c).get(size);
            int i4 = gj2Var.f4546a;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((ArrayList) this.f3683c).remove(size);
                } else {
                    gj2Var.f4546a = i4 - i2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public void m2822F(Bundle bundle) {
        qc2 qc2Var = (qc2) this.f3682b;
        rc2 rc2Var = qc2Var.f10847a;
        if (!qc2Var.f10851e) {
            qc2Var.m6724a();
        }
        if (rc2Var.mo3682i().f6123c.compareTo(wb1.f13811d) >= 0) {
            pt1.m6574f(rc2Var.mo3682i().f6123c, "performRestore cannot be called when owner is ");
            return;
        }
        if (qc2Var.f10853g) {
            C0933v1.m7860g("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleM8678g = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleM8678g = xx0.m8678g("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
        qc2Var.f10852f = bundleM8678g;
        qc2Var.f10853g = true;
    }

    /* JADX INFO: renamed from: G */
    public void m2823G(Bundle bundle) {
        qc2 qc2Var = (qc2) this.f3682b;
        Bundle bundleM9288a = zx0.m9288a((wv1[]) Arrays.copyOf(new wv1[0], 0));
        Bundle bundle2 = qc2Var.f10852f;
        if (bundle2 != null) {
            bundleM9288a.putAll(bundle2);
        }
        synchronized (qc2Var.f10849c) {
            for (Map.Entry entry : qc2Var.f10850d.entrySet()) {
                String str = (String) entry.getKey();
                Bundle bundleMo3519a = ((pc2) entry.getValue()).mo3519a();
                str.getClass();
                bundleM9288a.putBundle(str, bundleMo3519a);
            }
        }
        if (bundleM9288a.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleM9288a);
    }

    /* JADX INFO: renamed from: H */
    public C0946ve m2824H() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m2846s());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i2 = C0946ve.f13327h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i3 = li2.m5082w(5)[iOptInt];
        if (i3 == 0) {
            C0933v1.m7865l("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i3 != 0) {
            return new C0946ve(strOptString, i3, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i3 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        qm0.m6794d(sb, "Missing required properties:");
        return null;
    }

    /* JADX INFO: renamed from: I */
    public void m2825I(String str, pc2 pc2Var) {
        pc2Var.getClass();
        qc2 qc2Var = (qc2) this.f3682b;
        synchronized (qc2Var.f10849c) {
            if (qc2Var.f10850d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            qc2Var.f10850d.put(str, pc2Var);
        }
    }

    /* JADX INFO: renamed from: J */
    public d41 m2826J(int i) {
        C0078bp c0078bpM2184d = ((d41) this.f3683c).m2184d(new mb0(jb0.m4435c(), i));
        d41 d41VarM2183a = jb0.f6105c;
        while (((Iterator) c0078bpM2184d.f1368b).hasNext()) {
            mb0 mb0Var = (mb0) c0078bpM2184d.next();
            if (mb0Var.f7697b != i) {
                break;
            }
            d41VarM2183a = d41VarM2183a.m2183a(mb0Var.f7696a);
            this.f3682b = ((d41) this.f3682b).m2185q(mb0Var);
            this.f3683c = ((d41) this.f3683c).m2185q(mb0Var);
        }
        return d41VarM2183a;
    }

    /* JADX INFO: renamed from: K */
    public void m2827K() {
        if (!((qc2) this.f3682b).f10854h) {
            C0933v1.m7860g("Can not perform this action after onSaveInstanceState");
            return;
        }
        C0938v6 c0938v6 = (C0938v6) this.f3683c;
        if (c0938v6 == null) {
            c0938v6 = new C0938v6(this);
        }
        this.f3683c = c0938v6;
        try {
            ob1.class.getDeclaredConstructor(null);
            C0938v6 c0938v7 = (C0938v6) this.f3683c;
            if (c0938v7 != null) {
                ((LinkedHashSet) c0938v7.f13182b).add(ob1.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + ob1.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, boolean], vars: [r12v0 ??, r12v14 ??, r12v16 ??, r12v15 ??, r12v18 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.trySplitConstInsns(FixTypesVisitor.java:580)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        */
    /* JADX INFO: renamed from: L */
    public void m2828L(int r25) {
        /*
            Method dump skipped, instruction units count: 1027
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ev1.m2828L(int):void");
    }

    /* JADX INFO: renamed from: M */
    public boolean m2829M(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = ((SQLiteDatabase) this.f3682b).rawQuery("PRAGMA table_info(" + str + ")", null);
            int columnIndex = cursorRawQuery.getColumnIndex("name");
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(cursorRawQuery.getString(columnIndex));
            }
            cursorRawQuery.close();
            return arrayList.indexOf(str2) != -1;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: N */
    public boolean m2830N(String str) {
        Cursor cursorRawQueryWithFactory = ((SQLiteDatabase) this.f3682b).rawQueryWithFactory(new nb2(new Object[]{str}), "SELECT 1=1 FROM sqlite_master WHERE tbl_name = ?", null, null);
        try {
            boolean z = !cursorRawQueryWithFactory.moveToFirst();
            cursorRawQueryWithFactory.close();
            return !z;
        } catch (Throwable th) {
            if (cursorRawQueryWithFactory != null) {
                try {
                    cursorRawQueryWithFactory.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: O */
    public ev1 m2831O(i51 i51Var, boolean z, boolean z2) {
        return new ev1(29, new C0316el(i51Var, z, z2), (C0316el) this.f3683c);
    }

    @Override // p000.d82
    /* JADX INFO: renamed from: a */
    public void mo2197a(String str, String str2) {
        switch (this.f3681a) {
            case 7:
                ((k72) this.f3683c).f6657a.m4993i(((s31) this.f3682b).m7185M(str != null ? u30.m7620a(str, str2) : null));
                break;
            default:
                u30 u30VarM7620a = str != null ? u30.m7620a(str, str2) : null;
                l72 l72Var = (l72) this.f3683c;
                zv2 zv2Var = (zv2) this.f3682b;
                l72.m4985c(l72Var, "Persisted write", zv2Var.f15752b, u30VarM7620a);
                l72.m4986d(l72Var, zv2Var.f15751a, zv2Var.f15752b, u30VarM7620a);
                break;
        }
    }

    @Override // p000.gh2
    /* JADX INFO: renamed from: b */
    public void mo2747b(ra0 ra0Var) {
        switch (this.f3681a) {
            case 13:
                ua0.m7667q((C0435ht) this.f3682b, ra0Var);
                break;
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                ((gh2) this.f3682b).mo2747b(ra0Var);
                break;
            default:
                ((gh2) this.f3682b).mo2747b(ra0Var);
                break;
        }
    }

    @Override // p000.g20
    /* JADX INFO: renamed from: c */
    public void mo877c(Exception exc) {
        pi2 pi2Var = (pi2) this.f3683c;
        do1 do1Var = (do1) this.f3682b;
        do1 do1Var2 = pi2Var.f10347f;
        if (do1Var2 == null || do1Var2 != do1Var) {
            return;
        }
        pi2 pi2Var2 = (pi2) this.f3683c;
        do1 do1Var3 = (do1) this.f3682b;
        k40 k40Var = pi2Var2.f10343b;
        c20 c20Var = pi2Var2.f10348m;
        h20 h20Var = do1Var3.f3091c;
        k40Var.mo3954a(c20Var, exc, h20Var, h20Var.mo252g());
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: d */
    public void mo2832d() {
        fh1 fh1Var = (fh1) this.f3683c;
        if (fh1Var.mo3065b()) {
            fh1Var.f3962c.execute(new w92(this, 1));
        }
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: e */
    public void mo2833e(fn1 fn1Var) {
        int i;
        int i2;
        if (((x92) this.f3682b).f14302d > 0) {
            an1 an1Var = fh1.f3951E;
            fn1Var.m3106a(an1Var);
            fn1Var.m3111f(an1Var, String.valueOf(((x92) this.f3682b).f14302d));
        }
        fh1 fh1Var = (fh1) this.f3683c;
        x92 x92Var = (x92) this.f3682b;
        an1 an1Var2 = fh1.f3951E;
        l92 l92VarM3075o = fh1Var.m3075o(x92Var);
        if (l92VarM3075o != null) {
            fh1Var.f3961b.execute(l92VarM3075o);
        }
        if (((fh1) this.f3683c).f3974o.f13222f == ((x92) this.f3682b)) {
            y92 y92Var = ((fh1) this.f3683c).f3972m;
            if (y92Var != null) {
                AtomicInteger atomicInteger = y92Var.f14803d;
                do {
                    i = atomicInteger.get();
                    i2 = y92Var.f14800a;
                    if (i == i2) {
                        break;
                    }
                } while (!atomicInteger.compareAndSet(i, Math.min(y92Var.f14802c + i, i2)));
            }
            ((fh1) this.f3683c).f3962c.execute(new io1(7, this, fn1Var));
        }
    }

    @Override // p000.g20
    /* JADX INFO: renamed from: f */
    public void mo878f(Object obj) {
        pi2 pi2Var = (pi2) this.f3683c;
        do1 do1Var = (do1) this.f3682b;
        do1 do1Var2 = pi2Var.f10347f;
        if (do1Var2 == null || do1Var2 != do1Var) {
            return;
        }
        pi2 pi2Var2 = (pi2) this.f3683c;
        do1 do1Var3 = (do1) this.f3682b;
        t90 t90Var = pi2Var2.f10342a.f5372p;
        if (obj == null || !t90Var.m7464a(do1Var3.f3091c.mo252g())) {
            k40 k40Var = pi2Var2.f10343b;
            na1 na1Var = do1Var3.f3089a;
            h20 h20Var = do1Var3.f3091c;
            k40Var.mo3955c(na1Var, obj, h20Var, h20Var.mo252g(), pi2Var2.f10348m);
            return;
        }
        pi2Var2.f10346e = obj;
        k40 k40Var2 = pi2Var2.f10343b;
        k40Var2.f6544K = 2;
        fg0 fg0Var = k40Var2.f6561v;
        (fg0Var.f3932s ? fg0Var.f3928o : fg0Var.f3927n).execute(k40Var2);
    }

    /* JADX INFO: renamed from: g */
    public void m2834g() {
        ((eo2) this.f3682b).f3596b = true;
        ((ScheduledFuture) this.f3683c).cancel(false);
    }

    /* JADX INFO: renamed from: h */
    public void m2835h() {
        int[] iArr = (int[]) this.f3682b;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f3683c = null;
    }

    @Override // p000.hc0
    /* JADX INFO: renamed from: i */
    public void mo2836i(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap) throws IOException {
        IOException iOException = ((lh0) this.f3683c).f7243b;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            interfaceC0533ki.mo4707k(bitmap);
            throw iOException;
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x022d  */
    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: j */
    public void mo2837j(ak2 ak2Var, EnumC0505jr enumC0505jr, fn1 fn1Var) {
        boolean z;
        t92 t92Var;
        fh1 fh1Var;
        ph2 ph2Var;
        Integer numValueOf = -1;
        synchronized (((fh1) this.f3683c).f3968i) {
            fh1 fh1Var2 = (fh1) this.f3683c;
            fh1Var2.f3974o = fh1Var2.f3974o.m7956d((x92) this.f3682b);
            ((fh1) this.f3683c).f3973n.f1579b.add(String.valueOf(ak2Var.f312a));
        }
        int i = 0;
        if (((fh1) this.f3683c).f3977r.decrementAndGet() == Integer.MIN_VALUE) {
            ((fh1) this.f3683c).f3962c.execute(new w92(this, i));
            return;
        }
        x92 x92Var = (x92) this.f3682b;
        if (x92Var.f14301c) {
            fh1 fh1Var3 = (fh1) this.f3683c;
            l92 l92VarM3075o = fh1Var3.m3075o(x92Var);
            if (l92VarM3075o != null) {
                fh1Var3.f3961b.execute(l92VarM3075o);
            }
            if (((fh1) this.f3683c).f3974o.f13222f == ((x92) this.f3682b)) {
                ((fh1) this.f3683c).m3081u(ak2Var, enumC0505jr, fn1Var);
                return;
            }
            return;
        }
        EnumC0505jr enumC0505jr2 = EnumC0505jr.f6375d;
        if (enumC0505jr == enumC0505jr2 && ((fh1) this.f3683c).f3976q.incrementAndGet() > 1000) {
            fh1 fh1Var4 = (fh1) this.f3683c;
            l92 l92VarM3075o2 = fh1Var4.m3075o((x92) this.f3682b);
            if (l92VarM3075o2 != null) {
                fh1Var4.f3961b.execute(l92VarM3075o2);
            }
            if (((fh1) this.f3683c).f3974o.f13222f == ((x92) this.f3682b)) {
                ((fh1) this.f3683c).m3081u(x01.m8429h(zj2.INTERNAL, "Too many transparent retries. Might be a bug in gRPC", ak2Var), enumC0505jr, fn1Var);
                return;
            }
            return;
        }
        if (((fh1) this.f3683c).f3974o.f13222f == null) {
            if (enumC0505jr == enumC0505jr2 || (enumC0505jr == EnumC0505jr.f6373b && ((fh1) this.f3683c).f3975p.compareAndSet(false, true))) {
                x92 x92VarM3076p = ((fh1) this.f3683c).m3076p(((x92) this.f3682b).f14302d, true, false);
                if (x92VarM3076p == null) {
                    return;
                }
                fh1 fh1Var5 = (fh1) this.f3683c;
                if (fh1Var5.f3967h) {
                    synchronized (fh1Var5.f3968i) {
                        fh1 fh1Var6 = (fh1) this.f3683c;
                        fh1Var6.f3974o = fh1Var6.f3974o.m7955c((x92) this.f3682b, x92VarM3076p);
                    }
                }
                ((fh1) this.f3683c).f3961b.execute(new io1(8, this, x92VarM3076p));
                return;
            }
            EnumC0505jr enumC0505jr3 = EnumC0505jr.f6374c;
            fh1 fh1Var7 = (fh1) this.f3683c;
            if (enumC0505jr != enumC0505jr3) {
                fh1Var7.f3975p.set(true);
                fh1 fh1Var8 = (fh1) this.f3683c;
                if (fh1Var8.f3967h) {
                    String str = (String) fn1Var.m3108c(fh1.f3952F);
                    if (str != null) {
                        try {
                            numValueOf = Integer.valueOf(str);
                        } catch (NumberFormatException unused) {
                        }
                    } else {
                        numValueOf = null;
                    }
                    fh1 fh1Var9 = (fh1) this.f3683c;
                    boolean zContains = fh1Var9.f3966g.f1111c.contains(ak2Var.f312a);
                    boolean z2 = (fh1Var9.f3972m == null || (!zContains && (numValueOf == null || numValueOf.intValue() >= 0))) ? false : !fh1Var9.f3972m.m8770a();
                    if (zContains && !z2 && !ak2Var.m240f() && numValueOf != null && numValueOf.intValue() > 0) {
                        numValueOf = 0;
                    }
                    if (zContains && !z2) {
                        i = 1;
                    }
                    if (i != 0) {
                        fh1.m3063n((fh1) this.f3683c, numValueOf);
                    }
                    synchronized (((fh1) this.f3683c).f3968i) {
                        try {
                            fh1 fh1Var10 = (fh1) this.f3683c;
                            fh1Var10.f3974o = fh1Var10.f3974o.m7954b((x92) this.f3682b);
                            if (i != 0) {
                                fh1 fh1Var11 = (fh1) this.f3683c;
                                if (!fh1Var11.m3080t(fh1Var11.f3974o)) {
                                    if (!((fh1) this.f3683c).f3974o.f13220d.isEmpty()) {
                                    }
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    ca2 ca2Var = fh1Var8.f3965f;
                    long nanos = 0;
                    if (ca2Var == null) {
                        t92Var = new t92(0L, false);
                    } else {
                        boolean zContains2 = ca2Var.f1636f.contains(ak2Var.f312a);
                        String str2 = (String) fn1Var.m3108c(fh1.f3952F);
                        if (str2 != null) {
                            try {
                                numValueOf = Integer.valueOf(str2);
                            } catch (NumberFormatException unused2) {
                            }
                        } else {
                            numValueOf = null;
                        }
                        boolean z3 = (fh1Var8.f3972m == null || (!zContains2 && (numValueOf == null || numValueOf.intValue() >= 0))) ? false : !fh1Var8.f3972m.m8770a();
                        if (fh1Var8.f3965f.f1631a <= ((x92) this.f3682b).f14302d + 1 || z3) {
                            z = false;
                        } else if (numValueOf == null) {
                            if (zContains2) {
                                long j = fh1Var8.f3983x;
                                Random random = fh1.f3954H;
                                nanos = (long) (j * (fh1.f3955I ? (random.nextDouble() * 0.4d) + 0.8d : random.nextDouble()));
                                double d = fh1Var8.f3983x;
                                ca2 ca2Var2 = fh1Var8.f3965f;
                                fh1Var8.f3983x = Math.min((long) (d * ca2Var2.f1634d), ca2Var2.f1633c);
                                z = true;
                            } else {
                                z = false;
                            }
                        } else if (numValueOf.intValue() >= 0) {
                            nanos = TimeUnit.MILLISECONDS.toNanos(numValueOf.intValue());
                            fh1Var8.f3983x = fh1Var8.f3965f.f1632b;
                            z = true;
                        } else {
                            z = false;
                        }
                        t92Var = new t92(nanos, z);
                    }
                    if (t92Var.f12312a) {
                        x92 x92VarM3076p2 = ((fh1) this.f3683c).m3076p(((x92) this.f3682b).f14302d + 1, false, false);
                        if (x92VarM3076p2 == null) {
                            return;
                        }
                        synchronized (((fh1) this.f3683c).f3968i) {
                            fh1Var = (fh1) this.f3683c;
                            ph2Var = new ph2(fh1Var.f3968i);
                            fh1Var.f3981v = ph2Var;
                        }
                        ph2Var.m6491l(fh1Var.f3963d.schedule(new RunnableC0624mz(this, ph2Var, x92VarM3076p2, 9, false), t92Var.f12313b, TimeUnit.NANOSECONDS));
                        return;
                    }
                }
            } else if (fh1Var7.f3967h) {
                fh1Var7.m3079s();
            }
        }
        fh1 fh1Var12 = (fh1) this.f3683c;
        l92 l92VarM3075o3 = fh1Var12.m3075o((x92) this.f3682b);
        if (l92VarM3075o3 != null) {
            fh1Var12.f3961b.execute(l92VarM3075o3);
        }
        if (((fh1) this.f3683c).f3974o.f13222f == ((x92) this.f3682b)) {
            ((fh1) this.f3683c).m3081u(ak2Var, enumC0505jr, fn1Var);
        }
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: k */
    public void mo2838k(ja2 ja2Var) {
        v92 v92Var = ((fh1) this.f3683c).f3974o;
        wx0.m8393q("Headers should be received prior to messages.", v92Var.f13222f != null);
        if (v92Var.f13222f == ((x92) this.f3682b)) {
            ((fh1) this.f3683c).f3962c.execute(new io1(9, this, ja2Var));
            return;
        }
        Logger logger = x01.f14169a;
        while (true) {
            InputStream inputStreamM4420A = ja2Var.m4420A();
            if (inputStreamM4420A == null) {
                return;
            } else {
                x01.m8423b(inputStreamM4420A);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public Bundle m2839l(String str) {
        qc2 qc2Var = (qc2) this.f3682b;
        if (!qc2Var.f10853g) {
            C0933v1.m7860g("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = qc2Var.f10852f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM8678g = bundle.containsKey(str) ? xx0.m8678g(str, bundle) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            qc2Var.f10852f = null;
        }
        return bundleM8678g;
    }

    /* JADX INFO: renamed from: m */
    public boolean m2840m(jb0 jb0Var) {
        C0078bp c0078bpM2184d = ((d41) this.f3682b).m2184d(new mb0(jb0Var, 0));
        if (((Iterator) c0078bpM2184d.f1368b).hasNext()) {
            return ((mb0) c0078bpM2184d.next()).f7696a.equals(jb0Var);
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public void m2841n() {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f3682b;
        tb2 tb2Var = new tb2(this, 0);
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT target_id, target_proto FROM targets", null);
        while (cursorRawQuery.moveToNext()) {
            try {
                tb2Var.accept(cursorRawQuery);
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        cursorRawQuery.close();
    }

    /* JADX INFO: renamed from: o */
    public void m2842o(int i) {
        int[] iArr = (int[]) this.f3682b;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.f3682b = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f3682b = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f3682b;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    @Override // p000.gh2
    public void onError(Throwable th) {
        switch (this.f3681a) {
            case 13:
                ((gh2) this.f3683c).onError(th);
                break;
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                try {
                    ((p41) ((bt1) this.f3683c).f1443c).accept(th);
                } catch (Throwable th2) {
                    lt2.m5156N(th2);
                    th = new C1036xu(th, th2);
                }
                ((gh2) this.f3682b).onError(th);
                break;
            default:
                ((gh2) this.f3682b).onError(th);
                break;
        }
    }

    @Override // p000.gh2
    public void onSuccess(Object obj) {
        switch (this.f3681a) {
            case 13:
                ((gh2) this.f3683c).onSuccess(obj);
                break;
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                ((gh2) this.f3682b).onSuccess(obj);
                break;
            default:
                gh2 gh2Var = (gh2) this.f3682b;
                try {
                    ((InterfaceC1112zw) ((bt1) this.f3683c).f1443c).accept(obj);
                    gh2Var.onSuccess(obj);
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    gh2Var.onError(th);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: p */
    public View m2843p(int i, int i2, int i3, int i4) {
        qy2 qy2Var = (qy2) this.f3683c;
        ry2 ry2Var = (ry2) this.f3682b;
        int iMo5499o = ry2Var.mo5499o();
        int iMo5494a = ry2Var.mo5494a();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewMo5498n = ry2Var.mo5498n(i);
            int iMo5496j = ry2Var.mo5496j(viewMo5498n);
            int iMo5500p = ry2Var.mo5500p(viewMo5498n);
            qy2Var.f11281b = iMo5499o;
            qy2Var.f11282c = iMo5494a;
            qy2Var.f11283d = iMo5496j;
            qy2Var.f11284e = iMo5500p;
            if (i3 != 0) {
                qy2Var.f11280a = i3;
                if (qy2Var.m6873a()) {
                    return viewMo5498n;
                }
            }
            if (i4 != 0) {
                qy2Var.f11280a = i4;
                if (qy2Var.m6873a()) {
                    view = viewMo5498n;
                }
            }
            i += i5;
        }
        return view;
    }

    /* JADX INFO: renamed from: q */
    public rr1 m2844q() {
        C0316el c0316el = (C0316el) this.f3682b;
        if (c0316el.f3542b) {
            return c0316el.f3541a.f5391a;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public rr1 m2845r() {
        C0316el c0316el = (C0316el) this.f3683c;
        if (c0316el.f3542b) {
            return c0316el.f3541a.f5391a;
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public File m2846s() {
        if (((File) this.f3682b) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f3682b) == null) {
                        String str = "PersistedInstallation." + ((hm0) this.f3683c).m3765g() + ".json";
                        hm0 hm0Var = (hm0) this.f3683c;
                        hm0Var.m3763b();
                        File file = new File(hm0Var.f5066a.getNoBackupFilesDir(), str);
                        this.f3682b = file;
                        if (file.exists()) {
                            return (File) this.f3682b;
                        }
                        hm0 hm0Var2 = (hm0) this.f3683c;
                        hm0Var2.m3763b();
                        File file2 = new File(hm0Var2.f5066a.getFilesDir(), str);
                        if (file2.exists() && !file2.renameTo((File) this.f3682b)) {
                            Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                            return file2;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (File) this.f3682b;
    }

    /* JADX INFO: renamed from: t */
    public synchronized List m2847t(String str) {
        List arrayList;
        try {
            if (!((ArrayList) this.f3682b).contains(str)) {
                ((ArrayList) this.f3682b).add(str);
            }
            arrayList = (List) ((HashMap) this.f3683c).get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) this.f3683c).put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public String toString() {
        switch (this.f3681a) {
            case 3:
                String str = "[ ";
                if (((mi2) this.f3682b) != null) {
                    for (int i = 0; i < 9; i++) {
                        str = str + ((mi2) this.f3682b).f7823n[i] + " ";
                    }
                }
                return str + "] " + ((mi2) this.f3682b);
            case 10:
                return "Request{url=" + ((f31) this.f3682b) + '}';
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public synchronized ArrayList m2848u(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.f3682b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            List<n82> list = (List) ((HashMap) this.f3683c).get((String) obj);
            if (list != null) {
                for (n82 n82Var : list) {
                    if ((n82Var.f8291a.isAssignableFrom(cls) && cls2.isAssignableFrom(n82Var.f8292b)) && !arrayList.contains(n82Var.f8292b)) {
                        arrayList.add(n82Var.f8292b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public String m2849v(na1 na1Var) {
        String str;
        synchronized (((pg1) this.f3682b)) {
            str = (String) ((pg1) this.f3682b).m6476a(na1Var);
        }
        if (str == null) {
            ec2 ec2Var = (ec2) ((o51) this.f3683c).mo5508f();
            try {
                na1Var.mo1286b(ec2Var.f3411a);
                byte[] bArrDigest = ec2Var.f3411a.digest();
                char[] cArr = iw2.f5848b;
                synchronized (cArr) {
                    for (int i = 0; i < bArrDigest.length; i++) {
                        byte b = bArrDigest[i];
                        int i2 = i * 2;
                        char[] cArr2 = iw2.f5847a;
                        cArr[i2] = cArr2[(b & 255) >>> 4];
                        cArr[i2 + 1] = cArr2[b & 15];
                    }
                    str = new String(cArr);
                }
                ((o51) this.f3683c).mo5507c(ec2Var);
            } catch (Throwable th) {
                ((o51) this.f3683c).mo5507c(ec2Var);
                throw th;
            }
        }
        synchronized (((pg1) this.f3682b)) {
            ((pg1) this.f3682b).m6478d(na1Var, str);
        }
        return str;
    }

    /* JADX INFO: renamed from: w */
    public pc2 m2850w() {
        pc2 pc2Var;
        qc2 qc2Var = (qc2) this.f3682b;
        synchronized (qc2Var.f10849c) {
            Iterator it = qc2Var.f10850d.entrySet().iterator();
            do {
                pc2Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                pc2 pc2Var2 = (pc2) entry.getValue();
                if (mb1.m5298b(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    pc2Var = pc2Var2;
                }
            } while (pc2Var == null);
        }
        return pc2Var;
    }

    /* JADX INFO: renamed from: x */
    public String m2851x(String str) {
        String str2 = (String) this.f3683c;
        Resources resources = (Resources) this.f3682b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override // p000.hc0
    /* JADX INFO: renamed from: y */
    public void mo2852y() {
        p42 p42Var = (p42) this.f3682b;
        synchronized (p42Var) {
            p42Var.f10141c = p42Var.f10139a.length;
        }
    }

    /* JADX INFO: renamed from: z */
    public void m2853z(String str, String str2) {
        ArrayList arrayList = ((p11) this.f3683c).f10064a;
        if (str.isEmpty()) {
            pt1.m6581o("name is empty");
            return;
        }
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                pt1.m6581o(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i2), str));
                return;
            }
        }
        if (str2 == null) {
            pt1.m6581o("value == null");
            return;
        }
        int length2 = str2.length();
        for (int i3 = 0; i3 < length2; i3++) {
            char cCharAt2 = str2.charAt(i3);
            if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                pt1.m6581o(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i3), str2));
                return;
            }
        }
        while (i < arrayList.size()) {
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
        arrayList.add(str);
        arrayList.add(str2.trim());
    }

    public /* synthetic */ ev1(int i, Object obj, Object obj2, boolean z) {
        this.f3681a = i;
        this.f3683c = obj;
        this.f3682b = obj2;
    }

    public /* synthetic */ ev1(int i, boolean z) {
        this.f3681a = i;
    }

    public /* synthetic */ ev1(Object obj, int i) {
        this.f3681a = i;
        this.f3683c = obj;
    }

    public ev1(Context context) {
        this.f3681a = 25;
        do0.m2306i(context);
        Resources resources = context.getResources();
        this.f3682b = resources;
        this.f3683c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public ev1(qc2 qc2Var, int i) {
        this.f3681a = i;
        switch (i) {
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                this.f3682b = qc2Var;
                this.f3683c = new ev1(qc2Var, 18);
                break;
            default:
                this.f3682b = qc2Var;
                break;
        }
    }

    public ev1(ev1 ev1Var) {
        this.f3681a = 10;
        this.f3682b = (f31) ev1Var.f3682b;
        p11 p11Var = (p11) ev1Var.f3683c;
        p11Var.getClass();
        this.f3683c = new ja2(p11Var);
    }

    public ev1(ExecutorService executorService) {
        this.f3681a = 11;
        this.f3683c = new C0942va(0);
        this.f3682b = executorService;
    }

    public ev1(ry2 ry2Var) {
        this.f3681a = 28;
        this.f3682b = ry2Var;
        qy2 qy2Var = new qy2();
        qy2Var.f11280a = 0;
        this.f3683c = qy2Var;
    }

    public ev1(eo2 eo2Var, ScheduledFuture scheduledFuture) {
        this.f3681a = 26;
        this.f3682b = eo2Var;
        wx0.m8388l(scheduledFuture, "future");
        this.f3683c = scheduledFuture;
    }

    public /* synthetic */ ev1(int i, Object obj, Object obj2) {
        this.f3681a = i;
        this.f3682b = obj;
        this.f3683c = obj2;
    }
}
