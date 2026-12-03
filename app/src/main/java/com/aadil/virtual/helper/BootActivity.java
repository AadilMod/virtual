package com.aadil.virtual.helper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import p000.C0561l9;
import p000.C0987wi;
import p000.C1024xi;
import p000.ViewOnClickListenerC1061yi;
import p000.al2;
import p000.by0;
import p000.mb1;

/* JADX INFO: loaded from: classes.dex */
public final class BootActivity extends Activity {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f1811d = 0;

    /* JADX INFO: renamed from: a */
    public TextView f1812a;

    /* JADX INFO: renamed from: b */
    public ProgressBar f1813b;

    /* JADX INFO: renamed from: c */
    public Button f1814c;

    /* JADX INFO: renamed from: a */
    public final void m1465a() {
        Button button = this.f1814c;
        if (button == null) {
            mb1.m5284A("retry");
            throw null;
        }
        button.setVisibility(8);
        ProgressBar progressBar = this.f1813b;
        if (progressBar == null) {
            mb1.m5284A("bar");
            throw null;
        }
        progressBar.setVisibility(0);
        Context applicationContext = getApplicationContext();
        RemoteLib remoteLib = RemoteLib.INSTANCE;
        applicationContext.getClass();
        if (!remoteLib.restartLoopDetected(applicationContext)) {
            by0.m1226A("engine-sync", new C0561l9(1, applicationContext, this), 23);
            return;
        }
        TextView textView = this.f1812a;
        if (textView == null) {
            mb1.m5284A("status");
            throw null;
        }
        String installError = remoteLib.getInstallError();
        if (al2.m260O(installError)) {
            installError = "files missing after restart";
        }
        textView.setText("Could not load the app files (" + ((Object) installError) + "). Tap to download again.");
        ProgressBar progressBar2 = this.f1813b;
        if (progressBar2 == null) {
            mb1.m5284A("bar");
            throw null;
        }
        progressBar2.setVisibility(8);
        Button button2 = this.f1814c;
        if (button2 != null) {
            button2.setVisibility(0);
        } else {
            mb1.m5284A("retry");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = 0;
        if (RemoteLib.INSTANCE.getLoadedAtStart()) {
            Context applicationContext = getApplicationContext();
            startActivity(new Intent(this, (Class<?>) MainActivity.class));
            finish();
            by0.m1226A("engine-update", new C0987wi(applicationContext, i), 23);
            return;
        }
        C1024xi c1024xi = new C1024xi(this, i);
        TextView textView = new TextView(this);
        textView.setText("Preparing...");
        textView.setTextSize(15.0f);
        textView.setGravity(17);
        textView.setTextColor(getColor(R.color.text_color3));
        this.f1812a = textView;
        ProgressBar progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        progressBar.setIndeterminate(true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(((Number) c1024xi.invoke(220)).intValue(), -2);
        layoutParams.topMargin = ((Number) c1024xi.invoke(20)).intValue();
        progressBar.setLayoutParams(layoutParams);
        this.f1813b = progressBar;
        Button button = new Button(this);
        button.setText("Try again");
        button.setAllCaps(false);
        button.setVisibility(8);
        button.setOnClickListener(new ViewOnClickListenerC1061yi(this, 0));
        this.f1814c = button;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundColor(getColor(R.color.background_main));
        linearLayout.setPadding(((Number) c1024xi.invoke(32)).intValue(), ((Number) c1024xi.invoke(32)).intValue(), ((Number) c1024xi.invoke(32)).intValue(), ((Number) c1024xi.invoke(32)).intValue());
        TextView textView2 = new TextView(linearLayout.getContext());
        textView2.setText("Aadil Virtual");
        textView2.setTextSize(24.0f);
        textView2.setTypeface(textView2.getTypeface(), 1);
        textView2.setGravity(17);
        textView2.setTextColor(getColor(R.color.text_color));
        linearLayout.addView(textView2);
        TextView textView3 = this.f1812a;
        if (textView3 == null) {
            mb1.m5284A("status");
            throw null;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = ((Number) c1024xi.invoke(12)).intValue();
        linearLayout.addView(textView3, layoutParams2);
        ProgressBar progressBar2 = this.f1813b;
        if (progressBar2 == null) {
            mb1.m5284A("bar");
            throw null;
        }
        linearLayout.addView(progressBar2);
        Button button2 = this.f1814c;
        if (button2 == null) {
            mb1.m5284A("retry");
            throw null;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = ((Number) c1024xi.invoke(20)).intValue();
        linearLayout.addView(button2, layoutParams3);
        setContentView(linearLayout);
        m1465a();
    }
}
