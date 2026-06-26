package com.example.vqgbugiamap.learning;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.vqgbugiamap.R;
import com.example.vqgbugiamap.Connection.SharedRouteViewModel;
import com.example.vqgbugiamap.data.Tuyen;
import com.example.vqgbugiamap.suggest.suggest_head_item;
import com.example.vqgbugiamap.data.SupabaseAPI;
import com.example.vqgbugiamap.data.Supabaseclient;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import org.json.JSONArray;
import org.json.JSONObject;
import org.osmdroid.config.Configuration;
import org.osmdroid.events.MapEventsReceiver;
import org.osmdroid.tileprovider.MapTileProviderBasic;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.BoundingBox;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.MapEventsOverlay;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polyline;
import org.osmdroid.views.overlay.TilesOverlay;
import org.osmdroid.views.overlay.infowindow.InfoWindow;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.osmdroid.tileprovider.modules.OfflineTileProvider;
import org.osmdroid.tileprovider.util.SimpleRegisterReceiver;

import retrofit2.Call;

public class learningFragment extends Fragment {

    private MapView map;
    private SharedRouteViewModel sharedRouteViewModel;

    // Tuyến đường dùng cho Offline
    private Polyline currentRoutePolyline;

    private final GeoPoint baseLocation = new GeoPoint(12.1833, 107.2000);

    // Biến cho tính năng đánh giá
    private Bitmap capturedImage = null;
    private ImageView ivPreview;
    private ActivityResultLauncher<Intent> cameraLauncher;
    private ActivityResultLauncher<String> requestCameraPermissionLauncher;

    // Biến lưu thông tin để Offline và quản lý các tuyến Online
    private String currentRouteTitle = "";
    private List<GeoPoint> currentRoutePoints = new ArrayList<>();
    private List<Polyline> allDatabasePolylines = new ArrayList<>();

