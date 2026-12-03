package com.aadil.virtual.helper;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p000.AbstractC0910uf;
import p000.RunnableC0867t9;

/* JADX INFO: loaded from: classes.dex */
public final class AppExitService extends Service {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f1810a = 0;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        new Thread(new RunnableC0867t9(AbstractC0910uf.f12765c.get(), getApplicationContext(), 0)).start();
        super.onTaskRemoved(intent);
    }
}
