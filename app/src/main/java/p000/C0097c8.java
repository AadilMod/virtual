package p000;

import android.R;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ImageDecoder;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Looper;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.ActionMode;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.ServiceConnectionC0246b;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: c8 */
/* JADX INFO: loaded from: classes.dex */
public class C0097c8 implements p82, InterfaceC0700ot {

    /* JADX INFO: renamed from: d */
    public static final int[] f1595d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: e */
    public static final Object f1596e = new Object();

    /* JADX INFO: renamed from: f */
    public static ServiceConnectionC0246b f1597f;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1598a;

    /* JADX INFO: renamed from: b */
    public Object f1599b;

    /* JADX INFO: renamed from: c */
    public Object f1600c;

    public C0097c8(Context context, int i) {
        this.f1598a = i;
        switch (i) {
            case 4:
                this.f1600c = new ArrayList();
                int i2 = 1;
                iw2.m4271v(context != null, "Context must be non-null", new Object[0]);
                this.f1599b = context;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                Application application = (Application) context.getApplicationContext();
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                application.registerActivityLifecycleCallbacks(new C0483j5(this, atomicBoolean));
                application.registerComponentCallbacks(new ComponentCallbacks2C0520k5(atomicBoolean));
                if (connectivityManager == null) {
                    context.registerReceiver(new C0557l5(this), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                } else {
                    connectivityManager.registerDefaultNetworkCallback(new C0300e5(this, i2));
                }
                break;
            default:
                this.f1599b = context;
                this.f1600c = new vz1();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static C0097c8 m1319c(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new C0097c8(24, channel, fileLockLock);
                } catch (IOException e) {
                    e = e;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e2) {
                    e = e2;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                } catch (OverlappingFileLockException e3) {
                    e = e3;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e4) {
                e = e4;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e5) {
            e = e5;
            channel = null;
            fileLockLock = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Task m1320d(Context context, Intent intent, boolean z) {
        ServiceConnectionC0246b serviceConnectionC0246b;
        Log.isLoggable("FirebaseMessaging", 3);
        synchronized (f1596e) {
            try {
                if (f1597f == null) {
                    f1597f = new ServiceConnectionC0246b(context);
                }
                serviceConnectionC0246b = f1597f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            return serviceConnectionC0246b.m1758b(intent).continueWith(new vz1(), new C0933v1(28));
        }
        if (if2.m4022N().m4045U(context)) {
            synchronized (gf2.f4467e) {
                try {
                    gf2.m3353b(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        gf2.f4468f.m2154a();
                    }
                    serviceConnectionC0246b.m1758b(intent).addOnCompleteListener(new ij1(intent, 17));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            serviceConnectionC0246b.m1758b(intent);
        }
        return Tasks.forResult(-1);
    }

    /* JADX INFO: renamed from: h */
    public static C0937v5 m1321h(ImageDecoder.Source source, int i, int i2, xu1 xu1Var) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new n50(i, i2, xu1Var));
        if (AbstractC0258d.m2139x(drawableDecodeDrawable)) {
            return new C0937v5(AbstractC0258d.m2123h(drawableDecodeDrawable), 0);
        }
        xv2.m8665h(drawableDecodeDrawable, "Received unexpected drawable type for animated image, failing: ");
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static void m1322v(rr1 rr1Var, C0289dv c0289dv) {
        if (!rr1Var.mo1773j()) {
            if (rr1Var.isEmpty()) {
                pt1.m6581o("Can't calculate hash on empty node!");
                return;
            } else if (rr1Var instanceof C0247cp) {
                ((C0247cp) rr1Var).m1767d(new C0253cv(c0289dv), true);
                return;
            } else {
                qm0.m6794d(rr1Var, "Expected children node, but got: ");
                return;
            }
        }
        c0289dv.m2398c();
        c0289dv.f3188c = c0289dv.f3189d;
        c0289dv.f3186a.append(((lb1) rr1Var).mo1772i(2));
        c0289dv.f3190e = true;
        C0326ev c0326ev = c0289dv.f3193h;
        c0326ev.getClass();
        if (c0289dv.f3186a.length() > c0326ev.f3677a) {
            if (c0289dv.m2396a(c0289dv.f3189d).isEmpty() || !c0289dv.m2396a(c0289dv.f3189d).m4225u().equals(C1067yo.f15062d)) {
                c0289dv.m2397b();
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public void m1323A(ii3 ii3Var, Object obj) {
        m1330f(1).put(ii3Var, obj);
    }

    /* JADX INFO: renamed from: B */
    public void m1324B(boolean z) {
        ze0 ze0Var = (ze0) ((C0097c8) ((C0777qv) this.f1600c).f11180b).f1600c;
        if (ze0Var.f15417c != z) {
            if (ze0Var.f15416b != null) {
                je0 je0VarM4466a = je0.m4466a();
                ye0 ye0Var = ze0Var.f15416b;
                je0VarM4466a.getClass();
                by0.m1241f(ye0Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = je0VarM4466a.f6154a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    je0VarM4466a.f6155b.remove(ye0Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            ze0Var.f15417c = z;
            if (z) {
                ze0.m9137a(ze0Var.f15415a, je0.m4466a().m4467b());
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public void m1325C(int i, int i2, int i3, int i4) {
        AbstractC0693om abstractC0693om = (AbstractC0693om) this.f1600c;
        abstractC0693om.f9852d.set(i, i2, i3, i4);
        Rect rect = abstractC0693om.f9851c;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    /* JADX INFO: renamed from: D */
    public Drawable m1326D(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.f1600c) == null) {
                this.f1600c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = m1326D(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: a */
    public void mo1327a() {
        ((InterfaceC0700ot) this.f1600c).mo1327a();
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: b */
    public void mo1328b(ra0 ra0Var) {
        ua0.m7667q((C0435ht) this.f1599b, ra0Var);
    }

    /* JADX INFO: renamed from: e */
    public C0490jc m1329e() {
        if (((IdentityHashMap) this.f1600c) != null) {
            this.f1599b = new C0490jc((IdentityHashMap) this.f1600c);
            this.f1600c = null;
        }
        return (C0490jc) this.f1599b;
    }

    /* JADX INFO: renamed from: f */
    public IdentityHashMap m1330f(int i) {
        if (((IdentityHashMap) this.f1600c) == null) {
            IdentityHashMap identityHashMap = new IdentityHashMap(((C0490jc) this.f1599b).f6118a.size() + i);
            this.f1600c = identityHashMap;
            identityHashMap.putAll(((C0490jc) this.f1599b).f6118a);
            this.f1599b = null;
        }
        return (IdentityHashMap) this.f1600c;
    }

    @Override // p000.qf0
    /* JADX INFO: renamed from: g */
    public boolean mo1331g(Object obj, File file, xu1 xu1Var) {
        return ((C0424hi) this.f1600c).mo1331g(new C0570li((InterfaceC0533ki) this.f1599b, ((BitmapDrawable) ((j82) obj).get()).getBitmap()), file, xu1Var);
    }

    /* JADX INFO: renamed from: i */
    public Boolean m1332i(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return null;
        }
        View.OnClickListener onClickListener = (View.OnClickListener) this.f1600c;
        if (onClickListener == null) {
            return Boolean.FALSE;
        }
        onClickListener.onClick((ViewGroup) this.f1599b);
        return Boolean.TRUE;
    }

    @Override // p000.p82
    /* JADX INFO: renamed from: j */
    public int mo1333j(xu1 xu1Var) {
        return 2;
    }

    /* JADX INFO: renamed from: k */
    public KeyListener m1334k(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C0097c8) ((C0777qv) this.f1600c).f11180b).getClass();
        if (keyListener instanceof se0) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new se0(keyListener);
    }

    /* JADX INFO: renamed from: l */
    public boolean m1335l() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ApplicationInfo applicationInfo2;
        Bundle bundle2;
        z42 z42Var = (z42) this.f1599b;
        hm0 hm0Var = (hm0) z42Var.f15249a;
        hm0Var.m3763b();
        boolean zContains = ((Application) hm0Var.f5066a).getSharedPreferences("com.google.firebase.inappmessaging", 0).contains("auto_init");
        hm0 hm0Var2 = (hm0) z42Var.f15249a;
        if (!zContains) {
            hm0Var2.m3763b();
            Application application = (Application) hm0Var2.f5066a;
            try {
                PackageManager packageManager = application.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(application.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_inapp_messaging_auto_data_collection_enabled")) {
                    hm0Var2.m3763b();
                    Application application2 = (Application) hm0Var2.f5066a;
                    try {
                        PackageManager packageManager2 = application2.getPackageManager();
                        if (packageManager2 != null && (applicationInfo2 = packageManager2.getApplicationInfo(application2.getPackageName(), 128)) != null && (bundle2 = applicationInfo2.metaData) != null && bundle2.containsKey("firebase_inapp_messaging_auto_data_collection_enabled")) {
                            return applicationInfo2.metaData.getBoolean("firebase_inapp_messaging_auto_data_collection_enabled");
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
            return ((AtomicBoolean) this.f1600c).get();
        }
        hm0Var2.m3763b();
        SharedPreferences sharedPreferences = ((Application) hm0Var2.f5066a).getSharedPreferences("com.google.firebase.inappmessaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return sharedPreferences.getBoolean("auto_init", true);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public boolean m1336m() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) this.f1599b).getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: n */
    public void mo1337n(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.f1598a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f1599b;
                s31 s31VarM7171L = s31.m7171L(absSeekBar.getContext(), attributeSet, f1595d, i);
                Drawable drawableM7213x = s31VarM7171L.m7213x(0);
                if (drawableM7213x != null) {
                    if (drawableM7213x instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableM7213x;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableM1326D = m1326D(animationDrawable.getFrame(i2), true);
                            drawableM1326D.setLevel(10000);
                            animationDrawable2.addFrame(drawableM1326D, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableM7213x = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableM7213x);
                }
                Drawable drawableM7213x2 = s31VarM7171L.m7213x(1);
                if (drawableM7213x2 != null) {
                    absSeekBar.setProgressDrawable(m1326D(drawableM7213x2, false));
                }
                s31VarM7171L.m7189Q();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f1599b).getContext().obtainStyledAttributes(attributeSet, k32.f6513i, i, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    m1324B(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    /* JADX INFO: renamed from: o */
    public pe0 m1338o(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        C0777qv c0777qv = (C0777qv) this.f1600c;
        if (inputConnection == null) {
            c0777qv.getClass();
            inputConnection2 = null;
        } else {
            C0097c8 c0097c8 = (C0097c8) c0777qv.f11180b;
            c0097c8.getClass();
            if (!(inputConnection instanceof pe0)) {
                inputConnection = new pe0(editorInfo, inputConnection, (EditText) c0097c8.f1599b);
            }
            inputConnection2 = inputConnection;
        }
        return (pe0) inputConnection2;
    }

    @Override // p000.InterfaceC0700ot
    public void onError(Throwable th) {
        ((InterfaceC0700ot) this.f1600c).onError(th);
    }

    /* JADX INFO: renamed from: p */
    public void m1339p(AbstractC0861t3 abstractC0861t3) {
        if2 if2Var = (if2) this.f1599b;
        ((ActionMode.Callback) if2Var.f5506b).onDestroyActionMode(if2Var.m4029B(abstractC0861t3));
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) this.f1600c;
        if (layoutInflaterFactory2C0752q7.f10741B != null) {
            layoutInflaterFactory2C0752q7.f10780r.getDecorView().removeCallbacks(layoutInflaterFactory2C0752q7.f10742C);
        }
        if (layoutInflaterFactory2C0752q7.f10740A != null) {
            e03 e03Var = layoutInflaterFactory2C0752q7.f10743D;
            if (e03Var != null) {
                e03Var.m2489b();
            }
            e03 e03VarM3201a = fz2.m3201a(layoutInflaterFactory2C0752q7.f10740A);
            e03VarM3201a.m2488a(0.0f);
            layoutInflaterFactory2C0752q7.f10743D = e03VarM3201a;
            e03VarM3201a.m2491d(new C0522k7(this, 2));
        }
        layoutInflaterFactory2C0752q7.f10788z = null;
        ViewGroup viewGroup = layoutInflaterFactory2C0752q7.f10746G;
        WeakHashMap weakHashMap = fz2.f4305a;
        viewGroup.requestApplyInsets();
        layoutInflaterFactory2C0752q7.m6668G();
    }

    /* JADX INFO: renamed from: q */
    public boolean m1340q(AbstractC0861t3 abstractC0861t3, Menu menu) {
        ViewGroup viewGroup = ((LayoutInflaterFactory2C0752q7) this.f1600c).f10746G;
        WeakHashMap weakHashMap = fz2.f4305a;
        viewGroup.requestApplyInsets();
        if2 if2Var = (if2) this.f1599b;
        ActionMode.Callback callback = (ActionMode.Callback) if2Var.f5506b;
        wm2 wm2VarM4029B = if2Var.m4029B(abstractC0861t3);
        ah2 ah2Var = (ah2) if2Var.f5509e;
        Menu vl1Var = (Menu) ah2Var.get(menu);
        if (vl1Var == null) {
            vl1Var = new vl1((Context) if2Var.f5507c, (el1) menu);
            ah2Var.put(menu, vl1Var);
        }
        return callback.onPrepareActionMode(wm2VarM4029B, vl1Var);
    }

    /* JADX INFO: renamed from: r */
    public void m1341r(String str) {
        ((ScheduledExecutorService) this.f1599b).execute(new RunnableC0439hx((InterfaceC1074yv) this.f1600c, str, 0));
    }

    /* JADX INFO: renamed from: s */
    public void m1342s(jr0 jr0Var) {
        ExecutorC0674ob executorC0674ob = (ExecutorC0674ob) this.f1600c;
        s82 s82Var = (s82) this.f1599b;
        int i = jr0Var.f6378b;
        if (i != 0) {
            executorC0674ob.execute(new RunnableC0627n1(i, s82Var, 1));
        } else {
            executorC0674ob.execute(new RunnableC0592m3(8, s82Var, jr0Var.f6377a, false));
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0109 A[Catch: IOException -> 0x0091, XmlPullParserException -> 0x0094, TryCatch #2 {IOException -> 0x0091, XmlPullParserException -> 0x0094, blocks: (B:20:0x0062, B:97:0x0209, B:28:0x0074, B:29:0x0082, B:31:0x0087, B:38:0x0097, B:46:0x00b1, B:41:0x00a0, B:44:0x00a9, B:47:0x00bf, B:51:0x00ce, B:53:0x00d6, B:54:0x00e0, B:63:0x0109, B:64:0x0110, B:65:0x0128, B:57:0x00e9, B:59:0x00f1, B:60:0x00ff, B:66:0x0129, B:68:0x0131, B:69:0x013f, B:72:0x0149, B:73:0x0154, B:74:0x016c, B:75:0x016d, B:78:0x0177, B:79:0x0182, B:80:0x019a, B:81:0x019b, B:83:0x01a3, B:84:0x01ac, B:87:0x01b6, B:88:0x01c0, B:89:0x01d8, B:90:0x01d9, B:93:0x01e3, B:94:0x01ed, B:95:0x0205, B:96:0x0206), top: B:105:0x0062 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: t */
    public void m1343t(Context context, XmlResourceParser xmlResourceParser) {
        C0927uw c0927uw = new C0927uw();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlResourceParser.getAttributeName(i);
            String attributeValue = xmlResourceParser.getAttributeValue(i);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    int eventType = xmlResourceParser.getEventType();
                    C0740pw c0740pwM7819c = null;
                    while (eventType != 1) {
                        if (eventType == 0) {
                            xmlResourceParser.getName();
                        } else if (eventType == 2) {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    if (name.equals("Layout")) {
                                        if (c0740pwM7819c == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        c0740pwM7819c.f10534d.m6872a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        if (c0740pwM7819c == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        c0740pwM7819c.f10533c.m7096a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1962203927:
                                    if (name.equals("ConstraintOverride")) {
                                        c0740pwM7819c = C0927uw.m7819c(context, Xml.asAttributeSet(xmlResourceParser), true);
                                    }
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        if (c0740pwM7819c == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        c0740pwM7819c.f10532b.m7368a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        if (c0740pwM7819c == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        c0740pwM7819c.f10535e.m7603a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        c0740pwM7819c = C0927uw.m7819c(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        c0740pwM7819c.f10534d.f11213a = true;
                                    }
                                    break;
                                case 366511058:
                                    if (name.equals("CustomMethod")) {
                                        if (c0740pwM7819c != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        C0473iw.m4216a(context, xmlResourceParser, c0740pwM7819c.f10536f);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        c0740pwM7819c = C0927uw.m7819c(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        c0740pwM7819c.f10534d.f11228h0 = 1;
                                    }
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        if (c0740pwM7819c != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        C0473iw.m4216a(context, xmlResourceParser, c0740pwM7819c.f10536f);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        c0740pwM7819c = C0927uw.m7819c(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    }
                                    break;
                            }
                        } else if (eventType == 3) {
                            String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        c0927uw.f13020c.put(Integer.valueOf(c0740pwM7819c.f10531a), c0740pwM7819c);
                                        c0740pwM7819c = null;
                                    }
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        c0927uw.f13020c.put(Integer.valueOf(c0740pwM7819c.f10531a), c0740pwM7819c);
                                        c0740pwM7819c = null;
                                    }
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        c0927uw.f13020c.put(Integer.valueOf(c0740pwM7819c.f10531a), c0740pwM7819c);
                                        c0740pwM7819c = null;
                                    }
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        ((SparseArray) this.f1600c).put(identifier, c0927uw);
                                        return;
                                    }
                                    break;
                                    break;
                                default:
                                    break;
                            }
                        }
                        eventType = xmlResourceParser.next();
                    }
                } catch (IOException e) {
                    Log.e("ConstraintSet", "Error parsing XML resource", e);
                } catch (XmlPullParserException e2) {
                    Log.e("ConstraintSet", "Error parsing XML resource", e2);
                }
                ((SparseArray) this.f1600c).put(identifier, c0927uw);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public Task m1344u(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        int i = 0;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.f1599b;
        vz1 vz1Var = (vz1) this.f1600c;
        boolean z = e20.m2509B() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? Tasks.call(vz1Var, new pj0(i, context, intent)).continueWithTask(vz1Var, new qj0(context, intent, z2)) : m1320d(context, intent, z2);
    }

    /* JADX INFO: renamed from: w */
    public void m1345w(boolean z) {
        synchronized (((ArrayList) this.f1600c)) {
            try {
                ArrayList arrayList = (ArrayList) this.f1600c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((InterfaceC1075yw) obj).accept(z ? EnumC0048aw.f1022b : EnumC0048aw.f1021a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m1346x() {
        xx0.m8677e(1, "AndroidConnectivityMonitor", "App has entered the foreground.", new Object[0]);
        if (m1336m()) {
            m1345w(true);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m1347y(String str) {
        u90 u90Var;
        synchronized (this) {
            try {
                u90Var = (u90) ((HashMap) this.f1599b).get(str);
                f40.m2929f(u90Var, "Argument must not be null");
                int i = u90Var.f12707b;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + u90Var.f12707b);
                }
                int i2 = i - 1;
                u90Var.f12707b = i2;
                if (i2 == 0) {
                    u90 u90Var2 = (u90) ((HashMap) this.f1599b).remove(str);
                    if (!u90Var2.equals(u90Var)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + u90Var + ", but actually removed: " + u90Var2 + ", safeKey: " + str);
                    }
                    v90 v90Var = (v90) this.f1600c;
                    synchronized (v90Var.f13208a) {
                        try {
                            if (v90Var.f13208a.size() < 10) {
                                v90Var.f13208a.offer(u90Var2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        u90Var.f12706a.unlock();
    }

    /* JADX INFO: renamed from: z */
    public void m1348z() {
        try {
            ((FileLock) this.f1600c).release();
            ((FileChannel) this.f1599b).close();
        } catch (IOException e) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
        }
    }

    public /* synthetic */ C0097c8(int i, Object obj, boolean z) {
        this.f1598a = i;
        this.f1600c = obj;
    }

    public /* synthetic */ C0097c8(int i, boolean z) {
        this.f1598a = i;
    }

    public /* synthetic */ C0097c8(Object obj, int i) {
        this.f1598a = i;
        this.f1599b = obj;
    }

    public C0097c8(String str, AbstractC0449i6 abstractC0449i6, vg3 vg3Var) {
        this.f1598a = 9;
        this.f1600c = str;
        this.f1599b = abstractC0449i6;
    }

    public C0097c8(List list, List list2) {
        this.f1598a = 20;
        if (list.size() == list2.size() - 1) {
            this.f1599b = list;
            this.f1600c = list2;
        } else {
            pt1.m6581o("Number of posts need to be n-1 for n hashes in CompoundHash");
            throw null;
        }
    }

    public C0097c8(vu1 vu1Var, km2 km2Var) {
        this.f1598a = 13;
        j12 j12Var = new j12();
        j12Var.f5934a = vu1Var;
        vu1Var.m8043a(new ij1(j12Var, 3));
        this.f1599b = j12Var;
        this.f1600c = km2Var;
    }

    public C0097c8(EditText editText, int i) {
        this.f1598a = i;
        switch (i) {
            case 29:
                this.f1599b = editText;
                ze0 ze0Var = new ze0(editText);
                this.f1600c = ze0Var;
                editText.addTextChangedListener(ze0Var);
                if (ne0.f8406b == null) {
                    synchronized (ne0.f8405a) {
                        try {
                            if (ne0.f8406b == null) {
                                ne0 ne0Var = new ne0();
                                try {
                                    ne0.f8407c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, ne0.class.getClassLoader());
                                    break;
                                } catch (Throwable unused) {
                                }
                                ne0.f8406b = ne0Var;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                editText.setEditableFactory(ne0.f8406b);
                return;
            default:
                this.f1599b = editText;
                this.f1600c = new C0777qv(editText);
                return;
        }
    }

    public C0097c8(hm0 hm0Var) {
        this.f1598a = 5;
        new HashSet();
        this.f1600c = hm0Var;
        if (hm0Var != null) {
            hm0Var.m3763b();
            this.f1599b = hm0Var.f5066a;
        } else {
            Log.e("FirebaseDatabase", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            Log.e("FirebaseDatabase", "ERROR: You must call FirebaseApp.initializeApp() before using Firebase Database.");
            Log.e("FirebaseDatabase", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            pt1.m6575i("You need to call FirebaseApp.initializeApp() before using Firebase Database.");
            throw null;
        }
    }

    public /* synthetic */ C0097c8(int i, Object obj, Object obj2) {
        this.f1598a = i;
        this.f1599b = obj;
        this.f1600c = obj2;
    }

    public C0097c8(int i) {
        this.f1598a = i;
        switch (i) {
            case 28:
                this.f1599b = new HashMap();
                this.f1600c = new v90(0);
                break;
            default:
                this.f1599b = Choreographer.getInstance();
                this.f1600c = Looper.myLooper();
                break;
        }
    }

    public C0097c8(LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7, if2 if2Var) {
        this.f1598a = 10;
        this.f1600c = layoutInflaterFactory2C0752q7;
        this.f1599b = if2Var;
    }
}
