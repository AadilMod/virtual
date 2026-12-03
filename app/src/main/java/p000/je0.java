package p000;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class je0 {

    /* JADX INFO: renamed from: j */
    public static final Object f6152j = new Object();

    /* JADX INFO: renamed from: k */
    public static volatile je0 f6153k;

    /* JADX INFO: renamed from: a */
    public final ReentrantReadWriteLock f6154a;

    /* JADX INFO: renamed from: b */
    public final C1016xa f6155b;

    /* JADX INFO: renamed from: c */
    public volatile int f6156c;

    /* JADX INFO: renamed from: d */
    public final Handler f6157d;

    /* JADX INFO: renamed from: e */
    public final fe0 f6158e;

    /* JADX INFO: renamed from: f */
    public final ie0 f6159f;

    /* JADX INFO: renamed from: g */
    public final vg3 f6160g;

    /* JADX INFO: renamed from: h */
    public final int f6161h;

    /* JADX INFO: renamed from: i */
    public final u40 f6162i;

    public je0(gr0 gr0Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f6154a = reentrantReadWriteLock;
        this.f6156c = 3;
        ie0 ie0Var = (ie0) gr0Var.f4455b;
        this.f6159f = ie0Var;
        int i = gr0Var.f4454a;
        this.f6161h = i;
        this.f6162i = (u40) gr0Var.f4456c;
        this.f6157d = new Handler(Looper.getMainLooper());
        this.f6155b = new C1016xa(0);
        this.f6160g = new vg3(17);
        fe0 fe0Var = new fe0(this);
        this.f6158e = fe0Var;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.f6156c = 0;
            } catch (Throwable th) {
                this.f6154a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m4467b() == 0) {
            try {
                ie0Var.mo3136d(new ee0(fe0Var));
            } catch (Throwable th2) {
                m4469d(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static je0 m4466a() {
        je0 je0Var;
        synchronized (f6152j) {
            try {
                je0Var = f6153k;
                if (!(je0Var != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return je0Var;
    }

    /* JADX INFO: renamed from: b */
    public final int m4467b() {
        this.f6154a.readLock().lock();
        try {
            return this.f6156c;
        } finally {
            this.f6154a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4468c() {
        if (!(this.f6161h == 1)) {
            C0933v1.m7860g("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (m4467b() == 1) {
            return;
        }
        this.f6154a.writeLock().lock();
        try {
            if (this.f6156c == 0) {
                this.f6154a.writeLock().unlock();
                return;
            }
            this.f6156c = 0;
            this.f6154a.writeLock().unlock();
            fe0 fe0Var = this.f6158e;
            je0 je0Var = fe0Var.f3902a;
            try {
                je0Var.f6159f.mo3136d(new ee0(fe0Var));
            } catch (Throwable th) {
                je0Var.m4469d(th);
            }
        } catch (Throwable th2) {
            this.f6154a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4469d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f6154a.writeLock().lock();
        try {
            this.f6156c = 2;
            arrayList.addAll(this.f6155b);
            this.f6155b.clear();
            this.f6154a.writeLock().unlock();
            this.f6157d.post(new RunnableC0627n1(arrayList, this.f6156c, th));
        } catch (Throwable th2) {
            this.f6154a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0097 A[Catch: all -> 0x0079, TryCatch #2 {all -> 0x0079, blocks: (B:35:0x0051, B:38:0x0056, B:40:0x005a, B:42:0x0067, B:49:0x0086, B:51:0x0090, B:53:0x0093, B:55:0x0097, B:57:0x00a7, B:58:0x00aa), top: B:106:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7 A[Catch: all -> 0x0079, TryCatch #2 {all -> 0x0079, blocks: (B:35:0x0051, B:38:0x0056, B:40:0x005a, B:42:0x0067, B:49:0x0086, B:51:0x0090, B:53:0x0093, B:55:0x0097, B:57:0x00a7, B:58:0x00aa), top: B:106:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fb  */
    /* JADX INFO: renamed from: e */
    public final CharSequence m4470e(CharSequence charSequence, int i, int i2) throws Throwable {
        Throwable th;
        CharSequence charSequence2;
        int i3;
        int i4;
        ut2[] ut2VarArr;
        int i5;
        int spanStart;
        int i6 = 0;
        pu2 pu2Var = null;
        if (!(m4467b() == 1)) {
            C0933v1.m7860g("Not initialized yet");
            return null;
        }
        if (i < 0) {
            pt1.m6581o("start cannot be negative");
            return null;
        }
        if (i2 < 0) {
            pt1.m6581o("end cannot be negative");
            return null;
        }
        if (!(i <= i2)) {
            pt1.m6581o("start should be <= than end");
            return null;
        }
        if (charSequence == null) {
            return null;
        }
        if (!(i <= charSequence.length())) {
            pt1.m6581o("start should be < than charSequence length");
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            pt1.m6581o("end should be < than charSequence length");
            return null;
        }
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        o51 o51Var = this.f6158e.f3903b;
        o51Var.getClass();
        boolean z = charSequence instanceof ri2;
        if (z) {
            ((ri2) charSequence).m7007a();
        }
        if (z) {
            pu2Var = new pu2((Spannable) charSequence);
            if (pu2Var != null) {
                for (ut2 ut2Var : ut2VarArr) {
                    spanStart = pu2Var.f10514b.getSpanStart(ut2Var);
                    int spanEnd = pu2Var.f10514b.getSpanEnd(ut2Var);
                    if (spanStart != i2) {
                        pu2Var.removeSpan(ut2Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd, i2);
                }
            }
            i3 = i;
            i4 = i2;
            if (i3 != i4) {
                charSequence2 = charSequence;
                if (!z) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z) {
                    return charSequence2;
                }
            }
            ((ri2) charSequence2).m7008b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    pu2Var = new pu2((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z) {
                        throw th;
                    }
                    ((ri2) charSequence2).m7008b();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, ut2.class) <= i2) {
                pu2Var = new pu2();
                pu2Var.f10513a = false;
                pu2Var.f10514b = new SpannableString(charSequence);
            }
            if (pu2Var != null && (ut2VarArr = (ut2[]) pu2Var.f10514b.getSpans(i, i2, ut2.class)) != null && ut2VarArr.length > 0) {
                while (i5 < r2) {
                    spanStart = pu2Var.f10514b.getSpanStart(ut2Var);
                    int spanEnd2 = pu2Var.f10514b.getSpanEnd(ut2Var);
                    if (spanStart != i2) {
                        pu2Var.removeSpan(ut2Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd2, i2);
                }
            }
            i3 = i;
            i4 = i2;
            if (i3 != i4 || i3 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z) {
                    return charSequence2;
                }
            } else {
                try {
                    charSequence2 = charSequence;
                    try {
                        pu2 pu2Var2 = (pu2) o51Var.m5781M(charSequence2, i3, i4, Integer.MAX_VALUE, false, new te0(i6, pu2Var, (vg3) o51Var.f8859b));
                        if (pu2Var2 != null) {
                            Spannable spannable = pu2Var2.f10514b;
                            if (z) {
                                ((ri2) charSequence2).m7008b();
                            }
                            return spannable;
                        }
                        if (!z) {
                            return charSequence2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        if (!z) {
                            throw th;
                        }
                        ((ri2) charSequence2).m7008b();
                        throw th;
                    }
                } catch (Throwable th4) {
                    charSequence2 = charSequence;
                    th = th4;
                }
            }
            ((ri2) charSequence2).m7008b();
            return charSequence2;
        } catch (Throwable th5) {
            th = th5;
            charSequence2 = charSequence;
        }
        if (!z) {
            throw th;
        }
        ((ri2) charSequence2).m7008b();
        throw th;
    }

    /* JADX INFO: renamed from: f */
    public final void m4471f(he0 he0Var) {
        by0.m1241f(he0Var, "initCallback cannot be null");
        this.f6154a.writeLock().lock();
        try {
            if (this.f6156c == 1 || this.f6156c == 2) {
                this.f6157d.post(new RunnableC0627n1(Arrays.asList(he0Var), this.f6156c, (Throwable) null));
            } else {
                this.f6155b.add(he0Var);
            }
        } finally {
            this.f6154a.writeLock().unlock();
        }
    }
}
