package com.example.pharmacyapp.util;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AppExecutors {

    private static final ExecutorService IO = Executors.newSingleThreadExecutor();

    public static Executor io() {
        return IO;
    }
}
