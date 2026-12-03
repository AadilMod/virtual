package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: il */
/* JADX INFO: loaded from: classes.dex */
public final class C0463il {

    /* JADX INFO: renamed from: a */
    public Object f5643a;

    /* JADX INFO: renamed from: b */
    public Object f5644b;

    /* JADX INFO: renamed from: c */
    public Object f5645c;

    /* JADX INFO: renamed from: d */
    public Object f5646d;

    /* JADX INFO: renamed from: e */
    public Object f5647e;

    /* JADX INFO: renamed from: f */
    public Object f5648f;

    /* JADX INFO: renamed from: g */
    public Object f5649g;

    /* JADX INFO: renamed from: h */
    public Object f5650h;

    public C0463il(Context context, x30 x30Var, mm0 mm0Var, im0 im0Var, C0980wb c0980wb, pm0 pm0Var, C0640ne c0640ne) {
        this.f5643a = x30Var;
        this.f5644b = mm0Var;
        this.f5645c = im0Var;
        this.f5646d = c0980wb;
        x30.m8455n(x30Var.f14219b).mo5642q();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        simpleDateFormat.setCalendar(gregorianCalendar);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        c0980wb.m8222c(new RunnableC0073bk(this, taskCompletionSource, context, c0640ne, pm0Var, 3));
        t00 t00Var = new t00(this, atomicBoolean, taskCompletionSource, c0980wb);
        synchronized (mm0Var) {
            mm0Var.f7918k = t00Var;
            t00Var.m7403a(mm0Var.m5383T());
        }
        synchronized (im0Var) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static final z42 m4143e(byte[] bArr) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            return z42.m9058u(sy2.m7371E(h93.m3651x(byteArrayInputStream, md3.f7734a)));
        } finally {
            byteArrayInputStream.close();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4144a(Context context, vv2 vv2Var, C0640ne c0640ne, pm0 pm0Var) {
        boolean z;
        int i = 1;
        xx0.m8677e(1, "FirestoreClient", "Initializing. user=%s", vv2Var.f13561a);
        C0980wb c0980wb = (C0980wb) this.f5646d;
        x30 x30Var = (x30) this.f5643a;
        mm0 mm0Var = (mm0) this.f5644b;
        im0 im0Var = (im0) this.f5645c;
        o51 o51Var = new o51(context, c0980wb, x30Var, vv2Var, mm0Var, im0Var, pm0Var);
        ry0 ry0Var = (ry0) c0640ne.f8398c;
        w30 w30Var = x30Var.f14219b;
        ry0Var.f11743c = new x30(w30Var);
        xn0 xn0Var = new xn0(mm0Var, im0Var);
        C0865t7 c0865t7 = new C0865t7();
        c0865t7.f12273b = c0980wb;
        c0865t7.f12276e = context;
        c0865t7.f12277f = xn0Var;
        c0865t7.f12272a = Tasks.call(rh0.f11519c, new CallableC0757qb(c0865t7, 3));
        ry0Var.f11742b = c0865t7;
        C0865t7 c0865t8 = (C0865t7) ry0Var.f11742b;
        int i2 = 0;
        iw2.m4272w(c0865t8, "grpcCallProvider not initialized yet", new Object[0]);
        ry0Var.f11744d = new ao0(c0980wb, mm0Var, im0Var, w30Var, pm0Var, c0865t8);
        x30 x30Var2 = (x30) ry0Var.f11743c;
        iw2.m4272w(x30Var2, "remoteSerializer not initialized yet", new Object[0]);
        ao0 ao0Var = (ao0) ry0Var.f11744d;
        iw2.m4272w(ao0Var, "firestoreChannel not initialized yet", new Object[0]);
        ry0Var.f11745e = new z30(c0980wb, x30Var2, ao0Var);
        ry0Var.f11746f = new C0097c8(context, 4);
        x30 x30Var3 = (x30) ((ry0) c0640ne.f8398c).f11743c;
        iw2.m4272w(x30Var3, "remoteSerializer not initialized yet", new Object[0]);
        C0777qv c0777qv = new C0777qv(x30Var3, 24);
        ((wm0) c0640ne.f8397b).getClass();
        sg1 sg1Var = new sg1(i2);
        Context context2 = (Context) o51Var.f8859b;
        x30 x30Var4 = (x30) o51Var.f8861d;
        ob2 ob2Var = new ob2(context2, x30Var4.f14220c, x30Var4.f14219b, c0777qv, sg1Var);
        c0640ne.f8399d = ob2Var;
        iw2.m4271v(!ob2Var.f8931h, "SQLitePersistence double-started!", new Object[0]);
        ob2Var.f8931h = true;
        int i3 = 2;
        try {
            ob2Var.f8930g = ob2Var.f8924a.getWritableDatabase();
            ub2 ub2Var = ob2Var.f8926c;
            s31 s31VarM5840g = ub2Var.f12726a.m5840g("SELECT highest_target_id, highest_listen_sequence_number, last_remote_snapshot_version_seconds, last_remote_snapshot_version_nanos, target_count FROM target_globals LIMIT 1");
            gb2 gb2Var = new gb2(ub2Var, i3);
            Cursor cursorM7194V = s31VarM5840g.m7194V();
            try {
                if (cursorM7194V.moveToFirst()) {
                    gb2Var.accept(cursorM7194V);
                    cursorM7194V.close();
                    z = true;
                } else {
                    cursorM7194V.close();
                    z = false;
                }
                iw2.m4271v(z, "Missing target_globals entry", new Object[0]);
                long j = ub2Var.f12729d;
                jb2 jb2Var = ob2Var.f8928e;
                jb2Var.getClass();
                C0326ev c0326ev = new C0326ev();
                c0326ev.f3677a = j;
                jb2Var.f6111b = c0326ev;
            } catch (Throwable th) {
                if (cursorM7194V == null) {
                    throw th;
                }
                try {
                    cursorM7194V.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (SQLiteDatabaseLockedException e) {
            C0933v1.m7863j("Failed to gain exclusive lock to the Cloud Firestore client's offline persistence. This generally means you are using Cloud Firestore from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing Cloud Firestore in your Application class. If you are intentionally using Cloud Firestore from multiple processes, you can only enable offline persistence (that is, call setPersistenceEnabled(true)) in one of them.", e);
        }
        ob2 ob2Var2 = (ob2) c0640ne.f8399d;
        iw2.m4272w(ob2Var2, "persistence not initialized yet", new Object[0]);
        ph2 ph2Var = new ph2(2);
        C1019xd c1019xd = new C1019xd();
        iw2.m4271v(ob2Var2.f8931h, "LocalStore was passed an unstarted persistence implementation", new Object[0]);
        c1019xd.f14349b = ob2Var2;
        c1019xd.f14355h = ph2Var;
        ub2 ub2Var2 = ob2Var2.f8926c;
        c1019xd.f14357j = ub2Var2;
        dv1 dv1Var = new dv1(0, ub2Var2.f12728c);
        dv1Var.f3199b += 2;
        c1019xd.f14359l = dv1Var;
        c1019xd.f14353f = ob2Var2.f8927d;
        ev1 ev1Var = new ev1(6);
        c1019xd.f14356i = ev1Var;
        c1019xd.f14358k = new SparseArray();
        c1019xd.f14348a = new HashMap();
        ob2Var2.m5839f().f6114e = ev1Var;
        c1019xd.m8536f(vv2Var);
        c0640ne.f8396a = c1019xd;
        ja2 ja2Var = new ja2(c0640ne, 25);
        C1019xd c1019xdM5607a = c0640ne.m5607a();
        z30 z30Var = (z30) ry0Var.f11745e;
        iw2.m4272w(z30Var, "datastore not initialized yet", new Object[0]);
        C0097c8 c0097c8 = (C0097c8) ry0Var.f11746f;
        iw2.m4272w(c0097c8, "connectivityMonitor not initialized yet", new Object[0]);
        c0640ne.f8401f = new na0(w30Var, ja2Var, c1019xdM5607a, z30Var, c0980wb, c0097c8);
        C1019xd c1019xdM5607a2 = c0640ne.m5607a();
        na0 na0Var = (na0) c0640ne.f8401f;
        iw2.m4272w(na0Var, "remoteStore not initialized yet", new Object[0]);
        c0640ne.f8400e = new pn2(c1019xdM5607a2, na0Var, vv2Var);
        c0640ne.f8402g = new rn1(c0640ne.m5608b());
        C1019xd c1019xd2 = (C1019xd) c0640ne.f8396a;
        ob2 ob2Var3 = (ob2) c1019xd2.f14349b;
        ob2Var3.getClass();
        z42 z42Var = new z42(ob2Var3);
        ((ob2) z42Var.f15249a).m5842i(new RunnableC0590m1(z42Var, 29), "build overlays");
        ob2 ob2Var4 = (ob2) c1019xd2.f14349b;
        ob2Var4.m5842i(new bf1(c1019xd2, i2), "Start IndexManager");
        ob2Var4.m5842i(new bf1(c1019xd2, i), "Start MutationQueue");
        ((na0) c0640ne.f8401f).m5586b();
        ob2 ob2Var5 = (ob2) c0640ne.f8399d;
        iw2.m4272w(ob2Var5, "persistence not initialized yet", new Object[0]);
        c0640ne.f8404i = new y90(ob2Var5.f8928e.f6113d, (C0980wb) o51Var.f8860c, c0640ne.m5607a());
        ob2 ob2Var6 = (ob2) c0640ne.f8399d;
        iw2.m4272w(ob2Var6, "persistence not initialized yet", new Object[0]);
        c0640ne.f8403h = new C0851sv(ob2Var6, (C0980wb) o51Var.f8860c, c0640ne.m5607a());
        iw2.m4272w((ob2) c0640ne.f8399d, "persistence not initialized yet", new Object[0]);
        this.f5650h = (cd2) c0640ne.f8404i;
        this.f5647e = c0640ne.m5607a();
        iw2.m4272w((na0) c0640ne.f8401f, "remoteStore not initialized yet", new Object[0]);
        this.f5648f = c0640ne.m5608b();
        rn1 rn1Var = (rn1) c0640ne.f8402g;
        iw2.m4272w(rn1Var, "eventManager not initialized yet", new Object[0]);
        this.f5649g = rn1Var;
        C0851sv c0851sv = (C0851sv) c0640ne.f8403h;
        if (((cd2) this.f5650h) != null) {
            ((wm0) c0640ne.f8397b).getClass();
            ((cd2) this.f5650h).start();
        }
        if (c0851sv != null) {
            ((te0) c0851sv.f12120b).start();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized my0 m4145b() {
        my0 my0Var;
        try {
            if (((String) this.f5644b) == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            x83 x83Var = (x83) this.f5649g;
            if (x83Var != null && ((b02) this.f5648f) == null) {
                this.f5648f = new b02(xx0.m8693w(x83Var.m1023e(), do0.f3088n));
            }
            synchronized (my0.f8103e) {
                try {
                    Context context = (Context) this.f5643a;
                    String str = (String) this.f5644b;
                    String str2 = (String) this.f5645c;
                    if (str == null) {
                        throw new IllegalArgumentException("keysetName cannot be null");
                    }
                    Context applicationContext = context.getApplicationContext();
                    SharedPreferences defaultSharedPreferences = str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0);
                    byte[] bArrM2920a0 = null;
                    try {
                        String string = defaultSharedPreferences.getString(str, null);
                        if (string != null) {
                            bArrM2920a0 = f40.m2920a0(string);
                        }
                        String str3 = (String) this.f5646d;
                        if (bArrM2920a0 == null) {
                            if (str3 != null) {
                                this.f5647e = m4146c();
                            }
                            b02 b02Var = (b02) this.f5648f;
                            if (b02Var == null) {
                                throw new GeneralSecurityException("cannot read or generate keyset");
                            }
                            sy2 sy2VarM7372F = sy2.m7372F(b02Var);
                            sy2 sy2Var = new sy2((Context) this.f5643a, (String) this.f5644b, (String) this.f5645c);
                            pn3 pn3Var = (pn3) this.f5647e;
                            try {
                                if (pn3Var != null) {
                                    wx0.m8374M(sy2VarM7372F, sy2Var, pn3Var, new byte[0]);
                                } else {
                                    try {
                                        sy2Var.m7377C(sy2VarM7372F.m7380H());
                                    } catch (GeneralSecurityException e) {
                                        throw new IOException("Cannot write keyset: key cannot be serialized", e);
                                    }
                                }
                                this.f5650h = z42.m9058u(sy2VarM7372F);
                            } catch (IOException e2) {
                                throw new GeneralSecurityException(e2);
                            }
                        } else if (str3 != null) {
                            this.f5650h = m4147d(bArrM2920a0);
                        } else {
                            this.f5650h = m4143e(bArrM2920a0);
                        }
                        my0Var = new my0(this);
                    } catch (ClassCastException | IllegalArgumentException unused) {
                        throw new CharConversionException("can't read keyset; the pref value " + str + " is not a valid hex string");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return my0Var;
    }

    /* JADX INFO: renamed from: c */
    public pn3 m4146c() throws KeyStoreException {
        Object obj = my0.f8103e;
        try {
            boolean zM6830b = qn3.m6830b((String) this.f5646d);
            try {
                return qn3.m6829a((String) this.f5646d);
            } catch (GeneralSecurityException | ProviderException e) {
                if (!zM6830b) {
                    throw new KeyStoreException(hl0.m3742g("the master key ", (String) this.f5646d, " exists but is unusable"), e);
                }
                Object obj2 = my0.f8103e;
                Log.w("my0", "cannot use Android Keystore, it'll be disabled", e);
                return null;
            }
        } catch (GeneralSecurityException | ProviderException e2) {
            Object obj3 = my0.f8103e;
            Log.w("my0", "cannot use Android Keystore, it'll be disabled", e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public z42 m4147d(byte[] bArr) {
        try {
            this.f5647e = qn3.m6829a((String) this.f5646d);
            try {
                return z42.m9058u(wx0.m8378Q(new z42(new ByteArrayInputStream(bArr)), (pn3) this.f5647e, new byte[0]));
            } catch (IOException | GeneralSecurityException e) {
                try {
                    return m4143e(bArr);
                } catch (IOException unused) {
                    throw e;
                }
            }
        } catch (GeneralSecurityException | ProviderException e2) {
            try {
                z42 z42VarM4143e = m4143e(bArr);
                Object obj = my0.f8103e;
                Log.w("my0", "cannot use Android Keystore, it'll be disabled", e2);
                return z42VarM4143e;
            } catch (IOException unused2) {
                throw e2;
            }
        }
    }

    public C0463il() {
        this.f5643a = null;
        this.f5644b = null;
        this.f5645c = null;
        this.f5646d = null;
        this.f5647e = null;
        this.f5648f = null;
        this.f5649g = null;
    }
}
