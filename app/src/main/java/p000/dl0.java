package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dl0 implements h20 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3035a;

    /* JADX INFO: renamed from: b */
    public final Comparable f3036b;

    /* JADX INFO: renamed from: c */
    public final Object f3037c;

    /* JADX INFO: renamed from: d */
    public Object f3038d;

    public /* synthetic */ dl0(Comparable comparable, Object obj, int i) {
        this.f3035a = i;
        this.f3036b = comparable;
        this.f3037c = obj;
    }

    /* JADX INFO: renamed from: b */
    public static dl0 m2277b(Context context, Uri uri, tq2 tq2Var) {
        return new dl0(uri, new if2(ComponentCallbacks2C0115a.m1489a(context).f1834c.m2866a().m5556e(), tq2Var, ComponentCallbacks2C0115a.m1489a(context).f1835d, context.getContentResolver()), 1);
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: a */
    public final Class mo249a() {
        switch (this.f3035a) {
            case 0:
                return ((el0) this.f3037c).mo2753a();
            default:
                return InputStream.class;
        }
    }

    @Override // p000.h20
    public final void cancel() {
        int i = this.f3035a;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: d */
    public final void mo250d() {
        switch (this.f3035a) {
            case 0:
                Object obj = this.f3038d;
                if (obj != null) {
                    try {
                        ((el0) this.f3037c).mo2754b(obj);
                    } catch (IOException unused) {
                        return;
                    }
                }
                break;
            default:
                InputStream inputStream = (InputStream) this.f3038d;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: e */
    public final void mo251e(oz1 oz1Var, g20 g20Var) throws Throwable {
        switch (this.f3035a) {
            case 0:
                try {
                    Object objMo2755t = ((el0) this.f3037c).mo2755t((File) this.f3036b);
                    this.f3038d = objMo2755t;
                    g20Var.mo878f(objMo2755t);
                } catch (FileNotFoundException e) {
                    Log.isLoggable("FileLoader", 3);
                    g20Var.mo877c(e);
                    return;
                }
                break;
            default:
                try {
                    InputStream inputStreamM2280h = m2280h();
                    this.f3038d = inputStreamM2280h;
                    g20Var.mo878f(inputStreamM2280h);
                } catch (FileNotFoundException e2) {
                    Log.isLoggable("MediaStoreThumbFetcher", 3);
                    g20Var.mo877c(e2);
                }
                break;
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: g */
    public final int mo252g() {
        switch (this.f3035a) {
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public InputStream m2280h() throws Throwable {
        Cursor cursorMo4428p;
        String string;
        File file;
        InputStream inputStreamOpenInputStream;
        int iM2567w;
        if2 if2Var = (if2) this.f3037c;
        ContentResolver contentResolver = (ContentResolver) if2Var.f5508d;
        Uri uri = (Uri) this.f3036b;
        Cursor cursor = null;
        inputStreamOpenInputStream = null;
        inputStreamOpenInputStream = null;
        InputStream inputStreamOpenInputStream2 = null;
        try {
            try {
                cursorMo4428p = ((tq2) if2Var.f5506b).mo4428p(uri);
                if (cursorMo4428p != null) {
                    try {
                        try {
                            if (cursorMo4428p.moveToFirst()) {
                                string = cursorMo4428p.getString(0);
                                cursorMo4428p.close();
                            }
                        } catch (SecurityException unused) {
                            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                Objects.toString(uri);
                            }
                            if (cursorMo4428p != null) {
                            }
                            string = null;
                            if (TextUtils.isEmpty(string)) {
                                inputStreamOpenInputStream = null;
                            } else {
                                file = new File(string);
                                if (file.exists()) {
                                    inputStreamOpenInputStream = null;
                                } else {
                                    inputStreamOpenInputStream = null;
                                }
                            }
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                    iM2567w = e20.m2567w((ArrayList) if2Var.f5509e, inputStreamOpenInputStream2, (cw1) if2Var.f5507c);
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                } catch (IOException | NullPointerException unused3) {
                                    if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                        Objects.toString(uri);
                                    }
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    iM2567w = -1;
                                }
                            } else {
                                iM2567w = -1;
                            }
                            if (iM2567w != -1) {
                                return new di0(inputStreamOpenInputStream, iM2567w);
                            }
                            return inputStreamOpenInputStream;
                        }
                        if (TextUtils.isEmpty(string)) {
                            inputStreamOpenInputStream = null;
                        } else {
                            file = new File(string);
                            if (file.exists() || 0 >= file.length()) {
                                inputStreamOpenInputStream = null;
                            } else {
                                Uri uriFromFile = Uri.fromFile(file);
                                try {
                                    inputStreamOpenInputStream = contentResolver.openInputStream(uriFromFile);
                                } catch (NullPointerException e) {
                                    throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e));
                                }
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                            iM2567w = e20.m2567w((ArrayList) if2Var.f5509e, inputStreamOpenInputStream2, (cw1) if2Var.f5507c);
                            if (inputStreamOpenInputStream2 != null) {
                                inputStreamOpenInputStream2.close();
                            }
                        } else {
                            iM2567w = -1;
                        }
                        if (iM2567w != -1) {
                            return new di0(inputStreamOpenInputStream, iM2567w);
                        }
                        return inputStreamOpenInputStream;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorMo4428p;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorMo4428p != null) {
                    cursorMo4428p.close();
                }
            } catch (SecurityException unused5) {
                cursorMo4428p = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                iM2567w = e20.m2567w((ArrayList) if2Var.f5509e, inputStreamOpenInputStream2, (cw1) if2Var.f5507c);
                if (inputStreamOpenInputStream2 != null) {
                    inputStreamOpenInputStream2.close();
                }
            } else {
                iM2567w = -1;
            }
            if (iM2567w != -1) {
                return new di0(inputStreamOpenInputStream, iM2567w);
            }
            return inputStreamOpenInputStream;
        } catch (Throwable th3) {
            if (inputStreamOpenInputStream2 != null) {
                try {
                    inputStreamOpenInputStream2.close();
                } catch (IOException unused6) {
                }
            }
            throw th3;
        }
        string = null;
        if (TextUtils.isEmpty(string)) {
            inputStreamOpenInputStream = null;
        } else {
            file = new File(string);
            if (file.exists()) {
                inputStreamOpenInputStream = null;
            } else {
                inputStreamOpenInputStream = null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m2278c() {
    }

    /* JADX INFO: renamed from: f */
    private final void m2279f() {
    }
}