    // Biến cho bản đồ Offline .mbtiles
    private TilesOverlay touristTilesOverlay;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Bundle extras = result.getData().getExtras();
                        capturedImage = (Bitmap) extras.get("data");
                        if (ivPreview != null && capturedImage != null) {
                            ivPreview.setImageBitmap(capturedImage);
                            ivPreview.setVisibility(View.VISIBLE);
                        }
                    }
                }
        );

        requestCameraPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                        cameraLauncher.launch(intent);
                    } else {
                        Toast.makeText(getContext(), "Bạn phải cấp quyền Camera mới có thể chụp ảnh!", Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.learning, container, false);

        Context ctx = getContext();
        if (ctx != null) {
            Configuration.getInstance().load(ctx, ctx.getSharedPreferences("osmdroid", Context.MODE_PRIVATE));
            Configuration.getInstance().setUserAgentValue(ctx.getPackageName());
        }

        map = view.findViewById(R.id.map);
        // LỚP 1: BASEMAP ONLINE (Sẽ nằm dưới cùng)
        map.setTileSource(TileSourceFactory.DEFAULT_TILE_SOURCE);
        map.setMultiTouchControls(true);
        map.setHorizontalMapRepetitionEnabled(false);
        map.setVerticalMapRepetitionEnabled(false);
        map.setScrollableAreaLimitLatitude(85, -85, 0);
        map.setMinZoomLevel(10.0);

        // --- BƯỚC THÊM BẢN ĐỒ OFFLINE .MBTILES ---
        setupOfflineMap();

        map.post(() -> {
            GeoPoint buGiaMap = new GeoPoint(12.200, 107.150);
            map.getController().setZoom(12.7);
            map.getController().setCenter(buGiaMap);
        });

        setupDoubleClickToReset();

        MapEventsReceiver mapEventsReceiver = new MapEventsReceiver() {
            @Override
            public boolean singleTapConfirmedHelper(GeoPoint p) {
                InfoWindow.closeAllInfoWindowsOn(map);
                return true;
            }

            @Override
            public boolean longPressHelper(GeoPoint p) {
                showReviewDialog(p);
                return true;
            }
        };
        // Add MapEventsOverlay sau bản đồ MBTiles để vẫn bắt được sự kiện click
        map.getOverlays().add(new MapEventsOverlay(getContext(), mapEventsReceiver));

        View btnDownload = view.findViewById(R.id.btn_download_route);
        if (btnDownload != null) {
            btnDownload.setOnClickListener(v -> downloadCurrentRoute());
        }

        return view;
    }

    private void setupOfflineMap() {
        String fileName = "OUTPUT_FILE.mbtiles";
        File file = new File(requireContext().getFilesDir(), fileName);

        // 1. Copy file từ assets
        if (!file.exists()) {
            try (InputStream is = requireContext().getAssets().open(fileName);
                 OutputStream os = new FileOutputStream(file)) {
                byte[] buffer = new byte[1024];
                int length;
                while ((length = is.read(buffer)) > 0) {
                    os.write(buffer, 0, length);
                }
                os.flush();
                Log.d("MBTILES", "Copy file thành công ra: " + file.getAbsolutePath());
            } catch (IOException e) {
                Log.e("MBTILES", "Lỗi copy file: " + e.getMessage());
            }
        }

        // 2. Nạp bản đồ bằng công cụ CHÍNH CHỦ của Osmdroid
        if (file.exists()) {
            try {
                // Dùng OfflineTileProvider thay vì Custom class
                OfflineTileProvider offlineProvider = new OfflineTileProvider(
                        new SimpleRegisterReceiver(requireContext()),
                        new File[]{file}
                );

                touristTilesOverlay = new TilesOverlay(offlineProvider, requireContext());
                touristTilesOverlay.setLoadingBackgroundColor(Color.TRANSPARENT);

                // Chèn vào index 0 (Nằm trên Basemap mặc định, dưới các tuyến đường Polyline)
                map.getOverlays().add(0, touristTilesOverlay);

                Log.d("MBTILES", "Đã nạp file mbtiles thành công vào bản đồ!");
            } catch (Exception e) {
                Log.e("MBTILES", "Lỗi nạp file MBTiles: " + e.getMessage());
            }
        } else {
            Log.e("MBTILES", "Không tìm thấy file mbtiles trong bộ nhớ máy!");
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        sharedRouteViewModel = new ViewModelProvider(requireActivity()).get(SharedRouteViewModel.class);
        sharedRouteViewModel.getSelectedRoute().observe(getViewLifecycleOwner(), item -> {
            if (item != null) {
                drawSelectedRoute(item);
            } else {
                showAllRoutes();
            }
        });

        getParentFragmentManager().setFragmentResultListener("REQUEST_OFFLINE_ROUTE", getViewLifecycleOwner(), (requestKey, bundle) -> {
            String title = bundle.getString("OFFLINE_TITLE");
            String pointsJsonStr = bundle.getString("OFFLINE_POINTS");

            try {
                JSONArray pointsArr = new JSONArray(pointsJsonStr);
                List<GeoPoint> points = new ArrayList<>();
                for (int i = 0; i < pointsArr.length(); i++) {
                    JSONObject p = pointsArr.getJSONObject(i);
                    points.add(new GeoPoint(p.getDouble("lat"), p.getDouble("lon")));
                }
                drawOfflineRoute(title, points);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        fetchRoutesFromSupabase();
    }

    private void fetchRoutesFromSupabase() {
        SupabaseAPI api = Supabaseclient.getClient().create(SupabaseAPI.class);

        api.getDanhSachTuyenBanDo().enqueue(new retrofit2.Callback<List<Tuyen>>() {
            @Override
            public void onResponse(Call<List<Tuyen>> call, retrofit2.Response<List<Tuyen>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Tuyen> danhSachTuyen = response.body();

                    for (Polyline p : allDatabasePolylines) { map.getOverlays().remove(p); }
                    allDatabasePolylines.clear();

                    for (Tuyen tuyen : danhSachTuyen) {
                        try {
                            JsonObject geom = tuyen.getGeom();
                            if (geom != null && geom.has("coordinates") && geom.has("type")) {

                                Polyline routePolyline = new Polyline();
                                String tenTuyen = tuyen.getTen();
                                routePolyline.setId(tenTuyen != null ? tenTuyen : "Không tên");
                                routePolyline.getOutlinePaint().setColor(Color.RED);
                                routePolyline.getOutlinePaint().setStrokeWidth(10f);

                                List<GeoPoint> geoPoints = new ArrayList<>();
                                String type = geom.get("type").getAsString();
                                JsonArray coordinates = geom.getAsJsonArray("coordinates");

                                if (type.equals("LineString")) {
                                    for (int i = 0; i < coordinates.size(); i++) {
                                        JsonArray point = coordinates.get(i).getAsJsonArray();
                                        geoPoints.add(new GeoPoint(point.get(1).getAsDouble(), point.get(0).getAsDouble()));
                                    }
                                } else if (type.equals("MultiLineString")) {
                                    for (int j = 0; j < coordinates.size(); j++) {
                                        JsonArray lineArray = coordinates.get(j).getAsJsonArray();
                                        for (int i = 0; i < lineArray.size(); i++) {
                                            JsonArray point = lineArray.get(i).getAsJsonArray();
                                            geoPoints.add(new GeoPoint(point.get(1).getAsDouble(), point.get(0).getAsDouble()));
                                        }
                                    }
                                }

                                if (!geoPoints.isEmpty()) {
                                    routePolyline.setPoints(geoPoints);
                                    allDatabasePolylines.add(routePolyline);
                                    // LỚP 3: CÁC TUYẾN ĐƯỜNG (Sẽ tự động nằm đè lên lớp MBTiles ở index 0)
                                    map.getOverlays().add(routePolyline);
                                }
                            }
                        } catch (Exception e) {
                            Log.e("MAP_ERROR", "Lỗi bóc tách tọa độ: " + e.getMessage());
                        }
                    }

                    if (sharedRouteViewModel != null && sharedRouteViewModel.getSelectedRoute().getValue() != null) {
                        drawSelectedRoute(sharedRouteViewModel.getSelectedRoute().getValue());
                    } else {
                        showAllRoutes();
                    }

                    Toast.makeText(getContext(), "Tải dữ liệu bản đồ thành công!", Toast.LENGTH_SHORT).show();

                } else {
                    Log.e("MAP_ERROR", "Lỗi API: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Tuyen>> call, Throwable t) {
                Toast.makeText(getContext(), "Lỗi mạng: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void drawSelectedRoute(suggest_head_item item) {
        if (allDatabasePolylines.isEmpty()) return;

        String selectedName = item.SuggestId();
        boolean found = false;

        for (Polyline poly : allDatabasePolylines) {
            if (poly.getId() != null && (poly.getId().equalsIgnoreCase(selectedName) || poly.getId().contains(selectedName))) {
                poly.setEnabled(true);
                currentRouteTitle = poly.getId();
                currentRoutePoints = poly.getActualPoints();

                BoundingBox box = BoundingBox.fromGeoPoints(poly.getActualPoints());
                map.zoomToBoundingBox(box.increaseByScale(1.3f), true);
                found = true;
            } else {
                poly.setEnabled(false);
            }
        }

        if (!found) {
            Toast.makeText(getContext(), "Không có dữ liệu bản đồ cho: " + selectedName, Toast.LENGTH_SHORT).show();
        }
        map.invalidate();
    }
    private void showAllRoutes() {
        if (allDatabasePolylines.isEmpty()) return;

        for (Polyline poly : allDatabasePolylines) {
            poly.setEnabled(true);
        }
        currentRouteTitle = "";
        currentRoutePoints.clear();
        if (map != null) map.invalidate();
    }

    private void setupDoubleClickToReset() {
        GestureDetector gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onDoubleTap(@NonNull MotionEvent e) {
                map.getController().animateTo(baseLocation);
                map.getController().setZoom(12.7);
                showAllRoutes();
                Toast.makeText(getContext(), "Đã quay về xem tất cả các tuyến", Toast.LENGTH_SHORT).show();
                return true;
            }
        });
        map.setOnTouchListener((v, event) -> gestureDetector.onTouchEvent(event));
    }

    private void drawOfflineRoute(String title, List<GeoPoint> points) {
        if (currentRoutePolyline != null) map.getOverlays().remove(currentRoutePolyline);

        currentRoutePolyline = new Polyline();
        currentRoutePolyline.setPoints(points);
        currentRoutePolyline.getOutlinePaint().setColor(Color.BLUE);
        currentRoutePolyline.getOutlinePaint().setStrokeWidth(15f);

        map.getOverlays().add(currentRoutePolyline);

        if (!points.isEmpty()) {
            map.post(() -> {
                BoundingBox box = BoundingBox.fromGeoPoints(points);
                map.zoomToBoundingBox(box.increaseByScale(1.5f), true);
            });
        }
        map.invalidate();
    }

    private void downloadCurrentRoute() {
        if (currentRouteTitle.isEmpty() || currentRoutePoints.isEmpty()) {
            Toast.makeText(getContext(), "Hãy chọn một tuyến cụ thể để tải!", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences prefs = requireContext().getSharedPreferences("OfflineRoutes", Context.MODE_PRIVATE);

        try {
            String savedRoutesJson = prefs.getString("routes_list", "[]");
            JSONArray routesArray = new JSONArray(savedRoutesJson);

            for(int i = 0; i < routesArray.length(); i++) {
                JSONObject obj = routesArray.getJSONObject(i);
                if(obj.getString("title").equals(currentRouteTitle)) {
                    Toast.makeText(getContext(), "Tuyến đường này đã được tải từ trước!", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            JSONObject newRoute = new JSONObject();
            newRoute.put("title", currentRouteTitle);

            JSONArray pointsArray = new JSONArray();
            for (GeoPoint p : currentRoutePoints) {
                JSONObject pt = new JSONObject();
                pt.put("lat", p.getLatitude());
                pt.put("lon", p.getLongitude());
                pointsArray.put(pt);
            }
            newRoute.put("points", pointsArray);

            routesArray.put(newRoute);
            prefs.edit().putString("routes_list", routesArray.toString()).apply();

            Toast.makeText(getContext(), "Tải thành công: " + currentRouteTitle, Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khi tải tuyến đường!", Toast.LENGTH_SHORT).show();
        }
    }

    private void showReviewDialog(GeoPoint point) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = getLayoutInflater().inflate(R.layout.layout_add_review, null);

        EditText etReview = dialogView.findViewById(R.id.et_review);
        Button btnCamera = dialogView.findViewById(R.id.btn_camera);
        Button btnSave = dialogView.findViewById(R.id.btn_save);
        ivPreview = dialogView.findViewById(R.id.iv_preview);
        RatingBar rbInputRating = dialogView.findViewById(R.id.rb_input_rating);

        capturedImage = null;
        ivPreview.setVisibility(View.GONE);

        btnCamera.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                cameraLauncher.launch(intent);
            } else {
                requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA);
            }
        });

        AlertDialog dialog = builder.setView(dialogView).create();

        btnSave.setOnClickListener(v -> {
            String reviewText = etReview != null ? etReview.getText().toString() : "";
            float ratingValue = rbInputRating != null ? rbInputRating.getRating() : 5.0f;

            if (reviewText.isEmpty() && capturedImage == null) {
                Toast.makeText(getContext(), "Vui lòng nhập nội dung hoặc chụp ảnh!", Toast.LENGTH_SHORT).show();
                return;
            }

            saveReviewToDatabase(point, reviewText, "Đánh giá vị trí", ratingValue);

            addMarkerToMap(point, reviewText, capturedImage, ratingValue);
            dialog.dismiss();
        });
        dialog.show();
    }

    private void saveReviewToDatabase(GeoPoint point, String binhLuan, String tieuDe, float rating) {
        SupabaseAPI api = Supabaseclient.getClient().create(SupabaseAPI.class);

        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("binh_luan", binhLuan);
        jsonObject.addProperty("tieu_de", tieuDe + " (" + rating + " sao)");
        jsonObject.addProperty("dia_diem", "POINT(" + point.getLongitude() + " " + point.getLatitude() + ")");
        jsonObject.addProperty("url_hinh_", "");

        api.insertDanhGia(jsonObject).enqueue(new retrofit2.Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, retrofit2.Response<Void> response) {
                if (response.isSuccessful()) {
                    Log.d("SUPABASE_INSERT", "Lưu điểm thành công lên Database!");
                } else {
                    Log.e("SUPABASE_INSERT", "Lỗi Supabase: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.e("SUPABASE_INSERT", "Lỗi mạng khi lưu điểm: " + t.getMessage());
            }
        });
    }

    private void addMarkerToMap(GeoPoint point, String review, Bitmap photo, float ratingValue) {
        Marker marker = new Marker(map);
        marker.setPosition(point);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle("Đánh giá vị trí");

        CustomInfoWindow infoWindow = new CustomInfoWindow(R.layout.layout_custom_review, map, review, photo, ratingValue);
        marker.setInfoWindow(infoWindow);

        marker.setOnMarkerClickListener((m, mapView) -> {
            InfoWindow.closeAllInfoWindowsOn(map);
            m.showInfoWindow();
            mapView.getController().animateTo(m.getPosition());
            return true;
        });

        map.getOverlays().add(marker);
        map.invalidate();
        Toast.makeText(getContext(), "Đã lưu ghim đánh giá!", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onResume() { super.onResume(); if (map != null) map.onResume(); }

    @Override
    public void onPause() { super.onPause(); if (map != null) map.onPause(); }
}