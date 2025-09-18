package com.example.weatherforecastapp;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class WeatherWorker extends Worker {

    public WeatherWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        MyFirebaseMessagingService.sendNotification(
                getApplicationContext(),
                "Weather Update",
                "Background fetch executed successfully!"
        );

        MyFirebaseMessagingService.sendNotification(getApplicationContext(), "Weather Update", "Background fetch executed!");
        return Result.success();
    }
}
