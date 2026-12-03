package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: mx */
/* JADX INFO: loaded from: classes.dex */
public final class C0622mx extends ContextWrapper {

    /* JADX INFO: renamed from: f */
    public static Configuration f8080f;

    /* JADX INFO: renamed from: a */
    public int f8081a;

    /* JADX INFO: renamed from: b */
    public Resources.Theme f8082b;

    /* JADX INFO: renamed from: c */
    public LayoutInflater f8083c;

    /* JADX INFO: renamed from: d */
    public Configuration f8084d;

    /* JADX INFO: renamed from: e */
    public Resources f8085e;

    public C0622mx(Context context, int i) {
        super(context);
        this.f8081a = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m5476a(Configuration configuration) {
        if (this.f8085e != null) {
            C0933v1.m7860g("getResources() or getAssets() has already been called");
        } else if (this.f8084d == null) {
            this.f8084d = new Configuration(configuration);
        } else {
            C0933v1.m7860g("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX INFO: renamed from: b */
    public final void m5477b() {
        if (this.f8082b == null) {
            this.f8082b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f8082b.setTo(theme);
            }
        }
        this.f8082b.applyStyle(this.f8081a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f8085e == null) {
            Configuration configuration = this.f8084d;
            if (configuration == null) {
                this.f8085e = super.getResources();
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (f8080f == null) {
                        Configuration configuration2 = new Configuration();
                        configuration2.fontScale = 0.0f;
                        f8080f = configuration2;
                    }
                    if (configuration.equals(f8080f)) {
                        this.f8085e = super.getResources();
                    }
                }
                this.f8085e = createConfigurationContext(this.f8084d).getResources();
            }
        }
        return this.f8085e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f8083c == null) {
            this.f8083c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f8083c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f8082b;
        if (theme != null) {
            return theme;
        }
        if (this.f8081a == 0) {
            this.f8081a = R.style.Theme_AppCompat_Light;
        }
        m5477b();
        return this.f8082b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        if (this.f8081a != i) {
            this.f8081a = i;
            m5477b();
        }
    }
}
