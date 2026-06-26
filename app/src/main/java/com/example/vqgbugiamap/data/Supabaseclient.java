package com.example.vqgbugiamap.data;

import com.example.vqgbugiamap.BuildConfig;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.io.IOException;

public class Supabaseclient {
    private static final String BASE_URL = BuildConfig.SUPABASE_BASE_URL;
    private static final String API_KEY = BuildConfig.SUPABASE_API_KEY;

    private static Retrofit retrofit = null;

    // Khai báo biến api ở đây để code bên Fragment gọi được
    public static SupabaseAPI api;

    public static Retrofit getClient() {
        if (retrofit == null) {
            OkHttpClient client = new OkHttpClient.Builder().addInterceptor(new Interceptor() {
                @Override
                public Response intercept(Chain chain) throws IOException {
                    Request newRequest = chain.request().newBuilder()
                            .addHeader("apikey", API_KEY)
                            .addHeader("Authorization", "Bearer " + API_KEY)
                            .build();
                    return chain.proceed(newRequest);
                }
            }).build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            // Khởi tạo api ngay sau khi tạo xong retrofit
            api = retrofit.create(SupabaseAPI.class);
        }
        return retrofit;
    }
}